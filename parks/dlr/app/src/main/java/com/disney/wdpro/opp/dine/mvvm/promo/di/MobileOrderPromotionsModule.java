package com.disney.wdpro.opp.dine.mvvm.promo.di;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepository;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.FetchPromotionsUseCase;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.FetchPromotionsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.MobileOrderPromotionsUseCases;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yp.a;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/di/MobileOrderPromotionsModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lyp/b;", "provideDispatcherProvider", "()Lyp/b;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/repository/MobileOrderPromotionsRepositoryImpl;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/repository/MobileOrderPromotionsRepository;", "providePromotionsRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/repository/MobileOrderPromotionsRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/repository/MobileOrderPromotionsRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCase;", "fetchPromotionsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/MobileOrderPromotionsUseCases;", "provideMobileOrderPromotionsUseCases", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/MobileOrderPromotionsUseCases;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCaseImpl;", "provideFetchPromotionsUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCase;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderPromotionsModule {
    public static final int $stable = 0;

    @NotNull
    public static final String MO_PROMOTIONS_DISPATCHER_PROVIDER = "MO_PROMOTIONS_DISPATCHER_PROVIDER";

    @Named(MO_PROMOTIONS_DISPATCHER_PROVIDER)
    @NotNull
    public final b provideDispatcherProvider() {
        return new a();
    }

    @NotNull
    public final FetchPromotionsUseCase provideFetchPromotionsUseCase(@NotNull FetchPromotionsUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderPromotionsUseCases provideMobileOrderPromotionsUseCases(@NotNull FetchPromotionsUseCase fetchPromotionsUseCase) {
        Intrinsics.checkNotNullParameter(fetchPromotionsUseCase, "fetchPromotionsUseCase");
        return new MobileOrderPromotionsUseCases(fetchPromotionsUseCase);
    }

    @NotNull
    public final MobileOrderPromotionsRepository providePromotionsRepository(@NotNull MobileOrderPromotionsRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
