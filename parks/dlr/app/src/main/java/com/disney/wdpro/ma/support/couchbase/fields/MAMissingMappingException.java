package com.disney.wdpro.ma.support.couchbase.fields;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/fields/MAMissingMappingException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "missingField", "", "<init>", "(Ljava/lang/String;)V", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAMissingMappingException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MAMissingMappingException(@NotNull String str) {
        super("Missing field " + str + " in cms document");
        Intrinsics.checkNotNullParameter(str, "missingField");
    }
}
