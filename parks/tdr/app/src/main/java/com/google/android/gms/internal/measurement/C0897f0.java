package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0897f0 extends AbstractRunnableC1015v0 {
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ Context g;
    final /* synthetic */ Bundle h;
    final /* synthetic */ F0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0897f0(F0 f0, String str, String str2, Context context, Bundle bundle) {
        super(f0, true);
        this.i = f0;
        this.e = str;
        this.f = str2;
        this.g = context;
        this.h = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    public final void a() {
        String str;
        String str2;
        String str3;
        try {
            F0 f0 = this.i;
            if (F0.n(this.e, this.f)) {
                str3 = this.f;
                str2 = this.e;
                str = this.i.a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            C0819m.l(this.g);
            F0 f1 = this.i;
            f1.i = f1.s(this.g, true);
            if (this.i.i == null) {
                Log.w(this.i.a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.g, ModuleDescriptor.MODULE_ID);
            int iC = DynamiteModule.c(this.g, ModuleDescriptor.MODULE_ID);
            ((zzcc) C0819m.l(this.i.i)).initialize(ObjectWrapper.r4(this.g), new Y(68000L, Math.max(iA, iC), iC < iA, str, str2, str3, this.h, T4.k.a(this.g)), this.a);
        } catch (Exception e) {
            this.i.k(e, true, false);
        }
    }
}
