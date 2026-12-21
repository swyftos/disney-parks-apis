package com.contentsquare.android.sdk;

import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import com.contentsquare.android.api.Currencies;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C4 {

    public static final class a {

        @NotNull
        public final WeakReference<RecyclerView> a;

        @Nullable
        public final Parcelable b;

        public a(@NotNull WeakReference<RecyclerView> weakReference, @Nullable Parcelable parcelable) {
            Intrinsics.checkNotNullParameter(weakReference, "recyclerViewRef");
            this.a = weakReference;
            this.b = parcelable;
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewScroller", f = "RecyclerViewScroller.kt", i = {0}, l = {Currencies.AUD, 38}, m = "scrollByAndWait", n = {"delayAfterScrollMilliseconds"}, s = {"I$0"})
    public static final class b extends ContinuationImpl {
        public int a;
        public /* synthetic */ Object b;
        public int d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C4.this.a(null, 0, 0, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull RecyclerView recyclerView, int i, int i2, @NotNull Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.d = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = bVar.d;
        if (i4 != 0) {
            if (i4 == 1) {
                i2 = bVar.a;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        recyclerView.scrollBy(0, i);
        recyclerView.requestLayout();
        bVar.a = i2;
        bVar.d = 1;
        if (C0263n8.a(recyclerView, (Continuation<? super Unit>) bVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (i2 <= 0) {
            return Unit.INSTANCE;
        }
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(i2, DurationUnit.MILLISECONDS);
        bVar.d = 2;
        if (DelayKt.delay-VtjQ1oo(duration, bVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull RecyclerView recyclerView, int i, @NotNull Continuation continuation) {
        D4 d4;
        if (continuation instanceof D4) {
            d4 = (D4) continuation;
            int i2 = d4.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d4.d = i2 - Integer.MIN_VALUE;
            } else {
                d4 = new D4(this, continuation);
            }
        } else {
            d4 = new D4(this, continuation);
        }
        Object obj = d4.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = d4.d;
        if (i3 != 0) {
            if (i3 == 1) {
                i = d4.a;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        recyclerView.scrollToPosition(0);
        d4.a = i;
        d4.d = 1;
        if (C0263n8.a(recyclerView, (Continuation<? super Unit>) d4) == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (i <= 0) {
            return Unit.INSTANCE;
        }
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(i, DurationUnit.MILLISECONDS);
        d4.d = 2;
        if (DelayKt.delay-VtjQ1oo(duration, d4) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
