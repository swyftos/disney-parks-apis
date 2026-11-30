package xv;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;
import com.disney.wdpro.ma.detail.cms.dynamicdata.di.MADetailCMSDatabase;
import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lxv/x1;", "", "<init>", "()V", "Ljw/f;", "environment", "Lcom/disney/wdpro/ma/detail/services/environment/MADetailEnvironment;", "c", "(Ljw/f;)Lcom/disney/wdpro/ma/detail/services/environment/MADetailEnvironment;", "Lep/w;", "finderDB", "b", "(Lep/w;)Lep/w;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;", "a", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class x1 {
    @Singleton
    public final MADetailCouchbaseChannel a() {
        return MADetailCouchbaseChannel.HKDL;
    }

    @Singleton
    @MADetailCMSDatabase
    public final ln0.w b(@Named("finderDB") ln0.w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        return finderDB;
    }

    @Singleton
    public final MADetailEnvironment c(jw.f environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }
}
