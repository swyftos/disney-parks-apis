package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/AnalyticsDataProviderUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/AnalyticsDataProviderUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;", "repository", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;)V", "Lro/x;", "getFinderItem", "()Lro/x;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsDataProviderUseCaseImpl implements AnalyticsDataProviderUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderArrivalWindowErrorRepository repository;

    @Inject
    public AnalyticsDataProviderUseCaseImpl(@NotNull MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowErrorRepository, "repository");
        this.repository = mobileOrderArrivalWindowErrorRepository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.AnalyticsDataProviderUseCase
    @Nullable
    public x getFinderItem() {
        return this.repository.getFinderItem();
    }
}
