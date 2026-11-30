package com.snap.camerakit.internal;

import android.os.Message;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ix5 {
    public Message a;

    public final void a() {
        this.a = null;
        ArrayList arrayList = c76.b;
        synchronized (arrayList) {
            try {
                if (arrayList.size() < 50) {
                    arrayList.add(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        Message message = this.a;
        message.getClass();
        message.sendToTarget();
        a();
    }
}
