package com.disney.wdpro.dash;

import androidx.lifecycle.f0;
import androidx.lifecycle.x0;
import com.disney.wdpro.commercecheckout.ui.utils.PriceUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.z;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import zm0.j;
import zm0.k;
import zm0.n0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJI\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\u000f\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0016\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\u000f\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u001c\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR1\u0010%\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\f0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/disney/wdpro/dash/c;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/dash/couchbase/z;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lcom/disney/wdpro/dash/couchbase/z;Lcom/disney/wdpro/dash/couchbase/i;Lkotlinx/coroutines/p0;)V", "", "T", "", "", "doc", "key", "Ljava/lang/Class;", "clazz", "d", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "getAsType", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "Lzm0/i;", "getAsTypeFlow", "(Ljava/lang/String;Ljava/lang/Class;)Lzm0/i;", "Lcom/disney/wdpro/dash/couchbase/z;", "Lcom/disney/wdpro/dash/couchbase/i;", "Lkotlinx/coroutines/p0;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "kotlin.jvm.PlatformType", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "Lkotlinx/coroutines/flow/StateFlow;", "documentFlow$delegate", "Lkotlin/Lazy;", "e", "()Lkotlinx/coroutines/flow/StateFlow;", "documentFlow", "Companion", "a", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCouchbaseRemoteConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CouchbaseRemoteConfig.kt\ncom/disney/wdpro/dash/CouchbaseRemoteConfig\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,92:1\n49#2:93\n51#2:97\n46#3:94\n51#3:96\n105#4:95\n*S KotlinDebug\n*F\n+ 1 CouchbaseRemoteConfig.kt\ncom/disney/wdpro/dash/CouchbaseRemoteConfig\n*L\n89#1:93\n89#1:97\n89#1:94\n89#1:96\n89#1:95\n*E\n"})
public final class c implements RemoteConfiguration {

    @NotNull
    private static final String ANDROID_KEY = "android";

    @NotNull
    public static final String DEFAULT_DOC_ID = "feature-flags";

    @NotNull
    private static final String DEFAULT_KEY = "default";

    @NotNull
    private static final String FLAGS_KEY = "flags";

    @NotNull
    private final i channel;

    @NotNull
    private final z database;

    /* JADX INFO: renamed from: documentFlow$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy documentFlow;
    private final ObjectMapper objectMapper;

    @NotNull
    private final p0 scope;

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class b<T> implements zm0.i<T> {
        final /* synthetic */ Class $clazz$inlined;
        final /* synthetic */ String $key$inlined;
        final /* synthetic */ zm0.i $this_unsafeTransform$inlined;
        final /* synthetic */ c this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 CouchbaseRemoteConfig.kt\ncom/disney/wdpro/dash/CouchbaseRemoteConfig\n*L\n1#1,49:1\n50#2:50\n89#3:51\n*E\n"})
        public static final class a<T> implements j {
            final /* synthetic */ Class $clazz$inlined;
            final /* synthetic */ String $key$inlined;
            final /* synthetic */ j $this_unsafeFlow;
            final /* synthetic */ c this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.dash.c$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.dash.CouchbaseRemoteConfig$getAsTypeFlow$$inlined$map$1$2", f = "CouchbaseRemoteConfig.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
            public static final class C0022a extends ContinuationImpl {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0022a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(j jVar, c cVar, String str, Class cls) {
                this.$this_unsafeFlow = jVar;
                this.this$0 = cVar;
                this.$key$inlined = str;
                this.$clazz$inlined = cls;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // zm0.j
            public final Object emit(Object obj, Continuation continuation) {
                C0022a c0022a;
                if (continuation instanceof C0022a) {
                    c0022a = (C0022a) continuation;
                    int i = c0022a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0022a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0022a = new C0022a(continuation);
                    }
                } else {
                    c0022a = new C0022a(continuation);
                }
                Object obj2 = c0022a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0022a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    j jVar = this.$this_unsafeFlow;
                    Object objD = this.this$0.d((Map) obj, this.$key$inlined, this.$clazz$inlined);
                    c0022a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    c0022a.L$1 = SpillingKt.nullOutSpilledVariable(c0022a);
                    c0022a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    c0022a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                    c0022a.I$0 = 0;
                    c0022a.label = 1;
                    if (jVar.emit(objD, c0022a) == coroutine_suspended) {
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

        public b(zm0.i iVar, c cVar, String str, Class cls) {
            this.$this_unsafeTransform$inlined = iVar;
            this.this$0 = cVar;
            this.$key$inlined = str;
            this.$clazz$inlined = cls;
        }

        @Override // zm0.i
        public Object collect(j jVar, Continuation continuation) {
            Object objCollect = this.$this_unsafeTransform$inlined.collect(new a(jVar, this.this$0, this.$key$inlined, this.$clazz$inlined), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public c(@NotNull z zVar, @NotNull i iVar) {
        this(zVar, iVar, null, 4, null);
        Intrinsics.checkNotNullParameter(zVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow c(c cVar) {
        String documentMetaId = cVar.database.getDocumentMetaId(DEFAULT_DOC_ID, cVar.channel);
        return k.e0(cVar.database.d(documentMetaId), cVar.scope, n0.Companion.b(n0.INSTANCE, 0L, 0L, 3, null), cVar.database.b(documentMetaId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T d(Map<String, ? extends Object> doc, String key, Class<T> clazz) {
        Object obj;
        Object obj2 = doc;
        if (doc != null && (obj = doc.get(FLAGS_KEY)) != null) {
            obj2 = doc;
            obj2 = obj;
        }
        obj2 = doc;
        Object obj3 = obj2;
        for (String str : StringsKt.split$default((CharSequence) key, new String[]{PriceUtils.RADIX_POINT}, false, 0, 6, (Object) null)) {
            if (!(obj3 instanceof Map)) {
                return null;
            }
            obj3 = ((Map) obj3).get(str);
        }
        boolean z = obj3 instanceof Map;
        Object obj4 = obj3;
        if (z) {
            Map map = (Map) obj3;
            Object obj5 = map.get(ANDROID_KEY);
            if (obj5 == null) {
                Object obj6 = map.get(DEFAULT_KEY);
                if (obj6 != null) {
                    obj4 = obj3;
                    obj4 = obj6;
                }
            } else {
                obj4 = obj5;
            }
        }
        try {
            obj4 = obj3;
            return (T) this.objectMapper.convertValue(obj4, clazz);
        } catch (Exception unused) {
            clazz.getName();
            return null;
        }
    }

    private final StateFlow<Map<String, Object>> e() {
        return (StateFlow) this.documentFlow.getValue();
    }

    @Override // com.disney.wdpro.commons.config.RemoteConfiguration
    @Nullable
    public <T> T getAsType(@NotNull String key, @NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) d(this.database.b(this.database.getDocumentMetaId(DEFAULT_DOC_ID, this.channel)), key, clazz);
    }

    @Override // com.disney.wdpro.commons.config.RemoteConfiguration
    @NotNull
    public <T> zm0.i<T> getAsTypeFlow(@NotNull String key, @NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return new b(e(), this, key, clazz);
    }

    @JvmOverloads
    public c(@NotNull z zVar, @NotNull i iVar, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(zVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.database = zVar;
        this.channel = iVar;
        this.scope = p0Var;
        this.objectMapper = new ObjectMapper().registerModule(new KotlinModule());
        this.documentFlow = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dash.b
            public final Object invoke() {
                return c.c(this.a);
            }
        });
    }

    public /* synthetic */ c(z zVar, i iVar, p0 p0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(zVar, iVar, (i & 4) != 0 ? f0.a(x0.i.a()) : p0Var);
    }
}
