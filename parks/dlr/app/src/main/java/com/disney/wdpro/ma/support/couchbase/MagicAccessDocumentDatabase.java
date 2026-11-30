package com.disney.wdpro.ma.support.couchbase;

import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.g;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JC\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;", "", "T", "", "id", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/b0;", "deserializer", "Lcom/disney/wdpro/dash/g;", "getDocument", "(Ljava/lang/String;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/b0;)Lcom/disney/wdpro/dash/g;", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MagicAccessDocumentDatabase {
    @Nullable
    <T> g<T> getDocument(@NotNull String id, @NotNull Class<T> clazz, @Nullable b0<T> deserializer);
}
