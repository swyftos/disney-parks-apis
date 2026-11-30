package com.disney.wdpro.opp.dine.mvvm.home.data.di;

import com.disney.wdpro.facilityui.datasources.z;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FilterLocationsUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FilterLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.data.map.MobileOrderMapDataSource;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/di/MobileOrderMapDatasourceModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;", "provideFetchHomeLocationsUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;", "provideFilterLocationsUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/map/MobileOrderMapDataSource;", "mobileOrderDataSource", "Lcom/disney/wdpro/facilityui/datasources/z;", "provideMobileOrderDataSource", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/map/MobileOrderMapDataSource;)Lcom/disney/wdpro/facilityui/datasources/z;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MobileOrderMapDatasourceModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public abstract FetchHomeLocationsUseCase provideFetchHomeLocationsUseCase(@NotNull FetchHomeLocationsUseCaseImpl impl);

    @Singleton
    @NotNull
    public abstract FilterLocationsUseCase provideFilterLocationsUseCase(@NotNull FilterLocationsUseCaseImpl impl);

    @NotNull
    public abstract z provideMobileOrderDataSource(@NotNull MobileOrderMapDataSource mobileOrderDataSource);
}
