package qm;

import android.content.Context;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.NewRelic;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0016\u0018\u0000 >2\u00020\u0001:\u0001?BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00102\u000e\u0010\u001e\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u001f\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b%\u0010(J9\u0010)\u001a\u00020&2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0016¢\u0006\u0004\b)\u0010*J-\u0010,\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00042\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0016¢\u0006\u0004\b,\u0010-J-\u0010.\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00042\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0016¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u0018J\u0017\u00100\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010\u001bJ\u001f\u00100\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00102R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R,\u00109\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001308088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00040;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lqm/o;", "Lqm/n;", "Landroid/content/Context;", "appContext", "", "newRelicToken", "appVersion", "buildInfo", "Lkotlinx/coroutines/l0;", "ioDispatcher", "", "sessionAttributes", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/l0;Ljava/util/Map;)V", "eventType", "eventName", "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "", "eventAttributes", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "init", "()V", "key", "removeAttribute", "(Ljava/lang/String;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "recordHandledException", "(Ljava/lang/Exception;)V", "", "logHandledException", "(Ljava/lang/Throwable;)V", "crumb", "sendBreadcrumb", "", "isVisitedScreen", "(Ljava/lang/String;Z)V", "recordCustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Z", "attributes", "trackTimedActionStart", "(Ljava/lang/String;Ljava/util/Map;)V", "trackTimedActionUpdate", "trackTimedActionsFlagAsBackgrounded", "trackTimedActionEnd", "Landroid/content/Context;", "Ljava/lang/String;", "Lkotlinx/coroutines/l0;", "Ljava/util/Map;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Ljava/util/concurrent/ConcurrentHashMap;", "timedEventData", "Ljava/util/concurrent/ConcurrentHashMap;", "", "visitedScreens", "Ljava/util/List;", "Companion", "a", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewRelicCrashHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicCrashHelper.kt\ncom/disney/wdpro/analytics/NewRelicCrashHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,227:1\n216#2,2:228\n216#2,2:231\n216#2,2:233\n1#3:230\n1869#4,2:235\n*S KotlinDebug\n*F\n+ 1 NewRelicCrashHelper.kt\ncom/disney/wdpro/analytics/NewRelicCrashHelper\n*L\n41#1:228,2\n131#1:231,2\n144#1:233,2\n153#1:235,2\n*E\n"})
public class o implements n {
    private final Context appContext;
    private final String appVersion;
    private final String buildInfo;
    private final l0 ioDispatcher;
    private final String newRelicToken;
    private final p0 scope;
    private final Map<String, String> sessionAttributes;
    private final ConcurrentHashMap<String, ConcurrentHashMap<String, Object>> timedEventData;
    private final List<String> visitedScreens;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$logHandledException$1", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Throwable $exception;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Throwable th, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$exception = th;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$exception, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if ((this.$exception instanceof Exception) && NewRelic.isStarted()) {
                NewRelic.recordHandledException((Exception) this.$exception);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$recordHandledException$1", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $exception;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Exception exc, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$exception = exc;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$exception, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Exception exc;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (NewRelic.isStarted() && (exc = this.$exception) != null) {
                NewRelic.recordHandledException(exc);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$removeAttribute$1", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$key, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NewRelic.removeAttribute(this.$key);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$sendBreadcrumb$2", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $crumb;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$crumb = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$crumb, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (NewRelic.isStarted()) {
                NewRelic.startInteraction(this.$crumb);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$sendBreadcrumb$3", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nNewRelicCrashHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicCrashHelper.kt\ncom/disney/wdpro/analytics/NewRelicCrashHelper$sendBreadcrumb$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $crumb;
        final /* synthetic */ boolean $isVisitedScreen;
        int label;
        final /* synthetic */ o this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z, o oVar, String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$isVisitedScreen = z;
            this.this$0 = oVar;
            this.$crumb = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$isVisitedScreen, this.this$0, this.$crumb, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$isVisitedScreen) {
                this.this$0.visitedScreens.add(this.$crumb);
            }
            if (this.$crumb.length() <= 0) {
                throw new IllegalArgumentException("crumb parameter cannot be null or empty.");
            }
            if (NewRelic.isStarted()) {
                NewRelic.startInteraction(this.$crumb);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$trackTimedActionEndInternal$1$1$1", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ConcurrentHashMap<String, Object> $eventData;
        final /* synthetic */ String $eventName;
        final /* synthetic */ String $eventType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, String str2, ConcurrentHashMap<String, Object> concurrentHashMap, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$eventType = str;
            this.$eventName = str2;
            this.$eventData = concurrentHashMap;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.$eventType, this.$eventName, this.$eventData, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (NewRelic.isStarted()) {
                NewRelic.recordCustomEvent(this.$eventType, this.$eventName, this.$eventData);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public o(Context context, String str, String str2, String str3, l0 l0Var, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(str, "newRelicToken");
        Intrinsics.checkNotNullParameter(str2, "appVersion");
        Intrinsics.checkNotNullParameter(str3, "buildInfo");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(map, "sessionAttributes");
        this.appContext = context;
        this.newRelicToken = str;
        this.appVersion = str2;
        this.buildInfo = str3;
        this.ioDispatcher = l0Var;
        this.sessionAttributes = map;
        this.scope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
        this.timedEventData = new ConcurrentHashMap<>();
        this.visitedScreens = new ArrayList();
    }

    private final void b(String eventType, String eventName, Map<String, ? extends Object> eventAttributes) {
        if (Intrinsics.areEqual("MobilePerformance", eventType) && Intrinsics.areEqual("EnergyState", eventName)) {
            if (eventAttributes != null && eventAttributes.containsKey("visitedScreens")) {
                Intrinsics.checkNotNull(eventAttributes, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                TypeIntrinsics.asMutableMap(eventAttributes).remove("visitedScreens");
                this.visitedScreens.clear();
            } else {
                if (this.visitedScreens.isEmpty()) {
                    return;
                }
                Intrinsics.checkNotNull(eventAttributes, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                TypeIntrinsics.asMutableMap(eventAttributes).put("visitedScreens", CollectionsKt.joinToString$default(this.visitedScreens, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                this.visitedScreens.clear();
            }
        }
    }

    private final void c(String eventType, String eventName) {
        ConcurrentHashMap<String, Object> concurrentHashMapRemove = this.timedEventData.remove(eventName);
        if (concurrentHashMapRemove != null) {
            Object obj = concurrentHashMapRemove.get("time");
            Long l = obj instanceof Long ? (Long) obj : null;
            if (l != null) {
                concurrentHashMapRemove.put("time", Long.valueOf((System.nanoTime() - l.longValue()) / ((long) 1000000)));
                kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new g(eventType, eventName, concurrentHashMapRemove, null), 3, (Object) null);
            }
        }
    }

    @Override // qm.n
    public void init() {
        if (NewRelic.isStarted()) {
            return;
        }
        NewRelic.enableFeature(FeatureFlag.NetworkRequests);
        NewRelic.withApplicationToken(this.newRelicToken).withApplicationVersion(this.appVersion).withApplicationBuild(this.buildInfo).start(this.appContext);
        for (Map.Entry<String, String> entry : this.sessionAttributes.entrySet()) {
            NewRelic.setAttribute(entry.getKey(), entry.getValue());
        }
    }

    @Override // qm.n
    @Deprecated(message = "Deprecated in Java")
    public void logHandledException(Throwable exception) {
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new b(exception, null), 3, (Object) null);
    }

    @Override // qm.n, jr.d
    public boolean recordCustomEvent(String eventType, String eventName, Map<String, ? extends Object> eventAttributes) {
        if (eventType == null) {
            throw new IllegalArgumentException("eventType cannot be null");
        }
        b(eventType, eventName, eventAttributes);
        return NewRelic.isStarted() && NewRelic.recordCustomEvent(eventType, eventName, eventAttributes);
    }

    @Override // qm.n, jr.a
    public void recordHandledException(Exception exception) {
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new c(exception, null), 3, (Object) null);
    }

    @Override // qm.n
    public void removeAttribute(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new d(key, null), 3, (Object) null);
    }

    @Override // qm.n
    public void sendBreadcrumb(String crumb) {
        Intrinsics.checkNotNullParameter(crumb, "crumb");
        if (crumb.length() <= 0) {
            throw new IllegalArgumentException("crumb parameter cannot be null or empty.");
        }
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new e(crumb, null), 3, (Object) null);
    }

    @Override // qm.n
    public void trackTimedActionEnd(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c("LoadTimeTracking", eventName);
    }

    @Override // qm.n
    public void trackTimedActionStart(String eventName, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put("time", Long.valueOf(System.nanoTime()));
        if (attributes != null) {
            for (Map.Entry<String, ? extends Object> entry : attributes.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!Intrinsics.areEqual(key, "time")) {
                    concurrentHashMap.put(key, value);
                }
            }
        }
        this.timedEventData.put(eventName, concurrentHashMap);
    }

    @Override // qm.n
    public void trackTimedActionUpdate(String eventName, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashMap<String, Object> concurrentHashMap = this.timedEventData.get(eventName);
        if (concurrentHashMap == null || attributes == null) {
            return;
        }
        for (Map.Entry<String, ? extends Object> entry : attributes.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!Intrinsics.areEqual(key, "time")) {
                concurrentHashMap.put(key, value);
            }
        }
    }

    @Override // qm.n
    public void trackTimedActionsFlagAsBackgrounded() {
        Collection<ConcurrentHashMap<String, Object>> collectionValues = this.timedEventData.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) it.next();
            Intrinsics.checkNotNull(concurrentHashMap);
            concurrentHashMap.put("wasBackgrounded", HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR);
        }
    }

    @Override // qm.n
    public void trackTimedActionEnd(String eventType, String eventName) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c(eventType, eventName);
    }

    @Override // qm.n
    public void sendBreadcrumb(String crumb, boolean isVisitedScreen) {
        Intrinsics.checkNotNullParameter(crumb, "crumb");
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new f(isVisitedScreen, this, crumb, null), 3, (Object) null);
    }
}
