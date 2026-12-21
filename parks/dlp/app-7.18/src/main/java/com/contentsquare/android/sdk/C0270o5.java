package com.contentsquare.android.sdk;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import ch.qos.logback.core.net.SyslogConstants;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.o5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0270o5 {

    @NotNull
    public final C0163d8 a;

    @NotNull
    public final C0332u8 b;

    @NotNull
    public final Y2 c;

    @NotNull
    public final C0369z d;

    @Nullable
    public d e;

    @Nullable
    public C0369z.a f;

    @Nullable
    public C0332u8.a g;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.o5$a */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase", f = "ScrollViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 0}, l = {185, 196}, m = "onScrollCalculated", n = {"this", "config", "snapshotId", "coordinates", "snapshotIndex", "numberOfSnapshots"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
    public static final class a extends ContinuationImpl {
        public C0270o5 a;
        public AbstractC0348w5 b;
        public String c;
        public Point d;
        public int e;
        public int f;
        public /* synthetic */ Object g;
        public int i;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.g = obj;
            this.i |= Integer.MIN_VALUE;
            return C0270o5.this.a(null, null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.o5$b */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase", f = "ScrollViewCaptureUseCase.kt", i = {0}, l = {SyslogConstants.LOG_NEWS}, m = "restoreInitialScrollState", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {
        public C0270o5 a;
        public /* synthetic */ Object b;
        public int d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C0270o5.this.a(this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.o5$c */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase", f = "ScrollViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, l = {144, 163, 166}, m = "scrollView", n = {"this", "snapshotId", "snapshotConfig", "$this$scrollView_u24lambda_u241", "numberOfSnapshots", "scrollContainerLength", "singleTargetCoordinate", "page", "this", "throwable"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2"})
    public static final class c extends ContinuationImpl {
        public C0270o5 a;
        public Object b;
        public Object c;
        public C0270o5 d;
        public int e;
        public int f;
        public int g;
        public int h;
        public /* synthetic */ Object i;
        public int k;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.i = obj;
            this.k |= Integer.MIN_VALUE;
            return C0270o5.this.a(0, 0, 0, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.o5$d */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase$scrollView$2$1", f = "ScrollViewCaptureUseCase.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;
        public final /* synthetic */ String g;
        public final /* synthetic */ AbstractC0348w5 h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2, int i3, int i4, String str, AbstractC0348w5 abstractC0348w5, Continuation<? super d> continuation) {
            super(1, continuation);
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = str;
            this.h = abstractC0348w5;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return C0270o5.this.new d(this.c, this.d, this.e, this.f, this.g, this.h, continuation);
        }

        public final Object invoke(Object obj) {
            return create((Continuation) obj).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0270o5 c0270o5 = C0270o5.this;
                int i2 = this.c + 1;
                int i3 = this.d;
                int i4 = this.e;
                int i5 = this.f;
                String str = this.g;
                AbstractC0348w5 abstractC0348w5 = this.h;
                this.a = 1;
                if (c0270o5.a(i2, i3, i4, i5, str, abstractC0348w5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public C0270o5(C0163d8 c0163d8, C0332u8 c0332u8, Y2 y2) {
        C0369z c0369z = new C0369z();
        Intrinsics.checkNotNullParameter(c0163d8, "verticalScrollViewScreenRecorder");
        Intrinsics.checkNotNullParameter(c0332u8, "viewScroller");
        Intrinsics.checkNotNullParameter(y2, "pauseStateSetter");
        Intrinsics.checkNotNullParameter(c0369z, "appBarHandler");
        this.a = c0163d8;
        this.b = c0332u8;
        this.c = y2;
        this.d = c0369z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Object a(C0270o5 c0270o5, Point point, AbstractC0348w5 abstractC0348w5, Continuation continuation) throws NoWhenBranchMatchedException {
        int height;
        int i;
        boolean z = abstractC0348w5 instanceof AbstractC0348w5.a;
        if (z) {
            height = ((AbstractC0348w5.a) abstractC0348w5).a.getWidth();
        } else {
            if (!(abstractC0348w5 instanceof AbstractC0348w5.b ? true : abstractC0348w5 instanceof AbstractC0348w5.c)) {
                throw new NoWhenBranchMatchedException();
            }
            height = abstractC0348w5.a().getHeight();
        }
        int i2 = height;
        if (z) {
            i = point.x;
        } else {
            if (!(abstractC0348w5 instanceof AbstractC0348w5.b ? true : abstractC0348w5 instanceof AbstractC0348w5.c)) {
                throw new NoWhenBranchMatchedException();
            }
            i = point.y;
        }
        int i3 = i;
        float f = i2;
        int iCeil = (int) Math.ceil((i3 + f) / f);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        Object objA = c0270o5.a(0, iCeil, i2, i3, string, abstractC0348w5, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object a(AbstractC0348w5 abstractC0348w5, String str, Point point, int i, int i2, Continuation<? super Unit> continuation) {
        a aVar;
        AbstractC0348w5 abstractC0348w6;
        String str2;
        int i3;
        int i4;
        C0270o5 c0270o5;
        Point point2 = point;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i5 = aVar.i;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                aVar.i = i5 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.g;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = aVar.i;
        if (i6 != 0) {
            if (i6 == 1) {
                int i7 = aVar.f;
                int i8 = aVar.e;
                Point point3 = aVar.d;
                String str3 = aVar.c;
                AbstractC0348w5 abstractC0348w7 = aVar.b;
                c0270o5 = aVar.a;
                ResultKt.throwOnFailure(obj);
                i4 = i7;
                i3 = i8;
                point2 = point3;
                str2 = str3;
                abstractC0348w6 = abstractC0348w7;
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        C0332u8 c0332u8 = this.b;
        View viewA = abstractC0348w5.a();
        int i9 = point2.x;
        int i10 = point2.y;
        aVar.a = this;
        abstractC0348w6 = abstractC0348w5;
        aVar.b = abstractC0348w6;
        str2 = str;
        aVar.c = str2;
        aVar.d = point2;
        i3 = i;
        aVar.e = i3;
        i4 = i2;
        aVar.f = i4;
        aVar.i = 1;
        c0332u8.getClass();
        viewA.scrollTo(i9, i10);
        Object objA = C0263n8.a(viewA, aVar);
        if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objA = Unit.INSTANCE;
        }
        if (objA == coroutine_suspended) {
            return coroutine_suspended;
        }
        c0270o5 = this;
        Rect rect = new Rect();
        abstractC0348w6.a().getGlobalVisibleRect(rect);
        AbstractC0161d6.e eVar = new AbstractC0161d6.e(str2, point2, rect, i3, i4, abstractC0348w6);
        C0163d8 c0163d8 = c0270o5.a;
        aVar.a = null;
        aVar.b = null;
        aVar.c = null;
        aVar.d = null;
        aVar.i = 2;
        if (c0163d8.a(eVar, (Continuation<? super Unit>) aVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Continuation<? super Unit> continuation) {
        b bVar;
        Object objWithContext;
        WeakReference<View> weakReference;
        WeakReference<View> weakReference2;
        View view;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            C0369z c0369z = this.d;
            C0369z.a aVar = this.f;
            bVar.a = this;
            bVar.d = 1;
            c0369z.getClass();
            View view2 = (aVar == null || (weakReference2 = aVar.a) == null) ? null : weakReference2.get();
            View view3 = (aVar == null || (weakReference = aVar.b) == null) ? null : weakReference.get();
            if (view2 == null || view3 == null || (objWithContext = BuildersKt.withContext(c0369z.a, new B(view3, aVar, c0369z, view2, null), bVar)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = bVar.a;
            ResultKt.throwOnFailure(obj);
        }
        this.f = null;
        C0332u8 c0332u8 = this.b;
        C0332u8.a aVar2 = this.g;
        c0332u8.getClass();
        if ((aVar2 != null ? aVar2.b : null) != null && (view = aVar2.a.get()) != null) {
            Point point = aVar2.b;
            view.scrollTo(point.x, point.y);
        }
        this.g = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x009f A[Catch: all -> 0x00ff, TryCatch #2 {all -> 0x00ff, blocks: (B:44:0x00e7, B:46:0x00f1, B:50:0x0101, B:31:0x009b, B:33:0x009f, B:40:0x00b4, B:34:0x00a5, B:39:0x00af, B:52:0x0112, B:53:0x0117, B:37:0x00ab, B:30:0x0097, B:54:0x0118), top: B:73:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5 A[Catch: all -> 0x00ff, TryCatch #2 {all -> 0x00ff, blocks: (B:44:0x00e7, B:46:0x00f1, B:50:0x0101, B:31:0x009b, B:33:0x009f, B:40:0x00b4, B:34:0x00a5, B:39:0x00af, B:52:0x0112, B:53:0x0117, B:37:0x00ab, B:30:0x0097, B:54:0x0118), top: B:73:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab A[Catch: all -> 0x00ff, TryCatch #2 {all -> 0x00ff, blocks: (B:44:0x00e7, B:46:0x00f1, B:50:0x0101, B:31:0x009b, B:33:0x009f, B:40:0x00b4, B:34:0x00a5, B:39:0x00af, B:52:0x0112, B:53:0x0117, B:37:0x00ab, B:30:0x0097, B:54:0x0118), top: B:73:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00af A[Catch: all -> 0x00ff, TryCatch #2 {all -> 0x00ff, blocks: (B:44:0x00e7, B:46:0x00f1, B:50:0x0101, B:31:0x009b, B:33:0x009f, B:40:0x00b4, B:34:0x00a5, B:39:0x00af, B:52:0x0112, B:53:0x0117, B:37:0x00ab, B:30:0x0097, B:54:0x0118), top: B:73:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f1 A[Catch: all -> 0x00ff, TryCatch #2 {all -> 0x00ff, blocks: (B:44:0x00e7, B:46:0x00f1, B:50:0x0101, B:31:0x009b, B:33:0x009f, B:40:0x00b4, B:34:0x00a5, B:39:0x00af, B:52:0x0112, B:53:0x0117, B:37:0x00ab, B:30:0x0097, B:54:0x0118), top: B:73:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0101 A[Catch: all -> 0x00ff, TryCatch #2 {all -> 0x00ff, blocks: (B:44:0x00e7, B:46:0x00f1, B:50:0x0101, B:31:0x009b, B:33:0x009f, B:40:0x00b4, B:34:0x00a5, B:39:0x00af, B:52:0x0112, B:53:0x0117, B:37:0x00ab, B:30:0x0097, B:54:0x0118), top: B:73:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0112 A[Catch: all -> 0x00ff, TryCatch #2 {all -> 0x00ff, blocks: (B:44:0x00e7, B:46:0x00f1, B:50:0x0101, B:31:0x009b, B:33:0x009f, B:40:0x00b4, B:34:0x00a5, B:39:0x00af, B:52:0x0112, B:53:0x0117, B:37:0x00ab, B:30:0x0097, B:54:0x0118), top: B:73:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0118 A[Catch: all -> 0x00ff, TRY_LEAVE, TryCatch #2 {all -> 0x00ff, blocks: (B:44:0x00e7, B:46:0x00f1, B:50:0x0101, B:31:0x009b, B:33:0x009f, B:40:0x00b4, B:34:0x00a5, B:39:0x00af, B:52:0x0112, B:53:0x0117, B:37:0x00ab, B:30:0x0097, B:54:0x0118), top: B:73:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0131  */
    /* JADX WARN: Code duplicated, block: B:62:0x0141 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0158 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00db -> B:73:0x00e7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(int r24, int r25, int r26, int r27, java.lang.String r28, com.contentsquare.android.sdk.AbstractC0348w5 r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.contentsquare.android.sdk.C0270o5.a(int, int, int, int, java.lang.String, com.contentsquare.android.sdk.w5, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
