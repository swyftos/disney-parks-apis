package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.pam.MAFlutterActivityIntentFactory;
import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperienceTrackerActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperiencesSelectionActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamHubActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleExperienceActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleProductActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifySinglePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchaseAllActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchasePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchasePricingActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierModifyActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierPassPurchaseActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierRedeemActivity;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00152\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR(\u0010#\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030!\u0012\u0004\u0012\u00020\"0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "orionInternalDeepLinks", "", "parkScheme", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepository", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;)V", "key", "resolveKeyString", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "config", "uri", "Lcom/disney/wdpro/aligator/NavigationEntry;", "createNavigationEntry", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;Ljava/lang/String;)Lcom/disney/wdpro/aligator/NavigationEntry;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "getOrionInternalDeepLinks", "()Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "", "Lkotlin/reflect/KClass;", "Lcom/disney/wdpro/ma/orion/ui/pam/MAFlutterActivityIntentFactory;", "activityMapping", "Ljava/util/Map;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamDeepLinkFactory extends MAExternalDeepLinkFactory<OrionPamDeepLinkKey, OrionInternalDeepLinks.Links.Pam> {
    public static final int $stable = 8;

    @NotNull
    private final Map<KClass<? extends OrionInternalDeepLinks.Links.Pam>, MAFlutterActivityIntentFactory> activityMapping;

    @NotNull
    private final Context context;

    @NotNull
    private final OrionInternalDeepLinks orionInternalDeepLinks;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepository;

    @NotNull
    private final String parkScheme;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionPamDeepLinkFactory(@NotNull Context context, @NotNull o oVar, @NotNull OrionInternalDeepLinks orionInternalDeepLinks, @NotNull String str, @NotNull PamFlowTypeRepository pamFlowTypeRepository) {
        super(oVar, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "orionInternalDeepLinks");
        Intrinsics.checkNotNullParameter(str, "parkScheme");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        this.context = context;
        this.orionInternalDeepLinks = orionInternalDeepLinks;
        this.parkScheme = str;
        this.pamFlowTypeRepository = pamFlowTypeRepository;
        this.activityMapping = MapsKt.mapOf(new Pair[]{TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.PurchaseAll.class), OrionFlutterPamPurchaseAllActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.PurchasePass.class), OrionFlutterPamPurchasePassActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.PurchasePricing.class), OrionFlutterPamPurchasePricingActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection.class), OrionFlutterPamExperiencesSelectionActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.ModifyBundleProduct.class), OrionFlutterPamModifyBundleProductActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience.class), OrionFlutterPamModifyBundleExperienceActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.ModifySinglePass.class), OrionFlutterPamModifySinglePassActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.Hub.class), OrionFlutterPamHubActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.PremierPurchase.class), OrionFlutterPremierPassPurchaseActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.ModifyPremier.class), OrionFlutterPremierModifyActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.PremierTracker.class), OrionFlutterPamExperienceTrackerActivity.INSTANCE), TuplesKt.to(Reflection.getOrCreateKotlinClass(OrionInternalDeepLinks.Links.Pam.PremierRedeem.class), OrionFlutterPremierRedeemActivity.INSTANCE)});
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final OrionInternalDeepLinks getOrionInternalDeepLinks() {
        return this.orionInternalDeepLinks;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory
    @Nullable
    public NavigationEntry<?> createNavigationEntry(@NotNull OrionInternalDeepLinks.Links.Pam config, @NotNull String uri) throws NoWhenBranchMatchedException {
        Intent intentNewIntent;
        String strReplace = uri;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(strReplace, "uri");
        if (config instanceof OrionInternalDeepLinks.Links.Pam.PurchaseAll) {
            OrionInternalDeepLinks.Links.Pam.PurchaseAll purchaseAll = (OrionInternalDeepLinks.Links.Pam.PurchaseAll) config;
            Pair pair = TuplesKt.to("{onboardedGuestIds}", ListExtensionsKt.joinWithCommas(purchaseAll.getOnboardedGuestIds()));
            String dateToSelect = purchaseAll.getDateToSelect();
            if (dateToSelect == null) {
                dateToSelect = "";
            }
            Pair pair2 = TuplesKt.to("{dateToSelect}", dateToSelect);
            String parkId = purchaseAll.getParkId();
            if (parkId == null) {
                parkId = "";
            }
            Pair pair3 = TuplesKt.to("{parkId}", parkId);
            String experienceId = purchaseAll.getExperienceId();
            strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, pair, pair2, pair3, TuplesKt.to("{experienceId}", experienceId != null ? experienceId : ""));
        } else if (!Intrinsics.areEqual(config, OrionInternalDeepLinks.Links.Pam.Hub.INSTANCE)) {
            if (config instanceof OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience) {
                strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, TuplesKt.to("{planId}", ((OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience) config).getPlanId()));
            } else if (config instanceof OrionInternalDeepLinks.Links.Pam.ModifyBundleProduct) {
                OrionInternalDeepLinks.Links.Pam.ModifyBundleProduct modifyBundleProduct = (OrionInternalDeepLinks.Links.Pam.ModifyBundleProduct) config;
                strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, TuplesKt.to("{onboardedGuestIds}", ListExtensionsKt.joinWithCommas(modifyBundleProduct.getOnboardedGuestIds())), TuplesKt.to("{orderId}", modifyBundleProduct.getOrderId()), TuplesKt.to("{orderItemId}", modifyBundleProduct.getOrderItemId()));
            } else if (config instanceof OrionInternalDeepLinks.Links.Pam.ModifyFacilityExperience) {
                OrionInternalDeepLinks.Links.Pam.ModifyFacilityExperience modifyFacilityExperience = (OrionInternalDeepLinks.Links.Pam.ModifyFacilityExperience) config;
                strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, TuplesKt.to("{planId}", modifyFacilityExperience.getPlanId()), TuplesKt.to("{orderId}", modifyFacilityExperience.getOrderId()), TuplesKt.to("{orderItemId}", modifyFacilityExperience.getOrderItemId()), TuplesKt.to("{facilityId}", modifyFacilityExperience.getFacilityId()), TuplesKt.to("{selectedDate}", modifyFacilityExperience.getSelectedDate()), TuplesKt.to("{modifyType}", modifyFacilityExperience.getModifyType().name()));
            } else if (config instanceof OrionInternalDeepLinks.Links.Pam.ModifySinglePass) {
                OrionInternalDeepLinks.Links.Pam.ModifySinglePass modifySinglePass = (OrionInternalDeepLinks.Links.Pam.ModifySinglePass) config;
                strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, TuplesKt.to("{onboardedGuestIds}", ListExtensionsKt.joinWithCommas(modifySinglePass.getOnboardedGuestIds())), TuplesKt.to("{orderId}", modifySinglePass.getOrderId()), TuplesKt.to("{orderItemId}", modifySinglePass.getOrderItemId()), TuplesKt.to("{facilityId}", modifySinglePass.getFacilityId()), TuplesKt.to("{selectedDate}", modifySinglePass.getSelectedDate()));
            } else if (config instanceof OrionInternalDeepLinks.Links.Pam.ModifyPremier) {
                OrionInternalDeepLinks.Links.Pam.ModifyPremier modifyPremier = (OrionInternalDeepLinks.Links.Pam.ModifyPremier) config;
                strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, TuplesKt.to("{orderId}", modifyPremier.getOrderId()), TuplesKt.to("{orderItemId}", modifyPremier.getOrderItemId()));
            } else if (config instanceof OrionInternalDeepLinks.Links.Pam.PremierPurchase) {
                OrionInternalDeepLinks.Links.Pam.PremierPurchase premierPurchase = (OrionInternalDeepLinks.Links.Pam.PremierPurchase) config;
                Pair pair4 = TuplesKt.to("{onboardedGuestIds}", ListExtensionsKt.joinWithCommas(premierPurchase.getOnboardedGuestIds()));
                String dateToSelect2 = premierPurchase.getDateToSelect();
                strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, pair4, TuplesKt.to("{dateToSelect}", dateToSelect2 != null ? dateToSelect2 : ""));
            } else if (config instanceof OrionInternalDeepLinks.Links.Pam.PremierTracker) {
                OrionInternalDeepLinks.Links.Pam.PremierTracker premierTracker = (OrionInternalDeepLinks.Links.Pam.PremierTracker) config;
                strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, TuplesKt.to("{selectedDate}", premierTracker.getSelectedDate()), TuplesKt.to("{productId}", premierTracker.getProductId()));
            } else if (config instanceof OrionInternalDeepLinks.Links.Pam.PurchasePass) {
                OrionInternalDeepLinks.Links.Pam.PurchasePass purchasePass = (OrionInternalDeepLinks.Links.Pam.PurchasePass) config;
                strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, TuplesKt.to("{facilityId}", purchasePass.getFacilityId()), TuplesKt.to("{dateToSelect}", purchasePass.getDateToSelect()), TuplesKt.to("{productId}", purchasePass.getProductId()), TuplesKt.to("{onboardedGuestIds}", ListExtensionsKt.joinWithCommas(purchasePass.getOnboardedGuestIds())));
            } else if (!Intrinsics.areEqual(config, OrionInternalDeepLinks.Links.Pam.PurchasePricing.INSTANCE)) {
                if (config instanceof OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection) {
                    OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection rollingExperienceSelection = (OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection) config;
                    String parkId2 = rollingExperienceSelection.getParkId();
                    if (parkId2 == null) {
                        parkId2 = "";
                    }
                    Pair pair5 = TuplesKt.to("{parkId}", parkId2);
                    String facilityId = rollingExperienceSelection.getFacilityId();
                    strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, pair5, TuplesKt.to("{facilityId}", facilityId != null ? facilityId : ""), TuplesKt.to("{selectedDate}", rollingExperienceSelection.getSelectedDate()), TuplesKt.to("{onboardedGuestIds}", ListExtensionsKt.joinWithCommas(rollingExperienceSelection.getOnboardedGuestIds())));
                } else {
                    if (!(config instanceof OrionInternalDeepLinks.Links.Pam.PremierRedeem)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strReplace = OrionDeepLinkCommonUtilsKt.replace(strReplace, TuplesKt.to("{id}", ((OrionInternalDeepLinks.Links.Pam.PremierRedeem) config).getEntitlementId()));
                }
            }
        }
        String strReplace$default = StringsKt.replace$default(strReplace, "{scheme}", this.parkScheme, false, 4, (Object) null);
        this.pamFlowTypeRepository.setInitialRoute(strReplace$default);
        MAFlutterActivityIntentFactory mAFlutterActivityIntentFactory = this.activityMapping.get(Reflection.getOrCreateKotlinClass(config.getClass()));
        if (mAFlutterActivityIntentFactory != null && (intentNewIntent = mAFlutterActivityIntentFactory.newIntent(this.context, new OrionFlutterActivityConfig(strReplace$default, null, null, 6, null))) != null) {
            return new IntentNavigationEntry.b(intentNewIntent).w(config instanceof OrionInternalDeepLinks.Links.Pam.Hub ? d.FOUNDATION : d.STACK).o().l(268435456).m();
        }
        throw new IllegalArgumentException("MAFlutter: DL: Unable to create intent for " + strReplace$default + " with config " + config + ".");
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory
    @Nullable
    public OrionPamDeepLinkKey resolveKeyString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return OrionPamDeepLinkKey.INSTANCE.fromKey(key);
    }
}
