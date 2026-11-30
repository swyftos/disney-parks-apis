package com.disney.wdpro.ma.support.banner;

import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.support.banner.BaseBannerMessageType;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class BannerFactory_Factory<MessageType extends BaseBannerMessageType, DataSource extends BannerMessagesDataSource<MessageType>> implements e<BannerFactory<MessageType, DataSource>> {
    private final j<r> activityProvider;
    private final j<n> crashHelperProvider;
    private final j<DataSource> errorContentDataSourceProvider;
    private final j<u> lifecycleProvider;

    private BannerFactory_Factory(j<r> jVar, j<u> jVar2, j<DataSource> jVar3, j<n> jVar4) {
        this.activityProvider = jVar;
        this.lifecycleProvider = jVar2;
        this.errorContentDataSourceProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static <MessageType extends BaseBannerMessageType, DataSource extends BannerMessagesDataSource<MessageType>> BannerFactory_Factory<MessageType, DataSource> create(j<r> jVar, j<u> jVar2, j<DataSource> jVar3, j<n> jVar4) {
        return new BannerFactory_Factory<>(jVar, jVar2, jVar3, jVar4);
    }

    public static <MessageType extends BaseBannerMessageType, DataSource extends BannerMessagesDataSource<MessageType>> BannerFactory<MessageType, DataSource> newInstance(r rVar, u uVar, DataSource datasource, n nVar) {
        return new BannerFactory<>(rVar, uVar, datasource, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BannerFactory<MessageType, DataSource> m7get() {
        return newInstance((r) this.activityProvider.get(), (u) this.lifecycleProvider.get(), (BannerMessagesDataSource) this.errorContentDataSourceProvider.get(), (n) this.crashHelperProvider.get());
    }
}
