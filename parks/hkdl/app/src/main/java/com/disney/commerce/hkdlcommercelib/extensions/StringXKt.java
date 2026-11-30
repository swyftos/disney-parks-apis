package com.disney.commerce.hkdlcommercelib.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0001\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0001¨\u0006\u0004"}, d2 = {"shortenStringWithEllipsis", C4Constants.LogDomain.DEFAULT, "yyyyMmDd", "nullIfEmpty", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class StringXKt {
    public static final String nullIfEmpty(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    public static final String shortenStringWithEllipsis(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= 4) {
            return str;
        }
        return "..." + StringsKt.takeLast(str, 4);
    }

    public static final String yyyyMmDd(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "<this>");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE;
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(LocalDate.parse(str, dateTimeFormatter).format(dateTimeFormatterOfPattern));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        return str2 == null ? str : str2;
    }
}
