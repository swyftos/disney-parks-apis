package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListToggle;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetHomeListTogglesUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeBaseUseCase;", "remoteCopy", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;)V", "invoke", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderListToggle;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetHomeListTogglesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetHomeListTogglesUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetHomeListTogglesUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1563#2:31\n1634#2,3:32\n*S KotlinDebug\n*F\n+ 1 GetHomeListTogglesUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetHomeListTogglesUseCase\n*L\n21#1:31\n21#1:32,3\n*E\n"})
public final class GetHomeListTogglesUseCase extends MobileOrderHomeBaseUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GetHomeListTogglesUseCase(@NotNull MobileOrderCopyRepository mobileOrderCopyRepository, @NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        super(mobileOrderCopyRepository);
        Intrinsics.checkNotNullParameter(mobileOrderCopyRepository, "remoteCopy");
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        this.filtersRepository = mobileOrderFiltersRepository;
    }

    @NotNull
    public final List<MobileOrderListToggle> invoke() {
        List<MobileOrderFilter> headerToggles = this.filtersRepository.getHeaderToggles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(headerToggles, 10));
        for (MobileOrderFilter mobileOrderFilter : headerToggles) {
            arrayList.add(new MobileOrderListToggle(mobileOrderFilter.getId(), mobileOrderFilter.getName(), mobileOrderFilter.getEnable()));
        }
        return arrayList;
    }
}
