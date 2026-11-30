package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface a {

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.manager.a$a, reason: collision with other inner class name */
    public static class C0014a extends ResponseEvent<b> {
    }

    public static class b {
        private final String blockoutType;
        private final List<Date> dates;
        private final List<ParkHoursHeader.b> filters;

        public b(List<ParkHoursHeader.b> list, List<Date> list2, String str) {
            this.filters = list;
            this.dates = list2;
            this.blockoutType = str;
        }

        public String a() {
            return this.blockoutType;
        }

        public List<Date> b() {
            return this.dates;
        }

        public List<ParkHoursHeader.b> c() {
            return this.filters;
        }
    }

    @Async
    Future<C0014a> a(ParkHoursHeader.b bVar, int i);
}
