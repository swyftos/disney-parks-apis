package com.disney.wdpro.wayfindingui.manager;

import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import gp.q;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes30.dex */
public interface c {

    public static class a extends com.disney.wdpro.wayfindingui.manager.a<List<com.disney.wdpro.wayfinding.model.a>> {
    }

    public static class b {
        private final Date date;
        private final C0003c facilityListWithSchedules;
        private final String query;

        public b(C0003c c0003c, Date date, String str) {
            this.facilityListWithSchedules = c0003c;
            this.date = date;
            this.query = str;
        }

        public Date a() {
            return this.date;
        }

        public C0003c b() {
            return this.facilityListWithSchedules;
        }

        public String c() {
            return this.query;
        }
    }

    public static class d extends com.disney.wdpro.wayfindingui.manager.a<b> {
    }

    public static class e extends com.disney.wdpro.wayfindingui.manager.a<i> {
        public com.disney.wdpro.wayfinding.model.f transportType;
    }

    public static class f extends com.disney.wdpro.wayfindingui.manager.a<List<Facility>> {
    }

    public static class g extends com.disney.wdpro.wayfindingui.manager.a<Pair<Facility, Integer>> {
    }

    public static class h extends com.disney.wdpro.wayfindingui.manager.a<List<Schedule>> {
        i waitTimesEvent;

        public i e() {
            return this.waitTimesEvent;
        }
    }

    @UIEvent
    g a(String str, int i);

    @UIEvent
    a b(p pVar, p pVar2, boolean z);

    @UIEvent
    d c(String str, int i, Date date, com.google.common.base.p<String> pVar);

    @UIEvent
    h d(List<String> list);

    @UIEvent
    f e(String str, q qVar);

    a f(p pVar, p pVar2);

    @UIEvent
    e g(List<String> list, com.disney.wdpro.wayfinding.model.f fVar);

    @UIEvent
    a h(p pVar, p pVar2);

    /* JADX INFO: renamed from: com.disney.wdpro.wayfindingui.manager.c$c, reason: collision with other inner class name */
    public static class C0003c {
        private final List<Facility> facilities;
        private final Map<String, List<Schedule>> schedules;
        private final String searchId;
        private i waitTimeEvent;

        public C0003c(List<Facility> list, Map<String, List<Schedule>> map) {
            this.facilities = list;
            this.schedules = map;
            this.searchId = "";
        }

        public List<Facility> a() {
            return this.facilities;
        }

        public List<Schedule> b(String str) {
            Map<String, List<Schedule>> map = this.schedules;
            if (map == null) {
                return null;
            }
            return map.get(str);
        }

        public String c() {
            return this.searchId;
        }

        public i d() {
            return this.waitTimeEvent;
        }

        public C0003c(List<Facility> list, Map<String, List<Schedule>> map, i iVar, String str) {
            this.facilities = list;
            this.schedules = map;
            this.waitTimeEvent = iVar;
            this.searchId = str;
        }
    }
}
