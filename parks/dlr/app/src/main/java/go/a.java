package go;

import com.disney.wdpro.facilityui.manager.n;
import javax.inject.Inject;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface a<T extends x> {

    /* JADX INFO: renamed from: go.a$a, reason: collision with other inner class name */
    public static class C0025a implements a<x> {
        private final n facilityUIManager;

        @Inject
        public C0025a(n nVar) {
            this.facilityUIManager = nVar;
        }

        @Override // go.a
        public void a(x xVar) {
            this.facilityUIManager.x(xVar);
        }
    }

    void a(T t);
}
