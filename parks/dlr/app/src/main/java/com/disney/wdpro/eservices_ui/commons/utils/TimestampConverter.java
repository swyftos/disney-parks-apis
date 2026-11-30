package com.disney.wdpro.eservices_ui.commons.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/TimestampConverter;", "", "<init>", "()V", "df", "Ljava/text/SimpleDateFormat;", "fromTimestamp", "Ljava/util/Date;", "value", "", "dateToTimestamp", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TimestampConverter {

    @NotNull
    private SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    @Nullable
    public final String dateToTimestamp(@Nullable Date value) {
        this.df.setTimeZone(TimeZone.getTimeZone("IST"));
        if (value == null) {
            return null;
        }
        return this.df.format(value);
    }

    @Nullable
    public final Date fromTimestamp(@Nullable String value) {
        if (value != null) {
            try {
                this.df.setTimeZone(TimeZone.getTimeZone("IST"));
                return this.df.parse(value);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
