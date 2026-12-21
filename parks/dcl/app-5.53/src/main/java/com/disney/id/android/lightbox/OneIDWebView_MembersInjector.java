package com.disney.id.android.lightbox;

import com.disney.id.android.SWID;
import com.disney.id.android.bundler.Bundler;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OneIDWebView_MembersInjector implements MembersInjector<OneIDWebView> {
    public static void injectOneIDStorage(OneIDWebView oneIDWebView, ExposedStorage exposedStorage) {
        oneIDWebView.oneIDStorage = exposedStorage;
    }

    public static void injectLogger(OneIDWebView oneIDWebView, Logger logger) {
        oneIDWebView.logger = logger;
    }

    public static void injectBundle(OneIDWebView oneIDWebView, Bundler bundler) {
        oneIDWebView.bundle = bundler;
    }

    public static void injectTracker(OneIDWebView oneIDWebView, Tracker tracker) {
        oneIDWebView.tracker = tracker;
    }

    public static void injectSwid(OneIDWebView oneIDWebView, SWID swid) {
        oneIDWebView.swid = swid;
    }
}
