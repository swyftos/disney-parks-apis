package com.disney.id.android.lightbox;

import com.disney.id.android.SCALPController;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class BrowserPromptDialog_MembersInjector implements MembersInjector<BrowserPromptDialog> {
    public static void injectLogger(BrowserPromptDialog browserPromptDialog, Logger logger) {
        browserPromptDialog.logger = logger;
    }

    public static void injectScalpController(BrowserPromptDialog browserPromptDialog, SCALPController sCALPController) {
        browserPromptDialog.scalpController = sCALPController;
    }
}
