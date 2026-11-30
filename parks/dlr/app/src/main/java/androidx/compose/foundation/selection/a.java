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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\f\u001aQ\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/e;", "", "selected", "enabled", "Lg3/j;", "role", "Lf0/m;", "interactionSource", "Lkotlin/Function0;", "", "onClick", "c", "(Landroidx/compose/ui/e;ZZLg3/j;Lf0/m;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "Landroidx/compose/foundation/e1;", "indication", "a", "(Landroidx/compose/ui/e;ZLf0/m;Landroidx/compose/foundation/e1;ZLg3/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,371:1\n110#2:372\n110#2:373\n692#3,17:374\n*S KotlinDebug\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n77#1:372\n163#1:373\n238#1:374,17\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.compose.foundation.selection.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSelectable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt$selectable$4\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,371:1\n75#2:372\n1282#3,6:373\n*S KotlinDebug\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt$selectable$4\n*L\n171#1:372\n181#1:373,6\n*E\n"})
    static final class C0041a implements Function3<androidx.compose.ui.e, m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0.m f4305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f4308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4309e;

        C0041a(f0.m mVar, boolean z5, boolean z6, j jVar, Function0<Unit> function0) {
            this.f4305a = mVar;
            this.f4306b = z5;
            this.f4307c = z6;
            this.f4308d = jVar;
            this.f4309e = function0;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, m mVar, int i6) {
            mVar.s(-1776728079);
            if (w.P()) {
                w.Y(-1776728079, i6, -1, "androidx.compose.foundation.selection.selectable.<anonymous> (Selectable.kt:170)");
            }
            e1 e1Var = (e1) mVar.l(h1.c());
            f0.m mVar2 = this.f4305a;
            if (mVar2 == null) {
                if (e1Var instanceof k1) {
                    mVar.s(670948446);
                    mVar.q();
                    mVar2 = null;
                } else {
                    mVar.s(671105368);
                    Object objN = mVar.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = l.a();
                        mVar.G(objN);
                    }
                    mVar2 = (f0.m) objN;
                    mVar.q();
                }
            }
            androidx.compose.ui.e eVarA = a.a(androidx.compose.ui.e.INSTANCE, this.f4306b, mVar2, e1Var, this.f4307c, this.f4308d, this.f4309e);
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
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n242#3,9:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class b implements Function3<androidx.compose.ui.e, m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f4313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f4314e;

        public b(e1 e1Var, boolean z5, boolean z6, j jVar, Function0 function0) {
            this.f4310a = e1Var;
            this.f4311b = z5;
            this.f4312c = z6;
            this.f4313d = jVar;
            this.f4314e = function0;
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
            androidx.compose.ui.e eVarThen = h1.d(androidx.compose.ui.e.INSTANCE, mVar2, this.f4310a).then(new SelectableElement(this.f4311b, mVar2, null, false, this.f4312c, this.f4313d, this.f4314e, null));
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n1#1,110:1\n164#2,6:111\n*E\n"})
    public static final class c extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f4315l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f4316p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j f4317q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function0 f4318r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z5, boolean z6, j jVar, Function0 function0) {
            super(1);
            this.f4315l = z5;
            this.f4316p = z6;
            this.f4317q = jVar;
            this.f4318r = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("selectable");
            y1Var.getProperties().a("selected", Boolean.valueOf(this.f4315l));
            y1Var.getProperties().a("enabled", Boolean.valueOf(this.f4316p));
            y1Var.getProperties().a("role", this.f4317q);
            y1Var.getProperties().a("onClick", this.f4318r);
        }
    }

    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, boolean z5, @Nullable f0.m mVar, @Nullable e1 e1Var, boolean z6, @Nullable j jVar, @NotNull Function0<Unit> function0) {
        androidx.compose.ui.e eVarThen;
        if (e1Var instanceof k1) {
            eVarThen = new SelectableElement(z5, mVar, (k1) e1Var, false, z6, jVar, function0, null);
        } else if (e1Var == null) {
            eVarThen = new SelectableElement(z5, mVar, null, false, z6, jVar, function0, null);
        } else {
            eVarThen = mVar != null ? h1.d(androidx.compose.ui.e.INSTANCE, mVar, e1Var).then(new SelectableElement(z5, mVar, null, false, z6, jVar, function0, null)) : androidx.compose.ui.c.c(androidx.compose.ui.e.INSTANCE, null, new b(e1Var, z5, z6, jVar, function0), 1, null);
        }
        return eVar.then(eVarThen);
    }

    public static /* synthetic */ androidx.compose.ui.e b(androidx.compose.ui.e eVar, boolean z5, f0.m mVar, e1 e1Var, boolean z6, j jVar, Function0 function0, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            z6 = true;
        }
        boolean z7 = z6;
        if ((i6 & 16) != 0) {
            jVar = null;
        }
        return a(eVar, z5, mVar, e1Var, z7, jVar, function0);
    }

    @NotNull
    public static final androidx.compose.ui.e c(@NotNull androidx.compose.ui.e eVar, boolean z5, boolean z6, @Nullable j jVar, @Nullable f0.m mVar, @NotNull Function0<Unit> function0) {
        if (j0.isNonComposedClickableEnabled) {
            return eVar.then(new SelectableElement(z5, mVar, null, true, z6, jVar, function0, null));
        }
        return androidx.compose.ui.c.b(eVar, w1.b() ? new c(z5, z6, jVar, function0) : w1.a(), new C0041a(mVar, z5, z6, jVar, function0));
    }

    public static /* synthetic */ androidx.compose.ui.e d(androidx.compose.ui.e eVar, boolean z5, boolean z6, j jVar, f0.m mVar, Function0 function0, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = true;
        }
        return c(eVar, z5, z6, (i6 & 4) != 0 ? null : jVar, (i6 & 8) != 0 ? null : mVar, function0);
    }
}
