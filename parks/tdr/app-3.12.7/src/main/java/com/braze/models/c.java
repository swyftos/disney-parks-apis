package com.braze.models;

import com.densowave.qrdecodelib.BuildConfig;
import kotlinx.serialization.UnknownFieldException;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C;
import p157lb.C4471i;
import p157lb.H0;
import p157lb.M;
import p157lb.W;
import p157lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final /* synthetic */ class c implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f24243a;
    private static final p130jb.f descriptor;

    static {
        c cVar = new c();
        f24243a = cVar;
        H0 h10 = new H0("com.braze.models.BrazeGeofence", cVar, 12);
        h10.o("id", false);
        h10.o("latitude", false);
        h10.o("longitude", false);
        h10.o("radius", false);
        h10.o("cooldown_enter", false);
        h10.o("cooldown_exit", false);
        h10.o("analytics_enabled_enter", false);
        h10.o("analytics_enabled_exit", false);
        h10.o("enter_events", false);
        h10.o("exit_events", false);
        h10.o("notification_responsiveness", false);
        h10.o("distanceFromGeofenceRefresh", true);
        descriptor = h10;
    }

    @Override // p157lb.M
    public final p104hb.b[] childSerializers() {
        C c10 = C.f47482a;
        W w10 = W.f47546a;
        C4471i c4471i = C4471i.f47588a;
        return new p104hb.b[]{W0.f47548a, c10, c10, w10, w10, w10, c4471i, c4471i, c4471i, c4471i, w10, c10};
    }

    @Override // p104hb.a
    public final Object deserialize(p143kb.e decoder) {
        String strX;
        int i10;
        int I10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        int i12;
        boolean z13;
        int i13;
        double d10;
        double d11;
        double dZ;
        C4448t.f(decoder, "decoder");
        p130jb.f fVar = descriptor;
        p143kb.c cVarA = decoder.a(fVar);
        if (cVarA.q()) {
            strX = cVarA.x(fVar, 0);
            double dZ2 = cVarA.z(fVar, 1);
            double dZ3 = cVarA.z(fVar, 2);
            int I11 = cVarA.I(fVar, 3);
            int I12 = cVarA.I(fVar, 4);
            int I13 = cVarA.I(fVar, 5);
            boolean zK = cVarA.k(fVar, 6);
            boolean zK2 = cVarA.k(fVar, 7);
            boolean zK3 = cVarA.k(fVar, 8);
            boolean zK4 = cVarA.k(fVar, 9);
            i10 = 4095;
            I10 = cVarA.I(fVar, 10);
            z10 = zK4;
            z11 = zK2;
            z12 = zK;
            i11 = I13;
            i12 = I11;
            z13 = zK3;
            i13 = I12;
            d10 = dZ2;
            d11 = dZ3;
            dZ = cVarA.z(fVar, 11);
        } else {
            strX = null;
            boolean z14 = true;
            boolean zK5 = false;
            boolean zK6 = false;
            boolean zK7 = false;
            int I14 = 0;
            int I15 = 0;
            boolean zK8 = false;
            int I16 = 0;
            double dZ4 = 0.0d;
            double dZ5 = 0.0d;
            double dZ6 = 0.0d;
            int i14 = 0;
            int I17 = 0;
            while (z14) {
                int iU = cVarA.u(fVar);
                switch (iU) {
                    case BuildConfig.VERSION_CODE /* -1 */:
                        z14 = false;
                        continue;
                    case 0:
                        strX = cVarA.x(fVar, 0);
                        i14 |= 1;
                        continue;
                    case 1:
                        dZ4 = cVarA.z(fVar, 1);
                        i14 |= 2;
                        break;
                    case 2:
                        dZ5 = cVarA.z(fVar, 2);
                        i14 |= 4;
                        break;
                    case 3:
                        I15 = cVarA.I(fVar, 3);
                        i14 |= 8;
                        break;
                    case 4:
                        I16 = cVarA.I(fVar, 4);
                        i14 |= 16;
                        break;
                    case 5:
                        I14 = cVarA.I(fVar, 5);
                        i14 |= 32;
                        break;
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        zK7 = cVarA.k(fVar, 6);
                        i14 |= 64;
                        break;
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        zK6 = cVarA.k(fVar, 7);
                        i14 |= 128;
                        break;
                    case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                        zK8 = cVarA.k(fVar, 8);
                        i14 |= 256;
                        break;
                    case 9:
                        zK5 = cVarA.k(fVar, 9);
                        i14 |= 512;
                        break;
                    case 10:
                        I17 = cVarA.I(fVar, 10);
                        i14 |= 1024;
                        break;
                    case 11:
                        dZ6 = cVarA.z(fVar, 11);
                        i14 |= 2048;
                        break;
                    default:
                        throw new UnknownFieldException(iU);
                }
            }
            i10 = i14;
            I10 = I17;
            z10 = zK5;
            z11 = zK6;
            z12 = zK7;
            i11 = I14;
            i12 = I15;
            z13 = zK8;
            i13 = I16;
            d10 = dZ4;
            d11 = dZ5;
            dZ = dZ6;
        }
        String str = strX;
        cVarA.d(fVar);
        return new BrazeGeofence(i10, str, d10, d11, i12, i13, i11, z12, z11, z13, z10, I10, dZ, null);
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public final p130jb.f getDescriptor() {
        return descriptor;
    }

    @Override // p104hb.j
    public final void serialize(p143kb.f encoder, Object obj) {
        BrazeGeofence value = (BrazeGeofence) obj;
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        p130jb.f fVar = descriptor;
        p143kb.d dVarA = encoder.a(fVar);
        BrazeGeofence.write$Self$android_sdk_base_release(value, dVarA, fVar);
        dVarA.d(fVar);
    }
}
