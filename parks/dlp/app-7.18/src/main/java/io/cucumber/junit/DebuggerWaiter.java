package io.cucumber.junit;

import android.os.Debug;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class DebuggerWaiter {
    private final Arguments arguments;

    public DebuggerWaiter(Arguments arguments) {
        this.arguments = arguments;
    }

    public void requestWaitForDebugger() {
        if (this.arguments.isDebugEnabled()) {
            Debug.waitForDebugger();
        }
    }
}
