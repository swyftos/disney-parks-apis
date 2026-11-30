package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.pam.half_stack.adapter.PamPurchasedModifyCtaComposableConfigDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifiableProductData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyConfigData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0016JX\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\tH\u0016J*\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002J$\u0010#\u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010$\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementItemsFactoryImpl;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementItemsFactory;", "optionViewTypeProvider", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementOptionViewTypeProvider;", "bookedStatusViewTypeProvider", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementBookedStatusViewTypeProvider;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementOptionViewTypeProvider;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementBookedStatusViewTypeProvider;)V", "getBookedStatusItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "groups", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;", "getCtaViewItems", "ctaHandlers", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers;", "externalBenefitList", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainExternalBenefits;", "modifiableProducts", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifiableProductData;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "addOptionViewItem", "Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/adapter/PamPurchasedModifyCtaComposableConfigDelegateAdapter$Model;", "optionText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "iconAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "ctaHandler", "Lkotlin/Function0;", "", "getHeadingTextWithAccessibility", "productContentId", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedEntitlementItemsFactoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementItemsFactoryImpl.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementItemsFactoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1869#2,2:173\n1563#2:175\n1634#2,2:176\n1869#2,2:178\n1869#2,2:180\n1636#2:182\n*S KotlinDebug\n*F\n+ 1 PamPurchasedEntitlementItemsFactoryImpl.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementItemsFactoryImpl\n*L\n37#1:173,2\n58#1:175\n58#1:176,2\n66#1:178,2\n85#1:180,2\n58#1:182\n*E\n"})
public final class PamPurchasedEntitlementItemsFactoryImpl implements PamPurchasedEntitlementItemsFactory {
    public static final int $stable = 0;

    @NotNull
    private final PamPurchasedEntitlementBookedStatusViewTypeProvider bookedStatusViewTypeProvider;

    @NotNull
    private final PamPurchasedEntitlementOptionViewTypeProvider optionViewTypeProvider;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.values().length];
            try {
                iArr[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.REDEEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.MODIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.MODIFY_CHANGE_DATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.SHOW_EXPERIENCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.SHOW_PARTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.AUDIO_TALES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.PHOTO_PASS_LENSES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.PHOTO_PASS_PHOTOS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[LightningLanePurchasedBannerDisplay.DomainExternalBenefits.PURCHASE_ANOTHER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public PamPurchasedEntitlementItemsFactoryImpl(@NotNull PamPurchasedEntitlementOptionViewTypeProvider pamPurchasedEntitlementOptionViewTypeProvider, @NotNull PamPurchasedEntitlementBookedStatusViewTypeProvider pamPurchasedEntitlementBookedStatusViewTypeProvider) {
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementOptionViewTypeProvider, "optionViewTypeProvider");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementBookedStatusViewTypeProvider, "bookedStatusViewTypeProvider");
        this.optionViewTypeProvider = pamPurchasedEntitlementOptionViewTypeProvider;
        this.bookedStatusViewTypeProvider = pamPurchasedEntitlementBookedStatusViewTypeProvider;
    }

    private final PamPurchasedModifyCtaComposableConfigDelegateAdapter.Model addOptionViewItem(TextWithAccessibility optionText, MAAssetType iconAsset, Function0<Unit> ctaHandler) {
        return this.optionViewTypeProvider.getPamPurchasedEntitlementOptionViewType(optionText, iconAsset, ctaHandler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ PamPurchasedModifyCtaComposableConfigDelegateAdapter.Model addOptionViewItem$default(PamPurchasedEntitlementItemsFactoryImpl pamPurchasedEntitlementItemsFactoryImpl, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return pamPurchasedEntitlementItemsFactoryImpl.addOptionViewItem(textWithAccessibility, mAAssetType, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaViewItems$lambda$0$0$0$0(PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers.GeniePlusBundleCtaHandlers geniePlusBundleCtaHandlers, ModifyConfigData modifyConfigData, String str) {
        geniePlusBundleCtaHandlers.getModifyHandler().invoke(modifyConfigData, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaViewItems$lambda$0$0$1$0(PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers.GeniePlusBundleCtaHandlers geniePlusBundleCtaHandlers, ModifyConfigData modifyConfigData) {
        geniePlusBundleCtaHandlers.getChangeDateParkHandler().invoke(modifyConfigData);
        return Unit.INSTANCE;
    }

    private final TextWithAccessibility getHeadingTextWithAccessibility(ModifyState modifyState, String productContentId, PamPurchasedEntitlementModalScreenContent content) {
        TextWithAccessibility textWithAccessibilityInsertProductNameCopyText;
        if (modifyState != ModifyState.MULTI_PASS) {
            return content.getModify().getOptionText();
        }
        PamPurchasedEntitlementModalScreenContent.HeadingContentData headingContentData = (PamPurchasedEntitlementModalScreenContent.HeadingContentData) content.getPreArrivalCommonContent().getMultiPass().get(productContentId);
        return (headingContentData == null || (textWithAccessibilityInsertProductNameCopyText = content.insertProductNameCopyText(new TextWithAccessibility(headingContentData.getTitle().getText(), headingContentData.getTitle().getText()), content.getModify().getOptionText())) == null) ? new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null) : textWithAccessibilityInsertProductNameCopyText;
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementItemsFactory
    @NotNull
    public List<MADiffUtilAdapterItem> getBookedStatusItems(@NotNull PamPurchasedEntitlementModalScreenContent content, @NotNull List<? extends PamPurchasedEntitlementModalBookedStatusGroup> groups) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(groups, "groups");
        ArrayList arrayList = new ArrayList();
        if (!groups.isEmpty()) {
            Iterator<T> it = groups.iterator();
            while (it.hasNext()) {
                arrayList.add(this.bookedStatusViewTypeProvider.getBookedStatusViewType((PamPurchasedEntitlementModalBookedStatusGroup) it.next()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:28:0x014e  */
    @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementItemsFactory
    @NotNull
    public List<MADiffUtilAdapterItem> getCtaViewItems(@NotNull PamPurchasedEntitlementModalScreenContent content, @NotNull PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers ctaHandlers, @Nullable List<? extends LightningLanePurchasedBannerDisplay.DomainExternalBenefits> externalBenefitList, @Nullable List<ModifiableProductData> modifiableProducts, @Nullable ModifyState modifyState, @Nullable List<String> onboardedGuestIds) throws NoWhenBranchMatchedException {
        Unit unit;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(ctaHandlers, "ctaHandlers");
        ArrayList arrayList = new ArrayList();
        final PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers.GeniePlusBundleCtaHandlers geniePlusBundleCtaHandlers = ctaHandlers instanceof PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers.GeniePlusBundleCtaHandlers ? (PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers.GeniePlusBundleCtaHandlers) ctaHandlers : null;
        if (geniePlusBundleCtaHandlers != null && externalBenefitList != null) {
            List<? extends LightningLanePurchasedBannerDisplay.DomainExternalBenefits> list = externalBenefitList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                switch (WhenMappings.$EnumSwitchMapping$0[((LightningLanePurchasedBannerDisplay.DomainExternalBenefits) it.next()).ordinal()]) {
                    case 1:
                        arrayList.add(addOptionViewItem(content.getRedeem().getOptionText(), content.getRedeem().getAsset(), geniePlusBundleCtaHandlers.getRedeemHandler()));
                        unit = Unit.INSTANCE;
                        arrayList2.add(unit);
                        break;
                    case 2:
                        if (modifiableProducts != null) {
                            for (ModifiableProductData modifiableProductData : modifiableProducts) {
                                final ModifyConfigData modifyConfigData = new ModifyConfigData(modifiableProductData.getOrders(), modifiableProductData.getModifyState(), onboardedGuestIds);
                                final String productId = modifiableProductData.getProductId();
                                if (productId == null) {
                                    productId = "";
                                }
                                arrayList.add(addOptionViewItem(getHeadingTextWithAccessibility(modifyState, modifiableProductData.getProductContentId(), content), content.getModify().getAsset(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.a
                                    public final Object invoke() {
                                        return PamPurchasedEntitlementItemsFactoryImpl.getCtaViewItems$lambda$0$0$0$0(geniePlusBundleCtaHandlers, modifyConfigData, productId);
                                    }
                                }));
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        arrayList2.add(unit);
                        break;
                    case 3:
                        if (modifiableProducts != null) {
                            for (ModifiableProductData modifiableProductData2 : modifiableProducts) {
                                final ModifyConfigData modifyConfigData2 = new ModifyConfigData(modifiableProductData2.getOrders(), modifiableProductData2.getModifyState(), null, 4, null);
                                arrayList.add(addOptionViewItem(content.getChangeDatePark().getOptionText(), content.getChangeDatePark().getAsset(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.b
                                    public final Object invoke() {
                                        return PamPurchasedEntitlementItemsFactoryImpl.getCtaViewItems$lambda$0$0$1$0(geniePlusBundleCtaHandlers, modifyConfigData2);
                                    }
                                }));
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        arrayList2.add(unit);
                        break;
                    case 4:
                        arrayList.add(addOptionViewItem(content.getShowExperience().getOptionText(), content.getShowExperience().getAsset(), geniePlusBundleCtaHandlers.getShowExperienceHandler()));
                        unit = Unit.INSTANCE;
                        arrayList2.add(unit);
                        break;
                    case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                        arrayList.add(addOptionViewItem(content.getShowParty().getOptionText(), content.getShowParty().getAsset(), geniePlusBundleCtaHandlers.getShowPartyHandler()));
                        unit = Unit.INSTANCE;
                        arrayList2.add(unit);
                        break;
                    case OppOrderState.CANCELLED /* 6 */:
                        arrayList.add(addOptionViewItem(content.getAudioTales().getOptionText(), content.getAudioTales().getAsset(), geniePlusBundleCtaHandlers.getAudioTalesHandler()));
                        unit = Unit.INSTANCE;
                        arrayList2.add(unit);
                        break;
                    case OppOrderState.REFUNDED /* 7 */:
                        arrayList.add(addOptionViewItem(content.getPhotoPassLenses().getOptionText(), content.getPhotoPassLenses().getAsset(), geniePlusBundleCtaHandlers.getPhotoPassLensesHandler()));
                        unit = Unit.INSTANCE;
                        arrayList2.add(unit);
                        break;
                    case 8:
                        arrayList.add(addOptionViewItem(content.getPhotoPassPhotos().getOptionText(), content.getPhotoPassPhotos().getAsset(), geniePlusBundleCtaHandlers.getPhotoPassPhotosHandler()));
                        unit = Unit.INSTANCE;
                        arrayList2.add(unit);
                        break;
                    case OppOrderState.REFUND_FAILED /* 9 */:
                        arrayList.add(addOptionViewItem(content.getPurchaseAnother().getOptionText(), content.getPurchaseAnother().getAsset(), geniePlusBundleCtaHandlers.getPurchaseAnotherHandler()));
                        unit = Unit.INSTANCE;
                        arrayList2.add(unit);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        return CollectionsKt.toList(arrayList);
    }
}
