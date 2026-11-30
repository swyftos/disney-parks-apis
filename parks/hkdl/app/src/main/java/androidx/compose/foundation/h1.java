package androidx.compose.foundation;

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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/Modifier;", "Le0/k;", "interactionSource", "Landroidx/compose/foundation/e1;", "indication", "d", "(Landroidx/compose/ui/Modifier;Le0/k;Landroidx/compose/foundation/e1;)Landroidx/compose/ui/Modifier;", "Lk1/g2;", "a", "Lk1/g2;", "c", "()Lk1/g2;", "LocalIndication", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,348:1\n110#2:349\n*S KotlinDebug\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n182#1:349\n*E\n"})
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p008k1.g2<e1> f3199a = p008k1.b0.h(null, new Function0() { // from class: androidx.compose.foundation.g1
        public final Object invoke() {
            return h1.b();
        }
    }, 1, null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n1#1,110:1\n183#2,4:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e0.k f3200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e1 f3201b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e0.k kVar, e1 e1Var) {
            super(1);
            this.f3200a = kVar;
            this.f3201b = e1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("indication");
            y1Var.getProperties().a("interactionSource", this.f3200a);
            y1Var.getProperties().a("indication", this.f3201b);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt$indication$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,348:1\n1282#2,6:349\n*S KotlinDebug\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt$indication$2\n*L\n179#1:349,6\n*E\n"})
    static final class b implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f3202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0.k f3203b;

        b(e1 e1Var, e0.k kVar) {
            this.f3202a = e1Var;
            this.f3203b = kVar;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(-353972293);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-353972293, i6, -1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:176)");
            }
            f1 f1VarB = this.f3202a.b(this.f3203b, composer, 0);
            boolean zChanged = composer.changed(f1VarB);
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new i1(f1VarB);
                composer.I(objO);
            }
            i1 i1Var = (i1) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return i1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 b() {
        return m0.f3997a;
    }

    public static final p008k1.g2<e1> c() {
        return f3199a;
    }

    public static final Modifier d(Modifier modifier, e0.k kVar, e1 e1Var) {
        if (e1Var == null) {
            return modifier;
        }
        if (e1Var instanceof k1) {
            return modifier.then(new IndicationModifierElement(kVar, (k1) e1Var));
        }
        return androidx.compose.ui.c.b(modifier, androidx.compose.ui.platform.w1.b() ? new a(kVar, e1Var) : androidx.compose.ui.platform.w1.a(), new b(e1Var, kVar));
    }
}
