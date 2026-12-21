package com.disney.id.android.lightbox;

import com.disney.id.android.SCALPController;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class BrowserPromptDialog_MembersInjector implements MembersInjector<BrowserPromptDialog> {
    private final Provider loggerProvider;
    private final Provider scalpControllerProvider;

    public BrowserPromptDialog_MembersInjector(Provider<Logger> provider, Provider<SCALPController> provider2) {
        this.loggerProvider = provider;
        this.scalpControllerProvider = provider2;
    }

    public static MembersInjector<BrowserPromptDialog> create(Provider<Logger> provider, Provider<SCALPController> provider2) {
        return new BrowserPromptDialog_MembersInjector(provider, provider2);
    }

    public void injectMembers(BrowserPromptDialog browserPromptDialog) {
        injectLogger(browserPromptDialog, (Logger) this.loggerProvider.get());
        injectScalpController(browserPromptDialog, (SCALPController) this.scalpControllerProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.BrowserPromptDialog.logger")
    public static void injectLogger(BrowserPromptDialog browserPromptDialog, Logger logger) {
        browserPromptDialog.logger = logger;
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.BrowserPromptDialog.scalpController")
    public static void injectScalpController(BrowserPromptDialog browserPromptDialog, SCALPController sCALPController) {
        browserPromptDialog.scalpController = sCALPController;
    }
}
