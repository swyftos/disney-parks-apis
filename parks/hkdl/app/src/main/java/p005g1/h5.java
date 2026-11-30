package p005g1;

import androidx.compose.runtime.k0;
import h1.CalendarDate;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import p008k1.o1;
import u1.b;
import u1.d0;
import u1.z;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0003\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001\u001bB?\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R(\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u001f\"\u0004\b\u0013\u0010 ¨\u0006\""}, d2 = {"Lg1/h5;", "Lg1/i0;", "Lg1/e5;", "", "initialSelectedDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Lg1/x5;", "initialDisplayMode", "Lg1/wb;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILg1/wb;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lk1/o1;", "Lh1/r0;", "f", "Lk1/o1;", "_selectedDate", "g", "_displayMode", "dateMillis", "d", "()Ljava/lang/Long;", "a", "(Ljava/lang/Long;)V", "selectedDateMillis", "displayMode", "()I", "(I)V", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class h5 extends i0 implements e5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private o1<CalendarDate> _selectedDate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private o1<x5> _displayMode;

    /* JADX INFO: renamed from: g1.h5$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lg1/h5$a;", "", "<init>", "()V", "Lg1/wb;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "Lu1/z;", "Lg1/h5;", "c", "(Lg1/wb;Ljava/util/Locale;)Lu1/z;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(d0 d0Var, h5 h5Var) {
            return CollectionsKt.listOf(new Object[]{h5Var.d(), Long.valueOf(h5Var.h()), Integer.valueOf(h5Var.getYearRange().getFirst()), Integer.valueOf(h5Var.getYearRange().getLast()), Integer.valueOf(h5Var.g())});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h5 e(wb wbVar, Locale locale, List list) {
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
            return new h5(l6, l7, intRange, x5.d(((Integer) obj3).intValue()), wbVar, locale, null);
        }

        public final z<h5, Object> c(final wb selectableDates, final Locale locale) {
            return b.b(new Function2() { // from class: g1.f5
                public final Object invoke(Object obj, Object obj2) {
                    return h5.Companion.d((d0) obj, (h5) obj2);
                }
            }, new Function1() { // from class: g1.g5
                public final Object invoke(Object obj) {
                    return h5.Companion.e(selectableDates, locale, (List) obj);
                }
            });
        }

        private Companion() {
        }
    }

    public /* synthetic */ h5(Long l6, Long l7, IntRange intRange, int i6, wb wbVar, Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(l6, l7, intRange, i6, wbVar, locale);
    }

    @Override // p005g1.e5
    public void a(Long l6) {
        if (l6 == null) {
            this._selectedDate.setValue(null);
        } else {
            CalendarDate calendarDateB = getCalendarModel().b(l6.longValue());
            this._selectedDate.setValue(getYearRange().contains(calendarDateB.getYear()) ? calendarDateB : null);
        }
    }

    @Override // p005g1.e5
    public Long d() {
        CalendarDate value = this._selectedDate.getValue();
        if (value != null) {
            return Long.valueOf(value.getUtcTimeMillis());
        }
        return null;
    }

    @Override // p005g1.e5
    public void f(int i6) {
        Long lD = d();
        if (lD != null) {
            b(getCalendarModel().h(lD.longValue()).getStartUtcTimeMillis());
        }
        this._displayMode.setValue(x5.c(i6));
    }

    @Override // p005g1.e5
    public int g() {
        return this._displayMode.getValue().getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    private h5(Long l6, Long l7, IntRange intRange, int i6, wb wbVar, Locale locale) {
        CalendarDate calendarDateB;
        super(l7, intRange, wbVar, locale);
        if (l6 != null) {
            calendarDateB = getCalendarModel().b(l6.longValue());
            calendarDateB = intRange.contains(calendarDateB.getYear()) ? calendarDateB : null;
        }
        this._selectedDate = k0.d(calendarDateB, null, 2, null);
        this._displayMode = k0.d(x5.c(i6), null, 2, null);
    }
}
