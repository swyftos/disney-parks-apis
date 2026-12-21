package com.adobe.marketing.mobile.services.ui.common;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.adobe.marketing.mobile.services.ui.Presentable;
import kotlin.Metadata;

/* JADX INFO: compiled from: PresentationStateManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\u0010R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "", "()V", "_presentableState", "Landroidx/compose/runtime/MutableState;", "Lcom/adobe/marketing/mobile/services/ui/Presentable$State;", "presentableState", "Landroidx/compose/runtime/State;", "getPresentableState", "()Landroidx/compose/runtime/State;", "visibilityState", "Landroidx/compose/animation/core/MutableTransitionState;", "", "getVisibilityState", "()Landroidx/compose/animation/core/MutableTransitionState;", "onDetached", "", "onHidden", "onShown", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PresentationStateManager {
    private final MutableState<Presentable.State> _presentableState;
    private final State<Presentable.State> presentableState;
    private final MutableTransitionState<Boolean> visibilityState;

    public PresentationStateManager() {
        MutableState<Presentable.State> mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Presentable.State.DETACHED, (SnapshotMutationPolicy) null, 2, (Object) null);
        this._presentableState = mutableStateMutableStateOf$default;
        this.presentableState = mutableStateMutableStateOf$default;
        this.visibilityState = new MutableTransitionState<>(Boolean.FALSE);
    }

    public final State<Presentable.State> getPresentableState() {
        return this.presentableState;
    }

    public final MutableTransitionState<Boolean> getVisibilityState() {
        return this.visibilityState;
    }

    public final void onShown() {
        this._presentableState.setValue(Presentable.State.VISIBLE);
        this.visibilityState.setTargetState(Boolean.TRUE);
    }

    public final void onHidden() {
        this._presentableState.setValue(Presentable.State.HIDDEN);
        this.visibilityState.setTargetState(Boolean.FALSE);
    }

    public final void onDetached() {
        this._presentableState.setValue(Presentable.State.DETACHED);
        this.visibilityState.setTargetState(Boolean.FALSE);
    }
}
