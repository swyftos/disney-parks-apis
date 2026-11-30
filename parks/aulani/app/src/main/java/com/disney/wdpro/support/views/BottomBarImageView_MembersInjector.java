package com.disney.wdpro.support.views;

import com.disney.wdpro.commons.utils.GlueTextUtil;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class BottomBarImageView_MembersInjector implements MembersInjector<BottomBarImageView> {
    private final Provider<GlueTextUtil> glueTextUtilProvider;

    public BottomBarImageView_MembersInjector(Provider<GlueTextUtil> glueTextUtilProvider) {
        this.glueTextUtilProvider = glueTextUtilProvider;
    }

    public static MembersInjector<BottomBarImageView> create(Provider<GlueTextUtil> glueTextUtilProvider) {
        return new BottomBarImageView_MembersInjector(glueTextUtilProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(BottomBarImageView instance) {
        injectGlueTextUtil(instance, (GlueTextUtil) this.glueTextUtilProvider.get());
    }

    public static void injectGlueTextUtil(BottomBarImageView instance, GlueTextUtil glueTextUtil) {
        instance.glueTextUtil = glueTextUtil;
    }
}
