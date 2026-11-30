package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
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
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b<\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 z2\u00020\u0001:\u0001zB×\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0014\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010%\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u0014J\u000e\u0010&\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u0014J\u000e\u0010'\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0014J\u000e\u0010(\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u0014J\u0016\u00101\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\u0014J\u000e\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u0014J\u000e\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0014J\u0006\u0010I\u001a\u00020\u0003J\u000e\u0010J\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u0014J\u000e\u0010L\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0014J\u000e\u0010N\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u0014J\u0016\u0010O\u001a\u00020\u00032\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u0014J\u000e\u0010S\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u0014J\u000e\u0010T\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u0014J$\u0010U\u001a\u00020\u00032\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140W2\u0006\u0010X\u001a\u00020\u0003H\u0002J\u0010\u0010Y\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020\u0014H\u0002J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0005HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u000bHÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0014HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0014HÆ\u0003J\t\u0010p\u001a\u00020\u0014HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0014HÆ\u0003J\t\u0010s\u001a\u00020\u0014HÆ\u0003J\u0083\u0002\u0010t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00142\b\b\u0002\u0010\u001b\u001a\u00020\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u0014HÆ\u0001J\u0013\u0010u\u001a\u00020v2\b\u0010w\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010x\u001a\u00020QHÖ\u0001J\t\u0010y\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u0011\u0010\u001a\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b9\u00103R\u0011\u0010\u001b\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b:\u00103R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0011\u0010\u001d\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b<\u00103R\u0011\u0010\u001e\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b=\u00103¨\u0006{"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heroAsset", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "genieConfirmationMessage", "confirmationNumber", "orderDate", "validOn", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "emailTitle", "phoneTitle", "subTotal", "subTotalGuestsTemplate", "tax", "totalOrderPrice", "paidWith", "cardInformation", "", "authorization", "rrn", "contactUsTitle", "contactUsDescription", "cta", "contactUsPhoneNumber", "currencyCode", "viewMyDayCta", "operationalDateToday", "operationalDateTomorrow", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeroAsset", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "getGenieConfirmationMessage", "getConfirmationNumber", "getOrderDate", "getValidOn", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "getEmailTitle", "getPhoneTitle", "getSubTotal", "getSubTotalGuestsTemplate", "getTax", "getTotalOrderPrice", "getPaidWith", "getCardInformation", "()Ljava/lang/String;", "getAuthorization", "getRrn", "getContactUsTitle", "getContactUsDescription", "getCta", "getContactUsPhoneNumber", "getCurrencyCode", "getViewMyDayCta", "getOperationalDateToday", "getOperationalDateTomorrow", "mailId", "number", "date", "valid", "price", "getCardEndDescription", "cardDetail", "getAuthNumber", "auth", "getRRNNumber", "rrnNumber", "getContactDescription", "getEmailTextWithAccessibility", "email", "getPhoneTextWithAccessibility", "phoneNumber", "getSubTotalTextWithAccessibility", "getSubTotalGuestsTemplateWithAccessibility", "numGuests", "", "priceEach", "getTaxTextWithAccessibility", "getTotalOrderTextWithAccessibility", "getReplacedTextWithAccessibility", "replaceTask", "Lkotlin/Function1;", "replaceData", "updateChunkedNumbers", "input", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPaymentOrderConfirmedV2ScreenContent {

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
    private static final String ORDER_DATE_PLACEHOLDER = "{orderDate}";

    @NotNull
    private static final String PAM_SUBTOTAL_NUMBER_OF_GUESTS_PLACEHOLDER = "{numGuests}";

    @NotNull
    private static final String PAM_SUBTOTAL_PLURAL_PLACEHOLDER = "{plural}";

    @NotNull
    private static final String PAM_SUBTOTAL_PRICE_EACH_PLACEHOLDER = "{priceEach}";

    @NotNull
    private static final String PHONE_ACCESSIBILITY_PLACEHOLDER = "{phoneNumber}";

    @NotNull
    private static final String PRICE_ACCESSIBILITY_PLACEHOLDER = "{price}";

    @NotNull
    private static final String RRN_NUMBER_PLACEHOLDER = "{rrnNumber}";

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
    private final TextWithAccessibility genieConfirmationMessage;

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
    private final TextWithAccessibility phoneTitle;

    @NotNull
    private final TextWithAccessibility rrn;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final TextWithAccessibility subTotal;

    @NotNull
    private final TextWithAccessibility subTotalGuestsTemplate;

    @NotNull
    private final TextWithAccessibility tax;

    @NotNull
    private final TextWithAccessibility totalOrderPrice;

    @NotNull
    private final TextWithAccessibility validOn;

    @NotNull
    private final TextWithAccessibility viewMyDayCta;

    public OrionPaymentOrderConfirmedV2ScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull OrionImportantDetailsLink orionImportantDetailsLink, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull TextWithAccessibility textWithAccessibility9, @NotNull TextWithAccessibility textWithAccessibility10, @NotNull TextWithAccessibility textWithAccessibility11, @NotNull TextWithAccessibility textWithAccessibility12, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility13, @NotNull TextWithAccessibility textWithAccessibility14, @NotNull TextWithAccessibility textWithAccessibility15, @NotNull TextWithAccessibility textWithAccessibility16, @NotNull TextWithAccessibility textWithAccessibility17, @NotNull String str2, @NotNull String str3, @NotNull TextWithAccessibility textWithAccessibility18, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(orionHeroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "genieConfirmationMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "confirmationNumber");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "orderDate");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "validOn");
        Intrinsics.checkNotNullParameter(orionImportantDetailsLink, "importantDetails");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "emailTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "phoneTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "subTotal");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "subTotalGuestsTemplate");
        Intrinsics.checkNotNullParameter(textWithAccessibility10, "tax");
        Intrinsics.checkNotNullParameter(textWithAccessibility11, "totalOrderPrice");
        Intrinsics.checkNotNullParameter(textWithAccessibility12, "paidWith");
        Intrinsics.checkNotNullParameter(str, "cardInformation");
        Intrinsics.checkNotNullParameter(textWithAccessibility13, "authorization");
        Intrinsics.checkNotNullParameter(textWithAccessibility14, "rrn");
        Intrinsics.checkNotNullParameter(textWithAccessibility15, "contactUsTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility16, "contactUsDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility17, "cta");
        Intrinsics.checkNotNullParameter(str2, "contactUsPhoneNumber");
        Intrinsics.checkNotNullParameter(str3, "currencyCode");
        Intrinsics.checkNotNullParameter(textWithAccessibility18, "viewMyDayCta");
        Intrinsics.checkNotNullParameter(str4, "operationalDateToday");
        Intrinsics.checkNotNullParameter(str5, "operationalDateTomorrow");
        this.screenTitle = textWithAccessibility;
        this.heroAsset = orionHeroAsset;
        this.genieConfirmationMessage = textWithAccessibility2;
        this.confirmationNumber = textWithAccessibility3;
        this.orderDate = textWithAccessibility4;
        this.validOn = textWithAccessibility5;
        this.importantDetails = orionImportantDetailsLink;
        this.emailTitle = textWithAccessibility6;
        this.phoneTitle = textWithAccessibility7;
        this.subTotal = textWithAccessibility8;
        this.subTotalGuestsTemplate = textWithAccessibility9;
        this.tax = textWithAccessibility10;
        this.totalOrderPrice = textWithAccessibility11;
        this.paidWith = textWithAccessibility12;
        this.cardInformation = str;
        this.authorization = textWithAccessibility13;
        this.rrn = textWithAccessibility14;
        this.contactUsTitle = textWithAccessibility15;
        this.contactUsDescription = textWithAccessibility16;
        this.cta = textWithAccessibility17;
        this.contactUsPhoneNumber = str2;
        this.currencyCode = str3;
        this.viewMyDayCta = textWithAccessibility18;
        this.operationalDateToday = str4;
        this.operationalDateTomorrow = str5;
    }

    public static /* synthetic */ OrionPaymentOrderConfirmedV2ScreenContent copy$default(OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent, TextWithAccessibility textWithAccessibility, OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, OrionImportantDetailsLink orionImportantDetailsLink, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, TextWithAccessibility textWithAccessibility11, TextWithAccessibility textWithAccessibility12, String str, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, TextWithAccessibility textWithAccessibility16, TextWithAccessibility textWithAccessibility17, String str2, String str3, TextWithAccessibility textWithAccessibility18, String str4, String str5, int i, Object obj) {
        String str6;
        String str7;
        TextWithAccessibility textWithAccessibility19 = (i & 1) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.screenTitle : textWithAccessibility;
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset2 = (i & 2) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.heroAsset : orionHeroAsset;
        TextWithAccessibility textWithAccessibility20 = (i & 4) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.genieConfirmationMessage : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility21 = (i & 8) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.confirmationNumber : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility22 = (i & 16) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.orderDate : textWithAccessibility4;
        TextWithAccessibility textWithAccessibility23 = (i & 32) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.validOn : textWithAccessibility5;
        OrionImportantDetailsLink orionImportantDetailsLink2 = (i & 64) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.importantDetails : orionImportantDetailsLink;
        TextWithAccessibility textWithAccessibility24 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.emailTitle : textWithAccessibility6;
        TextWithAccessibility textWithAccessibility25 = (i & 256) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.phoneTitle : textWithAccessibility7;
        TextWithAccessibility textWithAccessibility26 = (i & 512) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.subTotal : textWithAccessibility8;
        TextWithAccessibility textWithAccessibility27 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.subTotalGuestsTemplate : textWithAccessibility9;
        TextWithAccessibility textWithAccessibility28 = (i & 2048) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.tax : textWithAccessibility10;
        TextWithAccessibility textWithAccessibility29 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.totalOrderPrice : textWithAccessibility11;
        TextWithAccessibility textWithAccessibility30 = (i & 8192) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.paidWith : textWithAccessibility12;
        TextWithAccessibility textWithAccessibility31 = textWithAccessibility19;
        String str8 = (i & 16384) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.cardInformation : str;
        TextWithAccessibility textWithAccessibility32 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.authorization : textWithAccessibility13;
        TextWithAccessibility textWithAccessibility33 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.rrn : textWithAccessibility14;
        TextWithAccessibility textWithAccessibility34 = (i & 131072) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.contactUsTitle : textWithAccessibility15;
        TextWithAccessibility textWithAccessibility35 = (i & 262144) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.contactUsDescription : textWithAccessibility16;
        TextWithAccessibility textWithAccessibility36 = (i & 524288) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.cta : textWithAccessibility17;
        String str9 = (i & 1048576) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.contactUsPhoneNumber : str2;
        String str10 = (i & 2097152) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.currencyCode : str3;
        TextWithAccessibility textWithAccessibility37 = (i & 4194304) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.viewMyDayCta : textWithAccessibility18;
        String str11 = (i & 8388608) != 0 ? orionPaymentOrderConfirmedV2ScreenContent.operationalDateToday : str4;
        if ((i & 16777216) != 0) {
            str7 = str11;
            str6 = orionPaymentOrderConfirmedV2ScreenContent.operationalDateTomorrow;
        } else {
            str6 = str5;
            str7 = str11;
        }
        return orionPaymentOrderConfirmedV2ScreenContent.copy(textWithAccessibility31, orionHeroAsset2, textWithAccessibility20, textWithAccessibility21, textWithAccessibility22, textWithAccessibility23, orionImportantDetailsLink2, textWithAccessibility24, textWithAccessibility25, textWithAccessibility26, textWithAccessibility27, textWithAccessibility28, textWithAccessibility29, textWithAccessibility30, str8, textWithAccessibility32, textWithAccessibility33, textWithAccessibility34, textWithAccessibility35, textWithAccessibility36, str9, str10, textWithAccessibility37, str7, str6);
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
    public static final String getGenieConfirmationMessage$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, "{email}", str, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getOrderDate$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, ORDER_DATE_PLACEHOLDER, str, false, 4, (Object) null);
    }

    private final TextWithAccessibility getReplacedTextWithAccessibility(Function1<? super String, String> replaceTask, TextWithAccessibility replaceData) {
        return new TextWithAccessibility((String) replaceTask.invoke(replaceData.getText()), (String) replaceTask.invoke(replaceData.getAccessibilityText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getValidOn$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, VALID_ON_PLACEHOLDER, str, false, 4, (Object) null);
    }

    private final String updateChunkedNumbers(String input) {
        return new Regex("\\d+").replace(input, new Function1() { // from class: iz.b
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedV2ScreenContent.updateChunkedNumbers$lambda$0((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence updateChunkedNumbers$lambda$0(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        return CollectionsKt.joinToString$default(StringsKt.chunked(matchResult.getValue(), 1), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TextWithAccessibility getSubTotalGuestsTemplate() {
        return this.subTotalGuestsTemplate;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextWithAccessibility getTax() {
        return this.tax;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TextWithAccessibility getTotalOrderPrice() {
        return this.totalOrderPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TextWithAccessibility getPaidWith() {
        return this.paidWith;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCardInformation() {
        return this.cardInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final TextWithAccessibility getAuthorization() {
        return this.authorization;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final TextWithAccessibility getRrn() {
        return this.rrn;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final TextWithAccessibility getContactUsTitle() {
        return this.contactUsTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final TextWithAccessibility getContactUsDescription() {
        return this.contactUsDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionIntroScreenContent.OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final TextWithAccessibility getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getContactUsPhoneNumber() {
        return this.contactUsPhoneNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final TextWithAccessibility getViewMyDayCta() {
        return this.viewMyDayCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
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
    public final TextWithAccessibility getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getOrderDate() {
        return this.orderDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getValidOn() {
        return this.validOn;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionImportantDetailsLink getImportantDetails() {
        return this.importantDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getEmailTitle() {
        return this.emailTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getPhoneTitle() {
        return this.phoneTitle;
    }

    @NotNull
    public final OrionPaymentOrderConfirmedV2ScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionIntroScreenContent.OrionHeroAsset heroAsset, @NotNull TextWithAccessibility genieConfirmationMessage, @NotNull TextWithAccessibility confirmationNumber, @NotNull TextWithAccessibility orderDate, @NotNull TextWithAccessibility validOn, @NotNull OrionImportantDetailsLink importantDetails, @NotNull TextWithAccessibility emailTitle, @NotNull TextWithAccessibility phoneTitle, @NotNull TextWithAccessibility subTotal, @NotNull TextWithAccessibility subTotalGuestsTemplate, @NotNull TextWithAccessibility tax, @NotNull TextWithAccessibility totalOrderPrice, @NotNull TextWithAccessibility paidWith, @NotNull String cardInformation, @NotNull TextWithAccessibility authorization, @NotNull TextWithAccessibility rrn, @NotNull TextWithAccessibility contactUsTitle, @NotNull TextWithAccessibility contactUsDescription, @NotNull TextWithAccessibility cta, @NotNull String contactUsPhoneNumber, @NotNull String currencyCode, @NotNull TextWithAccessibility viewMyDayCta, @NotNull String operationalDateToday, @NotNull String operationalDateTomorrow) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(genieConfirmationMessage, "genieConfirmationMessage");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(orderDate, "orderDate");
        Intrinsics.checkNotNullParameter(validOn, "validOn");
        Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
        Intrinsics.checkNotNullParameter(emailTitle, "emailTitle");
        Intrinsics.checkNotNullParameter(phoneTitle, "phoneTitle");
        Intrinsics.checkNotNullParameter(subTotal, "subTotal");
        Intrinsics.checkNotNullParameter(subTotalGuestsTemplate, "subTotalGuestsTemplate");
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
        Intrinsics.checkNotNullParameter(viewMyDayCta, "viewMyDayCta");
        Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
        Intrinsics.checkNotNullParameter(operationalDateTomorrow, "operationalDateTomorrow");
        return new OrionPaymentOrderConfirmedV2ScreenContent(screenTitle, heroAsset, genieConfirmationMessage, confirmationNumber, orderDate, validOn, importantDetails, emailTitle, phoneTitle, subTotal, subTotalGuestsTemplate, tax, totalOrderPrice, paidWith, cardInformation, authorization, rrn, contactUsTitle, contactUsDescription, cta, contactUsPhoneNumber, currencyCode, viewMyDayCta, operationalDateToday, operationalDateTomorrow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPaymentOrderConfirmedV2ScreenContent)) {
            return false;
        }
        OrionPaymentOrderConfirmedV2ScreenContent orionPaymentOrderConfirmedV2ScreenContent = (OrionPaymentOrderConfirmedV2ScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionPaymentOrderConfirmedV2ScreenContent.screenTitle) && Intrinsics.areEqual(this.heroAsset, orionPaymentOrderConfirmedV2ScreenContent.heroAsset) && Intrinsics.areEqual(this.genieConfirmationMessage, orionPaymentOrderConfirmedV2ScreenContent.genieConfirmationMessage) && Intrinsics.areEqual(this.confirmationNumber, orionPaymentOrderConfirmedV2ScreenContent.confirmationNumber) && Intrinsics.areEqual(this.orderDate, orionPaymentOrderConfirmedV2ScreenContent.orderDate) && Intrinsics.areEqual(this.validOn, orionPaymentOrderConfirmedV2ScreenContent.validOn) && Intrinsics.areEqual(this.importantDetails, orionPaymentOrderConfirmedV2ScreenContent.importantDetails) && Intrinsics.areEqual(this.emailTitle, orionPaymentOrderConfirmedV2ScreenContent.emailTitle) && Intrinsics.areEqual(this.phoneTitle, orionPaymentOrderConfirmedV2ScreenContent.phoneTitle) && Intrinsics.areEqual(this.subTotal, orionPaymentOrderConfirmedV2ScreenContent.subTotal) && Intrinsics.areEqual(this.subTotalGuestsTemplate, orionPaymentOrderConfirmedV2ScreenContent.subTotalGuestsTemplate) && Intrinsics.areEqual(this.tax, orionPaymentOrderConfirmedV2ScreenContent.tax) && Intrinsics.areEqual(this.totalOrderPrice, orionPaymentOrderConfirmedV2ScreenContent.totalOrderPrice) && Intrinsics.areEqual(this.paidWith, orionPaymentOrderConfirmedV2ScreenContent.paidWith) && Intrinsics.areEqual(this.cardInformation, orionPaymentOrderConfirmedV2ScreenContent.cardInformation) && Intrinsics.areEqual(this.authorization, orionPaymentOrderConfirmedV2ScreenContent.authorization) && Intrinsics.areEqual(this.rrn, orionPaymentOrderConfirmedV2ScreenContent.rrn) && Intrinsics.areEqual(this.contactUsTitle, orionPaymentOrderConfirmedV2ScreenContent.contactUsTitle) && Intrinsics.areEqual(this.contactUsDescription, orionPaymentOrderConfirmedV2ScreenContent.contactUsDescription) && Intrinsics.areEqual(this.cta, orionPaymentOrderConfirmedV2ScreenContent.cta) && Intrinsics.areEqual(this.contactUsPhoneNumber, orionPaymentOrderConfirmedV2ScreenContent.contactUsPhoneNumber) && Intrinsics.areEqual(this.currencyCode, orionPaymentOrderConfirmedV2ScreenContent.currencyCode) && Intrinsics.areEqual(this.viewMyDayCta, orionPaymentOrderConfirmedV2ScreenContent.viewMyDayCta) && Intrinsics.areEqual(this.operationalDateToday, orionPaymentOrderConfirmedV2ScreenContent.operationalDateToday) && Intrinsics.areEqual(this.operationalDateTomorrow, orionPaymentOrderConfirmedV2ScreenContent.operationalDateTomorrow);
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
    public final TextWithAccessibility getCardEndDescription(@NotNull String cardDetail) {
        Intrinsics.checkNotNullParameter(cardDetail, "cardDetail");
        return new TextWithAccessibility(cardDetail, updateChunkedNumbers(cardDetail));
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
        Function2 function2 = new Function2() { // from class: iz.c
            public final Object invoke(Object obj, Object obj2) {
                return OrionPaymentOrderConfirmedV2ScreenContent.getContactDescription$lambda$0((String) obj, (String) obj2);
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
    public final TextWithAccessibility getGenieConfirmationMessage() {
        return this.genieConfirmationMessage;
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
    public final TextWithAccessibility getRRNNumber(@NotNull String rrnNumber) {
        Intrinsics.checkNotNullParameter(rrnNumber, "rrnNumber");
        return new TextWithAccessibility(StringsKt.replace$default(this.rrn.getText(), RRN_NUMBER_PLACEHOLDER, rrnNumber, false, 4, (Object) null), StringsKt.replace$default(this.rrn.getAccessibilityText(), RRN_NUMBER_PLACEHOLDER, CollectionsKt.joinToString$default(StringsKt.chunked(rrnNumber, 1), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), false, 4, (Object) null));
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
    public final TextWithAccessibility getSubTotalGuestsTemplate() {
        return this.subTotalGuestsTemplate;
    }

    @NotNull
    public final TextWithAccessibility getSubTotalGuestsTemplateWithAccessibility(int numGuests, @NotNull String priceEach) {
        Intrinsics.checkNotNullParameter(priceEach, "priceEach");
        return TextWithAccessibility.Companion.toAccessibilityText(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.subTotalGuestsTemplate.getText(), PAM_SUBTOTAL_NUMBER_OF_GUESTS_PLACEHOLDER, String.valueOf(numGuests), false, 4, (Object) null), PAM_SUBTOTAL_PLURAL_PLACEHOLDER, numGuests > 1 ? OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL : "", false, 4, (Object) null), PAM_SUBTOTAL_PRICE_EACH_PLACEHOLDER, priceEach, false, 4, (Object) null), StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.subTotalGuestsTemplate.getAccessibilityText(), PAM_SUBTOTAL_NUMBER_OF_GUESTS_PLACEHOLDER, String.valueOf(numGuests), false, 4, (Object) null), PAM_SUBTOTAL_PLURAL_PLACEHOLDER, numGuests > 1 ? OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL : "", false, 4, (Object) null), PAM_SUBTOTAL_PRICE_EACH_PLACEHOLDER, priceEach, false, 4, (Object) null));
    }

    @NotNull
    public final TextWithAccessibility getSubTotalTextWithAccessibility(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        TextWithAccessibility textWithAccessibility = this.subTotal;
        return TextWithAccessibility.copy$default(textWithAccessibility, (String) null, StringsKt.replace$default(textWithAccessibility.getAccessibilityText(), PRICE_ACCESSIBILITY_PLACEHOLDER, price, false, 4, (Object) null), 1, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getTax() {
        return this.tax;
    }

    @NotNull
    public final TextWithAccessibility getTaxTextWithAccessibility(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        TextWithAccessibility textWithAccessibility = this.tax;
        return TextWithAccessibility.copy$default(textWithAccessibility, (String) null, StringsKt.replace$default(textWithAccessibility.getAccessibilityText(), PRICE_ACCESSIBILITY_PLACEHOLDER, price, false, 4, (Object) null), 1, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getTotalOrderPrice() {
        return this.totalOrderPrice;
    }

    @NotNull
    public final TextWithAccessibility getTotalOrderTextWithAccessibility(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        TextWithAccessibility textWithAccessibility = this.totalOrderPrice;
        return TextWithAccessibility.copy$default(textWithAccessibility, (String) null, StringsKt.replace$default(textWithAccessibility.getAccessibilityText(), PRICE_ACCESSIBILITY_PLACEHOLDER, price, false, 4, (Object) null), 1, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getValidOn() {
        return this.validOn;
    }

    @NotNull
    public final TextWithAccessibility getViewMyDayCta() {
        return this.viewMyDayCta;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.heroAsset.hashCode()) * 31) + this.genieConfirmationMessage.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + this.orderDate.hashCode()) * 31) + this.validOn.hashCode()) * 31) + this.importantDetails.hashCode()) * 31) + this.emailTitle.hashCode()) * 31) + this.phoneTitle.hashCode()) * 31) + this.subTotal.hashCode()) * 31) + this.subTotalGuestsTemplate.hashCode()) * 31) + this.tax.hashCode()) * 31) + this.totalOrderPrice.hashCode()) * 31) + this.paidWith.hashCode()) * 31) + this.cardInformation.hashCode()) * 31) + this.authorization.hashCode()) * 31) + this.rrn.hashCode()) * 31) + this.contactUsTitle.hashCode()) * 31) + this.contactUsDescription.hashCode()) * 31) + this.cta.hashCode()) * 31) + this.contactUsPhoneNumber.hashCode()) * 31) + this.currencyCode.hashCode()) * 31) + this.viewMyDayCta.hashCode()) * 31) + this.operationalDateToday.hashCode()) * 31) + this.operationalDateTomorrow.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPaymentOrderConfirmedV2ScreenContent(screenTitle=" + this.screenTitle + ", heroAsset=" + this.heroAsset + ", genieConfirmationMessage=" + this.genieConfirmationMessage + ", confirmationNumber=" + this.confirmationNumber + ", orderDate=" + this.orderDate + ", validOn=" + this.validOn + ", importantDetails=" + this.importantDetails + ", emailTitle=" + this.emailTitle + ", phoneTitle=" + this.phoneTitle + ", subTotal=" + this.subTotal + ", subTotalGuestsTemplate=" + this.subTotalGuestsTemplate + ", tax=" + this.tax + ", totalOrderPrice=" + this.totalOrderPrice + ", paidWith=" + this.paidWith + ", cardInformation=" + this.cardInformation + ", authorization=" + this.authorization + ", rrn=" + this.rrn + ", contactUsTitle=" + this.contactUsTitle + ", contactUsDescription=" + this.contactUsDescription + ", cta=" + this.cta + ", contactUsPhoneNumber=" + this.contactUsPhoneNumber + ", currencyCode=" + this.currencyCode + ", viewMyDayCta=" + this.viewMyDayCta + ", operationalDateToday=" + this.operationalDateToday + ", operationalDateTomorrow=" + this.operationalDateTomorrow + ")";
    }

    @NotNull
    public final TextWithAccessibility getConfirmationNumber(@NotNull final String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        return getReplacedTextWithAccessibility(new Function1() { // from class: iz.d
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedV2ScreenContent.getConfirmationNumber$lambda$0(number, (String) obj);
            }
        }, this.confirmationNumber);
    }

    @NotNull
    public final TextWithAccessibility getGenieConfirmationMessage(@NotNull final String mailId) {
        Intrinsics.checkNotNullParameter(mailId, "mailId");
        return getReplacedTextWithAccessibility(new Function1() { // from class: iz.f
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedV2ScreenContent.getGenieConfirmationMessage$lambda$0(mailId, (String) obj);
            }
        }, this.genieConfirmationMessage);
    }

    @NotNull
    public final TextWithAccessibility getOrderDate(@NotNull final String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return getReplacedTextWithAccessibility(new Function1() { // from class: iz.a
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedV2ScreenContent.getOrderDate$lambda$0(date, (String) obj);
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

    @NotNull
    public final TextWithAccessibility getValidOn(@NotNull final String valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
        return getReplacedTextWithAccessibility(new Function1() { // from class: iz.e
            public final Object invoke(Object obj) {
                return OrionPaymentOrderConfirmedV2ScreenContent.getValidOn$lambda$0(valid, (String) obj);
            }
        }, this.validOn);
    }

    public /* synthetic */ OrionPaymentOrderConfirmedV2ScreenContent(TextWithAccessibility textWithAccessibility, OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, OrionImportantDetailsLink orionImportantDetailsLink, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, TextWithAccessibility textWithAccessibility11, TextWithAccessibility textWithAccessibility12, String str, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, TextWithAccessibility textWithAccessibility16, TextWithAccessibility textWithAccessibility17, String str2, String str3, TextWithAccessibility textWithAccessibility18, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, orionHeroAsset, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility5, orionImportantDetailsLink, textWithAccessibility6, textWithAccessibility7, textWithAccessibility8, textWithAccessibility9, textWithAccessibility10, textWithAccessibility11, textWithAccessibility12, str, textWithAccessibility13, textWithAccessibility14, textWithAccessibility15, textWithAccessibility16, textWithAccessibility17, (i & 1048576) != 0 ? "" : str2, (i & 2097152) != 0 ? "USD" : str3, textWithAccessibility18, (i & 8388608) != 0 ? "" : str4, (i & 16777216) != 0 ? "" : str5);
    }
}
