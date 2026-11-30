package com.disney.wdpro.mmdp.changetheme.di;

import android.content.Context;
import android.graphics.drawable.Drawable;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpChangeDesignModule_ProvidePassDesignPlaceholderDrawable$mmdp_lib_releaseFactory implements e<Drawable> {
    private final j<Context> contextProvider;
    private final MmdpChangeDesignModule module;

    private MmdpChangeDesignModule_ProvidePassDesignPlaceholderDrawable$mmdp_lib_releaseFactory(MmdpChangeDesignModule mmdpChangeDesignModule, j<Context> jVar) {
        this.module = mmdpChangeDesignModule;
        this.contextProvider = jVar;
    }

    public static MmdpChangeDesignModule_ProvidePassDesignPlaceholderDrawable$mmdp_lib_releaseFactory create(MmdpChangeDesignModule mmdpChangeDesignModule, j<Context> jVar) {
        return new MmdpChangeDesignModule_ProvidePassDesignPlaceholderDrawable$mmdp_lib_releaseFactory(mmdpChangeDesignModule, jVar);
    }

    public static Drawable providePassDesignPlaceholderDrawable$mmdp_lib_release(MmdpChangeDesignModule mmdpChangeDesignModule, Context context) {
        return (Drawable) i.e(mmdpChangeDesignModule.providePassDesignPlaceholderDrawable$mmdp_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Drawable m32get() {
        return providePassDesignPlaceholderDrawable$mmdp_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
