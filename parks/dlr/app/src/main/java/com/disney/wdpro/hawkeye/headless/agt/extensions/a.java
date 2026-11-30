package com.disney.wdpro.hawkeye.headless.agt.extensions;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import zm0.c0;
import zm0.i;
import zm0.j;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0003\u001aG\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"T", "Lzm0/c0;", "Lkotlin/Function2;", StringUtils.EMPTY, "Lkotlin/coroutines/Continuation;", StringUtils.EMPTY, StringUtils.EMPTY, "action", "Lzm0/i;", "b", "(Lzm0/c0;Lkotlin/jvm/functions/Function2;)Lzm0/i;", StringUtils.EMPTY, StringUtils.EMPTY, "a", "(Ljava/lang/String;)[B", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/disney/wdpro/hawkeye/headless/agt/extensions/ExtensionsKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,32:1\n49#2:33\n51#2:37\n46#3:34\n51#3:36\n105#4:35\n1563#5:38\n1634#5,3:39\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\ncom/disney/wdpro/hawkeye/headless/agt/extensions/ExtensionsKt\n*L\n17#1:33\n17#1:37\n17#1:34\n17#1:36\n17#1:35\n26#1:38\n26#1:39,3\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.extensions.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", StringUtils.EMPTY, "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class C0039a implements i<Boolean> {
        final /* synthetic */ i $this_unsafeTransform$inlined;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.extensions.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Extensions.kt\ncom/disney/wdpro/hawkeye/headless/agt/extensions/ExtensionsKt\n*L\n1#1,49:1\n50#2:50\n17#3:51\n*E\n"})
        public static final class C0040a<T> implements j {
            final /* synthetic */ j $this_unsafeFlow;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.extensions.a$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.extensions.ExtensionsKt$hasActiveSubscribers$$inlined$map$1$2", f = "Extensions.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
            public static final class C0041a extends ContinuationImpl {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0041a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0040a.this.emit(null, this);
                }
            }

            public C0040a(j jVar) {
                this.$this_unsafeFlow = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0041a c0041a;
                if (continuation instanceof C0041a) {
                    c0041a = (C0041a) continuation;
                    int i = c0041a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0041a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0041a = new C0041a(continuation);
                    }
                } else {
                    c0041a = new C0041a(continuation);
                }
                Object obj2 = c0041a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0041a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    j jVar = this.$this_unsafeFlow;
                    Boolean boolBoxBoolean = Boxing.boxBoolean(((Number) obj).intValue() > 0);
                    c0041a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    c0041a.L$1 = SpillingKt.nullOutSpilledVariable(c0041a);
                    c0041a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    c0041a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                    c0041a.I$0 = 0;
                    c0041a.label = 1;
                    if (jVar.emit(boolBoxBoolean, c0041a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public C0039a(i iVar) {
            this.$this_unsafeTransform$inlined = iVar;
        }

        public Object collect(j jVar, Continuation continuation) {
            Object objCollect = this.$this_unsafeTransform$inlined.collect(new C0040a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", StringUtils.EMPTY, "it", StringUtils.EMPTY}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.extensions.ExtensionsKt$hasActiveSubscribers$2", f = "Extensions.kt", i = {0}, l = {20}, m = "invokeSuspend", n = {"it"}, s = {"Z$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Boolean, Continuation<? super Unit>, Object> $action;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$action = function2;
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$action, continuation);
            bVar.Z$0 = ((Boolean) obj).booleanValue();
            return bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<Boolean, Continuation<? super Unit>, Object> function2 = this.$action;
                Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                this.Z$0 = z;
                this.label = 1;
                if (function2.invoke(boolBoxBoolean, this) == coroutine_suspended) {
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

    @NotNull
    public static final byte[] a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listChunked = StringsKt.chunked(str, 2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) it.next(), CharsKt.checkRadix(16))));
        }
        return CollectionsKt.toByteArray(arrayList);
    }

    @NotNull
    public static final <T> i<Unit> b(@NotNull c0<T> c0Var, @NotNull Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        Intrinsics.checkNotNullParameter(function2, "action");
        return k.Q(k.t(new C0039a(c0Var.i())), new b(function2, null));
    }
}
