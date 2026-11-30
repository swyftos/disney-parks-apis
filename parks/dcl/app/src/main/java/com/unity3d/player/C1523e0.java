package com.unity3d.player;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: renamed from: com.unity3d.player.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
final class C1523e0 extends ContentObserver {
    private InterfaceC1521d0 a;

    public C1523e0(Handler handler, InterfaceC1521d0 interfaceC1521d0) {
        super(handler);
        this.a = interfaceC1521d0;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return super.deliverSelfNotifications();
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        InterfaceC1521d0 interfaceC1521d0 = this.a;
        if (interfaceC1521d0 != null) {
            ((OrientationLockListener) interfaceC1521d0).b();
        }
    }
}
