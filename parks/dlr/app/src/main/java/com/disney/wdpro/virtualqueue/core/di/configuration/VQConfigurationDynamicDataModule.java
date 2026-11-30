package com.disney.wdpro.virtualqueue.core.di.configuration;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.MagicAccessCouchbaseDatabase;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQCmsConfigurationDataDAO;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQConfigurationRepository;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQConfigurationRepositoryImpl;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQRawCmsConfiguration;
import com.google.gson.Gson;
import java.util.Locale;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007JQ\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u00050\u0013j\u0002`\u00142\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/configuration/VQConfigurationDynamicDataModule;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQRawCmsConfiguration;", "provideConfigChangeNotifier", "()Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "changeNotifier", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationDynamicData;", "provideConfigDynamicData", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/analytics/o;Lcom/google/gson/Gson;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationRepositoryImpl;", "impl", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationRepository;", "provideConfigRepository", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationRepositoryImpl;)Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationRepository;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VQConfigurationDynamicDataModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration> provideConfigChangeNotifier() {
        return new MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration>(SetsKt.emptySet()) { // from class: com.disney.wdpro.virtualqueue.core.di.configuration.VQConfigurationDynamicDataModule.provideConfigChangeNotifier.1
        };
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicData<VQRawCmsConfiguration> provideConfigDynamicData(@Named("finderDB") @NotNull w database, @NotNull MAParkAppConfiguration parkAppConfiguration, @NotNull o crashHelper, @NotNull Gson gson, @NotNull a disneyLocale, @NotNull MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration> changeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
        Intrinsics.checkNotNullParameter(changeNotifier, "changeNotifier");
        String str = parkAppConfiguration.isDLR() ? VirtualQueueConstants.MA_CONFIG_CHANNEL_PREFIX_DLR : VirtualQueueConstants.MA_CONFIG_CHANNEL_PREFIX_WDW;
        String string = disneyLocale.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new VQCmsConfigurationDataDAO(new MagicAccessCouchbaseDatabase(database), crashHelper, gson, str + "." + lowerCase + ".orion-config", changeNotifier);
    }

    @Singleton
    @NotNull
    public final VQConfigurationRepository provideConfigRepository(@NotNull VQConfigurationRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
