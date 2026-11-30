package com.disney.wdpro.dine.mvvm.assistance;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState;", "", "<init>", "()V", "Initialized", "PhoneClicked", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState$Initialized;", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState$PhoneClicked;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CallForAssistanceState {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState$Initialized;", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState;", "model", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceModel;)V", "getModel", "()Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends CallForAssistanceState {

        @NotNull
        private final CallForAssistanceModel model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(@NotNull CallForAssistanceModel callForAssistanceModel) {
            super(null);
            Intrinsics.checkNotNullParameter(callForAssistanceModel, "model");
            this.model = callForAssistanceModel;
        }

        @NotNull
        public final CallForAssistanceModel getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState$PhoneClicked;", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState;", "assistanceNumber", "", "<init>", "(Ljava/lang/String;)V", "getAssistanceNumber", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PhoneClicked extends CallForAssistanceState {

        @NotNull
        private final String assistanceNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhoneClicked(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "assistanceNumber");
            this.assistanceNumber = str;
        }

        @NotNull
        public final String getAssistanceNumber() {
            return this.assistanceNumber;
        }
    }

    public /* synthetic */ CallForAssistanceState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CallForAssistanceState() {
    }
}
