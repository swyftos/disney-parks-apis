package com.disney.hkdlcore.views.components;

import com.disney.hkdlcore.di.HKDLCoreConfig;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class EmailMobileTextField_MembersInjector implements bl0.b<EmailMobileTextField> {
    private final dl0.j<HKDLCoreConfig> configProvider;

    private EmailMobileTextField_MembersInjector(dl0.j<HKDLCoreConfig> jVar) {
        this.configProvider = jVar;
    }

    public static bl0.b<EmailMobileTextField> create(dl0.j<HKDLCoreConfig> jVar) {
        return new EmailMobileTextField_MembersInjector(jVar);
    }

    public static void injectConfig(EmailMobileTextField emailMobileTextField, HKDLCoreConfig hKDLCoreConfig) {
        emailMobileTextField.config = hKDLCoreConfig;
    }

    public void injectMembers(EmailMobileTextField emailMobileTextField) {
        injectConfig(emailMobileTextField, (HKDLCoreConfig) this.configProvider.get());
    }
}
