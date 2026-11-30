package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase.OlciCopiesDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase.repository.OlciCopiesConfigurationRepository;
import com.disney.wdpro.eservices_ui.resort.configuration.CountdownConfiguration;
import com.disney.wdpro.eservices_ui.resort.couchbase.CountdownDataSource;
import com.disney.wdpro.eservices_ui.resort.couchbase.repository.ConfigurationRepository;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.local.SelfEncodeConfiguration;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingDataSource;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingConfigurationRepository;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/bd;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/eservices_ui/resort/configuration/CountdownConfiguration;", "a", "()Lcom/disney/wdpro/eservices_ui/resort/configuration/CountdownConfiguration;", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDB", "Lcom/disney/wdpro/eservices_ui/resort/couchbase/repository/ConfigurationRepository;", "c", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/eservices_ui/resort/couchbase/repository/ConfigurationRepository;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration;", "b", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingConfigurationRepository;", "e", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingConfigurationRepository;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/repository/OlciCopiesConfigurationRepository;", "d", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/repository/OlciCopiesConfigurationRepository;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class bd {
    @Singleton
    @NotNull
    public final CountdownConfiguration a() {
        return new CountdownConfiguration.Builder().withDefaultDataFile("countdown_config.json").build();
    }

    @Singleton
    @NotNull
    public final SelfEncodeConfiguration b() {
        return new SelfEncodeConfiguration.Builder().withDefaultDataFile("self_encode_config.json").build();
    }

    @Singleton
    @NotNull
    public final ConfigurationRepository c(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        return new CountdownDataSource(finderDB, com.disney.wdpro.android.mdx.application.settings.d.RESORT_UI);
    }

    @Singleton
    @NotNull
    public final OlciCopiesConfigurationRepository d(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        return new OlciCopiesDataSource(finderDB, com.disney.wdpro.android.mdx.application.settings.d.RESORT_UI);
    }

    @Singleton
    @NotNull
    public final SelfEncodingConfigurationRepository e(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        return new SelfEncodingDataSource(finderDB, com.disney.wdpro.android.mdx.application.settings.d.RESORT_UI);
    }
}
