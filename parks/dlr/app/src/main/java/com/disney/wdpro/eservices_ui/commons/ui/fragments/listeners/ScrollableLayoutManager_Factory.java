package com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ScrollableLayoutManager_Factory implements e<ScrollableLayoutManager> {
    private final j<Context> contextProvider;

    private ScrollableLayoutManager_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ScrollableLayoutManager_Factory create(j<Context> jVar) {
        return new ScrollableLayoutManager_Factory(jVar);
    }

    public static ScrollableLayoutManager newInstance(Context context) {
        return new ScrollableLayoutManager(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScrollableLayoutManager m41get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
