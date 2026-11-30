package com.snap.camerakit.internal;

import android.content.Context;
import com.looksery.sdk.LSCoreManagerWrapper;
import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class t05 {
    public static final gb2 a(hc hcVar) {
        vc0.j(hcVar, "$tmp0");
        return (gb2) hcVar.a();
    }

    public static final zg2 b(Context context, sc3 sc3Var, ou4 ou4Var, lk lkVar, vl5 vl5Var, gz0 gz0Var, sg3 sg3Var, fc2 fc2Var, c54 c54Var, ab abVar, hc hcVar, t3 t3Var, q32 q32Var, jq0 jq0Var, boolean z, boolean z2, ap1 ap1Var, boolean z3, bd4 bd4Var, boolean z4, boolean z5, boolean z6, boolean z7, bd4 bd4Var2, bd4 bd4Var3, boolean z8, Integer num, Consumer consumer) {
        vc0.j(context, "context");
        vc0.j(sc3Var, "qualifiedSchedulers");
        vc0.j(ou4Var, "jsonSerializer");
        vc0.j(lkVar, "configurationRepository");
        vc0.j(vl5Var, "coreResourceManager");
        vc0.j(gz0Var, "mobileServicesFaceDetectorFactory");
        vc0.j(sg3Var, "nativeProfilingMode");
        vc0.j(fc2Var, "nativeExceptionHandler");
        vc0.j(abVar, "assetUploadManager");
        vc0.j(hcVar, "uriDataHandlerFactories");
        vc0.j(t3Var, "systemUiElementsPositionProvider");
        vc0.j(q32Var, "fallbackGestureHandler");
        vc0.j(ap1Var, "trackingConfiguration");
        vc0.j(bd4Var, "platformTrackingAvailability");
        vc0.j(bd4Var2, "processingDisplayRotationObservable");
        vc0.j(bd4Var3, "defaultDisplayRotationObservable");
        Context applicationContext = context.getApplicationContext();
        cv2 cv2Var = cv2.a;
        rk3 rk3Var = new rk3(new vz2(960, n36.PLACE_INTENT_CHAT_SEND_FIELD_NUMBER));
        rk3 rk3Var2 = new rk3(new vz2(2560, 1440));
        et4 et4Var = new et4(kv2.b);
        q0 q0VarA = lkVar.a(yj5.a);
        af1 af1Var = new af1();
        af1 af1Var2 = new af1();
        pn4 pn4Var = new pn4(new vz2(0, 0));
        af1Var.a = pn4Var;
        af1Var2.a = pn4Var;
        af1 af1Var3 = new af1();
        g53 g53Var = new g53(af1Var3, new vv0(context, bd4Var2));
        mn0 mn0VarA = new mn0().a(yn1.class, new e16(rk3Var, af1Var), new zg5()).a(fz4.class, xa6.b, new xq5()).a(lg5.class, new q7(rk3Var2), new x06()).a(uk4.class, new tc0(bd4Var2, bd4Var3, context, q32Var, af1Var2, z5), new na6()).a(mx.class, new bn0(z3), new j7()).a(ao2.class, new jx0(vl5Var, num, sc3Var), new jh()).a(LSCoreManagerWrapper.class, new f71(applicationContext, lkVar, z7, gz0Var, jq0Var, vl5Var, z6, ap1Var, z3, c54Var, et4Var, hcVar, z, z2, g53Var, z8, consumer, context, fc2Var), null).a(de3.class, new bh1(vl5Var, abVar), new xr()).a(rw2.class, new fr1(t3Var, lkVar), new p20()).a(b80.class, nf3.b, new mc0()).a(k9.class, dq3.b, new z43()).a(nh2.class, new w04(sc3Var, ou4Var), new df3()).a(r3.class, new ab4(), new wp3()).a(mw5.class, kn4.b, new c04()).a(ue1.class, new fx4(g53Var, vl5Var, bd4Var, sc3Var), new ta4()).a(v35.class, g75.b, new bn4()).a(px1.class, new fh5(vl5Var), new yw4()).a(t64.class, new dr5(context), new z65());
        hb6 hb6Var = hb6.b;
        if (!mn0VarA.a.containsKey(yn1.class)) {
            mn0VarA = mn0VarA.a(yn1.class, hb6Var, new ox4());
        }
        a8 a8Var = a8.b;
        if (!mn0VarA.a.containsKey(fz4.class)) {
            mn0VarA = mn0VarA.a(fz4.class, a8Var, new r75());
        }
        di diVar = di.b;
        if (!mn0VarA.a.containsKey(hm1.class)) {
            mn0VarA = mn0VarA.a(hm1.class, diVar, new oh5());
        }
        qs qsVar = qs.b;
        if (!mn0VarA.a.containsKey(ze5.class)) {
            mn0VarA = mn0VarA.a(ze5.class, qsVar, new mr5());
        }
        f30 f30Var = f30.b;
        if (!mn0VarA.a.containsKey(iu2.class)) {
            mn0VarA = mn0VarA.a(iu2.class, f30Var, new o16());
        }
        final bl2 bl2Var = new bl2(new sx0(mn0VarA.a, mn0VarA.b), fc2Var, sc3Var, z4, new rq0(q0VarA.a(ev1.NATIVE_LOGS_ENABLED)), q0VarA.e(ev1.PROCESSING_IMAGE_RESOLUTION), q0VarA.e(ev1.PROCESSING_CAPTURED_IMAGE_RESOLUTION), q0VarA.f(ev1.FEATURE_GATING_DEVICE_CLASS).D(z5.a), q0VarA.f(ev1.FEATURE_GATING_GPU_INDEX), rk3Var, rk3Var2, af1Var3);
        return new zg2() { // from class: com.snap.camerakit.internal.s05
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return t05.a(bl2Var);
            }
        };
    }
}
