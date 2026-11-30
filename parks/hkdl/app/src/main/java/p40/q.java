package p40;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.service.business.APIConstants;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 X2\u00020\u0001:\u0003YZ[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0003R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010H\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006\\"}, d2 = {"Lp40/q;", "Li40/b;", "<init>", "()V", "", "button1Text", "button2Text", "", "I2", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lp40/u1;", "prePlanningFragment", "K2", "(Lp40/u1;)V", "w2", "onDetach", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Landroid/animation/ValueAnimator;", "fadeInAnimator", "Landroid/animation/ValueAnimator;", "Lb50/u;", "binding$delegate", "Ly40/d;", "D2", "()Lb50/u;", "binding", "Lp40/q$c;", "type", "Lp40/q$c;", "F2", "()Lp40/q$c;", "J2", "(Lp40/q$c;)V", "Li50/c;", "conflictType", "Li50/c;", "getConflictType", "()Li50/c;", "setConflictType", "(Li50/c;)V", "Lp40/q$b;", "errorListener", "Lp40/q$b;", "Ll40/g;", "loadErrorAnalytics", "Ll40/g;", "E2", "()Ll40/g;", "setLoadErrorAnalytics", "(Ll40/g;)V", "Companion", "c", "b", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ErrorFragment\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,210:1\n32#2,8:211\n*S KotlinDebug\n*F\n+ 1 ErrorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ErrorFragment\n*L\n140#1:211,8\n*E\n"})
public class q extends i40.b {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, e.INSTANCE);
    private i50.c conflictType;
    private b errorListener;
    private ValueAnimator fadeInAnimator;

    @Inject
    public com.disney.wdpro.commons.x time;
    public c type;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(q.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentUnavailableBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: p40.q$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lp40/q$a;", "", "<init>", "()V", "", "title", APIConstants.JsonKeys.DESCRIPTION, "cta1text", "cta2text", "Lp40/q$c;", "type", "Li50/c;", "conflictType", "Lp40/q;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp40/q$c;Li50/c;)Lp40/q;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a(String title, String description, String cta1text, String cta2text, c type, i50.c conflictType) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, APIConstants.JsonKeys.DESCRIPTION);
            Intrinsics.checkNotNullParameter(cta1text, "cta1text");
            Intrinsics.checkNotNullParameter(type, "type");
            q qVar = new q();
            Bundle bundle = new Bundle();
            bundle.putString("error_title", title);
            bundle.putString("error_description", description);
            bundle.putString("error_cta_1_text", cta1text);
            bundle.putString("error_cta_2_text", cta2text);
            bundle.putSerializable("error_type", type);
            bundle.putSerializable("error_conflict_type", conflictType);
            qVar.setArguments(bundle);
            return qVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lp40/q$b;", "", "Lp40/q;", "errorFragment", "", "c2", "(Lp40/q;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void c2(q errorFragment);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lp40/q$c;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "VQ", "VQ_V3", "VQnoRetry", "Itinerary", "Conflict", "PriorityExperiences", "DateAndPark", "GetLinkedGuests", "PriorityExperiencesSelection", "BuildItinerary", "BuildRecommendations", "EA", "EAFlex", "GeniePlus", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum c implements Serializable {
        VQ,
        VQ_V3,
        VQnoRetry,
        Itinerary,
        Conflict,
        PriorityExperiences,
        DateAndPark,
        GetLinkedGuests,
        PriorityExperiencesSelection,
        BuildItinerary,
        BuildRecommendations,
        EA,
        EAFlex,
        GeniePlus;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[i50.c.values().length];
            try {
                iArr[i50.c.NO_TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i50.c.NO_PARK_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<View, b50.u> {
        public static final e INSTANCE = new e();

        e() {
            super(1, b50.u.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentUnavailableBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.u invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.u.a(view);
        }
    }

    private final b50.u D2() {
        return (b50.u) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(q qVar, long j, View view) {
        i50.c cVar = qVar.conflictType;
        int i = cVar == null ? -1 : d.$EnumSwitchMapping$0[cVar.ordinal()];
        if (i == 1) {
            qVar.E2();
            throw null;
        }
        if (i != 2) {
            qVar.E2();
            throw null;
        }
        qVar.E2();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H2(q qVar, long j, View view) {
        i50.c cVar = qVar.conflictType;
        if ((cVar == null ? -1 : d.$EnumSwitchMapping$0[cVar.ordinal()]) == 1) {
            qVar.E2();
            throw null;
        }
        qVar.E2();
        throw null;
    }

    private final void I2(String button1Text, String button2Text) {
        D2().ctaButton1.setText(button1Text);
        if (button2Text == null) {
            D2().ctaButton2.setVisibility(8);
        } else {
            D2().ctaButton2.setVisibility(0);
            D2().ctaButton2.setText(button2Text);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L2(q qVar, u1 u1Var, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "anim");
        View view = qVar.getView();
        if (view != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        u1Var.g3(((Float) animatedValue2).floatValue());
    }

    public final l40.g E2() {
        Intrinsics.throwUninitializedPropertyAccessException("loadErrorAnalytics");
        return null;
    }

    public final c F2() {
        c cVar = this.type;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("type");
        return null;
    }

    public final void J2(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.type = cVar;
    }

    public final void K2(final u1 prePlanningFragment) {
        Intrinsics.checkNotNullParameter(prePlanningFragment, "prePlanningFragment");
        if (isVisible()) {
            return;
        }
        FragmentManager childFragmentManager = prePlanningFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.m0 m0VarR = childFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction()");
        m0VarR.v(b40.f.problem_fragment_container, this);
        m0VarR.l();
        View view = getView();
        if (view != null) {
            view.setAlpha(0.0f);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.fadeInAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p40.p
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    q.L2(this.a, prePlanningFragment, valueAnimator);
                }
            });
        }
        ValueAnimator valueAnimator = this.fadeInAnimator;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator2 = this.fadeInAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(400L);
        }
        ValueAnimator valueAnimator3 = this.fadeInAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // i40.b
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        b parentFragment = getParentFragment();
        this.errorListener = parentFragment instanceof b ? parentFragment : null;
    }

    public void onCreate(Bundle savedInstanceState) {
        Serializable serializable;
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (serializable = arguments.getSerializable("error_type")) != null) {
            J2((c) serializable);
        }
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("error_conflict_type") : null;
        if (serializable2 != null) {
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.ConflictType");
            this.conflictType = (i50.c) serializable2;
        } else {
            this.conflictType = i50.c.LOAD_ERROR;
        }
        this.viewModel = (z40.a) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(z40.a.class);
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(b40.h.fragment_unavailable, container, false);
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.errorListener = null;
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        androidx.lifecycle.r0<Long> r0VarY1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String string2 = arguments != null ? arguments.getString("error_title", "") : null;
        Bundle arguments2 = getArguments();
        String string3 = arguments2 != null ? arguments2.getString("error_description", "") : null;
        com.disney.wdpro.commons.x time = getTime();
        z40.a aVar = this.viewModel;
        final long jD = s9.b.d(time, (aVar == null || (r0VarY1 = aVar.y1()) == null) ? null : (Long) r0VarY1.getValue());
        D2().unavailableTitle.setText(string2);
        D2().unavailableDescription.setText(string3);
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString("error_cta_1_text", "")) != null) {
            Bundle arguments4 = getArguments();
            I2(string, arguments4 != null ? arguments4.getString("error_cta_2_text", null) : null);
        }
        D2().ctaButton1.setOnClickListener(new View.OnClickListener() { // from class: p40.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                q.G2(this.a, jD, view2);
            }
        });
        D2().ctaButton2.setOnClickListener(new View.OnClickListener() { // from class: p40.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                q.H2(this.a, jD, view2);
            }
        });
        E2();
        Intrinsics.checkNotNullExpressionValue(getClass().getSimpleName(), "getSimpleName(...)");
        String.valueOf(this.conflictType);
        throw null;
    }

    @Override // i40.b
    public void w2() {
        b bVar;
        if (isHidden() || (bVar = this.errorListener) == null) {
            return;
        }
        bVar.c2(this);
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
