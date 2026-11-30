package com.disney.wdpro.ma.support.core.extensions;

import android.text.Spanned;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v4.b;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\t\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¨\u0006\u000b"}, d2 = {"fromHtml", "Landroid/text/Spanned;", OppStringUtils.EMPTY_STRING, "toLocalDateOrNull", "Ljava/time/LocalDate;", "formatter", "Ljava/time/format/DateTimeFormatter;", "toLocalDateTimeOrNull", "Ljava/time/LocalDateTime;", "appendIfNotPresent", "suffix", "ma-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class StringExtensionsKt {
    @NotNull
    public static final String appendIfNotPresent(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "suffix");
        if (StringsKt.endsWith$default(str, str2, false, 2, (Object) null)) {
            return str;
        }
        return str + str2;
    }

    @NotNull
    public static final Spanned fromHtml(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedA = b.a(str, 63);
        Intrinsics.checkNotNullExpressionValue(spannedA, "fromHtml(...)");
        return spannedA;
    }

    @Nullable
    public static final LocalDate toLocalDateOrNull(@NotNull String str, @NotNull DateTimeFormatter dateTimeFormatter) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeFormatter, "formatter");
        try {
            return LocalDate.parse(str, dateTimeFormatter);
        } catch (DateTimeParseException e) {
            e.getMessage();
            return null;
        }
    }

    @Nullable
    public static final LocalDateTime toLocalDateTimeOrNull(@NotNull String str, @NotNull DateTimeFormatter dateTimeFormatter) {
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
