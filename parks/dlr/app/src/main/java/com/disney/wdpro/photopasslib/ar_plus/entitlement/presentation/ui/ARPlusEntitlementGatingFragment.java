package com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.activity.t0;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.viewmodel.ARPlusEntitlementGatingViewModel;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010*R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/ui/ARPlusEntitlementGatingFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/view/View;", "view", "", "setUpView", "(Landroid/view/View;)V", "setUpListeners", "", "action", "state", "sendAnalyticsArPlus", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "sendAnalytics", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Landroid/widget/Button;", "closeBtn", "Landroid/widget/Button;", "getGBtn", "Lcom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/viewmodel/ARPlusEntitlementGatingViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/viewmodel/ARPlusEntitlementGatingViewModel;", "viewModel", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusEntitlementGatingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusEntitlementGatingFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/ui/ARPlusEntitlementGatingFragment\n+ 2 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n*L\n1#1,106:1\n23#2,3:107\n26#2:111\n23#3:110\n*S KotlinDebug\n*F\n+ 1 ARPlusEntitlementGatingFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/ui/ARPlusEntitlementGatingFragment\n*L\n42#1:107,3\n42#1:111\n42#1:110\n*E\n"})
public final class ARPlusEntitlementGatingFragment extends f {
    private Button closeBtn;
    private Button getGBtn;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.ui.b
        public final Object invoke() {
            return ARPlusEntitlementGatingFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/ui/ARPlusEntitlementGatingFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/ui/ARPlusEntitlementGatingFragment;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ARPlusEntitlementGatingFragment newInstance() {
            return new ARPlusEntitlementGatingFragment();
        }

        private Companion() {
        }
    }

    private final ARPlusEntitlementGatingViewModel getViewModel() {
        return (ARPlusEntitlementGatingViewModel) this.viewModel.getValue();
    }

    private final void sendAnalytics(CBAnalytics analytics, String state) {
        m mVarD = new m.a(analytics.getAction()).a(analytics.getData()).d();
        ((f) this).analyticsHelper.l(mVarD);
        ((f) this).analyticsHelper.d(state, ARPlusEntitlementGatingFragment.class.getSimpleName(), mVarD.b());
    }

    private final void sendAnalyticsArPlus(String action, String state) {
        sendAnalytics(new CBAnalytics(action, MapsKt.mapOf(TuplesKt.to("link.category", AnalyticsTrackActions.PHOTOPASS_AR_PLUS))), state);
    }

    private final void setUpListeners() {
        Button button = this.getGBtn;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("getGBtn");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.ui.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusEntitlementGatingFragment.setUpListeners$lambda$0(this.a, view);
            }
        });
        Button button3 = this.closeBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
        } else {
            button2 = button3;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.ui.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusEntitlementGatingFragment.setUpListeners$lambda$1(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$0(ARPlusEntitlementGatingFragment aRPlusEntitlementGatingFragment, View view) {
        aRPlusEntitlementGatingFragment.getViewModel().checkDeepLink();
        aRPlusEntitlementGatingFragment.sendAnalyticsArPlus(AnalyticsTrackActions.AR_PLUS_GET_GENIE, AnalyticsTrackActions.STATE_AR_PLUS_CAMERA_GENIE_LEARN_MORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$1(ARPlusEntitlementGatingFragment aRPlusEntitlementGatingFragment, View view) {
        t0 onBackPressedDispatcher;
        aRPlusEntitlementGatingFragment.sendAnalyticsArPlus(AnalyticsTrackActions.AR_PLUS_GENIE_CLOSE, AnalyticsTrackActions.STATE_AR_PLUS_CAMERA_GENIE);
        r activity = aRPlusEntitlementGatingFragment.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.l();
    }

    private final void setUpView(View view) {
        View viewFindViewById = view.findViewById(R.id.ar_plus_entitlement_gating_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.closeBtn = (Button) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.ar_plus_entitlement_gating_get_plus_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.getGBtn = (Button) viewFindViewById2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusEntitlementGatingViewModel viewModel_delegate$lambda$0(ARPlusEntitlementGatingFragment aRPlusEntitlementGatingFragment) {
        r rVarRequireActivity = aRPlusEntitlementGatingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ARPlusEntitlementGatingViewModel) v1.f(rVarRequireActivity, aRPlusEntitlementGatingFragment.getViewModelFactory()).a(ARPlusEntitlementGatingViewModel.class);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_ar_plus_entitlement_gating, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        setUpView(view);
        setUpListeners();
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
