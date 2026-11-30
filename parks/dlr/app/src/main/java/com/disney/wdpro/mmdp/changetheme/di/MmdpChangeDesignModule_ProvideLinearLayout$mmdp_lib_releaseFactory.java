package com.disney.wdpro.mmdp.changetheme.di;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpChangeDesignModule_ProvideLinearLayout$mmdp_lib_releaseFactory implements e<LinearLayoutManager> {
    private final j<Context> contextProvider;
    private final MmdpChangeDesignModule module;

    private MmdpChangeDesignModule_ProvideLinearLayout$mmdp_lib_releaseFactory(MmdpChangeDesignModule mmdpChangeDesignModule, j<Context> jVar) {
        this.module = mmdpChangeDesignModule;
        this.contextProvider = jVar;
    }

    public static MmdpChangeDesignModule_ProvideLinearLayout$mmdp_lib_releaseFactory create(MmdpChangeDesignModule mmdpChangeDesignModule, j<Context> jVar) {
        return new MmdpChangeDesignModule_ProvideLinearLayout$mmdp_lib_releaseFactory(mmdpChangeDesignModule, jVar);
    }

    public static LinearLayoutManager provideLinearLayout$mmdp_lib_release(MmdpChangeDesignModule mmdpChangeDesignModule, Context context) {
        return (LinearLayoutManager) i.e(mmdpChangeDesignModule.provideLinearLayout$mmdp_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinearLayoutManager m30get() {
        return provideLinearLayout$mmdp_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
