package p221qb;

import Ua.s;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: CipherSuite.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007¨\u0006\f"}, d2 = {"Lqb/i;", "", "", "javaName", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "c", "b", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final i f50609A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final i f50610A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final i f50611B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final i f50612B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final i f50613C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final i f50614C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final i f50615D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final i f50616D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final i f50617E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final i f50618E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final i f50619F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final i f50620F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final i f50621G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final i f50622G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final i f50623H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final i f50624H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final i f50625I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final i f50626I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final i f50627J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final i f50628J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final i f50629K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final i f50630K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final i f50631L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final i f50632L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final i f50633M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public static final i f50634M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final i f50635N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public static final i f50636N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final i f50637O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final i f50638O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final i f50639P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public static final i f50640P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final i f50641Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public static final i f50642Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final i f50643R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public static final i f50644R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final i f50645S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public static final i f50646S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final i f50647T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public static final i f50648T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final i f50649U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final i f50650U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final i f50651V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public static final i f50652V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final i f50653W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final i f50654W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final i f50655X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public static final i f50656X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final i f50657Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public static final i f50658Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final i f50659Z;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public static final i f50660Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final i f50661a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final i f50662a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final i f50664b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final i f50665b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator<String> f50666c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final i f50667c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final i f50668c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, i> f50669d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final i f50670d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final i f50671d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f50672e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final i f50673e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final i f50674e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f50675f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final i f50676f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final i f50677f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f50678g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final i f50679g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final i f50680g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f50681h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final i f50682h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final i f50683h1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f50684i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final i f50685i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final i f50686i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f50687j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final i f50688j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final i f50689j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f50690k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final i f50691k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final i f50692k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f50693l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final i f50694l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final i f50695l1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i f50696m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final i f50697m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final i f50698m1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i f50699n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final i f50700n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final i f50701n1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i f50702o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final i f50703o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final i f50704o1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i f50705p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final i f50706p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final i f50707p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final i f50708q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final i f50709q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final i f50710q1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final i f50711r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final i f50712r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final i f50713r1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final i f50714s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final i f50715s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final i f50716s1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final i f50717t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final i f50718t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final i f50719u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final i f50720u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final i f50721v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final i f50722v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final i f50723w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final i f50724w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final i f50725x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final i f50726x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final i f50727y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final i f50728y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final i f50729z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final i f50730z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String javaName;

    /* JADX INFO: compiled from: CipherSuite.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003J\u001f\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0007¨\u0006\b"}, d2 = {"qb/i$a", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "a", "b", "", "(Ljava/lang/String;Ljava/lang/String;)I", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a implements Comparator<String> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String a10, String b10) {
            C4448t.f(a10, "a");
            C4448t.f(b10, "b");
            int iMin = Math.min(a10.length(), b10.length());
            for (int i10 = 4; i10 < iMin; i10++) {
                char cCharAt = a10.charAt(i10);
                char cCharAt2 = b10.charAt(i10);
                if (cCharAt != cCharAt2) {
                    return C4448t.h(cCharAt, cCharAt2) < 0 ? -1 : 1;
                }
            }
            int length = a10.length();
            int length2 = b10.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: qb.i$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CipherSuite.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b{\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eR*\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000fj\b\u0012\u0004\u0012\u00020\u0004`\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010 \u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0019R\u0014\u0010!\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0019R\u0014\u0010\"\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0019R\u0014\u0010#\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0019R\u0014\u0010$\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0019R\u0014\u0010%\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u0014\u0010&\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0019R\u0014\u0010'\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0019R\u0014\u0010(\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0019R\u0014\u0010)\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0019R\u0014\u0010*\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0019R\u0014\u0010+\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0019R\u0014\u0010,\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0019R\u0014\u0010-\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0019R\u0014\u0010.\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0019R\u0014\u0010/\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0019R\u0014\u00100\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0019R\u0014\u00101\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0019R\u0014\u00102\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0019R\u0014\u00103\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0019R\u0014\u00104\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0019R\u0014\u00105\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0019R\u0014\u00106\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0019R\u0014\u00107\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0019R\u0014\u00108\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0019R\u0014\u00109\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0019R\u0014\u0010:\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0019R\u0014\u0010;\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0019R\u0014\u0010<\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0019R\u0014\u0010=\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0019R\u0014\u0010>\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0019R\u0014\u0010?\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0019R\u0014\u0010@\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u0010\u0019R\u0014\u0010A\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0019R\u0014\u0010B\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0019R\u0014\u0010C\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0019R\u0014\u0010D\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010\u0019R\u0014\u0010E\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0019R\u0014\u0010F\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010\u0019R\u0014\u0010G\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0019R\u0014\u0010H\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bH\u0010\u0019R\u0014\u0010I\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0019R\u0014\u0010J\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bJ\u0010\u0019R\u0014\u0010K\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0019R\u0014\u0010L\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0019R\u0014\u0010M\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bM\u0010\u0019R\u0014\u0010N\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bN\u0010\u0019R\u0014\u0010O\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0019R\u0014\u0010P\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u0010\u0019R\u0014\u0010Q\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0019R\u0014\u0010R\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0019R\u0014\u0010S\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0019R\u0014\u0010T\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bT\u0010\u0019R\u0014\u0010U\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0019R\u0014\u0010V\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u0010\u0019R\u0014\u0010W\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0019R\u0014\u0010X\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bX\u0010\u0019R\u0014\u0010Y\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0019R\u0014\u0010Z\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bZ\u0010\u0019R\u0014\u0010[\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0019R\u0014\u0010\\\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\\\u0010\u0019R\u0014\u0010]\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0019R\u0014\u0010^\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b^\u0010\u0019R\u0014\u0010_\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0019R\u0014\u0010`\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b`\u0010\u0019R\u0014\u0010a\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0019R\u0014\u0010b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bb\u0010\u0019R\u0014\u0010c\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0019R\u0014\u0010d\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bd\u0010\u0019R\u0014\u0010e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010\u0019R\u0014\u0010f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u0010\u0019R\u0014\u0010g\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u0010\u0019R\u0014\u0010h\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u0010\u0019R\u0014\u0010i\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u0010\u0019R\u0014\u0010j\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u0010\u0019R\u0014\u0010k\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010\u0019R\u0014\u0010l\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bl\u0010\u0019R\u0014\u0010m\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bm\u0010\u0019R\u0014\u0010n\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bn\u0010\u0019R\u0014\u0010o\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bo\u0010\u0019R\u0014\u0010p\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010\u0019R\u0014\u0010q\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010\u0019R\u0014\u0010r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\br\u0010\u0019R\u0014\u0010s\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bs\u0010\u0019R\u0014\u0010t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bt\u0010\u0019R\u0014\u0010u\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bu\u0010\u0019R\u0014\u0010v\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bv\u0010\u0019R\u0014\u0010w\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bw\u0010\u0019R\u0014\u0010x\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bx\u0010\u0019R\u0014\u0010y\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\by\u0010\u0019R\u0014\u0010z\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bz\u0010\u0019R\u0014\u0010{\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010\u0019R\u0014\u0010|\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b|\u0010\u0019R\u0014\u0010}\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b}\u0010\u0019R\u0014\u0010~\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b~\u0010\u0019R\u0014\u0010\u007f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\u0019R\u0016\u0010\u0080\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u0019R\u0016\u0010\u0081\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0019R\u0016\u0010\u0082\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u0019R\u0016\u0010\u0083\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0019R\u0016\u0010\u0084\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\u0019R\u0016\u0010\u0085\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0019R\u0016\u0010\u0086\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\u0019R\u0016\u0010\u0087\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\u0019R\u0016\u0010\u0088\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\u0019R\u0016\u0010\u0089\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\u0019R\u0016\u0010\u008a\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010\u0019R\u0016\u0010\u008b\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u0019R\u0016\u0010\u008c\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\u0019R\u0016\u0010\u008d\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\u0019R\u0016\u0010\u008e\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010\u0019R\u0016\u0010\u008f\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\u0019¨\u0006\u0090\u0001"}, d2 = {"Lqb/i$b;", "", "<init>", "()V", "", "javaName", "e", "(Ljava/lang/String;)Ljava/lang/String;", "", "value", "Lqb/i;", "d", "(Ljava/lang/String;I)Lqb/i;", "b", "(Ljava/lang/String;)Lqb/i;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "ORDER_BY_NAME", "Ljava/util/Comparator;", "c", "()Ljava/util/Comparator;", "", "INSTANCES", "Ljava/util/Map;", "TLS_AES_128_CCM_8_SHA256", "Lqb/i;", "TLS_AES_128_CCM_SHA256", "TLS_AES_128_GCM_SHA256", "TLS_AES_256_GCM_SHA384", "TLS_CHACHA20_POLY1305_SHA256", "TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", "TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA", "TLS_DHE_DSS_WITH_AES_128_CBC_SHA", "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", "TLS_DHE_DSS_WITH_AES_256_CBC_SHA", "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", "TLS_DHE_DSS_WITH_DES_CBC_SHA", "TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", "TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", "TLS_DHE_RSA_WITH_DES_CBC_SHA", "TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA", "TLS_DH_anon_EXPORT_WITH_RC4_40_MD5", "TLS_DH_anon_WITH_3DES_EDE_CBC_SHA", "TLS_DH_anon_WITH_AES_128_CBC_SHA", "TLS_DH_anon_WITH_AES_128_CBC_SHA256", "TLS_DH_anon_WITH_AES_128_GCM_SHA256", "TLS_DH_anon_WITH_AES_256_CBC_SHA", "TLS_DH_anon_WITH_AES_256_CBC_SHA256", "TLS_DH_anon_WITH_AES_256_GCM_SHA384", "TLS_DH_anon_WITH_DES_CBC_SHA", "TLS_DH_anon_WITH_RC4_128_MD5", "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", "TLS_ECDHE_ECDSA_WITH_NULL_SHA", "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", "TLS_ECDHE_RSA_WITH_NULL_SHA", "TLS_ECDHE_RSA_WITH_RC4_128_SHA", "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDH_ECDSA_WITH_NULL_SHA", "TLS_ECDH_ECDSA_WITH_RC4_128_SHA", "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", "TLS_ECDH_RSA_WITH_NULL_SHA", "TLS_ECDH_RSA_WITH_RC4_128_SHA", "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", "TLS_ECDH_anon_WITH_AES_128_CBC_SHA", "TLS_ECDH_anon_WITH_AES_256_CBC_SHA", "TLS_ECDH_anon_WITH_NULL_SHA", "TLS_ECDH_anon_WITH_RC4_128_SHA", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV", "TLS_FALLBACK_SCSV", "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", "TLS_KRB5_EXPORT_WITH_RC4_40_MD5", "TLS_KRB5_EXPORT_WITH_RC4_40_SHA", "TLS_KRB5_WITH_3DES_EDE_CBC_MD5", "TLS_KRB5_WITH_3DES_EDE_CBC_SHA", "TLS_KRB5_WITH_DES_CBC_MD5", "TLS_KRB5_WITH_DES_CBC_SHA", "TLS_KRB5_WITH_RC4_128_MD5", "TLS_KRB5_WITH_RC4_128_SHA", "TLS_PSK_WITH_3DES_EDE_CBC_SHA", "TLS_PSK_WITH_AES_128_CBC_SHA", "TLS_PSK_WITH_AES_256_CBC_SHA", "TLS_PSK_WITH_RC4_128_SHA", "TLS_RSA_EXPORT_WITH_DES40_CBC_SHA", "TLS_RSA_EXPORT_WITH_RC4_40_MD5", "TLS_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_RSA_WITH_AES_128_CBC_SHA", "TLS_RSA_WITH_AES_128_CBC_SHA256", "TLS_RSA_WITH_AES_128_GCM_SHA256", "TLS_RSA_WITH_AES_256_CBC_SHA", "TLS_RSA_WITH_AES_256_CBC_SHA256", "TLS_RSA_WITH_AES_256_GCM_SHA384", "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", "TLS_RSA_WITH_DES_CBC_SHA", "TLS_RSA_WITH_NULL_MD5", "TLS_RSA_WITH_NULL_SHA", "TLS_RSA_WITH_NULL_SHA256", "TLS_RSA_WITH_RC4_128_MD5", "TLS_RSA_WITH_RC4_128_SHA", "TLS_RSA_WITH_SEED_CBC_SHA", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final i d(String javaName, int value) {
            i iVar = new i(javaName, null);
            i.f50669d.put(javaName, iVar);
            return iVar;
        }

        private final String e(String javaName) {
            if (s.N(javaName, "TLS_", false, 2, null)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("SSL_");
                String strSubstring = javaName.substring(4);
                C4448t.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring);
                return sb2.toString();
            }
            if (!s.N(javaName, "SSL_", false, 2, null)) {
                return javaName;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("TLS_");
            String strSubstring2 = javaName.substring(4);
            C4448t.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
            sb3.append(strSubstring2);
            return sb3.toString();
        }

        public final synchronized i b(String javaName) {
            i iVar;
            try {
                C4448t.f(javaName, "javaName");
                iVar = (i) i.f50669d.get(javaName);
                if (iVar == null) {
                    iVar = (i) i.f50669d.get(e(javaName));
                    if (iVar == null) {
                        iVar = new i(javaName, null);
                    }
                    i.f50669d.put(javaName, iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
            return iVar;
        }

        public final Comparator<String> c() {
            return i.f50666c;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f50666c = new a();
        f50669d = new LinkedHashMap();
        f50672e = companion.d("SSL_RSA_WITH_NULL_MD5", 1);
        f50675f = companion.d("SSL_RSA_WITH_NULL_SHA", 2);
        f50678g = companion.d("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        f50681h = companion.d("SSL_RSA_WITH_RC4_128_MD5", 4);
        f50684i = companion.d("SSL_RSA_WITH_RC4_128_SHA", 5);
        f50687j = companion.d("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        f50690k = companion.d("SSL_RSA_WITH_DES_CBC_SHA", 9);
        f50693l = companion.d("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        f50696m = companion.d("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        f50699n = companion.d("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        f50702o = companion.d("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        f50705p = companion.d("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        f50708q = companion.d("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        f50711r = companion.d("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        f50714s = companion.d("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        f50717t = companion.d("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        f50719u = companion.d("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        f50721v = companion.d("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        f50723w = companion.d("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        f50725x = companion.d("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        f50727y = companion.d("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        f50729z = companion.d("TLS_KRB5_WITH_RC4_128_SHA", 32);
        f50609A = companion.d("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        f50611B = companion.d("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        f50613C = companion.d("TLS_KRB5_WITH_RC4_128_MD5", 36);
        f50615D = companion.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        f50617E = companion.d("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        f50619F = companion.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        f50621G = companion.d("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        f50623H = companion.d("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        f50625I = companion.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        f50627J = companion.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        f50629K = companion.d("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        f50631L = companion.d("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        f50633M = companion.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        f50635N = companion.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        f50637O = companion.d("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        f50639P = companion.d("TLS_RSA_WITH_NULL_SHA256", 59);
        f50641Q = companion.d("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        f50643R = companion.d("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        f50645S = companion.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        f50647T = companion.d("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        f50649U = companion.d("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        f50651V = companion.d("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        f50653W = companion.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        f50655X = companion.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        f50657Y = companion.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
        f50659Z = companion.d("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        f50661a0 = companion.d("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        f50664b0 = companion.d("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
        f50667c0 = companion.d("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        f50670d0 = companion.d("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
        f50673e0 = companion.d("TLS_PSK_WITH_RC4_128_SHA", 138);
        f50676f0 = companion.d("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
        f50679g0 = companion.d("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        f50682h0 = companion.d("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
        f50685i0 = companion.d("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        f50688j0 = companion.d("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
        f50691k0 = companion.d("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
        f50694l0 = companion.d("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
        f50697m0 = companion.d("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
        f50700n0 = companion.d("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
        f50703o0 = companion.d("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
        f50706p0 = companion.d("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
        f50709q0 = companion.d("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
        f50712r0 = companion.d("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        f50715s0 = companion.d("TLS_FALLBACK_SCSV", 22016);
        f50718t0 = companion.d("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
        f50720u0 = companion.d("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        f50722v0 = companion.d("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        f50724w0 = companion.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        f50726x0 = companion.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        f50728y0 = companion.d("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        f50730z0 = companion.d("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        f50610A0 = companion.d("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        f50612B0 = companion.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        f50614C0 = companion.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        f50616D0 = companion.d("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        f50618E0 = companion.d("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        f50620F0 = companion.d("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        f50622G0 = companion.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        f50624H0 = companion.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        f50626I0 = companion.d("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        f50628J0 = companion.d("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        f50630K0 = companion.d("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        f50632L0 = companion.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        f50634M0 = companion.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        f50636N0 = companion.d("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        f50638O0 = companion.d("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        f50640P0 = companion.d("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        f50642Q0 = companion.d("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        f50644R0 = companion.d("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        f50646S0 = companion.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        f50648T0 = companion.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        f50650U0 = companion.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        f50652V0 = companion.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        f50654W0 = companion.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        f50656X0 = companion.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        f50658Y0 = companion.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        f50660Z0 = companion.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        f50662a1 = companion.d("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        f50665b1 = companion.d("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        f50668c1 = companion.d("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        f50671d1 = companion.d("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        f50674e1 = companion.d("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        f50677f1 = companion.d("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        f50680g1 = companion.d("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        f50683h1 = companion.d("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        f50686i1 = companion.d("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        f50689j1 = companion.d("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        f50692k1 = companion.d("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        f50695l1 = companion.d("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
        f50698m1 = companion.d("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
        f50701n1 = companion.d("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
        f50704o1 = companion.d("TLS_AES_128_GCM_SHA256", 4865);
        f50707p1 = companion.d("TLS_AES_256_GCM_SHA384", 4866);
        f50710q1 = companion.d("TLS_CHACHA20_POLY1305_SHA256", 4867);
        f50713r1 = companion.d("TLS_AES_128_CCM_SHA256", 4868);
        f50716s1 = companion.d("TLS_AES_128_CCM_8_SHA256", 4869);
    }

    public /* synthetic */ i(String str, C4440k c4440k) {
        this(str);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getJavaName() {
        return this.javaName;
    }

    public String toString() {
        return this.javaName;
    }

    private i(String str) {
        this.javaName = str;
    }
}
