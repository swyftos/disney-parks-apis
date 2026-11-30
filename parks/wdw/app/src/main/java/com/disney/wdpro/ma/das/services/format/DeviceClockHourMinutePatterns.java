package com.disney.wdpro.ma.das.services.format;

import android.content.Context;
import android.text.format.DateFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/services/format/DeviceClockHourMinutePatterns;", "Lcom/disney/wdpro/ma/das/services/format/DasHourMinutePatternProvider;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "hourMinutePattern", _UrlKt.FRAGMENT_ENCODE_SET, "locale", "Ljava/util/Locale;", "Companion", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DeviceClockHourMinutePatterns implements DasHourMinutePatternProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final char NO_BREAK_SPACE = 8239;

    @Deprecated
    @NotNull
    public static final String SKELETON_12_HOUR = "hm";

    @Deprecated
    @NotNull
    public static final String SKELETON_24_HOUR = "Hm";

    @NotNull
    private final Context context;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/services/format/DeviceClockHourMinutePatterns$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "SKELETON_12_HOUR", _UrlKt.FRAGMENT_ENCODE_SET, "SKELETON_24_HOUR", "NO_BREAK_SPACE", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DeviceClockHourMinutePatterns(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.ma.das.services.format.DasHourMinutePatternProvider
    @NotNull
    public String hourMinutePattern(@NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String bestDateTimePattern = DateFormat.getBestDateTimePattern(locale, DateFormat.is24HourFormat(this.context) ? SKELETON_24_HOUR : SKELETON_12_HOUR);
        Intrinsics.checkNotNullExpressionValue(bestDateTimePattern, "getBestDateTimePattern(...)");
        return StringsKt.replace$default(bestDateTimePattern, NO_BREAK_SPACE, ' ', false, 4, (Object) null);
    }
}
