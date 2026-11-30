package com.disney.wdpro.opp.dine.data.services.arrival;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Retention(RetentionPolicy.SOURCE)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/ArrivalWindowErrorCode;", "", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface ArrivalWindowErrorCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int ERROR_MAX_BOOKING = 10013;
    public static final int INVALID_BOOKING_ID = 10010;
    public static final int INVALID_DESTINATION = 10008;
    public static final int INVALID_INVENTORY_OFFER = 10006;
    public static final int INVALID_OFFER_ID = 10004;
    public static final int INVALID_OFFER_STATUS = 10001;
    public static final int INVALID_REQUEST_ID = 10007;
    public static final int MISSING_AVAILABLE_OFFERS = 20006;
    public static final int MISSING_AVAILABLE_OFFERS_CONFIG = 20007;
    public static final int MISSING_BOOKING_ID = 20005;
    public static final int MISSING_DESTINATION = 20002;
    public static final int MISSING_FACILITY_ID = 20003;
    public static final int MISSING_OFFER = 20004;
    public static final int MISSING_SWID = 20001;
    public static final int OFFER_ALREADY_ACCEPTED = 10003;
    public static final int OFFER_ALREADY_BOOKED = 10002;
    public static final int UNAVAILABLE_OFFER = 10009;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/ArrivalWindowErrorCode$Companion;", "", "<init>", "()V", "INVALID_OFFER_STATUS", "", "OFFER_ALREADY_BOOKED", "OFFER_ALREADY_ACCEPTED", "INVALID_OFFER_ID", "INVALID_INVENTORY_OFFER", "INVALID_REQUEST_ID", "INVALID_DESTINATION", "UNAVAILABLE_OFFER", "INVALID_BOOKING_ID", "ERROR_MAX_BOOKING", "MISSING_SWID", "MISSING_DESTINATION", "MISSING_FACILITY_ID", "MISSING_OFFER", "MISSING_BOOKING_ID", "MISSING_AVAILABLE_OFFERS", "MISSING_AVAILABLE_OFFERS_CONFIG", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int ERROR_MAX_BOOKING = 10013;
        public static final int INVALID_BOOKING_ID = 10010;
        public static final int INVALID_DESTINATION = 10008;
        public static final int INVALID_INVENTORY_OFFER = 10006;
        public static final int INVALID_OFFER_ID = 10004;
        public static final int INVALID_OFFER_STATUS = 10001;
        public static final int INVALID_REQUEST_ID = 10007;
        public static final int MISSING_AVAILABLE_OFFERS = 20006;
        public static final int MISSING_AVAILABLE_OFFERS_CONFIG = 20007;
        public static final int MISSING_BOOKING_ID = 20005;
        public static final int MISSING_DESTINATION = 20002;
        public static final int MISSING_FACILITY_ID = 20003;
        public static final int MISSING_OFFER = 20004;
        public static final int MISSING_SWID = 20001;
        public static final int OFFER_ALREADY_ACCEPTED = 10003;
        public static final int OFFER_ALREADY_BOOKED = 10002;
        public static final int UNAVAILABLE_OFFER = 10009;

        private Companion() {
        }
    }
}
