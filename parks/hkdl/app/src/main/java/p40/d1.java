package p40;

import android.animation.Animator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\bJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0003J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u0003J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0003J\r\u0010'\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0003R$\u0010+\u001a\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010H\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010D\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\bR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lp40/d1;", "Li40/b;", "<init>", "()V", "", "currentPosition", "", "J2", "(I)V", "Q2", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "totalSteps", "R2", "(II)V", "index", "N2", "L2", "Lb60/l;", "stateChangeListener", "M2", "(Lb60/l;)V", "E2", "P2", "I2", "Ljava/util/ArrayList;", "Lb60/k;", "Lkotlin/collections/ArrayList;", "starAnims", "Ljava/util/ArrayList;", "Lb50/c0;", "binding$delegate", "Ly40/d;", "getBinding", "()Lb50/c0;", "binding", "Lb50/e0;", "progressStarbarBinding$delegate", "H2", "()Lb50/e0;", "progressStarbarBinding", "Lb50/b0;", "progressStarBinding$delegate", "G2", "()Lb50/b0;", "progressStarBinding", "Lcom/airbnb/lottie/LottieAnimationView;", "progressStar", "Lcom/airbnb/lottie/LottieAnimationView;", "Lb60/m;", "starLoader", "Lb60/m;", "currentPositionIndex", "I", "Lf4/f;", "progressAnimatorSet", "Lf4/f;", "numProgStars", "F2", "()I", "setNumProgStars", "Lm40/c;", "entryPoint", "Lm40/c;", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d1 extends i40.b {
    private int currentPositionIndex;
    private m40.c entryPoint;
    private f4.f progressAnimatorSet;
    private LottieAnimationView progressStar;
    private b60.m starLoader;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(d1.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/LottieTransitionAnimationsFragmentBinding;", 0)), Reflection.property1(new PropertyReference1Impl(d1.class, "progressStarbarBinding", "getProgressStarbarBinding()Lcom/disney/wdpro/recommender/databinding/ProgressStarbarBinding;", 0)), Reflection.property1(new PropertyReference1Impl(d1.class, "progressStarBinding", "getProgressStarBinding()Lcom/disney/wdpro/recommender/databinding/LottieProgressStarBinding;", 0))};
    public static final int $stable = 8;
    private final ArrayList<b60.k> starAnims = new ArrayList<>();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);

    /* JADX INFO: renamed from: progressStarbarBinding$delegate, reason: from kotlin metadata */
    private final s9.d progressStarbarBinding = C0145e.a(this, d.INSTANCE);

    /* JADX INFO: renamed from: progressStarBinding$delegate, reason: from kotlin metadata */
    private final s9.d progressStarBinding = C0145e.a(this, c.INSTANCE);
    private int numProgStars = 5;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.c0> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.c0.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/LottieTransitionAnimationsFragmentBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.c0 invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.c0.a(view);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function1<View, b50.b0> {
        public static final c INSTANCE = new c();

        c() {
            super(1, b50.b0.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/LottieProgressStarBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.b0 invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.b0.a(view);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<View, b50.e0> {
        public static final d INSTANCE = new d();

        d() {
            super(1, b50.e0.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ProgressStarbarBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.e0 invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.e0.a(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"p40/d1$e", "Lf4/e;", "Lf4/d;", "animation", "", "b", "(Lf4/d;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends f4.e {
        final /* synthetic */ int $index;
        final /* synthetic */ b60.k $star;
        final /* synthetic */ d1 this$0;

        e(int i, d1 d1Var, b60.k kVar) {
            this.$index = i;
            this.this$0 = d1Var;
            this.$star = kVar;
        }

        public void b(f4.d animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.b(animation);
            if (this.$index == this.this$0.getNumProgStars() && this.this$0.getView() != null && this.this$0.isAdded()) {
                b60.k kVar = this.$star;
                if (kVar != null) {
                    kVar.g();
                }
                this.this$0.H2().acrossProgressBarBackground.setVisibility(0);
            }
            this.this$0.progressAnimatorSet = null;
        }
    }

    private final b50.b0 G2() {
        return (b50.b0) this.progressStarBinding.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b50.e0 H2() {
        return (b50.e0) this.progressStarbarBinding.getValue(this, $$delegatedProperties[1]);
    }

    private final void J2(int currentPosition) {
        this.currentPositionIndex = currentPosition;
        b60.m mVar = this.starLoader;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("starLoader");
            mVar = null;
        }
        mVar.b();
        b60.k kVar = (b60.k) CollectionsKt.firstOrNull(this.starAnims);
        if (currentPosition == 0) {
            if (kVar != null) {
                kVar.a(new Function2() { // from class: p40.c1
                    public final Object invoke(Object obj, Object obj2) {
                        return Boolean.valueOf(d1.K2((b60.h.a) obj, (Animator) obj2));
                    }
                });
            }
            if (kVar != null) {
                kVar.h();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K2(b60.h.a aVar, Animator animator) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        return aVar == b60.h.a.End;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(f4.w wVar, MotionLayout motionLayout, f4.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        Object objI = wVar.I();
        Intrinsics.checkNotNull(objI, "null cannot be cast to non-null type kotlin.Float");
        motionLayout.setProgress(((Float) objI).floatValue());
    }

    private final void Q2() {
        MapsKt.mapOf(new Pair[]{TuplesKt.to("current", Integer.valueOf(this.currentPositionIndex + 1)), TuplesKt.to("total", Integer.valueOf(this.numProgStars))});
        MotionLayout motionLayout = H2().innerContainer;
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public final void E2() {
    }

    /* JADX INFO: renamed from: F2, reason: from getter */
    public final int getNumProgStars() {
        return this.numProgStars;
    }

    public final void I2() {
    }

    public final void L2() {
    }

    public final void M2(b60.l stateChangeListener) {
        Intrinsics.checkNotNullParameter(stateChangeListener, "stateChangeListener");
    }

    public final void N2(int index) {
        final MotionLayout motionLayout = H2().innerContainer;
        Intrinsics.checkNotNullExpressionValue(motionLayout, "innerContainer");
        int i = this.numProgStars;
        final f4.w wVarS = f4.w.S(new float[]{this.currentPositionIndex / i, index / i});
        Intrinsics.checkNotNullExpressionValue(wVarS, "ofFloat(...)");
        wVarS.d(new f4.d.b() { // from class: p40.b1
            public final void a(f4.d dVar) {
                d1.O2(wVarS, motionLayout, dVar);
            }
        });
        f4.f fVar = new f4.f();
        fVar.S(wVarS);
        fVar.Z(500L);
        b60.k kVar = (b60.k) CollectionsKt.firstOrNull(this.starAnims);
        this.progressAnimatorSet = fVar;
        fVar.c(new e(index, this, kVar));
        fVar.x();
        this.currentPositionIndex = index;
        Q2();
    }

    public final void P2() {
    }

    public final void R2(int totalSteps, int currentPosition) {
        this.numProgStars = totalSteps;
        J2(currentPosition);
        N2(currentPosition);
        Q2();
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        b60.k.INSTANCE.a(0);
        View viewInflate = inflater.inflate(b40.h.lottie_transition_animations_fragment, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            m40.c cVar = m40.c.Onboarding_DayOf_NotOnboarded;
            String string = arguments.getString("entryPoint", cVar.toString());
            if (string == null) {
                string = cVar.toString();
            }
            this.entryPoint = m40.c.valueOf(string);
        }
        return viewInflate;
    }

    public void onDestroyView() {
        f4.f fVar = this.progressAnimatorSet;
        if (fVar != null) {
            fVar.p();
        }
        f4.f fVar2 = this.progressAnimatorSet;
        if (fVar2 != null) {
            fVar2.cancel();
        }
        this.progressAnimatorSet = null;
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LottieAnimationView lottieAnimationView = G2().lottieProgressStar;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "lottieProgressStar");
        this.progressStar = lottieAnimationView;
        this.starLoader = new b60.m();
        Intrinsics.checkNotNull(getActivity(), "null cannot be cast to non-null type android.content.Context");
        v2();
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
