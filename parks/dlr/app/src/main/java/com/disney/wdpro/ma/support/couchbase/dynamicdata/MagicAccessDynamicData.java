package com.disney.wdpro.ma.support.couchbase.dynamicdata;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000f\u0010\u0003\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "T", "", "getDocument", "()Ljava/lang/Object;", "getDocumentId", "", "refreshDocument", "", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MagicAccessDynamicData<T> {
    @Nullable
    T getDocument();

    @NotNull
    String getDocumentId();

    void refreshDocument();
}
