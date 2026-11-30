package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ck0 extends y22 {
    public final Handler c;

    public ck0(Handler handler) {
        this.c = handler;
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.c;
        ea0 ea0Var = new ea0(handler, runnable);
        Message messageObtain = Message.obtain(handler, ea0Var);
        messageObtain.setAsynchronous(true);
        this.c.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return ea0Var;
    }

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        return new yz(this.c);
    }
}
