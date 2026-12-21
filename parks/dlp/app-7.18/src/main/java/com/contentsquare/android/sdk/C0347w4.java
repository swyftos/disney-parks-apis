package com.contentsquare.android.sdk;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.w4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewCaptureUseCase$capture$2", f = "RecyclerViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 2}, l = {64, 65, 81}, m = "invokeSuspend", n = {"recyclerView", "snapshotId", "scrollRect", "delayAfterScrollMilliseconds", "numberOfItems", "throwable"}, s = {"L$2", "L$3", "L$4", "I$0", "I$1", "L$2"})
public final class C0347w4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public Object a;
    public Object b;
    public String c;
    public Rect d;
    public int e;
    public int f;
    public int g;
    public /* synthetic */ Object h;
    public final /* synthetic */ C0338v4 i;
    public final /* synthetic */ AbstractC0348w5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0347w4(C0338v4 c0338v4, AbstractC0348w5 abstractC0348w5, Continuation<? super C0347w4> continuation) {
        super(2, continuation);
        this.i = c0338v4;
        this.j = abstractC0348w5;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        C0347w4 c0347w4 = new C0347w4(this.i, this.j, continuation);
        c0347w4.h = obj;
        return c0347w4;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x018f  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a5 A[RETURN] */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        Object obj3;
        C0338v4 c0338v4;
        Throwable th;
        int i;
        C0338v4 c0338v5;
        int i2;
        AbstractC0348w5 abstractC0348w5;
        String str;
        RecyclerView recyclerView;
        Rect rect;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.g;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    int i4 = this.f;
                    int i5 = this.e;
                    Rect rect2 = this.d;
                    str = this.c;
                    RecyclerView recyclerView2 = (RecyclerView) this.b;
                    AbstractC0348w5 abstractC0348w6 = (AbstractC0348w5) this.a;
                    C0338v4 c0338v6 = (C0338v4) this.h;
                    ResultKt.throwOnFailure(obj);
                    recyclerView = recyclerView2;
                    rect = rect2;
                    abstractC0348w5 = abstractC0348w6;
                    i2 = i4;
                    c0338v5 = c0338v6;
                    i = i5;
                } else {
                    if (i3 == 2) {
                        c0338v5 = (C0338v4) this.h;
                        ResultKt.throwOnFailure(obj);
                        C0338v4.a(c0338v5);
                        C0338v4.i.d("end capture");
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        obj3 = obj2;
                        c0338v4 = this.i;
                        th = Result.exceptionOrNull-impl(obj3);
                        if (th != null) {
                            C0338v4.a(c0338v4);
                            this.h = obj3;
                            this.a = c0338v4;
                            this.b = th;
                            this.c = null;
                            this.d = null;
                            this.g = 3;
                            if (YieldKt.yield(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Result.box-impl(obj3);
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) this.b;
                    c0338v4 = (C0338v4) this.a;
                    obj3 = this.h;
                    ResultKt.throwOnFailure(obj);
                }
                c0338v4.a.a(th);
                return Result.box-impl(obj3);
            }
            ResultKt.throwOnFailure(obj);
            C0338v4 c0338v7 = this.i;
            AbstractC0348w5 abstractC0348w7 = this.j;
            Result.Companion companion = Result.Companion;
            Logger logger = C0338v4.i;
            logger.d("start capturing");
            c0338v7.e = null;
            c0338v7.f.clear();
            i = c0338v7.d.getInt(PreferencesKey.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            View viewA = abstractC0348w7.a();
            RecyclerView recyclerView3 = viewA instanceof RecyclerView ? (RecyclerView) viewA : null;
            if (recyclerView3 != null) {
                Rect rect3 = new Rect();
                recyclerView3.getGlobalVisibleRect(rect3);
                rect3.top = Math.min(rect3.top + recyclerView3.getPaddingTop(), rect3.bottom);
                rect3.bottom = Math.max(rect3.bottom - recyclerView3.getPaddingBottom(), rect3.top);
                logger.d("container height: " + recyclerView3.getHeight() + ", inner without padding: " + rect3.height());
                if (rect3.height() > 0) {
                    int iA = C0338v4.a(recyclerView3);
                    int i6 = iA + 1;
                    logger.d("targetScrollPosition: " + iA + ", numberOfItems: " + i6);
                    if (iA >= 0) {
                        CollectionsKt.addAll(c0338v7.f, new IntRange(0, iA));
                        c0338v7.b.getClass();
                        Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                        WeakReference weakReference = new WeakReference(recyclerView3);
                        RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                        c0338v7.e = new C4.a(weakReference, layoutManager != null ? layoutManager.onSaveInstanceState() : null);
                        C4 c4 = c0338v7.b;
                        this.h = c0338v7;
                        this.a = abstractC0348w7;
                        this.b = recyclerView3;
                        this.c = string;
                        this.d = rect3;
                        this.e = i;
                        this.f = i6;
                        this.g = 1;
                        if (c4.a(recyclerView3, i, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        c0338v5 = c0338v7;
                        i2 = i6;
                        abstractC0348w5 = abstractC0348w7;
                        str = string;
                        recyclerView = recyclerView3;
                        rect = rect3;
                    }
                }
                C0338v4.i.d("end capture");
            }
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            obj3 = obj2;
            c0338v4 = this.i;
            th = Result.exceptionOrNull-impl(obj3);
            if (th != null) {
                C0338v4.a(c0338v4);
                this.h = obj3;
                this.a = c0338v4;
                this.b = th;
                this.c = null;
                this.d = null;
                this.g = 3;
                if (YieldKt.yield(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c0338v4.a.a(th);
            }
            return Result.box-impl(obj3);
            this.h = c0338v5;
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.g = 2;
            if (C0338v4.a(c0338v5, abstractC0348w5, str, recyclerView, rect, i2, i, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            C0338v4.a(c0338v5);
            C0338v4.i.d("end capture");
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        obj3 = obj2;
        c0338v4 = this.i;
        th = Result.exceptionOrNull-impl(obj3);
        if (th != null) {
            C0338v4.a(c0338v4);
            this.h = obj3;
            this.a = c0338v4;
            this.b = th;
            this.c = null;
            this.d = null;
            this.g = 3;
            if (YieldKt.yield(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            c0338v4.a.a(th);
        }
        return Result.box-impl(obj3);
    }
}
