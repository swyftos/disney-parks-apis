package com.disney.wdpro.httpclient.authentication.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/c;", "", "<init>", "()V", "", "id", "Lcom/disney/wdpro/httpclient/authentication/model/b;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/b;", "", "applications", "Ljava/util/Map;", "", "version", "I", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {
    private static final int MODEL_VERSION = 1;

    @NotNull
    private final Map<String, b> applications = new LinkedHashMap();
    private final int version = 1;

    @Nullable
    public final b a(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.applications.get(id);
    }
}
