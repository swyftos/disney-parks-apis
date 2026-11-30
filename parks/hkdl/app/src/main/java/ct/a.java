package ct;

import au.x;
import javax.inject.Inject;
import qt.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface a<T extends x> {

    /* JADX INFO: renamed from: ct.a$a, reason: collision with other inner class name */
    public static class C0057a implements a<x> {
        private final m facilityUIManager;

        @Inject
        public C0057a(m mVar) {
            this.facilityUIManager = mVar;
        }

        @Override // ct.a
        public void a(x xVar) {
            this.facilityUIManager.l(xVar);
        }
    }

    void a(T t);
}
