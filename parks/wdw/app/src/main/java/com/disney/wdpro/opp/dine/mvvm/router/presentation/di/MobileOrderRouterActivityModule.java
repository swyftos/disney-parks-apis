package com.disney.wdpro.opp.dine.mvvm.router.presentation.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.router.data.api.GetOrdersApi;
import com.disney.wdpro.opp.dine.mvvm.router.data.api.GetOrdersApiImpl;
import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.MobileOrderRouterRepository;
import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.MobileOrderRouterRepositoryImpl;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oq.a;
import oq.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/di/MobileOrderRouterActivityModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Loq/b;", "provideDispatcherProvider", "()Loq/b;", "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepositoryImpl;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepository;", "provideMobileOrderRouterRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/GetOrdersApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/GetOrdersApi;", "provideOrdersApi", "(Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/GetOrdersApiImpl;)Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/GetOrdersApi;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderRouterActivityModule {
    public static final int $stable = 0;

    @NotNull
    public static final String MO_ROUTER_DISPATCHER_PROVIDER = "MO_ROUTER_DISPATCHER_PROVIDER";

    @Named(MO_ROUTER_DISPATCHER_PROVIDER)
    @NotNull
    public final b provideDispatcherProvider() {
        return new a();
    }

    @NotNull
    public final MobileOrderRouterRepository provideMobileOrderRouterRepository(@NotNull MobileOrderRouterRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final GetOrdersApi provideOrdersApi(@NotNull GetOrdersApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
