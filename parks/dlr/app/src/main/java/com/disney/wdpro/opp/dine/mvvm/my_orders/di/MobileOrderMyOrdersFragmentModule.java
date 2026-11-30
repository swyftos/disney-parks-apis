package com.disney.wdpro.opp.dine.mvvm.my_orders.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorderImpl;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository;
import com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.GetJwtUseCase;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.MyOrdersUsesCases;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.ProcessMyOrdersUseCase;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.ProcessMyOrdersUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCaseImpl;
import jp.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0016H\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/di/MobileOrderMyOrdersFragmentModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorderImpl;", "impl", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder;", "provideMobileOrderOrderDetailEventRecorder", "(Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorderImpl;)Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;", "provideVnEventRecorder", "(Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorderImpl;)Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;", "Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;", "Ljp/c;", "provideParkContextService", "(Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;)Ljp/c;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCase;", "provideVnManagerUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCase;", "provideProcessOrdersUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCase;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository;", "provideVnRepository", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/GetJwtUseCase;", "jwtUseCase", "vnManagerUseCase", "processMyOrdersUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/MyOrdersUsesCases;", "provideMyOrdersUsesCases", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/GetJwtUseCase;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCase;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/MyOrdersUsesCases;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderMyOrdersFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final MobileOrderOrderDetailEventRecorder provideMobileOrderOrderDetailEventRecorder(@NotNull MobileOrderOrderDetailEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MyOrdersUsesCases provideMyOrdersUsesCases(@NotNull GetJwtUseCase jwtUseCase, @NotNull VnManagerUseCase vnManagerUseCase, @NotNull ProcessMyOrdersUseCase processMyOrdersUseCase) {
        Intrinsics.checkNotNullParameter(jwtUseCase, "jwtUseCase");
        Intrinsics.checkNotNullParameter(vnManagerUseCase, "vnManagerUseCase");
        Intrinsics.checkNotNullParameter(processMyOrdersUseCase, "processMyOrdersUseCase");
        return new MyOrdersUsesCases(jwtUseCase, vnManagerUseCase, processMyOrdersUseCase);
    }

    @NotNull
    public final c provideParkContextService(@NotNull ParkContextServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ProcessMyOrdersUseCase provideProcessOrdersUseCase(@NotNull ProcessMyOrdersUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderVnEventRecorder provideVnEventRecorder(@NotNull MobileOrderVnEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final VnManagerUseCase provideVnManagerUseCase(@NotNull VnManagerUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final VnRepository provideVnRepository(@NotNull ProxyFactory proxyFactory, @NotNull VnRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Object objCreateProxy = proxyFactory.createProxy(impl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (VnRepository) objCreateProxy;
    }
}
