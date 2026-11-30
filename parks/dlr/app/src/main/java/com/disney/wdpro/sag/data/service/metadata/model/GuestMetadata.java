package com.disney.wdpro.sag.data.service.metadata.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.payment.model.FraudDescriptor;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.gson.JsonObject;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/sag/data/service/metadata/model/GuestMetadata;", "Ljava/io/Serializable;", GuestMetadata.GUEST_INFO, "Lcom/disney/wdpro/sag/data/service/metadata/model/GuestInfo;", GuestMetadata.FRAUD_DESCRIPTOR, "Lcom/disney/wdpro/sag/data/service/metadata/payment/model/FraudDescriptor;", "<init>", "(Lcom/disney/wdpro/sag/data/service/metadata/model/GuestInfo;Lcom/disney/wdpro/sag/data/service/metadata/payment/model/FraudDescriptor;)V", "toJsonObject", "Lcom/google/gson/JsonObject;", "profileEnvironment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class GuestMetadata implements Serializable {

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
    public static final String FRAUD_DESCRIPTOR = "fraudDescriptor";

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
        Intrinsics.checkNotNullParameter(fraudDescriptor, FRAUD_DESCRIPTOR);
        this.guestInfo = guestInfo;
        this.fraudDescriptor = fraudDescriptor;
    }

    @NotNull
    public final JsonObject toJsonObject(@NotNull ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(GUEST_INFO, this.guestInfo.buildJson());
        jsonObject.add(FRAUD_DESCRIPTOR, this.fraudDescriptor.buildJson(profileEnvironment));
        return jsonObject;
    }
}
