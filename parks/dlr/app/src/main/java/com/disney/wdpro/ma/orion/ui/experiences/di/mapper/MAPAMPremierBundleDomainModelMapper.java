package com.disney.wdpro.ma.orion.ui.experiences.di.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLanePurchasedBannerModifiableProduct;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkEligibilityGuest;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionPremier;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.PremierPassBanner;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.support.assets.MAAssetType;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJP\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0086B¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0018\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0002\u0010 J<\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPremierBundleDomainModelMapper;", "", "assetHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;", "mapJamModifiableGuestModelMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMJamModifiableGuestModelMapper;", "mapShowPartyGuestModelMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMShowPartyGuestModelMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMJamModifiableGuestModelMapper;Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMShowPartyGuestModelMapper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "purchasedBanner", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;", "parks", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "isDLR", "", OrionDeepLinkConstants.PAM_EXPERIENCES, "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "planData", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;", "currentParkName", "", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;Ljava/util/List;ZLjava/util/List;Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestInformationV2", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;", "eligibleGuestId", "getGuestAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", MooPath.PATH_GUEST, "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExternalBenefitList", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainExternalBenefits;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPAMPremierBundleDomainModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPAMPremierBundleDomainModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPremierBundleDomainModelMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1563#2:152\n1634#2,2:153\n1563#2:155\n1634#2,3:156\n1636#2:159\n1563#2:160\n1634#2,3:161\n774#2:164\n865#2,2:165\n1563#2:168\n1634#2,2:169\n1563#2:171\n1634#2,3:172\n1636#2:175\n774#2:176\n865#2,2:177\n1374#2:179\n1460#2,5:180\n1374#2:185\n1460#2,5:186\n1761#2,3:191\n1#3:167\n*S KotlinDebug\n*F\n+ 1 MAPAMPremierBundleDomainModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMPremierBundleDomainModelMapper\n*L\n47#1:152\n47#1:153,2\n52#1:155\n52#1:156,3\n47#1:159\n65#1:160\n65#1:161,3\n72#1:164\n72#1:165,2\n82#1:168\n82#1:169,2\n83#1:171\n83#1:172,3\n82#1:175\n118#1:176\n118#1:177,2\n136#1:179\n136#1:180,5\n137#1:185\n137#1:186,5\n138#1:191,3\n*E\n"})
public final class MAPAMPremierBundleDomainModelMapper {
    public static final int $stable = 8;

    @NotNull
    private OrionDefaultImageAssetHelper assetHelper;

    @NotNull
    private final MAPAMJamModifiableGuestModelMapper mapJamModifiableGuestModelMapper;

    @NotNull
    private final MAPAMShowPartyGuestModelMapper mapShowPartyGuestModelMapper;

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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPremierBundleDomainModelMapper$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPremierBundleDomainModelMapper", f = "MAPAMPremierBundleDomainModelMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {53, 66}, m = "invoke", n = {"purchasedBanner", "parks", OrionDeepLinkConstants.PAM_EXPERIENCES, "planData", "currentParkName", "it", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "domainOrder", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "guestId", "isDLR", "$i$a$-let-MAPAMPremierBundleDomainModelMapper$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-MAPAMPremierBundleDomainModelMapper$invoke$2$1", "$i$f$map", "$i$f$mapTo", "$i$a$-map-MAPAMPremierBundleDomainModelMapper$invoke$2$1$1", "purchasedBanner", "parks", OrionDeepLinkConstants.PAM_EXPERIENCES, "planData", "currentParkName", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", MooPath.PATH_GUEST, "isDLR", "$i$f$map", "$i$f$mapTo", "$i$a$-map-MAPAMPremierBundleDomainModelMapper$invoke$3"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$9", "L$10", "L$12", "L$13", "L$18", "L$19", "L$20", "L$22", "L$23", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "Z$0", "I$0", "I$1", "I$2"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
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
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MAPAMPremierBundleDomainModelMapper.this.invoke(null, null, false, null, null, null, this);
        }
    }

    @Inject
    public MAPAMPremierBundleDomainModelMapper(@NotNull OrionDefaultImageAssetHelper orionDefaultImageAssetHelper, @NotNull MAPAMJamModifiableGuestModelMapper mAPAMJamModifiableGuestModelMapper, @NotNull MAPAMShowPartyGuestModelMapper mAPAMShowPartyGuestModelMapper) {
        Intrinsics.checkNotNullParameter(orionDefaultImageAssetHelper, "assetHelper");
        Intrinsics.checkNotNullParameter(mAPAMJamModifiableGuestModelMapper, "mapJamModifiableGuestModelMapper");
        Intrinsics.checkNotNullParameter(mAPAMShowPartyGuestModelMapper, "mapShowPartyGuestModelMapper");
        this.assetHelper = orionDefaultImageAssetHelper;
        this.mapJamModifiableGuestModelMapper = mAPAMJamModifiableGuestModelMapper;
        this.mapShowPartyGuestModelMapper = mAPAMShowPartyGuestModelMapper;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d8  */
    private final List<LightningLanePurchasedBannerDisplay.DomainExternalBenefits> getExternalBenefitList(PremierPassBanner purchasedBanner, boolean isDLR, List<OrionExperience> experiences, MAPlanDataContent planData) {
        ArrayList arrayList;
        List listEmptyList;
        List domainFeatures;
        List entitlements;
        DomainLightningLanePurchasedBannerModifiableProduct modifiableProducts;
        List orders;
        ArrayList arrayList2 = new ArrayList();
        if (isDLR && experiences != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : experiences) {
                OrionPremier premierProduct = ((OrionExperience) obj).getPremierProduct();
                if (premierProduct != null && premierProduct.getCanRedeem()) {
                    arrayList3.add(obj);
                }
            }
            if (arrayList3.isEmpty()) {
                arrayList3 = null;
            }
            if (arrayList3 != null) {
                arrayList2.add(LightningLanePurchasedBannerDisplay.DomainExternalBenefits.REDEEM);
            }
        }
        if (purchasedBanner != null && (modifiableProducts = purchasedBanner.getModifiableProducts()) != null && (orders = modifiableProducts.getOrders()) != null && (!orders.isEmpty())) {
            arrayList2.add(LightningLanePurchasedBannerDisplay.DomainExternalBenefits.MODIFY_CHANGE_DATE);
        }
        arrayList2.add(LightningLanePurchasedBannerDisplay.DomainExternalBenefits.SHOW_EXPERIENCE);
        List guestIds = purchasedBanner != null ? purchasedBanner.getGuestIds() : null;
        if (guestIds != null && !guestIds.isEmpty()) {
            arrayList2.add(LightningLanePurchasedBannerDisplay.DomainExternalBenefits.SHOW_PARTY);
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
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List features = ((MAPlanDataContent.MAEntitlementsData.MAEntitlementsProduct) it2.next()).getFeatures();
                if (features == null) {
                    features = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList4, features);
            }
            listEmptyList = CollectionsKt.distinct(arrayList4);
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
        if (isDLR && purchasedBanner != null && (domainFeatures = purchasedBanner.getDomainFeatures()) != null) {
            if (domainFeatures.isEmpty()) {
                domainFeatures = null;
            }
            if (domainFeatures != null) {
                arrayList2.add(LightningLanePurchasedBannerDisplay.DomainExternalBenefits.PHOTO_PASS_PHOTOS);
            }
        }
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

    /* JADX WARN: Code duplicated, block: B:36:0x023f  */
    /* JADX WARN: Code duplicated, block: B:38:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:39:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x01cf -> B:34:0x0239). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x02f0 -> B:16:0x016d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0481 -> B:61:0x0499). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invoke(@org.jetbrains.annotations.Nullable com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.PremierPassBanner r41, @org.jetbrains.annotations.NotNull java.util.List<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel> r42, boolean r43, @org.jetbrains.annotations.Nullable java.util.List<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience> r44, @org.jetbrains.annotations.Nullable com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent r45, @org.jetbrains.annotations.NotNull java.lang.String r46, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleData> r47) {
        /*
            Method dump skipped, instruction units count: 1374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPremierBundleDomainModelMapper.invoke(com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.PremierPassBanner, java.util.List, boolean, java.util.List, com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
