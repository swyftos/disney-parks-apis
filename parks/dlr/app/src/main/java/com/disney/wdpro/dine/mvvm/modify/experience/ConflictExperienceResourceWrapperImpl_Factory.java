package com.disney.wdpro.dine.mvvm.modify.experience;

import android.content.Context;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictExperienceResourceWrapperImpl_Factory implements e<ConflictExperienceResourceWrapperImpl> {
    private final j<Context> contextProvider;
    private final j<x> timeProvider;

    private ConflictExperienceResourceWrapperImpl_Factory(j<Context> jVar, j<x> jVar2) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static ConflictExperienceResourceWrapperImpl_Factory create(j<Context> jVar, j<x> jVar2) {
        return new ConflictExperienceResourceWrapperImpl_Factory(jVar, jVar2);
    }

    public static ConflictExperienceResourceWrapperImpl newInstance(Context context, x xVar) {
        return new ConflictExperienceResourceWrapperImpl(context, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictExperienceResourceWrapperImpl m332get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get());
    }
}
