package com.google.android.gms.internal.identity;

import P4.f;
import W4.C2003k;
import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2587q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzdg extends zzs {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C2003k f26966f;

    zzdg(C2003k c2003k) {
        this.f26966f = c2003k;
    }

    @Override // com.google.android.gms.internal.identity.zzt
    public final void W1(int i10, PendingIntent pendingIntent) {
        C2587q.a(new Status(f.b(i10)), this.f26966f);
    }

    @Override // com.google.android.gms.internal.identity.zzt
    public final void o0(int i10, String[] strArr) {
        C2587q.a(new Status(f.b(i10)), this.f26966f);
    }

    @Override // com.google.android.gms.internal.identity.zzt
    public final void q4(int i10, String[] strArr) {
        C2587q.a(new Status(f.b(i10)), this.f26966f);
    }
}
