package com.disney.wdpro.ma.support.banner;

import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.banner.BaseBannerMessageType;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class BannerFactory_Factory<MessageType extends BaseBannerMessageType, DataSource extends BannerMessagesDataSource<MessageType>> implements e<BannerFactory<MessageType, DataSource>> {
    private final j<r> activityProvider;
    private final j<o> crashHelperProvider;
    private final j<DataSource> errorContentDataSourceProvider;
    private final j<u> lifecycleProvider;

    private BannerFactory_Factory(j<r> jVar, j<u> jVar2, j<DataSource> jVar3, j<o> jVar4) {
        this.activityProvider = jVar;
        this.lifecycleProvider = jVar2;
        this.errorContentDataSourceProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static <MessageType extends BaseBannerMessageType, DataSource extends BannerMessagesDataSource<MessageType>> BannerFactory_Factory<MessageType, DataSource> create(j<r> jVar, j<u> jVar2, j<DataSource> jVar3, j<o> jVar4) {
        return new BannerFactory_Factory<>(jVar, jVar2, jVar3, jVar4);
    }

    public static <MessageType extends BaseBannerMessageType, DataSource extends BannerMessagesDataSource<MessageType>> BannerFactory<MessageType, DataSource> newInstance(r rVar, u uVar, DataSource datasource, o oVar) {
        return new BannerFactory<>(rVar, uVar, datasource, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BannerFactory<MessageType, DataSource> m10get() {
        return newInstance((r) this.activityProvider.get(), (u) this.lifecycleProvider.get(), (BannerMessagesDataSource) this.errorContentDataSourceProvider.get(), (o) this.crashHelperProvider.get());
    }
}
