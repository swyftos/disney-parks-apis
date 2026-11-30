package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.BusStopInformation;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface j0 {

    public interface a {
        void onFinish();
    }

    public static class b extends jp.a implements com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<BusStopInformation>> {
        private final List<Facility> availableBusStops;
        private com.disney.wdpro.dash.g<BusStopInformation> busStopInformation;

        public b(com.disney.wdpro.dash.g<BusStopInformation> gVar, List<Facility> list) {
            this.busStopInformation = gVar;
            this.availableBusStops = list;
        }

        @Override // jp.a
        public synchronized void b(e5.d.a aVar) {
            super.b(aVar);
            com.disney.wdpro.dash.g<BusStopInformation> gVar = this.busStopInformation;
            if (gVar != null) {
                gVar.l1(this);
            }
        }

        @Override // jp.a
        public synchronized void d(e5.d.a aVar) {
            super.d(aVar);
            com.disney.wdpro.dash.g<BusStopInformation> gVar = this.busStopInformation;
            if (gVar != null) {
                gVar.i0(this);
            }
        }

        public List<Facility> e() {
            return this.availableBusStops;
        }

        public List<BusStopInformation> f() {
            return this.busStopInformation;
        }

        public boolean g() {
            return (com.disney.wdpro.commons.utils.d.a(this.busStopInformation) || com.disney.wdpro.commons.utils.d.a(this.availableBusStops)) ? false : true;
        }

        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void a(com.disney.wdpro.dash.g<BusStopInformation> gVar) {
            this.busStopInformation = gVar;
            c(0);
        }
    }

    @UIEvent
    b a();

    void b(String str, a aVar);

    void close();
}
