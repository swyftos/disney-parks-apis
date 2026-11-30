package com.disney.wdpro.recommender.core.extensions;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u001a\u0010\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u0004\u0018\u00010\u0003¨\u0006\u0004"}, d2 = {"asException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ThrowableExtensionsKt {
    @NotNull
    public static final Exception asException(@Nullable Throwable th) {
        Exception exc = th instanceof Exception ? (Exception) th : null;
        return exc == null ? new Exception(th) : exc;
    }
}
