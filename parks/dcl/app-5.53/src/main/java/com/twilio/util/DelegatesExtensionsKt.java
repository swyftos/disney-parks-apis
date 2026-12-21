package com.twilio.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;

/* JADX INFO: compiled from: DelegatesExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00020\u0004¨\u0006\u0005"}, d2 = {"atomicNotNull", "Lkotlin/properties/ReadWriteProperty;", "", "T", "Lkotlin/properties/Delegates;", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DelegatesExtensionsKt {
    public static final <T> ReadWriteProperty<Object, T> atomicNotNull(Delegates delegates) {
        Intrinsics.checkNotNullParameter(delegates, "<this>");
        return new AtomicNotNullVar();
    }
}
