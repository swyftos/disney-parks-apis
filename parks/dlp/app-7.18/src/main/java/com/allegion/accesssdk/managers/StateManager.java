package com.allegion.accesssdk.managers;

import com.allegion.accesssdk.interfaces.MobileAccessStateRepresentation;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.logging.AlLog;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\u0018B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005J!\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017R\u0011\u0010\u0006\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00028\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR6\u0010\u000b\u001a*\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\fj\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r`\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/allegion/accesssdk/managers/StateManager;", "T", "Lcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;", "", "initialState", "(Lcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;)V", "currentState", "getCurrentState", "()Lcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;", "localCurrentState", "Lcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;", "transitionStates", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "addTransition", "", "to", "from", "(Lcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;Ljava/util/List;)V", "transitionToState", "Lcom/allegion/accesssdk/managers/StateManager$TransitionResult;", "desiredState", "(Lcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;)Lcom/allegion/accesssdk/managers/StateManager$TransitionResult;", "TransitionResult", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class StateManager<T extends MobileAccessStateRepresentation> {

    @NotNull
    private T localCurrentState;

    @NotNull
    private HashMap<T, List<T>> transitionStates;

    public StateManager(@NotNull T t) {
        Intrinsics.checkNotNullParameter(t, "initialState");
        this.transitionStates = new HashMap<>();
        this.localCurrentState = t;
    }

    @NotNull
    public final synchronized T getCurrentState() {
        return this.localCurrentState;
    }

    @NotNull
    public final synchronized TransitionResult transitionToState(@NotNull T desiredState) {
        TransitionResult transitionResult;
        List<T> list;
        try {
            Intrinsics.checkNotNullParameter(desiredState, "desiredState");
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            companion.logMethodEntry("transitionToState", MapsKt.mapOf(TuplesKt.to("desiredState", desiredState.toString())));
            T t = this.localCurrentState;
            if (!Intrinsics.areEqual(desiredState, t) && (list = this.transitionStates.get(desiredState)) != null && list.contains(t)) {
                AlLog.d("SDK transitioning from state:[(" + this.localCurrentState + ")] to state:[(" + desiredState + ")]", new Object[0]);
                this.localCurrentState = desiredState;
            }
            transitionResult = new TransitionResult(Intrinsics.areEqual(desiredState, this.localCurrentState), t);
            LoggingUtility.Companion.logMethodExit$default(companion, "transitionToState", transitionResult.toString(), null, 4, null);
        } catch (Throwable th) {
            throw th;
        }
        return transitionResult;
    }

    public final void addTransition(@NotNull T to, @NotNull List<? extends T> from) {
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(from, "from");
        this.transitionStates.put(to, from);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/allegion/accesssdk/managers/StateManager$TransitionResult;", "", "transitionResult", "", "preTransitionState", "Lcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;", "(ZLcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;)V", "getPreTransitionState", "()Lcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;", "getTransitionResult", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class TransitionResult {

        @Nullable
        private final MobileAccessStateRepresentation preTransitionState;
        private final boolean transitionResult;

        public static /* synthetic */ TransitionResult copy$default(TransitionResult transitionResult, boolean z, MobileAccessStateRepresentation mobileAccessStateRepresentation, int i, Object obj) {
            if ((i & 1) != 0) {
                z = transitionResult.transitionResult;
            }
            if ((i & 2) != 0) {
                mobileAccessStateRepresentation = transitionResult.preTransitionState;
            }
            return transitionResult.copy(z, mobileAccessStateRepresentation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getTransitionResult() {
            return this.transitionResult;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MobileAccessStateRepresentation getPreTransitionState() {
            return this.preTransitionState;
        }

        @NotNull
        public final TransitionResult copy(boolean transitionResult, @Nullable MobileAccessStateRepresentation preTransitionState) {
            return new TransitionResult(transitionResult, preTransitionState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransitionResult)) {
                return false;
            }
            TransitionResult transitionResult = (TransitionResult) other;
            return this.transitionResult == transitionResult.transitionResult && Intrinsics.areEqual(this.preTransitionState, transitionResult.preTransitionState);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.transitionResult) * 31;
            MobileAccessStateRepresentation mobileAccessStateRepresentation = this.preTransitionState;
            return iHashCode + (mobileAccessStateRepresentation == null ? 0 : mobileAccessStateRepresentation.hashCode());
        }

        @NotNull
        public String toString() {
            return "TransitionResult(transitionResult=" + this.transitionResult + ", preTransitionState=" + this.preTransitionState + ")";
        }

        public TransitionResult(boolean z, @Nullable MobileAccessStateRepresentation mobileAccessStateRepresentation) {
            this.transitionResult = z;
            this.preTransitionState = mobileAccessStateRepresentation;
        }

        public final boolean getTransitionResult() {
            return this.transitionResult;
        }

        @Nullable
        public final MobileAccessStateRepresentation getPreTransitionState() {
            return this.preTransitionState;
        }
    }
}
