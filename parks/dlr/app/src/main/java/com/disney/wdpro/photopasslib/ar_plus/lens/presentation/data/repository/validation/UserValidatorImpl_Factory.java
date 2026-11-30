package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class UserValidatorImpl_Factory implements e<UserValidatorImpl> {
    private final j<CoroutineContext> coroutineContextProvider;

    private UserValidatorImpl_Factory(j<CoroutineContext> jVar) {
        this.coroutineContextProvider = jVar;
    }

    public static UserValidatorImpl_Factory create(j<CoroutineContext> jVar) {
        return new UserValidatorImpl_Factory(jVar);
    }

    public static UserValidatorImpl newInstance(CoroutineContext coroutineContext) {
        return new UserValidatorImpl(coroutineContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserValidatorImpl m15get() {
        return newInstance((CoroutineContext) this.coroutineContextProvider.get());
    }
}
