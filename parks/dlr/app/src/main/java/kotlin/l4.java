package kotlin;

import a0.g0;
import a0.k;
import a0.l;
import androidx.compose.ui.graphics.i0;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Lc1/l4;", "", "<init>", "()V", "Lx3/h;", "b", "F", "()F", "Elevation", "La0/k;", "", "c", "La0/k;", "a", "()La0/k;", "AnimationSpec", "Landroidx/compose/ui/graphics/i0;", "(Ln1/m;I)J", "scrimColor", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,590:1\n113#2:591\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetDefaults\n*L\n519#1:591\n*E\n"})
public final class l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l4 f9338a = new l4();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation = h.h(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final k<Float> AnimationSpec = l.l(300, 0, g0.d(), 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9341d = 8;

    private l4() {
    }

    @NotNull
    public final k<Float> a() {
        return AnimationSpec;
    }

    public final float b() {
        return Elevation;
    }

    @JvmName(name = "getScrimColor")
    public final long c(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-112572414, i6, -1, "androidx.compose.material.ModalBottomSheetDefaults.<get-scrimColor> (ModalBottomSheet.kt:522)");
        }
        long jQ = i0.q(z3.f10204a.a(mVar, 6).i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (w.P()) {
            w.X();
        }
        return jQ;
    }
}
