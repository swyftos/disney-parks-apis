package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.ExperienceInfo;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import ro.ExperienceScheduleCta;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class h0 {
    public static final String CONCERT = "Concert";
    public static final String FIREWORKS = "Fireworks";
    public static final String NIGHTTIME_SPECTACULAR = "Nighttime Spectacular";
    public static final String PARADES = "Parade";
    public static final String SHOW = "Show";
    public static final String STAGE_SHOW = "Stage Show";
    public static final String STORYTELLING = "Storytelling";
    private final CharSequence aboutAssistanceText;
    private final CharSequence assistanceText;
    private final List<ro.z> dashboardParks;
    private final List<ExperienceScheduleCta> experienceScheduleCtaList;
    private final to.a parkHoursNavigationEntries;
    private final List<b> parkHoursTabs;
    private final List<String> parksSortOrder;
    private final List<Integer> parksToFilter;
    private final String phoneNumber;
    private final boolean showEarlyAdmission;
    private final ExperienceInfo.StylesConfig stylesConfig;

    public static class a {
        private CharSequence aboutAssistanceText;
        private CharSequence assistanceText;
        private List<ro.z> dashboardParks;
        private to.a parkHoursNavigationEntries;
        private List<String> parksSortOrder;
        private List<Integer> parksToFilter;
        private String phoneNumber;
        private boolean showEarlyAdmission;
        private ExperienceInfo.StylesConfig stylesConfig;
        private final List<b> parkHoursTabs = n1.i();
        private List<ExperienceScheduleCta> experienceScheduleCtaList = new ArrayList();

        public h0 l() {
            return new h0(this);
        }

        public a m(boolean z) {
            this.showEarlyAdmission = z;
            return this;
        }

        public a n(List<ro.z> list) {
            this.dashboardParks = list;
            return this;
        }

        public a o(to.a aVar) {
            this.parkHoursNavigationEntries = aVar;
            return this;
        }

        public a p(List<ExperienceScheduleCta> list) {
            this.experienceScheduleCtaList = list;
            return this;
        }

        public a q() {
            this.parkHoursTabs.add(b.PARK_HOURS_TAB);
            return this;
        }

        public a r(List<String> list) {
            this.parksSortOrder = list;
            return this;
        }

        public a s(List<Integer> list) {
            this.parksToFilter = list;
            return this;
        }

        public a t(ExperienceInfo.StylesConfig stylesConfig) {
            this.stylesConfig = stylesConfig;
            return this;
        }

        public a u() {
            this.parkHoursTabs.add(b.TODAY_TAB);
            return this;
        }
    }

    public enum b {
        TODAY_TAB,
        PARK_HOURS_TAB,
        BLOCKOUT_TAB
    }

    public CharSequence a() {
        return this.assistanceText;
    }

    public List<ro.z> b() {
        return this.dashboardParks;
    }

    public List<ExperienceScheduleCta> c() {
        return this.experienceScheduleCtaList;
    }

    public to.a d() {
        return this.parkHoursNavigationEntries;
    }

    public List<b> e() {
        return this.parkHoursTabs;
    }

    public List<String> f() {
        return this.parksSortOrder;
    }

    public String g() {
        return this.phoneNumber;
    }

    public ExperienceInfo.StylesConfig h() {
        return this.stylesConfig;
    }

    private h0(a aVar) {
        com.google.common.base.s.s(aVar.parksToFilter);
        com.google.common.base.s.s(aVar.parksSortOrder);
        com.google.common.base.s.d((aVar.parkHoursTabs == null || aVar.parkHoursTabs.isEmpty()) ? false : true);
        this.parkHoursNavigationEntries = aVar.parkHoursNavigationEntries;
        this.parksToFilter = aVar.parksToFilter;
        this.parksSortOrder = aVar.parksSortOrder;
        this.showEarlyAdmission = aVar.showEarlyAdmission;
        this.parkHoursTabs = aVar.parkHoursTabs;
        this.assistanceText = aVar.assistanceText;
        this.aboutAssistanceText = aVar.aboutAssistanceText;
        this.phoneNumber = aVar.phoneNumber;
        this.dashboardParks = aVar.dashboardParks;
        this.experienceScheduleCtaList = aVar.experienceScheduleCtaList;
        this.stylesConfig = aVar.stylesConfig;
    }
}
