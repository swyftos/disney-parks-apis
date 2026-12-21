package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.bundler.Bundler;
import com.disney.id.android.lightbox.OneIDWebViewFactory;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OneIDSCALPBundle_MembersInjector implements MembersInjector<OneIDSCALPBundle> {
    public static void injectLogger(OneIDSCALPBundle oneIDSCALPBundle, Logger logger) {
        oneIDSCALPBundle.logger = logger;
    }

    public static void injectSwid(OneIDSCALPBundle oneIDSCALPBundle, SWID swid) {
        oneIDSCALPBundle.swid = swid;
    }

    public static void injectBundler(OneIDSCALPBundle oneIDSCALPBundle, Bundler bundler) {
        oneIDSCALPBundle.bundler = bundler;
    }

    public static void injectScalpController(OneIDSCALPBundle oneIDSCALPBundle, SCALPController sCALPController) {
        oneIDSCALPBundle.scalpController = sCALPController;
    }

    public static void injectGuestHandler(OneIDSCALPBundle oneIDSCALPBundle, GuestHandler guestHandler) {
        oneIDSCALPBundle.guestHandler = guestHandler;
    }

    public static void injectTracker(OneIDSCALPBundle oneIDSCALPBundle, Tracker tracker) {
        oneIDSCALPBundle.tracker = tracker;
    }

    public static void injectInitializationCallbackHolder(OneIDSCALPBundle oneIDSCALPBundle, InitializationCallbackHolder initializationCallbackHolder) {
        oneIDSCALPBundle.initializationCallbackHolder = initializationCallbackHolder;
    }

    public static void injectContext(OneIDSCALPBundle oneIDSCALPBundle, Context context) {
        oneIDSCALPBundle.context = context;
    }

    public static void injectWebViewFactory(OneIDSCALPBundle oneIDSCALPBundle, OneIDWebViewFactory oneIDWebViewFactory) {
        oneIDSCALPBundle.webViewFactory = oneIDWebViewFactory;
    }
}
