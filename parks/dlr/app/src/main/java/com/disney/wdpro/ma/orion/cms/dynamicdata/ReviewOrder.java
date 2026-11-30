package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u000e\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001B\u009b\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010*\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010,\u001a\u0004\u0018\u00010-\u0012\b\u0010.\u001a\u0004\u0018\u00010/\u0012\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000201\u0018\u00010\u001e¢\u0006\u0004\b2\u00103J\b\u0010c\u001a\u00020dH\u0016J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010|\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001eHÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010 HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010-HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010/HÆ\u0003J\u0018\u0010\u008a\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000201\u0018\u00010\u001eHÆ\u0003Jê\u0003\u0010\u008b\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\u0016\b\u0002\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000201\u0018\u00010\u001eHÆ\u0001J\u0017\u0010\u008c\u0001\u001a\u00030\u008d\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001HÖ\u0003J\u000b\u0010\u0090\u0001\u001a\u00030\u0091\u0001HÖ\u0001J\n\u0010\u0092\u0001\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00105R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00105R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u00105R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00105R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00105R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u00105R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00105R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00105R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u00105R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u00105R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u00105R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u00105R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u00105R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u00105R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u00105R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\bH\u0010GR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u00105R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u00105R\u001f\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00105R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u00105R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u00105R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00105R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u00105R\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u00105R\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u00105R\u0013\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u00105R\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0013\u0010+\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b]\u0010GR\u0013\u0010,\u001a\u0004\u0018\u00010-¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u0013\u0010.\u001a\u0004\u0018\u00010/¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u001f\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000201\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bb\u0010P¨\u0006\u009a\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "screenTitle", "", "screenTitleAccessibility", "productTypeSectionTitle", "productTypeSectionTitleAccessibility", "individualLightningLaneProductTitle", "individualLightningLaneProductTitleAccessibility", "geniePlusPurchaseProductTitle", "geniePlusPurchaseProductTitleAccessibility", "geniePlusLightningLaneProductTitle", "geniePlusLightningLaneProductTitleAccessibility", "heightRequirementAccessibility", "validDateLabel", "pricePerGuest", "totalPriceAccessibility", "flexProductTypeText", "arriveBetweenLabel", "arriveBetweenLabelAccessibility", "flexBookingAfterPurchaseMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "ineligibleForBookingMessage", "soldOutError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$SoldOutState;", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;", "offerTimeLabel", "offerTimeLabelAccessibility", "offerTimeState", "", "otherOffersSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OtherOffersSection;", "otherBookedOffersSection", "otherBookedOffersSectionAccessibilityText", "partySectionTitle", "partySectionTitleAccessibility", "legalDisclaimerText", "legalDisclaimerTextAccessibility", "continueBtnCta", "continueBtnCtaAccessibility", "offerNotAvailableError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OfferNotAvailableError;", "failedToLoadAnythingError", "expeditedAccessUnavailableError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$ExpeditedAccessUnavailableState;", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$ErrorBanners;", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$PartyIneligibleReason;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$SoldOutState;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OtherOffersSection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OfferNotAvailableError;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$ExpeditedAccessUnavailableState;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$ErrorBanners;Ljava/util/Map;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getProductTypeSectionTitle", "getProductTypeSectionTitleAccessibility", "getIndividualLightningLaneProductTitle", "getIndividualLightningLaneProductTitleAccessibility", "getGeniePlusPurchaseProductTitle", "getGeniePlusPurchaseProductTitleAccessibility", "getGeniePlusLightningLaneProductTitle", "getGeniePlusLightningLaneProductTitleAccessibility", "getHeightRequirementAccessibility", "getValidDateLabel", "getPricePerGuest", "getTotalPriceAccessibility", "getFlexProductTypeText", "getArriveBetweenLabel", "getArriveBetweenLabelAccessibility", "getFlexBookingAfterPurchaseMessage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "getIneligibleForBookingMessage", "getSoldOutError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$SoldOutState;", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;", "getOfferTimeLabel", "getOfferTimeLabelAccessibility", "getOfferTimeState", "()Ljava/util/Map;", "getOtherOffersSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OtherOffersSection;", "getOtherBookedOffersSection", "getOtherBookedOffersSectionAccessibilityText", "getPartySectionTitle", "getPartySectionTitleAccessibility", "getLegalDisclaimerText", "getLegalDisclaimerTextAccessibility", "getContinueBtnCta", "getContinueBtnCtaAccessibility", "getOfferNotAvailableError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OfferNotAvailableError;", "getFailedToLoadAnythingError", "getExpeditedAccessUnavailableError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$ExpeditedAccessUnavailableState;", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$ErrorBanners;", "getIneligibleReasons", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ErrorBanners", "PartyIneligibleReason", "OfferNotAvailableError", "OtherOffersSection", "SoldOutState", "ExpeditedAccessUnavailableState", "LegalDetails", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReviewOrder implements MagicAccessDocumentValidation {

    @Nullable
    private final String arriveBetweenLabel;

    @Nullable
    private final String arriveBetweenLabelAccessibility;

    @Nullable
    private final String continueBtnCta;

    @Nullable
    private final String continueBtnCtaAccessibility;

    @Nullable
    private final ErrorBanners errorBanners;

    @Nullable
    private final ExpeditedAccessUnavailableState expeditedAccessUnavailableError;

    @Nullable
    private final OrionCmsTextWithIcon failedToLoadAnythingError;

    @Nullable
    private final OrionCmsTextWithIcon flexBookingAfterPurchaseMessage;

    @Nullable
    private final String flexProductTypeText;

    @Nullable
    private final String geniePlusLightningLaneProductTitle;

    @Nullable
    private final String geniePlusLightningLaneProductTitleAccessibility;

    @Nullable
    private final String geniePlusPurchaseProductTitle;

    @Nullable
    private final String geniePlusPurchaseProductTitleAccessibility;

    @Nullable
    private final String heightRequirementAccessibility;

    @Nullable
    private final ImportantDetails importantDetails;

    @Nullable
    private final String individualLightningLaneProductTitle;

    @Nullable
    private final String individualLightningLaneProductTitleAccessibility;

    @Nullable
    private final OrionCmsTextWithIcon ineligibleForBookingMessage;

    @Nullable
    private final Map<String, PartyIneligibleReason> ineligibleReasons;

    @Nullable
    private final String legalDisclaimerText;

    @Nullable
    private final String legalDisclaimerTextAccessibility;

    @Nullable
    private final OfferNotAvailableError offerNotAvailableError;

    @Nullable
    private final String offerTimeLabel;

    @Nullable
    private final String offerTimeLabelAccessibility;

    @Nullable
    private final Map<String, OrionCmsTextWithIcon> offerTimeState;

    @Nullable
    private final String otherBookedOffersSection;

    @Nullable
    private final String otherBookedOffersSectionAccessibilityText;

    @Nullable
    private final OtherOffersSection otherOffersSection;

    @Nullable
    private final String partySectionTitle;

    @Nullable
    private final String partySectionTitleAccessibility;

    @Nullable
    private final String pricePerGuest;

    @Nullable
    private final String productTypeSectionTitle;

    @Nullable
    private final String productTypeSectionTitleAccessibility;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Nullable
    private final SoldOutState soldOutError;

    @Nullable
    private final String totalPriceAccessibility;

    @Nullable
    private final String validDateLabel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$ErrorBanners;", "", "unableToLoadSomeInformationBannerTitle", "", "unableToLoadSomeInformationBannerMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUnableToLoadSomeInformationBannerTitle", "()Ljava/lang/String;", "getUnableToLoadSomeInformationBannerMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanners {

        @Nullable
        private final String unableToLoadSomeInformationBannerMessage;

        @Nullable
        private final String unableToLoadSomeInformationBannerTitle;

        public ErrorBanners(@Nullable String str, @Nullable String str2) {
            this.unableToLoadSomeInformationBannerTitle = str;
            this.unableToLoadSomeInformationBannerMessage = str2;
        }

        public static /* synthetic */ ErrorBanners copy$default(ErrorBanners errorBanners, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorBanners.unableToLoadSomeInformationBannerTitle;
            }
            if ((i & 2) != 0) {
                str2 = errorBanners.unableToLoadSomeInformationBannerMessage;
            }
            return errorBanners.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUnableToLoadSomeInformationBannerTitle() {
            return this.unableToLoadSomeInformationBannerTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUnableToLoadSomeInformationBannerMessage() {
            return this.unableToLoadSomeInformationBannerMessage;
        }

        @NotNull
        public final ErrorBanners copy(@Nullable String unableToLoadSomeInformationBannerTitle, @Nullable String unableToLoadSomeInformationBannerMessage) {
            return new ErrorBanners(unableToLoadSomeInformationBannerTitle, unableToLoadSomeInformationBannerMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBanners)) {
                return false;
            }
            ErrorBanners errorBanners = (ErrorBanners) other;
            return Intrinsics.areEqual(this.unableToLoadSomeInformationBannerTitle, errorBanners.unableToLoadSomeInformationBannerTitle) && Intrinsics.areEqual(this.unableToLoadSomeInformationBannerMessage, errorBanners.unableToLoadSomeInformationBannerMessage);
        }

        @Nullable
        public final String getUnableToLoadSomeInformationBannerMessage() {
            return this.unableToLoadSomeInformationBannerMessage;
        }

        @Nullable
        public final String getUnableToLoadSomeInformationBannerTitle() {
            return this.unableToLoadSomeInformationBannerTitle;
        }

        public int hashCode() {
            String str = this.unableToLoadSomeInformationBannerTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.unableToLoadSomeInformationBannerMessage;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorBanners(unableToLoadSomeInformationBannerTitle=" + this.unableToLoadSomeInformationBannerTitle + ", unableToLoadSomeInformationBannerMessage=" + this.unableToLoadSomeInformationBannerMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$ExpeditedAccessUnavailableState;", "", "screenTitle", "", "screenTitleAccessibility", "descriptionText", "descriptionAccessibility", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getDescriptionText", "getDescriptionAccessibility", "getAssetId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExpeditedAccessUnavailableState {

        @Nullable
        private final String assetId;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String descriptionText;

        @Nullable
        private final String screenTitle;

        @Nullable
        private final String screenTitleAccessibility;

        public ExpeditedAccessUnavailableState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.screenTitle = str;
            this.screenTitleAccessibility = str2;
            this.descriptionText = str3;
            this.descriptionAccessibility = str4;
            this.assetId = str5;
        }

        public static /* synthetic */ ExpeditedAccessUnavailableState copy$default(ExpeditedAccessUnavailableState expeditedAccessUnavailableState, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = expeditedAccessUnavailableState.screenTitle;
            }
            if ((i & 2) != 0) {
                str2 = expeditedAccessUnavailableState.screenTitleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = expeditedAccessUnavailableState.descriptionText;
            }
            if ((i & 8) != 0) {
                str4 = expeditedAccessUnavailableState.descriptionAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = expeditedAccessUnavailableState.assetId;
            }
            String str6 = str5;
            String str7 = str3;
            return expeditedAccessUnavailableState.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescriptionText() {
            return this.descriptionText;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final ExpeditedAccessUnavailableState copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable String descriptionText, @Nullable String descriptionAccessibility, @Nullable String assetId) {
            return new ExpeditedAccessUnavailableState(screenTitle, screenTitleAccessibility, descriptionText, descriptionAccessibility, assetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpeditedAccessUnavailableState)) {
                return false;
            }
            ExpeditedAccessUnavailableState expeditedAccessUnavailableState = (ExpeditedAccessUnavailableState) other;
            return Intrinsics.areEqual(this.screenTitle, expeditedAccessUnavailableState.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, expeditedAccessUnavailableState.screenTitleAccessibility) && Intrinsics.areEqual(this.descriptionText, expeditedAccessUnavailableState.descriptionText) && Intrinsics.areEqual(this.descriptionAccessibility, expeditedAccessUnavailableState.descriptionAccessibility) && Intrinsics.areEqual(this.assetId, expeditedAccessUnavailableState.assetId);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        public final String getDescriptionText() {
            return this.descriptionText;
        }

        @Nullable
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        public int hashCode() {
            String str = this.screenTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.screenTitleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.descriptionText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.assetId;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExpeditedAccessUnavailableState(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", descriptionText=" + this.descriptionText + ", descriptionAccessibility=" + this.descriptionAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$LegalDetails;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "title", "", "titleAccessibility", "legalCopy", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$LegalDetails$LegalParagraph;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getLegalCopy", "()Ljava/util/List;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LegalParagraph", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionCMSDynamicData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCMSDynamicData.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$LegalDetails\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1145:1\n1761#2,3:1146\n*S KotlinDebug\n*F\n+ 1 OrionCMSDynamicData.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$LegalDetails\n*L\n697#1:1146,3\n*E\n"})
    public static final /* data */ class LegalDetails implements MagicAccessDocumentValidation {

        @SerializedName("copy")
        @Nullable
        private final List<LegalParagraph> legalCopy;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$LegalDetails$LegalParagraph;", "", "heading", "", "headingAccessibility", "paragraph", "paragraphAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getHeadingAccessibility", "getParagraph", "getParagraphAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LegalParagraph {

            @Nullable
            private final String heading;

            @Nullable
            private final String headingAccessibility;

            @Nullable
            private final String paragraph;

            @Nullable
            private final String paragraphAccessibility;

            public LegalParagraph(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this.heading = str;
                this.headingAccessibility = str2;
                this.paragraph = str3;
                this.paragraphAccessibility = str4;
            }

            public static /* synthetic */ LegalParagraph copy$default(LegalParagraph legalParagraph, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = legalParagraph.heading;
                }
                if ((i & 2) != 0) {
                    str2 = legalParagraph.headingAccessibility;
                }
                if ((i & 4) != 0) {
                    str3 = legalParagraph.paragraph;
                }
                if ((i & 8) != 0) {
                    str4 = legalParagraph.paragraphAccessibility;
                }
                return legalParagraph.copy(str, str2, str3, str4);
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
            public final String getParagraph() {
                return this.paragraph;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getParagraphAccessibility() {
                return this.paragraphAccessibility;
            }

            @NotNull
            public final LegalParagraph copy(@Nullable String heading, @Nullable String headingAccessibility, @Nullable String paragraph, @Nullable String paragraphAccessibility) {
                return new LegalParagraph(heading, headingAccessibility, paragraph, paragraphAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LegalParagraph)) {
                    return false;
                }
                LegalParagraph legalParagraph = (LegalParagraph) other;
                return Intrinsics.areEqual(this.heading, legalParagraph.heading) && Intrinsics.areEqual(this.headingAccessibility, legalParagraph.headingAccessibility) && Intrinsics.areEqual(this.paragraph, legalParagraph.paragraph) && Intrinsics.areEqual(this.paragraphAccessibility, legalParagraph.paragraphAccessibility);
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
            public final String getParagraph() {
                return this.paragraph;
            }

            @Nullable
            public final String getParagraphAccessibility() {
                return this.paragraphAccessibility;
            }

            public int hashCode() {
                String str = this.heading;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.headingAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.paragraph;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.paragraphAccessibility;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "LegalParagraph(heading=" + this.heading + ", headingAccessibility=" + this.headingAccessibility + ", paragraph=" + this.paragraph + ", paragraphAccessibility=" + this.paragraphAccessibility + ")";
            }
        }

        public LegalDetails(@Nullable String str, @Nullable String str2, @Nullable List<LegalParagraph> list) {
            this.title = str;
            this.titleAccessibility = str2;
            this.legalCopy = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LegalDetails copy$default(LegalDetails legalDetails, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = legalDetails.title;
            }
            if ((i & 2) != 0) {
                str2 = legalDetails.titleAccessibility;
            }
            if ((i & 4) != 0) {
                list = legalDetails.legalCopy;
            }
            return legalDetails.copy(str, str2, list);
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
        public final List<LegalParagraph> component3() {
            return this.legalCopy;
        }

        @NotNull
        public final LegalDetails copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable List<LegalParagraph> legalCopy) {
            return new LegalDetails(title, titleAccessibility, legalCopy);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalDetails)) {
                return false;
            }
            LegalDetails legalDetails = (LegalDetails) other;
            return Intrinsics.areEqual(this.title, legalDetails.title) && Intrinsics.areEqual(this.titleAccessibility, legalDetails.titleAccessibility) && Intrinsics.areEqual(this.legalCopy, legalDetails.legalCopy);
        }

        @Nullable
        public final List<LegalParagraph> getLegalCopy() {
            return this.legalCopy;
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
            List<LegalParagraph> list = this.legalCopy;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public MagicAccessDocumentValidation.ValidationResult isValid() {
            List<LegalParagraph> list = this.legalCopy;
            if (list != null) {
                List<LegalParagraph> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        String paragraph = ((LegalParagraph) it.next()).getParagraph();
                        if (!(paragraph == null || paragraph.length() == 0)) {
                            return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
                        }
                    }
                }
            }
            return new MagicAccessDocumentValidation.ValidationResult.Failed("legalCopy");
        }

        @NotNull
        public String toString() {
            return "LegalDetails(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", legalCopy=" + this.legalCopy + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OfferNotAvailableError;", "", "title", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "ctaText", "ctaAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getCtaText", "getCtaAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OfferNotAvailableError {

        @Nullable
        private final String ctaAccessibility;

        @Nullable
        private final String ctaText;

        @Nullable
        private final String description;

        @Nullable
        private final String title;

        public OfferNotAvailableError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.title = str;
            this.description = str2;
            this.ctaText = str3;
            this.ctaAccessibility = str4;
        }

        public static /* synthetic */ OfferNotAvailableError copy$default(OfferNotAvailableError offerNotAvailableError, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = offerNotAvailableError.title;
            }
            if ((i & 2) != 0) {
                str2 = offerNotAvailableError.description;
            }
            if ((i & 4) != 0) {
                str3 = offerNotAvailableError.ctaText;
            }
            if ((i & 8) != 0) {
                str4 = offerNotAvailableError.ctaAccessibility;
            }
            return offerNotAvailableError.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCtaAccessibility() {
            return this.ctaAccessibility;
        }

        @NotNull
        public final OfferNotAvailableError copy(@Nullable String title, @Nullable String description, @Nullable String ctaText, @Nullable String ctaAccessibility) {
            return new OfferNotAvailableError(title, description, ctaText, ctaAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferNotAvailableError)) {
                return false;
            }
            OfferNotAvailableError offerNotAvailableError = (OfferNotAvailableError) other;
            return Intrinsics.areEqual(this.title, offerNotAvailableError.title) && Intrinsics.areEqual(this.description, offerNotAvailableError.description) && Intrinsics.areEqual(this.ctaText, offerNotAvailableError.ctaText) && Intrinsics.areEqual(this.ctaAccessibility, offerNotAvailableError.ctaAccessibility);
        }

        @Nullable
        public final String getCtaAccessibility() {
            return this.ctaAccessibility;
        }

        @Nullable
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.description;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ctaText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ctaAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OfferNotAvailableError(title=" + this.title + ", description=" + this.description + ", ctaText=" + this.ctaText + ", ctaAccessibility=" + this.ctaAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OtherOffersSection;", "", "loaderAccessibility", "", "sectionTitle", "sectionTitleAccessibility", "state", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OtherOffersSection$OtherOfferSectionState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getLoaderAccessibility", "()Ljava/lang/String;", "getSectionTitle", "getSectionTitleAccessibility", "getState", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "OtherOfferSectionState", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OtherOffersSection {

        @Nullable
        private final String loaderAccessibility;

        @Nullable
        private final String sectionTitle;

        @Nullable
        private final String sectionTitleAccessibility;

        @Nullable
        private final Map<String, OtherOfferSectionState> state;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$OtherOffersSection$OtherOfferSectionState;", "", "sectionTitleAccessibility", "", "assetId", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "link", "linkAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSectionTitleAccessibility", "()Ljava/lang/String;", "getAssetId", "getDescription", "getDescriptionAccessibility", "getLink", "getLinkAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OtherOfferSectionState {

            @Nullable
            private final String assetId;

            @Nullable
            private final String description;

            @Nullable
            private final String descriptionAccessibility;

            @Nullable
            private final String link;

            @Nullable
            private final String linkAccessibility;

            @Nullable
            private final String sectionTitleAccessibility;

            public OtherOfferSectionState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
                this.sectionTitleAccessibility = str;
                this.assetId = str2;
                this.description = str3;
                this.descriptionAccessibility = str4;
                this.link = str5;
                this.linkAccessibility = str6;
            }

            public static /* synthetic */ OtherOfferSectionState copy$default(OtherOfferSectionState otherOfferSectionState, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = otherOfferSectionState.sectionTitleAccessibility;
                }
                if ((i & 2) != 0) {
                    str2 = otherOfferSectionState.assetId;
                }
                if ((i & 4) != 0) {
                    str3 = otherOfferSectionState.description;
                }
                if ((i & 8) != 0) {
                    str4 = otherOfferSectionState.descriptionAccessibility;
                }
                if ((i & 16) != 0) {
                    str5 = otherOfferSectionState.link;
                }
                if ((i & 32) != 0) {
                    str6 = otherOfferSectionState.linkAccessibility;
                }
                String str7 = str5;
                String str8 = str6;
                return otherOfferSectionState.copy(str, str2, str3, str4, str7, str8);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSectionTitleAccessibility() {
                return this.sectionTitleAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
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
            public final String getLink() {
                return this.link;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getLinkAccessibility() {
                return this.linkAccessibility;
            }

            @NotNull
            public final OtherOfferSectionState copy(@Nullable String sectionTitleAccessibility, @Nullable String assetId, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String link, @Nullable String linkAccessibility) {
                return new OtherOfferSectionState(sectionTitleAccessibility, assetId, description, descriptionAccessibility, link, linkAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OtherOfferSectionState)) {
                    return false;
                }
                OtherOfferSectionState otherOfferSectionState = (OtherOfferSectionState) other;
                return Intrinsics.areEqual(this.sectionTitleAccessibility, otherOfferSectionState.sectionTitleAccessibility) && Intrinsics.areEqual(this.assetId, otherOfferSectionState.assetId) && Intrinsics.areEqual(this.description, otherOfferSectionState.description) && Intrinsics.areEqual(this.descriptionAccessibility, otherOfferSectionState.descriptionAccessibility) && Intrinsics.areEqual(this.link, otherOfferSectionState.link) && Intrinsics.areEqual(this.linkAccessibility, otherOfferSectionState.linkAccessibility);
            }

            @Nullable
            public final String getAssetId() {
                return this.assetId;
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
            public final String getLink() {
                return this.link;
            }

            @Nullable
            public final String getLinkAccessibility() {
                return this.linkAccessibility;
            }

            @Nullable
            public final String getSectionTitleAccessibility() {
                return this.sectionTitleAccessibility;
            }

            public int hashCode() {
                String str = this.sectionTitleAccessibility;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.assetId;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.description;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.descriptionAccessibility;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.link;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.linkAccessibility;
                return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OtherOfferSectionState(sectionTitleAccessibility=" + this.sectionTitleAccessibility + ", assetId=" + this.assetId + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", link=" + this.link + ", linkAccessibility=" + this.linkAccessibility + ")";
            }
        }

        public OtherOffersSection(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, OtherOfferSectionState> map) {
            this.loaderAccessibility = str;
            this.sectionTitle = str2;
            this.sectionTitleAccessibility = str3;
            this.state = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OtherOffersSection copy$default(OtherOffersSection otherOffersSection, String str, String str2, String str3, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = otherOffersSection.loaderAccessibility;
            }
            if ((i & 2) != 0) {
                str2 = otherOffersSection.sectionTitle;
            }
            if ((i & 4) != 0) {
                str3 = otherOffersSection.sectionTitleAccessibility;
            }
            if ((i & 8) != 0) {
                map = otherOffersSection.state;
            }
            return otherOffersSection.copy(str, str2, str3, map);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLoaderAccessibility() {
            return this.loaderAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSectionTitle() {
            return this.sectionTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSectionTitleAccessibility() {
            return this.sectionTitleAccessibility;
        }

        @Nullable
        public final Map<String, OtherOfferSectionState> component4() {
            return this.state;
        }

        @NotNull
        public final OtherOffersSection copy(@Nullable String loaderAccessibility, @Nullable String sectionTitle, @Nullable String sectionTitleAccessibility, @Nullable Map<String, OtherOfferSectionState> state) {
            return new OtherOffersSection(loaderAccessibility, sectionTitle, sectionTitleAccessibility, state);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OtherOffersSection)) {
                return false;
            }
            OtherOffersSection otherOffersSection = (OtherOffersSection) other;
            return Intrinsics.areEqual(this.loaderAccessibility, otherOffersSection.loaderAccessibility) && Intrinsics.areEqual(this.sectionTitle, otherOffersSection.sectionTitle) && Intrinsics.areEqual(this.sectionTitleAccessibility, otherOffersSection.sectionTitleAccessibility) && Intrinsics.areEqual(this.state, otherOffersSection.state);
        }

        @Nullable
        public final String getLoaderAccessibility() {
            return this.loaderAccessibility;
        }

        @Nullable
        public final String getSectionTitle() {
            return this.sectionTitle;
        }

        @Nullable
        public final String getSectionTitleAccessibility() {
            return this.sectionTitleAccessibility;
        }

        @Nullable
        public final Map<String, OtherOfferSectionState> getState() {
            return this.state;
        }

        public int hashCode() {
            String str = this.loaderAccessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.sectionTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.sectionTitleAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Map<String, OtherOfferSectionState> map = this.state;
            return iHashCode3 + (map != null ? map.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OtherOffersSection(loaderAccessibility=" + this.loaderAccessibility + ", sectionTitle=" + this.sectionTitle + ", sectionTitleAccessibility=" + this.sectionTitleAccessibility + ", state=" + this.state + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$PartyIneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "descriptionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDescriptionAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartyIneligibleReason {

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        public PartyIneligibleReason(@Nullable String str, @Nullable String str2) {
            this.description = str;
            this.descriptionAccessibility = str2;
        }

        public static /* synthetic */ PartyIneligibleReason copy$default(PartyIneligibleReason partyIneligibleReason, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = partyIneligibleReason.description;
            }
            if ((i & 2) != 0) {
                str2 = partyIneligibleReason.descriptionAccessibility;
            }
            return partyIneligibleReason.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @NotNull
        public final PartyIneligibleReason copy(@Nullable String description, @Nullable String descriptionAccessibility) {
            return new PartyIneligibleReason(description, descriptionAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartyIneligibleReason)) {
                return false;
            }
            PartyIneligibleReason partyIneligibleReason = (PartyIneligibleReason) other;
            return Intrinsics.areEqual(this.description, partyIneligibleReason.description) && Intrinsics.areEqual(this.descriptionAccessibility, partyIneligibleReason.descriptionAccessibility);
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        public int hashCode() {
            String str = this.description;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.descriptionAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PartyIneligibleReason(description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$SoldOutState;", "", "screenTitle", "", "screenTitleAccessibility", "descriptionText", "descriptionTextAccessibility", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getDescriptionText", "getDescriptionTextAccessibility", "getAssetId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SoldOutState {

        @Nullable
        private final String assetId;

        @Nullable
        private final String descriptionText;

        @Nullable
        private final String descriptionTextAccessibility;

        @Nullable
        private final String screenTitle;

        @Nullable
        private final String screenTitleAccessibility;

        public SoldOutState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.screenTitle = str;
            this.screenTitleAccessibility = str2;
            this.descriptionText = str3;
            this.descriptionTextAccessibility = str4;
            this.assetId = str5;
        }

        public static /* synthetic */ SoldOutState copy$default(SoldOutState soldOutState, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = soldOutState.screenTitle;
            }
            if ((i & 2) != 0) {
                str2 = soldOutState.screenTitleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = soldOutState.descriptionText;
            }
            if ((i & 8) != 0) {
                str4 = soldOutState.descriptionTextAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = soldOutState.assetId;
            }
            String str6 = str5;
            String str7 = str3;
            return soldOutState.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescriptionText() {
            return this.descriptionText;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescriptionTextAccessibility() {
            return this.descriptionTextAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final SoldOutState copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable String descriptionText, @Nullable String descriptionTextAccessibility, @Nullable String assetId) {
            return new SoldOutState(screenTitle, screenTitleAccessibility, descriptionText, descriptionTextAccessibility, assetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SoldOutState)) {
                return false;
            }
            SoldOutState soldOutState = (SoldOutState) other;
            return Intrinsics.areEqual(this.screenTitle, soldOutState.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, soldOutState.screenTitleAccessibility) && Intrinsics.areEqual(this.descriptionText, soldOutState.descriptionText) && Intrinsics.areEqual(this.descriptionTextAccessibility, soldOutState.descriptionTextAccessibility) && Intrinsics.areEqual(this.assetId, soldOutState.assetId);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getDescriptionText() {
            return this.descriptionText;
        }

        @Nullable
        public final String getDescriptionTextAccessibility() {
            return this.descriptionTextAccessibility;
        }

        @Nullable
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        public int hashCode() {
            String str = this.screenTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.screenTitleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.descriptionText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionTextAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.assetId;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SoldOutState(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", descriptionText=" + this.descriptionText + ", descriptionTextAccessibility=" + this.descriptionTextAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    public ReviewOrder(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable OrionCmsTextWithIcon orionCmsTextWithIcon, @Nullable OrionCmsTextWithIcon orionCmsTextWithIcon2, @Nullable SoldOutState soldOutState, @Nullable ImportantDetails importantDetails, @Nullable String str18, @Nullable String str19, @Nullable Map<String, OrionCmsTextWithIcon> map, @Nullable OtherOffersSection otherOffersSection, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable OfferNotAvailableError offerNotAvailableError, @Nullable OrionCmsTextWithIcon orionCmsTextWithIcon3, @Nullable ExpeditedAccessUnavailableState expeditedAccessUnavailableState, @Nullable ErrorBanners errorBanners, @Nullable Map<String, PartyIneligibleReason> map2) {
        this.screenTitle = str;
        this.screenTitleAccessibility = str2;
        this.productTypeSectionTitle = str3;
        this.productTypeSectionTitleAccessibility = str4;
        this.individualLightningLaneProductTitle = str5;
        this.individualLightningLaneProductTitleAccessibility = str6;
        this.geniePlusPurchaseProductTitle = str7;
        this.geniePlusPurchaseProductTitleAccessibility = str8;
        this.geniePlusLightningLaneProductTitle = str9;
        this.geniePlusLightningLaneProductTitleAccessibility = str10;
        this.heightRequirementAccessibility = str11;
        this.validDateLabel = str12;
        this.pricePerGuest = str13;
        this.totalPriceAccessibility = str14;
        this.flexProductTypeText = str15;
        this.arriveBetweenLabel = str16;
        this.arriveBetweenLabelAccessibility = str17;
        this.flexBookingAfterPurchaseMessage = orionCmsTextWithIcon;
        this.ineligibleForBookingMessage = orionCmsTextWithIcon2;
        this.soldOutError = soldOutState;
        this.importantDetails = importantDetails;
        this.offerTimeLabel = str18;
        this.offerTimeLabelAccessibility = str19;
        this.offerTimeState = map;
        this.otherOffersSection = otherOffersSection;
        this.otherBookedOffersSection = str20;
        this.otherBookedOffersSectionAccessibilityText = str21;
        this.partySectionTitle = str22;
        this.partySectionTitleAccessibility = str23;
        this.legalDisclaimerText = str24;
        this.legalDisclaimerTextAccessibility = str25;
        this.continueBtnCta = str26;
        this.continueBtnCtaAccessibility = str27;
        this.offerNotAvailableError = offerNotAvailableError;
        this.failedToLoadAnythingError = orionCmsTextWithIcon3;
        this.expeditedAccessUnavailableError = expeditedAccessUnavailableState;
        this.errorBanners = errorBanners;
        this.ineligibleReasons = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReviewOrder copy$default(ReviewOrder reviewOrder, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, OrionCmsTextWithIcon orionCmsTextWithIcon, OrionCmsTextWithIcon orionCmsTextWithIcon2, SoldOutState soldOutState, ImportantDetails importantDetails, String str18, String str19, Map map, OtherOffersSection otherOffersSection, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, OfferNotAvailableError offerNotAvailableError, OrionCmsTextWithIcon orionCmsTextWithIcon3, ExpeditedAccessUnavailableState expeditedAccessUnavailableState, ErrorBanners errorBanners, Map map2, int i, int i2, Object obj) {
        Map map3;
        ErrorBanners errorBanners2;
        String str28 = (i & 1) != 0 ? reviewOrder.screenTitle : str;
        String str29 = (i & 2) != 0 ? reviewOrder.screenTitleAccessibility : str2;
        String str30 = (i & 4) != 0 ? reviewOrder.productTypeSectionTitle : str3;
        String str31 = (i & 8) != 0 ? reviewOrder.productTypeSectionTitleAccessibility : str4;
        String str32 = (i & 16) != 0 ? reviewOrder.individualLightningLaneProductTitle : str5;
        String str33 = (i & 32) != 0 ? reviewOrder.individualLightningLaneProductTitleAccessibility : str6;
        String str34 = (i & 64) != 0 ? reviewOrder.geniePlusPurchaseProductTitle : str7;
        String str35 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? reviewOrder.geniePlusPurchaseProductTitleAccessibility : str8;
        String str36 = (i & 256) != 0 ? reviewOrder.geniePlusLightningLaneProductTitle : str9;
        String str37 = (i & 512) != 0 ? reviewOrder.geniePlusLightningLaneProductTitleAccessibility : str10;
        String str38 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? reviewOrder.heightRequirementAccessibility : str11;
        String str39 = (i & 2048) != 0 ? reviewOrder.validDateLabel : str12;
        String str40 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? reviewOrder.pricePerGuest : str13;
        String str41 = (i & 8192) != 0 ? reviewOrder.totalPriceAccessibility : str14;
        String str42 = str28;
        String str43 = (i & 16384) != 0 ? reviewOrder.flexProductTypeText : str15;
        String str44 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? reviewOrder.arriveBetweenLabel : str16;
        String str45 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? reviewOrder.arriveBetweenLabelAccessibility : str17;
        OrionCmsTextWithIcon orionCmsTextWithIcon4 = (i & 131072) != 0 ? reviewOrder.flexBookingAfterPurchaseMessage : orionCmsTextWithIcon;
        OrionCmsTextWithIcon orionCmsTextWithIcon5 = (i & 262144) != 0 ? reviewOrder.ineligibleForBookingMessage : orionCmsTextWithIcon2;
        SoldOutState soldOutState2 = (i & 524288) != 0 ? reviewOrder.soldOutError : soldOutState;
        ImportantDetails importantDetails2 = (i & 1048576) != 0 ? reviewOrder.importantDetails : importantDetails;
        String str46 = (i & 2097152) != 0 ? reviewOrder.offerTimeLabel : str18;
        String str47 = (i & 4194304) != 0 ? reviewOrder.offerTimeLabelAccessibility : str19;
        Map map4 = (i & 8388608) != 0 ? reviewOrder.offerTimeState : map;
        OtherOffersSection otherOffersSection2 = (i & 16777216) != 0 ? reviewOrder.otherOffersSection : otherOffersSection;
        String str48 = (i & 33554432) != 0 ? reviewOrder.otherBookedOffersSection : str20;
        String str49 = (i & 67108864) != 0 ? reviewOrder.otherBookedOffersSectionAccessibilityText : str21;
        String str50 = (i & 134217728) != 0 ? reviewOrder.partySectionTitle : str22;
        String str51 = (i & 268435456) != 0 ? reviewOrder.partySectionTitleAccessibility : str23;
        String str52 = (i & 536870912) != 0 ? reviewOrder.legalDisclaimerText : str24;
        String str53 = (i & 1073741824) != 0 ? reviewOrder.legalDisclaimerTextAccessibility : str25;
        String str54 = (i & Integer.MIN_VALUE) != 0 ? reviewOrder.continueBtnCta : str26;
        String str55 = (i2 & 1) != 0 ? reviewOrder.continueBtnCtaAccessibility : str27;
        OfferNotAvailableError offerNotAvailableError2 = (i2 & 2) != 0 ? reviewOrder.offerNotAvailableError : offerNotAvailableError;
        OrionCmsTextWithIcon orionCmsTextWithIcon6 = (i2 & 4) != 0 ? reviewOrder.failedToLoadAnythingError : orionCmsTextWithIcon3;
        ExpeditedAccessUnavailableState expeditedAccessUnavailableState2 = (i2 & 8) != 0 ? reviewOrder.expeditedAccessUnavailableError : expeditedAccessUnavailableState;
        ErrorBanners errorBanners3 = (i2 & 16) != 0 ? reviewOrder.errorBanners : errorBanners;
        if ((i2 & 32) != 0) {
            errorBanners2 = errorBanners3;
            map3 = reviewOrder.ineligibleReasons;
        } else {
            map3 = map2;
            errorBanners2 = errorBanners3;
        }
        return reviewOrder.copy(str42, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str43, str44, str45, orionCmsTextWithIcon4, orionCmsTextWithIcon5, soldOutState2, importantDetails2, str46, str47, map4, otherOffersSection2, str48, str49, str50, str51, str52, str53, str54, str55, offerNotAvailableError2, orionCmsTextWithIcon6, expeditedAccessUnavailableState2, errorBanners2, map3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGeniePlusLightningLaneProductTitleAccessibility() {
        return this.geniePlusLightningLaneProductTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getValidDateLabel() {
        return this.validDateLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPricePerGuest() {
        return this.pricePerGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTotalPriceAccessibility() {
        return this.totalPriceAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getFlexProductTypeText() {
        return this.flexProductTypeText;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getArriveBetweenLabel() {
        return this.arriveBetweenLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getArriveBetweenLabelAccessibility() {
        return this.arriveBetweenLabelAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final OrionCmsTextWithIcon getFlexBookingAfterPurchaseMessage() {
        return this.flexBookingAfterPurchaseMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final OrionCmsTextWithIcon getIneligibleForBookingMessage() {
        return this.ineligibleForBookingMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final SoldOutState getSoldOutError() {
        return this.soldOutError;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final ImportantDetails getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getOfferTimeLabelAccessibility() {
        return this.offerTimeLabelAccessibility;
    }

    @Nullable
    public final Map<String, OrionCmsTextWithIcon> component24() {
        return this.offerTimeState;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final OtherOffersSection getOtherOffersSection() {
        return this.otherOffersSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getOtherBookedOffersSection() {
        return this.otherBookedOffersSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getOtherBookedOffersSectionAccessibilityText() {
        return this.otherBookedOffersSectionAccessibilityText;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getPartySectionTitleAccessibility() {
        return this.partySectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductTypeSectionTitle() {
        return this.productTypeSectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getLegalDisclaimerText() {
        return this.legalDisclaimerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getLegalDisclaimerTextAccessibility() {
        return this.legalDisclaimerTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getContinueBtnCta() {
        return this.continueBtnCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getContinueBtnCtaAccessibility() {
        return this.continueBtnCtaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final OfferNotAvailableError getOfferNotAvailableError() {
        return this.offerNotAvailableError;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final OrionCmsTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final ExpeditedAccessUnavailableState getExpeditedAccessUnavailableError() {
        return this.expeditedAccessUnavailableError;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final Map<String, PartyIneligibleReason> component38() {
        return this.ineligibleReasons;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductTypeSectionTitleAccessibility() {
        return this.productTypeSectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIndividualLightningLaneProductTitle() {
        return this.individualLightningLaneProductTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIndividualLightningLaneProductTitleAccessibility() {
        return this.individualLightningLaneProductTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGeniePlusPurchaseProductTitle() {
        return this.geniePlusPurchaseProductTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGeniePlusPurchaseProductTitleAccessibility() {
        return this.geniePlusPurchaseProductTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGeniePlusLightningLaneProductTitle() {
        return this.geniePlusLightningLaneProductTitle;
    }

    @NotNull
    public final ReviewOrder copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable String productTypeSectionTitle, @Nullable String productTypeSectionTitleAccessibility, @Nullable String individualLightningLaneProductTitle, @Nullable String individualLightningLaneProductTitleAccessibility, @Nullable String geniePlusPurchaseProductTitle, @Nullable String geniePlusPurchaseProductTitleAccessibility, @Nullable String geniePlusLightningLaneProductTitle, @Nullable String geniePlusLightningLaneProductTitleAccessibility, @Nullable String heightRequirementAccessibility, @Nullable String validDateLabel, @Nullable String pricePerGuest, @Nullable String totalPriceAccessibility, @Nullable String flexProductTypeText, @Nullable String arriveBetweenLabel, @Nullable String arriveBetweenLabelAccessibility, @Nullable OrionCmsTextWithIcon flexBookingAfterPurchaseMessage, @Nullable OrionCmsTextWithIcon ineligibleForBookingMessage, @Nullable SoldOutState soldOutError, @Nullable ImportantDetails importantDetails, @Nullable String offerTimeLabel, @Nullable String offerTimeLabelAccessibility, @Nullable Map<String, OrionCmsTextWithIcon> offerTimeState, @Nullable OtherOffersSection otherOffersSection, @Nullable String otherBookedOffersSection, @Nullable String otherBookedOffersSectionAccessibilityText, @Nullable String partySectionTitle, @Nullable String partySectionTitleAccessibility, @Nullable String legalDisclaimerText, @Nullable String legalDisclaimerTextAccessibility, @Nullable String continueBtnCta, @Nullable String continueBtnCtaAccessibility, @Nullable OfferNotAvailableError offerNotAvailableError, @Nullable OrionCmsTextWithIcon failedToLoadAnythingError, @Nullable ExpeditedAccessUnavailableState expeditedAccessUnavailableError, @Nullable ErrorBanners errorBanners, @Nullable Map<String, PartyIneligibleReason> ineligibleReasons) {
        return new ReviewOrder(screenTitle, screenTitleAccessibility, productTypeSectionTitle, productTypeSectionTitleAccessibility, individualLightningLaneProductTitle, individualLightningLaneProductTitleAccessibility, geniePlusPurchaseProductTitle, geniePlusPurchaseProductTitleAccessibility, geniePlusLightningLaneProductTitle, geniePlusLightningLaneProductTitleAccessibility, heightRequirementAccessibility, validDateLabel, pricePerGuest, totalPriceAccessibility, flexProductTypeText, arriveBetweenLabel, arriveBetweenLabelAccessibility, flexBookingAfterPurchaseMessage, ineligibleForBookingMessage, soldOutError, importantDetails, offerTimeLabel, offerTimeLabelAccessibility, offerTimeState, otherOffersSection, otherBookedOffersSection, otherBookedOffersSectionAccessibilityText, partySectionTitle, partySectionTitleAccessibility, legalDisclaimerText, legalDisclaimerTextAccessibility, continueBtnCta, continueBtnCtaAccessibility, offerNotAvailableError, failedToLoadAnythingError, expeditedAccessUnavailableError, errorBanners, ineligibleReasons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewOrder)) {
            return false;
        }
        ReviewOrder reviewOrder = (ReviewOrder) other;
        return Intrinsics.areEqual(this.screenTitle, reviewOrder.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, reviewOrder.screenTitleAccessibility) && Intrinsics.areEqual(this.productTypeSectionTitle, reviewOrder.productTypeSectionTitle) && Intrinsics.areEqual(this.productTypeSectionTitleAccessibility, reviewOrder.productTypeSectionTitleAccessibility) && Intrinsics.areEqual(this.individualLightningLaneProductTitle, reviewOrder.individualLightningLaneProductTitle) && Intrinsics.areEqual(this.individualLightningLaneProductTitleAccessibility, reviewOrder.individualLightningLaneProductTitleAccessibility) && Intrinsics.areEqual(this.geniePlusPurchaseProductTitle, reviewOrder.geniePlusPurchaseProductTitle) && Intrinsics.areEqual(this.geniePlusPurchaseProductTitleAccessibility, reviewOrder.geniePlusPurchaseProductTitleAccessibility) && Intrinsics.areEqual(this.geniePlusLightningLaneProductTitle, reviewOrder.geniePlusLightningLaneProductTitle) && Intrinsics.areEqual(this.geniePlusLightningLaneProductTitleAccessibility, reviewOrder.geniePlusLightningLaneProductTitleAccessibility) && Intrinsics.areEqual(this.heightRequirementAccessibility, reviewOrder.heightRequirementAccessibility) && Intrinsics.areEqual(this.validDateLabel, reviewOrder.validDateLabel) && Intrinsics.areEqual(this.pricePerGuest, reviewOrder.pricePerGuest) && Intrinsics.areEqual(this.totalPriceAccessibility, reviewOrder.totalPriceAccessibility) && Intrinsics.areEqual(this.flexProductTypeText, reviewOrder.flexProductTypeText) && Intrinsics.areEqual(this.arriveBetweenLabel, reviewOrder.arriveBetweenLabel) && Intrinsics.areEqual(this.arriveBetweenLabelAccessibility, reviewOrder.arriveBetweenLabelAccessibility) && Intrinsics.areEqual(this.flexBookingAfterPurchaseMessage, reviewOrder.flexBookingAfterPurchaseMessage) && Intrinsics.areEqual(this.ineligibleForBookingMessage, reviewOrder.ineligibleForBookingMessage) && Intrinsics.areEqual(this.soldOutError, reviewOrder.soldOutError) && Intrinsics.areEqual(this.importantDetails, reviewOrder.importantDetails) && Intrinsics.areEqual(this.offerTimeLabel, reviewOrder.offerTimeLabel) && Intrinsics.areEqual(this.offerTimeLabelAccessibility, reviewOrder.offerTimeLabelAccessibility) && Intrinsics.areEqual(this.offerTimeState, reviewOrder.offerTimeState) && Intrinsics.areEqual(this.otherOffersSection, reviewOrder.otherOffersSection) && Intrinsics.areEqual(this.otherBookedOffersSection, reviewOrder.otherBookedOffersSection) && Intrinsics.areEqual(this.otherBookedOffersSectionAccessibilityText, reviewOrder.otherBookedOffersSectionAccessibilityText) && Intrinsics.areEqual(this.partySectionTitle, reviewOrder.partySectionTitle) && Intrinsics.areEqual(this.partySectionTitleAccessibility, reviewOrder.partySectionTitleAccessibility) && Intrinsics.areEqual(this.legalDisclaimerText, reviewOrder.legalDisclaimerText) && Intrinsics.areEqual(this.legalDisclaimerTextAccessibility, reviewOrder.legalDisclaimerTextAccessibility) && Intrinsics.areEqual(this.continueBtnCta, reviewOrder.continueBtnCta) && Intrinsics.areEqual(this.continueBtnCtaAccessibility, reviewOrder.continueBtnCtaAccessibility) && Intrinsics.areEqual(this.offerNotAvailableError, reviewOrder.offerNotAvailableError) && Intrinsics.areEqual(this.failedToLoadAnythingError, reviewOrder.failedToLoadAnythingError) && Intrinsics.areEqual(this.expeditedAccessUnavailableError, reviewOrder.expeditedAccessUnavailableError) && Intrinsics.areEqual(this.errorBanners, reviewOrder.errorBanners) && Intrinsics.areEqual(this.ineligibleReasons, reviewOrder.ineligibleReasons);
    }

    @Nullable
    public final String getArriveBetweenLabel() {
        return this.arriveBetweenLabel;
    }

    @Nullable
    public final String getArriveBetweenLabelAccessibility() {
        return this.arriveBetweenLabelAccessibility;
    }

    @Nullable
    public final String getContinueBtnCta() {
        return this.continueBtnCta;
    }

    @Nullable
    public final String getContinueBtnCtaAccessibility() {
        return this.continueBtnCtaAccessibility;
    }

    @Nullable
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final ExpeditedAccessUnavailableState getExpeditedAccessUnavailableError() {
        return this.expeditedAccessUnavailableError;
    }

    @Nullable
    public final OrionCmsTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @Nullable
    public final OrionCmsTextWithIcon getFlexBookingAfterPurchaseMessage() {
        return this.flexBookingAfterPurchaseMessage;
    }

    @Nullable
    public final String getFlexProductTypeText() {
        return this.flexProductTypeText;
    }

    @Nullable
    public final String getGeniePlusLightningLaneProductTitle() {
        return this.geniePlusLightningLaneProductTitle;
    }

    @Nullable
    public final String getGeniePlusLightningLaneProductTitleAccessibility() {
        return this.geniePlusLightningLaneProductTitleAccessibility;
    }

    @Nullable
    public final String getGeniePlusPurchaseProductTitle() {
        return this.geniePlusPurchaseProductTitle;
    }

    @Nullable
    public final String getGeniePlusPurchaseProductTitleAccessibility() {
        return this.geniePlusPurchaseProductTitleAccessibility;
    }

    @Nullable
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    public final ImportantDetails getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    public final String getIndividualLightningLaneProductTitle() {
        return this.individualLightningLaneProductTitle;
    }

    @Nullable
    public final String getIndividualLightningLaneProductTitleAccessibility() {
        return this.individualLightningLaneProductTitleAccessibility;
    }

    @Nullable
    public final OrionCmsTextWithIcon getIneligibleForBookingMessage() {
        return this.ineligibleForBookingMessage;
    }

    @Nullable
    public final Map<String, PartyIneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @Nullable
    public final String getLegalDisclaimerText() {
        return this.legalDisclaimerText;
    }

    @Nullable
    public final String getLegalDisclaimerTextAccessibility() {
        return this.legalDisclaimerTextAccessibility;
    }

    @Nullable
    public final OfferNotAvailableError getOfferNotAvailableError() {
        return this.offerNotAvailableError;
    }

    @Nullable
    public final String getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    @Nullable
    public final String getOfferTimeLabelAccessibility() {
        return this.offerTimeLabelAccessibility;
    }

    @Nullable
    public final Map<String, OrionCmsTextWithIcon> getOfferTimeState() {
        return this.offerTimeState;
    }

    @Nullable
    public final String getOtherBookedOffersSection() {
        return this.otherBookedOffersSection;
    }

    @Nullable
    public final String getOtherBookedOffersSectionAccessibilityText() {
        return this.otherBookedOffersSectionAccessibilityText;
    }

    @Nullable
    public final OtherOffersSection getOtherOffersSection() {
        return this.otherOffersSection;
    }

    @Nullable
    public final String getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @Nullable
    public final String getPartySectionTitleAccessibility() {
        return this.partySectionTitleAccessibility;
    }

    @Nullable
    public final String getPricePerGuest() {
        return this.pricePerGuest;
    }

    @Nullable
    public final String getProductTypeSectionTitle() {
        return this.productTypeSectionTitle;
    }

    @Nullable
    public final String getProductTypeSectionTitleAccessibility() {
        return this.productTypeSectionTitleAccessibility;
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
    public final SoldOutState getSoldOutError() {
        return this.soldOutError;
    }

    @Nullable
    public final String getTotalPriceAccessibility() {
        return this.totalPriceAccessibility;
    }

    @Nullable
    public final String getValidDateLabel() {
        return this.validDateLabel;
    }

    public int hashCode() {
        String str = this.screenTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productTypeSectionTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productTypeSectionTitleAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.individualLightningLaneProductTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.individualLightningLaneProductTitleAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.geniePlusPurchaseProductTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.geniePlusPurchaseProductTitleAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.geniePlusLightningLaneProductTitle;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.geniePlusLightningLaneProductTitleAccessibility;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.heightRequirementAccessibility;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.validDateLabel;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.pricePerGuest;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.totalPriceAccessibility;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.flexProductTypeText;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.arriveBetweenLabel;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.arriveBetweenLabelAccessibility;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        OrionCmsTextWithIcon orionCmsTextWithIcon = this.flexBookingAfterPurchaseMessage;
        int iHashCode18 = (iHashCode17 + (orionCmsTextWithIcon == null ? 0 : orionCmsTextWithIcon.hashCode())) * 31;
        OrionCmsTextWithIcon orionCmsTextWithIcon2 = this.ineligibleForBookingMessage;
        int iHashCode19 = (iHashCode18 + (orionCmsTextWithIcon2 == null ? 0 : orionCmsTextWithIcon2.hashCode())) * 31;
        SoldOutState soldOutState = this.soldOutError;
        int iHashCode20 = (iHashCode19 + (soldOutState == null ? 0 : soldOutState.hashCode())) * 31;
        ImportantDetails importantDetails = this.importantDetails;
        int iHashCode21 = (iHashCode20 + (importantDetails == null ? 0 : importantDetails.hashCode())) * 31;
        String str18 = this.offerTimeLabel;
        int iHashCode22 = (iHashCode21 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.offerTimeLabelAccessibility;
        int iHashCode23 = (iHashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Map<String, OrionCmsTextWithIcon> map = this.offerTimeState;
        int iHashCode24 = (iHashCode23 + (map == null ? 0 : map.hashCode())) * 31;
        OtherOffersSection otherOffersSection = this.otherOffersSection;
        int iHashCode25 = (iHashCode24 + (otherOffersSection == null ? 0 : otherOffersSection.hashCode())) * 31;
        String str20 = this.otherBookedOffersSection;
        int iHashCode26 = (iHashCode25 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.otherBookedOffersSectionAccessibilityText;
        int iHashCode27 = (iHashCode26 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.partySectionTitle;
        int iHashCode28 = (iHashCode27 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.partySectionTitleAccessibility;
        int iHashCode29 = (iHashCode28 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.legalDisclaimerText;
        int iHashCode30 = (iHashCode29 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.legalDisclaimerTextAccessibility;
        int iHashCode31 = (iHashCode30 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.continueBtnCta;
        int iHashCode32 = (iHashCode31 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.continueBtnCtaAccessibility;
        int iHashCode33 = (iHashCode32 + (str27 == null ? 0 : str27.hashCode())) * 31;
        OfferNotAvailableError offerNotAvailableError = this.offerNotAvailableError;
        int iHashCode34 = (iHashCode33 + (offerNotAvailableError == null ? 0 : offerNotAvailableError.hashCode())) * 31;
        OrionCmsTextWithIcon orionCmsTextWithIcon3 = this.failedToLoadAnythingError;
        int iHashCode35 = (iHashCode34 + (orionCmsTextWithIcon3 == null ? 0 : orionCmsTextWithIcon3.hashCode())) * 31;
        ExpeditedAccessUnavailableState expeditedAccessUnavailableState = this.expeditedAccessUnavailableError;
        int iHashCode36 = (iHashCode35 + (expeditedAccessUnavailableState == null ? 0 : expeditedAccessUnavailableState.hashCode())) * 31;
        ErrorBanners errorBanners = this.errorBanners;
        int iHashCode37 = (iHashCode36 + (errorBanners == null ? 0 : errorBanners.hashCode())) * 31;
        Map<String, PartyIneligibleReason> map2 = this.ineligibleReasons;
        return iHashCode37 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String text;
        String str = this.legalDisclaimerText;
        MagicAccessDocumentValidation.ValidationResult.Successful failed = (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("legalDisclaimerText") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
        ImportantDetails importantDetails = this.importantDetails;
        return failed.plus((importantDetails == null || (text = importantDetails.getText()) == null || text.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("importantDetails") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE);
    }

    @NotNull
    public String toString() {
        return "ReviewOrder(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", productTypeSectionTitle=" + this.productTypeSectionTitle + ", productTypeSectionTitleAccessibility=" + this.productTypeSectionTitleAccessibility + ", individualLightningLaneProductTitle=" + this.individualLightningLaneProductTitle + ", individualLightningLaneProductTitleAccessibility=" + this.individualLightningLaneProductTitleAccessibility + ", geniePlusPurchaseProductTitle=" + this.geniePlusPurchaseProductTitle + ", geniePlusPurchaseProductTitleAccessibility=" + this.geniePlusPurchaseProductTitleAccessibility + ", geniePlusLightningLaneProductTitle=" + this.geniePlusLightningLaneProductTitle + ", geniePlusLightningLaneProductTitleAccessibility=" + this.geniePlusLightningLaneProductTitleAccessibility + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", validDateLabel=" + this.validDateLabel + ", pricePerGuest=" + this.pricePerGuest + ", totalPriceAccessibility=" + this.totalPriceAccessibility + ", flexProductTypeText=" + this.flexProductTypeText + ", arriveBetweenLabel=" + this.arriveBetweenLabel + ", arriveBetweenLabelAccessibility=" + this.arriveBetweenLabelAccessibility + ", flexBookingAfterPurchaseMessage=" + this.flexBookingAfterPurchaseMessage + ", ineligibleForBookingMessage=" + this.ineligibleForBookingMessage + ", soldOutError=" + this.soldOutError + ", importantDetails=" + this.importantDetails + ", offerTimeLabel=" + this.offerTimeLabel + ", offerTimeLabelAccessibility=" + this.offerTimeLabelAccessibility + ", offerTimeState=" + this.offerTimeState + ", otherOffersSection=" + this.otherOffersSection + ", otherBookedOffersSection=" + this.otherBookedOffersSection + ", otherBookedOffersSectionAccessibilityText=" + this.otherBookedOffersSectionAccessibilityText + ", partySectionTitle=" + this.partySectionTitle + ", partySectionTitleAccessibility=" + this.partySectionTitleAccessibility + ", legalDisclaimerText=" + this.legalDisclaimerText + ", legalDisclaimerTextAccessibility=" + this.legalDisclaimerTextAccessibility + ", continueBtnCta=" + this.continueBtnCta + ", continueBtnCtaAccessibility=" + this.continueBtnCtaAccessibility + ", offerNotAvailableError=" + this.offerNotAvailableError + ", failedToLoadAnythingError=" + this.failedToLoadAnythingError + ", expeditedAccessUnavailableError=" + this.expeditedAccessUnavailableError + ", errorBanners=" + this.errorBanners + ", ineligibleReasons=" + this.ineligibleReasons + ")";
    }
}
