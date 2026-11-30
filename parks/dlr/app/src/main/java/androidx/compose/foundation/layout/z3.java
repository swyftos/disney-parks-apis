package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a6\u0010\u0010\u001a\u00020\u0000*\u00020\u00002!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\" \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/e;", "Landroidx/compose/foundation/layout/u3;", "insets", "g", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/u3;)Landroidx/compose/ui/e;", "d", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "c", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/s2;)Landroidx/compose/ui/e;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "consumedWindowInsets", "", "block", "f", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;", "Ly2/l;", "a", "Ly2/l;", "e", "()Ly2/l;", "ModifierLocalConsumedWindowInsets", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,623:1\n110#2:624\n110#2:625\n110#2:626\n110#2:627\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n75#1:624\n96#1:625\n120#1:626\n137#1:627\n*E\n"})
public final class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final y2.l<u3> f3879a = y2.e.a(new Function0() { // from class: androidx.compose.foundation.layout.y3
        public final Object invoke() {
            return z3.b();
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n1#1,110:1\n97#2,3:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ u3 f3880l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(u3 u3Var) {
            super(1);
            this.f3880l = u3Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("consumeWindowInsets");
            y1Var.getProperties().a("insets", this.f3880l);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n1#1,110:1\n121#2,3:111\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ s2 f3881l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s2 s2Var) {
            super(1);
            this.f3881l = s2Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("consumeWindowInsets");
            y1Var.getProperties().a("paddingValues", this.f3881l);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$consumeWindowInsets$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,623:1\n1282#2,6:624\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$consumeWindowInsets$2\n*L\n101#1:624,6\n*E\n"})
    static final class c implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u3 f3882a;

        c(u3 u3Var) {
            this.f3882a = u3Var;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(788931215);
            if (p008n1.w.P()) {
                p008n1.w.Y(788931215, i6, -1, "androidx.compose.foundation.layout.consumeWindowInsets.<anonymous> (WindowInsetsPadding.kt:100)");
            }
            boolean zChanged = mVar.changed(this.f3882a);
            u3 u3Var = this.f3882a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new p3(u3Var);
                mVar.G(objN);
            }
            p3 p3Var = (p3) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return p3Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$consumeWindowInsets$4\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,623:1\n1282#2,6:624\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$consumeWindowInsets$4\n*L\n125#1:624,6\n*E\n"})
    static final class d implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s2 f3883a;

        d(s2 s2Var) {
            this.f3883a = s2Var;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(114694318);
            if (p008n1.w.P()) {
                p008n1.w.Y(114694318, i6, -1, "androidx.compose.foundation.layout.consumeWindowInsets.<anonymous> (WindowInsetsPadding.kt:124)");
            }
            boolean zChanged = mVar.changed(this.f3883a);
            s2 s2Var = this.f3883a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new t2(s2Var);
                mVar.G(objN);
            }
            t2 t2Var = (t2) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return t2Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n1#1,110:1\n138#2,3:111\n*E\n"})
    public static final class e extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1 f3884l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function1 function1) {
            super(1);
            this.f3884l = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("onConsumedWindowInsetsChanged");
            y1Var.getProperties().a("block", this.f3884l);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,623:1\n1282#2,6:624\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$2\n*L\n142#1:624,6\n*E\n"})
    static final class f implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<u3, Unit> f3885a;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super u3, Unit> function1) {
            this.f3885a = function1;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(-1608161351);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1608161351, i6, -1, "androidx.compose.foundation.layout.onConsumedWindowInsetsChanged.<anonymous> (WindowInsetsPadding.kt:141)");
            }
            boolean zChanged = mVar.changed(this.f3885a);
            Function1<u3, Unit> function1 = this.f3885a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new i0(function1);
                mVar.G(objN);
            }
            i0 i0Var = (i0) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return i0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt\n*L\n1#1,110:1\n76#2,3:111\n*E\n"})
    public static final class g extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ u3 f3886l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(u3 u3Var) {
            super(1);
            this.f3886l = u3Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("windowInsetsPadding");
            y1Var.getProperties().a("insets", this.f3886l);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$windowInsetsPadding$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,623:1\n1282#2,6:624\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/WindowInsetsPaddingKt$windowInsetsPadding$2\n*L\n80#1:624,6\n*E\n"})
    static final class h implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u3 f3887a;

        h(u3 u3Var) {
            this.f3887a = u3Var;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(-1415685722);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1415685722, i6, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.kt:79)");
            }
            boolean zChanged = mVar.changed(this.f3887a);
            u3 u3Var = this.f3887a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new q1(u3Var);
                mVar.G(objN);
            }
            q1 q1Var = (q1) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return q1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3 b() {
        return x3.a(0, 0, 0, 0);
    }

    @NotNull
    public static final androidx.compose.ui.e c(@NotNull androidx.compose.ui.e eVar, @NotNull s2 s2Var) {
        return androidx.compose.ui.c.b(eVar, androidx.compose.ui.platform.w1.b() ? new b(s2Var) : androidx.compose.ui.platform.w1.a(), new d(s2Var));
    }

    @NotNull
    public static final androidx.compose.ui.e d(@NotNull androidx.compose.ui.e eVar, @NotNull u3 u3Var) {
        return androidx.compose.ui.c.b(eVar, androidx.compose.ui.platform.w1.b() ? new a(u3Var) : androidx.compose.ui.platform.w1.a(), new c(u3Var));
    }

    @NotNull
    public static final y2.l<u3> e() {
        return f3879a;
    }

    @NotNull
    public static final androidx.compose.ui.e f(@NotNull androidx.compose.ui.e eVar, @NotNull Function1<? super u3, Unit> function1) {
        return androidx.compose.ui.c.b(eVar, androidx.compose.ui.platform.w1.b() ? new e(function1) : androidx.compose.ui.platform.w1.a(), new f(function1));
    }

    @NotNull
    public static final androidx.compose.ui.e g(@NotNull androidx.compose.ui.e eVar, @NotNull u3 u3Var) {
        return androidx.compose.ui.c.b(eVar, androidx.compose.ui.platform.w1.b() ? new g(u3Var) : androidx.compose.ui.platform.w1.a(), new h(u3Var));
    }
}
