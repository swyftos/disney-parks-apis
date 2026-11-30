package p40;

import a50.ValidatePreferencesAttempt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;
import r80.VistaRadialLoaderTextModel;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0002:\u0001QB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b'\u0010&J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010*R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010GR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lp40/b2;", "Li40/b;", "", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "", "handleContinue", "T2", "P2", "", "title", APIConstants.JsonKeys.DESCRIPTION, "", "isChecked", "", "H2", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/CharSequence;", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "selected", "S2", "(Z)V", "R2", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Ly40/a;", "dateTimeUtils", "Ly40/a;", "I2", "()Ly40/a;", "setDateTimeUtils", "(Ly40/a;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Lb50/s;", "binding$delegate", "Ly40/d;", "G2", "()Lb50/s;", "binding", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "inlineLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "parkName", "Ljava/lang/String;", "partyMakeup", "Ll40/d;", "guestPreferencesAnalytics", "Ll40/d;", "J2", "()Ll40/d;", "setGuestPreferencesAnalytics", "(Ll40/d;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreferencesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferencesFragment.kt\ncom/disney/wdpro/recommender/core/fragments/PreferencesFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,310:1\n1563#2:311\n1634#2,3:312\n295#2,2:315\n*S KotlinDebug\n*F\n+ 1 PreferencesFragment.kt\ncom/disney/wdpro/recommender/core/fragments/PreferencesFragment\n*L\n283#1:311\n283#1:312,3\n137#1:315,2\n*E\n"})
public final class b2 extends i40.b implements ErrorBannerFragment.d {

    @Inject
    public s9.a dateTimeUtils;
    private VistaRadialLoader inlineLoader;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(b2.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentPreferencesBinding;", 0))};
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private String parkName = "";
    private String partyMakeup = "";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.s> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.s.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentPreferencesBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.s invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.s.a(view);
        }
    }

    private final b50.s G2() {
        return (b50.s) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final CharSequence H2(String title, String description, boolean isChecked) {
        String str = isChecked ? "ON" : "OFF";
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        MapsKt.mapOf(TuplesKt.to("text", str));
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit K2(b2 b2Var) throws NoWhenBranchMatchedException {
        b2Var.G2().continueButton.setAlpha(0.0f);
        b2Var.G2().continueButton.setEnabled(false);
        b2Var.G2().spinnerAnimationView.setVisibility(0);
        ConstraintLayout constraintLayout = b2Var.inlineLoader;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader = b2Var.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.B();
        }
        TextView textView = b2Var.G2().continueLoaderText;
        b2Var.v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit L2(b2 b2Var) throws NoWhenBranchMatchedException {
        b2Var.G2().continueButton.setAlpha(0.0f);
        b2Var.G2().continueButton.setEnabled(false);
        b2Var.G2().spinnerAnimationView.setVisibility(0);
        ConstraintLayout constraintLayout = b2Var.inlineLoader;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader = b2Var.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.B();
        }
        TextView textView = b2Var.G2().continueLoaderText;
        b2Var.v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(b2 b2Var, View view) {
        b2Var.handleContinue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N2(b2 b2Var, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        b2Var.S2(z);
        b2Var.G2().heightContainerCardview.setContentDescription(b2Var.H2(b2Var.G2().preferencesHeightTitle.getText().toString(), b2Var.G2().preferencesHeightDescription.getText().toString(), z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(b2 b2Var, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        b2Var.R2(z);
        b2Var.G2().accessibilityContainerCardview.setContentDescription(b2Var.H2(b2Var.G2().preferencesAccessibilityTitle.getText().toString(), b2Var.G2().preferencesAccessibilityDescription.getText().toString(), z));
    }

    private final void P2() {
        androidx.lifecycle.m0<a50.e<ValidatePreferencesAttempt>> m0VarS0;
        z40.a aVar = this.viewModel;
        if (aVar == null || (m0VarS0 = aVar.S0()) == null) {
            return;
        }
        m0VarS0.observe(getViewLifecycleOwner(), new c2(new Function1() { // from class: p40.a2
            public final Object invoke(Object obj) {
                return b2.Q2(this.a, (a50.e) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q2(b2 b2Var, a50.e eVar) {
        androidx.lifecycle.r0<Boolean> r0VarQ;
        androidx.lifecycle.r0<Boolean> r0VarX0;
        if (((ValidatePreferencesAttempt) eVar.b()).getError() != null) {
            u1 prePlanningFragment = b2Var.getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.hideLoader();
            }
            u1 prePlanningFragment2 = b2Var.getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                u1.J2(prePlanningFragment2, null, 1, null);
            }
            b2Var.G2().getRoot().setVisibility(4);
            return Unit.INSTANCE;
        }
        b2Var.G2().getRoot().setVisibility(0);
        b2Var.J2();
        z40.a aVar = b2Var.viewModel;
        if (aVar != null && (r0VarX0 = aVar.X0()) != null) {
        }
        z40.a aVar2 = b2Var.viewModel;
        if (aVar2 == null || (r0VarQ = aVar2.Q()) == null) {
            throw null;
        }
        throw null;
    }

    private final void T2() {
        z40.a aVar = this.viewModel;
        if (aVar == null || !aVar.Z0()) {
            Button button = G2().continueButton;
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        Button button2 = G2().continueButton;
        v2();
        x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    private final void handleContinue() {
        androidx.lifecycle.r0<Boolean> r0VarQ;
        androidx.lifecycle.r0<Boolean> r0VarX0;
        androidx.lifecycle.r0<Long> r0VarY1;
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment == null || !prePlanningFragment.W2()) {
            q2(new Function0() { // from class: p40.z1
                public final Object invoke() {
                    return b2.K2(this.a);
                }
            });
            try {
                s9.a aVarI2 = I2();
                z40.a aVar = this.viewModel;
                Long l = (aVar == null || (r0VarY1 = aVar.y1()) == null) ? null : (Long) r0VarY1.getValue();
                Intrinsics.checkNotNull(l);
                if (aVarI2.c(new Date(l.longValue()), I2().f()) <= 0) {
                    z40.a aVar2 = this.viewModel;
                    if (aVar2 != null) {
                        aVar2.s1(true);
                        return;
                    }
                    return;
                }
                J2();
                z40.a aVar3 = this.viewModel;
                if (aVar3 != null && (r0VarX0 = aVar3.X0()) != null) {
                }
                z40.a aVar4 = this.viewModel;
                if (aVar4 == null || (r0VarQ = aVar4.Q()) == null) {
                    throw null;
                }
                throw null;
            } catch (Exception unused) {
                z40.a aVar5 = this.viewModel;
                if (aVar5 != null) {
                    aVar5.s1(true);
                }
            }
        }
    }

    public final s9.a I2() {
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    public final l40.d J2() {
        Intrinsics.throwUninitializedPropertyAccessException("guestPreferencesAnalytics");
        return null;
    }

    public void R2(boolean selected) {
        androidx.lifecycle.r0<Boolean> r0VarQ;
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarQ = aVar.Q()) != null) {
            r0VarQ.setValue(Boolean.valueOf(selected));
        }
        if (selected) {
            J2();
            throw null;
        }
    }

    public void S2(boolean selected) {
        androidx.lifecycle.r0<Boolean> r0VarX0;
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarX0 = aVar.X0()) != null) {
            r0VarX0.setValue(Boolean.valueOf(selected));
        }
        if (selected) {
            J2();
            throw null;
        }
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (z40.a) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(z40.a.class);
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(b40.h.fragment_preferences, container, false);
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) {
        q2(new Function0() { // from class: p40.v1
            public final Object invoke() {
                return b2.L2(this.a);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        P2();
        G2().spinnerAnimationView.setVisibility(8);
        VistaRadialLoader vistaRadialLoader = G2().loader;
        this.inlineLoader = vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.q(new VistaRadialLoaderModel("genie_loader.json", new VistaRadialLoaderTextModel("", "", null, 4, null), r80.h.SMALL, r80.f.STACKED, r80.d.LOTTIE, null, null, 96, null), new LoaderReportModel("RecommenderPreferencesLoader", Reflection.getOrCreateKotlinClass(b2.class).getSimpleName(), qm.r.c.MA, qm.r.b.PARTIAL, MapsKt.emptyMap()));
        }
        ConstraintLayout constraintLayout = this.inlineLoader;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        G2().continueButton.setOnClickListener(new View.OnClickListener() { // from class: p40.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b2.M2(this.a, view2);
            }
        });
        G2().heightSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p40.x1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                b2.N2(this.a, compoundButton, z);
            }
        });
        G2().accessibilitySwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p40.y1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                b2.O2(this.a, compoundButton, z);
            }
        });
        T2();
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
