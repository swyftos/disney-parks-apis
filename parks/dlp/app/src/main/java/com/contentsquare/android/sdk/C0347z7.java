package com.contentsquare.android.sdk;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.z7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TimeAgent", f = "TimeAgent.kt", i = {0}, l = {SyslogConstants.LOG_AUTHPRIV}, m = "storeOnDisk", n = {"this"}, s = {"L$0"})
public final class C0347z7 extends ContinuationImpl {
    public C0338y7 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C0338y7 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0347z7(C0338y7 c0338y7, Continuation<? super C0347z7> continuation) {
        super(continuation);
        this.c = c0338y7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(this);
    }
}
