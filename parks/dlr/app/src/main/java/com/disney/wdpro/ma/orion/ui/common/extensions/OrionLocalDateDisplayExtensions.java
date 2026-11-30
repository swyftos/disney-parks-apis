package com.disney.wdpro.ma.orion.ui.common.extensions;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/extensions/OrionLocalDateDisplayExtensions;", "", "Ljava/time/LocalDate;", "Lcom/disney/wdpro/commons/x;", "time", "", "todayCopy", "tomorrowCopy", "Ljava/time/format/DateTimeFormatter;", "formatter", "toDisplayDateTodayOrTomorrow", "(Ljava/time/LocalDate;Lcom/disney/wdpro/commons/x;Ljava/lang/String;Ljava/lang/String;Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionLocalDateDisplayExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static String toDisplayDateTodayOrTomorrow(@NotNull OrionLocalDateDisplayExtensions orionLocalDateDisplayExtensions, @NotNull LocalDate localDate, @NotNull x xVar, @NotNull String str, @NotNull String str2, @NotNull DateTimeFormatter dateTimeFormatter) {
            Intrinsics.checkNotNullParameter(localDate, "$receiver");
            Intrinsics.checkNotNullParameter(xVar, "time");
            Intrinsics.checkNotNullParameter(str, "todayCopy");
            Intrinsics.checkNotNullParameter(str2, "tomorrowCopy");
            Intrinsics.checkNotNullParameter(dateTimeFormatter, "formatter");
            return OrionLocalDateDisplayExtensions.super.toDisplayDateTodayOrTomorrow(localDate, xVar, str, str2, dateTimeFormatter);
        }
    }

    @NotNull
    default String toDisplayDateTodayOrTomorrow(@NotNull LocalDate localDate, @NotNull x xVar, @NotNull String str, @NotNull String str2, @NotNull DateTimeFormatter dateTimeFormatter) {
        String str3;
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(str, "todayCopy");
        Intrinsics.checkNotNullParameter(str2, "tomorrowCopy");
        Intrinsics.checkNotNullParameter(dateTimeFormatter, "formatter");
        LocalDate localDate2 = TimeExtensionsKt.toLocalDate(xVar);
        if (localDate2.isEqual(localDate)) {
            str3 = str + ", ";
        } else if (localDate2.plusDays(1L).equals(localDate)) {
            str3 = str2 + ", ";
        } else {
            str3 = "";
        }
        return str3 + localDate.format(dateTimeFormatter);
    }
}
