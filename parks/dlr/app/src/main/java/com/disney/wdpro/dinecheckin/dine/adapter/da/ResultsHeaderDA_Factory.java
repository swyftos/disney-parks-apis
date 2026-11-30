package com.disney.wdpro.dinecheckin.dine.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ResultsHeaderDA_Factory implements e<ResultsHeaderDA> {

    private static final class InstanceHolder {
        static final ResultsHeaderDA_Factory INSTANCE = new ResultsHeaderDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ResultsHeaderDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ResultsHeaderDA newInstance() {
        return new ResultsHeaderDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResultsHeaderDA m130get() {
        return newInstance();
    }
}
