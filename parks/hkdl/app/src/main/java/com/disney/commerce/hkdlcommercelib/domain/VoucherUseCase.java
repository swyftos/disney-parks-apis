package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.data.repository.ProfileSessionRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.VoucherRepository;
import com.disney.commerce.hkdlcommercelib.domain.entity.EligibilityEntity;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.extensions.OnePlatformUiConfigExtKt;
import com.disney.commerce.hkdlcommercelib.extensions.StringXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountItemAccessibility;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountOfferAccessibility;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountOfferDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0087@¢\u0006\u0002\u0010\u0012J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ=\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\r¢\u0006\u0002\u0010\u001fJE\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\r*\b\u0012\u0004\u0012\u00020\"0\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\r2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0002\u0010&J\u001c\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\"\u0010*\u001a\u00020\u00182\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\"\u0010-\u001a\u00020\u00102\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\"\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0006\u00101\u001a\u00020\u0010J(\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\rJ\"\u00103\u001a\u00020%2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/VoucherUseCase;", C4Constants.LogDomain.DEFAULT, "voucherRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/VoucherRepository;", "uiConfigUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "translationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "profileSessionRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/ProfileSessionRepository;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/repository/VoucherRepository;Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;Lcom/disney/commerce/hkdlcommercelib/data/repository/ProfileSessionRepository;)V", "getVoucherList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "voucherCodeList", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveVoucherList", VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEligibleVoucher", C4Constants.LogDomain.DEFAULT, "scannedVoucher", "getVoucherListDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;", "isPreSelected", "voucherList", "currentDisplayList", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "mapToEligibilityDisplayModelList", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferDisplayModel;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/EligibilityEntity;", "currentOfferDisplayList", "voucherListItemIndex", C4Constants.LogDomain.DEFAULT, "(Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)Ljava/util/List;", "isDuplicateVoucher", "code", "existingVoucherList", "isSameVoucherList", "beforeList", "afterList", "getConfirmLabel", "checkoutVoucherList", "currentVoucherEntityList", "getSelectedVoucherDisplayList", "selectedId", "getConfirmedVoucherEntity", "getRemovedDiscountEntityCount", "previousDisplayList", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVoucherUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/VoucherUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1573#2:235\n1604#2,3:236\n295#2,2:239\n1607#2:241\n1573#2:242\n1604#2,3:243\n295#2,2:246\n1607#2:248\n295#2,2:249\n1563#2:251\n1634#2,2:252\n1563#2:254\n1634#2,3:255\n1636#2:258\n1563#2:259\n1634#2,2:260\n1617#2,9:262\n1869#2:271\n295#2,2:272\n295#2,2:274\n1870#2:277\n1626#2:278\n1636#2:279\n774#2:280\n865#2,2:281\n1563#2:283\n1634#2,2:284\n1617#2,9:286\n1869#2:295\n1870#2:297\n1626#2:298\n1636#2:299\n1563#2:300\n1634#2,2:301\n1617#2,9:303\n1869#2:312\n1870#2:314\n1626#2:315\n1636#2:316\n774#2:317\n865#2,2:318\n1#3:276\n1#3:296\n1#3:313\n*S KotlinDebug\n*F\n+ 1 VoucherUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/VoucherUseCase\n*L\n60#1:235\n60#1:236,3\n62#1:239,2\n60#1:241\n96#1:242\n96#1:243,3\n98#1:246,2\n96#1:248\n129#1:249,2\n169#1:251\n169#1:252,2\n170#1:254\n170#1:255,3\n169#1:258\n184#1:259\n184#1:260,2\n187#1:262,9\n187#1:271\n189#1:272,2\n193#1:274,2\n187#1:277\n187#1:278\n184#1:279\n205#1:280\n205#1:281,2\n215#1:283\n215#1:284,2\n217#1:286,9\n217#1:295\n217#1:297\n217#1:298\n215#1:299\n222#1:300\n222#1:301,2\n224#1:303,9\n224#1:312\n224#1:314\n224#1:315\n222#1:316\n230#1:317\n230#1:318,2\n187#1:276\n217#1:296\n224#1:313\n*E\n"})
public final class VoucherUseCase {
    public static final int $stable = 8;
    private final ProfileSessionRepository profileSessionRepository;
    private final TranslationUseCase translationUseCase;
    private final UiConfigUseCase uiConfigUseCase;
    private final VoucherRepository voucherRepository;

    @Inject
    public VoucherUseCase(VoucherRepository voucherRepository, UiConfigUseCase uiConfigUseCase, TranslationUseCase translationUseCase, ProfileSessionRepository profileSessionRepository) {
        Intrinsics.checkNotNullParameter(voucherRepository, "voucherRepository");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        Intrinsics.checkNotNullParameter(profileSessionRepository, "profileSessionRepository");
        this.voucherRepository = voucherRepository;
        this.uiConfigUseCase = uiConfigUseCase;
        this.translationUseCase = translationUseCase;
        this.profileSessionRepository = profileSessionRepository;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getVoucherListDisplayModel$default(VoucherUseCase voucherUseCase, Boolean bool, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            list2 = null;
        }
        return voucherUseCase.getVoucherListDisplayModel(bool, list, list2);
    }

    private final List<DiscountOfferDisplayModel> mapToEligibilityDisplayModelList(List<EligibilityEntity> list, Boolean bool, List<DiscountOfferDisplayModel> list2, Integer num) {
        boolean z;
        boolean zBooleanValue;
        Object next;
        List<EligibilityEntity> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        int i = 0;
        for (Object obj : list3) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EligibilityEntity eligibilityEntity = (EligibilityEntity) obj;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Boolean boolValueOf = null;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((DiscountOfferDisplayModel) next).getId(), eligibilityEntity.getEligibilityId()));
                    DiscountOfferDisplayModel discountOfferDisplayModel = (DiscountOfferDisplayModel) next;
                    if (discountOfferDisplayModel != null) {
                        boolValueOf = Boolean.valueOf(discountOfferDisplayModel.isSelected());
                    }
                }
                if (boolValueOf != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    z = false;
                }
                Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(num)), TuplesKt.to("{# of entitlement}", String.valueOf(i))});
                arrayList.add(new DiscountOfferDisplayModel(eligibilityEntity.getEligibilityId(), null, this.translationUseCase.localize("type_id." + eligibilityEntity.getEligibilityTypeId() + ".name.text"), this.translationUseCase.localize("page_detail.label.voucher_valid_till.text") + " " + StringXKt.yyyyMmDd(eligibilityEntity.getExpiryDate()), z, false, 0, 0, new DiscountOfferAccessibility(ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_NO_OF_ITEM_ENTITLEMENT_CHECK_BOX_NO_OF_ENTITLEMENT, mapMapOf), ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_NO_OF_ITEM_ENTITLEMENT_TEXT_NO_OF_ENTITLEMENT_NAME, mapMapOf), ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_NO_OF_ITEM_ENTITLEMENT_TEXT_NO_OF_ENTITLEMENT_VALID_TILL, mapMapOf), null, 8, null), 226, null));
                i = i2;
            }
            z = zBooleanValue;
            Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(num)), TuplesKt.to("{# of entitlement}", String.valueOf(i))});
            arrayList.add(new DiscountOfferDisplayModel(eligibilityEntity.getEligibilityId(), null, this.translationUseCase.localize("type_id." + eligibilityEntity.getEligibilityTypeId() + ".name.text"), this.translationUseCase.localize("page_detail.label.voucher_valid_till.text") + " " + StringXKt.yyyyMmDd(eligibilityEntity.getExpiryDate()), z, false, 0, 0, new DiscountOfferAccessibility(ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_NO_OF_ITEM_ENTITLEMENT_CHECK_BOX_NO_OF_ENTITLEMENT, mapMapOf2), ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_NO_OF_ITEM_ENTITLEMENT_TEXT_NO_OF_ENTITLEMENT_NAME, mapMapOf2), ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_NO_OF_ITEM_ENTITLEMENT_TEXT_NO_OF_ENTITLEMENT_VALID_TILL, mapMapOf2), null, 8, null), 226, null));
            i = i2;
        }
        return arrayList;
    }

    static /* synthetic */ List mapToEligibilityDisplayModelList$default(VoucherUseCase voucherUseCase, List list, Boolean bool, List list2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        return voucherUseCase.mapToEligibilityDisplayModelList(list, bool, list2, num);
    }

    public final String getConfirmLabel(List<VoucherEntity> checkoutVoucherList, List<VoucherEntity> currentVoucherEntityList) {
        Intrinsics.checkNotNullParameter(checkoutVoucherList, "checkoutVoucherList");
        Intrinsics.checkNotNullParameter(currentVoucherEntityList, "currentVoucherEntityList");
        return isSameVoucherList(checkoutVoucherList, currentVoucherEntityList) ? this.translationUseCase.localize("cta.lable.btn_confirm.text") : this.translationUseCase.localize("page_detail.cta.update.text");
    }

    public final List<VoucherEntity> getConfirmedVoucherEntity(List<VoucherEntity> currentVoucherEntityList, List<DiscountItemDisplayModel> currentDisplayList) {
        Object next;
        DiscountOfferDisplayModel discountOfferDisplayModel;
        List<DiscountOfferDisplayModel> offerDisplayList;
        Object next2;
        Intrinsics.checkNotNullParameter(currentVoucherEntityList, "currentVoucherEntityList");
        Intrinsics.checkNotNullParameter(currentDisplayList, "currentDisplayList");
        List<VoucherEntity> list = currentVoucherEntityList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (VoucherEntity voucherEntity : list) {
            String code = voucherEntity.getCode();
            List<EligibilityEntity> eligibilityList = voucherEntity.getEligibilityList();
            ArrayList arrayList2 = new ArrayList();
            for (EligibilityEntity eligibilityEntity : eligibilityList) {
                Iterator<T> it = currentDisplayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((DiscountItemDisplayModel) next).getId(), voucherEntity.getCode()));
                DiscountItemDisplayModel discountItemDisplayModel = (DiscountItemDisplayModel) next;
                if (discountItemDisplayModel == null || (offerDisplayList = discountItemDisplayModel.getOfferDisplayList()) == null) {
                    discountOfferDisplayModel = null;
                } else {
                    Iterator<T> it2 = offerDisplayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        DiscountOfferDisplayModel discountOfferDisplayModel2 = (DiscountOfferDisplayModel) next2;
                        if (Intrinsics.areEqual(eligibilityEntity.getEligibilityId(), discountOfferDisplayModel2.getId()) && discountOfferDisplayModel2.isSelected()) {
                            break;
                        }
                    }
                    discountOfferDisplayModel = (DiscountOfferDisplayModel) next2;
                }
                if (discountOfferDisplayModel == null) {
                    eligibilityEntity = null;
                }
                if (eligibilityEntity != null) {
                    arrayList2.add(eligibilityEntity);
                }
            }
            arrayList.add(voucherEntity.copy(code, arrayList2));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((VoucherEntity) obj).getEligibilityList().isEmpty()) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    public final int getRemovedDiscountEntityCount(List<DiscountItemDisplayModel> previousDisplayList, List<DiscountItemDisplayModel> currentDisplayList) {
        Intrinsics.checkNotNullParameter(previousDisplayList, "previousDisplayList");
        Intrinsics.checkNotNullParameter(currentDisplayList, "currentDisplayList");
        List<DiscountItemDisplayModel> list = previousDisplayList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<DiscountOfferDisplayModel> offerDisplayList = ((DiscountItemDisplayModel) it.next()).getOfferDisplayList();
            ArrayList arrayList2 = new ArrayList();
            for (DiscountOfferDisplayModel discountOfferDisplayModel : offerDisplayList) {
                String id = discountOfferDisplayModel.isSelected() ? discountOfferDisplayModel.getId() : null;
                if (id != null) {
                    arrayList2.add(id);
                }
            }
            arrayList.add(arrayList2);
        }
        List listFlatten = CollectionsKt.flatten(arrayList);
        List<DiscountItemDisplayModel> list2 = currentDisplayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            List<DiscountOfferDisplayModel> offerDisplayList2 = ((DiscountItemDisplayModel) it2.next()).getOfferDisplayList();
            ArrayList arrayList4 = new ArrayList();
            for (DiscountOfferDisplayModel discountOfferDisplayModel2 : offerDisplayList2) {
                String id2 = discountOfferDisplayModel2.isSelected() ? discountOfferDisplayModel2.getId() : null;
                if (id2 != null) {
                    arrayList4.add(id2);
                }
            }
            arrayList3.add(arrayList4);
        }
        List listFlatten2 = CollectionsKt.flatten(arrayList3);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : listFlatten) {
            if (!listFlatten2.contains((String) obj)) {
                arrayList5.add(obj);
            }
        }
        return arrayList5.size();
    }

    public final List<DiscountItemDisplayModel> getSelectedVoucherDisplayList(List<DiscountItemDisplayModel> currentDisplayList, String selectedId) {
        Intrinsics.checkNotNullParameter(currentDisplayList, "currentDisplayList");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        List<DiscountItemDisplayModel> list = currentDisplayList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DiscountItemDisplayModel discountItemDisplayModel : list) {
            List<DiscountOfferDisplayModel> offerDisplayList = discountItemDisplayModel.getOfferDisplayList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(offerDisplayList, 10));
            for (DiscountOfferDisplayModel discountOfferDisplayModelCopy$default : offerDisplayList) {
                if (Intrinsics.areEqual(discountOfferDisplayModelCopy$default.getId(), selectedId)) {
                    discountOfferDisplayModelCopy$default = DiscountOfferDisplayModel.copy$default(discountOfferDisplayModelCopy$default, null, null, null, null, !discountOfferDisplayModelCopy$default.isSelected(), false, 0, 0, null, 495, null);
                }
                arrayList2.add(discountOfferDisplayModelCopy$default);
            }
            arrayList.add(DiscountItemDisplayModel.copy$default(discountItemDisplayModel, null, null, null, null, null, null, null, arrayList2, null, 383, null));
        }
        return arrayList;
    }

    @Deprecated(message = "Only usage in VoucherViewModel")
    public final Object getVoucherList(List<String> list, String str, Continuation<? super List<VoucherEntity>> continuation) {
        return this.voucherRepository.getVoucherList(list, str, continuation);
    }

    public final List<DiscountItemDisplayModel> getVoucherListDisplayModel(Boolean isPreSelected, List<VoucherEntity> voucherList, List<DiscountItemDisplayModel> currentDisplayList) {
        Object next;
        Intrinsics.checkNotNullParameter(voucherList, "voucherList");
        List<VoucherEntity> list = voucherList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            VoucherEntity voucherEntity = (VoucherEntity) obj;
            List<DiscountOfferDisplayModel> offerDisplayList = null;
            if (currentDisplayList != null) {
                Iterator<T> it = currentDisplayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((DiscountItemDisplayModel) next).getId(), voucherEntity.getCode()));
                DiscountItemDisplayModel discountItemDisplayModel = (DiscountItemDisplayModel) next;
                if (discountItemDisplayModel != null) {
                    offerDisplayList = discountItemDisplayModel.getOfferDisplayList();
                }
            }
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i)));
            arrayList.add(new DiscountItemDisplayModel(voucherEntity.getCode(), Integer.valueOf(R.drawable.icon_voucher), null, this.translationUseCase.localize("page_detail.label.voucher.text"), null, StringXKt.shortenStringWithEllipsis(voucherEntity.getCode()), this.translationUseCase.localize("page_detail.cta.remove_voucher.text"), mapToEligibilityDisplayModelList(voucherEntity.getEligibilityList(), isPreSelected, offerDisplayList, Integer.valueOf(i)), new DiscountItemAccessibility(ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_ICON_NO_OF_ITEM, mapMapOf), ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_TEXT_NO_OF_ITEM_NAME, mapMapOf), ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_TEXT_NO_OF_ITEM_NUMBER, mapMapOf), null, ViewXKt.applyValue(AutomationID.VOUCHER_VOUCHER_REMOVE_BTN_NUM_OF_ITEMS, mapMapOf), 8, null), 20, null));
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002d A[RETURN] */
    public final boolean isDuplicateVoucher(String code, List<VoucherEntity> existingVoucherList) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(existingVoucherList, "existingVoucherList");
        for (Object obj : existingVoucherList) {
            if (Intrinsics.areEqual(((VoucherEntity) obj).getCode(), code)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final boolean isEligibleVoucher(List<VoucherEntity> scannedVoucher) {
        Intrinsics.checkNotNullParameter(scannedVoucher, "scannedVoucher");
        VoucherEntity voucherEntity = (VoucherEntity) CollectionsKt.firstOrNull(scannedVoucher);
        if (voucherEntity == null) {
            return false;
        }
        return !voucherEntity.getEligibilityList().isEmpty();
    }

    public final boolean isSameVoucherList(List<VoucherEntity> beforeList, List<VoucherEntity> afterList) {
        Intrinsics.checkNotNullParameter(beforeList, "beforeList");
        Intrinsics.checkNotNullParameter(afterList, "afterList");
        return CollectionsKt.toSet(beforeList).hashCode() == CollectionsKt.toSet(afterList).hashCode();
    }

    public final Object retrieveVoucherList(String str, String str2, Continuation<? super List<VoucherEntity>> continuation) throws SessionExpiredError {
        String storeCode;
        OnePlatformUiConfig uiConfig = this.uiConfigUseCase.getUiConfig();
        if (uiConfig == null) {
            throw new IllegalArgumentException("Configuration not found");
        }
        OnePlatformListing uiConfigByListingId = OnePlatformUiConfigExtKt.getUiConfigByListingId(uiConfig, str2);
        if (uiConfigByListingId == null || (storeCode = uiConfigByListingId.getStoreCode()) == null) {
            throw new IllegalArgumentException("Store code not found");
        }
        if (this.profileSessionRepository.getSessionToken() != null) {
            return this.voucherRepository.getVoucherList(CollectionsKt.listOf(str), storeCode, continuation);
        }
        throw new SessionExpiredError(null, null, null, null, 15, null);
    }
}
