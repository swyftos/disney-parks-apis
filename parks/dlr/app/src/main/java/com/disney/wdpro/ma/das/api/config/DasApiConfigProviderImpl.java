package com.disney.wdpro.ma.das.api.config;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsConfigDocument;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.google.ar.core.ImageMetadata;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001e\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/api/config/DasApiConfigProviderImpl;", "Lcom/disney/wdpro/ma/das/api/config/DasApiConfigProvider;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsConfigDocument;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsConfigDynamicData;", "configDynamicData", "Lcom/disney/wdpro/commons/utils/a;", "versionUtils", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/api/config/DasApiConfig;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getConfig", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/commons/utils/a;", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class DasApiConfigProviderImpl implements DasApiConfigProvider {

    @NotNull
    private final MagicAccessDynamicData<FdsConfigDocument> configDynamicData;

    @NotNull
    private final a versionUtils;

    @Inject
    public DasApiConfigProviderImpl(@NotNull MagicAccessDynamicData<FdsConfigDocument> magicAccessDynamicData, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "configDynamicData");
        Intrinsics.checkNotNullParameter(aVar, "versionUtils");
        this.configDynamicData = magicAccessDynamicData;
        this.versionUtils = aVar;
    }

    @Override // com.disney.wdpro.ma.das.api.config.DasApiConfigProvider
    @NotNull
    public Result<DasApiConfig> getConfig() {
        this.configDynamicData.refreshDocument();
        a aVar = this.versionUtils;
        FdsConfigDocument fdsConfigDocument = (FdsConfigDocument) this.configDynamicData.getDocument();
        return new Result.Success(new DasApiConfig(aVar.b(fdsConfigDocument != null ? fdsConfigDocument.getMinEnabledAppVersion() : null, false)));
    }
}
