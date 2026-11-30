package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "Lf0/k;", "interactionSource", "Landroidx/compose/foundation/e1;", "indication", "d", "(Landroidx/compose/ui/e;Lf0/k;Landroidx/compose/foundation/e1;)Landroidx/compose/ui/e;", "Ln1/w2;", "a", "Ln1/w2;", "c", "()Ln1/w2;", "LocalIndication", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,348:1\n110#2:349\n*S KotlinDebug\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n182#1:349\n*E\n"})
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<e1> f3381a = p008n1.h0.h(null, new Function0() { // from class: androidx.compose.foundation.g1
        public final Object invoke() {
            return h1.b();
        }
    }, 1, null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n1#1,110:1\n183#2,4:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ f0.k f3382l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ e1 f3383p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(f0.k kVar, e1 e1Var) {
            super(1);
            this.f3382l = kVar;
            this.f3383p = e1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("indication");
            y1Var.getProperties().a("interactionSource", this.f3382l);
            y1Var.getProperties().a("indication", this.f3383p);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt$indication$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,348:1\n1282#2,6:349\n*S KotlinDebug\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt$indication$2\n*L\n179#1:349,6\n*E\n"})
    static final class b implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f3384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f0.k f3385b;

        b(e1 e1Var, f0.k kVar) {
            this.f3384a = e1Var;
            this.f3385b = kVar;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(-353972293);
            if (p008n1.w.P()) {
                p008n1.w.Y(-353972293, i6, -1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:176)");
            }
            f1 f1VarA = this.f3384a.a(this.f3385b, mVar, 0);
            boolean zChanged = mVar.changed(f1VarA);
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new i1(f1VarA);
                mVar.G(objN);
            }
            i1 i1Var = (i1) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return i1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 b() {
        return m0.f4184a;
    }

    @NotNull
    public static final p008n1.w2<e1> c() {
        return f3381a;
    }

    @NotNull
    public static final androidx.compose.ui.e d(@NotNull androidx.compose.ui.e eVar, @NotNull f0.k kVar, @Nullable e1 e1Var) {
        if (e1Var == null) {
            return eVar;
        }
        if (e1Var instanceof k1) {
            return eVar.then(new IndicationModifierElement(kVar, (k1) e1Var));
        }
        return androidx.compose.ui.c.b(eVar, androidx.compose.ui.platform.w1.b() ? new a(kVar, e1Var) : androidx.compose.ui.platform.w1.a(), new b(e1Var, kVar));
    }
}
