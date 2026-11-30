package com.disney.wdpro.analytics;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0016\u0018\u0000 E2\u00020\u0001:\u0001FBE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0012J\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\u00102\u000e\u0010\"\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010%H\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010\u001fJ\u001f\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b)\u0010,J-\u0010/\u001a\u00020*2\u0006\u0010-\u001a\u00020\u00042\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0016¢\u0006\u0004\b/\u00100J9\u00101\u001a\u00020*2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0016¢\u0006\u0004\b1\u00102J-\u00103\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00042\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0016¢\u0006\u0004\b3\u00104J-\u00105\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00042\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0016¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u00020\u0010H\u0016¢\u0006\u0004\b6\u0010\u0018J\u0017\u00107\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u0010\u001fJ\u001f\u00107\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00109R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R,\u0010@\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00040B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006G"}, d2 = {"Lcom/disney/wdpro/analytics/p;", "Lcom/disney/wdpro/analytics/o;", "Landroid/content/Context;", "appContext", ResidentOffersDataFactory.EMPTY_STRING, "newRelicToken", "appVersion", "buildInfo", "Lkotlinx/coroutines/l0;", "ioDispatcher", ResidentOffersDataFactory.EMPTY_STRING, "sessionAttributes", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/l0;Ljava/util/Map;)V", com.disney.wdpro.analytics.f.KEY_TRACK_EVENT_TYPE, "eventName", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Ljava/lang/String;Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "eventAttributes", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "init", "()V", "getCurrentSessionId", "()Ljava/lang/String;", "key", "value", "setAttribute", "removeAttribute", "(Ljava/lang/String;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "recordHandledException", "(Ljava/lang/Exception;)V", ResidentOffersDataFactory.EMPTY_STRING, "logHandledException", "(Ljava/lang/Throwable;)V", "crumb", "sendBreadcrumb", ResidentOffersDataFactory.EMPTY_STRING, "isVisitedScreen", "(Ljava/lang/String;Z)V", "name", "attributes", "recordBreadcrumb", "(Ljava/lang/String;Ljava/util/Map;)Z", "recordCustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Z", "trackTimedActionStart", "(Ljava/lang/String;Ljava/util/Map;)V", "trackTimedActionUpdate", "trackTimedActionsFlagAsBackgrounded", "trackTimedActionEnd", "Landroid/content/Context;", "Ljava/lang/String;", "Lkotlinx/coroutines/l0;", "Ljava/util/Map;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Ljava/util/concurrent/ConcurrentHashMap;", "timedEventData", "Ljava/util/concurrent/ConcurrentHashMap;", ResidentOffersDataFactory.EMPTY_STRING, p.VISITED_SCREENS, "Ljava/util/List;", "Companion", "a", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewRelicCrashHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicCrashHelper.kt\ncom/disney/wdpro/analytics/NewRelicCrashHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,227:1\n216#2,2:228\n216#2,2:231\n216#2,2:233\n1#3:230\n1869#4,2:235\n*S KotlinDebug\n*F\n+ 1 NewRelicCrashHelper.kt\ncom/disney/wdpro/analytics/NewRelicCrashHelper\n*L\n41#1:228,2\n131#1:231,2\n144#1:233,2\n153#1:235,2\n*E\n"})
public class p implements o {

    @NotNull
    private static final String BACKGROUND = "wasBackgrounded";

    @NotNull
    private static final String ENERGY_STATE = "EnergyState";

    @NotNull
    private static final String EVENT_TYPE = "LoadTimeTracking";

    @NotNull
    private static final String MOBILE_PERFORMANCE = "MobilePerformance";

    @NotNull
    private static final String TIME_VARIABLE = "time";

    @NotNull
    private static final String VISITED_SCREENS = "visitedScreens";

    @NotNull
    private static final String WAS_BACKGROUNDED = "1";

    @NotNull
    private final Context appContext;

    @NotNull
    private final String appVersion;

    @NotNull
    private final String buildInfo;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final String newRelicToken;

    @NotNull
    private final p0 scope;

    @NotNull
    private final Map<String, String> sessionAttributes;

    @NotNull
    private final ConcurrentHashMap<String, ConcurrentHashMap<String, Object>> timedEventData;

    @NotNull
    private final List<String> visitedScreens;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$logHandledException$1", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Throwable $exception;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Throwable th2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$exception = th2;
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$sendBreadcrumb$3", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nNewRelicCrashHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicCrashHelper.kt\ncom/disney/wdpro/analytics/NewRelicCrashHelper$sendBreadcrumb$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $crumb;
        final /* synthetic */ boolean $isVisitedScreen;
        int label;
        final /* synthetic */ p this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z, p pVar, String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$isVisitedScreen = z;
            this.this$0 = pVar;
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$setAttribute$1", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, String str2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$value = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.$key, this.$value, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NewRelic.setAttribute(this.$key, this.$value);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.analytics.NewRelicCrashHelper$trackTimedActionEndInternal$1$1$1", f = "NewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ConcurrentHashMap<String, Object> $eventData;
        final /* synthetic */ String $eventName;
        final /* synthetic */ String $eventType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, String str2, ConcurrentHashMap<String, Object> concurrentHashMap, Continuation<? super h> continuation) {
            super(2, continuation);
            this.$eventType = str;
            this.$eventName = str2;
            this.$eventData = concurrentHashMap;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.$eventType, this.$eventName, this.$eventData, continuation);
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

    public p(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull l0 l0Var, @NotNull Map<String, String> map) {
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
        if (Intrinsics.areEqual(MOBILE_PERFORMANCE, eventType) && Intrinsics.areEqual(ENERGY_STATE, eventName)) {
            if (eventAttributes != null && eventAttributes.containsKey(VISITED_SCREENS)) {
                Intrinsics.checkNotNull(eventAttributes, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                TypeIntrinsics.asMutableMap(eventAttributes).remove(VISITED_SCREENS);
                this.visitedScreens.clear();
            } else {
                if (this.visitedScreens.isEmpty()) {
                    return;
                }
                Intrinsics.checkNotNull(eventAttributes, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                TypeIntrinsics.asMutableMap(eventAttributes).put(VISITED_SCREENS, CollectionsKt.joinToString$default(this.visitedScreens, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                this.visitedScreens.clear();
            }
        }
    }

    private final void c(String eventType, String eventName) {
        ConcurrentHashMap<String, Object> concurrentHashMapRemove = this.timedEventData.remove(eventName);
        if (concurrentHashMapRemove != null) {
            Object obj = concurrentHashMapRemove.get(TIME_VARIABLE);
            Long l = obj instanceof Long ? (Long) obj : null;
            if (l != null) {
                concurrentHashMapRemove.put(TIME_VARIABLE, Long.valueOf((System.nanoTime() - l.longValue()) / ((long) 1000000)));
                kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new h(eventType, eventName, concurrentHashMapRemove, null), 3, (Object) null);
            }
        }
    }

    @Override // com.disney.wdpro.analytics.o
    @NotNull
    public String getCurrentSessionId() {
        String strCurrentSessionId = NewRelic.currentSessionId();
        Intrinsics.checkNotNullExpressionValue(strCurrentSessionId, "currentSessionId(...)");
        return strCurrentSessionId;
    }

    @Override // com.disney.wdpro.analytics.o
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

    @Override // com.disney.wdpro.analytics.o
    @Deprecated(message = "Deprecated in Java")
    public void logHandledException(@Nullable Throwable exception) {
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new b(exception, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.analytics.o
    public boolean recordBreadcrumb(@NotNull String name, @Nullable Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() > 0) {
            return NewRelic.isStarted() && NewRelic.recordBreadcrumb(name, attributes);
        }
        throw new IllegalArgumentException("breadcrumb name parameter cannot be null or empty.");
    }

    @Override // com.disney.wdpro.analytics.o
    public boolean recordCustomEvent(@Nullable String eventType, @Nullable String eventName, @Nullable Map<String, ? extends Object> eventAttributes) {
        if (eventType == null) {
            throw new IllegalArgumentException("eventType cannot be null");
        }
        b(eventType, eventName, eventAttributes);
        return NewRelic.isStarted() && NewRelic.recordCustomEvent(eventType, eventName, eventAttributes);
    }

    @Override // com.disney.wdpro.analytics.o
    public void recordHandledException(@Nullable Exception exception) {
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new c(exception, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.analytics.o
    public void removeAttribute(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new d(key, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.analytics.o
    public void sendBreadcrumb(@NotNull String crumb) {
        Intrinsics.checkNotNullParameter(crumb, "crumb");
        if (crumb.length() <= 0) {
            throw new IllegalArgumentException("crumb parameter cannot be null or empty.");
        }
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new e(crumb, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.analytics.o
    public void setAttribute(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new g(key, value, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.analytics.o
    public void trackTimedActionEnd(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c(EVENT_TYPE, eventName);
    }

    @Override // com.disney.wdpro.analytics.o
    public void trackTimedActionStart(@NotNull String eventName, @Nullable Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put(TIME_VARIABLE, Long.valueOf(System.nanoTime()));
        if (attributes != null) {
            for (Map.Entry<String, ? extends Object> entry : attributes.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!Intrinsics.areEqual(key, TIME_VARIABLE)) {
                    concurrentHashMap.put(key, value);
                }
            }
        }
        this.timedEventData.put(eventName, concurrentHashMap);
    }

    @Override // com.disney.wdpro.analytics.o
    public void trackTimedActionUpdate(@NotNull String eventName, @Nullable Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashMap<String, Object> concurrentHashMap = this.timedEventData.get(eventName);
        if (concurrentHashMap == null || attributes == null) {
            return;
        }
        for (Map.Entry<String, ? extends Object> entry : attributes.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!Intrinsics.areEqual(key, TIME_VARIABLE)) {
                concurrentHashMap.put(key, value);
            }
        }
    }

    @Override // com.disney.wdpro.analytics.o
    public void trackTimedActionsFlagAsBackgrounded() {
        Collection<ConcurrentHashMap<String, Object>> collectionValues = this.timedEventData.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) it.next();
            Intrinsics.checkNotNull(concurrentHashMap);
            concurrentHashMap.put(BACKGROUND, WAS_BACKGROUNDED);
        }
    }

    @Override // com.disney.wdpro.analytics.o
    public void trackTimedActionEnd(@NotNull String eventType, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventType, com.disney.wdpro.analytics.f.KEY_TRACK_EVENT_TYPE);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c(eventType, eventName);
    }

    @Override // com.disney.wdpro.analytics.o
    public void sendBreadcrumb(@NotNull String crumb, boolean isVisitedScreen) {
        Intrinsics.checkNotNullParameter(crumb, "crumb");
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new f(isVisitedScreen, this, crumb, null), 3, (Object) null);
    }

    public /* synthetic */ p(Context context, String str, String str2, String str3, l0 l0Var, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, str3, l0Var, (i & 32) != 0 ? MapsKt.emptyMap() : map);
    }
}
