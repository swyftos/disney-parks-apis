package com.snap.camerakit.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f43 extends BroadcastReceiver {
    public final /* synthetic */ ca6 a;

    public f43(ca6 ca6Var) {
        this.a = ca6Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws IllegalAccessException, IOException, InvocationTargetException {
        vc0.j(context, "context");
        vc0.j(intent, "intent");
        this.a.a(intent.getData());
    }
}
