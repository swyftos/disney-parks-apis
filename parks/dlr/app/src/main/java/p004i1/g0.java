package p004i1;

import j1.CalendarMonth;
import j1.s0;
import j1.v0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b!\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\n\u001a\u00060\bj\u0002`\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR$\u0010(\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b\u0011\u0010'¨\u0006)"}, d2 = {"Li1/g0;", "", "", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Li1/qc;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/lang/Long;Lkotlin/ranges/IntRange;Li1/qc;Ljava/util/Locale;)V", "a", "Lkotlin/ranges/IntRange;", "e", "()Lkotlin/ranges/IntRange;", "b", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "Lj1/s0;", "c", "Lj1/s0;", "i", "()Lj1/s0;", "calendarModel", "<set-?>", "d", "Ln1/b2;", "()Li1/qc;", "j", "(Li1/qc;)V", "Ln1/b2;", "Lj1/w0;", "_displayedMonth", "monthMillis", "h", "()J", "(J)V", "displayedMonthMillis", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/BaseDatePickerStateImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2305:1\n85#2:2306\n117#2,2:2307\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/BaseDatePickerStateImpl\n*L\n1133#1:2306\n1133#1:2307,2\n*E\n"})
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final IntRange yearRange;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Locale locale;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s0 calendarModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 selectableDates;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2<CalendarMonth> _displayedMonth;

    public g0(@Nullable Long l6, @NotNull IntRange intRange, @NotNull qc qcVar, @NotNull Locale locale) {
        CalendarMonth calendarMonthI;
        this.yearRange = intRange;
        this.locale = locale;
        s0 s0VarA = v0.a(locale);
        this.calendarModel = s0VarA;
        this.selectableDates = q4.d(qcVar, null, 2, null);
        if (l6 != null) {
            calendarMonthI = s0VarA.h(l6.longValue());
            if (!intRange.contains(calendarMonthI.getYear())) {
                calendarMonthI = s0VarA.i(s0VarA.j());
            }
        } else {
            calendarMonthI = s0VarA.i(s0VarA.j());
        }
        this._displayedMonth = q4.d(calendarMonthI, null, 2, null);
    }

    public final void b(long j6) {
        CalendarMonth calendarMonthH = this.calendarModel.h(j6);
        if (this.yearRange.contains(calendarMonthH.getYear())) {
            this._displayedMonth.setValue(calendarMonthH);
        }
    }

    @NotNull
    public final qc c() {
        return (qc) this.selectableDates.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final IntRange getYearRange() {
        return this.yearRange;
    }

    @NotNull
    public final Locale getLocale() {
        return this.locale;
    }

    public final long h() {
        return this._displayedMonth.getValue().getStartUtcTimeMillis();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final s0 getCalendarModel() {
        return this.calendarModel;
    }

    public final void j(@NotNull qc qcVar) {
        this.selectableDates.setValue(qcVar);
    }
}
