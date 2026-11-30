package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApi;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.entity.InventoryItem;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.entity.InventoryResponse;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.entity.InventoryCheckProductIds;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.BiConsumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\nH\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0006\u0010!\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;", "api", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi;", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi;Lcom/disney/wdpro/opp/dine/common/OppSession;)V", "productsWithId", "Ljava/util/HashMap;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/entity/InventoryCheckProductIds;", "Lkotlin/collections/HashMap;", "getProductsWithId", "()Ljava/util/HashMap;", "getCartItemsInventoryState", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository$CartItemsInventoryStateEvent;", "needToDisplayAllUnavailableDialog", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isInventoryCheckEnabled", "getCartEntryIdsFromItemVnId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemVnId", "getNumberOfProducts", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setRefreshInventory", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCartSize", "getCartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "uuid", "getFacilityId", "getCartEntryIdsForModifier", "modifierId", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInventoryCheckRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InventoryCheckRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1869#2,2:92\n1193#2,2:94\n1267#2,4:96\n774#2:100\n865#2,2:101\n1563#2:103\n1634#2,3:104\n1669#2,8:107\n774#2:115\n865#2,2:116\n1563#2:118\n1634#2,3:119\n*S KotlinDebug\n*F\n+ 1 InventoryCheckRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepositoryImpl\n*L\n25#1:92,2\n40#1:94,2\n40#1:96,4\n60#1:100\n60#1:101,2\n60#1:103\n60#1:104,3\n64#1:107,8\n84#1:115\n84#1:116,2\n85#1:118\n85#1:119,3\n*E\n"})
public final class InventoryCheckRepositoryImpl implements InventoryCheckRepository {

    @NotNull
    private static final String AVAILABLE_STATE = "available";

    @NotNull
    private final InventoryCheckApi api;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final HashMap<String, InventoryCheckProductIds> productsWithId;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepositoryImpl$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "AVAILABLE_STATE", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public InventoryCheckRepositoryImpl(@NotNull InventoryCheckApi inventoryCheckApi, @NotNull OppSession oppSession) {
        Intrinsics.checkNotNullParameter(inventoryCheckApi, "api");
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        this.api = inventoryCheckApi;
        this.oppSession = oppSession;
        this.productsWithId = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCartItemsInventoryState$lambda$0$0(ArrayList arrayList, String str, CartEntryModifier cartEntryModifier) {
        arrayList.add(str);
        MenuProduct product = cartEntryModifier.getProduct();
        String id = product != null ? product.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        arrayList.add(id);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    @Nullable
    public CartEntry getCartEntry(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.oppSession.getCart().getCartEntry(uuid);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    @NotNull
    public List<String> getCartEntryIdsForModifier(@NotNull String modifierId) {
        Intrinsics.checkNotNullParameter(modifierId, "modifierId");
        Collection<InventoryCheckProductIds> collectionValues = this.productsWithId.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((InventoryCheckProductIds) obj).getModifiersVnUuid().contains(modifierId)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((InventoryCheckProductIds) it.next()).getCartEntryId());
        }
        return arrayList2;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    @NotNull
    public List<String> getCartEntryIdsFromItemVnId(@NotNull String itemVnId) {
        Intrinsics.checkNotNullParameter(itemVnId, "itemVnId");
        Collection cartEntryList = this.oppSession.getCart().getCartEntryList();
        Intrinsics.checkNotNullExpressionValue(cartEntryList, "getCartEntryList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : cartEntryList) {
            if (Intrinsics.areEqual(((CartEntry) obj).getProduct().getId(), itemVnId)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((CartEntry) it.next()).getId());
        }
        return arrayList2;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    @NotNull
    public InventoryCheckRepository.CartItemsInventoryStateEvent getCartItemsInventoryState() {
        this.productsWithId.clear();
        InventoryCheckRepository.CartItemsInventoryStateEvent cartItemsInventoryStateEvent = new InventoryCheckRepository.CartItemsInventoryStateEvent();
        HashSet hashSet = new HashSet();
        Collection<CartEntry> cartEntryList = this.oppSession.getCart().getCartEntryList();
        Intrinsics.checkNotNullExpressionValue(cartEntryList, "getCartEntryList(...)");
        for (CartEntry cartEntry : cartEntryList) {
            final ArrayList arrayList = new ArrayList();
            hashSet.add(cartEntry.getProduct().getId());
            HashMap modifierHashMap = cartEntry.getModifierHashMap();
            final Function2 function2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.a
                public final Object invoke(Object obj, Object obj2) {
                    return InventoryCheckRepositoryImpl.getCartItemsInventoryState$lambda$0$0(arrayList, (String) obj, (CartEntryModifier) obj2);
                }
            };
            modifierHashMap.forEach(new BiConsumer() { // from class: com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.b
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    function2.invoke(obj, obj2);
                }
            });
            hashSet.addAll(arrayList);
            HashMap<String, InventoryCheckProductIds> map = this.productsWithId;
            String id = cartEntry.getId();
            String id2 = cartEntry.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            String id3 = cartEntry.getProduct().getId();
            Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
            map.put(id, new InventoryCheckProductIds(id2, id3, arrayList));
        }
        InventoryCheckApi.InventoryCheckResponseEvent inventoryCheckResponseEventInventoryCheck = this.api.inventoryCheck(CollectionsKt.toList(hashSet));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (!inventoryCheckResponseEventInventoryCheck.isSuccess()) {
            cartItemsInventoryStateEvent.setException(inventoryCheckResponseEventInventoryCheck.getThrowable());
            return cartItemsInventoryStateEvent;
        }
        InventoryResponse inventoryResponse = (InventoryResponse) inventoryCheckResponseEventInventoryCheck.getPayload();
        if (inventoryResponse != null) {
            List<InventoryItem> menuItems = inventoryResponse.getMenuItems();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(menuItems, 10)), 16));
            for (InventoryItem inventoryItem : menuItems) {
                String uuid = inventoryItem.getUuid();
                if (uuid == null) {
                    uuid = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                Pair pair = new Pair(uuid, Boolean.valueOf(Intrinsics.areEqual(inventoryItem.getInventoryState(), AVAILABLE_STATE)));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            objectRef.element = linkedHashMap;
            cartItemsInventoryStateEvent.setResult(linkedHashMap);
        }
        return cartItemsInventoryStateEvent;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    public int getCartSize() {
        return this.oppSession.getCart().getCartEntryList().size();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    @NotNull
    public String getFacilityId() {
        Facility facility = this.oppSession.getFacility();
        String id = facility != null ? facility.getId() : null;
        return id == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : id;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    public int getNumberOfProducts() {
        Collection cartEntryList = this.oppSession.getCart().getCartEntryList();
        Intrinsics.checkNotNullExpressionValue(cartEntryList, "getCartEntryList(...)");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : cartEntryList) {
            if (hashSet.add(((CartEntry) obj).getProduct().getId())) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @NotNull
    public final HashMap<String, InventoryCheckProductIds> getProductsWithId() {
        return this.productsWithId;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    public boolean isInventoryCheckEnabled() {
        return this.oppSession.isInventoryCheckEnabled();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    public boolean needToDisplayAllUnavailableDialog() {
        return this.oppSession.getInventoryCheckAllItemsUnavailableAndReset();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository
    public void setRefreshInventory() {
        this.oppSession.setRefreshMenuInventory();
    }
}
