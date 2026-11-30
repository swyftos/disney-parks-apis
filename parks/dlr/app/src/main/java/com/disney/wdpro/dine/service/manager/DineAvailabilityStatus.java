package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.dine.model.DineAvailabilityPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/DineAvailabilityStatus;", "", "<init>", "()V", "Success", "TimeHasPassed", "Lcom/disney/wdpro/dine/service/manager/DineAvailabilityStatus$Success;", "Lcom/disney/wdpro/dine/service/manager/DineAvailabilityStatus$TimeHasPassed;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DineAvailabilityStatus {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/DineAvailabilityStatus$Success;", "Lcom/disney/wdpro/dine/service/manager/DineAvailabilityStatus;", "availabilityPresenter", "Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter;", "<init>", "(Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter;)V", "getAvailabilityPresenter", "()Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success extends DineAvailabilityStatus {

        @NotNull
        private final DineAvailabilityPresenter availabilityPresenter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull DineAvailabilityPresenter dineAvailabilityPresenter) {
            super(null);
            Intrinsics.checkNotNullParameter(dineAvailabilityPresenter, "availabilityPresenter");
            this.availabilityPresenter = dineAvailabilityPresenter;
        }

        @NotNull
        public final DineAvailabilityPresenter getAvailabilityPresenter() {
            return this.availabilityPresenter;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/DineAvailabilityStatus$TimeHasPassed;", "Lcom/disney/wdpro/dine/service/manager/DineAvailabilityStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TimeHasPassed extends DineAvailabilityStatus {

        @NotNull
        public static final TimeHasPassed INSTANCE = new TimeHasPassed();

        private TimeHasPassed() {
            super(null);
        }
    }

    public /* synthetic */ DineAvailabilityStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DineAvailabilityStatus() {
    }
}
