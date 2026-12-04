package io.cucumber.junit;

import android.os.Debug;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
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
