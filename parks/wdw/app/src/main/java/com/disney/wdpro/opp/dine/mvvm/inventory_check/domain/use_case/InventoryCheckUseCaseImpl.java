package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.entity.InventoryCheckWrapper;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.AllUnavailableCtaCopy;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.ButtonType;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.UnavailableCtaCopy;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0097\u0002J\u001e\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;", "liveConfigurations", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "inventoryCheckRepository", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$InventoryCheckEvent;", "screen", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$Screen;", "buildHalfStackDialogModel", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "unavailableItems", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInventoryCheckUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InventoryCheckUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCaseImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,151:1\n504#2,7:152\n1869#3,2:159\n1563#3:161\n1634#3,3:162\n774#3:165\n865#3,2:166\n*S KotlinDebug\n*F\n+ 1 InventoryCheckUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCaseImpl\n*L\n49#1:152,7\n51#1:159,2\n129#1:161\n129#1:162,3\n131#1:165\n131#1:166,2\n*E\n"})
public final class InventoryCheckUseCaseImpl implements InventoryCheckUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderInventoryCheckEventRecorder eventRecorder;

    @NotNull
    private final InventoryCheckRepository inventoryCheckRepository;

    @NotNull
    private final MobileOrderLiveConfigurations liveConfigurations;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InventoryCheckUseCase.Screen.values().length];
            try {
                iArr[InventoryCheckUseCase.Screen.Cart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InventoryCheckUseCase.Screen.OrderSummary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InventoryCheckUseCase.Screen.PostSubmitRecovery.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public InventoryCheckUseCaseImpl(@NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull InventoryCheckRepository inventoryCheckRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderInventoryCheckEventRecorder mobileOrderInventoryCheckEventRecorder) {
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(inventoryCheckRepository, "inventoryCheckRepository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderInventoryCheckEventRecorder, "eventRecorder");
        this.liveConfigurations = mobileOrderLiveConfigurations;
        this.inventoryCheckRepository = inventoryCheckRepository;
        this.copyProvider = mobileOrderCopyProvider;
        this.eventRecorder = mobileOrderInventoryCheckEventRecorder;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MobileOrderInventoryCheckDialogModel buildHalfStackDialogModel(List<String> unavailableItems, InventoryCheckUseCase.Screen screen) throws NoWhenBranchMatchedException {
        String inventoryCheckUnavailableItemsHeader;
        String inventoryCheckUnavailableItemsBody;
        String inventoryCheckCartContinueCta;
        AllUnavailableCtaCopy allUnavailableCtaCopy;
        UnavailableCtaCopy unavailableCtaCopy;
        MenuProduct product;
        ButtonType buttonType;
        List listEmptyList = CollectionsKt.emptyList();
        if (unavailableItems.size() == this.inventoryCheckRepository.getCartSize()) {
            inventoryCheckUnavailableItemsHeader = this.copyProvider.getInventoryCheckAllUnavailableHeader();
            inventoryCheckUnavailableItemsBody = this.copyProvider.getInventoryCheckAllUnavailableBody();
            unavailableCtaCopy = null;
            allUnavailableCtaCopy = new AllUnavailableCtaCopy(this.copyProvider.getInventoryCheckAllUnavailableCta(), this.copyProvider.getInventoryCheckAllUnavailableCtaAccessibility());
        } else {
            inventoryCheckUnavailableItemsHeader = this.copyProvider.getInventoryCheckUnavailableItemsHeader();
            inventoryCheckUnavailableItemsBody = this.copyProvider.getInventoryCheckUnavailableItemsBody();
            int i = WhenMappings.$EnumSwitchMapping$0[screen.ordinal()];
            if (i == 1) {
                inventoryCheckCartContinueCta = this.copyProvider.getInventoryCheckCartContinueCta();
            } else {
                if (i != 2 && i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                inventoryCheckCartContinueCta = this.copyProvider.getInventoryCheckReviewContinueCta();
            }
            UnavailableCtaCopy unavailableCtaCopy2 = new UnavailableCtaCopy(inventoryCheckCartContinueCta, this.copyProvider.getInventoryCheckGoBackCta(), inventoryCheckCartContinueCta, this.copyProvider.getInventoryCheckGoBackCta());
            List<String> list = unavailableItems;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                CartEntry cartEntry = this.inventoryCheckRepository.getCartEntry((String) it.next());
                String name = (cartEntry == null || (product = cartEntry.getProduct()) == null) ? null : product.getName();
                if (name == null) {
                    name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                arrayList.add(name);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            listEmptyList = CollectionsKt.distinct(arrayList2);
            allUnavailableCtaCopy = null;
            unavailableCtaCopy = unavailableCtaCopy2;
        }
        List list2 = listEmptyList;
        String str = inventoryCheckUnavailableItemsHeader;
        String str2 = inventoryCheckUnavailableItemsBody;
        String inventoryCheckBulletChar = this.copyProvider.getInventoryCheckBulletChar();
        int i2 = WhenMappings.$EnumSwitchMapping$0[screen.ordinal()];
        if (i2 == 1) {
            buttonType = ButtonType.Primary;
        } else {
            if (i2 != 2 && i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            buttonType = ButtonType.Transactional;
        }
        return new MobileOrderInventoryCheckDialogModel(true, str2, str, allUnavailableCtaCopy, unavailableCtaCopy, inventoryCheckBulletChar, buttonType, list2, unavailableItems.size(), screen);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase
    @UIEvent
    @NotNull
    public InventoryCheckUseCase.InventoryCheckEvent invoke(@NotNull InventoryCheckUseCase.Screen screen) throws NoWhenBranchMatchedException {
        MobileOrderInventoryCheckEventRecorder.Screen screen2;
        Intrinsics.checkNotNullParameter(screen, "screen");
        MobileOrderInventoryCheckEventRecorder mobileOrderInventoryCheckEventRecorder = this.eventRecorder;
        int i = WhenMappings.$EnumSwitchMapping$0[screen.ordinal()];
        if (i == 1) {
            screen2 = MobileOrderInventoryCheckEventRecorder.Screen.Cart;
        } else if (i == 2) {
            screen2 = MobileOrderInventoryCheckEventRecorder.Screen.OrderSummary;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            screen2 = MobileOrderInventoryCheckEventRecorder.Screen.PostSubmitRecovery;
        }
        mobileOrderInventoryCheckEventRecorder.setScreen(screen2);
        this.eventRecorder.inventoryCheck(new MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Begin(null, null, this.inventoryCheckRepository.getFacilityId(), 3, null));
        InventoryCheckUseCase.InventoryCheckEvent inventoryCheckEvent = new InventoryCheckUseCase.InventoryCheckEvent();
        if (!this.inventoryCheckRepository.isInventoryCheckEnabled() && !this.liveConfigurations.isInventoryCheckEnabled()) {
            this.eventRecorder.inventoryCheck(new MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Success(null, null, this.inventoryCheckRepository.getFacilityId(), 0, null, 27, null));
            inventoryCheckEvent.setResult(new InventoryCheckWrapper(null, null, null, null, 15, null));
            return inventoryCheckEvent;
        }
        InventoryCheckRepository.CartItemsInventoryStateEvent cartItemsInventoryState = this.inventoryCheckRepository.getCartItemsInventoryState();
        if (!cartItemsInventoryState.isSuccess()) {
            this.eventRecorder.inventoryCheck(new MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Failure(null, null, this.inventoryCheckRepository.getFacilityId(), null, cartItemsInventoryState.getThrowable(), 11, null));
            inventoryCheckEvent.setResult(new InventoryCheckWrapper(null, cartItemsInventoryState.getThrowable(), null, null, 13, null));
            return inventoryCheckEvent;
        }
        ArrayList arrayList = new ArrayList();
        Object payload = cartItemsInventoryState.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) payload).entrySet()) {
            if (!((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        List<String> list = CollectionsKt.toList(linkedHashMap.keySet());
        for (String str : list) {
            arrayList.addAll(this.inventoryCheckRepository.getCartEntryIdsFromItemVnId(str));
            arrayList.addAll(this.inventoryCheckRepository.getCartEntryIdsForModifier(str));
        }
        if (arrayList.isEmpty()) {
            inventoryCheckEvent.setResult(new InventoryCheckWrapper(null, null, null, null, 15, null));
        } else {
            this.inventoryCheckRepository.setRefreshInventory();
            inventoryCheckEvent.setResult(new InventoryCheckWrapper(buildHalfStackDialogModel(arrayList, screen), null, arrayList, list, 2, null));
        }
        this.eventRecorder.inventoryCheck(new MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Success(null, null, this.inventoryCheckRepository.getFacilityId(), list.size(), list, 3, null));
        return inventoryCheckEvent;
    }
}
