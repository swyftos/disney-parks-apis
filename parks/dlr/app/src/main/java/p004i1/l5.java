package p004i1;

import j1.CalendarDate;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;
import x1.b;
import x1.d0;
import x1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0003\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001\u001bB?\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R(\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u001f\"\u0004\b\u0013\u0010 ¨\u0006\""}, d2 = {"Li1/l5;", "Li1/g0;", "Li1/i5;", "", "initialSelectedDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Li1/b6;", "initialDisplayMode", "Li1/qc;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILi1/qc;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ln1/b2;", "Lj1/r0;", "f", "Ln1/b2;", "_selectedDate", "g", "_displayMode", "dateMillis", "d", "()Ljava/lang/Long;", "a", "(Ljava/lang/Long;)V", "selectedDateMillis", "displayMode", "()I", "(I)V", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l5 extends g0 implements i5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b2<CalendarDate> _selectedDate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b2<b6> _displayMode;

    /* JADX INFO: renamed from: i1.l5$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Li1/l5$a;", "", "<init>", "()V", "Li1/qc;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "Lx1/z;", "Li1/l5;", "c", "(Li1/qc;Ljava/util/Locale;)Lx1/z;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(d0 d0Var, l5 l5Var) {
            return CollectionsKt.listOf(new Object[]{l5Var.d(), Long.valueOf(l5Var.h()), Integer.valueOf(l5Var.getYearRange().getFirst()), Integer.valueOf(l5Var.getYearRange().getLast()), Integer.valueOf(l5Var.g())});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l5 e(qc qcVar, Locale locale, List list) {
            Long l6 = (Long) list.get(0);
            Long l7 = (Long) list.get(1);
            Object obj = list.get(2);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(3);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            IntRange intRange = new IntRange(iIntValue, ((Integer) obj2).intValue());
            Object obj3 = list.get(4);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
            return new l5(l6, l7, intRange, b6.d(((Integer) obj3).intValue()), qcVar, locale, null);
        }

        @NotNull
        public final z<l5, Object> c(@NotNull final qc selectableDates, @NotNull final Locale locale) {
            return b.b(new Function2() { // from class: i1.j5
                public final Object invoke(Object obj, Object obj2) {
                    return l5.Companion.d((d0) obj, (l5) obj2);
                }
            }, new Function1() { // from class: i1.k5
                public final Object invoke(Object obj) {
                    return l5.Companion.e(selectableDates, locale, (List) obj);
                }
            });
        }

        private Companion() {
        }
    }

    public /* synthetic */ l5(Long l6, Long l7, IntRange intRange, int i6, qc qcVar, Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(l6, l7, intRange, i6, qcVar, locale);
    }

    @Override // p004i1.i5
    public void a(@Nullable Long l6) {
        if (l6 == null) {
            this._selectedDate.setValue(null);
        } else {
            CalendarDate calendarDateB = getCalendarModel().b(l6.longValue());
            this._selectedDate.setValue(getYearRange().contains(calendarDateB.getYear()) ? calendarDateB : null);
        }
    }

    @Override // p004i1.i5
    @Nullable
    public Long d() {
        CalendarDate value = this._selectedDate.getValue();
        if (value != null) {
            return Long.valueOf(value.getUtcTimeMillis());
        }
        return null;
    }

    @Override // p004i1.i5
    public void f(int i6) {
        Long lD = d();
        if (lD != null) {
            b(getCalendarModel().h(lD.longValue()).getStartUtcTimeMillis());
        }
        this._displayMode.setValue(b6.c(i6));
    }

    @Override // p004i1.i5
    public int g() {
        return this._displayMode.getValue().getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    private l5(Long l6, Long l7, IntRange intRange, int i6, qc qcVar, Locale locale) {
        CalendarDate calendarDateB;
        super(l7, intRange, qcVar, locale);
        if (l6 != null) {
            calendarDateB = getCalendarModel().b(l6.longValue());
            calendarDateB = intRange.contains(calendarDateB.getYear()) ? calendarDateB : null;
        }
        this._selectedDate = q4.d(calendarDateB, null, 2, null);
        this._displayMode = q4.d(b6.c(i6), null, 2, null);
    }
}
