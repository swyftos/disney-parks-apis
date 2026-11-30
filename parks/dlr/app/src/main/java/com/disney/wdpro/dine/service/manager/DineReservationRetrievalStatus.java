package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.service.model.dining.DiningItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/DineReservationRetrievalStatus;", "", "<init>", "()V", "Success", "Failure", "Lcom/disney/wdpro/dine/service/manager/DineReservationRetrievalStatus$Failure;", "Lcom/disney/wdpro/dine/service/manager/DineReservationRetrievalStatus$Success;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DineReservationRetrievalStatus {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/DineReservationRetrievalStatus$Failure;", "Lcom/disney/wdpro/dine/service/manager/DineReservationRetrievalStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Failure extends DineReservationRetrievalStatus {

        @NotNull
        public static final Failure INSTANCE = new Failure();

        private Failure() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/DineReservationRetrievalStatus$Success;", "Lcom/disney/wdpro/dine/service/manager/DineReservationRetrievalStatus;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "<init>", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "getDiningItem", "()Lcom/disney/wdpro/service/model/dining/DiningItem;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success extends DineReservationRetrievalStatus {

        @NotNull
        private final DiningItem diningItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull DiningItem diningItem) {
            super(null);
            Intrinsics.checkNotNullParameter(diningItem, "diningItem");
            this.diningItem = diningItem;
        }

        @NotNull
        public final DiningItem getDiningItem() {
            return this.diningItem;
        }
    }

    public /* synthetic */ DineReservationRetrievalStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DineReservationRetrievalStatus() {
    }
}
