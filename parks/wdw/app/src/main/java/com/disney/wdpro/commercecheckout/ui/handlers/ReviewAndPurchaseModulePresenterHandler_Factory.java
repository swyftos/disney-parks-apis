package com.disney.wdpro.commercecheckout.ui.handlers;

import jm0.e;

/* JADX INFO: loaded from: classes35.dex */
public final class ReviewAndPurchaseModulePresenterHandler_Factory implements e<ReviewAndPurchaseModulePresenterHandler> {

    private static final class InstanceHolder {
        static final ReviewAndPurchaseModulePresenterHandler_Factory INSTANCE = new ReviewAndPurchaseModulePresenterHandler_Factory();

        private InstanceHolder() {
        }
    }

    public static ReviewAndPurchaseModulePresenterHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReviewAndPurchaseModulePresenterHandler newInstance() {
        return new ReviewAndPurchaseModulePresenterHandler();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewAndPurchaseModulePresenterHandler m68get() {
        return newInstance();
    }
}
