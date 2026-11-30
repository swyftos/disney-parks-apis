package p004xi0;

import androidx.compose.ui.e;
import i1.va;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.Nullable;
import zj0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "trackColor", "", "b", "(Landroidx/compose/ui/e;JJLn1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b1 {
    public static final void b(@Nullable e eVar, long j, long j2, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        long iconForeground;
        long iconBackground;
        final e eVar3;
        final long j3;
        final long j4;
        long j5;
        e eVar4;
        m mVarA = mVar.A(396245740);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                iconForeground = j;
                int i5 = mVarA.x(iconForeground) ? 32 : 16;
                i3 |= i5;
            } else {
                iconForeground = j;
            }
            i3 |= i5;
        } else {
            iconForeground = j;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if ((i2 & 4) == 0) {
                iconBackground = j2;
                int i6 = mVarA.x(iconBackground) ? 256 : 128;
                i3 |= i6;
            } else {
                iconBackground = j2;
            }
            i3 |= i6;
        } else {
            iconBackground = j2;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                e eVar5 = i4 != 0 ? e.a : eVar2;
                if ((i2 & 2) != 0) {
                    iconForeground = k.j(z7.a, mVarA, z7.b).getCommon().getIconForeground();
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    iconBackground = k.j(z7.a, mVarA, z7.b).getCommon().getIconBackground();
                    i3 &= -897;
                }
                j5 = iconBackground;
                eVar4 = eVar5;
            } else {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                j5 = iconBackground;
                eVar4 = eVar2;
            }
            long j6 = iconForeground;
            mVarA.H();
            if (w.P()) {
                w.Y(396245740, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.LoadingSpinner (LoadingSpinner.kt:17)");
            }
            va.k(eVar4, j6, 0.0f, j5, 0, 0.0f, mVarA, (i3 & 126) | ((i3 << 3) & 7168), 52);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
            j3 = j6;
            j4 = j5;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            j3 = iconForeground;
            j4 = iconBackground;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.a1
                public final Object invoke(Object obj, Object obj2) {
                    return b1.c(eVar3, j3, j4, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(e eVar, long j, long j2, int i, int i2, m mVar, int i3) {
        b(eVar, j, j2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
