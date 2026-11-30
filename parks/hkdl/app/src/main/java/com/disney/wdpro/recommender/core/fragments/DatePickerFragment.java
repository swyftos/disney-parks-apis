package com.disney.wdpro.recommender.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import b40.f;
import b40.h;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.calendar.a;
import com.google.common.collect.u0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import s9.C0145e;
import u70.g;
import x70.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u000e\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\"2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b#\u0010$J+\u0010(\u001a\u00020\"2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010\u0003J\u0017\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0014¢\u0006\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010>\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010D\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010K\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010Q\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010E\u001a\u0004\bR\u0010G\"\u0004\bS\u0010IR$\u0010T\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010E\u001a\u0004\bU\u0010G\"\u0004\bV\u0010IR*\u0010X\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010\u0007\"\u0004\b[\u0010\\R\"\u0010]\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006e"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "Li40/b;", "<init>", "()V", "", "Lx70/e;", "I2", "()Ljava/util/List;", "Ljava/util/Calendar;", "cal1", "cal2", "", "D2", "(Ljava/util/Calendar;Ljava/util/Calendar;)Z", "calendar", "", "field", Constants.VALUE, "C2", "(Ljava/util/Calendar;II)Ljava/util/Calendar;", APIConstants.UrlParams.DATE, "start", "delta", "F2", "(Ljava/util/Calendar;II)Lx70/e;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "calendarData", "Ljava/util/Date;", "preSelectedDate", "E2", "(Ljava/util/List;Ljava/util/Date;)V", "onDestroyView", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Lb50/d;", "binding$delegate", "Ly40/d;", "H2", "()Lb50/d;", "binding", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "calendarIsCreated", "Z", "selectedDate", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "L2", "(Ljava/util/Date;)V", "previousDate", "Ljava/util/Calendar;", "J2", "()Ljava/util/Calendar;", "K2", "(Ljava/util/Calendar;)V", "Lu50/b;", "actions", "Lu50/b;", "G2", "()Lu50/b;", "setActions", "(Lu50/b;)V", "startDate", "getStartDate", "setStartDate", "endDate", "getEndDate", "setEndDate", "", "dateCalendars", "Ljava/util/List;", "getDateCalendars", "setDateCalendars", "(Ljava/util/List;)V", "totalEntitlementDays", "I", "getTotalEntitlementDays", "()I", "setTotalEntitlementDays", "(I)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePickerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePickerFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DatePickerFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n1869#2,2:230\n*S KotlinDebug\n*F\n+ 1 DatePickerFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DatePickerFragment\n*L\n65#1:230,2\n*E\n"})
public final class DatePickerFragment extends i40.b {
    private u50.b actions;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private boolean calendarIsCreated;
    private List<Calendar> dateCalendars;
    private Calendar endDate;
    private Calendar previousDate;
    private Date selectedDate;
    private Calendar startDate;

    @Inject
    public x time;
    private int totalEntitlementDays;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(DatePickerFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/DatePickerFragmentBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.d> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.d.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/DatePickerFragmentBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.d invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.d.a(view);
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"com/disney/wdpro/recommender/core/fragments/DatePickerFragment$c", "Lcom/disney/wdpro/support/calendar/DisneyCalendarView$e;", "Ljava/util/Calendar;", "calendar", "Lx70/c;", "calendarCategoryInformation", "", "c", "(Ljava/util/Calendar;Lx70/c;)Z", "", "b", "()V", "e", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePickerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePickerFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DatePickerFragment$createCalendar$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n1#2:230\n*E\n"})
    public static final class c implements DisneyCalendarView.e {
        c() {
        }

        @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.e
        public void b() {
        }

        @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.e
        public boolean c(Calendar calendar, x70.c calendarCategoryInformation) {
            DisneyCalendarView disneyCalendarView;
            Intrinsics.checkNotNullParameter(calendar, "calendar");
            DatePickerFragment.this.L2(calendar.getTime());
            u50.b actions = DatePickerFragment.this.getActions();
            if (actions != null) {
                Date time = calendar.getTime();
                Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
                actions.b0(time);
            }
            View view = DatePickerFragment.this.getView();
            if (view != null && (disneyCalendarView = (DisneyCalendarView) view.findViewById(f.date_park_calendar)) != null) {
                disneyCalendarView.E(calendar);
            }
            Calendar previousDate = DatePickerFragment.this.getPreviousDate();
            boolean z = false;
            if (previousDate != null && calendar.get(2) == previousDate.get(2)) {
                z = true;
            }
            boolean z2 = !z;
            DatePickerFragment.this.K2(calendar);
            return z2;
        }

        @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.e
        public void e() {
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/recommender/core/fragments/DatePickerFragment$d", "Lcom/disney/wdpro/support/calendar/a;", "Lx70/c;", "calendarCategoryInformation", "", "Lx70/e;", "b", "(Lx70/c;)Ljava/util/List;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends a {
        d() {
        }

        @Override // com.disney.wdpro.support.calendar.a
        public List<e> b(x70.c calendarCategoryInformation) {
            Intrinsics.checkNotNullParameter(calendarCategoryInformation, "calendarCategoryInformation");
            String strC = calendarCategoryInformation.c();
            if (Intrinsics.areEqual(strC, "Non Selectable")) {
                DatePickerFragment datePickerFragment = DatePickerFragment.this;
                Calendar calendarH = datePickerFragment.getTime().h();
                Intrinsics.checkNotNullExpressionValue(calendarH, "getCalendar(...)");
                return CollectionsKt.arrayListOf(new e[]{datePickerFragment.F2(calendarH, 0, 1)});
            }
            if (Intrinsics.areEqual(strC, "Selectable")) {
                return DatePickerFragment.this.I2();
            }
            ArrayList arrayListH = u0.h();
            Intrinsics.checkNotNullExpressionValue(arrayListH, "newArrayList(...)");
            return arrayListH;
        }
    }

    private final Calendar C2(Calendar calendar, int field, int value) {
        Object objClone = calendar.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar2 = (Calendar) objClone;
        calendar2.add(field, value);
        return calendar2;
    }

    private final boolean D2(Calendar cal1, Calendar cal2) {
        return (cal1 == null || cal2 == null || Math.abs(getTime().e(cal1.getTime(), cal2.getTime())) > 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e F2(Calendar date, int start, int delta) {
        return new e(C2(date, 5, start), C2(date, 5, start + delta));
    }

    private final b50.d H2() {
        return (b50.d) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<e> I2() {
        ArrayList arrayList = new ArrayList();
        List<Calendar> list = this.dateCalendars;
        Calendar calendar = this.startDate;
        Calendar calendar2 = (Calendar) (calendar != null ? calendar.clone() : null);
        if (calendar2 != null) {
            calendar2.add(5, -1);
        }
        if (list != null && calendar2 != null) {
            list.add(0, calendar2);
        }
        Calendar calendar3 = this.endDate;
        Calendar calendar4 = (Calendar) (calendar3 != null ? calendar3.clone() : null);
        if (calendar4 != null) {
            calendar4.add(2, 1);
            if (list != null) {
                list.add(0, calendar4);
            }
        }
        if (list != null) {
            CollectionsKt.sort(list);
        }
        Iterator<Calendar> it = list != null ? list.iterator() : null;
        Calendar calendar5 = null;
        while (true) {
            Boolean boolValueOf = it != null ? Boolean.valueOf(it.hasNext()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                return arrayList;
            }
            Calendar next = it.next();
            if (calendar5 == null) {
                calendar5 = next;
            }
            if (!D2(calendar5, next)) {
                Object objClone = calendar5.clone();
                Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
                Calendar calendar6 = (Calendar) objClone;
                Object objClone2 = next.clone();
                Intrinsics.checkNotNull(objClone2, "null cannot be cast to non-null type java.util.Calendar");
                Calendar calendar7 = (Calendar) objClone2;
                calendar6.add(5, 1);
                calendar7.add(5, -1);
                arrayList.add(new e(calendar6, calendar7));
            }
            calendar5 = next;
        }
    }

    public final void E2(List<? extends e> calendarData, Date preSelectedDate) {
        ArrayList arrayList = new ArrayList();
        if (calendarData != null) {
            for (e eVar : calendarData) {
                Calendar calendarB = eVar.b();
                Calendar calendarA = eVar.a();
                while (!calendarB.getTime().after(calendarA.getTime())) {
                    Intrinsics.checkNotNull(calendarB);
                    arrayList.add(calendarB);
                    Object objClone = calendarB.clone();
                    Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
                    calendarB = (Calendar) objClone;
                    calendarB.add(5, 1);
                }
            }
        }
        this.dateCalendars = arrayList;
        if (!arrayList.isEmpty()) {
            List<Calendar> list = this.dateCalendars;
            Intrinsics.checkNotNull(list);
            this.totalEntitlementDays = list.size();
            List<Calendar> list2 = this.dateCalendars;
            Intrinsics.checkNotNull(list2);
            CollectionsKt.sort(list2);
            List<Calendar> list3 = this.dateCalendars;
            Intrinsics.checkNotNull(list3);
            Object objClone2 = list3.get(0).clone();
            Intrinsics.checkNotNull(objClone2, "null cannot be cast to non-null type java.util.Calendar");
            this.startDate = (Calendar) objClone2;
            List<Calendar> list4 = this.dateCalendars;
            Intrinsics.checkNotNull(list4);
            Object objClone3 = ((Calendar) CollectionsKt.last(list4)).clone();
            Intrinsics.checkNotNull(objClone3, "null cannot be cast to non-null type java.util.Calendar");
            this.endDate = (Calendar) objClone3;
        }
        if (this.calendarIsCreated) {
            return;
        }
        d dVar = new d();
        g.a aVarE = new g.a().e(getTime().t());
        Calendar calendarH = this.startDate;
        if (calendarH == null) {
            calendarH = getTime().h();
        }
        g.a aVarD = aVarE.d(calendarH);
        Calendar calendarH2 = this.endDate;
        if (calendarH2 == null) {
            calendarH2 = getTime().h();
        }
        g.a aVarB = aVarD.b(calendarH2);
        List<Calendar> list5 = this.dateCalendars;
        if (list5 == null || !(!list5.isEmpty())) {
            aVarB.g(new x70.c.a().h("Non Selectable").g());
        } else {
            aVarB.c().g(new x70.c.a().h("Selectable").g());
        }
        aVarB.a(dVar);
        g gVarF = aVarB.f();
        DisneyCalendarView disneyCalendarView = H2().dateParkCalendar;
        Intrinsics.checkNotNull(gVarF, "null cannot be cast to non-null type com.disney.wdpro.support.calendar.configurations.CalendarConfiguration");
        disneyCalendarView.o(gVarF);
        H2().dateParkCalendar.setOnDateSelectedListener(new c());
        if (preSelectedDate != null) {
            this.selectedDate = preSelectedDate;
        }
        Date date = this.selectedDate;
        if (date != null) {
            Calendar calendarH3 = getTime().h();
            calendarH3.setTime(date);
            H2().dateParkCalendar.E(calendarH3);
        }
        this.calendarIsCreated = true;
    }

    /* JADX INFO: renamed from: G2, reason: from getter */
    public final u50.b getActions() {
        return this.actions;
    }

    /* JADX INFO: renamed from: J2, reason: from getter */
    public final Calendar getPreviousDate() {
        return this.previousDate;
    }

    public final void K2(Calendar calendar) {
        this.previousDate = calendar;
    }

    public final void L2(Date date) {
        this.selectedDate = date;
    }

    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        H2().dateParkCalendar.x(0, 0, 0, 0);
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.calendarIsCreated = false;
        return inflater.inflate(h.date_picker_fragment, container, false);
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this.calendarIsCreated = false;
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
