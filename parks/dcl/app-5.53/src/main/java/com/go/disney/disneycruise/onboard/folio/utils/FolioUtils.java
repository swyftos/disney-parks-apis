package com.go.disney.disneycruise.onboard.folio.utils;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewRM;
import com.go.disney.disneycruise.common.adapter.CardTitleSubtitleViewRM;
import com.go.disney.disneycruise.common.adapter.CommonTitleViewRM;
import com.go.disney.disneycruise.common.adapter.FixedTipAreaViewRM;
import com.go.disney.disneycruise.common.adapter.GratuityHeaderImageViewRM;
import com.go.disney.disneycruise.common.adapter.LabelViewRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.adapter.PurchaseDetailsVendorRM;
import com.go.disney.disneycruise.common.adapter.PurchasePinViewRM;
import com.go.disney.disneycruise.common.adapter.RecentPurchaseEntryViewRM;
import com.go.disney.disneycruise.common.adapter.TextButtonRM;
import com.go.disney.disneycruise.common.adapter.TipSelectorViewRM;
import com.go.disney.disneycruise.common.adapter.TransactionTipViewRM;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleWithTextAppearance;
import com.go.disney.disneycruise.common.model.ConfirmTipActionModel;
import com.go.disney.disneycruise.common.model.ContentCTA;
import com.go.disney.disneycruise.common.model.FixedTipViewState;
import com.go.disney.disneycruise.common.model.GratuityHeaderImage;
import com.go.disney.disneycruise.common.model.LabelModel;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.common.model.PurchaseDetailsVendorModel;
import com.go.disney.disneycruise.common.model.PurchasePinModel;
import com.go.disney.disneycruise.common.model.RecentPurchasesModel;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonTheme;
import com.go.disney.disneycruise.common.model.TextButtonWithTextAppearance;
import com.go.disney.disneycruise.common.model.TipSelectorViewState;
import com.go.disney.disneycruise.halfstack.adapter.items.HeaderHalfStackItem;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioHomeScreenData;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioTransactionViewState;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackContentData;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackContentState;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackHeaderData;
import com.go.disney.disneycruise.onboard.folio.data.model.GuestOrderData;
import com.go.disney.disneycruise.onboard.model.folio.AdditionalGratuity;
import com.go.disney.disneycruise.onboard.model.folio.AutoGratuity;
import com.go.disney.disneycruise.onboard.model.folio.CrewMember;
import com.go.disney.disneycruise.onboard.model.folio.Details;
import com.go.disney.disneycruise.onboard.model.folio.DetailsAccessibility;
import com.go.disney.disneycruise.onboard.model.folio.DetailsButtons;
import com.go.disney.disneycruise.onboard.model.folio.FinancialInfo;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import com.go.disney.disneycruise.onboard.model.folio.FolioPayment;
import com.go.disney.disneycruise.onboard.model.folio.Footer;
import com.go.disney.disneycruise.onboard.model.folio.GratuityOption;
import com.go.disney.disneycruise.onboard.model.folio.ItemDetail;
import com.go.disney.disneycruise.onboard.model.folio.Labels;
import com.go.disney.disneycruise.onboard.model.folio.LedgerDetails;
import com.go.disney.disneycruise.onboard.model.folio.MediaData;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.model.folio.Overview;
import com.go.disney.disneycruise.onboard.model.folio.PersonDetail;
import com.go.disney.disneycruise.onboard.model.folio.PinScreen;
import com.go.disney.disneycruise.onboard.model.folio.PinScreenAccessibility;
import com.go.disney.disneycruise.onboard.model.folio.PinScreenButtons;
import com.go.disney.disneycruise.onboard.model.folio.PurchaseDetails;
import com.go.disney.disneycruise.onboard.model.folio.Recent;
import com.go.disney.disneycruise.onboard.model.folio.RecentAccessibility;
import com.go.disney.disneycruise.onboard.model.folio.recent.transactions.Content;
import com.go.disney.disneycruise.onboard.model.folio.recent.transactions.ContentAccessibility;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.go.disney.disneycruise.util.CurrencyFormat;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.sticky.emokeyboard.R;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007J*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002JN\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u0019J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010!\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002JT\u0010\"\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u0019H\u0002J2\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010!\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\u0010\u0010.\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00104\u001a\u000205J\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u00107\u001a\u0002082\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0002J\u0018\u0010@\u001a\u00020:2\u0006\u0010A\u001a\u00020B2\u0006\u0010\u000b\u001a\u00020\fH\u0002J$\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u000f2\b\u0010H\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010I\u001a\u00020JH\u0002J*\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u00052\f\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u00052\u0006\u0010O\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\fJ4\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010Q\u001a\u00020\u00192\b\b\u0002\u0010R\u001a\u00020\u00192\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0001J\"\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010U\u001a\u0004\u0018\u00010V2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u000fJi\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010Y\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010\u000f2\b\u0010\\\u001a\u0004\u0018\u00010\u000f2\b\u0010]\u001a\u0004\u0018\u00010\u000f2\b\u0010^\u001a\u0004\u0018\u00010\u000f2\b\u0010_\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010aJ<\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010c\u001a\u00020\u00192\u0006\u0010d\u001a\u00020\u00192\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u000fJ0\u0010g\u001a\n\u0012\u0004\u0012\u00020h\u0018\u00010\u00052\u000e\u0010i\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010\u00052\b\u0010`\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ$\u0010k\u001a\u00020l2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010`\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001e\u0010m\u001a\n\u0012\u0004\u0012\u00020l\u0018\u00010\u00052\u000e\u0010n\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010\u0005J5\u0010p\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\u00052\b\u0010q\u001a\u0004\u0018\u00010r2\u000e\u0010M\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010sJ\u0010\u0010t\u001a\u00020N2\u0006\u0010\u000b\u001a\u00020\fH\u0002J \u0010u\u001a\u0002082\b\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010E\u001a\u00020F2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010v\u001a\u00020r2\b\u0010w\u001a\u0004\u0018\u00010x¨\u0006y"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/utils/FolioUtils;", "", "<init>", "()V", "buildRecentPurchasesFragmentRMs", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "orders", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "content", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "getRecentPurchasesFragmentHeaderRMs", OnBoardMetricsAnalyticsConstants.HEADER, "", "headerAccessibility", "getPurchaseItemRMs", "getRecentPurchasesFragmentFooterRMs", "footer", "Lcom/go/disney/disneycruise/onboard/model/folio/Footer;", "footerAccessibility", "buildTransactionDetailsRMs", "selectedOrder", "isConfirmButtonEnabled", "", "isSubmit", "isTipButtonFocusedForAccessibility", "isConfirmButtonFocusedForAccessibility", "getTransactionDetailsHeaderRMs", "title", "titleAccessibility", "getTransactionDetailsHeaderTransactionsRMs", "order", "getTransactionDetailsTippingRM", "addTipLabel", "confirmCtaLabel", "expireTime", "addAdjustButtonAccessibility", "expiryDisclaimerAccessibility", "confirmButtonAccessibility", "getTransactionDetailsPurchaseRMs", "details", "Lcom/go/disney/disneycruise/onboard/model/folio/Details;", "detailsAccessibility", "Lcom/go/disney/disneycruise/onboard/model/folio/DetailsAccessibility;", "buildRecentNoPurchasesErrorRM", "getFolioHomeScreenData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;", "recentTransactionsModel", "Lcom/go/disney/disneycruise/home/HomeScreenContent$RecentTransactionsModel;", "getGratuityHalfStackHeaderRMs", "headerData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackHeaderData;", "getGratuityHalfStackContentRMs", "gratuityHalfStackContentState", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackContentState;", "getAutoGratuityRM", "Lcom/go/disney/disneycruise/common/adapter/LabelViewRM;", "autoGratuity", "Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;", "getAdditionalGratuityRM", "additionalGratuity", "Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;", "getGratuityTotalRM", "contentData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackContentData;", "getTipSelectorRM", "Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewRM;", "tipSelectorViewState", "Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "tipSelectorRootContentDescription", "otherAmountContentDescription", "getGratuityHalfStackDividerRM", "Lcom/go/disney/disneycruise/common/adapter/ListItemDividerRM;", "getFixedTipRMs", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewRM;", "gratuityOptions", "Lcom/go/disney/disneycruise/onboard/model/folio/GratuityOption;", "enabledAccessibilityFocusForFixedTipAmount", "getGratuityHalfStackFooterRMs", "isButtonsVisible", "isPrimaryButtonEnabled", "primaryButtonActionData", "getConfirmTipHalfStackHeaderRM", "confirmPinLabels", "Lcom/go/disney/disneycruise/onboard/model/folio/Labels;", "titleContendDescription", "getConfirmTipHalfStackContentRMs", "total", "", "helpLabel", "url", "pinText", "errorText", "isLocalError", "folioContent", "(Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;)Ljava/util/List;", "getConfirmTipHalfStackFooterRMs", "isSubmitCTAEnabled", "isCloseCTAEnabled", "cancelCtaContentDescription", "confirmCtaContentDescription", "getOverviewGuestOrderData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GuestOrderData;", "personalDetails", "Lcom/go/disney/disneycruise/onboard/model/folio/PersonDetail;", "getGuestTransactionViewState", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioTransactionViewState;", "getOverviewPaymentTransactionViewStates", "paymentList", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioPayment;", "getSelectionUpdatedGratuityOptions", "tipPosition", "", "(Ljava/lang/Integer;Ljava/util/List;Lcom/go/disney/disneycruise/util/ResourceProvider;)Ljava/util/List;", "getGratuityOptionNone", "getGratuityContentState", "getAnalyticsAssetTime", "serviceTime", "Ljava/util/Date;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nFolioUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioUtils.kt\ncom/go/disney/disneycruise/onboard/folio/utils/FolioUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1034:1\n1#2:1035\n774#3:1036\n865#3,2:1037\n1567#3:1039\n1598#3,4:1040\n1557#3:1044\n1628#3,3:1045\n1557#3:1048\n1628#3,3:1049\n1557#3:1052\n1628#3,2:1053\n1557#3:1055\n1628#3,3:1056\n1630#3:1059\n1567#3:1060\n1598#3,4:1061\n1872#3,3:1065\n*S KotlinDebug\n*F\n+ 1 FolioUtils.kt\ncom/go/disney/disneycruise/onboard/folio/utils/FolioUtils\n*L\n119#1:1036\n119#1:1037,2\n120#1:1039\n120#1:1040,4\n472#1:1044\n472#1:1045,3\n689#1:1048\n689#1:1049,3\n908#1:1052\n908#1:1053,2\n909#1:1055\n909#1:1056,3\n908#1:1059\n969#1:1060\n969#1:1061,4\n988#1:1065,3\n*E\n"})
public final class FolioUtils {
    public static final FolioUtils INSTANCE = new FolioUtils();

    private FolioUtils() {
    }

    public final List<RecyclerViewType> buildRecentPurchasesFragmentRMs(List<Order> orders, FolioContent content, ResourceProvider resourceProvider) {
        Recent recent;
        String header;
        String header2;
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        if (content == null || (recent = content.getRecent()) == null || (header = recent.getHeader()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<Order> list = orders;
        if (list == null || list.isEmpty()) {
            arrayList.add(INSTANCE.buildRecentNoPurchasesErrorRM(resourceProvider));
            return arrayList;
        }
        FolioUtils folioUtils = INSTANCE;
        RecentAccessibility recentAccessibility = content.getRecentAccessibility();
        if (recentAccessibility == null || (header2 = recentAccessibility.getHeader()) == null) {
            header2 = "";
        }
        arrayList.addAll(folioUtils.getRecentPurchasesFragmentHeaderRMs(header, header2, resourceProvider));
        List<RecyclerViewType> purchaseItemRMs = getPurchaseItemRMs(orders, resourceProvider);
        if (purchaseItemRMs != null) {
            arrayList.addAll(purchaseItemRMs);
        }
        Recent recent2 = content.getRecent();
        Footer footer = recent2 != null ? recent2.getFooter() : null;
        RecentAccessibility recentAccessibility2 = content.getRecentAccessibility();
        arrayList.addAll(folioUtils.getRecentPurchasesFragmentFooterRMs(footer, resourceProvider, recentAccessibility2 != null ? recentAccessibility2.getFooter() : null));
        return arrayList;
    }

    private final List<RecyclerViewType> getRecentPurchasesFragmentHeaderRMs(String header, String headerAccessibility, ResourceProvider resourceProvider) {
        int i = R$string.accessibility_label_comma_separate_heading;
        if (headerAccessibility == null) {
            headerAccessibility = "";
        }
        return CollectionsKt.listOf(new CommonTitleViewRM(header, resourceProvider.getString(i, headerAccessibility), Integer.valueOf(R$dimen.margin_xlarge), Integer.valueOf(R$dimen.margin_small), null, null, null, null, null, null, 1008, null));
    }

    @JvmStatic
    public static final List<RecyclerViewType> getPurchaseItemRMs(List<Order> orders, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        if (orders != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : orders) {
                FinancialInfo financialInfo = ((Order) obj).getFinancialInfo();
                if ((financialInfo != null ? financialInfo.getTotalCharge() : null) != null) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                int i = 0;
                for (Object obj2 : arrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Order order = (Order) obj2;
                    PurchaseDetails purchaseDetails = order.getPurchaseDetails();
                    String description = purchaseDetails != null ? purchaseDetails.getDescription() : null;
                    FinancialInfo financialInfo2 = order.getFinancialInfo();
                    Double totalCharge = financialInfo2 != null ? financialInfo2.getTotalCharge() : null;
                    Intrinsics.checkNotNull(totalCharge);
                    String str = CurrencyFormat.format(BigDecimal.valueOf(totalCharge.doubleValue()));
                    int i3 = R$string.accessibility_folio_purchase_item_content_description;
                    PurchaseDetails purchaseDetails2 = order.getPurchaseDetails();
                    String strValueOf = String.valueOf(purchaseDetails2 != null ? purchaseDetails2.getDescription() : null);
                    FinancialInfo financialInfo3 = order.getFinancialInfo();
                    Double totalCharge2 = financialInfo3 != null ? financialInfo3.getTotalCharge() : null;
                    Intrinsics.checkNotNull(totalCharge2);
                    arrayList2.add(new RecentPurchaseEntryViewRM(new RecentPurchasesModel(description, str, null, null, resourceProvider.getString(i3, strValueOf, CurrencyFormat.format(BigDecimal.valueOf(totalCharge2.doubleValue())), Integer.valueOf(i2), Integer.valueOf(orders.size())), 12, null), order));
                    i = i2;
                }
                return arrayList2;
            }
        }
        return null;
    }

    private final List<RecyclerViewType> getRecentPurchasesFragmentFooterRMs(Footer footer, ResourceProvider resourceProvider, Footer footerAccessibility) {
        String title;
        String label;
        String action;
        ContentCTA ctaButton;
        String alt;
        ContentCTA ctaButton2;
        ContentCTA ctaButton3;
        String description;
        String title2 = footer != null ? footer.getTitle() : null;
        String description2 = footer != null ? footer.getDescription() : null;
        int i = R$style.TextAvenir_S_4_N;
        int i2 = R$style.TextAvenir_B_4_N;
        int dimensionPixelSize = resourceProvider.getDimensionPixelSize(R$dimen.zero_dimen);
        int i3 = R$dimen.margin_medium;
        int i4 = R$string.accessibility_label_comma_separate_heading;
        String str = "";
        if (footerAccessibility == null || (title = footerAccessibility.getTitle()) == null) {
            title = "";
        }
        CardTitleSubtitleViewRM cardTitleSubtitleViewRM = new CardTitleSubtitleViewRM(new CardTitleSubtitleWithTextAppearance(title2, description2, null, Integer.valueOf(i), Integer.valueOf(i2), null, false, null, null, null, Integer.valueOf(i3), null, null, true, false, null, null, null, null, null, Integer.valueOf(dimensionPixelSize), null, resourceProvider.getString(i4, title), (footerAccessibility == null || (description = footerAccessibility.getDescription()) == null) ? "" : description, 3136484, null));
        TextButtonWithTextAppearance textButtonWithTextAppearance = new TextButtonWithTextAppearance(R$id.action_schedule_appointment, Integer.valueOf(R$style.TextAvenir_B_3_L), R$dimen.margin_normal, 0, R$dimen.margin_small, R$dimen.margin_xxxlarge, 8, null);
        if (footer == null || (ctaButton3 = footer.getCtaButton()) == null || (label = ctaButton3.getLabel()) == null) {
            label = "";
        }
        if (footer == null || (ctaButton2 = footer.getCtaButton()) == null || (action = ctaButton2.getAction()) == null) {
            action = "";
        }
        int i5 = R$string.accessibility_label_comma_separate_link;
        if (footer != null && (ctaButton = footer.getCtaButton()) != null && (alt = ctaButton.getAlt()) != null) {
            str = alt;
        }
        return CollectionsKt.listOf(new RecyclerViewType[]{cardTitleSubtitleViewRM, new TextButtonRM(textButtonWithTextAppearance, label, action, resourceProvider.getString(i5, str))});
    }

    public static /* synthetic */ List buildTransactionDetailsRMs$default(FolioUtils folioUtils, Order order, FolioContent folioContent, ResourceProvider resourceProvider, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 32) != 0) {
            z3 = false;
        }
        if ((i & 64) != 0) {
            z4 = false;
        }
        return folioUtils.buildTransactionDetailsRMs(order, folioContent, resourceProvider, z, z2, z3, z4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d2, code lost:
    
        r8 = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<RecyclerViewType> buildTransactionDetailsRMs(Order selectedOrder, FolioContent content, ResourceProvider resourceProvider, boolean isConfirmButtonEnabled, boolean isSubmit, boolean isTipButtonFocusedForAccessibility, boolean isConfirmButtonFocusedForAccessibility) {
        String overviewHeader;
        String overviewHeader2;
        Details details;
        DetailsButtons buttons;
        ContentCTA ctaAddTipButton;
        String alt;
        Details details2;
        DetailsButtons buttons2;
        ContentCTA ctaConfirmButton;
        String alt2;
        Details details3;
        DetailsButtons buttons3;
        ContentCTA ctaConfirmButton2;
        String label;
        Details details4;
        DetailsButtons buttons4;
        ContentCTA ctaAdjustTipButton;
        DetailsAccessibility detailsAccessibility;
        Details details5;
        Details details6;
        MediaData confirmationMedia;
        Details details7;
        MediaData confirmationMedia2;
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        if (selectedOrder == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual(selectedOrder.getGratuityEligible(), Boolean.FALSE) && isSubmit) {
            String url = (content == null || (details7 = content.getDetails()) == null || (confirmationMedia2 = details7.getConfirmationMedia()) == null) ? null : confirmationMedia2.getUrl();
            int i = R$dimen.margin_normal;
            arrayList.add(new GratuityHeaderImageViewRM(new GratuityHeaderImage(url, 0, i, i, R$dimen.margin_xlarge, R$dimen.zero_dimen, R$dimen.gratuity_header_image_zero_elevation, ResourceProvider.getString$default(resourceProvider, R$string.gratuity_half_stack_header_image_ratio, null, 2, null), (content == null || (details6 = content.getDetails()) == null || (confirmationMedia = details6.getConfirmationMedia()) == null) ? null : confirmationMedia.getAlt(), true, 2, null)));
        }
        FolioUtils folioUtils = INSTANCE;
        if (content == null || (details5 = content.getDetails()) == null || (overviewHeader = details5.getOverviewHeader()) == null) {
            overviewHeader = "";
        }
        int i2 = R$string.accessibility_label_comma_separate_heading;
        if (content == null || (detailsAccessibility = content.getDetailsAccessibility()) == null || (overviewHeader2 = detailsAccessibility.getOverviewHeader()) == null) {
            overviewHeader2 = "";
        }
        arrayList.addAll(folioUtils.getTransactionDetailsHeaderRMs(overviewHeader, resourceProvider.getString(i2, overviewHeader2)));
        arrayList.addAll(folioUtils.getTransactionDetailsHeaderTransactionsRMs(selectedOrder, resourceProvider));
        if (Intrinsics.areEqual(selectedOrder.getGratuityEligible(), Boolean.TRUE)) {
            String str = isConfirmButtonEnabled ? "" : "";
            String str2 = (!isConfirmButtonEnabled ? !(content == null || (details = content.getDetails()) == null || (buttons = details.getButtons()) == null || (ctaAddTipButton = buttons.getCtaAddTipButton()) == null || (alt = ctaAddTipButton.getAlt()) == null) : !(content == null || (details4 = content.getDetails()) == null || (buttons4 = details4.getButtons()) == null || (ctaAdjustTipButton = buttons4.getCtaAdjustTipButton()) == null || (alt = ctaAdjustTipButton.getAlt()) == null)) ? "" : alt;
            String str3 = (content == null || (details3 = content.getDetails()) == null || (buttons3 = details3.getButtons()) == null || (ctaConfirmButton2 = buttons3.getCtaConfirmButton()) == null || (label = ctaConfirmButton2.getLabel()) == null) ? "" : label;
            String str4 = (content == null || (details2 = content.getDetails()) == null || (buttons2 = details2.getButtons()) == null || (ctaConfirmButton = buttons2.getCtaConfirmButton()) == null || (alt2 = ctaConfirmButton.getAlt()) == null) ? "" : alt2;
            String expireTime = selectedOrder.getExpireTime();
            String str5 = expireTime == null ? "" : expireTime;
            String expireTime2 = selectedOrder.getExpireTime();
            arrayList.add(folioUtils.getTransactionDetailsTippingRM(isConfirmButtonEnabled, str, str3, str5, str2, expireTime2 == null ? "" : expireTime2, str4, isTipButtonFocusedForAccessibility, isConfirmButtonFocusedForAccessibility));
        }
        arrayList.addAll(folioUtils.getTransactionDetailsPurchaseRMs(selectedOrder, content != null ? content.getDetails() : null, resourceProvider, content != null ? content.getDetailsAccessibility() : null));
        return arrayList;
    }

    private final List<RecyclerViewType> getTransactionDetailsHeaderRMs(String title, String titleAccessibility) {
        return CollectionsKt.listOf(new CommonTitleViewRM(title, titleAccessibility, Integer.valueOf(R$dimen.margin_xlarge), Integer.valueOf(R$dimen.margin_small), null, null, null, null, Integer.valueOf(R$id.overview_header_tv), null, 752, null));
    }

    private final List<RecyclerViewType> getTransactionDetailsHeaderTransactionsRMs(Order order, ResourceProvider resourceProvider) {
        AccessibilityUtils accessibilityUtils;
        Object[] objArr;
        Double amount;
        Double amount2;
        ArrayList arrayList = new ArrayList();
        FinancialInfo financialInfo = order.getFinancialInfo();
        if (financialInfo != null) {
            String string$default = ResourceProvider.getString$default(resourceProvider, R$string.subtotal, null, 2, null);
            Double subTotal = financialInfo.getSubTotal();
            double dDoubleValue = FolioConstants.AMOUNT_ZERO;
            String str = CurrencyFormat.format(new BigDecimal(subTotal != null ? subTotal.doubleValue() : 0.0d));
            Integer numValueOf = Integer.valueOf(R$dimen.zero_dimen);
            Boolean bool = Boolean.FALSE;
            AccessibilityUtils accessibilityUtils2 = AccessibilityUtils.INSTANCE;
            Double subTotal2 = financialInfo.getSubTotal();
            arrayList.add(new LabelViewRM(new LabelModel(string$default, str, null, null, null, numValueOf, null, null, null, null, bool, accessibilityUtils2.getAccessibilityCompatibleCurrencyText(new BigDecimal(subTotal2 != null ? subTotal2.doubleValue() : 0.0d)), null, null, null, 29660, null)));
            Double tax = financialInfo.getTax();
            if (tax != null) {
                double dDoubleValue2 = tax.doubleValue();
                objArr = null;
                accessibilityUtils = accessibilityUtils2;
                arrayList.add(new LabelViewRM(new LabelModel(ResourceProvider.getString$default(resourceProvider, R$string.taxes_and_fees, null, 2, null), CurrencyFormat.format(new BigDecimal(dDoubleValue2)), null, null, null, Integer.valueOf(R$dimen.zero_dimen), null, null, null, null, bool, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(dDoubleValue2)), null, null, null, 29660, null)));
            } else {
                accessibilityUtils = accessibilityUtils2;
                objArr = null;
            }
            AutoGratuity autoGratuity = financialInfo.getAutoGratuity();
            if (autoGratuity != null) {
                String name = autoGratuity.getName();
                Double amount3 = autoGratuity.getAmount();
                String str2 = CurrencyFormat.format(new BigDecimal(amount3 != null ? amount3.doubleValue() : 0.0d));
                Integer numValueOf2 = Integer.valueOf(R$dimen.zero_dimen);
                Double amount4 = autoGratuity.getAmount();
                arrayList.add(new LabelViewRM(new LabelModel(name, str2, null, null, null, numValueOf2, null, null, null, null, bool, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(amount4 != null ? amount4.doubleValue() : 0.0d)), null, null, null, 29660, null)));
            }
            AdditionalGratuity additionalGratuity = financialInfo.getAdditionalGratuity();
            if (additionalGratuity != null) {
                String name2 = additionalGratuity.getName();
                if (name2 == null) {
                    name2 = "";
                }
                String str3 = name2;
                AdditionalGratuity additionalGratuity2 = financialInfo.getAdditionalGratuity();
                String str4 = CurrencyFormat.format(new BigDecimal((additionalGratuity2 == null || (amount2 = additionalGratuity2.getAmount()) == null) ? 0.0d : amount2.doubleValue()));
                Integer numValueOf3 = Integer.valueOf(R$dimen.zero_dimen);
                AdditionalGratuity additionalGratuity3 = financialInfo.getAdditionalGratuity();
                if (additionalGratuity3 != null && (amount = additionalGratuity3.getAmount()) != null) {
                    dDoubleValue = amount.doubleValue();
                }
                arrayList.add(new LabelViewRM(new LabelModel(str3, str4, null, null, null, numValueOf3, null, null, null, null, bool, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(dDoubleValue)), null, null, null, 29660, null)));
            }
            Double totalCharge = financialInfo.getTotalCharge();
            if (totalCharge != null) {
                double dDoubleValue3 = totalCharge.doubleValue();
                arrayList.addAll(CollectionsKt.listOf(new Object[]{new ListItemDividerRM(false, Integer.valueOf(R$color.snowball_grey_inactive), Integer.valueOf(R$dimen.margin_normal), null, null, 24, null), new LabelViewRM(new LabelModel(ResourceProvider.getString$default(resourceProvider, R$string.total, objArr, 2, objArr), CurrencyFormat.format(new BigDecimal(dDoubleValue3)), null, null, Integer.valueOf(R$dimen.margin_small), Integer.valueOf(R$dimen.margin_small), null, null, null, null, bool, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(dDoubleValue3)), null, null, null, 29644, null)), new ListItemDividerRM(false, Integer.valueOf(R$color.snowball_grey_inactive), null, Integer.valueOf(R$dimen.margin_small), null, 20, null)}));
            }
        }
        return arrayList;
    }

    static /* synthetic */ RecyclerViewType getTransactionDetailsTippingRM$default(FolioUtils folioUtils, boolean z, String str, String str2, String str3, String str4, String str5, String str6, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 128) != 0) {
            z2 = false;
        }
        if ((i & 256) != 0) {
            z3 = false;
        }
        return folioUtils.getTransactionDetailsTippingRM(z, str, str2, str3, str4, str5, str6, z2, z3);
    }

    private final RecyclerViewType getTransactionDetailsTippingRM(boolean isConfirmButtonEnabled, String addTipLabel, String confirmCtaLabel, String expireTime, String addAdjustButtonAccessibility, String expiryDisclaimerAccessibility, String confirmButtonAccessibility, boolean isTipButtonFocusedForAccessibility, boolean isConfirmButtonFocusedForAccessibility) {
        int i = R$dimen.margin_normal;
        return new TransactionTipViewRM(addTipLabel, confirmCtaLabel, expireTime, isConfirmButtonEnabled, addAdjustButtonAccessibility, expiryDisclaimerAccessibility, confirmButtonAccessibility, isTipButtonFocusedForAccessibility, isConfirmButtonFocusedForAccessibility, Integer.valueOf(i), Integer.valueOf(i));
    }

    /* JADX WARN: Code duplicated, block: B:88:0x018e  */
    private final List<RecyclerViewType> getTransactionDetailsPurchaseRMs(Order order, Details details, ResourceProvider resourceProvider, DetailsAccessibility detailsAccessibility) {
        String date;
        String date2;
        String employeeName;
        String strAddWhiteSpaceBetweenLetters;
        Collection collectionEmptyList;
        String strAddWhiteSpaceBetweenLetters2;
        List<ItemDetail> itemDetails;
        String productName;
        Long employeeNo;
        String string;
        Long employeeNo2;
        String string2;
        String employeeName2;
        LedgerDetails ledgerDetails;
        String description;
        String detailsHeader;
        String detailsHeader2;
        Date serviceTime;
        PurchaseDetails purchaseDetails = order.getPurchaseDetails();
        if (purchaseDetails == null || (serviceTime = purchaseDetails.getServiceTime()) == null) {
            date = null;
            date2 = null;
        } else {
            date2 = DateUtils.formatDate(serviceTime, FolioConstants.PATTERN_DISPLAY_TIME);
            date = DateUtils.formatDate(serviceTime, FolioConstants.PATTERN_DISPLAY_DATE);
        }
        ArrayList arrayList = new ArrayList();
        String str = "";
        if (details != null && (detailsHeader = details.getDetailsHeader()) != null) {
            int i = R$string.accessibility_label_comma_separate_heading;
            if (detailsAccessibility == null || (detailsHeader2 = detailsAccessibility.getDetailsHeader()) == null) {
                detailsHeader2 = "";
            }
            arrayList.add(new CommonTitleViewRM(detailsHeader, resourceProvider.getString(i, detailsHeader2), Integer.valueOf(Intrinsics.areEqual(order.getGratuityEligible(), Boolean.TRUE) ? R$dimen.margin_small : R$dimen.margin_normal), Integer.valueOf(R$dimen.margin_small), null, null, null, null, Integer.valueOf(R$id.details_header_tv), null, 752, null));
        }
        PurchaseDetails purchaseDetails2 = order.getPurchaseDetails();
        String str2 = (purchaseDetails2 == null || (description = purchaseDetails2.getDescription()) == null) ? "" : description;
        String str3 = date2 == null ? "" : date2;
        String str4 = date == null ? "" : date;
        List<LedgerDetails> ledgerDetails2 = order.getLedgerDetails();
        String str5 = (ledgerDetails2 == null || (ledgerDetails = (LedgerDetails) CollectionsKt.firstOrNull(ledgerDetails2)) == null) ? null : ledgerDetails.getType() + ": " + ledgerDetails.getCheck();
        CrewMember crewMember = order.getCrewMember();
        String str6 = (crewMember == null || (employeeName2 = crewMember.getEmployeeName()) == null) ? "" : employeeName2;
        CrewMember crewMember2 = order.getCrewMember();
        String str7 = (crewMember2 == null || (employeeNo2 = crewMember2.getEmployeeNo()) == null || (string2 = employeeNo2.toString()) == null) ? "" : string2;
        Boolean bool = Boolean.TRUE;
        int i2 = R$string.accessibility_transaction_crew_name;
        CrewMember crewMember3 = order.getCrewMember();
        if (crewMember3 == null || (employeeName = crewMember3.getEmployeeName()) == null) {
            employeeName = "";
        }
        String string3 = resourceProvider.getString(i2, employeeName);
        int i3 = R$string.accessibility_transaction_crew_id;
        CrewMember crewMember4 = order.getCrewMember();
        if (crewMember4 == null || (employeeNo = crewMember4.getEmployeeNo()) == null || (string = employeeNo.toString()) == null || (strAddWhiteSpaceBetweenLetters = StringUtils.addWhiteSpaceBetweenLetters(string)) == null) {
            strAddWhiteSpaceBetweenLetters = "";
        }
        arrayList.add(new PurchaseDetailsVendorRM(new PurchaseDetailsVendorModel(str2, null, null, str3, str4, str5, str6, str7, bool, null, string3, resourceProvider.getString(i3, strAddWhiteSpaceBetweenLetters), null, null, Integer.valueOf(R$dimen.margin_small), false, false, 111110, null)));
        PurchaseDetails purchaseDetails3 = order.getPurchaseDetails();
        if (purchaseDetails3 == null || (itemDetails = purchaseDetails3.getItemDetails()) == null) {
            collectionEmptyList = CollectionsKt.emptyList();
        } else {
            List<ItemDetail> list = itemDetails;
            collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ItemDetail itemDetail : list) {
                Integer quantity = itemDetail.getQuantity();
                if (quantity != null) {
                    int iIntValue = quantity.intValue();
                    int i4 = R$string.transaction_quantity_and_name;
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    String productName2 = itemDetail.getProductName();
                    if (productName2 == null) {
                        productName2 = "";
                    }
                    productName = resourceProvider.getString(i4, numValueOf, productName2);
                    if (productName == null) {
                        productName = itemDetail.getProductName();
                    }
                } else {
                    productName = itemDetail.getProductName();
                }
                String str8 = productName;
                Double totalPrice = itemDetail.getTotalPrice();
                double dDoubleValue = FolioConstants.AMOUNT_ZERO;
                String str9 = CurrencyFormat.format(new BigDecimal(totalPrice != null ? totalPrice.doubleValue() : 0.0d));
                AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
                Double totalPrice2 = itemDetail.getTotalPrice();
                if (totalPrice2 != null) {
                    dDoubleValue = totalPrice2.doubleValue();
                }
                collectionEmptyList.add(new PurchaseDetailsVendorRM(new PurchaseDetailsVendorModel(str8, str9, itemDetail.getProductId(), null, null, null, null, null, Boolean.FALSE, null, null, null, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(dDoubleValue)), null, null, false, true, 61176, null)));
            }
        }
        arrayList.addAll(collectionEmptyList);
        String personName = order.getPersonName();
        if (personName != null) {
            String cabin = order.getCabin();
            String string4 = cabin != null ? resourceProvider.getString(R$string.transaction_stateroom_number, cabin) : null;
            Boolean bool2 = Boolean.FALSE;
            int i5 = R$string.accessibility_transaction_guest_info;
            int i6 = R$string.transaction_stateroom_number;
            String cabin2 = order.getCabin();
            if (cabin2 != null && (strAddWhiteSpaceBetweenLetters2 = StringUtils.addWhiteSpaceBetweenLetters(cabin2)) != null) {
                str = strAddWhiteSpaceBetweenLetters2;
            }
            arrayList.add(new PurchaseDetailsVendorRM(new PurchaseDetailsVendorModel(null, null, null, string4, personName, null, null, null, bool2, resourceProvider.getString(i5, resourceProvider.getString(i6, str), personName), null, null, null, Integer.valueOf(R$dimen.margin_small), null, true, false, 89319, null)));
        }
        arrayList.add(new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_normal), null, 2, null));
        return arrayList;
    }

    private final RecyclerViewType buildRecentNoPurchasesErrorRM(ResourceProvider resourceProvider) {
        String string$default = ResourceProvider.getString$default(resourceProvider, R$string.recent_page_no_purchases_error_message, null, 2, null);
        String string$default2 = ResourceProvider.getString$default(resourceProvider, R$string.dcl_logo_error_icon, null, 2, null);
        int i = R$dimen.font_size_30;
        int i2 = R$color.polaris_inactive_teal;
        int i3 = R$dimen.zero_dimen;
        int i4 = R$dimen.margin_normal;
        return new MessageWithIconViewRM(new MessageWithIcon(string$default, string$default2, null, null, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2), null, 524, null));
    }

    public final FolioHomeScreenData getFolioHomeScreenData(HomeScreenContent.RecentTransactionsModel recentTransactionsModel) {
        Intrinsics.checkNotNullParameter(recentTransactionsModel, "recentTransactionsModel");
        Type type = new TypeToken<List<? extends Order>>() { // from class: com.go.disney.disneycruise.onboard.folio.utils.FolioUtils$getFolioHomeScreenData$listType$1
        }.getType();
        FolioConstants folioConstants = FolioConstants.INSTANCE;
        Gson folioGson = folioConstants.getFolioGson();
        JsonElement content = recentTransactionsModel.getContent();
        Content content2 = (Content) (folioGson == null ? folioGson.fromJson(content, Content.class) : GsonInstrumentation.fromJson(folioGson, content, Content.class));
        Gson folioGson2 = folioConstants.getFolioGson();
        JsonElement contentAccessibility = recentTransactionsModel.getContentAccessibility();
        ContentAccessibility contentAccessibility2 = (ContentAccessibility) (folioGson2 == null ? folioGson2.fromJson(contentAccessibility, ContentAccessibility.class) : GsonInstrumentation.fromJson(folioGson2, contentAccessibility, ContentAccessibility.class));
        Gson folioGson3 = folioConstants.getFolioGson();
        JsonElement ctaButton = recentTransactionsModel.getCtaButton();
        ContentCTA contentCTA = (ContentCTA) (folioGson3 == null ? folioGson3.fromJson(ctaButton, ContentCTA.class) : GsonInstrumentation.fromJson(folioGson3, ctaButton, ContentCTA.class));
        Gson folioGson4 = folioConstants.getFolioGson();
        JsonElement orders = recentTransactionsModel.getOrders();
        return new FolioHomeScreenData(0, content2, contentAccessibility2, (List) (folioGson4 == null ? folioGson4.fromJson(orders, type) : GsonInstrumentation.fromJson(folioGson4, orders, type)), contentCTA, 1, null);
    }

    public final List<RecyclerViewType> getGratuityHalfStackHeaderRMs(ResourceProvider resourceProvider, GratuityHalfStackHeaderData headerData) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(headerData, "headerData");
        MediaData gratuityHeaderMedia = headerData.getGratuityHeaderMedia();
        String url = gratuityHeaderMedia != null ? gratuityHeaderMedia.getUrl() : null;
        int i = R$dimen.margin_normal;
        String string$default = ResourceProvider.getString$default(resourceProvider, R$string.gratuity_half_stack_header_image_ratio, null, 2, null);
        MediaData gratuityHeaderMedia2 = headerData.getGratuityHeaderMedia();
        return CollectionsKt.mutableListOf(new GratuityHeaderImageViewRM[]{new GratuityHeaderImageViewRM(new GratuityHeaderImage(url, 0, i, i, i, i, 0, string$default, gratuityHeaderMedia2 != null ? gratuityHeaderMedia2.getAlt() : null, false, 578, null))});
    }

    public final List<RecyclerViewType> getGratuityHalfStackContentRMs(GratuityHalfStackContentState gratuityHalfStackContentState, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(gratuityHalfStackContentState, "gratuityHalfStackContentState");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        ArrayList arrayList = new ArrayList();
        LabelViewRM autoGratuityRM = gratuityHalfStackContentState.getAutoGratuityRM();
        if (autoGratuityRM != null) {
            arrayList.add(autoGratuityRM);
        }
        LabelViewRM additionalGratuityRM = gratuityHalfStackContentState.getAdditionalGratuityRM();
        if (additionalGratuityRM != null) {
            arrayList.add(additionalGratuityRM);
        }
        arrayList.add(getTipSelectorRM(gratuityHalfStackContentState.getTipSelectorViewState(), ResourceProvider.getString$default(resourceProvider, R$string.accessibility_tip_selector, null, 2, null), ResourceProvider.getString$default(resourceProvider, R$string.accessibility_other_amount_content_description, null, 2, null)));
        arrayList.add(getGratuityHalfStackDividerRM());
        LabelViewRM totalRM = gratuityHalfStackContentState.getTotalRM();
        if (totalRM != null) {
            arrayList.add(totalRM);
        }
        arrayList.add(getGratuityHalfStackDividerRM());
        return arrayList;
    }

    private final LabelViewRM getAutoGratuityRM(AutoGratuity autoGratuity) {
        String name = autoGratuity.getName();
        Double amount = autoGratuity.getAmount();
        double dDoubleValue = FolioConstants.AMOUNT_ZERO;
        String str = CurrencyFormat.format(new BigDecimal(amount != null ? amount.doubleValue() : 0.0d));
        int i = R$dimen.margin_xsmall;
        int i2 = R$style.TextAppearance_LuxLite_E_3_MG;
        int i3 = R$id.included_gratuity_tv;
        int i4 = R$id.included_gratuity_value_tv;
        String name2 = autoGratuity.getName();
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
        Double amount2 = autoGratuity.getAmount();
        if (amount2 != null) {
            dDoubleValue = amount2.doubleValue();
        }
        return new LabelViewRM(new LabelModel(name, str, Integer.valueOf(i2), Integer.valueOf(i2), null, Integer.valueOf(i), null, null, Integer.valueOf(i3), Integer.valueOf(i4), Boolean.FALSE, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(dDoubleValue)), name2, null, null, 24784, null));
    }

    private final LabelViewRM getAdditionalGratuityRM(AdditionalGratuity additionalGratuity) {
        String name = additionalGratuity.getName();
        Double amount = additionalGratuity.getAmount();
        double dDoubleValue = FolioConstants.AMOUNT_ZERO;
        String str = CurrencyFormat.format(new BigDecimal(amount != null ? amount.doubleValue() : 0.0d));
        int i = R$style.TextAppearance_LuxLite_E_3_MG;
        int i2 = R$id.additional_tip_tv;
        int i3 = R$id.additional_tip_value_tv;
        String name2 = additionalGratuity.getName();
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
        Double amount2 = additionalGratuity.getAmount();
        if (amount2 != null) {
            dDoubleValue = amount2.doubleValue();
        }
        return new LabelViewRM(new LabelModel(name, str, Integer.valueOf(i), Integer.valueOf(i), null, null, null, null, Integer.valueOf(i2), Integer.valueOf(i3), Boolean.FALSE, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(dDoubleValue)), name2, null, null, 24816, null));
    }

    private final LabelViewRM getGratuityTotalRM(GratuityHalfStackContentData contentData, ResourceProvider resourceProvider) {
        String string$default = ResourceProvider.getString$default(resourceProvider, R$string.gratuity_total, null, 2, null);
        Double totalCharge = contentData.getTotalCharge();
        double dDoubleValue = FolioConstants.AMOUNT_ZERO;
        String str = CurrencyFormat.format(new BigDecimal(totalCharge != null ? totalCharge.doubleValue() : 0.0d));
        int i = R.dimen.medium_margin;
        int i2 = R$style.TextAvenir_B_3_N;
        int i3 = R$id.total_tv;
        int i4 = R$id.total_value_tv;
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
        Double totalCharge2 = contentData.getTotalCharge();
        if (totalCharge2 != null) {
            dDoubleValue = totalCharge2.doubleValue();
        }
        return new LabelViewRM(new LabelModel(string$default, str, Integer.valueOf(i2), Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i), null, null, Integer.valueOf(i3), Integer.valueOf(i4), Boolean.FALSE, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(dDoubleValue)), null, null, null, 28864, null));
    }

    private final TipSelectorViewRM getTipSelectorRM(TipSelectorViewState tipSelectorViewState, String tipSelectorRootContentDescription, String otherAmountContentDescription) {
        return new TipSelectorViewRM(tipSelectorViewState, tipSelectorRootContentDescription, otherAmountContentDescription);
    }

    private final ListItemDividerRM getGratuityHalfStackDividerRM() {
        return new ListItemDividerRM(true, Integer.valueOf(R$color.polaris_chrome_grey), null, null, null, 28, null);
    }

    public final List<FixedTipAreaViewRM> getFixedTipRMs(List<GratuityOption> gratuityOptions, boolean enabledAccessibilityFocusForFixedTipAmount, ResourceProvider resourceProvider) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(gratuityOptions, "gratuityOptions");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        ArrayList arrayList = new ArrayList();
        List<GratuityOption> list = gratuityOptions;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Iterator it = list.iterator(); it.hasNext(); it = it) {
            GratuityOption gratuityOption = (GratuityOption) it.next();
            String label = gratuityOption.getLabel();
            boolean isSelected = gratuityOption.getIsSelected();
            Double value = gratuityOption.getValue();
            double dDoubleValue = value != null ? value.doubleValue() : 0.0d;
            int i = R$color.luxlite_hover_teal;
            int i2 = R$style.Polaris_TextAvenir_B_3_P;
            int i3 = R$style.TipSelectorSelectedTextAppearance;
            int i4 = R$color.luxlite_background_teal;
            if (gratuityOption.getIsSelected()) {
                if (Intrinsics.areEqual(gratuityOption.getValue(), FolioConstants.AMOUNT_ZERO)) {
                    i = i;
                    label = label;
                    string2 = "";
                } else {
                    int i5 = R$string.accessibility_description_button_selected_additional_gratuity;
                    AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
                    Double value2 = gratuityOption.getValue();
                    string2 = resourceProvider.getString(i5, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(value2 != null ? value2.doubleValue() : FolioConstants.AMOUNT_ZERO)));
                }
                int i6 = R$string.accessibility_description_button_selected;
                String label2 = gratuityOption.getLabel();
                if (label2 == null) {
                    label2 = "";
                }
                string = resourceProvider.getString(i6, label2, string2);
            } else {
                i = i;
                label = label;
                int i7 = R$string.accessibility_description_button;
                String label3 = gratuityOption.getLabel();
                string = resourceProvider.getString(i7, label3 != null ? label3 : "");
            }
            arrayList2.add(new FixedTipAreaViewRM(new FixedTipViewState(label, dDoubleValue, isSelected, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), string, gratuityOption.getIsSelected() && enabledAccessibilityFocusForFixedTipAmount)));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static /* synthetic */ List getGratuityHalfStackFooterRMs$default(FolioUtils folioUtils, ResourceProvider resourceProvider, boolean z, boolean z2, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            obj = null;
        }
        return folioUtils.getGratuityHalfStackFooterRMs(resourceProvider, z, z2, obj);
    }

    public final List<RecyclerViewType> getGratuityHalfStackFooterRMs(ResourceProvider resourceProvider, boolean isButtonsVisible, boolean isPrimaryButtonEnabled, Object primaryButtonActionData) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        if (isButtonsVisible) {
            return CollectionsKt.arrayListOf(new RecyclerViewType[]{new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_normal), null, 2, null), new ButtonsLayoutViewRM(CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(ResourceProvider.getString$default(resourceProvider, R$string.add_gratuity_cancel, null, 2, null), RoundedButtonTheme.PRIMARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, Integer.valueOf(R$dimen.margin_normal), Integer.valueOf(R$dimen.margin_xsmall), null, null, Integer.valueOf(R$id.add_gratuity_cancel), 824, null), new RoundedButtonModel(ResourceProvider.getString$default(resourceProvider, R$string.add_gratuity_done, null, 2, null), RoundedButtonTheme.SECONDARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_W), isPrimaryButtonEnabled, null, null, Integer.valueOf(R$dimen.margin_xsmall), Integer.valueOf(R$dimen.margin_normal), primaryButtonActionData, null, Integer.valueOf(R$id.add_gratuity_done), 560, null)})), new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_normal), null, 2, null)});
        }
        return CollectionsKt.emptyList();
    }

    public static /* synthetic */ List getConfirmTipHalfStackHeaderRM$default(FolioUtils folioUtils, Labels labels, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return folioUtils.getConfirmTipHalfStackHeaderRM(labels, str);
    }

    public final List<RecyclerViewType> getConfirmTipHalfStackHeaderRM(Labels confirmPinLabels, String titleContendDescription) {
        String title;
        if (confirmPinLabels == null || (title = confirmPinLabels.getTitle()) == null) {
            title = "";
        }
        return CollectionsKt.listOf(new HeaderHalfStackItem(title, titleContendDescription));
    }

    public final List<RecyclerViewType> getConfirmTipHalfStackContentRMs(ResourceProvider resourceProvider, AdditionalGratuity additionalGratuity, double total, String helpLabel, String url, String pinText, String errorText, Boolean isLocalError, FolioContent folioContent) {
        PinScreenAccessibility pinScreenAccessibility;
        Labels labels;
        PinScreen pinScreen;
        PinScreenButtons buttons;
        ContentCTA ctaHelpButton;
        String alt;
        PinScreenAccessibility pinScreenAccessibility2;
        Labels labels2;
        Double amount;
        Double amount2;
        Double amount3;
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        ArrayList arrayList = new ArrayList();
        String total2 = null;
        String name = additionalGratuity != null ? additionalGratuity.getName() : null;
        String str = CurrencyFormat.format(new BigDecimal((additionalGratuity == null || (amount3 = additionalGratuity.getAmount()) == null) ? 0.0d : amount3.doubleValue()));
        int i = R$dimen.margin_normal;
        int i2 = R$style.TextAppearance_LuxLite_E_3_MG;
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
        String accessibilityCompatibleCurrencyText = accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal((additionalGratuity == null || (amount2 = additionalGratuity.getAmount()) == null) ? 0.0d : amount2.doubleValue()));
        Integer numValueOf = Integer.valueOf(i2);
        Integer numValueOf2 = Integer.valueOf(i2);
        Integer numValueOf3 = Integer.valueOf(i);
        Integer numValueOf4 = Integer.valueOf(i);
        Boolean bool = Boolean.FALSE;
        arrayList.add(new LabelViewRM(new LabelModel(name, str, numValueOf, numValueOf2, numValueOf3, numValueOf4, null, null, null, null, bool, accessibilityCompatibleCurrencyText, null, null, null, 29632, null)));
        if (((additionalGratuity == null || (amount = additionalGratuity.getAmount()) == null) ? 0.0d : amount.doubleValue()) > FolioConstants.AMOUNT_ZERO) {
            String string$default = ResourceProvider.getString$default(resourceProvider, R$string.purchase_pin, null, 2, null);
            String str2 = "";
            String str3 = helpLabel == null ? "" : helpLabel;
            String pinPlaceholder = (folioContent == null || (pinScreenAccessibility2 = folioContent.getPinScreenAccessibility()) == null || (labels2 = pinScreenAccessibility2.getLabels()) == null) ? null : labels2.getPinPlaceholder();
            int i3 = R$string.accessibility_label_comma_separate_link;
            if (folioContent != null && (pinScreen = folioContent.getPinScreen()) != null && (buttons = pinScreen.getButtons()) != null && (ctaHelpButton = buttons.getCtaHelpButton()) != null && (alt = ctaHelpButton.getAlt()) != null) {
                str2 = alt;
            }
            arrayList.add(new PurchasePinViewRM(new PurchasePinModel(string$default, str3, pinText, errorText, null, isLocalError, pinPlaceholder, resourceProvider.getString(i3, str2), null, null, null, 1808, null), url, null, 4, null));
        }
        arrayList.add(new ListItemDividerRM(true, Integer.valueOf(R$color.polaris_chrome_grey), null, null, null, 28, null));
        String string$default2 = ResourceProvider.getString$default(resourceProvider, R$string.gratuity_total, null, 2, null);
        String str4 = CurrencyFormat.format(new BigDecimal(total));
        int i4 = R.dimen.medium_margin;
        int i5 = R$style.TextAvenir_B_3_N;
        if (folioContent != null && (pinScreenAccessibility = folioContent.getPinScreenAccessibility()) != null && (labels = pinScreenAccessibility.getLabels()) != null) {
            total2 = labels.getTotal();
        }
        arrayList.add(new LabelViewRM(new LabelModel(string$default2, str4, Integer.valueOf(i5), Integer.valueOf(i5), Integer.valueOf(i4), Integer.valueOf(i4), null, null, null, null, bool, accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(total)), total2, null, null, 25536, null)));
        arrayList.add(new ListItemDividerRM(true, Integer.valueOf(R$color.polaris_chrome_grey), null, null, null, 28, null));
        return arrayList;
    }

    public static /* synthetic */ List getConfirmTipHalfStackFooterRMs$default(FolioUtils folioUtils, ResourceProvider resourceProvider, boolean z, boolean z2, String str, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        return folioUtils.getConfirmTipHalfStackFooterRMs(resourceProvider, z, z2, str, str2);
    }

    public final List<RecyclerViewType> getConfirmTipHalfStackFooterRMs(ResourceProvider resourceProvider, boolean isSubmitCTAEnabled, boolean isCloseCTAEnabled, String cancelCtaContentDescription, String confirmCtaContentDescription) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        return CollectionsKt.listOf(new RecyclerViewType[]{new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_normal), null, 2, null), new ButtonsLayoutViewRM(CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(ResourceProvider.getString$default(resourceProvider, R$string.close_button, null, 2, null), RoundedButtonTheme.PRIMARY, null, isCloseCTAEnabled, null, cancelCtaContentDescription, Integer.valueOf(R$dimen.margin_normal), Integer.valueOf(R$dimen.margin_xsmall), null, null, Integer.valueOf(R$id.pin_auth_cancel), 788, null), new RoundedButtonModel(ResourceProvider.getString$default(resourceProvider, R$string.confirm, null, 2, null), RoundedButtonTheme.SECONDARY, null, isSubmitCTAEnabled, null, confirmCtaContentDescription, Integer.valueOf(R$dimen.margin_xsmall), Integer.valueOf(R$dimen.margin_normal), new ConfirmTipActionModel(null, 1, null), null, Integer.valueOf(R$id.pin_auth_done), 532, null)})), new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_normal), null, 2, null)});
    }

    public final List<GuestOrderData> getOverviewGuestOrderData(List<PersonDetail> personalDetails, FolioContent folioContent, ResourceProvider resourceProvider) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        if (personalDetails == null) {
            return null;
        }
        List<PersonDetail> list = personalDetails;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PersonDetail personDetail : list) {
            List<Order> order = personDetail.getOrder();
            if (order != null) {
                List<Order> list2 = order;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(INSTANCE.getGuestTransactionViewState((Order) it.next(), folioContent, resourceProvider));
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(new GuestOrderData(personDetail.getGuest(), arrayList, personDetail.getBalanceAmount()));
        }
        return arrayList2;
    }

    private final FolioTransactionViewState getGuestTransactionViewState(Order order, FolioContent folioContent, ResourceProvider resourceProvider) {
        Overview overview;
        String alt;
        FinancialInfo financialInfo;
        PurchaseDetails purchaseDetails;
        FolioTransactionViewState folioTransactionViewState = new FolioTransactionViewState(null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, 32767, null);
        if (order != null && (purchaseDetails = order.getPurchaseDetails()) != null) {
            String description = purchaseDetails.getDescription();
            if (description != null) {
                folioTransactionViewState.setTitleText(description);
            }
            Date serviceTime = purchaseDetails.getServiceTime();
            if (serviceTime != null) {
                folioTransactionViewState.setTransactionDate(serviceTime);
                folioTransactionViewState.setTransactionTime(serviceTime);
            }
        }
        if (order != null && (financialInfo = order.getFinancialInfo()) != null) {
            Double totalCharge = financialInfo.getTotalCharge();
            if (totalCharge != null) {
                double dDoubleValue = totalCharge.doubleValue();
                folioTransactionViewState.setAmountText(CurrencyFormat.format(BigDecimal.valueOf(dDoubleValue)));
                AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(dDoubleValue);
                Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
                folioTransactionViewState.setAmountTextContentDescription(accessibilityUtils.getAccessibilityCompatibleCurrencyText(bigDecimalValueOf));
            }
            String type = financialInfo.getType();
            if (type != null) {
                folioTransactionViewState.setTransactionType(type);
            }
        }
        if (folioContent != null && (overview = folioContent.getOverview()) != null) {
            String labelCtaAddTip = overview.getLabelCtaAddTip();
            if (labelCtaAddTip != null) {
                folioTransactionViewState.setAddTipCtaText(labelCtaAddTip);
            }
            ContentCTA ctaButton = overview.getCtaButton();
            if (ctaButton != null && (alt = ctaButton.getAlt()) != null) {
                folioTransactionViewState.setAddTipCtaContentDescription(resourceProvider.getString(R$string.accessibility_label_comma_separate_link, alt));
            }
        }
        folioTransactionViewState.setAddTipCtaVisible((order != null ? Intrinsics.areEqual(order.getGratuityEligible(), Boolean.TRUE) : false) && order.getOrderId() != null);
        folioTransactionViewState.setViewDetailsCtaVisible((order != null ? order.getOrderId() : null) != null);
        folioTransactionViewState.setAddTipCtaActionData(order);
        folioTransactionViewState.setViewDetailsCtaActionData(order);
        folioTransactionViewState.setViewDetailsCtaContentDescription(resourceProvider.getString(R$string.accessibility_label_comma_separate_link, ResourceProvider.getString$default(resourceProvider, R$string.view_details, null, 2, null)));
        return folioTransactionViewState;
    }

    public final List<FolioTransactionViewState> getOverviewPaymentTransactionViewStates(List<FolioPayment> paymentList) {
        if (paymentList == null) {
            return null;
        }
        List<FolioPayment> list = paymentList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FolioPayment folioPayment = (FolioPayment) obj;
            String description = folioPayment.getDescription();
            String type = folioPayment.getType();
            Date date = folioPayment.getDate();
            Date date2 = folioPayment.getDate();
            Double amount = folioPayment.getAmount();
            arrayList.add(new FolioTransactionViewState(description, date2, date, amount != null ? CurrencyFormat.format(BigDecimal.valueOf(amount.doubleValue())) : null, null, type, null, null, null, null, false, false, i != CollectionsKt.getLastIndex(paymentList), null, null, 28624, null));
            i = i2;
        }
        return arrayList;
    }

    public final List<GratuityOption> getSelectionUpdatedGratuityOptions(Integer tipPosition, List<GratuityOption> gratuityOptions, ResourceProvider resourceProvider) {
        List<GratuityOption> mutableList;
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        if (gratuityOptions == null || (mutableList = CollectionsKt.toMutableList(gratuityOptions)) == null) {
            return null;
        }
        mutableList.add(INSTANCE.getGratuityOptionNone(resourceProvider));
        int i = 0;
        for (Object obj : mutableList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((GratuityOption) obj).setSelected(tipPosition != null && i == tipPosition.intValue());
            i = i2;
        }
        return mutableList;
    }

    private final GratuityOption getGratuityOptionNone(ResourceProvider resourceProvider) {
        return new GratuityOption(ResourceProvider.getString$default(resourceProvider, R$string.gratuity_none, null, 2, null), Double.valueOf(FolioConstants.AMOUNT_ZERO));
    }

    public final GratuityHalfStackContentState getGratuityContentState(GratuityHalfStackContentData contentData, TipSelectorViewState tipSelectorViewState, ResourceProvider resourceProvider) {
        AdditionalGratuity additionalGratuity;
        AutoGratuity autoGratuity;
        Intrinsics.checkNotNullParameter(tipSelectorViewState, "tipSelectorViewState");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        return new GratuityHalfStackContentState((contentData == null || (autoGratuity = contentData.getAutoGratuity()) == null) ? null : INSTANCE.getAutoGratuityRM(autoGratuity), (contentData == null || (additionalGratuity = contentData.getAdditionalGratuity()) == null) ? null : INSTANCE.getAdditionalGratuityRM(additionalGratuity), contentData != null ? INSTANCE.getGratuityTotalRM(contentData, resourceProvider) : null, tipSelectorViewState);
    }

    public final int getAnalyticsAssetTime(Date serviceTime) {
        long dateDiff = serviceTime != null ? DateUtils.getDateDiff(serviceTime, OnBoardDateUtils.getCurrentDate(), TimeUnit.MINUTES) : 0L;
        if (dateDiff <= 30) {
            return 30;
        }
        if (dateDiff <= 60) {
            return 60;
        }
        return dateDiff <= 90 ? 90 : 120;
    }
}
