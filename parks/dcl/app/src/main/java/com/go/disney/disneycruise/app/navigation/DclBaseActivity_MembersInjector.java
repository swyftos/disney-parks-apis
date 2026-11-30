package com.go.disney.disneycruise.app.navigation;

import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class DclBaseActivity_MembersInjector implements MembersInjector<DclBaseActivity> {
    public static void injectBannerHelper(DclBaseActivity dclBaseActivity, BannerHelper bannerHelper) {
        dclBaseActivity.bannerHelper = bannerHelper;
    }
}
