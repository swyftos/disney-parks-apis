package p009o0;

import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import o2.f;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b7\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b4\u0010\b¨\u0006;"}, d2 = {"Lo0/b3;", "", "<init>", "()V", "Lo2/a;", "b", "J", "a", "()J", "A", "c", "d", "C", "n", "H", "e", "w", "V", "f", "y", "Y", "g", "x", "X", "h", "z", "Z", "i", "Backslash", "j", "DirectionLeft", "k", "DirectionRight", "l", "DirectionUp", "m", "DirectionDown", "DirectionCenter", "o", "t", "PageUp", "p", "s", "PageDown", "q", "MoveHome", "r", "MoveEnd", "Insert", "Enter", "u", "NumPadEnter", "v", "Backspace", "Delete", "Paste", "Cut", "Copy", "Tab", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b3 f19946a = new b3();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long A = f.a(29);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final long C = f.a(31);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final long H = f.a(36);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final long V = f.a(50);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final long Y = f.a(53);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final long X = f.a(52);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final long Z = f.a(54);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final long Backslash = f.a(73);

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final long DirectionLeft = f.a(21);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final long DirectionRight = f.a(22);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final long DirectionUp = f.a(19);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final long DirectionDown = f.a(20);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final long DirectionCenter = f.a(23);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final long PageUp = f.a(92);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final long PageDown = f.a(93);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final long MoveHome = f.a(122);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private static final long MoveEnd = f.a(123);

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final long Insert = f.a(124);

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final long Enter = f.a(66);

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final long NumPadEnter = f.a(BDLocation.TypeCoarseLocation);

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final long Backspace = f.a(67);

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final long Delete = f.a(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final long Paste = f.a(279);

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static final long Cut = f.a(277);

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final long Copy = f.a(278);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final long Tab = f.a(61);

    private b3() {
    }

    public final long a() {
        return A;
    }

    public final long b() {
        return Backslash;
    }

    public final long c() {
        return Backspace;
    }

    public final long d() {
        return C;
    }

    public final long e() {
        return Copy;
    }

    public final long f() {
        return Cut;
    }

    public final long g() {
        return Delete;
    }

    public final long h() {
        return DirectionCenter;
    }

    public final long i() {
        return DirectionDown;
    }

    public final long j() {
        return DirectionLeft;
    }

    public final long k() {
        return DirectionRight;
    }

    public final long l() {
        return DirectionUp;
    }

    public final long m() {
        return Enter;
    }

    public final long n() {
        return H;
    }

    public final long o() {
        return Insert;
    }

    public final long p() {
        return MoveEnd;
    }

    public final long q() {
        return MoveHome;
    }

    public final long r() {
        return NumPadEnter;
    }

    public final long s() {
        return PageDown;
    }

    public final long t() {
        return PageUp;
    }

    public final long u() {
        return Paste;
    }

    public final long v() {
        return Tab;
    }

    public final long w() {
        return V;
    }

    public final long x() {
        return X;
    }

    public final long y() {
        return Y;
    }

    public final long z() {
        return Z;
    }
}
