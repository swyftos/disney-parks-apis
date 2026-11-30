package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import io.jsonwebtoken.JwtParser;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wm0 implements cc4 {
    public final cs1 a;

    public wm0(cs1 cs1Var) {
        vc0.j(cs1Var, "operationalMetricEventReporter");
        this.a = cs1Var;
    }

    @Override // com.snap.camerakit.internal.cc4
    public final nd0 a(rp3 rp3Var, v41 v41Var, m53 m53Var) {
        String str;
        String strReplace;
        String strH;
        vc0.j(rp3Var, "method");
        vc0.j(v41Var, "callOptions");
        vc0.j(m53Var, "next");
        StringBuilder sb = new StringBuilder();
        mr mrVar = mz3.a;
        xe3 xe3Var = rp3Var.a;
        int i = xe3Var == null ? -1 : lg.a[xe3Var.ordinal()];
        if (i == -1) {
            str = "unknown";
        } else if (i == 1) {
            str = "unary";
        } else if (i == 2) {
            str = "bidi_streaming";
        } else if (i == 3) {
            str = "client_streaming";
        } else if (i != 4) {
            if (i != 5) {
                throw new vh3();
            }
            str = "unknown";
        } else {
            str = "server_streaming";
        }
        sb.append(str);
        sb.append(JwtParser.SEPARATOR_CHAR);
        String str2 = rp3Var.c;
        if (str2 != null) {
            strReplace = str2.replace(JwtParser.SEPARATOR_CHAR, '_');
            vc0.i(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
        } else {
            strReplace = "_";
        }
        sb.append(strReplace);
        sb.append(JwtParser.SEPARATOR_CHAR);
        String str3 = rp3Var.c;
        if (str3 != null) {
            String str4 = rp3Var.b;
            vc0.i(str4, "fullMethodName");
            strH = rn.h(str4, str3.concat(Constants.SEPARATOR), Utils.Str.EMPTY_STRING);
        } else {
            strH = rp3Var.b;
            vc0.i(strH, "fullMethodName");
        }
        sb.append(strH);
        return new pc0(this, sb.toString(), m53Var.e(rp3Var, v41Var));
    }
}
