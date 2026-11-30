package com.onetrust.otpublishers.headless.cmp.api;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performBannerNetworkCall$2", f = "CoroutineUtil.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
public final class c extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ String l;
    public final /* synthetic */ b m;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performBannerNetworkCall$2$1", f = "CoroutineUtil.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        public int j;
        public final /* synthetic */ String k;
        public final /* synthetic */ b l;

        /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.api.c$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performBannerNetworkCall$2$1$1", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0004a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
            public final /* synthetic */ String j;
            public final /* synthetic */ b k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0004a(String str, b bVar, Continuation<? super C0004a> continuation) {
                super(2, continuation);
                this.j = str;
                this.k = bVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0004a(this.j, this.k, continuation);
            }

            public final Object invoke(Object obj, Object obj2) {
                return new C0004a(this.j, this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure(obj);
                String str = this.j;
                this.k.getClass();
                Intrinsics.checkNotNullParameter(str, "environment");
                String strReplace = "https://mobile-data.onetrust.io/cfw/cmp/v1/banner";
                Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/banner", "url");
                if (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) {
                    strReplace = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/banner", ".io", ".dev", true);
                }
                return new v(this.k.a).b(strReplace);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, b bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = str;
            this.l = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.k, this.l, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            l0 l0VarB = g1.b();
            C0004a c0004a = new C0004a(this.k, this.l, null);
            this.j = 1;
            Object objG = kotlinx.coroutines.i.g(l0VarB, c0004a, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, b bVar, Continuation<? super c> continuation) {
        super(2, continuation);
        this.l = str;
        this.m = bVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        c cVar = new c(this.l, this.m, continuation);
        cVar.k = obj;
        return cVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        w0 w0VarB = kotlinx.coroutines.i.b((p0) this.k, (CoroutineContext) null, (r0) null, new a(this.l, this.m, null), 3, (Object) null);
        this.j = 1;
        Object objAwait = w0VarB.await(this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }
}
