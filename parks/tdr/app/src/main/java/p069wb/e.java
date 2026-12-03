package p069wb;

import Eb.C0325d;
import Eb.g;
import Ua.s;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;
import p050qb.D;
import p050qb.h;
import p050qb.m;
import p050qb.n;
import p050qb.u;
import p050qb.v;
import p053rb.d;

/* JADX INFO: compiled from: HttpHeaders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u000b\u001a\u00020\n*\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a!\u0010\u001b\u001a\u00020\n*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\r*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!¨\u0006$"}, d2 = {"Lqb/u;", "", "headerName", "", "Lqb/h;", "a", "(Lqb/u;Ljava/lang/String;)Ljava/util/List;", "LEb/d;", "", "result", "Lza/G;", "c", "(LEb/d;Ljava/util/List;)V", "", "g", "(LEb/d;)Z", "", "prefix", "h", "(LEb/d;B)Z", "d", "(LEb/d;)Ljava/lang/String;", "e", "Lqb/n;", "Lqb/v;", "url", "headers", "f", "(Lqb/n;Lqb/v;Lqb/u;)V", "Lqb/D;", "b", "(Lqb/D;)Z", "LEb/g;", "LEb/g;", "QUOTED_STRING_DELIMITERS", "TOKEN_DELIMITERS", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e {
    private static final g a;
    private static final g b;

    static {
        g.Companion companion = g.INSTANCE;
        a = companion.c("\"\\");
        b = companion.c("\t ,=");
    }

    public static final List<h> a(u uVar, String headerName) {
        C1346t.f(uVar, "<this>");
        C1346t.f(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = uVar.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (s.z(headerName, uVar.d(i), true)) {
                try {
                    c(new C0325d().I(uVar.i(i)), arrayList);
                } catch (EOFException e) {
                    p080zb.h.INSTANCE.g().j("Unable to parse challenge", 5, e);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    public static final boolean b(D d) {
        C1346t.f(d, "<this>");
        if (C1346t.a(d.getRequest().getMethod(), "HEAD")) {
            return false;
        }
        int code = d.getCode();
        return (((code >= 100 && code < 200) || code == 204 || code == 304) && d.v(d) == -1 && !s.z("chunked", D.P(d, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x007b A[EDGE_INSN: B:59:0x007b->B:28:0x007b BREAK  A[LOOP:2: B:22:0x0068->B:49:0x00bb], SYNTHETIC] */
    private static final void c(C0325d c0325d, List<h> list) throws EOFException {
        String strE;
        while (true) {
            String strE2 = null;
            while (true) {
                if (strE2 == null) {
                    g(c0325d);
                    strE2 = e(c0325d);
                    if (strE2 == null) {
                        return;
                    }
                }
                boolean zG = g(c0325d);
                String strE3 = e(c0325d);
                if (strE3 == null) {
                    if (c0325d.r0()) {
                        list.add(new h(strE2, M.h()));
                        return;
                    }
                    return;
                }
                int iK = d.K(c0325d, (byte) 61);
                boolean zG2 = g(c0325d);
                if (zG || !(zG2 || c0325d.r0())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iK2 = iK + d.K(c0325d, (byte) 61);
                    while (true) {
                        if (strE3 == null) {
                            strE3 = e(c0325d);
                            if (g(c0325d)) {
                                break;
                            }
                            iK2 = d.K(c0325d, (byte) 61);
                            if (iK2 == 0) {
                                break;
                            }
                            if (iK2 <= 1 || g(c0325d)) {
                                return;
                            }
                            if (h(c0325d, (byte) 34)) {
                                strE = d(c0325d);
                            } else {
                                strE = e(c0325d);
                            }
                            if (strE != null || ((String) linkedHashMap.put(strE3, strE)) != null) {
                                return;
                            }
                            if (g(c0325d) && !c0325d.r0()) {
                                return;
                            } else {
                                strE3 = null;
                            }
                        } else {
                            if (iK2 == 0) {
                                break;
                                break;
                            }
                            if (iK2 <= 1) {
                                return;
                            }
                            if (h(c0325d, (byte) 34)) {
                                strE = d(c0325d);
                            } else {
                                strE = e(c0325d);
                            }
                            if (strE != null) {
                                return;
                            }
                            if (g(c0325d)) {
                            }
                            strE3 = null;
                        }
                    }
                    list.add(new h(strE2, linkedHashMap));
                    strE2 = strE3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, C1346t.n(strE3, s.D("=", iK)));
                    C1346t.e(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
                    list.add(new h(strE2, mapSingletonMap));
                }
            }
        }
    }

    private static final String d(C0325d c0325d) throws EOFException {
        if (c0325d.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C0325d c0325d2 = new C0325d();
        while (true) {
            long jS = c0325d.s(a);
            if (jS == -1) {
                return null;
            }
            if (c0325d.q0(jS) == 34) {
                c0325d2.R0(c0325d, jS);
                c0325d.readByte();
                return c0325d2.X0();
            }
            if (c0325d.getSize() == jS + 1) {
                return null;
            }
            c0325d2.R0(c0325d, jS);
            c0325d.readByte();
            c0325d2.R0(c0325d, 1L);
        }
    }

    private static final String e(C0325d c0325d) {
        long jS = c0325d.s(b);
        if (jS == -1) {
            jS = c0325d.getSize();
        }
        if (jS != 0) {
            return c0325d.Y0(jS);
        }
        return null;
    }

    public static final void f(n nVar, v url, u headers) {
        C1346t.f(nVar, "<this>");
        C1346t.f(url, "url");
        C1346t.f(headers, "headers");
        if (nVar == n.b) {
            return;
        }
        List<m> listE = m.INSTANCE.e(url, headers);
        if (listE.isEmpty()) {
            return;
        }
        nVar.b(url, listE);
    }

    private static final boolean g(C0325d c0325d) throws EOFException {
        boolean z = false;
        while (!c0325d.r0()) {
            byte bQ0 = c0325d.q0(0L);
            if (bQ0 == 44) {
                c0325d.readByte();
                z = true;
            } else {
                if (bQ0 != 32 && bQ0 != 9) {
                    break;
                }
                c0325d.readByte();
            }
        }
        return z;
    }

    private static final boolean h(C0325d c0325d, byte b2) {
        return !c0325d.r0() && c0325d.q0(0L) == b2;
    }
}
