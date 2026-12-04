package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.o7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryReportProcessor", f = "TelemetryReportProcessor.kt", i = {0, 1, 2, 3, 4, 5}, l = {27, 28, 29, CoreConstants.SECONDS_TO_WAIT_FOR_COMPRESSION_JOBS, 31, 32}, m = "collectEventsFromAgents", n = {"this", "this", "this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
public final class C0242o7 extends ContinuationImpl {
    public C0252p7 a;
    public Iterator b;
    public Object c;
    public /* synthetic */ Object d;
    public final /* synthetic */ C0252p7 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0242o7(C0252p7 c0252p7, Continuation<? super C0242o7> continuation) {
        super(continuation);
        this.e = c0252p7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
