package ul;

import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dash.dao.z;
import javax.inject.Singleton;
import oo.o;

/* JADX INFO: loaded from: classes33.dex */
public class a {
    @Singleton
    public o a(m mVar) {
        return new z(mVar.e("finder.82610"), com.disney.wdpro.android.mdx.application.settings.d.FEATURE_MENU);
    }

    @Singleton
    public oo.z b(m mVar) {
        return new f0(mVar.e("finder.82610"), com.disney.wdpro.android.mdx.application.settings.d.LINK_TO_ACCOUNT_CHANNEL);
    }

    @Singleton
    public r40.a c(f fVar) {
        return fVar;
    }

    @Singleton
    com.disney.wdpro.park.morescreen.e d(com.disney.wdpro.park.morescreen.f fVar) {
        return fVar;
    }
}
