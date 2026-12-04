package com.braze.location;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import java.util.EnumSet;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBrazeLocationApi f14529a;

    public b(Context context, EnumSet enumSet, BrazeConfigurationProvider brazeConfigurationProvider) {
        t.f(context, "context");
        t.f(enumSet, "allowedProviders");
        t.f(brazeConfigurationProvider, "appConfigurationProvider");
        IBrazeLocationApi iBrazeLocationApi = null;
        try {
            BrazeInternalLocationApi.Companion companion = BrazeInternalLocationApi.INSTANCE;
            Object objNewInstance = BrazeInternalLocationApi.class.getDeclaredConstructor(null).newInstance(null);
            t.d(objNewInstance, "null cannot be cast to non-null type com.braze.location.IBrazeLocationApi");
            iBrazeLocationApi = (IBrazeLocationApi) objNewInstance;
        } catch (Exception unused) {
        }
        this.f14529a = iBrazeLocationApi;
        if (iBrazeLocationApi != null) {
            iBrazeLocationApi.initWithContext(context, enumSet, brazeConfigurationProvider);
        }
    }
}
