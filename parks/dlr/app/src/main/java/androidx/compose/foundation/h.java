package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/x1;", "shape", "c", "(Landroidx/compose/ui/e;JLandroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/e;", "Landroidx/compose/ui/graphics/a0;", "brush", "", "alpha", "a", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/a0;Landroidx/compose/ui/graphics/x1;F)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Background.kt\nandroidx/compose/foundation/BackgroundKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,209:1\n110#2:210\n110#2:211\n*S KotlinDebug\n*F\n+ 1 Background.kt\nandroidx/compose/foundation/BackgroundKt\n*L\n57#1:210\n88#1:211\n*E\n"})
public final class h {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Background.kt\nandroidx/compose/foundation/BackgroundKt\n*L\n1#1,110:1\n89#2,5:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3375l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.a0 f3376p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.x1 f3377q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f6, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.x1 x1Var) {
            super(1);
            this.f3375l = f6;
            this.f3376p = a0Var;
            this.f3377q = x1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("background");
            y1Var.getProperties().a("alpha", Float.valueOf(this.f3375l));
            y1Var.getProperties().a("brush", this.f3376p);
            y1Var.getProperties().a("shape", this.f3377q);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Background.kt\nandroidx/compose/foundation/BackgroundKt\n*L\n1#1,110:1\n58#2,5:111\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f3378l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.x1 f3379p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j6, androidx.compose.ui.graphics.x1 x1Var) {
            super(1);
            this.f3378l = j6;
            this.f3379p = x1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("background");
            y1Var.e(androidx.compose.ui.graphics.i0.m(this.f3378l));
            y1Var.getProperties().a("color", androidx.compose.ui.graphics.i0.m(this.f3378l));
            y1Var.getProperties().a("shape", this.f3379p);
        }
    }

    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, @NotNull androidx.compose.ui.graphics.a0 a0Var, @NotNull androidx.compose.ui.graphics.x1 x1Var, float f6) {
        return eVar.then(new BackgroundElement(0L, a0Var, f6, x1Var, androidx.compose.ui.platform.w1.b() ? new a(f6, a0Var, x1Var) : androidx.compose.ui.platform.w1.a(), 1, null));
    }

    public static /* synthetic */ androidx.compose.ui.e b(androidx.compose.ui.e eVar, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.x1 x1Var, float f6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            x1Var = androidx.compose.ui.graphics.q1.a();
        }
        if ((i6 & 4) != 0) {
            f6 = 1.0f;
        }
        return a(eVar, a0Var, x1Var, f6);
    }

    @NotNull
    public static final androidx.compose.ui.e c(@NotNull androidx.compose.ui.e eVar, long j6, @NotNull androidx.compose.ui.graphics.x1 x1Var) {
        return eVar.then(new BackgroundElement(j6, null, 1.0f, x1Var, androidx.compose.ui.platform.w1.b() ? new b(j6, x1Var) : androidx.compose.ui.platform.w1.a(), 2, null));
    }

    public static /* synthetic */ androidx.compose.ui.e d(androidx.compose.ui.e eVar, long j6, androidx.compose.ui.graphics.x1 x1Var, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            x1Var = androidx.compose.ui.graphics.q1.a();
        }
        return c(eVar, j6, x1Var);
    }
}
