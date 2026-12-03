package com.google.android.gms.internal.identity;

import Q4.f;
import X4.C0767k;
import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C0798q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzdg extends zzs {
    final /* synthetic */ C0767k f;

    zzdg(C0767k c0767k) {
        this.f = c0767k;
    }

    @Override // com.google.android.gms.internal.identity.zzt
    public final void W1(int i, PendingIntent pendingIntent) {
        C0798q.a(new Status(f.b(i)), this.f);
    }

    @Override // com.google.android.gms.internal.identity.zzt
    public final void o0(int i, String[] strArr) {
        C0798q.a(new Status(f.b(i)), this.f);
    }

    @Override // com.google.android.gms.internal.identity.zzt
    public final void q4(int i, String[] strArr) {
        C0798q.a(new Status(f.b(i)), this.f);
    }
}
