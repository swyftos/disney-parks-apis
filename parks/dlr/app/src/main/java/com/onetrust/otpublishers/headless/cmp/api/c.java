package com.onetrust.otpublishers.headless.cmp.api;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performBannerNetworkCall$2", f = "CoroutineUtil.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
public final class c extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ String q;
    public final /* synthetic */ b r;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performBannerNetworkCall$2$1", f = "CoroutineUtil.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        public int o;
        public final /* synthetic */ String p;
        public final /* synthetic */ b q;

        /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.api.c$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performBannerNetworkCall$2$1$1", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0023a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
            public final /* synthetic */ String o;
            public final /* synthetic */ b p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0023a(String str, b bVar, Continuation<? super C0023a> continuation) {
                super(2, continuation);
                this.o = str;
                this.p = bVar;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C0023a(this.o, this.p, continuation);
            }

            public final Object invoke(Object obj, Object obj2) {
                return new C0023a(this.o, this.p, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure(obj);
                String str = this.o;
                this.p.getClass();
                Intrinsics.checkNotNullParameter(str, "environment");
                String strReplace = "https://mobile-data.onetrust.io/cfw/cmp/v1/banner";
                Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/banner", ItineraryHybridActivity.URL_PARAM);
                if (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) {
                    strReplace = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/banner", ".io", ".dev", true);
                }
                return new v(this.p.a).b(strReplace);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, b bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = str;
            this.q = bVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.p, this.q, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.p, this.q, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            l0 l0VarB = g1.b();
            C0023a c0023a = new C0023a(this.p, this.q, null);
            this.o = 1;
            Object objG = kotlinx.coroutines.i.g(l0VarB, c0023a, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, b bVar, Continuation<? super c> continuation) {
        super(2, continuation);
        this.q = str;
        this.r = bVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        c cVar = new c(this.q, this.r, continuation);
        cVar.p = obj;
        return cVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.o;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        w0 w0VarB = kotlinx.coroutines.i.b((p0) this.p, (CoroutineContext) null, (r0) null, new a(this.q, this.r, null), 3, (Object) null);
        this.o = 1;
        Object objAwait = w0VarB.await(this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }
}
