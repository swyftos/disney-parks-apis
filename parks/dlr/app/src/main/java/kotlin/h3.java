package kotlin;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lc1/h3;", "", "<init>", "()V", "Lx3/h;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "Lc1/i3;", "a", "(FFFFLn1/m;II)Lc1/i3;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n113#2:399\n113#2:400\n113#2:401\n113#2:402\n113#2:403\n113#2:404\n113#2:405\n113#2:406\n1282#3,6:407\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n*L\n213#1:399\n214#1:400\n219#1:401\n220#1:402\n235#1:403\n236#1:404\n237#1:405\n238#1:406\n240#1:407,6\n*E\n"})
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h3 f9053a = new h3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9054b = 0;

    private h3() {
    }

    @NotNull
    public final i3 a(float f6, float f7, float f8, float f9, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = h.h(6);
        }
        float f10 = f6;
        if ((i7 & 2) != 0) {
            f7 = h.h(12);
        }
        float f11 = f7;
        if ((i7 & 4) != 0) {
            f8 = h.h(8);
        }
        float f12 = f8;
        if ((i7 & 8) != 0) {
            f9 = h.h(8);
        }
        float f13 = f9;
        if (w.P()) {
            w.Y(380403812, i6, -1, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:238)");
        }
        boolean z5 = ((((i6 & 14) ^ 6) > 4 && mVar.u(f10)) || (i6 & 6) == 4) | ((((i6 & 112) ^ 48) > 32 && mVar.u(f11)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && mVar.u(f12)) || (i6 & 384) == 256) | ((((i6 & 7168) ^ 3072) > 2048 && mVar.u(f13)) || (i6 & 3072) == 2048);
        Object objN = mVar.N();
        if (z5 || objN == m.INSTANCE.a()) {
            z0 z0Var = new z0(f10, f11, f12, f13, null);
            mVar.G(z0Var);
            objN = z0Var;
        }
        z0 z0Var2 = (z0) objN;
        if (w.P()) {
            w.X();
        }
        return z0Var2;
    }
}
