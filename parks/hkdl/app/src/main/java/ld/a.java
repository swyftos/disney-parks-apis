package ld;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import ed.t;
import id.k;
import id.l;
import id.m;
import id.n;
import id.o;
import id.r;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 X*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004:\u0001=B9\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fBQ\b\u0011\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u000e\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010 \u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0017H\u0003¢\u0006\u0004\b \u0010\u001bJ\u000f\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0019H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0019H\u0016¢\u0006\u0004\b$\u0010\"J\u0017\u0010%\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u0017\u0010&\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010\u001bJ\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\u00020\u00192\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190*H\u0014¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0001¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u00020.H&¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H&¢\u0006\u0004\b7\u00108J!\u0010;\u001a\u0002062\u0010\u0010:\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000109H&¢\u0006\u0004\b;\u0010<R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010\u0011\u001a\u00020\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR \u0010S\u001a\u00020M8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bN\u0010O\u0012\u0004\bR\u0010\"\u001a\u0004\bP\u0010QR\u001e\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lld/a;", "Lid/n;", "T", "Lid/m;", "Lld/b$a;", "presentation", "Lid/r;", "presentationUtilityProvider", "Lid/o;", "presentationDelegate", "Lld/b;", "appLifecycleProvider", "Lkotlinx/coroutines/p0;", "mainScope", "<init>", "(Lid/n;Lid/r;Lid/o;Lld/b;Lkotlinx/coroutines/p0;)V", "Lld/d;", "presentationStateManager", "Lcom/adobe/marketing/mobile/internal/util/c;", "activityCompatOwnerUtils", "Lld/c;", "presentationObserver", "(Lid/n;Lid/r;Lid/o;Lld/b;Lld/d;Lcom/adobe/marketing/mobile/internal/util/c;Lkotlinx/coroutines/p0;Lld/c;)V", "Landroid/app/Activity;", "activity", "", "u", "(Landroid/app/Activity;)V", "activityToAttach", "l", "o", "activityToDetach", "n", "show", "()V", "dismiss", "hide", "onActivityResumed", "onActivityDestroyed", "Lid/m$a;", "getState", "()Lid/m$a;", "Lkotlin/Function0;", "onAnimationComplete", "m", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "s", "(Landroid/content/Context;)Landroid/content/Context;", "activityContext", "Landroidx/compose/ui/platform/ComposeView;", "q", "(Landroid/content/Context;)Landroidx/compose/ui/platform/ComposeView;", "", "p", "()Z", "", "visiblePresentations", "t", "(Ljava/util/List;)Z", "a", "Lid/n;", "b", "Lid/r;", "c", "Lld/b;", "d", "Lld/c;", "e", "Lcom/adobe/marketing/mobile/internal/util/c;", "f", "Lkotlinx/coroutines/p0;", "g", "Lld/d;", "r", "()Lld/d;", "", "h", "I", "getContentIdentifier$core_phoneRelease", "()I", "getContentIdentifier$core_phoneRelease$annotations", "contentIdentifier", "Ljava/lang/ref/WeakReference;", "i", "Ljava/lang/ref/WeakReference;", "attachmentHandle", "j", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class a<T extends n<T>> implements m<T>, ld.b.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final n<T> presentation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final r presentationUtilityProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ld.b appLifecycleProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ld.c presentationObserver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final com.adobe.marketing.mobile.internal.util.c activityCompatOwnerUtils;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final p0 mainScope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ld.d presentationStateManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int contentIdentifier;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private WeakReference<Activity> attachmentHandle;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lid/n;", "T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$dismiss$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ a<T> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a<T> aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((a) this.k).appLifecycleProvider.e(this.k);
            if (this.k.getState() == m.a.DETACHED) {
                t.a("Services", "AEPPresentable", "Presentable is already detached. Ignoring dismiss request.", new Object[0]);
                ((a) this.k).presentation.b().f(this.k, id.c.b);
                return Unit.INSTANCE;
            }
            Activity activityC = ((a) this.k).presentationUtilityProvider.c();
            if (activityC == null) {
                t.a("Services", "AEPPresentable", "Current activity is null. Cannot dismiss presentable.", new Object[0]);
                ((a) this.k).presentation.b().f(this.k, k.b);
                return Unit.INSTANCE;
            }
            this.k.o(activityC);
            ((a) this.k).presentation.b().a(this.k);
            a.h(this.k);
            ((a) this.k).presentationObserver.c(this.k.a());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lid/n;", "T", "", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ a<T> a;
        final /* synthetic */ Activity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a<T> aVar, Activity activity) {
            super(0);
            this.a = aVar;
            this.b = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m234invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m234invoke() {
            this.a.n(this.b);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lid/n;", "T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$hide$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ a<T> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a<T> aVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.k = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.k.getState() != m.a.VISIBLE) {
                t.a("Services", "AEPPresentable", "Presentable is already hidden. Ignoring hide request.", new Object[0]);
                ((a) this.k).presentation.b().f(this.k, id.d.b);
                return Unit.INSTANCE;
            }
            this.k.getPresentationStateManager().d();
            ((a) this.k).presentation.b().b(this.k);
            a.h(this.k);
            ((a) this.k).presentationObserver.c(this.k.a());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lid/n;", "T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityDestroyed$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ a<T> k;
        final /* synthetic */ Activity l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(a<T> aVar, Activity activity, Continuation<? super e> continuation) {
            super(2, continuation);
            this.k = aVar;
            this.l = activity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.k.n(this.l);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lid/n;", "T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityResumed$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ a<T> k;
        final /* synthetic */ Activity l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(a<T> aVar, Activity activity, Continuation<? super f> continuation) {
            super(2, continuation);
            this.k = aVar;
            this.l = activity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.k.getState() != m.a.VISIBLE) {
                return Unit.INSTANCE;
            }
            Activity activity = (Activity) ((a) this.k).attachmentHandle.get();
            if (activity != null && !Intrinsics.areEqual(activity, this.l)) {
                t.e("Services", "AEPPresentable", "Detaching from " + activity + " before attaching to " + this.l + '.', new Object[0]);
                this.k.n(activity);
            }
            this.k.l(this.l);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lid/n;", "T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$show$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ a<T> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(a<T> aVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.k = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.k.getState() == m.a.VISIBLE) {
                t.a("Services", "AEPPresentable", "Presentable is already shown. Ignoring show request.", new Object[0]);
                ((a) this.k).presentation.b().f(this.k, id.e.b);
                return Unit.INSTANCE;
            }
            Activity activityC = ((a) this.k).presentationUtilityProvider.c();
            if (activityC == null) {
                t.a("Services", "AEPPresentable", "Current activity is null. Cannot show presentable.", new Object[0]);
                ((a) this.k).presentation.b().f(this.k, l.b);
                return Unit.INSTANCE;
            }
            a<T> aVar = this.k;
            if (aVar.t(((a) aVar).presentationObserver.b())) {
                t.a("Services", "AEPPresentable", "Presentable has conflicts with other visible presentations. Ignoring show request.", new Object[0]);
                ((a) this.k).presentation.b().f(this.k, id.f.b);
                return Unit.INSTANCE;
            }
            if (this.k.p()) {
                a.h(this.k);
            }
            this.k.u(activityC);
            ((a) this.k).appLifecycleProvider.c(this.k);
            ((a) this.k).presentation.b().d(this.k);
            a.h(this.k);
            ((a) this.k).presentationObserver.d(this.k.a());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(n<T> nVar, r rVar, o oVar, ld.b bVar, p0 p0Var) {
        this(nVar, rVar, oVar, bVar, new ld.d(), new com.adobe.marketing.mobile.internal.util.c(), p0Var, ld.c.INSTANCE.a());
        Intrinsics.checkNotNullParameter(nVar, "presentation");
        Intrinsics.checkNotNullParameter(rVar, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(bVar, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(p0Var, "mainScope");
    }

    public static final /* synthetic */ o h(a aVar) {
        aVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(Activity activityToAttach) {
        if (activityToAttach.findViewById(this.contentIdentifier) != null) {
            t.a("Services", "AEPPresentable", "Compose view already exists with id: " + this.contentIdentifier + ". Showing it instead of creating a new one.", new Object[0]);
            return;
        }
        this.activityCompatOwnerUtils.a(activityToAttach);
        View viewQ = q(activityToAttach);
        viewQ.setId(this.contentIdentifier);
        ((ViewGroup) activityToAttach.findViewById(R.id.content)).addView(viewQ);
        this.attachmentHandle = new WeakReference<>(activityToAttach);
        t.e("Services", "AEPPresentable", "Attached " + this.contentIdentifier + " to " + activityToAttach + '.', new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(Activity activityToDetach) {
        View viewFindViewById = activityToDetach.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "activityToDetach.findVie…yId(android.R.id.content)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        ComposeView composeViewFindViewById = activityToDetach.findViewById(this.contentIdentifier);
        if (composeViewFindViewById == null) {
            t.a("Services", "AEPPresentable", "Compose view does not exist. Nothing to detach.", new Object[0]);
            return;
        }
        composeViewFindViewById.removeAllViews();
        viewGroup.removeView(composeViewFindViewById);
        if (Intrinsics.areEqual(this.attachmentHandle.get(), activityToDetach)) {
            t.e("Services", "AEPPresentable", "Clearing attachment handle (" + activityToDetach + ").", new Object[0]);
            this.attachmentHandle.clear();
        }
        this.activityCompatOwnerUtils.b(activityToDetach);
        t.e("Services", "AEPPresentable", "Detached " + this.contentIdentifier + "from " + activityToDetach + '.', new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(Activity activity) {
        this.presentationStateManager.c();
        m(new c(this, activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(Activity activity) {
        l(activity);
        this.presentationStateManager.e();
    }

    @Override // id.m
    public void dismiss() {
        i.d(this.mainScope, (CoroutineContext) null, (r0) null, new b(this, null), 3, (Object) null);
    }

    @Override // id.m
    public m.a getState() {
        return (m.a) this.presentationStateManager.a().getValue();
    }

    @Override // id.m
    public void hide() {
        i.d(this.mainScope, (CoroutineContext) null, (r0) null, new d(this, null), 3, (Object) null);
    }

    protected void m(Function0<Unit> onAnimationComplete) {
        Intrinsics.checkNotNullParameter(onAnimationComplete, "onAnimationComplete");
        onAnimationComplete.invoke();
    }

    @Override // ld.b.a
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        i.d(this.mainScope, (CoroutineContext) null, (r0) null, new e(this, activity, null), 3, (Object) null);
    }

    @Override // ld.b.a
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        i.d(this.mainScope, (CoroutineContext) null, (r0) null, new f(this, activity, null), 3, (Object) null);
    }

    public abstract boolean p();

    public abstract ComposeView q(Context activityContext);

    /* JADX INFO: renamed from: r, reason: from getter */
    protected final ld.d getPresentationStateManager() {
        return this.presentationStateManager;
    }

    public final Context s(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, themeNewTheme);
            contextThemeWrapper.getTheme().applyStyle(nc.a.a, true);
            return contextThemeWrapper;
        } catch (Exception e2) {
            t.b("Services", "AEPPresentable", "Error while creating themed context", e2);
            return context;
        }
    }

    @Override // id.m
    public void show() {
        i.d(this.mainScope, (CoroutineContext) null, (r0) null, new g(this, null), 3, (Object) null);
    }

    public abstract boolean t(List<? extends n<?>> visiblePresentations);

    public a(n<T> nVar, r rVar, o oVar, ld.b bVar, ld.d dVar, com.adobe.marketing.mobile.internal.util.c cVar, p0 p0Var, ld.c cVar2) {
        Intrinsics.checkNotNullParameter(nVar, "presentation");
        Intrinsics.checkNotNullParameter(rVar, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(bVar, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(dVar, "presentationStateManager");
        Intrinsics.checkNotNullParameter(cVar, "activityCompatOwnerUtils");
        Intrinsics.checkNotNullParameter(p0Var, "mainScope");
        Intrinsics.checkNotNullParameter(cVar2, "presentationObserver");
        this.contentIdentifier = new Random().nextInt();
        this.attachmentHandle = new WeakReference<>(null);
        this.presentation = nVar;
        this.presentationUtilityProvider = rVar;
        this.appLifecycleProvider = bVar;
        this.presentationStateManager = dVar;
        this.activityCompatOwnerUtils = cVar;
        this.mainScope = p0Var;
        this.presentationObserver = cVar2;
    }
}
