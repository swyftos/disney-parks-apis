package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.transportation.car_finder_ui.data.configuration.CarLocatorConfiguration;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ConfigurationLocalDataSource;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ConfigurationRepository;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ParkLocalDataSource;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ParkRepository;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingEnvironment;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/md;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/transportation/car_finder_ui/data/configuration/CarLocatorConfiguration;", "a", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/configuration/CarLocatorConfiguration;", "Lcom/disney/wdpro/android/mdx/application/settings/e;", "environment", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingEnvironment;", "b", "(Lcom/disney/wdpro/android/mdx/application/settings/e;)Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingEnvironment;", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDB", "Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ConfigurationRepository;", "d", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ConfigurationRepository;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ParkRepository;", "c", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ParkRepository;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class md {
    @Singleton
    @NotNull
    public final CarLocatorConfiguration a() {
        return new CarLocatorConfiguration.Builder().withDefaultDataFile("assets/wdw_static_data_model.json").build();
    }

    @Singleton
    @NotNull
    public final GuestParkingEnvironment b(@NotNull com.disney.wdpro.android.mdx.application.settings.e environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    @NotNull
    public final ParkRepository c(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        return new ParkLocalDataSource(finderDB, com.disney.wdpro.android.mdx.application.settings.d.RESORT_UI);
    }

    @Singleton
    @NotNull
    public final ConfigurationRepository d(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        return new ConfigurationLocalDataSource(finderDB, com.disney.wdpro.android.mdx.application.settings.d.RESORT_UI);
    }
}
