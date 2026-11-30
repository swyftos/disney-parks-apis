package com.disney.commerce.hkdlcommercelib.di.manager;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase;
import com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ConfigChangeUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ConfigProductListUseCase;
import com.disney.commerce.hkdlcommercelib.domain.NavigationUseCase;
import com.disney.commerce.hkdlcommercelib.domain.OnePlatformProductListUseCase;
import com.disney.commerce.hkdlcommercelib.domain.PoiInformationUseCase;
import com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductBasketUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductListUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProfileRoleBenefitsUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProfileSessionUseCase;
import com.disney.commerce.hkdlcommercelib.domain.RecommendedListUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ResourceStateUseCase;
import com.disney.commerce.hkdlcommercelib.domain.TranslationUseCase;
import com.disney.commerce.hkdlcommercelib.domain.VoucherUseCase;
import com.disney.commerce.hkdlcommercelib.domain.WebCoordinatorUseCase;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferUseCase;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentProfileUseCase;
import com.disney.commerce.hkdlcommercelib.features.membership.domain.DiscountUseCase;
import com.disney.commerce.hkdlcommercelib.features.membership.domain.MembershipUseCase;
import com.disney.hkdlcore.domain.DataResourceUseCase;
import com.disney.hkdlcore.domain.StandardRemoteAssetsUseCase;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCommerceResourceManager_Factory implements e<HKDLCommerceResourceManager> {
    private final j<ApplyOfferUseCase> applyOfferUseCaseProvider;
    private final j<CheckOutUseCase> checkOutUseCaseProvider;
    private final j<CollectableUseCase> collectableUseCaseProvider;
    private final j<ConfigChangeUseCase> configChangeUseCaseProvider;
    private final j<ConfigProductListUseCase> configProductListUseCaseProvider;
    private final j<Context> contextProvider;
    private final j<DataResourceUseCase> dataResourceUseCaseProvider;
    private final j<DiscountUseCase> discountUseCaseProvider;
    private final j<MembershipUseCase> membershipUseCaseProvider;
    private final j<NavigationUseCase> navigationUseCaseProvider;
    private final j<OnePlatformProductListUseCase> onePlatformProductListUseCaseProvider;
    private final j<PaymentProfileUseCase> paymentProfileUseCaseProvider;
    private final j<PoiInformationUseCase> poiInformationUseCaseProvider;
    private final j<PoiLocationConfigUseCase> poiLocationConfigUseCaseProvider;
    private final j<ProductBasketUseCase> productBasketUseCaseProvider;
    private final j<ProductDetailUseCase> productDetailUseCaseProvider;
    private final j<ProductListUseCase> productListUseCaseProvider;
    private final j<ProfileRoleBenefitsUseCase> profileRoleBenefitsUseCaseProvider;
    private final j<ProfileSessionUseCase> profileSessionUseCaseProvider;
    private final j<RecommendedListUseCase> recommendedListUseCaseProvider;
    private final j<ResourceStateUseCase> resourceStateUseCaseProvider;
    private final j<StandardRemoteAssetsUseCase> standardRemoteAssetsUseCaseProvider;
    private final j<TranslationUseCase> translationUseCaseProvider;
    private final j<UiConfigUseCase> uiConfigUseCaseProvider;
    private final j<VoucherUseCase> voucherUseCaseProvider;
    private final j<WebCoordinatorUseCase> webCoordinatorUseCaseProvider;

    private HKDLCommerceResourceManager_Factory(j<Context> jVar, j<ProductListUseCase> jVar2, j<UiConfigUseCase> jVar3, j<ConfigProductListUseCase> jVar4, j<ConfigChangeUseCase> jVar5, j<NavigationUseCase> jVar6, j<OnePlatformProductListUseCase> jVar7, j<ProfileSessionUseCase> jVar8, j<ProductBasketUseCase> jVar9, j<ProductDetailUseCase> jVar10, j<CheckOutUseCase> jVar11, j<VoucherUseCase> jVar12, j<ApplyOfferUseCase> jVar13, j<WebCoordinatorUseCase> jVar14, j<PoiInformationUseCase> jVar15, j<ResourceStateUseCase> jVar16, j<TranslationUseCase> jVar17, j<CollectableUseCase> jVar18, j<StandardRemoteAssetsUseCase> jVar19, j<PoiLocationConfigUseCase> jVar20, j<DataResourceUseCase> jVar21, j<RecommendedListUseCase> jVar22, j<MembershipUseCase> jVar23, j<DiscountUseCase> jVar24, j<ProfileRoleBenefitsUseCase> jVar25, j<PaymentProfileUseCase> jVar26) {
        this.contextProvider = jVar;
        this.productListUseCaseProvider = jVar2;
        this.uiConfigUseCaseProvider = jVar3;
        this.configProductListUseCaseProvider = jVar4;
        this.configChangeUseCaseProvider = jVar5;
        this.navigationUseCaseProvider = jVar6;
        this.onePlatformProductListUseCaseProvider = jVar7;
        this.profileSessionUseCaseProvider = jVar8;
        this.productBasketUseCaseProvider = jVar9;
        this.productDetailUseCaseProvider = jVar10;
        this.checkOutUseCaseProvider = jVar11;
        this.voucherUseCaseProvider = jVar12;
        this.applyOfferUseCaseProvider = jVar13;
        this.webCoordinatorUseCaseProvider = jVar14;
        this.poiInformationUseCaseProvider = jVar15;
        this.resourceStateUseCaseProvider = jVar16;
        this.translationUseCaseProvider = jVar17;
        this.collectableUseCaseProvider = jVar18;
        this.standardRemoteAssetsUseCaseProvider = jVar19;
        this.poiLocationConfigUseCaseProvider = jVar20;
        this.dataResourceUseCaseProvider = jVar21;
        this.recommendedListUseCaseProvider = jVar22;
        this.membershipUseCaseProvider = jVar23;
        this.discountUseCaseProvider = jVar24;
        this.profileRoleBenefitsUseCaseProvider = jVar25;
        this.paymentProfileUseCaseProvider = jVar26;
    }

    public static HKDLCommerceResourceManager_Factory create(j<Context> jVar, j<ProductListUseCase> jVar2, j<UiConfigUseCase> jVar3, j<ConfigProductListUseCase> jVar4, j<ConfigChangeUseCase> jVar5, j<NavigationUseCase> jVar6, j<OnePlatformProductListUseCase> jVar7, j<ProfileSessionUseCase> jVar8, j<ProductBasketUseCase> jVar9, j<ProductDetailUseCase> jVar10, j<CheckOutUseCase> jVar11, j<VoucherUseCase> jVar12, j<ApplyOfferUseCase> jVar13, j<WebCoordinatorUseCase> jVar14, j<PoiInformationUseCase> jVar15, j<ResourceStateUseCase> jVar16, j<TranslationUseCase> jVar17, j<CollectableUseCase> jVar18, j<StandardRemoteAssetsUseCase> jVar19, j<PoiLocationConfigUseCase> jVar20, j<DataResourceUseCase> jVar21, j<RecommendedListUseCase> jVar22, j<MembershipUseCase> jVar23, j<DiscountUseCase> jVar24, j<ProfileRoleBenefitsUseCase> jVar25, j<PaymentProfileUseCase> jVar26) {
        return new HKDLCommerceResourceManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26);
    }

    public static HKDLCommerceResourceManager newInstance(Context context, ProductListUseCase productListUseCase, UiConfigUseCase uiConfigUseCase, ConfigProductListUseCase configProductListUseCase, ConfigChangeUseCase configChangeUseCase, NavigationUseCase navigationUseCase, OnePlatformProductListUseCase onePlatformProductListUseCase, ProfileSessionUseCase profileSessionUseCase, ProductBasketUseCase productBasketUseCase, ProductDetailUseCase productDetailUseCase, CheckOutUseCase checkOutUseCase, VoucherUseCase voucherUseCase, ApplyOfferUseCase applyOfferUseCase, WebCoordinatorUseCase webCoordinatorUseCase, PoiInformationUseCase poiInformationUseCase, ResourceStateUseCase resourceStateUseCase, TranslationUseCase translationUseCase, CollectableUseCase collectableUseCase, StandardRemoteAssetsUseCase standardRemoteAssetsUseCase, PoiLocationConfigUseCase poiLocationConfigUseCase, DataResourceUseCase dataResourceUseCase, RecommendedListUseCase recommendedListUseCase, MembershipUseCase membershipUseCase, DiscountUseCase discountUseCase, ProfileRoleBenefitsUseCase profileRoleBenefitsUseCase, PaymentProfileUseCase paymentProfileUseCase) {
        return new HKDLCommerceResourceManager(context, productListUseCase, uiConfigUseCase, configProductListUseCase, configChangeUseCase, navigationUseCase, onePlatformProductListUseCase, profileSessionUseCase, productBasketUseCase, productDetailUseCase, checkOutUseCase, voucherUseCase, applyOfferUseCase, webCoordinatorUseCase, poiInformationUseCase, resourceStateUseCase, translationUseCase, collectableUseCase, standardRemoteAssetsUseCase, poiLocationConfigUseCase, dataResourceUseCase, recommendedListUseCase, membershipUseCase, discountUseCase, profileRoleBenefitsUseCase, paymentProfileUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLCommerceResourceManager m104get() {
        return newInstance((Context) this.contextProvider.get(), (ProductListUseCase) this.productListUseCaseProvider.get(), (UiConfigUseCase) this.uiConfigUseCaseProvider.get(), (ConfigProductListUseCase) this.configProductListUseCaseProvider.get(), (ConfigChangeUseCase) this.configChangeUseCaseProvider.get(), (NavigationUseCase) this.navigationUseCaseProvider.get(), (OnePlatformProductListUseCase) this.onePlatformProductListUseCaseProvider.get(), (ProfileSessionUseCase) this.profileSessionUseCaseProvider.get(), (ProductBasketUseCase) this.productBasketUseCaseProvider.get(), (ProductDetailUseCase) this.productDetailUseCaseProvider.get(), (CheckOutUseCase) this.checkOutUseCaseProvider.get(), (VoucherUseCase) this.voucherUseCaseProvider.get(), (ApplyOfferUseCase) this.applyOfferUseCaseProvider.get(), (WebCoordinatorUseCase) this.webCoordinatorUseCaseProvider.get(), (PoiInformationUseCase) this.poiInformationUseCaseProvider.get(), (ResourceStateUseCase) this.resourceStateUseCaseProvider.get(), (TranslationUseCase) this.translationUseCaseProvider.get(), (CollectableUseCase) this.collectableUseCaseProvider.get(), (StandardRemoteAssetsUseCase) this.standardRemoteAssetsUseCaseProvider.get(), (PoiLocationConfigUseCase) this.poiLocationConfigUseCaseProvider.get(), (DataResourceUseCase) this.dataResourceUseCaseProvider.get(), (RecommendedListUseCase) this.recommendedListUseCaseProvider.get(), (MembershipUseCase) this.membershipUseCaseProvider.get(), (DiscountUseCase) this.discountUseCaseProvider.get(), (ProfileRoleBenefitsUseCase) this.profileRoleBenefitsUseCaseProvider.get(), (PaymentProfileUseCase) this.paymentProfileUseCaseProvider.get());
    }
}
