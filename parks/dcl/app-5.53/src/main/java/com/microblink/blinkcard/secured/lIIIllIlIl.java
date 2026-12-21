package com.microblink.blinkcard.secured;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIIllIlIl extends Handler {
    public lIIIllIlIl(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        try {
            super.dispatchMessage(message);
        } catch (Throwable th) {
            Throwable cause = th;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) message.obj;
            StackTraceElement[] stackTrace = cause.getStackTrace();
            ArrayList arrayList = new ArrayList(stackTrace.length + stackTraceElementArr.length);
            Collections.addAll(arrayList, stackTrace);
            arrayList.add(new StackTraceElement("********************* Posted to handler", "at: ", null, -2));
            for (int i = 5; i < stackTraceElementArr.length; i++) {
                arrayList.add(stackTraceElementArr[i]);
            }
            StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[arrayList.size()];
            arrayList.toArray(stackTraceElementArr2);
            cause.setStackTrace(stackTraceElementArr2);
            throw th;
        }
    }

    @Override // android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j) {
        message.obj = Thread.currentThread().getStackTrace();
        return super.sendMessageAtTime(message, j);
    }
}
