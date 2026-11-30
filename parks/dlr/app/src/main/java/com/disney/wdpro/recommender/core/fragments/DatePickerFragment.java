package com.disney.wdpro.recommender.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.databinding.DatePickerFragmentBinding;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.ui.interfaces.DatePickerActions;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\r\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\"2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b#\u0010$J+\u0010(\u001a\u00020\"2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010\u0003J\u0017\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0014¢\u0006\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010>\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010D\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010K\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010Q\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010E\u001a\u0004\bR\u0010G\"\u0004\bS\u0010IR$\u0010T\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010E\u001a\u0004\bU\u0010G\"\u0004\bV\u0010IR*\u0010X\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010\u0007\"\u0004\b[\u0010\\R\"\u0010]\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006d"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "<init>", "()V", "", "Ln70/e;", "getNonSelectableDateRanges", "()Ljava/util/List;", "Ljava/util/Calendar;", "cal1", "cal2", "", "areDaysContiguous", "(Ljava/util/Calendar;Ljava/util/Calendar;)Z", "calendar", "", "field", "value", "add", "(Ljava/util/Calendar;II)Ljava/util/Calendar;", "date", RecommenderThemerConstants.START, "delta", "createRange", "(Ljava/util/Calendar;II)Ln70/e;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "calendarData", "Ljava/util/Date;", "preSelectedDate", "createCalendar", "(Ljava/util/List;Ljava/util/Date;)V", "onDestroyView", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Lcom/disney/wdpro/recommender/databinding/DatePickerFragmentBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/DatePickerFragmentBinding;", "binding", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "calendarIsCreated", "Z", RecommenderConstants.SELECTED_DATE, "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "setSelectedDate", "(Ljava/util/Date;)V", "previousDate", "Ljava/util/Calendar;", "getPreviousDate", "()Ljava/util/Calendar;", "setPreviousDate", "(Ljava/util/Calendar;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "actions", "Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "getActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "setActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;)V", "startDate", "getStartDate", "setStartDate", RecommenderConstants.END_DATE, "getEndDate", "setEndDate", "", "dateCalendars", "Ljava/util/List;", "getDateCalendars", "setDateCalendars", "(Ljava/util/List;)V", "totalEntitlementDays", "I", "getTotalEntitlementDays", "()I", "setTotalEntitlementDays", "(I)V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePickerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePickerFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DatePickerFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n1869#2,2:230\n*S KotlinDebug\n*F\n+ 1 DatePickerFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DatePickerFragment\n*L\n65#1:230,2\n*E\n"})
public final class DatePickerFragment extends RecommenderBaseFragment {

    @Nullable
    private DatePickerActions actions;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, DatePickerFragment$binding$2.INSTANCE);
    private boolean calendarIsCreated;

    @Nullable
    private List<Calendar> dateCalendars;

    @Nullable
    private Calendar endDate;

    @Nullable
    private Calendar previousDate;

    @Nullable
    private Date selectedDate;

    @Nullable
    private Calendar startDate;

    @Inject
    public com.disney.wdpro.commons.x time;
    private int totalEntitlementDays;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(DatePickerFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/DatePickerFragmentBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DatePickerFragment newInstance() {
            return new DatePickerFragment();
        }

        private Companion() {
        }
    }

    private final Calendar add(Calendar calendar, int field, int value) {
        Object objClone = calendar.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar2 = (Calendar) objClone;
        calendar2.add(field, value);
        return calendar2;
    }

    private final boolean areDaysContiguous(Calendar cal1, Calendar cal2) {
        return (cal1 == null || cal2 == null || Math.abs(getTime().f(cal1.getTime(), cal2.getTime())) > 1) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void createCalendar$default(DatePickerFragment datePickerFragment, List list, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            date = null;
        }
        datePickerFragment.createCalendar(list, date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n70.e createRange(Calendar date, int start, int delta) {
        return new n70.e(add(date, 5, start), add(date, 5, start + delta));
    }

    private final DatePickerFragmentBinding getBinding() {
        return (DatePickerFragmentBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<n70.e> getNonSelectableDateRanges() {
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
            if (!areDaysContiguous(calendar5, next)) {
                Object objClone = calendar5.clone();
                Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
                Calendar calendar6 = (Calendar) objClone;
                Object objClone2 = next.clone();
                Intrinsics.checkNotNull(objClone2, "null cannot be cast to non-null type java.util.Calendar");
                Calendar calendar7 = (Calendar) objClone2;
                calendar6.add(5, 1);
                calendar7.add(5, -1);
                arrayList.add(new n70.e(calendar6, calendar7));
            }
            calendar5 = next;
        }
    }

    public final void createCalendar(@Nullable List<? extends n70.e> calendarData, @Nullable Date preSelectedDate) {
        ArrayList arrayList = new ArrayList();
        if (calendarData != null) {
            for (n70.e eVar : calendarData) {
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
        com.disney.wdpro.support.calendar.a aVar = new com.disney.wdpro.support.calendar.a() { // from class: com.disney.wdpro.recommender.core.fragments.DatePickerFragment$createCalendar$adapter$1
            public List<n70.e> getDateRangeListForCategory(n70.c calendarCategoryInformation) {
                Intrinsics.checkNotNullParameter(calendarCategoryInformation, "calendarCategoryInformation");
                String strD = calendarCategoryInformation.d();
                if (Intrinsics.areEqual(strD, RecommenderConstants.NON_SELECTABLE_CATEGORY_NAME)) {
                    DatePickerFragment datePickerFragment = this.this$0;
                    Calendar calendarI = datePickerFragment.getTime().i();
                    Intrinsics.checkNotNullExpressionValue(calendarI, "getCalendar(...)");
                    return CollectionsKt.arrayListOf(new n70.e[]{datePickerFragment.createRange(calendarI, 0, 1)});
                }
                if (Intrinsics.areEqual(strD, RecommenderConstants.SELECTABLE_CATEGORY_NAME)) {
                    return this.this$0.getNonSelectableDateRanges();
                }
                ArrayList arrayListI = com.google.common.collect.n1.i();
                Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
                return arrayListI;
            }
        };
        com.disney.wdpro.support.calendar.configurations.m.a aVarE = new com.disney.wdpro.support.calendar.configurations.m.a().e(getTime().F());
        Calendar calendarI = this.startDate;
        if (calendarI == null) {
            calendarI = getTime().i();
        }
        com.disney.wdpro.support.calendar.configurations.m.a aVarD = aVarE.d(calendarI);
        Calendar calendarI2 = this.endDate;
        if (calendarI2 == null) {
            calendarI2 = getTime().i();
        }
        com.disney.wdpro.support.calendar.configurations.m.a aVarB = aVarD.b(calendarI2);
        List<Calendar> list5 = this.dateCalendars;
        if (list5 == null || !(!list5.isEmpty())) {
            aVarB.g(new n70.c.a().j(RecommenderConstants.NON_SELECTABLE_CATEGORY_NAME).i());
        } else {
            aVarB.c().g(new n70.c.a().j(RecommenderConstants.SELECTABLE_CATEGORY_NAME).i());
        }
        aVarB.a(aVar);
        com.disney.wdpro.support.calendar.configurations.m mVarF = aVarB.f();
        DisneyCalendarView disneyCalendarView = getBinding().dateParkCalendar;
        Intrinsics.checkNotNull(mVarF, "null cannot be cast to non-null type com.disney.wdpro.support.calendar.configurations.CalendarConfiguration");
        disneyCalendarView.configure(mVarF);
        getBinding().dateParkCalendar.setOnDateSelectedListener(new DisneyCalendarView.e() { // from class: com.disney.wdpro.recommender.core.fragments.DatePickerFragment.createCalendar.2
            public boolean onDateSelected(Calendar calendar, n70.c calendarCategoryInformation) {
                DisneyCalendarView disneyCalendarViewFindViewById;
                Intrinsics.checkNotNullParameter(calendar, "calendar");
                DatePickerFragment.this.setSelectedDate(calendar.getTime());
                DatePickerActions actions = DatePickerFragment.this.getActions();
                if (actions != null) {
                    Date time = calendar.getTime();
                    Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
                    actions.onChosenDateChanged(time);
                }
                View view = DatePickerFragment.this.getView();
                if (view != null && (disneyCalendarViewFindViewById = view.findViewById(R.id.date_park_calendar)) != null) {
                    disneyCalendarViewFindViewById.updateSelectedDate(calendar);
                }
                Calendar previousDate = DatePickerFragment.this.getPreviousDate();
                boolean z = false;
                if (previousDate != null && calendar.get(2) == previousDate.get(2)) {
                    z = true;
                }
                boolean z2 = !z;
                DatePickerFragment.this.setPreviousDate(calendar);
                return z2;
            }

            public void onNonSelectableDateTapped() {
            }

            public void onSelectionCleared() {
            }
        });
        if (preSelectedDate != null) {
            this.selectedDate = preSelectedDate;
        }
        Date date = this.selectedDate;
        if (date != null) {
            Calendar calendarI3 = getTime().i();
            calendarI3.setTime(date);
            getBinding().dateParkCalendar.updateSelectedDate(calendarI3);
        }
        this.calendarIsCreated = true;
    }

    @Nullable
    public final DatePickerActions getActions() {
        return this.actions;
    }

    @Nullable
    public final List<Calendar> getDateCalendars() {
        return this.dateCalendars;
    }

    @Nullable
    public final Calendar getEndDate() {
        return this.endDate;
    }

    @Nullable
    public final Calendar getPreviousDate() {
        return this.previousDate;
    }

    @Nullable
    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    @Nullable
    public final Calendar getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final int getTotalEntitlementDays() {
        return this.totalEntitlementDays;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        getBinding().dateParkCalendar.setRootLayoutPadding(0, 0, 0, 0);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.calendarIsCreated = false;
        return inflater.inflate(R.layout.date_picker_fragment, container, false);
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this.calendarIsCreated = false;
    }

    public final void setActions(@Nullable DatePickerActions datePickerActions) {
        this.actions = datePickerActions;
    }

    public final void setDateCalendars(@Nullable List<Calendar> list) {
        this.dateCalendars = list;
    }

    public final void setEndDate(@Nullable Calendar calendar) {
        this.endDate = calendar;
    }

    public final void setPreviousDate(@Nullable Calendar calendar) {
        this.previousDate = calendar;
    }

    public final void setSelectedDate(@Nullable Date date) {
        this.selectedDate = date;
    }

    public final void setStartDate(@Nullable Calendar calendar) {
        this.startDate = calendar;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setTotalEntitlementDays(int i) {
        this.totalEntitlementDays = i;
    }
}
