package com.disney.wdpro.dinecheckin.precheckin.common.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "", "<init>", "()V", "Loading", "LocationServices", "Error", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState$Error;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState$Loading;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState$LocationServices;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PreCheckInFlowState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState$Error;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Error extends PreCheckInFlowState {
        public static final int $stable = 0;

        @NotNull
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState$Loading;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Loading extends PreCheckInFlowState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState$LocationServices;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LocationServices extends PreCheckInFlowState {
        public static final int $stable = 0;

        @NotNull
        public static final LocationServices INSTANCE = new LocationServices();

        private LocationServices() {
            super(null);
        }
    }

    public /* synthetic */ PreCheckInFlowState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PreCheckInFlowState() {
    }
}
