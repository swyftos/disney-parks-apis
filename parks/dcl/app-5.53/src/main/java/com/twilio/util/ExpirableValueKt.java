package com.twilio.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ExpirableValue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a>\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"expirableValue", "Lkotlin/properties/ReadWriteProperty;", "", "T", "Lkotlin/properties/Delegates;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "ttl", "Lkotlin/time/Duration;", "expirableValue-SxA4cEA", "(Lkotlin/properties/Delegates;Lkotlinx/coroutines/CoroutineScope;J)Lkotlin/properties/ReadWriteProperty;", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ExpirableValueKt {
    /* JADX INFO: renamed from: expirableValue-SxA4cEA, reason: not valid java name */
    public static final <T> ReadWriteProperty<Object, T> m2358expirableValueSxA4cEA(Delegates delegates, CoroutineScope coroutineScope, long j) {
        Intrinsics.checkNotNullParameter(delegates, "$this$expirableValue");
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        return new ExpirableValueKt$expirableValue$1(coroutineScope, j);
    }
}
