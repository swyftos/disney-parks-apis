package com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionCmsTextWithIconMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.OrionMissingMappingException;
import com.disney.wdpro.ma.orion.cms.dynamicdata.plans.OrionCmsPlanTypeKey;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.raw.TipBoardContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner.OrionCMSBannerGeniePlusV2PurchasedRaw;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner.OrionGeniePurchasedV2BannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.brc_common.OrionBrcCommonRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.brc_common.OrionCMSBrcCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.BackgroundImageRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.BannerIconWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.BundleBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.BundleHeadingRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.CtaBundleRaw;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.LLEntranceBannerRaw;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.MultiPassRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.PremierRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.PremiumPurchasedBundleBannerRaw;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.PurchasedBundleBannerRaw;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.IconContainer;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u0002012\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b5\u00106J#\u00109\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u0013072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b9\u0010:J#\u0010;\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u0013072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b;\u0010:J7\u0010A\u001a\u00020@2\b\u0010<\u001a\u0004\u0018\u0001082\b\u0010=\u001a\u0004\u0018\u0001082\b\u0010>\u001a\u0004\u0018\u0001082\b\u0010?\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\bA\u0010BJC\u0010E\u001a\u0004\u0018\u00010@2\b\u0010C\u001a\u0004\u0018\u0001082\b\u0010D\u001a\u0004\u0018\u0001082\b\u0010=\u001a\u0004\u0018\u0001082\b\u0010>\u001a\u0004\u0018\u0001082\b\u0010?\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\bE\u0010FJ3\u0010I\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020@072\u0016\u0010H\u001a\u0012\u0012\u0004\u0012\u000208\u0012\u0006\u0012\u0004\u0018\u00010G\u0018\u000107H\u0002¢\u0006\u0004\bI\u0010JJ\u0019\u0010N\u001a\u00020M2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0004\bN\u0010OJ\u0019\u0010Q\u001a\u00020P2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0004\bQ\u0010RJ\u0019\u0010T\u001a\u00020S2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\bV\u0010WR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010YR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010Z¨\u0006["}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentRepository$TipBoardContentV2;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsTextWithIconMapper;", "textWithIconMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsTextWithIconMapper;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupContent;", "diningEntitlementOfferContentFallback", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupContent;", "experienceEntitlementOfferContentFallback", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;", "input", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "createBackToTopCtaContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoadingErrorContent;", "createLoadingErrorContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoadingErrorContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionLightningLaneToggleContent;", "createLightningLaneToggleContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionLightningLaneToggleContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionOnboardingSuggestionBoxContent;", "createOnBoardingSuggestionBox", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionOnboardingSuggestionBoxContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionStandByOfferContent;", "createStandByOfferContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionStandByOfferContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionNextShowOfferContent;", "createNextShowOfferContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionNextShowOfferContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;", "createVirtualQueueOfferContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionEaOfferContent;", "createEaOfferContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionEaOfferContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionFlexOfferContent;", "createFlexOfferContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionFlexOfferContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionMobileOrderOfferContent;", "createMobileOrderOfferContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionMobileOrderOfferContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionWalkUpOfferContent;", "createWalkUpOfferContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionWalkUpOfferContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionDineReservationOfferContent;", "createDineReservationOfferContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionDineReservationOfferContent;", "", "", "mapClosedExperiences", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;)Ljava/util/Map;", "mapEntitlements", "iconHexCharacter", MessageBundle.TITLE_ENTRY, "titleAccessibility", "deepLink", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "createTipBoardBundleCtaBannerData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "backgroundImage", "imageUrl", "createTipBoardBundleBannerData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;", "content", "createBundleBannerContent", "(Ljava/util/Map;)Ljava/util/Map;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CommonCtaBundleContent;", "createCommonCtaBundleContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CommonCtaBundleContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaMultiPassBundleContent;", "createMultiPassCtaBundleContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaMultiPassBundleContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaPremiumBundleContent;", "createPremiumCtaBundleContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaPremiumBundleContent;", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentRepository$TipBoardContentV2;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsTextWithIconMapper;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CrashHelperExtensions.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/crash/CrashHelperExtensionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,902:1\n463#2:903\n413#2:904\n463#2:911\n413#2:912\n463#2:919\n413#2:920\n463#2:923\n413#2:924\n463#2:930\n413#2:931\n463#2:936\n413#2:937\n463#2:942\n413#2:943\n463#2:948\n413#2:949\n463#2:954\n413#2:955\n463#2:960\n413#2:961\n463#2:966\n413#2:967\n463#2:972\n413#2:973\n413#2:978\n463#2:983\n413#2:984\n463#2:991\n413#2:992\n463#2:999\n413#2:1000\n463#2:1005\n413#2:1006\n463#2:1013\n413#2:1014\n463#2:1021\n413#2:1022\n463#2:1029\n413#2:1030\n463#2:1037\n413#2:1038\n1252#3,4:905\n1252#3,4:913\n1252#3,2:921\n1252#3,2:925\n1255#3:928\n1255#3:929\n1252#3,4:932\n1252#3,4:938\n1252#3,4:944\n1252#3,4:950\n1252#3,4:956\n1252#3,4:962\n1252#3,4:968\n1252#3,4:974\n1252#3,4:979\n1252#3,4:985\n1252#3,4:993\n1252#3,4:1001\n1252#3,4:1007\n1252#3,4:1015\n1252#3,4:1023\n1252#3,4:1031\n1252#3,4:1039\n11#4,2:909\n11#4,2:917\n11#4,2:989\n11#4,2:997\n11#4,2:1011\n11#4,2:1019\n11#4,2:1027\n11#4,2:1035\n11#4,2:1043\n11#4,2:1058\n11#4,2:1073\n1#5:927\n1#5:1055\n1#5:1070\n1#5:1091\n136#6,9:1045\n216#6:1054\n217#6:1056\n145#6:1057\n136#6,9:1060\n216#6:1069\n217#6:1071\n145#6:1072\n136#6,9:1081\n216#6:1090\n217#6:1092\n145#6:1093\n434#7:1075\n507#7,5:1076\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContentMapper\n*L\n69#1:903\n69#1:904\n73#1:911\n73#1:912\n210#1:919\n210#1:920\n211#1:923\n211#1:924\n243#1:930\n243#1:931\n252#1:936\n252#1:937\n261#1:942\n261#1:943\n272#1:948\n272#1:949\n290#1:954\n290#1:955\n308#1:960\n308#1:961\n332#1:966\n332#1:967\n349#1:972\n349#1:973\n442#1:978\n595#1:983\n595#1:984\n611#1:991\n611#1:992\n641#1:999\n641#1:1000\n663#1:1005\n663#1:1006\n682#1:1013\n682#1:1014\n701#1:1021\n701#1:1022\n720#1:1029\n720#1:1030\n739#1:1037\n739#1:1038\n69#1:905,4\n73#1:913,4\n210#1:921,2\n211#1:925,2\n211#1:928\n210#1:929\n243#1:932,4\n252#1:938,4\n261#1:944,4\n272#1:950,4\n290#1:956,4\n308#1:962,4\n332#1:968,4\n349#1:974,4\n442#1:979,4\n595#1:985,4\n611#1:993,4\n641#1:1001,4\n663#1:1007,4\n682#1:1015,4\n701#1:1023,4\n720#1:1031,4\n739#1:1039,4\n71#1:909,2\n78#1:917,2\n605#1:989,2\n621#1:997,2\n673#1:1011,2\n692#1:1019,2\n711#1:1027,2\n730#1:1035,2\n749#1:1043,2\n758#1:1058,2\n765#1:1073,2\n754#1:1055\n762#1:1070\n809#1:1091\n754#1:1045,9\n754#1:1054\n754#1:1056\n754#1:1057\n762#1:1060,9\n762#1:1069\n762#1:1071\n762#1:1072\n809#1:1081,9\n809#1:1090\n809#1:1092\n809#1:1093\n794#1:1075\n794#1:1076,5\n*E\n"})
public final class OrionTipBoardScreenContentMapper implements ModelMapper<OrionTipBoardScreenContentRepository.TipBoardContentV2, OrionTipBoardScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionCmsTextWithIconMapper textWithIconMapper;

    @Inject
    public OrionTipBoardScreenContentMapper(@NotNull o oVar, @NotNull OrionCmsTextWithIconMapper orionCmsTextWithIconMapper, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionCmsTextWithIconMapper, "textWithIconMapper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.textWithIconMapper = orionCmsTextWithIconMapper;
        this.assetCache = mAAssetCache;
    }

    private final OrionTextWithIcon createBackToTopCtaContent(TipBoardContent input) {
        MAAssetType upArrow;
        String accessibility;
        String assetId;
        TipBoardContent.BackToTopCta backToTopCta = input.getBackToTopCta();
        if (backToTopCta == null || (assetId = backToTopCta.getAssetId()) == null || (upArrow = this.assetCache.get(assetId)) == null) {
            upArrow = OrionDefaultPeptasiaAssetTypes.INSTANCE.getUpArrow();
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TipBoardContent.BackToTopCta backToTopCta2 = input.getBackToTopCta();
        String str = null;
        String description = backToTopCta2 != null ? backToTopCta2.getDescription() : null;
        TipBoardContent.BackToTopCta backToTopCta3 = input.getBackToTopCta();
        if (backToTopCta3 != null && (accessibility = backToTopCta3.getAccessibility()) != null && accessibility.length() > 0) {
            str = accessibility;
        }
        return new OrionTextWithIcon(upArrow, companion.toAccessibilityText(description, str));
    }

    private final Map<String, OrionTipBoardScreenContent.TipBoardBundleBannerData> createBundleBannerContent(Map<String, BundleBannerRawContent> content) throws IOException {
        OrionTipBoardScreenContentMapper orionTipBoardScreenContentMapper;
        if (content != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, BundleBannerRawContent> entry : content.entrySet()) {
                String key = entry.getKey();
                BundleBannerRawContent value = entry.getValue();
                Pair pair = null;
                if (value != null) {
                    BackgroundImageRawContent image = value.getImage();
                    String url = image != null ? image.getUrl() : null;
                    BundleBannerRawContent.BannerTextWithAccessibility title = value.getTitle();
                    String text = title != null ? title.getText() : null;
                    BundleBannerRawContent.BannerTextWithAccessibility title2 = value.getTitle();
                    String accessibility = title2 != null ? title2.getAccessibility() : null;
                    BundleBannerRawContent.BannerCtaDeepLink cta = value.getCta();
                    String deepLink = cta != null ? cta.getDeepLink() : null;
                    BackgroundImageRawContent backgroundImage = value.getBackgroundImage();
                    orionTipBoardScreenContentMapper = this;
                    OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateTipBoardBundleBannerData = orionTipBoardScreenContentMapper.createTipBoardBundleBannerData(backgroundImage != null ? backgroundImage.getUrl() : null, url, text, accessibility, deepLink);
                    if (tipBoardBundleBannerDataCreateTipBoardBundleBannerData != null) {
                        pair = TuplesKt.to(key, tipBoardBundleBannerDataCreateTipBoardBundleBannerData);
                    }
                } else {
                    orionTipBoardScreenContentMapper = this;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
                this = orionTipBoardScreenContentMapper;
            }
            Map<String, OrionTipBoardScreenContent.TipBoardBundleBannerData> map = MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt.emptyMap();
    }

    private final OrionTipBoardScreenContent.CommonCtaBundleContent createCommonCtaBundleContent(CtaBundleRaw cta) {
        BundleBannerRawContent redeem;
        BundleBannerRawContent.BannerCtaDeepLink cta2;
        BundleBannerRawContent redeem2;
        BundleBannerRawContent.BannerTextWithAccessibility title;
        BundleBannerRawContent redeem3;
        BundleBannerRawContent.BannerTextWithAccessibility title2;
        BundleBannerRawContent redeem4;
        BannerIconWithAccessibility icon;
        BundleBannerRawContent photoPassPhotos;
        BundleBannerRawContent.BannerCtaDeepLink cta3;
        BundleBannerRawContent photoPassPhotos2;
        BundleBannerRawContent.BannerTextWithAccessibility title3;
        BundleBannerRawContent photoPassPhotos3;
        BundleBannerRawContent.BannerTextWithAccessibility title4;
        BundleBannerRawContent photoPassPhotos4;
        BannerIconWithAccessibility icon2;
        BundleBannerRawContent photoPassLenses;
        BundleBannerRawContent.BannerCtaDeepLink cta4;
        BundleBannerRawContent photoPassLenses2;
        BundleBannerRawContent.BannerTextWithAccessibility title5;
        BundleBannerRawContent photoPassLenses3;
        BundleBannerRawContent.BannerTextWithAccessibility title6;
        BundleBannerRawContent photoPassLenses4;
        BannerIconWithAccessibility icon3;
        BundleBannerRawContent audioTales;
        BundleBannerRawContent.BannerCtaDeepLink cta5;
        BundleBannerRawContent audioTales2;
        BundleBannerRawContent.BannerTextWithAccessibility title7;
        BundleBannerRawContent audioTales3;
        BundleBannerRawContent.BannerTextWithAccessibility title8;
        BundleBannerRawContent audioTales4;
        BannerIconWithAccessibility icon4;
        String deepLink = null;
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData = createTipBoardBundleCtaBannerData((cta == null || (audioTales4 = cta.getAudioTales()) == null || (icon4 = audioTales4.getIcon()) == null) ? null : icon4.getHexCharacter(), (cta == null || (audioTales3 = cta.getAudioTales()) == null || (title8 = audioTales3.getTitle()) == null) ? null : title8.getText(), (cta == null || (audioTales2 = cta.getAudioTales()) == null || (title7 = audioTales2.getTitle()) == null) ? null : title7.getAccessibility(), (cta == null || (audioTales = cta.getAudioTales()) == null || (cta5 = audioTales.getCta()) == null) ? null : cta5.getDeepLink());
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData2 = createTipBoardBundleCtaBannerData((cta == null || (photoPassLenses4 = cta.getPhotoPassLenses()) == null || (icon3 = photoPassLenses4.getIcon()) == null) ? null : icon3.getHexCharacter(), (cta == null || (photoPassLenses3 = cta.getPhotoPassLenses()) == null || (title6 = photoPassLenses3.getTitle()) == null) ? null : title6.getText(), (cta == null || (photoPassLenses2 = cta.getPhotoPassLenses()) == null || (title5 = photoPassLenses2.getTitle()) == null) ? null : title5.getAccessibility(), (cta == null || (photoPassLenses = cta.getPhotoPassLenses()) == null || (cta4 = photoPassLenses.getCta()) == null) ? null : cta4.getDeepLink());
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData3 = createTipBoardBundleCtaBannerData((cta == null || (photoPassPhotos4 = cta.getPhotoPassPhotos()) == null || (icon2 = photoPassPhotos4.getIcon()) == null) ? null : icon2.getHexCharacter(), (cta == null || (photoPassPhotos3 = cta.getPhotoPassPhotos()) == null || (title4 = photoPassPhotos3.getTitle()) == null) ? null : title4.getText(), (cta == null || (photoPassPhotos2 = cta.getPhotoPassPhotos()) == null || (title3 = photoPassPhotos2.getTitle()) == null) ? null : title3.getAccessibility(), (cta == null || (photoPassPhotos = cta.getPhotoPassPhotos()) == null || (cta3 = photoPassPhotos.getCta()) == null) ? null : cta3.getDeepLink());
        String hexCharacter = (cta == null || (redeem4 = cta.getRedeem()) == null || (icon = redeem4.getIcon()) == null) ? null : icon.getHexCharacter();
        String text = (cta == null || (redeem3 = cta.getRedeem()) == null || (title2 = redeem3.getTitle()) == null) ? null : title2.getText();
        String accessibility = (cta == null || (redeem2 = cta.getRedeem()) == null || (title = redeem2.getTitle()) == null) ? null : title.getAccessibility();
        if (cta != null && (redeem = cta.getRedeem()) != null && (cta2 = redeem.getCta()) != null) {
            deepLink = cta2.getDeepLink();
        }
        return new OrionTipBoardScreenContent.CommonCtaBundleContent(tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData, tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData2, tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData3, createTipBoardBundleCtaBannerData(hexCharacter, text, accessibility, deepLink));
    }

    private final OrionTipBoardScreenContent.OrionDineReservationOfferContent createDineReservationOfferContent(TipBoardContent input) {
        String strRecordMissingFieldAndReturnString;
        Map mapEmptyMap;
        Map<String, TipBoardContent.ButtonState> states;
        String productTypeAssetId;
        TipBoardContent.Offer reservationOffer = input.getReservationOffer();
        MAAssetType mAAssetType = (reservationOffer == null || (productTypeAssetId = reservationOffer.getProductTypeAssetId()) == null) ? null : this.assetCache.get(productTypeAssetId);
        TipBoardContent.Offer reservationOffer2 = input.getReservationOffer();
        if (reservationOffer2 == null || (strRecordMissingFieldAndReturnString = reservationOffer2.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, MessageBundle.TITLE_ENTRY);
        }
        TipBoardContent.Offer reservationOffer3 = input.getReservationOffer();
        if (reservationOffer3 == null || (states = reservationOffer3.getStates()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("states"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it = states.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String linkText = ((TipBoardContent.ButtonState) entry.getValue()).getLinkText();
                if (linkText == null) {
                    linkText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
                }
                String stateText = ((TipBoardContent.ButtonState) entry.getValue()).getStateText();
                if (stateText == null) {
                    stateText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "stateText");
                }
                String accessibility = ((TipBoardContent.ButtonState) entry.getValue()).getAccessibility();
                if (accessibility == null) {
                    accessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibility");
                }
                String enhancedStateText = ((TipBoardContent.ButtonState) entry.getValue()).getEnhancedStateText();
                if (enhancedStateText == null) {
                    enhancedStateText = "";
                }
                mapEmptyMap.put(key, new OrionTipBoardScreenContent.OfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText));
            }
        }
        return new OrionTipBoardScreenContent.OrionDineReservationOfferContent(strRecordMissingFieldAndReturnString, mAAssetType, mapEmptyMap);
    }

    private final OrionTipBoardScreenContent.OrionEaOfferContent createEaOfferContent(TipBoardContent input) {
        String strRecordMissingFieldAndReturnString;
        Map mapEmptyMap;
        Map<String, TipBoardContent.ButtonState> states;
        String productTypeAssetId;
        TipBoardContent.Offer eaOffer = input.getEaOffer();
        MAAssetType mAAssetType = (eaOffer == null || (productTypeAssetId = eaOffer.getProductTypeAssetId()) == null) ? null : this.assetCache.get(productTypeAssetId);
        TipBoardContent.Offer eaOffer2 = input.getEaOffer();
        if (eaOffer2 == null || (strRecordMissingFieldAndReturnString = eaOffer2.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, MessageBundle.TITLE_ENTRY);
        }
        TipBoardContent.Offer eaOffer3 = input.getEaOffer();
        if (eaOffer3 == null || (states = eaOffer3.getStates()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("states"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it = states.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String linkText = ((TipBoardContent.ButtonState) entry.getValue()).getLinkText();
                if (linkText == null) {
                    linkText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
                }
                String stateText = ((TipBoardContent.ButtonState) entry.getValue()).getStateText();
                if (stateText == null) {
                    stateText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "stateText");
                }
                String accessibility = ((TipBoardContent.ButtonState) entry.getValue()).getAccessibility();
                if (accessibility == null) {
                    accessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibility");
                }
                String enhancedStateText = ((TipBoardContent.ButtonState) entry.getValue()).getEnhancedStateText();
                if (enhancedStateText == null) {
                    enhancedStateText = "";
                }
                mapEmptyMap.put(key, new OrionTipBoardScreenContent.OfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText));
            }
        }
        return new OrionTipBoardScreenContent.OrionEaOfferContent(strRecordMissingFieldAndReturnString, mAAssetType, mapEmptyMap);
    }

    private final OrionTipBoardScreenContent.OrionFlexOfferContent createFlexOfferContent(TipBoardContent input) {
        String strRecordMissingFieldAndReturnString;
        Map mapEmptyMap;
        Map<String, TipBoardContent.ButtonState> states;
        String productTypeAssetId;
        TipBoardContent.Offer flexOffer = input.getFlexOffer();
        MAAssetType mAAssetType = (flexOffer == null || (productTypeAssetId = flexOffer.getProductTypeAssetId()) == null) ? null : this.assetCache.get(productTypeAssetId);
        TipBoardContent.Offer flexOffer2 = input.getFlexOffer();
        if (flexOffer2 == null || (strRecordMissingFieldAndReturnString = flexOffer2.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, MessageBundle.TITLE_ENTRY);
        }
        TipBoardContent.Offer flexOffer3 = input.getFlexOffer();
        if (flexOffer3 == null || (states = flexOffer3.getStates()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("states"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it = states.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String linkText = ((TipBoardContent.ButtonState) entry.getValue()).getLinkText();
                if (linkText == null) {
                    linkText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
                }
                String stateText = ((TipBoardContent.ButtonState) entry.getValue()).getStateText();
                if (stateText == null) {
                    stateText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "stateText");
                }
                String accessibility = ((TipBoardContent.ButtonState) entry.getValue()).getAccessibility();
                if (accessibility == null) {
                    accessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibility");
                }
                String enhancedStateText = ((TipBoardContent.ButtonState) entry.getValue()).getEnhancedStateText();
                if (enhancedStateText == null) {
                    enhancedStateText = "";
                }
                mapEmptyMap.put(key, new OrionTipBoardScreenContent.OfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText));
            }
        }
        return new OrionTipBoardScreenContent.OrionFlexOfferContent(strRecordMissingFieldAndReturnString, mAAssetType, mapEmptyMap);
    }

    private final OrionTipBoardScreenContent.OrionLightningLaneToggleContent createLightningLaneToggleContent(TipBoardContent input) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String assetId;
        TipBoardContent.LightningLaneToggle lightningLaneToggle = input.getLightningLaneToggle();
        MAAssetType mAAssetType = (lightningLaneToggle == null || (assetId = lightningLaneToggle.getAssetId()) == null) ? null : this.assetCache.get(assetId);
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TipBoardContent.LightningLaneToggle lightningLaneToggle2 = input.getLightningLaneToggle();
        if (lightningLaneToggle2 == null || (strRecordMissingFieldAndReturnString = lightningLaneToggle2.getText()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, TextBundle.TEXT_ENTRY);
        }
        TipBoardContent.LightningLaneToggle lightningLaneToggle3 = input.getLightningLaneToggle();
        if (lightningLaneToggle3 == null || (strRecordMissingFieldAndReturnString2 = lightningLaneToggle3.getTextAccessibility()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "textAccessibility");
        }
        return new OrionTipBoardScreenContent.OrionLightningLaneToggleContent(mAAssetType, companion.toAccessibilityText(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2));
    }

    private final OrionTipBoardScreenContent.OrionExperienceLoadingErrorContent createLoadingErrorContent(TipBoardContent input) {
        MAAssetType orangeWarningIcon;
        String assetId;
        TipBoardContent.ExperienceLoadingError experienceLoadingFailedError = input.getExperienceLoadingFailedError();
        if (experienceLoadingFailedError == null || (assetId = experienceLoadingFailedError.getAssetId()) == null || (orangeWarningIcon = this.assetCache.get(assetId)) == null) {
            orangeWarningIcon = OrionDefaultPeptasiaAssetTypes.INSTANCE.getOrangeWarningIcon();
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TipBoardContent.ExperienceLoadingError experienceLoadingFailedError2 = input.getExperienceLoadingFailedError();
        String title = experienceLoadingFailedError2 != null ? experienceLoadingFailedError2.getTitle() : null;
        TipBoardContent.ExperienceLoadingError experienceLoadingFailedError3 = input.getExperienceLoadingFailedError();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(title, experienceLoadingFailedError3 != null ? experienceLoadingFailedError3.getTitleAccessibility() : null);
        TipBoardContent.ExperienceLoadingError experienceLoadingFailedError4 = input.getExperienceLoadingFailedError();
        String description = experienceLoadingFailedError4 != null ? experienceLoadingFailedError4.getDescription() : null;
        TipBoardContent.ExperienceLoadingError experienceLoadingFailedError5 = input.getExperienceLoadingFailedError();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(description, experienceLoadingFailedError5 != null ? experienceLoadingFailedError5.getDescriptionAccessibility() : null);
        TipBoardContent.ExperienceLoadingError experienceLoadingFailedError6 = input.getExperienceLoadingFailedError();
        String retryLinkText = experienceLoadingFailedError6 != null ? experienceLoadingFailedError6.getRetryLinkText() : null;
        TipBoardContent.ExperienceLoadingError experienceLoadingFailedError7 = input.getExperienceLoadingFailedError();
        return new OrionTipBoardScreenContent.OrionExperienceLoadingErrorContent(orangeWarningIcon, accessibilityText, accessibilityText2, companion.toAccessibilityText(retryLinkText, experienceLoadingFailedError7 != null ? experienceLoadingFailedError7.getRetryLinkAccessibility() : null));
    }

    private final OrionTipBoardScreenContent.OrionMobileOrderOfferContent createMobileOrderOfferContent(TipBoardContent input) {
        String strRecordMissingFieldAndReturnString;
        Map mapEmptyMap;
        Map<String, TipBoardContent.ButtonState> states;
        String productTypeAssetId;
        TipBoardContent.Offer mobileOrderOffer = input.getMobileOrderOffer();
        MAAssetType mAAssetType = (mobileOrderOffer == null || (productTypeAssetId = mobileOrderOffer.getProductTypeAssetId()) == null) ? null : this.assetCache.get(productTypeAssetId);
        TipBoardContent.Offer mobileOrderOffer2 = input.getMobileOrderOffer();
        if (mobileOrderOffer2 == null || (strRecordMissingFieldAndReturnString = mobileOrderOffer2.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, MessageBundle.TITLE_ENTRY);
        }
        TipBoardContent.Offer mobileOrderOffer3 = input.getMobileOrderOffer();
        if (mobileOrderOffer3 == null || (states = mobileOrderOffer3.getStates()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("states"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it = states.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String linkText = ((TipBoardContent.ButtonState) entry.getValue()).getLinkText();
                if (linkText == null) {
                    linkText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
                }
                String stateText = ((TipBoardContent.ButtonState) entry.getValue()).getStateText();
                if (stateText == null) {
                    stateText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "stateText");
                }
                String accessibility = ((TipBoardContent.ButtonState) entry.getValue()).getAccessibility();
                if (accessibility == null) {
                    accessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibility");
                }
                String enhancedStateText = ((TipBoardContent.ButtonState) entry.getValue()).getEnhancedStateText();
                if (enhancedStateText == null) {
                    enhancedStateText = "";
                }
                mapEmptyMap.put(key, new OrionTipBoardScreenContent.OfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText));
            }
        }
        return new OrionTipBoardScreenContent.OrionMobileOrderOfferContent(strRecordMissingFieldAndReturnString, mAAssetType, mapEmptyMap);
    }

    private final OrionTipBoardScreenContent.CtaMultiPassBundleContent createMultiPassCtaBundleContent(CtaBundleRaw cta) {
        BundleBannerRawContent modify;
        BundleBannerRawContent.BannerCtaDeepLink cta2;
        BundleBannerRawContent modify2;
        BundleBannerRawContent.BannerTextWithAccessibility title;
        BundleBannerRawContent modify3;
        BundleBannerRawContent.BannerTextWithAccessibility title2;
        BundleBannerRawContent modify4;
        BannerIconWithAccessibility icon;
        BundleBannerRawContent purchaseAnother;
        BundleBannerRawContent.BannerCtaDeepLink cta3;
        BundleBannerRawContent purchaseAnother2;
        BundleBannerRawContent.BannerTextWithAccessibility title3;
        BundleBannerRawContent purchaseAnother3;
        BundleBannerRawContent.BannerTextWithAccessibility title4;
        BundleBannerRawContent purchaseAnother4;
        BannerIconWithAccessibility icon2;
        String deepLink = null;
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData = createTipBoardBundleCtaBannerData((cta == null || (purchaseAnother4 = cta.getPurchaseAnother()) == null || (icon2 = purchaseAnother4.getIcon()) == null) ? null : icon2.getHexCharacter(), (cta == null || (purchaseAnother3 = cta.getPurchaseAnother()) == null || (title4 = purchaseAnother3.getTitle()) == null) ? null : title4.getText(), (cta == null || (purchaseAnother2 = cta.getPurchaseAnother()) == null || (title3 = purchaseAnother2.getTitle()) == null) ? null : title3.getAccessibility(), (cta == null || (purchaseAnother = cta.getPurchaseAnother()) == null || (cta3 = purchaseAnother.getCta()) == null) ? null : cta3.getDeepLink());
        String hexCharacter = (cta == null || (modify4 = cta.getModify()) == null || (icon = modify4.getIcon()) == null) ? null : icon.getHexCharacter();
        String text = (cta == null || (modify3 = cta.getModify()) == null || (title2 = modify3.getTitle()) == null) ? null : title2.getText();
        String accessibility = (cta == null || (modify2 = cta.getModify()) == null || (title = modify2.getTitle()) == null) ? null : title.getAccessibility();
        if (cta != null && (modify = cta.getModify()) != null && (cta2 = modify.getCta()) != null) {
            deepLink = cta2.getDeepLink();
        }
        return new OrionTipBoardScreenContent.CtaMultiPassBundleContent(tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData, createTipBoardBundleCtaBannerData(hexCharacter, text, accessibility, deepLink));
    }

    private final OrionTipBoardScreenContent.OrionNextShowOfferContent createNextShowOfferContent(TipBoardContent input) {
        Map mapEmptyMap;
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String strRecordMissingFieldAndReturnString3;
        Map<String, TipBoardContent.ButtonState> states;
        String productTypeAssetId;
        TipBoardContent.NextShowOffer nextShowOffer = input.getNextShowOffer();
        MAAssetType mAAssetType = (nextShowOffer == null || (productTypeAssetId = nextShowOffer.getProductTypeAssetId()) == null) ? null : this.assetCache.get(productTypeAssetId);
        TipBoardContent.NextShowOffer nextShowOffer2 = input.getNextShowOffer();
        if (nextShowOffer2 == null || (states = nextShowOffer2.getStates()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("states"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it = states.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String linkText = ((TipBoardContent.ButtonState) entry.getValue()).getLinkText();
                if (linkText == null) {
                    linkText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
                }
                String stateText = ((TipBoardContent.ButtonState) entry.getValue()).getStateText();
                if (stateText == null) {
                    stateText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "stateText");
                }
                String accessibility = ((TipBoardContent.ButtonState) entry.getValue()).getAccessibility();
                if (accessibility == null) {
                    accessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibility");
                }
                String enhancedStateText = ((TipBoardContent.ButtonState) entry.getValue()).getEnhancedStateText();
                if (enhancedStateText == null) {
                    enhancedStateText = "";
                }
                mapEmptyMap.put(key, new OrionTipBoardScreenContent.OfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText));
            }
        }
        Map map = mapEmptyMap;
        TipBoardContent.NextShowOffer nextShowOffer3 = input.getNextShowOffer();
        if (nextShowOffer3 == null || (strRecordMissingFieldAndReturnString = nextShowOffer3.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, MessageBundle.TITLE_ENTRY);
        }
        String str = strRecordMissingFieldAndReturnString;
        TipBoardContent.NextShowOffer nextShowOffer4 = input.getNextShowOffer();
        if (nextShowOffer4 == null || (strRecordMissingFieldAndReturnString2 = nextShowOffer4.getSecondaryHeader()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "secondaryHeader");
        }
        String str2 = strRecordMissingFieldAndReturnString2;
        TipBoardContent.NextShowOffer nextShowOffer5 = input.getNextShowOffer();
        if (nextShowOffer5 == null || (strRecordMissingFieldAndReturnString3 = nextShowOffer5.getSecondaryHeaderNegative()) == null) {
            strRecordMissingFieldAndReturnString3 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "secondaryHeaderNegative");
        }
        return new OrionTipBoardScreenContent.OrionNextShowOfferContent(str, str2, strRecordMissingFieldAndReturnString3, mAAssetType, map);
    }

    private final OrionTipBoardScreenContent.OrionOnboardingSuggestionBoxContent createOnBoardingSuggestionBox(TipBoardContent input) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String strRecordMissingFieldAndReturnString3;
        TipBoardContent.OnboardingSuggestionBox onboardingSuggestionBox = input.getOnboardingSuggestionBox();
        if (onboardingSuggestionBox == null || (strRecordMissingFieldAndReturnString = onboardingSuggestionBox.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, MessageBundle.TITLE_ENTRY);
        }
        TipBoardContent.OnboardingSuggestionBox onboardingSuggestionBox2 = input.getOnboardingSuggestionBox();
        if (onboardingSuggestionBox2 == null || (strRecordMissingFieldAndReturnString2 = onboardingSuggestionBox2.getLinkText()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
        }
        TipBoardContent.OnboardingSuggestionBox onboardingSuggestionBox3 = input.getOnboardingSuggestionBox();
        if (onboardingSuggestionBox3 == null || (strRecordMissingFieldAndReturnString3 = onboardingSuggestionBox3.getBoxAccessibility()) == null) {
            strRecordMissingFieldAndReturnString3 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "boxAccessibility");
        }
        return new OrionTipBoardScreenContent.OrionOnboardingSuggestionBoxContent(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2, strRecordMissingFieldAndReturnString3);
    }

    private final OrionTipBoardScreenContent.CtaPremiumBundleContent createPremiumCtaBundleContent(CtaBundleRaw cta) {
        BundleBannerRawContent modify;
        BundleBannerRawContent.BannerCtaDeepLink cta2;
        BundleBannerRawContent modify2;
        BundleBannerRawContent.BannerTextWithAccessibility title;
        BundleBannerRawContent modify3;
        BundleBannerRawContent.BannerTextWithAccessibility title2;
        BundleBannerRawContent modify4;
        BannerIconWithAccessibility icon;
        BundleBannerRawContent showExperience;
        BundleBannerRawContent.BannerCtaDeepLink cta3;
        BundleBannerRawContent showExperience2;
        BundleBannerRawContent.BannerTextWithAccessibility title3;
        BundleBannerRawContent showExperience3;
        BundleBannerRawContent.BannerTextWithAccessibility title4;
        BundleBannerRawContent showExperience4;
        BannerIconWithAccessibility icon2;
        BundleBannerRawContent showParty;
        BundleBannerRawContent.BannerCtaDeepLink cta4;
        BundleBannerRawContent showParty2;
        BundleBannerRawContent.BannerTextWithAccessibility title5;
        BundleBannerRawContent showParty3;
        BundleBannerRawContent.BannerTextWithAccessibility title6;
        BundleBannerRawContent showParty4;
        BannerIconWithAccessibility icon3;
        String deepLink = null;
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData = createTipBoardBundleCtaBannerData((cta == null || (showParty4 = cta.getShowParty()) == null || (icon3 = showParty4.getIcon()) == null) ? null : icon3.getHexCharacter(), (cta == null || (showParty3 = cta.getShowParty()) == null || (title6 = showParty3.getTitle()) == null) ? null : title6.getText(), (cta == null || (showParty2 = cta.getShowParty()) == null || (title5 = showParty2.getTitle()) == null) ? null : title5.getAccessibility(), (cta == null || (showParty = cta.getShowParty()) == null || (cta4 = showParty.getCta()) == null) ? null : cta4.getDeepLink());
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData2 = createTipBoardBundleCtaBannerData((cta == null || (showExperience4 = cta.getShowExperience()) == null || (icon2 = showExperience4.getIcon()) == null) ? null : icon2.getHexCharacter(), (cta == null || (showExperience3 = cta.getShowExperience()) == null || (title4 = showExperience3.getTitle()) == null) ? null : title4.getText(), (cta == null || (showExperience2 = cta.getShowExperience()) == null || (title3 = showExperience2.getTitle()) == null) ? null : title3.getAccessibility(), (cta == null || (showExperience = cta.getShowExperience()) == null || (cta3 = showExperience.getCta()) == null) ? null : cta3.getDeepLink());
        String hexCharacter = (cta == null || (modify4 = cta.getModify()) == null || (icon = modify4.getIcon()) == null) ? null : icon.getHexCharacter();
        String text = (cta == null || (modify3 = cta.getModify()) == null || (title2 = modify3.getTitle()) == null) ? null : title2.getText();
        String accessibility = (cta == null || (modify2 = cta.getModify()) == null || (title = modify2.getTitle()) == null) ? null : title.getAccessibility();
        if (cta != null && (modify = cta.getModify()) != null && (cta2 = modify.getCta()) != null) {
            deepLink = cta2.getDeepLink();
        }
        return new OrionTipBoardScreenContent.CtaPremiumBundleContent(tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData, tipBoardBundleBannerDataCreateTipBoardBundleCtaBannerData2, createTipBoardBundleCtaBannerData(hexCharacter, text, accessibility, deepLink));
    }

    private final OrionTipBoardScreenContent.OrionStandByOfferContent createStandByOfferContent(TipBoardContent input) {
        String strRecordMissingFieldAndReturnString;
        Map mapEmptyMap;
        Map<String, TipBoardContent.ButtonState> states;
        String productTypeAssetId;
        TipBoardContent.Offer standByOffer = input.getStandByOffer();
        MAAssetType mAAssetType = (standByOffer == null || (productTypeAssetId = standByOffer.getProductTypeAssetId()) == null) ? null : this.assetCache.get(productTypeAssetId);
        TipBoardContent.Offer standByOffer2 = input.getStandByOffer();
        if (standByOffer2 == null || (strRecordMissingFieldAndReturnString = standByOffer2.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, MessageBundle.TITLE_ENTRY);
        }
        TipBoardContent.Offer standByOffer3 = input.getStandByOffer();
        if (standByOffer3 == null || (states = standByOffer3.getStates()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("states"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it = states.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String linkText = ((TipBoardContent.ButtonState) entry.getValue()).getLinkText();
                if (linkText == null) {
                    linkText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
                }
                String stateText = ((TipBoardContent.ButtonState) entry.getValue()).getStateText();
                if (stateText == null) {
                    stateText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "stateText");
                }
                String accessibility = ((TipBoardContent.ButtonState) entry.getValue()).getAccessibility();
                if (accessibility == null) {
                    accessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibility");
                }
                String enhancedStateText = ((TipBoardContent.ButtonState) entry.getValue()).getEnhancedStateText();
                if (enhancedStateText == null) {
                    enhancedStateText = "";
                }
                mapEmptyMap.put(key, new OrionTipBoardScreenContent.OfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText));
            }
        }
        return new OrionTipBoardScreenContent.OrionStandByOfferContent(strRecordMissingFieldAndReturnString, mAAssetType, mapEmptyMap);
    }

    private final OrionTipBoardScreenContent.TipBoardBundleBannerData createTipBoardBundleBannerData(String backgroundImage, String imageUrl, String title, String titleAccessibility, String deepLink) throws IOException {
        MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://test", (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        if (title != null) {
            StringBuilder sb = new StringBuilder();
            int length = title.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = title.charAt(i);
                if (String.valueOf(cCharAt).length() > 0) {
                    sb.append(cCharAt);
                }
            }
            if (sb.toString() != null) {
                MAAssetType.MAImageAsset mAImageAsset2 = imageUrl != null ? new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(imageUrl, (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : mAImageAsset;
                TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(title, titleAccessibility);
                if (backgroundImage != null) {
                    mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(backgroundImage, (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
                }
                return new OrionTipBoardScreenContent.TipBoardBundleBannerData(mAImageAsset, mAImageAsset2, accessibilityText, deepLink);
            }
        }
        return null;
    }

    private final OrionTipBoardScreenContent.TipBoardBundleBannerData createTipBoardBundleCtaBannerData(String iconHexCharacter, String title, String titleAccessibility, String deepLink) {
        Integer intOrNull = iconHexCharacter != null ? StringsKt.toIntOrNull(iconHexCharacter, 16) : null;
        return new OrionTipBoardScreenContent.TipBoardBundleBannerData(null, new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon((intOrNull != null ? Character.valueOf((char) intOrNull.intValue()) : "").toString(), 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), TextWithAccessibility.Companion.toAccessibilityText(title, titleAccessibility), deepLink);
    }

    private final OrionTipBoardScreenContent.OrionVirtualQueueOfferContent createVirtualQueueOfferContent(TipBoardContent input) {
        String strRecordMissingFieldAndReturnString;
        Map mapEmptyMap;
        Map<String, TipBoardContent.ButtonState> states;
        String productTypeAssetId;
        TipBoardContent.Offer virtualQueueOffer = input.getVirtualQueueOffer();
        MAAssetType mAAssetType = (virtualQueueOffer == null || (productTypeAssetId = virtualQueueOffer.getProductTypeAssetId()) == null) ? null : this.assetCache.get(productTypeAssetId);
        TipBoardContent.Offer virtualQueueOffer2 = input.getVirtualQueueOffer();
        if (virtualQueueOffer2 == null || (strRecordMissingFieldAndReturnString = virtualQueueOffer2.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, MessageBundle.TITLE_ENTRY);
        }
        TipBoardContent.Offer virtualQueueOffer3 = input.getVirtualQueueOffer();
        if (virtualQueueOffer3 == null || (states = virtualQueueOffer3.getStates()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it = states.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String linkText = ((TipBoardContent.ButtonState) entry.getValue()).getLinkText();
                if (linkText == null) {
                    linkText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
                }
                String stateText = ((TipBoardContent.ButtonState) entry.getValue()).getStateText();
                if (stateText == null) {
                    stateText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "stateText");
                }
                String accessibility = ((TipBoardContent.ButtonState) entry.getValue()).getAccessibility();
                if (accessibility == null) {
                    accessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibility");
                }
                String enhancedStateText = ((TipBoardContent.ButtonState) entry.getValue()).getEnhancedStateText();
                if (enhancedStateText == null) {
                    enhancedStateText = "";
                }
                mapEmptyMap.put(key, new OrionTipBoardScreenContent.OfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText));
            }
        }
        return new OrionTipBoardScreenContent.OrionVirtualQueueOfferContent(strRecordMissingFieldAndReturnString, mAAssetType, mapEmptyMap);
    }

    private final OrionTipBoardScreenContent.OrionWalkUpOfferContent createWalkUpOfferContent(TipBoardContent input) {
        String strRecordMissingFieldAndReturnString;
        Map mapEmptyMap;
        Map<String, TipBoardContent.ButtonState> states;
        String productTypeAssetId;
        TipBoardContent.Offer walkUpOffer = input.getWalkUpOffer();
        MAAssetType mAAssetType = (walkUpOffer == null || (productTypeAssetId = walkUpOffer.getProductTypeAssetId()) == null) ? null : this.assetCache.get(productTypeAssetId);
        TipBoardContent.Offer walkUpOffer2 = input.getWalkUpOffer();
        if (walkUpOffer2 == null || (strRecordMissingFieldAndReturnString = walkUpOffer2.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, MessageBundle.TITLE_ENTRY);
        }
        TipBoardContent.Offer walkUpOffer3 = input.getWalkUpOffer();
        if (walkUpOffer3 == null || (states = walkUpOffer3.getStates()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("states"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it = states.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String linkText = ((TipBoardContent.ButtonState) entry.getValue()).getLinkText();
                if (linkText == null) {
                    linkText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
                }
                String stateText = ((TipBoardContent.ButtonState) entry.getValue()).getStateText();
                if (stateText == null) {
                    stateText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "stateText");
                }
                String accessibility = ((TipBoardContent.ButtonState) entry.getValue()).getAccessibility();
                if (accessibility == null) {
                    accessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibility");
                }
                String enhancedStateText = ((TipBoardContent.ButtonState) entry.getValue()).getEnhancedStateText();
                if (enhancedStateText == null) {
                    enhancedStateText = "";
                }
                mapEmptyMap.put(key, new OrionTipBoardScreenContent.OfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText));
            }
        }
        return new OrionTipBoardScreenContent.OrionWalkUpOfferContent(strRecordMissingFieldAndReturnString, mAAssetType, mapEmptyMap);
    }

    private final OrionTipBoardScreenContent.EntitlementOfferGroupContent diningEntitlementOfferContentFallback() {
        return new OrionTipBoardScreenContent.EntitlementOfferGroupContent(new TextWithAccessibility("Dining", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("My Top Picks", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("More Dining Options", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Unavailable Experiences", (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final OrionTipBoardScreenContent.EntitlementOfferGroupContent experienceEntitlementOfferContentFallback() {
        return new OrionTipBoardScreenContent.EntitlementOfferGroupContent(new TextWithAccessibility("Experiences", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("My Top Experiences", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("More Experiences", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Unavailable Experiences", (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final Map<String, OrionTextWithIcon> mapClosedExperiences(TipBoardContent input) {
        Map<String, OrionCmsTextWithIcon> closedExperienceStates = input.getClosedExperienceStates();
        if (closedExperienceStates != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, OrionCmsTextWithIcon> entry : closedExperienceStates.entrySet()) {
                OrionTextWithIcon map = this.textWithIconMapper.map(entry.getValue());
                Pair pair = map == null ? null : TuplesKt.to(entry.getKey(), map);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map<String, OrionTextWithIcon> map2 = MapsKt.toMap(arrayList);
            if (map2 != null) {
                return map2;
            }
        }
        this.crashHelper.recordHandledException(new OrionMissingMappingException("closedExperienceStates"));
        return MapsKt.emptyMap();
    }

    private final Map<String, OrionTextWithIcon> mapEntitlements(TipBoardContent input) {
        Map<String, OrionCmsTextWithIcon> entitlements = input.getEntitlements();
        if (entitlements != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, OrionCmsTextWithIcon> entry : entitlements.entrySet()) {
                OrionTextWithIcon map = this.textWithIconMapper.map(entry.getValue());
                Pair pair = map == null ? null : TuplesKt.to(entry.getKey(), map);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map<String, OrionTextWithIcon> map2 = MapsKt.toMap(arrayList);
            if (map2 != null) {
                return map2;
            }
        }
        this.crashHelper.recordHandledException(new OrionMissingMappingException("entitlements"));
        return MapsKt.emptyMap();
    }

    @NotNull
    public OrionTipBoardScreenContent map(@NotNull OrionTipBoardScreenContentRepository.TipBoardContentV2 input) throws IOException {
        Map mapEmptyMap;
        Map mapEmptyMap2;
        OrionTipBoardScreenContent.EntitlementOfferGroupsContent entitlementOfferGroupsContent;
        MAAssetType rightCaret;
        String strReplace$default;
        String copyColor;
        MAAssetType placeHolder;
        MAAssetType rightCaret2;
        String strReplace$default2;
        String copyColor2;
        MAAssetType placeHolder2;
        MAAssetType rightCaret3;
        String strReplace$default3;
        String copyColor3;
        MAAssetType placeHolder3;
        MAAssetType rightCaret4;
        String strReplace$default4;
        String copyColor4;
        MAAssetType placeHolder4;
        MAAssetType rightCaret5;
        String strReplace$default5;
        String copyColor5;
        MAAssetType placeHolder5;
        OrionTipBoardScreenContent.OrionBannerContent orionBannerContent;
        Map map;
        Map mapEmptyMap3;
        Map mapEmptyMap4;
        Map mapEmptyMap5;
        Map map2;
        Map mapEmptyMap6;
        Map mapEmptyMap7;
        Map mapEmptyMap8;
        Map mapEmptyMap9;
        Map mapEmptyMap10;
        Map mapEmptyMap11;
        Map map3;
        String url;
        String text;
        String accessibility;
        String text2;
        String accessibility2;
        String showPassBenefitsAccessibility;
        Map<String, OrionBrcCommonRawContent> productSegmentations;
        String text3;
        String accessibility3;
        MAAssetType.MAImageAsset mAImageAsset;
        String hexCharacter;
        BundleBannerRawContent.BannerTextWithAccessibility title;
        BundleBannerRawContent.BannerTextWithAccessibility title2;
        BannerIconWithAccessibility icon;
        String hexCharacter2;
        Map<String, BackgroundImageRawContent> backgroundImage;
        BackgroundImageRawContent backgroundImageRawContent;
        String src;
        Map<String, BackgroundImageRawContent> backgroundImage2;
        BackgroundImageRawContent backgroundImageRawContent2;
        String src2;
        PurchasedBundleBannerRaw banner;
        PurchasedBundleBannerRaw banner2;
        PurchasedBundleBannerRaw banner3;
        PurchasedBundleBannerRaw halfStack;
        BundleHeadingRawContent heading;
        BundleBannerRawContent.BannerTextWithAccessibility name;
        BundleHeadingRawContent heading2;
        BundleBannerRawContent.BannerTextWithAccessibility name2;
        BundleHeadingRawContent heading3;
        BundleBannerRawContent.BannerTextWithAccessibility name3;
        BundleHeadingRawContent heading4;
        BundleBannerRawContent.BannerTextWithAccessibility name4;
        PremiumPurchasedBundleBannerRaw banner4;
        BundleBannerRawContent purchased;
        BackgroundImageRawContent backgroundImage3;
        PremiumPurchasedBundleBannerRaw banner5;
        BundleBannerRawContent purchased2;
        BundleBannerRawContent.BannerCtaDeepLink cta;
        PremiumPurchasedBundleBannerRaw banner6;
        BundleBannerRawContent purchased3;
        BundleBannerRawContent.BannerTextWithAccessibility title3;
        PremiumPurchasedBundleBannerRaw banner7;
        BundleBannerRawContent purchased4;
        BundleBannerRawContent.BannerTextWithAccessibility title4;
        PremiumPurchasedBundleBannerRaw banner8;
        BundleBannerRawContent purchased5;
        BackgroundImageRawContent image;
        Boolean boolIsTappable;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title5;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title6;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title7;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title8;
        Map<String, OrionGeniePurchasedV2BannerRawContent> purchasedFooter;
        MAAssetType mAAssetType;
        MAAssetType mAAssetType2;
        Boolean boolIsTappable2;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility description;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility description2;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title9;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title10;
        Map<String, OrionGeniePurchasedV2BannerRawContent> bannerPurchaseCTA;
        MAAssetType mAAssetType3;
        MAAssetType mAAssetType4;
        Boolean boolIsTappable3;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility description3;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility description4;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title11;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title12;
        Map<String, OrionGeniePurchasedV2BannerRawContent> bannerBookingSelectionDisplayState;
        MAAssetType mAAssetType5;
        MAAssetType mAAssetType6;
        Boolean boolIsTappable4;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility description5;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility description6;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title13;
        OrionGeniePurchasedV2BannerRawContent.BannerTextWithAccessibility title14;
        TipBoardContent.TipBoardHalfStackProductContentRaw virtualQueue;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states;
        String text4;
        String textAccessibility;
        TipBoardContent.TipBoardHalfStackProductContentRaw individual;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states2;
        String text5;
        String textAccessibility2;
        TipBoardContent.TipBoardHalfStackProductContentRaw flex;
        Map<String, TipBoardContent.TipBoardHalfStackProductCTARaw> states3;
        String text6;
        String textAccessibility3;
        OrionTipBoardScreenContent.OrionBannerContent orionBannerContent2;
        Map map4;
        Map mapEmptyMap12;
        String bannerCopyColor;
        String ctaCopyColor;
        String geniePlusAssetId;
        String copyAccessibility;
        String rightCaretAssetId;
        String geniePlusAssetId2;
        String copyAccessibility2;
        String rightCaretAssetId2;
        String geniePlusAssetId3;
        String copyAccessibility3;
        String rightCaretAssetId3;
        String geniePlusAssetId4;
        String copyAccessibility4;
        String rightCaretAssetId4;
        String geniePlusAssetId5;
        String copyAccessibility5;
        String rightCaretAssetId5;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, TipBoardContent.AccessibleCopy> pullToRefreshStates = input.getTipBoardContent().getPullToRefreshStates();
        if (pullToRefreshStates != null) {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(pullToRefreshStates.size()));
            Iterator<T> it = pullToRefreshStates.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                mapEmptyMap.put(entry.getKey(), TextWithAccessibility.Companion.toAccessibilityText(((TipBoardContent.AccessibleCopy) entry.getValue()).getText(), ((TipBoardContent.AccessibleCopy) entry.getValue()).getAccessibility()));
            }
        } else {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("pullToRefreshStates"));
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map map5 = mapEmptyMap;
        Map<String, TipBoardContent.AccessibleCopy> locationStates = input.getTipBoardContent().getLocationStates();
        if (locationStates != null) {
            mapEmptyMap2 = new LinkedHashMap(MapsKt.mapCapacity(locationStates.size()));
            Iterator<T> it2 = locationStates.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                mapEmptyMap2.put(entry2.getKey(), TextWithAccessibility.Companion.toAccessibilityText(((TipBoardContent.AccessibleCopy) entry2.getValue()).getText(), ((TipBoardContent.AccessibleCopy) entry2.getValue()).getAccessibility()));
            }
        } else {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("locationStates"));
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        Map map6 = mapEmptyMap2;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getTipBoardContent().getLoaderDescription(), input.getTipBoardContent().getLoaderDescriptionAccessibility());
        String loaderAccessibility = input.getTipBoardContent().getLoaderAccessibility();
        if (loaderAccessibility == null) {
            loaderAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "loaderAccessibility");
        }
        OrionTipBoardScreenContent.OrionExperienceLoaderContent orionExperienceLoaderContent = new OrionTipBoardScreenContent.OrionExperienceLoaderContent(accessibilityText, loaderAccessibility);
        Map<String, TipBoardContent.EntitlementOfferGroup> entitlementOfferGroups = input.getTipBoardContent().getEntitlementOfferGroups();
        if (entitlementOfferGroups != null) {
            TipBoardContent.EntitlementOfferGroup entitlementOfferGroup = entitlementOfferGroups.get("EXPERIENCES");
            OrionTipBoardScreenContent.EntitlementOfferGroupContent entitlementOfferGroupContent = entitlementOfferGroup != null ? new OrionTipBoardScreenContent.EntitlementOfferGroupContent(companion.toAccessibilityText(entitlementOfferGroup.getTabTitle(), entitlementOfferGroup.getTabTitleAccessibility()), companion.toAccessibilityText(entitlementOfferGroup.getPreferredSectionHeader(), entitlementOfferGroup.getPreferredSectionHeaderAccessibility()), companion.toAccessibilityText(entitlementOfferGroup.getMoreSectionHeader(), entitlementOfferGroup.getMoreSectionHeaderAccessibility()), companion.toAccessibilityText(entitlementOfferGroup.getUnavailableSectionHeader(), entitlementOfferGroup.getUnavailableSectionHeaderAccessibility())) : experienceEntitlementOfferContentFallback();
            TipBoardContent.EntitlementOfferGroup entitlementOfferGroup2 = entitlementOfferGroups.get(OrionCmsPlanTypeKey.DINING);
            entitlementOfferGroupsContent = new OrionTipBoardScreenContent.EntitlementOfferGroupsContent(entitlementOfferGroupContent, entitlementOfferGroup2 != null ? new OrionTipBoardScreenContent.EntitlementOfferGroupContent(companion.toAccessibilityText(entitlementOfferGroup2.getTabTitle(), entitlementOfferGroup2.getTabTitleAccessibility()), companion.toAccessibilityText(entitlementOfferGroup2.getPreferredSectionHeader(), entitlementOfferGroup2.getPreferredSectionHeaderAccessibility()), companion.toAccessibilityText(entitlementOfferGroup2.getMoreSectionHeader(), entitlementOfferGroup2.getMoreSectionHeaderAccessibility()), companion.toAccessibilityText(entitlementOfferGroup2.getUnavailableSectionHeader(), entitlementOfferGroup2.getUnavailableSectionHeaderAccessibility())) : diningEntitlementOfferContentFallback());
        } else {
            entitlementOfferGroupsContent = new OrionTipBoardScreenContent.EntitlementOfferGroupsContent(experienceEntitlementOfferContentFallback(), diningEntitlementOfferContentFallback());
        }
        OrionTipBoardScreenContent.EntitlementOfferGroupsContent entitlementOfferGroupsContent2 = entitlementOfferGroupsContent;
        TipBoardContent.StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner = input.getTipBoardContent().getStaticGeniePlusPurchaseBanner();
        if (staticGeniePlusPurchaseBanner == null || (rightCaretAssetId5 = staticGeniePlusPurchaseBanner.getRightCaretAssetId()) == null || (rightCaret = this.assetCache.get(rightCaretAssetId5)) == null) {
            rightCaret = OrionDefaultPeptasiaAssetTypes.INSTANCE.getRightCaret();
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner2 = input.getTipBoardContent().getStaticGeniePlusPurchaseBanner();
        String copy = staticGeniePlusPurchaseBanner2 != null ? staticGeniePlusPurchaseBanner2.getCopy() : null;
        TipBoardContent.StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner3 = input.getTipBoardContent().getStaticGeniePlusPurchaseBanner();
        if (staticGeniePlusPurchaseBanner3 == null || (copyAccessibility5 = staticGeniePlusPurchaseBanner3.getCopyAccessibility()) == null) {
            strReplace$default = null;
        } else {
            String copy2 = input.getTipBoardContent().getStaticGeniePlusPurchaseBanner().getCopy();
            strReplace$default = StringsKt.replace$default(copyAccessibility5, "{copy}", copy2 == null ? "" : copy2, false, 4, (Object) null);
        }
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(copy, strReplace$default);
        TipBoardContent.StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner4 = input.getTipBoardContent().getStaticGeniePlusPurchaseBanner();
        if (staticGeniePlusPurchaseBanner4 == null || (copyColor = staticGeniePlusPurchaseBanner4.getCopyColor()) == null) {
            copyColor = "";
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner5 = input.getTipBoardContent().getStaticGeniePlusPurchaseBanner();
        if (staticGeniePlusPurchaseBanner5 == null || (geniePlusAssetId5 = staticGeniePlusPurchaseBanner5.getGeniePlusAssetId()) == null || (placeHolder = this.assetCache.get(geniePlusAssetId5)) == null) {
            placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        OrionTipBoardScreenContent.OrionBannerContent orionBannerContent3 = new OrionTipBoardScreenContent.OrionBannerContent(rightCaret, accessibilityText2, copyColor, placeHolder);
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        if (bannerGeniePlusNotPurchasedUnavailable == null || (rightCaretAssetId4 = bannerGeniePlusNotPurchasedUnavailable.getRightCaretAssetId()) == null || (rightCaret2 = this.assetCache.get(rightCaretAssetId4)) == null) {
            rightCaret2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getRightCaret();
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable2 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        String copy3 = bannerGeniePlusNotPurchasedUnavailable2 != null ? bannerGeniePlusNotPurchasedUnavailable2.getCopy() : null;
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable3 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        if (bannerGeniePlusNotPurchasedUnavailable3 == null || (copyAccessibility4 = bannerGeniePlusNotPurchasedUnavailable3.getCopyAccessibility()) == null) {
            strReplace$default2 = null;
        } else {
            String copy4 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable().getCopy();
            strReplace$default2 = StringsKt.replace$default(copyAccessibility4, "{copy}", copy4 == null ? "" : copy4, false, 4, (Object) null);
        }
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(copy3, strReplace$default2);
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable4 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        if (bannerGeniePlusNotPurchasedUnavailable4 == null || (copyColor2 = bannerGeniePlusNotPurchasedUnavailable4.getCopyColor()) == null) {
            copyColor2 = "";
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable5 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        if (bannerGeniePlusNotPurchasedUnavailable5 == null || (geniePlusAssetId4 = bannerGeniePlusNotPurchasedUnavailable5.getGeniePlusAssetId()) == null || (placeHolder2 = this.assetCache.get(geniePlusAssetId4)) == null) {
            placeHolder2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        OrionTipBoardScreenContent.OrionBannerContent orionBannerContent4 = new OrionTipBoardScreenContent.OrionBannerContent(rightCaret2, accessibilityText3, copyColor2, placeHolder2);
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchased = input.getTipBoardContent().getBannerGeniePlusNotPurchased();
        if (bannerGeniePlusNotPurchased == null || (rightCaretAssetId3 = bannerGeniePlusNotPurchased.getRightCaretAssetId()) == null || (rightCaret3 = this.assetCache.get(rightCaretAssetId3)) == null) {
            rightCaret3 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getRightCaret();
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchased2 = input.getTipBoardContent().getBannerGeniePlusNotPurchased();
        String copy5 = bannerGeniePlusNotPurchased2 != null ? bannerGeniePlusNotPurchased2.getCopy() : null;
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchased3 = input.getTipBoardContent().getBannerGeniePlusNotPurchased();
        if (bannerGeniePlusNotPurchased3 == null || (copyAccessibility3 = bannerGeniePlusNotPurchased3.getCopyAccessibility()) == null) {
            strReplace$default3 = null;
        } else {
            String copy6 = input.getTipBoardContent().getBannerGeniePlusNotPurchased().getCopy();
            strReplace$default3 = StringsKt.replace$default(copyAccessibility3, "{copy}", copy6 == null ? "" : copy6, false, 4, (Object) null);
        }
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(copy5, strReplace$default3);
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchased4 = input.getTipBoardContent().getBannerGeniePlusNotPurchased();
        if (bannerGeniePlusNotPurchased4 == null || (copyColor3 = bannerGeniePlusNotPurchased4.getCopyColor()) == null) {
            copyColor3 = "";
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchased5 = input.getTipBoardContent().getBannerGeniePlusNotPurchased();
        if (bannerGeniePlusNotPurchased5 == null || (geniePlusAssetId3 = bannerGeniePlusNotPurchased5.getGeniePlusAssetId()) == null || (placeHolder3 = this.assetCache.get(geniePlusAssetId3)) == null) {
            placeHolder3 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        OrionTipBoardScreenContent.OrionBannerContent orionBannerContent5 = new OrionTipBoardScreenContent.OrionBannerContent(rightCaret3, accessibilityText4, copyColor3, placeHolder3);
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedWithPrice = input.getTipBoardContent().getBannerGeniePlusNotPurchasedWithPrice();
        if (bannerGeniePlusNotPurchasedWithPrice == null || (rightCaretAssetId2 = bannerGeniePlusNotPurchasedWithPrice.getRightCaretAssetId()) == null || (rightCaret4 = this.assetCache.get(rightCaretAssetId2)) == null) {
            rightCaret4 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getRightCaret();
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedWithPrice2 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedWithPrice();
        String copy7 = bannerGeniePlusNotPurchasedWithPrice2 != null ? bannerGeniePlusNotPurchasedWithPrice2.getCopy() : null;
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedWithPrice3 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedWithPrice();
        if (bannerGeniePlusNotPurchasedWithPrice3 == null || (copyAccessibility2 = bannerGeniePlusNotPurchasedWithPrice3.getCopyAccessibility()) == null) {
            strReplace$default4 = null;
        } else {
            String copy8 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedWithPrice().getCopy();
            strReplace$default4 = StringsKt.replace$default(copyAccessibility2, "{copy}", copy8 == null ? "" : copy8, false, 4, (Object) null);
        }
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(copy7, strReplace$default4);
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedWithPrice4 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedWithPrice();
        if (bannerGeniePlusNotPurchasedWithPrice4 == null || (copyColor4 = bannerGeniePlusNotPurchasedWithPrice4.getCopyColor()) == null) {
            copyColor4 = "";
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedWithPrice5 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedWithPrice();
        if (bannerGeniePlusNotPurchasedWithPrice5 == null || (geniePlusAssetId2 = bannerGeniePlusNotPurchasedWithPrice5.getGeniePlusAssetId()) == null || (placeHolder4 = this.assetCache.get(geniePlusAssetId2)) == null) {
            placeHolder4 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        OrionTipBoardScreenContent.OrionBannerContent orionBannerContent6 = new OrionTipBoardScreenContent.OrionBannerContent(rightCaret4, accessibilityText5, copyColor4, placeHolder4);
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable6 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        if (bannerGeniePlusNotPurchasedUnavailable6 == null || (rightCaretAssetId = bannerGeniePlusNotPurchasedUnavailable6.getRightCaretAssetId()) == null || (rightCaret5 = this.assetCache.get(rightCaretAssetId)) == null) {
            rightCaret5 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getRightCaret();
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable7 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        String copy9 = bannerGeniePlusNotPurchasedUnavailable7 != null ? bannerGeniePlusNotPurchasedUnavailable7.getCopy() : null;
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable8 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        if (bannerGeniePlusNotPurchasedUnavailable8 == null || (copyAccessibility = bannerGeniePlusNotPurchasedUnavailable8.getCopyAccessibility()) == null) {
            strReplace$default5 = null;
        } else {
            String copy10 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable().getCopy();
            strReplace$default5 = StringsKt.replace$default(copyAccessibility, "{copy}", copy10 == null ? "" : copy10, false, 4, (Object) null);
        }
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(copy9, strReplace$default5);
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable9 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        if (bannerGeniePlusNotPurchasedUnavailable9 == null || (copyColor5 = bannerGeniePlusNotPurchasedUnavailable9.getCopyColor()) == null) {
            copyColor5 = "";
        }
        TipBoardContent.StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable10 = input.getTipBoardContent().getBannerGeniePlusNotPurchasedUnavailable();
        if (bannerGeniePlusNotPurchasedUnavailable10 == null || (geniePlusAssetId = bannerGeniePlusNotPurchasedUnavailable10.getGeniePlusAssetId()) == null || (placeHolder5 = this.assetCache.get(geniePlusAssetId)) == null) {
            placeHolder5 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        OrionTipBoardScreenContent.OrionBannerContent orionBannerContent7 = new OrionTipBoardScreenContent.OrionBannerContent(rightCaret5, accessibilityText6, copyColor5, placeHolder5);
        Map<String, Map<String, TipBoardContent.TipBoardBannerStateContentRaw>> tipBoardGeniePlusBannerStates = input.getTipBoardContent().getTipBoardGeniePlusBannerStates();
        if (tipBoardGeniePlusBannerStates != null) {
            mapEmptyMap3 = new LinkedHashMap(MapsKt.mapCapacity(tipBoardGeniePlusBannerStates.size()));
            Iterator it3 = tipBoardGeniePlusBannerStates.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it3.next();
                Object key = entry3.getKey();
                Map map7 = (Map) entry3.getValue();
                if (map7 != null) {
                    mapEmptyMap12 = new LinkedHashMap(MapsKt.mapCapacity(map7.size()));
                    Iterator it4 = map7.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry4 = (Map.Entry) it4.next();
                        Iterator it5 = it4;
                        Object key2 = entry4.getKey();
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        String geniePlusAssetId6 = tipBoardBannerStateContentRaw != null ? tipBoardBannerStateContentRaw.getGeniePlusAssetId() : null;
                        OrionTipBoardScreenContent.OrionBannerContent orionBannerContent8 = orionBannerContent7;
                        MAAssetType mAAssetType7 = this.assetCache.get(geniePlusAssetId6 == null ? "" : geniePlusAssetId6);
                        TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw2 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        String bannerCopy = tipBoardBannerStateContentRaw2 != null ? tipBoardBannerStateContentRaw2.getBannerCopy() : null;
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw3 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        TextWithAccessibility accessibilityText7 = companion2.toAccessibilityText(bannerCopy, tipBoardBannerStateContentRaw3 != null ? tipBoardBannerStateContentRaw3.getBannerCopyAccessibility() : null);
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw4 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        if (tipBoardBannerStateContentRaw4 == null || (bannerCopyColor = tipBoardBannerStateContentRaw4.getBannerCopyColor()) == null) {
                            bannerCopyColor = "#FFFFFF";
                        }
                        String str = bannerCopyColor;
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw5 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        String drawerCopyMajor = tipBoardBannerStateContentRaw5 != null ? tipBoardBannerStateContentRaw5.getDrawerCopyMajor() : null;
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw6 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        TextWithAccessibility accessibilityText8 = companion2.toAccessibilityText(drawerCopyMajor, tipBoardBannerStateContentRaw6 != null ? tipBoardBannerStateContentRaw6.getDrawerCopyMajorAccessibility() : null);
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw7 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        String drawerCopyMinor = tipBoardBannerStateContentRaw7 != null ? tipBoardBannerStateContentRaw7.getDrawerCopyMinor() : null;
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw8 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        TextWithAccessibility accessibilityText9 = companion2.toAccessibilityText(drawerCopyMinor, tipBoardBannerStateContentRaw8 != null ? tipBoardBannerStateContentRaw8.getDrawerCopyMinorAccessibility() : null);
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw9 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        String ctaCopy = tipBoardBannerStateContentRaw9 != null ? tipBoardBannerStateContentRaw9.getCtaCopy() : null;
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw10 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        TextWithAccessibility accessibilityText10 = companion2.toAccessibilityText(ctaCopy, tipBoardBannerStateContentRaw10 != null ? tipBoardBannerStateContentRaw10.getCtaCopyAccessibility() : null);
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw11 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        String v2CtaCopy = tipBoardBannerStateContentRaw11 != null ? tipBoardBannerStateContentRaw11.getV2CtaCopy() : null;
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw12 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        TextWithAccessibility accessibilityText11 = companion2.toAccessibilityText(v2CtaCopy, tipBoardBannerStateContentRaw12 != null ? tipBoardBannerStateContentRaw12.getV2CtaCopyAccessibility() : null);
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw13 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        if (tipBoardBannerStateContentRaw13 == null || (ctaCopyColor = tipBoardBannerStateContentRaw13.getCtaCopyColor()) == null) {
                            ctaCopyColor = "#0079BC";
                        }
                        String str2 = ctaCopyColor;
                        TipBoardContent.TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw14 = (TipBoardContent.TipBoardBannerStateContentRaw) entry4.getValue();
                        String rightCaretAssetId6 = tipBoardBannerStateContentRaw14 != null ? tipBoardBannerStateContentRaw14.getRightCaretAssetId() : null;
                        MAAssetCache<OrionCMSDocument> mAAssetCache = this.assetCache;
                        if (rightCaretAssetId6 == null) {
                            rightCaretAssetId6 = "";
                        }
                        mapEmptyMap12.put(key2, new OrionTipBoardScreenContent.TipBoardBannerStateContent(mAAssetType7, accessibilityText7, str, accessibilityText8, accessibilityText9, accessibilityText10, accessibilityText11, str2, mAAssetCache.get(rightCaretAssetId6)));
                        it4 = it5;
                        map5 = map5;
                        orionBannerContent7 = orionBannerContent8;
                    }
                    orionBannerContent2 = orionBannerContent7;
                    map4 = map5;
                } else {
                    orionBannerContent2 = orionBannerContent7;
                    map4 = map5;
                    mapEmptyMap12 = MapsKt.emptyMap();
                }
                mapEmptyMap3.put(key, mapEmptyMap12);
                it3 = it3;
                map5 = map4;
                orionBannerContent7 = orionBannerContent2;
            }
            orionBannerContent = orionBannerContent7;
            map = map5;
        } else {
            orionBannerContent = orionBannerContent7;
            map = map5;
            mapEmptyMap3 = MapsKt.emptyMap();
        }
        Map map8 = mapEmptyMap3;
        TipBoardContent.TipBoardHalfStackContentRaw halfStack2 = input.getTipBoardContent().getHalfStack();
        if (halfStack2 == null || (flex = halfStack2.getFlex()) == null || (states3 = flex.getStates()) == null) {
            mapEmptyMap4 = MapsKt.emptyMap();
        } else {
            mapEmptyMap4 = new LinkedHashMap(MapsKt.mapCapacity(states3.size()));
            Iterator<T> it6 = states3.entrySet().iterator();
            while (it6.hasNext()) {
                Map.Entry entry5 = (Map.Entry) it6.next();
                Object key3 = entry5.getKey();
                TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw = (TipBoardContent.TipBoardHalfStackProductCTARaw) entry5.getValue();
                String assetId = tipBoardHalfStackProductCTARaw != null ? tipBoardHalfStackProductCTARaw.getAssetId() : null;
                MAAssetCache<OrionCMSDocument> mAAssetCache2 = this.assetCache;
                if (assetId == null) {
                    assetId = "";
                }
                MAAssetType mAAssetType8 = mAAssetCache2.get(assetId);
                TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw2 = (TipBoardContent.TipBoardHalfStackProductCTARaw) entry5.getValue();
                if (tipBoardHalfStackProductCTARaw2 == null || (text6 = tipBoardHalfStackProductCTARaw2.getText()) == null) {
                    text6 = "";
                }
                TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw3 = (TipBoardContent.TipBoardHalfStackProductCTARaw) entry5.getValue();
                if (tipBoardHalfStackProductCTARaw3 == null || (textAccessibility3 = tipBoardHalfStackProductCTARaw3.getTextAccessibility()) == null) {
                    textAccessibility3 = "";
                }
                mapEmptyMap4.put(key3, new OrionTipBoardScreenContent.TipBoardHalfStackProductCTA(mAAssetType8, text6, textAccessibility3));
            }
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductContent tipBoardHalfStackProductContent = new OrionTipBoardScreenContent.TipBoardHalfStackProductContent(mapEmptyMap4);
        TipBoardContent.TipBoardHalfStackContentRaw halfStack3 = input.getTipBoardContent().getHalfStack();
        if (halfStack3 == null || (individual = halfStack3.getIndividual()) == null || (states2 = individual.getStates()) == null) {
            mapEmptyMap5 = MapsKt.emptyMap();
        } else {
            mapEmptyMap5 = new LinkedHashMap(MapsKt.mapCapacity(states2.size()));
            Iterator it7 = states2.entrySet().iterator();
            while (it7.hasNext()) {
                Map.Entry entry6 = (Map.Entry) it7.next();
                Object key4 = entry6.getKey();
                TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw4 = (TipBoardContent.TipBoardHalfStackProductCTARaw) entry6.getValue();
                String assetId2 = tipBoardHalfStackProductCTARaw4 != null ? tipBoardHalfStackProductCTARaw4.getAssetId() : null;
                MAAssetCache<OrionCMSDocument> mAAssetCache3 = this.assetCache;
                if (assetId2 == null) {
                    assetId2 = "";
                }
                MAAssetType mAAssetType9 = mAAssetCache3.get(assetId2);
                TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw5 = (TipBoardContent.TipBoardHalfStackProductCTARaw) entry6.getValue();
                if (tipBoardHalfStackProductCTARaw5 == null || (text5 = tipBoardHalfStackProductCTARaw5.getText()) == null) {
                    text5 = "";
                }
                TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw6 = (TipBoardContent.TipBoardHalfStackProductCTARaw) entry6.getValue();
                if (tipBoardHalfStackProductCTARaw6 == null || (textAccessibility2 = tipBoardHalfStackProductCTARaw6.getTextAccessibility()) == null) {
                    textAccessibility2 = "";
                }
                Iterator it8 = it7;
                mapEmptyMap5.put(key4, new OrionTipBoardScreenContent.TipBoardHalfStackProductCTA(mAAssetType9, text5, textAccessibility2));
                it7 = it8;
            }
        }
        OrionTipBoardScreenContent.TipBoardHalfStackProductContent tipBoardHalfStackProductContent2 = new OrionTipBoardScreenContent.TipBoardHalfStackProductContent(mapEmptyMap5);
        TipBoardContent.TipBoardHalfStackContentRaw halfStack4 = input.getTipBoardContent().getHalfStack();
        if (halfStack4 == null || (virtualQueue = halfStack4.getVirtualQueue()) == null || (states = virtualQueue.getStates()) == null) {
            map2 = map6;
            mapEmptyMap6 = MapsKt.emptyMap();
        } else {
            mapEmptyMap6 = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator it9 = states.entrySet().iterator();
            while (it9.hasNext()) {
                Map.Entry entry7 = (Map.Entry) it9.next();
                Object key5 = entry7.getKey();
                TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw7 = (TipBoardContent.TipBoardHalfStackProductCTARaw) entry7.getValue();
                String assetId3 = tipBoardHalfStackProductCTARaw7 != null ? tipBoardHalfStackProductCTARaw7.getAssetId() : null;
                Iterator it10 = it9;
                MAAssetCache<OrionCMSDocument> mAAssetCache4 = this.assetCache;
                if (assetId3 == null) {
                    assetId3 = "";
                }
                MAAssetType mAAssetType10 = mAAssetCache4.get(assetId3);
                TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw8 = (TipBoardContent.TipBoardHalfStackProductCTARaw) entry7.getValue();
                if (tipBoardHalfStackProductCTARaw8 == null || (text4 = tipBoardHalfStackProductCTARaw8.getText()) == null) {
                    text4 = "";
                }
                TipBoardContent.TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw9 = (TipBoardContent.TipBoardHalfStackProductCTARaw) entry7.getValue();
                if (tipBoardHalfStackProductCTARaw9 == null || (textAccessibility = tipBoardHalfStackProductCTARaw9.getTextAccessibility()) == null) {
                    textAccessibility = "";
                }
                Map map9 = map6;
                mapEmptyMap6.put(key5, new OrionTipBoardScreenContent.TipBoardHalfStackProductCTA(mAAssetType10, text4, textAccessibility));
                it9 = it10;
                map6 = map9;
            }
            map2 = map6;
        }
        OrionTipBoardScreenContent.TipBoardHalfStackContent tipBoardHalfStackContent = new OrionTipBoardScreenContent.TipBoardHalfStackContent(tipBoardHalfStackProductContent, tipBoardHalfStackProductContent2, new OrionTipBoardScreenContent.TipBoardHalfStackProductContent(mapEmptyMap6));
        OrionCMSBannerGeniePlusV2PurchasedRaw purchased6 = input.getTipBoardBannerContent().getPurchased();
        if (purchased6 == null || (bannerBookingSelectionDisplayState = purchased6.getBannerBookingSelectionDisplayState()) == null) {
            mapEmptyMap7 = MapsKt.emptyMap();
        } else {
            mapEmptyMap7 = new LinkedHashMap(MapsKt.mapCapacity(bannerBookingSelectionDisplayState.size()));
            Iterator<T> it11 = bannerBookingSelectionDisplayState.entrySet().iterator();
            while (it11.hasNext()) {
                Map.Entry entry8 = (Map.Entry) it11.next();
                Object key6 = entry8.getKey();
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent = (OrionGeniePurchasedV2BannerRawContent) entry8.getValue();
                if (orionGeniePurchasedV2BannerRawContent != null) {
                    MAAssetCache<OrionCMSDocument> mAAssetCache5 = this.assetCache;
                    String assetId4 = orionGeniePurchasedV2BannerRawContent.getAssetId();
                    if (assetId4 == null) {
                        assetId4 = "";
                    }
                    mAAssetType5 = mAAssetCache5.get(assetId4);
                } else {
                    mAAssetType5 = null;
                }
                if (orionGeniePurchasedV2BannerRawContent != null) {
                    MAAssetCache<OrionCMSDocument> mAAssetCache6 = this.assetCache;
                    String ctaIconAssetId = orionGeniePurchasedV2BannerRawContent.getCtaIconAssetId();
                    if (ctaIconAssetId == null) {
                        ctaIconAssetId = "";
                    }
                    mAAssetType6 = mAAssetCache6.get(ctaIconAssetId);
                } else {
                    mAAssetType6 = null;
                }
                TextWithAccessibility.Companion companion3 = TextWithAccessibility.Companion;
                mapEmptyMap7.put(key6, new OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2(mAAssetType5, mAAssetType6, companion3.toAccessibilityText((orionGeniePurchasedV2BannerRawContent == null || (title14 = orionGeniePurchasedV2BannerRawContent.getTitle()) == null) ? null : title14.getText(), (orionGeniePurchasedV2BannerRawContent == null || (title13 = orionGeniePurchasedV2BannerRawContent.getTitle()) == null) ? null : title13.getTextAccessibility()), companion3.toAccessibilityText((orionGeniePurchasedV2BannerRawContent == null || (description6 = orionGeniePurchasedV2BannerRawContent.getDescription()) == null) ? null : description6.getText(), (orionGeniePurchasedV2BannerRawContent == null || (description5 = orionGeniePurchasedV2BannerRawContent.getDescription()) == null) ? null : description5.getTextAccessibility()), Boolean.valueOf((orionGeniePurchasedV2BannerRawContent == null || (boolIsTappable4 = orionGeniePurchasedV2BannerRawContent.isTappable()) == null) ? false : boolIsTappable4.booleanValue())));
            }
        }
        OrionCMSBannerGeniePlusV2PurchasedRaw purchased7 = input.getTipBoardBannerContent().getPurchased();
        if (purchased7 == null || (bannerPurchaseCTA = purchased7.getBannerPurchaseCTA()) == null) {
            mapEmptyMap8 = MapsKt.emptyMap();
        } else {
            mapEmptyMap8 = new LinkedHashMap(MapsKt.mapCapacity(bannerPurchaseCTA.size()));
            for (Iterator it12 = bannerPurchaseCTA.entrySet().iterator(); it12.hasNext(); it12 = it12) {
                Map.Entry entry9 = (Map.Entry) it12.next();
                Object key7 = entry9.getKey();
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent2 = (OrionGeniePurchasedV2BannerRawContent) entry9.getValue();
                if (orionGeniePurchasedV2BannerRawContent2 != null) {
                    MAAssetCache<OrionCMSDocument> mAAssetCache7 = this.assetCache;
                    String assetId5 = orionGeniePurchasedV2BannerRawContent2.getAssetId();
                    if (assetId5 == null) {
                        assetId5 = "";
                    }
                    mAAssetType3 = mAAssetCache7.get(assetId5);
                } else {
                    mAAssetType3 = null;
                }
                if (orionGeniePurchasedV2BannerRawContent2 != null) {
                    MAAssetCache<OrionCMSDocument> mAAssetCache8 = this.assetCache;
                    String ctaIconAssetId2 = orionGeniePurchasedV2BannerRawContent2.getCtaIconAssetId();
                    if (ctaIconAssetId2 == null) {
                        ctaIconAssetId2 = "";
                    }
                    mAAssetType4 = mAAssetCache8.get(ctaIconAssetId2);
                } else {
                    mAAssetType4 = null;
                }
                TextWithAccessibility.Companion companion4 = TextWithAccessibility.Companion;
                mapEmptyMap8.put(key7, new OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2(mAAssetType3, mAAssetType4, companion4.toAccessibilityText((orionGeniePurchasedV2BannerRawContent2 == null || (title12 = orionGeniePurchasedV2BannerRawContent2.getTitle()) == null) ? null : title12.getText(), (orionGeniePurchasedV2BannerRawContent2 == null || (title11 = orionGeniePurchasedV2BannerRawContent2.getTitle()) == null) ? null : title11.getTextAccessibility()), companion4.toAccessibilityText((orionGeniePurchasedV2BannerRawContent2 == null || (description4 = orionGeniePurchasedV2BannerRawContent2.getDescription()) == null) ? null : description4.getText(), (orionGeniePurchasedV2BannerRawContent2 == null || (description3 = orionGeniePurchasedV2BannerRawContent2.getDescription()) == null) ? null : description3.getTextAccessibility()), Boolean.valueOf((orionGeniePurchasedV2BannerRawContent2 == null || (boolIsTappable3 = orionGeniePurchasedV2BannerRawContent2.isTappable()) == null) ? false : boolIsTappable3.booleanValue())));
            }
        }
        OrionCMSBannerGeniePlusV2PurchasedRaw purchased8 = input.getTipBoardBannerContent().getPurchased();
        if (purchased8 == null || (purchasedFooter = purchased8.getPurchasedFooter()) == null) {
            mapEmptyMap9 = MapsKt.emptyMap();
        } else {
            mapEmptyMap9 = new LinkedHashMap(MapsKt.mapCapacity(purchasedFooter.size()));
            for (Iterator it13 = purchasedFooter.entrySet().iterator(); it13.hasNext(); it13 = it13) {
                Map.Entry entry10 = (Map.Entry) it13.next();
                Object key8 = entry10.getKey();
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent3 = (OrionGeniePurchasedV2BannerRawContent) entry10.getValue();
                if (orionGeniePurchasedV2BannerRawContent3 != null) {
                    MAAssetCache<OrionCMSDocument> mAAssetCache9 = this.assetCache;
                    String assetId6 = orionGeniePurchasedV2BannerRawContent3.getAssetId();
                    mAAssetType = mAAssetCache9.get(assetId6 == null ? "" : assetId6);
                } else {
                    mAAssetType = null;
                }
                if (orionGeniePurchasedV2BannerRawContent3 != null) {
                    MAAssetCache<OrionCMSDocument> mAAssetCache10 = this.assetCache;
                    String ctaIconAssetId3 = orionGeniePurchasedV2BannerRawContent3.getCtaIconAssetId();
                    if (ctaIconAssetId3 == null) {
                        ctaIconAssetId3 = "";
                    }
                    mAAssetType2 = mAAssetCache10.get(ctaIconAssetId3);
                } else {
                    mAAssetType2 = null;
                }
                TextWithAccessibility.Companion companion5 = TextWithAccessibility.Companion;
                mapEmptyMap9.put(key8, new OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2(mAAssetType, mAAssetType2, companion5.toAccessibilityText((orionGeniePurchasedV2BannerRawContent3 == null || (title10 = orionGeniePurchasedV2BannerRawContent3.getTitle()) == null) ? null : title10.getText(), (orionGeniePurchasedV2BannerRawContent3 == null || (title9 = orionGeniePurchasedV2BannerRawContent3.getTitle()) == null) ? null : title9.getTextAccessibility()), companion5.toAccessibilityText((orionGeniePurchasedV2BannerRawContent3 == 0 || (description2 = orionGeniePurchasedV2BannerRawContent3.getDescription()) == null) ? null : description2.getText(), (orionGeniePurchasedV2BannerRawContent3 == 0 || (description = orionGeniePurchasedV2BannerRawContent3.getDescription()) == null) ? null : description.getTextAccessibility()), Boolean.valueOf((orionGeniePurchasedV2BannerRawContent3 == 0 || (boolIsTappable2 = orionGeniePurchasedV2BannerRawContent3.isTappable()) == null) ? false : boolIsTappable2.booleanValue())));
            }
        }
        OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerPurchasedStateV2Content tipBoardBannerPurchasedStateV2Content = new OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerPurchasedStateV2Content(mapEmptyMap7, mapEmptyMap8, mapEmptyMap9);
        Map<String, OrionGeniePurchasedV2BannerRawContent> notPurchased = input.getTipBoardBannerContent().getNotPurchased();
        if (notPurchased != null) {
            mapEmptyMap10 = new LinkedHashMap(MapsKt.mapCapacity(notPurchased.size()));
            for (Iterator it14 = notPurchased.entrySet().iterator(); it14.hasNext(); it14 = it14) {
                Map.Entry entry11 = (Map.Entry) it14.next();
                Object key9 = entry11.getKey();
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent4 = (OrionGeniePurchasedV2BannerRawContent) entry11.getValue();
                String assetId7 = orionGeniePurchasedV2BannerRawContent4 != null ? orionGeniePurchasedV2BannerRawContent4.getAssetId() : null;
                MAAssetCache<OrionCMSDocument> mAAssetCache11 = this.assetCache;
                if (assetId7 == null) {
                    assetId7 = "";
                }
                MAAssetType mAAssetType11 = mAAssetCache11.get(assetId7);
                TextWithAccessibility.Companion companion6 = TextWithAccessibility.Companion;
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent5 = (OrionGeniePurchasedV2BannerRawContent) entry11.getValue();
                String text7 = (orionGeniePurchasedV2BannerRawContent5 == null || (title8 = orionGeniePurchasedV2BannerRawContent5.getTitle()) == null) ? null : title8.getText();
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent6 = (OrionGeniePurchasedV2BannerRawContent) entry11.getValue();
                TextWithAccessibility accessibilityText12 = companion6.toAccessibilityText(text7, (orionGeniePurchasedV2BannerRawContent6 == null || (title7 = orionGeniePurchasedV2BannerRawContent6.getTitle()) == null) ? null : title7.getTextAccessibility());
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent7 = (OrionGeniePurchasedV2BannerRawContent) entry11.getValue();
                String text8 = (orionGeniePurchasedV2BannerRawContent7 == null || (title6 = orionGeniePurchasedV2BannerRawContent7.getTitle()) == null) ? null : title6.getText();
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent8 = (OrionGeniePurchasedV2BannerRawContent) entry11.getValue();
                TextWithAccessibility accessibilityText13 = companion6.toAccessibilityText(text8, (orionGeniePurchasedV2BannerRawContent8 == null || (title5 = orionGeniePurchasedV2BannerRawContent8.getTitle()) == null) ? null : title5.getTextAccessibility());
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent9 = (OrionGeniePurchasedV2BannerRawContent) entry11.getValue();
                String ctaIconAssetId4 = orionGeniePurchasedV2BannerRawContent9 != null ? orionGeniePurchasedV2BannerRawContent9.getCtaIconAssetId() : null;
                MAAssetCache<OrionCMSDocument> mAAssetCache12 = this.assetCache;
                if (ctaIconAssetId4 == null) {
                    ctaIconAssetId4 = "";
                }
                MAAssetType mAAssetType12 = mAAssetCache12.get(ctaIconAssetId4);
                OrionGeniePurchasedV2BannerRawContent orionGeniePurchasedV2BannerRawContent10 = (OrionGeniePurchasedV2BannerRawContent) entry11.getValue();
                mapEmptyMap10.put(key9, new OrionTipBoardScreenContent.TipBoardBannerV2Content.TipBoardBannerContentV2(mAAssetType11, mAAssetType12, accessibilityText12, accessibilityText13, Boolean.valueOf((orionGeniePurchasedV2BannerRawContent10 == null || (boolIsTappable = orionGeniePurchasedV2BannerRawContent10.isTappable()) == null) ? false : boolIsTappable.booleanValue())));
            }
        } else {
            mapEmptyMap10 = MapsKt.emptyMap();
        }
        Map map10 = mapEmptyMap10;
        Map<String, String> commonMappedKeys = input.getTipBoardBannerContent().getCommonMappedKeys();
        if (commonMappedKeys != null) {
            mapEmptyMap11 = new LinkedHashMap(MapsKt.mapCapacity(commonMappedKeys.size()));
            Iterator<T> it15 = commonMappedKeys.entrySet().iterator();
            while (it15.hasNext()) {
                Map.Entry entry12 = (Map.Entry) it15.next();
                Object key10 = entry12.getKey();
                String str3 = (String) entry12.getValue();
                if (str3 == null) {
                    str3 = "";
                }
                mapEmptyMap11.put(key10, str3);
            }
        } else {
            mapEmptyMap11 = MapsKt.emptyMap();
        }
        PremierRawContent premier = input.getTipBoardBundleBannerContent().getPremier();
        if (premier == null || (banner8 = premier.getBanner()) == null || (purchased5 = banner8.getPurchased()) == null || (image = purchased5.getImage()) == null) {
            map3 = mapEmptyMap11;
            url = null;
        } else {
            Map map11 = mapEmptyMap11;
            url = image.getUrl();
            map3 = map11;
        }
        PremierRawContent premier2 = input.getTipBoardBundleBannerContent().getPremier();
        String text9 = (premier2 == null || (banner7 = premier2.getBanner()) == null || (purchased4 = banner7.getPurchased()) == null || (title4 = purchased4.getTitle()) == null) ? null : title4.getText();
        PremierRawContent premier3 = input.getTipBoardBundleBannerContent().getPremier();
        String accessibility4 = (premier3 == null || (banner6 = premier3.getBanner()) == null || (purchased3 = banner6.getPurchased()) == null || (title3 = purchased3.getTitle()) == null) ? null : title3.getAccessibility();
        PremierRawContent premier4 = input.getTipBoardBundleBannerContent().getPremier();
        String deepLink = (premier4 == null || (banner5 = premier4.getBanner()) == null || (purchased2 = banner5.getPurchased()) == null || (cta = purchased2.getCta()) == null) ? null : cta.getDeepLink();
        PremierRawContent premier5 = input.getTipBoardBundleBannerContent().getPremier();
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateTipBoardBundleBannerData = createTipBoardBundleBannerData((premier5 == null || (banner4 = premier5.getBanner()) == null || (purchased = banner4.getPurchased()) == null || (backgroundImage3 = purchased.getBackgroundImage()) == null) ? null : backgroundImage3.getUrl(), url, text9, accessibility4, deepLink);
        PremierRawContent premier6 = input.getTipBoardBundleBannerContent().getPremier();
        if (premier6 == null || (heading4 = premier6.getHeading()) == null || (name4 = heading4.getName()) == null || (text = name4.getText()) == null) {
            text = "";
        }
        PremierRawContent premier7 = input.getTipBoardBundleBannerContent().getPremier();
        if (premier7 == null || (heading3 = premier7.getHeading()) == null || (name3 = heading3.getName()) == null || (accessibility = name3.getAccessibility()) == null) {
            accessibility = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(text, accessibility);
        MultiPassRawContent multiPass = input.getTipBoardBundleBannerContent().getMultiPass();
        if (multiPass == null || (heading2 = multiPass.getHeading()) == null || (name2 = heading2.getName()) == null || (text2 = name2.getText()) == null) {
            text2 = "";
        }
        MultiPassRawContent multiPass2 = input.getTipBoardBundleBannerContent().getMultiPass();
        if (multiPass2 == null || (heading = multiPass2.getHeading()) == null || (name = heading.getName()) == null || (accessibility2 = name.getAccessibility()) == null) {
            accessibility2 = "";
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(text2, accessibility2);
        MultiPassRawContent multiPass3 = input.getTipBoardBundleBannerContent().getMultiPass();
        Map<String, OrionTipBoardScreenContent.TipBoardBundleBannerData> mapCreateBundleBannerContent = createBundleBannerContent((multiPass3 == null || (halfStack = multiPass3.getHalfStack()) == null) ? null : halfStack.getPurchased());
        MultiPassRawContent multiPass4 = input.getTipBoardBundleBannerContent().getMultiPass();
        OrionTipBoardScreenContent.BundleBannerContent bundleBannerContent = new OrionTipBoardScreenContent.BundleBannerContent(mapCreateBundleBannerContent, createBundleBannerContent((multiPass4 == null || (banner3 = multiPass4.getBanner()) == null) ? null : banner3.getNotPurchased()));
        MultiPassRawContent multiPass5 = input.getTipBoardBundleBannerContent().getMultiPass();
        Map<String, OrionTipBoardScreenContent.TipBoardBundleBannerData> mapCreateBundleBannerContent2 = createBundleBannerContent((multiPass5 == null || (banner2 = multiPass5.getBanner()) == null) ? null : banner2.getPurchased());
        MultiPassRawContent multiPass6 = input.getTipBoardBundleBannerContent().getMultiPass();
        OrionTipBoardScreenContent.BundleBannerContent bundleBannerContent2 = new OrionTipBoardScreenContent.BundleBannerContent(mapCreateBundleBannerContent2, createBundleBannerContent((multiPass6 == null || (banner = multiPass6.getBanner()) == null) ? null : banner.getNotPurchased()));
        OrionTipBoardScreenContent.CommonCtaBundleContent commonCtaBundleContentCreateCommonCtaBundleContent = createCommonCtaBundleContent(input.getTipBoardBundleBannerContent().getCta());
        MultiPassRawContent multiPass7 = input.getTipBoardBundleBannerContent().getMultiPass();
        OrionTipBoardScreenContent.CtaMultiPassBundleContent ctaMultiPassBundleContentCreateMultiPassCtaBundleContent = createMultiPassCtaBundleContent(multiPass7 != null ? multiPass7.getCta() : null);
        PremierRawContent premier8 = input.getTipBoardBundleBannerContent().getPremier();
        OrionTipBoardScreenContent.CtaPremiumBundleContent ctaPremiumBundleContentCreatePremiumCtaBundleContent = createPremiumCtaBundleContent(premier8 != null ? premier8.getCta() : null);
        OrionTipBoardScreenContent.TipBoardBannerV2Content tipBoardBannerV2Content = new OrionTipBoardScreenContent.TipBoardBannerV2Content(tipBoardBannerPurchasedStateV2Content, map10, map3);
        PremierRawContent premier9 = input.getTipBoardBundleBannerContent().getPremier();
        if (premier9 == null || (showPassBenefitsAccessibility = premier9.getShowPassBenefitsAccessibility()) == null) {
            showPassBenefitsAccessibility = "Show Pass Benefits";
        }
        OrionTipBoardScreenContent.TipBoardPremiumBundleBanner tipBoardPremiumBundleBanner = new OrionTipBoardScreenContent.TipBoardPremiumBundleBanner(tipBoardBundleBannerDataCreateTipBoardBundleBannerData, ctaPremiumBundleContentCreatePremiumCtaBundleContent, textWithAccessibility, showPassBenefitsAccessibility);
        OrionTipBoardScreenContent.TipBoardMultiPassBundleBannerContent tipBoardMultiPassBundleBannerContent = new OrionTipBoardScreenContent.TipBoardMultiPassBundleBannerContent(bundleBannerContent2, ctaMultiPassBundleContentCreateMultiPassCtaBundleContent, bundleBannerContent, textWithAccessibility2);
        MAAssetType.MAImageAsset mAImageAsset2 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://test", (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        LLEntranceBannerRaw llEntranceBanner = input.getTipBoardBundleBannerContent().getLlEntranceBanner();
        MAAssetType.MAImageAsset mAImageAsset3 = (llEntranceBanner == null || (backgroundImage2 = llEntranceBanner.getBackgroundImage()) == null || (backgroundImageRawContent2 = backgroundImage2.get("multiPass")) == null || (src2 = backgroundImageRawContent2.getSrc()) == null) ? mAImageAsset2 : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(src2, (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        LLEntranceBannerRaw llEntranceBanner2 = input.getTipBoardBundleBannerContent().getLlEntranceBanner();
        if (llEntranceBanner2 != null && (backgroundImage = llEntranceBanner2.getBackgroundImage()) != null && (backgroundImageRawContent = backgroundImage.get("premier")) != null && (src = backgroundImageRawContent.getSrc()) != null) {
            mAImageAsset2 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(src, (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        OrionTipBoardScreenContent.BackgroundImageContent backgroundImageContent = new OrionTipBoardScreenContent.BackgroundImageContent(mAImageAsset3, mAImageAsset2);
        LLEntranceBannerRaw llEntranceBanner3 = input.getTipBoardBundleBannerContent().getLlEntranceBanner();
        int i = 16;
        Integer intOrNull = (llEntranceBanner3 == null || (icon = llEntranceBanner3.getIcon()) == null || (hexCharacter2 = icon.getHexCharacter()) == null) ? null : StringsKt.toIntOrNull(hexCharacter2, 16);
        MAAssetType.MAImageAsset mAImageAsset4 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon((intOrNull != null ? Character.valueOf((char) intOrNull.intValue()) : "").toString(), 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility.Companion companion7 = TextWithAccessibility.Companion;
        LLEntranceBannerRaw llEntranceBanner4 = input.getTipBoardBundleBannerContent().getLlEntranceBanner();
        String text10 = (llEntranceBanner4 == null || (title2 = llEntranceBanner4.getTitle()) == null) ? null : title2.getText();
        LLEntranceBannerRaw llEntranceBanner5 = input.getTipBoardBundleBannerContent().getLlEntranceBanner();
        OrionTipBoardScreenContent.TipBoardBundleBannerContent tipBoardBundleBannerContent = new OrionTipBoardScreenContent.TipBoardBundleBannerContent(new OrionTipBoardScreenContent.LLEntranceBanner(backgroundImageContent, mAImageAsset4, companion7.toAccessibilityText(text10, (llEntranceBanner5 == null || (title = llEntranceBanner5.getTitle()) == null) ? null : title.getAccessibility())), tipBoardMultiPassBundleBannerContent, tipBoardPremiumBundleBanner, commonCtaBundleContentCreateCommonCtaBundleContent);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        OrionCMSBrcCommonDocument brcContent = input.getBrcContent();
        if (brcContent != null && (productSegmentations = brcContent.getProductSegmentations()) != null) {
            Iterator<T> it16 = productSegmentations.entrySet().iterator();
            while (it16.hasNext()) {
                Map.Entry entry13 = (Map.Entry) it16.next();
                Object key11 = entry13.getKey();
                BannerTextWithAccessibility title15 = ((OrionBrcCommonRawContent) entry13.getValue()).getTipBoardExperienceSelectionSegmentIndicator().getTitle();
                if (title15 == null || (text3 = title15.getText()) == null) {
                    text3 = "";
                }
                BannerTextWithAccessibility title16 = ((OrionBrcCommonRawContent) entry13.getValue()).getTipBoardExperienceSelectionSegmentIndicator().getTitle();
                if (title16 == null || (accessibility3 = title16.getAccessibility()) == null) {
                    accessibility3 = "";
                }
                IconContainer icon2 = ((OrionBrcCommonRawContent) entry13.getValue()).getTipBoardExperienceSelectionSegmentIndicator().getIcon();
                if (icon2 == null || (hexCharacter = icon2.getHexCharacter()) == null) {
                    mAImageAsset = null;
                } else {
                    Integer intOrNull2 = StringsKt.toIntOrNull(hexCharacter, i);
                    mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon((intOrNull2 != null ? Character.valueOf((char) intOrNull2.intValue()) : "").toString(), 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
                }
                linkedHashMap.put(key11, new OrionTipBoardScreenContent.TipBoardBrcCommonContent(new TextWithAccessibility(text3, accessibility3), mAImageAsset));
                i = 16;
            }
        }
        TextWithAccessibility.Companion companion8 = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText14 = companion8.toAccessibilityText(input.getTipBoardContent().getChangeLocationCta(), input.getTipBoardContent().getChangeLocationCtaAccessibility());
        TextWithAccessibility accessibilityText15 = companion8.toAccessibilityText(input.getTipBoardContent().getEditSelections(), input.getTipBoardContent().getEditSelectionsAccessibility());
        TextWithAccessibility accessibilityText16 = companion8.toAccessibilityText(input.getTipBoardContent().getNoPreferredExperiences(), input.getTipBoardContent().getNoPreferredExperiencesAccessibility());
        String itemAccessibility = input.getTipBoardContent().getItemAccessibility();
        return new OrionTipBoardScreenContent(map, map2, entitlementOfferGroupsContent2, accessibilityText14, accessibilityText15, accessibilityText16, itemAccessibility == null ? "" : itemAccessibility, orionExperienceLoaderContent, createOnBoardingSuggestionBox(input.getTipBoardContent()), createStandByOfferContent(input.getTipBoardContent()), createNextShowOfferContent(input.getTipBoardContent()), createVirtualQueueOfferContent(input.getTipBoardContent()), createEaOfferContent(input.getTipBoardContent()), createFlexOfferContent(input.getTipBoardContent()), createMobileOrderOfferContent(input.getTipBoardContent()), createWalkUpOfferContent(input.getTipBoardContent()), createDineReservationOfferContent(input.getTipBoardContent()), mapClosedExperiences(input.getTipBoardContent()), mapEntitlements(input.getTipBoardContent()), companion8.toAccessibilityText(input.getTipBoardContent().getMoreExperiencesSection(), input.getTipBoardContent().getMoreExperiencesSectionAccessibility()), companion8.toAccessibilityText(input.getTipBoardContent().getUnavailableExperiencesSection(), input.getTipBoardContent().getUnavailableExperiencesSectionAccessibility()), companion8.toAccessibilityText(input.getTipBoardContent().getNoExperiencesAvailableAtLocation(), input.getTipBoardContent().getNoExperiencesAvailableAtLocationAccessibility()), companion8.toAccessibilityText(input.getTipBoardContent().getLegalDisclaimer(), input.getTipBoardContent().getLegalDisclaimerAccessibility()), createLoadingErrorContent(input.getTipBoardContent()), createBackToTopCtaContent(input.getTipBoardContent()), companion8.toAccessibilityText(input.getTipBoardContent().getChangeLocationModalTitle(), input.getTipBoardContent().getChangeLocationModalTitleAccessibility()), MapsKt.emptyMap(), orionBannerContent3, orionBannerContent4, orionBannerContent5, orionBannerContent6, orionBannerContent, map8, false, false, false, MapsKt.emptyMap(), tipBoardHalfStackContent, tipBoardBannerV2Content, createLightningLaneToggleContent(input.getTipBoardContent()), tipBoardBundleBannerContent, null, false, linkedHashMap, companion8.toAccessibilityText(input.getTipBoardContent().getScreenTitle(), input.getTipBoardContent().getScreenTitleAccessibility()));
    }
}
