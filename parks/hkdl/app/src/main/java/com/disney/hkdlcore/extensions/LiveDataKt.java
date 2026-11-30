package com.disney.hkdlcore.extensions;

import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"T", "Landroidx/lifecycle/m0;", "distinctUntilChanged", "(Landroidx/lifecycle/m0;)Landroidx/lifecycle/m0;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LiveDataKt {
    public static final <T> m0<T> distinctUntilChanged(m0<T> m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        return q1.e(m0Var);
    }
}
