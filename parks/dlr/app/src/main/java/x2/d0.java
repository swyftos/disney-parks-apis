package x2;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000b\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ)\u0010\f\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\tJ)\u0010\r\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ)\u0010\u0013\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lx2/d0;", "", "Lx2/o;", "", "Lx2/n;", "measurables", "", "height", "j", "(Lx2/o;Ljava/util/List;I)I", "width", "i", "d", "k", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "Lx3/b;", "constraints", "Lx2/e0;", "measure", "(Landroidx/compose/ui/layout/m;Ljava/util/List;Lx3/b;)Lx2/e0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurePolicy.kt\nandroidx/compose/ui/layout/MeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,168:1\n151#2,2:169\n35#2,5:171\n153#2:176\n151#2,2:177\n35#2,5:179\n153#2:184\n151#2,2:185\n35#2,5:187\n153#2:192\n151#2,2:193\n35#2,5:195\n153#2:200\n*S KotlinDebug\n*F\n+ 1 MeasurePolicy.kt\nandroidx/compose/ui/layout/MeasurePolicy\n*L\n101#1:169,2\n101#1:171,5\n101#1:176\n121#1:177,2\n121#1:179,5\n121#1:184\n140#1:185,2\n140#1:187,5\n140#1:192\n159#1:193,2\n159#1:195,5\n159#1:200\n*E\n"})
public interface d0 {
    @NotNull
    e0 c(@NotNull androidx.compose.ui.layout.m mVar, @NotNull List<? extends c0> list, long j6);

    default int d(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(new j(list.get(i7), p.Max, q.Width));
        }
        return c(new androidx.compose.ui.layout.h(oVar, oVar.getLayoutDirection()), arrayList, x3.c.b(0, 0, 0, i6, 7, null)).getF5387a();
    }

    default int i(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(new j(list.get(i7), p.Min, q.Height));
        }
        return c(new androidx.compose.ui.layout.h(oVar, oVar.getLayoutDirection()), arrayList, x3.c.b(0, i6, 0, 0, 13, null)).getF5388b();
    }

    default int j(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(new j(list.get(i7), p.Min, q.Width));
        }
        return c(new androidx.compose.ui.layout.h(oVar, oVar.getLayoutDirection()), arrayList, x3.c.b(0, 0, 0, i6, 7, null)).getF5387a();
    }

    default int k(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(new j(list.get(i7), p.Max, q.Height));
        }
        return c(new androidx.compose.ui.layout.h(oVar, oVar.getLayoutDirection()), arrayList, x3.c.b(0, i6, 0, 0, 13, null)).getF5388b();
    }
}
