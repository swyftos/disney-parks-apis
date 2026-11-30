package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmFragment;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasReviewConfirmFragmentModule_ContributeDasReviewConfirmFragment {

    public interface DasReviewConfirmFragmentSubcomponent extends dagger.android.b<DasReviewConfirmFragment> {

        public interface Factory extends dagger.android.b.a<DasReviewConfirmFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasReviewConfirmFragmentModule_ContributeDasReviewConfirmFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(DasReviewConfirmFragmentSubcomponent.Factory factory);
}
