package com.unity3d.player;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: renamed from: com.unity3d.player.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class C0229e0 extends ContentObserver {
    private InterfaceC0227d0 a;

    public C0229e0(Handler handler, InterfaceC0227d0 interfaceC0227d0) {
        super(handler);
        this.a = interfaceC0227d0;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return super.deliverSelfNotifications();
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        InterfaceC0227d0 interfaceC0227d0 = this.a;
        if (interfaceC0227d0 != null) {
            ((OrientationLockListener) interfaceC0227d0).b();
        }
    }
}
