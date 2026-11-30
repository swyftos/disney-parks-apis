package androidx.compose.foundation.text.selection;

import androidx.collection.LongIntMap;
import androidx.collection.LongObjectMap;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectionLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010+\u001a\u00020,2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020,0.H\u0016J\u0012\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u0016J\u0010\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u0000H\u0002J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\r032\u0006\u00104\u001a\u00020\rH\u0016J2\u00105\u001a\u00020,*\b\u0012\u0004\u0012\u00020\r062\u0006\u00104\u001a\u00020\r2\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\bH\u0002J\b\u0010:\u001a\u00020;H\u0016J\u0018\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u000bH\u0002J\u0018\u0010?\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u000bH\u0002J\u0010\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020CH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0014\u0010%\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\"R\u0014\u0010'\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\"R\u0014\u0010)\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\"¨\u0006D"}, d2 = {"Landroidx/compose/foundation/text/selection/MultiSelectionLayout;", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "selectableIdToInfoListIndex", "Landroidx/collection/LongIntMap;", "infoList", "", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "startSlot", "", "endSlot", "isStartHandle", "", "previousSelection", "Landroidx/compose/foundation/text/selection/Selection;", "<init>", "(Landroidx/collection/LongIntMap;Ljava/util/List;IIZLandroidx/compose/foundation/text/selection/Selection;)V", "getSelectableIdToInfoListIndex", "()Landroidx/collection/LongIntMap;", "getInfoList", "()Ljava/util/List;", "getStartSlot", "()I", "getEndSlot", "()Z", "getPreviousSelection", "()Landroidx/compose/foundation/text/selection/Selection;", "size", "getSize", "crossStatus", "Landroidx/compose/foundation/text/selection/CrossStatus;", "getCrossStatus", "()Landroidx/compose/foundation/text/selection/CrossStatus;", "startInfo", "getStartInfo", "()Landroidx/compose/foundation/text/selection/SelectableInfo;", "endInfo", "getEndInfo", "currentInfo", "getCurrentInfo", "firstInfo", "getFirstInfo", "lastInfo", "getLastInfo", "forEachMiddleInfo", "", "block", "Lkotlin/Function1;", "shouldRecomputeSelection", "other", "shouldAnyInfoRecomputeSelection", "createSubSelections", "Landroidx/collection/LongObjectMap;", "selection", "createAndPutSubSelection", "Landroidx/collection/MutableLongObjectMap;", "info", "minOffset", "maxOffset", "toString", "", "startOrEndSlotToIndex", "slot", "isStartSlot", "slotToIndex", "isMinimumSlot", "getInfoListIndexBySelectableId", "id", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class MultiSelectionLayout implements SelectionLayout {
    private final int endSlot;
    private final List<SelectableInfo> infoList;
    private final boolean isStartHandle;
    private final Selection previousSelection;
    private final LongIntMap selectableIdToInfoListIndex;
    private final int startSlot;

    /* JADX INFO: compiled from: SelectionLayout.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[CrossStatus.values().length];
            r0[CrossStatus.COLLAPSED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[CrossStatus.NOT_CROSSED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[CrossStatus.CROSSED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$bGWATz77oUdju4t2y-YYNubiF8Y, reason: not valid java name */
    public static /* synthetic */ Unit m2040$r8$lambda$bGWATz77oUdju4t2yYYNubiF8Y(MultiSelectionLayout r0, MutableLongObjectMap r1, Selection r2, SelectableInfo r3) {
        return createSubSelections$lambda$5$lambda$3(r0, r1, r2, r3);
    }

    public MultiSelectionLayout(LongIntMap r1, List<SelectableInfo> r2, int r3, int r4, boolean r5, Selection r6) {
        this.selectableIdToInfoListIndex = r1;
        this.infoList = r2;
        this.startSlot = r3;
        this.endSlot = r4;
        this.isStartHandle = r5;
        this.previousSelection = r6;
        boolean r7 = true;
        if (r2.size() > 1) goto L6;
        r7 = false;
    L6:
        if (r7 == true) goto L9;
        InlineClassHelperKt.throwIllegalStateException("MultiSelectionLayout requires an infoList size greater than 1, was " + r2.size() + '.');
        return;
    }

    public final LongIntMap getSelectableIdToInfoListIndex() {
        return this.selectableIdToInfoListIndex;
    }

    public final List<SelectableInfo> getInfoList() {
        return this.infoList;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public int getStartSlot() {
        return this.startSlot;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public int getEndSlot() {
        return this.endSlot;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public boolean isStartHandle() {
        return this.isStartHandle;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public Selection getPreviousSelection() {
        return this.previousSelection;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public int getSize() {
        return this.infoList.size();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public CrossStatus getCrossStatus() {
        if (getStartSlot() >= getEndSlot()) goto L7;
        return CrossStatus.NOT_CROSSED;
    L7:
        if (getStartSlot() <= getEndSlot()) goto L11;
        return CrossStatus.CROSSED;
    L11:
        return this.infoList.get(getStartSlot() / 2).getRawCrossStatus();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public SelectableInfo getStartInfo() {
        return this.infoList.get(startOrEndSlotToIndex(getStartSlot(), true));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public SelectableInfo getEndInfo() {
        return this.infoList.get(startOrEndSlotToIndex(getEndSlot(), false));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public SelectableInfo getCurrentInfo() {
        if (isStartHandle() == false) goto L7;
        return getStartInfo();
    L7:
        return getEndInfo();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public SelectableInfo getFirstInfo() {
        if (getCrossStatus() != CrossStatus.CROSSED) goto L7;
        return getEndInfo();
    L7:
        return getStartInfo();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public SelectableInfo getLastInfo() {
        if (getCrossStatus() != CrossStatus.CROSSED) goto L7;
        return getStartInfo();
    L7:
        return getEndInfo();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public void forEachMiddleInfo(Function1<? super SelectableInfo, Unit> r4) {
        int r0 = getInfoListIndexBySelectableId(getFirstInfo().getSelectableId());
        int r1 = getInfoListIndexBySelectableId(getLastInfo().getSelectableId());
        int r2 = r0 + 1;
        if (r2 >= r1) goto L7;
    L5:
        if (r2 >= r1) goto L9;
        r4.invoke(this.infoList.get(r2));
        r2 = r2 + 1;
        goto L5
    L9:
        return;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public boolean shouldRecomputeSelection(SelectionLayout r3) {
        if (getPreviousSelection() == null) goto L18;
        if (r3 != null) goto L6;
        return true;
    L6:
        if ((r3 instanceof MultiSelectionLayout) == false) goto L21;
        MultiSelectionLayout r4 = (MultiSelectionLayout) r3;
        if (isStartHandle() == r4.isStartHandle()) goto L10;
        return true;
    L10:
        if (getStartSlot() == r4.getStartSlot()) goto L12;
        return true;
    L12:
        if (getEndSlot() == r4.getEndSlot()) goto L14;
        return true;
    L14:
        if (shouldAnyInfoRecomputeSelection(r4) == true) goto L25;
        return false;
    L25:
        return true;
    L21:
        return true;
    L18:
        return true;
    }

    private final boolean shouldAnyInfoRecomputeSelection(MultiSelectionLayout r7) {
        if (getSize() == r7.getSize()) goto L5;
        return true;
    L5:
        int r0 = this.infoList.size();
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L11;
        if (this.infoList.get(r3).shouldRecomputeSelection(r7.infoList.get(r3)) == true) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return true;
    L11:
        return false;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public LongObjectMap<Selection> createSubSelections(final Selection r7) {
        if (r7.getStart().getSelectableId() == r7.getEnd().getSelectableId()) goto L5;
        final MutableLongObjectMap<Selection> r1 = LongObjectMapKt.mutableLongObjectMapOf();
        if (r7.getHandlesCrossed() == false) goto L21;
        Selection.AnchorInfo r0 = r7.getEnd();
    L22:
        createAndPutSubSelection(r1, r7, getFirstInfo(), r0.getOffset(), getFirstInfo().getTextLength());
        forEachMiddleInfo(new MultiSelectionLayout$$ExternalSyntheticLambda0(this, r1, r7));
        if (r7.getHandlesCrossed() == false) goto L25;
        Selection.AnchorInfo r6 = r7.getStart();
    L26:
        createAndPutSubSelection(r1, r7, getLastInfo(), 0, r6.getOffset());
        return r1;
    L25:
        r6 = r7.getEnd();
        goto L26
    L21:
        r0 = r7.getStart();
        goto L22
    L5:
        if (r7.getHandlesCrossed() == false) goto L9;
        if (r7.getStart().getOffset() < r7.getEnd().getOffset()) goto L9;
    L12:
        boolean r8 = true;
    L14:
        if (r8 == true) goto L17;
        InlineClassHelperKt.throwIllegalStateException("unexpectedly miss-crossed selection: " + r7);
    L17:
        return LongObjectMapKt.longObjectMapOf(r7.getStart().getSelectableId(), r7);
    L9:
        if (r7.getHandlesCrossed() == false) goto L11;
    L13:
        r8 = false;
        goto L14
    L11:
        if (r7.getStart().getOffset() > r7.getEnd().getOffset()) goto L13;
        goto L12
    }

    private static final Unit createSubSelections$lambda$5$lambda$3(MultiSelectionLayout r6, MutableLongObjectMap r7, Selection r8, SelectableInfo r9) {
        r6.createAndPutSubSelection(r7, r8, r9, 0, r9.getTextLength());
        return Unit.INSTANCE;
    }

    private final void createAndPutSubSelection(MutableLongObjectMap<Selection> r1, Selection r2, SelectableInfo r3, int r4, int r5) {
        if (r2.getHandlesCrossed() == false) goto L5;
        Selection r0 = r3.makeSingleLayoutSelection(r5, r4);
    L6:
        if (r4 > r5) goto L8;
        boolean r6 = true;
    L9:
        if (r6 == true) goto L11;
        InlineClassHelperKt.throwIllegalStateException("minOffset should be less than or equal to maxOffset: " + r0);
    L11:
        r1.put(r3.getSelectableId(), r0);
        return;
    L8:
        r6 = false;
        goto L9
    L5:
        r0 = r3.makeSingleLayoutSelection(r4, r5);
        goto L6
    }

    public String toString() {
        boolean r2 = true;
        float r3 = 2;
        StringBuilder r0 = new StringBuilder("MultiSelectionLayout(isStartHandle=").append(isStartHandle()).append(", startPosition=").append((getStartSlot() + 1) / r3).append(", endPosition=").append((getEndSlot() + 1) / r3).append(", crossed=").append(getCrossStatus()).append(", infos=");
        StringBuilder r1 = new StringBuilder("[\n\t");
        List<SelectableInfo> r9 = this.infoList;
        int r4 = r9.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        SelectableInfo r6 = r9.get(r5);
        if (r2 == false) goto L7;
        r2 = false;
    L8:
        r5 = r5 + 1;
        r1.append(r5 + " -> " + r6);
        goto L3
    L7:
        r1.append(",\n\t");
        goto L8
    L9:
        r1.append("\n]");
        String r10 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r10, "toString(...)");
        return r0.append(r10).append(')').toString();
    }

    private final int startOrEndSlotToIndex(int r4, boolean r5) {
        int r0 = WhenMappings.$EnumSwitchMapping$0[getCrossStatus().ordinal()];
        if (r0 != 1) goto L5;
    L13:
        r5 = true;
    L15:
        return slotToIndex(r4, r5);
    L5:
        if (r0 == 2) goto L15;
        if (r0 != 3) goto L12;
        if (r5 == false) goto L13;
        r5 = false;
        goto L15
    L12:
        throw new NoWhenBranchMatchedException();
    }

    private final int slotToIndex(int r1, boolean r2) {
        return (r1 - (!r2 ? 1 : 0)) / 2;
    }

    private final int getInfoListIndexBySelectableId(long r4) {
        return this.selectableIdToInfoListIndex.get(r4);
    L4:
        e = move-exception;
        throw new IllegalStateException("Invalid selectableId: " + r4, e);
    }
}
