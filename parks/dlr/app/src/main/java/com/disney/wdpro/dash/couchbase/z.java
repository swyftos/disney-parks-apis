package com.disney.wdpro.dash.couchbase;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JA\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0003H&¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r0\u00102\u0006\u0010\f\u001a\u00020\u0003H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/z;", "", "T", "", "id", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/b0;", "deserializer", "Lcom/disney/wdpro/dash/g;", "getDocument", "(Ljava/lang/String;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/b0;)Lcom/disney/wdpro/dash/g;", "docId", "", "b", "(Ljava/lang/String;)Ljava/util/Map;", "Lzm0/i;", "d", "(Ljava/lang/String;)Lzm0/i;", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "getDocumentMetaId", "(Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/i;)Ljava/lang/String;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface z {
    @Nullable
    Map<String, Object> b(@NotNull String docId);

    @NotNull
    zm0.i<Map<String, Object>> d(@NotNull String docId);

    @NotNull
    <T> com.disney.wdpro.dash.g<T> getDocument(@NotNull String id, @NotNull Class<T> clazz, @Nullable b0<T> deserializer);

    @NotNull
    String getDocumentMetaId(@NotNull String id, @NotNull i channel);
}
