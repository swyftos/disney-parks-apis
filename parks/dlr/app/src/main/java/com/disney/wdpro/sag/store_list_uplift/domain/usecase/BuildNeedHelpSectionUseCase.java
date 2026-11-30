package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.PeptasiaIconsKt;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepository;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpAction;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpItemModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpSectionModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildNeedHelpSectionUseCase;", "", "copyProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "repository", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepository;", "<init>", "(Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/StoreListUpliftRepository;)V", "invoke", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class BuildNeedHelpSectionUseCase {
    public static final int $stable = 0;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final StoreListUpliftRepository repository;

    @Inject
    public BuildNeedHelpSectionUseCase(@NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull StoreListUpliftRepository storeListUpliftRepository) {
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(storeListUpliftRepository, "repository");
        this.copyProvider = scanAndGoCopyProvider;
        this.repository = storeListUpliftRepository;
    }

    @NotNull
    public final NeedHelpSectionModel invoke() {
        return new NeedHelpSectionModel(this.copyProvider.getStoreListUpLiftNeedHelpTitle(), CollectionsKt.listOf(new NeedHelpItemModel[]{new NeedHelpItemModel(this.copyProvider.getStoreListUpLiftNeedHelpPurchaseHistoryLabel(), y.n(this.copyProvider.getStoreListUpLiftNeedHelpPurchaseHistoryIcon(), PeptasiaIconsKt.DEFAULT_ICON), NeedHelpAction.PURCHASE_HISTORY, null, 8, null), new NeedHelpItemModel(this.copyProvider.getStoreListUpLiftNeedHelpTutorialLabel(), y.n(this.copyProvider.getStoreListUpLiftNeedHelpTutorialIcon(), PeptasiaIconsKt.DEFAULT_ICON), NeedHelpAction.VIEW_TUTORIAL, null, 8, null), new NeedHelpItemModel(this.copyProvider.getStoreListUpLiftNeedHelpLearnMoreLabel(), y.n(this.copyProvider.getStoreListUpLiftNeedHelpLearnMoreIcon(), PeptasiaIconsKt.DEFAULT_ICON), NeedHelpAction.LEARN_MORE, this.repository.getLearnMoreDeeplink())}));
    }
}
