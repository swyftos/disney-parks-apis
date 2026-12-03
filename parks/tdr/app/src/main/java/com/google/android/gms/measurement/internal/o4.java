package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.C0863a6;
import com.google.android.gms.internal.measurement.C0864b;
import com.google.android.gms.internal.measurement.C0982q1;
import com.google.android.gms.internal.measurement.C0995s1;
import com.google.android.gms.internal.measurement.C1002t1;
import com.google.android.gms.internal.measurement.C1009u1;
import com.google.android.gms.internal.measurement.C1018v3;
import com.google.android.gms.internal.measurement.C1030x1;
import com.google.android.gms.internal.measurement.C1037y1;
import com.google.android.gms.internal.measurement.InterfaceC0957m4;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class o4 extends AbstractC1324b4 {
    o4(m4 m4Var) {
        super(m4Var);
    }

    static InterfaceC0957m4 C(InterfaceC0957m4 interfaceC0957m4, byte[] bArr) throws zzko {
        C1018v3 c1018v3B = C1018v3.b();
        return c1018v3B != null ? interfaceC0957m4.R(bArr, c1018v3B) : interfaceC0957m4.Q(bArr);
    }

    static List H(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    static boolean L(List list, int i) {
        if (i < list.size() * 64) {
            return ((1 << (i % 64)) & ((Long) list.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    static boolean N(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static final void P(C1002t1 c1002t1, String str, Object obj) {
        List listM = c1002t1.M();
        int i = 0;
        while (true) {
            if (i >= listM.size()) {
                i = -1;
                break;
            } else if (str.equals(((C1037y1) listM.get(i)).C())) {
                break;
            } else {
                i++;
            }
        }
        C1030x1 c1030x1A = C1037y1.A();
        c1030x1A.F(str);
        if (obj instanceof Long) {
            c1030x1A.D(((Long) obj).longValue());
        }
        if (i >= 0) {
            c1002t1.F(i, c1030x1A);
        } else {
            c1002t1.z(c1030x1A);
        }
    }

    static final boolean m(C1423v c1423v, y4 y4Var) {
        C0819m.l(c1423v);
        C0819m.l(y4Var);
        return (TextUtils.isEmpty(y4Var.b) && TextUtils.isEmpty(y4Var.q)) ? false : true;
    }

    static final C1037y1 n(C1009u1 c1009u1, String str) {
        for (C1037y1 c1037y1 : c1009u1.E()) {
            if (c1037y1.C().equals(str)) {
                return c1037y1;
            }
        }
        return null;
    }

    static final Object o(C1009u1 c1009u1, String str) {
        C1037y1 c1037y1N = n(c1009u1, str);
        if (c1037y1N == null) {
            return null;
        }
        if (c1037y1N.X()) {
            return c1037y1N.D();
        }
        if (c1037y1N.V()) {
            return Long.valueOf(c1037y1N.z());
        }
        if (c1037y1N.S()) {
            return Double.valueOf(c1037y1N.w());
        }
        if (c1037y1N.y() <= 0) {
            return null;
        }
        List<C1037y1> listE = c1037y1N.E();
        ArrayList arrayList = new ArrayList();
        for (C1037y1 c1037y1 : listE) {
            if (c1037y1 != null) {
                Bundle bundle = new Bundle();
                for (C1037y1 c1037y2 : c1037y1.E()) {
                    if (c1037y2.X()) {
                        bundle.putString(c1037y2.C(), c1037y2.D());
                    } else if (c1037y2.V()) {
                        bundle.putLong(c1037y2.C(), c1037y2.z());
                    } else if (c1037y2.S()) {
                        bundle.putDouble(c1037y2.C(), c1037y2.w());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final void p(StringBuilder sb, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1037y1 c1037y1 = (C1037y1) it.next();
            if (c1037y1 != null) {
                r(sb, i2);
                sb.append("param {\n");
                u(sb, i2, "name", c1037y1.W() ? this.a.D().e(c1037y1.C()) : null);
                u(sb, i2, "string_value", c1037y1.X() ? c1037y1.D() : null);
                u(sb, i2, "int_value", c1037y1.V() ? Long.valueOf(c1037y1.z()) : null);
                u(sb, i2, "double_value", c1037y1.S() ? Double.valueOf(c1037y1.w()) : null);
                if (c1037y1.y() > 0) {
                    p(sb, i2, c1037y1.E());
                }
                r(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private final void q(StringBuilder sb, int i, com.google.android.gms.internal.measurement.M0 m0) {
        String str;
        if (m0 == null) {
            return;
        }
        r(sb, i);
        sb.append("filter {\n");
        if (m0.D()) {
            u(sb, i, "complement", Boolean.valueOf(m0.C()));
        }
        if (m0.F()) {
            u(sb, i, "param_name", this.a.D().e(m0.A()));
        }
        if (m0.G()) {
            int i2 = i + 1;
            com.google.android.gms.internal.measurement.Y0 y0Z = m0.z();
            if (y0Z != null) {
                r(sb, i2);
                sb.append("string_filter {\n");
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
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    u(sb, i2, "match_type", str);
                }
                if (y0Z.D()) {
                    u(sb, i2, "expression", y0Z.z());
                }
                if (y0Z.C()) {
                    u(sb, i2, "case_sensitive", Boolean.valueOf(y0Z.B()));
                }
                if (y0Z.w() > 0) {
                    r(sb, i + 2);
                    sb.append("expression_list {\n");
                    for (String str2 : y0Z.A()) {
                        r(sb, i + 3);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                r(sb, i2);
                sb.append("}\n");
            }
        }
        if (m0.E()) {
            v(sb, i + 1, "number_filter", m0.y());
        }
        r(sb, i);
        sb.append("}\n");
    }

    private static final void r(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    private static final String s(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    private static final void t(StringBuilder sb, int i, String str, com.google.android.gms.internal.measurement.K1 k1) {
        if (k1 == null) {
            return;
        }
        r(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (k1.x() != 0) {
            r(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : k1.G()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (k1.z() != 0) {
            r(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : k1.I()) {
                int i9 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i9;
            }
            sb.append('\n');
        }
        if (k1.w() != 0) {
            r(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i10 = 0;
            for (C0995s1 c0995s1 : k1.F()) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb.append(", ");
                }
                sb.append(c0995s1.D() ? Integer.valueOf(c0995s1.w()) : null);
                sb.append(":");
                sb.append(c0995s1.C() ? Long.valueOf(c0995s1.x()) : null);
                i10 = i11;
            }
            sb.append("}\n");
        }
        if (k1.y() != 0) {
            r(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i12 = 0;
            for (com.google.android.gms.internal.measurement.M1 m1 : k1.H()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb.append(", ");
                }
                sb.append(m1.E() ? Integer.valueOf(m1.x()) : null);
                sb.append(": [");
                Iterator it = m1.B().iterator();
                int i14 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i15 = i14 + 1;
                    if (i14 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i14 = i15;
                }
                sb.append("]");
                i12 = i13;
            }
            sb.append("}\n");
        }
        r(sb, 3);
        sb.append("}\n");
    }

    private static final void u(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        r(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private static final void v(StringBuilder sb, int i, String str, com.google.android.gms.internal.measurement.R0 r0) {
        String str2;
        if (r0 == null) {
            return;
        }
        r(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (r0.C()) {
            int iH = r0.H();
            if (iH == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iH == 2) {
                str2 = "LESS_THAN";
            } else if (iH != 3) {
                str2 = iH != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            u(sb, i, "comparison_type", str2);
        }
        if (r0.E()) {
            u(sb, i, "match_as_float", Boolean.valueOf(r0.B()));
        }
        if (r0.D()) {
            u(sb, i, "comparison_value", r0.y());
        }
        if (r0.G()) {
            u(sb, i, "min_comparison_value", r0.A());
        }
        if (r0.F()) {
            u(sb, i, "max_comparison_value", r0.z());
        }
        r(sb, i);
        sb.append("}\n");
    }

    static int w(com.google.android.gms.internal.measurement.E1 e1, String str) {
        if (e1 != null) {
            for (int i = 0; i < e1.x0(); i++) {
                if (str.equals(e1.r0(i).B())) {
                    return i;
                }
            }
        }
        return -1;
    }

    final C1423v A(C0864b c0864b) {
        Object obj;
        Bundle bundleY = y(c0864b.e(), true);
        String string = (!bundleY.containsKey("_o") || (obj = bundleY.get("_o")) == null) ? "app" : obj.toString();
        String strB = T4.o.b(c0864b.d());
        if (strB == null) {
            strB = c0864b.d();
        }
        return new C1423v(strB, new C1413t(bundleY), string, c0864b.a());
    }

    final C1009u1 B(C1399q c1399q) {
        C1002t1 c1002t1A = C1009u1.A();
        c1002t1A.I(c1399q.e);
        C1408s c1408s = new C1408s(c1399q.f);
        while (c1408s.hasNext()) {
            String next = c1408s.next();
            C1030x1 c1030x1A = C1037y1.A();
            c1030x1A.F(next);
            Object objB0 = c1399q.f.b0(next);
            C0819m.l(objB0);
            J(c1030x1A, objB0);
            c1002t1A.z(c1030x1A);
        }
        return (C1009u1) c1002t1A.s();
    }

    final String D(com.google.android.gms.internal.measurement.D1 d1) {
        if (d1 == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (com.google.android.gms.internal.measurement.F1 f1 : d1.z()) {
            if (f1 != null) {
                r(sb, 1);
                sb.append("bundle {\n");
                if (f1.n1()) {
                    u(sb, 1, "protocol_version", Integer.valueOf(f1.w1()));
                }
                n6.b();
                if (this.a.z().B(null, C1366j1.A0) && f1.q1()) {
                    u(sb, 1, "session_stitching_token", f1.G());
                }
                u(sb, 1, "platform", f1.E());
                if (f1.j1()) {
                    u(sb, 1, "gmp_version", Long.valueOf(f1.E1()));
                }
                if (f1.u1()) {
                    u(sb, 1, "uploading_gmp_version", Long.valueOf(f1.J1()));
                }
                if (f1.h1()) {
                    u(sb, 1, "dynamite_version", Long.valueOf(f1.C1()));
                }
                if (f1.e1()) {
                    u(sb, 1, "config_version", Long.valueOf(f1.A1()));
                }
                u(sb, 1, "gmp_app_id", f1.B());
                u(sb, 1, "admob_app_id", f1.O1());
                u(sb, 1, "app_id", f1.P1());
                u(sb, 1, "app_version", f1.w());
                if (f1.z0()) {
                    u(sb, 1, "app_version_major", Integer.valueOf(f1.a0()));
                }
                u(sb, 1, "firebase_instance_id", f1.A());
                if (f1.g1()) {
                    u(sb, 1, "dev_cert_hash", Long.valueOf(f1.B1()));
                }
                u(sb, 1, "app_store", f1.R1());
                if (f1.t1()) {
                    u(sb, 1, "upload_timestamp_millis", Long.valueOf(f1.I1()));
                }
                if (f1.r1()) {
                    u(sb, 1, "start_timestamp_millis", Long.valueOf(f1.H1()));
                }
                if (f1.i1()) {
                    u(sb, 1, "end_timestamp_millis", Long.valueOf(f1.D1()));
                }
                if (f1.m1()) {
                    u(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(f1.G1()));
                }
                if (f1.l1()) {
                    u(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(f1.F1()));
                }
                u(sb, 1, "app_instance_id", f1.Q1());
                u(sb, 1, "resettable_device_id", f1.F());
                u(sb, 1, "ds_id", f1.z());
                if (f1.k1()) {
                    u(sb, 1, "limited_ad_tracking", Boolean.valueOf(f1.x0()));
                }
                u(sb, 1, "os_version", f1.D());
                u(sb, 1, "device_model", f1.y());
                u(sb, 1, "user_default_language", f1.H());
                if (f1.s1()) {
                    u(sb, 1, "time_zone_offset_minutes", Integer.valueOf(f1.y1()));
                }
                if (f1.A0()) {
                    u(sb, 1, "bundle_sequential_index", Integer.valueOf(f1.b1()));
                }
                if (f1.p1()) {
                    u(sb, 1, "service_upload", Boolean.valueOf(f1.y0()));
                }
                u(sb, 1, "health_monitor", f1.C());
                if (f1.o1()) {
                    u(sb, 1, "retry_counter", Integer.valueOf(f1.x1()));
                }
                if (f1.f1()) {
                    u(sb, 1, "consent_signals", f1.x());
                }
                List<com.google.android.gms.internal.measurement.O1> listK = f1.K();
                if (listK != null) {
                    for (com.google.android.gms.internal.measurement.O1 o1 : listK) {
                        if (o1 != null) {
                            r(sb, 2);
                            sb.append("user_property {\n");
                            u(sb, 2, "set_timestamp_millis", o1.N() ? Long.valueOf(o1.y()) : null);
                            u(sb, 2, "name", this.a.D().f(o1.B()));
                            u(sb, 2, "string_value", o1.C());
                            u(sb, 2, "int_value", o1.M() ? Long.valueOf(o1.x()) : null);
                            u(sb, 2, "double_value", o1.L() ? Double.valueOf(o1.w()) : null);
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<C0982q1> listI = f1.I();
                if (listI != null) {
                    for (C0982q1 c0982q1 : listI) {
                        if (c0982q1 != null) {
                            r(sb, 2);
                            sb.append("audience_membership {\n");
                            if (c0982q1.G()) {
                                u(sb, 2, "audience_id", Integer.valueOf(c0982q1.w()));
                            }
                            if (c0982q1.H()) {
                                u(sb, 2, "new_audience", Boolean.valueOf(c0982q1.F()));
                            }
                            t(sb, 2, "current_data", c0982q1.z());
                            if (c0982q1.I()) {
                                t(sb, 2, "previous_data", c0982q1.A());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<C1009u1> listJ = f1.J();
                if (listJ != null) {
                    for (C1009u1 c1009u1 : listJ) {
                        if (c1009u1 != null) {
                            r(sb, 2);
                            sb.append("event {\n");
                            u(sb, 2, "name", this.a.D().d(c1009u1.D()));
                            if (c1009u1.S()) {
                                u(sb, 2, "timestamp_millis", Long.valueOf(c1009u1.z()));
                            }
                            if (c1009u1.O()) {
                                u(sb, 2, "previous_timestamp_millis", Long.valueOf(c1009u1.y()));
                            }
                            if (c1009u1.N()) {
                                u(sb, 2, "count", Integer.valueOf(c1009u1.w()));
                            }
                            if (c1009u1.x() != 0) {
                                p(sb, 2, c1009u1.E());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                r(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    final String E(com.google.android.gms.internal.measurement.K0 k0) {
        if (k0 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (k0.K()) {
            u(sb, 0, "filter_id", Integer.valueOf(k0.x()));
        }
        u(sb, 0, "event_name", this.a.D().d(k0.C()));
        String strS = s(k0.G(), k0.H(), k0.I());
        if (!strS.isEmpty()) {
            u(sb, 0, "filter_type", strS);
        }
        if (k0.J()) {
            v(sb, 1, "event_count_filter", k0.B());
        }
        if (k0.w() > 0) {
            sb.append("  filters {\n");
            Iterator it = k0.D().iterator();
            while (it.hasNext()) {
                q(sb, 2, (com.google.android.gms.internal.measurement.M0) it.next());
            }
        }
        r(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    final String F(com.google.android.gms.internal.measurement.T0 t0) {
        if (t0 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (t0.F()) {
            u(sb, 0, "filter_id", Integer.valueOf(t0.w()));
        }
        u(sb, 0, "property_name", this.a.D().f(t0.A()));
        String strS = s(t0.C(), t0.D(), t0.E());
        if (!strS.isEmpty()) {
            u(sb, 0, "filter_type", strS);
        }
        q(sb, 1, t0.x());
        sb.append("}\n");
        return sb.toString();
    }

    final List G(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.a.b().w().b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.a.b().w().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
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
    final Map I(Bundle bundle, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i;
        Object obj;
        int i2;
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj2 = bundle.get(str);
            C0863a6.b();
            if (this.a.z().B(null, C1366j1.k0)) {
                if ((obj2 instanceof Parcelable[]) || (obj2 instanceof ArrayList) || (obj2 instanceof Bundle)) {
                    if (z) {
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
                            for (i = 0; i < size; i++) {
                                obj = arrayList2.get(i);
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
                if (z) {
                    arrayList = new ArrayList();
                    if (obj2 instanceof Parcelable[]) {
                        while (i2 < r5) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(I((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj2 instanceof ArrayList) {
                        arrayList2 = (ArrayList) obj2;
                        size = arrayList2.size();
                        while (i < size) {
                            obj = arrayList2.get(i);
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

    final void J(C1030x1 c1030x1, Object obj) {
        C0819m.l(obj);
        c1030x1.B();
        c1030x1.z();
        c1030x1.y();
        c1030x1.A();
        if (obj instanceof String) {
            c1030x1.H((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c1030x1.D(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            c1030x1.C(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.a.b().r().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                C1030x1 c1030x1A = C1037y1.A();
                for (String str : bundle.keySet()) {
                    C1030x1 c1030x1A2 = C1037y1.A();
                    c1030x1A2.F(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        c1030x1A2.D(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        c1030x1A2.H((String) obj2);
                    } else if (obj2 instanceof Double) {
                        c1030x1A2.C(((Double) obj2).doubleValue());
                    }
                    c1030x1A.x(c1030x1A2);
                }
                if (c1030x1A.v() > 0) {
                    arrayList.add((C1037y1) c1030x1A.s());
                }
            }
        }
        c1030x1.w(arrayList);
    }

    final void K(com.google.android.gms.internal.measurement.N1 n1, Object obj) {
        C0819m.l(obj);
        n1.x();
        n1.w();
        n1.v();
        if (obj instanceof String) {
            n1.C((String) obj);
            return;
        }
        if (obj instanceof Long) {
            n1.z(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            n1.y(((Double) obj).doubleValue());
        } else {
            this.a.b().r().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final boolean M(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(this.a.c().a() - j) > j2;
    }

    final byte[] O(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            this.a.b().r().b("Failed to gzip content", e);
            throw e;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1324b4
    protected final boolean l() {
        return false;
    }

    final long x(byte[] bArr) {
        C0819m.l(bArr);
        this.a.N().h();
        MessageDigest messageDigestT = t4.t();
        if (messageDigestT != null) {
            return t4.q0(messageDigestT.digest(bArr));
        }
        this.a.b().r().a("Failed to get MD5");
        return 0L;
    }

    final Bundle y(Map map, boolean z) {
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
            } else if (z) {
                C0863a6.b();
                if (this.a.z().B(null, C1366j1.k0)) {
                    ArrayList arrayList = (ArrayList) obj;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        arrayList2.add(y((Map) arrayList.get(i), false));
                    }
                    bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
                } else {
                    ArrayList arrayList3 = (ArrayList) obj;
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    int size2 = arrayList3.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        arrayList4.add(y((Map) arrayList3.get(i2), false));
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
            this.a.b().r().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }
}
