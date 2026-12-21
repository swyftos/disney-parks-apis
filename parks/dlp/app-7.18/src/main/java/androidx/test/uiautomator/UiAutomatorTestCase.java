package androidx.test.uiautomator;

import android.os.Bundle;
import android.os.SystemClock;
import android.test.InstrumentationTestCase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Deprecated
public class UiAutomatorTestCase extends InstrumentationTestCase {
    private IAutomationSupport mAutomationSupport;
    private UiDevice mDevice;
    private Bundle mParams;

    public UiDevice getUiDevice() {
        return this.mDevice;
    }

    public Bundle getParams() {
        return this.mParams;
    }

    @Deprecated
    public IAutomationSupport getAutomationSupport() {
        if (this.mAutomationSupport == null) {
            this.mAutomationSupport = new InstrumentationAutomationSupport(getInstrumentation());
        }
        return this.mAutomationSupport;
    }

    void initialize(Bundle bundle) {
        this.mParams = bundle;
        this.mDevice = UiDevice.getInstance(getInstrumentation());
        String string = this.mParams.getString("monkey");
        if (string != null) {
            getUiDevice().getUiAutomation().setRunAsMonkey(Boolean.valueOf(string).booleanValue());
        }
    }

    @Deprecated
    public void sleep(long j) {
        SystemClock.sleep(j);
    }
}
