package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0003KLMB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0082\u0001\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\t\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0003H\u0002J\u0006\u0010-\u001a\u00020\u0019J\b\u0010.\u001a\u00020\u0019H\u0002J1\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00020\f2\u0012\b\u0002\u00102\u001a\f0\bR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0002\u00103J\u001f\u00104\u001a\u00020\u00192\u0006\u00100\u001a\u00028\u00002\b\b\u0002\u00105\u001a\u00020!H\u0002¢\u0006\u0002\u00106J\u0018\u00107\u001a\u0004\u0018\u00010\u00152\u0006\u0010,\u001a\u00020\u00032\u0006\u00108\u001a\u00020\fJ\u0019\u00109\u001a\u00020\f*\u00020:2\u0006\u00100\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010;R$\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\f0\bR\b\u0012\u0004\u0012\u00028\u00000\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010<\u001a\u00020=8F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0011\u0010@\u001a\u00020A¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0018\u0010D\u001a\u00020!*\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0018\u00101\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0018\u0010I\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010H¨\u0006N"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "T", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "", "<init>", "()V", "keyToItemInfoMap", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "firstVisibleIndex", "", "movingAwayKeys", "Landroidx/collection/MutableScatterSet;", "movingInFromStartBound", "", "movingInFromEndBound", "movingAwayToStartBound", "movingAwayToEndBound", "disappearingItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "displayingNode", "Landroidx/compose/ui/node/DrawModifierNode;", "onMeasured", "", "consumedScroll", "layoutWidth", "layoutHeight", "positionedItems", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItemProvider;", "isVertical", "", "isLookingAhead", "laneCount", "hasLookaheadOccurred", "layoutMinOffset", "layoutMaxOffset", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "removeInfoForKey", "key", "reset", "releaseAnimations", "initializeAnimation", "item", "mainAxisOffset", "itemInfo", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;ILandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;)V", "startPlacementAnimationsIfNeeded", "isMovingAway", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;Z)V", "getAnimation", "placeableIndex", "updateAndReturnOffsetFor", "", "([ILandroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "minSizeToFitDisappearingItems", "Landroidx/compose/ui/unit/IntSize;", "getMinSizeToFitDisappearingItems-YbymL2g", "()J", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "hasAnimations", "getHasAnimations", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)Z", "getMainAxisOffset", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "crossAxisOffset", "getCrossAxisOffset", "ItemInfo", "DisplayingDisappearingItemsElement", "DisplayingDisappearingItemsNode", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LazyLayoutItemAnimator<T extends LazyLayoutMeasuredItem> {
    public static final int $stable = 8;
    private final List<LazyLayoutItemAnimation> disappearingItems;
    private DrawModifierNode displayingNode;
    private int firstVisibleIndex;
    private LazyLayoutKeyIndexMap keyIndexMap;
    private final MutableScatterMap<Object, LazyLayoutItemAnimator<T>.ItemInfo> keyToItemInfoMap;
    private final Modifier modifier;
    private final MutableScatterSet<Object> movingAwayKeys;
    private final List<T> movingAwayToEndBound;
    private final List<T> movingAwayToStartBound;
    private final List<T> movingInFromEndBound;
    private final List<T> movingInFromStartBound;

    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\f\u0010\u000b\u001a\u00020\t*\u00020\fH\u0016J\r\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004HÂ\u0003J\u0017\u0010\u000e\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "create", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class DisplayingDisappearingItemsElement extends ModifierNodeElement<DisplayingDisappearingItemsNode> {
        private final LazyLayoutItemAnimator<?> animator;

        private final LazyLayoutItemAnimator<?> component1() {
            return this.animator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingDisappearingItemsElement copy$default(DisplayingDisappearingItemsElement r0, LazyLayoutItemAnimator r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.animator;
        L6:
            return r0.copy(r1);
        }

        public final DisplayingDisappearingItemsElement copy(LazyLayoutItemAnimator<?> r1) {
            return new DisplayingDisappearingItemsElement(r1);
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof DisplayingDisappearingItemsElement) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.areEqual(this.animator, ((DisplayingDisappearingItemsElement) r4).animator) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.animator + ')';
        }

        /* JADX INFO: renamed from: create, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Modifier.Node m1251create() {
            return create();
        }

        public /* bridge */ /* synthetic */ void update(Modifier.Node r1) {
            update((DisplayingDisappearingItemsNode) r1);
        }

        public DisplayingDisappearingItemsElement(LazyLayoutItemAnimator<?> r1) {
            this.animator = r1;
        }

        public DisplayingDisappearingItemsNode create() {
            return new DisplayingDisappearingItemsNode(this.animator);
        }

        public void update(DisplayingDisappearingItemsNode r1) {
            r1.setAnimator(this.animator);
        }

        public void inspectableProperties(InspectorInfo r1) {
            r1.setName("DisplayingDisappearingItemsElement");
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0012\u0010\f\u001a\u00020\b2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004J\r\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004HÂ\u0003J\u0017\u0010\u000e\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "draw", "", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "onAttach", "onDetach", "setAnimator", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class DisplayingDisappearingItemsNode extends Modifier.Node implements DrawModifierNode {
        private LazyLayoutItemAnimator<?> animator;

        private final LazyLayoutItemAnimator<?> component1() {
            return this.animator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingDisappearingItemsNode copy$default(DisplayingDisappearingItemsNode r0, LazyLayoutItemAnimator r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.animator;
        L6:
            return r0.copy(r1);
        }

        public final DisplayingDisappearingItemsNode copy(LazyLayoutItemAnimator<?> r1) {
            return new DisplayingDisappearingItemsNode(r1);
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof DisplayingDisappearingItemsNode) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.areEqual(this.animator, ((DisplayingDisappearingItemsNode) r4).animator) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.animator + ')';
        }

        public DisplayingDisappearingItemsNode(LazyLayoutItemAnimator<?> r1) {
            this.animator = r1;
        }

        public void draw(ContentDrawScope r9) {
            List r8 = LazyLayoutItemAnimator.access$getDisappearingItems$p(this.animator);
            int r0 = r8.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L14;
            LazyLayoutItemAnimation r2 = (LazyLayoutItemAnimation) r8.get(r1);
            GraphicsLayer r3 = r2.getLayer();
            if (r3 == null) goto L10;
            float r4 = IntOffset.getX-impl(r2.m1241getFinalOffsetnOccac());
            float r5 = IntOffset.getY-impl(r2.m1241getFinalOffsetnOccac());
            DrawScope r6 = (DrawScope) r9;
            float r7 = r4 - IntOffset.getX-impl(r3.getTopLeft-nOcc-ac());
            float r10 = r5 - IntOffset.getY-impl(r3.getTopLeft-nOcc-ac());
            r6.getDrawContext().getTransform().translate(r7, r10);
            GraphicsLayerKt.drawLayer(r6, r3);     // Catch: Throwable -> L11
            r6.getDrawContext().getTransform().translate(-r7, -r10);
        L11:
            th = move-exception;
            r6.getDrawContext().getTransform().translate(-r7, -r10);
            throw th;
        L10:
            r1 = r1 + 1;
            goto L3
        L14:
            r9.drawContent();
        }

        public void onAttach() {
            LazyLayoutItemAnimator.access$setDisplayingNode$p(this.animator, this);
        }

        public void onDetach() {
            this.animator.reset();
        }

        public final void setAnimator(LazyLayoutItemAnimator<?> r2) {
            if (Intrinsics.areEqual(this.animator, r2) == false) goto L5;
            return;
        L5:
            if (getNode().isAttached() == false) goto L9;
            this.animator.reset();
            LazyLayoutItemAnimator.access$setDisplayingNode$p(r2, this);
            this.animator = r2;
            return;
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00028\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010+R0\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001fR\u001e\u0010 \u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u001e\u0010\"\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014¨\u0006,"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;", "", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "value", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "animations", "getAnimations", "()[Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "[Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "getConstraints-DWUhwKw", "()Landroidx/compose/ui/unit/Constraints;", "setConstraints-_Sx5XlM", "(Landroidx/compose/ui/unit/Constraints;)V", "crossAxisOffset", "", "getCrossAxisOffset", "()I", "setCrossAxisOffset", "(I)V", "lane", "getLane", "setLane", "span", "getSpan", "setSpan", "isRunningPlacement", "", "()Z", "layoutMinOffset", "getLayoutMinOffset", "layoutMaxOffset", "getLayoutMaxOffset", "updateAnimation", "", "positionedItem", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;III)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class ItemInfo {
        private LazyLayoutItemAnimation[] animations;
        private Constraints constraints;
        private int crossAxisOffset;
        private int lane;
        private int layoutMaxOffset;
        private int layoutMinOffset;
        private int span;
        final /* synthetic */ LazyLayoutItemAnimator<T> this$0;

        /* JADX INFO: renamed from: $r8$lambda$dY60w3-qgorennD9TiFz3Mm3Dh0, reason: not valid java name */
        public static /* synthetic */ Unit m1252$r8$lambda$dY60w3qgorennD9TiFz3Mm3Dh0(LazyLayoutItemAnimator r0) {
            return updateAnimation$lambda$3$lambda$1(r0);
        }

        public ItemInfo(LazyLayoutItemAnimator r1) {
            this.this$0 = r1;
            this.animations = LazyLayoutItemAnimatorKt.access$getEmptyArray$p();
            this.span = 1;
        }

        public final LazyLayoutItemAnimation[] getAnimations() {
            return this.animations;
        }

        /* JADX INFO: renamed from: getConstraints-DWUhwKw, reason: not valid java name */
        public final Constraints m1253getConstraintsDWUhwKw() {
            return this.constraints;
        }

        /* JADX INFO: renamed from: setConstraints-_Sx5XlM, reason: not valid java name */
        public final void m1254setConstraints_Sx5XlM(Constraints r1) {
            this.constraints = r1;
        }

        public final int getCrossAxisOffset() {
            return this.crossAxisOffset;
        }

        public final void setCrossAxisOffset(int r1) {
            this.crossAxisOffset = r1;
        }

        public final int getLane() {
            return this.lane;
        }

        public final void setLane(int r1) {
            this.lane = r1;
        }

        public final int getSpan() {
            return this.span;
        }

        public final void setSpan(int r1) {
            this.span = r1;
        }

        private final boolean isRunningPlacement() {
            LazyLayoutItemAnimation[] r5 = this.animations;
            int r0 = r5.length;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L10;
            LazyLayoutItemAnimation r3 = r5[r2];
            if (r3 == null) goto L9;
            if (r3.isRunningMovingAwayAnimation() != true) goto L9;
            return true;
        L9:
            r2 = r2 + 1;
            goto L3
        L10:
            return false;
        }

        public final int getLayoutMinOffset() {
            return this.layoutMinOffset;
        }

        public final int getLayoutMaxOffset() {
            return this.layoutMaxOffset;
        }

        public static /* synthetic */ void updateAnimation$default(ItemInfo r7, LazyLayoutMeasuredItem r8, CoroutineScope r9, GraphicsContext r10, int r11, int r12, int r13, int r14, Object r15) {
            if ((r14 & 32) == 0) goto L5;
            r13 = LazyLayoutItemAnimator.access$getCrossAxisOffset(r7.this$0, r8);
        L5:
            r7.updateAnimation(r8, r9, r10, r11, r12, r13);
        }

        public final void updateAnimation(T r4, CoroutineScope r5, GraphicsContext r6, int r7, int r8, int r9) {
            if (isRunningPlacement() == true) goto L5;
            this.layoutMinOffset = r7;
            this.layoutMaxOffset = r8;
        L5:
            int r10 = r4.getPlaceablesCount();
            int r11 = this.animations.length;
        L6:
            if (r10 >= r11) goto L12;
            LazyLayoutItemAnimation r0 = this.animations[r10];
            if (r0 == null) goto L10;
            r0.release();
        L10:
            r10 = r10 + 1;
            goto L6
        L12:
            if (this.animations.length == r4.getPlaceablesCount()) goto L14;
            Object[] r12 = Arrays.copyOf(this.animations, r4.getPlaceablesCount());
            Intrinsics.checkNotNullExpressionValue(r12, "copyOf(...)");
            this.animations = (LazyLayoutItemAnimation[]) r12;
        L14:
            this.constraints = Constraints.box-impl(r4.mo1173getConstraintsmsEJaDk());
            this.crossAxisOffset = r9;
            this.lane = r4.getLane();
            this.span = r4.getSpan();
            int r13 = r4.getPlaceablesCount();
            final LazyLayoutItemAnimator<T> r14 = this.this$0;
            int r15 = 0;
        L15:
            if (r15 >= r13) goto L27;
            LazyLayoutAnimationSpecsNode r1 = LazyLayoutItemAnimatorKt.access$getSpecs(r4.getParentData(r15));
            if (r1 != null) goto L22;
            LazyLayoutItemAnimation r2 = this.animations[r15];
            if (r2 == null) goto L21;
            r2.release();
        L21:
            this.animations[r15] = null;
        L26:
            r15 = r15 + 1;
            goto L15
        L22:
            LazyLayoutItemAnimation r3 = this.animations[r15];
            if (r3 != null) goto L25;
            r3 = new LazyLayoutItemAnimation(r5, r6, new LazyLayoutItemAnimator$ItemInfo$$ExternalSyntheticLambda0(r14));
            this.animations[r15] = r3;
        L25:
            r3.setFadeInSpec(r1.getFadeInSpec());
            r3.setPlacementSpec(r1.getPlacementSpec());
            r3.setFadeOutSpec(r1.getFadeOutSpec());
            goto L26
        }

        private static final Unit updateAnimation$lambda$3$lambda$1(LazyLayoutItemAnimator r0) {
            DrawModifierNode r1 = LazyLayoutItemAnimator.access$getDisplayingNode$p(r0);
            if (r1 == null) goto L6;
            DrawModifierNodeKt.invalidateDraw(r1);
        L6:
            return Unit.INSTANCE;
        }
    }

    static {
    }

    public LazyLayoutItemAnimator() {
        this.keyToItemInfoMap = ScatterMapKt.mutableScatterMapOf();
        this.movingAwayKeys = ScatterSetKt.mutableScatterSetOf();
        this.movingInFromStartBound = new ArrayList();
        this.movingInFromEndBound = new ArrayList();
        this.movingAwayToStartBound = new ArrayList();
        this.movingAwayToEndBound = new ArrayList();
        this.disappearingItems = new ArrayList();
        this.modifier = new DisplayingDisappearingItemsElement(this);
    }

    public static final /* synthetic */ int access$getCrossAxisOffset(LazyLayoutItemAnimator r0, LazyLayoutMeasuredItem r1) {
        return r0.getCrossAxisOffset(r1);
    }

    public static final /* synthetic */ List access$getDisappearingItems$p(LazyLayoutItemAnimator r0) {
        return r0.disappearingItems;
    }

    public static final /* synthetic */ DrawModifierNode access$getDisplayingNode$p(LazyLayoutItemAnimator r0) {
        return r0.displayingNode;
    }

    public static final /* synthetic */ void access$setDisplayingNode$p(LazyLayoutItemAnimator r0, DrawModifierNode r1) {
        r0.displayingNode = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onMeasured(int r44, int r45, int r46, List<T> r47, final LazyLayoutKeyIndexMap r48, LazyLayoutMeasuredItemProvider<T> r49, boolean r50, boolean r51, int r52, boolean r53, int r54, int r55, CoroutineScope r56, GraphicsContext r57) {
        final LazyLayoutKeyIndexMap r11 = this.keyIndexMap;
        this.keyIndexMap = r48;
        List<T> r2 = r47;
        int r3 = r2.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (getHasAnimations(r47.get(r4)) == true) goto L12;
        r4 = r4 + 1;
    L12:
        int r5 = this.firstVisibleIndex;
        LazyLayoutMeasuredItem r6 = (LazyLayoutMeasuredItem) CollectionsKt.firstOrNull(r47);
        if (r6 == null) goto L15;
        int r7 = r6.getIndex();
    L16:
        this.firstVisibleIndex = r7;
        if (r50 == false) goto L19;
        long r8 = IntOffset.constructor-impl((((long) r44) & 4294967295L) | (((long) 0) << 32));
    L20:
        if (r51 == true) goto L24;
        if (r53 == false) goto L24;
        boolean r14 = false;
    L25:
        MutableScatterMap<Object, LazyLayoutItemAnimator<T>.ItemInfo> r1 = this.keyToItemInfoMap;
        Object[] r15 = r1.keys;
        long[] r9 = r1.metadata;
        int r13 = r9.length - 2;
        if (r13 < 0) goto L41;
        List<T> r24 = r2;
        int r12 = 0;
    L28:
        long r10 = r9[r12];
        boolean r26 = r14;
        Object[] r27 = r15;
        if (((((~r10) << 7) & r10) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L39;
        int r16 = 8 - ((~(r12 - r13)) >>> 31);
        int r17 = 0;
    L31:
        if (r17 >= r16) goto L38;
        if ((r10 & 255) >= 128) goto L36;
        this.movingAwayKeys.add(r27[(r12 << 3) + r17]);
    L36:
        r10 = r10 >> 8;
        r17 = r17 + 1;
        goto L31
    L38:
        if (r16 == 8) goto L39;
    L42:
        int r18 = r24.size();
        int r19 = 0;
    L44:
        if (r19 >= r18) goto L103;
        T r110 = r47.get(r19);
        this.movingAwayKeys.remove(r110.getKey());
        if (getHasAnimations(r110) == false) goto L101;
        LazyLayoutItemAnimator<T>.ItemInfo r28 = this.keyToItemInfoMap.get(r110.getKey());
        if (r11 == null) goto L50;
        int r111 = r11.getIndex(r110.getKey());
    L51:
        if (r111 != (-1)) goto L54;
        if (r11 == null) goto L54;
        boolean r112 = true;
    L55:
        if (r28 != null) goto L77;
        LazyLayoutItemAnimator<T>.ItemInfo r113 = new ItemInfo(this);
        ItemInfo.updateAnimation$default(r113, r110, r56, r57, r54, r55, 0, 32, null);
        int r36 = r18;
        int r37 = r19;
        this.keyToItemInfoMap.set(r110.getKey(), r113);
        if (r110.getIndex() != r111) goto L59;
    L64:
        long r25 = r110.mo1174getOffsetBjo55l4(0);
        if (r110.isVertical() == false) goto L67;
        int r20 = IntOffset.getY-impl(r25);
    L68:
        initializeAnimation(r110, r20, r113);
        if (r112 == false) goto L76;
        LazyLayoutItemAnimation[] r21 = r113.getAnimations();
        int r22 = r21.length;
        int r114 = 0;
    L71:
        if (r114 >= r22) goto L76;
        LazyLayoutItemAnimation r115 = r21[r114];
        if (r115 == null) goto L75;
        r115.animateAppearance();
        Unit r116 = Unit.INSTANCE;
    L75:
        r114 = r114 + 1;
    L76:
        Unit r23 = Unit.INSTANCE;
    L102:
        r19 = r37 + 1;
        r18 = r36;
        goto L44
    L67:
        r20 = IntOffset.getX-impl(r25);
        goto L68
    L59:
        if (r111 == (-1)) goto L64;
        if (r111 >= r5) goto L62;
        boolean r29 = this.movingInFromStartBound.add(r110);
    L63:
        Boolean.valueOf(r29);
        goto L102
    L62:
        r29 = this.movingInFromEndBound.add(r110);
        goto L63
    L77:
        r36 = r18;
        r37 = r19;
        if (r26 == false) goto L100;
        ItemInfo.updateAnimation$default(r28, r110, r56, r57, r54, r55, 0, 32, null);
        LazyLayoutItemAnimation[] r30 = r28.getAnimations();
        int r31 = r30.length;
        int r117 = 0;
    L80:
        if (r117 >= r31) goto L87;
        LazyLayoutItemAnimation r118 = r30[r117];
        LazyLayoutItemAnimation[] r210 = r30;
        int r211 = r31;
        if (r118 == null) goto L86;
        if (IntOffset.equals-impl0(r118.m1244getRawOffsetnOccac(), LazyLayoutItemAnimation.Companion.m1248getNotInitializednOccac()) == true) goto L86;
        r118.m1247setRawOffsetgyyYBs(IntOffset.plus-qkQi6aY(r118.m1244getRawOffsetnOccac(), r8));
    L86:
        r117 = r117 + 1;
        r30 = r210;
        r31 = r211;
        goto L80
    L87:
        if (r112 == false) goto L99;
        LazyLayoutItemAnimation[] r32 = r28.getAnimations();
        int r33 = r32.length;
        int r34 = 0;
    L89:
        if (r34 >= r33) goto L99;
        LazyLayoutItemAnimation r35 = r32[r34];
        if (r35 == null) goto L98;
        if (r35.isDisappearanceAnimationInProgress() == false) goto L97;
        this.disappearingItems.remove(r35);
        DrawModifierNode r119 = this.displayingNode;
        if (r119 == null) goto L97;
        DrawModifierNodeKt.invalidateDraw(r119);
        Unit r120 = Unit.INSTANCE;
    L97:
        r35.animateAppearance();
    L98:
        r34 = r34 + 1;
    L99:
        startPlacementAnimationsIfNeeded$default(this, r110, false, 2, null);
    L100:
        Unit r38 = Unit.INSTANCE;
    L54:
        r112 = false;
        goto L55
    L50:
        r111 = -1;
        goto L51
    L101:
        r36 = r18;
        r37 = r19;
        removeInfoForKey(r110.getKey());
        Unit r39 = Unit.INSTANCE;
        goto L102
    L103:
        int[] r40 = new int[r52];
        if (r26 == false) goto L124;
        if (r11 == null) goto L124;
        if (this.movingInFromStartBound.isEmpty() == true) goto L116;
        List<T> r41 = this.movingInFromStartBound;
        if (r41.size() <= 1) goto L111;
        CollectionsKt.sortWith(r41, new LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$1(r11));
    L111:
        List<T> r42 = this.movingInFromStartBound;
        int r121 = r42.size();
        int r122 = 0;
    L112:
        if (r122 >= r121) goto L114;
        T r43 = r42.get(r122);
        initializeAnimation$default(this, r43, r54 - updateAndReturnOffsetFor(r40, r43), null, 4, null);
        startPlacementAnimationsIfNeeded$default(this, r43, false, 2, null);
        r122 = r122 + 1;
        goto L112
    L114:
        ArraysKt.fill$default(r40, 0, 0, 0, 6, null);
    L116:
        if (this.movingInFromEndBound.isEmpty() == true) goto L124;
        List<T> r58 = this.movingInFromEndBound;
        if (r58.size() <= 1) goto L120;
        CollectionsKt.sortWith(r58, new LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1(r11));
    L120:
        List<T> r59 = this.movingInFromEndBound;
        int r123 = r59.size();
        int r124 = 0;
    L121:
        if (r124 >= r123) goto L123;
        T r60 = r59.get(r124);
        initializeAnimation$default(this, r60, (r55 + updateAndReturnOffsetFor(r40, r60)) - r60.getMainAxisSizeWithSpacings(), null, 4, null);
        startPlacementAnimationsIfNeeded$default(this, r60, false, 2, null);
        r124 = r124 + 1;
        goto L121
    L123:
        ArraysKt.fill$default(r40, 0, 0, 0, 6, null);
    L124:
        MutableScatterSet<Object> r61 = this.movingAwayKeys;
        Object[] r62 = r61.elements;
        long[] r63 = r61.metadata;
        int r64 = r63.length - 2;
        if (r64 < 0) goto L195;
        int r65 = 0;
    L127:
        long r125 = r63[r65];
        if (((((~r125) << 7) & r125) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L191;
        int r66 = 8 - ((~(r65 - r64)) >>> 31);
        int r67 = 0;
    L130:
        if (r67 >= r66) goto L188;
        if ((r125 & 255) >= 128) goto L186;
        Object r126 = r62[(r65 << 3) + r67];
        LazyLayoutItemAnimator<T>.ItemInfo r127 = this.keyToItemInfoMap.get(r126);
        if (r127 == 0) goto L186;
        long[] r310 = r63;
        int r68 = r48.getIndex(r126);
        Object[] r311 = r62;
        r127.setSpan(Math.min(r52, r127.getSpan()));
        int r312 = r67;
        r127.setLane(Math.min(r52 - r127.getSpan(), r127.getLane()));
        if (r68 != (-1)) goto L168;
        LazyLayoutItemAnimation[] r69 = r127.getAnimations();
        int r70 = r69.length;
        int r71 = 0;
        boolean r212 = false;
        int r213 = 0;
    L139:
        if (r71 >= r70) goto L165;
        LazyLayoutItemAnimation[] r214 = r69;
        LazyLayoutItemAnimation r72 = r214[r71];
        int r215 = r213 + 1;
        if (r72 != null) goto L143;
        int r313 = r71;
    L163:
        r71 = r313 + 1;
        r69 = r214;
        r213 = r215;
        goto L139
    L143:
        if (r72.isDisappearanceAnimationInProgress() == false) goto L146;
        Unit r73 = Unit.INSTANCE;
        r313 = r71;
        r212 = true;
        goto L163
    L146:
        if (r72.isDisappearanceAnimationFinished() == false) goto L150;
        r72.release();
        r127.getAnimations()[r213] = null;
        r313 = r71;
        this.disappearingItems.remove(r72);
        DrawModifierNode r74 = this.displayingNode;
        if (r74 == null) goto L163;
        DrawModifierNodeKt.invalidateDraw(r74);
        Unit r75 = Unit.INSTANCE;
        goto L163
    L150:
        r313 = r71;
        if (r72.getLayer() == null) goto L154;
        r72.animateDisappearance();
    L154:
        if (r72.isDisappearanceAnimationInProgress() == false) goto L159;
        this.disappearingItems.add(r72);
        DrawModifierNode r76 = this.displayingNode;
        if (r76 == null) goto L158;
        DrawModifierNodeKt.invalidateDraw(r76);
        Unit r77 = Unit.INSTANCE;
    L158:
        r212 = true;
    L160:
        Unit r78 = Unit.INSTANCE;
        goto L163
    L159:
        r72.release();
        r127.getAnimations()[r213] = null;
        goto L160
    L165:
        if (r212 == true) goto L167;
        removeInfoForKey(r126);
    L167:
        Unit r79 = Unit.INSTANCE;
    L187:
        r125 = r125 >> 8;
        r67 = r312 + 1;
        r63 = r310;
        r62 = r311;
        goto L130
    L168:
        Constraints r80 = r127.m1253getConstraintsDWUhwKw();
        Intrinsics.checkNotNull(r80);
        LazyLayoutMeasuredItem r81 = r49.mo1176getAndMeasurehBUhpc(r68, r127.getLane(), r127.getSpan(), r80.unbox-impl());
        r81.setNonScrollableItem(true);
        LazyLayoutItemAnimation[] r82 = r127.getAnimations();
        int r83 = r82.length;
        int r84 = 0;
    L169:
        if (r84 >= r83) goto L177;
        LazyLayoutItemAnimation r216 = r82[r84];
        int r217 = r83;
        if (r216 == null) goto L176;
        if (r216.isPlacementAnimationInProgress() != true) goto L176;
    L181:
        r127.updateAnimation(r81, r56, r57, r54, r55, r127.getCrossAxisOffset());
        if (r68 >= this.firstVisibleIndex) goto L184;
        boolean r85 = this.movingAwayToStartBound.add((T) r81);
    L185:
        Boolean.valueOf(r85);
        goto L187
    L184:
        r85 = this.movingAwayToEndBound.add((T) r81);
    L176:
        r84 = r84 + 1;
        r83 = r217;
        goto L169
    L177:
        if (r11 == null) goto L181;
        if (r68 != r11.getIndex(r126)) goto L181;
        removeInfoForKey(r126);
        Unit r86 = Unit.INSTANCE;
    L186:
        r310 = r63;
        r311 = r62;
        r312 = r67;
        goto L187
    L188:
        long[] r314 = r63;
        Object[] r315 = r62;
        if (r66 != 8) goto L195;
    L192:
        if (r65 == r64) goto L195;
        r65 = r65 + 1;
        r63 = r314;
        r62 = r315;
        goto L127
    L191:
        r314 = r63;
        r315 = r62;
    L195:
        if (this.movingAwayToStartBound.isEmpty() == true) goto L212;
        List<T> r87 = this.movingAwayToStartBound;
        if (r87.size() <= 1) goto L199;
        CollectionsKt.sortWith(r87, new LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$2(r48));
    L199:
        List<T> r88 = this.movingAwayToStartBound;
        int r89 = r88.size();
        int r90 = 0;
    L200:
        if (r90 >= r89) goto L209;
        T r91 = r88.get(r90);
        LazyLayoutItemAnimator<T>.ItemInfo r92 = this.keyToItemInfoMap.get(r91.getKey());
        Intrinsics.checkNotNull(r92);
        LazyLayoutItemAnimator<T>.ItemInfo r93 = r92;
        int r94 = updateAndReturnOffsetFor(r40, r91);
        if (r51 == false) goto L204;
        int r128 = getMainAxisOffset((LazyLayoutMeasuredItem) CollectionsKt.first(r47));
    L205:
        r91.position(r128 - r94, r93.getCrossAxisOffset(), r45, r46);
        if (r26 == false) goto L208;
        startPlacementAnimationsIfNeeded(r91, true);
    L208:
        r90 = r90 + 1;
        goto L200
    L204:
        r128 = r93.getLayoutMinOffset();
        goto L205
    L209:
        ArraysKt.fill$default(r40, 0, 0, 0, 6, null);
    L212:
        if (this.movingAwayToEndBound.isEmpty() == true) goto L226;
        List<T> r95 = this.movingAwayToEndBound;
        if (r95.size() <= 1) goto L216;
        CollectionsKt.sortWith(r95, new LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$2(r48));
    L216:
        List<T> r96 = this.movingAwayToEndBound;
        int r97 = r96.size();
        int r98 = 0;
    L217:
        if (r98 >= r97) goto L226;
        T r99 = r96.get(r98);
        LazyLayoutItemAnimator<T>.ItemInfo r100 = this.keyToItemInfoMap.get(r99.getKey());
        Intrinsics.checkNotNull(r100);
        LazyLayoutItemAnimator<T>.ItemInfo r101 = r100;
        int r102 = updateAndReturnOffsetFor(r40, r99);
        if (r51 == false) goto L221;
        LazyLayoutMeasuredItem r129 = (LazyLayoutMeasuredItem) CollectionsKt.last(r47);
        int r130 = getMainAxisOffset(r129) + r129.getMainAxisSizeWithSpacings();
    L222:
        r99.position((r130 - r99.getMainAxisSizeWithSpacings()) + r102, r101.getCrossAxisOffset(), r45, r46);
        if (r26 == false) goto L225;
        startPlacementAnimationsIfNeeded(r99, true);
    L225:
        r98 = r98 + 1;
        goto L217
    L221:
        r130 = r101.getLayoutMaxOffset();
    L226:
        List<T> r103 = this.movingAwayToStartBound;
        CollectionsKt.reverse(r103);
        Unit r104 = Unit.INSTANCE;
        r47.addAll(0, r103);
        r47.addAll(this.movingAwayToEndBound);
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.clear();
        return;
    L39:
        if (r12 == r13) goto L42;
        r12 = r12 + 1;
        r14 = r26;
        r15 = r27;
        goto L28
    L41:
        r24 = r2;
        r26 = r14;
    L24:
        r14 = true;
        goto L25
    L19:
        r8 = IntOffset.constructor-impl((((long) r44) << 32) | (((long) 0) & 4294967295L));
        goto L20
    L15:
        r7 = 0;
        goto L16
    L9:
        if (this.keyToItemInfoMap.isEmpty() == false) goto L12;
        releaseAnimations();
    }

    private final void removeInfoForKey(Object r3) {
        LazyLayoutItemAnimator<T>.ItemInfo r2 = this.keyToItemInfoMap.remove(r3);
        if (r2 == null) goto L12;
        LazyLayoutItemAnimation[] r4 = r2.getAnimations();
        if (r4 == null) goto L16;
        int r5 = r4.length;
        int r0 = 0;
    L7:
        if (r0 >= r5) goto L17;
        LazyLayoutItemAnimation r1 = r4[r0];
        if (r1 == null) goto L11;
        r1.release();
    L11:
        r0 = r0 + 1;
        goto L7
    L17:
        return;
    L16:
        return;
    }

    public final void reset() {
        releaseAnimations();
        this.keyIndexMap = null;
        this.firstVisibleIndex = -1;
    }

    private final void releaseAnimations() {
        if (this.keyToItemInfoMap.isNotEmpty() == false) goto L32;
        MutableScatterMap<Object, LazyLayoutItemAnimator<T>.ItemInfo> r0 = this.keyToItemInfoMap;
        Object[] r1 = r0.values;
        long[] r2 = r0.metadata;
        int r3 = r2.length - 2;
        if (r3 < 0) goto L23;
        int r4 = 0;
    L7:
        long r5 = r2[r4];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L21;
        int r7 = 8 - ((~(r4 - r3)) >>> 31);
        int r9 = 0;
    L10:
        if (r9 >= r7) goto L20;
        if ((255 & r5) >= 128) goto L19;
        LazyLayoutItemAnimation[] r10 = ((ItemInfo) r1[(r4 << 3) + r9]).getAnimations();
        int r11 = r10.length;
        int r12 = 0;
    L14:
        if (r12 >= r11) goto L19;
        LazyLayoutItemAnimation r13 = r10[r12];
        if (r13 == null) goto L18;
        r13.release();
    L18:
        r12 = r12 + 1;
    L19:
        r5 = r5 >> 8;
        r9 = r9 + 1;
        goto L10
    L20:
        if (r7 != 8) goto L23;
    L21:
        if (r4 == r3) goto L23;
        r4 = r4 + 1;
    L23:
        this.keyToItemInfoMap.clear();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void initializeAnimation$default(LazyLayoutItemAnimator r0, LazyLayoutMeasuredItem r1, int r2, LazyLayoutItemAnimator<T>.ItemInfo r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        LazyLayoutItemAnimator<T>.ItemInfo r6 = r0.keyToItemInfoMap.get(r1.getKey());
        Intrinsics.checkNotNull(r6);
        r3 = r6;
    L5:
        r0.initializeAnimation(r1, r2, r3);
    }

    private final void initializeAnimation(T r10, int r11, LazyLayoutItemAnimator<T>.ItemInfo r12) {
        int r9 = 0;
        long r0 = r10.mo1174getOffsetBjo55l4(0);
        if (r10.isVertical() == false) goto L5;
        long r2 = IntOffset.copy-iSbpLlY$default(r0, 0, r11, 1, null);
    L6:
        LazyLayoutItemAnimation[] r13 = r12.getAnimations();
        int r14 = r13.length;
        int r4 = 0;
    L7:
        if (r9 >= r14) goto L12;
        LazyLayoutItemAnimation r5 = r13[r9];
        int r6 = r4 + 1;
        if (r5 == null) goto L11;
        r5.m1247setRawOffsetgyyYBs(IntOffset.plus-qkQi6aY(r2, IntOffset.minus-qkQi6aY(r10.mo1174getOffsetBjo55l4(r4), r0)));
    L11:
        r9 = r9 + 1;
        r4 = r6;
        goto L7
    L12:
        return;
    L5:
        r2 = IntOffset.copy-iSbpLlY$default(r0, r11, 0, 2, null);
        goto L6
    }

    static /* synthetic */ void startPlacementAnimationsIfNeeded$default(LazyLayoutItemAnimator r0, LazyLayoutMeasuredItem r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.startPlacementAnimationsIfNeeded(r1, r2);
    }

    private final void startPlacementAnimationsIfNeeded(T r12, boolean r13) {
        LazyLayoutItemAnimator<T>.ItemInfo r11 = this.keyToItemInfoMap.get(r12.getKey());
        Intrinsics.checkNotNull(r11);
        LazyLayoutItemAnimation[] r14 = r11.getAnimations();
        int r0 = r14.length;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L13;
        LazyLayoutItemAnimation r3 = r14[r1];
        int r4 = r2 + 1;
        if (r3 == null) goto L12;
        long r5 = r12.mo1174getOffsetBjo55l4(r2);
        long r7 = r3.m1244getRawOffsetnOccac();
        if (IntOffset.equals-impl0(r7, LazyLayoutItemAnimation.Companion.m1248getNotInitializednOccac()) == false) goto L9;
    L11:
        r3.m1247setRawOffsetgyyYBs(r5);
        goto L12
    L9:
        if (IntOffset.equals-impl0(r7, r5) == true) goto L11;
        r3.m1240animatePlacementDeltaar5cAso(IntOffset.minus-qkQi6aY(r5, r7), r13);
    L12:
        r1 = r1 + 1;
        r2 = r4;
        goto L3
    }

    public final LazyLayoutItemAnimation getAnimation(Object r1, int r2) {
        LazyLayoutItemAnimator<T>.ItemInfo r0 = this.keyToItemInfoMap.get(r1);
        if (r0 == null) goto L8;
        LazyLayoutItemAnimation[] r3 = r0.getAnimations();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3[r2];
    L8:
        return null;
    }

    private final int updateAndReturnOffsetFor(int[] r5, T r6) {
        int r4 = r6.getLane();
        int r0 = r6.getSpan() + r4;
        int r1 = 0;
    L3:
        if (r4 >= r0) goto L5;
        int r2 = r5[r4] + r6.getMainAxisSizeWithSpacings();
        r5[r4] = r2;
        r1 = Math.max(r1, r2);
        r4 = r4 + 1;
        goto L3
    L5:
        return r1;
    }

    /* JADX INFO: renamed from: getMinSizeToFitDisappearingItems-YbymL2g, reason: not valid java name */
    public final long m1250getMinSizeToFitDisappearingItemsYbymL2g() {
        long r0 = IntSize.Companion.getZero-YbymL2g();
        List<LazyLayoutItemAnimation> r12 = this.disappearingItems;
        int r2 = r12.size();
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        LazyLayoutItemAnimation r4 = r12.get(r3);
        GraphicsLayer r5 = r4.getLayer();
        if (r5 == null) goto L7;
        int r7 = Math.max((int) (r0 >> 32), IntOffset.getX-impl(r4.m1244getRawOffsetnOccac()) + ((int) (r5.getSize-YbymL2g() >> 32)));
        int r1 = Math.max((int) (r0 & 4294967295L), IntOffset.getY-impl(r4.m1244getRawOffsetnOccac()) + ((int) (r5.getSize-YbymL2g() & 4294967295L)));
        long r6 = ((long) r1) & 4294967295L;
        r0 = IntSize.constructor-impl(r6 | (((long) r7) << 32));
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r0;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    private final boolean getHasAnimations(T r4) {
        int r3 = r4.getPlaceablesCount();
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L9;
        if (LazyLayoutItemAnimatorKt.access$getSpecs(r4.getParentData(r1)) != null) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private final int getMainAxisOffset(LazyLayoutMeasuredItem r3) {
        long r0 = r3.mo1174getOffsetBjo55l4(0);
        if (r3.isVertical() == false) goto L7;
        return IntOffset.getY-impl(r0);
    L7:
        return IntOffset.getX-impl(r0);
    }

    private final int getCrossAxisOffset(LazyLayoutMeasuredItem r3) {
        long r0 = r3.mo1174getOffsetBjo55l4(0);
        if (r3.isVertical() == true) goto L7;
        return IntOffset.getY-impl(r0);
    L7:
        return IntOffset.getX-impl(r0);
    }
}
