package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC2597b f26625b;

    public U(AbstractC2597b abstractC2597b, int i10) {
        this.f26625b = abstractC2597b;
        this.f26624a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            AbstractC2597b.d0(this.f26625b, 16);
            return;
        }
        synchronized (this.f26625b.f26651n) {
            try {
                AbstractC2597b abstractC2597b = this.f26625b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC2597b.f26652o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new zzad(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f26625b.e0(0, null, this.f26624a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f26625b.f26651n) {
            this.f26625b.f26652o = null;
        }
        AbstractC2597b abstractC2597b = this.f26625b;
        int i10 = this.f26624a;
        Handler handler = abstractC2597b.f26649l;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
