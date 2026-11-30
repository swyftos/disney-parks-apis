package com.disney.hkdlcore.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b¨\u0006\u0005"}, d2 = {"isOfType", C4Constants.LogDomain.DEFAULT, "T", "item", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TypeKt {
    public static final /* synthetic */ <T> boolean isOfType(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "item");
        Intrinsics.reifiedOperationMarker(3, "T");
        return Objects.nonNull(obj);
    }
}
