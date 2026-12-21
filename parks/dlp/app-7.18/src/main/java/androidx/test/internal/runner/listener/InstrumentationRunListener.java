package androidx.test.internal.runner.listener;

import android.app.Instrumentation;
import android.os.Bundle;
import java.io.PrintStream;
import org.junit.runner.Result;
import org.junit.runner.notification.RunListener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class InstrumentationRunListener extends RunListener {
    private Instrumentation instr;

    public void instrumentationRunFinished(PrintStream printStream, Bundle bundle, Result result) {
    }

    public Instrumentation getInstrumentation() {
        return this.instr;
    }

    public void setInstrumentation(Instrumentation instrumentation) {
        this.instr = instrumentation;
    }

    public void sendStatus(int i, Bundle bundle) {
        getInstrumentation().sendStatus(i, bundle);
    }

    public void sendString(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("stream", str);
        sendStatus(0, bundle);
    }
}
