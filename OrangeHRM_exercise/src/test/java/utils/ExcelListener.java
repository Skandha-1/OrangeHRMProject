package utils;

import utils.ExcelUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExcelListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        ExcelUtils.writeResult(result.getName(), "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExcelUtils.writeResult(result.getName(), "FAIL");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExcelUtils.writeResult(result.getName(), "SKIPPED");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExcelUtils.closeWorkbook();
    }
}

