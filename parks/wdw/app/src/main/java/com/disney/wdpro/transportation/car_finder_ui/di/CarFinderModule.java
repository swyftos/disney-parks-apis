package com.disney.wdpro.transportation.car_finder_ui.di;

import android.content.Context;
import androidx.lifecycle.r1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.commons.deeplink.p0;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository;
import com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderActivity;
import com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetCarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetFacility;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetGuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.SaveGuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorAnalyticsUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorNewRelicUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.DecryptionHandler;
import com.disney.wdpro.transportation.car_finder_ui.util.Executor;
import com.disney.wdpro.transportation.car_finder_ui.util.Executors;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderModule;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepository;", "locationRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetFacility;", "getFacility", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetCarFinderModel;", "getCarFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetParkModel;", "getParkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetGuestParkingModel;", "getGuestParkingModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/SaveGuestParkingModel;", "saveGuestParkingModel", "Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils;", "newRelicUtils", "Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorAnalyticsUtils;", "analyticsUtils", "Landroidx/lifecycle/r1;", "provideCarFinderViewModel", "(Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepository;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetFacility;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetCarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetGuestParkingModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/SaveGuestParkingModel;Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils;Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorAnalyticsUtils;)Landroidx/lifecycle/r1;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/deeplink/c0;", "provideCarFinderLinks", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/c0;", "Lcom/disney/wdpro/transportation/car_finder_ui/util/AESDecryptionHandler;", "aesDecryptionHandler", "Lcom/disney/wdpro/transportation/car_finder_ui/util/DecryptionHandler;", "provideDecryptionHandler", "(Lcom/disney/wdpro/transportation/car_finder_ui/util/AESDecryptionHandler;)Lcom/disney/wdpro/transportation/car_finder_ui/util/DecryptionHandler;", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Executor;", "provideExecutor", "()Lcom/disney/wdpro/transportation/car_finder_ui/util/Executor;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class CarFinderModule {
    @Singleton
    @NotNull
    public final c0 provideCarFinderLinks(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b bVar = new b();
        String link = p0.CAR_LOCATOR.getLink();
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(CarFinderActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        bVar.register(link, intentNavigationEntryM);
        return bVar;
    }

    @Named("view_models")
    @NotNull
    public final r1 provideCarFinderViewModel(@NotNull v reachabilityMonitor, @NotNull LocationRepository locationRepository, @NotNull GetFacility getFacility, @NotNull GetCarFinderModel getCarFinderModel, @NotNull GetParkModel getParkModel, @NotNull GetGuestParkingModel getGuestParkingModel, @NotNull SaveGuestParkingModel saveGuestParkingModel, @NotNull CarLocatorNewRelicUtils newRelicUtils, @NotNull CarLocatorAnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(reachabilityMonitor, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(locationRepository, "locationRepository");
        Intrinsics.checkNotNullParameter(getFacility, "getFacility");
        Intrinsics.checkNotNullParameter(getCarFinderModel, "getCarFinderModel");
        Intrinsics.checkNotNullParameter(getParkModel, "getParkModel");
        Intrinsics.checkNotNullParameter(getGuestParkingModel, "getGuestParkingModel");
        Intrinsics.checkNotNullParameter(saveGuestParkingModel, "saveGuestParkingModel");
        Intrinsics.checkNotNullParameter(newRelicUtils, "newRelicUtils");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        return new CarFinderViewModel(reachabilityMonitor, locationRepository, getFacility, getCarFinderModel, getParkModel, getGuestParkingModel, saveGuestParkingModel, newRelicUtils, analyticsUtils);
    }

    @NotNull
    public final DecryptionHandler provideDecryptionHandler(@NotNull AESDecryptionHandler aesDecryptionHandler) {
        Intrinsics.checkNotNullParameter(aesDecryptionHandler, "aesDecryptionHandler");
        return aesDecryptionHandler;
    }

    @NotNull
    public final Executor provideExecutor() {
        return new Executors(null, 1, null);
    }
}
