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
import be.b0;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.facility.flex.c0;
import com.disney.wdpro.support.views.loading.LoadingView;
import h70.p;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zg.q;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 ]2\u00020\u0001:\u0001^B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u0012J\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010\u0012J\u0019\u0010+\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b+\u0010\u001aJ\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000e2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u000eH\u0002¢\u0006\u0004\b4\u0010\u0012J\u000f\u00105\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u0010\u0012J\u000f\u00106\u001a\u00020\u000eH\u0002¢\u0006\u0004\b6\u0010\u0012J\u0017\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R(\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bB\u0010C\u0012\u0004\bH\u0010\u0012\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010,\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010RR\u0016\u0010S\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010VR\u0016\u0010X\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006_"}, d2 = {"Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/support/radial_spinner/g;", "loaderModel", "Lcom/disney/wdpro/support/radial_spinner/a;", "loaderReportingModel", "", "i", "(Lcom/disney/wdpro/support/radial_spinner/g;Lcom/disney/wdpro/support/radial_spinner/a;)V", "u", "()V", "stop", "", "m", "()Z", "Lcom/disney/wdpro/support/radial_spinner/i;", "textModel", "x", "(Lcom/disney/wdpro/support/radial_spinner/i;)V", "visibility", "onWindowVisibilityChanged", "(I)V", "onDetachedFromWindow", "Lkotlinx/coroutines/p0;", "getOrCreateScope", "()Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/radial_spinner/h;", "size", "g", "(Lcom/disney/wdpro/support/radial_spinner/h;)V", "Lcom/disney/wdpro/support/radial_spinner/f;", "labelPosition", "f", "(Lcom/disney/wdpro/support/radial_spinner/f;)V", "l", "h", "model", "p", "(Lcom/disney/wdpro/support/radial_spinner/g;)V", "", "assetPath", "q", "(Ljava/lang/String;)V", "o", "t", "v", "w", "dp", "k", "(I)I", "Lcom/disney/wdpro/analytics/t;", "timeTracker", "Lcom/disney/wdpro/analytics/t;", "getTimeTracker", "()Lcom/disney/wdpro/analytics/t;", "setTimeTracker", "(Lcom/disney/wdpro/analytics/t;)V", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lkotlinx/coroutines/l0;", "getIoDispatcher", "()Lkotlinx/coroutines/l0;", "setIoDispatcher", "(Lkotlinx/coroutines/l0;)V", "getIoDispatcher$annotations", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/widget/ImageView;", "gifImageView", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "labelView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/radial_spinner/g;", "reportingModel", "Lcom/disney/wdpro/support/radial_spinner/a;", "isAnimating", "Z", "isWindowVisible", "isTrackingActive", "resolvedClassName", "Ljava/lang/String;", "scope", "Lkotlinx/coroutines/p0;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVistaRadialLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaRadialLoader.kt\ncom/disney/wdpro/support/radial_spinner/VistaRadialLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,626:1\n1#2:627\n*E\n"})
public final class VistaRadialLoader extends ConstraintLayout {
    private static final int LABEL_MARGIN_DP = 8;

    @NotNull
    public static final String LOG_TAG = "VistaRadialLoader";

    @NotNull
    private static final String VISTA_LOADER_DEFAULT_TAG = "DefaultTag";

    @NotNull
    private static final String VISTA_LOADER_TAG_PREFIX = "VistaRadialLoader_";

    @NotNull
    private final ImageView gifImageView;

    @Inject
    public l0 ioDispatcher;
    private volatile boolean isAnimating;
    private volatile boolean isTrackingActive;
    private volatile boolean isWindowVisible;

    @NotNull
    private final TextView labelView;

    @NotNull
    private final LottieAnimationView lottieView;

    @NotNull
    private VistaRadialLoaderModel model;

    @NotNull
    private LoaderReportModel reportingModel;

    @Nullable
    private volatile String resolvedClassName;

    @Nullable
    private p0 scope;

    @Inject
    public t timeTracker;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[com.disney.wdpro.support.radial_spinner.d.values().length];
            try {
                iArr[com.disney.wdpro.support.radial_spinner.d.LOTTIE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.support.radial_spinner.d.GIF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.disney.wdpro.support.radial_spinner.f.values().length];
            try {
                iArr2[com.disney.wdpro.support.radial_spinner.f.STACKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[com.disney.wdpro.support.radial_spinner.f.INLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/disney/wdpro/support/radial_spinner/VistaRadialLoader$c", "Lcom/bumptech/glide/request/h;", "Lkh/c;", "Lzg/q;", "e", "", "model", "Lph/j;", "target", "", "isFirstResource", "onLoadFailed", "(Lzg/q;Ljava/lang/Object;Lph/j;Z)Z", "resource", "Lxg/a;", "dataSource", "a", "(Lkh/c;Ljava/lang/Object;Lph/j;Lxg/a;Z)Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements com.bumptech.glide.request.h<kh.c> {
        final /* synthetic */ String $assetPath;

        c(String str) {
            this.$assetPath = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(kh.c resource, Object model, ph.j<kh.c> target, xg.a dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            resource.o(-1);
            return false;
        }

        public boolean onLoadFailed(q e, Object model, ph.j<kh.c> target, boolean isFirstResource) {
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
        e(VistaRadialLoaderModel vistaRadialLoaderModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$currentModel = vistaRadialLoaderModel;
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
        f(VistaRadialLoaderModel vistaRadialLoaderModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$currentModel = vistaRadialLoaderModel;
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
    public VistaRadialLoader(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void f(com.disney.wdpro.support.radial_spinner.f labelPosition) throws NoWhenBranchMatchedException {
        int i;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this);
        int i2 = b.$EnumSwitchMapping$0[this.model.getAnimationType().ordinal()];
        if (i2 == 1) {
            i = h70.g.vista_radial_loader_lottie;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = h70.g.vista_radial_loader_gif;
        }
        int i3 = b.$EnumSwitchMapping$1[labelPosition.ordinal()];
        if (i3 == 1) {
            cVar.n(h70.g.vista_radial_loader_lottie, 6);
            cVar.n(h70.g.vista_radial_loader_lottie, 7);
            cVar.s(h70.g.vista_radial_loader_lottie, 6, 0, 6);
            cVar.s(h70.g.vista_radial_loader_lottie, 7, 0, 7);
            cVar.n(h70.g.vista_radial_loader_gif, 6);
            cVar.n(h70.g.vista_radial_loader_gif, 7);
            cVar.s(h70.g.vista_radial_loader_gif, 6, 0, 6);
            cVar.s(h70.g.vista_radial_loader_gif, 7, 0, 7);
            cVar.n(h70.g.vista_radial_loader_label, 6);
            cVar.n(h70.g.vista_radial_loader_label, 3);
            cVar.n(h70.g.vista_radial_loader_label, 7);
            cVar.n(h70.g.vista_radial_loader_label, 4);
            cVar.t(h70.g.vista_radial_loader_label, 3, i, 4, k(8));
            cVar.s(h70.g.vista_radial_loader_label, 6, 0, 6);
            cVar.s(h70.g.vista_radial_loader_label, 7, 0, 7);
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            cVar.n(h70.g.vista_radial_loader_lottie, 6);
            cVar.n(h70.g.vista_radial_loader_lottie, 7);
            cVar.s(h70.g.vista_radial_loader_lottie, 6, 0, 6);
            cVar.n(h70.g.vista_radial_loader_gif, 6);
            cVar.n(h70.g.vista_radial_loader_gif, 7);
            cVar.s(h70.g.vista_radial_loader_gif, 6, 0, 6);
            cVar.n(h70.g.vista_radial_loader_label, 6);
            cVar.n(h70.g.vista_radial_loader_label, 3);
            cVar.n(h70.g.vista_radial_loader_label, 7);
            cVar.n(h70.g.vista_radial_loader_label, 4);
            int i4 = i;
            cVar.t(h70.g.vista_radial_loader_label, 6, i4, 7, k(8));
            cVar.s(h70.g.vista_radial_loader_label, 3, i4, 3);
            cVar.s(h70.g.vista_radial_loader_label, 4, i4, 4);
        }
        cVar.i(this);
    }

    private final void g(h size) {
        int iK = k(size.getSizeDp());
        float textSizeSp = size.getTextSizeSp();
        LottieAnimationView lottieAnimationView = this.lottieView;
        ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
        layoutParams.width = iK;
        layoutParams.height = iK;
        lottieAnimationView.setLayoutParams(layoutParams);
        ImageView imageView = this.gifImageView;
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        layoutParams2.width = iK;
        layoutParams2.height = iK;
        imageView.setLayoutParams(layoutParams2);
        this.labelView.setTextSize(textSizeSp);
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

    private final void h(VistaRadialLoaderTextModel textModel) {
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
    public static /* synthetic */ void j(VistaRadialLoader vistaRadialLoader, VistaRadialLoaderModel vistaRadialLoaderModel, LoaderReportModel loaderReportModel, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            vistaRadialLoaderModel = null;
        }
        if ((i & 2) != 0) {
            loaderReportModel = null;
        }
        vistaRadialLoader.i(vistaRadialLoaderModel, loaderReportModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int k(int dp) {
        return (int) (dp * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void l() {
        try {
            Object applicationContext = getContext().getApplicationContext();
            if (!(applicationContext instanceof p)) {
                throw new IllegalStateException("Application must implement SupportComponentProvider");
            }
            ((p) applicationContext).q().g(this);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o(String assetPath) {
        try {
            Intrinsics.checkNotNull(com.bumptech.glide.b.t(getContext()).d().K0("file:///android_asset/" + assetPath).F0(new c(assetPath)).D0(this.gifImageView));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void p(VistaRadialLoaderModel model) throws NoWhenBranchMatchedException {
        int i = b.$EnumSwitchMapping$0[model.getAnimationType().ordinal()];
        if (i == 1) {
            q(model.getAsset());
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.lottieView.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void q(final String assetPath) {
        try {
            v.p(getContext(), assetPath).d(new b0() { // from class: com.disney.wdpro.support.radial_spinner.b
                public final void onResult(Object obj) {
                    VistaRadialLoader.r(this.a, (be.j) obj);
                }
            }).c(new b0() { // from class: com.disney.wdpro.support.radial_spinner.c
                public final void onResult(Object obj) {
                    VistaRadialLoader.s(assetPath, (Throwable) obj);
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(VistaRadialLoader vistaRadialLoader, be.j jVar) {
        vistaRadialLoader.lottieView.setComposition(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("Failed to load Lottie animation from asset: ");
        sb.append(str);
    }

    private final void t() {
        this.lottieView.i(new d());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void v() {
        LoaderReportModel loaderReportModel = this.reportingModel;
        if (Intrinsics.areEqual(loaderReportModel.getTag(), VISTA_LOADER_DEFAULT_TAG)) {
            return;
        }
        if (this.resolvedClassName == null) {
            String className = loaderReportModel.getClassName();
            if (className == null) {
                className = c0.b(null, getContext(), LOG_TAG, LoadingView.DEFAULT_TRACKING_TAG);
            } else {
                if (StringsKt.isBlank(className)) {
                    className = null;
                }
                if (className == null) {
                    className = c0.b(null, getContext(), LOG_TAG, LoadingView.DEFAULT_TRACKING_TAG);
                }
            }
            this.resolvedClassName = className;
        }
        t timeTracker = getTimeTracker();
        String str = VISTA_LOADER_TAG_PREFIX + loaderReportModel.getTag();
        String str2 = this.resolvedClassName;
        Intrinsics.checkNotNull(str2);
        t.o(timeTracker, str, str2, loaderReportModel.getTeamName(), loaderReportModel.getSpinnerType(), loaderReportModel.a(), false, (Integer) null, 96, (Object) null);
        this.isTrackingActive = true;
    }

    private final void w() {
        if (!Intrinsics.areEqual(this.reportingModel.getTag(), VISTA_LOADER_DEFAULT_TAG)) {
            t.r(getTimeTracker(), VISTA_LOADER_TAG_PREFIX + this.reportingModel.getTag(), false, (Integer) null, 6, (Object) null);
        }
        this.isTrackingActive = false;
    }

    @NotNull
    public final l0 getIoDispatcher() {
        l0 l0Var = this.ioDispatcher;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        return null;
    }

    @NotNull
    public final t getTimeTracker() {
        t tVar = this.timeTracker;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeTracker");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i(@Nullable VistaRadialLoaderModel loaderModel, @Nullable LoaderReportModel loaderReportingModel) throws NoWhenBranchMatchedException {
        if (this.isAnimating) {
            com.disney.wdpro.support.radial_spinner.e.a();
            return;
        }
        if (loaderModel != null) {
            this.model = loaderModel;
        }
        if (loaderReportingModel != null) {
            this.reportingModel = loaderReportingModel;
        }
        g(this.model.getSize());
        f(this.model.getLabelPosition());
        h(this.model.getTextModel());
        p(this.model);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsAnimating() {
        return this.isAnimating;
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
                w();
                return;
            }
            return;
        }
        this.isWindowVisible = true;
        if (!this.isAnimating || this.isTrackingActive) {
            return;
        }
        v();
    }

    public final void setIoDispatcher(@NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "<set-?>");
        this.ioDispatcher = l0Var;
    }

    public final void setTimeTracker(@NotNull t tVar) {
        Intrinsics.checkNotNullParameter(tVar, "<set-?>");
        this.timeTracker = tVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void stop() throws NoWhenBranchMatchedException {
        if (this.isAnimating) {
            this.isAnimating = false;
            this.resolvedClassName = null;
            if (this.isTrackingActive) {
                w();
            }
            VistaRadialLoaderModel vistaRadialLoaderModel = this.model;
            int i = b.$EnumSwitchMapping$0[vistaRadialLoaderModel.getAnimationType().ordinal()];
            if (i == 1) {
                this.lottieView.l();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                com.bumptech.glide.b.t(getContext()).e(this.gifImageView);
                this.gifImageView.setImageDrawable(null);
            }
            kotlinx.coroutines.i.d(getOrCreateScope(), (CoroutineContext) null, (r0) null, new f(vistaRadialLoaderModel, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void u() throws NoWhenBranchMatchedException {
        if (this.isAnimating) {
            return;
        }
        this.isAnimating = true;
        if (this.isWindowVisible) {
            v();
        }
        VistaRadialLoaderModel vistaRadialLoaderModel = this.model;
        kotlinx.coroutines.i.d(getOrCreateScope(), (CoroutineContext) null, (r0) null, new e(vistaRadialLoaderModel, null), 3, (Object) null);
        int i = b.$EnumSwitchMapping$0[vistaRadialLoaderModel.getAnimationType().ordinal()];
        if (i == 1) {
            this.lottieView.setVisibility(0);
            this.gifImageView.setVisibility(8);
            this.lottieView.u();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.lottieView.setVisibility(8);
            this.gifImageView.setVisibility(0);
            o(VistaRadialLoaderModel.DEFAULT_GIF_PATH);
        }
        this.labelView.setVisibility(vistaRadialLoaderModel.getTextModel() == null ? 8 : 0);
    }

    public final void x(@NotNull VistaRadialLoaderTextModel textModel) {
        Intrinsics.checkNotNullParameter(textModel, "textModel");
        h(textModel);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public VistaRadialLoader(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) throws NoWhenBranchMatchedException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.model = new VistaRadialLoaderModel(null, null, null, null, null, null, null, 127, null);
        this.reportingModel = new LoaderReportModel(VISTA_LOADER_DEFAULT_TAG, LOG_TAG, null, null, null, 28, null);
        this.isWindowVisible = true;
        l();
        LayoutInflater.from(context).inflate(h70.i.vista_radial_loader, (ViewGroup) this, true);
        LottieAnimationView lottieAnimationViewFindViewById = findViewById(h70.g.vista_radial_loader_lottie);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.lottieView = lottieAnimationViewFindViewById;
        View viewFindViewById = findViewById(h70.g.vista_radial_loader_gif);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.gifImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(h70.g.vista_radial_loader_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.labelView = (TextView) viewFindViewById2;
        t();
        i(this.model, this.reportingModel);
    }

    public /* synthetic */ VistaRadialLoader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
