package com.disney.wdpro.photopasscommons.ext;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"Ljava/time/LocalDateTime;", "", "a", "(Ljava/time/LocalDateTime;)Ljava/lang/String;", "TIMESTAMP_FORMAT", "Ljava/lang/String;", "DPL_DATE_MEDIA_FORMAT", "photopasscommons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class p {

    @NotNull
    private static final String DPL_DATE_MEDIA_FORMAT = "yyyy-MM-dd hh_mm_ss";

    @NotNull
    private static final String TIMESTAMP_FORMAT = "YYYY-MM-dd HH:mm:ss";

    @NotNull
    public static final String a(@NotNull LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        String str = localDateTime.format(DateTimeFormatter.ofPattern(DPL_DATE_MEDIA_FORMAT));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
