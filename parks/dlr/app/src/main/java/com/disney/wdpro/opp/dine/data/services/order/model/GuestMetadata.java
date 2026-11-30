package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.opp.dine.data.services.payment.model.FraudDescriptor;
import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", GuestMetadata.GUEST_INFO, "Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestInfo;", ServicesConstants.FRAUD_DESCRIPTOR, "Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudDescriptor;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestInfo;Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudDescriptor;)V", "getGuestInfo", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestInfo;", "getFraudDescriptor", "()Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudDescriptor;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestMetadata implements OppSerializable {

    @NotNull
    public static final String ADDRESS = "address";

    @NotNull
    public static final String CITY = "city";

    @NotNull
    public static final String COUNTRY = "country";

    @NotNull
    public static final String EMAIL = "email";

    @NotNull
    public static final String FIRST_NAME = "firstName";

    @NotNull
    public static final String GUEST_INFO = "guestInfo";

    @NotNull
    public static final String LAST_NAME = "lastName";

    @NotNull
    public static final String MIDDLE_INITIAL = "middleInitial";

    @NotNull
    public static final String PHONE = "phone";

    @NotNull
    public static final String POSTAL_CODE = "postalCode";

    @NotNull
    public static final String STATE = "state";

    @NotNull
    public static final String STREET_ADDRESS_ONE = "streetAddress1";

    @NotNull
    public static final String STREET_ADDRESS_THREE = "streetAddress3";

    @NotNull
    public static final String STREET_ADDRESS_TWO = "streetAddress2";

    @NotNull
    private final FraudDescriptor fraudDescriptor;

    @NotNull
    private final GuestInfo guestInfo;
    public static final int $stable = 8;

    public GuestMetadata(@NotNull GuestInfo guestInfo, @NotNull FraudDescriptor fraudDescriptor) {
        Intrinsics.checkNotNullParameter(guestInfo, GUEST_INFO);
        Intrinsics.checkNotNullParameter(fraudDescriptor, ServicesConstants.FRAUD_DESCRIPTOR);
        this.guestInfo = guestInfo;
        this.fraudDescriptor = fraudDescriptor;
    }

    @NotNull
    public final FraudDescriptor getFraudDescriptor() {
        return this.fraudDescriptor;
    }

    @NotNull
    public final GuestInfo getGuestInfo() {
        return this.guestInfo;
    }
}
