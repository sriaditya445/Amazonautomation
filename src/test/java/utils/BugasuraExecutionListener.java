package utils;

import org.testng.IExecutionListener;

public class BugasuraExecutionListener implements IExecutionListener {

    @Override
    public void onExecutionFinish() {
        BugasuraUploader.uploadResult();
    }
}