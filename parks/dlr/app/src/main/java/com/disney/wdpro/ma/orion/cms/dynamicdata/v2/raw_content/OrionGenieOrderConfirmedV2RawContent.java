package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionHeroImageRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bm\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b+\u0010,J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÑ\u0003\u0010|\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010}\u001a\u00020~2\b\u0010\u007f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u0080\u0001\u001a\u00030\u0081\u0001HÖ\u0001J\n\u0010\u0082\u0001\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010.R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010.R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010.R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010.R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010.R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010.R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010.R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010.R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010.R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010.R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010.R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010.R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010.R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010.R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010.R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010.R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010.R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010.R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010.R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010.R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010.R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010.R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010.R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010.R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010.R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010.R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010.R\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010.R\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010.R\u0013\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010.R\u0013\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010.R\u0013\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u0010.¨\u0006\u0083\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieOrderConfirmedV2RawContent;", "", "screenTitle", "", "screenTitleAccessibility", "heroImage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionHeroImageRawContent;", "confirmationMessage", "confirmationMessageAccessibility", "confirmationNumber", "confirmationNumberAccessibility", "orderDate", "orderDateAccessibility", "validOn", "validOnAccessibility", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "emailAccessibility", "emailTitle", "phoneAccessibility", "phoneTitle", "subTotal", "subTotalGuestsTemplate", "subTotalGuestsTemplateAccessibility", "subTotalAccessibility", "taxAccessibility", "taxTitle", "totalOrderPrice", "totalOrderPriceAccessibility", "paidWithAccessibility", "paidWithTitle", "cardInformation", "authorizationAccessibility", "authorizationTitle", "rrnAccessibility", "rrnTitle", "contactUsTitle", "contactUsDescription", "contactUsTitleAccessibility", "contactUsDescriptionAccessibility", "cta", "ctaAccessibility", "ctaViewMyDay", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionHeroImageRawContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getHeroImage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionHeroImageRawContent;", "getConfirmationMessage", "getConfirmationMessageAccessibility", "getConfirmationNumber", "getConfirmationNumberAccessibility", "getOrderDate", "getOrderDateAccessibility", "getValidOn", "getValidOnAccessibility", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "getEmailAccessibility", "getEmailTitle", "getPhoneAccessibility", "getPhoneTitle", "getSubTotal", "getSubTotalGuestsTemplate", "getSubTotalGuestsTemplateAccessibility", "getSubTotalAccessibility", "getTaxAccessibility", "getTaxTitle", "getTotalOrderPrice", "getTotalOrderPriceAccessibility", "getPaidWithAccessibility", "getPaidWithTitle", "getCardInformation", "getAuthorizationAccessibility", "getAuthorizationTitle", "getRrnAccessibility", "getRrnTitle", "getContactUsTitle", "getContactUsDescription", "getContactUsTitleAccessibility", "getContactUsDescriptionAccessibility", "getCta", "getCtaAccessibility", "getCtaViewMyDay", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieOrderConfirmedV2RawContent {

    @Nullable
    private final String authorizationAccessibility;

    @Nullable
    private final String authorizationTitle;

    @Nullable
    private final String cardInformation;

    @Nullable
    private final String confirmationMessage;

    @Nullable
    private final String confirmationMessageAccessibility;

    @Nullable
    private final String confirmationNumber;

    @Nullable
    private final String confirmationNumberAccessibility;

    @Nullable
    private final String contactUsDescription;

    @Nullable
    private final String contactUsDescriptionAccessibility;

    @Nullable
    private final String contactUsTitle;

    @Nullable
    private final String contactUsTitleAccessibility;

    @Nullable
    private final String cta;

    @Nullable
    private final String ctaAccessibility;

    @Nullable
    private final String ctaViewMyDay;

    @Nullable
    private final String emailAccessibility;

    @Nullable
    private final String emailTitle;

    @Nullable
    private final OrionHeroImageRawContent heroImage;

    @Nullable
    private final OrionImportantDetailsRawContent importantDetails;

    @Nullable
    private final String orderDate;

    @Nullable
    private final String orderDateAccessibility;

    @Nullable
    private final String paidWithAccessibility;

    @Nullable
    private final String paidWithTitle;

    @Nullable
    private final String phoneAccessibility;

    @Nullable
    private final String phoneTitle;

    @Nullable
    private final String rrnAccessibility;

    @Nullable
    private final String rrnTitle;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Nullable
    private final String subTotal;

    @Nullable
    private final String subTotalAccessibility;

    @Nullable
    private final String subTotalGuestsTemplate;

    @Nullable
    private final String subTotalGuestsTemplateAccessibility;

    @Nullable
    private final String taxAccessibility;

    @Nullable
    private final String taxTitle;

    @Nullable
    private final String totalOrderPrice;

    @Nullable
    private final String totalOrderPriceAccessibility;

    @Nullable
    private final String validOn;

    @Nullable
    private final String validOnAccessibility;

    public OrionGenieOrderConfirmedV2RawContent(@Nullable String str, @Nullable String str2, @Nullable OrionHeroImageRawContent orionHeroImageRawContent, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable OrionImportantDetailsRawContent orionImportantDetailsRawContent, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable String str29, @Nullable String str30, @Nullable String str31, @Nullable String str32, @Nullable String str33, @Nullable String str34, @Nullable String str35, @Nullable String str36) {
        this.screenTitle = str;
        this.screenTitleAccessibility = str2;
        this.heroImage = orionHeroImageRawContent;
        this.confirmationMessage = str3;
        this.confirmationMessageAccessibility = str4;
        this.confirmationNumber = str5;
        this.confirmationNumberAccessibility = str6;
        this.orderDate = str7;
        this.orderDateAccessibility = str8;
        this.validOn = str9;
        this.validOnAccessibility = str10;
        this.importantDetails = orionImportantDetailsRawContent;
        this.emailAccessibility = str11;
        this.emailTitle = str12;
        this.phoneAccessibility = str13;
        this.phoneTitle = str14;
        this.subTotal = str15;
        this.subTotalGuestsTemplate = str16;
        this.subTotalGuestsTemplateAccessibility = str17;
        this.subTotalAccessibility = str18;
        this.taxAccessibility = str19;
        this.taxTitle = str20;
        this.totalOrderPrice = str21;
        this.totalOrderPriceAccessibility = str22;
        this.paidWithAccessibility = str23;
        this.paidWithTitle = str24;
        this.cardInformation = str25;
        this.authorizationAccessibility = str26;
        this.authorizationTitle = str27;
        this.rrnAccessibility = str28;
        this.rrnTitle = str29;
        this.contactUsTitle = str30;
        this.contactUsDescription = str31;
        this.contactUsTitleAccessibility = str32;
        this.contactUsDescriptionAccessibility = str33;
        this.cta = str34;
        this.ctaAccessibility = str35;
        this.ctaViewMyDay = str36;
    }

    public static /* synthetic */ OrionGenieOrderConfirmedV2RawContent copy$default(OrionGenieOrderConfirmedV2RawContent orionGenieOrderConfirmedV2RawContent, String str, String str2, OrionHeroImageRawContent orionHeroImageRawContent, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, OrionImportantDetailsRawContent orionImportantDetailsRawContent, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, int i, int i2, Object obj) {
        String str37;
        String str38;
        String str39 = (i & 1) != 0 ? orionGenieOrderConfirmedV2RawContent.screenTitle : str;
        String str40 = (i & 2) != 0 ? orionGenieOrderConfirmedV2RawContent.screenTitleAccessibility : str2;
        OrionHeroImageRawContent orionHeroImageRawContent2 = (i & 4) != 0 ? orionGenieOrderConfirmedV2RawContent.heroImage : orionHeroImageRawContent;
        String str41 = (i & 8) != 0 ? orionGenieOrderConfirmedV2RawContent.confirmationMessage : str3;
        String str42 = (i & 16) != 0 ? orionGenieOrderConfirmedV2RawContent.confirmationMessageAccessibility : str4;
        String str43 = (i & 32) != 0 ? orionGenieOrderConfirmedV2RawContent.confirmationNumber : str5;
        String str44 = (i & 64) != 0 ? orionGenieOrderConfirmedV2RawContent.confirmationNumberAccessibility : str6;
        String str45 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionGenieOrderConfirmedV2RawContent.orderDate : str7;
        String str46 = (i & 256) != 0 ? orionGenieOrderConfirmedV2RawContent.orderDateAccessibility : str8;
        String str47 = (i & 512) != 0 ? orionGenieOrderConfirmedV2RawContent.validOn : str9;
        String str48 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionGenieOrderConfirmedV2RawContent.validOnAccessibility : str10;
        OrionImportantDetailsRawContent orionImportantDetailsRawContent2 = (i & 2048) != 0 ? orionGenieOrderConfirmedV2RawContent.importantDetails : orionImportantDetailsRawContent;
        String str49 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionGenieOrderConfirmedV2RawContent.emailAccessibility : str11;
        String str50 = (i & 8192) != 0 ? orionGenieOrderConfirmedV2RawContent.emailTitle : str12;
        String str51 = str39;
        String str52 = (i & 16384) != 0 ? orionGenieOrderConfirmedV2RawContent.phoneAccessibility : str13;
        String str53 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionGenieOrderConfirmedV2RawContent.phoneTitle : str14;
        String str54 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionGenieOrderConfirmedV2RawContent.subTotal : str15;
        String str55 = (i & 131072) != 0 ? orionGenieOrderConfirmedV2RawContent.subTotalGuestsTemplate : str16;
        String str56 = (i & 262144) != 0 ? orionGenieOrderConfirmedV2RawContent.subTotalGuestsTemplateAccessibility : str17;
        String str57 = (i & 524288) != 0 ? orionGenieOrderConfirmedV2RawContent.subTotalAccessibility : str18;
        String str58 = (i & 1048576) != 0 ? orionGenieOrderConfirmedV2RawContent.taxAccessibility : str19;
        String str59 = (i & 2097152) != 0 ? orionGenieOrderConfirmedV2RawContent.taxTitle : str20;
        String str60 = (i & 4194304) != 0 ? orionGenieOrderConfirmedV2RawContent.totalOrderPrice : str21;
        String str61 = (i & 8388608) != 0 ? orionGenieOrderConfirmedV2RawContent.totalOrderPriceAccessibility : str22;
        String str62 = (i & 16777216) != 0 ? orionGenieOrderConfirmedV2RawContent.paidWithAccessibility : str23;
        String str63 = (i & 33554432) != 0 ? orionGenieOrderConfirmedV2RawContent.paidWithTitle : str24;
        String str64 = (i & 67108864) != 0 ? orionGenieOrderConfirmedV2RawContent.cardInformation : str25;
        String str65 = (i & 134217728) != 0 ? orionGenieOrderConfirmedV2RawContent.authorizationAccessibility : str26;
        String str66 = (i & 268435456) != 0 ? orionGenieOrderConfirmedV2RawContent.authorizationTitle : str27;
        String str67 = (i & 536870912) != 0 ? orionGenieOrderConfirmedV2RawContent.rrnAccessibility : str28;
        String str68 = (i & 1073741824) != 0 ? orionGenieOrderConfirmedV2RawContent.rrnTitle : str29;
        String str69 = (i & Integer.MIN_VALUE) != 0 ? orionGenieOrderConfirmedV2RawContent.contactUsTitle : str30;
        String str70 = (i2 & 1) != 0 ? orionGenieOrderConfirmedV2RawContent.contactUsDescription : str31;
        String str71 = (i2 & 2) != 0 ? orionGenieOrderConfirmedV2RawContent.contactUsTitleAccessibility : str32;
        String str72 = (i2 & 4) != 0 ? orionGenieOrderConfirmedV2RawContent.contactUsDescriptionAccessibility : str33;
        String str73 = (i2 & 8) != 0 ? orionGenieOrderConfirmedV2RawContent.cta : str34;
        String str74 = (i2 & 16) != 0 ? orionGenieOrderConfirmedV2RawContent.ctaAccessibility : str35;
        if ((i2 & 32) != 0) {
            str38 = str74;
            str37 = orionGenieOrderConfirmedV2RawContent.ctaViewMyDay;
        } else {
            str37 = str36;
            str38 = str74;
        }
        return orionGenieOrderConfirmedV2RawContent.copy(str51, str40, orionHeroImageRawContent2, str41, str42, str43, str44, str45, str46, str47, str48, orionImportantDetailsRawContent2, str49, str50, str52, str53, str54, str55, str56, str57, str58, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, str72, str73, str38, str37);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getValidOn() {
        return this.validOn;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getValidOnAccessibility() {
        return this.validOnAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OrionImportantDetailsRawContent getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getEmailAccessibility() {
        return this.emailAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEmailTitle() {
        return this.emailTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPhoneAccessibility() {
        return this.phoneAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPhoneTitle() {
        return this.phoneTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSubTotalGuestsTemplate() {
        return this.subTotalGuestsTemplate;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSubTotalGuestsTemplateAccessibility() {
        return this.subTotalGuestsTemplateAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSubTotalAccessibility() {
        return this.subTotalAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getTaxAccessibility() {
        return this.taxAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getTaxTitle() {
        return this.taxTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getTotalOrderPrice() {
        return this.totalOrderPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getTotalOrderPriceAccessibility() {
        return this.totalOrderPriceAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getPaidWithAccessibility() {
        return this.paidWithAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getPaidWithTitle() {
        return this.paidWithTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getCardInformation() {
        return this.cardInformation;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getAuthorizationAccessibility() {
        return this.authorizationAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getAuthorizationTitle() {
        return this.authorizationTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionHeroImageRawContent getHeroImage() {
        return this.heroImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getRrnAccessibility() {
        return this.rrnAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getRrnTitle() {
        return this.rrnTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getContactUsTitle() {
        return this.contactUsTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getContactUsDescription() {
        return this.contactUsDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getContactUsTitleAccessibility() {
        return this.contactUsTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getContactUsDescriptionAccessibility() {
        return this.contactUsDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getCtaAccessibility() {
        return this.ctaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getCtaViewMyDay() {
        return this.ctaViewMyDay;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConfirmationMessage() {
        return this.confirmationMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConfirmationMessageAccessibility() {
        return this.confirmationMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getConfirmationNumberAccessibility() {
        return this.confirmationNumberAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOrderDate() {
        return this.orderDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOrderDateAccessibility() {
        return this.orderDateAccessibility;
    }

    @NotNull
    public final OrionGenieOrderConfirmedV2RawContent copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable OrionHeroImageRawContent heroImage, @Nullable String confirmationMessage, @Nullable String confirmationMessageAccessibility, @Nullable String confirmationNumber, @Nullable String confirmationNumberAccessibility, @Nullable String orderDate, @Nullable String orderDateAccessibility, @Nullable String validOn, @Nullable String validOnAccessibility, @Nullable OrionImportantDetailsRawContent importantDetails, @Nullable String emailAccessibility, @Nullable String emailTitle, @Nullable String phoneAccessibility, @Nullable String phoneTitle, @Nullable String subTotal, @Nullable String subTotalGuestsTemplate, @Nullable String subTotalGuestsTemplateAccessibility, @Nullable String subTotalAccessibility, @Nullable String taxAccessibility, @Nullable String taxTitle, @Nullable String totalOrderPrice, @Nullable String totalOrderPriceAccessibility, @Nullable String paidWithAccessibility, @Nullable String paidWithTitle, @Nullable String cardInformation, @Nullable String authorizationAccessibility, @Nullable String authorizationTitle, @Nullable String rrnAccessibility, @Nullable String rrnTitle, @Nullable String contactUsTitle, @Nullable String contactUsDescription, @Nullable String contactUsTitleAccessibility, @Nullable String contactUsDescriptionAccessibility, @Nullable String cta, @Nullable String ctaAccessibility, @Nullable String ctaViewMyDay) {
        return new OrionGenieOrderConfirmedV2RawContent(screenTitle, screenTitleAccessibility, heroImage, confirmationMessage, confirmationMessageAccessibility, confirmationNumber, confirmationNumberAccessibility, orderDate, orderDateAccessibility, validOn, validOnAccessibility, importantDetails, emailAccessibility, emailTitle, phoneAccessibility, phoneTitle, subTotal, subTotalGuestsTemplate, subTotalGuestsTemplateAccessibility, subTotalAccessibility, taxAccessibility, taxTitle, totalOrderPrice, totalOrderPriceAccessibility, paidWithAccessibility, paidWithTitle, cardInformation, authorizationAccessibility, authorizationTitle, rrnAccessibility, rrnTitle, contactUsTitle, contactUsDescription, contactUsTitleAccessibility, contactUsDescriptionAccessibility, cta, ctaAccessibility, ctaViewMyDay);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieOrderConfirmedV2RawContent)) {
            return false;
        }
        OrionGenieOrderConfirmedV2RawContent orionGenieOrderConfirmedV2RawContent = (OrionGenieOrderConfirmedV2RawContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionGenieOrderConfirmedV2RawContent.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, orionGenieOrderConfirmedV2RawContent.screenTitleAccessibility) && Intrinsics.areEqual(this.heroImage, orionGenieOrderConfirmedV2RawContent.heroImage) && Intrinsics.areEqual(this.confirmationMessage, orionGenieOrderConfirmedV2RawContent.confirmationMessage) && Intrinsics.areEqual(this.confirmationMessageAccessibility, orionGenieOrderConfirmedV2RawContent.confirmationMessageAccessibility) && Intrinsics.areEqual(this.confirmationNumber, orionGenieOrderConfirmedV2RawContent.confirmationNumber) && Intrinsics.areEqual(this.confirmationNumberAccessibility, orionGenieOrderConfirmedV2RawContent.confirmationNumberAccessibility) && Intrinsics.areEqual(this.orderDate, orionGenieOrderConfirmedV2RawContent.orderDate) && Intrinsics.areEqual(this.orderDateAccessibility, orionGenieOrderConfirmedV2RawContent.orderDateAccessibility) && Intrinsics.areEqual(this.validOn, orionGenieOrderConfirmedV2RawContent.validOn) && Intrinsics.areEqual(this.validOnAccessibility, orionGenieOrderConfirmedV2RawContent.validOnAccessibility) && Intrinsics.areEqual(this.importantDetails, orionGenieOrderConfirmedV2RawContent.importantDetails) && Intrinsics.areEqual(this.emailAccessibility, orionGenieOrderConfirmedV2RawContent.emailAccessibility) && Intrinsics.areEqual(this.emailTitle, orionGenieOrderConfirmedV2RawContent.emailTitle) && Intrinsics.areEqual(this.phoneAccessibility, orionGenieOrderConfirmedV2RawContent.phoneAccessibility) && Intrinsics.areEqual(this.phoneTitle, orionGenieOrderConfirmedV2RawContent.phoneTitle) && Intrinsics.areEqual(this.subTotal, orionGenieOrderConfirmedV2RawContent.subTotal) && Intrinsics.areEqual(this.subTotalGuestsTemplate, orionGenieOrderConfirmedV2RawContent.subTotalGuestsTemplate) && Intrinsics.areEqual(this.subTotalGuestsTemplateAccessibility, orionGenieOrderConfirmedV2RawContent.subTotalGuestsTemplateAccessibility) && Intrinsics.areEqual(this.subTotalAccessibility, orionGenieOrderConfirmedV2RawContent.subTotalAccessibility) && Intrinsics.areEqual(this.taxAccessibility, orionGenieOrderConfirmedV2RawContent.taxAccessibility) && Intrinsics.areEqual(this.taxTitle, orionGenieOrderConfirmedV2RawContent.taxTitle) && Intrinsics.areEqual(this.totalOrderPrice, orionGenieOrderConfirmedV2RawContent.totalOrderPrice) && Intrinsics.areEqual(this.totalOrderPriceAccessibility, orionGenieOrderConfirmedV2RawContent.totalOrderPriceAccessibility) && Intrinsics.areEqual(this.paidWithAccessibility, orionGenieOrderConfirmedV2RawContent.paidWithAccessibility) && Intrinsics.areEqual(this.paidWithTitle, orionGenieOrderConfirmedV2RawContent.paidWithTitle) && Intrinsics.areEqual(this.cardInformation, orionGenieOrderConfirmedV2RawContent.cardInformation) && Intrinsics.areEqual(this.authorizationAccessibility, orionGenieOrderConfirmedV2RawContent.authorizationAccessibility) && Intrinsics.areEqual(this.authorizationTitle, orionGenieOrderConfirmedV2RawContent.authorizationTitle) && Intrinsics.areEqual(this.rrnAccessibility, orionGenieOrderConfirmedV2RawContent.rrnAccessibility) && Intrinsics.areEqual(this.rrnTitle, orionGenieOrderConfirmedV2RawContent.rrnTitle) && Intrinsics.areEqual(this.contactUsTitle, orionGenieOrderConfirmedV2RawContent.contactUsTitle) && Intrinsics.areEqual(this.contactUsDescription, orionGenieOrderConfirmedV2RawContent.contactUsDescription) && Intrinsics.areEqual(this.contactUsTitleAccessibility, orionGenieOrderConfirmedV2RawContent.contactUsTitleAccessibility) && Intrinsics.areEqual(this.contactUsDescriptionAccessibility, orionGenieOrderConfirmedV2RawContent.contactUsDescriptionAccessibility) && Intrinsics.areEqual(this.cta, orionGenieOrderConfirmedV2RawContent.cta) && Intrinsics.areEqual(this.ctaAccessibility, orionGenieOrderConfirmedV2RawContent.ctaAccessibility) && Intrinsics.areEqual(this.ctaViewMyDay, orionGenieOrderConfirmedV2RawContent.ctaViewMyDay);
    }

    @Nullable
    public final String getAuthorizationAccessibility() {
        return this.authorizationAccessibility;
    }

    @Nullable
    public final String getAuthorizationTitle() {
        return this.authorizationTitle;
    }

    @Nullable
    public final String getCardInformation() {
        return this.cardInformation;
    }

    @Nullable
    public final String getConfirmationMessage() {
        return this.confirmationMessage;
    }

    @Nullable
    public final String getConfirmationMessageAccessibility() {
        return this.confirmationMessageAccessibility;
    }

    @Nullable
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getConfirmationNumberAccessibility() {
        return this.confirmationNumberAccessibility;
    }

    @Nullable
    public final String getContactUsDescription() {
        return this.contactUsDescription;
    }

    @Nullable
    public final String getContactUsDescriptionAccessibility() {
        return this.contactUsDescriptionAccessibility;
    }

    @Nullable
    public final String getContactUsTitle() {
        return this.contactUsTitle;
    }

    @Nullable
    public final String getContactUsTitleAccessibility() {
        return this.contactUsTitleAccessibility;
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
    public final String getCtaViewMyDay() {
        return this.ctaViewMyDay;
    }

    @Nullable
    public final String getEmailAccessibility() {
        return this.emailAccessibility;
    }

    @Nullable
    public final String getEmailTitle() {
        return this.emailTitle;
    }

    @Nullable
    public final OrionHeroImageRawContent getHeroImage() {
        return this.heroImage;
    }

    @Nullable
    public final OrionImportantDetailsRawContent getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    public final String getOrderDate() {
        return this.orderDate;
    }

    @Nullable
    public final String getOrderDateAccessibility() {
        return this.orderDateAccessibility;
    }

    @Nullable
    public final String getPaidWithAccessibility() {
        return this.paidWithAccessibility;
    }

    @Nullable
    public final String getPaidWithTitle() {
        return this.paidWithTitle;
    }

    @Nullable
    public final String getPhoneAccessibility() {
        return this.phoneAccessibility;
    }

    @Nullable
    public final String getPhoneTitle() {
        return this.phoneTitle;
    }

    @Nullable
    public final String getRrnAccessibility() {
        return this.rrnAccessibility;
    }

    @Nullable
    public final String getRrnTitle() {
        return this.rrnTitle;
    }

    @Nullable
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    public final String getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    public final String getSubTotalAccessibility() {
        return this.subTotalAccessibility;
    }

    @Nullable
    public final String getSubTotalGuestsTemplate() {
        return this.subTotalGuestsTemplate;
    }

    @Nullable
    public final String getSubTotalGuestsTemplateAccessibility() {
        return this.subTotalGuestsTemplateAccessibility;
    }

    @Nullable
    public final String getTaxAccessibility() {
        return this.taxAccessibility;
    }

    @Nullable
    public final String getTaxTitle() {
        return this.taxTitle;
    }

    @Nullable
    public final String getTotalOrderPrice() {
        return this.totalOrderPrice;
    }

    @Nullable
    public final String getTotalOrderPriceAccessibility() {
        return this.totalOrderPriceAccessibility;
    }

    @Nullable
    public final String getValidOn() {
        return this.validOn;
    }

    @Nullable
    public final String getValidOnAccessibility() {
        return this.validOnAccessibility;
    }

    public int hashCode() {
        String str = this.screenTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        OrionHeroImageRawContent orionHeroImageRawContent = this.heroImage;
        int iHashCode3 = (iHashCode2 + (orionHeroImageRawContent == null ? 0 : orionHeroImageRawContent.hashCode())) * 31;
        String str3 = this.confirmationMessage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.confirmationMessageAccessibility;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.confirmationNumber;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.confirmationNumberAccessibility;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.orderDate;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.orderDateAccessibility;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.validOn;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.validOnAccessibility;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        OrionImportantDetailsRawContent orionImportantDetailsRawContent = this.importantDetails;
        int iHashCode12 = (iHashCode11 + (orionImportantDetailsRawContent == null ? 0 : orionImportantDetailsRawContent.hashCode())) * 31;
        String str11 = this.emailAccessibility;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.emailTitle;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.phoneAccessibility;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.phoneTitle;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.subTotal;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.subTotalGuestsTemplate;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.subTotalGuestsTemplateAccessibility;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.subTotalAccessibility;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.taxAccessibility;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.taxTitle;
        int iHashCode22 = (iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.totalOrderPrice;
        int iHashCode23 = (iHashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.totalOrderPriceAccessibility;
        int iHashCode24 = (iHashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.paidWithAccessibility;
        int iHashCode25 = (iHashCode24 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.paidWithTitle;
        int iHashCode26 = (iHashCode25 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.cardInformation;
        int iHashCode27 = (iHashCode26 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.authorizationAccessibility;
        int iHashCode28 = (iHashCode27 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.authorizationTitle;
        int iHashCode29 = (iHashCode28 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.rrnAccessibility;
        int iHashCode30 = (iHashCode29 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.rrnTitle;
        int iHashCode31 = (iHashCode30 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.contactUsTitle;
        int iHashCode32 = (iHashCode31 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.contactUsDescription;
        int iHashCode33 = (iHashCode32 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.contactUsTitleAccessibility;
        int iHashCode34 = (iHashCode33 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.contactUsDescriptionAccessibility;
        int iHashCode35 = (iHashCode34 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.cta;
        int iHashCode36 = (iHashCode35 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.ctaAccessibility;
        int iHashCode37 = (iHashCode36 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.ctaViewMyDay;
        return iHashCode37 + (str36 != null ? str36.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionGenieOrderConfirmedV2RawContent(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", heroImage=" + this.heroImage + ", confirmationMessage=" + this.confirmationMessage + ", confirmationMessageAccessibility=" + this.confirmationMessageAccessibility + ", confirmationNumber=" + this.confirmationNumber + ", confirmationNumberAccessibility=" + this.confirmationNumberAccessibility + ", orderDate=" + this.orderDate + ", orderDateAccessibility=" + this.orderDateAccessibility + ", validOn=" + this.validOn + ", validOnAccessibility=" + this.validOnAccessibility + ", importantDetails=" + this.importantDetails + ", emailAccessibility=" + this.emailAccessibility + ", emailTitle=" + this.emailTitle + ", phoneAccessibility=" + this.phoneAccessibility + ", phoneTitle=" + this.phoneTitle + ", subTotal=" + this.subTotal + ", subTotalGuestsTemplate=" + this.subTotalGuestsTemplate + ", subTotalGuestsTemplateAccessibility=" + this.subTotalGuestsTemplateAccessibility + ", subTotalAccessibility=" + this.subTotalAccessibility + ", taxAccessibility=" + this.taxAccessibility + ", taxTitle=" + this.taxTitle + ", totalOrderPrice=" + this.totalOrderPrice + ", totalOrderPriceAccessibility=" + this.totalOrderPriceAccessibility + ", paidWithAccessibility=" + this.paidWithAccessibility + ", paidWithTitle=" + this.paidWithTitle + ", cardInformation=" + this.cardInformation + ", authorizationAccessibility=" + this.authorizationAccessibility + ", authorizationTitle=" + this.authorizationTitle + ", rrnAccessibility=" + this.rrnAccessibility + ", rrnTitle=" + this.rrnTitle + ", contactUsTitle=" + this.contactUsTitle + ", contactUsDescription=" + this.contactUsDescription + ", contactUsTitleAccessibility=" + this.contactUsTitleAccessibility + ", contactUsDescriptionAccessibility=" + this.contactUsDescriptionAccessibility + ", cta=" + this.cta + ", ctaAccessibility=" + this.ctaAccessibility + ", ctaViewMyDay=" + this.ctaViewMyDay + ")";
    }
}
