package com.disney.wdpro.commons.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a'\u0010\u0003\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\u0006\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "", "key", "b", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "default", "a", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class u {
    @NotNull
    public static final String a(@Nullable Map<String, String> map, @NotNull String str, @NotNull String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "default");
        return (map == null || (str3 = map.get(str)) == null) ? str2 : str3;
    }

    @NotNull
    public static final String b(@Nullable Map<String, String> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return a(map, str, "");
    }
}
