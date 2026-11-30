package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.IntervalList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0003)*+B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000bJ\u000e\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000bJ\u0016\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bJ\b\u0010'\u001a\u00020(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\rR$\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "", "gridContent", "Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;)V", "buckets", "Ljava/util/ArrayList;", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$Bucket;", "Lkotlin/collections/ArrayList;", "bucketSize", "", "getBucketSize", "()I", "lastLineIndex", "lastLineStartItemIndex", "lastLineStartKnownSpan", "cachedBucketIndex", "cachedBucket", "", "previousDefaultSpans", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "getDefaultSpans", "currentSlotsPerLine", "totalSize", "getTotalSize", "value", "slotsPerLine", "getSlotsPerLine", "setSlotsPerLine", "(I)V", "getLineConfiguration", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "lineIndex", "getLineIndexOfItem", "itemIndex", "spanOf", "maxSpan", "invalidateCache", "", "LineConfiguration", "Bucket", "LazyGridItemSpanScopeImpl", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LazyGridSpanLayoutProvider {
    public static final int $stable = 8;
    private final ArrayList<Bucket> buckets;
    private final List<Integer> cachedBucket;
    private int cachedBucketIndex;
    private final LazyGridIntervalContent gridContent;
    private int lastLineIndex;
    private int lastLineStartItemIndex;
    private int lastLineStartKnownSpan;
    private List<GridItemSpan> previousDefaultSpans;
    private int slotsPerLine;

    /* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$Bucket;", "", "firstItemIndex", "", "firstItemKnownSpan", "<init>", "(II)V", "getFirstItemIndex", "()I", "getFirstItemKnownSpan", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Bucket {
        private final int firstItemIndex;
        private final int firstItemKnownSpan;

        public Bucket(int r1, int r2) {
            this.firstItemIndex = r1;
            this.firstItemKnownSpan = r2;
        }

        public /* synthetic */ Bucket(int r1, int r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 2) == 0) goto L5;
            r2 = 0;
        L5:
            this(r1, r2);
        }

        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        public final int getFirstItemKnownSpan() {
            return this.firstItemKnownSpan;
        }
    }

    /* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "<init>", "()V", "maxCurrentLineSpan", "", "getMaxCurrentLineSpan", "()I", "setMaxCurrentLineSpan", "(I)V", "maxLineSpan", "getMaxLineSpan", "setMaxLineSpan", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class LazyGridItemSpanScopeImpl implements LazyGridItemSpanScope {
        public static final LazyGridItemSpanScopeImpl INSTANCE = null;
        private static int maxCurrentLineSpan;
        private static int maxLineSpan;

        static {
            INSTANCE = new LazyGridItemSpanScopeImpl();
        }

        private LazyGridItemSpanScopeImpl() {
        }

        @Override // androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope
        public int getMaxCurrentLineSpan() {
            return maxCurrentLineSpan;
        }

        public void setMaxCurrentLineSpan(int r1) {
            maxCurrentLineSpan = r1;
        }

        @Override // androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope
        public int getMaxLineSpan() {
            return maxLineSpan;
        }

        public void setMaxLineSpan(int r1) {
            maxLineSpan = r1;
        }
    }

    /* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "", "firstItemIndex", "", "spans", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "<init>", "(ILjava/util/List;)V", "getFirstItemIndex", "()I", "getSpans", "()Ljava/util/List;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LineConfiguration {
        public static final int $stable = 8;
        private final int firstItemIndex;
        private final List<GridItemSpan> spans;

        static {
        }

        public LineConfiguration(int r1, List<GridItemSpan> r2) {
            this.firstItemIndex = r1;
            this.spans = r2;
        }

        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        public final List<GridItemSpan> getSpans() {
            return this.spans;
        }
    }

    public static /* synthetic */ int $r8$lambda$EULw_UEAVNdadTusZXSusOAxKR0(int r0, Bucket r1) {
        return getLineIndexOfItem$lambda$8(r0, r1);
    }

    static {
    }

    public LazyGridSpanLayoutProvider(LazyGridIntervalContent r5) {
        this.gridContent = r5;
        ArrayList<Bucket> r6 = new ArrayList();
        int r3 = 0;
        r6.add(new Bucket(r3, r3, 2, null));
        this.buckets = r6;
        this.cachedBucketIndex = -1;
        this.cachedBucket = new ArrayList();
        this.previousDefaultSpans = CollectionsKt.emptyList();
    }

    private final int getBucketSize() {
        return ((int) Math.sqrt((((double) getTotalSize()) * 1.0d) / ((double) this.slotsPerLine))) + 1;
    }

    private final List<GridItemSpan> getDefaultSpans(int r5) {
        if (r5 == this.previousDefaultSpans.size()) goto L5;
        ArrayList r0 = new ArrayList(r5);
        int r1 = 0;
    L7:
        if (r1 >= r5) goto L9;
        r0.add(GridItemSpan.m1187boximpl(LazyGridSpanKt.GridItemSpan(1)));
        r1 = r1 + 1;
        goto L7
    L9:
        ArrayList r2 = r0;
        this.previousDefaultSpans = r2;
        return r2;
    L5:
        return this.previousDefaultSpans;
    }

    public final int getTotalSize() {
        return this.gridContent.getIntervals().getSize();
    }

    public final int getSlotsPerLine() {
        return this.slotsPerLine;
    }

    public final void setSlotsPerLine(int r2) {
        if (r2 == this.slotsPerLine) goto L6;
        this.slotsPerLine = r2;
        invalidateCache();
        return;
    }

    public final LineConfiguration getLineConfiguration(int r11) {
        if (this.gridContent.getHasCustomSpans$foundation_release() == true) goto L6;
        int r12 = r11 * this.slotsPerLine;
        return new LineConfiguration(r12, getDefaultSpans(RangesKt.coerceAtLeast(RangesKt.coerceAtMost(this.slotsPerLine, getTotalSize() - r12), 0)));
    L6:
        int r0 = Math.min(r11 / getBucketSize(), this.buckets.size() - 1);
        int r2 = getBucketSize() * r0;
        int r4 = this.buckets.get(r0).getFirstItemIndex();
        int r5 = this.buckets.get(r0).getFirstItemKnownSpan();
        int r6 = this.lastLineIndex;
        if (r2 > r6) goto L11;
        if (r6 > r11) goto L11;
        r4 = this.lastLineStartItemIndex;
        r5 = this.lastLineStartKnownSpan;
        r2 = r6;
    L16:
        if ((r2 % getBucketSize()) != 0) goto L21;
        int r7 = getBucketSize();
        int r8 = r11 - r2;
        if (2 > r8) goto L21;
        if (r8 >= r7) goto L21;
        boolean r9 = true;
    L22:
        if (r9 == false) goto L24;
        this.cachedBucketIndex = r0;
        this.cachedBucket.clear();
    L24:
        if (r2 > r11) goto L26;
        boolean r1 = true;
    L27:
        if (r1 == true) goto L29;
        InlineClassHelperKt.throwIllegalStateException("currentLine (" + r2 + ") > lineIndex (" + r11 + ')');
    L29:
        if (r2 >= r11) goto L57;
        if (r4 >= getTotalSize()) goto L57;
        if (r9 == false) goto L34;
        this.cachedBucket.add(Integer.valueOf(r4));
    L34:
        int r3 = 0;
    L36:
        if (r3 >= this.slotsPerLine) goto L46;
        if (r4 >= getTotalSize()) goto L46;
        if (r5 != 0) goto L41;
        int r10 = r5;
        r5 = spanOf(r4, this.slotsPerLine - r3);
    L42:
        r3 = r3 + r5;
        if (r3 > this.slotsPerLine) goto L46;
        r4 = r4 + 1;
        r5 = r10;
        goto L36
    L41:
        r10 = 0;
    L46:
        r2 = r2 + 1;
        if ((r2 % getBucketSize()) != 0) goto L29;
        if (r4 >= getTotalSize()) goto L29;
        if (this.buckets.size() != (r2 / getBucketSize())) goto L53;
        boolean r13 = true;
    L54:
        if (r13 == true) goto L56;
        InlineClassHelperKt.throwIllegalStateException("invalid starting point");
    L56:
        this.buckets.add(new Bucket(r4, r5));
        goto L29
    L53:
        r13 = false;
    L57:
        this.lastLineIndex = r11;
        this.lastLineStartItemIndex = r4;
        this.lastLineStartKnownSpan = r5;
        ArrayList r14 = new ArrayList();
        int r15 = 0;
        int r16 = r4;
    L59:
        if (r15 >= this.slotsPerLine) goto L69;
        if (r16 >= getTotalSize()) goto L69;
        if (r5 != 0) goto L64;
        int r17 = r5;
        r5 = spanOf(r16, this.slotsPerLine - r15);
        int r18 = r17;
    L65:
        r15 = r15 + r5;
        if (r15 > this.slotsPerLine) goto L69;
        r16 = r16 + 1;
        r14.add(GridItemSpan.m1187boximpl(LazyGridSpanKt.GridItemSpan(r5)));
        r5 = r18;
        goto L59
    L64:
        r18 = 0;
    L69:
        return new LineConfiguration(r4, r14);
    L26:
        r1 = false;
    L21:
        r9 = false;
    L11:
        if (r0 != this.cachedBucketIndex) goto L16;
        int r19 = r11 - r2;
        if (r19 >= this.cachedBucket.size()) goto L16;
        r4 = this.cachedBucket.get(r19).intValue();
        r2 = r11;
        r5 = 0;
        goto L16
    }

    public final int getLineIndexOfItem(final int r11) {
        int r1 = 0;
        if (getTotalSize() > 0) goto L6;
        return 0;
    L6:
        if (r11 >= getTotalSize()) goto L8;
        boolean r0 = true;
    L9:
        if (r0 == true) goto L12;
        InlineClassHelperKt.throwIllegalArgumentException("ItemIndex > total count");
    L12:
        if (this.gridContent.getHasCustomSpans$foundation_release() == false) goto L14;
        int r2 = CollectionsKt.binarySearch$default(this.buckets, 0, 0, new LazyGridSpanLayoutProvider$$ExternalSyntheticLambda0(r11), 3, null);
        int r3 = 2;
        if (r2 >= 0) goto L19;
        r2 = (-r2) - 2;
    L19:
        int r4 = getBucketSize() * r2;
        int r5 = this.buckets.get(r2).getFirstItemIndex();
        if (r5 > r11) goto L22;
        boolean r6 = true;
    L23:
        if (r6 == true) goto L25;
        InlineClassHelperKt.throwIllegalArgumentException("currentItemIndex > itemIndex");
    L25:
        int r7 = 0;
    L26:
        if (r5 >= r11) goto L44;
        int r8 = r5 + 1;
        int r9 = spanOf(r5, this.slotsPerLine - r7);
        r7 = r7 + r9;
        int r10 = this.slotsPerLine;
        if (r7 < r10) goto L34;
        if (r7 != r10) goto L32;
        r4 = r4 + 1;
        r7 = 0;
        goto L34
    L32:
        r4 = r4 + 1;
        r7 = r9;
    L34:
        if ((r4 % getBucketSize()) != 0) goto L42;
        if ((r4 / getBucketSize()) < this.buckets.size()) goto L42;
        ArrayList<Bucket> r12 = this.buckets;
        if (r7 <= 0) goto L40;
        int r13 = 1;
    L41:
        r12.add(new Bucket(r8 - r13, r1, r3, null));
        goto L42
    L40:
        r13 = 0;
    L42:
        r5 = r8;
        goto L26
    L44:
        if ((r7 + spanOf(r11, this.slotsPerLine - r7)) > this.slotsPerLine) goto L46;
        return r4;
    L46:
        return r4 + 1;
    L22:
        r6 = false;
        goto L23
    L14:
        return r11 / this.slotsPerLine;
    L8:
        r0 = false;
        goto L9
    }

    private static final int getLineIndexOfItem$lambda$8(int r0, Bucket r1) {
        return r1.getFirstItemIndex() - r0;
    }

    public final int spanOf(int r2, int r3) {
        LazyGridItemSpanScopeImpl r0 = LazyGridItemSpanScopeImpl.INSTANCE;
        r0.setMaxCurrentLineSpan(r3);
        r0.setMaxLineSpan(this.slotsPerLine);
        IntervalList.Interval<LazyGridInterval> r1 = this.gridContent.getIntervals().get(r2);
        int r4 = r2 - r1.getStartIndex();
        return GridItemSpan.m1191getCurrentLineSpanimpl(((GridItemSpan) r1.getValue().getSpan().invoke(r0, Integer.valueOf(r4))).m1194unboximpl());
    }

    private final void invalidateCache() {
        this.buckets.clear();
        int r4 = 0;
        this.buckets.add(new Bucket(r4, r4, 2, null));
        this.lastLineIndex = 0;
        this.lastLineStartItemIndex = 0;
        this.lastLineStartKnownSpan = 0;
        this.cachedBucketIndex = -1;
        this.cachedBucket.clear();
    }
}
