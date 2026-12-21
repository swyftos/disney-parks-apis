package com.disney.messaging.mobile.android.lib.webService.session;

import com.disney.messaging.mobile.android.lib.config.BeansContainer;
import com.disney.messaging.mobile.android.lib.webService.TokenProvider;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class TokenProviders {
    private static TokenProvider tokenProvider;

    public static TokenProvider getTokenProvider() {
        if (tokenProvider == null) {
            tokenProvider = defaultAuthZTokenProvider();
            LogInstrumentation.i("UMTokenProviders", "Token Provider was not explicitly set and will fall back on defaultAuthZTokenProvider()");
        }
        return tokenProvider;
    }

    public static TokenProvider defaultAuthZTokenProvider() {
        return BeansContainer.getInstance().getTokenProvider();
    }
}
