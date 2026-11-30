package p005g1;

import androidx.compose.runtime.k0;
import h1.CalendarMonth;
import h1.s0;
import h1.v0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import p008k1.o1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b!\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\n\u001a\u00060\bj\u0002`\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR$\u0010(\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b\u0011\u0010'¨\u0006)"}, d2 = {"Lg1/i0;", "", "", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Lg1/wb;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/lang/Long;Lkotlin/ranges/IntRange;Lg1/wb;Ljava/util/Locale;)V", "a", "Lkotlin/ranges/IntRange;", "e", "()Lkotlin/ranges/IntRange;", "b", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "Lh1/s0;", "c", "Lh1/s0;", "i", "()Lh1/s0;", "calendarModel", "<set-?>", "d", "Lk1/o1;", "()Lg1/wb;", "j", "(Lg1/wb;)V", "Lk1/o1;", "Lh1/w0;", "_displayedMonth", "monthMillis", "h", "()J", "(J)V", "displayedMonthMillis", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/BaseDatePickerStateImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2305:1\n85#2:2306\n117#2,2:2307\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/BaseDatePickerStateImpl\n*L\n1133#1:2306\n1133#1:2307,2\n*E\n"})
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final IntRange yearRange;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Locale locale;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final s0 calendarModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o1 selectableDates;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final o1<CalendarMonth> _displayedMonth;

    public i0(Long l6, IntRange intRange, wb wbVar, Locale locale) {
        CalendarMonth calendarMonthI;
        this.yearRange = intRange;
        this.locale = locale;
        s0 s0VarA = v0.a(locale);
        this.calendarModel = s0VarA;
        this.selectableDates = k0.d(wbVar, null, 2, null);
        if (l6 != null) {
            calendarMonthI = s0VarA.h(l6.longValue());
            if (!intRange.contains(calendarMonthI.getYear())) {
                calendarMonthI = s0VarA.i(s0VarA.j());
            }
        } else {
            calendarMonthI = s0VarA.i(s0VarA.j());
        }
        this._displayedMonth = k0.d(calendarMonthI, null, 2, null);
    }

    public final void b(long j6) {
        CalendarMonth calendarMonthH = this.calendarModel.h(j6);
        if (this.yearRange.contains(calendarMonthH.getYear())) {
            this._displayedMonth.setValue(calendarMonthH);
        }
    }

    public final wb c() {
        return (wb) this.selectableDates.getValue();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final IntRange getYearRange() {
        return this.yearRange;
    }

    public final Locale getLocale() {
        return this.locale;
    }

    public final long h() {
        return this._displayedMonth.getValue().getStartUtcTimeMillis();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final s0 getCalendarModel() {
        return this.calendarModel;
    }

    public final void j(wb wbVar) {
        this.selectableDates.setValue(wbVar);
    }
}
