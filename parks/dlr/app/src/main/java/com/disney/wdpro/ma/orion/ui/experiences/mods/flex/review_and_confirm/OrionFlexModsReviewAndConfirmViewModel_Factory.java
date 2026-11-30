package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmViewModel_Factory implements e<OrionFlexModsReviewAndConfirmViewModel> {

    private static final class InstanceHolder {
        static final OrionFlexModsReviewAndConfirmViewModel_Factory INSTANCE = new OrionFlexModsReviewAndConfirmViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionFlexModsReviewAndConfirmViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionFlexModsReviewAndConfirmViewModel newInstance() {
        return new OrionFlexModsReviewAndConfirmViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsReviewAndConfirmViewModel m349get() {
        return newInstance();
    }
}
