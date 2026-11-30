package com.disney.wdpro.ma.orion.ui.experiences.banner;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusEligibility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.extensions.ListExtensionsKt;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerSmarterDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerStaticDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable.MessageStyle;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerCTADelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerMessageDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.ClickableConfig;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.CtaHeadingStyle;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.CtaTextStyle;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.FooterTextStyle;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerFooterModel;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardSmartBannerDrawerView;
import com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardSmartBannerView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import j3.g3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0004RSTQBs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J#\u0010(\u001a\u00020%*\u00020%2\u0006\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b+\u0010,J[\u00107\u001a\u0002062\u0006\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010%2\b\u00100\u001a\u0004\u0018\u00010!2\b\u00101\u001a\u0004\u0018\u00010!2\b\u00102\u001a\u0004\u0018\u00010%2\u0006\u00104\u001a\u0002032\n\b\u0002\u00105\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020!H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020!H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010;\u001a\u00020!H\u0002¢\u0006\u0004\b@\u0010AJ!\u0010D\u001a\u00020%2\b\u0010B\u001a\u0004\u0018\u00010%2\u0006\u0010C\u001a\u00020!H\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010KR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010LR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010MR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010NR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010OR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010KR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010KR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010P¨\u0006U"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/OrionTipBoardBannerTypeFactory;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "content", "Lkotlin/Function0;", "", "geniePlusBannerTask", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;", "eligibility", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "bannerDisplay", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "allParks", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;", "getContainerState", "onContainerStateChange", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "annotatedStringHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;)V", "", "qualifiesForSmarterBanner", "()Z", "qualifiesForStaticBanner", "isBannerDisabled", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$Model;", "getStaticBannerDelegateAdapterModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$Model;", "", "commonValue", "getStringWithCurlyBraces", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "oldText", "newText", "replace", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$Model;", "getSmarterBannerDelegateAdapterModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$Model;", "bannerCurrentCtaState", "bannerCurrentFooterState", "bannerCTACopy", "spanValue1", "spanValue2", "bannerCtaHeadingContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerContentV2;", "bannerCTAContent", "bannerFooterContent", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState;", "getDrawerViewTypes", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerContentV2;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerContentV2;)Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState;", "getParkNameString", "()Ljava/lang/String;", "state", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaTextStyle;", "getPurchasedCTAStyle", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaTextStyle;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/MessageStyle;", "getNotPurchasedStyle", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/MessageStyle;", "description", "parkCopy", "getExpandedDrawerDescriptionText", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getBannerModel", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "Lkotlin/jvm/functions/Function0;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "Companion", "BannerPurchasedCTAState", "BannerNotPurchasedState", "DynamicKeyPlaceHolder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardBannerTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardBannerTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/OrionTipBoardBannerTypeFactory\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,661:1\n126#2:662\n153#2,3:663\n126#2:673\n153#2,3:674\n126#2:679\n153#2,3:680\n126#2:690\n153#2,3:691\n536#3:666\n521#3,6:667\n536#3:683\n521#3,6:684\n37#4,2:677\n37#4,2:694\n1617#5,9:696\n1869#5:705\n295#5,2:706\n1870#5:709\n1626#5:710\n1#6:708\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardBannerTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/OrionTipBoardBannerTypeFactory\n*L\n119#1:662\n119#1:663,3\n144#1:673\n144#1:674,3\n259#1:679\n259#1:680,3\n291#1:690\n291#1:691,3\n131#1:666\n131#1:667,6\n278#1:683\n278#1:684,6\n181#1:677,2\n344#1:694,2\n427#1:696,9\n427#1:705\n428#1:706,2\n427#1:709\n427#1:710\n427#1:708\n*E\n"})
public final class OrionTipBoardBannerTypeFactory {

    @NotNull
    public static final String NOT_PURCHASED = "NOT_PURCHASED";

    @NotNull
    private static final String PARK_PLACEHOLDER = "{alternateGeniePlusParks}";

    @NotNull
    public static final String PURCHASED = "PURCHASED";

    @NotNull
    private final List<OrionParkUiModel> allParks;

    @NotNull
    private final OrionAnnotatedStringHelper annotatedStringHelper;

    @Nullable
    private final GeniePlusBannerDisplayDomainV2 bannerDisplay;

    @NotNull
    private final OrionTipBoardScreenContent content;

    @NotNull
    private final o crashHelper;

    @Nullable
    private final GeniePlusEligibility eligibility;

    @NotNull
    private final Function0<Unit> geniePlusBannerTask;

    @NotNull
    private final Function0<OrionTipBoardSmartBannerView.ContainerState> getContainerState;

    @NotNull
    private final Function0<Unit> onContainerStateChange;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;
    public static final int $stable = 8;

    @NotNull
    private static final Companion.Placeholder PRICE_PLACEHOLDER = new Companion.Placeholder("PRICE", "{purchasePrice}");

    @NotNull
    private static final Companion.Placeholder PURCHASE_LATER_TIME_PLACEHOLDER = new Companion.Placeholder("PURCHASE_LATER_TIME", "{purchaseLaterTime}");

    @NotNull
    private static final Companion.Placeholder TIME_PLACEHOLDER = new Companion.Placeholder("PURCHASE_LATER_TIME", "{time}");

    @NotNull
    private static final Companion.Placeholder BOOK_LATER_TIME_PLACEHOLDER = new Companion.Placeholder("BANNER_DISPLAY_TIME", "{bookLaterTime}");

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/OrionTipBoardBannerTypeFactory$BannerNotPurchasedState;", "", "<init>", "(Ljava/lang/String;I)V", "PURCHASE_TODAY", "PURCHASE_OR_COME_BACK_FOR_TOMORROW", "PURCHASE_FOR_TODAY_OR_TOMORROW", "PURCHASE_TOMORROW", "NOT_AVAILABLE_AT_ALL", "NOT_AVAILABLE_BUT_COME_BACK_FOR_TOMORROW", "PURCHASE_TODAY_WITH_PRICE", "PURCHASE_TOMORROW_WITH_PRICE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum BannerNotPurchasedState {
        PURCHASE_TODAY,
        PURCHASE_OR_COME_BACK_FOR_TOMORROW,
        PURCHASE_FOR_TODAY_OR_TOMORROW,
        PURCHASE_TOMORROW,
        NOT_AVAILABLE_AT_ALL,
        NOT_AVAILABLE_BUT_COME_BACK_FOR_TOMORROW,
        PURCHASE_TODAY_WITH_PRICE,
        PURCHASE_TOMORROW_WITH_PRICE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<BannerNotPurchasedState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/OrionTipBoardBannerTypeFactory$BannerPurchasedCTAState;", "", "<init>", "(Ljava/lang/String;I)V", "PURCHASE_ANOTHER", "PURCHASE_ANOTHER_OR_COME_BACK_FOR_TOMORROW", "NOT_AVAILABLE_BUT_COME_BACK_FOR_TOMORROW", "NOT_AVAILABLE_AT_ALL", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum BannerPurchasedCTAState {
        PURCHASE_ANOTHER,
        PURCHASE_ANOTHER_OR_COME_BACK_FOR_TOMORROW,
        NOT_AVAILABLE_BUT_COME_BACK_FOR_TOMORROW,
        NOT_AVAILABLE_AT_ALL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<BannerPurchasedCTAState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/OrionTipBoardBannerTypeFactory$DynamicKeyPlaceHolder;", "", "<init>", "(Ljava/lang/String;I)V", "BANNER_DISPLAY_TIME", "PURCHASE_LATER_TIME", "PRICE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DynamicKeyPlaceHolder {
        BANNER_DISPLAY_TIME,
        PURCHASE_LATER_TIME,
        PRICE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DynamicKeyPlaceHolder> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OrionTipBoardBannerTypeFactory(@NotNull o oVar, @NotNull OrionTipBoardScreenContent orionTipBoardScreenContent, @NotNull Function0<Unit> function0, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @Nullable GeniePlusEligibility geniePlusEligibility, @Nullable GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2, @NotNull List<OrionParkUiModel> list, @NotNull Function0<? extends OrionTipBoardSmartBannerView.ContainerState> function1, @NotNull Function0<Unit> function2, @NotNull OrionAnnotatedStringHelper orionAnnotatedStringHelper) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionTipBoardScreenContent, "content");
        Intrinsics.checkNotNullParameter(function0, "geniePlusBannerTask");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(list, "allParks");
        Intrinsics.checkNotNullParameter(function1, "getContainerState");
        Intrinsics.checkNotNullParameter(function2, "onContainerStateChange");
        Intrinsics.checkNotNullParameter(orionAnnotatedStringHelper, "annotatedStringHelper");
        this.crashHelper = oVar;
        this.content = orionTipBoardScreenContent;
        this.geniePlusBannerTask = function0;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.eligibility = geniePlusEligibility;
        this.bannerDisplay = geniePlusBannerDisplayDomainV2;
        this.allParks = list;
        this.getContainerState = function1;
        this.onContainerStateChange = function2;
        this.annotatedStringHelper = orionAnnotatedStringHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionTipBoardSmartBannerDrawerView.GeniePlusSmartBannerState getDrawerViewTypes(String bannerCurrentCtaState, String bannerCurrentFooterState, TextWithAccessibility bannerCTACopy, String spanValue1, String spanValue2, TextWithAccessibility bannerCtaHeadingContent, OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2 bannerCTAContent, OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2 bannerFooterContent) {
        TextWithAccessibility textWithAccessibility;
        MAAssetType placeHolder;
        ArrayList arrayList = new ArrayList();
        String parkNameString = getParkNameString();
        TextWithAccessibility expandedDrawerDescriptionText = getExpandedDrawerDescriptionText(bannerCtaHeadingContent, parkNameString);
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        arrayList.add(new OrionTipBoardSmartBannerMessageDelegateAdapter.Model(expandedDrawerDescriptionText, parkNameString, new CtaHeadingStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null), 18), this.annotatedStringHelper));
        if (bannerCTACopy != null && bannerCTACopy.getText().length() > 0) {
            arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType(MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 14, (DefaultConstructorMarker) null));
            MAAssetType ctaIconAsset = bannerCTAContent.getCtaIconAsset();
            ClickableConfig clickableConfig = !Intrinsics.areEqual(bannerCTAContent.isTappable(), Boolean.FALSE) ? new ClickableConfig(R.id.orion_tipboard_genie_plus_banner_purchase_another_click_id) : null;
            boolean z = bannerCurrentFooterState.length() > 0;
            if (bannerFooterContent == null || (textWithAccessibility = bannerFooterContent.getText()) == null) {
                textWithAccessibility = new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null);
            }
            if (bannerFooterContent == null || (placeHolder = bannerFooterContent.getAssetId()) == null) {
                placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
            }
            arrayList.add(new OrionTipBoardSmartBannerCTADelegateAdapter.Model(ctaIconAsset, bannerCTACopy, clickableConfig, spanValue1, spanValue2, getPurchasedCTAStyle(bannerCurrentCtaState), z, new OrionTipBoardSmartBannerFooterModel(textWithAccessibility, placeHolder, new FooterTextStyle(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 18, 8, (Object) null))), this.annotatedStringHelper));
        }
        return new OrionTipBoardSmartBannerDrawerView.GeniePlusSmartBannerState.ContentRetrieved(arrayList);
    }

    private final TextWithAccessibility getExpandedDrawerDescriptionText(TextWithAccessibility description, String parkCopy) {
        String str;
        String strReplace$default;
        String accessibilityText;
        String strReplace$default2;
        String text;
        String str2 = "";
        if (description != null && (text = description.getText()) != null) {
            str = parkCopy;
            strReplace$default = StringsKt.replace$default(text, PARK_PLACEHOLDER, str, false, 4, (Object) null);
            if (strReplace$default == null) {
            }
            if (description != null && (accessibilityText = description.getAccessibilityText()) != null && (strReplace$default2 = StringsKt.replace$default(accessibilityText, PARK_PLACEHOLDER, str, false, 4, (Object) null)) != null) {
                str2 = strReplace$default2;
            }
            return new TextWithAccessibility(strReplace$default, str2);
        }
        str = parkCopy;
        strReplace$default = "";
        if (description != null) {
            str2 = strReplace$default2;
        }
        return new TextWithAccessibility(strReplace$default, str2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final MessageStyle getNotPurchasedStyle(String state) {
        switch (state.hashCode()) {
            case -1752304170:
                if (state.equals("PURCHASE_OR_COME_BACK_FOR_TOMORROW")) {
                    MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
                    MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
                    g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 24, 8, (Object) null);
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
                    return new MessageStyle(g3Var, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, 17, 92, null);
                }
                break;
            case -1342713428:
                if (state.equals("PURCHASE_TOMORROW_WITH_PRICE")) {
                    MAHyperionTypography.Companion companion2 = MAHyperionTypography.Companion;
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight3 = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
                    MAHyperionColors mAHyperionColors2 = MAHyperionColors.INSTANCE;
                    return new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion2, hyperionFontWeight3, 16, mAHyperionColors2.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion2, hyperionFontWeight3, 16, mAHyperionColors2.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 24, null, 179, null);
                }
                break;
            case -1087737105:
                if (state.equals("PURCHASE_FOR_TODAY_OR_TOMORROW")) {
                    return new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, 24, null, 187, null);
                }
                break;
            case -469467464:
                if (state.equals("NOT_AVAILABLE_BUT_COME_BACK_FOR_TOMORROW")) {
                    MAHyperionTypography.Companion companion3 = MAHyperionTypography.Companion;
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight4 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
                    MAHyperionColors mAHyperionColors3 = MAHyperionColors.INSTANCE;
                    return new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion3, hyperionFontWeight4, 14, mAHyperionColors3.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion3, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, mAHyperionColors3.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 21, null, 179, null);
                }
                break;
            case 207431628:
                if (state.equals("PURCHASE_TODAY_WITH_PRICE")) {
                    MAHyperionTypography.Companion companion4 = MAHyperionTypography.Companion;
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight5 = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
                    MAHyperionColors mAHyperionColors4 = MAHyperionColors.INSTANCE;
                    return new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion4, hyperionFontWeight5, 16, mAHyperionColors4.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion4, hyperionFontWeight5, 16, mAHyperionColors4.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 24, null, 179, null);
                }
                break;
            case 485964931:
                if (state.equals("PURCHASE_TOMORROW")) {
                    return new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, 24, null, 187, null);
                }
                break;
            case 646609507:
                if (state.equals("PURCHASE_TODAY")) {
                    return new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, 24, null, 187, null);
                }
                break;
            case 1998435799:
                if (state.equals("NOT_AVAILABLE_AT_ALL")) {
                    return new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, 21, null, 187, null);
                }
                break;
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Other banner state: " + state));
        return new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, 24, null, 187, null);
    }

    private final String getParkNameString() {
        Object next;
        GeniePlusEligibility geniePlusEligibility = this.eligibility;
        GeniePlusEligibility.CurrentParkGeniePlusPurchase currentParkGeniePlusPurchase = geniePlusEligibility != null ? geniePlusEligibility.getCurrentParkGeniePlusPurchase() : null;
        if (!(currentParkGeniePlusPurchase instanceof GeniePlusEligibility.NotPurchasedForPark)) {
            return "";
        }
        List<String> purchasedParksIds = ((GeniePlusEligibility.NotPurchasedForPark) currentParkGeniePlusPurchase).getPurchasedParksIds();
        ArrayList arrayList = new ArrayList();
        for (String str : purchasedParksIds) {
            Iterator<T> it = this.allParks.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((OrionParkUiModel) next).getParkId(), str));
            OrionParkUiModel orionParkUiModel = (OrionParkUiModel) next;
            String parkName = orionParkUiModel != null ? orionParkUiModel.getParkName() : null;
            if (parkName != null) {
                arrayList.add(parkName);
            }
        }
        return !arrayList.isEmpty() ? ListExtensionsKt.joinToStringWithLastItemSeparator$default(arrayList, null, null, 3, null) : "[Error]";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final CtaTextStyle getPurchasedCTAStyle(String state) {
        switch (state.hashCode()) {
            case -1079140955:
                if (state.equals("PURCHASE_ANOTHER")) {
                    return new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 24, null, 22, null);
                }
                break;
            case -469467464:
                if (state.equals("NOT_AVAILABLE_BUT_COME_BACK_FOR_TOMORROW")) {
                    MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
                    MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
                    return new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, 21, null, 20, null);
                }
                break;
            case 1645828474:
                if (state.equals("PURCHASE_ANOTHER_OR_COME_BACK_FOR_TOMORROW")) {
                    MAHyperionTypography.Companion companion2 = MAHyperionTypography.Companion;
                    MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
                    MAHyperionColors mAHyperionColors2 = MAHyperionColors.INSTANCE;
                    return new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion2, hyperionFontWeight2, 16, mAHyperionColors2.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion2, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, mAHyperionColors2.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, 24, null, 20, null);
                }
                break;
            case 1998435799:
                if (state.equals("NOT_AVAILABLE_AT_ALL")) {
                    return new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 21, null, 22, null);
                }
                break;
        }
        return new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 21, null, 22, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionPurchaseBannerSmarterDelegateAdapter.Model getSmarterBannerDelegateAdapterModel() throws NoWhenBranchMatchedException {
        String str;
        OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2 tipBoardBannerContentV2;
        OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2 tipBoardBannerContentV3;
        String str2;
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2 = this.bannerDisplay;
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState geniePlusBannerState = geniePlusBannerDisplayDomainV2 != null ? geniePlusBannerDisplayDomainV2.getGeniePlusBannerState() : null;
        Intrinsics.checkNotNull(geniePlusBannerState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay");
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay geniePlusPurchasedBannerDisplay = (GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay) geniePlusBannerState;
        String bannerBookingSelectionDisplayState = geniePlusPurchasedBannerDisplay.getBannerBookingSelectionDisplayState();
        String bannerCTADisplayState = geniePlusPurchasedBannerDisplay.getBannerCTADisplayState();
        String purchasedFooterDisplayState = geniePlusPurchasedBannerDisplay.getPurchasedFooterDisplayState();
        boolean zIsBannerPurchased = this.bannerDisplay.isBannerPurchased();
        if (zIsBannerPurchased) {
            str = PURCHASED;
        } else {
            if (zIsBannerPurchased) {
                throw new NoWhenBranchMatchedException();
            }
            str = NOT_PURCHASED;
        }
        Map bannerBookingSelectionDisplayState2 = this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusPurchasedBannerStates().getBannerBookingSelectionDisplayState();
        if (bannerBookingSelectionDisplayState2 == null || (tipBoardBannerContentV2 = (OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2) bannerBookingSelectionDisplayState2.get(bannerBookingSelectionDisplayState)) == null) {
            o oVar = this.crashHelper;
            OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerPurchasedStateV2Content tipBoardGeniePlusPurchasedBannerStates = this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusPurchasedBannerStates();
            Map tipBoardGeniePlusNotPurchasedBannerStates = this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusNotPurchasedBannerStates();
            Map bannerBookingSelectionDisplayState3 = this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusPurchasedBannerStates().getBannerBookingSelectionDisplayState();
            oVar.recordHandledException(new IllegalStateException("No valid state for the Genie+ banner was found. Available key [" + str + "]. Banner state [" + bannerBookingSelectionDisplayState + "]. Available keys are: " + tipBoardGeniePlusPurchasedBannerStates + " and " + tipBoardGeniePlusNotPurchasedBannerStates + ". Banner keys are: " + (bannerBookingSelectionDisplayState3 != null ? bannerBookingSelectionDisplayState3.keySet() : null) + "."));
            return null;
        }
        Map bannerPurchaseCTA = this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusPurchasedBannerStates().getBannerPurchaseCTA();
        if (bannerPurchaseCTA == null || (tipBoardBannerContentV3 = (OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2) bannerPurchaseCTA.get(bannerCTADisplayState)) == null) {
            o oVar2 = this.crashHelper;
            OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerPurchasedStateV2Content tipBoardGeniePlusPurchasedBannerStates2 = this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusPurchasedBannerStates();
            Map tipBoardGeniePlusNotPurchasedBannerStates2 = this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusNotPurchasedBannerStates();
            Map bannerBookingSelectionDisplayState4 = this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusPurchasedBannerStates().getBannerBookingSelectionDisplayState();
            oVar2.recordHandledException(new IllegalStateException("No valid state for the Genie+ banner was found. Available key [" + str + "]. Banner state [" + bannerCTADisplayState + "]. Available keys are: " + tipBoardGeniePlusPurchasedBannerStates2 + " and " + tipBoardGeniePlusNotPurchasedBannerStates2 + ". Banner keys are: " + (bannerBookingSelectionDisplayState4 != null ? bannerBookingSelectionDisplayState4.keySet() : null) + "."));
            return null;
        }
        OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2 tipBoardBannerContentV4 = (OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2) this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusPurchasedBannerStates().getBannerPurchasedFooter().get(purchasedFooterDisplayState);
        TextWithAccessibility text = tipBoardBannerContentV2.getText();
        TextWithAccessibility description = tipBoardBannerContentV2.getDescription();
        TextWithAccessibility text2 = tipBoardBannerContentV3.getText();
        Map commonMappedKeys = this.content.getTipBoardBannerV2Content().getCommonMappedKeys();
        ArrayList arrayList = new ArrayList(commonMappedKeys.size());
        Object valueString = null;
        Object valueString2 = null;
        for (Map.Entry entry : commonMappedKeys.entrySet()) {
            String stringWithCurlyBraces = getStringWithCurlyBraces((String) entry.getKey());
            String str3 = bannerCTADisplayState;
            OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2 tipBoardBannerContentV5 = tipBoardBannerContentV3;
            String str4 = purchasedFooterDisplayState;
            if (StringsKt.contains$default(text.getText(), stringWithCurlyBraces, false, 2, (Object) null)) {
                TextWithAccessibility textWithAccessibilityReplace = replace(text, stringWithCurlyBraces, (String) entry.getValue());
                valueString2 = entry.getValue();
                text = textWithAccessibilityReplace;
            }
            if (StringsKt.contains$default(text2.getText(), stringWithCurlyBraces, false, 2, (Object) null)) {
                TextWithAccessibility textWithAccessibilityReplace2 = replace(text2, stringWithCurlyBraces, (String) entry.getValue());
                valueString = entry.getValue();
                text2 = textWithAccessibilityReplace2;
            }
            arrayList.add(Unit.INSTANCE);
            bannerCTADisplayState = str3;
            tipBoardBannerContentV3 = tipBoardBannerContentV5;
            purchasedFooterDisplayState = str4;
        }
        String str5 = bannerCTADisplayState;
        OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2 tipBoardBannerContentV6 = tipBoardBannerContentV3;
        String str6 = purchasedFooterDisplayState;
        Map tipBoardDynamicValue = this.bannerDisplay.getTipBoardDynamicValue();
        if (tipBoardDynamicValue != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry2 : tipBoardDynamicValue.entrySet()) {
                String str7 = (String) entry2.getKey();
                if (Intrinsics.areEqual(str7, "BANNER_DISPLAY_TIME") ? StringsKt.contains$default(text.getText(), BOOK_LATER_TIME_PLACEHOLDER.getKeyPlaceholderValue(), false, 2, (Object) null) : Intrinsics.areEqual(str7, "PURCHASE_LATER_TIME") ? StringsKt.contains$default(text2.getText(), TIME_PLACEHOLDER.getKeyPlaceholderValue(), false, 2, (Object) null) : StringsKt.contains$default(text.getText(), PRICE_PLACEHOLDER.getKeyPlaceholderValue(), false, 2, (Object) null)) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            String valueString3 = null;
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.DateTime dateTime = (ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain) entry3.getValue();
                if (!(dateTime instanceof ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.Data)) {
                    if (dateTime instanceof ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.DateTime) {
                        String str8 = (String) entry3.getKey();
                        Companion.Placeholder placeholder = BOOK_LATER_TIME_PLACEHOLDER;
                        if (Intrinsics.areEqual(str8, placeholder.getKeyValue())) {
                            ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.DateTime dateTime2 = dateTime;
                            text = replace(text, placeholder.getKeyPlaceholderValue(), dateTime2.getValueString());
                            valueString2 = dateTime2.getValueString();
                        } else {
                            Companion.Placeholder placeholder2 = TIME_PLACEHOLDER;
                            if (Intrinsics.areEqual(str8, placeholder2.getKeyValue())) {
                                ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.DateTime dateTime3 = dateTime;
                                TextWithAccessibility textWithAccessibilityReplace3 = replace(text2, placeholder2.getKeyPlaceholderValue(), dateTime3.getValueString());
                                CharSequence charSequence = (CharSequence) valueString;
                                if (charSequence == null || charSequence.length() == 0) {
                                    valueString = dateTime3.getValueString();
                                } else {
                                    valueString3 = dateTime3.getValueString();
                                }
                                text2 = textWithAccessibilityReplace3;
                            }
                        }
                    } else if (!(dateTime instanceof ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.Client)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                arrayList2.add(Unit.INSTANCE);
            }
            str2 = valueString3;
        } else {
            str2 = null;
        }
        TextWithAccessibility textWithAccessibility = text;
        TextWithAccessibility textWithAccessibility2 = text2;
        Function0<Unit> function0 = this.onContainerStateChange;
        OrionTipBoardSmartBannerDrawerView.GeniePlusSmartBannerState drawerViewTypes = getDrawerViewTypes(str5, str6, textWithAccessibility2, (String) valueString, str2, description, tipBoardBannerContentV6, tipBoardBannerContentV4);
        Function0<OrionTipBoardSmartBannerView.ContainerState> function1 = this.getContainerState;
        MAAssetType.MAImageAsset ctaIconAsset = tipBoardBannerContentV2.getCtaIconAsset();
        if (ctaIconAsset == null) {
            ctaIconAsset = OrionDefaultPeptasiaAssetTypes.INSTANCE.getRightCaret();
        }
        MAAssetType.MAImageAsset mAImageAsset = ctaIconAsset;
        OrionTipBoardScreenContent.TipBoardBannerBackgroundData tipBoardBannerBackgroundColor = this.content.getTipBoardBannerBackgroundColor();
        String gradientColorEnd = tipBoardBannerBackgroundColor != null ? tipBoardBannerBackgroundColor.getGradientColorEnd() : null;
        OrionTipBoardScreenContent.TipBoardBannerBackgroundData tipBoardBannerBackgroundColor2 = this.content.getTipBoardBannerBackgroundColor();
        OrionTipBoardSmartBannerDrawerView.DrawerConfig drawerConfig = new OrionTipBoardSmartBannerDrawerView.DrawerConfig(drawerViewTypes, mAImageAsset, function0, function1, tipBoardBannerBackgroundColor2 != null ? tipBoardBannerBackgroundColor2.getGradientColorStart() : null, gradientColorEnd);
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(StringsKt.contains$default(textWithAccessibility.getText(), "\n", false, 2, (Object) null) ? ((String[]) StringsKt.split$default(textWithAccessibility.getText(), new String[]{"\n"}, false, 0, 6, (Object) null).toArray(new String[0]))[0] : textWithAccessibility.getText(), textWithAccessibility.getAccessibilityText());
        MAAssetView.MAAssetViewConfig mAAssetViewConfig = new MAAssetView.MAAssetViewConfig(this.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null);
        MAAssetType.MAImageAsset assetId = tipBoardBannerContentV2.getAssetId();
        if (assetId == null) {
            assetId = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        MAAssetType.MAImageAsset mAImageAsset2 = assetId;
        String str9 = (String) valueString2;
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        Function0<Unit> function2 = this.geniePlusBannerTask;
        OrionTipBoardScreenContent.TipBoardBannerBackgroundData tipBoardBannerBackgroundColor3 = this.content.getTipBoardBannerBackgroundColor();
        String gradientColorEnd2 = tipBoardBannerBackgroundColor3 != null ? tipBoardBannerBackgroundColor3.getGradientColorEnd() : null;
        OrionTipBoardScreenContent.TipBoardBannerBackgroundData tipBoardBannerBackgroundColor4 = this.content.getTipBoardBannerBackgroundColor();
        return new OrionPurchaseBannerSmarterDelegateAdapter.Model(this.rendererFactory, new OrionTipBoardSmartBannerView.BannerConfig(mAAssetViewConfig, textWithAccessibility3, mAImageAsset2, mAAssetTypeRendererFactory, drawerConfig, str9, function2, tipBoardBannerBackgroundColor4 != null ? tipBoardBannerBackgroundColor4.getGradientColorStart() : null, gradientColorEnd2), null, 4, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionPurchaseBannerStaticDelegateAdapter.Model getStaticBannerDelegateAdapterModel() throws NoWhenBranchMatchedException {
        String str;
        String str2;
        String text;
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2 = this.bannerDisplay;
        String str3 = null;
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState geniePlusBannerState = geniePlusBannerDisplayDomainV2 != null ? geniePlusBannerDisplayDomainV2.getGeniePlusBannerState() : null;
        Intrinsics.checkNotNull(geniePlusBannerState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay");
        String bannerNotPurchasedDisplayState = ((GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay) geniePlusBannerState).getBannerNotPurchasedDisplayState();
        boolean zIsBannerPurchased = this.bannerDisplay.isBannerPurchased();
        if (zIsBannerPurchased) {
            str = PURCHASED;
        } else {
            if (zIsBannerPurchased) {
                throw new NoWhenBranchMatchedException();
            }
            str = NOT_PURCHASED;
        }
        OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2 tipBoardBannerContentV2 = (OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2) this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusNotPurchasedBannerStates().get(bannerNotPurchasedDisplayState);
        if (tipBoardBannerContentV2 == null) {
            this.crashHelper.recordHandledException(new IllegalStateException("No valid state for the Genie+ banner was found. Available key [" + str + "]. Banner state [" + bannerNotPurchasedDisplayState + "]. Available keys are: " + this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusPurchasedBannerStates() + " and " + this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusNotPurchasedBannerStates() + ". Banner keys are: " + this.content.getTipBoardBannerV2Content().getTipBoardGeniePlusNotPurchasedBannerStates().keySet() + "."));
            return null;
        }
        TextWithAccessibility text2 = tipBoardBannerContentV2.getText();
        Map commonMappedKeys = this.content.getTipBoardBannerV2Content().getCommonMappedKeys();
        ArrayList arrayList = new ArrayList(commonMappedKeys.size());
        Iterator it = commonMappedKeys.entrySet().iterator();
        Object valueString = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String stringWithCurlyBraces = getStringWithCurlyBraces((String) entry.getKey());
            if (StringsKt.contains$default(text2.getText(), stringWithCurlyBraces, false, 2, (Object) null)) {
                text2 = replace(text2, stringWithCurlyBraces, (String) entry.getValue());
                valueString = entry.getValue();
            }
            arrayList.add(Unit.INSTANCE);
        }
        Map tipBoardDynamicValue = this.bannerDisplay.getTipBoardDynamicValue();
        if (tipBoardDynamicValue != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry2 : tipBoardDynamicValue.entrySet()) {
                String str4 = (String) entry2.getKey();
                if (Intrinsics.areEqual(str4, "PRICE") ? StringsKt.contains$default(text2.getText(), PRICE_PLACEHOLDER.getKeyPlaceholderValue(), false, 2, (Object) null) : Intrinsics.areEqual(str4, "PURCHASE_LATER_TIME") ? StringsKt.contains$default(text2.getText(), PURCHASE_LATER_TIME_PLACEHOLDER.getKeyPlaceholderValue(), false, 2, (Object) null) : StringsKt.contains$default(text2.getText(), BOOK_LATER_TIME_PLACEHOLDER.getKeyPlaceholderValue(), false, 2, (Object) null)) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            String valueString2 = null;
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.Data data = (ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain) entry3.getValue();
                if (data instanceof ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.Data) {
                    String str5 = (String) entry3.getKey();
                    Companion.Placeholder placeholder = PRICE_PLACEHOLDER;
                    if (Intrinsics.areEqual(str5, placeholder.getKeyValue())) {
                        ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.Data data2 = data;
                        text2 = replace(text2, placeholder.getKeyPlaceholderValue(), data2.getValue());
                        valueString = data2.getValue();
                    }
                } else if (data instanceof ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.DateTime) {
                    String str6 = (String) entry3.getKey();
                    Companion.Placeholder placeholder2 = PURCHASE_LATER_TIME_PLACEHOLDER;
                    if (Intrinsics.areEqual(str6, placeholder2.getKeyValue())) {
                        ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.DateTime dateTime = (ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.DateTime) data;
                        text2 = replace(text2, placeholder2.getKeyPlaceholderValue(), dateTime.getValueString());
                        CharSequence charSequence = (CharSequence) valueString;
                        if (charSequence == null || charSequence.length() == 0) {
                            valueString = dateTime.getValueString();
                        } else {
                            valueString2 = dateTime.getValueString();
                        }
                    }
                } else if (!(data instanceof ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain.Client)) {
                    throw new NoWhenBranchMatchedException();
                }
                arrayList2.add(Unit.INSTANCE);
            }
            str2 = valueString2;
        } else {
            str2 = null;
        }
        if (StringsKt.contains$default(text2.getText(), "\n", false, 2, (Object) null)) {
            String[] strArr = (String[]) StringsKt.split$default(text2.getText(), new String[]{"\n"}, false, 0, 6, (Object) null).toArray(new String[0]);
            text = strArr[0];
            str3 = strArr[1];
        } else {
            text = text2.getText();
        }
        String str7 = str3;
        String str8 = text;
        String str9 = (String) valueString;
        String accessibilityText = text2.getAccessibilityText();
        MAAssetType.MAImageAsset assetId = tipBoardBannerContentV2.getAssetId();
        if (assetId == null) {
            assetId = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        MAAssetType.MAImageAsset mAImageAsset = assetId;
        MAAssetType ctaIconAsset = tipBoardBannerContentV2.getCtaIconAsset();
        Function0<Unit> function0 = this.geniePlusBannerTask;
        MessageStyle notPurchasedStyle = getNotPurchasedStyle(bannerNotPurchasedDisplayState);
        Boolean boolIsTappable = tipBoardBannerContentV2.isTappable();
        return new OrionPurchaseBannerStaticDelegateAdapter.Model(str8, str7, str9, null, str2, accessibilityText, notPurchasedStyle, mAImageAsset, ctaIconAsset, function0, boolIsTappable != null ? boolIsTappable.booleanValue() : false, this.annotatedStringHelper, 8, null);
    }

    private final String getStringWithCurlyBraces(String commonValue) {
        return "{" + commonValue + "}";
    }

    private final boolean isBannerDisabled() {
        return !this.content.isGeniePlusStaticBannerEnabled() || this.eligibility == null || this.bannerDisplay == null;
    }

    private final boolean qualifiesForSmarterBanner() {
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2 = this.bannerDisplay;
        return (geniePlusBannerDisplayDomainV2 != null ? geniePlusBannerDisplayDomainV2.getGeniePlusBannerState() : null) instanceof GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusPurchasedBannerDisplay;
    }

    private final boolean qualifiesForStaticBanner() {
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2 = this.bannerDisplay;
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState geniePlusBannerState = geniePlusBannerDisplayDomainV2 != null ? geniePlusBannerDisplayDomainV2.getGeniePlusBannerState() : null;
        GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay geniePlusNotPurchasedBannerDisplay = geniePlusBannerState instanceof GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay ? (GeniePlusBannerDisplayDomainV2.GeniePlusBannerState.GeniePlusNotPurchasedBannerDisplay) geniePlusBannerState : null;
        return geniePlusNotPurchasedBannerDisplay != null && geniePlusNotPurchasedBannerDisplay.getBannerNotPurchasedDisplayState().length() > 0;
    }

    private final TextWithAccessibility replace(TextWithAccessibility textWithAccessibility, String str, String str2) {
        return TextWithAccessibility.Companion.toAccessibilityText(StringsKt.replace$default(textWithAccessibility.getText(), str, str2, false, 4, (Object) null), StringsKt.replace$default(textWithAccessibility.getAccessibilityText(), str, str2, false, 4, (Object) null));
    }

    @Nullable
    public final MADiffUtilAdapterItem getBannerModel() {
        if (isBannerDisabled()) {
            return null;
        }
        if (qualifiesForSmarterBanner()) {
            return getSmarterBannerDelegateAdapterModel();
        }
        if (qualifiesForStaticBanner()) {
            return getStaticBannerDelegateAdapterModel();
        }
        return null;
    }
}
