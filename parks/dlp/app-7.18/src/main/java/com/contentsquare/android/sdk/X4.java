package com.contentsquare.android.sdk;

import android.view.View;
import android.view.ViewGroup;
import com.amazonaws.services.s3.internal.Constants;
import com.contentsquare.android.api.model.CustomVar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class X4 {

    @NotNull
    public final K1 a;

    @NotNull
    public final MutableStateFlow<Z4> b;

    @NotNull
    public final H7 c;

    @NotNull
    public final C0173e8 d;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.ScreenGraphProducer", f = "ScreenGraphProducer.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {43}, m = "obtain", n = {"this", "rootView", Constants.URL_ENCODING, "screenName", "customVars", "screenGraphCallbackListener", "composeScreenGraphGenerator"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    public static final class a extends ContinuationImpl {
        public X4 a;
        public ViewGroup b;
        public String c;
        public String d;
        public CustomVar[] e;
        public N0 f;
        public Function2 g;
        public /* synthetic */ Object h;
        public int j;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.h = obj;
            this.j |= Integer.MIN_VALUE;
            return X4.this.a(null, null, null, null, null, null, this);
        }
    }

    public X4(@NotNull K1 k1, @NotNull MutableStateFlow<Z4> mutableStateFlow, @NotNull H7 h7, @NotNull C0173e8 c0173e8) {
        Intrinsics.checkNotNullParameter(k1, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(h7, "treeTraverser");
        Intrinsics.checkNotNullParameter(c0173e8, "viewBitmapProviderFactory");
        this.a = k1;
        this.b = mutableStateFlow;
        this.c = h7;
        this.d = c0173e8;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull ViewGroup viewGroup, @NotNull String str, @NotNull String str2, @NotNull CustomVar[] customVarArr, @NotNull N0 n0, @NotNull Function2<? super View, ? super InterfaceC0183f8, ? extends AbstractC0149c4> function2, @NotNull Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.j = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.h;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.j;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            C0203h8 c0203h8 = new C0203h8(new S3(), this.d.a);
            aVar.a = this;
            aVar.b = viewGroup;
            aVar.c = str;
            aVar.d = str2;
            aVar.e = customVarArr;
            aVar.f = n0;
            aVar.g = function2;
            aVar.j = 1;
            objA = c0203h8.a(aVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function2 = aVar.g;
            n0 = aVar.f;
            customVarArr = aVar.e;
            str2 = aVar.d;
            str = aVar.c;
            viewGroup = aVar.b;
            this = aVar.a;
            ResultKt.throwOnFailure(objA);
        }
        ViewGroup viewGroup2 = viewGroup;
        CustomVar[] customVarArr2 = customVarArr;
        Function2<? super View, ? super InterfaceC0183f8, ? extends AbstractC0149c4> function3 = function2;
        InterfaceC0183f8 interfaceC0183f8 = (InterfaceC0183f8) objA;
        String strA = interfaceC0183f8.a(viewGroup2);
        this.b.tryEmit(Z4.f.a);
        U4 u4A = this.c.a(viewGroup2, customVarArr2, this.a, interfaceC0183f8, new W4(viewGroup2, interfaceC0183f8.a()), function3, I7.a);
        u4A.a = str;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        u4A.b = str2;
        if (this.a.b()) {
            this.a.a(u4A, strA, interfaceC0183f8, n0, this.b);
        } else {
            this.b.tryEmit(Z4.g.a);
            n0.a(u4A, strA, interfaceC0183f8.a());
        }
        return Unit.INSTANCE;
    }
}
