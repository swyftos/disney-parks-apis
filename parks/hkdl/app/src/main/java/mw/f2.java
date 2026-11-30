package mw;

import java.util.Date;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
public class f2 implements e2 {
    private final uw.a encryptionHelper = uw.a.b();
    private final u itineraryCacheDao;

    @Inject
    public f2(u uVar) {
        this.itineraryCacheDao = uVar;
    }

    @Override // mw.e2
    public qw.b a(pw.b bVar) {
        qw.b bVar2 = new qw.b();
        this.itineraryCacheDao.c(com.disney.wdpro.itinerary_cache.model.util.l.b(bVar.a(), this.encryptionHelper), sw.g.LOCALLY_DELETED, new Date());
        bVar2.setResult(true);
        return bVar2;
    }
}
