package androidx.compose.animation;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedElement.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\"\u001a\u0004\u0018\u00010#J\b\u0010:\u001a\u00020\u000eH\u0002J\n\u0010;\u001a\u0004\u0018\u00010#H\u0002J\u0016\u0010=\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AJ\b\u0010F\u001a\u00020\fH\u0002J\u0006\u0010G\u001a\u00020\u000eJ\u0006\u0010H\u001a\u00020\u000eJ\u000e\u0010L\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020AJ\u000e\u0010N\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020AR\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR+\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u00188@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR/\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u000f\u001a\u0004\u0018\u00010\u00188B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR/\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u000f\u001a\u0004\u0018\u00010#8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u0017\u001a\u0004\u0018\u00010*@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R(\u0010.\u001a\u0004\u0018\u00010*2\b\u0010\u0017\u001a\u0004\u0018\u00010*@BX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010-\"\u0004\b0\u00101R+\u00103\u001a\u0002022\u0006\u0010\u000f\u001a\u0002028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010\u0016\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u000e\u00109\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020A0C¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0IX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000e0KX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Landroidx/compose/animation/SharedElement;", "", "key", "scope", "Landroidx/compose/animation/SharedTransitionScopeImpl;", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/SharedTransitionScopeImpl;)V", "getKey", "()Ljava/lang/Object;", "getScope", "()Landroidx/compose/animation/SharedTransitionScopeImpl;", "isAnimating", "", "updateMatch", "", "<set-?>", "foundMatch", "getFoundMatch", "()Z", "setFoundMatch", "(Z)V", "foundMatch$delegate", "Landroidx/compose/runtime/MutableState;", "value", "Landroidx/compose/animation/TargetData;", "targetData", "getTargetData$animation", "()Landroidx/compose/animation/TargetData;", "setTargetData$animation", "(Landroidx/compose/animation/TargetData;)V", "_targetData", "get_targetData", "set_targetData", "_targetData$delegate", "tryInitializingCurrentBounds", "Landroidx/compose/ui/geometry/Rect;", "currentBoundsWhenMatched", "getCurrentBoundsWhenMatched", "()Landroidx/compose/ui/geometry/Rect;", "setCurrentBoundsWhenMatched", "(Landroidx/compose/ui/geometry/Rect;)V", "currentBoundsWhenMatched$delegate", "Landroidx/compose/animation/BoundsProvider;", "lastTargetBoundsProvider", "getLastTargetBoundsProvider$animation", "()Landroidx/compose/animation/BoundsProvider;", "targetBoundsProvider", "getTargetBoundsProvider$animation", "setTargetBoundsProvider", "(Landroidx/compose/animation/BoundsProvider;)V", "", "targetBoundsProviderUpdateRequestId", "getTargetBoundsProviderUpdateRequestId", "()I", "setTargetBoundsProviderUpdateRequestId", "(I)V", "targetBoundsProviderUpdateRequestId$delegate", "lastHandledTargetProviderUpdateRequestId", "updateTargetBoundsProvider", "obtainBoundsFromLastTarget", "targetBoundsProviderChanged", "onLookaheadPlaced", "placementScope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "state", "Landroidx/compose/animation/SharedElementInternalState;", "states", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "getStates", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "hasVisibleContent", "invalidateTargetBoundsProvider", "onSharedTransitionFinished", "Lkotlin/Function1;", "observingVisibilityChange", "Lkotlin/Function0;", "addState", "sharedElementState", "removeState", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SharedElement {
    public static final int $stable = 8;
    private final MutableState _targetData$delegate;
    private final MutableState currentBoundsWhenMatched$delegate;
    private final MutableState foundMatch$delegate;
    private final Object key;
    private int lastHandledTargetProviderUpdateRequestId;
    private BoundsProvider lastTargetBoundsProvider;
    private final Function0<Unit> observingVisibilityChange;
    private final SharedTransitionScopeImpl scope;
    private final SnapshotStateList<SharedElementInternalState> states;
    private BoundsProvider targetBoundsProvider;
    private boolean targetBoundsProviderChanged;
    private final MutableState targetBoundsProviderUpdateRequestId$delegate;
    private final Function1<SharedElement, Unit> updateMatch;

    static {
    }

    public SharedElement(Object r3, SharedTransitionScopeImpl r4) {
        this.key = r3;
        this.scope = r4;
        this.foundMatch$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._targetData$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.currentBoundsWhenMatched$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.targetBoundsProviderUpdateRequestId$delegate = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        this.states = SnapshotStateKt.mutableStateListOf();
        this.updateMatch = new AnonymousClass1(this);
        this.observingVisibilityChange = new SharedElement$observingVisibilityChange$1(this);
    }

    public static final /* synthetic */ boolean access$hasVisibleContent(SharedElement r0) {
        return r0.hasVisibleContent();
    }

    public final Object getKey() {
        return this.key;
    }

    public final SharedTransitionScopeImpl getScope() {
        return this.scope;
    }

    public final boolean isAnimating() {
        List r0 = this.states;
        int r1 = r0.size();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        if (((SharedElementInternalState) r0.get(r3)).getBoundsAnimation().isRunning() == true) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        if (getFoundMatch() == false) goto L11;
        return true;
    L11:
        return false;
    }

    public final void updateMatch() {
        boolean r0 = hasVisibleContent();
        if (this.states.size() <= 1) goto L7;
        if (r0 == false) goto L7;
        setFoundMatch(true);
    L12:
        if (this.states.isEmpty() == true) goto L14;
        this.scope.observeReads$animation(this, this.updateMatch, this.observingVisibilityChange);
    L14:
        invalidateTargetBoundsProvider();
        return;
    L7:
        if (this.scope.isTransitionActive() == false) goto L10;
        if (r0 == true) goto L12;
        setFoundMatch(false);
        goto L12
    L10:
        setFoundMatch(false);
        goto L12
    }

    private final void setFoundMatch(boolean r1) {
        this.foundMatch$delegate.setValue(Boolean.valueOf(r1));
    }

    public final boolean getFoundMatch() {
        return ((Boolean) this.foundMatch$delegate.getValue()).booleanValue();
    }

    public final TargetData getTargetData$animation() {
        if (getFoundMatch() == true) goto L5;
        return null;
    L5:
        return get_targetData();
    }

    public final void setTargetData$animation(TargetData r2) {
        if (getFoundMatch() == false) goto L6;
        set_targetData(r2);
        return;
    }

    private final TargetData get_targetData() {
        return (TargetData) this._targetData$delegate.getValue();
    }

    private final void set_targetData(TargetData r1) {
        this._targetData$delegate.setValue(r1);
    }

    public final Rect tryInitializingCurrentBounds() {
        if (getFoundMatch() == true) goto L6;
        return null;
    L6:
        updateTargetBoundsProvider();
        if (getCurrentBoundsWhenMatched() != null) goto L10;
        setCurrentBoundsWhenMatched(obtainBoundsFromLastTarget());
    L10:
        return getCurrentBoundsWhenMatched();
    }

    public final Rect getCurrentBoundsWhenMatched() {
        return (Rect) this.currentBoundsWhenMatched$delegate.getValue();
    }

    public final void setCurrentBoundsWhenMatched(Rect r1) {
        this.currentBoundsWhenMatched$delegate.setValue(r1);
    }

    public final BoundsProvider getLastTargetBoundsProvider$animation() {
        return this.lastTargetBoundsProvider;
    }

    public final BoundsProvider getTargetBoundsProvider$animation() {
        return this.targetBoundsProvider;
    }

    private final void setTargetBoundsProvider(BoundsProvider r2) {
        if (Intrinsics.areEqual(this.targetBoundsProvider, r2) == true) goto L5;
        this.lastTargetBoundsProvider = this.targetBoundsProvider;
    L5:
        this.targetBoundsProvider = r2;
    }

    private final int getTargetBoundsProviderUpdateRequestId() {
        return ((Number) this.targetBoundsProviderUpdateRequestId$delegate.getValue()).intValue();
    }

    private final void setTargetBoundsProviderUpdateRequestId(int r1) {
        this.targetBoundsProviderUpdateRequestId$delegate.setValue(Integer.valueOf(r1));
    }

    private final void updateTargetBoundsProvider() {
        if (getTargetBoundsProviderUpdateRequestId() == this.lastHandledTargetProviderUpdateRequestId) goto L27;
        List r0 = this.states;
        int r1 = r0.size();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L11;
        Object r4 = r0.get(r2);
        if (((SharedElementInternalState) r4).getTarget() == true) goto L12;
        r2 = r2 + 1;
    L12:
        SharedElementInternalState r5 = (SharedElementInternalState) r4;
        if (r5 != null) goto L15;
        r5 = (SharedElementInternalState) CollectionsKt.firstOrNull(this.states);
    L15:
        if (r5 == null) goto L17;
        BoundsProvider r3 = r5.getBoundsProvider();
    L19:
        if (Intrinsics.areEqual(r3, this.targetBoundsProvider) == true) goto L21;
        this.lastTargetBoundsProvider = this.targetBoundsProvider;
        setTargetBoundsProvider(r3);
        this.targetBoundsProviderChanged = true;
    L21:
        if (r3 != null) goto L23;
        setTargetBoundsProvider(null);
    L23:
        this.lastHandledTargetProviderUpdateRequestId = getTargetBoundsProviderUpdateRequestId();
        return;
    L17:
        r3 = null;
        goto L19
    L11:
        r4 = null;
        goto L12
    }

    private final Rect obtainBoundsFromLastTarget() {
        if (this.lastTargetBoundsProvider == null) goto L14;
        List r0 = this.states;
        int r2 = r0.size();
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L14;
        if (Intrinsics.areEqual(((SharedElementInternalState) r0.get(r3)).getBoundsProvider(), this.lastTargetBoundsProvider) == true) goto L8;
        r3 = r3 + 1;
        goto L5
    L8:
        BoundsProvider r6 = this.lastTargetBoundsProvider;
        if (r6 != null) goto L11;
        return null;
    L11:
        return r6.getLastBoundsInSharedTransitionScope();
    L14:
        return null;
    }

    public final void onLookaheadPlaced(Placeable.PlacementScope r14, SharedElementInternalState r15) {
        updateTargetBoundsProvider();
        if (getFoundMatch() == true) goto L5;
        return;
    L5:
        if (r15.getBoundsAnimation().getTarget() == false) goto L30;
        LayoutCoordinates r2 = r14.getCoordinates();
        if (r2 == null) goto L31;
        long r9 = IntSizeKt.toSize-ozmzZPI(r2.getSize-YbymL2g());
        long r11 = LookaheadScope.localLookaheadPositionOf-au-aQtc$default(r15.getSharedElement().scope, r15.getSharedElement().scope.getLookaheadRoot$animation(), r2, 0, false, 6, null);
        SharedTransitionScopeImpl r16 = r15.getSharedElement().scope;
        long r17 = LayoutCoordinates.localPositionOf-S_NoaFU$default(r15.getSharedElement().scope.getLookaheadRoot$animation(), r2, 0, false, 2, null);
        TargetData r0 = getTargetData$animation();
        if (r0 != null) goto L11;
        long r4 = r9;
        long r8 = r17;
        r0 = new TargetData(r4, Offset.minus-MK-Hz9U(r11, r17), r8, null);
    L13:
        if (Offset.equals-impl0(r0.m222getTargetStructuralOffsetF1C5BW0(), r8) == true) goto L15;
    L18:
        r0.m225setSizeuvyYCjk(r4);
        r0.m226setTargetStructuralOffsetk4lQ0M(r8);
        if (this.targetBoundsProviderChanged == false) goto L22;
        r0.m224setInitialMfrOffsetk4lQ0M(Offset.minus-MK-Hz9U(Offset.minus-MK-Hz9U(r11, r8), Offset.minus-MK-Hz9U(r0.m219getCurrentMfrOffsetF1C5BW0(), r0.m220getInitialMfrOffsetF1C5BW0())));
    L22:
        if (getCurrentBoundsWhenMatched() != null) goto L27;
        Rect r18 = obtainBoundsFromLastTarget();
        if (r18 != null) goto L26;
        r18 = RectKt.Rect-tz77jQw(r11, r4);
    L26:
        setCurrentBoundsWhenMatched(r18);
    L27:
        r0.m223setCurrentMfrOffsetk4lQ0M(Offset.minus-MK-Hz9U(r11, r8));
        setTargetData$animation(r0);
        this.targetBoundsProviderChanged = false;
        return;
    L15:
        if (Size.equals-impl0(r0.m221getSizeNHjbRc(), r4) == false) goto L18;
        if (this.targetBoundsProviderChanged == false) goto L27;
    L11:
        r4 = r9;
        r8 = r17;
        goto L13
    L31:
        return;
    }

    public final SnapshotStateList<SharedElementInternalState> getStates() {
        return this.states;
    }

    private final boolean hasVisibleContent() {
        List r4 = this.states;
        int r0 = r4.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (((SharedElementInternalState) r4.get(r2)).getBoundsAnimation().getTarget() == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public final void invalidateTargetBoundsProvider() {
        Iterator r0 = this.states.iterator();
    L3:
        BoundsProvider r2 = null;
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((SharedElementInternalState) r1).getTarget() == false) goto L3;
    L9:
        SharedElementInternalState r3 = (SharedElementInternalState) r1;
        if (r3 == null) goto L12;
    L14:
        if (r3 == null) goto L17;
        r2 = r3.getBoundsProvider();
    L17:
        if (Intrinsics.areEqual(r2, this.targetBoundsProvider) == false) goto L19;
        return;
    L19:
        setTargetBoundsProviderUpdateRequestId(this.lastHandledTargetProviderUpdateRequestId + 1);
        return;
    L12:
        if (this.targetBoundsProvider != null) goto L14;
        return;
    L8:
        r1 = null;
        goto L9
    }

    public final void onSharedTransitionFinished() {
        boolean r1 = true;
        if (this.states.size() > 1) goto L5;
    L7:
        r1 = false;
    L8:
        setFoundMatch(r1);
        this.lastTargetBoundsProvider = null;
        set_targetData(null);
        return;
    L5:
        if (hasVisibleContent() == false) goto L7;
        goto L7
    }

    public final void addState(SharedElementInternalState r3) {
        this.states.add(r3);
        this.scope.observeReads$animation(this, this.updateMatch, this.observingVisibilityChange);
    }

    public final void removeState(SharedElementInternalState r3) {
        this.states.remove(r3);
        if (this.states.isEmpty() == false) goto L6;
        updateMatch();
        this.scope.clearObservation$animation(this);
        return;
    L6:
        this.scope.observeReads$animation(this, this.updateMatch, this.observingVisibilityChange);
    }
}
