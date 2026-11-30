package androidx.compose.ui.platform;

import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r\"\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"(\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0012\"&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u0012\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001b\u0010\u0012\"\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010\u0012\"&\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u0010\u0012\u0004\b%\u0010\u0018\u001a\u0004\b$\u0010\u0012\"\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u000e8\u0006¢\u0006\f\n\u0004\b(\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010\u0010\u001a\u0004\b,\u0010\u0012\"\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020.0\u000e8\u0006¢\u0006\f\n\u0004\b/\u0010\u0010\u001a\u0004\b(\u0010\u0012\"\u001d\u00102\u001a\b\u0012\u0004\u0012\u0002010\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010\u0010\u001a\u0004\b+\u0010\u0012\"&\u00107\u001a\b\u0012\u0004\u0012\u0002030\u000e8GX\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010\u0010\u0012\u0004\b6\u0010\u0018\u001a\u0004\b5\u0010\u0012\"\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002080\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010\u0010\u001a\u0004\b/\u0010\u0012\"\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020;0\u000e8\u0006¢\u0006\f\n\u0004\b<\u0010\u0010\u001a\u0004\b4\u0010\u0012\"\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020>0\u000e8\u0006¢\u0006\f\n\u0004\b?\u0010\u0010\u001a\u0004\b9\u0010\u0012\"\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010\u0010\u001a\u0004\b<\u0010\u0012\"(\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bE\u0010\u0010\u0012\u0004\bG\u0010\u0018\u001a\u0004\bF\u0010\u0012\"\u001f\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\u000e8\u0006¢\u0006\f\n\u0004\bJ\u0010\u0010\u001a\u0004\bJ\u0010\u0012\"\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020L0\u000e8\u0006¢\u0006\f\n\u0004\bM\u0010\u0010\u001a\u0004\bM\u0010\u0012\"\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0006¢\u0006\f\n\u0004\bO\u0010\u0010\u001a\u0004\bO\u0010\u0012\"\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u000e8\u0006¢\u0006\f\n\u0004\bR\u0010\u0010\u001a\u0004\bR\u0010\u0012\"\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u000e8\u0006¢\u0006\f\n\u0004\bU\u0010\u0010\u001a\u0004\bU\u0010\u0012\"\"\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b?\u0010\u0012\" \u0010[\u001a\b\u0012\u0004\u0012\u00020Y0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bZ\u0010\u0010\u001a\u0004\bB\u0010\u0012\"\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020Y0\u000e8\u0006¢\u0006\f\n\u0004\b\\\u0010\u0010\u001a\u0004\b#\u0010\u0012\"\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020Y0^8F¢\u0006\u0006\u001a\u0004\bE\u0010_¨\u0006a"}, d2 = {"Lw2/r1;", "owner", "Landroidx/compose/ui/platform/a3;", "uriHandler", "Lkotlin/Function0;", "", "content", "a", "(Lw2/r1;Landroidx/compose/ui/platform/a3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "", "name", "", "u", "(Ljava/lang/String;)Ljava/lang/Void;", "Lk1/g2;", "Landroidx/compose/ui/platform/h;", "Lk1/g2;", "c", "()Lk1/g2;", "LocalAccessibilityManager", "Lz1/h;", "b", "getLocalAutofill", "getLocalAutofill$annotations", "()V", "LocalAutofill", "Lz1/o;", "getLocalAutofillTree", "getLocalAutofillTree$annotations", "LocalAutofillTree", "Lz1/m;", "d", "getLocalAutofillManager", "LocalAutofillManager", "Landroidx/compose/ui/platform/e1;", "e", "getLocalClipboardManager", "getLocalClipboardManager$annotations", "LocalClipboardManager", "Landroidx/compose/ui/platform/d1;", "f", "LocalClipboard", "Landroidx/compose/ui/graphics/v0;", "g", "i", "LocalGraphicsContext", "Lu3/d;", "h", "LocalDensity", "Ld2/i;", "LocalFocusManager", "Lk3/k$b;", "j", "getLocalFontLoader", "getLocalFontLoader$annotations", "LocalFontLoader", "Lk3/l$b;", "k", "LocalFontFamilyResolver", "Ll2/a;", "l", "LocalHapticFeedback", "Lm2/b;", "m", "LocalInputModeManager", "Lu3/t;", "n", "LocalLayoutDirection", "Ll3/v0;", "o", "getLocalTextInputService", "getLocalTextInputService$annotations", "LocalTextInputService", "Landroidx/compose/ui/platform/t2;", "p", "LocalSoftwareKeyboardController", "Landroidx/compose/ui/platform/x2;", "q", "LocalTextToolbar", "r", "LocalUriHandler", "Landroidx/compose/ui/platform/h3;", "s", "LocalViewConfiguration", "Landroidx/compose/ui/platform/n3;", "t", "LocalWindowInfo", "Lq2/x;", "LocalPointerIconService", "", "v", "LocalProvidableScrollCaptureInProgress", "w", "LocalCursorBlinkEnabled", "Lk1/x;", "()Lk1/x;", "LocalScrollCaptureInProgress", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p008k1.g2<androidx.compose.ui.platform.h> f5699a = p008k1.b0.j(a.f5722a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p008k1.g2<z1.h> f5700b = p008k1.b0.j(b.f5723a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p008k1.g2<z1.o> f5701c = p008k1.b0.j(d.f5725a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p008k1.g2<z1.m> f5702d = p008k1.b0.j(c.f5724a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p008k1.g2<e1> f5703e = p008k1.b0.j(f.f5727a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p008k1.g2<d1> f5704f = p008k1.b0.j(e.f5726a);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final p008k1.g2<androidx.compose.ui.graphics.v0> f5705g = p008k1.b0.j(l.f5733a);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final p008k1.g2<u3.d> f5706h = p008k1.b0.j(h.f5729a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final p008k1.g2<d2.i> f5707i = p008k1.b0.j(i.f5730a);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final p008k1.g2<k3.k.b> f5708j = p008k1.b0.j(k.f5732a);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final p008k1.g2<k3.l.b> f5709k = p008k1.b0.j(j.f5731a);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final p008k1.g2<l2.a> f5710l = p008k1.b0.j(m.f5734a);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final p008k1.g2<m2.b> f5711m = p008k1.b0.j(n.f5735a);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final p008k1.g2<u3.t> f5712n = p008k1.b0.j(o.f5736a);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final p008k1.g2<l3.v0> f5713o = p008k1.b0.j(s.f5740a);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final p008k1.g2<t2> f5714p = p008k1.b0.j(r.f5739a);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final p008k1.g2<x2> f5715q = p008k1.b0.j(t.f5741a);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final p008k1.g2<a3> f5716r = p008k1.b0.j(u.f5742a);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final p008k1.g2<h3> f5717s = p008k1.b0.j(v.f5743a);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final p008k1.g2<n3> f5718t = p008k1.b0.j(w.f5744a);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final p008k1.g2<q2.x> f5719u = p008k1.b0.j(p.f5737a);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final p008k1.g2<Boolean> f5720v = p008k1.b0.h(null, q.f5738a, 1, null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final p008k1.g2<Boolean> f5721w = p008k1.b0.j(g.f5728a);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/h;", "a", "()Landroidx/compose/ui/platform/h;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function0<androidx.compose.ui.platform.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5722a = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.platform.h invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lz1/h;", "a", "()Lz1/h;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function0<z1.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f5723a = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z1.h invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lz1/m;", "a", "()Lz1/m;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function0<z1.m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f5724a = new c();

        c() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z1.m invoke() throws KotlinNothingValueException {
            g1.u("LocalAutofillManager");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lz1/o;", "a", "()Lz1/o;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function0<z1.o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f5725a = new d();

        d() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z1.o invoke() throws KotlinNothingValueException {
            g1.u("LocalAutofillTree");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/d1;", "a", "()Landroidx/compose/ui/platform/d1;"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function0<d1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f5726a = new e();

        e() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d1 invoke() throws KotlinNothingValueException {
            g1.u("LocalClipboard");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/e1;", "a", "()Landroidx/compose/ui/platform/e1;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function0<e1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f5727a = new f();

        f() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e1 invoke() throws KotlinNothingValueException {
            g1.u("LocalClipboardManager");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f5728a = new g();

        g() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m26invoke() {
            return Boolean.TRUE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lu3/d;", "a", "()Lu3/d;"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function0<u3.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f5729a = new h();

        h() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u3.d invoke() throws KotlinNothingValueException {
            g1.u("LocalDensity");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ld2/i;", "a", "()Ld2/i;"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function0<d2.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f5730a = new i();

        i() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d2.i invoke() throws KotlinNothingValueException {
            g1.u("LocalFocusManager");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lk3/l$b;", "a", "()Lk3/l$b;"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function0<k3.l.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f5731a = new j();

        j() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k3.l.b invoke() throws KotlinNothingValueException {
            g1.u("LocalFontFamilyResolver");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lk3/k$b;", "a", "()Lk3/k$b;"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function0<k3.k.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f5732a = new k();

        k() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k3.k.b invoke() throws KotlinNothingValueException {
            g1.u("LocalFontLoader");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/v0;", "a", "()Landroidx/compose/ui/graphics/v0;"}, k = 3, mv = {2, 0, 0})
    static final class l extends Lambda implements Function0<androidx.compose.ui.graphics.v0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f5733a = new l();

        l() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.graphics.v0 invoke() throws KotlinNothingValueException {
            g1.u("LocalGraphicsContext");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll2/a;", "a", "()Ll2/a;"}, k = 3, mv = {2, 0, 0})
    static final class m extends Lambda implements Function0<l2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f5734a = new m();

        m() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l2.a invoke() throws KotlinNothingValueException {
            g1.u("LocalHapticFeedback");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lm2/b;", "a", "()Lm2/b;"}, k = 3, mv = {2, 0, 0})
    static final class n extends Lambda implements Function0<m2.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f5735a = new n();

        n() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m2.b invoke() throws KotlinNothingValueException {
            g1.u("LocalInputManager");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lu3/t;", "a", "()Lu3/t;"}, k = 3, mv = {2, 0, 0})
    static final class o extends Lambda implements Function0<u3.t> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f5736a = new o();

        o() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u3.t invoke() throws KotlinNothingValueException {
            g1.u("LocalLayoutDirection");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lq2/x;", "a", "()Lq2/x;"}, k = 3, mv = {2, 0, 0})
    static final class p extends Lambda implements Function0<q2.x> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f5737a = new p();

        p() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q2.x invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class q extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f5738a = new q();

        q() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m27invoke() {
            return Boolean.FALSE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/t2;", "a", "()Landroidx/compose/ui/platform/t2;"}, k = 3, mv = {2, 0, 0})
    static final class r extends Lambda implements Function0<t2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f5739a = new r();

        r() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t2 invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll3/v0;", "a", "()Ll3/v0;"}, k = 3, mv = {2, 0, 0})
    static final class s extends Lambda implements Function0<l3.v0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f5740a = new s();

        s() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l3.v0 invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/x2;", "a", "()Landroidx/compose/ui/platform/x2;"}, k = 3, mv = {2, 0, 0})
    static final class t extends Lambda implements Function0<x2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f5741a = new t();

        t() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x2 invoke() throws KotlinNothingValueException {
            g1.u("LocalTextToolbar");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/a3;", "a", "()Landroidx/compose/ui/platform/a3;"}, k = 3, mv = {2, 0, 0})
    static final class u extends Lambda implements Function0<a3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final u f5742a = new u();

        u() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a3 invoke() throws KotlinNothingValueException {
            g1.u("LocalUriHandler");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/h3;", "a", "()Landroidx/compose/ui/platform/h3;"}, k = 3, mv = {2, 0, 0})
    static final class v extends Lambda implements Function0<h3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f5743a = new v();

        v() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h3 invoke() throws KotlinNothingValueException {
            g1.u("LocalViewConfiguration");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/n3;", "a", "()Landroidx/compose/ui/platform/n3;"}, k = 3, mv = {2, 0, 0})
    static final class w extends Lambda implements Function0<n3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w f5744a = new w();

        w() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n3 invoke() throws KotlinNothingValueException {
            g1.u("LocalWindowInfo");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class x extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w2.r1 f5745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a3 f5746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f5747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f5748d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        x(w2.r1 r1Var, a3 a3Var, Function2<? super Composer, ? super Integer, Unit> function2, int i6) {
            super(2);
            this.f5745a = r1Var;
            this.f5746b = a3Var;
            this.f5747c = function2;
            this.f5748d = i6;
        }

        public final void a(Composer composer, int i6) {
            g1.a(this.f5745a, this.f5746b, this.f5747c, composer, p008k1.k2.a(this.f5748d | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(w2.r1 r1Var, a3 a3Var, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6) {
        int i7;
        Composer composerD = composer.D(1925803616);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? composerD.changed(r1Var) : composerD.R(r1Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? composerD.changed(a3Var) : composerD.R(a3Var) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function2) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1925803616, i7, -1, "androidx.compose.ui.platform.ProvideCommonCompositionLocals (CompositionLocals.kt:214)");
            }
            p008k1.b0.d(new p008k1.h2[]{f5699a.d(r1Var.getAccessibilityManager()), f5700b.d(r1Var.getAutofill()), f5702d.d(r1Var.getAutofillManager()), f5701c.d(r1Var.getAutofillTree()), f5703e.d(r1Var.getClipboardManager()), f5704f.d(r1Var.getClipboard()), f5706h.d(r1Var.getDensity()), f5707i.d(r1Var.getFocusOwner()), f5708j.e(r1Var.getFontLoader()), f5709k.e(r1Var.getFontFamilyResolver()), f5710l.d(r1Var.getHapticFeedBack()), f5711m.d(r1Var.getInputModeManager()), f5712n.d(r1Var.getLayoutDirection()), f5713o.d(r1Var.getTextInputService()), f5714p.d(r1Var.getSoftwareKeyboardController()), f5715q.d(r1Var.getTextToolbar()), f5716r.d(a3Var), f5717s.d(r1Var.getViewConfiguration()), f5718t.d(r1Var.getWindowInfo()), f5719u.d(r1Var.getPointerIconService()), f5705g.d(r1Var.getGraphicsContext())}, function2, composerD, ((i7 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | p008k1.h2.f19058i);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        p008k1.d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new x(r1Var, a3Var, function2, i6));
        }
    }

    public static final p008k1.g2<androidx.compose.ui.platform.h> c() {
        return f5699a;
    }

    public static final p008k1.g2<d1> d() {
        return f5704f;
    }

    public static final p008k1.g2<Boolean> e() {
        return f5721w;
    }

    public static final p008k1.g2<u3.d> f() {
        return f5706h;
    }

    public static final p008k1.g2<d2.i> g() {
        return f5707i;
    }

    public static final p008k1.g2<k3.l.b> h() {
        return f5709k;
    }

    public static final p008k1.g2<androidx.compose.ui.graphics.v0> i() {
        return f5705g;
    }

    public static final p008k1.g2<l2.a> j() {
        return f5710l;
    }

    public static final p008k1.g2<m2.b> k() {
        return f5711m;
    }

    public static final p008k1.g2<u3.t> l() {
        return f5712n;
    }

    public static final p008k1.g2<q2.x> m() {
        return f5719u;
    }

    public static final p008k1.g2<Boolean> n() {
        return f5720v;
    }

    public static final p008k1.x<Boolean> o() {
        return f5720v;
    }

    public static final p008k1.g2<t2> p() {
        return f5714p;
    }

    public static final p008k1.g2<x2> q() {
        return f5715q;
    }

    public static final p008k1.g2<a3> r() {
        return f5716r;
    }

    public static final p008k1.g2<h3> s() {
        return f5717s;
    }

    public static final p008k1.g2<n3> t() {
        return f5718t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void u(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
