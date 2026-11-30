package com.disney.wdpro.support.views;

import com.disney.wdpro.commons.utils.GlueTextUtil;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class GlueTextView_MembersInjector implements MembersInjector<GlueTextView> {
    private final Provider<GlueTextUtil> glueTextUtilProvider;

    public GlueTextView_MembersInjector(Provider<GlueTextUtil> glueTextUtilProvider) {
        this.glueTextUtilProvider = glueTextUtilProvider;
    }

    public static MembersInjector<GlueTextView> create(Provider<GlueTextUtil> glueTextUtilProvider) {
        return new GlueTextView_MembersInjector(glueTextUtilProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(GlueTextView instance) {
        injectGlueTextUtil(instance, (GlueTextUtil) this.glueTextUtilProvider.get());
    }

    public static void injectGlueTextUtil(GlueTextView instance, GlueTextUtil glueTextUtil) {
        instance.glueTextUtil = glueTextUtil;
    }
}
