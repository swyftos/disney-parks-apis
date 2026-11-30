package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ+\u0010\u000f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u000bJ+\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ+\u0010\u0012\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/v1;", "", "<init>", "()V", "", "Lx2/n;", "measurables", "", "availableHeight", "mainAxisSpacing", "d", "(Ljava/util/List;II)I", "h", "availableWidth", "c", "g", "b", "f", "a", "e", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/IntrinsicMeasureBlocks\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,699:1\n421#2,5:700\n426#2,7:708\n434#2:716\n435#2,3:718\n447#2,5:721\n452#2,15:729\n470#2,6:745\n469#2,27:752\n447#2,5:779\n452#2,15:787\n470#2,6:803\n469#2,27:810\n421#2,5:837\n426#2,7:845\n434#2:853\n435#2,3:855\n421#2,5:858\n426#2,7:866\n434#2:874\n435#2,3:876\n447#2,5:879\n452#2,15:887\n470#2,6:903\n469#2,27:910\n447#2,5:937\n452#2,15:945\n470#2,6:961\n469#2,27:968\n421#2,5:995\n426#2,7:1003\n434#2:1011\n435#2,3:1013\n35#3,3:705\n39#3:717\n35#3,3:726\n39#3:744\n35#3,3:784\n39#3:802\n35#3,3:842\n39#3:854\n35#3,3:863\n39#3:875\n35#3,3:884\n39#3:902\n35#3,3:942\n39#3:960\n35#3,3:1000\n39#3:1012\n26#4:715\n26#4:751\n26#4:809\n26#4:852\n26#4:873\n26#4:909\n26#4:967\n26#4:1010\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/IntrinsicMeasureBlocks\n*L\n311#1:700,5\n311#1:708,7\n311#1:716\n311#1:718,3\n324#1:721,5\n324#1:729,15\n324#1:745,6\n324#1:752,27\n338#1:779,5\n338#1:787,15\n338#1:803,6\n338#1:810,27\n352#1:837,5\n352#1:845,7\n352#1:853\n352#1:855,3\n365#1:858,5\n365#1:866,7\n365#1:874\n365#1:876,3\n378#1:879,5\n378#1:887,15\n378#1:903,6\n378#1:910,27\n392#1:937,5\n392#1:945,15\n392#1:961,6\n392#1:968,27\n406#1:995,5\n406#1:1003,7\n406#1:1011\n406#1:1013,3\n311#1:705,3\n311#1:717\n324#1:726,3\n324#1:744\n338#1:784,3\n338#1:802\n352#1:842,3\n352#1:854\n365#1:863,3\n365#1:875\n378#1:884,3\n378#1:902\n392#1:942,3\n392#1:960\n406#1:1000,3\n406#1:1012\n311#1:715\n324#1:751\n338#1:809\n352#1:852\n365#1:873\n378#1:909\n392#1:967\n406#1:1010\n*E\n"})
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final v1 f3816a = new v1();

    private v1() {
    }

    public final int a(@NotNull List<? extends x2.n> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableWidth);
        List<? extends x2.n> list = measurables;
        int size = list.size();
        int iMax = 0;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < size; i6++) {
            x2.n nVar = measurables.get(i6);
            float fE = y2.e(y2.d(nVar));
            if (fE == 0.0f) {
                int iMin2 = Math.min(nVar.t0(Integer.MAX_VALUE), availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableWidth - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, nVar.X(iMin2));
            } else if (fE > 0.0f) {
                f6 += fE;
            }
        }
        int iRound = f6 == 0.0f ? 0 : availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableWidth - iMin, 0) / f6);
        int size2 = list.size();
        for (int i7 = 0; i7 < size2; i7++) {
            x2.n nVar2 = measurables.get(i7);
            float fE2 = y2.e(y2.d(nVar2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, nVar2.X(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int b(@NotNull List<? extends x2.n> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i6 = 0;
        float f6 = 0.0f;
        for (int i7 = 0; i7 < size; i7++) {
            x2.n nVar = measurables.get(i7);
            float fE = y2.e(y2.d(nVar));
            int iT0 = nVar.t0(availableHeight);
            if (fE == 0.0f) {
                i6 += iT0;
            } else if (fE > 0.0f) {
                f6 += fE;
                iMax = Math.max(iMax, Math.round(iT0 / fE));
            }
        }
        return Math.round(iMax * f6) + i6 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    public final int c(@NotNull List<? extends x2.n> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableWidth);
        List<? extends x2.n> list = measurables;
        int size = list.size();
        int iMax = 0;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < size; i6++) {
            x2.n nVar = measurables.get(i6);
            float fE = y2.e(y2.d(nVar));
            if (fE == 0.0f) {
                int iMin2 = Math.min(nVar.t0(Integer.MAX_VALUE), availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableWidth - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, nVar.m0(iMin2));
            } else if (fE > 0.0f) {
                f6 += fE;
            }
        }
        int iRound = f6 == 0.0f ? 0 : availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableWidth - iMin, 0) / f6);
        int size2 = list.size();
        for (int i7 = 0; i7 < size2; i7++) {
            x2.n nVar2 = measurables.get(i7);
            float fE2 = y2.e(y2.d(nVar2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, nVar2.m0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int d(@NotNull List<? extends x2.n> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i6 = 0;
        float f6 = 0.0f;
        for (int i7 = 0; i7 < size; i7++) {
            x2.n nVar = measurables.get(i7);
            float fE = y2.e(y2.d(nVar));
            int iS0 = nVar.s0(availableHeight);
            if (fE == 0.0f) {
                i6 += iS0;
            } else if (fE > 0.0f) {
                f6 += fE;
                iMax = Math.max(iMax, Math.round(iS0 / fE));
            }
        }
        return Math.round(iMax * f6) + i6 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    public final int e(@NotNull List<? extends x2.n> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i6 = 0;
        float f6 = 0.0f;
        for (int i7 = 0; i7 < size; i7++) {
            x2.n nVar = measurables.get(i7);
            float fE = y2.e(y2.d(nVar));
            int iX = nVar.X(availableWidth);
            if (fE == 0.0f) {
                i6 += iX;
            } else if (fE > 0.0f) {
                f6 += fE;
                iMax = Math.max(iMax, Math.round(iX / fE));
            }
        }
        return Math.round(iMax * f6) + i6 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    public final int f(@NotNull List<? extends x2.n> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableHeight);
        List<? extends x2.n> list = measurables;
        int size = list.size();
        int iMax = 0;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < size; i6++) {
            x2.n nVar = measurables.get(i6);
            float fE = y2.e(y2.d(nVar));
            if (fE == 0.0f) {
                int iMin2 = Math.min(nVar.X(Integer.MAX_VALUE), availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableHeight - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, nVar.t0(iMin2));
            } else if (fE > 0.0f) {
                f6 += fE;
            }
        }
        int iRound = f6 == 0.0f ? 0 : availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableHeight - iMin, 0) / f6);
        int size2 = list.size();
        for (int i7 = 0; i7 < size2; i7++) {
            x2.n nVar2 = measurables.get(i7);
            float fE2 = y2.e(y2.d(nVar2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, nVar2.t0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int g(@NotNull List<? extends x2.n> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i6 = 0;
        float f6 = 0.0f;
        for (int i7 = 0; i7 < size; i7++) {
            x2.n nVar = measurables.get(i7);
            float fE = y2.e(y2.d(nVar));
            int iM0 = nVar.m0(availableWidth);
            if (fE == 0.0f) {
                i6 += iM0;
            } else if (fE > 0.0f) {
                f6 += fE;
                iMax = Math.max(iMax, Math.round(iM0 / fE));
            }
        }
        return Math.round(iMax * f6) + i6 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    public final int h(@NotNull List<? extends x2.n> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableHeight);
        List<? extends x2.n> list = measurables;
        int size = list.size();
        int iMax = 0;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < size; i6++) {
            x2.n nVar = measurables.get(i6);
            float fE = y2.e(y2.d(nVar));
            if (fE == 0.0f) {
                int iMin2 = Math.min(nVar.X(Integer.MAX_VALUE), availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableHeight - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, nVar.s0(iMin2));
            } else if (fE > 0.0f) {
                f6 += fE;
            }
        }
        int iRound = f6 == 0.0f ? 0 : availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableHeight - iMin, 0) / f6);
        int size2 = list.size();
        for (int i7 = 0; i7 < size2; i7++) {
            x2.n nVar2 = measurables.get(i7);
            float fE2 = y2.e(y2.d(nVar2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, nVar2.s0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }
}
