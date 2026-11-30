package androidx.compose.ui.platform;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r\"\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"(\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0012\"&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u0012\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001b\u0010\u0012\"\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010\u0012\"&\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u0010\u0012\u0004\b%\u0010\u0018\u001a\u0004\b$\u0010\u0012\"\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u000e8\u0006¢\u0006\f\n\u0004\b(\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010\u0010\u001a\u0004\b,\u0010\u0012\"\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020.0\u000e8\u0006¢\u0006\f\n\u0004\b/\u0010\u0010\u001a\u0004\b(\u0010\u0012\"\u001d\u00102\u001a\b\u0012\u0004\u0012\u0002010\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010\u0010\u001a\u0004\b+\u0010\u0012\"&\u00107\u001a\b\u0012\u0004\u0012\u0002030\u000e8GX\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010\u0010\u0012\u0004\b6\u0010\u0018\u001a\u0004\b5\u0010\u0012\"\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002080\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010\u0010\u001a\u0004\b/\u0010\u0012\"\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020;0\u000e8\u0006¢\u0006\f\n\u0004\b<\u0010\u0010\u001a\u0004\b4\u0010\u0012\"\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020>0\u000e8\u0006¢\u0006\f\n\u0004\b?\u0010\u0010\u001a\u0004\b9\u0010\u0012\"\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010\u0010\u001a\u0004\b<\u0010\u0012\"(\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bE\u0010\u0010\u0012\u0004\bG\u0010\u0018\u001a\u0004\bF\u0010\u0012\"\u001f\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\u000e8\u0006¢\u0006\f\n\u0004\bJ\u0010\u0010\u001a\u0004\bJ\u0010\u0012\"\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020L0\u000e8\u0006¢\u0006\f\n\u0004\bM\u0010\u0010\u001a\u0004\bM\u0010\u0012\"\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0006¢\u0006\f\n\u0004\bO\u0010\u0010\u001a\u0004\bO\u0010\u0012\"\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u000e8\u0006¢\u0006\f\n\u0004\bR\u0010\u0010\u001a\u0004\bR\u0010\u0012\"\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u000e8\u0006¢\u0006\f\n\u0004\bU\u0010\u0010\u001a\u0004\bU\u0010\u0012\"\"\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b?\u0010\u0012\" \u0010[\u001a\b\u0012\u0004\u0012\u00020Y0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bZ\u0010\u0010\u001a\u0004\bB\u0010\u0012\"\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020Y0\u000e8\u0006¢\u0006\f\n\u0004\b\\\u0010\u0010\u001a\u0004\b#\u0010\u0012\"\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020Y0^8F¢\u0006\u0006\u001a\u0004\bE\u0010_¨\u0006a"}, d2 = {"Lz2/r1;", "owner", "Landroidx/compose/ui/platform/c3;", "uriHandler", "Lkotlin/Function0;", "", "content", "a", "(Lz2/r1;Landroidx/compose/ui/platform/c3;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "", "name", "", "u", "(Ljava/lang/String;)Ljava/lang/Void;", "Ln1/w2;", "Landroidx/compose/ui/platform/h;", "Ln1/w2;", "c", "()Ln1/w2;", "LocalAccessibilityManager", "Lc2/h;", "b", "getLocalAutofill", "getLocalAutofill$annotations", "()V", "LocalAutofill", "Lc2/o;", "getLocalAutofillTree", "getLocalAutofillTree$annotations", "LocalAutofillTree", "Lc2/m;", "d", "getLocalAutofillManager", "LocalAutofillManager", "Landroidx/compose/ui/platform/e1;", "e", "getLocalClipboardManager", "getLocalClipboardManager$annotations", "LocalClipboardManager", "Landroidx/compose/ui/platform/d1;", "f", "LocalClipboard", "Landroidx/compose/ui/graphics/v0;", "g", "i", "LocalGraphicsContext", "Lx3/d;", "h", "LocalDensity", "Lg2/i;", "LocalFocusManager", "Ln3/l$b;", "j", "getLocalFontLoader", "getLocalFontLoader$annotations", "LocalFontLoader", "Ln3/m$b;", "k", "LocalFontFamilyResolver", "Lo2/a;", "l", "LocalHapticFeedback", "Lp2/b;", "m", "LocalInputModeManager", "Lx3/t;", "n", "LocalLayoutDirection", "Lo3/v0;", "o", "getLocalTextInputService", "getLocalTextInputService$annotations", "LocalTextInputService", "Landroidx/compose/ui/platform/v2;", "p", "LocalSoftwareKeyboardController", "Landroidx/compose/ui/platform/z2;", "q", "LocalTextToolbar", "r", "LocalUriHandler", "Landroidx/compose/ui/platform/j3;", "s", "LocalViewConfiguration", "Landroidx/compose/ui/platform/p3;", "t", "LocalWindowInfo", "Lt2/x;", "LocalPointerIconService", "", "v", "LocalProvidableScrollCaptureInProgress", "w", "LocalCursorBlinkEnabled", "Ln1/d0;", "()Ln1/d0;", "LocalScrollCaptureInProgress", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<androidx.compose.ui.platform.h> f5754a = p008n1.h0.j(a.f5777l);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<c2.h> f5755b = p008n1.h0.j(b.f5778l);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<c2.o> f5756c = p008n1.h0.j(d.f5780l);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<c2.m> f5757d = p008n1.h0.j(c.f5779l);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<e1> f5758e = p008n1.h0.j(f.f5782l);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<d1> f5759f = p008n1.h0.j(e.f5781l);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<androidx.compose.ui.graphics.v0> f5760g = p008n1.h0.j(l.f5788l);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<x3.d> f5761h = p008n1.h0.j(h.f5784l);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<g2.i> f5762i = p008n1.h0.j(i.f5785l);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<n3.l.b> f5763j = p008n1.h0.j(k.f5787l);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<n3.m.b> f5764k = p008n1.h0.j(j.f5786l);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<o2.a> f5765l = p008n1.h0.j(m.f5789l);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<p2.b> f5766m = p008n1.h0.j(n.f5790l);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<x3.t> f5767n = p008n1.h0.j(o.f5791l);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<o3.v0> f5768o = p008n1.h0.j(s.f5795l);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<v2> f5769p = p008n1.h0.j(r.f5794l);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<z2> f5770q = p008n1.h0.j(t.f5796l);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<c3> f5771r = p008n1.h0.j(u.f5797l);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<j3> f5772s = p008n1.h0.j(v.f5798l);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<p3> f5773t = p008n1.h0.j(w.f5799l);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<t2.x> f5774u = p008n1.h0.j(p.f5792l);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<Boolean> f5775v = p008n1.h0.h(null, q.f5793l, 1, null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<Boolean> f5776w = p008n1.h0.j(g.f5783l);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/h;", "f", "()Landroidx/compose/ui/platform/h;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function0<androidx.compose.ui.platform.h> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f5777l = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.platform.h invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lc2/h;", "f", "()Lc2/h;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function0<c2.h> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f5778l = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final c2.h invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lc2/m;", "f", "()Lc2/m;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function0<c2.m> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f5779l = new c();

        c() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final c2.m invoke() throws KotlinNothingValueException {
            g1.u("LocalAutofillManager");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lc2/o;", "f", "()Lc2/o;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function0<c2.o> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f5780l = new d();

        d() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final c2.o invoke() throws KotlinNothingValueException {
            g1.u("LocalAutofillTree");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/d1;", "f", "()Landroidx/compose/ui/platform/d1;"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function0<d1> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final e f5781l = new e();

        e() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final d1 invoke() throws KotlinNothingValueException {
            g1.u("LocalClipboard");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/e1;", "f", "()Landroidx/compose/ui/platform/e1;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function0<e1> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final f f5782l = new f();

        f() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final e1 invoke() throws KotlinNothingValueException {
            g1.u("LocalClipboardManager");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final g f5783l = new g();

        g() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m30invoke() {
            return Boolean.TRUE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lx3/d;", "f", "()Lx3/d;"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function0<x3.d> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final h f5784l = new h();

        h() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final x3.d invoke() throws KotlinNothingValueException {
            g1.u("LocalDensity");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lg2/i;", "f", "()Lg2/i;"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function0<g2.i> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final i f5785l = new i();

        i() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final g2.i invoke() throws KotlinNothingValueException {
            g1.u("LocalFocusManager");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ln3/m$b;", "f", "()Ln3/m$b;"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function0<n3.m.b> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final j f5786l = new j();

        j() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final n3.m.b invoke() throws KotlinNothingValueException {
            g1.u("LocalFontFamilyResolver");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ln3/l$b;", "f", "()Ln3/l$b;"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function0<n3.l.b> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final k f5787l = new k();

        k() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final n3.l.b invoke() throws KotlinNothingValueException {
            g1.u("LocalFontLoader");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/v0;", "f", "()Landroidx/compose/ui/graphics/v0;"}, k = 3, mv = {2, 0, 0})
    static final class l extends Lambda implements Function0<androidx.compose.ui.graphics.v0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final l f5788l = new l();

        l() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.graphics.v0 invoke() throws KotlinNothingValueException {
            g1.u("LocalGraphicsContext");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo2/a;", "f", "()Lo2/a;"}, k = 3, mv = {2, 0, 0})
    static final class m extends Lambda implements Function0<o2.a> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final m f5789l = new m();

        m() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final o2.a invoke() throws KotlinNothingValueException {
            g1.u("LocalHapticFeedback");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lp2/b;", "f", "()Lp2/b;"}, k = 3, mv = {2, 0, 0})
    static final class n extends Lambda implements Function0<p2.b> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final n f5790l = new n();

        n() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final p2.b invoke() throws KotlinNothingValueException {
            g1.u("LocalInputManager");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lx3/t;", "f", "()Lx3/t;"}, k = 3, mv = {2, 0, 0})
    static final class o extends Lambda implements Function0<x3.t> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final o f5791l = new o();

        o() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final x3.t invoke() throws KotlinNothingValueException {
            g1.u("LocalLayoutDirection");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lt2/x;", "f", "()Lt2/x;"}, k = 3, mv = {2, 0, 0})
    static final class p extends Lambda implements Function0<t2.x> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final p f5792l = new p();

        p() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final t2.x invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class q extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final q f5793l = new q();

        q() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m31invoke() {
            return Boolean.FALSE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/v2;", "f", "()Landroidx/compose/ui/platform/v2;"}, k = 3, mv = {2, 0, 0})
    static final class r extends Lambda implements Function0<v2> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final r f5794l = new r();

        r() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final v2 invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo3/v0;", "f", "()Lo3/v0;"}, k = 3, mv = {2, 0, 0})
    static final class s extends Lambda implements Function0<o3.v0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final s f5795l = new s();

        s() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final o3.v0 invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/z2;", "f", "()Landroidx/compose/ui/platform/z2;"}, k = 3, mv = {2, 0, 0})
    static final class t extends Lambda implements Function0<z2> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final t f5796l = new t();

        t() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final z2 invoke() throws KotlinNothingValueException {
            g1.u("LocalTextToolbar");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/c3;", "f", "()Landroidx/compose/ui/platform/c3;"}, k = 3, mv = {2, 0, 0})
    static final class u extends Lambda implements Function0<c3> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final u f5797l = new u();

        u() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final c3 invoke() throws KotlinNothingValueException {
            g1.u("LocalUriHandler");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/j3;", "f", "()Landroidx/compose/ui/platform/j3;"}, k = 3, mv = {2, 0, 0})
    static final class v extends Lambda implements Function0<j3> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final v f5798l = new v();

        v() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final j3 invoke() throws KotlinNothingValueException {
            g1.u("LocalViewConfiguration");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/p3;", "f", "()Landroidx/compose/ui/platform/p3;"}, k = 3, mv = {2, 0, 0})
    static final class w extends Lambda implements Function0<p3> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final w f5799l = new w();

        w() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final p3 invoke() throws KotlinNothingValueException {
            g1.u("LocalWindowInfo");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class x extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z2.r1 f5800l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ c3 f5801p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f5802q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f5803r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        x(z2.r1 r1Var, c3 c3Var, Function2<? super p008n1.m, ? super Integer, Unit> function2, int i6) {
            super(2);
            this.f5800l = r1Var;
            this.f5801p = c3Var;
            this.f5802q = function2;
            this.f5803r = i6;
        }

        public final void a(p008n1.m mVar, int i6) {
            g1.a(this.f5800l, this.f5801p, this.f5802q, mVar, p008n1.b3.a(this.f5803r | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull z2.r1 r1Var, @NotNull c3 c3Var, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(1925803616);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(r1Var) : mVarA.P(r1Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? mVarA.changed(c3Var) : mVarA.P(c3Var) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(1925803616, i7, -1, "androidx.compose.ui.platform.ProvideCommonCompositionLocals (CompositionLocals.kt:214)");
            }
            p008n1.h0.d(new p008n1.x2[]{f5754a.d(r1Var.getAccessibilityManager()), f5755b.d(r1Var.getAutofill()), f5757d.d(r1Var.getAutofillManager()), f5756c.d(r1Var.getAutofillTree()), f5758e.d(r1Var.getClipboardManager()), f5759f.d(r1Var.getClipboard()), f5761h.d(r1Var.getDensity()), f5762i.d(r1Var.getFocusOwner()), f5763j.e(r1Var.getFontLoader()), f5764k.e(r1Var.getFontFamilyResolver()), f5765l.d(r1Var.getHapticFeedBack()), f5766m.d(r1Var.getInputModeManager()), f5767n.d(r1Var.getLayoutDirection()), f5768o.d(r1Var.getTextInputService()), f5769p.d(r1Var.getSoftwareKeyboardController()), f5770q.d(r1Var.getTextToolbar()), f5771r.d(c3Var), f5772s.d(r1Var.getViewConfiguration()), f5773t.d(r1Var.getWindowInfo()), f5774u.d(r1Var.getPointerIconService()), f5760g.d(r1Var.getGraphicsContext())}, function2, mVarA, ((i7 >> 3) & 112) | p008n1.x2.f19849i);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        p008n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new x(r1Var, c3Var, function2, i6));
        }
    }

    @NotNull
    public static final p008n1.w2<androidx.compose.ui.platform.h> c() {
        return f5754a;
    }

    @NotNull
    public static final p008n1.w2<d1> d() {
        return f5759f;
    }

    @NotNull
    public static final p008n1.w2<Boolean> e() {
        return f5776w;
    }

    @NotNull
    public static final p008n1.w2<x3.d> f() {
        return f5761h;
    }

    @NotNull
    public static final p008n1.w2<g2.i> g() {
        return f5762i;
    }

    @NotNull
    public static final p008n1.w2<n3.m.b> h() {
        return f5764k;
    }

    @NotNull
    public static final p008n1.w2<androidx.compose.ui.graphics.v0> i() {
        return f5760g;
    }

    @NotNull
    public static final p008n1.w2<o2.a> j() {
        return f5765l;
    }

    @NotNull
    public static final p008n1.w2<p2.b> k() {
        return f5766m;
    }

    @NotNull
    public static final p008n1.w2<x3.t> l() {
        return f5767n;
    }

    @NotNull
    public static final p008n1.w2<t2.x> m() {
        return f5774u;
    }

    @NotNull
    public static final p008n1.w2<Boolean> n() {
        return f5775v;
    }

    @NotNull
    public static final p008n1.d0<Boolean> o() {
        return f5775v;
    }

    @NotNull
    public static final p008n1.w2<v2> p() {
        return f5769p;
    }

    @NotNull
    public static final p008n1.w2<z2> q() {
        return f5770q;
    }

    @NotNull
    public static final p008n1.w2<c3> r() {
        return f5771r;
    }

    @NotNull
    public static final p008n1.w2<j3> s() {
        return f5772s;
    }

    @NotNull
    public static final p008n1.w2<p3> t() {
        return f5773t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void u(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
