package com.braze.models;

import kotlin.jvm.internal.t;
import kotlinx.serialization.UnknownFieldException;
import lb.H0;
import lb.M;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final /* synthetic */ class i implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f14784a;
    private static final jb.f descriptor;

    static {
        i iVar = new i();
        f14784a = iVar;
        H0 h5 = new H0("com.braze.models.FeatureFlag", iVar, 4);
        h5.o("id", false);
        h5.o("enabled", false);
        h5.o("properties", false);
        h5.o("fts", true);
        descriptor = h5;
    }

    public final hb.b[] childSerializers() {
        hb.b bVar = W0.a;
        return new hb.b[]{bVar, lb.i.a, bVar, ib.a.t(bVar)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public final Object deserialize(kb.e eVar) throws UnknownFieldException {
        boolean z4;
        int i5;
        String str;
        String str2;
        String str3;
        t.f(eVar, "decoder");
        jb.f fVar = descriptor;
        kb.c cVarA = eVar.a(fVar);
        if (cVarA.q()) {
            String strX = cVarA.x(fVar, 0);
            boolean zK = cVarA.k(fVar, 1);
            String strX2 = cVarA.x(fVar, 2);
            str = strX;
            str3 = (String) cVarA.s(fVar, 3, W0.a, (Object) null);
            str2 = strX2;
            z4 = zK;
            i5 = 15;
        } else {
            boolean z5 = true;
            boolean zK2 = false;
            String strX3 = null;
            String strX4 = null;
            String str4 = null;
            int i6 = 0;
            while (z5) {
                int iU = cVarA.u(fVar);
                if (iU == -1) {
                    z5 = false;
                } else if (iU == 0) {
                    strX3 = cVarA.x(fVar, 0);
                    i6 |= 1;
                } else if (iU == 1) {
                    zK2 = cVarA.k(fVar, 1);
                    i6 |= 2;
                } else if (iU == 2) {
                    strX4 = cVarA.x(fVar, 2);
                    i6 |= 4;
                } else {
                    if (iU != 3) {
                        throw new UnknownFieldException(iU);
                    }
                    str4 = (String) cVarA.s(fVar, 3, W0.a, str4);
                    i6 |= 8;
                }
            }
            z4 = zK2;
            i5 = i6;
            str = strX3;
            str2 = strX4;
            str3 = str4;
        }
        cVarA.d(fVar);
        return new FeatureFlag(i5, str, z4, str2, str3, null);
    }

    public final jb.f getDescriptor() {
        return descriptor;
    }

    public final void serialize(kb.f fVar, Object obj) {
        FeatureFlag featureFlag = (FeatureFlag) obj;
        t.f(fVar, "encoder");
        t.f(featureFlag, "value");
        jb.f fVar2 = descriptor;
        kb.d dVarA = fVar.a(fVar2);
        FeatureFlag.write$Self$android_sdk_base_release(featureFlag, dVarA, fVar2);
        dVarA.d(fVar2);
    }
}
