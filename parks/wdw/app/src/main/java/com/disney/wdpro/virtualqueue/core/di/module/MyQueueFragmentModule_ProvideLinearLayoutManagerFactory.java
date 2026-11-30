package com.disney.wdpro.virtualqueue.core.di.module;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class MyQueueFragmentModule_ProvideLinearLayoutManagerFactory implements e<LinearLayoutManager> {
    private final j<MyQueuesFragment> fragmentProvider;
    private final MyQueueFragmentModule module;

    private MyQueueFragmentModule_ProvideLinearLayoutManagerFactory(MyQueueFragmentModule myQueueFragmentModule, j<MyQueuesFragment> jVar) {
        this.module = myQueueFragmentModule;
        this.fragmentProvider = jVar;
    }

    public static MyQueueFragmentModule_ProvideLinearLayoutManagerFactory create(MyQueueFragmentModule myQueueFragmentModule, j<MyQueuesFragment> jVar) {
        return new MyQueueFragmentModule_ProvideLinearLayoutManagerFactory(myQueueFragmentModule, jVar);
    }

    public static LinearLayoutManager provideLinearLayoutManager(MyQueueFragmentModule myQueueFragmentModule, MyQueuesFragment myQueuesFragment) {
        return (LinearLayoutManager) i.e(myQueueFragmentModule.provideLinearLayoutManager(myQueuesFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinearLayoutManager m37get() {
        return provideLinearLayoutManager(this.module, (MyQueuesFragment) this.fragmentProvider.get());
    }
}
