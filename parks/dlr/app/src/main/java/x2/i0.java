package x2;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bç\u0080\u0001\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J/\u0010\u0013\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J/\u0010\u0014\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lx2/i0;", "", "Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "Lx2/o;", "Lx2/n;", "", "height", "j", "(Lx2/o;Ljava/util/List;I)I", "width", "i", "d", "k", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiContentMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiContentMeasurePolicy.kt\nandroidx/compose/ui/layout/MultiContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,240:1\n151#2,2:241\n35#2,3:243\n151#2,2:246\n35#2,5:248\n153#2:253\n39#2:254\n153#2:255\n151#2,2:256\n35#2,3:258\n151#2,2:261\n35#2,5:263\n153#2:268\n39#2:269\n153#2:270\n151#2,2:271\n35#2,3:273\n151#2,2:276\n35#2,5:278\n153#2:283\n39#2:284\n153#2:285\n151#2,2:286\n35#2,3:288\n151#2,2:291\n35#2,5:293\n153#2:298\n39#2:299\n153#2:300\n*S KotlinDebug\n*F\n+ 1 MultiContentMeasurePolicy.kt\nandroidx/compose/ui/layout/MultiContentMeasurePolicy\n*L\n111#1:241,2\n111#1:243,3\n112#1:246,2\n112#1:248,5\n112#1:253\n111#1:254\n111#1:255\n137#1:256,2\n137#1:258,3\n138#1:261,2\n138#1:263,5\n138#1:268\n137#1:269\n137#1:270\n162#1:271,2\n162#1:273,3\n163#1:276,2\n163#1:278,5\n163#1:283\n162#1:284\n162#1:285\n187#1:286,2\n187#1:288,3\n188#1:291,2\n188#1:293,5\n188#1:298\n187#1:299\n187#1:300\n*E\n"})
public interface i0 {
    @NotNull
    e0 c(@NotNull androidx.compose.ui.layout.m mVar, @NotNull List<? extends List<? extends c0>> list, long j6);

    default int d(@NotNull o oVar, @NotNull List<? extends List<? extends n>> list, int i6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            List<? extends n> list2 = list.get(i7);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                arrayList2.add(new j(list2.get(i8), p.Max, q.Width));
            }
            arrayList.add(arrayList2);
        }
        return c(new androidx.compose.ui.layout.h(oVar, oVar.getLayoutDirection()), arrayList, x3.c.b(0, 0, 0, i6, 7, null)).getF5387a();
    }

    default int i(@NotNull o oVar, @NotNull List<? extends List<? extends n>> list, int i6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            List<? extends n> list2 = list.get(i7);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                arrayList2.add(new j(list2.get(i8), p.Min, q.Height));
            }
            arrayList.add(arrayList2);
        }
        return c(new androidx.compose.ui.layout.h(oVar, oVar.getLayoutDirection()), arrayList, x3.c.b(0, i6, 0, 0, 13, null)).getF5388b();
    }

    default int j(@NotNull o oVar, @NotNull List<? extends List<? extends n>> list, int i6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            List<? extends n> list2 = list.get(i7);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                arrayList2.add(new j(list2.get(i8), p.Min, q.Width));
            }
            arrayList.add(arrayList2);
        }
        return c(new androidx.compose.ui.layout.h(oVar, oVar.getLayoutDirection()), arrayList, x3.c.b(0, 0, 0, i6, 7, null)).getF5387a();
    }

    default int k(@NotNull o oVar, @NotNull List<? extends List<? extends n>> list, int i6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            List<? extends n> list2 = list.get(i7);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                arrayList2.add(new j(list2.get(i8), p.Max, q.Height));
            }
            arrayList.add(arrayList2);
        }
        return c(new androidx.compose.ui.layout.h(oVar, oVar.getLayoutDirection()), arrayList, x3.c.b(0, i6, 0, 0, 13, null)).getF5388b();
    }
}
