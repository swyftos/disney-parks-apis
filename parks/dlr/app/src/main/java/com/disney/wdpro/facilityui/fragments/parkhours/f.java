package com.disney.wdpro.facilityui.fragments.parkhours;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.activities.ParkHoursWebViewActivity;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.manager.h0;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class f extends com.disney.wdpro.commons.f implements com.disney.wdpro.facilityui.activities.u {
    private static final String ANALYTICS_PAGE_NAME = "content/apcalendar";
    private static final String APPLY_FILTER_ACTION = "BlockoutDates_ApplyFilter";
    private static final String APPLY_FILTER_CATEGORY = "ParkHoursAndInfo";
    private static final String FILTER_LIST = "s.list2";
    private static final int NUMBER_OF_FILTER_LINES = 10;
    private static final String SELECTED_AA_TYPE = "blockout_aa_type";
    private VistaRadialLoader annualPassLoader;
    private View annualPassLoaderContainer;
    private List<n70.e> blockedOutDateRangeList;
    protected List<ParkHoursHeader.b> blockoutItems;
    private View disclaimer;
    private DisneyCalendarView disneyCalendar;

    @Inject
    protected y0 facilityConfig;
    private ExpandableFlowLayout filterContainer;

    @Inject
    protected com.disney.wdpro.commons.utils.l glueTextUtil;

    @Inject
    protected LiveConfigurations liveConfigurations;
    private im.b navigator;
    private int numberOfBlockoutDays;
    private p2 parkHoursViewModel;
    private ScrollView scrollView;
    private TextView selectAnnualPassTextView;
    private ParkHoursHeader.b selectedAnnualPass;
    private CompoundButton selectedFilterButton;

    @Inject
    protected x time;

    @Inject
    u1.c viewModelFactory;

    class a implements DisneyCalendarView.e {
        a() {
        }

        public boolean onDateSelected(Calendar calendar, n70.c cVar) {
            return false;
        }

        public void onNonSelectableDateTapped() {
            if (com.disney.wdpro.support.util.b.r(f.this.getContext()).w()) {
                f.this.scrollView.scrollTo(0, f.this.disclaimer.getTop());
                f.this.disclaimer.sendAccessibilityEvent(8);
            }
        }

        public void onSelectionCleared() {
        }
    }

    class b extends com.disney.wdpro.support.calendar.a {
        b() {
        }

        public List<n70.e> getDateRangeListForCategory(n70.c cVar) {
            f fVar = f.this;
            return cVar.d().equals(fVar.glueTextUtil.c(fVar.getResources().getString(n2.cb_blocked_out))) ? f.this.blockedOutDateRangeList : n1.i();
        }
    }

    public static /* synthetic */ Unit S() {
        return null;
    }

    public static /* synthetic */ Unit U() {
        return null;
    }

    private void b0(TextView textView) {
        h0 parkHoursConfig = this.facilityConfig.getParkHoursConfig();
        final String strG = parkHoursConfig.g();
        CharSequence charSequenceA = parkHoursConfig.a();
        if (TextUtils.isEmpty(strG) || TextUtils.isEmpty(charSequenceA)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(charSequenceA);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.k0(strG, view);
            }
        });
    }

    private void c0(ViewGroup viewGroup) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        this.selectedFilterButton = null;
    }

    private void clearBlockOutDates() {
        this.blockedOutDateRangeList = n1.i();
    }

    private void e0(ViewGroup viewGroup) {
        String strC = this.glueTextUtil.c(viewGroup.getContext().getResources().getString(n2.just_loading));
        this.annualPassLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(strC, strC, Integer.valueOf(f2.black)), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.c
            public final Object invoke() {
                return f.S();
            }
        }, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.d
            public final Object invoke() {
                return f.U();
            }
        }), new com.disney.wdpro.support.radial_spinner.a("ParkHoursBlackoutCalendarTab", getClass().getSimpleName(), com.disney.wdpro.analytics.t.c.SHIELD, com.disney.wdpro.analytics.t.b.FULL, Collections.EMPTY_MAP));
        this.annualPassLoader.u();
    }

    private void f0() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.add(5, this.numberOfBlockoutDays);
        this.disneyCalendar.configure(new com.disney.wdpro.support.calendar.configurations.a.a().e(this.time.i().getTimeZone()).h(new n70.c.a().j(this.glueTextUtil.c(getResources().getString(n2.cb_good_to_go))).i()).g(new n70.c.a().j(this.glueTextUtil.c(getResources().getString(n2.cb_blocked_out))).i()).b(gregorianCalendar).a(g0()).f());
        this.disneyCalendar.setOnDateSelectedListener(new a());
    }

    private com.disney.wdpro.support.calendar.a g0() {
        return new b();
    }

    private CompoundButton.OnCheckedChangeListener h0() {
        return new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.l0(compoundButton, z);
            }
        };
    }

    private ParkHoursHeader.b i0() {
        CompoundButton compoundButton = this.selectedFilterButton;
        if (compoundButton != null) {
            return (ParkHoursHeader.b) compoundButton.getTag();
        }
        return null;
    }

    private boolean j0(ParkHoursHeader.b bVar) {
        return bVar.getFilterWebViewLink() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(String str, View view) {
        this.navigator.navigate("", new DialogFragmentNavigationEntry.b(new com.disney.wdpro.support.dialog.g.a().e(this.glueTextUtil.c(getString(n2.cb_call)) + Constants.WHITE_SPACE_STRING + str).f(str).d()).f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(CompoundButton compoundButton, boolean z) {
        if (this.selectedFilterButton != compoundButton) {
            ParkHoursHeader.b bVar = (ParkHoursHeader.b) compoundButton.getTag();
            if ((bVar != null ? bVar.getFilterWebViewLink() : null) != null) {
                compoundButton.setChecked(false);
                p0(bVar.getFilterWebViewLink(), bVar.getFilterWebViewTitle());
                return;
            }
            CompoundButton compoundButton2 = this.selectedFilterButton;
            if (compoundButton2 != null) {
                compoundButton2.setChecked(false);
                this.selectedFilterButton.setEnabled(true);
            }
            s0(compoundButton);
            this.parkHoursViewModel.x(this.selectedAnnualPass, this.numberOfBlockoutDays);
        }
    }

    private void m0(List<Date> list) {
        n70.e eVar;
        if (list != null) {
            this.blockedOutDateRangeList = n1.i();
            n70.e eVar2 = null;
            Calendar calendar = null;
            n70.e eVar3 = null;
            for (Date date : list) {
                Calendar calendarI = this.time.i();
                calendarI.setTimeInMillis(date.getTime());
                if (calendar == null || com.disney.wdpro.support.calendar.d.a(calendar, calendarI) != 1) {
                    if (eVar3 != null) {
                        this.blockedOutDateRangeList.add(eVar3);
                    }
                    eVar = new n70.e(calendarI, calendarI);
                } else {
                    eVar = new n70.e(eVar3.b(), calendarI);
                }
                eVar3 = eVar;
                eVar2 = eVar3;
                calendar = calendarI;
            }
            if (eVar2 != null) {
                this.blockedOutDateRangeList.add(eVar2);
            }
        }
        this.disneyCalendar.onDataSetChange();
    }

    private void n0() {
        manage(this.parkHoursViewModel.H()).observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.a
            public final void onChanged(Object obj) {
                this.a.o0((com.disney.wdpro.facilityui.manager.a.C0014a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(com.disney.wdpro.facilityui.manager.a.C0014a c0014a) {
        if (c0014a.isSuccess()) {
            com.disney.wdpro.facilityui.manager.a.b bVar = (com.disney.wdpro.facilityui.manager.a.b) c0014a.getPayload();
            m0(bVar.b());
            q0(this.filterContainer, bVar.c(), bVar.a());
        }
        u0();
        this.annualPassLoaderContainer.setVisibility(8);
        this.annualPassLoader.stop();
    }

    private void p0(String str, String str2) {
        this.navigator.navigate((String) null, new IntentNavigationEntry.b(ParkHoursWebViewActivity.a0(getContext(), str2, str)).withAnimations(new SlidingUpAnimation()).m());
    }

    private void q0(ViewGroup viewGroup, List<ParkHoursHeader.b> list, String str) {
        if (com.disney.wdpro.commons.utils.d.a(list) || list.equals(this.blockoutItems)) {
            return;
        }
        c0(viewGroup);
        this.blockoutItems = list;
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        boolean zIsEmpty = TextUtils.isEmpty(str);
        for (ParkHoursHeader.b bVar : list) {
            ToggleButton toggleButton = (ToggleButton) layoutInflater.inflate(l2.button_park_hour_filter, viewGroup, false);
            CharSequence filterDisplayName = bVar.getFilterDisplayName();
            toggleButton.setTextOff(filterDisplayName);
            toggleButton.setTextOn(filterDisplayName);
            toggleButton.setText(filterDisplayName);
            toggleButton.setTag(bVar);
            toggleButton.setTypeface(com.disney.wdpro.support.font.a.d(getContext()));
            if (!zIsEmpty && bVar.getFilterBlockoutType().equals(str)) {
                toggleButton.toggle();
                s0(toggleButton);
            }
            toggleButton.setOnCheckedChangeListener(h0());
            if (this.selectedFilterButton == null && zIsEmpty && j0(bVar)) {
                toggleButton.toggle();
            }
            t0(toggleButton, bVar);
            viewGroup.addView(toggleButton);
        }
        r0(getView());
    }

    private void r0(View view) {
        this.selectAnnualPassTextView.setContentDescription(new com.disney.wdpro.support.accessibility.d(view.getContext()).f(this.selectAnnualPassTextView.getText().toString()).m(String.format(this.glueTextUtil.c(getString(n2.cb_accessibility_items_in_list)), Integer.valueOf(this.blockoutItems.size()))).toString());
    }

    private void s0(CompoundButton compoundButton) {
        this.selectedFilterButton = compoundButton;
        compoundButton.setEnabled(false);
        this.selectedAnnualPass = i0();
    }

    private void t0(ToggleButton toggleButton, ParkHoursHeader.b bVar) {
        toggleButton.setContentDescription(new com.disney.wdpro.support.accessibility.d(getContext()).j(this.blockoutItems.indexOf(bVar) + 1, this.blockoutItems.size()).toString());
    }

    private void u0() {
        if (getUserVisibleHint()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calendar:");
            ParkHoursHeader.b bVarI0 = i0();
            if (bVarI0 != null) {
                sb.append(bVarI0.getFilterBlockoutType());
            }
            ((com.disney.wdpro.commons.f) this).analyticsHelper.e(APPLY_FILTER_ACTION, new Map.Entry[]{q1.m(AnalyticsConstants.LINK_CATEGORY, APPLY_FILTER_CATEGORY), q1.m(FILTER_LIST, sb.toString())});
        }
    }

    @Override // com.disney.wdpro.facilityui.activities.u
    public String I() {
        return ANALYTICS_PAGE_NAME;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() instanceof im.b) {
            this.navigator = requireActivity();
            return;
        }
        throw new IllegalStateException("Activity must extends " + im.b.class.getName());
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.parkHoursViewModel = (p2) v1.f(getActivity(), this.viewModelFactory).a(p2.class);
        this.numberOfBlockoutDays = this.liveConfigurations.getParkDaysToShow();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(l2.fragment_park_hours_blockout_calendar, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(j2.blocked_out_calendar_assistance);
        this.scrollView = (ScrollView) viewInflate.findViewById(j2.block_out_scroll_container);
        this.filterContainer = viewInflate.findViewById(j2.filter_container);
        this.disneyCalendar = viewInflate.findViewById(j2.ap_block_out_calendar);
        this.disclaimer = viewInflate.findViewById(j2.blocked_out_calendar_disclaimer);
        this.selectAnnualPassTextView = (TextView) viewInflate.findViewById(j2.tv_select_annual_pass);
        this.filterContainer.setNotCollapsibleLines(10);
        this.selectAnnualPassTextView.setTypeface(com.disney.wdpro.support.font.a.e(getContext()), 1);
        this.annualPassLoaderContainer = viewInflate.findViewById(j2.annual_pass_loader_container);
        this.annualPassLoader = viewInflate.findViewById(j2.annual_pass_loader);
        e0(viewGroup);
        clearBlockOutDates();
        f0();
        b0(textView);
        if (bundle != null) {
            this.selectedAnnualPass = (ParkHoursHeader.b) bundle.getSerializable(SELECTED_AA_TYPE);
            this.blockoutItems = null;
        }
        n0();
        this.parkHoursViewModel.x(this.selectedAnnualPass, this.numberOfBlockoutDays);
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ParkHoursHeader.b bVar = this.selectedAnnualPass;
        if (bVar != null) {
            bundle.putSerializable(SELECTED_AA_TYPE, bVar);
        }
    }
}
