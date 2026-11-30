package com.disney.wdpro.ma.das.services.format;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/services/format/LocaleHourCycleHourMinutePatterns;", "Lcom/disney/wdpro/ma/das/services/format/DasHourMinutePatternProvider;", "<init>", "()V", "hourMinutePattern", "", "locale", "Ljava/util/Locale;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class LocaleHourCycleHourMinutePatterns implements DasHourMinutePatternProvider {

    @NotNull
    public static final LocaleHourCycleHourMinutePatterns INSTANCE = new LocaleHourCycleHourMinutePatterns();

    private LocaleHourCycleHourMinutePatterns() {
    }

    @Override // com.disney.wdpro.ma.das.services.format.DasHourMinutePatternProvider
    @NotNull
    public String hourMinutePattern(@NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        DateFormat timeInstance = DateFormat.getTimeInstance(3, locale);
        Intrinsics.checkNotNull(timeInstance, "null cannot be cast to non-null type java.text.SimpleDateFormat");
        String pattern = ((SimpleDateFormat) timeInstance).toPattern();
        Intrinsics.checkNotNullExpressionValue(pattern, "toPattern(...)");
        return pattern;
    }
}
