package androidx.compose.foundation.selection;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h1;
import androidx.compose.foundation.k1;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import e0.l;
import e0.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aQ\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/Modifier;", "", "selected", "Le0/m;", "interactionSource", "Landroidx/compose/foundation/e1;", "indication", "enabled", "Ld3/j;", "role", "Lkotlin/Function0;", "", "onClick", "a", "(Landroidx/compose/ui/Modifier;ZLe0/m;Landroidx/compose/foundation/e1;ZLd3/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,371:1\n110#2:372\n110#2:373\n692#3,17:374\n*S KotlinDebug\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n77#1:372\n163#1:373\n238#1:374,17\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.compose.foundation.selection.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n242#3,9:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class C0044a implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f4121d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f4122e;

        public C0044a(e1 e1Var, boolean z6, boolean z7, j jVar, Function0 function0) {
            this.f4118a = e1Var;
            this.f4119b = z6;
            this.f4120c = z7;
            this.f4121d = jVar;
            this.f4122e = function0;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(-1525724089);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1525724089, i6, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = l.a();
                composer.I(objO);
            }
            m mVar = (m) objO;
            Modifier modifierThen = h1.d(Modifier.INSTANCE, mVar, this.f4118a).then(new SelectableElement(this.f4119b, mVar, null, false, this.f4120c, this.f4121d, this.f4122e, null));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierThen;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    public static final Modifier a(Modifier modifier, boolean z6, m mVar, e1 e1Var, boolean z7, j jVar, Function0<Unit> function0) {
        Modifier modifierThen;
        if (e1Var instanceof k1) {
            modifierThen = new SelectableElement(z6, mVar, (k1) e1Var, false, z7, jVar, function0, null);
        } else if (e1Var == null) {
            modifierThen = new SelectableElement(z6, mVar, null, false, z7, jVar, function0, null);
        } else {
            modifierThen = mVar != null ? h1.d(Modifier.INSTANCE, mVar, e1Var).then(new SelectableElement(z6, mVar, null, false, z7, jVar, function0, null)) : androidx.compose.ui.c.c(Modifier.INSTANCE, null, new C0044a(e1Var, z6, z7, jVar, function0), 1, null);
        }
        return modifier.then(modifierThen);
    }

    public static /* synthetic */ Modifier b(Modifier modifier, boolean z6, m mVar, e1 e1Var, boolean z7, j jVar, Function0 function0, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            z7 = true;
        }
        boolean z8 = z7;
        if ((i6 & 16) != 0) {
            jVar = null;
        }
        return a(modifier, z6, mVar, e1Var, z8, jVar, function0);
    }
}
