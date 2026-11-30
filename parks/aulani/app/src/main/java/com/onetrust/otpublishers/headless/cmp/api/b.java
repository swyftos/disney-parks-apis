package com.onetrust.otpublishers.headless.cmp.api;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performBannerNetworkCall$2", f = "CoroutineUtil.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.a d;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performBannerNetworkCall$2$1", f = "CoroutineUtil.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.a c;

        /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.api.b$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performBannerNetworkCall$2$1$1", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0030a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            public final /* synthetic */ String a;
            public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0030a(String str, com.onetrust.otpublishers.headless.cmp.api.a aVar, Continuation<? super C0030a> continuation) {
                super(2, continuation);
                this.a = str;
                this.b = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0030a(this.a, this.b, continuation);
            }

            public final Object invoke(Object obj, Object obj2) {
                return new C0030a(this.a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure(obj);
                String str = this.a;
                this.b.getClass();
                Intrinsics.checkNotNullParameter(str, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
                String strReplace = "https://mobile-data.onetrust.io/cfw/cmp/v1/banner";
                Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/banner", "url");
                if (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) {
                    strReplace = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/banner", ".io", ".dev", true);
                }
                return new o(this.b.a).a(strReplace);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, com.onetrust.otpublishers.headless.cmp.api.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = str;
            this.c = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.b, this.c, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C0030a c0030a = new C0030a(this.b, this.c, null);
            this.a = 1;
            Object objWithContext = BuildersKt.withContext(io2, c0030a, this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, com.onetrust.otpublishers.headless.cmp.api.a aVar, Continuation<? super b> continuation) {
        super(2, continuation);
        this.c = str;
        this.d = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        b bVar = new b(this.c, this.d, continuation);
        bVar.b = obj;
        return bVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Deferred deferredAsync$default = BuildersKt.async$default((CoroutineScope) this.b, (CoroutineContext) null, (CoroutineStart) null, new a(this.c, this.d, null), 3, (Object) null);
        this.a = 1;
        Object objAwait = deferredAsync$default.await(this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }
}
