package com.disney.wdpro.dinecheckin.walkup;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityState;", "", "<init>", "()V", "IdleMaxReached", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityState$IdleMaxReached;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class WalkUpListActivityState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityState$IdleMaxReached;", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class IdleMaxReached extends WalkUpListActivityState {
        public static final int $stable = 0;

        @NotNull
        public static final IdleMaxReached INSTANCE = new IdleMaxReached();

        private IdleMaxReached() {
            super(null);
        }
    }

    public /* synthetic */ WalkUpListActivityState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WalkUpListActivityState() {
    }
}
