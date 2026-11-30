package com.disney.wdpro.virtualqueue.couchbase.dto.configuration;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationRepositoryImpl;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationRepository;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQRawCmsConfiguration;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getConfiguration", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VQConfigurationRepositoryImpl implements VQConfigurationRepository {
    public static final int $stable = 8;

    @NotNull
    private final MagicAccessDynamicData<VQRawCmsConfiguration> dynamicData;

    @Inject
    public VQConfigurationRepositoryImpl(@NotNull MagicAccessDynamicData<VQRawCmsConfiguration> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.dynamicData = magicAccessDynamicData;
    }

    @Override // com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQConfigurationRepository
    @Nullable
    public VQRawCmsConfiguration getConfiguration() {
        return (VQRawCmsConfiguration) this.dynamicData.getDocument();
    }
}
