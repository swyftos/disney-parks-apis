package com.disney.wdpro.eservices_ui.key.ui.states;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.key.dto.theming.Theme;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000fJ\b\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u000fH\u0002J\u000e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dR\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/ui/states/StateViewHandler;", "", "view", "Lcom/disney/wdpro/eservices_ui/key/ui/states/ColorableView;", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/ui/states/ColorableView;)V", "currentState", "Lcom/disney/wdpro/eservices_ui/key/ui/states/GenericState;", "prevState", "activeState", "inactiveState", "openingState", "errorState", "pulseState", "setGradientColors", "", "setActive", "setActiveWithoutTransition", "setOpening", "setInactive", "setError", "setPulseErrorState", "setErrorState", "startTransition", "currentStateIsDifferentThanPrevious", "", "savePreviousState", "setStatesGradients", "statesGradients", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$States;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStateViewHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateViewHandler.kt\ncom/disney/wdpro/eservices_ui/key/ui/states/StateViewHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
public final class StateViewHandler {

    @Nullable
    private GenericState activeState;

    @Nullable
    private GenericState currentState;

    @Nullable
    private GenericState errorState;

    @Nullable
    private GenericState inactiveState;

    @Nullable
    private GenericState openingState;

    @Nullable
    private GenericState prevState;

    @Nullable
    private GenericState pulseState;

    @JvmField
    @Nullable
    public final ColorableView view;

    public StateViewHandler(@Nullable ColorableView colorableView) {
        this.view = colorableView;
    }

    private final boolean currentStateIsDifferentThanPrevious() {
        GenericState genericState = this.prevState;
        String stateName = genericState != null ? genericState.getStateName() : null;
        GenericState genericState2 = this.currentState;
        return !Intrinsics.areEqual(stateName, genericState2 != null ? genericState2.getStateName() : null);
    }

    private final void savePreviousState() {
        this.prevState = this.currentState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setErrorState() {
        savePreviousState();
        this.currentState = this.errorState;
        if (this.view == null || !currentStateIsDifferentThanPrevious()) {
            return;
        }
        ColorableView colorableView = this.view;
        GenericState genericState = this.prevState;
        Intrinsics.checkNotNull(genericState);
        int innerColor = genericState.getInnerColor();
        GenericState genericState2 = this.prevState;
        Intrinsics.checkNotNull(genericState2);
        int outerColor = genericState2.getOuterColor();
        GenericState genericState3 = this.currentState;
        Intrinsics.checkNotNull(genericState3);
        int innerColor2 = genericState3.getInnerColor();
        GenericState genericState4 = this.currentState;
        Intrinsics.checkNotNull(genericState4);
        colorableView.setGradientColors(innerColor, outerColor, innerColor2, genericState4.getOuterColor(), 650L);
    }

    private final void setGradientColors() {
        ColorableView colorableView;
        GenericState genericState = this.currentState;
        if (genericState == null || (colorableView = this.view) == null) {
            return;
        }
        colorableView.setGradientColors(genericState.getInnerColor(), genericState.getOuterColor());
    }

    private final void setPulseErrorState() {
        savePreviousState();
        this.currentState = this.pulseState;
        if (this.view == null || !currentStateIsDifferentThanPrevious()) {
            return;
        }
        ColorableView colorableView = this.view;
        GenericState genericState = this.prevState;
        Intrinsics.checkNotNull(genericState);
        int innerColor = genericState.getInnerColor();
        GenericState genericState2 = this.prevState;
        Intrinsics.checkNotNull(genericState2);
        int outerColor = genericState2.getOuterColor();
        GenericState genericState3 = this.currentState;
        Intrinsics.checkNotNull(genericState3);
        int innerColor2 = genericState3.getInnerColor();
        GenericState genericState4 = this.currentState;
        Intrinsics.checkNotNull(genericState4);
        colorableView.setGradientColors(innerColor, outerColor, innerColor2, genericState4.getOuterColor(), 350L, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.eservices_ui.key.ui.states.StateViewHandler$setPulseErrorState$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.setErrorState();
            }
        });
    }

    private final void startTransition() {
        if (this.view == null || !currentStateIsDifferentThanPrevious()) {
            return;
        }
        ColorableView colorableView = this.view;
        GenericState genericState = this.prevState;
        Intrinsics.checkNotNull(genericState);
        int innerColor = genericState.getInnerColor();
        GenericState genericState2 = this.prevState;
        Intrinsics.checkNotNull(genericState2);
        int outerColor = genericState2.getOuterColor();
        GenericState genericState3 = this.currentState;
        Intrinsics.checkNotNull(genericState3);
        int innerColor2 = genericState3.getInnerColor();
        GenericState genericState4 = this.currentState;
        Intrinsics.checkNotNull(genericState4);
        colorableView.setGradientColors(innerColor, outerColor, innerColor2, genericState4.getOuterColor(), 500L);
    }

    public final void setActive() {
        savePreviousState();
        this.currentState = this.activeState;
        startTransition();
    }

    public final void setActiveWithoutTransition() {
        savePreviousState();
        this.currentState = this.activeState;
        setGradientColors();
    }

    public final void setError() {
        setPulseErrorState();
    }

    public final void setInactive() {
        savePreviousState();
        this.currentState = this.inactiveState;
        startTransition();
    }

    public final void setOpening() {
        savePreviousState();
        this.currentState = this.openingState;
        startTransition();
    }

    public final void setStatesGradients(@NotNull Theme.States statesGradients) {
        Intrinsics.checkNotNullParameter(statesGradients, "statesGradients");
        Theme.Gradient active = statesGradients.getActive();
        this.activeState = active != null ? StateFactory.INSTANCE.createState(AccessManager.OLCI_STATUS_ACTIVE, active) : null;
        Theme.Gradient inactive = statesGradients.getInactive();
        this.inactiveState = inactive != null ? StateFactory.INSTANCE.createState("INACTIVE", inactive) : null;
        Theme.Gradient error = statesGradients.getError();
        this.errorState = error != null ? StateFactory.INSTANCE.createState("ERROR", error) : null;
        Theme.Gradient pulse = statesGradients.getPulse();
        this.pulseState = pulse != null ? StateFactory.INSTANCE.createState("PULSE", pulse) : null;
        Theme.Gradient opening = statesGradients.getOpening();
        this.openingState = opening != null ? StateFactory.INSTANCE.createState("OPENING", opening) : null;
        GenericState genericState = this.inactiveState;
        this.currentState = genericState;
        this.prevState = genericState;
        setGradientColors();
    }
}
