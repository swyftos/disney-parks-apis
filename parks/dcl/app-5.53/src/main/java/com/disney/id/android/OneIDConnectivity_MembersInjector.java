package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OneIDConnectivity_MembersInjector implements MembersInjector<OneIDConnectivity> {
    public static void injectAppContext(OneIDConnectivity oneIDConnectivity, Context context) {
        oneIDConnectivity.appContext = context;
    }

    public static void injectLogger(OneIDConnectivity oneIDConnectivity, Logger logger) {
        oneIDConnectivity.logger = logger;
    }
}
