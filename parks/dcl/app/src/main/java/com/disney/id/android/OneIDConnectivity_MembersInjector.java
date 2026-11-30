package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class OneIDConnectivity_MembersInjector implements MembersInjector<OneIDConnectivity> {
    public static void injectAppContext(OneIDConnectivity oneIDConnectivity, Context context) {
        oneIDConnectivity.appContext = context;
    }

    public static void injectLogger(OneIDConnectivity oneIDConnectivity, Logger logger) {
        oneIDConnectivity.logger = logger;
    }
}
