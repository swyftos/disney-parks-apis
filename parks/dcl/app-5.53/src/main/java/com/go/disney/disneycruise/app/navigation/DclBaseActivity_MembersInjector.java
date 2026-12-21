package com.go.disney.disneycruise.app.navigation;

import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclBaseActivity_MembersInjector implements MembersInjector<DclBaseActivity> {
    public static void injectBannerHelper(DclBaseActivity dclBaseActivity, BannerHelper bannerHelper) {
        dclBaseActivity.bannerHelper = bannerHelper;
    }
}
