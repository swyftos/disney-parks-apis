package com.contentsquare.android.sdk;

import android.app.Activity;
import com.contentsquare.android.api.Currencies;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nStatusDialogManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatusDialogManager.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/statusdialog/StatusDialogManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
public final class N6 implements InterfaceC0166e1 {

    @NotNull
    public final M2 a;

    @NotNull
    public final Function0<Unit> b;

    @Nullable
    public DialogFragmentC0146c1 c;

    @Nullable
    public Function1<? super C0156d1, Unit> d;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.statusdialog.StatusDialogManager", f = "StatusDialogManager.kt", i = {}, l = {Currencies.AUD}, m = "showDialog", n = {}, s = {})
    public static final class a extends ContinuationImpl {
        public DialogFragmentC0146c1 a;
        public N6 b;
        public /* synthetic */ Object c;
        public int e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return N6.this.a((Continuation<? super Unit>) this);
        }
    }

    public N6(@NotNull M2 m2, @NotNull com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a.g gVar) {
        Intrinsics.checkNotNullParameter(m2, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(gVar, "onDialogDismissed");
        this.a = m2;
        this.b = gVar;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0166e1
    public final void a() {
        this.b.invoke();
        this.c = null;
        this.d = null;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0166e1
    public final void a(@NotNull DialogFragmentC0146c1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "callback");
        this.d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull Continuation<? super Unit> continuation) {
        a aVar;
        DialogFragmentC0146c1 dialogFragmentC0146c1;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DialogFragmentC0146c1 dialogFragmentC0146c2 = new DialogFragmentC0146c1();
            Activity activity = this.a.a.get();
            if (activity != null) {
                aVar.a = dialogFragmentC0146c2;
                aVar.b = this;
                aVar.e = 1;
                if (dialogFragmentC0146c2.a(activity, this, (Continuation<? super Unit>) aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            dialogFragmentC0146c1 = dialogFragmentC0146c2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = aVar.b;
            dialogFragmentC0146c1 = aVar.a;
            ResultKt.throwOnFailure(obj);
        }
        this.c = dialogFragmentC0146c1;
        return Unit.INSTANCE;
    }
}
