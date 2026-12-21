package com.contentsquare.android.sdk;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager", f = "TelemetryManager.kt", i = {0, 0, 1, 1}, l = {263, 264}, m = "processReport", n = {"this", "reportType", "this", "reportType"}, s = {"L$0", "L$1", "L$0", "L$1"})
public final class C0222j7 extends ContinuationImpl {
    public C0202h7 a;
    public String b;
    public Iterator c;
    public /* synthetic */ Object d;
    public final /* synthetic */ C0202h7 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0222j7(C0202h7 c0202h7, Continuation<? super C0222j7> continuation) {
        super(continuation);
        this.e = c0202h7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return C0202h7.a(this.e, null, this);
    }
}
