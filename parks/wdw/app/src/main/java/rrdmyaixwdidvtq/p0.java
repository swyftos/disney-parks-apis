package rrdmyaixwdidvtq;

import android.content.Context;
import com.inmobile.InMobileCallback;
import com.inmobile.InMobileException;
import com.inmobile.InvalidParameterException;
import com.inmobile.MMEWrapperCallback;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0080@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aF\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aZ\u0010\u0014\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0007\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aZ\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00162*\u0010\u0007\u001a&\b\u0001\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00170\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u001a*\u00020\u00192\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"T", "", "methodCode", "apiStatsId", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "apiSurfaceMethod", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apiSurfaceMethodBlocking", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "requireAndroidContext", "(Landroid/content/Context;)Landroid/content/Context;", "Lkotlinx/coroutines/p0;", "Lcom/inmobile/InMobileCallback;", "callback", "", "apiSurfaceMethodLaunch", "(Lkotlinx/coroutines/p0;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;Lkotlin/jvm/functions/Function1;)V", "Lcom/inmobile/MMEWrapperCallback;", "", "(Lkotlinx/coroutines/p0;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/MMEWrapperCallback;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/inmobile/InMobileException;", "asInMobileException", "(Ljava/lang/Throwable;Ljava/lang/String;)Lcom/inmobile/InMobileException;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApiCallWrappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiCallWrappers.kt\ncom/inmobile/sse/utilities/ApiCallWrappersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class p0 {
    public static int a = 23;
    public static int b = 1;
    public static int c = 2;
    public static int d;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodLaunch$1", f = "ApiCallWrappers.kt", i = {}, l = {56, 57}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;
        private /* synthetic */ Object p;
        public final /* synthetic */ String q;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> r;
        public final /* synthetic */ InMobileCallback<T> s;
        public final /* synthetic */ String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Function1<? super Continuation<? super T>, ?> function1, InMobileCallback<T> inMobileCallback, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = str;
            this.r = function1;
            this.s = inMobileCallback;
            this.t = str2;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 37;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.q, this.r, this.s, this.t, continuation);
            int iL = ((l() + k()) * l()) % n();
            m();
            aVar.p = obj;
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) obj;
            Continuation<? super Unit> continuation = (Continuation) obj2;
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            return o(p0Var, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
        
            if (r9 == r0) goto L23;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = l()
                int r2 = k()
                int r1 = r1 + r2
                int r2 = l()
                int r1 = r1 * r2
                int r2 = n()
                int r1 = r1 % r2
                m()
                int r1 = r8.o
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L3b
                if (r1 == r3) goto L33
                if (r1 != r2) goto L2b
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L29
                goto L76
            L29:
                r9 = move-exception
                goto L7b
            L2b:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L33:
                java.lang.Object r1 = r8.p
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L29
                goto L6b
            L3b:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.p
                kotlinx.coroutines.p0 r9 = (kotlinx.coroutines.p0) r9
                java.lang.String r9 = r8.q
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super T>, java.lang.Object> r1 = r8.r
                kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L29
                rrdmyaixwdidvtq.q0 r5 = rrdmyaixwdidvtq.q0.a     // Catch: java.lang.Throwable -> L29
                int r6 = l()
                int r7 = k()
                int r6 = r6 + r7
                int r7 = l()
                int r6 = r6 * r7
                int r7 = n()
                int r6 = r6 % r7
                m()
                r8.p = r1     // Catch: java.lang.Throwable -> L29
                r8.o = r3     // Catch: java.lang.Throwable -> L29
                java.lang.Object r9 = r5.b(r9, r8)     // Catch: java.lang.Throwable -> L29
                if (r9 != r0) goto L6b
                goto L75
            L6b:
                r8.p = r4     // Catch: java.lang.Throwable -> L29
                r8.o = r2     // Catch: java.lang.Throwable -> L29
                java.lang.Object r9 = r1.invoke(r8)     // Catch: java.lang.Throwable -> L29
                if (r9 != r0) goto L76
            L75:
                return r0
            L76:
                java.lang.Object r9 = kotlin.Result.constructor-impl(r9)     // Catch: java.lang.Throwable -> L29
                goto L85
            L7b:
                kotlin.Result$Companion r0 = kotlin.Result.Companion
                java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
                java.lang.Object r9 = kotlin.Result.constructor-impl(r9)
            L85:
                com.inmobile.InMobileCallback<T> r0 = r8.s
                boolean r1 = kotlin.Result.isSuccess-impl(r9)
                if (r1 == 0) goto L90
                r0.onComplete(r9, r4)
            L90:
                java.lang.String r0 = r8.t
                com.inmobile.InMobileCallback<T> r8 = r8.s
                java.lang.Throwable r9 = kotlin.Result.exceptionOrNull-impl(r9)
                if (r9 == 0) goto La1
                com.inmobile.InMobileException r9 = rrdmyaixwdidvtq.p0.f(r9, r0)
                r8.onComplete(r4, r9)
            La1:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.p0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            a aVarCreate = create(p0Var, continuation);
            int iL = ((l() + k()) * l()) % n();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            m();
            return aVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethod$2$1", f = "ApiCallWrappers.kt", i = {}, l = {32, 33}, m = "invokeSuspend", n = {}, s = {})
    public static final class b<T> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super T>, Object> {
        public int o;
        public final /* synthetic */ String p;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Function1<? super Continuation<? super T>, ?> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = str;
            this.q = function1;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 31;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            b bVar = new b(this.p, this.q, continuation);
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iL = ((l() + k()) * l()) % n();
            m();
            Object objO = o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return objO;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                q0 q0Var = q0.a;
                String str = this.p;
                this.o = 1;
                if (q0Var.b(str, this) != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super T>, Object> function1 = this.q;
            this.o = 2;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super T> continuation) {
            b bVarCreate = create(p0Var, continuation);
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return bVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodBlocking$1", f = "ApiCallWrappers.kt", i = {}, l = {81, 82}, m = "invokeSuspend", n = {}, s = {})
    public static final class c<T> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super T>, Object> {
        public int o;
        private /* synthetic */ Object p;
        public final /* synthetic */ String q;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> r;
        public final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Function1<? super Continuation<? super T>, ?> function1, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = str;
            this.r = function1;
            this.s = str2;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 29;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.q, this.r, this.s, continuation);
            cVar.p = obj;
            return cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        
            if (r8 == r0) goto L23;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) throws com.inmobile.InMobileException {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L12
                goto L59
            L12:
                r8 = move-exception
                goto L5e
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                java.lang.Object r1 = r7.p
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L12
                goto L4d
            L24:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.p
                kotlinx.coroutines.p0 r8 = (kotlinx.coroutines.p0) r8
                java.lang.String r8 = r7.q
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super T>, java.lang.Object> r1 = r7.r
                kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L12
                rrdmyaixwdidvtq.q0 r4 = rrdmyaixwdidvtq.q0.a     // Catch: java.lang.Throwable -> L12
                int r5 = l()
                int r6 = m()
                int r6 = r6 + r5
                int r5 = r5 * r6
                int r6 = k()
                int r5 = r5 % r6
                r7.p = r1     // Catch: java.lang.Throwable -> L12
                r7.o = r3     // Catch: java.lang.Throwable -> L12
                java.lang.Object r8 = r4.b(r8, r7)     // Catch: java.lang.Throwable -> L12
                if (r8 != r0) goto L4d
                goto L58
            L4d:
                r8 = 0
                r7.p = r8     // Catch: java.lang.Throwable -> L12
                r7.o = r2     // Catch: java.lang.Throwable -> L12
                java.lang.Object r8 = r1.invoke(r7)     // Catch: java.lang.Throwable -> L12
                if (r8 != r0) goto L59
            L58:
                return r0
            L59:
                java.lang.Object r8 = kotlin.Result.constructor-impl(r8)     // Catch: java.lang.Throwable -> L12
                goto L68
            L5e:
                kotlin.Result$Companion r0 = kotlin.Result.Companion
                java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
                java.lang.Object r8 = kotlin.Result.constructor-impl(r8)
            L68:
                java.lang.String r7 = r7.s
                java.lang.Throwable r0 = kotlin.Result.exceptionOrNull-impl(r8)
                if (r0 != 0) goto L87
                int r7 = l()
                int r0 = m()
                int r7 = r7 + r0
                int r0 = l()
                int r7 = r7 * r0
                int r0 = k()
                int r7 = r7 % r0
                n()
                return r8
            L87:
                com.inmobile.InMobileException r7 = rrdmyaixwdidvtq.p0.f(r0, r7)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.p0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super T> continuation) throws InMobileException {
            c cVarCreate = create(p0Var, continuation);
            int iL = ((l() + m()) * l()) % k();
            n();
            Object objInvokeSuspend = cVarCreate.invokeSuspend(Unit.INSTANCE);
            int iL2 = ((l() + m()) * l()) % k();
            n();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodLaunch$2", f = "ApiCallWrappers.kt", i = {}, l = {108, 109}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;
        private /* synthetic */ Object p;
        public final /* synthetic */ String q;
        public final /* synthetic */ Function1<Continuation<? super Map<String, ?>>, Object> r;
        public final /* synthetic */ MMEWrapperCallback s;
        public final /* synthetic */ String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Function1<? super Continuation<? super Map<String, ?>>, ?> function1, MMEWrapperCallback mMEWrapperCallback, String str2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.q = str;
            this.r = function1;
            this.s = mMEWrapperCallback;
            this.t = str2;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 69;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.q, this.r, this.s, this.t, continuation);
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            dVar.p = obj;
            return dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            if (r7 == r0) goto L21;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.o
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L13
                goto L4a
            L13:
                r7 = move-exception
                goto L51
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                java.lang.Object r1 = r6.p
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L13
                goto L3f
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.p
                kotlinx.coroutines.p0 r7 = (kotlinx.coroutines.p0) r7
                java.lang.String r7 = r6.q
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ?>>, java.lang.Object> r1 = r6.r
                kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L13
                rrdmyaixwdidvtq.q0 r5 = rrdmyaixwdidvtq.q0.a     // Catch: java.lang.Throwable -> L13
                r6.p = r1     // Catch: java.lang.Throwable -> L13
                r6.o = r4     // Catch: java.lang.Throwable -> L13
                java.lang.Object r7 = r5.b(r7, r6)     // Catch: java.lang.Throwable -> L13
                if (r7 != r0) goto L3f
                goto L49
            L3f:
                r6.p = r3     // Catch: java.lang.Throwable -> L13
                r6.o = r2     // Catch: java.lang.Throwable -> L13
                java.lang.Object r7 = r1.invoke(r6)     // Catch: java.lang.Throwable -> L13
                if (r7 != r0) goto L4a
            L49:
                return r0
            L4a:
                java.util.Map r7 = (java.util.Map) r7     // Catch: java.lang.Throwable -> L13
                java.lang.Object r7 = kotlin.Result.constructor-impl(r7)     // Catch: java.lang.Throwable -> L13
                goto L5b
            L51:
                kotlin.Result$Companion r0 = kotlin.Result.Companion
                java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
                java.lang.Object r7 = kotlin.Result.constructor-impl(r7)
            L5b:
                com.inmobile.MMEWrapperCallback r0 = r6.s
                boolean r1 = kotlin.Result.isSuccess-impl(r7)
                if (r1 == 0) goto L69
                r1 = r7
                java.util.Map r1 = (java.util.Map) r1
                r0.onComplete(r4, r1, r3)
            L69:
                java.lang.String r0 = r6.t
                com.inmobile.MMEWrapperCallback r6 = r6.s
                int r1 = l()
                int r2 = m()
                int r2 = r2 + r1
                int r1 = r1 * r2
                int r2 = k()
                int r1 = r1 % r2
                java.lang.Throwable r7 = kotlin.Result.exceptionOrNull-impl(r7)
                if (r7 == 0) goto L99
                com.inmobile.InMobileException r7 = rrdmyaixwdidvtq.p0.f(r7, r0)
                r0 = 0
                r6.onComplete(r0, r3, r7)
                int r6 = l()
                int r7 = m()
                int r7 = r7 + r6
                int r6 = r6 * r7
                int r7 = k()
                int r6 = r6 % r7
            L99:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.p0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            if (((l() + m()) * l()) % k() != n()) {
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
            }
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt", f = "ApiCallWrappers.kt", i = {0}, l = {31}, m = "apiSurfaceMethod", n = {"methodCode"}, s = {"L$0"})
    public static final class e<T> extends ContinuationImpl {
        public Object o;
        public /* synthetic */ Object p;
        public int q;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 31;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.q |= Integer.MIN_VALUE;
            int iL = ((l() + k()) * l()) % n();
            m();
            return p0.k(null, null, null, this);
        }
    }

    public static int a() {
        return 2;
    }

    public static int b() {
        return 1;
    }

    public static int c() {
        return 53;
    }

    public static int d() {
        return 0;
    }

    public static final void e(@NotNull kotlinx.coroutines.p0 p0Var, @NotNull String str, @NotNull String str2, @NotNull MMEWrapperCallback mMEWrapperCallback, @NotNull Function1<? super Continuation<? super Map<String, ?>>, ?> function1) {
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        Intrinsics.checkNotNullParameter(str, "methodCode");
        int i = a;
        if ((i * (b() + i)) % c != 0) {
            a = c();
            d = c();
        }
        Intrinsics.checkNotNullParameter(str2, "apiStatsId");
        Intrinsics.checkNotNullParameter(mMEWrapperCallback, "callback");
        Intrinsics.checkNotNullParameter(function1, "block");
        m mVarA = j.c.a();
        int i2 = a;
        if ((i2 * (b + i2)) % c != 0) {
            a = c();
            d = 91;
        }
        kotlinx.coroutines.i.d(p0Var, mVarA, (kotlinx.coroutines.r0) null, new d(str2, function1, mMEWrapperCallback, str, null), 2, (Object) null);
    }

    @NotNull
    public static final InMobileException f(@NotNull Throwable th, @Nullable String str) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof InMobileException) {
            InMobileException inMobileException = (InMobileException) th;
            if (((c() + b) * c()) % c != d) {
                a = 43;
                d = c();
            }
            inMobileException.setMethodCode$sse_stNormalRelease(str);
            return (InMobileException) th;
        }
        s0.a aVar = s0.a;
        aVar.g("An internal exception made its way to the external API surface and will be reduced to a generic InMobileException. Original stacktrace follows.", new Object[0]);
        aVar.k(th);
        String message = th.getMessage();
        if (message == null) {
            message = th.toString();
        }
        InMobileException inMobileException2 = new InMobileException("INMOBILE_EXCEPTION", message, (InMobileException.θθππθθθ) null, 4, (DefaultConstructorMarker) null);
        int i = a;
        if (((b + i) * i) % a() != d) {
            a = 76;
            d = c();
        }
        inMobileException2.setMethodCode$sse_stNormalRelease(str);
        return inMobileException2;
    }

    public static final <T> T g(@NotNull String str, @NotNull String str2, @NotNull Function1<? super Continuation<? super T>, ?> function1) {
        int i = a;
        if (((b + i) * i) % c != d) {
            a = c();
            d = c();
            int i2 = a;
            if ((i2 * (b + i2)) % c != 0) {
                a = 25;
                d = c();
            }
        }
        Intrinsics.checkNotNullParameter(str, "methodCode");
        Intrinsics.checkNotNullParameter(str2, "apiStatsId");
        Intrinsics.checkNotNullParameter(function1, "block");
        return (T) kotlinx.coroutines.i.e(j.c.a(), new c(str2, function1, str, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    @NotNull
    public static final Context h(@Nullable Context context) throws InvalidParameterException {
        if (context == null) {
            int i = a;
            if ((i * (b + i)) % c != 0) {
                a = 23;
                d = 50;
            }
            throw new InvalidParameterException("MISSING_PARAMETER : APP", "Context is null during initialize");
        }
        k0.a.a(context);
        int i2 = a;
        if (((b + i2) * i2) % c != d()) {
            a = 20;
            d = 91;
        }
        return context;
    }

    public static final <T> void i(@NotNull kotlinx.coroutines.p0 p0Var, @NotNull String str, @NotNull String str2, @NotNull InMobileCallback<T> inMobileCallback, @NotNull Function1<? super Continuation<? super T>, ?> function1) {
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        Intrinsics.checkNotNullParameter(str, "methodCode");
        Intrinsics.checkNotNullParameter(str2, "apiStatsId");
        Intrinsics.checkNotNullParameter(inMobileCallback, "callback");
        Intrinsics.checkNotNullParameter(function1, "block");
        m mVarA = j.c.a();
        a aVar = new a(str2, function1, inMobileCallback, str, null);
        int i = a;
        int i2 = b;
        int i3 = c;
        if (((i + i2) * i) % i3 != d) {
            if ((i * (i2 + i)) % i3 != 0) {
                a = 10;
                d = c();
            }
            a = 96;
            d = c();
        }
        kotlinx.coroutines.i.d(p0Var, mVarA, (kotlinx.coroutines.r0) null, aVar, 2, (Object) null);
    }

    public static /* synthetic */ InMobileException j(Throwable th, String str, int i, Object obj) {
        int i2 = a;
        int i3 = b;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % a() != d) {
            a = c();
            d = c();
        }
        if ((i4 * i2) % c != d) {
            a = c();
            d = 86;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return f(th, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <T> Object k(@NotNull String str, @NotNull String str2, @NotNull Function1<? super Continuation<? super T>, ?> function1, @NotNull Continuation<? super T> continuation) throws InMobileException {
        e eVar;
        Object obj;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.q = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objG = eVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = a;
        if ((i2 * (b + i2)) % c != 0) {
            a = c();
            b = c();
        }
        int i3 = eVar.q;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                kotlinx.coroutines.l0 l0VarA = g1.a();
                b bVar = new b(str2, function1, null);
                eVar.o = str;
                eVar.q = 1;
                objG = kotlinx.coroutines.i.g(l0VarA, bVar, eVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = eVar.o;
                int i4 = a;
                if ((i4 * (b + i4)) % c != 0) {
                    a = c();
                    b = 66;
                }
                str = (String) obj2;
                ResultKt.throwOnFailure(objG);
            }
            obj = Result.constructor-impl(objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null) {
            return obj;
        }
        throw f(th2, str);
    }
}
