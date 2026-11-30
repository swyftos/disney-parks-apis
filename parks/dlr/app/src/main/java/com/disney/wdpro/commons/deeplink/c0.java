package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/c0;", "", "<init>", "()V", "", "ROOT", "Ljava/lang/String;", "ID_QUERY_PARAM", "a", "()Ljava/lang/String;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c0 {

    @NotNull
    public static final String ROOT = "notification-center";

    @NotNull
    public static final c0 INSTANCE = new c0();

    @NotNull
    private static final String ID_QUERY_PARAM = "id";

    private c0() {
    }

    @NotNull
    public final String a() {
        return ID_QUERY_PARAM;
    }
}
