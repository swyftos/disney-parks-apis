package com.contentsquare.android.sdk;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.v4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nRecyclerViewCaptureUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecyclerViewCaptureUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/RecyclerViewCaptureUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n1549#2:304\n1620#2,3:305\n1549#2:308\n1620#2,3:309\n1549#2:312\n1620#2,3:313\n658#3:316\n739#3,4:317\n1#4:321\n*S KotlinDebug\n*F\n+ 1 RecyclerViewCaptureUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/RecyclerViewCaptureUseCase\n*L\n174#1:304\n174#1:305,3\n175#1:308\n175#1:309,3\n176#1:312\n176#1:313,3\n241#1:316\n241#1:317,4\n*E\n"})
public final class C0338v4 {

    @NotNull
    public static final Logger i = new Logger("RecyclerViewCaptureUseCase");

    @NotNull
    public final C0133a8 a;

    @NotNull
    public final C4 b;

    @NotNull
    public final C0171e6 c;

    @NotNull
    public final PreferencesStore d;

    @Nullable
    public C4.a e;

    @NotNull
    public final ArrayList f;

    @NotNull
    public Map<Integer, Integer> g;

    @NotNull
    public final int[] h;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.v4$a */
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
            return "ItemView(view=" + this.a + ", indexInParent=" + this.b + ", bounds=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.v4$b */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewCaptureUseCase", f = "RecyclerViewCaptureUseCase.kt", i = {0, 0, 0, 1}, l = {202, 210}, m = "onScrollCalculated", n = {"this", "itemIndexes", CoreConstants.CONTEXT_SCOPE_VALUE, "itemIndexes"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class b extends ContinuationImpl {
        public Object a;
        public ArrayList b;
        public AbstractC0161d6.d c;
        public /* synthetic */ Object d;
        public int f;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return C0338v4.this.a(null, null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.v4$c */
    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        public final Object invoke() {
            C0338v4.this.a.a.tryEmit(Z4.d.a);
            return Unit.INSTANCE;
        }
    }

    public C0338v4(@NotNull C0133a8 c0133a8, @NotNull C4 c4, @NotNull C0171e6 c0171e6, @NotNull PreferencesStore preferencesStore) {
        Intrinsics.checkNotNullParameter(c0133a8, "verticalRecyclerViewScreenRecorder");
        Intrinsics.checkNotNullParameter(c4, "recyclerViewScroller");
        Intrinsics.checkNotNullParameter(c0171e6, "snapshotPausingController");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        this.a = c0133a8;
        this.b = c4;
        this.c = c0171e6;
        this.d = preferencesStore;
        this.f = new ArrayList();
        this.g = MapsKt.emptyMap();
        this.h = new int[2];
    }

    public static final void a(C0338v4 c0338v4) {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        c0338v4.getClass();
        i.d("restoring initial position");
        C4 c4 = c0338v4.b;
        C4.a aVar = c0338v4.e;
        c4.getClass();
        if ((aVar != null ? aVar.b : null) != null && (recyclerView = aVar.a.get()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.onRestoreInstanceState(aVar.b);
        }
        c0338v4.e = null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a0 -> B:17:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00bc -> B:17:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(com.contentsquare.android.sdk.C0338v4 r13, com.contentsquare.android.sdk.AbstractC0348w5 r14, java.lang.String r15, androidx.recyclerview.widget.RecyclerView r16, android.graphics.Rect r17, int r18, int r19, kotlin.coroutines.Continuation r20) {
        /*
            r0 = r20
            r13.getClass()
            boolean r1 = r0 instanceof com.contentsquare.android.sdk.A4
            if (r1 == 0) goto L19
            r1 = r0
            com.contentsquare.android.sdk.A4 r1 = (com.contentsquare.android.sdk.A4) r1
            int r2 = r1.j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L19
            int r2 = r2 - r3
            r1.j = r2
            r2 = r13
            goto L1f
        L19:
            com.contentsquare.android.sdk.A4 r1 = new com.contentsquare.android.sdk.A4
            r2 = r13
            r1.<init>(r13, r0)
        L1f:
            java.lang.Object r0 = r1.h
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r1.j
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L5b
            if (r4 == r6) goto L49
            if (r4 != r5) goto L41
            int r2 = r1.g
            int r4 = r1.f
            android.graphics.Rect r7 = r1.e
            androidx.recyclerview.widget.RecyclerView r8 = r1.d
            java.lang.String r9 = r1.c
            com.contentsquare.android.sdk.w5 r10 = r1.b
            com.contentsquare.android.sdk.v4 r11 = r1.a
            kotlin.ResultKt.throwOnFailure(r0)
            goto L69
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L49:
            int r2 = r1.g
            int r4 = r1.f
            android.graphics.Rect r7 = r1.e
            androidx.recyclerview.widget.RecyclerView r8 = r1.d
            java.lang.String r9 = r1.c
            com.contentsquare.android.sdk.w5 r10 = r1.b
            com.contentsquare.android.sdk.v4 r11 = r1.a
            kotlin.ResultKt.throwOnFailure(r0)
            goto L93
        L5b:
            kotlin.ResultKt.throwOnFailure(r0)
            r10 = r14
            r9 = r15
            r8 = r16
            r7 = r17
            r4 = r18
            r11 = r2
            r2 = r19
        L69:
            java.util.ArrayList r0 = r11.f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lbf
            r1.a = r11
            r1.b = r10
            r1.c = r9
            r1.d = r8
            r1.e = r7
            r1.f = r4
            r1.g = r2
            r1.j = r6
            r13 = r11
            r14 = r10
            r15 = r8
            r16 = r9
            r17 = r7
            r18 = r4
            r19 = r1
            java.lang.Object r0 = r13.a(r14, r15, r16, r17, r18, r19)
            if (r0 != r3) goto L93
            goto Lc1
        L93:
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r12 = r11.f
            r12.removeAll(r0)
            java.util.ArrayList r0 = r11.f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L69
            com.contentsquare.android.sdk.C4 r0 = r11.b
            int r12 = r7.height()
            r1.a = r11
            r1.b = r10
            r1.c = r9
            r1.d = r8
            r1.e = r7
            r1.f = r4
            r1.g = r2
            r1.j = r5
            java.lang.Object r0 = r0.a(r8, r12, r2, r1)
            if (r0 != r3) goto L69
            goto Lc1
        Lbf:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        Lc1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.contentsquare.android.sdk.C0338v4.a(com.contentsquare.android.sdk.v4, com.contentsquare.android.sdk.w5, java.lang.String, androidx.recyclerview.widget.RecyclerView, android.graphics.Rect, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @VisibleForTesting
    public static int a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "scrollContainer");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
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
                RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindChildViewUnder);
                Integer numValueOf = viewHolderFindContainingViewHolder != null ? Integer.valueOf(viewHolderFindContainingViewHolder.getLayoutPosition()) : null;
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
            }
            return -1;
        }
        throw new IllegalStateException("RecyclerView should have a LayoutManager");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    @VisibleForTesting
    @Nullable
    public final Object a(@NotNull AbstractC0348w5 abstractC0348w5, @NotNull RecyclerView recyclerView, @NotNull String str, @NotNull Rect rect, int i2, @NotNull Continuation<? super List<Integer>> continuation) {
        b bVar;
        Rect rect2;
        AbstractC0161d6.d dVar;
        ArrayList arrayList;
        Integer numValueOf;
        C0338v4 c0338v4 = this;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f = i3 - Integer.MIN_VALUE;
            } else {
                bVar = c0338v4.new b(continuation);
            }
        } else {
            bVar = c0338v4.new b(continuation);
        }
        b bVar2 = bVar;
        Object obj = bVar2.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = bVar2.f;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerVisibleRect");
            List list = SequencesKt.toList(SequencesKt.filter(SequencesKt.filter(SequencesKt.map(ViewGroupKt.getChildren(recyclerView), new C0356x4(c0338v4, recyclerView)), new C0365y4(c0338v4)), new C0374z4(rect)));
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((a) it.next()).a);
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Boxing.boxInt(((a) it2.next()).b));
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((a) it3.next()).c);
            }
            int size = i2 - c0338v4.f.size();
            Logger logger = i;
            logger.d("processed items: " + size + " of " + i2);
            StringBuilder sb = new StringBuilder("items on this page: ");
            sb.append(arrayList3);
            logger.d(sb.toString());
            boolean zContains = arrayList3.contains(Boxing.boxInt(i2 + (-1)));
            Intrinsics.checkNotNullParameter(recyclerView, "scrollContainer");
            Intrinsics.checkNotNullParameter(rect, "scrollRect");
            Intrinsics.checkNotNullParameter(arrayList4, "itemRectangles");
            Sequence<View> children = ViewGroupKt.getChildren(recyclerView);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (View view : children) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                view.getLocationOnScreen(c0338v4.h);
                Pair pair = TuplesKt.to(Integer.valueOf(childAdapterPosition), Integer.valueOf(c0338v4.h[1]));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            Map<Integer, Integer> map = c0338v4.g;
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
            i.d("scrolledBy: " + iHeight);
            c0338v4.g = linkedHashMap;
            if (zContains) {
                Rect rect3 = new Rect(rect);
                rect3.top = rect3.bottom - iHeight;
                Iterator it4 = arrayList4.iterator();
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
            i.d("pageRect: " + rect2);
            arrayList = arrayList3;
            dVar = new AbstractC0161d6.d(str, arrayList4, arrayList2, rect, arrayList3, i2, size, abstractC0348w5, rect2);
            C0171e6 c0171e6 = c0338v4.c;
            c cVar = c0338v4.new c();
            bVar2.a = c0338v4;
            bVar2.b = arrayList;
            bVar2.c = dVar;
            bVar2.f = 1;
            if (c0171e6.a(cVar, bVar2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list2 = (List) bVar2.a;
                ResultKt.throwOnFailure(obj);
                return list2;
            }
            AbstractC0161d6.d dVar2 = bVar2.c;
            ArrayList arrayList5 = bVar2.b;
            C0338v4 c0338v5 = (C0338v4) bVar2.a;
            ResultKt.throwOnFailure(obj);
            dVar = dVar2;
            arrayList = arrayList5;
            c0338v4 = c0338v5;
        }
        c0338v4.a.a.tryEmit(new Z4.e(dVar.g, dVar.f));
        C0133a8 c0133a8 = c0338v4.a;
        bVar2.a = arrayList;
        bVar2.b = null;
        bVar2.c = null;
        bVar2.f = 2;
        return c0133a8.a(dVar, (Continuation<? super Unit>) bVar2) == coroutine_suspended ? coroutine_suspended : arrayList;
    }
}
