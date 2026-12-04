package com.braze.managers;

import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.LocationProviderName;
import com.braze.support.BrazeLogger;
import java.util.EnumSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.N;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final EnumSet a(BrazeConfigurationProvider brazeConfigurationProvider) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "appConfigurationProvider");
        final N n5 = new N();
        n5.a = EnumSet.of(LocationProviderName.PASSIVE, LocationProviderName.NETWORK);
        if (!brazeConfigurationProvider.getCustomLocationProviderNames().isEmpty()) {
            n5.a = brazeConfigurationProvider.getCustomLocationProviderNames();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.m2
                public final Object invoke() {
                    return com.braze.managers.o.a(n5);
                }
            }, 6, (Object) null);
        }
        Object obj = n5.a;
        kotlin.jvm.internal.t.e(obj, "element");
        return (EnumSet) obj;
    }

    public static final String a(N n5) {
        return "Using location providers: " + n5.a;
    }
}
