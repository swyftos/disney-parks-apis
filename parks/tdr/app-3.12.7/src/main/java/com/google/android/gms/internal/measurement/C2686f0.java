package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2686f0 extends AbstractRunnableC2804v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f27410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f27411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ Context f27412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ Bundle f27413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ F0 f27414i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2686f0(F0 f10, String str, String str2, Context context, Bundle bundle) {
        super(f10, true);
        this.f27414i = f10;
        this.f27410e = str;
        this.f27411f = str2;
        this.f27412g = context;
        this.f27413h = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    public final void a() {
        String str;
        String str2;
        String str3;
        try {
            F0 f10 = this.f27414i;
            if (F0.n(this.f27410e, this.f27411f)) {
                str3 = this.f27411f;
                str2 = this.f27410e;
                str = this.f27414i.f27092a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            C2608m.l(this.f27412g);
            F0 f11 = this.f27414i;
            f11.f27100i = f11.s(this.f27412g, true);
            if (this.f27414i.f27100i == null) {
                Log.w(this.f27414i.f27092a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.f27412g, ModuleDescriptor.MODULE_ID);
            int iC = DynamiteModule.c(this.f27412g, ModuleDescriptor.MODULE_ID);
            ((zzcc) C2608m.l(this.f27414i.f27100i)).initialize(ObjectWrapper.r4(this.f27412g), new Y(68000L, Math.max(iA, iC), iC < iA, str, str2, str3, this.f27413h, S4.k.a(this.f27412g)), this.f27678a);
        } catch (Exception e10) {
            this.f27414i.k(e10, true, false);
        }
    }
}
