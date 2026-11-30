package ot;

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
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import com.google.common.collect.u0;
import com.google.common.collect.v0;
import iu.p2;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ls.f2;
import ls.j2;
import ls.l2;
import ls.n2;
import qt.g0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class f extends com.disney.wdpro.commons.f implements ms.u {
    private VistaRadialLoader annualPassLoader;
    private View annualPassLoaderContainer;
    private List<x70.e> blockedOutDateRangeList;
    protected List<ParkHoursHeader.b> blockoutItems;
    private View disclaimer;
    private DisneyCalendarView disneyCalendar;

    @Inject
    protected y0 facilityConfig;
    private ExpandableFlowLayout filterContainer;

    @Inject
    protected bp.l glueTextUtil;

    @Inject
    protected LiveConfigurations liveConfigurations;
    private vo.b navigator;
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

        public void b() {
            if (v80.b.k(f.this.getContext()).o()) {
                f.this.scrollView.scrollTo(0, f.this.disclaimer.getTop());
                f.this.disclaimer.sendAccessibilityEvent(8);
            }
        }

        public boolean c(Calendar calendar, x70.c cVar) {
            return false;
        }

        public void e() {
        }
    }

    class b extends com.disney.wdpro.support.calendar.a {
        b() {
        }

        public List<x70.e> b(x70.c cVar) {
            f fVar = f.this;
            return cVar.c().equals(fVar.glueTextUtil.c(fVar.getResources().getString(n2.cb_blocked_out))) ? f.this.blockedOutDateRangeList : u0.h();
        }
    }

    private void A2(ViewGroup viewGroup) {
        String strC = this.glueTextUtil.c(viewGroup.getContext().getResources().getString(n2.just_loading));
        this.annualPassLoader.q(new r80.g("genie_loader.json", new r80.i(strC, strC, Integer.valueOf(f2.black)), r80.h.LARGE, r80.f.STACKED, r80.d.LOTTIE, new Function0() { // from class: ot.c
            public final Object invoke() {
                return f.q2();
            }
        }, new Function0() { // from class: ot.d
            public final Object invoke() {
                return f.s2();
            }
        }), new r80.a("ParkHoursBlackoutCalendarTab", getClass().getSimpleName(), qm.r.c.SHIELD, qm.r.b.FULL, Collections.EMPTY_MAP));
        this.annualPassLoader.B();
    }

    private void B2() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.add(5, this.numberOfBlockoutDays);
        this.disneyCalendar.o(new u70.a.a().e(this.time.h().getTimeZone()).h(new x70.c.a().h(this.glueTextUtil.c(getResources().getString(n2.cb_good_to_go))).g()).g(new x70.c.a().h(this.glueTextUtil.c(getResources().getString(n2.cb_blocked_out))).g()).b(gregorianCalendar).a(C2()).f());
        this.disneyCalendar.setOnDateSelectedListener(new a());
    }

    private com.disney.wdpro.support.calendar.a C2() {
        return new b();
    }

    private CompoundButton.OnCheckedChangeListener D2() {
        return new CompoundButton.OnCheckedChangeListener() { // from class: ot.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.H2(compoundButton, z);
            }
        };
    }

    private ParkHoursHeader.b E2() {
        CompoundButton compoundButton = this.selectedFilterButton;
        if (compoundButton != null) {
            return (ParkHoursHeader.b) compoundButton.getTag();
        }
        return null;
    }

    private boolean F2(ParkHoursHeader.b bVar) {
        return bVar.getFilterWebViewLink() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G2(String str, View view) {
        this.navigator.navigate("", new DialogFragmentNavigationEntry.b(new com.disney.wdpro.support.dialog.g.a().e(this.glueTextUtil.c(getString(n2.cb_call)) + " " + str).f(str).d()).build2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H2(CompoundButton compoundButton, boolean z) {
        if (this.selectedFilterButton != compoundButton) {
            ParkHoursHeader.b bVar = (ParkHoursHeader.b) compoundButton.getTag();
            if ((bVar != null ? bVar.getFilterWebViewLink() : null) != null) {
                compoundButton.setChecked(false);
                L2(bVar.getFilterWebViewLink(), bVar.getFilterWebViewTitle());
                return;
            }
            CompoundButton compoundButton2 = this.selectedFilterButton;
            if (compoundButton2 != null) {
                compoundButton2.setChecked(false);
                this.selectedFilterButton.setEnabled(true);
            }
            O2(compoundButton);
            this.parkHoursViewModel.K(this.selectedAnnualPass, this.numberOfBlockoutDays);
        }
    }

    private void I2(List<Date> list) {
        x70.e eVar;
        if (list != null) {
            this.blockedOutDateRangeList = u0.h();
            x70.e eVar2 = null;
            Calendar calendar = null;
            x70.e eVar3 = null;
            for (Date date : list) {
                Calendar calendarH = this.time.h();
                calendarH.setTimeInMillis(date.getTime());
                if (calendar == null || t70.c.a(calendar, calendarH) != 1) {
                    if (eVar3 != null) {
                        this.blockedOutDateRangeList.add(eVar3);
                    }
                    eVar = new x70.e(calendarH, calendarH);
                } else {
                    eVar = new x70.e(eVar3.b(), calendarH);
                }
                eVar3 = eVar;
                eVar2 = eVar3;
                calendar = calendarH;
            }
            if (eVar2 != null) {
                this.blockedOutDateRangeList.add(eVar2);
            }
        }
        this.disneyCalendar.v();
    }

    private void J2() {
        manage(this.parkHoursViewModel.U()).observe(getViewLifecycleOwner(), new s0() { // from class: ot.a
            public final void onChanged(Object obj) {
                this.a.K2((qt.a.C0119a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K2(qt.a.C0119a c0119a) {
        if (c0119a.isSuccess()) {
            qt.a.b bVar = (qt.a.b) c0119a.getPayload();
            I2(bVar.b());
            M2(this.filterContainer, bVar.c(), bVar.a());
        }
        Q2();
        this.annualPassLoaderContainer.setVisibility(8);
        this.annualPassLoader.stop();
    }

    private void L2(String str, String str2) {
        this.navigator.navigate(null, new IntentNavigationEntry.b(ParkHoursWebViewActivity.U1(getContext(), str2, str)).withAnimations(new SlidingUpAnimation()).build());
    }

    private void M2(ViewGroup viewGroup, List<ParkHoursHeader.b> list, String str) {
        if (bp.d.a(list) || list.equals(this.blockoutItems)) {
            return;
        }
        z2(viewGroup);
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
            toggleButton.setTypeface(com.disney.wdpro.support.font.a.c(getContext()));
            if (!zIsEmpty && bVar.getFilterBlockoutType().equals(str)) {
                toggleButton.toggle();
                O2(toggleButton);
            }
            toggleButton.setOnCheckedChangeListener(D2());
            if (this.selectedFilterButton == null && zIsEmpty && F2(bVar)) {
                toggleButton.toggle();
            }
            P2(toggleButton, bVar);
            viewGroup.addView(toggleButton);
        }
        N2(getView());
    }

    private void N2(View view) {
        this.selectAnnualPassTextView.setContentDescription(new k70.d(view.getContext()).e(this.selectAnnualPassTextView.getText().toString()).l(String.format(this.glueTextUtil.c(getString(n2.cb_accessibility_items_in_list)), Integer.valueOf(this.blockoutItems.size()))).toString());
    }

    private void O2(CompoundButton compoundButton) {
        this.selectedFilterButton = compoundButton;
        compoundButton.setEnabled(false);
        this.selectedAnnualPass = E2();
    }

    private void P2(ToggleButton toggleButton, ParkHoursHeader.b bVar) {
        toggleButton.setContentDescription(new k70.d(getContext()).i(this.blockoutItems.indexOf(bVar) + 1, this.blockoutItems.size()).toString());
    }

    private void Q2() {
        if (getUserVisibleHint()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calendar:");
            ParkHoursHeader.b bVarE2 = E2();
            if (bVarE2 != null) {
                sb.append(bVarE2.getFilterBlockoutType());
            }
            this.analyticsHelper.e("BlockoutDates_ApplyFilter", v0.k("link.category", "ParkHoursAndInfo"), v0.k("s.list2", sb.toString()));
        }
    }

    public static /* synthetic */ Unit q2() {
        return null;
    }

    public static /* synthetic */ Unit s2() {
        return null;
    }

    private void x2(TextView textView) {
        g0 g0VarG = this.facilityConfig.g();
        final String strG = g0VarG.g();
        CharSequence charSequenceA = g0VarG.a();
        if (TextUtils.isEmpty(strG) || TextUtils.isEmpty(charSequenceA)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(charSequenceA);
        textView.setOnClickListener(new View.OnClickListener() { // from class: ot.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.G2(strG, view);
            }
        });
    }

    private void y2() {
        this.blockedOutDateRangeList = u0.h();
    }

    private void z2(ViewGroup viewGroup) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        this.selectedFilterButton = null;
    }

    @Override // ms.u
    public String L1() {
        return "content/apcalendar";
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() instanceof vo.b) {
            this.navigator = requireActivity();
            return;
        }
        throw new IllegalStateException("Activity must extends " + vo.b.class.getName());
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.parkHoursViewModel = (p2) v1.d(getActivity(), this.viewModelFactory).a(p2.class);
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
        this.selectAnnualPassTextView.setTypeface(com.disney.wdpro.support.font.a.d(getContext()), 1);
        this.annualPassLoaderContainer = viewInflate.findViewById(j2.annual_pass_loader_container);
        this.annualPassLoader = viewInflate.findViewById(j2.annual_pass_loader);
        A2(viewGroup);
        y2();
        B2();
        x2(textView);
        if (bundle != null) {
            this.selectedAnnualPass = (ParkHoursHeader.b) bundle.getSerializable("blockout_aa_type");
            this.blockoutItems = null;
        }
        J2();
        this.parkHoursViewModel.K(this.selectedAnnualPass, this.numberOfBlockoutDays);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ParkHoursHeader.b bVar = this.selectedAnnualPass;
        if (bVar != null) {
            bundle.putSerializable("blockout_aa_type", bVar);
        }
    }
}
