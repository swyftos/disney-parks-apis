package vo;

import com.disney.wdpro.facilityui.manager.p;
import gp.x;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public interface a<T extends x> {

    /* JADX INFO: renamed from: vo.a$a, reason: collision with other inner class name */
    public static class C0205a implements a<x> {
        private final p facilityUIManager;

        @Inject
        public C0205a(p pVar) {
            this.facilityUIManager = pVar;
        }

        @Override // vo.a
        public void a(x xVar) {
            this.facilityUIManager.m(xVar);
        }
    }

    void a(T t);
}
