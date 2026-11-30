package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.CalendarData;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.BlockoutCalendar;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManagerImpl;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.HybridCalendarView;
import com.google.common.collect.n1;
import com.google.common.collect.x0;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class CalendarDelegate implements TicketsAndPassesViewDelegate {
    private static final String KEY_STATIC_BLOCKOUT_CALENDAR_DESCRIPTION = "mobileBlockoutDatesDescription";
    private static final String MOBILE_HEADER = "mobileHeader";
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private View blockOutInfoView;
    private com.disney.wdpro.support.calendar.a calendarCategoryAdapter;
    private CalendarData calendarData;
    private String calendarId = "";
    private final DisneyCalendarView.e calendarOnDateSelectedListener;
    private CouchbaseResourceManager couchbaseResourceManager;
    private Entitlement currentEntitlement;
    private DisneyCalendarView disneyCalendarView;
    private View monthCalendarView;
    private LinearLayout monthViewCalendarContainer;
    private TextView monthViewCalendarTitle;
    private ViewGroup parentView;
    protected RemoteConfiguration remoteConfiguration;
    private HybridCalendarView staticCalendarView;
    private TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private x time;
    private TextView tvBlockOutInfoText;

    public CalendarDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, x xVar, CalendarData calendarData, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, CouchbaseResourceManager couchbaseResourceManager) {
        DisneyCalendarView.e eVar = new DisneyCalendarView.e() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.CalendarDelegate.2
            public boolean onDateSelected(Calendar calendar, n70.c cVar) {
                return false;
            }

            public void onNonSelectableDateTapped() {
                View viewFindViewById;
                if (CalendarDelegate.this.currentEntitlement instanceof AnnualPassEntitlement) {
                    viewFindViewById = CalendarDelegate.this.parentView.getRootView().findViewById(R.id.txt_my_passport_info);
                } else {
                    viewFindViewById = CalendarDelegate.this.parentView.getRootView().findViewById(R.id.txt_policy_title).getVisibility() == 8 ? CalendarDelegate.this.parentView.getRootView().findViewById(R.id.txt_fine_print) : CalendarDelegate.this.parentView.getRootView().findViewById(R.id.txt_policy_title);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.sendAccessibilityEvent(8);
                }
            }

            public void onSelectionCleared() {
            }
        };
        this.calendarOnDateSelectedListener = eVar;
        this.calendarData = calendarData;
        this.parentView = viewGroup;
        this.time = xVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.couchbaseResourceManager = couchbaseResourceManager;
        View viewInflate = layoutInflater.inflate(R.layout.include_calendar_month_view, viewGroup, false);
        this.monthCalendarView = viewInflate;
        this.monthViewCalendarContainer = (LinearLayout) viewInflate.findViewById(R.id.calendar_container);
        this.monthViewCalendarTitle = (TextView) this.monthCalendarView.findViewById(R.id.txt_tickets_valid_dates);
        LinearLayout linearLayout = (LinearLayout) this.monthCalendarView.findViewById(R.id.root_container);
        View viewInflate2 = layoutInflater.inflate(R.layout.include_block_out_info_view, (ViewGroup) linearLayout, false);
        this.blockOutInfoView = viewInflate2;
        this.tvBlockOutInfoText = (TextView) viewInflate2.findViewById(R.id.tv_block_out_info);
        View disneyCalendarView = new DisneyCalendarView(viewGroup.getContext());
        this.disneyCalendarView = disneyCalendarView;
        this.monthViewCalendarContainer.addView(disneyCalendarView);
        this.staticCalendarView = new HybridCalendarView(viewGroup.getContext());
        this.monthViewCalendarContainer.setVisibility(0);
        Calendar calendarI = xVar.i();
        calendarI.add(2, 12);
        this.calendarCategoryAdapter = getBlockoutCalendarAdapter();
        this.disneyCalendarView.setOnDateSelectedListener(eVar);
        if (viewGroup.getContext() instanceof HybridCalendarView.HybridCalendarListener) {
            this.staticCalendarView.setHybridCalendarListener((HybridCalendarView.HybridCalendarListener) viewGroup.getContext());
        }
        initCalendar(calendarI);
        viewGroup.addView(this.monthCalendarView);
        this.monthViewCalendarContainer.addView(this.staticCalendarView);
        linearLayout.addView(this.blockOutInfoView);
        if (ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR) {
            this.tvBlockOutInfoText.setText(couchbaseResourceManager.getBlockoutCalendarString("blockoutCalendarLegendInfoText"));
        }
    }

    private void displayCalendar(Entitlement entitlement, CalendarData calendarData, String str) {
        this.currentEntitlement = entitlement;
        this.calendarId = str;
        Feature calendarLinkFeature = getCalendarLinkFeature(calendarData.getStaticCalendarLinksMap(), str);
        if (!this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForStaticAPBlockoutCalendar", String.class), false) || calendarLinkFeature == null) {
            this.staticCalendarView.setVisibility(8);
            displayNativeCalendar(calendarData, str);
        } else {
            this.disneyCalendarView.setVisibility(8);
            displayStaticCalendar(calendarLinkFeature);
        }
    }

    private void displayNativeCalendar(CalendarData calendarData, String str) {
        boolean zB = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForBlockoutCalendar", String.class), false);
        if (calendarData.getBlockoutDatesMap().get(str) == null || calendarData.getBlockoutEndDatesMap().get(str) == null || !zB) {
            hideCalendar();
            return;
        }
        this.monthViewCalendarTitle.setText(this.couchbaseResourceManager.getBlockoutCalendarString("blockoutCalendarTitle"));
        this.disneyCalendarView.setEndDate((Calendar) calendarData.getBlockoutEndDatesMap().get(str));
        showCalendar();
    }

    private void displayStaticCalendar(Feature feature) {
        this.monthViewCalendarTitle.setText(this.couchbaseResourceManager.getBlockoutCalendarString("blockoutCalendarTitle"));
        this.monthViewCalendarContainer.setVisibility(0);
        this.monthViewCalendarTitle.setVisibility(0);
        this.staticCalendarView.setVisibility(0);
        this.staticCalendarView.setDescription(((Description) ((Map) feature.getDescriptions().c()).get(KEY_STATIC_BLOCKOUT_CALENDAR_DESCRIPTION)).getText());
        this.staticCalendarView.setHeaderDescription(((Description) ((Map) feature.getDescriptions().c()).get(MOBILE_HEADER)).getText());
        this.staticCalendarView.setStaticCalendarLink((String) feature.getValue().c());
    }

    private com.disney.wdpro.support.calendar.a getBlockoutCalendarAdapter() {
        return new com.disney.wdpro.support.calendar.a() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.CalendarDelegate.1
            private boolean hasBlockoutCategoryName(n70.c cVar) {
                return CalendarDelegate.this.couchbaseResourceManager.getBlockoutCalendarString("blockoutCalendarBlockedOut").equals(cVar.d());
            }

            private boolean isCalendarIdHasBlockoutDates() {
                return CalendarDelegate.this.calendarData.getBlockoutDatesMap().get(CalendarDelegate.this.calendarId) != null;
            }

            public List<n70.e> getDateRangeListForCategory(n70.c cVar) {
                return (hasBlockoutCategoryName(cVar) && isCalendarIdHasBlockoutDates()) ? (List) CalendarDelegate.this.calendarData.getBlockoutDatesMap().get(CalendarDelegate.this.calendarId) : n1.i();
            }
        };
    }

    private Feature getCalendarLinkFeature(x0<String, Feature> x0Var, String str) {
        if (x0Var != null) {
            if (x0Var.containsKey(CalendarDataManagerImpl.CALENDAR_LINK + str)) {
                Feature feature = (Feature) x0Var.get(CalendarDataManagerImpl.CALENDAR_LINK + str);
                if (feature.getValue().d() && feature.getDescriptions().d()) {
                    return feature;
                }
            }
        }
        return null;
    }

    private void hideCalendar() {
        this.monthViewCalendarContainer.setVisibility(8);
        this.monthViewCalendarTitle.setVisibility(8);
        this.disneyCalendarView.setVisibility(8);
        this.blockOutInfoView.setVisibility(8);
    }

    private void initCalendar(Calendar calendar) {
        this.disneyCalendarView.configure(new com.disney.wdpro.support.calendar.configurations.a.a().e(this.time.i().getTimeZone()).h(new n70.c.a().j(this.couchbaseResourceManager.getBlockoutCalendarString("blockoutCalendarGoodToGo")).i()).g(new n70.c.a().j(this.couchbaseResourceManager.getBlockoutCalendarString("blockoutCalendarBlockedOut")).i()).b(calendar).a(this.calendarCategoryAdapter).f());
        this.calendarCategoryAdapter.notifyDataSetChanged();
        showCalendar();
    }

    private boolean isHybridCalendarEnabled() {
        return this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAPHybridBlockoutCalendar", String.class), false) || Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAdmissionCalendar", Boolean.class));
    }

    private void showCalendar() {
        this.monthViewCalendarContainer.setVisibility(0);
        TextView textView = this.monthViewCalendarTitle;
        textView.setVisibility(textView.getText().length() > 0 ? 0 : 8);
        this.disneyCalendarView.setVisibility(0);
        this.blockOutInfoView.setVisibility(0);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.CALENDAR;
    }

    public void setViewEnable(boolean z) {
        this.monthCalendarView.setAlpha(z ? 1.0f : 0.5f);
        this.monthCalendarView.setEnabled(z);
        this.disneyCalendarView.setAlpha(z ? 1.0f : 0.5f);
        this.disneyCalendarView.setEnabled(z);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        this.currentEntitlement = entitlement;
        if (!(entitlement instanceof BlockoutCalendar)) {
            hideCalendar();
            return;
        }
        BlockoutCalendar blockoutCalendar = (BlockoutCalendar) entitlement;
        boolean zEquals = this.calendarId.equals(blockoutCalendar.getCalendarId());
        this.calendarId = blockoutCalendar.getCalendarId();
        if ((this.currentEntitlement instanceof AnnualPassEntitlement) && isHybridCalendarEnabled()) {
            hideCalendar();
        } else {
            if (zEquals) {
                return;
            }
            displayCalendar(this.currentEntitlement, this.calendarData, this.calendarId);
        }
    }
}
