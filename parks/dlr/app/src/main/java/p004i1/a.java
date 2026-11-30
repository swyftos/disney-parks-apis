package p004i1;

import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\r\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0011\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0017"}, d2 = {"Li1/a;", "", "<init>", "()V", "Lx3/h;", "b", "F", "f", "()F", "TonalElevation", "Landroidx/compose/ui/graphics/x1;", "c", "(Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "a", "(Ln1/m;I)J", "containerColor", "iconContentColor", "e", "titleContentColor", "d", "textContentColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,513:1\n113#2:514\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogDefaults\n*L\n241#1:514\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f12637a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TonalElevation = h.h(0);

    private a() {
    }

    @JvmName(name = "getContainerColor")
    public final long a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(616766901, i6, -1, "androidx.compose.material3.AlertDialogDefaults.<get-containerColor> (AlertDialog.kt:225)");
        }
        long jN = h2.n(p.f18618a.c(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @JvmName(name = "getIconContentColor")
    public final long b(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1646653461, i6, -1, "androidx.compose.material3.AlertDialogDefaults.<get-iconContentColor> (AlertDialog.kt:229)");
        }
        long jN = h2.n(p.f18618a.g(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @JvmName(name = "getShape")
    @NotNull
    public final x1 c(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-952504159, i6, -1, "androidx.compose.material3.AlertDialogDefaults.<get-shape> (AlertDialog.kt:221)");
        }
        x1 x1VarI = vc.i(p.f18618a.d(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    @JvmName(name = "getTextContentColor")
    public final long d(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1729845653, i6, -1, "androidx.compose.material3.AlertDialogDefaults.<get-textContentColor> (AlertDialog.kt:237)");
        }
        long jN = h2.n(p.f18618a.h(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @JvmName(name = "getTitleContentColor")
    public final long e(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(247083549, i6, -1, "androidx.compose.material3.AlertDialogDefaults.<get-titleContentColor> (AlertDialog.kt:233)");
        }
        long jN = h2.n(p.f18618a.e(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    public final float f() {
        return TonalElevation;
    }
}
