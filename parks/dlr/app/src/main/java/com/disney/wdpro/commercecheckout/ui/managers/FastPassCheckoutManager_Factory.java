package com.disney.wdpro.commercecheckout.ui.managers;

import android.content.Context;
import com.disney.wdpro.commercecheckout.ui.mvp.mapper.OrderItemDataMapper;
import com.disney.wdpro.commercecheckout.util.CommerceCheckoutAvatarLoader;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FastPassCheckoutManager_Factory implements e<FastPassCheckoutManager> {
    private final j<Bus> busProvider;
    private final j<CommerceCheckoutAvatarLoader> commerceCheckoutAvatarLoaderProvider;
    private final j<Context> contextProvider;
    private final j<OrderItemDataMapper> orderItemDataMapperProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;

    private FastPassCheckoutManager_Factory(j<Context> jVar, j<Bus> jVar2, j<OrderItemDataMapper> jVar3, j<CommerceCheckoutAvatarLoader> jVar4, j<ProfileEnvironment> jVar5) {
        this.contextProvider = jVar;
        this.busProvider = jVar2;
        this.orderItemDataMapperProvider = jVar3;
        this.commerceCheckoutAvatarLoaderProvider = jVar4;
        this.profileEnvironmentProvider = jVar5;
    }

    public static FastPassCheckoutManager_Factory create(j<Context> jVar, j<Bus> jVar2, j<OrderItemDataMapper> jVar3, j<CommerceCheckoutAvatarLoader> jVar4, j<ProfileEnvironment> jVar5) {
        return new FastPassCheckoutManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static FastPassCheckoutManager newInstance(Context context, Bus bus, OrderItemDataMapper orderItemDataMapper, CommerceCheckoutAvatarLoader commerceCheckoutAvatarLoader, ProfileEnvironment profileEnvironment) {
        return new FastPassCheckoutManager(context, bus, orderItemDataMapper, commerceCheckoutAvatarLoader, profileEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FastPassCheckoutManager m36get() {
        return newInstance((Context) this.contextProvider.get(), (Bus) this.busProvider.get(), (OrderItemDataMapper) this.orderItemDataMapperProvider.get(), (CommerceCheckoutAvatarLoader) this.commerceCheckoutAvatarLoaderProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}
