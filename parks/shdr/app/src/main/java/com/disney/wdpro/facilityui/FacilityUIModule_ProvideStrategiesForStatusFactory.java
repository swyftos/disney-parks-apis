package com.disney.wdpro.facilityui;

import com.disney.wdpro.facilityui.business.CastCloseStrategy;
import com.disney.wdpro.facilityui.business.ClosedStatusStrategy;
import com.disney.wdpro.facilityui.business.ComingSoonStatusStrategy;
import com.disney.wdpro.facilityui.business.ConventionStatusStrategy;
import com.disney.wdpro.facilityui.business.DefaultFacetStrategy;
import com.disney.wdpro.facilityui.business.DownStatusStrategy;
import com.disney.wdpro.facilityui.business.EventCloseStrategy;
import com.disney.wdpro.facilityui.business.FacilityStatusStrategy;
import com.disney.wdpro.facilityui.business.OperatingStatusStrategy;
import com.disney.wdpro.facilityui.business.OtherCloseStrategy;
import com.disney.wdpro.facilityui.business.RefurbishmentStrategy;
import com.disney.wdpro.facilityui.business.RenewStatusStrategy;
import com.disney.wdpro.facilityui.business.ScheduleCloseStrategy;
import com.disney.wdpro.facilityui.business.SeasonCloseStrategy;
import com.disney.wdpro.facilityui.business.TemporarilyCloseStrategy;
import com.disney.wdpro.facilityui.business.TimesGuideStatusStrategy;
import com.disney.wdpro.facilityui.business.WeatherCloseStrategy;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideStrategiesForStatusFactory implements Factory {
    private final Provider<CastCloseStrategy> castCloseStrategyProvider;
    private final Provider<ClosedStatusStrategy> closedStatusStrategyProvider;
    private final Provider<ComingSoonStatusStrategy> comingSoonStatusStrategyProvider;
    private final Provider<ConventionStatusStrategy> conventionStatusStrategyProvider;
    private final Provider<DefaultFacetStrategy> defaultFacetStrategyProvider;
    private final Provider<DownStatusStrategy> downStatusStrategyProvider;
    private final Provider<EventCloseStrategy> eventCloseStrategyProvider;
    private final FacilityUIModule module;
    private final Provider<OperatingStatusStrategy> operatingStatusStrategyProvider;
    private final Provider<OtherCloseStrategy> otherCloseStrategyProvider;
    private final Provider<RefurbishmentStrategy> refurbishmentStrategyProvider;
    private final Provider<RenewStatusStrategy> renewStatusStrategyProvider;
    private final Provider<ScheduleCloseStrategy> scheduleCloseStrategyProvider;
    private final Provider<SeasonCloseStrategy> seasonCloseStrategyProvider;
    private final Provider<TemporarilyCloseStrategy> temporarilyCloseStrategyProvider;
    private final Provider<TimesGuideStatusStrategy> timesGuideStatusStrategyProvider;
    private final Provider<WeatherCloseStrategy> weatherCloseStrategyProvider;

    public FacilityUIModule_ProvideStrategiesForStatusFactory(FacilityUIModule facilityUIModule, Provider<OperatingStatusStrategy> provider, Provider<RefurbishmentStrategy> provider2, Provider<WeatherCloseStrategy> provider3, Provider<TemporarilyCloseStrategy> provider4, Provider<CastCloseStrategy> provider5, Provider<EventCloseStrategy> provider6, Provider<OtherCloseStrategy> provider7, Provider<ScheduleCloseStrategy> provider8, Provider<SeasonCloseStrategy> provider9, Provider<ClosedStatusStrategy> provider10, Provider<DownStatusStrategy> provider11, Provider<ComingSoonStatusStrategy> provider12, Provider<RenewStatusStrategy> provider13, Provider<TimesGuideStatusStrategy> provider14, Provider<ConventionStatusStrategy> provider15, Provider<DefaultFacetStrategy> provider16) {
        this.module = facilityUIModule;
        this.operatingStatusStrategyProvider = provider;
        this.refurbishmentStrategyProvider = provider2;
        this.weatherCloseStrategyProvider = provider3;
        this.temporarilyCloseStrategyProvider = provider4;
        this.castCloseStrategyProvider = provider5;
        this.eventCloseStrategyProvider = provider6;
        this.otherCloseStrategyProvider = provider7;
        this.scheduleCloseStrategyProvider = provider8;
        this.seasonCloseStrategyProvider = provider9;
        this.closedStatusStrategyProvider = provider10;
        this.downStatusStrategyProvider = provider11;
        this.comingSoonStatusStrategyProvider = provider12;
        this.renewStatusStrategyProvider = provider13;
        this.timesGuideStatusStrategyProvider = provider14;
        this.conventionStatusStrategyProvider = provider15;
        this.defaultFacetStrategyProvider = provider16;
    }

    public static FacilityUIModule_ProvideStrategiesForStatusFactory create(FacilityUIModule facilityUIModule, Provider<OperatingStatusStrategy> provider, Provider<RefurbishmentStrategy> provider2, Provider<WeatherCloseStrategy> provider3, Provider<TemporarilyCloseStrategy> provider4, Provider<CastCloseStrategy> provider5, Provider<EventCloseStrategy> provider6, Provider<OtherCloseStrategy> provider7, Provider<ScheduleCloseStrategy> provider8, Provider<SeasonCloseStrategy> provider9, Provider<ClosedStatusStrategy> provider10, Provider<DownStatusStrategy> provider11, Provider<ComingSoonStatusStrategy> provider12, Provider<RenewStatusStrategy> provider13, Provider<TimesGuideStatusStrategy> provider14, Provider<ConventionStatusStrategy> provider15, Provider<DefaultFacetStrategy> provider16) {
        return new FacilityUIModule_ProvideStrategiesForStatusFactory(facilityUIModule, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16);
    }

    public static List<FacilityStatusStrategy> provideInstance(FacilityUIModule facilityUIModule, Provider<OperatingStatusStrategy> provider, Provider<RefurbishmentStrategy> provider2, Provider<WeatherCloseStrategy> provider3, Provider<TemporarilyCloseStrategy> provider4, Provider<CastCloseStrategy> provider5, Provider<EventCloseStrategy> provider6, Provider<OtherCloseStrategy> provider7, Provider<ScheduleCloseStrategy> provider8, Provider<SeasonCloseStrategy> provider9, Provider<ClosedStatusStrategy> provider10, Provider<DownStatusStrategy> provider11, Provider<ComingSoonStatusStrategy> provider12, Provider<RenewStatusStrategy> provider13, Provider<TimesGuideStatusStrategy> provider14, Provider<ConventionStatusStrategy> provider15, Provider<DefaultFacetStrategy> provider16) {
        return proxyProvideStrategiesForStatus(facilityUIModule, provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get(), provider9.get(), provider10.get(), provider11.get(), provider12.get(), provider13.get(), provider14.get(), provider15.get(), provider16.get());
    }

    public static List<FacilityStatusStrategy> proxyProvideStrategiesForStatus(FacilityUIModule facilityUIModule, OperatingStatusStrategy operatingStatusStrategy, RefurbishmentStrategy refurbishmentStrategy, WeatherCloseStrategy weatherCloseStrategy, TemporarilyCloseStrategy temporarilyCloseStrategy, CastCloseStrategy castCloseStrategy, EventCloseStrategy eventCloseStrategy, OtherCloseStrategy otherCloseStrategy, ScheduleCloseStrategy scheduleCloseStrategy, SeasonCloseStrategy seasonCloseStrategy, ClosedStatusStrategy closedStatusStrategy, DownStatusStrategy downStatusStrategy, ComingSoonStatusStrategy comingSoonStatusStrategy, RenewStatusStrategy renewStatusStrategy, TimesGuideStatusStrategy timesGuideStatusStrategy, ConventionStatusStrategy conventionStatusStrategy, DefaultFacetStrategy defaultFacetStrategy) {
        return (List) Preconditions.checkNotNull(facilityUIModule.provideStrategiesForStatus(operatingStatusStrategy, refurbishmentStrategy, weatherCloseStrategy, temporarilyCloseStrategy, castCloseStrategy, eventCloseStrategy, otherCloseStrategy, scheduleCloseStrategy, seasonCloseStrategy, closedStatusStrategy, downStatusStrategy, comingSoonStatusStrategy, renewStatusStrategy, timesGuideStatusStrategy, conventionStatusStrategy, defaultFacetStrategy), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public List<FacilityStatusStrategy> get() {
        return provideInstance(this.module, this.operatingStatusStrategyProvider, this.refurbishmentStrategyProvider, this.weatherCloseStrategyProvider, this.temporarilyCloseStrategyProvider, this.castCloseStrategyProvider, this.eventCloseStrategyProvider, this.otherCloseStrategyProvider, this.scheduleCloseStrategyProvider, this.seasonCloseStrategyProvider, this.closedStatusStrategyProvider, this.downStatusStrategyProvider, this.comingSoonStatusStrategyProvider, this.renewStatusStrategyProvider, this.timesGuideStatusStrategyProvider, this.conventionStatusStrategyProvider, this.defaultFacetStrategyProvider);
    }
}
