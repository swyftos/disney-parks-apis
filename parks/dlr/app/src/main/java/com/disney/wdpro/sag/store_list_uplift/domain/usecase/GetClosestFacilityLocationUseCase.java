package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.MMCStore;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.mapper.StoreCardModelMapperKt;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.CurrentStoreSectionModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetClosestFacilityLocationUseCase;", "", "copyProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "<init>", "(Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "invoke", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;", "store", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class GetClosestFacilityLocationUseCase {
    public static final int $stable = 8;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @Inject
    public GetClosestFacilityLocationUseCase(@NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        this.copyProvider = scanAndGoCopyProvider;
    }

    @Nullable
    public final CurrentStoreSectionModel invoke(@Nullable MMCStore store) {
        if (store == null) {
            return null;
        }
        String storeListUpLiftYouAreHereLabel = this.copyProvider.getStoreListUpLiftYouAreHereLabel();
        ScanAndGoCopyProvider scanAndGoCopyProvider = this.copyProvider;
        return new CurrentStoreSectionModel(storeListUpLiftYouAreHereLabel, StoreCardModelMapperKt.toStoreCardModel(store, scanAndGoCopyProvider, scanAndGoCopyProvider.getStoreListUpLiftStoreCardStartScanningCTA()));
    }
}
