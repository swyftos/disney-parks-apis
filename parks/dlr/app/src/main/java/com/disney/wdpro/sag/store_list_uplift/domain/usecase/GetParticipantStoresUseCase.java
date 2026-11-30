package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.MMCStore;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.ParkLocation;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.mapper.StoreCardModelMapperKt;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.model.GetParticipantStoresModel;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.model.ParticipantType;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListExpandableCta;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListHeaderModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreSection;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetParticipantStoresUseCase;", "", "copyProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "<init>", "(Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "invoke", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/GetParticipantStoresModel;", "parks", "", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/ParkLocation;", "participantType", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/ParticipantType;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetParticipantStoresUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetParticipantStoresUseCase.kt\ncom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetParticipantStoresUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1563#2:54\n1634#2,2:55\n1563#2:57\n1634#2,3:58\n1636#2:61\n*S KotlinDebug\n*F\n+ 1 GetParticipantStoresUseCase.kt\ncom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetParticipantStoresUseCase\n*L\n36#1:54\n36#1:55,2\n39#1:57\n39#1:58,3\n36#1:61\n*E\n"})
public final class GetParticipantStoresUseCase {
    public static final int $stable = 8;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ParticipantType.values().length];
            try {
                iArr[ParticipantType.OTHER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ParticipantType.PARTICIPANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public GetParticipantStoresUseCase(@NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        this.copyProvider = scanAndGoCopyProvider;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final GetParticipantStoresModel invoke(@NotNull List<ParkLocation> parks, @NotNull ParticipantType participantType) throws NoWhenBranchMatchedException {
        String storeListUpLiftOtherParticipantStoresTitle;
        Intrinsics.checkNotNullParameter(parks, "parks");
        Intrinsics.checkNotNullParameter(participantType, "participantType");
        int i = WhenMappings.$EnumSwitchMapping$0[participantType.ordinal()];
        if (i == 1) {
            storeListUpLiftOtherParticipantStoresTitle = this.copyProvider.getStoreListUpLiftOtherParticipantStoresTitle();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            storeListUpLiftOtherParticipantStoresTitle = this.copyProvider.getStoreListUpLiftParticipantStoresTitle();
        }
        StoreListHeaderModel storeListHeaderModel = new StoreListHeaderModel(storeListUpLiftOtherParticipantStoresTitle, this.copyProvider.getStoreListUpLiftParticipantStoresDescription());
        List<ParkLocation> list = parks;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ParkLocation parkLocation : list) {
            String name = parkLocation.getName();
            List<MMCStore> stores = parkLocation.getStores();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(stores, 10));
            Iterator<T> it = stores.iterator();
            while (it.hasNext()) {
                arrayList2.add(StoreCardModelMapperKt.toStoreCardModel$default((MMCStore) it.next(), this.copyProvider, null, 2, null));
            }
            arrayList.add(new StoreSection(name, arrayList2));
        }
        return new GetParticipantStoresModel(storeListHeaderModel, arrayList, new StoreListExpandableCta(this.copyProvider.getStoreListUpLiftCollapseLocationsTitle(), y.n(this.copyProvider.getStoreListUpLiftCollapseLocationsIcon(), "")), new StoreListExpandableCta(this.copyProvider.getStoreListUpLiftExpandLocationsTitle(), y.n(this.copyProvider.getStoreListUpLiftExpandLocationsIcon(), "")));
    }
}
