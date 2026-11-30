package androidx.compose.foundation.selection;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h1;
import androidx.compose.foundation.k1;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import e0.l;
import e0.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e\u001aQ\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/Modifier;", "", "value", "Le0/m;", "interactionSource", "Landroidx/compose/foundation/e1;", "indication", "enabled", "Ld3/j;", "role", "Lkotlin/Function1;", "", "onValueChange", "a", "(Landroidx/compose/ui/Modifier;ZLe0/m;Landroidx/compose/foundation/e1;ZLd3/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Lf3/a;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lkotlin/Function0;", "onClick", "b", "(Landroidx/compose/ui/Modifier;Lf3/a;Le0/m;Landroidx/compose/foundation/e1;ZLd3/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,702:1\n110#2:703\n110#2:704\n110#2:722\n110#2:723\n692#3,17:705\n692#3,17:724\n*S KotlinDebug\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n75#1:703\n157#1:704\n408#1:722\n493#1:723\n228#1:705,17\n568#1:724,17\n*E\n"})
public final class c {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n232#3,9:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class a implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f4126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1 f4127e;

        public a(e1 e1Var, boolean z6, boolean z7, j jVar, Function1 function1) {
            this.f4123a = e1Var;
            this.f4124b = z6;
            this.f4125c = z7;
            this.f4126d = jVar;
            this.f4127e = function1;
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
            Modifier modifierThen = h1.d(Modifier.INSTANCE, mVar, this.f4123a).then(new ToggleableElement(this.f4124b, mVar, null, false, this.f4125c, this.f4126d, this.f4127e, null));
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n572#3,9:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class b implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f3.a f4129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f4131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f4132e;

        public b(e1 e1Var, f3.a aVar, boolean z6, j jVar, Function0 function0) {
            this.f4128a = e1Var;
            this.f4129b = aVar;
            this.f4130c = z6;
            this.f4131d = jVar;
            this.f4132e = function0;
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
            Modifier modifierThen = h1.d(Modifier.INSTANCE, mVar, this.f4128a).then(new TriStateToggleableElement(this.f4129b, mVar, null, false, this.f4130c, this.f4131d, this.f4132e, null));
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

    public static final Modifier a(Modifier modifier, boolean z6, m mVar, e1 e1Var, boolean z7, j jVar, Function1<? super Boolean, Unit> function1) {
        Modifier modifierThen;
        if (e1Var instanceof k1) {
            modifierThen = new ToggleableElement(z6, mVar, (k1) e1Var, false, z7, jVar, function1, null);
        } else if (e1Var == null) {
            modifierThen = new ToggleableElement(z6, mVar, null, false, z7, jVar, function1, null);
        } else {
            modifierThen = mVar != null ? h1.d(Modifier.INSTANCE, mVar, e1Var).then(new ToggleableElement(z6, mVar, null, false, z7, jVar, function1, null)) : androidx.compose.ui.c.c(Modifier.INSTANCE, null, new a(e1Var, z6, z7, jVar, function1), 1, null);
        }
        return modifier.then(modifierThen);
    }

    public static final Modifier b(Modifier modifier, f3.a aVar, m mVar, e1 e1Var, boolean z6, j jVar, Function0<Unit> function0) {
        Modifier modifierThen;
        if (e1Var instanceof k1) {
            modifierThen = new TriStateToggleableElement(aVar, mVar, (k1) e1Var, false, z6, jVar, function0, null);
        } else if (e1Var == null) {
            modifierThen = new TriStateToggleableElement(aVar, mVar, null, false, z6, jVar, function0, null);
        } else {
            modifierThen = mVar != null ? h1.d(Modifier.INSTANCE, mVar, e1Var).then(new TriStateToggleableElement(aVar, mVar, null, false, z6, jVar, function0, null)) : androidx.compose.ui.c.c(Modifier.INSTANCE, null, new b(e1Var, aVar, z6, jVar, function0), 1, null);
        }
        return modifier.then(modifierThen);
    }
}
