package com.disney.wdpro.fnb.commons.util;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/f;", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/httpclient/authentication/f;)Ljava/lang/String;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    @NotNull
    public static final String a(@Nullable com.disney.wdpro.httpclient.authentication.f fVar) {
        String userSwid = fVar != null ? fVar.getUserSwid() : null;
        return userSwid == null ? StringUtils.EMPTY : userSwid;
    }
}
