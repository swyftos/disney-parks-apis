package com.google.android.gms.internal.identity;

import Q4.C0750a;
import com.google.android.gms.common.api.internal.C0789h;
import com.google.android.gms.location.zzs;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzdq extends zzs {
    private C0789h f;

    @Override // com.google.android.gms.location.zzt
    public final void a3(C0750a c0750a) {
        C0789h c0789h;
        synchronized (this) {
            c0789h = this.f;
        }
        c0789h.c(new C0849t(this, c0750a));
    }
}
