package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.QaseIntegration;

public class QaseListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        int caseId = Integer.parseInt(result.getMethod().getDescription());
        QaseIntegration.updateResult(caseId, "passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        int caseId = Integer.parseInt(result.getMethod().getDescription());
        QaseIntegration.updateResult(caseId, "failed");
    }
}