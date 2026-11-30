package com.disney.wdpro.virtualqueue.core.manager.event;

import com.disney.wdpro.commons.t;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0007\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR6\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/event/VQResponseEvent;", "T", "Lcom/disney/wdpro/commons/t;", "<init>", "()V", "", "headerKey", "getHeaderValue", "(Ljava/lang/String;)Ljava/lang/String;", "", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "setHeaders", "(Ljava/util/Map;)V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class VQResponseEvent<T> extends t<T> {
    public static final int $stable = 8;

    @Nullable
    private Map<String, ? extends List<String>> headers;

    @NotNull
    public final String getHeaderValue(@NotNull String headerKey) {
        List<String> list;
        Intrinsics.checkNotNullParameter(headerKey, "headerKey");
        Map<String, ? extends List<String>> map = this.headers;
        return String.valueOf((map == null || (list = map.get(headerKey)) == null) ? null : list.get(0));
    }

    @Nullable
    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final void setHeaders(@Nullable Map<String, ? extends List<String>> map) {
        this.headers = map;
    }
}
