package u90;

import android.location.Location;

/* JADX INFO: loaded from: classes30.dex */
public interface a {

    /* JADX INFO: renamed from: u90.a$a, reason: collision with other inner class name */
    public static class C0045a {
    }

    public static class b {
        private com.disney.wdpro.wayfinding.model.d route;

        public b(com.disney.wdpro.wayfinding.model.d dVar) {
            this.route = dVar;
        }

        public com.disney.wdpro.wayfinding.model.d a() {
            return this.route;
        }
    }

    public static class c {
    }

    public static class d {
        private int currentStep;
        private boolean stepReached;

        public d(int i, boolean z) {
            this.currentStep = i;
            this.stepReached = z;
        }

        public int a() {
            return this.currentStep;
        }

        public boolean b() {
            return this.stepReached;
        }
    }

    int a();

    void b(com.disney.wdpro.wayfinding.model.d dVar);

    void c(String str);

    void d(String str);

    void e();

    boolean f();

    com.disney.wdpro.wayfinding.model.d getRoute();

    Location k();
}
