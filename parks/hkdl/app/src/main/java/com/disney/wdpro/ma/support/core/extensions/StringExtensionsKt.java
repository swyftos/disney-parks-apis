package com.disney.wdpro.ma.support.core.extensions;

import android.text.Spanned;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r4.b;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\t\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¨\u0006\u000b"}, d2 = {"fromHtml", "Landroid/text/Spanned;", MMEConstants.EMPTY, "toLocalDateOrNull", "Ljava/time/LocalDate;", "formatter", "Ljava/time/format/DateTimeFormatter;", "toLocalDateTimeOrNull", "Ljava/time/LocalDateTime;", "appendIfNotPresent", "suffix", "ma-core_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class StringExtensionsKt {
    public static final String appendIfNotPresent(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "suffix");
        if (StringsKt.endsWith$default(str, str2, false, 2, (Object) null)) {
            return str;
        }
        return str + str2;
    }

    public static final Spanned fromHtml(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedA = b.a(str, 63);
        Intrinsics.checkNotNullExpressionValue(spannedA, "fromHtml(...)");
        return spannedA;
    }

    public static final LocalDate toLocalDateOrNull(String str, DateTimeFormatter dateTimeFormatter) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeFormatter, "formatter");
        try {
            return LocalDate.parse(str, dateTimeFormatter);
        } catch (DateTimeParseException e) {
            e.getMessage();
            return null;
        }
    }

    public static final LocalDateTime toLocalDateTimeOrNull(String str, DateTimeFormatter dateTimeFormatter) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeFormatter, "formatter");
        try {
            return LocalDateTime.parse(str, dateTimeFormatter);
        } catch (DateTimeParseException e) {
            e.getMessage();
            return null;
        }
    }
}
