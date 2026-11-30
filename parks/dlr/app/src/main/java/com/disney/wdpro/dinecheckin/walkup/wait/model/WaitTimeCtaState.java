package com.disney.wdpro.dinecheckin.walkup.wait.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState;", "", "<init>", "()V", "EnableButton", "DisableButton", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState$DisableButton;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState$EnableButton;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class WaitTimeCtaState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState$DisableButton;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisableButton extends WaitTimeCtaState {
        public static final int $stable = 0;

        @NotNull
        public static final DisableButton INSTANCE = new DisableButton();

        private DisableButton() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState$EnableButton;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnableButton extends WaitTimeCtaState {
        public static final int $stable = 0;

        @NotNull
        public static final EnableButton INSTANCE = new EnableButton();

        private EnableButton() {
            super(null);
        }
    }

    public /* synthetic */ WaitTimeCtaState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WaitTimeCtaState() {
    }
}
