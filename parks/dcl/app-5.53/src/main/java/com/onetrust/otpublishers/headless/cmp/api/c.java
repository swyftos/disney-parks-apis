package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performMultipleNetworkCalls$2", f = "CoroutineUtil.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCoroutineUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$performMultipleNetworkCalls$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,521:1\n1549#2:522\n1620#2,3:523\n*S KotlinDebug\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$performMultipleNetworkCalls$2\n*L\n302#1:522\n302#1:523,3\n*E\n"})
public final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends JSONObject>>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ List<String> c;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.a d;
    public final /* synthetic */ String e;
    public final /* synthetic */ OTPublishersHeadlessSDK f;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performMultipleNetworkCalls$2$requests$1$1", f = "CoroutineUtil.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        public int a;
        public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.a b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ OTPublishersHeadlessSDK e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.cmp.api.a aVar, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.b = aVar;
            this.c = str;
            this.d = str2;
            this.e = oTPublishersHeadlessSDK;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.e, this.b, this.c, this.d, continuation);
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
            com.onetrust.otpublishers.headless.cmp.api.a aVar = this.b;
            String str = this.c;
            String str2 = this.d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
            this.a = 1;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new d(oTPublishersHeadlessSDK, aVar, str, str2, null), this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(List<String> list, com.onetrust.otpublishers.headless.cmp.api.a aVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, Continuation<? super c> continuation) {
        super(2, continuation);
        this.c = list;
        this.d = aVar;
        this.e = str;
        this.f = oTPublishersHeadlessSDK;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        c cVar = new c(this.c, this.d, this.e, this.f, continuation);
        cVar.b = obj;
        return cVar;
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
        CoroutineScope coroutineScope = (CoroutineScope) this.b;
        List<String> list = this.c;
        com.onetrust.otpublishers.headless.cmp.api.a aVar = this.d;
        String str = this.e;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new a(oTPublishersHeadlessSDK, aVar, (String) it.next(), str, null), 3, (Object) null));
            aVar = aVar;
            str = str;
            oTPublishersHeadlessSDK = oTPublishersHeadlessSDK;
        }
        this.a = 1;
        Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
        return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
    }
}
