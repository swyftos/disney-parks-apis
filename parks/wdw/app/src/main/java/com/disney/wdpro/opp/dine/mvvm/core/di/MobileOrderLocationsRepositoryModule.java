package com.disney.wdpro.opp.dine.mvvm.core.di;

import com.disney.wdpro.facilityui.manager.g0;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtilsImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapperImpl;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilderImpl;
import com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderArrivalWindowsRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderFiltersRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderLocationsRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.GetAvailabilityApi;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.GetAvailabilityApiImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderLocationsRepository;
import com.disney.wdpro.opp.dine.restaurant.utils.ResourceWrapper;
import com.disney.wdpro.opp.dine.restaurant.utils.ResourceWrapperImpl;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import oq.a;
import oq.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0019H'¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001dH'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020!H'¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020%H'¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020)H'¢\u0006\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/di/MobileOrderLocationsRepositoryModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapperImpl;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "provideHomeListResourceWrapper", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapperImpl;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderFiltersRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "provideMobileOrderFiltersRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderFiltersRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderLocationsRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderLocationsRepository;", "provideMobileOrderLocationsRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderLocationsRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderLocationsRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderArrivalWindowsRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "provideMobileOrderArrivalWindowsRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderArrivalWindowsRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtilsImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", "provideHomeScreenUtils", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtilsImpl;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", "Lcom/disney/wdpro/opp/dine/restaurant/utils/ResourceWrapperImpl;", "Lcom/disney/wdpro/opp/dine/restaurant/utils/ResourceWrapper;", "providesResourceWrapper", "(Lcom/disney/wdpro/opp/dine/restaurant/utils/ResourceWrapperImpl;)Lcom/disney/wdpro/opp/dine/restaurant/utils/ResourceWrapper;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/GetAvailabilityApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/GetAvailabilityApi;", "provideGetAvailabilityApi", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/GetAvailabilityApiImpl;)Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/GetAvailabilityApi;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilderImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "provideUrlBuilder", "(Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilderImpl;)Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "Lcom/disney/wdpro/facilityui/manager/g0;", "Lcom/disney/wdpro/facilityui/manager/p;", "provideSynchronousFacilityUIManager", "(Lcom/disney/wdpro/facilityui/manager/g0;)Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;", "provideHomeListEventRecorder", "(Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorderImpl;)Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MobileOrderLocationsRepositoryModule {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String MO_DISPATCHER_PROVIDER = "MO_DISPATCHER_PROVIDER";

    @NotNull
    public static final String SYNCHRONOUS_FACILITY_UI_MANAGER_NAME = "SYNCHRONOUS_FACILITY_UI_MANAGER_NAME";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/di/MobileOrderLocationsRepositoryModule$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Loq/b;", "provideDispatcherProvider", "()Loq/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, MobileOrderLocationsRepositoryModule.SYNCHRONOUS_FACILITY_UI_MANAGER_NAME, "Ljava/lang/String;", MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER)
        @NotNull
        @Singleton
        public final b provideDispatcherProvider() {
            return new a();
        }

        private Companion() {
        }
    }

    @JvmStatic
    @Named(MO_DISPATCHER_PROVIDER)
    @NotNull
    @Singleton
    public static final b provideDispatcherProvider() {
        return INSTANCE.provideDispatcherProvider();
    }

    @NotNull
    public abstract GetAvailabilityApi provideGetAvailabilityApi(@NotNull GetAvailabilityApiImpl impl);

    @NotNull
    public abstract MobileOrderHomeListEventRecorder provideHomeListEventRecorder(@NotNull MobileOrderHomeListEventRecorderImpl impl);

    @NotNull
    public abstract MobileOrderHomeResourceWrapper provideHomeListResourceWrapper(@NotNull MobileOrderHomeResourceWrapperImpl impl);

    @NotNull
    public abstract HomeScreenUtils provideHomeScreenUtils(@NotNull HomeScreenUtilsImpl impl);

    @Singleton
    @NotNull
    public abstract MobileOrderArrivalWindowsRepository provideMobileOrderArrivalWindowsRepository(@NotNull MobileOrderArrivalWindowsRepositoryImpl impl);

    @Singleton
    @NotNull
    public abstract MobileOrderFiltersRepository provideMobileOrderFiltersRepository(@NotNull MobileOrderFiltersRepositoryImpl impl);

    @Singleton
    @NotNull
    public abstract MobileOrderLocationsRepository provideMobileOrderLocationsRepository(@NotNull MobileOrderLocationsRepositoryImpl impl);

    @Named(SYNCHRONOUS_FACILITY_UI_MANAGER_NAME)
    @NotNull
    public abstract p provideSynchronousFacilityUIManager(@NotNull g0 impl);

    @NotNull
    public abstract MooUrlBuilder provideUrlBuilder(@NotNull MooUrlBuilderImpl impl);

    @NotNull
    public abstract ResourceWrapper providesResourceWrapper(@NotNull ResourceWrapperImpl impl);
}
