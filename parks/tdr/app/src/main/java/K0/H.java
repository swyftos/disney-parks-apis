package K0;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: TrackSelectionParameters.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class H {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final H f1620C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @Deprecated
    public static final H f1621D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f1622E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f1623F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String f1624G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final String f1625H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final String f1626I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f1627J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final String f1628K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final String f1629L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final String f1630M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final String f1631N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final String f1632O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final String f1633P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final String f1634Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final String f1635R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final String f1636S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final String f1637T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final String f1638U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final String f1639V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final String f1640W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final String f1641X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final String f1642Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final String f1643Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String f1644a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f1645b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f1646c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String f1647d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f1648e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final String f1649f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f1650g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f1651h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f1652i0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final v5.u<F, G> f1653A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final v5.v<Integer> f1654B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v5.t<String> f1666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1667m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final v5.t<String> f1668n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1669o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1670p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1671q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final v5.t<String> f1672r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f1673s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final v5.t<String> f1674t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f1675u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f1676v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1677w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f1678x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f1679y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f1680z;

    /* JADX INFO: compiled from: TrackSelectionParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f1681d = new a().d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f1682e = N0.G.y0(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f1683f = N0.G.y0(2);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f1684g = N0.G.y0(3);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f1687c;

        /* JADX INFO: compiled from: TrackSelectionParameters.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f1688a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f1689b = false;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f1690c = false;

            public b d() {
                return new b(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f1685a == bVar.f1685a && this.f1686b == bVar.f1686b && this.f1687c == bVar.f1687c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f1685a + 31) * 31) + (this.f1686b ? 1 : 0)) * 31) + (this.f1687c ? 1 : 0);
        }

        private b(a aVar) {
            this.f1685a = aVar.f1688a;
            this.f1686b = aVar.f1689b;
            this.f1687c = aVar.f1690c;
        }
    }

    static {
        H hC = new c().C();
        f1620C = hC;
        f1621D = hC;
        f1622E = N0.G.y0(1);
        f1623F = N0.G.y0(2);
        f1624G = N0.G.y0(3);
        f1625H = N0.G.y0(4);
        f1626I = N0.G.y0(5);
        f1627J = N0.G.y0(6);
        f1628K = N0.G.y0(7);
        f1629L = N0.G.y0(8);
        f1630M = N0.G.y0(9);
        f1631N = N0.G.y0(10);
        f1632O = N0.G.y0(11);
        f1633P = N0.G.y0(12);
        f1634Q = N0.G.y0(13);
        f1635R = N0.G.y0(14);
        f1636S = N0.G.y0(15);
        f1637T = N0.G.y0(16);
        f1638U = N0.G.y0(17);
        f1639V = N0.G.y0(18);
        f1640W = N0.G.y0(19);
        f1641X = N0.G.y0(20);
        f1642Y = N0.G.y0(21);
        f1643Z = N0.G.y0(22);
        f1644a0 = N0.G.y0(23);
        f1645b0 = N0.G.y0(24);
        f1646c0 = N0.G.y0(25);
        f1647d0 = N0.G.y0(26);
        f1648e0 = N0.G.y0(27);
        f1649f0 = N0.G.y0(28);
        f1650g0 = N0.G.y0(29);
        f1651h0 = N0.G.y0(30);
        f1652i0 = N0.G.y0(31);
    }

    protected H(c cVar) {
        this.f1655a = cVar.f1693a;
        this.f1656b = cVar.f1694b;
        this.f1657c = cVar.f1695c;
        this.f1658d = cVar.f1696d;
        this.f1659e = cVar.f1697e;
        this.f1660f = cVar.f1698f;
        this.f1661g = cVar.f1699g;
        this.f1662h = cVar.f1700h;
        this.f1663i = cVar.f1701i;
        this.f1664j = cVar.f1702j;
        this.f1665k = cVar.f1703k;
        this.f1666l = cVar.f1704l;
        this.f1667m = cVar.f1705m;
        this.f1668n = cVar.f1706n;
        this.f1669o = cVar.f1707o;
        this.f1670p = cVar.f1708p;
        this.f1671q = cVar.f1709q;
        this.f1672r = cVar.f1710r;
        this.f1673s = cVar.f1711s;
        this.f1674t = cVar.f1712t;
        this.f1675u = cVar.f1713u;
        this.f1676v = cVar.f1714v;
        this.f1677w = cVar.f1715w;
        this.f1678x = cVar.f1716x;
        this.f1679y = cVar.f1717y;
        this.f1680z = cVar.f1718z;
        this.f1653A = v5.u.d(cVar.f1691A);
        this.f1654B = v5.v.u(cVar.f1692B);
    }

    public c a() {
        return new c(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            H h5 = (H) obj;
            if (this.f1655a == h5.f1655a && this.f1656b == h5.f1656b && this.f1657c == h5.f1657c && this.f1658d == h5.f1658d && this.f1659e == h5.f1659e && this.f1660f == h5.f1660f && this.f1661g == h5.f1661g && this.f1662h == h5.f1662h && this.f1665k == h5.f1665k && this.f1663i == h5.f1663i && this.f1664j == h5.f1664j && this.f1666l.equals(h5.f1666l) && this.f1667m == h5.f1667m && this.f1668n.equals(h5.f1668n) && this.f1669o == h5.f1669o && this.f1670p == h5.f1670p && this.f1671q == h5.f1671q && this.f1672r.equals(h5.f1672r) && this.f1673s.equals(h5.f1673s) && this.f1674t.equals(h5.f1674t) && this.f1675u == h5.f1675u && this.f1676v == h5.f1676v && this.f1677w == h5.f1677w && this.f1678x == h5.f1678x && this.f1679y == h5.f1679y && this.f1680z == h5.f1680z && this.f1653A.equals(h5.f1653A) && this.f1654B.equals(h5.f1654B)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((this.f1655a + 31) * 31) + this.f1656b) * 31) + this.f1657c) * 31) + this.f1658d) * 31) + this.f1659e) * 31) + this.f1660f) * 31) + this.f1661g) * 31) + this.f1662h) * 31) + (this.f1665k ? 1 : 0)) * 31) + this.f1663i) * 31) + this.f1664j) * 31) + this.f1666l.hashCode()) * 31) + this.f1667m) * 31) + this.f1668n.hashCode()) * 31) + this.f1669o) * 31) + this.f1670p) * 31) + this.f1671q) * 31) + this.f1672r.hashCode()) * 31) + this.f1673s.hashCode()) * 31) + this.f1674t.hashCode()) * 31) + this.f1675u) * 31) + this.f1676v) * 31) + (this.f1677w ? 1 : 0)) * 31) + (this.f1678x ? 1 : 0)) * 31) + (this.f1679y ? 1 : 0)) * 31) + (this.f1680z ? 1 : 0)) * 31) + this.f1653A.hashCode()) * 31) + this.f1654B.hashCode();
    }

    /* JADX INFO: compiled from: TrackSelectionParameters.java */
    public static class c {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private HashMap<F, G> f1691A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private HashSet<Integer> f1692B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1697e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f1698f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f1699g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f1700h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1701i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f1702j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f1703k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private v5.t<String> f1704l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1705m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private v5.t<String> f1706n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f1707o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f1708p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f1709q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private v5.t<String> f1710r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private b f1711s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private v5.t<String> f1712t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f1713u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f1714v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f1715w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f1716x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f1717y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f1718z;

        @Deprecated
        public c() {
            this.f1693a = Integer.MAX_VALUE;
            this.f1694b = Integer.MAX_VALUE;
            this.f1695c = Integer.MAX_VALUE;
            this.f1696d = Integer.MAX_VALUE;
            this.f1701i = Integer.MAX_VALUE;
            this.f1702j = Integer.MAX_VALUE;
            this.f1703k = true;
            this.f1704l = v5.t.z();
            this.f1705m = 0;
            this.f1706n = v5.t.z();
            this.f1707o = 0;
            this.f1708p = Integer.MAX_VALUE;
            this.f1709q = Integer.MAX_VALUE;
            this.f1710r = v5.t.z();
            this.f1711s = b.f1681d;
            this.f1712t = v5.t.z();
            this.f1713u = 0;
            this.f1714v = 0;
            this.f1715w = false;
            this.f1716x = false;
            this.f1717y = false;
            this.f1718z = false;
            this.f1691A = new HashMap<>();
            this.f1692B = new HashSet<>();
        }

        @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioLanguages", "preferredAudioMimeTypes", "audioOffloadPreferences", "preferredTextLanguages", "overrides", "disabledTrackTypes"})
        private void E(H h5) {
            this.f1693a = h5.f1655a;
            this.f1694b = h5.f1656b;
            this.f1695c = h5.f1657c;
            this.f1696d = h5.f1658d;
            this.f1697e = h5.f1659e;
            this.f1698f = h5.f1660f;
            this.f1699g = h5.f1661g;
            this.f1700h = h5.f1662h;
            this.f1701i = h5.f1663i;
            this.f1702j = h5.f1664j;
            this.f1703k = h5.f1665k;
            this.f1704l = h5.f1666l;
            this.f1705m = h5.f1667m;
            this.f1706n = h5.f1668n;
            this.f1707o = h5.f1669o;
            this.f1708p = h5.f1670p;
            this.f1709q = h5.f1671q;
            this.f1710r = h5.f1672r;
            this.f1711s = h5.f1673s;
            this.f1712t = h5.f1674t;
            this.f1713u = h5.f1675u;
            this.f1714v = h5.f1676v;
            this.f1715w = h5.f1677w;
            this.f1716x = h5.f1678x;
            this.f1717y = h5.f1679y;
            this.f1718z = h5.f1680z;
            this.f1692B = new HashSet<>((Collection) h5.f1654B);
            this.f1691A = new HashMap<>((Map) h5.f1653A);
        }

        public H C() {
            return new H(this);
        }

        public c D(int i5) {
            Iterator<G> it = this.f1691A.values().iterator();
            while (it.hasNext()) {
                if (it.next().a() == i5) {
                    it.remove();
                }
            }
            return this;
        }

        protected c F(H h5) {
            E(h5);
            return this;
        }

        public c G(int i5) {
            this.f1714v = i5;
            return this;
        }

        public c H(G g5) {
            D(g5.a());
            this.f1691A.put(g5.f1618a, g5);
            return this;
        }

        public c I(Context context) {
            CaptioningManager captioningManager;
            if ((N0.G.f3052a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f1713u = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f1712t = v5.t.C(N0.G.Y(locale));
                }
            }
            return this;
        }

        public c J(int i5, boolean z4) {
            if (z4) {
                this.f1692B.add(Integer.valueOf(i5));
                return this;
            }
            this.f1692B.remove(Integer.valueOf(i5));
            return this;
        }

        public c K(int i5, int i6, boolean z4) {
            this.f1701i = i5;
            this.f1702j = i6;
            this.f1703k = z4;
            return this;
        }

        public c L(Context context, boolean z4) {
            Point pointP = N0.G.P(context);
            return K(pointP.x, pointP.y, z4);
        }

        public c(Context context) {
            this();
            I(context);
            L(context, true);
        }

        protected c(H h5) {
            E(h5);
        }
    }
}
