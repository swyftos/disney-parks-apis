package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.baidu.location.LocationConst;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lb1/g2;", "", "<init>", "()V", "Lu3/h;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "Lb1/h2;", "a", "(FFFFLandroidx/compose/runtime/Composer;II)Lb1/h2;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n113#2:399\n113#2:400\n113#2:401\n113#2:402\n113#2:403\n113#2:404\n113#2:405\n113#2:406\n1282#3,6:407\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n*L\n213#1:399\n214#1:400\n219#1:401\n220#1:402\n235#1:403\n236#1:404\n237#1:405\n238#1:406\n240#1:407,6\n*E\n"})
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g2 f9202a = new g2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9203b = 0;

    private g2() {
    }

    public final h2 a(float f6, float f7, float f8, float f9, Composer composer, int i6, int i7) {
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
        if (d.P()) {
            d.Y(380403812, i6, -1, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:238)");
        }
        boolean z6 = ((((i6 & 14) ^ 6) > 4 && composer.x(f10)) || (i6 & 6) == 4) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.x(f11)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && composer.x(f12)) || (i6 & 384) == 256) | ((((i6 & 7168) ^ 3072) > 2048 && composer.x(f13)) || (i6 & 3072) == 2048);
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            q0 q0Var = new q0(f10, f11, f12, f13, null);
            composer.I(q0Var);
            objO = q0Var;
        }
        q0 q0Var2 = (q0) objO;
        if (d.P()) {
            d.X();
        }
        return q0Var2;
    }
}
