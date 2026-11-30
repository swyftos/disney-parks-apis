package com.disney.wdpro.dash.flex;

import com.couchbase.lite.Query;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReferenceArray;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import ym0.t;
import ym0.v;
import zm0.d0;
import zm0.s0;
import zm0.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 l2\u00020\u0001:\u0001mB-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJD\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0010*\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0018\u0010\u0015\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017JT\u0010\u001b\u001a\u00020\r2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00182\u0018\u0010\u0015\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00132\u0018\u0010\u001a\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJD\u0010\u001e\u001a\u00020\r2\u0018\u0010\u001a\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00132\u0018\u0010\u001d\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ0\u0010\"\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00012\u0016\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0082@¢\u0006\u0004\b\"\u0010#J,\u0010%\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0082@¢\u0006\u0004\b%\u0010&J<\u0010'\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00132\u0018\u0010$\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013H\u0082@¢\u0006\u0004\b'\u0010(J\\\u0010-\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00132\b\u0010 \u001a\u0004\u0018\u00010\u00012\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010)2\u0006\u0010,\u001a\u00020+2\u0016\u0010$\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0082@¢\u0006\u0004\b-\u0010.J\u0081\u0001\u00103\u001a\u0002022 \u0010 \u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013\u0018\u00010/2\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010)2\u0006\u0010,\u001a\u00020+2\u0016\u0010$\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00132\u001e\u00101\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001300H\u0002¢\u0006\u0004\b3\u00104J'\u00105\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b5\u00106J7\u00107\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013\u0018\u00010\u0013*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b7\u00106J%\u0010:\u001a\u0012\u0012\u0002\b\u0003\u0018\u000108j\b\u0012\u0002\b\u0003\u0018\u0001`9*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010)*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b<\u0010=J+\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000/0>\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u00028\u00000/H\u0002¢\u0006\u0004\b?\u0010@JM\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000>\"\b\b\u0000\u0010\u0010*\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\b\u0010A\u001a\u0004\u0018\u00010\u00142\b\u0010B\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\r¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010KR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010KR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020+0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u0002020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010U\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001d\u0010\\\u001a\u0004\u0018\u00010W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010`\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010f\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010a\u001a\u0004\bg\u0010c\"\u0004\bh\u0010eR\u0014\u0010k\u001a\u00020]8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010j¨\u0006n"}, d2 = {"Lcom/disney/wdpro/dash/flex/b;", "", "Lcom/disney/wdpro/dash/dao/d;", "arcRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", com.disney.wdpro.commons.di.c.MAIN_DISPATCHER, "<init>", "(Lcom/disney/wdpro/dash/dao/d;Lcom/disney/wdpro/analytics/o;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "", "exception", "", "O", "(Ljava/lang/Throwable;)V", "T", "Lkotlin/reflect/KClass;", DineCrashHelper.DINE_RESERVATION_TYPE, "", "", "from", "E", "(Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resultList", "analyticsData", "P", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "module", "u", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "element", "analytics", "A", "(Ljava/lang/Object;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "node", "M", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "subList", "", "index", "B", "(Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicReferenceArray;ILjava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/dash/g;", "Lkotlinx/coroutines/n;", "continuation", "Lkotlinx/coroutines/f2;", "C", "(Lcom/disney/wdpro/dash/g;Ljava/util/concurrent/atomic/AtomicReferenceArray;ILjava/util/Map;Lkotlinx/coroutines/n;)Lkotlinx/coroutines/f2;", "z", "(Ljava/lang/Object;)Ljava/util/Map;", "y", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "v", "(Ljava/lang/Object;)Ljava/util/ArrayList;", "w", "(Ljava/lang/Object;)Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Lzm0/i;", "x", "(Lcom/disney/wdpro/dash/g;)Lzm0/i;", "completeName", "documentID", "Lcom/couchbase/lite/Query;", "query", "G", "(Lkotlin/reflect/KClass;Ljava/lang/String;Ljava/lang/String;Lcom/couchbase/lite/Query;)Lzm0/i;", "D", "()V", "Lcom/disney/wdpro/dash/dao/d;", "Lcom/disney/wdpro/analytics/o;", "Lkotlinx/coroutines/l0;", "Lzm0/d0;", "loadTrigger", "Lzm0/d0;", "childrenObserver", "Ljava/util/List;", "Lkotlinx/coroutines/a0;", "supervisorJob", "Lkotlinx/coroutines/a0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isDeserializing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper$delegate", "Lkotlin/Lazy;", "K", "()Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "jsonArrayKey", "Ljava/lang/String;", "I", "()Ljava/lang/String;", "setJsonArrayKey", "(Ljava/lang/String;)V", "jsonObjectKey", "J", "setJsonObjectKey", "F", "()Lkotlinx/coroutines/p0;", "arcScope", "Companion", "a", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArcDocumentProviderFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,456:1\n1#2:457\n126#3:458\n153#3,3:459\n126#3:462\n153#3,3:463\n126#3:466\n153#3,3:467\n426#4,11:470\n*S KotlinDebug\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow\n*L\n217#1:458\n217#1:459,3\n246#1:462\n246#1:463,3\n277#1:466\n277#1:467,3\n347#1:470,11\n*E\n"})
public final class b {

    @NotNull
    private static final String ANALYTICS = "analytics";

    @NotNull
    private static final String ARC_MESSAGE = "ARC Data error";

    @NotNull
    private static final String CHANNEL = "channel";

    @NotNull
    private static final String COMPONENT_NAME = "componentName";

    @NotNull
    private static final String CONTENT_TYPE = "contentType";

    @NotNull
    private static final String DATA = "data";

    @NotNull
    private static final String ID = "id";

    @NotNull
    private static final String KEY_MODULES = "modules";

    @NotNull
    private static final String TABS = "tabs";

    @NotNull
    private final com.disney.wdpro.dash.dao.d arcRepository;

    @NotNull
    private final List<f2> childrenObserver;

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final AtomicBoolean isDeserializing;

    @NotNull
    private String jsonArrayKey;

    @NotNull
    private String jsonObjectKey;

    @NotNull
    private final d0<Integer> loadTrigger;

    @NotNull
    private final l0 mainDispatcher;

    /* JADX INFO: renamed from: objectMapper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy objectMapper;

    @Nullable
    private p0 scope;

    @NotNull
    private final a0 supervisorJob;

    /* JADX INFO: renamed from: com.disney.wdpro.dash.flex.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow", f = "ArcDocumentProviderFlow.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {245, 258}, m = "analyzeChildAnalytic", n = {"analyticsData", "module", "analytics", "m", "it", "$i$a$-also-ArcDocumentProviderFlow$analyzeChildAnalytic$2", "$i$a$-also-ArcDocumentProviderFlow$analyzeChildAnalytic$2$1", "$i$a$-also-ArcDocumentProviderFlow$analyzeChildAnalytic$2$1$1", "analyticsData", "module", "analytics", "m", "$i$a$-also-ArcDocumentProviderFlow$analyzeChildAnalytic$2", "$i$a$-also-ArcDocumentProviderFlow$analyzeChildAnalytic$2$1"}, s = {"L$0", "L$1", "L$3", "L$5", "L$7", "I$0", "I$1", "I$2", "L$0", "L$1", "L$3", "L$5", "I$0", "I$1"}, v = 1)
    static final class C0035b extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C0035b(Continuation<? super C0035b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.u(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$analyzeChildAnalytic$2$1$2$1", f = "ArcDocumentProviderFlow.kt", i = {0, 0, 0}, l = {251}, m = "invokeSuspend", n = {"$this$launch", "it", "$i$a$-also-ArcDocumentProviderFlow$analyzeChildAnalytic$2$1$2$1$2"}, s = {"L$0", "L$2", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nArcDocumentProviderFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow$analyzeChildAnalytic$2$1$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,456:1\n1869#2,2:457\n1#3:459\n*S KotlinDebug\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow$analyzeChildAnalytic$2$1$2$1\n*L\n249#1:457,2\n*E\n"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, Object> $analytics;
        final /* synthetic */ Map<String, Object> $analyticsData;
        final /* synthetic */ Object $value;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ b this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$analyzeChildAnalytic$2$1$2$1$1$1", f = "ArcDocumentProviderFlow.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Map<String, Object> $analyticsData;
            final /* synthetic */ Object $it;
            int label;
            final /* synthetic */ b this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, Map<String, Object> map, Object obj, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = bVar;
                this.$analyticsData = map;
                this.$it = obj;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$analyticsData, this.$it, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.this$0;
                    Map<String, Object> map = this.$analyticsData;
                    Map mapZ = bVar.z(this.$it);
                    this.label = 1;
                    if (bVar.u(map, mapZ, this) == coroutine_suspended) {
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

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Object obj, b bVar, Map<String, Object> map, Map<String, Object> map2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$value = obj;
            this.this$0 = bVar;
            this.$analyticsData = map;
            this.$analytics = map2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.$value, this.this$0, this.$analyticsData, this.$analytics, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj3 = this.$value;
                if (obj3 instanceof ArrayList) {
                    b bVar = this.this$0;
                    Map<String, Object> map = this.$analyticsData;
                    Iterator it = ((Iterable) obj3).iterator();
                    while (it.hasNext()) {
                        kotlinx.coroutines.k.d(p0Var, null, null, new a(bVar, map, it.next(), null), 3, null);
                    }
                } else if (TypeIntrinsics.isMutableMap(obj3) && (obj2 = ((Map) this.$value).get("analytics")) != null) {
                    b bVar2 = this.this$0;
                    Map<String, Object> map2 = this.$analytics;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = obj2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                    this.I$0 = 0;
                    this.label = 1;
                    if (bVar2.A(obj2, map2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lym0/v;", "Lcom/disney/wdpro/dash/g;", "", "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$asFlow$1", f = "ArcDocumentProviderFlow.kt", i = {0, 0}, l = {429}, m = "invokeSuspend", n = {"$this$callbackFlow", "listener"}, s = {"L$0", "L$1"}, v = 1)
    static final class d<T> extends SuspendLambda implements Function2<v<? super com.disney.wdpro.dash.g<T>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.disney.wdpro.dash.g<T> $this_asFlow;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$asFlow$1$listener$1$1", f = "ArcDocumentProviderFlow.kt", i = {}, l = {426}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ v<com.disney.wdpro.dash.g<T>> $$this$callbackFlow;
            final /* synthetic */ com.disney.wdpro.dash.g<T> $it;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(v<? super com.disney.wdpro.dash.g<T>> vVar, com.disney.wdpro.dash.g<T> gVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$$this$callbackFlow = vVar;
                this.$it = gVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$$this$callbackFlow, this.$it, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    v<com.disney.wdpro.dash.g<T>> vVar = this.$$this$callbackFlow;
                    com.disney.wdpro.dash.g<T> gVar = this.$it;
                    Intrinsics.checkNotNull(gVar);
                    this.label = 1;
                    if (vVar.p(gVar, this) == coroutine_suspended) {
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

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.disney.wdpro.dash.g<T> gVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$this_asFlow = gVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(v vVar, com.disney.wdpro.dash.g gVar) {
            kotlinx.coroutines.k.d(vVar, null, null, new a(vVar, gVar, null), 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(com.disney.wdpro.dash.g gVar, com.disney.wdpro.dash.a aVar) {
            gVar.j0(aVar);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.$this_asFlow, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            final v vVar = (v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<T>> aVar = new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.dash.flex.c
                    @Override // com.disney.wdpro.dash.a
                    public final void a(Object obj2) {
                        b.d.d(vVar, (g) obj2);
                    }
                };
                this.$this_asFlow.q1(aVar);
                final com.disney.wdpro.dash.g<T> gVar = this.$this_asFlow;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.dash.flex.d
                    public final Object invoke() {
                        return b.d.e(gVar, aVar);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                this.label = 1;
                if (t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(v<? super com.disney.wdpro.dash.g<T>> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lzm0/j;", "Lcom/disney/wdpro/dash/g;", "", "it", "", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$asFlow$2", f = "ArcDocumentProviderFlow.kt", i = {0, 0}, l = {431}, m = "invokeSuspend", n = {"$this$catch", "it"}, s = {"L$0", "L$1"}, v = 1)
    static final class e<T> extends SuspendLambda implements Function3<zm0.j<? super com.disney.wdpro.dash.g<T>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        e(Continuation<? super e> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super com.disney.wdpro.dash.g<T>> jVar, Throwable th, Continuation<? super Unit> continuation) {
            e eVar = b.this.new e(continuation);
            eVar.L$0 = jVar;
            eVar.L$1 = th;
            return eVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            zm0.j jVar = (zm0.j) this.L$0;
            Throwable th = (Throwable) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.dash.h hVar = new com.disney.wdpro.dash.h();
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = th;
                this.label = 1;
                if (jVar.emit(hVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            b.this.O(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow", f = "ArcDocumentProviderFlow.kt", i = {0, 0, 0, 0}, l = {283}, m = "checkDataAndUpdate", n = {"element", "analytics", b.DATA, "$i$a$-also-ArcDocumentProviderFlow$checkDataAndUpdate$2"}, s = {"L$0", "L$1", "L$3", "I$0"}, v = 1)
    static final class f extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.A(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$checkDataAndUpdate$2$1$1", f = "ArcDocumentProviderFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, Object> $data;
        final /* synthetic */ String $key;
        final /* synthetic */ Object $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Map<String, Object> map, String str, Object obj, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$data = map;
            this.$key = str;
            this.$value = obj;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.$data, this.$key, this.$value, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$data.containsKey(this.$key)) {
                this.$data.put(this.$key, this.$value);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007* \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00020\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lzm0/j;", "Lcom/disney/wdpro/dash/g;", "", "", "", "", "it", "", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$checkSubDocument$2$1$1", f = "ArcDocumentProviderFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function3<zm0.j<? super com.disney.wdpro.dash.g<Map<String, Object>>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ kotlinx.coroutines.n<Map<String, Object>> $continuation;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(kotlinx.coroutines.n<? super Map<String, Object>> nVar, b bVar, Continuation<? super h> continuation) {
            super(3, continuation);
            this.$continuation = nVar;
            this.this$0 = bVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super com.disney.wdpro.dash.g<Map<String, Object>>> jVar, Throwable th, Continuation<? super Unit> continuation) {
            h hVar = new h(this.$continuation, this.this$0, continuation);
            hVar.L$0 = th;
            return hVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$continuation.resumeWith(Result.constructor-impl((Object) null));
            this.this$0.O(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u001e\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/disney/wdpro/dash/g;", "", "", "", "it", "", "<anonymous>", "(Lcom/disney/wdpro/dash/g;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$checkSubDocument$2$1$2", f = "ArcDocumentProviderFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<com.disney.wdpro.dash.g<Map<String, Object>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ kotlinx.coroutines.n<Map<String, Object>> $continuation;
        final /* synthetic */ int $index;
        final /* synthetic */ Map<String, Object> $node;
        final /* synthetic */ AtomicReferenceArray<Object> $subList;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(AtomicReferenceArray<Object> atomicReferenceArray, int i, Map<String, Object> map, kotlinx.coroutines.n<? super Map<String, Object>> nVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$subList = atomicReferenceArray;
            this.$index = i;
            this.$node = map;
            this.$continuation = nVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.dash.g<Map<String, Object>> gVar, Continuation<? super Unit> continuation) {
            return create(gVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = b.this.new i(this.$subList, this.$index, this.$node, this.$continuation, continuation);
            iVar.L$0 = obj;
            return iVar;
        }

        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.dash.g gVar = (com.disney.wdpro.dash.g) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b.this.C(gVar, this.$subList, this.$index, this.$node, this.$continuation);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$childObserver$1", f = "ArcDocumentProviderFlow.kt", i = {}, l = {387}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ kotlinx.coroutines.n<Map<String, Object>> $continuation;
        final /* synthetic */ com.disney.wdpro.dash.g<Map<String, Object>> $element;
        final /* synthetic */ int $index;
        final /* synthetic */ Map<String, Object> $node;
        final /* synthetic */ AtomicReferenceArray<Object> $subList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(com.disney.wdpro.dash.g<Map<String, Object>> gVar, AtomicReferenceArray<Object> atomicReferenceArray, int i, Map<String, Object> map, kotlinx.coroutines.n<? super Map<String, Object>> nVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$element = gVar;
            this.$subList = atomicReferenceArray;
            this.$index = i;
            this.$node = map;
            this.$continuation = nVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new j(this.$element, this.$subList, this.$index, this.$node, this.$continuation, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                com.disney.wdpro.dash.g<Map<String, Object>> gVar = this.$element;
                Map mapZ = bVar.z(gVar != null ? (Map) CollectionsKt.firstOrNull(gVar) : null);
                this.label = 1;
                obj = bVar.L(mapZ, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Map map = (Map) obj;
            if (b.this.isDeserializing.get()) {
                this.$subList.set(this.$index, map);
                this.$node.put(b.this.getJsonArrayKey(), this.$subList);
            } else {
                b.this.isDeserializing.set(true);
                d0 d0Var = b.this.loadTrigger;
                d0Var.setValue(Boxing.boxInt(((Number) d0Var.getValue()).intValue() + 1));
                Boxing.boxBoolean(kotlinx.coroutines.n.a.a(this.$continuation, null, 1, null));
            }
            if (this.$continuation.isActive()) {
                kotlinx.coroutines.n<Map<String, Object>> nVar = this.$continuation;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(this.$node));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n"}, d2 = {"", "T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$deserializeJsonInto$2", f = "ArcDocumentProviderFlow.kt", i = {0, 0}, l = {201}, m = "invokeSuspend", n = {"list", "analyticsData"}, s = {"L$0", "L$1"}, v = 1)
    static final class k<T> extends SuspendLambda implements Function2<p0, Continuation<? super T>, Object> {
        final /* synthetic */ Map<String, Object> $from;
        final /* synthetic */ KClass<T> $type;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Map<String, Object> map, KClass<T> kClass, Continuation<? super k> continuation) {
            super(2, continuation);
            this.$from = map;
            this.$type = kClass;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new k(this.$from, this.$type, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Map mapY;
            Map map;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                b bVar = b.this;
                Map<String, Object> map2 = this.$from;
                Map mapZ = bVar.z((map2 == null || (mapY = bVar.y(map2)) == null || (map = (Map) mapY.get("analytics")) == null) ? null : map.get(b.DATA));
                b bVar2 = b.this;
                Map<String, Object> map3 = this.$from;
                this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mapZ);
                this.label = 1;
                if (bVar2.P(arrayList, map3, mapZ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ObjectMapper objectMapperK = b.this.K();
            if (objectMapperK != null) {
                return objectMapperK.convertValue(this.$from, JvmClassMappingKt.getJavaClass(this.$type));
            }
            return null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super T> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "it", "Lzm0/i;", "Lcom/disney/wdpro/dash/g;", "", "", "", "<anonymous>", "(I)Lzm0/i;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$getDocumentMap$1", f = "ArcDocumentProviderFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<Integer, Continuation<? super zm0.i<? extends com.disney.wdpro.dash.g<Map<String, Object>>>>, Object> {
        final /* synthetic */ String $completeName;
        final /* synthetic */ String $documentID;
        final /* synthetic */ Query $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, String str2, Query query, Continuation<? super l> continuation) {
            super(2, continuation);
            this.$completeName = str;
            this.$documentID = str2;
            this.$query = query;
        }

        public final Object a(int i, Continuation<? super zm0.i<? extends com.disney.wdpro.dash.g<Map<String, Object>>>> continuation) {
            return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new l(this.$completeName, this.$documentID, this.$query, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b bVar = b.this;
            com.disney.wdpro.dash.dao.d dVar = bVar.arcRepository;
            String str = this.$completeName;
            if (str == null) {
                str = "";
            }
            String str2 = this.$documentID;
            return bVar.x(dVar.c(str, str2 != null ? str2 : "", this.$query));
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u001e\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/disney/wdpro/dash/g;", "", "", "", "it", "", "<anonymous>", "(Lcom/disney/wdpro/dash/g;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$getDocumentMap$2", f = "ArcDocumentProviderFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nArcDocumentProviderFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow$getDocumentMap$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,456:1\n1869#2,2:457\n*S KotlinDebug\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow$getDocumentMap$2\n*L\n151#1:457,2\n*E\n"})
    static final class m extends SuspendLambda implements Function2<com.disney.wdpro.dash.g<Map<String, Object>>, Continuation<? super Unit>, Object> {
        int label;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.dash.g<Map<String, Object>> gVar, Continuation<? super Unit> continuation) {
            return create(gVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new m(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator it = b.this.childrenObserver.iterator();
            while (it.hasNext()) {
                f2.a.b((f2) it.next(), null, 1, null);
            }
            b.this.childrenObserver.clear();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u001e\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u00040\u0003H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "T", "Lzm0/j;", "Lcom/disney/wdpro/dash/g;", "", "", "it", "", "<anonymous>", "(Lzm0/j;Lcom/disney/wdpro/dash/g;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$getDocumentMap$3", f = "ArcDocumentProviderFlow.kt", i = {0, 0, 1, 1, 2, 2}, l = {154, 154, 154}, m = "invokeSuspend", n = {"$this$transformLatest", "it", "$this$transformLatest", "it", "$this$transformLatest", "it"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class n<T> extends SuspendLambda implements Function3<zm0.j<? super T>, com.disney.wdpro.dash.g<Map<String, Object>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ KClass<T> $type;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(KClass<T> kClass, Continuation<? super n> continuation) {
            super(3, continuation);
            this.$type = kClass;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super T> jVar, com.disney.wdpro.dash.g<Map<String, Object>> gVar, Continuation<? super Unit> continuation) {
            n nVar = b.this.new n(this.$type, continuation);
            nVar.L$0 = jVar;
            nVar.L$1 = gVar;
            return nVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x00a4, code lost:
        
            if (r3.emit(r11, r10) == r2) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            KClass<T> kClass;
            b bVar;
            zm0.j jVar;
            zm0.j jVar2;
            zm0.j jVar3 = (zm0.j) this.L$0;
            com.disney.wdpro.dash.g gVar = (com.disney.wdpro.dash.g) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b.this.isDeserializing.set(true);
                b bVar2 = b.this;
                kClass = this.$type;
                Object objFirstOrNull = CollectionsKt.firstOrNull(gVar);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar3);
                this.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                this.L$2 = jVar3;
                this.L$3 = bVar2;
                this.L$4 = kClass;
                this.label = 1;
                Object objM = bVar2.M(objFirstOrNull, this);
                if (objM != coroutine_suspended) {
                    bVar = bVar2;
                    obj = objM;
                    jVar = jVar3;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                kClass = (KClass) this.L$4;
                bVar = (b) this.L$3;
                jVar = (zm0.j) this.L$2;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                zm0.j jVar4 = (zm0.j) this.L$2;
                ResultKt.throwOnFailure(obj);
                jVar2 = jVar4;
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar3);
                this.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                this.L$2 = null;
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            b.this.isDeserializing.set(false);
            return Unit.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(jVar3);
            this.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
            this.L$2 = jVar;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 2;
            obj = bVar.E(kClass, (Map) obj, this);
            if (obj != coroutine_suspended) {
                jVar2 = jVar;
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar3);
                this.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                this.L$2 = null;
                this.label = 3;
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lzm0/j;", "", "it", "", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$getDocumentMap$4", f = "ArcDocumentProviderFlow.kt", i = {0, 0}, l = {157}, m = "invokeSuspend", n = {"$this$catch", "it"}, s = {"L$0", "L$1"}, v = 1)
    static final class o<T> extends SuspendLambda implements Function3<zm0.j<? super T>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        o(Continuation<? super o> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super T> jVar, Throwable th, Continuation<? super Unit> continuation) {
            o oVar = b.this.new o(continuation);
            oVar.L$0 = jVar;
            oVar.L$1 = th;
            return oVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            zm0.j jVar = (zm0.j) this.L$0;
            Throwable th = (Throwable) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = th;
                this.label = 1;
                if (jVar.emit(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            b.this.O(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$inspectNode$2", f = "ArcDocumentProviderFlow.kt", i = {0, 0, 0, 0, 0}, l = {327}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "nodeArc", "subList", "$i$a$-apply-ArcDocumentProviderFlow$inspectNode$2$1", "$i$a$-also-ArcDocumentProviderFlow$inspectNode$2$1$1"}, s = {"L$1", "L$3", "L$4", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nArcDocumentProviderFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow$inspectNode$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,456:1\n1573#2:457\n1604#2,4:458\n*S KotlinDebug\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow$inspectNode$2\n*L\n319#1:457\n319#1:458,4\n*E\n"})
    static final class p extends SuspendLambda implements Function2<p0, Continuation<? super Map<String, Object>>, Object> {
        final /* synthetic */ Map<String, Object> $node;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ b this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$inspectNode$2$1$1$1$1", f = "ArcDocumentProviderFlow.kt", i = {0, 0, 0}, l = {322}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-ArcDocumentProviderFlow$inspectNode$2$1$1$1$1$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Object $element;
            final /* synthetic */ int $i;
            final /* synthetic */ Map<String, Object> $node;
            final /* synthetic */ AtomicReferenceArray<Object> $subList;
            int I$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ b this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, Object obj, AtomicReferenceArray<Object> atomicReferenceArray, int i, Map<String, Object> map, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = bVar;
                this.$element = obj;
                this.$subList = atomicReferenceArray;
                this.$i = i;
                this.$node = map;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, this.$element, this.$subList, this.$i, this.$node, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                a aVar;
                Throwable th;
                Object obj2;
                p0 p0Var = (p0) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.this$0;
                    Object obj3 = this.$element;
                    AtomicReferenceArray<Object> atomicReferenceArray = this.$subList;
                    int i2 = this.$i;
                    Map<String, Object> map = this.$node;
                    try {
                        Result.Companion companion = Result.Companion;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.I$0 = 0;
                        this.label = 1;
                        aVar = this;
                        try {
                            obj = bVar.B(obj3, atomicReferenceArray, i2, map, aVar);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        aVar = this;
                        th = th;
                        Result.Companion companion3 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        ResultKt.throwOnFailure(obj);
                        aVar = this;
                    } catch (Throwable th4) {
                        th = th4;
                        aVar = this;
                        Result.Companion companion4 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                }
                obj2 = Result.constructor-impl((Map) obj);
                b bVar2 = aVar.this$0;
                Throwable th5 = Result.exceptionOrNull-impl(obj2);
                if (th5 != null) {
                    bVar2.O(th5);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Map<String, Object> map, b bVar, Continuation<? super p> continuation) {
            super(2, continuation);
            this.$node = map;
            this.this$0 = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.$node, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Map map = (Map) this.L$0;
                ResultKt.throwOnFailure(obj);
                return map;
            }
            ResultKt.throwOnFailure(obj);
            Map<String, Object> map2 = this.$node;
            if (map2 == null) {
                return null;
            }
            b bVar = this.this$0;
            ArrayList arrayListV = bVar.v(map2.get(bVar.getJsonArrayKey()));
            if (arrayListV != null) {
                AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(arrayListV.size());
                map2.put(bVar.getJsonArrayKey(), atomicReferenceArray);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayListV, 10));
                int i2 = 0;
                for (Object obj2 : arrayListV) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(kotlinx.coroutines.k.d(bVar.F(), null, null, new a(bVar, obj2, atomicReferenceArray, i2, map2, null), 3, null));
                    i2 = i3;
                }
                this.L$0 = map2;
                this.L$1 = SpillingKt.nullOutSpilledVariable(map2);
                this.L$2 = arrayListV;
                this.L$3 = SpillingKt.nullOutSpilledVariable(arrayListV);
                this.L$4 = SpillingKt.nullOutSpilledVariable(atomicReferenceArray);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                if (kotlinx.coroutines.f.c(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return map2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Map<String, Object>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$jsonNodeMap$2", f = "ArcDocumentProviderFlow.kt", i = {0, 0, 1, 1}, l = {301, 301}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-apply-ArcDocumentProviderFlow$jsonNodeMap$2$1", "$this$invokeSuspend_u24lambda_u240", "$i$a$-apply-ArcDocumentProviderFlow$jsonNodeMap$2$1"}, s = {"L$2", "I$0", "L$1", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nArcDocumentProviderFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow$jsonNodeMap$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,456:1\n126#2:457\n153#2,3:458\n*S KotlinDebug\n*F\n+ 1 ArcDocumentProviderFlow.kt\ncom/disney/wdpro/dash/flex/ArcDocumentProviderFlow$jsonNodeMap$2\n*L\n297#1:457\n297#1:458,3\n*E\n"})
    static final class q extends SuspendLambda implements Function2<p0, Continuation<? super Map<String, Object>>, Object> {
        final /* synthetic */ Object $node;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$jsonNodeMap$2$1$1$1", f = "ArcDocumentProviderFlow.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Map.Entry<String, Map<String, Object>> $element;
            int label;
            final /* synthetic */ b this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(b bVar, Map.Entry<String, ? extends Map<String, Object>> entry, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = bVar;
                this.$element = entry;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$element, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.this$0;
                    Map<String, Object> value = this.$element.getValue();
                    this.label = 1;
                    if (bVar.L(value, this) == coroutine_suspended) {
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

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(Object obj, Continuation<? super q> continuation) {
            super(2, continuation);
            this.$node = obj;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new q(this.$node, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Map map;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Map mapZ = b.this.z(this.$node);
                if (mapZ == null) {
                    return null;
                }
                b bVar = b.this;
                Map mapY = bVar.y(mapZ.get(bVar.getJsonObjectKey()));
                if (mapY != null) {
                    ArrayList arrayList = new ArrayList(mapY.size());
                    Iterator it = mapY.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(kotlinx.coroutines.k.d(bVar.F(), null, null, new a(bVar, (Map.Entry) it.next(), null), 3, null));
                    }
                    this.L$0 = mapZ;
                    this.L$1 = bVar;
                    this.L$2 = mapZ;
                    this.I$0 = 0;
                    this.label = 1;
                    if (kotlinx.coroutines.f.c(arrayList, this) != coroutine_suspended) {
                        map = mapZ;
                    }
                } else {
                    this.L$0 = mapZ;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(mapZ);
                    this.L$2 = null;
                    this.I$0 = 0;
                    this.label = 2;
                    if (bVar.L(mapZ, this) != coroutine_suspended) {
                        return mapZ;
                    }
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Map map2 = (Map) this.L$0;
                ResultKt.throwOnFailure(obj);
                return map2;
            }
            map = (Map) this.L$0;
            ResultKt.throwOnFailure(obj);
            Unit unit = Unit.INSTANCE;
            return map;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Map<String, Object>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow", f = "ArcDocumentProviderFlow.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {222, 226, 227}, m = "updateJsonMapInto", n = {"resultList", "from", "analyticsData", "map", "$i$a$-also-ArcDocumentProviderFlow$updateJsonMapInto$2", "resultList", "from", "analyticsData", "map", "$this$updateJsonMapInto_u24lambda_u240_u241", "module", "$i$a$-also-ArcDocumentProviderFlow$updateJsonMapInto$2", "$i$a$-run-ArcDocumentProviderFlow$updateJsonMapInto$2$2", "length", "i", "resultList", "from", "analyticsData", "map", "$this$updateJsonMapInto_u24lambda_u240_u241", "module", "$i$a$-also-ArcDocumentProviderFlow$updateJsonMapInto$2", "$i$a$-run-ArcDocumentProviderFlow$updateJsonMapInto$2$2", "length", "i"}, s = {"L$0", "L$1", "L$2", "L$4", "I$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class r extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        r(Continuation<? super r> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.P(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.flex.ArcDocumentProviderFlow$updateJsonMapInto$2$1$1", f = "ArcDocumentProviderFlow.kt", i = {0}, l = {220}, m = "invokeSuspend", n = {"list"}, s = {"L$0"}, v = 1)
    static final class s extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, Object> $analyticsData;
        final /* synthetic */ Map.Entry<String, Map<String, Object>> $it;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        s(Map.Entry<String, ? extends Map<String, Object>> entry, Map<String, Object> map, Continuation<? super s> continuation) {
            super(2, continuation);
            this.$it = entry;
            this.$analyticsData = map;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new s(this.$it, this.$analyticsData, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                b bVar = b.this;
                Map<String, Object> value = this.$it.getValue();
                Map<String, Object> map = this.$analyticsData;
                this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.label = 1;
                if (bVar.P(arrayList, value, map, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public b(@NotNull com.disney.wdpro.dash.dao.d dVar, @NotNull com.disney.wdpro.analytics.o oVar, @Named(com.disney.wdpro.commons.di.c.IO_DISPATCHER) @NotNull l0 l0Var, @Named(com.disney.wdpro.commons.di.c.MAIN_DISPATCHER) @NotNull l0 l0Var2) {
        Intrinsics.checkNotNullParameter(dVar, "arcRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, com.disney.wdpro.commons.di.c.MAIN_DISPATCHER);
        this.arcRepository = dVar;
        this.crashHelper = oVar;
        this.coroutineDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        this.loadTrigger = s0.a(0);
        this.childrenObserver = new ArrayList();
        this.supervisorJob = b3.a((f2) l0Var.get(f2.INSTANCE));
        this.isDeserializing = new AtomicBoolean(true);
        this.objectMapper = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dash.flex.a
            public final Object invoke() {
                return b.N();
            }
        });
        this.jsonArrayKey = KEY_MODULES;
        this.jsonObjectKey = TABS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object A(Object obj, Map<String, Object> map, Continuation<? super Unit> continuation) {
        f fVar;
        Map<String, Object> map2;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.label = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj2 = fVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            Map<String, Map<String, Object>> mapY = y(obj);
            if (mapY != null && (map2 = mapY.get(DATA)) != null) {
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    arrayList.add(kotlinx.coroutines.k.d(F(), null, null, new g(map2, entry.getKey(), entry.getValue(), null), 3, null));
                }
                fVar.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                fVar.L$1 = SpillingKt.nullOutSpilledVariable(map);
                fVar.L$2 = map2;
                fVar.L$3 = SpillingKt.nullOutSpilledVariable(map2);
                fVar.I$0 = 0;
                fVar.label = 1;
                if (kotlinx.coroutines.f.c(arrayList, fVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object B(Object obj, AtomicReferenceArray<Object> atomicReferenceArray, int i2, Map<String, Object> map, Continuation<? super Map<String, Object>> continuation) throws Throwable {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        Map mapZ = z(obj);
        if (mapZ == null) {
            pVar.resumeWith(Result.constructor-impl(map));
            Unit unit = Unit.INSTANCE;
        } else if (mapZ.get(CHANNEL) == null || mapZ.get(COMPONENT_NAME) == null || mapZ.get(CONTENT_TYPE) == null || mapZ.get("id") == null) {
            atomicReferenceArray.set(i2, obj);
            pVar.resumeWith(Result.constructor-impl(map));
        } else {
            Object obj2 = mapZ.get(CHANNEL);
            String str = obj2 instanceof String ? (String) obj2 : null;
            String str2 = str == null ? "" : str;
            Object obj3 = mapZ.get("id");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            String str4 = str3 == null ? "" : str3;
            if (!StringsKt.isBlank(str2) && !StringsKt.isBlank(str4)) {
                this.childrenObserver.add(zm0.k.P(zm0.k.U(zm0.k.h(x(com.disney.wdpro.dash.dao.d.d(this.arcRepository, str2, str4, null, 4, null)), new h(pVar, this, null)), new i(atomicReferenceArray, i2, map, pVar, null)), F()));
            }
        }
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 C(com.disney.wdpro.dash.g<Map<String, Object>> element, AtomicReferenceArray<Object> subList, int index, Map<String, Object> node, kotlinx.coroutines.n<? super Map<String, Object>> continuation) {
        return kotlinx.coroutines.k.d(F(), null, null, new j(element, subList, index, node, continuation, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object E(KClass<T> kClass, Map<String, Object> map, Continuation<? super T> continuation) {
        return kotlinx.coroutines.i.g(F().getCoroutineContext(), new k(map, kClass, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p0 F() {
        p0 p0Var = this.scope;
        if (p0Var != null) {
            if (!q0.i(p0Var)) {
                p0Var = null;
            }
            if (p0Var != null) {
                return p0Var;
            }
        }
        p0 p0VarA = q0.a(this.coroutineDispatcher.plus(this.supervisorJob));
        this.scope = p0VarA;
        return p0VarA;
    }

    public static /* synthetic */ zm0.i H(b bVar, KClass kClass, String str, String str2, Query query, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            query = null;
        }
        return bVar.G(kClass, str, str2, query);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ObjectMapper K() {
        return (ObjectMapper) this.objectMapper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object L(Map<String, Object> map, Continuation<? super Map<String, Object>> continuation) {
        return kotlinx.coroutines.i.g(F().getCoroutineContext(), new p(map, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object M(Object obj, Continuation<? super Map<String, Object>> continuation) {
        return kotlinx.coroutines.i.g(F().getCoroutineContext(), new q(obj, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObjectMapper N() {
        return new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false).enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY).registerModule(new KotlinModule());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(Throwable exception) {
        this.crashHelper.recordHandledException(new Exception(ARC_MESSAGE, exception));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x0139  */
    /* JADX WARN: Code duplicated, block: B:39:0x0167  */
    /* JADX WARN: Code duplicated, block: B:43:0x019c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x019c -> B:14:0x0066). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object P(java.util.List<java.lang.Object> r19, java.util.Map<java.lang.String, java.lang.Object> r20, java.util.Map<java.lang.String, java.lang.Object> r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.dash.flex.b.P(java.util.List, java.util.Map, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0132, code lost:
    
        if (kotlinx.coroutines.f.c(r15, r6) == r7) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Map<String, Object> map, Map<String, Object> map2, Continuation<? super Unit> continuation) {
        C0035b c0035b;
        int i2;
        Map<String, Object> map3;
        Map<String, Object> map4;
        Map<String, Object> map5;
        Map<String, Object> map6;
        Map<String, Object> map7;
        int i3;
        int i4;
        Map<String, Object> map8;
        Map<String, Object> map9;
        Map<String, Object> map10;
        Map<String, Object> map11;
        int i5;
        b bVar = this;
        Map<String, Object> map12 = map;
        Map<String, Object> map13 = map2;
        if (continuation instanceof C0035b) {
            c0035b = (C0035b) continuation;
            int i6 = c0035b.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0035b.label = i6 - Integer.MIN_VALUE;
            } else {
                c0035b = bVar.new C0035b(continuation);
            }
        } else {
            c0035b = bVar.new C0035b(continuation);
        }
        C0035b c0035b2 = c0035b;
        Object obj = c0035b2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c0035b2.label;
        if (i7 != 0) {
            if (i7 == 1) {
                int i8 = c0035b2.I$1;
                int i9 = c0035b2.I$0;
                Map<String, Object> map14 = (Map) c0035b2.L$5;
                map11 = (Map) c0035b2.L$4;
                map9 = (Map) c0035b2.L$3;
                Map<String, Object> map15 = (Map) c0035b2.L$2;
                map6 = (Map) c0035b2.L$1;
                map10 = (Map) c0035b2.L$0;
                ResultKt.throwOnFailure(obj);
                i5 = i9;
                map13 = map14;
                i2 = i8;
                map12 = map15;
                map5 = map13;
                i3 = i5;
                i4 = i2;
                map8 = map9;
                map3 = map10;
                map4 = map12;
                map7 = map11;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (map12 != null && map13 != null) {
            Object obj2 = map13.get("analytics");
            i2 = 0;
            if (obj2 != null) {
                c0035b2.L$0 = map12;
                c0035b2.L$1 = SpillingKt.nullOutSpilledVariable(map13);
                c0035b2.L$2 = map12;
                c0035b2.L$3 = map12;
                c0035b2.L$4 = map13;
                c0035b2.L$5 = map13;
                c0035b2.L$6 = obj2;
                c0035b2.L$7 = SpillingKt.nullOutSpilledVariable(obj2);
                c0035b2.I$0 = 0;
                c0035b2.I$1 = 0;
                c0035b2.I$2 = 0;
                c0035b2.label = 1;
                if (bVar.A(obj2, map12, c0035b2) != coroutine_suspended) {
                    map9 = map12;
                    map10 = map9;
                    map11 = map13;
                    map6 = map11;
                    i5 = 0;
                    map5 = map13;
                    i3 = i5;
                    i4 = i2;
                    map8 = map9;
                    map3 = map10;
                    map4 = map12;
                    map7 = map11;
                }
            } else {
                map3 = map12;
                map4 = map3;
                map5 = map13;
                map6 = map5;
                map7 = map6;
                i3 = 0;
                i4 = 0;
                map8 = map4;
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
        ArrayList arrayList = new ArrayList(map5.size());
        Iterator<Map.Entry<String, Object>> it = map5.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(kotlinx.coroutines.k.d(bVar.F(), null, null, new c(it.next().getValue(), bVar, map3, map8, null), 3, null));
            bVar = this;
        }
        c0035b2.L$0 = SpillingKt.nullOutSpilledVariable(map3);
        c0035b2.L$1 = SpillingKt.nullOutSpilledVariable(map6);
        c0035b2.L$2 = map4;
        c0035b2.L$3 = SpillingKt.nullOutSpilledVariable(map8);
        c0035b2.L$4 = map7;
        c0035b2.L$5 = SpillingKt.nullOutSpilledVariable(map5);
        c0035b2.L$6 = null;
        c0035b2.L$7 = null;
        c0035b2.I$0 = i3;
        c0035b2.I$1 = i4;
        c0035b2.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<?> v(Object obj) {
        if (obj instanceof ArrayList) {
            return (ArrayList) obj;
        }
        return null;
    }

    private final AtomicReferenceArray<Object> w(Object obj) {
        if (obj instanceof AtomicReferenceArray) {
            return (AtomicReferenceArray) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> zm0.i<com.disney.wdpro.dash.g<T>> x(com.disney.wdpro.dash.g<T> gVar) {
        return zm0.k.O(zm0.k.h(zm0.k.f(new d(gVar, null)), new e(null)), this.coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Map<String, Object>> y(Object obj) {
        if (TypeIntrinsics.isMutableMap(obj)) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> z(Object obj) {
        if (TypeIntrinsics.isMutableMap(obj)) {
            return (Map) obj;
        }
        return null;
    }

    public final void D() {
        q0.f(F(), null, 1, null);
    }

    @NotNull
    public final <T> zm0.i<T> G(@NotNull KClass<T> type, @Nullable String completeName, @Nullable String documentID, @Nullable Query query) {
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        return (completeName == null || StringsKt.isBlank(completeName) || documentID == null || StringsKt.isBlank(documentID)) ? zm0.k.y() : zm0.k.O(zm0.k.h(zm0.k.h0(zm0.k.U(x.b(this.loadTrigger, 0, new l(completeName, documentID, query, null), 1, null), new m(null)), new n(type, null)), new o(null)), this.coroutineDispatcher);
    }

    @NotNull
    /* JADX INFO: renamed from: I, reason: from getter */
    public final String getJsonArrayKey() {
        return this.jsonArrayKey;
    }

    @NotNull
    /* JADX INFO: renamed from: J, reason: from getter */
    public final String getJsonObjectKey() {
        return this.jsonObjectKey;
    }
}
