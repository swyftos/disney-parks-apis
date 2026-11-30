package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a6\u0010\u0010\u001a\u00020\u0000*\u00020\u00002!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\" \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/layout/s3;", "insets", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/s3;)Landroidx/compose/ui/Modifier;", "d", "Landroidx/compose/foundation/layout/r2;", "paddingValues", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/r2;)Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "consumedWindowInsets", "", "block", "f", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Lv2/l;", "a", "Lv2/l;", "e", "()Lv2/l;", "ModifierLocalConsumedWindowInsets", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,623:1\n110#2:624\n110#2:625\n110#2:626\n110#2:627\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n75#1:624\n96#1:625\n120#1:626\n137#1:627\n*E\n"})
public final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v2.l<s3> f3670a = v2.e.a(new Function0() { // from class: androidx.compose.foundation.layout.w3
        public final Object invoke() {
            return x3.b();
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n1#1,110:1\n97#2,3:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s3 f3671a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s3 s3Var) {
            super(1);
            this.f3671a = s3Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("consumeWindowInsets");
            y1Var.getProperties().a("insets", this.f3671a);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n1#1,110:1\n121#2,3:111\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r2 f3672a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(r2 r2Var) {
            super(1);
            this.f3672a = r2Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("consumeWindowInsets");
            y1Var.getProperties().a("paddingValues", this.f3672a);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$consumeWindowInsets$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,623:1\n1282#2,6:624\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$consumeWindowInsets$2\n*L\n101#1:624,6\n*E\n"})
    static final class c implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s3 f3673a;

        c(s3 s3Var) {
            this.f3673a = s3Var;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(788931215);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(788931215, i6, -1, "androidx.compose.foundation.layout.consumeWindowInsets.<anonymous> (WindowInsetsPadding.kt:100)");
            }
            boolean zChanged = composer.changed(this.f3673a);
            s3 s3Var = this.f3673a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new n3(s3Var);
                composer.I(objO);
            }
            n3 n3Var = (n3) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return n3Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$consumeWindowInsets$4\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,623:1\n1282#2,6:624\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$consumeWindowInsets$4\n*L\n125#1:624,6\n*E\n"})
    static final class d implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r2 f3674a;

        d(r2 r2Var) {
            this.f3674a = r2Var;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(114694318);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(114694318, i6, -1, "androidx.compose.foundation.layout.consumeWindowInsets.<anonymous> (WindowInsetsPadding.kt:124)");
            }
            boolean zChanged = composer.changed(this.f3674a);
            r2 r2Var = this.f3674a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new s2(r2Var);
                composer.I(objO);
            }
            s2 s2Var = (s2) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return s2Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n1#1,110:1\n138#2,3:111\n*E\n"})
    public static final class e extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f3675a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function1 function1) {
            super(1);
            this.f3675a = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("onConsumedWindowInsetsChanged");
            y1Var.getProperties().a("block", this.f3675a);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,623:1\n1282#2,6:624\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$2\n*L\n142#1:624,6\n*E\n"})
    static final class f implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<s3, Unit> f3676a;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super s3, Unit> function1) {
            this.f3676a = function1;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(-1608161351);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1608161351, i6, -1, "androidx.compose.foundation.layout.onConsumedWindowInsetsChanged.<anonymous> (WindowInsetsPadding.kt:141)");
            }
            boolean zChanged = composer.changed(this.f3676a);
            Function1<s3, Unit> function1 = this.f3676a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new h0(function1);
                composer.I(objO);
            }
            h0 h0Var = (h0) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return h0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n1#1,110:1\n76#2,3:111\n*E\n"})
    public static final class g extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s3 f3677a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(s3 s3Var) {
            super(1);
            this.f3677a = s3Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("windowInsetsPadding");
            y1Var.getProperties().a("insets", this.f3677a);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$windowInsetsPadding$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,623:1\n1282#2,6:624\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$windowInsetsPadding$2\n*L\n80#1:624,6\n*E\n"})
    static final class h implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s3 f3678a;

        h(s3 s3Var) {
            this.f3678a = s3Var;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(-1415685722);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1415685722, i6, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.kt:79)");
            }
            boolean zChanged = composer.changed(this.f3678a);
            s3 s3Var = this.f3678a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new p1(s3Var);
                composer.I(objO);
            }
            p1 p1Var = (p1) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return p1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s3 b() {
        return v3.a(0, 0, 0, 0);
    }

    public static final Modifier c(Modifier modifier, r2 r2Var) {
        return androidx.compose.ui.c.b(modifier, androidx.compose.ui.platform.w1.b() ? new b(r2Var) : androidx.compose.ui.platform.w1.a(), new d(r2Var));
    }

    public static final Modifier d(Modifier modifier, s3 s3Var) {
        return androidx.compose.ui.c.b(modifier, androidx.compose.ui.platform.w1.b() ? new a(s3Var) : androidx.compose.ui.platform.w1.a(), new c(s3Var));
    }

    public static final v2.l<s3> e() {
        return f3670a;
    }

    public static final Modifier f(Modifier modifier, Function1<? super s3, Unit> function1) {
        return androidx.compose.ui.c.b(modifier, androidx.compose.ui.platform.w1.b() ? new e(function1) : androidx.compose.ui.platform.w1.a(), new f(function1));
    }

    public static final Modifier g(Modifier modifier, s3 s3Var) {
        return androidx.compose.ui.c.b(modifier, androidx.compose.ui.platform.w1.b() ? new g(s3Var) : androidx.compose.ui.platform.w1.a(), new h(s3Var));
    }
}
