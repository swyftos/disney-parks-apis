package androidx.compose.foundation.selection;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h1;
import androidx.compose.foundation.j0;
import androidx.compose.foundation.k1;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import f0.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.j;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\f\u001aW\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000f\u0010\u0010\u001aQ\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/e;", "", "value", "enabled", "Lg3/j;", "role", "Lf0/m;", "interactionSource", "Lkotlin/Function1;", "", "onValueChange", "b", "(Landroidx/compose/ui/e;ZZLg3/j;Lf0/m;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;", "Landroidx/compose/foundation/e1;", "indication", "a", "(Landroidx/compose/ui/e;ZLf0/m;Landroidx/compose/foundation/e1;ZLg3/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;", "Li3/a;", "state", "Lkotlin/Function0;", "onClick", "d", "(Landroidx/compose/ui/e;Li3/a;Lf0/m;Landroidx/compose/foundation/e1;ZLg3/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,702:1\n110#2:703\n110#2:704\n110#2:722\n110#2:723\n692#3,17:705\n692#3,17:724\n*S KotlinDebug\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n75#1:703\n157#1:704\n408#1:722\n493#1:723\n228#1:705,17\n568#1:724,17\n*E\n"})
public final class c {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt$toggleable$4\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,702:1\n75#2:703\n1282#3,6:704\n*S KotlinDebug\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt$toggleable$4\n*L\n165#1:703\n175#1:704,6\n*E\n"})
    static final class a implements Function3<androidx.compose.ui.e, m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0.m f4319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f4322d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f4323e;

        /* JADX WARN: Multi-variable type inference failed */
        a(f0.m mVar, boolean z5, boolean z6, j jVar, Function1<? super Boolean, Unit> function1) {
            this.f4319a = mVar;
            this.f4320b = z5;
            this.f4321c = z6;
            this.f4322d = jVar;
            this.f4323e = function1;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, m mVar, int i6) {
            mVar.s(-903613902);
            if (w.P()) {
                w.Y(-903613902, i6, -1, "androidx.compose.foundation.selection.toggleable.<anonymous> (Toggleable.kt:164)");
            }
            e1 e1Var = (e1) mVar.l(h1.c());
            f0.m mVar2 = this.f4319a;
            if (mVar2 == null) {
                if (e1Var instanceof k1) {
                    mVar.s(1293450877);
                    mVar.q();
                    mVar2 = null;
                } else {
                    mVar.s(1293607799);
                    Object objN = mVar.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = l.a();
                        mVar.G(objN);
                    }
                    mVar2 = (f0.m) objN;
                    mVar.q();
                }
            }
            androidx.compose.ui.e eVarA = c.a(androidx.compose.ui.e.INSTANCE, this.f4320b, mVar2, e1Var, this.f4321c, this.f4322d, this.f4323e);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarA;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n232#3,9:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class b implements Function3<androidx.compose.ui.e, m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f4327d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1 f4328e;

        public b(e1 e1Var, boolean z5, boolean z6, j jVar, Function1 function1) {
            this.f4324a = e1Var;
            this.f4325b = z5;
            this.f4326c = z6;
            this.f4327d = jVar;
            this.f4328e = function1;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, m mVar, int i6) {
            mVar.s(-1525724089);
            if (w.P()) {
                w.Y(-1525724089, i6, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = l.a();
                mVar.G(objN);
            }
            f0.m mVar2 = (f0.m) objN;
            androidx.compose.ui.e eVarThen = h1.d(androidx.compose.ui.e.INSTANCE, mVar2, this.f4324a).then(new ToggleableElement(this.f4325b, mVar2, null, false, this.f4326c, this.f4327d, this.f4328e, null));
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarThen;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.selection.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,110:1\n158#2,6:111\n*E\n"})
    public static final class C0042c extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f4329l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f4330p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j f4331q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function1 f4332r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0042c(boolean z5, boolean z6, j jVar, Function1 function1) {
            super(1);
            this.f4329l = z5;
            this.f4330p = z6;
            this.f4331q = jVar;
            this.f4332r = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("toggleable");
            y1Var.getProperties().a("value", Boolean.valueOf(this.f4329l));
            y1Var.getProperties().a("enabled", Boolean.valueOf(this.f4330p));
            y1Var.getProperties().a("role", this.f4331q);
            y1Var.getProperties().a("onValueChange", this.f4332r);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n572#3,9:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class d implements Function3<androidx.compose.ui.e, m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i3.a f4334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f4336d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f4337e;

        public d(e1 e1Var, i3.a aVar, boolean z5, j jVar, Function0 function0) {
            this.f4333a = e1Var;
            this.f4334b = aVar;
            this.f4335c = z5;
            this.f4336d = jVar;
            this.f4337e = function0;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, m mVar, int i6) {
            mVar.s(-1525724089);
            if (w.P()) {
                w.Y(-1525724089, i6, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = l.a();
                mVar.G(objN);
            }
            f0.m mVar2 = (f0.m) objN;
            androidx.compose.ui.e eVarThen = h1.d(androidx.compose.ui.e.INSTANCE, mVar2, this.f4333a).then(new TriStateToggleableElement(this.f4334b, mVar2, null, false, this.f4335c, this.f4336d, this.f4337e, null));
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarThen;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, boolean z5, @Nullable f0.m mVar, @Nullable e1 e1Var, boolean z6, @Nullable j jVar, @NotNull Function1<? super Boolean, Unit> function1) {
        androidx.compose.ui.e eVarThen;
        if (e1Var instanceof k1) {
            eVarThen = new ToggleableElement(z5, mVar, (k1) e1Var, false, z6, jVar, function1, null);
        } else if (e1Var == null) {
            eVarThen = new ToggleableElement(z5, mVar, null, false, z6, jVar, function1, null);
        } else {
            eVarThen = mVar != null ? h1.d(androidx.compose.ui.e.INSTANCE, mVar, e1Var).then(new ToggleableElement(z5, mVar, null, false, z6, jVar, function1, null)) : androidx.compose.ui.c.c(androidx.compose.ui.e.INSTANCE, null, new b(e1Var, z5, z6, jVar, function1), 1, null);
        }
        return eVar.then(eVarThen);
    }

    @NotNull
    public static final androidx.compose.ui.e b(@NotNull androidx.compose.ui.e eVar, boolean z5, boolean z6, @Nullable j jVar, @Nullable f0.m mVar, @NotNull Function1<? super Boolean, Unit> function1) {
        if (j0.isNonComposedClickableEnabled) {
            return eVar.then(new ToggleableElement(z5, mVar, null, true, z6, jVar, function1, null));
        }
        return androidx.compose.ui.c.b(eVar, w1.b() ? new C0042c(z5, z6, jVar, function1) : w1.a(), new a(mVar, z5, z6, jVar, function1));
    }

    public static /* synthetic */ androidx.compose.ui.e c(androidx.compose.ui.e eVar, boolean z5, boolean z6, j jVar, f0.m mVar, Function1 function1, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = true;
        }
        return b(eVar, z5, z6, (i6 & 4) != 0 ? null : jVar, (i6 & 8) != 0 ? null : mVar, function1);
    }

    @NotNull
    public static final androidx.compose.ui.e d(@NotNull androidx.compose.ui.e eVar, @NotNull i3.a aVar, @Nullable f0.m mVar, @Nullable e1 e1Var, boolean z5, @Nullable j jVar, @NotNull Function0<Unit> function0) {
        androidx.compose.ui.e eVarThen;
        if (e1Var instanceof k1) {
            eVarThen = new TriStateToggleableElement(aVar, mVar, (k1) e1Var, false, z5, jVar, function0, null);
        } else if (e1Var == null) {
            eVarThen = new TriStateToggleableElement(aVar, mVar, null, false, z5, jVar, function0, null);
        } else {
            eVarThen = mVar != null ? h1.d(androidx.compose.ui.e.INSTANCE, mVar, e1Var).then(new TriStateToggleableElement(aVar, mVar, null, false, z5, jVar, function0, null)) : androidx.compose.ui.c.c(androidx.compose.ui.e.INSTANCE, null, new d(e1Var, aVar, z5, jVar, function0), 1, null);
        }
        return eVar.then(eVarThen);
    }
}
