package ak;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nRecyclerViewCaptureUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecyclerViewCaptureUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/RecyclerViewCaptureUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n1549#2:304\n1620#2,3:305\n1549#2:308\n1620#2,3:309\n1549#2:312\n1620#2,3:313\n658#3:316\n739#3,4:317\n1#4:321\n*S KotlinDebug\n*F\n+ 1 RecyclerViewCaptureUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/RecyclerViewCaptureUseCase\n*L\n174#1:304\n174#1:305,3\n175#1:308\n175#1:309,3\n176#1:312\n176#1:313,3\n241#1:316\n241#1:317,4\n*E\n"})
public final class ma {

    @NotNull
    public static final cj.c i = new cj.c("RecyclerViewCaptureUseCase");

    @NotNull
    public final ed a;

    @NotNull
    public final af b;

    @NotNull
    public final i8 c;

    @NotNull
    public final dj.d d;

    @Nullable
    public af.a e;

    @NotNull
    public final ArrayList f;

    @NotNull
    public Map<Integer, Integer> g;

    @NotNull
    public final int[] h;

    public static final class a {

        @NotNull
        public final View a;
        public final int b;

        @NotNull
        public final Rect c;

        public a(@NotNull View view, int i, @NotNull Rect rect) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(rect, "bounds");
            this.a = view;
            this.b = i;
            this.c = rect;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c);
        }

        public final int hashCode() {
            return this.c.hashCode() + ((Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            return "ItemView(view=" + this.a + ", indexInParent=" + this.b + ", bounds=" + this.c + ')';
        }
    }

    public ma(@NotNull ed edVar, @NotNull af afVar, @NotNull i8 i8Var, @NotNull dj.d dVar) {
        Intrinsics.checkNotNullParameter(edVar, "verticalRecyclerViewScreenRecorder");
        Intrinsics.checkNotNullParameter(afVar, "recyclerViewScroller");
        Intrinsics.checkNotNullParameter(i8Var, "snapshotPausingController");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = edVar;
        this.b = afVar;
        this.c = i8Var;
        this.d = dVar;
        this.f = new ArrayList();
        this.g = MapsKt.emptyMap();
        this.h = new int[2];
    }

    public static int a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "scrollContainer");
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            throw new IllegalStateException("RecyclerView should have a LayoutManager");
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        float right = recyclerView.getRight();
        float bottom = right / recyclerView.getBottom();
        View viewFindChildViewUnder = null;
        for (int bottom2 = recyclerView.getBottom(); -1 < bottom2 && (viewFindChildViewUnder = recyclerView.findChildViewUnder(right, bottom2)) == null; bottom2--) {
            right -= bottom;
        }
        if (viewFindChildViewUnder != null) {
            RecyclerView.g0 g0VarFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindChildViewUnder);
            Integer numValueOf = g0VarFindContainingViewHolder != null ? Integer.valueOf(g0VarFindContainingViewHolder.getLayoutPosition()) : null;
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0067 A[PHI: r2 r4 r7 r8 r9 r10 r11
  0x0067: PHI (r2v2 int) = (r2v0 int), (r2v1 int), (r2v1 int), (r2v4 int) binds: [B:16:0x0059, B:23:0x009e, B:25:0x00ba, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r4v3 int) = (r4v1 int), (r4v2 int), (r4v2 int), (r4v5 int) binds: [B:16:0x0059, B:23:0x009e, B:25:0x00ba, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r7v2 android.graphics.Rect) = (r7v0 android.graphics.Rect), (r7v1 android.graphics.Rect), (r7v1 android.graphics.Rect), (r7v4 android.graphics.Rect) binds: [B:16:0x0059, B:23:0x009e, B:25:0x00ba, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r8v2 androidx.recyclerview.widget.RecyclerView) = 
  (r8v0 androidx.recyclerview.widget.RecyclerView)
  (r8v1 androidx.recyclerview.widget.RecyclerView)
  (r8v1 androidx.recyclerview.widget.RecyclerView)
  (r8v4 androidx.recyclerview.widget.RecyclerView)
 binds: [B:16:0x0059, B:23:0x009e, B:25:0x00ba, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v1 java.lang.String), (r9v1 java.lang.String), (r9v4 java.lang.String) binds: [B:16:0x0059, B:23:0x009e, B:25:0x00ba, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r10v2 ak.zd) = (r10v0 ak.zd), (r10v1 ak.zd), (r10v1 ak.zd), (r10v4 ak.zd) binds: [B:16:0x0059, B:23:0x009e, B:25:0x00ba, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r11v2 ak.ma) = (r11v0 ak.ma), (r11v1 ak.ma), (r11v1 ak.ma), (r11v4 ak.ma) binds: [B:16:0x0059, B:23:0x009e, B:25:0x00ba, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0091 A[PHI: r0 r2 r4 r7 r8 r9 r10 r11
  0x0091: PHI (r0v2 java.lang.Object) = (r0v11 java.lang.Object), (r0v1 java.lang.Object) binds: [B:20:0x008e, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r2v1 int) = (r2v2 int), (r2v3 int) binds: [B:20:0x008e, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r4v2 int) = (r4v3 int), (r4v4 int) binds: [B:20:0x008e, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r7v1 android.graphics.Rect) = (r7v2 android.graphics.Rect), (r7v3 android.graphics.Rect) binds: [B:20:0x008e, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r8v1 androidx.recyclerview.widget.RecyclerView) = (r8v2 androidx.recyclerview.widget.RecyclerView), (r8v3 androidx.recyclerview.widget.RecyclerView) binds: [B:20:0x008e, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r9v1 java.lang.String) = (r9v2 java.lang.String), (r9v3 java.lang.String) binds: [B:20:0x008e, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r10v1 ak.zd) = (r10v2 ak.zd), (r10v3 ak.zd) binds: [B:20:0x008e, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r11v1 ak.ma) = (r11v2 ak.ma), (r11v3 ak.ma) binds: [B:20:0x008e, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009e -> B:17:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ba -> B:17:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(ak.ma r13, ak.zd r14, java.lang.String r15, androidx.recyclerview.widget.RecyclerView r16, android.graphics.Rect r17, int r18, int r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            r0 = r20
            r13.getClass()
            boolean r1 = r0 instanceof ak.yd
            if (r1 == 0) goto L18
            r1 = r0
            ak.yd r1 = (ak.yd) r1
            int r2 = r1.x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.x = r2
            goto L1d
        L18:
            ak.yd r1 = new ak.yd
            r1.<init>(r13, r0)
        L1d:
            java.lang.Object r0 = r1.v
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r1.x
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L59
            if (r4 == r6) goto L47
            if (r4 != r5) goto L3f
            int r2 = r1.u
            int r4 = r1.t
            android.graphics.Rect r7 = r1.s
            androidx.recyclerview.widget.RecyclerView r8 = r1.r
            java.lang.String r9 = r1.q
            ak.zd r10 = r1.p
            ak.ma r11 = r1.o
            kotlin.ResultKt.throwOnFailure(r0)
            goto L67
        L3f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L47:
            int r2 = r1.u
            int r4 = r1.t
            android.graphics.Rect r7 = r1.s
            androidx.recyclerview.widget.RecyclerView r8 = r1.r
            java.lang.String r9 = r1.q
            ak.zd r10 = r1.p
            ak.ma r11 = r1.o
            kotlin.ResultKt.throwOnFailure(r0)
            goto L91
        L59:
            kotlin.ResultKt.throwOnFailure(r0)
            r11 = r13
            r10 = r14
            r9 = r15
            r8 = r16
            r7 = r17
            r4 = r18
            r2 = r19
        L67:
            java.util.ArrayList r0 = r11.f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lbd
            r1.o = r11
            r1.p = r10
            r1.q = r9
            r1.r = r8
            r1.s = r7
            r1.t = r4
            r1.u = r2
            r1.x = r6
            r19 = r1
            r18 = r4
            r17 = r7
            r15 = r8
            r16 = r9
            r14 = r10
            r13 = r11
            java.lang.Object r0 = r13.c(r14, r15, r16, r17, r18, r19)
            if (r0 != r3) goto L91
            goto Lbc
        L91:
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r12 = r11.f
            r12.removeAll(r0)
            java.util.ArrayList r0 = r11.f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L67
            ak.af r0 = r11.b
            int r12 = r7.height()
            r1.o = r11
            r1.p = r10
            r1.q = r9
            r1.r = r8
            r1.s = r7
            r1.t = r4
            r1.u = r2
            r1.x = r5
            java.lang.Object r0 = r0.a(r8, r12, r2, r1)
            if (r0 != r3) goto L67
        Lbc:
            return r3
        Lbd:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.ma.b(ak.ma, ak.zd, java.lang.String, androidx.recyclerview.widget.RecyclerView, android.graphics.Rect, int, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void d(ma maVar) {
        RecyclerView recyclerView;
        RecyclerView.q layoutManager;
        maVar.getClass();
        i.f("restoring initial position");
        af afVar = maVar.b;
        af.a aVar = maVar.e;
        afVar.getClass();
        if ((aVar != null ? aVar.b : null) != null && (recyclerView = aVar.a.get()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.onRestoreInstanceState(aVar.b);
        }
        maVar.e = null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    @Nullable
    public final Object c(@NotNull zd zdVar, @NotNull RecyclerView recyclerView, @NotNull String str, @NotNull Rect rect, int i2, @NotNull ContinuationImpl continuationImpl) {
        ad adVar;
        ArrayList arrayList;
        Rect rect2;
        k7.d dVar;
        Integer numValueOf;
        ma maVar = this;
        if (continuationImpl instanceof ad) {
            adVar = (ad) continuationImpl;
            int i3 = adVar.t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                adVar.t = i3 - Integer.MIN_VALUE;
            } else {
                adVar = new ad(maVar, continuationImpl);
            }
        } else {
            adVar = new ad(maVar, continuationImpl);
        }
        ad adVar2 = adVar;
        Object obj = adVar2.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = adVar2.t;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerVisibleRect");
            List list = SequencesKt.toList(SequencesKt.filter(SequencesKt.filter(SequencesKt.map(androidx.core.view.x0.a(recyclerView), new lb(maVar, recyclerView)), new wb(maVar)), new kc(rect)));
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((a) it.next()).a);
            }
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(Boxing.boxInt(((a) it2.next()).b));
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((a) it3.next()).c);
            }
            int size = i2 - maVar.f.size();
            cj.c cVar = i;
            cVar.f("processed items: " + size + " of " + i2);
            StringBuilder sb = new StringBuilder("items on this page: ");
            sb.append(arrayList);
            cVar.f(sb.toString());
            boolean zContains = arrayList.contains(Boxing.boxInt(i2 + (-1)));
            Intrinsics.checkNotNullParameter(recyclerView, "scrollContainer");
            Intrinsics.checkNotNullParameter(rect, "scrollRect");
            Intrinsics.checkNotNullParameter(arrayList3, "itemRectangles");
            Sequence<View> sequenceA = androidx.core.view.x0.a(recyclerView);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (View view : sequenceA) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                view.getLocationOnScreen(maVar.h);
                Pair pair = TuplesKt.to(Integer.valueOf(childAdapterPosition), Integer.valueOf(maVar.h[1]));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            Map<Integer, Integer> map = maVar.g;
            int iHeight = rect.height();
            Integer num = (Integer) CollectionsKt.firstOrNull(CollectionsKt.intersect(linkedHashMap.keySet(), map.keySet()));
            if (num != null) {
                Integer num2 = map.get(num);
                if (num2 != null) {
                    iHeight = num2.intValue();
                }
                Integer num3 = (Integer) linkedHashMap.get(num);
                iHeight -= num3 != null ? num3.intValue() : 0;
            }
            i.f("scrolledBy: " + iHeight);
            maVar.g = linkedHashMap;
            if (zContains) {
                Rect rect3 = new Rect(rect);
                rect3.top = rect3.bottom - iHeight;
                Iterator it4 = arrayList3.iterator();
                if (it4.hasNext()) {
                    numValueOf = Integer.valueOf(((Rect) it4.next()).bottom);
                    while (it4.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((Rect) it4.next()).bottom);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                } else {
                    numValueOf = null;
                }
                int iMin = Math.min(rect3.bottom, numValueOf != null ? numValueOf.intValue() : rect3.bottom);
                rect3.bottom = iMin;
                rect3.top = Math.min(rect3.top, iMin);
                rect2 = rect3;
            } else {
                rect2 = rect;
            }
            i.f("pageRect: " + rect2);
            dVar = new k7.d(str, arrayList3, arrayList2, rect, arrayList, i2, size, zdVar, rect2);
            i8 i8Var = maVar.c;
            md mdVar = new md(maVar);
            adVar2.o = maVar;
            adVar2.p = arrayList;
            adVar2.q = dVar;
            adVar2.t = 1;
            if (i8Var.a(mdVar, adVar2) != coroutine_suspended) {
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) adVar2.o;
            ResultKt.throwOnFailure(obj);
            return list2;
        }
        k7.d dVar2 = adVar2.q;
        ArrayList arrayList4 = adVar2.p;
        ma maVar2 = (ma) adVar2.o;
        ResultKt.throwOnFailure(obj);
        arrayList = arrayList4;
        dVar = dVar2;
        maVar = maVar2;
        maVar.a.a.h(new t1.e(dVar.g, dVar.f));
        ed edVar = maVar.a;
        adVar2.o = arrayList;
        adVar2.p = null;
        adVar2.q = null;
        adVar2.t = 2;
        return edVar.b(dVar, adVar2) == coroutine_suspended ? coroutine_suspended : arrayList;
    }
}
