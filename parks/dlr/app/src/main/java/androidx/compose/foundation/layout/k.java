package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "", "ratio", "", "matchHeightConstraintsFirst", "a", "(Landroidx/compose/ui/e;FZ)Landroidx/compose/ui/e;", "Lx3/b;", "", "width", "height", "c", "(JII)Z", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,240:1\n110#2:241\n*S KotlinDebug\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioKt\n*L\n65#1:241\n*E\n"})
public final class k {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioKt\n*L\n1#1,110:1\n66#2,4:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3668l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f3669p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f6, boolean z5) {
            super(1);
            this.f3668l = f6;
            this.f3669p = z5;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("aspectRatio");
            y1Var.getProperties().a("ratio", Float.valueOf(this.f3668l));
            y1Var.getProperties().a("matchHeightConstraintsFirst", Boolean.valueOf(this.f3669p));
        }
    }

    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, float f6, boolean z5) {
        return eVar.then(new AspectRatioElement(f6, z5, androidx.compose.ui.platform.w1.b() ? new a(f6, z5) : androidx.compose.ui.platform.w1.a()));
    }

    public static /* synthetic */ androidx.compose.ui.e b(androidx.compose.ui.e eVar, float f6, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return a(eVar, f6, z5);
    }

    public static final boolean c(long j6, int i6, int i7) {
        int iN = x3.b.n(j6);
        if (i6 > x3.b.l(j6) || iN > i6) {
            return false;
        }
        return i7 <= x3.b.k(j6) && x3.b.m(j6) <= i7;
    }
}
