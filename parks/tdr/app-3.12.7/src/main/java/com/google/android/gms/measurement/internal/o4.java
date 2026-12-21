package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.C2652a6;
import com.google.android.gms.internal.measurement.C2653b;
import com.google.android.gms.internal.measurement.C2771q1;
import com.google.android.gms.internal.measurement.C2784s1;
import com.google.android.gms.internal.measurement.C2791t1;
import com.google.android.gms.internal.measurement.C2798u1;
import com.google.android.gms.internal.measurement.C2807v3;
import com.google.android.gms.internal.measurement.C2819x1;
import com.google.android.gms.internal.measurement.C2826y1;
import com.google.android.gms.internal.measurement.InterfaceC2746m4;
import com.google.android.gms.internal.measurement.n6;
import com.google.android.gms.internal.measurement.zzko;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class o4 extends AbstractC3113b4 {
    o4(m4 m4Var) {
        super(m4Var);
    }

    static InterfaceC2746m4 C(InterfaceC2746m4 interfaceC2746m4, byte[] bArr) throws zzko {
        C2807v3 c2807v3B = C2807v3.b();
        return c2807v3B != null ? interfaceC2746m4.S(bArr, c2807v3B) : interfaceC2746m4.R(bArr);
    }

    static List H(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = 0;
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = (i10 * 64) + i11;
                if (i12 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i12)) {
                    j10 |= 1 << i11;
                }
            }
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    static boolean L(List list, int i10) {
        if (i10 < list.size() * 64) {
            return ((1 << (i10 % 64)) & ((Long) list.get(i10 / 64)).longValue()) != 0;
        }
        return false;
    }

    static boolean N(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static final void P(C2791t1 c2791t1, String str, Object obj) {
        List listO = c2791t1.O();
        int i10 = 0;
        while (true) {
            if (i10 >= listO.size()) {
                i10 = -1;
                break;
            } else if (str.equals(((C2826y1) listO.get(i10)).C())) {
                break;
            } else {
                i10++;
            }
        }
        C2819x1 c2819x1A = C2826y1.A();
        c2819x1A.F(str);
        if (obj instanceof Long) {
            c2819x1A.E(((Long) obj).longValue());
        }
        if (i10 >= 0) {
            c2791t1.F(i10, c2819x1A);
        } else {
            c2791t1.z(c2819x1A);
        }
    }

    static final boolean m(C3212v c3212v, y4 y4Var) {
        C2608m.l(c3212v);
        C2608m.l(y4Var);
        return (TextUtils.isEmpty(y4Var.f30393b) && TextUtils.isEmpty(y4Var.f30408q)) ? false : true;
    }

    static final C2826y1 n(C2798u1 c2798u1, String str) {
        for (C2826y1 c2826y1 : c2798u1.E()) {
            if (c2826y1.C().equals(str)) {
                return c2826y1;
            }
        }
        return null;
    }

    static final Object o(C2798u1 c2798u1, String str) {
        C2826y1 c2826y1N = n(c2798u1, str);
        if (c2826y1N == null) {
            return null;
        }
        if (c2826y1N.X()) {
            return c2826y1N.D();
        }
        if (c2826y1N.V()) {
            return Long.valueOf(c2826y1N.z());
        }
        if (c2826y1N.Q()) {
            return Double.valueOf(c2826y1N.w());
        }
        if (c2826y1N.y() <= 0) {
            return null;
        }
        List<C2826y1> listE = c2826y1N.E();
        ArrayList arrayList = new ArrayList();
        for (C2826y1 c2826y1 : listE) {
            if (c2826y1 != null) {
                Bundle bundle = new Bundle();
                for (C2826y1 c2826y2 : c2826y1.E()) {
                    if (c2826y2.X()) {
                        bundle.putString(c2826y2.C(), c2826y2.D());
                    } else if (c2826y2.V()) {
                        bundle.putLong(c2826y2.C(), c2826y2.z());
                    } else if (c2826y2.Q()) {
                        bundle.putDouble(c2826y2.C(), c2826y2.w());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final void p(StringBuilder sb2, int i10, List list) {
        if (list == null) {
            return;
        }
        int i11 = i10 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2826y1 c2826y1 = (C2826y1) it.next();
            if (c2826y1 != null) {
                r(sb2, i11);
                sb2.append("param {\n");
                u(sb2, i11, "name", c2826y1.W() ? this.f30193a.D().e(c2826y1.C()) : null);
                u(sb2, i11, "string_value", c2826y1.X() ? c2826y1.D() : null);
                u(sb2, i11, "int_value", c2826y1.V() ? Long.valueOf(c2826y1.z()) : null);
                u(sb2, i11, "double_value", c2826y1.Q() ? Double.valueOf(c2826y1.w()) : null);
                if (c2826y1.y() > 0) {
                    p(sb2, i11, c2826y1.E());
                }
                r(sb2, i11);
                sb2.append("}\n");
            }
        }
    }

    private final void q(StringBuilder sb2, int i10, com.google.android.gms.internal.measurement.M0 m10) {
        String str;
        if (m10 == null) {
            return;
        }
        r(sb2, i10);
        sb2.append("filter {\n");
        if (m10.D()) {
            u(sb2, i10, "complement", Boolean.valueOf(m10.C()));
        }
        if (m10.F()) {
            u(sb2, i10, "param_name", this.f30193a.D().e(m10.A()));
        }
        if (m10.G()) {
            int i11 = i10 + 1;
            com.google.android.gms.internal.measurement.Y0 y0Z = m10.z();
            if (y0Z != null) {
                r(sb2, i11);
                sb2.append("string_filter {\n");
                if (y0Z.E()) {
                    switch (y0Z.F()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    u(sb2, i11, "match_type", str);
                }
                if (y0Z.D()) {
                    u(sb2, i11, "expression", y0Z.z());
                }
                if (y0Z.C()) {
                    u(sb2, i11, "case_sensitive", Boolean.valueOf(y0Z.B()));
                }
                if (y0Z.w() > 0) {
                    r(sb2, i10 + 2);
                    sb2.append("expression_list {\n");
                    for (String str2 : y0Z.A()) {
                        r(sb2, i10 + 3);
                        sb2.append(str2);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                r(sb2, i11);
                sb2.append("}\n");
            }
        }
        if (m10.E()) {
            v(sb2, i10 + 1, "number_filter", m10.y());
        }
        r(sb2, i10);
        sb2.append("}\n");
    }

    private static final void r(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    private static final String s(boolean z10, boolean z11, boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("Dynamic ");
        }
        if (z11) {
            sb2.append("Sequence ");
        }
        if (z12) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    private static final void t(StringBuilder sb2, int i10, String str, com.google.android.gms.internal.measurement.K1 k10) {
        if (k10 == null) {
            return;
        }
        r(sb2, 3);
        sb2.append(str);
        sb2.append(" {\n");
        if (k10.x() != 0) {
            r(sb2, 4);
            sb2.append("results: ");
            int i11 = 0;
            for (Long l10 : k10.G()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i11 = i12;
            }
            sb2.append('\n');
        }
        if (k10.z() != 0) {
            r(sb2, 4);
            sb2.append("status: ");
            int i13 = 0;
            for (Long l11 : k10.I()) {
                int i14 = i13 + 1;
                if (i13 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l11);
                i13 = i14;
            }
            sb2.append('\n');
        }
        if (k10.w() != 0) {
            r(sb2, 4);
            sb2.append("dynamic_filter_timestamps: {");
            int i15 = 0;
            for (C2784s1 c2784s1 : k10.F()) {
                int i16 = i15 + 1;
                if (i15 != 0) {
                    sb2.append(", ");
                }
                sb2.append(c2784s1.D() ? Integer.valueOf(c2784s1.w()) : null);
                sb2.append(":");
                sb2.append(c2784s1.C() ? Long.valueOf(c2784s1.x()) : null);
                i15 = i16;
            }
            sb2.append("}\n");
        }
        if (k10.y() != 0) {
            r(sb2, 4);
            sb2.append("sequence_filter_timestamps: {");
            int i17 = 0;
            for (com.google.android.gms.internal.measurement.M1 m10 : k10.H()) {
                int i18 = i17 + 1;
                if (i17 != 0) {
                    sb2.append(", ");
                }
                sb2.append(m10.E() ? Integer.valueOf(m10.x()) : null);
                sb2.append(": [");
                Iterator it = m10.B().iterator();
                int i19 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i20 = i19 + 1;
                    if (i19 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(jLongValue);
                    i19 = i20;
                }
                sb2.append("]");
                i17 = i18;
            }
            sb2.append("}\n");
        }
        r(sb2, 3);
        sb2.append("}\n");
    }

    private static final void u(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj == null) {
            return;
        }
        r(sb2, i10 + 1);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    private static final void v(StringBuilder sb2, int i10, String str, com.google.android.gms.internal.measurement.R0 r10) {
        String str2;
        if (r10 == null) {
            return;
        }
        r(sb2, i10);
        sb2.append(str);
        sb2.append(" {\n");
        if (r10.C()) {
            int iH = r10.H();
            if (iH == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iH == 2) {
                str2 = "LESS_THAN";
            } else if (iH != 3) {
                str2 = iH != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            u(sb2, i10, "comparison_type", str2);
        }
        if (r10.E()) {
            u(sb2, i10, "match_as_float", Boolean.valueOf(r10.B()));
        }
        if (r10.D()) {
            u(sb2, i10, "comparison_value", r10.y());
        }
        if (r10.G()) {
            u(sb2, i10, "min_comparison_value", r10.A());
        }
        if (r10.F()) {
            u(sb2, i10, "max_comparison_value", r10.z());
        }
        r(sb2, i10);
        sb2.append("}\n");
    }

    static int w(com.google.android.gms.internal.measurement.E1 e10, String str) {
        if (e10 != null) {
            for (int i10 = 0; i10 < e10.x0(); i10++) {
                if (str.equals(e10.r0(i10).B())) {
                    return i10;
                }
            }
        }
        return -1;
    }

    final C3212v A(C2653b c2653b) {
        Object obj;
        Bundle bundleY = y(c2653b.e(), true);
        String string = (!bundleY.containsKey("_o") || (obj = bundleY.get("_o")) == null) ? "app" : obj.toString();
        String strB = S4.o.b(c2653b.d());
        if (strB == null) {
            strB = c2653b.d();
        }
        return new C3212v(strB, new C3202t(bundleY), string, c2653b.a());
    }

    final C2798u1 B(C3188q c3188q) {
        C2791t1 c2791t1A = C2798u1.A();
        c2791t1A.J(c3188q.f30223e);
        C3197s c3197s = new C3197s(c3188q.f30224f);
        while (c3197s.hasNext()) {
            String next = c3197s.next();
            C2819x1 c2819x1A = C2826y1.A();
            c2819x1A.F(next);
            Object objB0 = c3188q.f30224f.b0(next);
            C2608m.l(objB0);
            J(c2819x1A, objB0);
            c2791t1A.z(c2819x1A);
        }
        return (C2798u1) c2791t1A.s();
    }

    final String D(com.google.android.gms.internal.measurement.D1 d10) {
        if (d10 == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nbatch {\n");
        for (com.google.android.gms.internal.measurement.F1 f10 : d10.z()) {
            if (f10 != null) {
                r(sb2, 1);
                sb2.append("bundle {\n");
                if (f10.n1()) {
                    u(sb2, 1, "protocol_version", Integer.valueOf(f10.w1()));
                }
                n6.b();
                if (this.f30193a.z().B(null, C3155j1.f29992A0) && f10.q1()) {
                    u(sb2, 1, "session_stitching_token", f10.G());
                }
                u(sb2, 1, "platform", f10.E());
                if (f10.j1()) {
                    u(sb2, 1, "gmp_version", Long.valueOf(f10.E1()));
                }
                if (f10.u1()) {
                    u(sb2, 1, "uploading_gmp_version", Long.valueOf(f10.J1()));
                }
                if (f10.h1()) {
                    u(sb2, 1, "dynamite_version", Long.valueOf(f10.C1()));
                }
                if (f10.e1()) {
                    u(sb2, 1, "config_version", Long.valueOf(f10.A1()));
                }
                u(sb2, 1, "gmp_app_id", f10.B());
                u(sb2, 1, "admob_app_id", f10.O1());
                u(sb2, 1, "app_id", f10.P1());
                u(sb2, 1, "app_version", f10.w());
                if (f10.z0()) {
                    u(sb2, 1, "app_version_major", Integer.valueOf(f10.a0()));
                }
                u(sb2, 1, "firebase_instance_id", f10.A());
                if (f10.g1()) {
                    u(sb2, 1, "dev_cert_hash", Long.valueOf(f10.B1()));
                }
                u(sb2, 1, "app_store", f10.R1());
                if (f10.t1()) {
                    u(sb2, 1, "upload_timestamp_millis", Long.valueOf(f10.I1()));
                }
                if (f10.r1()) {
                    u(sb2, 1, "start_timestamp_millis", Long.valueOf(f10.H1()));
                }
                if (f10.i1()) {
                    u(sb2, 1, "end_timestamp_millis", Long.valueOf(f10.D1()));
                }
                if (f10.m1()) {
                    u(sb2, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(f10.G1()));
                }
                if (f10.l1()) {
                    u(sb2, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(f10.F1()));
                }
                u(sb2, 1, "app_instance_id", f10.Q1());
                u(sb2, 1, "resettable_device_id", f10.F());
                u(sb2, 1, "ds_id", f10.z());
                if (f10.k1()) {
                    u(sb2, 1, "limited_ad_tracking", Boolean.valueOf(f10.x0()));
                }
                u(sb2, 1, "os_version", f10.D());
                u(sb2, 1, "device_model", f10.y());
                u(sb2, 1, "user_default_language", f10.H());
                if (f10.s1()) {
                    u(sb2, 1, "time_zone_offset_minutes", Integer.valueOf(f10.y1()));
                }
                if (f10.A0()) {
                    u(sb2, 1, "bundle_sequential_index", Integer.valueOf(f10.b1()));
                }
                if (f10.p1()) {
                    u(sb2, 1, "service_upload", Boolean.valueOf(f10.y0()));
                }
                u(sb2, 1, "health_monitor", f10.C());
                if (f10.o1()) {
                    u(sb2, 1, "retry_counter", Integer.valueOf(f10.x1()));
                }
                if (f10.f1()) {
                    u(sb2, 1, "consent_signals", f10.x());
                }
                List<com.google.android.gms.internal.measurement.O1> listL = f10.L();
                if (listL != null) {
                    for (com.google.android.gms.internal.measurement.O1 o10 : listL) {
                        if (o10 != null) {
                            r(sb2, 2);
                            sb2.append("user_property {\n");
                            u(sb2, 2, "set_timestamp_millis", o10.O() ? Long.valueOf(o10.y()) : null);
                            u(sb2, 2, "name", this.f30193a.D().f(o10.B()));
                            u(sb2, 2, "string_value", o10.C());
                            u(sb2, 2, "int_value", o10.N() ? Long.valueOf(o10.x()) : null);
                            u(sb2, 2, "double_value", o10.M() ? Double.valueOf(o10.w()) : null);
                            r(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<C2771q1> listI = f10.I();
                if (listI != null) {
                    for (C2771q1 c2771q1 : listI) {
                        if (c2771q1 != null) {
                            r(sb2, 2);
                            sb2.append("audience_membership {\n");
                            if (c2771q1.G()) {
                                u(sb2, 2, "audience_id", Integer.valueOf(c2771q1.w()));
                            }
                            if (c2771q1.H()) {
                                u(sb2, 2, "new_audience", Boolean.valueOf(c2771q1.F()));
                            }
                            t(sb2, 2, "current_data", c2771q1.z());
                            if (c2771q1.I()) {
                                t(sb2, 2, "previous_data", c2771q1.A());
                            }
                            r(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<C2798u1> listJ = f10.J();
                if (listJ != null) {
                    for (C2798u1 c2798u1 : listJ) {
                        if (c2798u1 != null) {
                            r(sb2, 2);
                            sb2.append("event {\n");
                            u(sb2, 2, "name", this.f30193a.D().d(c2798u1.D()));
                            if (c2798u1.Q()) {
                                u(sb2, 2, "timestamp_millis", Long.valueOf(c2798u1.z()));
                            }
                            if (c2798u1.P()) {
                                u(sb2, 2, "previous_timestamp_millis", Long.valueOf(c2798u1.y()));
                            }
                            if (c2798u1.O()) {
                                u(sb2, 2, "count", Integer.valueOf(c2798u1.w()));
                            }
                            if (c2798u1.x() != 0) {
                                p(sb2, 2, c2798u1.E());
                            }
                            r(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                r(sb2, 1);
                sb2.append("}\n");
            }
        }
        sb2.append("}\n");
        return sb2.toString();
    }

    final String E(com.google.android.gms.internal.measurement.K0 k10) {
        if (k10 == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nevent_filter {\n");
        if (k10.L()) {
            u(sb2, 0, "filter_id", Integer.valueOf(k10.x()));
        }
        u(sb2, 0, "event_name", this.f30193a.D().d(k10.C()));
        String strS = s(k10.G(), k10.H(), k10.I());
        if (!strS.isEmpty()) {
            u(sb2, 0, "filter_type", strS);
        }
        if (k10.J()) {
            v(sb2, 1, "event_count_filter", k10.B());
        }
        if (k10.w() > 0) {
            sb2.append("  filters {\n");
            Iterator it = k10.D().iterator();
            while (it.hasNext()) {
                q(sb2, 2, (com.google.android.gms.internal.measurement.M0) it.next());
            }
        }
        r(sb2, 1);
        sb2.append("}\n}\n");
        return sb2.toString();
    }

    final String F(com.google.android.gms.internal.measurement.T0 t10) {
        if (t10 == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nproperty_filter {\n");
        if (t10.F()) {
            u(sb2, 0, "filter_id", Integer.valueOf(t10.w()));
        }
        u(sb2, 0, "property_name", this.f30193a.D().f(t10.A()));
        String strS = s(t10.C(), t10.D(), t10.E());
        if (!strS.isEmpty()) {
            u(sb2, 0, "filter_type", strS);
        }
        q(sb2, 1, t10.x());
        sb2.append("}\n");
        return sb2.toString();
    }

    final List G(List list, List list2) {
        int i10;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f30193a.b().w().b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.f30193a.b().w().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i11 = size2;
            i10 = size;
            size = i11;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i10);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Code duplicated, block: B:42:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x000d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x000d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x005b, please report this as an issue */
    final Map I(Bundle bundle, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i10;
        Object obj;
        int i11;
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj2 = bundle.get(str);
            C2652a6.b();
            if (this.f30193a.z().B(null, C3155j1.f30048k0)) {
                if ((obj2 instanceof Parcelable[]) || (obj2 instanceof ArrayList) || (obj2 instanceof Bundle)) {
                    if (z10) {
                        arrayList = new ArrayList();
                        if (obj2 instanceof Parcelable[]) {
                            for (Parcelable parcelable : (Parcelable[]) obj2) {
                                if (parcelable instanceof Bundle) {
                                    arrayList.add(I((Bundle) parcelable, false));
                                }
                            }
                        } else if (obj2 instanceof ArrayList) {
                            arrayList2 = (ArrayList) obj2;
                            size = arrayList2.size();
                            for (i10 = 0; i10 < size; i10++) {
                                obj = arrayList2.get(i10);
                                if (obj instanceof Bundle) {
                                    arrayList.add(I((Bundle) obj, false));
                                }
                            }
                        } else if (obj2 instanceof Bundle) {
                            arrayList.add(I((Bundle) obj2, false));
                        }
                        map.put(str, arrayList);
                    }
                } else if (obj2 != null) {
                    map.put(str, obj2);
                }
            } else if ((obj2 instanceof Bundle[]) || (obj2 instanceof ArrayList) || (obj2 instanceof Bundle)) {
                if (z10) {
                    arrayList = new ArrayList();
                    if (obj2 instanceof Parcelable[]) {
                        while (i11 < r5) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(I((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj2 instanceof ArrayList) {
                        arrayList2 = (ArrayList) obj2;
                        size = arrayList2.size();
                        while (i10 < size) {
                            obj = arrayList2.get(i10);
                            if (obj instanceof Bundle) {
                                arrayList.add(I((Bundle) obj, false));
                            }
                        }
                    } else if (obj2 instanceof Bundle) {
                        arrayList.add(I((Bundle) obj2, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj2 != null) {
                map.put(str, obj2);
            }
        }
        return map;
    }

    final void J(C2819x1 c2819x1, Object obj) {
        C2608m.l(obj);
        c2819x1.B();
        c2819x1.z();
        c2819x1.y();
        c2819x1.A();
        if (obj instanceof String) {
            c2819x1.G((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c2819x1.E(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            c2819x1.C(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.f30193a.b().r().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                C2819x1 c2819x1A = C2826y1.A();
                for (String str : bundle.keySet()) {
                    C2819x1 c2819x1A2 = C2826y1.A();
                    c2819x1A2.F(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        c2819x1A2.E(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        c2819x1A2.G((String) obj2);
                    } else if (obj2 instanceof Double) {
                        c2819x1A2.C(((Double) obj2).doubleValue());
                    }
                    c2819x1A.x(c2819x1A2);
                }
                if (c2819x1A.v() > 0) {
                    arrayList.add((C2826y1) c2819x1A.s());
                }
            }
        }
        c2819x1.w(arrayList);
    }

    final void K(com.google.android.gms.internal.measurement.N1 n10, Object obj) {
        C2608m.l(obj);
        n10.x();
        n10.w();
        n10.v();
        if (obj instanceof String) {
            n10.C((String) obj);
            return;
        }
        if (obj instanceof Long) {
            n10.z(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            n10.y(((Double) obj).doubleValue());
        } else {
            this.f30193a.b().r().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final boolean M(long j10, long j11) {
        return j10 == 0 || j11 <= 0 || Math.abs(this.f30193a.c().a() - j10) > j11;
    }

    final byte[] O(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            this.f30193a.b().r().b("Failed to gzip content", e10);
            throw e10;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3113b4
    protected final boolean l() {
        return false;
    }

    final long x(byte[] bArr) {
        C2608m.l(bArr);
        this.f30193a.N().h();
        MessageDigest messageDigestT = t4.t();
        if (messageDigestT != null) {
            return t4.q0(messageDigestT.digest(bArr));
        }
        this.f30193a.b().r().a("Failed to get MD5");
        return 0L;
    }

    final Bundle y(Map map, boolean z10) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z10) {
                C2652a6.b();
                if (this.f30193a.z().B(null, C3155j1.f30048k0)) {
                    ArrayList arrayList = (ArrayList) obj;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        arrayList2.add(y((Map) arrayList.get(i10), false));
                    }
                    bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
                } else {
                    ArrayList arrayList3 = (ArrayList) obj;
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    int size2 = arrayList3.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        arrayList4.add(y((Map) arrayList3.get(i11), false));
                    }
                    bundle.putParcelableArrayList(str, arrayList4);
                }
            }
        }
        return bundle;
    }

    final Parcelable z(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            this.f30193a.b().r().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }
}
