package com.disney.wdpro.fnb.commons.util;

import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {StringUtils.EMPTY, StringUtils.EMPTY, "a", "(Ljava/lang/Throwable;)Ljava/lang/String;", StringUtils.EMPTY, "LIMIT_CHARACTERS", "I", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "ThrowableUtils")
public final class z {
    private static final int LIMIT_CHARACTERS = 500;

    @NotNull
    public static final String a(@Nullable Throwable th) {
        String strStackTraceToString;
        String strTake;
        return (th == null || (strStackTraceToString = ExceptionsKt.stackTraceToString(th)) == null || (strTake = StringsKt.take(strStackTraceToString, LIMIT_CHARACTERS)) == null) ? StringUtils.EMPTY : strTake;
    }
}
