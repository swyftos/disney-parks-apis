package dg0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes8.dex */
public final class t2 extends Handler {
    public t2(Looper looper) {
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
