package com.disney.wdpro.ma.support.couchbase.dynamicdata;

import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Deprecated(message = "Use com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository instead.")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "T", "", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAScreenContentRepository<T> {
    @NotNull
    Result<T> getScreenContent();
}
