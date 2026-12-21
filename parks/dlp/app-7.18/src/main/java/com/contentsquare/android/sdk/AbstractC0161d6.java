package com.contentsquare.android.sdk;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.communication.compose.ComposeLazyScroller;
import com.contentsquare.android.core.communication.compose.ComposePageScroller;
import com.contentsquare.android.core.communication.compose.ViewNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class AbstractC0161d6 {

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.d6$a */
    public static final class a extends AbstractC0161d6 {

        @NotNull
        public final String a;

        @NotNull
        public final ComposeLazyScroller b;
        public final int c;
        public final int d;

        @NotNull
        public final Rect e;

        @NotNull
        public final List<ViewNode> f;

        @NotNull
        public final Rect g;
        public final boolean h;

        public a(@NotNull String str, @NotNull ComposeLazyScroller composeLazyScroller, int i, int i2, @NotNull Rect rect, @NotNull List<ViewNode> list, @NotNull Rect rect2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "snapshotId");
            Intrinsics.checkNotNullParameter(composeLazyScroller, "scroller");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
            Intrinsics.checkNotNullParameter(list, "itemsToProcess");
            Intrinsics.checkNotNullParameter(rect2, "pageRect");
            this.a = str;
            this.b = composeLazyScroller;
            this.c = i;
            this.d = i2;
            this.e = rect;
            this.f = list;
            this.g = rect2;
            this.h = z;
        }

        public final boolean equals(@Nullable Object obj) {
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

        @NotNull
        public final String toString() {
            return "ComposeLazy(snapshotId=" + this.a + ", scroller=" + this.b + ", itemCount=" + this.c + ", processedItemCount=" + this.d + ", scrollContainerRect=" + this.e + ", itemsToProcess=" + this.f + ", pageRect=" + this.g + ", isLastPage=" + this.h + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.d6$b */
    public static final class b extends AbstractC0161d6 {

        @NotNull
        public final String a;
        public final int b;

        @NotNull
        public final ComposePageScroller c;

        public b(@NotNull String str, int i, @NotNull ComposePageScroller composePageScroller) {
            Intrinsics.checkNotNullParameter(str, "snapshotId");
            Intrinsics.checkNotNullParameter(composePageScroller, "scroller");
            this.a = str;
            this.b = i;
            this.c = composePageScroller;
        }

        public final boolean equals(@Nullable Object obj) {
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

        @NotNull
        public final String toString() {
            return "ComposeScrollable(snapshotId=" + this.a + ", snapshotIndex=" + this.b + ", scroller=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.d6$c */
    public static final class c extends AbstractC0161d6 {

        @NotNull
        public static final c a = new c();
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.d6$d */
    public static final class d extends AbstractC0161d6 {

        @NotNull
        public final String a;

        @NotNull
        public final List<Rect> b;

        @NotNull
        public final List<View> c;

        @NotNull
        public final Rect d;

        @NotNull
        public final List<Integer> e;
        public final int f;
        public final int g;

        @NotNull
        public final AbstractC0348w5 h;

        @NotNull
        public final Rect i;

        public d(@NotNull String str, @NotNull ArrayList arrayList, @NotNull ArrayList arrayList2, @NotNull Rect rect, @NotNull ArrayList arrayList3, int i, int i2, @NotNull AbstractC0348w5 abstractC0348w5, @NotNull Rect rect2) {
            Intrinsics.checkNotNullParameter(str, "snapshotId");
            Intrinsics.checkNotNullParameter(arrayList, "itemRectangles");
            Intrinsics.checkNotNullParameter(arrayList2, "itemViews");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
            Intrinsics.checkNotNullParameter(arrayList3, "snapshotIndices");
            Intrinsics.checkNotNullParameter(abstractC0348w5, "config");
            Intrinsics.checkNotNullParameter(rect2, "pageRect");
            this.a = str;
            this.b = arrayList;
            this.c = arrayList2;
            this.d = rect;
            this.e = arrayList3;
            this.f = i;
            this.g = i2;
            this.h = abstractC0348w5;
            this.i = rect2;
        }

        public final boolean equals(@Nullable Object obj) {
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

        @NotNull
        public final String toString() {
            return "RecyclerView(snapshotId=" + this.a + ", itemRectangles=" + this.b + ", itemViews=" + this.c + ", scrollContainerRect=" + this.d + ", snapshotIndices=" + this.e + ", numberOfSnapshots=" + this.f + ", numberOfProcessedItems=" + this.g + ", config=" + this.h + ", pageRect=" + this.i + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.d6$e */
    public static final class e extends AbstractC0161d6 {

        @NotNull
        public final String a;

        @NotNull
        public final Point b;

        @NotNull
        public final Rect c;
        public final int d;
        public final int e;

        @NotNull
        public final AbstractC0348w5 f;

        public e(@NotNull String str, @NotNull Point point, @NotNull Rect rect, int i, int i2, @NotNull AbstractC0348w5 abstractC0348w5) {
            Intrinsics.checkNotNullParameter(str, "snapshotId");
            Intrinsics.checkNotNullParameter(point, "coordinates");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
            Intrinsics.checkNotNullParameter(abstractC0348w5, "config");
            this.a = str;
            this.b = point;
            this.c = rect;
            this.d = i;
            this.e = i2;
            this.f = abstractC0348w5;
        }

        public final boolean equals(@Nullable Object obj) {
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

        @NotNull
        public final String toString() {
            return "ScrollView(snapshotId=" + this.a + ", coordinates=" + this.b + ", scrollContainerRect=" + this.c + ", snapshotIndex=" + this.d + ", numberOfSnapshots=" + this.e + ", config=" + this.f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }
}
