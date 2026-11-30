package com.braze.managers;

import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.LocationProviderName;
import com.braze.support.BrazeLogger;
import java.util.EnumSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class n {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final EnumSet a(BrazeConfigurationProvider brazeConfigurationProvider) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "appConfigurationProvider");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = EnumSet.of(LocationProviderName.PASSIVE, LocationProviderName.NETWORK);
        if (!brazeConfigurationProvider.getCustomLocationProviderNames().isEmpty()) {
            objectRef.element = brazeConfigurationProvider.getCustomLocationProviderNames();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ff.r4
                public final Object invoke() {
                    return com.braze.managers.n.a(objectRef);
                }
            }, 6, (Object) null);
        }
        Object obj = objectRef.element;
        Intrinsics.checkNotNullExpressionValue(obj, "element");
        return (EnumSet) obj;
    }

    public static final String a(Ref.ObjectRef objectRef) {
        return "Using location providers: " + objectRef.element;
    }
}
