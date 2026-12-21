package com.disney.wdpro.commons.permissions;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResultLauncher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "", "asContext", "Landroid/content/Context;", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ResultLauncher {
    Context asContext() throws UnsupportedOperationException;

    /* JADX INFO: compiled from: ResultLauncher.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static Context asContext(ResultLauncher resultLauncher) throws UnsupportedOperationException {
            if (resultLauncher instanceof Activity) {
                return (Context) resultLauncher;
            }
            if (!(resultLauncher instanceof Fragment)) {
                throw new UnsupportedOperationException("this must be either an Activity or a Fragment");
            }
            Intrinsics.checkNotNull(resultLauncher, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            Context contextRequireContext = ((Fragment) resultLauncher).requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "this as Fragment).requireContext()");
            return contextRequireContext;
        }
    }
}
