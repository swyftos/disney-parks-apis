package qt;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import cu.DashboardParkHourItem;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface i0 {

    public static class a extends ResponseEvent<Void> {
        private List<cu.e> parkHours;
        private List<cu.a> privateEvents;
        private List<cu.a> refurbs;

        public List<cu.e> a() {
            return this.parkHours;
        }

        public List<cu.a> b() {
            return this.privateEvents;
        }

        public List<cu.a> c() {
            return this.refurbs;
        }

        public void d(List<cu.e> list) {
            this.parkHours = list;
        }

        public void e(List<cu.a> list) {
            this.privateEvents = list;
        }

        public void f(List<cu.a> list) {
            this.refurbs = list;
        }
    }

    public static class b extends ResponseEvent<Void> {
        private List<cu.n> fireworks;
        private List<cu.n> parades;
        private List<cu.a> privateEvents;
        private List<cu.a> refurbs;
        private ws.g schedulesEvent;
        private List<cu.n> shows;

        public List<cu.n> a() {
            return this.fireworks;
        }

        public List<cu.n> b() {
            return this.parades;
        }

        public List<cu.a> c() {
            return this.privateEvents;
        }

        public List<cu.a> d() {
            return this.refurbs;
        }

        public List<cu.n> e() {
            return this.shows;
        }

        public void f(List<cu.n> list) {
            this.fireworks = list;
        }

        public void g(List<cu.n> list) {
            this.parades = list;
        }

        public void h(List<cu.a> list) {
            this.privateEvents = list;
        }

        public void i(List<cu.a> list) {
            this.refurbs = list;
        }

        public void j(ws.g gVar) {
            this.schedulesEvent = gVar;
        }

        public void k(List<cu.n> list) {
            this.shows = list;
        }
    }

    List<DashboardParkHourItem> a(List<Schedule> list, Date date);

    @Async
    Future<b> b(au.q qVar);

    dp.g<Schedule> c(Date date);

    @Async
    Future<a> d(Date date);
}
