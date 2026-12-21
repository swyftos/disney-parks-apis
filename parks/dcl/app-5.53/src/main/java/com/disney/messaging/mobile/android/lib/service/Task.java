package com.disney.messaging.mobile.android.lib.service;

import android.os.Handler;
import android.os.Looper;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.model.errors.UmErrorWrapper;
import com.disney.messaging.mobile.android.lib.util.UmLog;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public abstract class Task<T> implements Runnable {
    private final List<Callback<T>> callbacks;
    private final Exception callerStackTrace = new Exception("Tracking stack trace of caller");
    private UmErrorWrapper errorWrapper;
    private final Handler mainHandler;
    private Runnable prelude;

    public abstract T execute();

    protected Task(Callback<T>... callbackArr) {
        if (callbackArr == null) {
            this.callbacks = Collections.EMPTY_LIST;
        } else {
            this.callbacks = Arrays.asList(callbackArr);
        }
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.errorWrapper = new UmErrorWrapper();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            executePrelude();
            success(execute());
        } catch (RuntimeException e) {
            fail(e);
        } catch (Throwable th) {
            LogInstrumentation.e("UM Lib", "Caught unexpected throwable when trying to execute task", th);
            fail(new UmError("Caught an unexpected throwable", th));
        }
    }

    private void executePrelude() {
        Runnable runnable = this.prelude;
        if (runnable != null) {
            runnable.run();
        }
    }

    private void fail(RuntimeException runtimeException) {
        final UmError umErrorWrapException = this.errorWrapper.wrapException(runtimeException);
        UmLog.warning(umErrorWrapException.getMessage(), new Object[0]);
        umErrorWrapException.printStackTrace();
        LogInstrumentation.v("UM Lib", "Traceback (stack trace of thread that created the task that failed)", this.callerStackTrace);
        this.mainHandler.post(new Runnable() { // from class: com.disney.messaging.mobile.android.lib.service.Task.1
            @Override // java.lang.Runnable
            public void run() {
                UmLog.status("onTaskFailure", new Object[0]);
                Iterator it = Task.this.callbacks.iterator();
                while (it.hasNext()) {
                    ((Callback) it.next()).onFailure(umErrorWrapException);
                }
            }
        });
    }

    private void success(final T t) {
        this.mainHandler.post(new Runnable() { // from class: com.disney.messaging.mobile.android.lib.service.Task.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                UmLog.status("onTaskSuccess", new Object[0]);
                Iterator it = Task.this.callbacks.iterator();
                while (it.hasNext()) {
                    ((Callback) it.next()).onSuccess(t);
                }
            }
        });
    }
}
