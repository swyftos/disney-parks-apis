package com.disney.wdpro.dinecheckin.resources;

import android.content.Context;
import android.text.format.DateFormat;
import com.disney.wdpro.dinecheckin.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceContextWrapper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "is24HourFormat", "", "todayDayNameString", "", "getTodayDayNameString", "()Ljava/lang/String;", "tomorrowDayNameString", "getTomorrowDayNameString", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateTimeResourceContextWrapper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public DateTimeResourceContextWrapper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final String getTodayDayNameString() {
        String string = this.context.getString(R.string.dine_today_day_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final String getTomorrowDayNameString() {
        String string = this.context.getString(R.string.dine_tomorrow_day_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final boolean is24HourFormat() {
        return DateFormat.is24HourFormat(this.context);
    }
}
