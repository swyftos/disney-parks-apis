package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FriendsAndFamilyPresenter_Factory implements e<FriendsAndFamilyPresenter> {
    private final j<Bus> busProvider;

    private FriendsAndFamilyPresenter_Factory(j<Bus> jVar) {
        this.busProvider = jVar;
    }

    public static FriendsAndFamilyPresenter_Factory create(j<Bus> jVar) {
        return new FriendsAndFamilyPresenter_Factory(jVar);
    }

    public static FriendsAndFamilyPresenter newInstance(Bus bus) {
        return new FriendsAndFamilyPresenter(bus);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsAndFamilyPresenter m48get() {
        return newInstance((Bus) this.busProvider.get());
    }
}
