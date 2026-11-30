package com.disney.wdpro.opp.dine.data.services.payment.model;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/payment/model/FraudOrderInfo;", "", OrionDeepLinkConstants.ORDER_ID_KEY, "", "resortName", "timeZone", "accountCreationDate", "accountCreationTime", "orderDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "buildInfo", "", "Lcom/disney/wdpro/opp/dine/data/services/payment/model/DescriptorType;", "destinationCode", "emailVerified", "", "dateLastModified", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FraudOrderInfo {
    public static final int $stable = 0;

    @NotNull
    public static final String ACCOUNT_CREATION_DATE = "goregdisid_account_creation_date";

    @NotNull
    public static final String ACCOUNT_CREATION_TIME = "goregdisid_account_creation_time";

    @NotNull
    public static final String ACCOUNT_CREATION_TIME_ZONE = "goregdisid_account_creation_time_zone";

    @NotNull
    public static final String ACCOUNT_DATE_LAST_MODIFIED = "goregdisid_account_dateLastModified";

    @NotNull
    public static final String ACCOUNT_EMAIL_VERIFIED = "goregdisid_account_emailVerified";

    @NotNull
    public static final String BOOKING_SOURCE = "booking_source";

    @NotNull
    public static final String BOOKING_SOURCE_MOBILE = "Mobile";

    @NotNull
    public static final String CURRENCY_CODE = "currency_code";

    @NotNull
    public static final String CURRENCY_CODE_USD = "USD";

    @NotNull
    public static final String GROUP_NAME = "order_info";

    @NotNull
    public static final String ORDER_DATE_TIME = "order_date_time";

    @NotNull
    public static final String PARK_LOCATION = "park_location";

    @NotNull
    public static final String RESERVATION_NUMBER = "reservation_number";

    @NotNull
    public static final String RESORT_NAME = "resort_name";

    @NotNull
    public static final String TOTAL_PRICE = "total_price";

    @NotNull
    private final String accountCreationDate;

    @NotNull
    private final String accountCreationTime;

    @NotNull
    private final String orderDateTime;

    @NotNull
    private final String orderId;

    @NotNull
    private final String resortName;

    @NotNull
    private final String timeZone;

    public FraudOrderInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ORDER_ID_KEY);
        Intrinsics.checkNotNullParameter(str2, "resortName");
        Intrinsics.checkNotNullParameter(str3, "timeZone");
        Intrinsics.checkNotNullParameter(str4, "accountCreationDate");
        Intrinsics.checkNotNullParameter(str5, "accountCreationTime");
        Intrinsics.checkNotNullParameter(str6, "orderDateTime");
        this.orderId = str;
        this.resortName = str2;
        this.timeZone = str3;
        this.accountCreationDate = str4;
        this.accountCreationTime = str5;
        this.orderDateTime = str6;
    }

    @NotNull
    public final List<DescriptorType> buildInfo(@NotNull String destinationCode, boolean emailVerified, @NotNull String dateLastModified) {
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(dateLastModified, "dateLastModified");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DescriptorType(BOOKING_SOURCE, "Mobile"));
        arrayList.add(new DescriptorType(CURRENCY_CODE, CURRENCY_CODE_USD));
        arrayList.add(new DescriptorType(PARK_LOCATION, destinationCode));
        arrayList.add(new DescriptorType(RESORT_NAME, this.resortName));
        arrayList.add(new DescriptorType(TOTAL_PRICE, null));
        arrayList.add(new DescriptorType(RESERVATION_NUMBER, this.orderId));
        arrayList.add(new DescriptorType(ACCOUNT_CREATION_DATE, this.accountCreationDate));
        arrayList.add(new DescriptorType(ACCOUNT_CREATION_TIME, this.accountCreationTime));
        arrayList.add(new DescriptorType(ACCOUNT_CREATION_TIME_ZONE, this.timeZone));
        arrayList.add(new DescriptorType(ORDER_DATE_TIME, this.orderDateTime));
        arrayList.add(new DescriptorType(ACCOUNT_EMAIL_VERIFIED, String.valueOf(emailVerified)));
        arrayList.add(new DescriptorType(ACCOUNT_DATE_LAST_MODIFIED, dateLastModified));
        return arrayList;
    }
}
