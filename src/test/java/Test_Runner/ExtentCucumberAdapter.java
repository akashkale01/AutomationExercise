package Test_Runner;
import com.aventstack.extentreports.Status;

import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.PickleStepTestStep;
import io.cucumber.plugin.event.TestStepFinished;
import io.cucumber.plugin.event.TestStepStarted;
import stepDefinations.Hooks;
public class ExtentCucumberAdapter implements ConcurrentEventListener {

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestStepStarted.class, this::handleStepStarted);
        publisher.registerHandlerFor(TestStepFinished.class, this::handleStepFinished);
    }

    private void handleStepStarted(TestStepStarted event) {
        if (event.getTestStep() instanceof PickleStepTestStep) {
            PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();
            Hooks.getTest().log(Status.INFO, "➡️ Step: " +
                    step.getStep().getKeyword() + step.getStep().getText());
        }
    }

    private void handleStepFinished(TestStepFinished event) {
    	if (event.getTestStep() instanceof PickleStepTestStep) {
            PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();
            String stepText = step.getStep().getKeyword() + step.getStep().getText();

 //           Status stepStatus = event.getResult().getStatus(); // Cucumber status

            com.aventstack.extentreports.Status stepStatus = null;
			if (stepStatus == Status.PASS) {
                Hooks.getTest().log(com.aventstack.extentreports.Status.PASS,
                        "✅ Step Passed: " + stepText);

            } else if (stepStatus == Status.FAIL) {
                Hooks.getTest().log(com.aventstack.extentreports.Status.FAIL,
                        "❌ Step Failed: " + stepText)
                        .fail(event.getResult().getError()); // add error

            } else if (stepStatus == Status.SKIP) {
                Hooks.getTest().log(com.aventstack.extentreports.Status.SKIP,
                        "⚠️ Step Skipped: " + stepText);
            
            }
        }
    }
}
