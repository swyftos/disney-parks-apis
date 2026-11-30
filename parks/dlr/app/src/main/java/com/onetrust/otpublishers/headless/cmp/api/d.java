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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performMultipleNetworkCalls$2", f = "CoroutineUtil.kt", i = {}, l = {264}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCoroutineUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$performMultipleNetworkCalls$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,480:1\n1549#2:481\n1620#2,3:482\n*S KotlinDebug\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$performMultipleNetworkCalls$2\n*L\n261#1:481\n261#1:482,3\n*E\n"})
public final class d extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends JSONObject>>, Object> {
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ List<String> q;
    public final /* synthetic */ b r;
    public final /* synthetic */ String s;
    public final /* synthetic */ OTPublishersHeadlessSDK t;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performMultipleNetworkCalls$2$requests$1$1", f = "CoroutineUtil.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super JSONObject>, Object> {
        public int o;
        public final /* synthetic */ b p;
        public final /* synthetic */ String q;
        public final /* synthetic */ String r;
        public final /* synthetic */ OTPublishersHeadlessSDK s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, b bVar, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.p = bVar;
            this.q = str;
            this.r = str2;
            this.s = oTPublishersHeadlessSDK;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.s, this.p, this.q, this.r, continuation);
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
            b bVar = this.p;
            String str = this.q;
            String str2 = this.r;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.s;
            this.o = 1;
            Object objG = kotlinx.coroutines.i.g(g1.b(), new e(oTPublishersHeadlessSDK, bVar, str, str2, null), this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(List<String> list, b bVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, Continuation<? super d> continuation) {
        super(2, continuation);
        this.q = list;
        this.r = bVar;
        this.s = str;
        this.t = oTPublishersHeadlessSDK;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        d dVar = new d(this.q, this.r, this.s, this.t, continuation);
        dVar.p = obj;
        return dVar;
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
        p0 p0Var = (p0) this.p;
        List<String> list = this.q;
        b bVar = this.r;
        String str = this.s;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.t;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (r0) null, new a(oTPublishersHeadlessSDK, bVar, (String) it.next(), str, null), 3, (Object) null));
            bVar = bVar;
            str = str;
            oTPublishersHeadlessSDK = oTPublishersHeadlessSDK;
        }
        this.o = 1;
        Object objA = kotlinx.coroutines.f.a(arrayList, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
