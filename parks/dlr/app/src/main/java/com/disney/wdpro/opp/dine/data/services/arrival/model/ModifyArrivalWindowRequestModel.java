package com.disney.wdpro.opp.dine.data.services.arrival.model;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000e\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel;", "Ljava/io/Serializable;", "builder", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel$Builder;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel$Builder;)V", ServicesConstants.ORDER_ID, "", "getOrderVNId", "()Ljava/lang/String;", "currentBookingId", "getCurrentBookingId", "newOfferId", "getNewOfferId", "Builder", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyArrivalWindowRequestModel implements Serializable {
    public static final int $stable = 0;
    private static final long serialVersionUID = 1;

    @Nullable
    private final String currentBookingId;

    @Nullable
    private final String newOfferId;

    @Nullable
    private final String orderVNId;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel$Builder;", "", "<init>", "()V", ServicesConstants.VALUE, "", ServicesConstants.ORDER_ID, "getOrderVNId", "()Ljava/lang/String;", "currentBookingId", "getCurrentBookingId", "newOfferId", "getNewOfferId", "setOrderVNId", "setCurrentBookingId", "setNewOfferId", "build", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private String currentBookingId;

        @Nullable
        private String newOfferId;

        @Nullable
        private String orderVNId;

        @NotNull
        public final ModifyArrivalWindowRequestModel build() {
            return new ModifyArrivalWindowRequestModel(this);
        }

        @Nullable
        public final String getCurrentBookingId() {
            return this.currentBookingId;
        }

        @Nullable
        public final String getNewOfferId() {
            return this.newOfferId;
        }

        @Nullable
        public final String getOrderVNId() {
            return this.orderVNId;
        }

        @NotNull
        public final Builder setCurrentBookingId(@Nullable String currentBookingId) {
            this.currentBookingId = currentBookingId;
            return this;
        }

        @NotNull
        public final Builder setNewOfferId(@Nullable String newOfferId) {
            this.newOfferId = newOfferId;
            return this;
        }

        @NotNull
        public final Builder setOrderVNId(@Nullable String orderVNId) {
            this.orderVNId = orderVNId;
            return this;
        }
    }

    public ModifyArrivalWindowRequestModel(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.orderVNId = builder.getOrderVNId();
        this.currentBookingId = builder.getCurrentBookingId();
        this.newOfferId = builder.getNewOfferId();
    }

    @Nullable
    public final String getCurrentBookingId() {
        return this.currentBookingId;
    }

    @Nullable
    public final String getNewOfferId() {
        return this.newOfferId;
    }

    @Nullable
    public final String getOrderVNId() {
        return this.orderVNId;
    }
}
