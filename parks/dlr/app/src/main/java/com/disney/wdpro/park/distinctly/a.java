package com.disney.wdpro.park.distinctly;

import android.content.Context;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Instrumented
public class a {
    private static final String DEFAULT_PREFS = "default";
    private static final String DISTINCTLY_PREFERENCES = "DISTINCTLY_SHARED_PREFERENCES";
    private final Context context;
    private final Gson gsonObject;
}
