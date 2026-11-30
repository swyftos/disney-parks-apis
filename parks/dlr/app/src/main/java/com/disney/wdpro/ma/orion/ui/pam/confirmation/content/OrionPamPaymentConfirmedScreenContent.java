package com.disney.wdpro.ma.orion.ui.pam.confirmation.content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.AssetsRawData;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedScreenContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.opp.dine.data.services.order.VnConstants;
import com.disney.wdpro.opp.dine.data.services.payment.model.FraudOrderInfo;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Map;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u0092\u00012\u00020\u0001:\u0004\u0091\u0001\u0092\u0001B«\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u001f\u0012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u001f\u0012\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u001f\u0012\b\b\u0002\u0010#\u001a\u00020\u0018\u0012\b\b\u0002\u0010$\u001a\u00020\u0018\u0012\b\b\u0002\u0010%\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'J\u000e\u0010,\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u0018J\u000e\u0010-\u001a\u00020\u00032\u0006\u0010L\u001a\u00020\u0018J\u000e\u0010.\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0018J\u000e\u0010/\u001a\u00020\u00032\u0006\u0010N\u001a\u00020\u0018J\u0016\u00108\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u00182\u0006\u0010P\u001a\u00020\u0018J\u000e\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u0018J\u000e\u0010S\u001a\u00020\u00032\u0006\u0010T\u001a\u00020\u0018J\u000e\u0010U\u001a\u00020\u00032\u0006\u0010V\u001a\u00020\u0018J\u0006\u0010W\u001a\u00020\u0003J\u000e\u0010X\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u0018J\u0016\u0010Y\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u0018J\u000e\u0010]\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u0018J\u000e\u0010^\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u0018J\u000e\u0010_\u001a\u00020\u00032\u0006\u0010`\u001a\u00020\u0018J\u000e\u0010a\u001a\u00020\u00032\u0006\u0010b\u001a\u00020\u0018J\u000e\u0010c\u001a\u00020\u00032\u0006\u0010b\u001a\u00020\u0018J\u0012\u0010d\u001a\u0004\u0018\u00010e2\b\u0010f\u001a\u0004\u0018\u00010\u0018J$\u0010g\u001a\u00020\u00032\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180i2\u0006\u0010j\u001a\u00020\u0003H\u0002J\u0010\u0010k\u001a\u00020\u00182\u0006\u0010l\u001a\u00020\u0018H\u0002J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0005HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u000bHÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0003HÆ\u0003J\t\u0010|\u001a\u00020\u0003HÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0018HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u001fHÆ\u0003J\u0016\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u001fHÆ\u0003J\u001a\u0010\u0087\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u001fHÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u0018HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0018HÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\u0018HÆ\u0003Jâ\u0002\u0010\u008b\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u00032\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u001f2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u001f2\u0018\b\u0002\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u001f2\b\b\u0002\u0010#\u001a\u00020\u00182\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u0018HÆ\u0001J\u0016\u0010\u008c\u0001\u001a\u00030\u008d\u00012\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u008f\u0001\u001a\u00020[HÖ\u0001J\n\u0010\u0090\u0001\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010)R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010)R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010)R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010)R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010)R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010)R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b@\u0010>R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010)R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bB\u0010>R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010)R\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\b\n\u0000\u001a\u0004\bF\u0010ER!\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\bG\u0010ER\u0011\u0010#\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\bH\u0010>R\u0011\u0010$\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\bI\u0010>R\u0011\u0010%\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010>¨\u0006\u0093\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heroAsset", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent$PamHeroAsset;", "genieConfirmationMessage", "confirmationNumber", "orderDate", "validOn", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "emailTitle", "phoneTitle", "subTotal", "subTotalGuestsTemplate", "tax", "totalOrderPrice", "paidWith", "authorization", VnConstants.PO_PARAM_KEY_RRN, "contactUsTitle", "contactUsDescription", "contactUsPhoneNumber", "", "viewMyDayCta", "viewMyDayCtaDeeplink", "planAnotherDayCta", "planAnotherDayCtaDeeplink", "singlePassProductTitle", "multiPassProductTitles", "", "premierProductTitles", "paymentCardAssets", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/AssetsRawData;", "currencyCode", "operationalDateToday", "operationalDateTomorrow", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent$PamHeroAsset;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeroAsset", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent$PamHeroAsset;", "getGenieConfirmationMessage", "getConfirmationNumber", "getOrderDate", "getValidOn", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "getEmailTitle", "getPhoneTitle", "getSubTotal", "getSubTotalGuestsTemplate", "getTax", "getTotalOrderPrice", "getPaidWith", "getAuthorization", "getRrn", "getContactUsTitle", "getContactUsDescription", "getContactUsPhoneNumber", "()Ljava/lang/String;", "getViewMyDayCta", "getViewMyDayCtaDeeplink", "getPlanAnotherDayCta", "getPlanAnotherDayCtaDeeplink", "getSinglePassProductTitle", "getMultiPassProductTitles", "()Ljava/util/Map;", "getPremierProductTitles", "getPaymentCardAssets", "getCurrencyCode", "getOperationalDateToday", "getOperationalDateTomorrow", "mailId", "number", "date", "valid", "price", "cardInformation", "getCardEndDescription", "cardDetail", "getAuthNumber", "auth", "getRRNNumber", "rrnNumber", "getContactDescription", "getSubTotalTextWithAccessibility", "getSubTotalGuestsTemplateWithAccessibility", "numGuests", "", "priceEach", "getTaxTextWithAccessibility", "getTotalOrderTextWithAccessibility", "getSinglePassProductNameWithAccessibility", "facility", "getMultiPassProductNameWithAccessibility", "facilityId", "getPremierPassProductNameWithAccessibility", "getPaymentCardAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "cardIssuer", "getReplacedTextWithAccessibility", "replaceTask", "Lkotlin/Function1;", "replaceData", "updateChunkedNumbers", "input", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "equals", "", "other", "hashCode", "toString", "PamHeroAsset", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPamPaymentConfirmedScreenContent {

    @NotNull
    private static final String AMOUNT_PAID_PLACEHOLDER = "{price}";

    @NotNull
    private static final String AUTH_NUMBER_PLACEHOLDER = "{authNumber}";

    @NotNull
    private static final String CONFIRMATION_MESSAGE_PLACEHOLDER = "{email}";

    @NotNull
    private static final String CONFIRMATION_NUMBER_PLACEHOLDER = "{confirmationNumber}";

    @NotNull
    private static final String CONTACT_US_NUMBER_PLACEHOLDER = "{phoneNumber}";

    @NotNull
    private static final String EMAIL_ACCESSIBILITY_PLACEHOLDER = "{email}";

    @NotNull
    private static final String ORDER_DATE_PLACEHOLDER = "{orderDate}";

    @NotNull
    private static final String PAM_SINGLE_PASS_PRODUCT_FACILITY_PLACEHOLDER = "{facilityName}";

    @NotNull
    private static final String PAM_SUBTOTAL_NUMBER_OF_GUESTS_PLACEHOLDER = "{number}";

    @NotNull
    private static final String PAM_SUBTOTAL_PLURAL_PLACEHOLDER = "{plural}";

    @NotNull
    private static final String PAM_SUBTOTAL_PRICE_EACH_PLACEHOLDER = "{priceperGuest}";

    @NotNull
    private static final String PHONE_ACCESSIBILITY_PLACEHOLDER = "{phoneNumber}";

    @NotNull
    private static final String PRICE_ACCESSIBILITY_PLACEHOLDER = "{price}";

    @NotNull
    private static final String RRN_NUMBER_PLACEHOLDER = "{rrnInformation}";

    @NotNull
    private static final String VALID_ON_PLACEHOLDER = "{validOnDate}";

    @NotNull
    private final TextWithAccessibility authorization;

    @NotNull
    private final TextWithAccessibility confirmationNumber;

    @NotNull
    private final TextWithAccessibility contactUsDescription;

    @NotNull
    private final String contactUsPhoneNumber;

    @NotNull
    private final TextWithAccessibility contactUsTitle;

    @NotNull
    private final String currencyCode;

    @NotNull
    private final TextWithAccessibility emailTitle;

    @NotNull
    private final TextWithAccessibility genieConfirmationMessage;

    @NotNull
    private final PamHeroAsset heroAsset;

    @NotNull
    private final OrionImportantDetailsLink importantDetails;

    @NotNull
    private final Map<String, TextWithAccessibility> multiPassProductTitles;

    @NotNull
    private final String operationalDateToday;

    @NotNull
    private final String operationalDateTomorrow;

    @NotNull
    private final TextWithAccessibility orderDate;

    @NotNull
    private final TextWithAccessibility paidWith;

    @Nullable
    private final Map<String, AssetsRawData> paymentCardAssets;

    @NotNull
    private final TextWithAccessibility phoneTitle;

    @NotNull
    private final TextWithAccessibility planAnotherDayCta;

    @Nullable
    private final String planAnotherDayCtaDeeplink;

    @NotNull
    private final Map<String, TextWithAccessibility> premierProductTitles;

    @NotNull
    private final TextWithAccessibility rrn;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final TextWithAccessibility singlePassProductTitle;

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

    @Nullable
    private final String viewMyDayCtaDeeplink;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent$PamHeroAsset;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "accessibility", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAccessibility", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamHeroAsset {
        public static final int $stable = 8;

        @NotNull
        private final String accessibility;

        @NotNull
        private final MAAssetType asset;

        public PamHeroAsset(@NotNull MAAssetType mAAssetType, @NotNull String str) {
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(str, "accessibility");
            this.asset = mAAssetType;
            this.accessibility = str;
        }

        public static /* synthetic */ PamHeroAsset copy$default(PamHeroAsset pamHeroAsset, MAAssetType mAAssetType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = pamHeroAsset.asset;
            }
            if ((i & 2) != 0) {
                str = pamHeroAsset.accessibility;
            }
            return pamHeroAsset.copy(mAAssetType, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final PamHeroAsset copy(@NotNull MAAssetType asset, @NotNull String accessibility) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            return new PamHeroAsset(asset, accessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamHeroAsset)) {
                return false;
            }
            PamHeroAsset pamHeroAsset = (PamHeroAsset) other;
            return Intrinsics.areEqual(this.asset, pamHeroAsset.asset) && Intrinsics.areEqual(this.accessibility, pamHeroAsset.accessibility);
        }

        @NotNull
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        public int hashCode() {
            return (this.asset.hashCode() * 31) + this.accessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "PamHeroAsset(asset=" + this.asset + ", accessibility=" + this.accessibility + ")";
        }
    }

    public OrionPamPaymentConfirmedScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull PamHeroAsset pamHeroAsset, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull OrionImportantDetailsLink orionImportantDetailsLink, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull TextWithAccessibility textWithAccessibility9, @NotNull TextWithAccessibility textWithAccessibility10, @NotNull TextWithAccessibility textWithAccessibility11, @NotNull TextWithAccessibility textWithAccessibility12, @NotNull TextWithAccessibility textWithAccessibility13, @NotNull TextWithAccessibility textWithAccessibility14, @NotNull TextWithAccessibility textWithAccessibility15, @NotNull TextWithAccessibility textWithAccessibility16, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility17, @Nullable String str2, @NotNull TextWithAccessibility textWithAccessibility18, @Nullable String str3, @NotNull TextWithAccessibility textWithAccessibility19, @NotNull Map<String, TextWithAccessibility> map, @NotNull Map<String, TextWithAccessibility> map2, @Nullable Map<String, AssetsRawData> map3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(pamHeroAsset, "heroAsset");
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
        Intrinsics.checkNotNullParameter(textWithAccessibility13, "authorization");
        Intrinsics.checkNotNullParameter(textWithAccessibility14, VnConstants.PO_PARAM_KEY_RRN);
        Intrinsics.checkNotNullParameter(textWithAccessibility15, "contactUsTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility16, "contactUsDescription");
        Intrinsics.checkNotNullParameter(str, "contactUsPhoneNumber");
        Intrinsics.checkNotNullParameter(textWithAccessibility17, "viewMyDayCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility18, "planAnotherDayCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility19, "singlePassProductTitle");
        Intrinsics.checkNotNullParameter(map, "multiPassProductTitles");
        Intrinsics.checkNotNullParameter(map2, "premierProductTitles");
        Intrinsics.checkNotNullParameter(str4, "currencyCode");
        Intrinsics.checkNotNullParameter(str5, "operationalDateToday");
        Intrinsics.checkNotNullParameter(str6, "operationalDateTomorrow");
        this.screenTitle = textWithAccessibility;
        this.heroAsset = pamHeroAsset;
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
        this.authorization = textWithAccessibility13;
        this.rrn = textWithAccessibility14;
        this.contactUsTitle = textWithAccessibility15;
        this.contactUsDescription = textWithAccessibility16;
        this.contactUsPhoneNumber = str;
        this.viewMyDayCta = textWithAccessibility17;
        this.viewMyDayCtaDeeplink = str2;
        this.planAnotherDayCta = textWithAccessibility18;
        this.planAnotherDayCtaDeeplink = str3;
        this.singlePassProductTitle = textWithAccessibility19;
        this.multiPassProductTitles = map;
        this.premierProductTitles = map2;
        this.paymentCardAssets = map3;
        this.currencyCode = str4;
        this.operationalDateToday = str5;
        this.operationalDateTomorrow = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPamPaymentConfirmedScreenContent copy$default(OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent, TextWithAccessibility textWithAccessibility, PamHeroAsset pamHeroAsset, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, OrionImportantDetailsLink orionImportantDetailsLink, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, TextWithAccessibility textWithAccessibility11, TextWithAccessibility textWithAccessibility12, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, TextWithAccessibility textWithAccessibility16, String str, TextWithAccessibility textWithAccessibility17, String str2, TextWithAccessibility textWithAccessibility18, String str3, TextWithAccessibility textWithAccessibility19, Map map, Map map2, Map map3, String str4, String str5, String str6, int i, Object obj) {
        String str7;
        String str8;
        TextWithAccessibility textWithAccessibility20 = (i & 1) != 0 ? orionPamPaymentConfirmedScreenContent.screenTitle : textWithAccessibility;
        PamHeroAsset pamHeroAsset2 = (i & 2) != 0 ? orionPamPaymentConfirmedScreenContent.heroAsset : pamHeroAsset;
        TextWithAccessibility textWithAccessibility21 = (i & 4) != 0 ? orionPamPaymentConfirmedScreenContent.genieConfirmationMessage : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility22 = (i & 8) != 0 ? orionPamPaymentConfirmedScreenContent.confirmationNumber : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility23 = (i & 16) != 0 ? orionPamPaymentConfirmedScreenContent.orderDate : textWithAccessibility4;
        TextWithAccessibility textWithAccessibility24 = (i & 32) != 0 ? orionPamPaymentConfirmedScreenContent.validOn : textWithAccessibility5;
        OrionImportantDetailsLink orionImportantDetailsLink2 = (i & 64) != 0 ? orionPamPaymentConfirmedScreenContent.importantDetails : orionImportantDetailsLink;
        TextWithAccessibility textWithAccessibility25 = (i & 128) != 0 ? orionPamPaymentConfirmedScreenContent.emailTitle : textWithAccessibility6;
        TextWithAccessibility textWithAccessibility26 = (i & 256) != 0 ? orionPamPaymentConfirmedScreenContent.phoneTitle : textWithAccessibility7;
        TextWithAccessibility textWithAccessibility27 = (i & 512) != 0 ? orionPamPaymentConfirmedScreenContent.subTotal : textWithAccessibility8;
        TextWithAccessibility textWithAccessibility28 = (i & 1024) != 0 ? orionPamPaymentConfirmedScreenContent.subTotalGuestsTemplate : textWithAccessibility9;
        TextWithAccessibility textWithAccessibility29 = (i & 2048) != 0 ? orionPamPaymentConfirmedScreenContent.tax : textWithAccessibility10;
        TextWithAccessibility textWithAccessibility30 = (i & 4096) != 0 ? orionPamPaymentConfirmedScreenContent.totalOrderPrice : textWithAccessibility11;
        TextWithAccessibility textWithAccessibility31 = (i & 8192) != 0 ? orionPamPaymentConfirmedScreenContent.paidWith : textWithAccessibility12;
        TextWithAccessibility textWithAccessibility32 = textWithAccessibility20;
        TextWithAccessibility textWithAccessibility33 = (i & 16384) != 0 ? orionPamPaymentConfirmedScreenContent.authorization : textWithAccessibility13;
        TextWithAccessibility textWithAccessibility34 = (i & 32768) != 0 ? orionPamPaymentConfirmedScreenContent.rrn : textWithAccessibility14;
        TextWithAccessibility textWithAccessibility35 = (i & 65536) != 0 ? orionPamPaymentConfirmedScreenContent.contactUsTitle : textWithAccessibility15;
        TextWithAccessibility textWithAccessibility36 = (i & 131072) != 0 ? orionPamPaymentConfirmedScreenContent.contactUsDescription : textWithAccessibility16;
        String str9 = (i & 262144) != 0 ? orionPamPaymentConfirmedScreenContent.contactUsPhoneNumber : str;
        TextWithAccessibility textWithAccessibility37 = (i & 524288) != 0 ? orionPamPaymentConfirmedScreenContent.viewMyDayCta : textWithAccessibility17;
        String str10 = (i & 1048576) != 0 ? orionPamPaymentConfirmedScreenContent.viewMyDayCtaDeeplink : str2;
        TextWithAccessibility textWithAccessibility38 = (i & 2097152) != 0 ? orionPamPaymentConfirmedScreenContent.planAnotherDayCta : textWithAccessibility18;
        String str11 = (i & 4194304) != 0 ? orionPamPaymentConfirmedScreenContent.planAnotherDayCtaDeeplink : str3;
        TextWithAccessibility textWithAccessibility39 = (i & 8388608) != 0 ? orionPamPaymentConfirmedScreenContent.singlePassProductTitle : textWithAccessibility19;
        Map map4 = (i & 16777216) != 0 ? orionPamPaymentConfirmedScreenContent.multiPassProductTitles : map;
        Map map5 = (i & 33554432) != 0 ? orionPamPaymentConfirmedScreenContent.premierProductTitles : map2;
        Map map6 = (i & 67108864) != 0 ? orionPamPaymentConfirmedScreenContent.paymentCardAssets : map3;
        String str12 = (i & 134217728) != 0 ? orionPamPaymentConfirmedScreenContent.currencyCode : str4;
        String str13 = (i & 268435456) != 0 ? orionPamPaymentConfirmedScreenContent.operationalDateToday : str5;
        if ((i & 536870912) != 0) {
            str8 = str13;
            str7 = orionPamPaymentConfirmedScreenContent.operationalDateTomorrow;
        } else {
            str7 = str6;
            str8 = str13;
        }
        return orionPamPaymentConfirmedScreenContent.copy(textWithAccessibility32, pamHeroAsset2, textWithAccessibility21, textWithAccessibility22, textWithAccessibility23, textWithAccessibility24, orionImportantDetailsLink2, textWithAccessibility25, textWithAccessibility26, textWithAccessibility27, textWithAccessibility28, textWithAccessibility29, textWithAccessibility30, textWithAccessibility31, textWithAccessibility33, textWithAccessibility34, textWithAccessibility35, textWithAccessibility36, str9, textWithAccessibility37, str10, textWithAccessibility38, str11, textWithAccessibility39, map4, map5, map6, str12, str8, str7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getAuthNumber$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "input");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.VALUE);
        return StringsKt.replace$default(str, AUTH_NUMBER_PLACEHOLDER, str2, false, 4, (Object) null);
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
        return StringsKt.replace$default(str, "{phoneNumber}", str2, false, 4, (Object) null);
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
    public static final String getRRNNumber$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "input");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.VALUE);
        return StringsKt.replace$default(str, RRN_NUMBER_PLACEHOLDER, str2, false, 4, (Object) null);
    }

    private final TextWithAccessibility getReplacedTextWithAccessibility(Function1<? super String, String> replaceTask, TextWithAccessibility replaceData) {
        return new TextWithAccessibility((String) replaceTask.invoke(replaceData.getText()), (String) replaceTask.invoke(replaceData.getAccessibilityText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getSinglePassProductNameWithAccessibility$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, PAM_SINGLE_PASS_PRODUCT_FACILITY_PLACEHOLDER, str, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getValidOn$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "input");
        return StringsKt.replace$default(str2, VALID_ON_PLACEHOLDER, str, false, 4, (Object) null);
    }

    private final String updateChunkedNumbers(String input) {
        return new Regex("\\d+").replace(input, new Function1() { // from class: q10.b
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedScreenContent.updateChunkedNumbers$lambda$0((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence updateChunkedNumbers$lambda$0(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        return CollectionsKt.joinToString$default(StringsKt.chunked(matchResult.getValue(), 1), OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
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
    public final TextWithAccessibility getAuthorization() {
        return this.authorization;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final TextWithAccessibility getRrn() {
        return this.rrn;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final TextWithAccessibility getContactUsTitle() {
        return this.contactUsTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final TextWithAccessibility getContactUsDescription() {
        return this.contactUsDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getContactUsPhoneNumber() {
        return this.contactUsPhoneNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PamHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final TextWithAccessibility getViewMyDayCta() {
        return this.viewMyDayCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getViewMyDayCtaDeeplink() {
        return this.viewMyDayCtaDeeplink;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final TextWithAccessibility getPlanAnotherDayCta() {
        return this.planAnotherDayCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPlanAnotherDayCtaDeeplink() {
        return this.planAnotherDayCtaDeeplink;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final TextWithAccessibility getSinglePassProductTitle() {
        return this.singlePassProductTitle;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> component25() {
        return this.multiPassProductTitles;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> component26() {
        return this.premierProductTitles;
    }

    @Nullable
    public final Map<String, AssetsRawData> component27() {
        return this.paymentCardAssets;
    }

    @NotNull
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getGenieConfirmationMessage() {
        return this.genieConfirmationMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getOperationalDateTomorrow() {
        return this.operationalDateTomorrow;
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
    public final OrionPamPaymentConfirmedScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull PamHeroAsset heroAsset, @NotNull TextWithAccessibility genieConfirmationMessage, @NotNull TextWithAccessibility confirmationNumber, @NotNull TextWithAccessibility orderDate, @NotNull TextWithAccessibility validOn, @NotNull OrionImportantDetailsLink importantDetails, @NotNull TextWithAccessibility emailTitle, @NotNull TextWithAccessibility phoneTitle, @NotNull TextWithAccessibility subTotal, @NotNull TextWithAccessibility subTotalGuestsTemplate, @NotNull TextWithAccessibility tax, @NotNull TextWithAccessibility totalOrderPrice, @NotNull TextWithAccessibility paidWith, @NotNull TextWithAccessibility authorization, @NotNull TextWithAccessibility rrn, @NotNull TextWithAccessibility contactUsTitle, @NotNull TextWithAccessibility contactUsDescription, @NotNull String contactUsPhoneNumber, @NotNull TextWithAccessibility viewMyDayCta, @Nullable String viewMyDayCtaDeeplink, @NotNull TextWithAccessibility planAnotherDayCta, @Nullable String planAnotherDayCtaDeeplink, @NotNull TextWithAccessibility singlePassProductTitle, @NotNull Map<String, TextWithAccessibility> multiPassProductTitles, @NotNull Map<String, TextWithAccessibility> premierProductTitles, @Nullable Map<String, AssetsRawData> paymentCardAssets, @NotNull String currencyCode, @NotNull String operationalDateToday, @NotNull String operationalDateTomorrow) {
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
        Intrinsics.checkNotNullParameter(authorization, "authorization");
        Intrinsics.checkNotNullParameter(rrn, VnConstants.PO_PARAM_KEY_RRN);
        Intrinsics.checkNotNullParameter(contactUsTitle, "contactUsTitle");
        Intrinsics.checkNotNullParameter(contactUsDescription, "contactUsDescription");
        Intrinsics.checkNotNullParameter(contactUsPhoneNumber, "contactUsPhoneNumber");
        Intrinsics.checkNotNullParameter(viewMyDayCta, "viewMyDayCta");
        Intrinsics.checkNotNullParameter(planAnotherDayCta, "planAnotherDayCta");
        Intrinsics.checkNotNullParameter(singlePassProductTitle, "singlePassProductTitle");
        Intrinsics.checkNotNullParameter(multiPassProductTitles, "multiPassProductTitles");
        Intrinsics.checkNotNullParameter(premierProductTitles, "premierProductTitles");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
        Intrinsics.checkNotNullParameter(operationalDateTomorrow, "operationalDateTomorrow");
        return new OrionPamPaymentConfirmedScreenContent(screenTitle, heroAsset, genieConfirmationMessage, confirmationNumber, orderDate, validOn, importantDetails, emailTitle, phoneTitle, subTotal, subTotalGuestsTemplate, tax, totalOrderPrice, paidWith, authorization, rrn, contactUsTitle, contactUsDescription, contactUsPhoneNumber, viewMyDayCta, viewMyDayCtaDeeplink, planAnotherDayCta, planAnotherDayCtaDeeplink, singlePassProductTitle, multiPassProductTitles, premierProductTitles, paymentCardAssets, currencyCode, operationalDateToday, operationalDateTomorrow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamPaymentConfirmedScreenContent)) {
            return false;
        }
        OrionPamPaymentConfirmedScreenContent orionPamPaymentConfirmedScreenContent = (OrionPamPaymentConfirmedScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionPamPaymentConfirmedScreenContent.screenTitle) && Intrinsics.areEqual(this.heroAsset, orionPamPaymentConfirmedScreenContent.heroAsset) && Intrinsics.areEqual(this.genieConfirmationMessage, orionPamPaymentConfirmedScreenContent.genieConfirmationMessage) && Intrinsics.areEqual(this.confirmationNumber, orionPamPaymentConfirmedScreenContent.confirmationNumber) && Intrinsics.areEqual(this.orderDate, orionPamPaymentConfirmedScreenContent.orderDate) && Intrinsics.areEqual(this.validOn, orionPamPaymentConfirmedScreenContent.validOn) && Intrinsics.areEqual(this.importantDetails, orionPamPaymentConfirmedScreenContent.importantDetails) && Intrinsics.areEqual(this.emailTitle, orionPamPaymentConfirmedScreenContent.emailTitle) && Intrinsics.areEqual(this.phoneTitle, orionPamPaymentConfirmedScreenContent.phoneTitle) && Intrinsics.areEqual(this.subTotal, orionPamPaymentConfirmedScreenContent.subTotal) && Intrinsics.areEqual(this.subTotalGuestsTemplate, orionPamPaymentConfirmedScreenContent.subTotalGuestsTemplate) && Intrinsics.areEqual(this.tax, orionPamPaymentConfirmedScreenContent.tax) && Intrinsics.areEqual(this.totalOrderPrice, orionPamPaymentConfirmedScreenContent.totalOrderPrice) && Intrinsics.areEqual(this.paidWith, orionPamPaymentConfirmedScreenContent.paidWith) && Intrinsics.areEqual(this.authorization, orionPamPaymentConfirmedScreenContent.authorization) && Intrinsics.areEqual(this.rrn, orionPamPaymentConfirmedScreenContent.rrn) && Intrinsics.areEqual(this.contactUsTitle, orionPamPaymentConfirmedScreenContent.contactUsTitle) && Intrinsics.areEqual(this.contactUsDescription, orionPamPaymentConfirmedScreenContent.contactUsDescription) && Intrinsics.areEqual(this.contactUsPhoneNumber, orionPamPaymentConfirmedScreenContent.contactUsPhoneNumber) && Intrinsics.areEqual(this.viewMyDayCta, orionPamPaymentConfirmedScreenContent.viewMyDayCta) && Intrinsics.areEqual(this.viewMyDayCtaDeeplink, orionPamPaymentConfirmedScreenContent.viewMyDayCtaDeeplink) && Intrinsics.areEqual(this.planAnotherDayCta, orionPamPaymentConfirmedScreenContent.planAnotherDayCta) && Intrinsics.areEqual(this.planAnotherDayCtaDeeplink, orionPamPaymentConfirmedScreenContent.planAnotherDayCtaDeeplink) && Intrinsics.areEqual(this.singlePassProductTitle, orionPamPaymentConfirmedScreenContent.singlePassProductTitle) && Intrinsics.areEqual(this.multiPassProductTitles, orionPamPaymentConfirmedScreenContent.multiPassProductTitles) && Intrinsics.areEqual(this.premierProductTitles, orionPamPaymentConfirmedScreenContent.premierProductTitles) && Intrinsics.areEqual(this.paymentCardAssets, orionPamPaymentConfirmedScreenContent.paymentCardAssets) && Intrinsics.areEqual(this.currencyCode, orionPamPaymentConfirmedScreenContent.currencyCode) && Intrinsics.areEqual(this.operationalDateToday, orionPamPaymentConfirmedScreenContent.operationalDateToday) && Intrinsics.areEqual(this.operationalDateTomorrow, orionPamPaymentConfirmedScreenContent.operationalDateTomorrow);
    }

    @NotNull
    public final TextWithAccessibility getAuthNumber(@NotNull String auth) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        Function2 function2 = new Function2() { // from class: q10.e
            public final Object invoke(Object obj, Object obj2) {
                return OrionPamPaymentConfirmedScreenContent.getAuthNumber$lambda$0((String) obj, (String) obj2);
            }
        };
        return new TextWithAccessibility((String) function2.invoke(this.authorization.getText(), auth), (String) function2.invoke(this.authorization.getAccessibilityText(), CollectionsKt.joinToString$default(StringsKt.chunked(auth, 1), OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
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
    public final TextWithAccessibility getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final TextWithAccessibility getContactDescription() {
        Function2 function2 = new Function2() { // from class: q10.c
            public final Object invoke(Object obj, Object obj2) {
                return OrionPamPaymentConfirmedScreenContent.getContactDescription$lambda$0((String) obj, (String) obj2);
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
    public final String getCurrencyCode() {
        return this.currencyCode;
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
    public final PamHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    public final OrionImportantDetailsLink getImportantDetails() {
        return this.importantDetails;
    }

    @NotNull
    public final TextWithAccessibility getMultiPassProductNameWithAccessibility(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        TextWithAccessibility textWithAccessibility = this.multiPassProductTitles.get(facilityId);
        if (textWithAccessibility != null) {
            return textWithAccessibility;
        }
        TextWithAccessibility textWithAccessibility2 = this.multiPassProductTitles.get(OrionDeepLinkConstants.PAM_DEFAULT);
        return textWithAccessibility2 == null ? TextWithAccessibility.Companion.empty() : textWithAccessibility2;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> getMultiPassProductTitles() {
        return this.multiPassProductTitles;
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

    @Nullable
    public final MAAssetType getPaymentCardAsset(@Nullable String cardIssuer) {
        Map<String, AssetsRawData> map;
        AssetsRawData assetsRawData;
        String src;
        if (cardIssuer == null || (map = this.paymentCardAssets) == null || (assetsRawData = map.get(cardIssuer)) == null || (src = assetsRawData.getSrc()) == null) {
            return null;
        }
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(src, (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), MAImageCropStrategy.NONE);
    }

    @Nullable
    public final Map<String, AssetsRawData> getPaymentCardAssets() {
        return this.paymentCardAssets;
    }

    @NotNull
    public final TextWithAccessibility getPhoneTitle() {
        return this.phoneTitle;
    }

    @NotNull
    public final TextWithAccessibility getPlanAnotherDayCta() {
        return this.planAnotherDayCta;
    }

    @Nullable
    public final String getPlanAnotherDayCtaDeeplink() {
        return this.planAnotherDayCtaDeeplink;
    }

    @NotNull
    public final TextWithAccessibility getPremierPassProductNameWithAccessibility(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        TextWithAccessibility textWithAccessibility = this.premierProductTitles.get(facilityId);
        if (textWithAccessibility != null) {
            return textWithAccessibility;
        }
        TextWithAccessibility textWithAccessibility2 = this.premierProductTitles.get(OrionDeepLinkConstants.PAM_DEFAULT);
        return textWithAccessibility2 == null ? TextWithAccessibility.Companion.empty() : textWithAccessibility2;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> getPremierProductTitles() {
        return this.premierProductTitles;
    }

    @NotNull
    public final TextWithAccessibility getRRNNumber(@NotNull String rrnNumber) {
        Intrinsics.checkNotNullParameter(rrnNumber, "rrnNumber");
        Function2 function2 = new Function2() { // from class: q10.i
            public final Object invoke(Object obj, Object obj2) {
                return OrionPamPaymentConfirmedScreenContent.getRRNNumber$lambda$0((String) obj, (String) obj2);
            }
        };
        return new TextWithAccessibility((String) function2.invoke(this.rrn.getText(), rrnNumber), (String) function2.invoke(this.rrn.getAccessibilityText(), CollectionsKt.joinToString$default(StringsKt.chunked(rrnNumber, 1), OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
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
    public final TextWithAccessibility getSinglePassProductNameWithAccessibility(@NotNull final String facility) {
        Intrinsics.checkNotNullParameter(facility, "facility");
        return getReplacedTextWithAccessibility(new Function1() { // from class: q10.h
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedScreenContent.getSinglePassProductNameWithAccessibility$lambda$0(facility, (String) obj);
            }
        }, this.singlePassProductTitle);
    }

    @NotNull
    public final TextWithAccessibility getSinglePassProductTitle() {
        return this.singlePassProductTitle;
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
        return TextWithAccessibility.Companion.toAccessibilityText(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.subTotalGuestsTemplate.getText(), "{number}", String.valueOf(numGuests), false, 4, (Object) null), PAM_SUBTOTAL_PLURAL_PLACEHOLDER, numGuests > 1 ? "s" : "", false, 4, (Object) null), PAM_SUBTOTAL_PRICE_EACH_PLACEHOLDER, priceEach, false, 4, (Object) null), StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.subTotalGuestsTemplate.getAccessibilityText(), "{number}", String.valueOf(numGuests), false, 4, (Object) null), PAM_SUBTOTAL_PLURAL_PLACEHOLDER, numGuests > 1 ? "s" : "", false, 4, (Object) null), PAM_SUBTOTAL_PRICE_EACH_PLACEHOLDER, priceEach, false, 4, (Object) null));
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

    @NotNull
    public final TextWithAccessibility getViewMyDayCta() {
        return this.viewMyDayCta;
    }

    @Nullable
    public final String getViewMyDayCtaDeeplink() {
        return this.viewMyDayCtaDeeplink;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.heroAsset.hashCode()) * 31) + this.genieConfirmationMessage.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + this.orderDate.hashCode()) * 31) + this.validOn.hashCode()) * 31) + this.importantDetails.hashCode()) * 31) + this.emailTitle.hashCode()) * 31) + this.phoneTitle.hashCode()) * 31) + this.subTotal.hashCode()) * 31) + this.subTotalGuestsTemplate.hashCode()) * 31) + this.tax.hashCode()) * 31) + this.totalOrderPrice.hashCode()) * 31) + this.paidWith.hashCode()) * 31) + this.authorization.hashCode()) * 31) + this.rrn.hashCode()) * 31) + this.contactUsTitle.hashCode()) * 31) + this.contactUsDescription.hashCode()) * 31) + this.contactUsPhoneNumber.hashCode()) * 31) + this.viewMyDayCta.hashCode()) * 31;
        String str = this.viewMyDayCtaDeeplink;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.planAnotherDayCta.hashCode()) * 31;
        String str2 = this.planAnotherDayCtaDeeplink;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.singlePassProductTitle.hashCode()) * 31) + this.multiPassProductTitles.hashCode()) * 31) + this.premierProductTitles.hashCode()) * 31;
        Map<String, AssetsRawData> map = this.paymentCardAssets;
        return ((((((iHashCode3 + (map != null ? map.hashCode() : 0)) * 31) + this.currencyCode.hashCode()) * 31) + this.operationalDateToday.hashCode()) * 31) + this.operationalDateTomorrow.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPamPaymentConfirmedScreenContent(screenTitle=" + this.screenTitle + ", heroAsset=" + this.heroAsset + ", genieConfirmationMessage=" + this.genieConfirmationMessage + ", confirmationNumber=" + this.confirmationNumber + ", orderDate=" + this.orderDate + ", validOn=" + this.validOn + ", importantDetails=" + this.importantDetails + ", emailTitle=" + this.emailTitle + ", phoneTitle=" + this.phoneTitle + ", subTotal=" + this.subTotal + ", subTotalGuestsTemplate=" + this.subTotalGuestsTemplate + ", tax=" + this.tax + ", totalOrderPrice=" + this.totalOrderPrice + ", paidWith=" + this.paidWith + ", authorization=" + this.authorization + ", rrn=" + this.rrn + ", contactUsTitle=" + this.contactUsTitle + ", contactUsDescription=" + this.contactUsDescription + ", contactUsPhoneNumber=" + this.contactUsPhoneNumber + ", viewMyDayCta=" + this.viewMyDayCta + ", viewMyDayCtaDeeplink=" + this.viewMyDayCtaDeeplink + ", planAnotherDayCta=" + this.planAnotherDayCta + ", planAnotherDayCtaDeeplink=" + this.planAnotherDayCtaDeeplink + ", singlePassProductTitle=" + this.singlePassProductTitle + ", multiPassProductTitles=" + this.multiPassProductTitles + ", premierProductTitles=" + this.premierProductTitles + ", paymentCardAssets=" + this.paymentCardAssets + ", currencyCode=" + this.currencyCode + ", operationalDateToday=" + this.operationalDateToday + ", operationalDateTomorrow=" + this.operationalDateTomorrow + ")";
    }

    @NotNull
    public final TextWithAccessibility getConfirmationNumber(@NotNull final String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        return getReplacedTextWithAccessibility(new Function1() { // from class: q10.a
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedScreenContent.getConfirmationNumber$lambda$0(number, (String) obj);
            }
        }, this.confirmationNumber);
    }

    @NotNull
    public final TextWithAccessibility getGenieConfirmationMessage(@NotNull final String mailId) {
        Intrinsics.checkNotNullParameter(mailId, "mailId");
        return getReplacedTextWithAccessibility(new Function1() { // from class: q10.d
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedScreenContent.getGenieConfirmationMessage$lambda$0(mailId, (String) obj);
            }
        }, this.genieConfirmationMessage);
    }

    @NotNull
    public final TextWithAccessibility getOrderDate(@NotNull final String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return getReplacedTextWithAccessibility(new Function1() { // from class: q10.g
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedScreenContent.getOrderDate$lambda$0(date, (String) obj);
            }
        }, this.orderDate);
    }

    @NotNull
    public final TextWithAccessibility getPaidWith(@NotNull String price, @NotNull String cardInformation) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(cardInformation, "cardInformation");
        String strReplace$default = StringsKt.replace$default(this.paidWith.getText(), "{price}", price, false, 4, (Object) null);
        return new TextWithAccessibility(strReplace$default, strReplace$default + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + cardInformation);
    }

    @NotNull
    public final TextWithAccessibility getValidOn(@NotNull final String valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
        return getReplacedTextWithAccessibility(new Function1() { // from class: q10.f
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedScreenContent.getValidOn$lambda$0(valid, (String) obj);
            }
        }, this.validOn);
    }

    public /* synthetic */ OrionPamPaymentConfirmedScreenContent(TextWithAccessibility textWithAccessibility, PamHeroAsset pamHeroAsset, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, OrionImportantDetailsLink orionImportantDetailsLink, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, TextWithAccessibility textWithAccessibility11, TextWithAccessibility textWithAccessibility12, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, TextWithAccessibility textWithAccessibility16, String str, TextWithAccessibility textWithAccessibility17, String str2, TextWithAccessibility textWithAccessibility18, String str3, TextWithAccessibility textWithAccessibility19, Map map, Map map2, Map map3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, pamHeroAsset, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility5, orionImportantDetailsLink, textWithAccessibility6, textWithAccessibility7, textWithAccessibility8, textWithAccessibility9, textWithAccessibility10, textWithAccessibility11, textWithAccessibility12, textWithAccessibility13, textWithAccessibility14, textWithAccessibility15, textWithAccessibility16, (i & 262144) != 0 ? "" : str, textWithAccessibility17, str2, textWithAccessibility18, str3, textWithAccessibility19, map, map2, map3, (i & 134217728) != 0 ? FraudOrderInfo.CURRENCY_CODE_USD : str4, (i & 268435456) != 0 ? "" : str5, (i & 536870912) != 0 ? "" : str6);
    }
}
