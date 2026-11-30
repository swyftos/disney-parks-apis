package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nw3 implements nh2, ik2 {
    public final sc3 a;
    public final ou4 b;
    public final lj1 c;
    public final lj1 d;
    public final lj1 e;
    public final et4 f;
    public final et4 g;

    public nw3(sc3 sc3Var, ou4 ou4Var) {
        vc0.j(sc3Var, "qualifiedSchedulers");
        vc0.j(ou4Var, "jsonSerializer");
        this.a = sc3Var;
        this.b = ou4Var;
        this.c = l15.a();
        this.d = l15.a();
        this.e = l15.a();
        this.f = new et4(new pr2(this));
        this.g = new et4(new km3(this));
    }

    public static final void a(nw3 nw3Var, wb0 wb0Var, oj5 oj5Var) {
        yh1 yh1Var;
        vb6 vb6Var;
        vc0.j(nw3Var, "this$0");
        vc0.j(wb0Var, "$request");
        vc0.j(oj5Var, "emitter");
        x75 x75Var = (x75) nw3Var.b.a(new ByteArrayInputStream(wb0Var.d), x75.class);
        if (x75Var != null) {
            lj1 lj1Var = nw3Var.e;
            String text = x75Var.getText();
            int start = x75Var.getStart();
            int end = x75Var.getEnd();
            b26 b26Var = vb6.Companion;
            String keyboardType = x75Var.getKeyboardType();
            b26Var.getClass();
            vc0.j(keyboardType, "value");
            vb6[] vb6VarArrValues = vb6.values();
            int length = vb6VarArrValues.length;
            int i = 0;
            while (true) {
                yh1Var = null;
                if (i >= length) {
                    vb6Var = null;
                    break;
                }
                vb6Var = vb6VarArrValues[i];
                if (vc0.f(vb6Var.a(), keyboardType)) {
                    break;
                } else {
                    i++;
                }
            }
            if (vb6Var == null) {
                vb6Var = vb6.Text;
            }
            w71 w71Var = yh1.Companion;
            String returnKeyType = x75Var.getReturnKeyType();
            w71Var.getClass();
            vc0.j(returnKeyType, "value");
            for (yh1 yh1Var2 : yh1.values()) {
                if (vc0.f(yh1Var2.a(), returnKeyType)) {
                    yh1Var = yh1Var2;
                    break;
                }
            }
            if (yh1Var == null) {
                yh1Var = yh1.Done;
            }
            lj1Var.a(new qn1(text, start, end, vb6Var, yh1Var, x75Var.getEnablePreview()));
        }
        ((bs3) oj5Var).a(u92.a);
    }

    public static final void d(nw3 nw3Var, wb0 wb0Var, oj5 oj5Var) {
        vc0.j(nw3Var, "this$0");
        vc0.j(wb0Var, "$request");
        vc0.j(oj5Var, "emitter");
        vh5 vh5Var = (vh5) nw3Var.b.a(new ByteArrayInputStream(wb0Var.d), vh5.class);
        if (vh5Var != null) {
            nw3Var.e.a(new qx1(vh5Var.getStart(), vh5Var.getEnd()));
        }
        ((bs3) oj5Var).a(new g02(wb0Var.a, wb0Var.c, Utils.Str.EMPTY_STRING, ru2.a, wb0Var.f, null, 96, 0));
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        final lj1 lj1Var = this.c;
        return new mo2() { // from class: com.snap.camerakit.internal.jw3
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                lj1Var.a((wb0) obj);
            }
        };
    }

    @Override // com.snap.camerakit.internal.ik2, com.snap.camerakit.internal.gc0
    public final void c() {
    }

    @Override // com.snap.camerakit.internal.ik2
    public final boolean e(wb0 wb0Var) {
        return rn.r(wb0Var.c, "app://textInput", false);
    }

    @Override // com.snap.camerakit.internal.nh2
    public final bd4 f() {
        return (bd4) this.g.getValue();
    }

    @Override // com.snap.camerakit.internal.nh2
    public final mo2 g() {
        final lj1 lj1Var = this.d;
        return new mo2() { // from class: com.snap.camerakit.internal.mw3
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                lj1Var.a((dj0) obj);
            }
        };
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return true;
    }

    public final bd4 c(final wb0 wb0Var) {
        if (!wb0Var.e.equals(HybridContentServer.WebRequestMethodType.POST)) {
            return bd4.j0(new nw0(wb0Var, "Unsupported request method", ru2.a, bi.a, Utils.Str.EMPTY_STRING));
        }
        if (wb0Var.c.endsWith("/requestKeyboard")) {
            return bd4.r(new u0() { // from class: com.snap.camerakit.internal.kw3
                @Override // com.snap.camerakit.internal.u0
                public final void a(oj5 oj5Var) {
                    nw3.a(this.a, wb0Var, oj5Var);
                }
            }).v0(new lb3(this, wb0Var));
        }
        if (!wb0Var.c.endsWith("/dismissKeyboard")) {
            return wb0Var.c.endsWith("/selectedTextRange") ? bd4.r(new u0() { // from class: com.snap.camerakit.internal.lw3
                @Override // com.snap.camerakit.internal.u0
                public final void a(oj5 oj5Var) {
                    nw3.d(this.a, wb0Var, oj5Var);
                }
            }) : bd4.j0(new nw0(wb0Var, "Unsupported request path", ru2.a, bi.a, Utils.Str.EMPTY_STRING));
        }
        this.e.a(kd1.a);
        return bd4.j0(new g02(wb0Var.a, wb0Var.c, Utils.Str.EMPTY_STRING, ru2.a, wb0Var.f, null, 96, 0));
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return (bd4) this.f.getValue();
    }
}
