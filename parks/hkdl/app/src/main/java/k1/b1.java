package k1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import com.twobigears.audio360.AudioEngine;
import g1.qa;
import g1.u7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import pk0.k;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "trackColor", "", "b", "(Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b1 {
    public static final void b(Modifier modifier, long j, long j2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        long iconForeground;
        long iconBackground;
        final Modifier modifier3;
        final long j3;
        final long j4;
        long j5;
        Modifier modifier4;
        Composer composerD = composer.D(396245740);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                iconForeground = j;
                int i5 = composerD.A(iconForeground) ? 32 : 16;
                i3 |= i5;
            } else {
                iconForeground = j;
            }
            i3 |= i5;
        } else {
            iconForeground = j;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                iconBackground = j2;
                int i6 = composerD.A(iconBackground) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
                i3 |= i6;
            } else {
                iconBackground = j2;
            }
            i3 |= i6;
        } else {
            iconBackground = j2;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                Modifier modifier5 = i4 != 0 ? Modifier.a : modifier2;
                if ((i2 & 2) != 0) {
                    iconForeground = k.j(u7.a, composerD, u7.b).getCommon().getIconForeground();
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    iconBackground = k.j(u7.a, composerD, u7.b).getCommon().getIconBackground();
                    i3 &= -897;
                }
                j5 = iconBackground;
                modifier4 = modifier5;
            } else {
                composerD.r();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                j5 = iconBackground;
                modifier4 = modifier2;
            }
            long j6 = iconForeground;
            composerD.J();
            if (d.P()) {
                d.Y(396245740, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.LoadingSpinner (LoadingSpinner.kt:17)");
            }
            qa.k(modifier4, j6, 0.0f, j5, 0, 0.0f, composerD, (i3 & 126) | ((i3 << 3) & 7168), 52);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
            j3 = j6;
            j4 = j5;
        } else {
            composerD.r();
            modifier3 = modifier2;
            j3 = iconForeground;
            j4 = iconBackground;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.a1
                public final Object invoke(Object obj, Object obj2) {
                    return b1.c(modifier3, j3, j4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, long j, long j2, int i, int i2, Composer composer, int i3) {
        b(modifier, j, j2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
