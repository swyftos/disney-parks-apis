package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.google.android.gms.internal.measurement.C1009u1;
import com.google.android.gms.internal.measurement.C1037y1;
import com.google.android.gms.internal.measurement.I5;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class D4 extends E4 {
    private final com.google.android.gms.internal.measurement.K0 g;
    final /* synthetic */ C1319b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    D4(C1319b c1319b, String str, int i, com.google.android.gms.internal.measurement.K0 k0) {
        super(str, i);
        this.h = c1319b;
        this.g = k0;
    }

    @Override // com.google.android.gms.measurement.internal.E4
    final int a() {
        return this.g.x();
    }

    @Override // com.google.android.gms.measurement.internal.E4
    final boolean b() {
        return this.g.J();
    }

    @Override // com.google.android.gms.measurement.internal.E4
    final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:107:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:108:0x030c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0312  */
    /* JADX WARN: Code duplicated, block: B:112:0x031a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0326  */
    /* JADX WARN: Code duplicated, block: B:121:0x0387 A[EDGE_INSN: B:121:0x0387->B:124:0x03df BREAK  A[LOOP:0: B:40:0x0120->B:45:0x0155]] */
    /* JADX WARN: Code duplicated, block: B:122:0x03b3 A[EDGE_INSN: B:122:0x03b3->B:124:0x03df BREAK  A[LOOP:0: B:40:0x0120->B:45:0x0155]] */
    /* JADX WARN: Code duplicated, block: B:157:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x03dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x029e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x03df A[EDGE_INSN: B:175:0x03df->B:124:0x03df BREAK  A[LOOP:0: B:40:0x0120->B:45:0x0155], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x03df A[EDGE_INSN: B:177:0x03df->B:124:0x03df BREAK  A[LOOP:0: B:40:0x0120->B:45:0x0155], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x02a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x035b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0330 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x03df A[EDGE_INSN: B:186:0x03df->B:124:0x03df BREAK  A[LOOP:0: B:40:0x0120->B:45:0x0155], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0113  */
    /* JADX WARN: Code duplicated, block: B:42:0x0126  */
    /* JADX WARN: Code duplicated, block: B:45:0x0155 A[LOOP:0: B:40:0x0120->B:45:0x0155, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0170  */
    /* JADX WARN: Code duplicated, block: B:55:0x0190  */
    /* JADX WARN: Code duplicated, block: B:56:0x0199  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x020b  */
    /* JADX WARN: Code duplicated, block: B:77:0x021f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0249  */
    /* JADX WARN: Code duplicated, block: B:86:0x0282  */
    /* JADX WARN: Code duplicated, block: B:89:0x0294  */
    /* JADX WARN: Code duplicated, block: B:97:0x02d3  */
    /* JADX WARN: Multi-variable type inference failed */
    final boolean k(Long l, Long l2, C1009u1 c1009u1, long j, r rVar, boolean z) {
        HashSet hashSet;
        Iterator it;
        S.a aVar;
        Iterator it2;
        Iterator it3;
        com.google.android.gms.internal.measurement.M0 m0;
        boolean z2;
        String strA;
        Object obj;
        Boolean boolH;
        Boolean boolG;
        String str;
        Boolean boolI;
        C1037y1 c1037y1;
        Long lValueOf;
        Double dValueOf;
        com.google.android.gms.internal.measurement.M0 m1;
        I5.b();
        boolean zB = this.h.a.z().B(this.a, C1366j1.Y);
        long j2 = this.g.I() ? rVar.e : j;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (Log.isLoggable(this.h.a.b().C(), 2)) {
            this.h.a.b().v().d("Evaluating filter. audience, filter, event", Integer.valueOf(this.b), this.g.K() ? Integer.valueOf(this.g.x()) : null, this.h.a.D().d(this.g.C()));
            this.h.a.b().v().b("Filter definition", this.h.b.g0().E(this.g));
        }
        if (!this.g.K() || this.g.x() > 256) {
            this.h.a.b().w().c("Invalid event filter ID. appId, id", C1410s1.z(this.a), String.valueOf(this.g.K() ? Integer.valueOf(this.g.x()) : null));
            return false;
        }
        Object[] objArr = this.g.G() || this.g.H() || this.g.I();
        if (z && objArr != true) {
            this.h.a.b().v().c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.b), this.g.K() ? Integer.valueOf(this.g.x()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.K0 k0 = this.g;
        String strD = c1009u1.D();
        if (!k0.J()) {
            hashSet = new HashSet();
            it = k0.D().iterator();
            while (true) {
                if (it.hasNext()) {
                    aVar = new S.a();
                    it2 = c1009u1.E().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = k0.D().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                m0 = (com.google.android.gms.internal.measurement.M0) it3.next();
                                if (m0.D() || !m0.C()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                strA = m0.A();
                                if (strA.isEmpty()) {
                                    obj = aVar.get(strA);
                                    if (obj instanceof Long) {
                                        if (obj instanceof Double) {
                                            if (obj instanceof String) {
                                                if (obj == null) {
                                                    this.h.a.b().w().c("Unknown param type. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                    break;
                                                }
                                                this.h.a.b().v().c("Missing param for filter. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (m0.G()) {
                                                if (m0.E()) {
                                                    this.h.a.b().w().c("No filter for String param. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                    break;
                                                }
                                                str = (String) obj;
                                                if (o4.N(str)) {
                                                    this.h.a.b().w().c("Invalid param value for number filter. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                    break;
                                                }
                                                boolI = E4.i(str, m0.y());
                                            } else {
                                                boolI = E4.f((String) obj, m0.z(), this.h.a.b());
                                            }
                                            if (boolI != null) {
                                                break;
                                            }
                                            if (boolI.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        } else {
                                            if (m0.E()) {
                                                this.h.a.b().w().c("No number filter for double param. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                break;
                                            }
                                            boolG = E4.g(((Double) obj).doubleValue(), m0.y());
                                            if (boolG != null) {
                                                break;
                                            }
                                            if (boolG.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (m0.E()) {
                                            this.h.a.b().w().c("No number filter for long param. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                            break;
                                        }
                                        boolH = E4.h(((Long) obj).longValue(), m0.y());
                                        if (boolH != null) {
                                            break;
                                        }
                                        if (boolH.booleanValue() == z2) {
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                    }
                                } else {
                                    this.h.a.b().w().b("Event has empty param name. event", this.h.a.D().d(strD));
                                    break;
                                }
                            }
                        } else {
                            c1037y1 = (C1037y1) it2.next();
                            if (!hashSet.contains(c1037y1.C())) {
                                if (c1037y1.V()) {
                                    if (c1037y1.S()) {
                                        if (c1037y1.X()) {
                                            this.h.a.b().w().c("Unknown value for param. event, param", this.h.a.D().d(strD), this.h.a.D().e(c1037y1.C()));
                                            break;
                                        }
                                        aVar.put(c1037y1.C(), c1037y1.D());
                                    } else {
                                        String strC = c1037y1.C();
                                        if (c1037y1.S()) {
                                            dValueOf = Double.valueOf(c1037y1.w());
                                        } else {
                                            dValueOf = null;
                                        }
                                        aVar.put(strC, dValueOf);
                                    }
                                } else {
                                    String strC2 = c1037y1.C();
                                    if (c1037y1.V()) {
                                        lValueOf = Long.valueOf(c1037y1.z());
                                    } else {
                                        lValueOf = null;
                                    }
                                    aVar.put(strC2, lValueOf);
                                }
                            }
                        }
                    }
                } else {
                    m1 = (com.google.android.gms.internal.measurement.M0) it.next();
                    if (m1.A().isEmpty()) {
                        this.h.a.b().w().b("null or empty param name in filter. event", this.h.a.D().d(strD));
                        break;
                    }
                    hashSet.add(m1.A());
                }
            }
        } else {
            Boolean boolH2 = E4.h(j2, k0.B());
            if (boolH2 != null) {
                if (boolH2.booleanValue()) {
                    hashSet = new HashSet();
                    it = k0.D().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            aVar = new S.a();
                            it2 = c1009u1.E().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    it3 = k0.D().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        m0 = (com.google.android.gms.internal.measurement.M0) it3.next();
                                        if (m0.D()) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        strA = m0.A();
                                        if (strA.isEmpty()) {
                                            obj = aVar.get(strA);
                                            if (obj instanceof Long) {
                                                if (obj instanceof Double) {
                                                    if (obj instanceof String) {
                                                        if (obj == null) {
                                                            this.h.a.b().w().c("Unknown param type. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                            break;
                                                        }
                                                        this.h.a.b().v().c("Missing param for filter. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    if (m0.G()) {
                                                        if (m0.E()) {
                                                            this.h.a.b().w().c("No filter for String param. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                            break;
                                                        }
                                                        str = (String) obj;
                                                        if (o4.N(str)) {
                                                            this.h.a.b().w().c("Invalid param value for number filter. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                            break;
                                                        }
                                                        boolI = E4.i(str, m0.y());
                                                    } else {
                                                        boolI = E4.f((String) obj, m0.z(), this.h.a.b());
                                                    }
                                                    if (boolI != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolI.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else if (m0.E()) {
                                                    boolG = E4.g(((Double) obj).doubleValue(), m0.y());
                                                    if (boolG != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolG.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else {
                                                    this.h.a.b().w().c("No number filter for double param. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                    break;
                                                }
                                            } else if (m0.E()) {
                                                boolH = E4.h(((Long) obj).longValue(), m0.y());
                                                if (boolH != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolH.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            } else {
                                                this.h.a.b().w().c("No number filter for long param. event, param", this.h.a.D().d(strD), this.h.a.D().e(strA));
                                                break;
                                            }
                                        } else {
                                            this.h.a.b().w().b("Event has empty param name. event", this.h.a.D().d(strD));
                                            break;
                                        }
                                    }
                                } else {
                                    c1037y1 = (C1037y1) it2.next();
                                    if (!hashSet.contains(c1037y1.C())) {
                                        if (c1037y1.V()) {
                                            if (c1037y1.S()) {
                                                if (c1037y1.X()) {
                                                    this.h.a.b().w().c("Unknown value for param. event, param", this.h.a.D().d(strD), this.h.a.D().e(c1037y1.C()));
                                                    break;
                                                }
                                                aVar.put(c1037y1.C(), c1037y1.D());
                                            } else {
                                                String strC3 = c1037y1.C();
                                                if (c1037y1.S()) {
                                                    dValueOf = Double.valueOf(c1037y1.w());
                                                } else {
                                                    dValueOf = null;
                                                }
                                                aVar.put(strC3, dValueOf);
                                            }
                                        } else {
                                            String strC4 = c1037y1.C();
                                            if (c1037y1.V()) {
                                                lValueOf = Long.valueOf(c1037y1.z());
                                            } else {
                                                lValueOf = null;
                                            }
                                            aVar.put(strC4, lValueOf);
                                        }
                                    }
                                }
                            }
                        } else {
                            m1 = (com.google.android.gms.internal.measurement.M0) it.next();
                            if (m1.A().isEmpty()) {
                                this.h.a.b().w().b("null or empty param name in filter. event", this.h.a.D().d(strD));
                                break;
                            }
                            hashSet.add(m1.A());
                        }
                    }
                } else {
                    bool = Boolean.FALSE;
                }
            }
        }
        this.h.a.b().v().b("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.d = bool2;
        if (objArr != false && c1009u1.S()) {
            Long lValueOf2 = Long.valueOf(c1009u1.z());
            if (this.g.H()) {
                if (zB && this.g.J()) {
                    lValueOf2 = l;
                }
                this.f = lValueOf2;
            } else {
                if (zB && this.g.J()) {
                    lValueOf2 = l2;
                }
                this.e = lValueOf2;
            }
        }
        return true;
    }
}
