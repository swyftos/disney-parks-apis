package com.disney.wdpro.support.util;

import com.disney.wdpro.commons.utils.GlueTextUtil;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SystemWebViewDisabledDialogFragment_MembersInjector implements MembersInjector<SystemWebViewDisabledDialogFragment> {
    private final Provider<GlueTextUtil> glueTextUtilProvider;

    public SystemWebViewDisabledDialogFragment_MembersInjector(Provider<GlueTextUtil> glueTextUtilProvider) {
        this.glueTextUtilProvider = glueTextUtilProvider;
    }

    public static MembersInjector<SystemWebViewDisabledDialogFragment> create(Provider<GlueTextUtil> glueTextUtilProvider) {
        return new SystemWebViewDisabledDialogFragment_MembersInjector(glueTextUtilProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SystemWebViewDisabledDialogFragment instance) {
        injectGlueTextUtil(instance, (GlueTextUtil) this.glueTextUtilProvider.get());
    }

    public static void injectGlueTextUtil(SystemWebViewDisabledDialogFragment instance, GlueTextUtil glueTextUtil) {
        instance.glueTextUtil = glueTextUtil;
    }
}
