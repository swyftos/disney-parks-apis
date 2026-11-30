package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;
import com.disney.wdpro.profile_ui.ui.ResetPinNavigationEntry;

/* JADX INFO: loaded from: classes32.dex */
public final class s1 implements jm0.e<ProfileConfiguration> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final m0 module;
    private final jm0.j<ProfileNavEntriesBuilderProviderImpl> profileNavEntriesBuilderProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<ResetPinNavigationEntry> resetPinNavigationEntryProvider;

    private s1(m0 m0Var, jm0.j<RemoteConfiguration> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2, jm0.j<c5> jVar3, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar4, jm0.j<ProfileNavEntriesBuilderProviderImpl> jVar5, jm0.j<ResetPinNavigationEntry> jVar6) {
        this.module = m0Var;
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.mdxSecretConfigProvider = jVar3;
        this.environmentProvider = jVar4;
        this.profileNavEntriesBuilderProvider = jVar5;
        this.resetPinNavigationEntryProvider = jVar6;
    }

    public static s1 a(m0 m0Var, jm0.j<RemoteConfiguration> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2, jm0.j<c5> jVar3, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar4, jm0.j<ProfileNavEntriesBuilderProviderImpl> jVar5, jm0.j<ResetPinNavigationEntry> jVar6) {
        return new s1(m0Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static ProfileConfiguration c(m0 m0Var, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, c5 c5Var, com.disney.wdpro.android.mdx.application.settings.e eVar, ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProviderImpl, ResetPinNavigationEntry resetPinNavigationEntry) {
        return (ProfileConfiguration) jm0.i.e(m0Var.J(remoteConfiguration, aVar, c5Var, eVar, profileNavEntriesBuilderProviderImpl, resetPinNavigationEntry));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileConfiguration get() {
        return c(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (c5) this.mdxSecretConfigProvider.get(), (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get(), (ProfileNavEntriesBuilderProviderImpl) this.profileNavEntriesBuilderProvider.get(), (ResetPinNavigationEntry) this.resetPinNavigationEntryProvider.get());
    }
}
