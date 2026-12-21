package com.braze.models;

import kotlinx.serialization.UnknownFieldException;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4471i;
import p157lb.H0;
import p157lb.M;
import p157lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final /* synthetic */ class i implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f24262a;
    private static final p130jb.f descriptor;

    static {
        i iVar = new i();
        f24262a = iVar;
        H0 h10 = new H0("com.braze.models.FeatureFlag", iVar, 4);
        h10.o("id", false);
        h10.o("enabled", false);
        h10.o("properties", false);
        h10.o("fts", true);
        descriptor = h10;
    }

    @Override // p157lb.M
    public final p104hb.b[] childSerializers() {
        W0 w10 = W0.f47548a;
        return new p104hb.b[]{w10, C4471i.f47588a, w10, p117ib.a.t(w10)};
    }

    @Override // p104hb.a
    public final Object deserialize(p143kb.e decoder) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        C4448t.f(decoder, "decoder");
        p130jb.f fVar = descriptor;
        p143kb.c cVarA = decoder.a(fVar);
        if (cVarA.q()) {
            String strX = cVarA.x(fVar, 0);
            boolean zK = cVarA.k(fVar, 1);
            String strX2 = cVarA.x(fVar, 2);
            str = strX;
            str3 = (String) cVarA.s(fVar, 3, W0.f47548a, null);
            str2 = strX2;
            z10 = zK;
            i10 = 15;
        } else {
            boolean z11 = true;
            boolean zK2 = false;
            String strX3 = null;
            String strX4 = null;
            String str4 = null;
            int i11 = 0;
            while (z11) {
                int iU = cVarA.u(fVar);
                if (iU == -1) {
                    z11 = false;
                } else if (iU == 0) {
                    strX3 = cVarA.x(fVar, 0);
                    i11 |= 1;
                } else if (iU == 1) {
                    zK2 = cVarA.k(fVar, 1);
                    i11 |= 2;
                } else if (iU == 2) {
                    strX4 = cVarA.x(fVar, 2);
                    i11 |= 4;
                } else {
                    if (iU != 3) {
                        throw new UnknownFieldException(iU);
                    }
                    str4 = (String) cVarA.s(fVar, 3, W0.f47548a, str4);
                    i11 |= 8;
                }
            }
            z10 = zK2;
            i10 = i11;
            str = strX3;
            str2 = strX4;
            str3 = str4;
        }
        cVarA.d(fVar);
        return new FeatureFlag(i10, str, z10, str2, str3, null);
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public final p130jb.f getDescriptor() {
        return descriptor;
    }

    @Override // p104hb.j
    public final void serialize(p143kb.f encoder, Object obj) {
        FeatureFlag value = (FeatureFlag) obj;
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        p130jb.f fVar = descriptor;
        p143kb.d dVarA = encoder.a(fVar);
        FeatureFlag.write$Self$android_sdk_base_release(value, dVarA, fVar);
        dVarA.d(fVar);
    }
}
