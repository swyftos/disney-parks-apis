package com.disney.wdpro.ma.orion.ui.experiences.di.mapper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLaneBundleDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkEligibilityGuest;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PurchasedBundleBannerData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JP\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000fH\u0086B¢\u0006\u0002\u0010\u0016J \u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0002\u0010\u001fJ<\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u000f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010\f\u001a\u00020\rH\u0002J$\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPurchasedBundleDomainMapper;", "", "assetHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;", "mapJamModifiableGuestModelMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMJamModifiableGuestModelMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMJamModifiableGuestModelMapper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "bundleBannerDisplay", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "parks", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "planData", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;", "currentParkName", "", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Ljava/util/List;Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestInformationV2", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;", "eligibleGuestId", "getPurchasedBundles", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay;", "getGuestAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", MooPath.PATH_GUEST, "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRedemptionInfoList", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleDisplay;", "redemptionInfo", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay;", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBundleStackDisplayData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PurchasedBundleBannerData;", "bundleStackDisplayState", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "getExternalBenefitList", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainExternalBenefits;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPAMPurchasedBundleDomainMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPAMPurchasedBundleDomainMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPurchasedBundleDomainMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1563#2:187\n1634#2,2:188\n1563#2:190\n1634#2,2:191\n1563#2:193\n1634#2,3:194\n1636#2:197\n1636#2:198\n1563#2:199\n1634#2,2:200\n1563#2:202\n1634#2,3:203\n1636#2:206\n1563#2:207\n1634#2,2:208\n1563#2:210\n1634#2,3:211\n1563#2:214\n1634#2,3:215\n1636#2:218\n1374#2:220\n1460#2,5:221\n1374#2:226\n1460#2,5:227\n1761#2,3:232\n1#3:219\n*S KotlinDebug\n*F\n+ 1 MAPAMPurchasedBundleDomainMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPurchasedBundleDomainMapper\n*L\n50#1:187\n50#1:188,2\n54#1:190\n54#1:191,2\n59#1:193\n59#1:194,3\n54#1:197\n50#1:198\n85#1:199\n85#1:200,2\n86#1:202\n86#1:203,3\n85#1:206\n122#1:207\n122#1:208,2\n125#1:210\n125#1:211,3\n132#1:214\n132#1:215,3\n122#1:218\n174#1:220\n174#1:221,5\n175#1:226\n175#1:227,5\n176#1:232,3\n*E\n"})
public final class MAPAMPurchasedBundleDomainMapper {
    public static final int $stable = 8;

    @NotNull
    private OrionDefaultImageAssetHelper assetHelper;

    @NotNull
    private final MAPAMJamModifiableGuestModelMapper mapJamModifiableGuestModelMapper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionParkEligibilityGuest.TicketType.values().length];
            try {
                iArr[OrionParkEligibilityGuest.TicketType.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionParkEligibilityGuest.TicketType.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionParkEligibilityGuest.TicketType.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrionParkEligibilityGuest.TicketType.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPurchasedBundleDomainMapper$getRedemptionInfoList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPurchasedBundleDomainMapper", f = "MAPAMPurchasedBundleDomainMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {126}, m = "getRedemptionInfoList", n = {"redemptionInfo", "parks", "screenContent", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "lightningLaneBundleDisplay", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", MooPath.PATH_GUEST, "$i$f$map", "$i$f$mapTo", "$i$a$-map-MAPAMPurchasedBundleDomainMapper$getRedemptionInfoList$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-MAPAMPurchasedBundleDomainMapper$getRedemptionInfoList$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "L$10", "L$11", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MAPAMPurchasedBundleDomainMapper.this.getRedemptionInfoList(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPurchasedBundleDomainMapper$invoke$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPurchasedBundleDomainMapper", f = "MAPAMPurchasedBundleDomainMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {44, 60}, m = "invoke", n = {"bundleBannerDisplay", "screenContent", "parks", "planData", "currentParkName", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "lightningLaneBundleDisplay", "$i$a$-let-MAPAMPurchasedBundleDomainMapper$invoke$2", "bundleBannerDisplay", "screenContent", "parks", "planData", "currentParkName", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "lightningLaneBundleDisplay", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "domainOrder", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "guestId", "$i$a$-let-MAPAMPurchasedBundleDomainMapper$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-MAPAMPurchasedBundleDomainMapper$invoke$2$1", "$i$f$map", "$i$f$mapTo", "$i$a$-map-MAPAMPurchasedBundleDomainMapper$invoke$2$1$1", "$i$f$map", "$i$f$mapTo", "$i$a$-map-MAPAMPurchasedBundleDomainMapper$invoke$2$1$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$9", "L$10", "L$11", "L$13", "L$14", "L$16", "L$19", "L$20", "L$22", "L$23", "L$28", "L$29", "L$30", "L$32", "L$33", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8", "I$9"}, v = 1)
    static final class C00901 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$22;
        Object L$23;
        Object L$24;
        Object L$25;
        Object L$26;
        Object L$27;
        Object L$28;
        Object L$29;
        Object L$3;
        Object L$30;
        Object L$31;
        Object L$32;
        Object L$33;
        Object L$34;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00901(Continuation<? super C00901> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MAPAMPurchasedBundleDomainMapper.this.invoke(null, null, null, null, null, null, this);
        }
    }

    @Inject
    public MAPAMPurchasedBundleDomainMapper(@NotNull OrionDefaultImageAssetHelper orionDefaultImageAssetHelper, @NotNull MAPAMJamModifiableGuestModelMapper mAPAMJamModifiableGuestModelMapper) {
        Intrinsics.checkNotNullParameter(orionDefaultImageAssetHelper, "assetHelper");
        Intrinsics.checkNotNullParameter(mAPAMJamModifiableGuestModelMapper, "mapJamModifiableGuestModelMapper");
        this.assetHelper = orionDefaultImageAssetHelper;
        this.mapJamModifiableGuestModelMapper = mAPAMJamModifiableGuestModelMapper;
    }

    private final PurchasedBundleBannerData getBundleStackDisplayData(DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState bundleStackDisplayState, OrionTipBoardScreenContent screenContent) {
        String text;
        TextWithAccessibility title;
        String accessibilityText;
        TextWithAccessibility title2;
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerData = (OrionTipBoardScreenContent.TipBoardBundleBannerData) screenContent.getTipBoardBundleBannerContent().getMultiPass().getHalfStack().getTipBoardPurchasedBundleBannerStates().get(String.valueOf(bundleStackDisplayState));
        String str = "";
        if (tipBoardBundleBannerData == null || (title2 = tipBoardBundleBannerData.getTitle()) == null || (text = title2.getText()) == null) {
            text = "";
        }
        if (tipBoardBundleBannerData != null && (title = tipBoardBundleBannerData.getTitle()) != null && (accessibilityText = title.getAccessibilityText()) != null) {
            str = accessibilityText;
        }
        return new PurchasedBundleBannerData(text, str, null);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    private final List<LightningLanePurchasedBannerDisplay.DomainExternalBenefits> getExternalBenefitList(LightningLanePurchasedBannerDisplay bundleBannerDisplay, MAPlanDataContent planData) {
        ArrayList arrayList;
        List listEmptyList;
        List entitlements;
        List externalBenefitList;
        List modifiableProducts;
        ArrayList arrayList2 = new ArrayList();
        if (bundleBannerDisplay != null && (modifiableProducts = bundleBannerDisplay.getModifiableProducts()) != null) {
            if (modifiableProducts.isEmpty()) {
                modifiableProducts = null;
            }
            if (modifiableProducts != null) {
                arrayList2.add(LightningLanePurchasedBannerDisplay.DomainExternalBenefits.MODIFY);
            }
        }
        if (bundleBannerDisplay != null && (externalBenefitList = bundleBannerDisplay.getExternalBenefitList()) != null) {
            if (externalBenefitList.isEmpty()) {
                externalBenefitList = null;
            }
            if (externalBenefitList != null) {
                arrayList2.addAll(externalBenefitList);
            }
        }
        if (planData == null || (entitlements = planData.getEntitlements()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator it = entitlements.iterator();
            while (it.hasNext()) {
                List levelNProducts = ((MAPlanDataContent.MAEntitlementsData) it.next()).getLevelNProducts();
                if (levelNProducts == null) {
                    levelNProducts = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList, levelNProducts);
            }
        }
        if (arrayList != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List features = ((MAPlanDataContent.MAEntitlementsData.MAEntitlementsProduct) it2.next()).getFeatures();
                if (features == null) {
                    features = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList3, features);
            }
            listEmptyList = CollectionsKt.distinct(arrayList3);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                if (Intrinsics.areEqual(((MAPlanDataContent.MAEntitlementsData.MAEntitlementsProduct.Feature) it3.next()).getType(), "AUGMENTED_REALITY")) {
                    arrayList2.add(LightningLanePurchasedBannerDisplay.DomainExternalBenefits.PHOTO_PASS_LENSES);
                    break;
                }
            }
        }
        arrayList2.add(LightningLanePurchasedBannerDisplay.DomainExternalBenefits.PURCHASE_ANOTHER);
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object getGuestAsset(OrionParkEligibilityGuest orionParkEligibilityGuest, Continuation<? super MAAssetType> continuation) throws NoWhenBranchMatchedException {
        OrionGuestModel.AdmissionType admissionType;
        OrionParkEligibilityGuest.TicketType ticketType = orionParkEligibilityGuest != null ? orionParkEligibilityGuest.getTicketType() : null;
        int i = ticketType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ticketType.ordinal()];
        if (i == -1) {
            admissionType = null;
        } else if (i == 1) {
            admissionType = OrionGuestModel.AdmissionType.TICKET;
        } else if (i == 2) {
            admissionType = OrionGuestModel.AdmissionType.PASS;
        } else if (i == 3) {
            admissionType = OrionGuestModel.AdmissionType.SPECIAL_EVENT;
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            admissionType = OrionGuestModel.AdmissionType.TICKET;
        }
        return this.assetHelper.getGuestAssetType(admissionType, orionParkEligibilityGuest != null ? orionParkEligibilityGuest.getCharacterId() : null, (orionParkEligibilityGuest != null ? orionParkEligibilityGuest.getPassNumber() : null) != null, continuation);
    }

    private final OrionParkEligibilityGuest getGuestInformationV2(String eligibleGuestId, List<OrionParkUiModel> parks) {
        ArrayList arrayList;
        if (!parks.isEmpty()) {
            List<OrionParkUiModel> list = parks;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List eligibilityGuests = ((OrionParkUiModel) it.next()).getEligibilityGuests();
                if (eligibilityGuests != null) {
                    List<OrionParkEligibilityGuest> list2 = eligibilityGuests;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (OrionParkEligibilityGuest orionParkEligibilityGuest : list2) {
                        if (Intrinsics.areEqual(orionParkEligibilityGuest.getId(), eligibleGuestId)) {
                            return orionParkEligibilityGuest;
                        }
                        arrayList.add(Unit.INSTANCE);
                    }
                } else {
                    arrayList = null;
                }
                arrayList2.add(arrayList);
            }
        }
        return null;
    }

    private final LightningLanePurchasedBannerDisplay getPurchasedBundles(LightningLaneBundleBannerDisplay bundleBannerDisplay) {
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState bannerDisplayState = bundleBannerDisplay != null ? bundleBannerDisplay.getBannerDisplayState() : null;
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay purchasedBundleBannerDisplay = bannerDisplayState instanceof LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay ? (LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay) bannerDisplayState : null;
        if (purchasedBundleBannerDisplay != null) {
            return purchasedBundleBannerDisplay.getBannerPurchasedDisplayState();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:21:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:34:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0213 A[LOOP:0: B:39:0x020d->B:41:0x0213, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x022b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00e5 -> B:22:0x010d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0184 -> B:28:0x019d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x01dc -> B:35:0x01e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getRedemptionInfoList(java.util.List<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLaneBundleDisplay> r26, java.util.List<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel> r27, com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent r28, kotlin.coroutines.Continuation<? super java.util.List<com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleDisplay>> r29) {
        /*
            Method dump skipped, instruction units count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPurchasedBundleDomainMapper.getRedemptionInfoList(java.util.List, java.util.List, com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x02df  */
    /* JADX WARN: Code duplicated, block: B:43:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x020f -> B:35:0x0258). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x025e -> B:38:0x02d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x03c0 -> B:13:0x014b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x049b -> B:48:0x04ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invoke(@org.jetbrains.annotations.Nullable com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay r51, @org.jetbrains.annotations.NotNull com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent r52, @org.jetbrains.annotations.NotNull java.util.List<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel> r53, @org.jetbrains.annotations.Nullable com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent r54, @org.jetbrains.annotations.NotNull java.lang.String r55, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r56, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleData> r57) {
        /*
            Method dump skipped, instruction units count: 1298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPurchasedBundleDomainMapper.invoke(com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay, com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent, java.util.List, com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
