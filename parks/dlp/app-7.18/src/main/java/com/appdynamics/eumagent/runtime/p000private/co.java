package com.appdynamics.eumagent.runtime.p000private;

import com.appdynamics.eumagent.runtime.logging.ADLog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class co extends Throwable {
    public co(Throwable th) {
        super(th);
    }

    public final void a() {
        Throwable cause = getCause();
        if (cause == null) {
            ADLog.logAgentError("Somehow a ClientCausedThrowable doesn't have a caused by", this);
            return;
        }
        if (cause instanceof RuntimeException) {
            throw ((RuntimeException) cause);
        }
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        ADLog.logAgentError("Tried to rethrow a client throwable", new RuntimeException("Unhandled Exception Type: " + getCause().getClass()));
    }

    public final <T extends Throwable> void a(Class<T> cls) {
        Throwable cause = getCause();
        if (cause == null) {
            ADLog.logAgentError("Somehow a ClientCausedThrowable doesn't have a caused by", this);
        } else {
            if (cls.isInstance(cause)) {
                throw cls.cast(cause);
            }
            a();
        }
    }
}
