package yj;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class k7 {

    public static final class a extends k7 {
        public final String a;
        public final si.b b;
        public final int c;
        public final int d;
        public final Rect e;
        public final List<si.e> f;
        public final Rect g;
        public final boolean h;

        public a(String str, si.b bVar, int i, int i2, Rect rect, List<si.e> list, Rect rect2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "snapshotId");
            Intrinsics.checkNotNullParameter(bVar, "scroller");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
            Intrinsics.checkNotNullParameter(list, "itemsToProcess");
            Intrinsics.checkNotNullParameter(rect2, "pageRect");
            this.a = str;
            this.b = bVar;
            this.c = i;
            this.d = i2;
            this.e = rect;
            this.f = list;
            this.g = rect2;
            this.h = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g) && this.h == aVar.h;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        public final int hashCode() {
            int iHashCode = (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((Integer.hashCode(this.d) + ((Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
            boolean z = this.h;
            ?? r2 = z;
            if (z) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            return "ComposeLazy(snapshotId=" + this.a + ", scroller=" + this.b + ", itemCount=" + this.c + ", processedItemCount=" + this.d + ", scrollContainerRect=" + this.e + ", itemsToProcess=" + this.f + ", pageRect=" + this.g + ", isLastPage=" + this.h + ')';
        }
    }

    public static final class b extends k7 {
        public final String a;
        public final int b;
        public final si.c c;

        public b(String str, int i, si.c cVar) {
            Intrinsics.checkNotNullParameter(str, "snapshotId");
            Intrinsics.checkNotNullParameter(cVar, "scroller");
            this.a = str;
            this.b = i;
            this.c = cVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.a, bVar.a) && this.b == bVar.b && Intrinsics.areEqual(this.c, bVar.c);
        }

        public final int hashCode() {
            return this.c.hashCode() + ((Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "ComposeScrollable(snapshotId=" + this.a + ", snapshotIndex=" + this.b + ", scroller=" + this.c + ')';
        }
    }

    public static final class c extends k7 {
        public static final c a = new c();
    }

    public static final class d extends k7 {
        public final String a;
        public final ArrayList b;
        public final ArrayList c;
        public final Rect d;
        public final ArrayList e;
        public final int f;
        public final int g;
        public final zd h;
        public final Rect i;

        public d(String str, ArrayList arrayList, ArrayList arrayList2, Rect rect, ArrayList arrayList3, int i, int i2, zd zdVar, Rect rect2) {
            Intrinsics.checkNotNullParameter(str, "snapshotId");
            Intrinsics.checkNotNullParameter(arrayList, "itemRectangles");
            Intrinsics.checkNotNullParameter(arrayList2, "itemViews");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
            Intrinsics.checkNotNullParameter(arrayList3, "snapshotIndices");
            Intrinsics.checkNotNullParameter(zdVar, "config");
            Intrinsics.checkNotNullParameter(rect2, "pageRect");
            this.a = str;
            this.b = arrayList;
            this.c = arrayList2;
            this.d = rect;
            this.e = arrayList3;
            this.f = i;
            this.g = i2;
            this.h = zdVar;
            this.i = rect2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.a, dVar.a) && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual(this.c, dVar.c) && Intrinsics.areEqual(this.d, dVar.d) && Intrinsics.areEqual(this.e, dVar.e) && this.f == dVar.f && this.g == dVar.g && Intrinsics.areEqual(this.h, dVar.h) && Intrinsics.areEqual(this.i, dVar.i);
        }

        public final int hashCode() {
            return this.i.hashCode() + ((this.h.hashCode() + ((Integer.hashCode(this.g) + ((Integer.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "RecyclerView(snapshotId=" + this.a + ", itemRectangles=" + this.b + ", itemViews=" + this.c + ", scrollContainerRect=" + this.d + ", snapshotIndices=" + this.e + ", numberOfSnapshots=" + this.f + ", numberOfProcessedItems=" + this.g + ", config=" + this.h + ", pageRect=" + this.i + ')';
        }
    }

    public static final class e extends k7 {
        public final String a;
        public final Point b;
        public final Rect c;
        public final int d;
        public final int e;
        public final zd f;

        public e(String str, Point point, Rect rect, int i, int i2, zd zdVar) {
            Intrinsics.checkNotNullParameter(str, "snapshotId");
            Intrinsics.checkNotNullParameter(point, "coordinates");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
            Intrinsics.checkNotNullParameter(zdVar, "config");
            this.a = str;
            this.b = point;
            this.c = rect;
            this.d = i;
            this.e = i2;
            this.f = zdVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.a, eVar.a) && Intrinsics.areEqual(this.b, eVar.b) && Intrinsics.areEqual(this.c, eVar.c) && this.d == eVar.d && this.e == eVar.e && Intrinsics.areEqual(this.f, eVar.f);
        }

        public final int hashCode() {
            return this.f.hashCode() + ((Integer.hashCode(this.e) + ((Integer.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "ScrollView(snapshotId=" + this.a + ", coordinates=" + this.b + ", scrollContainerRect=" + this.c + ", snapshotIndex=" + this.d + ", numberOfSnapshots=" + this.e + ", config=" + this.f + ')';
        }
    }
}
