package com.contentsquare.android.sdk;

import android.view.View;
import android.view.ViewGroup;
import com.contentsquare.android.api.model.CustomVar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder$generateScreenGraph$2", f = "VerticalComposeLazyScreenRecorder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class R7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super U4>, Object> {
    public final /* synthetic */ Q7 a;
    public final /* synthetic */ InterfaceC0183f8 b;
    public final /* synthetic */ Function2<View, G2, Unit> c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R7(Q7 q7, InterfaceC0183f8 interfaceC0183f8, Q7.d dVar, String str, Continuation continuation) {
        super(2, continuation);
        this.a = q7;
        this.b = interfaceC0183f8;
        this.c = dVar;
        this.d = str;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new R7(this.a, this.b, (Q7.d) this.c, this.d, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Q7 q7 = this.a;
        H7 h7 = q7.f;
        ViewGroup viewGroupB = q7.b();
        if (viewGroupB == null) {
            return null;
        }
        Q7 q8 = this.a;
        CustomVar[] customVarArr = ((C0227k2) q8.b).f;
        K1 k1 = q8.e;
        InterfaceC0183f8 interfaceC0183f8 = this.b;
        W4 w4 = new W4(q8.b(), false);
        Q7 q9 = this.a;
        U4 u4A = h7.a(viewGroupB, customVarArr, k1, interfaceC0183f8, w4, new Q7.a(q9.k, q9.m), this.c);
        String str = this.d;
        Q7 q10 = this.a;
        u4A.a = str;
        String strC = q10.c();
        Intrinsics.checkNotNullParameter(strC, "<set-?>");
        u4A.b = strC;
        return u4A;
    }
}
