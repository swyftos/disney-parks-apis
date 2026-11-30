package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductInventoryRepository;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityData;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityItemOption;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityItemOptionGroup;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityStatus;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.ProductTimeslot;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.ProductTimeslotGroup;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntityWithItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionGroup;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionList;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.Item;
import com.disney.commerce.hkdlcommercelib.models.ui.POIInfo;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.utilities.DateTimeUtils;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogItemAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogItemDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerComposeDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItemAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItemDisplayModel;
import com.disney.wdpro.facility.model.Facility;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import k3.d0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import r3.j;
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ6\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\t*\b\u0012\u0004\u0012\u00020\u00180\t2\u0006\u0010\u0019\u001a\u00020\u001aJ&\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\t*\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u00182\b\u0010 \u001a\u0004\u0018\u00010\fH\u0002J&\u0010!\u001a\u0004\u0018\u00010\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00182\b\u0010 \u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJA\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010%J·\u0001\u0010&\u001a\u0004\u0018\u00010'2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\f2r\u0010*\u001an\u0012\u0004\u0012\u00020\f\u0012,\u0012*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,0+j\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,`-0+j6\u0012\u0004\u0012\u00020\f\u0012,\u0012*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,0+j\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,`-`-2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u0011J$\u00100\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00101\u001a\u0002022\n\b\u0002\u00103\u001a\u0004\u0018\u000102H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ProductDetailUseCase;", C4Constants.LogDomain.DEFAULT, "productInventoryRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductInventoryRepository;", "translationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductInventoryRepository;Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;)V", "getTimeslotGroupList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/ProductTimeslotGroup;", "productId", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTimeslotListDisplayModelList", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;", "product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "timeslotList", "databaseSelectionRecord", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "context", "Landroid/content/Context;", "filterAvailableGroup", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroup;", "availability", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", "filterAvailableItemOption", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionList;", "availableGroup", "getLv2ItemOptionGroup", "lv1OptionGroup", "lv1OptionId", "getLevel2DefaultSelectionId", "getNormalProductOptionItemDisplayModelList", "decimalPlace", C4Constants.LogDomain.DEFAULT, "(Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;Ljava/lang/Integer;)Ljava/util/List;", "getOptionDialogDisplayModel", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogDisplayModel;", "pickerId", "optionId", "currentOptionSelectionMap", "Ljava/util/LinkedHashMap;", C4Constants.LogDomain.DEFAULT, "Lkotlin/collections/LinkedHashMap;", "(Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Landroid/content/Context;Ljava/lang/Integer;)Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogDisplayModel;", "getAllergenHighlight", "getTimeslotDisplayText", "timeslotFrom", "Ljava/util/Date;", "timeslotTo", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductDetailUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ProductDetailUseCase\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,568:1\n608#2:569\n183#2,2:570\n183#2,2:663\n774#3:572\n865#3:573\n1761#3,3:574\n866#3:577\n1573#3:578\n1604#3,3:579\n1583#3,11:582\n1878#3,2:593\n1880#3:596\n1594#3:597\n1607#3:598\n774#3:599\n865#3:600\n295#3,2:601\n866#3:603\n774#3:604\n865#3:605\n295#3,2:606\n295#3,2:608\n866#3:610\n295#3,2:611\n295#3,2:613\n1056#3:615\n774#3:616\n865#3,2:617\n1583#3,11:619\n1878#3,2:630\n1056#3:632\n1583#3,11:633\n1878#3,2:644\n1056#3:646\n1573#3:647\n1604#3,3:648\n295#3,2:651\n295#3,2:653\n1607#3:656\n1880#3:658\n1594#3:659\n1880#3:661\n1594#3:662\n1563#3:665\n1634#3,3:666\n1056#3:669\n1573#3:670\n1604#3,3:671\n1761#3,3:674\n1607#3:677\n1374#3:678\n1460#3,5:679\n1#4:595\n1#4:655\n1#4:657\n1#4:660\n*S KotlinDebug\n*F\n+ 1 ProductDetailUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ProductDetailUseCase\n*L\n54#1:569\n72#1:570,2\n481#1:663,2\n120#1:572\n120#1:573\n121#1:574,3\n120#1:577\n123#1:578\n123#1:579,3\n134#1:582,11\n134#1:593,2\n134#1:596\n134#1:597\n123#1:598\n215#1:599\n215#1:600\n218#1:601,2\n215#1:603\n226#1:604\n226#1:605\n229#1:606,2\n233#1:608,2\n226#1:610\n250#1:611,2\n266#1:613,2\n279#1:615\n280#1:616\n280#1:617,2\n283#1:619,11\n283#1:630,2\n285#1:632\n287#1:633,11\n287#1:644,2\n290#1:646\n292#1:647\n292#1:648,3\n314#1:651,2\n318#1:653,2\n292#1:656\n287#1:658\n287#1:659\n283#1:661\n283#1:662\n488#1:665\n488#1:666,3\n490#1:669\n492#1:670\n492#1:671,3\n495#1:674,3\n492#1:677\n478#1:678\n478#1:679,5\n134#1:595\n287#1:657\n283#1:660\n*E\n"})
public final class ProductDetailUseCase {
    public static final int $stable = 8;
    private final ProductInventoryRepository productInventoryRepository;
    private final TranslationUseCase translationUseCase;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase$getTimeslotGroupList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/ProductTimeslotGroup;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase$getTimeslotGroupList$2", f = "ProductDetailUseCase.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends ProductTimeslotGroup>>, Object> {
        final /* synthetic */ String $productId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$productId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailUseCase.this.new AnonymousClass2(this.$productId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, CustomError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ProductInventoryRepository productInventoryRepository = ProductDetailUseCase.this.productInventoryRepository;
            String str = this.$productId;
            this.label = 1;
            Object productTimeslotGroupList = productInventoryRepository.getProductTimeslotGroupList(str, this);
            return productTimeslotGroupList == coroutine_suspended ? coroutine_suspended : productTimeslotGroupList;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<ProductTimeslotGroup>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ProductDetailUseCase(ProductInventoryRepository productInventoryRepository, TranslationUseCase translationUseCase) {
        Intrinsics.checkNotNullParameter(productInventoryRepository, "productInventoryRepository");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        this.productInventoryRepository = productInventoryRepository;
        this.translationUseCase = translationUseCase;
    }

    private final ItemOptionGroup getLv2ItemOptionGroup(ItemOptionGroup lv1OptionGroup, String lv1OptionId) {
        Object next;
        List<ItemOptionGroup> itemOptionGroups;
        if (lv1OptionGroup == null || lv1OptionId == null) {
            return null;
        }
        Iterator<T> it = lv1OptionGroup.getItemOptions().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ItemOptionList) next).getItemOptionId(), lv1OptionId));
        ItemOptionList itemOptionList = (ItemOptionList) next;
        if (itemOptionList == null || (itemOptionGroups = itemOptionList.getItemOptionGroups()) == null) {
            return null;
        }
        return (ItemOptionGroup) CollectionsKt.firstOrNull(itemOptionGroups);
    }

    public static /* synthetic */ List getNormalProductOptionItemDisplayModelList$default(ProductDetailUseCase productDetailUseCase, AvailabilityData availabilityData, HKDLProductCatalog hKDLProductCatalog, Context context, BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity, Integer num, int i, Object obj) {
        if ((i & 8) != 0) {
            basketItemWithItemOptionGroupEntity = null;
        }
        return productDetailUseCase.getNormalProductOptionItemDisplayModelList(availabilityData, hKDLProductCatalog, context, basketItemWithItemOptionGroupEntity, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getOptionDialogDisplayModel$lambda$0(Item item) {
        Intrinsics.checkNotNullParameter(item, "it");
        return item.getItemOptionGroups();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getOptionDialogDisplayModel$lambda$1(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((ItemOptionGroup) it.next()).getItemOptions());
        }
        return arrayList;
    }

    private final String getTimeslotDisplayText(HKDLProductCatalog product, Date timeslotFrom, Date timeslotTo) {
        DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
        String time$default = DateTimeUtils.formatTime$default(dateTimeUtils, timeslotFrom, null, null, null, 14, null);
        if (!Intrinsics.areEqual(product.getProductDetail().getIsTimeslotDPA(), Boolean.TRUE) || !Intrinsics.areEqual(product.getProductDetail().getIsShowDPA(), Boolean.FALSE) || timeslotTo == null) {
            return time$default;
        }
        return time$default + " - " + DateTimeUtils.formatTime$default(dateTimeUtils, timeslotTo, null, null, null, 14, null);
    }

    static /* synthetic */ String getTimeslotDisplayText$default(ProductDetailUseCase productDetailUseCase, HKDLProductCatalog hKDLProductCatalog, Date date, Date date2, int i, Object obj) {
        if ((i & 4) != 0) {
            date2 = null;
        }
        return productDetailUseCase.getTimeslotDisplayText(hKDLProductCatalog, date, date2);
    }

    public static /* synthetic */ List getTimeslotListDisplayModelList$default(ProductDetailUseCase productDetailUseCase, HKDLProductCatalog hKDLProductCatalog, List list, BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity, Context context, int i, Object obj) {
        if ((i & 4) != 0) {
            basketItemWithItemOptionGroupEntity = null;
        }
        return productDetailUseCase.getTimeslotListDisplayModelList(hKDLProductCatalog, list, basketItemWithItemOptionGroupEntity, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getTimeslotListDisplayModelList$lambda$1(Item item) {
        Intrinsics.checkNotNullParameter(item, "it");
        return item.getItemDetail().getPoiList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getTimeslotListDisplayModelList$lambda$2(POIInfo pOIInfo) {
        Intrinsics.checkNotNullParameter(pOIInfo, "it");
        return Intrinsics.areEqual(pOIInfo.getHasSelectableTimeslot(), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getTimeslotListDisplayModelList$lambda$3(POIInfo pOIInfo) {
        Intrinsics.checkNotNullParameter(pOIInfo, "it");
        return pOIInfo.getPoiCode();
    }

    public final List<ItemOptionGroup> filterAvailableGroup(List<ItemOptionGroup> list, AvailabilityData availabilityData) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(availabilityData, "availability");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ItemOptionGroup itemOptionGroup = (ItemOptionGroup) obj;
            Iterator<T> it = availabilityData.getItemOptionGroups().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((AvailabilityItemOptionGroup) next).getItemOptionGroupId(), itemOptionGroup.getItemOptionGroupId()));
            if (next != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<ItemOptionList> filterAvailableItemOption(List<ItemOptionList> list, ItemOptionGroup itemOptionGroup, AvailabilityData availabilityData) {
        Boolean boolValueOf;
        Object next;
        List<AvailabilityItemOption> itemOptions;
        Object next2;
        AvailabilityStatus currentDate;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(itemOptionGroup, "availableGroup");
        Intrinsics.checkNotNullParameter(availabilityData, "availability");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ItemOptionList itemOptionList = (ItemOptionList) obj;
            Iterator<T> it = availabilityData.getItemOptionGroups().iterator();
            do {
                boolValueOf = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((AvailabilityItemOptionGroup) next).getItemOptionGroupId(), itemOptionGroup.getItemOptionGroupId()));
            AvailabilityItemOptionGroup availabilityItemOptionGroup = (AvailabilityItemOptionGroup) next;
            if (availabilityItemOptionGroup != null && (itemOptions = availabilityItemOptionGroup.getItemOptions()) != null) {
                Iterator<T> it2 = itemOptions.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.areEqual(((AvailabilityItemOption) next2).getItemOptionId(), itemOptionList.getItemOptionId()));
                AvailabilityItemOption availabilityItemOption = (AvailabilityItemOption) next2;
                if (availabilityItemOption != null && (currentDate = availabilityItemOption.getCurrentDate()) != null) {
                    boolValueOf = Boolean.valueOf(currentDate.getAvailableForDisplay());
                }
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String getAllergenHighlight(HKDLProductCatalog product) {
        Intrinsics.checkNotNullParameter(product, "product");
        return product.getProductDetail().getHighlightInformation();
    }

    public final String getLevel2DefaultSelectionId(ItemOptionGroup lv1OptionGroup, String lv1OptionId, AvailabilityData availability) {
        ItemOptionGroup lv2ItemOptionGroup;
        List<ItemOptionList> itemOptions;
        List<ItemOptionList> listFilterAvailableItemOption;
        Object next;
        if (lv1OptionGroup != null && availability != null && (lv2ItemOptionGroup = getLv2ItemOptionGroup(lv1OptionGroup, lv1OptionId)) != null && (itemOptions = lv2ItemOptionGroup.getItemOptions()) != null && (listFilterAvailableItemOption = filterAvailableItemOption(itemOptions, lv2ItemOptionGroup, availability)) != null) {
            Iterator<T> it = listFilterAvailableItemOption.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ItemOptionList) next).getItemOptionId(), lv2ItemOptionGroup.getItemOptionGroupDetail().getDefault()));
            ItemOptionList itemOptionList = (ItemOptionList) next;
            if (itemOptionList != null) {
                return itemOptionList.getItemOptionId();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:112:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:114:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:115:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:118:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:119:0x03be  */
    public final List<OptionPickerComposeDisplayModel> getNormalProductOptionItemDisplayModelList(AvailabilityData availability, HKDLProductCatalog product, Context context, BasketItemWithItemOptionGroupEntity databaseSelectionRecord, Integer decimalPlace) {
        Iterator it;
        int i;
        ArrayList arrayList;
        List<ItemOptionGroup> listSortedWith;
        List<ItemOptionGroup> listFilterAvailableGroup;
        Iterator it2;
        OptionPickerComposeDisplayModel optionPickerComposeDisplayModel;
        String lowerCase;
        boolean z;
        boolean zAreEqual;
        String str;
        Integer numValueOf;
        Integer num;
        String str2;
        Integer numValueOf2;
        Integer num2;
        List<ItemOptionList> listFilterAvailableItemOption;
        Object next;
        ItemOptionEntity itemOptionEntity;
        List<ItemOptionEntity> itemOptions;
        Object next2;
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(context, "context");
        if (availability == null) {
            return CollectionsKt.emptyList();
        }
        List listSortedWith2 = CollectionsKt.sortedWith(product.getItems(), new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase$getNormalProductOptionItemDisplayModelList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((Item) t).getDisplayOrder()), Integer.valueOf(((Item) t2).getDisplayOrder()));
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listSortedWith2) {
            List<ItemOptionGroup> itemOptionGroups = ((Item) obj).getItemOptionGroups();
            if (!(itemOptionGroups == null || itemOptionGroups.isEmpty())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        int i2 = 0;
        while (it3.hasNext()) {
            Object next3 = it3.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<ItemOptionGroup> itemOptionGroups2 = ((Item) next3).getItemOptionGroups();
            if (itemOptionGroups2 == null || (listSortedWith = CollectionsKt.sortedWith(itemOptionGroups2, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase$getNormalProductOptionItemDisplayModelList$lambda$2$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((ItemOptionGroup) t).getDisplayOrder()), Integer.valueOf(((ItemOptionGroup) t2).getDisplayOrder()));
                }
            })) == null || (listFilterAvailableGroup = filterAvailableGroup(listSortedWith, availability)) == null) {
                it = it3;
                i = i3;
                arrayList = null;
            } else {
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = listFilterAvailableGroup.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ItemOptionGroup itemOptionGroup = (ItemOptionGroup) next4;
                    int minSelection = itemOptionGroup.getItemOptionGroupDetail().getMinSelection();
                    List<ItemOptionList> listFilterAvailableItemOption2 = filterAvailableItemOption(CollectionsKt.sortedWith(itemOptionGroup.getItemOptions(), new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase$getNormalProductOptionItemDisplayModelList$lambda$2$1$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((ItemOptionList) t).getDisplayOrder()), Integer.valueOf(((ItemOptionList) t2).getDisplayOrder()));
                        }
                    }), itemOptionGroup, availability);
                    boolean z2 = true;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterAvailableItemOption2, 10));
                    Iterator it5 = listFilterAvailableItemOption2.iterator();
                    int i6 = 0;
                    while (true) {
                        it2 = it3;
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next5 = it5.next();
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ItemOptionList itemOptionList = (ItemOptionList) next5;
                        List<ItemOptionGroup> itemOptionGroups3 = itemOptionList.getItemOptionGroups();
                        ItemOptionGroup itemOptionGroup2 = itemOptionGroups3 != null ? (ItemOptionGroup) CollectionsKt.firstOrNull(itemOptionGroups3) : null;
                        List<ItemOptionList> itemOptions2 = itemOptionGroup2 != null ? itemOptionGroup2.getItemOptions() : null;
                        boolean zB = m.b(itemOptionList.getItemOptionDetail().getPromotionTag());
                        int i8 = i6;
                        String promotionTag = itemOptionList.getItemOptionDetail().getPromotionTag();
                        Iterator it6 = it4;
                        if (promotionTag != null) {
                            lowerCase = promotionTag.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        } else {
                            lowerCase = null;
                        }
                        StringBuilder sb = new StringBuilder();
                        int i9 = i3;
                        sb.append("page_item_option.label.");
                        sb.append(lowerCase);
                        sb.append(".text");
                        String string = sb.toString();
                        String strLocalize = ViewKt.localize(context, string);
                        String str3 = !Intrinsics.areEqual(strLocalize, string) ? strLocalize : null;
                        boolean z3 = (zB && m.b(strLocalize)) ? z2 : false;
                        String itemOptionId = itemOptionList.getItemOptionId();
                        String str4 = str3;
                        boolean z4 = !Intrinsics.areEqual(product.getAvailableForSale(), Boolean.FALSE);
                        if (databaseSelectionRecord != null) {
                            Iterator it7 = databaseSelectionRecord.getItemOptionGroups().iterator();
                            while (true) {
                                if (!it7.hasNext()) {
                                    z = z3;
                                    next = null;
                                    break;
                                }
                                next = it7.next();
                                Iterator it8 = it7;
                                z = z3;
                                if (Intrinsics.areEqual(((ItemOptionGroupEntityWithItemOptionEntity) next).getItemOptionGroup().getParentItemOptionGroupId(), itemOptionGroup.getItemOptionGroupId())) {
                                    break;
                                }
                                z3 = z;
                                it7 = it8;
                            }
                            ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity = (ItemOptionGroupEntityWithItemOptionEntity) next;
                            if (itemOptionGroupEntityWithItemOptionEntity == null || (itemOptions = itemOptionGroupEntityWithItemOptionEntity.getItemOptions()) == null) {
                                itemOptionEntity = null;
                            } else {
                                Iterator it9 = itemOptions.iterator();
                                while (true) {
                                    if (!it9.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it9.next();
                                    Iterator it10 = it9;
                                    if (Intrinsics.areEqual(((ItemOptionEntity) next2).getItemOptionId(), itemOptionList.getItemOptionId())) {
                                        break;
                                    }
                                    it9 = it10;
                                }
                                itemOptionEntity = (ItemOptionEntity) next2;
                            }
                            zAreEqual = itemOptionEntity != null ? z2 : false;
                        } else {
                            z = z3;
                            zAreEqual = Intrinsics.areEqual(itemOptionGroup.getItemOptionGroupDetail().getDefault(), itemOptionList.getItemOptionId());
                        }
                        boolean z5 = zAreEqual;
                        String itemOptionName = itemOptionList.getItemOptionName();
                        j.a aVar = j.b;
                        int iF = aVar.f();
                        if (itemOptionList.getUnitPriceAdjustment() > 0.0d) {
                            str = "+" + ViewKt.localize(context, "page_detail.label.hkd.text") + CoreXKt.toHKD(itemOptionList.getUnitPriceAdjustment(), Integer.valueOf(decimalPlace != null ? decimalPlace.intValue() : 2));
                        } else {
                            str = null;
                        }
                        int iF2 = aVar.f();
                        if (itemOptions2 != null && (listFilterAvailableItemOption = filterAvailableItemOption(itemOptions2, itemOptionGroup2, availability)) != null) {
                            String strLocalize2 = (listFilterAvailableItemOption.isEmpty() ^ true) == z2 ? ViewKt.localize(context, "page_item_detail.btn.customize.text") : null;
                            int i10 = R.color.hyperion_blue_actionable;
                            String itemOptionThumbnailUrl = itemOptionList.getItemOptionThumbnailUrl();
                            OptionPickerItemAccessibility optionPickerItemAccessibility = new OptionPickerItemAccessibility(ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_IMG_OPTION, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_LBL_NAME, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_LBL_AMOUNT, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_BTN_CUSTOMIZED, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_FEATURE_TAG, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_TICK, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})));
                            numValueOf = Integer.valueOf(com.disney.hkdluilib.R.drawable.featured);
                            if (z) {
                                num = numValueOf;
                            } else {
                                num = null;
                            }
                            if (z) {
                                str2 = str4;
                            } else {
                                str2 = null;
                            }
                            numValueOf2 = Integer.valueOf(com.disney.hkdluilib.R.array.featured_colors);
                            if (z) {
                                num2 = numValueOf2;
                            } else {
                                num2 = null;
                            }
                            arrayList5.add(new OptionPickerItemDisplayModel(itemOptionId, z5, itemOptionName, iF, BitmapDescriptorFactory.HUE_RED, str, iF2, (Integer) null, (Integer) null, strLocalize2, Integer.valueOf(i10), itemOptionThumbnailUrl, optionPickerItemAccessibility, 0, 0, num, str2, num2, 0, 0, z4, 811408, (DefaultConstructorMarker) null));
                            i4 = i4;
                            i6 = i7;
                            it5 = it5;
                            itemOptionGroup = itemOptionGroup;
                            it3 = it2;
                            i2 = i2;
                            it4 = it6;
                            i3 = i9;
                            z2 = true;
                        }
                        int i11 = R.color.hyperion_blue_actionable;
                        String itemOptionThumbnailUrl2 = itemOptionList.getItemOptionThumbnailUrl();
                        OptionPickerItemAccessibility optionPickerItemAccessibility2 = new OptionPickerItemAccessibility(ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_IMG_OPTION, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_LBL_NAME, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_LBL_AMOUNT, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_BTN_CUSTOMIZED, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_FEATURE_TAG, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_TICK, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i2)), TuplesKt.to("{# of option group}", String.valueOf(i4)), TuplesKt.to("{# of option item}", String.valueOf(i8))})));
                        numValueOf = Integer.valueOf(com.disney.hkdluilib.R.drawable.featured);
                        if (z) {
                            num = numValueOf;
                        } else {
                            num = null;
                        }
                        if (z) {
                            str2 = str4;
                        } else {
                            str2 = null;
                        }
                        numValueOf2 = Integer.valueOf(com.disney.hkdluilib.R.array.featured_colors);
                        if (z) {
                            num2 = numValueOf2;
                        } else {
                            num2 = null;
                        }
                        arrayList5.add(new OptionPickerItemDisplayModel(itemOptionId, z5, itemOptionName, iF, BitmapDescriptorFactory.HUE_RED, str, iF2, (Integer) null, (Integer) null, strLocalize2, Integer.valueOf(i11), itemOptionThumbnailUrl2, optionPickerItemAccessibility2, 0, 0, num, str2, num2, 0, 0, z4, 811408, (DefaultConstructorMarker) null));
                        i4 = i4;
                        i6 = i7;
                        it5 = it5;
                        itemOptionGroup = itemOptionGroup;
                        it3 = it2;
                        i2 = i2;
                        it4 = it6;
                        i3 = i9;
                        z2 = true;
                    }
                    int i12 = i2;
                    Iterator it11 = it4;
                    int i13 = i3;
                    int i14 = i4;
                    ItemOptionGroup itemOptionGroup3 = itemOptionGroup;
                    if (!arrayList5.isEmpty() || minSelection > 0) {
                        optionPickerComposeDisplayModel = new OptionPickerComposeDisplayModel(itemOptionGroup3.getItemOptionGroupId(), false, 1, ViewKt.localize(context, "page_item_detail.title.no_available_options.text"), itemOptionGroup3.getItemOptionGroupDetail().getMinSelection() > 0 ? "* " + ViewKt.localize(context, "page_detail.label.required.text") : null, ViewKt.localize(context, "page_item_detail.title.select.text") + " " + itemOptionGroup3.getItemOptionGroupName(), 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (String) null, 0L, (d0) null, BitmapDescriptorFactory.HUE_RED, false, arrayList5, new OptionPickerAccessibility(ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i12)), TuplesKt.to("{# of option group}", String.valueOf(i14))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i12)), TuplesKt.to("{# of option group}", String.valueOf(i14))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_LBL_TITLE, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i12)), TuplesKt.to("{# of option group}", String.valueOf(i14))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_LBL_CUSTOMIZED, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i12)), TuplesKt.to("{# of option group}", String.valueOf(i14))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_LBL_MESSAGE, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", String.valueOf(i12)), TuplesKt.to("{# of option group}", String.valueOf(i14))})), AutomationID.GENERAL_CON_REMARK_LBL.getValue(), (String) null, 64, (DefaultConstructorMarker) null), 126912, (DefaultConstructorMarker) null);
                    } else {
                        optionPickerComposeDisplayModel = null;
                    }
                    if (optionPickerComposeDisplayModel != null) {
                        arrayList4.add(optionPickerComposeDisplayModel);
                    }
                    i4 = i5;
                    it3 = it2;
                    i2 = i12;
                    it4 = it11;
                    i3 = i13;
                }
                it = it3;
                i = i3;
                arrayList = arrayList4;
            }
            if (arrayList != null) {
                arrayList3.add(arrayList);
            }
            it3 = it;
            i2 = i;
        }
        return CollectionsKt.flatten(arrayList3);
    }

    public final OptionDialogDisplayModel getOptionDialogDisplayModel(AvailabilityData availability, String pickerId, String optionId, LinkedHashMap<String, LinkedHashMap<String, List<String>>> currentOptionSelectionMap, HKDLProductCatalog product, Context context, Integer decimalPlace) {
        Object next;
        List<ItemOptionGroup> itemOptionGroups;
        ItemOptionGroup itemOptionGroup;
        boolean z;
        String str;
        List<String> list;
        boolean z2;
        Intrinsics.checkNotNullParameter(pickerId, "pickerId");
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        Intrinsics.checkNotNullParameter(currentOptionSelectionMap, "currentOptionSelectionMap");
        Intrinsics.checkNotNullParameter(context, "context");
        if (product == null || availability == null) {
            return null;
        }
        Iterator it = SequencesKt.flattenSequenceOfIterable(SequencesKt.filterNotNull(SequencesKt.map(SequencesKt.map(CollectionsKt.asSequence(product.getItems()), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.f
            public final Object invoke(Object obj) {
                return ProductDetailUseCase.getOptionDialogDisplayModel$lambda$0((Item) obj);
            }
        }), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.g
            public final Object invoke(Object obj) {
                return ProductDetailUseCase.getOptionDialogDisplayModel$lambda$1((List) obj);
            }
        }))).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ItemOptionList) next).getItemOptionId(), optionId));
        ItemOptionList itemOptionList = (ItemOptionList) next;
        if (itemOptionList == null || (itemOptionGroups = itemOptionList.getItemOptionGroups()) == null || (itemOptionGroup = (ItemOptionGroup) CollectionsKt.firstOrNull(itemOptionGroups)) == null) {
            return null;
        }
        String itemOptionGroupName = itemOptionGroup.getItemOptionGroupName();
        String strLocalize = ViewKt.localize(context, "customer.btn.done.text");
        List<ItemOptionGroup> itemOptionGroups2 = itemOptionList.getItemOptionGroups();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(itemOptionGroups2, 10));
        Iterator<T> it2 = itemOptionGroups2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ItemOptionGroup) it2.next()).getItemOptions());
        }
        List<ItemOptionList> listFilterAvailableItemOption = filterAvailableItemOption(CollectionsKt.sortedWith(CollectionsKt.flatten(arrayList), new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase$getOptionDialogDisplayModel$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((ItemOptionList) t).getDisplayOrder()), Integer.valueOf(((ItemOptionList) t2).getDisplayOrder()));
            }
        }), itemOptionGroup, availability);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterAvailableItemOption, 10));
        int i = 0;
        for (Object obj : listFilterAvailableItemOption) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ItemOptionList itemOptionList2 = (ItemOptionList) obj;
            LinkedHashMap<String, List<String>> linkedHashMap = currentOptionSelectionMap.get(pickerId);
            if (linkedHashMap == null || (list = linkedHashMap.get(optionId)) == null) {
                z = false;
            } else {
                List<String> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it3 = list2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (Intrinsics.areEqual((String) it3.next(), itemOptionList2.getItemOptionId())) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                    break;
                }
                z = z2;
            }
            String itemOptionId = itemOptionList2.getItemOptionId();
            String itemOptionName = itemOptionList2.getItemOptionName();
            if (itemOptionList2.getUnitPriceAdjustment() > 0.0d) {
                String strLocalize2 = ViewKt.localize(context, "page_detail.label.hkd.text");
                str = "+" + strLocalize2 + CoreXKt.toHKD(itemOptionList2.getUnitPriceAdjustment(), Integer.valueOf(decimalPlace != null ? decimalPlace.intValue() : 2));
            } else {
                str = null;
            }
            arrayList2.add(new OptionDialogItemDisplayModel(itemOptionId, itemOptionName, str, z, new OptionDialogItemAccessibility((String) null, (String) null, ViewXKt.applyValue(AutomationID.GENERAL_CON_CUSTOMIZE_DETAIL_OPTION_NUM_OF_ITEM, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i)))), ViewXKt.applyValue(AutomationID.GENERAL_CON_CUSTOMIZE_DETAIL_OPTION_NUM_OF_ITEM_AMOUNT, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i)))), 3, (DefaultConstructorMarker) null)));
            itemOptionGroupName = itemOptionGroupName;
            i = i2;
        }
        String str2 = itemOptionGroupName;
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new OptionDialogDisplayModel(true, pickerId, optionId, str2, strLocalize, arrayList2, new OptionDialogAccessibility(AutomationID.GENERAL_CON_CUSTOMIZE_DETAIL_TITLE.getValue(), AutomationID.GENERAL_CON_CUSTOMIZE_DETAIL_DONE_BTN.getValue()));
    }

    public final Object getTimeslotGroupList(String str, Continuation<? super List<ProductTimeslotGroup>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    public final List<OptionPickerComposeDisplayModel> getTimeslotListDisplayModelList(HKDLProductCatalog product, List<ProductTimeslotGroup> timeslotList, BasketItemWithItemOptionGroupEntity databaseSelectionRecord, Context context) {
        String name;
        String str;
        OptionPickerItemDisplayModel optionPickerItemDisplayModel;
        BasketItemEntity basketItem;
        Object next;
        HKDLProductCatalog hKDLProductCatalog = product;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(hKDLProductCatalog, "product");
        Intrinsics.checkNotNullParameter(timeslotList, "timeslotList");
        Intrinsics.checkNotNullParameter(context2, "context");
        Sequence sequenceFilter = SequencesKt.filter(SequencesKt.flattenSequenceOfIterable(SequencesKt.map(SequencesKt.sortedWith(CollectionsKt.asSequence(hKDLProductCatalog.getItems()), new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase$getTimeslotListDisplayModelList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((Item) t).getDisplayOrder()), Integer.valueOf(((Item) t2).getDisplayOrder()));
            }
        }), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.c
            public final Object invoke(Object obj) {
                return ProductDetailUseCase.getTimeslotListDisplayModelList$lambda$1((Item) obj);
            }
        })), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ProductDetailUseCase.getTimeslotListDisplayModelList$lambda$2((POIInfo) obj));
            }
        });
        List list = SequencesKt.toList(SequencesKt.map(sequenceFilter, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.e
            public final Object invoke(Object obj) {
                return ProductDetailUseCase.getTimeslotListDisplayModelList$lambda$3((POIInfo) obj);
            }
        }));
        String str2 = (String) CollectionsKt.firstOrNull(list);
        String str3 = C4Constants.LogDomain.DEFAULT;
        if (str2 != null) {
            Iterator it = sequenceFilter.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((POIInfo) next).getPoiCode(), str2));
            POIInfo pOIInfo = (POIInfo) next;
            String facilityId = pOIInfo != null ? pOIInfo.getFacilityId() : null;
            if (facilityId == null) {
                facilityId = C4Constants.LogDomain.DEFAULT;
            }
            if (!StringsKt.isBlank(facilityId)) {
                Facility facilityFindWithId = CommerceXKt.asCommerceComponent(context2).getFacilityRepository().findWithId(facilityId);
                if (facilityFindWithId != null) {
                    name = facilityFindWithId.getName();
                } else {
                    name = null;
                }
            } else if (pOIInfo != null) {
                name = pOIInfo.getName();
            } else {
                name = null;
            }
        } else {
            POIInfo pOIInfo2 = (POIInfo) SequencesKt.firstOrNull(sequenceFilter);
            if (pOIInfo2 != null) {
                name = pOIInfo2.getName();
            } else {
                name = null;
            }
        }
        String strLocalize = ViewKt.localize(context2, "page_item_detail.title.select.text");
        String strLocalize2 = ViewKt.localize(context2, "page_item_detail.title.select_timeslot.text");
        String str4 = "{# of option group}";
        if (timeslotList.isEmpty()) {
            String str5 = "* " + ViewKt.localize(context2, "page_detail.label.required.text");
            return CollectionsKt.listOf(new OptionPickerComposeDisplayModel(C4Constants.LogDomain.DEFAULT, false, 0, ViewKt.localize(context2, "page_item_detail.title.no_available_options.text"), str5, m.b(name) ? "*" + strLocalize + " " + ((Object) name) + " " + strLocalize2 : "*" + strLocalize + " " + strLocalize2, 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (String) null, 0L, (d0) null, BitmapDescriptorFactory.HUE_RED, false, CollectionsKt.emptyList(), new OptionPickerAccessibility((String) null, (String) null, ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_LBL_TITLE, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to("{# of option group}", "0")})), (String) null, ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_LBL_MESSAGE, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to("{# of option group}", "0")})), AutomationID.GENERAL_CON_REMARK_LBL.getValue(), (String) null, 75, (DefaultConstructorMarker) null), 131012, (DefaultConstructorMarker) null));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = timeslotList.iterator();
        while (it2.hasNext()) {
            String str6 = str3;
            Object next2 = it2.next();
            ProductTimeslotGroup productTimeslotGroup = (ProductTimeslotGroup) next2;
            Iterator it3 = it2;
            List list2 = list;
            String str7 = str4;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    Iterator it5 = it4;
                    if (Intrinsics.areEqual((String) it4.next(), productTimeslotGroup.getPoiCode())) {
                        arrayList.add(next2);
                        break;
                    }
                    it4 = it5;
                }
            }
            it2 = it3;
            str3 = str6;
            str4 = str7;
        }
        String str8 = str3;
        String str9 = str4;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it6 = arrayList.iterator();
        int i = 0;
        while (it6.hasNext()) {
            Object next3 = it6.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ProductTimeslotGroup productTimeslotGroup2 = (ProductTimeslotGroup) next3;
            String poiCode = productTimeslotGroup2.getPoiCode();
            Iterator it7 = it6;
            String str10 = "* " + ViewKt.localize(context2, "page_detail.label.required.text");
            String strLocalize3 = ViewKt.localize(context2, "page_item_detail.title.no_available_options.text");
            String str11 = m.b(name) ? "*" + strLocalize + " " + ((Object) name) + " " + strLocalize2 : "*" + strLocalize + " " + strLocalize2;
            List<ProductTimeslot> timeslotList2 = productTimeslotGroup2.getTimeslotList();
            ArrayList arrayList3 = new ArrayList();
            int i3 = 0;
            for (Iterator it8 = timeslotList2.iterator(); it8.hasNext(); it8 = it8) {
                Object next4 = it8.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ProductTimeslot productTimeslot = (ProductTimeslot) next4;
                if (productTimeslot.getFrom() == null) {
                    str = str9;
                    optionPickerItemDisplayModel = null;
                } else {
                    String timeslotDisplayText = getTimeslotDisplayText(hKDLProductCatalog, productTimeslot.getFrom(), productTimeslot.getTo());
                    str = str9;
                    optionPickerItemDisplayModel = new OptionPickerItemDisplayModel(productTimeslot.getId(), Intrinsics.areEqual((databaseSelectionRecord == null || (basketItem = databaseSelectionRecord.getBasketItem()) == null) ? null : String.valueOf(basketItem.getEventID()), productTimeslot.getId()), timeslotDisplayText == null ? str8 : timeslotDisplayText, 0, BitmapDescriptorFactory.HUE_RED, (String) null, 0, (Integer) null, (Integer) null, (String) null, (Integer) null, (Object) null, new OptionPickerItemAccessibility(ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to(str, String.valueOf(i)), TuplesKt.to("{# of option item}", String.valueOf(i3))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_IMG_OPTION, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to(str, String.valueOf(i)), TuplesKt.to("{# of option item}", String.valueOf(i3))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_LBL_NAME, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to(str, String.valueOf(i)), TuplesKt.to("{# of option item}", String.valueOf(i3))})), (String) null, ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM_NUM_OF_OPTION_ITEM_BTN_CUSTOMIZED, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to(str, String.valueOf(i)), TuplesKt.to("{# of option item}", String.valueOf(i3))})), (String) null, AutomationID.GENERAL_CON_TICK_ICON.getValue(), 40, (DefaultConstructorMarker) null), 0, 0, (Integer) null, (CharSequence) null, (Integer) null, 0, 0, false, 2093048, (DefaultConstructorMarker) null);
                }
                if (optionPickerItemDisplayModel != null) {
                    arrayList3.add(optionPickerItemDisplayModel);
                }
                hKDLProductCatalog = product;
                strLocalize = strLocalize;
                i3 = i4;
                name = name;
                strLocalize2 = strLocalize2;
                str9 = str;
            }
            String str12 = str9;
            arrayList2.add(new OptionPickerComposeDisplayModel(poiCode, false, 0, strLocalize3, str10, str11, 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (String) null, 0L, (d0) null, BitmapDescriptorFactory.HUE_RED, false, arrayList3, new OptionPickerAccessibility(ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to(str12, String.valueOf(i))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_CON_OPTION_ITEM, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to(str12, String.valueOf(i))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_LBL_TITLE, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to(str12, String.valueOf(i))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ITEM_NUM_OF_ITEM_CON_OPTION_GROUP_NUM_OF_OPTION_GROUP_LBL_CUSTOMIZED, MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of item}", "0"), TuplesKt.to(str12, String.valueOf(i))})), (String) null, AutomationID.GENERAL_CON_REMARK_LBL.getValue(), (String) null, 80, (DefaultConstructorMarker) null), 131012, (DefaultConstructorMarker) null));
            hKDLProductCatalog = product;
            context2 = context;
            i = i2;
            name = name;
            str9 = str12;
            it6 = it7;
        }
        return arrayList2;
    }
}
