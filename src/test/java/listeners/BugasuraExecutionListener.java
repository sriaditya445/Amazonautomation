package listeners;

import org.testng.IExecutionListener;

import utils.TestResultParser;

public class BugasuraExecutionListener implements IExecutionListener {

    @Override
    public void onExecutionFinish() {

        System.out.println("Parsing TestNG results...");

        TestResultParser.parseResults();
    }
}