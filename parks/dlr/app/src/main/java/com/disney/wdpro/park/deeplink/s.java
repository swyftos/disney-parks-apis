package com.disney.wdpro.park.deeplink;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import androidx.lifecycle.e0;
import androidx.lifecycle.s0;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.activities.SplashActivity;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.tutorial.TutorialActivity;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 P2\u00020\u0001:\u0002QRBW\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ>\u0010$\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2%\u0010#\u001a!\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00170\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J+\u0010,\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020+2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0002¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020+2\u0006\u0010\"\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u0016\u001a\u00020+H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0004\u0018\u0001012\u0006\u0010\"\u001a\u00020.H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020.2\u0006\u0010\u0016\u001a\u00020+2\u0006\u0010\"\u001a\u00020.H\u0002¢\u0006\u0004\b6\u00107J!\u0010:\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u00109\u001a\u000208H\u0007¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b<\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010AR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010BR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010CR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010DR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010DR.\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010E\u001a\u0004\u0018\u00010\u001a8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0017\u0010L\u001a\u00020K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O¨\u0006S"}, d2 = {"Lcom/disney/wdpro/park/deeplink/s;", "", "Landroid/content/Context;", "context", "Lfm/a;", "deepLinkManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/park/deeplink/i;", "customDeepLinkHandler", "Lcom/disney/wdpro/park/deeplink/v;", "dynamicDeepLinkProcessor", "Landroid/os/Handler;", "handler", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "mainDispatcher", "<init>", "(Landroid/content/Context;Lfm/a;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/park/deeplink/i;Lcom/disney/wdpro/park/deeplink/v;Landroid/os/Handler;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "Landroid/app/Activity;", "activity", "", "A", "(Landroid/app/Activity;)V", "Lcom/disney/wdpro/commons/deeplink/i;", "deepLinkData", "y", "(Landroid/app/Activity;Lcom/disney/wdpro/commons/deeplink/i;)V", "Lkotlin/Function1;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lkotlin/ParameterName;", "name", "navigationEntry", "action", "w", "(Lcom/disney/wdpro/commons/deeplink/i;Lkotlin/jvm/functions/Function1;)V", "Landroid/net/Uri;", "uri", "G", "(Landroid/net/Uri;)V", "data", "Lim/b;", "v", "(Lcom/disney/wdpro/commons/deeplink/i;Lim/b;Lcom/disney/wdpro/aligator/NavigationEntry;)V", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "x", "(Lcom/disney/wdpro/commons/deeplink/i;Lim/b;Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "Lcom/disney/wdpro/aligator/d;", "n", "(Lim/b;)Lcom/disney/wdpro/aligator/d;", "o", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)Lcom/disney/wdpro/aligator/d;", "m", "(Lim/b;Lcom/disney/wdpro/aligator/IntentNavigationEntry;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "forceHandle", "r", "(Landroid/app/Activity;Z)V", "q", "Landroid/content/Context;", "Lfm/a;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/park/deeplink/i;", "Lcom/disney/wdpro/park/deeplink/v;", "Landroid/os/Handler;", "Lkotlinx/coroutines/l0;", "value", "Lcom/disney/wdpro/commons/deeplink/i;", "getDeepLinkData", "()Lcom/disney/wdpro/commons/deeplink/i;", "F", "(Lcom/disney/wdpro/commons/deeplink/i;)V", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "Companion", "a", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeepLinkDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeepLinkDispatcher.kt\ncom/disney/wdpro/park/deeplink/DeepLinkDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,329:1\n1#2:330\n*E\n"})
public final class s {

    @NotNull
    public static final String ACTION_CONTENT_KEY = "actionContentKey";
    private static final int FLAGS = 603979776;

    @NotNull
    public static final String FOUNDATION = "foundation";

    @NotNull
    public static final String PENDING_DEEPLINK = "pending_deeplink";

    @NotNull
    public static final String PRESENTATION_STYLE = "presentationStyle";

    @NotNull
    public static final String STACK = "stack";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final i customDeepLinkHandler;

    @Nullable
    private com.disney.wdpro.commons.deeplink.i deepLinkData;

    @NotNull
    private final fm.a deepLinkManager;

    @NotNull
    private final v dynamicDeepLinkProcessor;

    @NotNull
    private final Handler handler;

    @NotNull
    private final l0 mainDispatcher;

    @NotNull
    private final p0 scope;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u000b2\u0010\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/deeplink/s$b;", "Landroidx/lifecycle/s0;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lim/b;", "activity", "Lcom/disney/wdpro/commons/deeplink/i;", "deepLinkData", "<init>", "(Lcom/disney/wdpro/park/deeplink/s;Lim/b;Lcom/disney/wdpro/commons/deeplink/i;)V", "event", "", "a", "(Lcom/disney/wdpro/commons/t;)V", "Lcom/disney/wdpro/commons/deeplink/i;", "Ljava/lang/ref/WeakReference;", "activityRef", "Ljava/lang/ref/WeakReference;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b implements s0<com.disney.wdpro.commons.t<NavigationEntry<?>>> {

        @NotNull
        private final WeakReference<im.b> activityRef;

        @NotNull
        private final com.disney.wdpro.commons.deeplink.i deepLinkData;
        final /* synthetic */ s this$0;

        public b(@NotNull s sVar, @NotNull im.b bVar, com.disney.wdpro.commons.deeplink.i iVar) {
            Intrinsics.checkNotNullParameter(bVar, "activity");
            Intrinsics.checkNotNullParameter(iVar, "deepLinkData");
            this.this$0 = sVar;
            this.deepLinkData = iVar;
            this.activityRef = new WeakReference<>(bVar);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@NotNull com.disney.wdpro.commons.t<NavigationEntry<?>> event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (!event.isSuccess() || this.activityRef.get() == null) {
                return;
            }
            IntentNavigationEntry intentNavigationEntry = (NavigationEntry) event.getPayload();
            if (intentNavigationEntry instanceof IntentNavigationEntry) {
                s sVar = this.this$0;
                com.disney.wdpro.commons.deeplink.i iVar = this.deepLinkData;
                im.b bVar = this.activityRef.get();
                Intrinsics.checkNotNull(bVar);
                sVar.x(iVar, bVar, intentNavigationEntry);
                return;
            }
            s sVar2 = this.this$0;
            com.disney.wdpro.commons.deeplink.i iVar2 = this.deepLinkData;
            im.b bVar2 = this.activityRef.get();
            Intrinsics.checkNotNull(bVar2);
            Intrinsics.checkNotNull(intentNavigationEntry);
            sVar2.v(iVar2, bVar2, intentNavigationEntry);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.deeplink.DeepLinkDispatcher$navigateIfEntryIsValid$1", f = "DeepLinkDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<NavigationEntry<?>, Unit> $action;
        final /* synthetic */ com.disney.wdpro.commons.deeplink.i $deepLinkData;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.deeplink.DeepLinkDispatcher$navigateIfEntryIsValid$1$1$1", f = "DeepLinkDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<NavigationEntry<?>, Unit> $action;
            final /* synthetic */ NavigationEntry<?> $it;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function1<? super NavigationEntry<?>, Unit> function1, NavigationEntry<?> navigationEntry, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$action = function1;
                this.$it = navigationEntry;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$action, this.$it, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$action.invoke(this.$it);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.disney.wdpro.commons.deeplink.i iVar, Function1<? super NavigationEntry<?>, Unit> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$deepLinkData = iVar;
            this.$action = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = s.this.new c(this.$deepLinkData, this.$action, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003c  */
        public final Object invokeSuspend(Object obj) {
            NavigationEntry navigationEntry;
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Future futureA = s.this.deepLinkManager.a(this.$deepLinkData);
            if (futureA == null || (navigationEntry = (NavigationEntry) futureA.get()) == null) {
                s sVar = s.this;
                com.disney.wdpro.commons.deeplink.i iVar = this.$deepLinkData;
                sVar.F(null);
                sVar.G(iVar.b());
            } else if (kotlinx.coroutines.i.d(p0Var, s.this.mainDispatcher, (r0) null, new a(this.$action, navigationEntry, null), 2, (Object) null) == null) {
                s sVar2 = s.this;
                com.disney.wdpro.commons.deeplink.i iVar2 = this.$deepLinkData;
                sVar2.F(null);
                sVar2.G(iVar2.b());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"com/disney/wdpro/park/deeplink/s$d", "Lcom/disney/wdpro/commons/livedata/a;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "onInactive", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends com.disney.wdpro.commons.livedata.a<NavigationEntry<?>> {
        final /* synthetic */ b $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Future<NavigationEntry<?>> future, b bVar) {
            super(future);
            this.$observer = bVar;
        }

        protected void onInactive() {
            removeObserver(this.$observer);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.deeplink.DeepLinkDispatcher$processDynamicDeepLink$2$1", f = "DeepLinkDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ WeakReference<Activity> $currentActivity;
        final /* synthetic */ com.disney.wdpro.commons.deeplink.i $processedDeepLinkData;
        final /* synthetic */ Uri $webOnlyUri;
        int label;
        final /* synthetic */ s this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(WeakReference<Activity> weakReference, Activity activity, Uri uri, s sVar, com.disney.wdpro.commons.deeplink.i iVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$currentActivity = weakReference;
            this.$activity = activity;
            this.$webOnlyUri = uri;
            this.this$0 = sVar;
            this.$processedDeepLinkData = iVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$currentActivity, this.$activity, this.$webOnlyUri, this.this$0, this.$processedDeepLinkData, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$currentActivity.get() != null) {
                im.b bVar = this.$activity;
                Uri uri = this.$webOnlyUri;
                s sVar = this.this$0;
                com.disney.wdpro.commons.deeplink.i iVar = this.$processedDeepLinkData;
                if (bVar instanceof im.b) {
                    IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", uri)).m();
                    Intrinsics.checkNotNull(intentNavigationEntryM);
                    sVar.x(iVar, bVar, intentNavigationEntryM);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public s(@NotNull Context context, @NotNull fm.a aVar, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull i iVar, @NotNull v vVar, @Named("MainThreadHandler") @NotNull Handler handler, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "deepLinkManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(iVar, "customDeepLinkHandler");
        Intrinsics.checkNotNullParameter(vVar, "dynamicDeepLinkProcessor");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        this.context = context;
        this.deepLinkManager = aVar;
        this.analyticsHelper = kVar;
        this.crashHelper = oVar;
        this.customDeepLinkHandler = iVar;
        this.dynamicDeepLinkProcessor = vVar;
        this.handler = handler;
        this.coroutineDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        this.scope = q0.a(l0Var);
    }

    private final void A(final Activity activity) {
        final WeakReference weakReference = new WeakReference(activity);
        com.disney.wdpro.commons.deeplink.i iVar = this.deepLinkData;
        final Bundle bundleA = iVar != null ? iVar.a() : null;
        this.dynamicDeepLinkProcessor.a(activity, new Function1() { // from class: com.disney.wdpro.park.deeplink.m
            public final Object invoke(Object obj) {
                return s.B(this.a, bundleA, weakReference, (Uri) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.park.deeplink.n
            public final Object invoke(Object obj) {
                return s.D(this.a, weakReference, activity, (Uri) obj);
            }
        }, new Function0() { // from class: com.disney.wdpro.park.deeplink.o
            public final Object invoke() {
                return s.E(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(final s sVar, Bundle bundle, final WeakReference weakReference, Uri uri) {
        if (uri == null) {
            sVar.deepLinkData = null;
            return Unit.INSTANCE;
        }
        final com.disney.wdpro.commons.deeplink.i iVar = new com.disney.wdpro.commons.deeplink.i(uri, bundle);
        Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.park.deeplink.q
                @Override // java.lang.Runnable
                public final void run() {
                    s.C(this.a, iVar, weakReference);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(s sVar, com.disney.wdpro.commons.deeplink.i iVar, WeakReference weakReference) {
        if (sVar.customDeepLinkHandler.a(iVar)) {
            sVar.deepLinkData = null;
            return;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            sVar.y(activity, iVar);
        } else {
            sVar.deepLinkData = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(s sVar, WeakReference weakReference, Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "webOnlyUri");
        kotlinx.coroutines.i.d(sVar.scope, (CoroutineContext) null, (r0) null, new e(weakReference, activity, uri, sVar, new com.disney.wdpro.commons.deeplink.i(uri, (Bundle) null), null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(s sVar) {
        sVar.deepLinkData = null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(Uri uri) {
        String queryParameter = uri.getQueryParameter(com.disney.wdpro.park.analytics.a.DEEP_LINKING_CAMPAIGN);
        if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
            return;
        }
        this.analyticsHelper.e(com.disney.wdpro.park.analytics.a.CAMPAIGN_APP_LAUNCH, new Map.Entry[]{q1.m(com.disney.wdpro.park.analytics.a.CAMPAIGN, queryParameter)});
    }

    private final IntentNavigationEntry m(im.b activity, IntentNavigationEntry navigationEntry) {
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(navigationEntry);
        String string = this.context.getString(a7.foundationTransitionName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        com.disney.wdpro.aligator.d dVarN = n(activity);
        com.disney.wdpro.aligator.d dVarO = o(navigationEntry);
        if (dVarO == null) {
            bVar.w(dVarN);
            dVarO = dVarN;
        }
        com.disney.wdpro.aligator.d dVar = com.disney.wdpro.aligator.d.STACK;
        if (dVarO == dVar) {
            com.disney.wdpro.support.anim.c dVar2 = new com.disney.wdpro.support.anim.d();
            if (dVarN == dVar) {
                dVar2 = new com.disney.wdpro.support.anim.c();
            }
            IntentNavigationEntry intentNavigationEntryM = bVar.withAnimations(dVar2).m();
            Intrinsics.checkNotNull(intentNavigationEntryM);
            return intentNavigationEntryM;
        }
        if (dVarN == dVar && dVarO == com.disney.wdpro.aligator.d.FOUNDATION) {
            Intent intent = new Intent(this.context, (Class<?>) FinderActivity.class);
            intent.putExtra(PENDING_DEEPLINK, (Parcelable) bVar.m());
            IntentNavigationEntry intentNavigationEntryM2 = new IntentNavigationEntry.b(intent).l(FLAGS).m();
            Intrinsics.checkNotNull(intentNavigationEntryM2);
            return intentNavigationEntryM2;
        }
        Class internalTargetClass = navigationEntry.getInternalTargetClass();
        if (internalTargetClass != null && internalTargetClass.getName().equals(FinderActivity.class.getName())) {
            IntentNavigationEntry.b bVarL = bVar.l(FLAGS);
            int i = s6.do_nothing;
            IntentNavigationEntry intentNavigationEntryM3 = bVarL.withAnimations(new NavigationEntry.b(i, i)).m();
            Intrinsics.checkNotNull(intentNavigationEntryM3);
            return intentNavigationEntryM3;
        }
        com.disney.wdpro.aligator.d dVar3 = com.disney.wdpro.aligator.d.FOUNDATION;
        if (dVarN != dVar3 || dVarO != dVar3) {
            return navigationEntry;
        }
        IntentNavigationEntry intentNavigationEntryM4 = bVar.x(w6.tabContainer, string).m();
        Intrinsics.checkNotNull(intentNavigationEntryM4);
        return intentNavigationEntryM4;
    }

    private final com.disney.wdpro.aligator.d n(im.b activity) {
        boolean z;
        if ((activity instanceof com.disney.wdpro.support.activities.l) || (((z = activity instanceof com.disney.wdpro.support.activities.f)) && ((com.disney.wdpro.support.activities.f) activity).getType() == com.disney.wdpro.aligator.d.STACK)) {
            return com.disney.wdpro.aligator.d.STACK;
        }
        if ((activity instanceof com.disney.wdpro.support.activities.b) || (z && ((com.disney.wdpro.support.activities.f) activity).getType() == com.disney.wdpro.aligator.d.FOUNDATION)) {
            return com.disney.wdpro.aligator.d.FOUNDATION;
        }
        Exception exc = new Exception("Unable to determine screen type is: " + s.class.getSimpleName() + "for activity: " + activity.getClass().getSimpleName());
        Reflection.getOrCreateKotlinClass(s.class).getSimpleName();
        this.crashHelper.recordHandledException(exc);
        return null;
    }

    private final com.disney.wdpro.aligator.d o(IntentNavigationEntry navigationEntry) {
        Uri data = ((Intent) navigationEntry.getTarget()).getData();
        if (Intrinsics.areEqual(data != null ? data.getQueryParameter(PRESENTATION_STYLE) : null, "STACK")) {
            return com.disney.wdpro.aligator.d.STACK;
        }
        if (com.disney.wdpro.support.activities.b.class.isAssignableFrom(navigationEntry.getInternalTargetClass())) {
            return com.disney.wdpro.aligator.d.FOUNDATION;
        }
        if (com.disney.wdpro.support.activities.l.class.isAssignableFrom(navigationEntry.getInternalTargetClass())) {
            return com.disney.wdpro.aligator.d.STACK;
        }
        Intent intent = (Intent) navigationEntry.getTarget();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("aligator_extra_activity_type") : null;
        if (serializableExtra instanceof com.disney.wdpro.aligator.d) {
            return (com.disney.wdpro.aligator.d) serializableExtra;
        }
        return null;
    }

    public static /* synthetic */ void s(s sVar, Activity activity, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        sVar.r(activity, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(s sVar, Activity activity) {
        sVar.A(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(s sVar, com.disney.wdpro.commons.deeplink.i iVar, Activity activity, NavigationEntry navigationEntry) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        if (navigationEntry instanceof IntentNavigationEntry) {
            sVar.x(iVar, (im.b) activity, (IntentNavigationEntry) navigationEntry);
        } else {
            sVar.v(iVar, (im.b) activity, navigationEntry);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(com.disney.wdpro.commons.deeplink.i data, im.b activity, NavigationEntry<?> navigationEntry) {
        if (navigationEntry instanceof LightBoxNavigationEntry) {
            ((LightBoxNavigationEntry) navigationEntry).applyBundle(data.a());
        }
        activity.navigate((String) null, navigationEntry);
        G(data.b());
        this.deepLinkData = null;
    }

    private final void w(com.disney.wdpro.commons.deeplink.i deepLinkData, Function1<? super NavigationEntry<?>, Unit> action) {
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new c(deepLinkData, action, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(com.disney.wdpro.commons.deeplink.i data, im.b activity, IntentNavigationEntry navigationEntry) {
        if (navigationEntry.getInternalTargetClass() == null && (((Intent) navigationEntry.getTarget()).getData() != null || Intrinsics.areEqual(((Intent) navigationEntry.getTarget()).getAction(), "android.intent.action.VIEW") || Intrinsics.areEqual(((Intent) navigationEntry.getTarget()).getAction(), "android.settings.SETTINGS") || Intrinsics.areEqual(((Intent) navigationEntry.getTarget()).getAction(), "android.settings.APPLICATION_DETAILS_SETTINGS") || Intrinsics.areEqual(((Intent) navigationEntry.getTarget()).getAction(), "android.settings.LOCATION_SOURCE_SETTINGS") || Intrinsics.areEqual(((Intent) navigationEntry.getTarget()).getAction(), "android.settings.APP_NOTIFICATION_SETTINGS") || Intrinsics.areEqual(((Intent) navigationEntry.getTarget()).getAction(), "android.settings.APP_NOTIFICATION_SETTINGS"))) {
            try {
                v(data, activity, navigationEntry);
                return;
            } catch (ActivityNotFoundException unused) {
                return;
            }
        }
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(navigationEntry);
        String queryParameter = data.b().getQueryParameter(PRESENTATION_STYLE);
        if (queryParameter != null) {
            if (Intrinsics.areEqual(queryParameter, STACK)) {
                bVar.w(com.disney.wdpro.aligator.d.STACK);
            } else if (Intrinsics.areEqual(queryParameter, FOUNDATION)) {
                bVar.w(com.disney.wdpro.aligator.d.FOUNDATION);
            } else {
                Unit unit = Unit.INSTANCE;
            }
        }
        IntentNavigationEntry intentNavigationEntryM = bVar.m();
        Bundle bundleA = data.a();
        if (bundleA != null) {
            ((Intent) intentNavigationEntryM.getTarget()).putExtras(bundleA);
        }
        ((Intent) intentNavigationEntryM.getTarget()).setData(data.b());
        Intrinsics.checkNotNull(intentNavigationEntryM);
        v(data, activity, m(activity, intentNavigationEntryM));
    }

    private final void y(final Activity activity, com.disney.wdpro.commons.deeplink.i deepLinkData) {
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        final b bVar = new b(this, (im.b) activity, deepLinkData);
        final Future futureA = this.deepLinkManager.a(deepLinkData);
        w(deepLinkData, new Function1() { // from class: com.disney.wdpro.park.deeplink.r
            public final Object invoke(Object obj) {
                return s.z(activity, bVar, futureA, (NavigationEntry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Activity activity, b bVar, Future future, NavigationEntry navigationEntry) {
        Intrinsics.checkNotNullParameter(navigationEntry, "it");
        d dVar = new d(future, bVar);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        dVar.observe((e0) activity, bVar);
        return Unit.INSTANCE;
    }

    public final void F(@Nullable com.disney.wdpro.commons.deeplink.i iVar) {
        this.deepLinkData = iVar;
    }

    @JvmOverloads
    public final void p(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        s(this, activity, false, 2, null);
    }

    public final void q(@NotNull final Activity activity, @NotNull final com.disney.wdpro.commons.deeplink.i deepLinkData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (activity instanceof im.b) {
            if (!Intrinsics.areEqual(deepLinkData.b().getPath(), com.disney.wdpro.commons.deeplink.z.BACK.getLink())) {
                w(deepLinkData, new Function1() { // from class: com.disney.wdpro.park.deeplink.p
                    public final Object invoke(Object obj) {
                        return s.u(this.a, deepLinkData, activity, (NavigationEntry) obj);
                    }
                });
            } else {
                if (activity.isTaskRoot()) {
                    return;
                }
                activity.onBackPressed();
            }
        }
    }

    @JvmOverloads
    public final void r(@NotNull final Activity activity, boolean forceHandle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((forceHandle || !((activity instanceof SplashActivity) || (activity instanceof FinderActivity) || (activity instanceof TutorialActivity))) && (activity instanceof im.b) && (activity instanceof e0)) {
            Intent intent = activity.getIntent();
            com.disney.wdpro.commons.deeplink.i iVar = this.deepLinkData;
            intent.setData(iVar != null ? iVar.b() : null);
            this.handler.post(new Runnable() { // from class: com.disney.wdpro.park.deeplink.l
                @Override // java.lang.Runnable
                public final void run() {
                    s.t(this.a, activity);
                }
            });
        }
    }
}
