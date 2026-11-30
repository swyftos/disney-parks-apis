package com.disney.wdpro.sag.bag.di;

import androidx.recyclerview.widget.LinearLayoutManager;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagModule_ProvideLinearLayoutManager$scan_and_go_lib_releaseFactory implements e<LinearLayoutManager> {
    private final MyBagModule module;

    private MyBagModule_ProvideLinearLayoutManager$scan_and_go_lib_releaseFactory(MyBagModule myBagModule) {
        this.module = myBagModule;
    }

    public static MyBagModule_ProvideLinearLayoutManager$scan_and_go_lib_releaseFactory create(MyBagModule myBagModule) {
        return new MyBagModule_ProvideLinearLayoutManager$scan_and_go_lib_releaseFactory(myBagModule);
    }

    public static LinearLayoutManager provideLinearLayoutManager$scan_and_go_lib_release(MyBagModule myBagModule) {
        return (LinearLayoutManager) i.e(myBagModule.provideLinearLayoutManager$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinearLayoutManager m131get() {
        return provideLinearLayoutManager$scan_and_go_lib_release(this.module);
    }
}
