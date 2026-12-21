package com.braze.managers;

import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.LocationProviderName;
import com.braze.support.BrazeLogger;
import java.util.EnumSet;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.util.EnumSet] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.EnumSet] */
    public final EnumSet a(BrazeConfigurationProvider appConfigurationProvider) {
        C4448t.f(appConfigurationProvider, "appConfigurationProvider");
        final N n10 = new N();
        n10.f47257a = EnumSet.of(LocationProviderName.PASSIVE, LocationProviderName.NETWORK);
        if (!appConfigurationProvider.getCustomLocationProviderNames().isEmpty()) {
            n10.f47257a = appConfigurationProvider.getCustomLocationProviderNames();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.m2
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.o.a(n10);
                }
            }, 6, (Object) null);
        }
        T element = n10.f47257a;
        C4448t.e(element, "element");
        return (EnumSet) element;
    }

    public static final String a(N n10) {
        return "Using location providers: " + n10.f47257a;
    }
}
