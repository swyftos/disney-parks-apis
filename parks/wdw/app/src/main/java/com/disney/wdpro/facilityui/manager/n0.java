package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.ExperienceInfo;
import com.google.common.collect.q1;
import gp.ExperienceScheduleCta;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class n0 {
    public static final String CONCERT = "Concert";
    public static final String FIREWORKS = "Fireworks";
    public static final String NIGHTTIME_SPECTACULAR = "Nighttime Spectacular";
    public static final String PARADES = "Parade";
    public static final String SHOW = "Show";
    public static final String STAGE_SHOW = "Stage Show";
    public static final String STORYTELLING = "Storytelling";
    private final CharSequence aboutAssistanceText;
    private final CharSequence assistanceText;
    private final List<gp.a0> dashboardParks;
    private final List<ExperienceScheduleCta> experienceScheduleCtaList;
    private final ip.a parkHoursNavigationEntries;
    private final List<b> parkHoursTabs;
    private final List<String> parksSortOrder;
    private final List<Integer> parksToFilter;
    private final String phoneNumber;
    private final boolean showEarlyAdmission;
    private final ExperienceInfo.StylesConfig stylesConfig;

    public static class a {
        private CharSequence aboutAssistanceText;
        private CharSequence assistanceText;
        private List<gp.a0> dashboardParks;
        private ip.a parkHoursNavigationEntries;
        private List<String> parksSortOrder;
        private List<Integer> parksToFilter;
        private String phoneNumber;
        private boolean showEarlyAdmission;
        private ExperienceInfo.StylesConfig stylesConfig;
        private final List<b> parkHoursTabs = q1.i();
        private List<ExperienceScheduleCta> experienceScheduleCtaList = new ArrayList();

        public n0 l() {
            return new n0(this);
        }

        public a m(boolean z) {
            this.showEarlyAdmission = z;
            return this;
        }

        public a n(CharSequence charSequence, CharSequence charSequence2, String str) {
            this.assistanceText = charSequence;
            this.aboutAssistanceText = charSequence2;
            this.phoneNumber = str;
            return this;
        }

        public a o(List<gp.a0> list) {
            this.dashboardParks = list;
            return this;
        }

        public a p(ip.a aVar) {
            this.parkHoursNavigationEntries = aVar;
            return this;
        }

        public a q(List<ExperienceScheduleCta> list) {
            this.experienceScheduleCtaList = list;
            return this;
        }

        public a r() {
            this.parkHoursTabs.add(b.PARK_HOURS_TAB);
            return this;
        }

        public a s(List<String> list) {
            this.parksSortOrder = list;
            return this;
        }

        public a t(List<Integer> list) {
            this.parksToFilter = list;
            return this;
        }

        public a u(ExperienceInfo.StylesConfig stylesConfig) {
            this.stylesConfig = stylesConfig;
            return this;
        }

        public a v() {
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

    public List<gp.a0> b() {
        return this.dashboardParks;
    }

    public List<ExperienceScheduleCta> c() {
        return this.experienceScheduleCtaList;
    }

    public ip.a d() {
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

    private n0(a aVar) {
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
