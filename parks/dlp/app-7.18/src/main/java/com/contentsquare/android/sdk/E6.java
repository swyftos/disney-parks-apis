package com.contentsquare.android.sdk;

import androidx.media3.ui.DefaultTimeBar;
import com.contentsquare.android.api.Currencies;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.srm.SrmPayloadSplitter$split$1", f = "SrmPayloadSplitter.kt", i = {0, 0, 0}, l = {DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP, Currencies.AUD}, m = "invokeSuspend", n = {"$this$sequence", "bucket", "position"}, s = {"L$0", "L$1", "I$0"})
public final class E6 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super byte[]>, Continuation<? super Unit>, Object> {
    public C0205i0 a;
    public int b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ F6 f;
    public final /* synthetic */ List<G6> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E6(int i, F6 f6, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.e = i;
        this.f = f6;
        this.g = arrayList;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        E6 e6 = new E6(this.e, this.f, (ArrayList) this.g, continuation);
        e6.d = obj;
        return e6;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((SequenceScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    /* JADX WARN: Code duplicated, block: B:16:0x009b A[LOOP:0: B:14:0x0095->B:16:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:20:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:22:0x0102  */
    /* JADX WARN: Code duplicated, block: B:24:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0122  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0111 -> B:25:0x0114). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x0102
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.contentsquare.android.sdk.E6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
