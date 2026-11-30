package com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.android.mdx.application.MdxApplication;
import com.disney.wdpro.android.mdx.application.di.r8;
import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem;
import com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem;
import com.disney.wdpro.android.mdx.views.ScrollViewMdx;
import com.disney.wdpro.android.mdx.views.time_picker.TimeRecyclerView;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.view.SimpleDividerItemDecoration;
import com.disney.wdpro.dinecheckin.services.checkin.model.TimeExtensionsUtil;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.facilityui.viewmodels.r2;
import com.disney.wdpro.facilityui.viewmodels.s2;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.util.f0;
import com.google.common.base.s;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import vk.g;
import vk.i;

/* JADX INFO: loaded from: classes33.dex */
public class e extends com.disney.wdpro.commons.f implements com.disney.wdpro.android.mdx.views.time_picker.c.InterfaceC0015c {
    private static final int ANIMATION_TRANSLATE_TIME = 200;
    private static final String BANNER_ALERT_DIALOG = "Alert_dialog";
    private static final int CALENDAR_LOAD_TIME = 1000;
    public static final String EXTRA_EVENT_TO_EDIT = "event_to_edit";
    public static final String EXTRA_IS_EDIT_MODE = "is_edit_mode";
    private bn.b actionListener;
    private Button addToMyPlansButton;
    private DisneyCalendarView disneyCalendar;
    private Calendar eventTime;
    private Facility facility;
    private p facilityUiManager;
    private boolean isNotPreselectedDate;

    @Inject
    protected LiveConfigurations liveConfigurations;
    private LinearLayout loaderContainerAvailableTimes;
    private TextView loaderLabelAvailableTimes;
    private View loaderSavingPlan;
    private MdxApplication mdxApplication;
    private com.disney.wdpro.android.mdx.business.my_plan.e myPlansManager;
    private NonBookableItem nonBookableItem;
    private ScrollViewMdx scrollView;

    @Inject
    s2 selectDateAndTimeViewModel;
    public Date selectedDate;
    private x time;
    private com.disney.wdpro.android.mdx.views.time_picker.c timeAdapter;
    private LinearLayout timeAvailableContainer;
    private View timeTitle;
    private LinearLayout warningContainer;

    class a implements DisneyCalendarView.e {
        a() {
        }

        public boolean onDateSelected(Calendar calendar, n80.c cVar) {
            e.this.selectedDate = calendar.getTime();
            e.this.eventTime.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
            e.this.eventTime.setTime(e.this.selectedDate);
            e.this.nonBookableItem.setStartDateTime(e.this.eventTime.getTime());
            e.this.nonBookableItem.setEndDateTime(e.this.eventTime.getTime());
            e.this.O0(false);
            e.this.M0(true);
            e eVar = e.this;
            eVar.selectDateAndTimeViewModel.t(eVar.eventTime.getTime(), e.this.facility.getId());
            e eVar2 = e.this;
            eVar2.D0(eVar2.selectedDate);
            return true;
        }

        public void onNonSelectableDateTapped() {
        }

        public void onSelectionCleared() {
        }
    }

    private void C0() {
        getView().postDelayed(new Runnable() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.w0();
            }
        }, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0(Date date) {
        if (this.isNotPreselectedDate) {
            k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
            Map.Entry entryM = t1.m("Cal.date", this.time.h(date, TimeExtensionsUtil.SERVICE_YEAR_MONTH_DAY_WITH_SLASH));
            x xVar = this.time;
            kVar.e("Calendar", new Map.Entry[]{entryM, t1.m("Cal.window", String.valueOf(xVar.f(xVar.w(), date)))});
        }
        this.isNotPreselectedDate = true;
    }

    private void E0() {
        if (this.facility != null) {
            ((com.disney.wdpro.commons.f) this).analyticsHelper.i("tools/myplans/addplan", getClass().getSimpleName(), new Map.Entry[]{t1.m("onesourceid", this.facility.getId().split(";")[0]), t1.m("entity.type", this.facility.getType().name()), t1.m(AnalyticsContextDataConstants.PAGE_DETAIL_NAME, this.facility.getName())});
        }
    }

    private void F0(boolean z) {
        this.addToMyPlansButton.setEnabled(z);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.m(m.a(getString(vk.k.add_to_my_plans)));
        if (!z) {
            dVar.k(vk.k.accessibility_my_plans_add_button_hint);
        }
        this.addToMyPlansButton.setContentDescription(dVar.toString());
    }

    private void G0(View view) {
        int myPlansDaysToShow = this.liveConfigurations.getMyPlansDaysToShow();
        Calendar calendarI = this.time.i();
        calendarI.add(5, myPlansDaysToShow);
        DisneyCalendarView disneyCalendarViewFindViewById = view.findViewById(g.add_my_plans_magic_calendar);
        this.disneyCalendar = disneyCalendarViewFindViewById;
        disneyCalendarViewFindViewById.setImportantForAccessibility(4);
        this.disneyCalendar.configure(new com.disney.wdpro.support.calendar.configurations.m.a().e(calendarI.getTimeZone()).b(calendarI).i().f());
        this.disneyCalendar.setOnDateSelectedListener(new a());
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.x0();
            }
        }, 1000L);
    }

    private void K0(int i, int i2, Banner.a aVar) {
        Banner.b bVar = new Banner.b(m.a(getString(i2)), BANNER_ALERT_DIALOG, requireActivity());
        bVar.g().C(m.a(getString(i))).w(aVar);
        Banner.showBanner(bVar, getFragmentManager(), BANNER_ALERT_DIALOG);
    }

    private void L0(boolean z) {
        this.loaderSavingPlan.setVisibility(z ? 0 : 4);
        if (!z) {
            f0.i(this.addToMyPlansButton, 200);
        } else {
            f0.a(this.addToMyPlansButton, 200);
            C0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(boolean z) {
        this.loaderContainerAvailableTimes.setVisibility(z ? 0 : 4);
        this.timeAvailableContainer.setVisibility(z ? 4 : 0);
        F0(false);
        this.loaderLabelAvailableTimes.setText(m.a(getString(vk.k.loading_available_times_label)));
        if (z) {
            C0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O0(boolean z) {
        this.timeAvailableContainer.setVisibility(z ? 4 : 0);
        this.warningContainer.setVisibility(z ? 0 : 4);
        if (z) {
            com.disney.wdpro.support.util.b.u(getContext()).B(this.warningContainer);
        }
    }

    private void P0() {
        this.selectDateAndTimeViewModel.getUiState().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans.c
            public final void onChanged(Object obj) {
                this.a.y0((r2) obj);
            }
        });
    }

    private void Q0() {
        if (this.facility == null || this.selectedDate == null || this.eventTime == null) {
            return;
        }
        k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        String simpleName = getClass().getSimpleName();
        Map.Entry entryM = t1.m("booking.date", this.time.h(this.selectedDate, TimeExtensionsUtil.SERVICE_YEAR_MONTH_DAY_WITH_SLASH));
        x xVar = this.time;
        kVar.i("tools/myplans/addplan/confirmation", simpleName, new Map.Entry[]{entryM, t1.m("booking.window", String.valueOf(xVar.f(xVar.w(), this.selectedDate))), t1.m("booking.time", this.time.D().format(this.eventTime.getTime())), t1.m("onesourceid", this.facility.getId().split(";")[0]), t1.m("entity.type", this.facility.getType().name()), t1.m(AnalyticsContextDataConstants.PAGE_DETAIL_NAME, this.facility.getName())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        ArrayList arrayListI = q1.i();
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData();
        arrayListI.add(userMinimumProfile.getXid());
        this.nonBookableItem.setOwnerId(userMinimumProfile.getXid());
        L0(true);
        this.myPlansManager.l(this.nonBookableItem, arrayListI);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("AddToPlansSubmit", new Map.Entry[]{t1.m(AnalyticsContextDataConstants.LINK_CATEGORY, "MyPlans")});
    }

    private ArrayList<com.disney.wdpro.android.mdx.views.time_picker.d> t0(List<Schedule> list) {
        ArrayList<com.disney.wdpro.android.mdx.views.time_picker.d> arrayListI = q1.i();
        Calendar calendarI = this.time.i();
        for (Schedule schedule : list) {
            Calendar calendarX = this.time.x();
            calendarX.setTimeInMillis(schedule.getStartDate());
            if (calendarX.after(calendarI)) {
                com.disney.wdpro.android.mdx.views.time_picker.d dVar = new com.disney.wdpro.android.mdx.views.time_picker.d(calendarX, this.time);
                if (!arrayListI.contains(dVar)) {
                    arrayListI.add(dVar);
                }
            }
        }
        return arrayListI;
    }

    public static Bundle u0(ItineraryItem itineraryItem, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(EXTRA_IS_EDIT_MODE, z);
        bundle.putSerializable(EXTRA_EVENT_TO_EDIT, itineraryItem);
        return bundle;
    }

    private void v0() {
        this.disneyCalendar.setVisibility(4);
        this.timeAvailableContainer.setVisibility(4);
        this.addToMyPlansButton.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0() {
        ScrollViewMdx scrollViewMdx = this.scrollView;
        scrollViewMdx.smoothScrollTo(0, scrollViewMdx.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0() {
        this.disneyCalendar.setImportantForAccessibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(r2 r2Var) {
        M0(false);
        if (!(r2Var instanceof r2.b)) {
            if (r2Var instanceof r2.c) {
                O0(true);
            }
        } else {
            ArrayList<com.disney.wdpro.android.mdx.views.time_picker.d> arrayListT0 = t0(((r2.b) r2Var).a());
            if (com.disney.wdpro.commons.utils.d.a(arrayListT0)) {
                O0(true);
            } else {
                com.disney.wdpro.support.util.b.u(getContext()).B(this.timeTitle);
                this.timeAdapter.setItems(arrayListT0);
            }
        }
    }

    public static e z0(gp.x xVar, boolean z) {
        NonBookableItem nonBookableItem = new NonBookableItem();
        nonBookableItem.setFacilityId(xVar.getBaseFacilityId());
        nonBookableItem.setName(xVar.getName());
        Bundle bundleU0 = u0(nonBookableItem, z);
        e eVar = new e();
        eVar.setArguments(bundleU0);
        return eVar;
    }

    @Subscribe
    public void A0(p.e eVar) {
        if (eVar.getPayload() == null) {
            v0();
            return;
        }
        this.facility = (Facility) eVar.getPayload();
        E0();
        if (com.disney.wdpro.support.util.b.u(getContext()).z()) {
            return;
        }
        this.disneyCalendar.setSelectedDate(this.eventTime);
    }

    @Subscribe
    public void B0(com.disney.wdpro.android.mdx.business.my_plan.e.d dVar) {
        L0(false);
        if (!dVar.isSuccess()) {
            K0(vk.k.add_to_my_plans_error_title, vk.k.my_plan_add_event_error, Banner.a.MESSAGE);
        } else {
            this.actionListener.navigate((String) null, new IntentNavigationEntry.b(new Intent(getContext(), (Class<?>) FinderActivity.class)).o().q().m());
            Q0();
        }
    }

    @Override // com.disney.wdpro.android.mdx.views.time_picker.c.InterfaceC0015c
    public void Z(Calendar calendar) {
        this.eventTime.set(10, calendar.get(10));
        this.eventTime.set(12, calendar.get(12));
        this.eventTime.set(13, 0);
        this.eventTime.set(9, calendar.get(9));
        this.nonBookableItem.setStartDateTime(this.eventTime.getTime());
        this.nonBookableItem.setEndDateTime(this.eventTime.getTime());
        F0(true);
        com.disney.wdpro.support.util.b.u(getContext()).A(this.addToMyPlansButton, 200);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.nonBookableItem = (NonBookableItem) getArguments().getSerializable(EXTRA_EVENT_TO_EDIT);
        MdxApplication applicationContext = requireActivity().getApplicationContext();
        this.mdxApplication = applicationContext;
        r8 r8VarY = applicationContext.Y();
        r8VarY.g(this);
        this.time = r8VarY.getTime();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(i.add_to_my_plan_select_date_time, viewGroup, false);
        this.loaderContainerAvailableTimes = (LinearLayout) viewInflate.findViewById(g.loading_available_times);
        this.loaderLabelAvailableTimes = (TextView) viewInflate.findViewById(g.loader_add_my_plans_label);
        this.loaderSavingPlan = viewInflate.findViewById(g.saving_plan_loading);
        this.timeAvailableContainer = (LinearLayout) viewInflate.findViewById(g.container_time_available);
        this.warningContainer = (LinearLayout) viewInflate.findViewById(g.add_plans_warning_container);
        Button button = (Button) viewInflate.findViewById(g.add_to_my_plans_button);
        this.addToMyPlansButton = button;
        button.setText(m.a(getString(vk.k.add_to_my_plans)));
        this.scrollView = (ScrollViewMdx) viewInflate.findViewById(g.scroll_add_to_my_plans);
        P0();
        G0(viewInflate);
        this.timeTitle = viewInflate.findViewById(g.add_my_plans_available_time_title);
        TimeRecyclerView timeRecyclerView = (TimeRecyclerView) viewInflate.findViewById(g.add_my_plans_available_time_list);
        com.disney.wdpro.android.mdx.views.time_picker.c cVar = new com.disney.wdpro.android.mdx.views.time_picker.c(requireActivity(), timeRecyclerView);
        this.timeAdapter = cVar;
        cVar.l0(this);
        int dimensionPixelSize = getResources().getDimensionPixelSize(vk.d.margin_medium);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity(), 0, false);
        SimpleDividerItemDecoration simpleDividerItemDecoration = new SimpleDividerItemDecoration(dimensionPixelSize);
        timeRecyclerView.setLayoutManager(linearLayoutManager);
        timeRecyclerView.addItemDecoration(simpleDividerItemDecoration);
        timeRecyclerView.setAdapter(this.timeAdapter);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.a(vk.k.accessibility_alert_prefix).f(m.a(getString(vk.k.warning_loading_times_label)));
        this.warningContainer.setContentDescription(dVar.toString());
        this.addToMyPlansButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(view);
            }
        });
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        s.z(getActivity() instanceof bn.b, "Parent activity must implement NavigationExecutor interface.");
        this.actionListener = requireActivity();
        Calendar calendarI = this.time.i();
        this.eventTime = calendarI;
        this.nonBookableItem.setStartDateTime(calendarI.getTime());
        this.nonBookableItem.setEndDateTime(this.eventTime.getTime());
        Calendar calendarX = this.time.x();
        this.eventTime = calendarX;
        calendarX.setTime(this.nonBookableItem.getStartDateTime());
        if (this.nonBookableItem.getFacilityId() != null) {
            p pVarE = this.mdxApplication.q().e();
            this.facilityUiManager = pVarE;
            pVarE.b(this.nonBookableItem.getFacilityId());
            this.myPlansManager = this.mdxApplication.s().a();
            this.nonBookableItem.setOwnerId(((UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData()).getXid());
        } else {
            v0();
        }
        requireActivity().setTitle(m.a(getString(vk.k.title_add_to_my_plans)));
    }
}
