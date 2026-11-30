package com.disney.wdpro.dash.couchbase;

import com.couchbase.lite.Conflict;
import com.couchbase.lite.ConflictResolver;
import com.couchbase.lite.Document;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/f0;", "Lcom/couchbase/lite/ConflictResolver;", "<init>", "()V", "Lcom/couchbase/lite/Conflict;", "conflict", "Lcom/couchbase/lite/Document;", "resolve", "(Lcom/couchbase/lite/Conflict;)Lcom/couchbase/lite/Document;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f0 implements ConflictResolver {
    @Nullable
    public Document resolve(@NotNull Conflict conflict) {
        Intrinsics.checkNotNullParameter(conflict, "conflict");
        return conflict.getRemoteDocument();
    }
}
