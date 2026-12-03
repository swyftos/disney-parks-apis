package com.braze.models;

import com.densowave.qrdecodelib.BuildConfig;
import kotlin.jvm.internal.t;
import kotlinx.serialization.UnknownFieldException;
import lb.C;
import lb.H0;
import lb.M;
import lb.W;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final /* synthetic */ class c implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f14765a;
    private static final jb.f descriptor;

    static {
        c cVar = new c();
        f14765a = cVar;
        H0 h5 = new H0("com.braze.models.BrazeGeofence", cVar, 12);
        h5.o("id", false);
        h5.o("latitude", false);
        h5.o("longitude", false);
        h5.o("radius", false);
        h5.o("cooldown_enter", false);
        h5.o("cooldown_exit", false);
        h5.o("analytics_enabled_enter", false);
        h5.o("analytics_enabled_exit", false);
        h5.o("enter_events", false);
        h5.o("exit_events", false);
        h5.o("notification_responsiveness", false);
        h5.o("distanceFromGeofenceRefresh", true);
        descriptor = h5;
    }

    public final hb.b[] childSerializers() {
        C c5 = C.a;
        W w4 = W.a;
        lb.i iVar = lb.i.a;
        return new hb.b[]{W0.a, c5, c5, w4, w4, w4, iVar, iVar, iVar, iVar, w4, c5};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public final Object deserialize(kb.e eVar) throws UnknownFieldException {
        String strX;
        int i5;
        int I4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i6;
        int i7;
        boolean z7;
        int i8;
        double d5;
        double d6;
        double dZ;
        t.f(eVar, "decoder");
        jb.f fVar = descriptor;
        kb.c cVarA = eVar.a(fVar);
        if (cVarA.q()) {
            strX = cVarA.x(fVar, 0);
            double dZ2 = cVarA.z(fVar, 1);
            double dZ3 = cVarA.z(fVar, 2);
            int I5 = cVarA.I(fVar, 3);
            int I6 = cVarA.I(fVar, 4);
            int I7 = cVarA.I(fVar, 5);
            boolean zK = cVarA.k(fVar, 6);
            boolean zK2 = cVarA.k(fVar, 7);
            boolean zK3 = cVarA.k(fVar, 8);
            boolean zK4 = cVarA.k(fVar, 9);
            i5 = 4095;
            I4 = cVarA.I(fVar, 10);
            z4 = zK4;
            z5 = zK2;
            z6 = zK;
            i6 = I7;
            i7 = I5;
            z7 = zK3;
            i8 = I6;
            d5 = dZ2;
            d6 = dZ3;
            dZ = cVarA.z(fVar, 11);
        } else {
            strX = null;
            boolean z8 = true;
            boolean zK5 = false;
            boolean zK6 = false;
            boolean zK7 = false;
            int I8 = 0;
            int I9 = 0;
            boolean zK8 = false;
            int I10 = 0;
            double dZ4 = 0.0d;
            double dZ5 = 0.0d;
            double dZ6 = 0.0d;
            int i9 = 0;
            int I11 = 0;
            while (z8) {
                int iU = cVarA.u(fVar);
                switch (iU) {
                    case BuildConfig.VERSION_CODE /* -1 */:
                        z8 = false;
                        continue;
                    case 0:
                        strX = cVarA.x(fVar, 0);
                        i9 |= 1;
                        continue;
                    case 1:
                        dZ4 = cVarA.z(fVar, 1);
                        i9 |= 2;
                        break;
                    case 2:
                        dZ5 = cVarA.z(fVar, 2);
                        i9 |= 4;
                        break;
                    case 3:
                        I9 = cVarA.I(fVar, 3);
                        i9 |= 8;
                        break;
                    case 4:
                        I10 = cVarA.I(fVar, 4);
                        i9 |= 16;
                        break;
                    case 5:
                        I8 = cVarA.I(fVar, 5);
                        i9 |= 32;
                        break;
                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        zK7 = cVarA.k(fVar, 6);
                        i9 |= 64;
                        break;
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        zK6 = cVarA.k(fVar, 7);
                        i9 |= 128;
                        break;
                    case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                        zK8 = cVarA.k(fVar, 8);
                        i9 |= 256;
                        break;
                    case 9:
                        zK5 = cVarA.k(fVar, 9);
                        i9 |= 512;
                        break;
                    case 10:
                        I11 = cVarA.I(fVar, 10);
                        i9 |= 1024;
                        break;
                    case 11:
                        dZ6 = cVarA.z(fVar, 11);
                        i9 |= 2048;
                        break;
                    default:
                        throw new UnknownFieldException(iU);
                }
            }
            i5 = i9;
            I4 = I11;
            z4 = zK5;
            z5 = zK6;
            z6 = zK7;
            i6 = I8;
            i7 = I9;
            z7 = zK8;
            i8 = I10;
            d5 = dZ4;
            d6 = dZ5;
            dZ = dZ6;
        }
        String str = strX;
        cVarA.d(fVar);
        return new BrazeGeofence(i5, str, d5, d6, i7, i8, i6, z6, z5, z7, z4, I4, dZ, null);
    }

    public final jb.f getDescriptor() {
        return descriptor;
    }

    public final void serialize(kb.f fVar, Object obj) {
        BrazeGeofence brazeGeofence = (BrazeGeofence) obj;
        t.f(fVar, "encoder");
        t.f(brazeGeofence, "value");
        jb.f fVar2 = descriptor;
        kb.d dVarA = fVar.a(fVar2);
        BrazeGeofence.write$Self$android_sdk_base_release(brazeGeofence, dVarA, fVar2);
        dVarA.d(fVar2);
    }
}
