package androidx.compose.ui.layout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\u0082\u0001\u0002\b\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/j0;", "", "Landroidx/compose/ui/layout/x;", "a", "()Landroidx/compose/ui/layout/x;", "current", "b", "maximum", "Landroidx/compose/ui/layout/f;", "Landroidx/compose/ui/layout/k0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f5396a;

    /* JADX INFO: renamed from: androidx.compose.ui.layout.j0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\b¨\u0006&"}, d2 = {"Landroidx/compose/ui/layout/j0$a;", "", "<init>", "()V", "Landroidx/compose/ui/layout/j0;", "b", "Landroidx/compose/ui/layout/j0;", "a", "()Landroidx/compose/ui/layout/j0;", "CaptionBar", "c", "DisplayCutout", "d", "Ime", "e", "MandatorySystemGestures", "f", "NavigationBars", "g", "StatusBars", "h", "getSystemBars", "SystemBars", "i", "SystemGestures", "j", "TappableElement", "k", "Waterfall", "l", "getSafeDrawing", "SafeDrawing", "m", "getSafeGestures", "SafeGestures", "n", "getSafeContent", "SafeContent", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f5396a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 CaptionBar;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 DisplayCutout;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 Ime;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 MandatorySystemGestures;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 NavigationBars;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 StatusBars;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 SystemBars;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 SystemGestures;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 TappableElement;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 Waterfall;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 SafeDrawing;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 SafeGestures;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final j0 SafeContent;

        static {
            k0 k0Var = new k0("caption bar");
            CaptionBar = k0Var;
            k0 k0Var2 = new k0("display cutout");
            DisplayCutout = k0Var2;
            k0 k0Var3 = new k0("ime");
            Ime = k0Var3;
            k0 k0Var4 = new k0("mandatory system gestures");
            MandatorySystemGestures = k0Var4;
            k0 k0Var5 = new k0("navigation bars");
            NavigationBars = k0Var5;
            k0 k0Var6 = new k0("status bars");
            StatusBars = k0Var6;
            SystemBars = new f("system bars", new j0[]{k0Var6, k0Var5, k0Var});
            k0 k0Var7 = new k0("system gestures");
            SystemGestures = k0Var7;
            k0 k0Var8 = new k0("tappable element");
            TappableElement = k0Var8;
            k0 k0Var9 = new k0("waterfall");
            Waterfall = k0Var9;
            SafeDrawing = new f("safe drawing", new j0[]{k0Var6, k0Var5, k0Var, k0Var2, k0Var3, k0Var8});
            SafeGestures = new f("safe gestures", new j0[]{k0Var4, k0Var7, k0Var8, k0Var9});
            SafeContent = new f("safe content", new j0[]{k0Var6, k0Var5, k0Var, k0Var3, k0Var7, k0Var4, k0Var8, k0Var2, k0Var9});
        }

        private Companion() {
        }

        @NotNull
        public final j0 a() {
            return CaptionBar;
        }

        @NotNull
        public final j0 b() {
            return DisplayCutout;
        }

        @NotNull
        public final j0 c() {
            return Ime;
        }

        @NotNull
        public final j0 d() {
            return MandatorySystemGestures;
        }

        @NotNull
        public final j0 e() {
            return NavigationBars;
        }

        @NotNull
        public final j0 f() {
            return StatusBars;
        }

        @NotNull
        public final j0 g() {
            return SystemGestures;
        }

        @NotNull
        public final j0 h() {
            return TappableElement;
        }

        @NotNull
        public final j0 i() {
            return Waterfall;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    x getCurrent();

    @NotNull
    /* JADX INFO: renamed from: b */
    x getMaximum();
}
