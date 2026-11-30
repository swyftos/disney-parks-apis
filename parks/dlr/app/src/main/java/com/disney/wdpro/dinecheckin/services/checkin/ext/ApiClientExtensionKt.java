package com.disney.wdpro.dinecheckin.services.checkin.ext;

import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.httpclient.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a3\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "", "newRelicSessionId", "withNewRelicHeader", "(Lcom/disney/wdpro/httpclient/l$d;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/l$d;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ApiClientExtensionKt {
    @NotNull
    public static final <T> l.d<T> withNewRelicHeader(@NotNull l.d<T> dVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "newRelicSessionId");
        dVar.t(CheckInServiceConstantsKt.NEW_RELIC_SESSION_ID_HEADER_KEY, str);
        return dVar;
    }
}
