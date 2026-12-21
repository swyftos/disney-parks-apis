package com.google.android.gms.internal.identity;

import P4.C1675a;
import com.google.android.gms.common.api.internal.C2578h;
import com.google.android.gms.location.zzs;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzdq extends zzs {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C2578h f26976f;

    @Override // com.google.android.gms.location.zzt
    public final void M3(C1675a c1675a) {
        C2578h c2578h;
        synchronized (this) {
            c2578h = this.f26976f;
        }
        c2578h.c(new C2638t(this, c1675a));
    }
}
