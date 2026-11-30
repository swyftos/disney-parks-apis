package com.disney.wdpro.sag.data.service.metadata.payment.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/data/service/metadata/payment/model/FraudOrderInfo;", "", "orderId", "", "resortName", "timeZone", "accountCreationDate", "accountCreationTime", "profileEmail", "orderDate", "orderTime", "orderTimeZone", "emailVerified", "", "dateLastModified", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getDateLastModified", "()Ljava/lang/String;", "buildInfo", "", "Lcom/disney/wdpro/sag/data/service/metadata/payment/model/DescriptorType;", "destinationCode", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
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
    public static final String ORDER_DATE = "order_date";

    @NotNull
    public static final String ORDER_TIME = "order_time";

    @NotNull
    public static final String ORDER_TIME_ZONE = "order_time_zone";

    @NotNull
    public static final String PARK_LOCATION = "park_location";

    @NotNull
    public static final String PROFILE_EMAIL = "profile_email";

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
    private final String dateLastModified;
    private final boolean emailVerified;

    @NotNull
    private final String orderDate;

    @NotNull
    private final String orderId;

    @NotNull
    private final String orderTime;

    @NotNull
    private final String orderTimeZone;

    @NotNull
    private final String profileEmail;

    @NotNull
    private final String resortName;

    @NotNull
    private final String timeZone;

    public FraudOrderInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, boolean z, @NotNull String str10) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "resortName");
        Intrinsics.checkNotNullParameter(str3, "timeZone");
        Intrinsics.checkNotNullParameter(str4, "accountCreationDate");
        Intrinsics.checkNotNullParameter(str5, "accountCreationTime");
        Intrinsics.checkNotNullParameter(str6, "profileEmail");
        Intrinsics.checkNotNullParameter(str7, "orderDate");
        Intrinsics.checkNotNullParameter(str8, "orderTime");
        Intrinsics.checkNotNullParameter(str9, "orderTimeZone");
        Intrinsics.checkNotNullParameter(str10, "dateLastModified");
        this.orderId = str;
        this.resortName = str2;
        this.timeZone = str3;
        this.accountCreationDate = str4;
        this.accountCreationTime = str5;
        this.profileEmail = str6;
        this.orderDate = str7;
        this.orderTime = str8;
        this.orderTimeZone = str9;
        this.emailVerified = z;
        this.dateLastModified = str10;
    }

    @NotNull
    public final List<DescriptorType> buildInfo(@NotNull String destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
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
        arrayList.add(new DescriptorType(ACCOUNT_EMAIL_VERIFIED, String.valueOf(this.emailVerified)));
        arrayList.add(new DescriptorType(ACCOUNT_DATE_LAST_MODIFIED, this.dateLastModified));
        arrayList.add(new DescriptorType(ORDER_DATE, this.orderDate));
        arrayList.add(new DescriptorType(ORDER_TIME, this.orderTime));
        arrayList.add(new DescriptorType(ORDER_TIME_ZONE, this.orderTimeZone));
        arrayList.add(new DescriptorType(PROFILE_EMAIL, this.profileEmail));
        return arrayList;
    }

    @NotNull
    public final String getDateLastModified() {
        return this.dateLastModified;
    }
}
