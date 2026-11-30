package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0007XYZ[\\]^BÏ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010:\u001a\u00020;H\u0016J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u001cHÆ\u0003Jù\u0001\u0010P\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÆ\u0001J\u0013\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010THÖ\u0003J\t\u0010U\u001a\u00020VHÖ\u0001J\t\u0010W\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006_"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "title", "", "titleAccessibility", "contactInfoHeading", "contactInfoHeadingAccessibility", "inlineLoaderText", "inlineLoaderTextAccessibility", "cardOnFile", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$CardOnFileRaw;", "subtotalLabel", "subtotalAccessibility", "salesTaxLabel", "salesTaxAccessibility", "totalLabel", "totalAccessibility", "disclaimer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$DisclaimerRaw;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SponsoredCardRaw;", "otherPaymentMethodCta", "otherPaymentMethodCtaAccessibility", "supportedPaymentMethods", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SupportedPaymentMethodsRaw;", "errors", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw;", "orderReviewDialogs", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialogs;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$CardOnFileRaw;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$DisclaimerRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SponsoredCardRaw;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SupportedPaymentMethodsRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialogs;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getContactInfoHeading", "getContactInfoHeadingAccessibility", "getInlineLoaderText", "getInlineLoaderTextAccessibility", "getCardOnFile", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$CardOnFileRaw;", "getSubtotalLabel", "getSubtotalAccessibility", "getSalesTaxLabel", "getSalesTaxAccessibility", "getTotalLabel", "getTotalAccessibility", "getDisclaimer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$DisclaimerRaw;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SponsoredCardRaw;", "getOtherPaymentMethodCta", "getOtherPaymentMethodCtaAccessibility", "getSupportedPaymentMethods", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SupportedPaymentMethodsRaw;", "getErrors", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw;", "getOrderReviewDialogs", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialogs;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "", "other", "", "hashCode", "", "toString", "CardOnFileRaw", "DisclaimerRaw", "SponsoredCardRaw", "SupportedPaymentMethodsRaw", "ErrorsRaw", "OrderReviewDialogs", "OrderReviewDialog", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OneClickPurchase implements MagicAccessDocumentValidation {

    @Nullable
    private final CardOnFileRaw cardOnFile;

    @Nullable
    private final String contactInfoHeading;

    @Nullable
    private final String contactInfoHeadingAccessibility;

    @Nullable
    private final DisclaimerRaw disclaimer;

    @Nullable
    private final ErrorsRaw errors;

    @Nullable
    private final String inlineLoaderText;

    @Nullable
    private final String inlineLoaderTextAccessibility;

    @Nullable
    private final OrderReviewDialogs orderReviewDialogs;

    @Nullable
    private final String otherPaymentMethodCta;

    @Nullable
    private final String otherPaymentMethodCtaAccessibility;

    @Nullable
    private final String salesTaxAccessibility;

    @Nullable
    private final String salesTaxLabel;

    @Nullable
    private final SponsoredCardRaw sponsoredCard;

    @Nullable
    private final String subtotalAccessibility;

    @Nullable
    private final String subtotalLabel;

    @Nullable
    private final SupportedPaymentMethodsRaw supportedPaymentMethods;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    @Nullable
    private final String totalAccessibility;

    @Nullable
    private final String totalLabel;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fBE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$CardOnFileRaw;", "", "heading", "", "headingAccessibility", "paymentTypeAccessibility", "cards", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$CardOnFileRaw$CardRaw;", "unknownCardFallback", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getHeadingAccessibility", "getPaymentTypeAccessibility", "getCards", "()Ljava/util/Map;", "getUnknownCardFallback", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "CardRaw", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CardOnFileRaw {

        @Nullable
        private final Map<String, CardRaw> cards;

        @Nullable
        private final String heading;

        @Nullable
        private final String headingAccessibility;

        @Nullable
        private final String paymentTypeAccessibility;

        @Nullable
        private final String unknownCardFallback;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$CardOnFileRaw$CardRaw;", "", "assetId", "", "cardTypeAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getCardTypeAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CardRaw {

            @NotNull
            private final String assetId;

            @Nullable
            private final String cardTypeAccessibility;

            public CardRaw(@NotNull String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(str, "assetId");
                this.assetId = str;
                this.cardTypeAccessibility = str2;
            }

            public static /* synthetic */ CardRaw copy$default(CardRaw cardRaw, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cardRaw.assetId;
                }
                if ((i & 2) != 0) {
                    str2 = cardRaw.cardTypeAccessibility;
                }
                return cardRaw.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCardTypeAccessibility() {
                return this.cardTypeAccessibility;
            }

            @NotNull
            public final CardRaw copy(@NotNull String assetId, @Nullable String cardTypeAccessibility) {
                Intrinsics.checkNotNullParameter(assetId, "assetId");
                return new CardRaw(assetId, cardTypeAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CardRaw)) {
                    return false;
                }
                CardRaw cardRaw = (CardRaw) other;
                return Intrinsics.areEqual(this.assetId, cardRaw.assetId) && Intrinsics.areEqual(this.cardTypeAccessibility, cardRaw.cardTypeAccessibility);
            }

            @NotNull
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            public final String getCardTypeAccessibility() {
                return this.cardTypeAccessibility;
            }

            public int hashCode() {
                int iHashCode = this.assetId.hashCode() * 31;
                String str = this.cardTypeAccessibility;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "CardRaw(assetId=" + this.assetId + ", cardTypeAccessibility=" + this.cardTypeAccessibility + ")";
            }
        }

        public CardOnFileRaw(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, CardRaw> map, @Nullable String str4) {
            this.heading = str;
            this.headingAccessibility = str2;
            this.paymentTypeAccessibility = str3;
            this.cards = map;
            this.unknownCardFallback = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CardOnFileRaw copy$default(CardOnFileRaw cardOnFileRaw, String str, String str2, String str3, Map map, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cardOnFileRaw.heading;
            }
            if ((i & 2) != 0) {
                str2 = cardOnFileRaw.headingAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = cardOnFileRaw.paymentTypeAccessibility;
            }
            if ((i & 8) != 0) {
                map = cardOnFileRaw.cards;
            }
            if ((i & 16) != 0) {
                str4 = cardOnFileRaw.unknownCardFallback;
            }
            String str5 = str4;
            String str6 = str3;
            return cardOnFileRaw.copy(str, str2, str6, map, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeadingAccessibility() {
            return this.headingAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPaymentTypeAccessibility() {
            return this.paymentTypeAccessibility;
        }

        @Nullable
        public final Map<String, CardRaw> component4() {
            return this.cards;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUnknownCardFallback() {
            return this.unknownCardFallback;
        }

        @NotNull
        public final CardOnFileRaw copy(@Nullable String heading, @Nullable String headingAccessibility, @Nullable String paymentTypeAccessibility, @Nullable Map<String, CardRaw> cards, @Nullable String unknownCardFallback) {
            return new CardOnFileRaw(heading, headingAccessibility, paymentTypeAccessibility, cards, unknownCardFallback);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardOnFileRaw)) {
                return false;
            }
            CardOnFileRaw cardOnFileRaw = (CardOnFileRaw) other;
            return Intrinsics.areEqual(this.heading, cardOnFileRaw.heading) && Intrinsics.areEqual(this.headingAccessibility, cardOnFileRaw.headingAccessibility) && Intrinsics.areEqual(this.paymentTypeAccessibility, cardOnFileRaw.paymentTypeAccessibility) && Intrinsics.areEqual(this.cards, cardOnFileRaw.cards) && Intrinsics.areEqual(this.unknownCardFallback, cardOnFileRaw.unknownCardFallback);
        }

        @Nullable
        public final Map<String, CardRaw> getCards() {
            return this.cards;
        }

        @Nullable
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        public final String getHeadingAccessibility() {
            return this.headingAccessibility;
        }

        @Nullable
        public final String getPaymentTypeAccessibility() {
            return this.paymentTypeAccessibility;
        }

        @Nullable
        public final String getUnknownCardFallback() {
            return this.unknownCardFallback;
        }

        public int hashCode() {
            String str = this.heading;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.headingAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.paymentTypeAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Map<String, CardRaw> map = this.cards;
            int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
            String str4 = this.unknownCardFallback;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CardOnFileRaw(heading=" + this.heading + ", headingAccessibility=" + this.headingAccessibility + ", paymentTypeAccessibility=" + this.paymentTypeAccessibility + ", cards=" + this.cards + ", unknownCardFallback=" + this.unknownCardFallback + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$DisclaimerRaw;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "nonClickableText", "", "clickableText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNonClickableText", "()Ljava/lang/String;", "getClickableText", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DisclaimerRaw implements MagicAccessDocumentValidation {

        @Nullable
        private final String clickableText;

        @Nullable
        private final String nonClickableText;

        public DisclaimerRaw(@Nullable String str, @Nullable String str2) {
            this.nonClickableText = str;
            this.clickableText = str2;
        }

        public static /* synthetic */ DisclaimerRaw copy$default(DisclaimerRaw disclaimerRaw, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = disclaimerRaw.nonClickableText;
            }
            if ((i & 2) != 0) {
                str2 = disclaimerRaw.clickableText;
            }
            return disclaimerRaw.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNonClickableText() {
            return this.nonClickableText;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getClickableText() {
            return this.clickableText;
        }

        @NotNull
        public final DisclaimerRaw copy(@Nullable String nonClickableText, @Nullable String clickableText) {
            return new DisclaimerRaw(nonClickableText, clickableText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisclaimerRaw)) {
                return false;
            }
            DisclaimerRaw disclaimerRaw = (DisclaimerRaw) other;
            return Intrinsics.areEqual(this.nonClickableText, disclaimerRaw.nonClickableText) && Intrinsics.areEqual(this.clickableText, disclaimerRaw.clickableText);
        }

        @Nullable
        public final String getClickableText() {
            return this.clickableText;
        }

        @Nullable
        public final String getNonClickableText() {
            return this.nonClickableText;
        }

        public int hashCode() {
            String str = this.nonClickableText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.clickableText;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public MagicAccessDocumentValidation.ValidationResult isValid() {
            String str = this.nonClickableText;
            MagicAccessDocumentValidation.ValidationResult.Successful failed = (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("nonClickableText") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
            String str2 = this.clickableText;
            return failed.plus((str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("clickableText") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE);
        }

        @NotNull
        public String toString() {
            return "DisclaimerRaw(nonClickableText=" + this.nonClickableText + ", clickableText=" + this.clickableText + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw;", "", "cardPaymentError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw$ErrorRaw;", "generalPaymentError", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw$ErrorRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw$ErrorRaw;)V", "getCardPaymentError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw$ErrorRaw;", "getGeneralPaymentError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ErrorRaw", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorsRaw {

        @Nullable
        private final ErrorRaw cardPaymentError;

        @Nullable
        private final ErrorRaw generalPaymentError;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw$ErrorRaw;", "", "assetId", "", "message", "messageAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getMessage", "getMessageAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ErrorRaw {

            @Nullable
            private final String assetId;

            @Nullable
            private final String message;

            @Nullable
            private final String messageAccessibility;

            public ErrorRaw(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this.assetId = str;
                this.message = str2;
                this.messageAccessibility = str3;
            }

            public static /* synthetic */ ErrorRaw copy$default(ErrorRaw errorRaw, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = errorRaw.assetId;
                }
                if ((i & 2) != 0) {
                    str2 = errorRaw.message;
                }
                if ((i & 4) != 0) {
                    str3 = errorRaw.messageAccessibility;
                }
                return errorRaw.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMessageAccessibility() {
                return this.messageAccessibility;
            }

            @NotNull
            public final ErrorRaw copy(@Nullable String assetId, @Nullable String message, @Nullable String messageAccessibility) {
                return new ErrorRaw(assetId, message, messageAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ErrorRaw)) {
                    return false;
                }
                ErrorRaw errorRaw = (ErrorRaw) other;
                return Intrinsics.areEqual(this.assetId, errorRaw.assetId) && Intrinsics.areEqual(this.message, errorRaw.message) && Intrinsics.areEqual(this.messageAccessibility, errorRaw.messageAccessibility);
            }

            @Nullable
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getMessageAccessibility() {
                return this.messageAccessibility;
            }

            public int hashCode() {
                String str = this.assetId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.message;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.messageAccessibility;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "ErrorRaw(assetId=" + this.assetId + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ")";
            }
        }

        public ErrorsRaw(@Nullable ErrorRaw errorRaw, @Nullable ErrorRaw errorRaw2) {
            this.cardPaymentError = errorRaw;
            this.generalPaymentError = errorRaw2;
        }

        public static /* synthetic */ ErrorsRaw copy$default(ErrorsRaw errorsRaw, ErrorRaw errorRaw, ErrorRaw errorRaw2, int i, Object obj) {
            if ((i & 1) != 0) {
                errorRaw = errorsRaw.cardPaymentError;
            }
            if ((i & 2) != 0) {
                errorRaw2 = errorsRaw.generalPaymentError;
            }
            return errorsRaw.copy(errorRaw, errorRaw2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorRaw getCardPaymentError() {
            return this.cardPaymentError;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ErrorRaw getGeneralPaymentError() {
            return this.generalPaymentError;
        }

        @NotNull
        public final ErrorsRaw copy(@Nullable ErrorRaw cardPaymentError, @Nullable ErrorRaw generalPaymentError) {
            return new ErrorsRaw(cardPaymentError, generalPaymentError);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorsRaw)) {
                return false;
            }
            ErrorsRaw errorsRaw = (ErrorsRaw) other;
            return Intrinsics.areEqual(this.cardPaymentError, errorsRaw.cardPaymentError) && Intrinsics.areEqual(this.generalPaymentError, errorsRaw.generalPaymentError);
        }

        @Nullable
        public final ErrorRaw getCardPaymentError() {
            return this.cardPaymentError;
        }

        @Nullable
        public final ErrorRaw getGeneralPaymentError() {
            return this.generalPaymentError;
        }

        public int hashCode() {
            ErrorRaw errorRaw = this.cardPaymentError;
            int iHashCode = (errorRaw == null ? 0 : errorRaw.hashCode()) * 31;
            ErrorRaw errorRaw2 = this.generalPaymentError;
            return iHashCode + (errorRaw2 != null ? errorRaw2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorsRaw(cardPaymentError=" + this.cardPaymentError + ", generalPaymentError=" + this.generalPaymentError + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialog;", "", "title", "", "titleAccessibility", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "cta", "ctaAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getCta", "getCtaAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderReviewDialog {

        @Nullable
        private final String cta;

        @Nullable
        private final String ctaAccessibility;

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public OrderReviewDialog(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.title = str;
            this.titleAccessibility = str2;
            this.description = str3;
            this.descriptionAccessibility = str4;
            this.cta = str5;
            this.ctaAccessibility = str6;
        }

        public static /* synthetic */ OrderReviewDialog copy$default(OrderReviewDialog orderReviewDialog, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orderReviewDialog.title;
            }
            if ((i & 2) != 0) {
                str2 = orderReviewDialog.titleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orderReviewDialog.description;
            }
            if ((i & 8) != 0) {
                str4 = orderReviewDialog.descriptionAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = orderReviewDialog.cta;
            }
            if ((i & 32) != 0) {
                str6 = orderReviewDialog.ctaAccessibility;
            }
            String str7 = str5;
            String str8 = str6;
            return orderReviewDialog.copy(str, str2, str3, str4, str7, str8);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCtaAccessibility() {
            return this.ctaAccessibility;
        }

        @NotNull
        public final OrderReviewDialog copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String cta, @Nullable String ctaAccessibility) {
            return new OrderReviewDialog(title, titleAccessibility, description, descriptionAccessibility, cta, ctaAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderReviewDialog)) {
                return false;
            }
            OrderReviewDialog orderReviewDialog = (OrderReviewDialog) other;
            return Intrinsics.areEqual(this.title, orderReviewDialog.title) && Intrinsics.areEqual(this.titleAccessibility, orderReviewDialog.titleAccessibility) && Intrinsics.areEqual(this.description, orderReviewDialog.description) && Intrinsics.areEqual(this.descriptionAccessibility, orderReviewDialog.descriptionAccessibility) && Intrinsics.areEqual(this.cta, orderReviewDialog.cta) && Intrinsics.areEqual(this.ctaAccessibility, orderReviewDialog.ctaAccessibility);
        }

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getCtaAccessibility() {
            return this.ctaAccessibility;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.cta;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.ctaAccessibility;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrderReviewDialog(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", cta=" + this.cta + ", ctaAccessibility=" + this.ctaAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialogs;", "", "warning", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialog;", "expired", "bookingFailure", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialog;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialog;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialog;)V", "getWarning", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$OrderReviewDialog;", "getExpired", "getBookingFailure", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderReviewDialogs {

        @Nullable
        private final OrderReviewDialog bookingFailure;

        @Nullable
        private final OrderReviewDialog expired;

        @Nullable
        private final OrderReviewDialog warning;

        public OrderReviewDialogs(@Nullable OrderReviewDialog orderReviewDialog, @Nullable OrderReviewDialog orderReviewDialog2, @Nullable OrderReviewDialog orderReviewDialog3) {
            this.warning = orderReviewDialog;
            this.expired = orderReviewDialog2;
            this.bookingFailure = orderReviewDialog3;
        }

        public static /* synthetic */ OrderReviewDialogs copy$default(OrderReviewDialogs orderReviewDialogs, OrderReviewDialog orderReviewDialog, OrderReviewDialog orderReviewDialog2, OrderReviewDialog orderReviewDialog3, int i, Object obj) {
            if ((i & 1) != 0) {
                orderReviewDialog = orderReviewDialogs.warning;
            }
            if ((i & 2) != 0) {
                orderReviewDialog2 = orderReviewDialogs.expired;
            }
            if ((i & 4) != 0) {
                orderReviewDialog3 = orderReviewDialogs.bookingFailure;
            }
            return orderReviewDialogs.copy(orderReviewDialog, orderReviewDialog2, orderReviewDialog3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrderReviewDialog getWarning() {
            return this.warning;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrderReviewDialog getExpired() {
            return this.expired;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrderReviewDialog getBookingFailure() {
            return this.bookingFailure;
        }

        @NotNull
        public final OrderReviewDialogs copy(@Nullable OrderReviewDialog warning, @Nullable OrderReviewDialog expired, @Nullable OrderReviewDialog bookingFailure) {
            return new OrderReviewDialogs(warning, expired, bookingFailure);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderReviewDialogs)) {
                return false;
            }
            OrderReviewDialogs orderReviewDialogs = (OrderReviewDialogs) other;
            return Intrinsics.areEqual(this.warning, orderReviewDialogs.warning) && Intrinsics.areEqual(this.expired, orderReviewDialogs.expired) && Intrinsics.areEqual(this.bookingFailure, orderReviewDialogs.bookingFailure);
        }

        @Nullable
        public final OrderReviewDialog getBookingFailure() {
            return this.bookingFailure;
        }

        @Nullable
        public final OrderReviewDialog getExpired() {
            return this.expired;
        }

        @Nullable
        public final OrderReviewDialog getWarning() {
            return this.warning;
        }

        public int hashCode() {
            OrderReviewDialog orderReviewDialog = this.warning;
            int iHashCode = (orderReviewDialog == null ? 0 : orderReviewDialog.hashCode()) * 31;
            OrderReviewDialog orderReviewDialog2 = this.expired;
            int iHashCode2 = (iHashCode + (orderReviewDialog2 == null ? 0 : orderReviewDialog2.hashCode())) * 31;
            OrderReviewDialog orderReviewDialog3 = this.bookingFailure;
            return iHashCode2 + (orderReviewDialog3 != null ? orderReviewDialog3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrderReviewDialogs(warning=" + this.warning + ", expired=" + this.expired + ", bookingFailure=" + this.bookingFailure + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SponsoredCardRaw;", "", "assetId", "", "message", "messageAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getMessage", "getMessageAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SponsoredCardRaw {

        @Nullable
        private final String assetId;

        @Nullable
        private final String message;

        @Nullable
        private final String messageAccessibility;

        public SponsoredCardRaw(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.assetId = str;
            this.message = str2;
            this.messageAccessibility = str3;
        }

        public static /* synthetic */ SponsoredCardRaw copy$default(SponsoredCardRaw sponsoredCardRaw, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sponsoredCardRaw.assetId;
            }
            if ((i & 2) != 0) {
                str2 = sponsoredCardRaw.message;
            }
            if ((i & 4) != 0) {
                str3 = sponsoredCardRaw.messageAccessibility;
            }
            return sponsoredCardRaw.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessageAccessibility() {
            return this.messageAccessibility;
        }

        @NotNull
        public final SponsoredCardRaw copy(@Nullable String assetId, @Nullable String message, @Nullable String messageAccessibility) {
            return new SponsoredCardRaw(assetId, message, messageAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SponsoredCardRaw)) {
                return false;
            }
            SponsoredCardRaw sponsoredCardRaw = (SponsoredCardRaw) other;
            return Intrinsics.areEqual(this.assetId, sponsoredCardRaw.assetId) && Intrinsics.areEqual(this.message, sponsoredCardRaw.message) && Intrinsics.areEqual(this.messageAccessibility, sponsoredCardRaw.messageAccessibility);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getMessageAccessibility() {
            return this.messageAccessibility;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.messageAccessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SponsoredCardRaw(assetId=" + this.assetId + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SupportedPaymentMethodsRaw;", "", "accessibility", "", "cardAssetIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAccessibility", "()Ljava/lang/String;", "getCardAssetIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SupportedPaymentMethodsRaw {

        @Nullable
        private final String accessibility;

        @Nullable
        private final List<String> cardAssetIds;

        public SupportedPaymentMethodsRaw(@Nullable String str, @Nullable List<String> list) {
            this.accessibility = str;
            this.cardAssetIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SupportedPaymentMethodsRaw copy$default(SupportedPaymentMethodsRaw supportedPaymentMethodsRaw, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = supportedPaymentMethodsRaw.accessibility;
            }
            if ((i & 2) != 0) {
                list = supportedPaymentMethodsRaw.cardAssetIds;
            }
            return supportedPaymentMethodsRaw.copy(str, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final List<String> component2() {
            return this.cardAssetIds;
        }

        @NotNull
        public final SupportedPaymentMethodsRaw copy(@Nullable String accessibility, @Nullable List<String> cardAssetIds) {
            return new SupportedPaymentMethodsRaw(accessibility, cardAssetIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SupportedPaymentMethodsRaw)) {
                return false;
            }
            SupportedPaymentMethodsRaw supportedPaymentMethodsRaw = (SupportedPaymentMethodsRaw) other;
            return Intrinsics.areEqual(this.accessibility, supportedPaymentMethodsRaw.accessibility) && Intrinsics.areEqual(this.cardAssetIds, supportedPaymentMethodsRaw.cardAssetIds);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final List<String> getCardAssetIds() {
            return this.cardAssetIds;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.cardAssetIds;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SupportedPaymentMethodsRaw(accessibility=" + this.accessibility + ", cardAssetIds=" + this.cardAssetIds + ")";
        }
    }

    public OneClickPurchase(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable CardOnFileRaw cardOnFileRaw, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable DisclaimerRaw disclaimerRaw, @Nullable SponsoredCardRaw sponsoredCardRaw, @Nullable String str13, @Nullable String str14, @Nullable SupportedPaymentMethodsRaw supportedPaymentMethodsRaw, @Nullable ErrorsRaw errorsRaw, @Nullable OrderReviewDialogs orderReviewDialogs) {
        this.title = str;
        this.titleAccessibility = str2;
        this.contactInfoHeading = str3;
        this.contactInfoHeadingAccessibility = str4;
        this.inlineLoaderText = str5;
        this.inlineLoaderTextAccessibility = str6;
        this.cardOnFile = cardOnFileRaw;
        this.subtotalLabel = str7;
        this.subtotalAccessibility = str8;
        this.salesTaxLabel = str9;
        this.salesTaxAccessibility = str10;
        this.totalLabel = str11;
        this.totalAccessibility = str12;
        this.disclaimer = disclaimerRaw;
        this.sponsoredCard = sponsoredCardRaw;
        this.otherPaymentMethodCta = str13;
        this.otherPaymentMethodCtaAccessibility = str14;
        this.supportedPaymentMethods = supportedPaymentMethodsRaw;
        this.errors = errorsRaw;
        this.orderReviewDialogs = orderReviewDialogs;
    }

    public static /* synthetic */ OneClickPurchase copy$default(OneClickPurchase oneClickPurchase, String str, String str2, String str3, String str4, String str5, String str6, CardOnFileRaw cardOnFileRaw, String str7, String str8, String str9, String str10, String str11, String str12, DisclaimerRaw disclaimerRaw, SponsoredCardRaw sponsoredCardRaw, String str13, String str14, SupportedPaymentMethodsRaw supportedPaymentMethodsRaw, ErrorsRaw errorsRaw, OrderReviewDialogs orderReviewDialogs, int i, Object obj) {
        OrderReviewDialogs orderReviewDialogs2;
        ErrorsRaw errorsRaw2;
        String str15 = (i & 1) != 0 ? oneClickPurchase.title : str;
        String str16 = (i & 2) != 0 ? oneClickPurchase.titleAccessibility : str2;
        String str17 = (i & 4) != 0 ? oneClickPurchase.contactInfoHeading : str3;
        String str18 = (i & 8) != 0 ? oneClickPurchase.contactInfoHeadingAccessibility : str4;
        String str19 = (i & 16) != 0 ? oneClickPurchase.inlineLoaderText : str5;
        String str20 = (i & 32) != 0 ? oneClickPurchase.inlineLoaderTextAccessibility : str6;
        CardOnFileRaw cardOnFileRaw2 = (i & 64) != 0 ? oneClickPurchase.cardOnFile : cardOnFileRaw;
        String str21 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? oneClickPurchase.subtotalLabel : str7;
        String str22 = (i & 256) != 0 ? oneClickPurchase.subtotalAccessibility : str8;
        String str23 = (i & 512) != 0 ? oneClickPurchase.salesTaxLabel : str9;
        String str24 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? oneClickPurchase.salesTaxAccessibility : str10;
        String str25 = (i & 2048) != 0 ? oneClickPurchase.totalLabel : str11;
        String str26 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? oneClickPurchase.totalAccessibility : str12;
        DisclaimerRaw disclaimerRaw2 = (i & 8192) != 0 ? oneClickPurchase.disclaimer : disclaimerRaw;
        String str27 = str15;
        SponsoredCardRaw sponsoredCardRaw2 = (i & 16384) != 0 ? oneClickPurchase.sponsoredCard : sponsoredCardRaw;
        String str28 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? oneClickPurchase.otherPaymentMethodCta : str13;
        String str29 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? oneClickPurchase.otherPaymentMethodCtaAccessibility : str14;
        SupportedPaymentMethodsRaw supportedPaymentMethodsRaw2 = (i & 131072) != 0 ? oneClickPurchase.supportedPaymentMethods : supportedPaymentMethodsRaw;
        ErrorsRaw errorsRaw3 = (i & 262144) != 0 ? oneClickPurchase.errors : errorsRaw;
        if ((i & 524288) != 0) {
            errorsRaw2 = errorsRaw3;
            orderReviewDialogs2 = oneClickPurchase.orderReviewDialogs;
        } else {
            orderReviewDialogs2 = orderReviewDialogs;
            errorsRaw2 = errorsRaw3;
        }
        return oneClickPurchase.copy(str27, str16, str17, str18, str19, str20, cardOnFileRaw2, str21, str22, str23, str24, str25, str26, disclaimerRaw2, sponsoredCardRaw2, str28, str29, supportedPaymentMethodsRaw2, errorsRaw2, orderReviewDialogs2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSalesTaxLabel() {
        return this.salesTaxLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSalesTaxAccessibility() {
        return this.salesTaxAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTotalLabel() {
        return this.totalLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTotalAccessibility() {
        return this.totalAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final DisclaimerRaw getDisclaimer() {
        return this.disclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final SponsoredCardRaw getSponsoredCard() {
        return this.sponsoredCard;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOtherPaymentMethodCta() {
        return this.otherPaymentMethodCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOtherPaymentMethodCtaAccessibility() {
        return this.otherPaymentMethodCtaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final SupportedPaymentMethodsRaw getSupportedPaymentMethods() {
        return this.supportedPaymentMethods;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final ErrorsRaw getErrors() {
        return this.errors;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final OrderReviewDialogs getOrderReviewDialogs() {
        return this.orderReviewDialogs;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContactInfoHeading() {
        return this.contactInfoHeading;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContactInfoHeadingAccessibility() {
        return this.contactInfoHeadingAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInlineLoaderText() {
        return this.inlineLoaderText;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInlineLoaderTextAccessibility() {
        return this.inlineLoaderTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CardOnFileRaw getCardOnFile() {
        return this.cardOnFile;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubtotalLabel() {
        return this.subtotalLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSubtotalAccessibility() {
        return this.subtotalAccessibility;
    }

    @NotNull
    public final OneClickPurchase copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String contactInfoHeading, @Nullable String contactInfoHeadingAccessibility, @Nullable String inlineLoaderText, @Nullable String inlineLoaderTextAccessibility, @Nullable CardOnFileRaw cardOnFile, @Nullable String subtotalLabel, @Nullable String subtotalAccessibility, @Nullable String salesTaxLabel, @Nullable String salesTaxAccessibility, @Nullable String totalLabel, @Nullable String totalAccessibility, @Nullable DisclaimerRaw disclaimer, @Nullable SponsoredCardRaw sponsoredCard, @Nullable String otherPaymentMethodCta, @Nullable String otherPaymentMethodCtaAccessibility, @Nullable SupportedPaymentMethodsRaw supportedPaymentMethods, @Nullable ErrorsRaw errors, @Nullable OrderReviewDialogs orderReviewDialogs) {
        return new OneClickPurchase(title, titleAccessibility, contactInfoHeading, contactInfoHeadingAccessibility, inlineLoaderText, inlineLoaderTextAccessibility, cardOnFile, subtotalLabel, subtotalAccessibility, salesTaxLabel, salesTaxAccessibility, totalLabel, totalAccessibility, disclaimer, sponsoredCard, otherPaymentMethodCta, otherPaymentMethodCtaAccessibility, supportedPaymentMethods, errors, orderReviewDialogs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickPurchase)) {
            return false;
        }
        OneClickPurchase oneClickPurchase = (OneClickPurchase) other;
        return Intrinsics.areEqual(this.title, oneClickPurchase.title) && Intrinsics.areEqual(this.titleAccessibility, oneClickPurchase.titleAccessibility) && Intrinsics.areEqual(this.contactInfoHeading, oneClickPurchase.contactInfoHeading) && Intrinsics.areEqual(this.contactInfoHeadingAccessibility, oneClickPurchase.contactInfoHeadingAccessibility) && Intrinsics.areEqual(this.inlineLoaderText, oneClickPurchase.inlineLoaderText) && Intrinsics.areEqual(this.inlineLoaderTextAccessibility, oneClickPurchase.inlineLoaderTextAccessibility) && Intrinsics.areEqual(this.cardOnFile, oneClickPurchase.cardOnFile) && Intrinsics.areEqual(this.subtotalLabel, oneClickPurchase.subtotalLabel) && Intrinsics.areEqual(this.subtotalAccessibility, oneClickPurchase.subtotalAccessibility) && Intrinsics.areEqual(this.salesTaxLabel, oneClickPurchase.salesTaxLabel) && Intrinsics.areEqual(this.salesTaxAccessibility, oneClickPurchase.salesTaxAccessibility) && Intrinsics.areEqual(this.totalLabel, oneClickPurchase.totalLabel) && Intrinsics.areEqual(this.totalAccessibility, oneClickPurchase.totalAccessibility) && Intrinsics.areEqual(this.disclaimer, oneClickPurchase.disclaimer) && Intrinsics.areEqual(this.sponsoredCard, oneClickPurchase.sponsoredCard) && Intrinsics.areEqual(this.otherPaymentMethodCta, oneClickPurchase.otherPaymentMethodCta) && Intrinsics.areEqual(this.otherPaymentMethodCtaAccessibility, oneClickPurchase.otherPaymentMethodCtaAccessibility) && Intrinsics.areEqual(this.supportedPaymentMethods, oneClickPurchase.supportedPaymentMethods) && Intrinsics.areEqual(this.errors, oneClickPurchase.errors) && Intrinsics.areEqual(this.orderReviewDialogs, oneClickPurchase.orderReviewDialogs);
    }

    @Nullable
    public final CardOnFileRaw getCardOnFile() {
        return this.cardOnFile;
    }

    @Nullable
    public final String getContactInfoHeading() {
        return this.contactInfoHeading;
    }

    @Nullable
    public final String getContactInfoHeadingAccessibility() {
        return this.contactInfoHeadingAccessibility;
    }

    @Nullable
    public final DisclaimerRaw getDisclaimer() {
        return this.disclaimer;
    }

    @Nullable
    public final ErrorsRaw getErrors() {
        return this.errors;
    }

    @Nullable
    public final String getInlineLoaderText() {
        return this.inlineLoaderText;
    }

    @Nullable
    public final String getInlineLoaderTextAccessibility() {
        return this.inlineLoaderTextAccessibility;
    }

    @Nullable
    public final OrderReviewDialogs getOrderReviewDialogs() {
        return this.orderReviewDialogs;
    }

    @Nullable
    public final String getOtherPaymentMethodCta() {
        return this.otherPaymentMethodCta;
    }

    @Nullable
    public final String getOtherPaymentMethodCtaAccessibility() {
        return this.otherPaymentMethodCtaAccessibility;
    }

    @Nullable
    public final String getSalesTaxAccessibility() {
        return this.salesTaxAccessibility;
    }

    @Nullable
    public final String getSalesTaxLabel() {
        return this.salesTaxLabel;
    }

    @Nullable
    public final SponsoredCardRaw getSponsoredCard() {
        return this.sponsoredCard;
    }

    @Nullable
    public final String getSubtotalAccessibility() {
        return this.subtotalAccessibility;
    }

    @Nullable
    public final String getSubtotalLabel() {
        return this.subtotalLabel;
    }

    @Nullable
    public final SupportedPaymentMethodsRaw getSupportedPaymentMethods() {
        return this.supportedPaymentMethods;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    public final String getTotalAccessibility() {
        return this.totalAccessibility;
    }

    @Nullable
    public final String getTotalLabel() {
        return this.totalLabel;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contactInfoHeading;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.contactInfoHeadingAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.inlineLoaderText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.inlineLoaderTextAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        CardOnFileRaw cardOnFileRaw = this.cardOnFile;
        int iHashCode7 = (iHashCode6 + (cardOnFileRaw == null ? 0 : cardOnFileRaw.hashCode())) * 31;
        String str7 = this.subtotalLabel;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.subtotalAccessibility;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.salesTaxLabel;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.salesTaxAccessibility;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.totalLabel;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.totalAccessibility;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        DisclaimerRaw disclaimerRaw = this.disclaimer;
        int iHashCode14 = (iHashCode13 + (disclaimerRaw == null ? 0 : disclaimerRaw.hashCode())) * 31;
        SponsoredCardRaw sponsoredCardRaw = this.sponsoredCard;
        int iHashCode15 = (iHashCode14 + (sponsoredCardRaw == null ? 0 : sponsoredCardRaw.hashCode())) * 31;
        String str13 = this.otherPaymentMethodCta;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.otherPaymentMethodCtaAccessibility;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        SupportedPaymentMethodsRaw supportedPaymentMethodsRaw = this.supportedPaymentMethods;
        int iHashCode18 = (iHashCode17 + (supportedPaymentMethodsRaw == null ? 0 : supportedPaymentMethodsRaw.hashCode())) * 31;
        ErrorsRaw errorsRaw = this.errors;
        int iHashCode19 = (iHashCode18 + (errorsRaw == null ? 0 : errorsRaw.hashCode())) * 31;
        OrderReviewDialogs orderReviewDialogs = this.orderReviewDialogs;
        return iHashCode19 + (orderReviewDialogs != null ? orderReviewDialogs.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        DisclaimerRaw disclaimerRaw = this.disclaimer;
        return (disclaimerRaw == null || (disclaimerRaw.isValid() instanceof MagicAccessDocumentValidation.ValidationResult.Failed)) ? new MagicAccessDocumentValidation.ValidationResult.Failed("disclaimer") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "OneClickPurchase(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", contactInfoHeading=" + this.contactInfoHeading + ", contactInfoHeadingAccessibility=" + this.contactInfoHeadingAccessibility + ", inlineLoaderText=" + this.inlineLoaderText + ", inlineLoaderTextAccessibility=" + this.inlineLoaderTextAccessibility + ", cardOnFile=" + this.cardOnFile + ", subtotalLabel=" + this.subtotalLabel + ", subtotalAccessibility=" + this.subtotalAccessibility + ", salesTaxLabel=" + this.salesTaxLabel + ", salesTaxAccessibility=" + this.salesTaxAccessibility + ", totalLabel=" + this.totalLabel + ", totalAccessibility=" + this.totalAccessibility + ", disclaimer=" + this.disclaimer + ", sponsoredCard=" + this.sponsoredCard + ", otherPaymentMethodCta=" + this.otherPaymentMethodCta + ", otherPaymentMethodCtaAccessibility=" + this.otherPaymentMethodCtaAccessibility + ", supportedPaymentMethods=" + this.supportedPaymentMethods + ", errors=" + this.errors + ", orderReviewDialogs=" + this.orderReviewDialogs + ")";
    }
}
