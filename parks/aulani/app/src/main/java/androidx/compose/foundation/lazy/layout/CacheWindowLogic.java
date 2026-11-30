package androidx.compose.foundation.lazy.layout;

import androidx.collection.IntIntMapKt;
import androidx.collection.IntObjectMapKt;
import androidx.collection.IntSetKt;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.util.AndroidTrace_androidKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CacheWindowLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b \b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001e\u001a\u00020\u001f*\u00020 2\u0006\u0010!\u001a\u00020\u000fJ\b\u0010\"\u001a\u00020\u001fH\u0002J\n\u0010#\u001a\u00020\u001f*\u00020 J\u0006\u0010$\u001a\u00020\u0013J\u0014\u0010%\u001a\u00020\u001f*\u00020 2\u0006\u0010!\u001a\u00020\u000fH\u0002J\u0014\u0010&\u001a\u00020\u001f*\u00020 2\u0006\u0010!\u001a\u00020\u000fH\u0002J\u0014\u0010'\u001a\u00020\u001f*\u00020 2\u0006\u0010(\u001a\u00020\u0013H\u0002J\u0006\u0010)\u001a\u00020\u001fJD\u0010*\u001a\u00020\u001f*\u00020 2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u0013H\u0002J@\u00102\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J\u001c\u00104\u001a\u00020\u0011*\u00020 2\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0013H\u0002J\u0018\u00107\u001a\u00020\u001f2\u0006\u00105\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0002J\u0018\u00109\u001a\u00020\u001f2\u0006\u00105\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0002J\u0018\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u0011H\u0002J\u001c\u0010=\u001a\u00020\u001f*\u00020 2\u0006\u00105\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u0011H\u0002J\f\u0010?\u001a\u00020\u001f*\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Landroidx/compose/foundation/lazy/layout/CacheWindowLogic;", "", "cacheWindow", "Landroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindow;", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindow;)V", "prefetchWindowHandles", "Landroidx/collection/MutableIntObjectMap;", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "indicesToRemove", "Landroidx/collection/MutableIntSet;", "windowCache", "Landroidx/collection/MutableIntIntMap;", "previousPassDelta", "", "previousPassItemCount", "", "hasUpdatedVisibleItemsOnce", "", "value", "prefetchWindowStartLine", "getPrefetchWindowStartLine$foundation_release", "()I", "prefetchWindowEndLine", "getPrefetchWindowEndLine$foundation_release", "prefetchWindowStartExtraSpace", "prefetchWindowEndExtraSpace", "shouldRefillWindow", "itemsCount", "onScroll", "", "Landroidx/compose/foundation/lazy/layout/CacheWindowScope;", "delta", "traceWindowInfo", "onVisibleItemsUpdated", "hasValidBounds", "fillCacheWindowBackward", "fillCacheWindowForward", "refillWindow", "refillForward", "resetStrategy", "onPrefetchForward", "visibleWindowStart", "visibleWindowEnd", "prefetchForwardWindow", "mainAxisExtraSpaceEnd", "mainAxisExtraSpaceStart", "scrollDelta", "applyForwardPrefetch", "onKeepAround", "keepAroundWindow", "getItemSizeOrPrefetch", "index", "isUrgent", "cachePrefetchedItem", "size", "cacheVisibleItemsInfo", "removeOutOfBoundsItems", "startLine", "endLine", "onItemPrefetched", "itemSize", "scheduleNextItemIfNeeded", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CacheWindowLogic {
    public static final int $stable = 8;
    private final LazyLayoutCacheWindow cacheWindow;
    private boolean hasUpdatedVisibleItemsOnce;
    private final MutableIntSet indicesToRemove;
    private int itemsCount;
    private int prefetchWindowEndExtraSpace;
    private int prefetchWindowEndLine;
    private final MutableIntObjectMap<List<LazyLayoutPrefetchState.PrefetchHandle>> prefetchWindowHandles;
    private int prefetchWindowStartExtraSpace;
    private int prefetchWindowStartLine;
    private float previousPassDelta;
    private int previousPassItemCount;
    private boolean shouldRefillWindow;
    private final MutableIntIntMap windowCache;

    public static /* synthetic */ Unit $r8$lambda$MQbP1pDBlgtbYaDrVDUwqEMfct8(CacheWindowLogic r0, CacheWindowScope r1, int r2, int r3) {
        return getItemSizeOrPrefetch$lambda$8(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$T9XKQi-99o5rANNdZQ9C-OVJJYM, reason: not valid java name */
    public static /* synthetic */ Unit m1223$r8$lambda$T9XKQi99o5rANNdZQ9COVJJYM(CacheWindowLogic r0, CacheWindowScope r1, int r2, int r3) {
        return scheduleNextItemIfNeeded$lambda$15(r0, r1, r2, r3);
    }

    static {
    }

    public CacheWindowLogic(LazyLayoutCacheWindow r1) {
        this.cacheWindow = r1;
        this.prefetchWindowHandles = IntObjectMapKt.mutableIntObjectMapOf();
        this.indicesToRemove = IntSetKt.mutableIntSetOf();
        this.windowCache = IntIntMapKt.mutableIntIntMapOf();
        this.previousPassItemCount = -1;
        this.prefetchWindowStartLine = Integer.MAX_VALUE;
        this.prefetchWindowEndLine = Integer.MIN_VALUE;
    }

    public final int getPrefetchWindowStartLine$foundation_release() {
        return this.prefetchWindowStartLine;
    }

    public final int getPrefetchWindowEndLine$foundation_release() {
        return this.prefetchWindowEndLine;
    }

    public final void onScroll(CacheWindowScope r1, float r2) {
        traceWindowInfo();
        fillCacheWindowBackward(r1, r2);
        fillCacheWindowForward(r1, r2);
        this.previousPassDelta = r2;
        traceWindowInfo();
    }

    private final void traceWindowInfo() {
        AndroidTrace_androidKt.traceValue("prefetchWindowStartExtraSpace", this.prefetchWindowStartExtraSpace);
        AndroidTrace_androidKt.traceValue("prefetchWindowEndExtraSpace", this.prefetchWindowEndExtraSpace);
        AndroidTrace_androidKt.traceValue("prefetchWindowStartIndex", this.prefetchWindowStartLine);
        AndroidTrace_androidKt.traceValue("prefetchWindowEndIndex", this.prefetchWindowEndLine);
    }

    public final void onVisibleItemsUpdated(CacheWindowScope r7) {
        boolean r1 = true;
        if (this.hasUpdatedVisibleItemsOnce == true) goto L11;
        LazyLayoutCacheWindow r0 = this.cacheWindow;
        Density r3 = r7.getDensity();
        if (r3 == null) goto L7;
        int r2 = r0.calculateAheadWindow(r3, r7.getMainAxisViewportSize());
    L8:
        if (r2 == 0) goto L10;
        this.shouldRefillWindow = true;
    L10:
        this.hasUpdatedVisibleItemsOnce = true;
        goto L11
    L7:
        r2 = 0;
    L11:
        int r4 = this.previousPassItemCount;
        if (r4 != (-1)) goto L14;
    L18:
        this.itemsCount = r7.getTotalItemsCount();
        if (r7.getHasVisibleItems() == false) goto L30;
        int r5 = r7.getVisibleLineCount();
        int r6 = 0;
    L21:
        if (r6 >= r5) goto L24;
        cacheVisibleItemsInfo(r7.getVisibleItemLine(r6), r7.getVisibleItemSize(r6));
        r6 = r6 + 1;
        goto L21
    L24:
        if (this.shouldRefillWindow == true) goto L26;
    L31:
        this.previousPassItemCount = r7.getTotalItemsCount();
        return;
    L26:
        if (this.previousPassDelta <= 0.0f) goto L29;
        r1 = false;
    L29:
        refillWindow(r7, r1);
        this.shouldRefillWindow = false;
        goto L31
    L30:
        resetStrategy();
        goto L31
    L14:
        if (r4 == r7.getTotalItemsCount()) goto L18;
        this.shouldRefillWindow = true;
        this.prefetchWindowStartLine = RangesKt.coerceAtLeast(this.prefetchWindowStartLine, 0);
        int r8 = r7.getLastLineIndex();
        if (r8 == (-1)) goto L18;
        this.prefetchWindowEndLine = RangesKt.coerceAtMost(this.prefetchWindowEndLine, r8);
        goto L18
    }

    public final boolean hasValidBounds() {
        if (this.prefetchWindowStartLine != Integer.MAX_VALUE) goto L5;
        return false;
    L5:
        if (this.prefetchWindowEndLine == Integer.MIN_VALUE) goto L10;
        return true;
    L10:
        return false;
    }

    private final void fillCacheWindowBackward(CacheWindowScope r10, float r11) {
        if (r10.getHasVisibleItems() == false) goto L10;
        int r0 = r10.getMainAxisViewportSize();
        LazyLayoutCacheWindow r1 = this.cacheWindow;
        Density r2 = r10.getDensity();
        if (r2 == null) goto L7;
        int r3 = r1.calculateBehindWindow(r2, r0);
    L8:
        int r6 = r3;
        this.itemsCount = r10.getTotalItemsCount();
        int r4 = r10.getFirstVisibleLineIndex();
        int r5 = r10.getLastVisibleLineIndex();
        int r8 = r10.getTotalItemsCount();
        int r7 = r10.getMainAxisExtraSpaceStart();
        onKeepAround(r4, r5, r10.getMainAxisExtraSpaceEnd(), r7, r6, r11, r8);
        return;
    L7:
        r3 = 0;
        goto L8
    }

    private final void fillCacheWindowForward(CacheWindowScope r14, float r15) {
        if (r14.getHasVisibleItems() == false) goto L13;
        int r0 = r14.getMainAxisViewportSize();
        LazyLayoutCacheWindow r1 = this.cacheWindow;
        Density r2 = r14.getDensity();
        boolean r3 = false;
        if (r2 == null) goto L7;
        int r8 = r1.calculateAheadWindow(r2, r0);
    L8:
        int r6 = r14.getFirstVisibleLineIndex();
        int r7 = r14.getLastVisibleLineIndex();
        int r10 = r14.getMainAxisExtraSpaceStart();
        int r9 = r14.getMainAxisExtraSpaceEnd();
        if (r15 > 0.0f) goto L11;
        r3 = true;
    L11:
        onPrefetchForward(r14, r6, r7, r8, r9, r10, r15, r3);
        return;
    L7:
        r8 = 0;
        goto L8
    }

    private final void refillWindow(CacheWindowScope r11, boolean r12) {
        if (r11.getHasVisibleItems() == false) goto L10;
        int r0 = r11.getMainAxisViewportSize();
        LazyLayoutCacheWindow r1 = this.cacheWindow;
        Density r2 = r11.getDensity();
        if (r2 == null) goto L7;
        int r3 = r1.calculateAheadWindow(r2, r0);
    L8:
        int r4 = r11.getFirstVisibleLineIndex();
        int r5 = r11.getLastVisibleLineIndex();
        int r7 = r11.getMainAxisExtraSpaceStart();
        onPrefetchForward(r11, r4, r5, r3, r11.getMainAxisExtraSpaceEnd(), r7, 0.0f, r12);
        return;
    L7:
        r3 = 0;
        goto L8
    }

    public final void resetStrategy() {
        this.prefetchWindowStartLine = Integer.MAX_VALUE;
        this.prefetchWindowEndLine = Integer.MIN_VALUE;
        this.prefetchWindowStartExtraSpace = 0;
        this.prefetchWindowEndExtraSpace = 0;
        this.shouldRefillWindow = false;
        this.windowCache.clear();
        MutableIntObjectMap<List<LazyLayoutPrefetchState.PrefetchHandle>> r14 = this.prefetchWindowHandles;
        long[] r1 = r14.metadata;
        int r2 = r1.length - 2;
        if (r2 < 0) goto L19;
        int r3 = 0;
    L5:
        long r4 = r1[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L17;
        int r6 = 8 - ((~(r3 - r2)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L16;
        if ((255 & r4) >= 128) goto L15;
        int r9 = (r3 << 3) + r8;
        int r10 = r14.keys[r9];
        List r11 = (List) r14.values[r9];
        int r12 = r11.size();
        int r13 = 0;
    L12:
        if (r13 >= r12) goto L14;
        ((LazyLayoutPrefetchState.PrefetchHandle) r11.get(r13)).cancel();
        r13 = r13 + 1;
        goto L12
    L14:
        r14.removeValueAt(r9);
    L15:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L16:
        if (r6 == 8) goto L17;
        return;
    L17:
        if (r3 == r2) goto L27;
        r3 = r3 + 1;
        goto L5
    L27:
        return;
    }

    private final void onPrefetchForward(CacheWindowScope r5, int r6, int r7, int r8, int r9, int r10, float r11, boolean r12) {
        if (Math.signum(r11) != Math.signum(this.previousPassDelta)) goto L5;
        boolean r0 = true;
    L7:
        if (r12 == false) goto L29;
        if (r0 == true) goto L10;
    L13:
        this.prefetchWindowEndExtraSpace = r8 - r9;
        this.prefetchWindowEndLine = r7;
    L15:
        if (this.prefetchWindowEndExtraSpace <= 0) goto L48;
        if (r5.getLastIndexInLine(this.prefetchWindowEndLine) == (-1)) goto L58;
        if (r5.getLastIndexInLine(this.prefetchWindowEndLine) >= (this.itemsCount - 1)) goto L59;
        if ((this.prefetchWindowEndLine + 1) == (r7 + 1)) goto L23;
    L25:
        boolean r13 = false;
    L26:
        int r14 = getItemSizeOrPrefetch(r5, this.prefetchWindowEndLine + 1, r13);
        if (r14 == (-1)) goto L60;
        this.prefetchWindowEndLine++;
        this.prefetchWindowEndExtraSpace -= r14;
        goto L15
    L60:
        return;
    L23:
        if (Math.abs(r11) < r9) goto L25;
        r13 = true;
        goto L26
    L59:
        return;
    L58:
        return;
    L48:
        return;
    L10:
        if (this.shouldRefillWindow == true) goto L13;
        this.prefetchWindowEndExtraSpace += MathKt.roundToInt(Math.abs(r11));
        goto L15
    L29:
        if (r0 == true) goto L31;
    L34:
        this.prefetchWindowStartExtraSpace = r8 - r10;
        this.prefetchWindowStartLine = r6;
    L36:
        if (this.prefetchWindowStartExtraSpace <= 0) goto L61;
        int r15 = this.prefetchWindowStartLine;
        if (r15 <= 0) goto L62;
        if ((r15 - 1) == (r6 - 1)) goto L42;
    L44:
        boolean r16 = false;
    L45:
        int r17 = getItemSizeOrPrefetch(r5, this.prefetchWindowStartLine - 1, r16);
        if (r17 == (-1)) goto L63;
        this.prefetchWindowStartLine--;
        this.prefetchWindowStartExtraSpace -= r17;
        goto L36
    L63:
        return;
    L42:
        if (Math.abs(r11) < r10) goto L44;
        r16 = true;
        goto L45
    L62:
        return;
    L61:
        return;
    L31:
        if (this.shouldRefillWindow == true) goto L34;
        this.prefetchWindowStartExtraSpace += MathKt.roundToInt(Math.abs(r11));
        goto L36
    L5:
        r0 = false;
        goto L7
    }

    private final void onKeepAround(int r2, int r3, int r4, int r5, int r6, float r7, int r8) {
        if (r7 > 0.0f) goto L14;
        this.prefetchWindowStartExtraSpace = r6 - r5;
        this.prefetchWindowStartLine = r2;
    L6:
        if (this.prefetchWindowStartExtraSpace <= 0) goto L12;
        int r9 = this.prefetchWindowStartLine;
        if (r9 <= 0) goto L12;
        if (this.windowCache.containsKey(r9 - 1) == false) goto L12;
        int r10 = this.windowCache.get(this.prefetchWindowStartLine - 1);
        this.prefetchWindowStartLine--;
        this.prefetchWindowStartExtraSpace -= r10;
    L12:
        removeOutOfBoundsItems(0, this.prefetchWindowStartLine - 1);
        return;
    L14:
        this.prefetchWindowEndExtraSpace = r6 - r4;
        this.prefetchWindowEndLine = r3;
    L16:
        if (this.prefetchWindowEndExtraSpace <= 0) goto L22;
        int r11 = this.prefetchWindowEndLine;
        if (r11 >= (r8 - 1)) goto L22;
        if (this.windowCache.containsKey(r11 + 1) == false) goto L22;
        int r12 = this.windowCache.get(this.prefetchWindowEndLine + 1);
        this.prefetchWindowEndLine++;
        this.prefetchWindowEndExtraSpace -= r12;
    L22:
        removeOutOfBoundsItems(this.prefetchWindowEndLine + 1, r8 - 1);
    }

    private final int getItemSizeOrPrefetch(final CacheWindowScope r5, int r6, boolean r7) {
        if (this.windowCache.containsKey(r6) == true) goto L5;
        int r1 = 0;
        if (this.prefetchWindowHandles.containsKey(r6) == false) goto L15;
        if (r7 == false) goto L14;
        List<LazyLayoutPrefetchState.PrefetchHandle> r4 = this.prefetchWindowHandles.get(r6);
        if (r4 == null) goto L14;
        int r8 = r4.size();
    L12:
        if (r1 >= r8) goto L14;
        r4.get(r1).markAsUrgent();
        r1 = r1 + 1;
    L14:
        return -1;
    L15:
        this.prefetchWindowHandles.set(r6, r5.schedulePrefetch(r6, new CacheWindowLogic$$ExternalSyntheticLambda0(this, r5)));
        if (r7 == false) goto L22;
        List<LazyLayoutPrefetchState.PrefetchHandle> r9 = this.prefetchWindowHandles.get(r6);
        if (r9 == null) goto L22;
        int r10 = r9.size();
    L20:
        if (r1 >= r10) goto L22;
        r9.get(r1).markAsUrgent();
        r1 = r1 + 1;
    L22:
        return -1;
    L5:
        return this.windowCache.get(r6);
    }

    private static final Unit getItemSizeOrPrefetch$lambda$8(CacheWindowLogic r0, CacheWindowScope r1, int r2, int r3) {
        r0.onItemPrefetched(r1, r2, r3);
        return Unit.INSTANCE;
    }

    private final void cachePrefetchedItem(int r2, int r3) {
        this.windowCache.set(r2, r3);
        if (r2 <= this.prefetchWindowEndLine) goto L7;
        this.prefetchWindowEndLine = r2;
        this.prefetchWindowEndExtraSpace -= r3;
        return;
    L7:
        if (r2 >= this.prefetchWindowStartLine) goto L10;
        this.prefetchWindowStartLine = r2;
        this.prefetchWindowStartExtraSpace -= r3;
        return;
    }

    private final void cacheVisibleItemsInfo(int r2, int r3) {
        if (this.windowCache.containsKey(r2) == true) goto L5;
    L7:
        this.windowCache.set(r2, r3);
        this.prefetchWindowStartLine = Math.min(this.prefetchWindowStartLine, r2);
        this.prefetchWindowEndLine = Math.max(this.prefetchWindowEndLine, r2);
        List<LazyLayoutPrefetchState.PrefetchHandle> r1 = this.prefetchWindowHandles.remove(r2);
        if (r1 == null) goto L12;
        int r4 = r1.size();
        int r5 = 0;
    L10:
        if (r5 >= r4) goto L14;
        r1.get(r5).cancel();
        r5 = r5 + 1;
        goto L10
    L14:
        return;
    L12:
        return;
    L5:
        if (this.windowCache.get(r2) == r3) goto L7;
        this.shouldRefillWindow = true;
        goto L7
    }

    private final void removeOutOfBoundsItems(int r25, int r26) {
        this.indicesToRemove.clear();
        MutableIntObjectMap<List<LazyLayoutPrefetchState.PrefetchHandle>> r3 = this.prefetchWindowHandles;
        int[] r4 = r3.keys;
        long[] r5 = r3.metadata;
        int r6 = r5.length - 2;
        char r10 = 7;
        long r11 = -9187201950435737472L;
        if (r6 < 0) goto L24;
        int r15 = 0;
        long r16 = 128;
    L5:
        long r7 = r5[r15];
        long r18 = 255;
        if (((((~r7) << r10) & r7) & r11) == r11) goto L21;
        int r8 = 8 - ((~(r15 - r6)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r8) goto L18;
        if ((r7 & 255) >= 128) goto L15;
        char r21 = r10;
        int r12 = r4[(r15 << 3) + r9];
        if (r25 > r12) goto L17;
        if (r12 > r26) goto L17;
        this.indicesToRemove.add(r12);
    L17:
        r7 = r7 >> 8;
        r9 = r9 + 1;
        r10 = r21;
        r11 = r11;
        goto L8
    L15:
        r21 = r10;
        goto L17
    L18:
        char r22 = r10;
        long r23 = r11;
        if (r8 != 8) goto L25;
    L22:
        if (r15 == r6) goto L25;
        r15 = r15 + 1;
        r10 = r22;
        r11 = r23;
    L25:
        MutableIntIntMap r13 = this.windowCache;
        int[] r14 = r13.keys;
        long[] r17 = r13.metadata;
        int r19 = r17.length - 2;
        if (r19 < 0) goto L42;
        int r20 = 0;
    L28:
        long r24 = r17[r20];
        if (((((~r24) << r22) & r24) & r23) == r23) goto L40;
        int r27 = 8 - ((~(r20 - r19)) >>> 31);
        int r110 = 0;
    L31:
        if (r110 >= r27) goto L39;
        if ((r24 & r18) >= r16) goto L38;
        int r111 = r14[(r20 << 3) + r110];
        if (r25 > r111) goto L38;
        if (r111 > r26) goto L38;
        this.indicesToRemove.add(r111);
    L38:
        r24 = r24 >> 8;
        r110 = r110 + 1;
        goto L31
    L39:
        if (r27 != 8) goto L42;
    L40:
        if (r20 == r19) goto L42;
        r20 = r20 + 1;
    L42:
        MutableIntSet r1 = this.indicesToRemove;
        int[] r2 = r1.elements;
        long[] r28 = r1.metadata;
        int r29 = r28.length - 2;
        if (r29 < 0) goto L61;
        int r30 = 0;
    L45:
        long r31 = r28[r30];
        if (((((~r31) << r22) & r31) & r23) == r23) goto L59;
        int r32 = 8 - ((~(r30 - r29)) >>> 31);
        int r33 = 0;
    L48:
        if (r33 >= r32) goto L58;
        if ((r31 & r18) >= r16) goto L57;
        int r34 = r2[(r30 << 3) + r33];
        List<LazyLayoutPrefetchState.PrefetchHandle> r112 = this.prefetchWindowHandles.remove(r34);
        if (r112 == null) goto L56;
        int r113 = r112.size();
        int r114 = 0;
    L54:
        if (r114 >= r113) goto L56;
        r112.get(r114).cancel();
        r114 = r114 + 1;
    L56:
        this.windowCache.remove(r34);
    L57:
        r31 = r31 >> 8;
        r33 = r33 + 1;
        goto L48
    L58:
        if (r32 == 8) goto L59;
        return;
    L59:
        if (r30 == r29) goto L81;
        r30 = r30 + 1;
        goto L45
    L81:
        return;
    L61:
        return;
    L21:
        r22 = r10;
        r23 = r11;
        goto L22
    L24:
        r22 = 7;
        r23 = -9187201950435737472L;
        r16 = 128;
        r18 = 255;
        goto L25
    }

    private final void onItemPrefetched(CacheWindowScope r1, int r2, int r3) {
        cachePrefetchedItem(r2, r3);
        scheduleNextItemIfNeeded(r1);
        traceWindowInfo();
    }

    private final void scheduleNextItemIfNeeded(final CacheWindowScope r4) {
        if (Math.signum(this.previousPassDelta) > 0.0f) goto L8;
        if (this.prefetchWindowEndExtraSpace <= 0) goto L12;
        int r0 = this.prefetchWindowEndLine + 1;
    L13:
        if (r0 > 0) goto L15;
        return;
    L15:
        if (r4.getLastIndexInLine(r0) != (-1)) goto L17;
        return;
    L17:
        if (r4.getLastIndexInLine(r0) >= this.itemsCount) goto L22;
        this.prefetchWindowHandles.set(r0, r4.schedulePrefetch(r0, new CacheWindowLogic$$ExternalSyntheticLambda1(this, r4)));
        return;
    L22:
        return;
    L12:
        r0 = -1;
        goto L13
    L8:
        if (Math.signum(this.previousPassDelta) <= 0.0f) goto L12;
        if (this.prefetchWindowStartExtraSpace <= 0) goto L12;
        r0 = this.prefetchWindowStartLine - 1;
        goto L13
    }

    private static final Unit scheduleNextItemIfNeeded$lambda$15(CacheWindowLogic r0, CacheWindowScope r1, int r2, int r3) {
        r0.onItemPrefetched(r1, r2, r3);
        return Unit.INSTANCE;
    }
}
