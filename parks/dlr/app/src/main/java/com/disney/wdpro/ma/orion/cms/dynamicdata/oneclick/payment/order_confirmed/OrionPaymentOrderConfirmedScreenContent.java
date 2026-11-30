package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.couchbase.extensions.MACouchbaseStringExtensions;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b6\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u008a\u00012\u00020\u0001:\u0002\u008a\u0001B÷\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0019\u0012\b\b\u0002\u0010 \u001a\u00020\u0019\u0012\b\b\u0002\u0010!\u001a\u00020\u0019\u0012\b\b\u0002\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b#\u0010$J\u000e\u0010)\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u0019J\u000e\u0010*\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u0019J\u000e\u0010+\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\u0019J\u000e\u0010,\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0019J\u000e\u0010.\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u0019J\u000e\u0010/\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u0019J\u001c\u00100\u001a\u0004\u0018\u00010\u00032\b\u0010K\u001a\u0004\u0018\u00010\u00192\b\u0010L\u001a\u0004\u0018\u00010\u0019J\u0016\u0010:\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010N\u001a\u00020\u00032\u0006\u0010O\u001a\u00020PJ\u0016\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020P2\u0006\u0010S\u001a\u00020\u0019J\u0016\u0010;\u001a\u00020\u00192\u0006\u0010T\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u0019J\u000e\u0010V\u001a\u00020\u00032\u0006\u0010W\u001a\u00020\u0019J\u000e\u0010X\u001a\u00020\u00032\u0006\u0010Y\u001a\u00020\u0019J\u0006\u0010Z\u001a\u00020\u0003J\u000e\u0010[\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020\u0019J\u000e\u0010]\u001a\u00020\u00032\u0006\u0010^\u001a\u00020\u0019J\u000e\u0010_\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0019J\u000e\u0010`\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0019J\u000e\u0010a\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0019J$\u0010b\u001a\u00020\u00032\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190d2\u0006\u0010e\u001a\u00020\u0003H\u0002J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0005HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0010HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0003HÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u0019HÆ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0003HÆ\u0003J\t\u0010|\u001a\u00020\u0003HÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0019HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0019HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0019HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0019HÆ\u0003J¬\u0002\u0010\u0083\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00192\b\b\u0002\u0010 \u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\"\u001a\u00020\u0019HÆ\u0001J\u0017\u0010\u0084\u0001\u001a\u00030\u0085\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001HÖ\u0003J\n\u0010\u0088\u0001\u001a\u00020PHÖ\u0001J\n\u0010\u0089\u0001\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010&R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010&R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010&R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010&R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010&R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010&R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010&R\u0011\u0010\u001f\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bB\u0010<R\u0011\u0010 \u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bC\u0010<R\u0011\u0010!\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bD\u0010<R\u0011\u0010\"\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bE\u0010<¨\u0006\u008b\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/extensions/MACouchbaseStringExtensions;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heroAsset", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "genieConfirmationMessage", "expeditedAccessConfirmationMessage", "confirmationNumber", "orderDate", "genieServiceTitle", "experienceDescription", "validOn", "redeemBetween", "pricePerGuest", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "partySectionTitle", "emailTitle", "phoneTitle", "subTotal", "tax", "totalOrderPrice", "paidWith", "cardInformation", "", "authorization", "rrn", "contactUsTitle", "contactUsDescription", "cta", "contactUsPhoneNumber", "currencyCode", "operationalDateToday", "operationalDateTomorrow", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeroAsset", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "getGenieConfirmationMessage", "getExpeditedAccessConfirmationMessage", "getConfirmationNumber", "getOrderDate", "getGenieServiceTitle", "getExperienceDescription", "getValidOn", "getRedeemBetween", "getPricePerGuest", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "getPartySectionTitle", "getEmailTitle", "getPhoneTitle", "getSubTotal", "getTax", "getTotalOrderPrice", "getPaidWith", "getCardInformation", "()Ljava/lang/String;", "getAuthorization", "getRrn", "getContactUsTitle", "getContactUsDescription", "getCta", "getContactUsPhoneNumber", "getCurrencyCode", "getOperationalDateToday", "getOperationalDateTomorrow", "mailId", "number", "date", "name", "valid", "startTime", "endTime", "price", "getPartyTitle", "partySize", "", "getPerGuestPriceText", "guestCount", "perGuestPrice", "cardType", "endDigits", "getAuthNumber", "auth", "getRRNNumber", "rrnNumber", "getContactDescription", "getEmailTextWithAccessibility", "email", "getPhoneTextWithAccessibility", "phoneNumber", "getSubTotalTextWithAccessibility", "getTaxTextWithAccessibility", "getTotalOrderTextWithAccessibility", "getReplacedTextWithAccessibility", "replaceTask", "Lkotlin/Function1;", "replaceData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPaymentOrderConfirmedScreenContent implements MACouchbaseStringExtensions {

    @NotNull
    private static final String AMOUNT_PAID_PLACEHOLDER = "{amountPaid}";

    @NotNull
    private static final String AUTH_NUMBER_PLACEHOLDER = "{authNumber}";

    @NotNull
    private static final String CARD_END_PLACEHOLDER = "{cardEnd}";

    @NotNull
    private static final String CARD_TYPE_PLACEHOLDER = "{cardType}";

    @NotNull
    private static final String CONFIRMATION_MESSAGE_PLACEHOLDER = "{email}";

    @NotNull
    private static final String CONFIRMATION_NUMBER_PLACEHOLDER = "{confirmationNumber}";

    @NotNull
    private static final String CONTACT_US_NUMBER_PLACEHOLDER = "{contactUsNumber}";

    @NotNull
    private static final String EMAIL_ACCESSIBILITY_PLACEHOLDER = "{email}";

    @NotNull
    private static final String END_TIME_PLACEHOLDER = "{endTime}";

    @NotNull
    private static final String EXPERIENCE_NAME_PLACEHOLDER = "{experienceName}";

    @NotNull
    private static final String ORDER_DATE_PLACEHOLDER = "{orderDate}";

    @NotNull
    private static final String PARTY_SIZE_PLACEHOLDER = "{partySize}";

    @NotNull
    private static final String PHONE_ACCESSIBILITY_PLACEHOLDER = "{phoneNumber}";

    @NotNull
    private static final String PRICE_ACCESSIBILITY_PLACEHOLDER = "{price}";

    @NotNull
    private static final String PRICE_PLACEHOLDER = "{price}";

    @NotNull
    private static final String RRN_NUMBER_PLACEHOLDER = "{rrnNumber}";

    @NotNull
    private static final String START_TIME_PLACEHOLDER = "{startTime}";

    @NotNull
    private static final String VALID_ON_PLACEHOLDER = "{validOn}";

    @NotNull
    private final TextWithAccessibility authorization;

    @NotNull
    private final String cardInformation;

    @NotNull
    private final TextWithAccessibility confirmationNumber;

    @NotNull
    private final TextWithAccessibility contactUsDescription;

    @NotNull
    private final String contactUsPhoneNumber;

    @NotNull
    private final TextWithAccessibility contactUsTitle;

    @NotNull
    private final TextWithAccessibility cta;

    @NotNull
    private final String currencyCode;

    @NotNull
    private final TextWithAccessibility emailTitle;

    @NotNull
    private final TextWithAccessibility expeditedAccessConfirmationMessage;

    @NotNull
    private final TextWithAccessibility experienceDescription;

    @NotNull
    private final TextWithAccessibility genieConfirmationMessage;

    @NotNull
    private final TextWithAccessibility genieServiceTitle;

    @NotNull
    private final OrionIntroScreenContent.OrionHeroAsset heroAsset;

    @NotNull
    private final OrionImportantDetailsLink importantDetails;

    @NotNull
    private final String operationalDateToday;

    @NotNull
    private final String operationalDateTomorrow;

    @NotNull
    private final TextWithAccessibility orderDate;

    @NotNull
    private final TextWithAccessibility paidWith;

    @NotNull
    private final TextWithAccessibility partySectionTitle;

    @NotNull
    private final TextWithAccessibility phoneTitle;

    @NotNull
    private final TextWithAccessibility pricePerGuest;

    @NotNull
    private final TextWithAccessibility redeemBetween;

    @NotNull
    private final TextWithAccessibility rrn;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final TextWithAccessibility subTotal;

    @NotNull
    private final TextWithAccessibility tax;

    @NotNull
    private final TextWithAccessibility totalOrderPrice;

    @NotNull
    private final TextWithAccessibility validOn;

    public OrionPaymentOrderConfirmedScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull TextWithAccessibility textWithAccessibility9, @NotNull TextWithAccessibility textWithAccessibility10, @NotNull OrionImportantDetailsLink orionImportantDetailsLink, @NotNull TextWithAccessibility textWithAccessibility11, @NotNull TextWithAccessibility textWithAccessibility12, @NotNull TextWithAccessibility textWithAccessibility13, @NotNull TextWithAccessibility textWithAccessibility14, @NotNull TextWithAccessibility textWithAccessibility15, @NotNull TextWithAccessibility textWithAccessibility16, @NotNull TextWithAccessibility textWithAccessibility17, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility18, @NotNull TextWithAccessibility textWithAccessibility19, @NotNull TextWithAccessibility textWithAccessibility20, @NotNull TextWithAccessibility textWithAccessibility21, @NotNull TextWithAccessibility textWithAccessibility22, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(orionHeroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "genieConfirmationMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "expeditedAccessConfirmationMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "confirmationNumber");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "orderDate");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "genieServiceTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "experienceDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "validOn");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "redeemBetween");
        Intrinsics.checkNotNullParameter(textWithAccessibility10, "pricePerGuest");
        Intrinsics.checkNotNullParameter(orionImportantDetailsLink, "importantDetails");
        Intrinsics.checkNotNullParameter(textWithAccessibility11, "partySectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility12, "emailTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility13, "phoneTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility14, "subTotal");
        Intrinsics.checkNotNullParameter(textWithAccessibility15, "tax");
        Intrinsics.checkNotNullParameter(textWithAccessibility16, "totalOrderPrice");
        Intrinsics.checkNotNullParameter(textWithAccessibility17, "paidWith");
        Intrinsics.checkNotNullParameter(str, "cardInformation");
        Intrinsics.checkNotNullParameter(textWithAccessibility18, "authorization");
        Intrinsics.checkNotNullParameter(textWithAccessibility19, "rrn");
        Intrinsics.checkNotNullParameter(textWithAccessibility20, "contactUsTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility21, "contactUsDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility22, "cta");
        Intrinsics.checkNotNullParameter(str2, "contactUsPhoneNumber");
        Intrinsics.checkNotNullParameter(str3, "currencyCode");
        Intrinsics.checkNotNullParameter(str4, "operationalDateToday");
        Intrinsics.checkNotNullParameter(str5, "operationalDateTomorrow");
        this.screenTitle = textWithAccessibility;
        this.heroAsset = orionHeroAsset;
        this.genieConfirmationMessage = textWithAccessibility2;
        this.expeditedAccessConfirmationMessage = textWithAccessibility3;
        this.confirmationNumber = textWithAccessibility4;
        this.orderDate = textWithAccessibility5;
        this.genieServiceTitle = textWithAccessibility6;
        this.experienceDescription = textWithAccessibility7;
        this.validOn = textWithAccessibility8;
        this.redeemBetween = textWithAccessibility9;
        this.pricePerGuest = textWithAccessibility10;
        this.importantDetails = orionImportantDetailsLink;
        this.partySectionTitle = textWithAccessibility11;
        this.emailTitle = textWithAccessibility12;
        this.phoneTitle = textWithAccessibility13;
        this.subTotal = textWithAccessibility14;
        this.tax = textWithAccessibility15;
        this.totalOrderPrice = textWithAccessibility16;
        this.paidWith = textWithAccessibility17;
        this.cardInformation = str;
        this.authorization = textWithAccessibility18;
        this.rrn = textWithAccessibility19;
        this.contactUsTitle = textWithAccessibility20;
        this.contactUsDescription = textWithAccessibility21;
        this.cta = textWithAccessibility22;
        this.contactUsPhoneNumber = str2;
        this.currencyCode = str3;
        this.operationalDateToday = str4;
        this.operationalDateTomorrow = str5;
    }

    public static /* synthetic */ OrionPaymentOrderConfirmedScreenContent copy$default(OrionPaymentOrderConfirmedScreenContent orionPaymentOrderConfirmedScreenContent, TextWithAccessibility textWithAccessibility, OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, OrionImportantDetailsLink orionImportantDetailsLink, TextWithAccessibility textWithAccessibility11, TextWithAccessibility textWithAccessibility12, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, TextWithAccessibility textWithAccessibility16, TextWithAccessibility textWithAccessibility17, String str, TextWithAccessibility textWithAccessibility18, TextWithAccessibility textWithAccessibility19, TextWithAccessibility textWithAccessibility20, TextWithAccessibility textWithAccessibility21, TextWithAccessibility textWithAccessibility22, String str2, String str3, String str4, String str5, int i, Object obj) {
        String str6;
        String str7;
        TextWithAccessibility textWithAccessibility23 = (i & 1) != 0 ? orionPaymentOrderConfirmedScreenContent.screenTitle : textWithAccessibility;
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset2 = (i & 2) != 0 ? orionPaymentOrderConfirmedScreenContent.heroAsset : orionHeroAsset;
        TextWithAccessibility textWithAccessibility24 = (i & 4) != 0 ? orionPaymentOrderConfirmedScreenContent.genieConfirmationMessage : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility25 = (i & 8) != 0 ? orionPaymentOrderConfirmedScreenContent.expeditedAccessConfirmationMessage : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility26 = (i & 16) != 0 ? orionPaymentOrderConfirmedScreenContent.confirmationNumber : textWithAccessibility4;
        TextWithAccessibility textWithAccessibility27 = (i & 32) != 0 ? orionPaymentOrderConfirmedScreenContent.orderDate : textWithAccessibility5;
        TextWithAccessibility textWithAccessibility28 = (i & 64) != 0 ? orionPaymentOrderConfirmedScreenContent.genieServiceTitle : textWithAccessibility6;
        TextWithAccessibility textWithAccessibility29 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionPaymentOrderConfirmedScreenContent.experienceDescription : textWithAccessibility7;
        TextWithAccessibility textWithAccessibility30 = (i & 256) != 0 ? orionPaymentOrderConfirmedScreenContent.validOn : textWithAccessibility8;
        TextWithAccessibility textWithAccessibility31 = (i & 512) != 0 ? orionPaymentOrderConfirmedScreenContent.redeemBetween : textWithAccessibility9;
        TextWithAccessibility textWithAccessibility32 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionPaymentOrderConfirmedScreenContent.pricePerGuest : textWithAccessibility10;
        OrionImportantDetailsLink orionImportantDetailsLink2 = (i & 2048) != 0 ? orionPaymentOrderConfirmedScreenContent.importantDetails : orionImportantDetailsLink;
        TextWithAccessibility textWithAccessibility33 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionPaymentOrderConfirmedScreenContent.partySectionTitle : textWithAccessibility11;
        TextWithAccessibility textWithAccessibility34 = (i & 8192) != 0 ? orionPaymentOrderConfirmedScreenContent.emailTitle : textWithAccessibility12;
        TextWithAccessibility textWithAccessibility35 = textWithAccessibility23;
        TextWithAccessibility textWithAccessibility36 = (i & 16384) != 0 ? orionPaymentOrderConfirmedScreenContent.phoneTitle : textWithAccessibility13;
        TextWithAccessibility textWithAccessibility37 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionPaymentOrderConfirmedScreenContent.subTotal : textWithAccessibility14;
        TextWithAccessibility textWithAccessibility38 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionPaymentOrderConfirmedScreenContent.tax : textWithAccessibility15;
        TextWithAccessibility textWithAccessibility39 = (i & 131072) != 0 ? orionPaymentOrderConfirmedScreenContent.totalOrderPrice : textWithAccessibility16;
        TextWithAccessibility textWithAccessibility40 = (i & 262144) != 0 ? orionPaymentOrderConfirmedScreenContent.paidWith : textWithAccessibility17;
        String str8 = (i & 524288) != 0 ? orionPaymentOrderConfirmedScreenContent.cardInformation : str;
        TextWithAccessibility textWithAccessibility41 = (i & 1048576) != 0 ? orionPaymentOrderConfirmedScreenContent.authorization : textWithAccessibility18;
        TextWithAccessibility textWithAccessibility42 = (i & 2097152) != 0 ? orionPaymentOrderConfirmedScreenContent.rrn : textWithAccessibility19;
        TextWithAccessibility textWithAccessibility43 = (i & 4194304) != 0 ? orionPaymentOrderConfirmedScreenContent.contactUsTitle : textWithAccessibility20;
        TextWithAccessibility textWithAccessibility44 = (i & 8388608) != 0 ? orionPaymentOrderConfirmedScreenContent.contactUsDescription : textWithAccessibility21;
        TextWithAccessibility textWithAccessibility45 = (i & 16777216) != 0 ? orionPaymentOrderConfirmedScreenContent.cta : textWithAccessibility22;
        String str9 = (i & 33554432) != 0 ? orionPaymentOrderConfirmedScreenContent.contactUsPhoneNumber : str2;
        String str10 = (i & 67108864) != 0 ? orionPaymentOrderConfirmedScreenContent.currencyCode : str3;
        String str11 = (i & 134217728) != 0 ? orionPaymentOrderConfirmedScreenContent.operationalDateToday : str4;
        if ((i & 268435456) != 0) {
            str7 = str11;
            str6 = orionPaymentOrderConfirmedScreenContent.operationalDateTomorrow;
        } else {
            str6 = str5;
            str7 = str11;
        }
        return orionPaymentOrderConfirmedScreenContent.copy(textWithAccessibility35, orionHeroAsset2, textWithAccessibility24, textWithAccessibility25, textWithAccessibility26, textWithAccessibility27, textWithAccessibility28, textWithAccessibility29, textWithAccessibility30, textWithAccessibility31, textWithAccessibility32, orionImportantDetailsLink2, textWithAccessibility33, textWithAccessibility34, textWithAccessibility36, textWithAccessibility37, textWithAccessibility38, textWithAccessibility39, textWithAccessibility40, str8, textWithAccessibility41, textWithAccessibility42, textWithAccessibility43, textWithAccessibility44, textWithAccessibility45, str9, str10, str7, str6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getConfirmationNumber$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, CONFIRMATION_NUMBER_PLACEHOLDER, str, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getContactDescription$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "input");
        Intrinsics.checkNotNullParameter(str2, "newValue");
        return StringsKt.replace$default(str, CONTACT_US_NUMBER_PLACEHOLDER, str2, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getExpeditedAccessConfirmationMessage$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, "{email}", str, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getExperienceDescription$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, EXPERIENCE_NAME_PLACEHOLDER, str, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getGenieConfirmationMessage$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, "{email}", str, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getOrderDate$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, ORDER_DATE_PLACEHOLDER, str, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getPartyTitle$lambda$0(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "input");
        return StringsKt.replace$default(str, PARTY_SIZE_PLACEHOLDER, String.valueOf(i), false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getPerGuestPriceText$lambda$0(OrionPaymentOrderConfirmedScreenContent orionPaymentOrderConfirmedScreenContent, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(MACouchbaseStringExtensions.replacePlurals$default(orionPaymentOrderConfirmedScreenContent, StringsKt.replace$default(str2, PARTY_SIZE_PLACEHOLDER, String.valueOf(i), false, 4, (Object) null), i, (String) null, 2, (Object) null), "{price}", str, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getRedeemBetween$lambda$0(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str3, "input");
        return StringsKt.replace$default(StringsKt.replace$default(str3, START_TIME_PLACEHOLDER, str, false, 4, (Object) null), END_TIME_PLACEHOLDER, str2, false, 4, (Object) null);
    }

    private final TextWithAccessibility getReplacedTextWithAccessibility(Function1<? super String, String> replaceTask, TextWithAccessibility replaceData) {
        return new TextWithAccessibility((String) replaceTask.invoke(replaceData.getText()), (String) replaceTask.invoke(replaceData.getAccessibilityText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getValidOn$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, VALID_ON_PLACEHOLDER, str, false, 4, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getRedeemBetween() {
        return this.redeemBetween;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TextWithAccessibility getPricePerGuest() {
        return this.pricePerGuest;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OrionImportantDetailsLink getImportantDetails() {
        return this.importantDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TextWithAccessibility getEmailTitle() {
        return this.emailTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final TextWithAccessibility getPhoneTitle() {
        return this.phoneTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final TextWithAccessibility getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final TextWithAccessibility getTax() {
        return this.tax;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final TextWithAccessibility getTotalOrderPrice() {
        return this.totalOrderPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final TextWithAccessibility getPaidWith() {
        return this.paidWith;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionIntroScreenContent.OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getCardInformation() {
        return this.cardInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final TextWithAccessibility getAuthorization() {
        return this.authorization;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final TextWithAccessibility getRrn() {
        return this.rrn;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final TextWithAccessibility getContactUsTitle() {
        return this.contactUsTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final TextWithAccessibility getContactUsDescription() {
        return this.contactUsDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final TextWithAccessibility getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getContactUsPhoneNumber() {
        return this.contactUsPhoneNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getOperationalDateTomorrow() {
        return this.operationalDateTomorrow;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getGenieConfirmationMessage() {
        return this.genieConfirmationMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getExpeditedAccessConfirmationMessage() {
        return this.expeditedAccessConfirmationMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getOrderDate() {
        return this.orderDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getGenieServiceTitle() {
        return this.genieServiceTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getExperienceDescription() {
        return this.experienceDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getValidOn() {
        return this.validOn;
    }

    @NotNull
    public final OrionPaymentOrderConfirmedScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionIntroScreenContent.OrionHeroAsset heroAsset, @NotNull TextWithAccessibility genieConfirmationMessage, @NotNull TextWithAccessibility expeditedAccessConfirmationMessage, @NotNull TextWithAccessibility confirmationNumber, @NotNull TextWithAccessibility orderDate, @NotNull TextWithAccessibility genieServiceTitle, @NotNull TextWithAccessibility experienceDescription, @NotNull TextWithAccessibility validOn, @NotNull TextWithAccessibility redeemBetween, @NotNull TextWithAccessibility pricePerGuest, @NotNull OrionImportantDetailsLink importantDetails, @NotNull TextWithAccessibility partySectionTitle, @NotNull TextWithAccessibility emailTitle, @NotNull TextWithAccessibility phoneTitle, @NotNull TextWithAccessibility subTotal, @NotNull TextWithAccessibility tax, @NotNull TextWithAccessibility totalOrderPrice, @NotNull TextWithAccessibility paidWith, @NotNull String cardInformation, @NotNull TextWithAccessibility authorization, @NotNull TextWithAccessibility rrn, @NotNull TextWithAccessibility contactUsTitle, @NotNull TextWithAccessibility contactUsDescription, @NotNull TextWithAccessibility cta, @NotNull String contactUsPhoneNumber, @NotNull String currencyCode, @NotNull String operationalDateToday, @NotNull String operationalDateTomorrow) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(genieConfirmationMessage, "genieConfirmationMessage");
        Intrinsics.checkNotNullParameter(expeditedAccessConfirmationMessage, "expeditedAccessConfirmationMessage");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(orderDate, "orderDate");
        Intrinsics.checkNotNullParameter(genieServiceTitle, "genieServiceTitle");
        Intrinsics.checkNotNullParameter(experienceDescription, "experienceDescription");
        Intrinsics.checkNotNullParameter(validOn, "validOn");
        Intrinsics.checkNotNullParameter(redeemBetween, "redeemBetween");
        Intrinsics.checkNotNullParameter(pricePerGuest, "pricePerGuest");
        Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
        Intrinsics.checkNotNullParameter(partySectionTitle, "partySectionTitle");
        Intrinsics.checkNotNullParameter(emailTitle, "emailTitle");
        Intrinsics.checkNotNullParameter(phoneTitle, "phoneTitle");
        Intrinsics.checkNotNullParameter(subTotal, "subTotal");
        Intrinsics.checkNotNullParameter(tax, "tax");
        Intrinsics.checkNotNullParameter(totalOrderPrice, "totalOrderPrice");
        Intrinsics.checkNotNullParameter(paidWith, "paidWith");
        Intrinsics.checkNotNullParameter(cardInformation, "cardInformation");
        Intrinsics.checkNotNullParameter(authorization, "authorization");
        Intrinsics.checkNotNullParameter(rrn, "rrn");
        Intrinsics.checkNotNullParameter(contactUsTitle, "contactUsTitle");
        Intrinsics.checkNotNullParameter(contactUsDescription, "contactUsDescription");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(contactUsPhoneNumber, "contactUsPhoneNumber");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
        Intrinsics.checkNotNullParameter(operationalDateTomorrow, "operationalDateTomorrow");
        return new OrionPaymentOrderConfirmedScreenContent(screenTitle, heroAsset, genieConfirmationMessage, expeditedAccessConfirmationMessage, confirmationNumber, orderDate, genieServiceTitle, experienceDescription, validOn, redeemBetween, pricePerGuest, importantDetails, partySectionTitle, emailTitle, phoneTitle, subTotal, tax, totalOrderPrice, paidWith, cardInformation, authorization, rrn, contactUsTitle, contactUsDescription, cta, contactUsPhoneNumber, currencyCode, operationalDateToday, operationalDateTomorrow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPaymentOrderConfirmedScreenContent)) {
            return false;
        }
        OrionPaymentOrderConfirmedScreenContent orionPaymentOrderConfirmedScreenContent = (OrionPaymentOrderConfirmedScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionPaymentOrderConfirmedScreenContent.screenTitle) && Intrinsics.areEqual(this.heroAsset, orionPaymentOrderConfirmedScreenContent.heroAsset) && Intrinsics.areEqual(this.genieConfirmationMessage, orionPaymentOrderConfirmedScreenContent.genieConfirmationMessage) && Intrinsics.areEqual(this.expeditedAccessConfirmationMessage, orionPaymentOrderConfirmedScreenContent.expeditedAccessConfirmationMessage) && Intrinsics.areEqual(this.confirmationNumber, orionPaymentOrderConfirmedScreenContent.confirmationNumber) && Intrinsics.areEqual(this.orderDate, orionPaymentOrderConfirmedScreenContent.orderDate) && Intrinsics.areEqual(this.genieServiceTitle, orionPaymentOrderConfirmedScreenContent.genieServiceTitle) && Intrinsics.areEqual(this.experienceDescription, orionPaymentOrderConfirmedScreenContent.experienceDescription) && Intrinsics.areEqual(this.validOn, orionPaymentOrderConfirmedScreenContent.validOn) && Intrinsics.areEqual(this.redeemBetween, orionPaymentOrderConfirmedScreenContent.redeemBetween) && Intrinsics.areEqual(this.pricePerGuest, orionPaymentOrderConfirmedScreenContent.pricePerGuest) && Intrinsics.areEqual(this.importantDetails, orionPaymentOrderConfirmedScreenContent.importantDetails) && Intrinsics.areEqual(this.partySectionTitle, orionPaymentOrderConfirmedScreenContent.partySectionTitle) && Intrinsics.areEqual(this.emailTitle, orionPaymentOrderConfirmedScreenContent.emailTitle) && Intrinsics.areEqual(this.phoneTitle, orionPaymentOrderConfirmedScreenContent.phoneTitle) && Intrinsics.areEqual(this.subTotal, orionPaymentOrderConfirmedScreenContent.subTotal) && Intrinsics.areEqual(this.tax, orionPaymentOrderConfirmedScreenContent.tax) && Intrinsics.areEqual(this.totalOrderPrice, orionPaymentOrderConfirmedScreenContent.totalOrderPrice) && Intrinsics.areEqual(this.paidWith, orionPaymentOrderConfirmedScreenContent.paidWith) && Intrinsics.areEqual(this.cardInformation, orionPaymentOrderConfirmedScreenContent.cardInformation) && Intrinsics.areEqual(this.authorization, orionPaymentOrderConfirmedScreenContent.authorization) && Intrinsics.areEqual(this.rrn, orionPaymentOrderConfirmedScreenContent.rrn) && Intrinsics.areEqual(this.contactUsTitle, orionPaymentOrderConfirmedScreenContent.contactUsTitle) && Intrinsics.areEqual(this.contactUsDescription, orionPaymentOrderConfirmedScreenContent.contactUsDescription) && Intrinsics.areEqual(this.cta, orionPaymentOrderConfirmedScreenContent.cta) && Intrinsics.areEqual(this.contactUsPhoneNumber, orionPaymentOrderConfirmedScreenContent.contactUsPhoneNumber) && Intrinsics.areEqual(this.currencyCode, orionPaymentOrderConfirmedScreenContent.currencyCode) && Intrinsics.areEqual(this.operationalDateToday, orionPaymentOrderConfirmedScreenContent.operationalDateToday) && Intrinsics.areEqual(this.operationalDateTomorrow, orionPaymentOrderConfirmedScreenContent.operationalDateTomorrow);
    }

    @NotNull
    public final TextWithAccessibility getAuthNumber(@NotNull String auth) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        return new TextWithAccessibility(StringsKt.replace$default(this.authorization.getText(), AUTH_NUMBER_PLACEHOLDER, auth, false, 4, (Object) null), StringsKt.replace$default(this.authorization.getAccessibilityText(), AUTH_NUMBER_PLACEHOLDER, CollectionsKt.joinToString$default(StringsKt.chunked(auth, 1), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), false, 4, (Object) null));
    }

    @NotNull
    public final TextWithAccessibility getAuthorization() {
        return this.authorization;
    }

    @NotNull
    public final String getCardInformation() {
        return this.cardInformation;
    }

    @NotNull
    public final TextWithAccessibility getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final TextWithAccessibility getContactDescription() {
        Function2 function2 = new Function2() { // from class: hz.i
            public final Object invoke(Object obj, Object obj2) {
                return OrionPaymentOrderConfirmedScreenContent.getContactDescription$lambda$0((String) obj, (String) obj2);
            }
        };
        return new TextWithAccessibility((String) function2.invoke(this.contactUsDescription.getText(), this.contactUsPhoneNumber), (String) function2.invoke(this.contactUsDescription.getAccessibilityText(), this.contactUsPhoneNumber + " Link"));
    }

    @NotNull
    public final TextWithAccessibility getContactUsDescription() {
        return this.contactUsDescription;
    }

    @NotNull
    public final String getContactUsPhoneNumber() {
        return this.contactUsPhoneNumber;
    }

    @NotNull
    public final TextWithAccessibility getContactUsTitle() {
        return this.contactUsTitle;
    }

    @NotNull
    public final TextWithAccessibility getCta() {
        return this.cta;
    }

    @NotNull
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    public final TextWithAccessibility getEmailTextWithAccessibility(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        TextWithAccessibility textWithAccessibility = this.emailTitle;
        return TextWithAccessibility.copy$default(textWithAccessibility, (String) null, StringsKt.replace$default(textWithAccessibility.getAccessibilityText(), "{email}", email, false, 4, (Object) null), 1, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getEmailTitle() {
        return this.emailTitle;
    }

    @NotNull
    public final TextWithAccessibility getExpeditedAccessConfirmationMessage() {
        return this.expeditedAccessConfirmationMessage;
    }

    @NotNull
    public final TextWithAccessibility getExperienceDescription() {
        return this.experienceDescription;
    }

    @NotNull
    public final TextWithAccessibility getGenieConfirmationMessage() {
        return this.genieConfirmationMessage;
    }

    @NotNull
    public final TextWithAccessibility getGenieServiceTitle() {
        return this.genieServiceTitle;
    }

    @NotNull
    public final OrionIntroScreenContent.OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    public final OrionImportantDetailsLink getImportantDetails() {
        return this.importantDetails;
    }

    @NotNull
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    public final String getOperationalDateTomorrow() {
        return this.operationalDateTomorrow;
    }

    @NotNull
    public final TextWithAccessibility getOrderDate() {
        return this.orderDate;
    }

    @NotNull
    public final TextWithAccessibility getPaidWith() {
        return this.paidWith;
    }

    @NotNull
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    public final TextWithAccessibility getPartyTitle(final int partySize) {
        return getReplacedTextWithAccessibility(new Function1() { // from class: hz.e
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedScreenContent.getPartyTitle$lambda$0(partySize, (String) obj);
            }
        }, this.partySectionTitle);
    }

    @NotNull
    public final TextWithAccessibility getPerGuestPriceText(final int guestCount, @NotNull final String perGuestPrice) {
        Intrinsics.checkNotNullParameter(perGuestPrice, "perGuestPrice");
        return getReplacedTextWithAccessibility(new Function1() { // from class: hz.h
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedScreenContent.getPerGuestPriceText$lambda$0(this.a, guestCount, perGuestPrice, (String) obj);
            }
        }, this.pricePerGuest);
    }

    @NotNull
    public final TextWithAccessibility getPhoneTextWithAccessibility(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        TextWithAccessibility textWithAccessibility = this.phoneTitle;
        return TextWithAccessibility.copy$default(textWithAccessibility, (String) null, StringsKt.replace$default(textWithAccessibility.getAccessibilityText(), PHONE_ACCESSIBILITY_PLACEHOLDER, phoneNumber, false, 4, (Object) null), 1, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getPhoneTitle() {
        return this.phoneTitle;
    }

    @NotNull
    public final TextWithAccessibility getPricePerGuest() {
        return this.pricePerGuest;
    }

    @NotNull
    public final TextWithAccessibility getRRNNumber(@NotNull String rrnNumber) {
        Intrinsics.checkNotNullParameter(rrnNumber, "rrnNumber");
        return new TextWithAccessibility(StringsKt.replace$default(this.rrn.getText(), RRN_NUMBER_PLACEHOLDER, rrnNumber, false, 4, (Object) null), StringsKt.replace$default(this.rrn.getAccessibilityText(), RRN_NUMBER_PLACEHOLDER, CollectionsKt.joinToString$default(StringsKt.chunked(rrnNumber, 1), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), false, 4, (Object) null));
    }

    @NotNull
    public final TextWithAccessibility getRedeemBetween() {
        return this.redeemBetween;
    }

    @NotNull
    public final TextWithAccessibility getRrn() {
        return this.rrn;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final TextWithAccessibility getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    public final TextWithAccessibility getSubTotalTextWithAccessibility(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        TextWithAccessibility textWithAccessibility = this.subTotal;
        return TextWithAccessibility.copy$default(textWithAccessibility, (String) null, StringsKt.replace$default(textWithAccessibility.getAccessibilityText(), "{price}", price, false, 4, (Object) null), 1, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getTax() {
        return this.tax;
    }

    @NotNull
    public final TextWithAccessibility getTaxTextWithAccessibility(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        TextWithAccessibility textWithAccessibility = this.tax;
        return TextWithAccessibility.copy$default(textWithAccessibility, (String) null, StringsKt.replace$default(textWithAccessibility.getAccessibilityText(), "{price}", price, false, 4, (Object) null), 1, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getTotalOrderPrice() {
        return this.totalOrderPrice;
    }

    @NotNull
    public final TextWithAccessibility getTotalOrderTextWithAccessibility(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        TextWithAccessibility textWithAccessibility = this.totalOrderPrice;
        return TextWithAccessibility.copy$default(textWithAccessibility, (String) null, StringsKt.replace$default(textWithAccessibility.getAccessibilityText(), "{price}", price, false, 4, (Object) null), 1, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getValidOn() {
        return this.validOn;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.heroAsset.hashCode()) * 31) + this.genieConfirmationMessage.hashCode()) * 31) + this.expeditedAccessConfirmationMessage.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + this.orderDate.hashCode()) * 31) + this.genieServiceTitle.hashCode()) * 31) + this.experienceDescription.hashCode()) * 31) + this.validOn.hashCode()) * 31) + this.redeemBetween.hashCode()) * 31) + this.pricePerGuest.hashCode()) * 31) + this.importantDetails.hashCode()) * 31) + this.partySectionTitle.hashCode()) * 31) + this.emailTitle.hashCode()) * 31) + this.phoneTitle.hashCode()) * 31) + this.subTotal.hashCode()) * 31) + this.tax.hashCode()) * 31) + this.totalOrderPrice.hashCode()) * 31) + this.paidWith.hashCode()) * 31) + this.cardInformation.hashCode()) * 31) + this.authorization.hashCode()) * 31) + this.rrn.hashCode()) * 31) + this.contactUsTitle.hashCode()) * 31) + this.contactUsDescription.hashCode()) * 31) + this.cta.hashCode()) * 31) + this.contactUsPhoneNumber.hashCode()) * 31) + this.currencyCode.hashCode()) * 31) + this.operationalDateToday.hashCode()) * 31) + this.operationalDateTomorrow.hashCode();
    }

    @NotNull
    public /* bridge */ String replacePlurals(@NotNull String str, int i, @NotNull String str2) {
        return super.replacePlurals(str, i, str2);
    }

    @NotNull
    public String toString() {
        return "OrionPaymentOrderConfirmedScreenContent(screenTitle=" + this.screenTitle + ", heroAsset=" + this.heroAsset + ", genieConfirmationMessage=" + this.genieConfirmationMessage + ", expeditedAccessConfirmationMessage=" + this.expeditedAccessConfirmationMessage + ", confirmationNumber=" + this.confirmationNumber + ", orderDate=" + this.orderDate + ", genieServiceTitle=" + this.genieServiceTitle + ", experienceDescription=" + this.experienceDescription + ", validOn=" + this.validOn + ", redeemBetween=" + this.redeemBetween + ", pricePerGuest=" + this.pricePerGuest + ", importantDetails=" + this.importantDetails + ", partySectionTitle=" + this.partySectionTitle + ", emailTitle=" + this.emailTitle + ", phoneTitle=" + this.phoneTitle + ", subTotal=" + this.subTotal + ", tax=" + this.tax + ", totalOrderPrice=" + this.totalOrderPrice + ", paidWith=" + this.paidWith + ", cardInformation=" + this.cardInformation + ", authorization=" + this.authorization + ", rrn=" + this.rrn + ", contactUsTitle=" + this.contactUsTitle + ", contactUsDescription=" + this.contactUsDescription + ", cta=" + this.cta + ", contactUsPhoneNumber=" + this.contactUsPhoneNumber + ", currencyCode=" + this.currencyCode + ", operationalDateToday=" + this.operationalDateToday + ", operationalDateTomorrow=" + this.operationalDateTomorrow + ")";
    }

    @NotNull
    public final String getCardInformation(@NotNull String cardType, @NotNull String endDigits) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(endDigits, "endDigits");
        return StringsKt.replace$default(StringsKt.replace$default(this.cardInformation, CARD_TYPE_PLACEHOLDER, cardType, false, 4, (Object) null), CARD_END_PLACEHOLDER, endDigits, false, 4, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getConfirmationNumber(@NotNull final String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        return getReplacedTextWithAccessibility(new Function1() { // from class: hz.c
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedScreenContent.getConfirmationNumber$lambda$0(number, (String) obj);
            }
        }, this.confirmationNumber);
    }

    @NotNull
    public final TextWithAccessibility getExpeditedAccessConfirmationMessage(@NotNull final String mailId) {
        Intrinsics.checkNotNullParameter(mailId, "mailId");
        return getReplacedTextWithAccessibility(new Function1() { // from class: hz.f
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedScreenContent.getExpeditedAccessConfirmationMessage$lambda$0(mailId, (String) obj);
            }
        }, this.expeditedAccessConfirmationMessage);
    }

    @NotNull
    public final TextWithAccessibility getExperienceDescription(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return getReplacedTextWithAccessibility(new Function1() { // from class: hz.a
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedScreenContent.getExperienceDescription$lambda$0(name, (String) obj);
            }
        }, this.experienceDescription);
    }

    @NotNull
    public final TextWithAccessibility getGenieConfirmationMessage(@NotNull final String mailId) {
        Intrinsics.checkNotNullParameter(mailId, "mailId");
        return getReplacedTextWithAccessibility(new Function1() { // from class: hz.d
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedScreenContent.getGenieConfirmationMessage$lambda$0(mailId, (String) obj);
            }
        }, this.genieConfirmationMessage);
    }

    @NotNull
    public final TextWithAccessibility getOrderDate(@NotNull final String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return getReplacedTextWithAccessibility(new Function1() { // from class: hz.j
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedScreenContent.getOrderDate$lambda$0(date, (String) obj);
            }
        }, this.orderDate);
    }

    @NotNull
    public final TextWithAccessibility getPaidWith(@NotNull String price, @NotNull String cardInformation) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(cardInformation, "cardInformation");
        String strReplace$default = StringsKt.replace$default(this.paidWith.getText(), AMOUNT_PAID_PLACEHOLDER, price, false, 4, (Object) null);
        return new TextWithAccessibility(strReplace$default, strReplace$default + " " + cardInformation);
    }

    @Nullable
    public final TextWithAccessibility getRedeemBetween(@Nullable final String startTime, @Nullable final String endTime) {
        if (startTime == null || endTime == null) {
            return null;
        }
        return getReplacedTextWithAccessibility(new Function1() { // from class: hz.b
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedScreenContent.getRedeemBetween$lambda$0(startTime, endTime, (String) obj);
            }
        }, this.redeemBetween);
    }

    @NotNull
    public final TextWithAccessibility getValidOn(@NotNull final String valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
        return getReplacedTextWithAccessibility(new Function1() { // from class: hz.g
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedScreenContent.getValidOn$lambda$0(valid, (String) obj);
            }
        }, this.validOn);
    }

    public /* synthetic */ OrionPaymentOrderConfirmedScreenContent(TextWithAccessibility textWithAccessibility, OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, OrionImportantDetailsLink orionImportantDetailsLink, TextWithAccessibility textWithAccessibility11, TextWithAccessibility textWithAccessibility12, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, TextWithAccessibility textWithAccessibility16, TextWithAccessibility textWithAccessibility17, String str, TextWithAccessibility textWithAccessibility18, TextWithAccessibility textWithAccessibility19, TextWithAccessibility textWithAccessibility20, TextWithAccessibility textWithAccessibility21, TextWithAccessibility textWithAccessibility22, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, orionHeroAsset, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, textWithAccessibility8, textWithAccessibility9, textWithAccessibility10, orionImportantDetailsLink, textWithAccessibility11, textWithAccessibility12, textWithAccessibility13, textWithAccessibility14, textWithAccessibility15, textWithAccessibility16, textWithAccessibility17, str, textWithAccessibility18, textWithAccessibility19, textWithAccessibility20, textWithAccessibility21, textWithAccessibility22, (i & 33554432) != 0 ? "" : str2, (i & 67108864) != 0 ? "USD" : str3, (i & 134217728) != 0 ? "" : str4, (i & 268435456) != 0 ? "" : str5);
    }
}
