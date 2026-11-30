package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment;
import com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class MyQueueFragmentModule_ProvidePtrMyQueuesHeaderFactory implements e<PtrMyQueuesHeader> {
    private final j<MyQueuesFragment> fragmentProvider;
    private final MyQueueFragmentModule module;

    private MyQueueFragmentModule_ProvidePtrMyQueuesHeaderFactory(MyQueueFragmentModule myQueueFragmentModule, j<MyQueuesFragment> jVar) {
        this.module = myQueueFragmentModule;
        this.fragmentProvider = jVar;
    }

    public static MyQueueFragmentModule_ProvidePtrMyQueuesHeaderFactory create(MyQueueFragmentModule myQueueFragmentModule, j<MyQueuesFragment> jVar) {
        return new MyQueueFragmentModule_ProvidePtrMyQueuesHeaderFactory(myQueueFragmentModule, jVar);
    }

    public static PtrMyQueuesHeader providePtrMyQueuesHeader(MyQueueFragmentModule myQueueFragmentModule, MyQueuesFragment myQueuesFragment) {
        return (PtrMyQueuesHeader) i.e(myQueueFragmentModule.providePtrMyQueuesHeader(myQueuesFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PtrMyQueuesHeader m136get() {
        return providePtrMyQueuesHeader(this.module, (MyQueuesFragment) this.fragmentProvider.get());
    }
}
