package com.disney.wdpro.support.radial_spinner;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.virtualqueue.ui.common.LoadingAdapter;
import j70.g;
import j70.p;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import mh.i;
import qm.r;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;
import r80.VistaRadialLoaderTextModel;
import r80.h;
import ud.b0;
import ud.j;
import ud.v;
import ug.a;
import v80.z;
import wg.q;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0001]B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010\u0017J\u000f\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010\u0017J\u000f\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010\u0017J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J%\u0010.\u001a\u00020\u000f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u000f¢\u0006\u0004\b0\u0010\u0017J\r\u00101\u001a\u00020\u000f¢\u0006\u0004\b1\u0010\u0017J\r\u00103\u001a\u000202¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u0006H\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000fH\u0014¢\u0006\u0004\b8\u0010\u0017R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R(\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bA\u0010B\u0012\u0004\bG\u0010\u0017\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010QR\u0016\u0010R\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010UR\u0016\u0010W\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010Z\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006^"}, d2 = {"Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlinx/coroutines/p0;", "getOrCreateScope", "()Lkotlinx/coroutines/p0;", "Lr80/h;", "size", "", "m", "(Lr80/h;)V", "Lr80/f;", "labelPosition", "k", "(Lr80/f;)V", "t", "()V", "Lr80/i;", "textModel", "n", "(Lr80/i;)V", "Lr80/g;", "model", "w", "(Lr80/g;)V", "", "assetPath", "x", "(Ljava/lang/String;)V", "v", "A", "C", "D", "dp", "s", "(I)I", "loaderModel", "Lr80/a;", "loaderReportingModel", "q", "(Lr80/g;Lr80/a;)V", "B", "stop", "", "u", "()Z", "visibility", "onWindowVisibilityChanged", "(I)V", "onDetachedFromWindow", "Lqm/r;", "timeTracker", "Lqm/r;", "getTimeTracker", "()Lqm/r;", "setTimeTracker", "(Lqm/r;)V", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lkotlinx/coroutines/l0;", "getIoDispatcher", "()Lkotlinx/coroutines/l0;", "setIoDispatcher", "(Lkotlinx/coroutines/l0;)V", "getIoDispatcher$annotations", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/widget/ImageView;", "gifImageView", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "labelView", "Landroid/widget/TextView;", "Lr80/g;", "reportingModel", "Lr80/a;", "isAnimating", "Z", "isWindowVisible", "isTrackingActive", "resolvedClassName", "Ljava/lang/String;", "scope", "Lkotlinx/coroutines/p0;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVistaRadialLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaRadialLoader.kt\ncom/disney/wdpro/support/radial_spinner/VistaRadialLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,626:1\n1#2:627\n*E\n"})
public final class VistaRadialLoader extends ConstraintLayout {
    private final ImageView gifImageView;

    @Inject
    public l0 ioDispatcher;
    private volatile boolean isAnimating;
    private volatile boolean isTrackingActive;
    private volatile boolean isWindowVisible;
    private final TextView labelView;
    private final LottieAnimationView lottieView;
    private VistaRadialLoaderModel model;
    private LoaderReportModel reportingModel;
    private volatile String resolvedClassName;
    private p0 scope;

    @Inject
    public r timeTracker;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[r80.d.values().length];
            try {
                iArr[r80.d.LOTTIE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r80.d.GIF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[r80.f.values().length];
            try {
                iArr2[r80.f.STACKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[r80.f.INLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/disney/wdpro/support/radial_spinner/VistaRadialLoader$c", "Lcom/bumptech/glide/request/f;", "Lhh/c;", "Lwg/q;", "e", "", "model", "Lmh/i;", "target", "", "isFirstResource", "onLoadFailed", "(Lwg/q;Ljava/lang/Object;Lmh/i;Z)Z", "resource", "Lug/a;", "dataSource", "a", "(Lhh/c;Ljava/lang/Object;Lmh/i;Lug/a;Z)Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements com.bumptech.glide.request.f<hh.c> {
        final /* synthetic */ String $assetPath;

        c(String str) {
            this.$assetPath = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(hh.c resource, Object model, i<hh.c> target, a dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            resource.o(-1);
            return false;
        }

        public boolean onLoadFailed(q e, Object model, i<hh.c> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(target, "target");
            String str = this.$assetPath;
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to load GIF animation: ");
            sb.append(str);
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/radial_spinner/VistaRadialLoader$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationCancel", "(Landroid/animation/Animator;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            VistaRadialLoader.this.isAnimating = false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.radial_spinner.VistaRadialLoader$start$1$1", f = "VistaRadialLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ VistaRadialLoaderModel $currentModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(VistaRadialLoaderModel gVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$currentModel = gVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$currentModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function0<Unit> function0D = this.$currentModel.d();
            if (function0D != null) {
                function0D.invoke();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.radial_spinner.VistaRadialLoader$stop$1$1", f = "VistaRadialLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ VistaRadialLoaderModel $currentModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(VistaRadialLoaderModel gVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$currentModel = gVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$currentModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function0<Unit> function0E = this.$currentModel.e();
            if (function0E != null) {
                function0E.invoke();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VistaRadialLoader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void A() {
        this.lottieView.i(new d());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void C() {
        LoaderReportModel loaderReportModel = this.reportingModel;
        if (Intrinsics.areEqual(loaderReportModel.getTag(), LoadingAdapter.UNTRACKED_LOADER_TAG)) {
            return;
        }
        if (this.resolvedClassName == null) {
            String className = loaderReportModel.getClassName();
            if (className == null) {
                className = z.b(null, getContext(), "VistaRadialLoader", "LoadingView");
            } else {
                if (StringsKt.isBlank(className)) {
                    className = null;
                }
                if (className == null) {
                    className = z.b(null, getContext(), "VistaRadialLoader", "LoadingView");
                }
            }
            this.resolvedClassName = className;
        }
        r timeTracker = getTimeTracker();
        String str = "VistaRadialLoader_" + loaderReportModel.getTag();
        String str2 = this.resolvedClassName;
        Intrinsics.checkNotNull(str2);
        r.n(timeTracker, str, str2, loaderReportModel.getTeamName(), loaderReportModel.getSpinnerType(), loaderReportModel.a(), false, (Integer) null, 96, (Object) null);
        this.isTrackingActive = true;
    }

    private final void D() {
        if (!Intrinsics.areEqual(this.reportingModel.getTag(), LoadingAdapter.UNTRACKED_LOADER_TAG)) {
            r.p(getTimeTracker(), "VistaRadialLoader_" + this.reportingModel.getTag(), false, (Integer) null, 6, (Object) null);
        }
        this.isTrackingActive = false;
    }

    @Named("ioDispatcher")
    public static /* synthetic */ void getIoDispatcher$annotations() {
    }

    private final p0 getOrCreateScope() {
        p0 p0Var = this.scope;
        if (p0Var != null) {
            return p0Var;
        }
        p0 p0VarA = q0.a(getIoDispatcher().plus(b3.b((f2) null, 1, (Object) null)));
        this.scope = p0VarA;
        return p0VarA;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void k(r80.f labelPosition) throws NoWhenBranchMatchedException {
        int i;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this);
        int i2 = b.$EnumSwitchMapping$0[this.model.getAnimationType().ordinal()];
        if (i2 == 1) {
            i = g.vista_radial_loader_lottie;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = g.vista_radial_loader_gif;
        }
        int i3 = b.$EnumSwitchMapping$1[labelPosition.ordinal()];
        if (i3 == 1) {
            cVar.n(g.vista_radial_loader_lottie, 6);
            cVar.n(g.vista_radial_loader_lottie, 7);
            cVar.s(g.vista_radial_loader_lottie, 6, 0, 6);
            cVar.s(g.vista_radial_loader_lottie, 7, 0, 7);
            cVar.n(g.vista_radial_loader_gif, 6);
            cVar.n(g.vista_radial_loader_gif, 7);
            cVar.s(g.vista_radial_loader_gif, 6, 0, 6);
            cVar.s(g.vista_radial_loader_gif, 7, 0, 7);
            cVar.n(g.vista_radial_loader_label, 6);
            cVar.n(g.vista_radial_loader_label, 3);
            cVar.n(g.vista_radial_loader_label, 7);
            cVar.n(g.vista_radial_loader_label, 4);
            cVar.t(g.vista_radial_loader_label, 3, i, 4, s(8));
            cVar.s(g.vista_radial_loader_label, 6, 0, 6);
            cVar.s(g.vista_radial_loader_label, 7, 0, 7);
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            cVar.n(g.vista_radial_loader_lottie, 6);
            cVar.n(g.vista_radial_loader_lottie, 7);
            cVar.s(g.vista_radial_loader_lottie, 6, 0, 6);
            cVar.n(g.vista_radial_loader_gif, 6);
            cVar.n(g.vista_radial_loader_gif, 7);
            cVar.s(g.vista_radial_loader_gif, 6, 0, 6);
            cVar.n(g.vista_radial_loader_label, 6);
            cVar.n(g.vista_radial_loader_label, 3);
            cVar.n(g.vista_radial_loader_label, 7);
            cVar.n(g.vista_radial_loader_label, 4);
            int i4 = i;
            cVar.t(g.vista_radial_loader_label, 6, i4, 7, s(8));
            cVar.s(g.vista_radial_loader_label, 3, i4, 3);
            cVar.s(g.vista_radial_loader_label, 4, i4, 4);
        }
        cVar.i(this);
    }

    private final void m(h size) {
        int iS = s(size.getSizeDp());
        float textSizeSp = size.getTextSizeSp();
        LottieAnimationView lottieAnimationView = this.lottieView;
        ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
        layoutParams.width = iS;
        layoutParams.height = iS;
        lottieAnimationView.setLayoutParams(layoutParams);
        ImageView imageView = this.gifImageView;
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        layoutParams2.width = iS;
        layoutParams2.height = iS;
        imageView.setLayoutParams(layoutParams2);
        this.labelView.setTextSize(textSizeSp);
    }

    private final void n(VistaRadialLoaderTextModel textModel) {
        if (textModel == null) {
            this.labelView.setVisibility(8);
            return;
        }
        if (StringsKt.isBlank(textModel.getText())) {
            this.labelView.setText("");
            this.labelView.setVisibility(8);
            return;
        }
        this.labelView.setText(textModel.getText());
        this.labelView.setContentDescription(textModel.a());
        Integer textColor = textModel.getTextColor();
        if (textColor != null) {
            this.labelView.setTextColor(textColor.intValue());
        }
        this.labelView.setVisibility(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void r(VistaRadialLoader vistaRadialLoader, VistaRadialLoaderModel gVar, LoaderReportModel loaderReportModel, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            gVar = null;
        }
        if ((i & 2) != 0) {
            loaderReportModel = null;
        }
        vistaRadialLoader.q(gVar, loaderReportModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int s(int dp) {
        return (int) (dp * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void t() {
        try {
            Object applicationContext = getContext().getApplicationContext();
            if (!(applicationContext instanceof p)) {
                throw new IllegalStateException("Application must implement SupportComponentProvider");
            }
            ((p) applicationContext).o().e(this);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void v(String assetPath) {
        try {
            Intrinsics.checkNotNull(com.bumptech.glide.b.t(getContext()).d().V0("file:///android_asset/" + assetPath).Q0(new c(assetPath)).O0(this.gifImageView));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void w(VistaRadialLoaderModel model) throws NoWhenBranchMatchedException {
        int i = b.$EnumSwitchMapping$0[model.getAnimationType().ordinal()];
        if (i == 1) {
            x(model.getAsset());
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.lottieView.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x(final String assetPath) {
        try {
            v.p(getContext(), assetPath).d(new b0() { // from class: r80.b
                public final void onResult(Object obj) {
                    VistaRadialLoader.y(this.a, (ud.j) obj);
                }
            }).c(new b0() { // from class: r80.c
                public final void onResult(Object obj) {
                    VistaRadialLoader.z(assetPath, (Throwable) obj);
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(VistaRadialLoader vistaRadialLoader, j jVar) {
        vistaRadialLoader.lottieView.setComposition(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("Failed to load Lottie animation from asset: ");
        sb.append(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void B() throws NoWhenBranchMatchedException {
        if (this.isAnimating) {
            return;
        }
        this.isAnimating = true;
        if (this.isWindowVisible) {
            C();
        }
        VistaRadialLoaderModel gVar = this.model;
        kotlinx.coroutines.i.d(getOrCreateScope(), (CoroutineContext) null, (r0) null, new e(gVar, null), 3, (Object) null);
        int i = b.$EnumSwitchMapping$0[gVar.getAnimationType().ordinal()];
        if (i == 1) {
            this.lottieView.setVisibility(0);
            this.gifImageView.setVisibility(8);
            this.lottieView.t();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.lottieView.setVisibility(8);
            this.gifImageView.setVisibility(0);
            v("loading_spinner.gif");
        }
        this.labelView.setVisibility(gVar.getTextModel() == null ? 8 : 0);
    }

    public final l0 getIoDispatcher() {
        l0 l0Var = this.ioDispatcher;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        return null;
    }

    public final r getTimeTracker() {
        r rVar = this.timeTracker;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeTracker");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() throws NoWhenBranchMatchedException {
        super/*android.view.View*/.onDetachedFromWindow();
        stop();
        p0 p0Var = this.scope;
        if (p0Var != null) {
            q0.f(p0Var, (CancellationException) null, 1, (Object) null);
        }
        this.scope = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onWindowVisibilityChanged(int visibility) {
        super/*android.view.View*/.onWindowVisibilityChanged(visibility);
        if (visibility != 0) {
            this.isWindowVisible = false;
            if (this.isTrackingActive) {
                D();
                return;
            }
            return;
        }
        this.isWindowVisible = true;
        if (!this.isAnimating || this.isTrackingActive) {
            return;
        }
        C();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void q(VistaRadialLoaderModel loaderModel, LoaderReportModel loaderReportingModel) throws NoWhenBranchMatchedException {
        if (this.isAnimating) {
            r80.e.a();
            return;
        }
        if (loaderModel != null) {
            this.model = loaderModel;
        }
        if (loaderReportingModel != null) {
            this.reportingModel = loaderReportingModel;
        }
        m(this.model.getSize());
        k(this.model.getLabelPosition());
        n(this.model.getTextModel());
        w(this.model);
    }

    public final void setIoDispatcher(l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "<set-?>");
        this.ioDispatcher = l0Var;
    }

    public final void setTimeTracker(r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<set-?>");
        this.timeTracker = rVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void stop() throws NoWhenBranchMatchedException {
        if (this.isAnimating) {
            this.isAnimating = false;
            this.resolvedClassName = null;
            if (this.isTrackingActive) {
                D();
            }
            VistaRadialLoaderModel gVar = this.model;
            int i = b.$EnumSwitchMapping$0[gVar.getAnimationType().ordinal()];
            if (i == 1) {
                this.lottieView.k();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                com.bumptech.glide.b.t(getContext()).e(this.gifImageView);
                this.gifImageView.setImageDrawable(null);
            }
            kotlinx.coroutines.i.d(getOrCreateScope(), (CoroutineContext) null, (r0) null, new f(gVar, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsAnimating() {
        return this.isAnimating;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public VistaRadialLoader(Context context, AttributeSet attributeSet, int i) throws NoWhenBranchMatchedException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.model = new VistaRadialLoaderModel(null, null, null, null, null, null, null, 127, null);
        this.reportingModel = new LoaderReportModel(LoadingAdapter.UNTRACKED_LOADER_TAG, "VistaRadialLoader", null, null, null, 28, null);
        this.isWindowVisible = true;
        t();
        LayoutInflater.from(context).inflate(j70.i.vista_radial_loader, (ViewGroup) this, true);
        LottieAnimationView lottieAnimationViewFindViewById = findViewById(g.vista_radial_loader_lottie);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.lottieView = lottieAnimationViewFindViewById;
        View viewFindViewById = findViewById(g.vista_radial_loader_gif);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.gifImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(g.vista_radial_loader_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.labelView = (TextView) viewFindViewById2;
        A();
        q(this.model, this.reportingModel);
    }

    public /* synthetic */ VistaRadialLoader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
