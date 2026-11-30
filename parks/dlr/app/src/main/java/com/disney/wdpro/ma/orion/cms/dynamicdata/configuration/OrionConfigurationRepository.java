package com.disney.wdpro.ma.orion.cms.dynamicdata.configuration;

import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationRepository;", "T", "", "getConfiguration", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionConfigurationRepository<T> {
    @NotNull
    Result<T> getConfiguration();
}
