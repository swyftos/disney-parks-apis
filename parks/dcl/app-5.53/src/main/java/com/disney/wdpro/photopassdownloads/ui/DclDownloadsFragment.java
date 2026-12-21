package com.disney.wdpro.photopassdownloads.ui;

import android.R;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.format.Formatter;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.os.BundleKt;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.photopassdownloads.R$id;
import com.disney.wdpro.photopassdownloads.R$layout;
import com.disney.wdpro.photopassdownloads.R$plurals;
import com.disney.wdpro.photopassdownloads.R$string;
import com.disney.wdpro.photopassdownloads.commons.FragmentViewBindingDelegate;
import com.disney.wdpro.photopassdownloads.commons.FragmentViewBindingDelegateKt;
import com.disney.wdpro.photopassdownloads.databinding.FragmentDclDownloadsBinding;
import com.disney.wdpro.photopassdownloads.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopassdownloads.domain.model.DownloadsScreenState;
import com.disney.wdpro.photopassdownloads.domain.model.TerminalError;
import com.disney.wdpro.photopassdownloads.interfaces.NavigationProvider;
import com.disney.wdpro.photopassdownloads.models.ProgressState;
import com.disney.wdpro.photopassdownloads.models.UiState;
import com.disney.wdpro.photopassdownloads.utils.DownloadExtKt;
import com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel;
import com.disney.wdpro.photopassdownloads.viewmodels.DpiViewModelFactory;
import com.disney.wdpro.support.views.HyperionButton;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DclDownloadsFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 N2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000bJ\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J+\u0010+\u001a\u00020*2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0004¢\u0006\u0004\b0\u0010\u0003R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/ui/DclDownloadsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "setupSystemBars", "setupUI", "setupObservers", "Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;", "state", "updateUi", "(Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;)V", "Lcom/disney/wdpro/photopassdownloads/models/UiState;", "uiState", "updateUIElements", "(Lcom/disney/wdpro/photopassdownloads/models/UiState;)V", "updatePrimary", "updateProgress", "", "completed", "total", "updateProgressBar", "(II)V", "Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;", "error", "displayTerminalError", "(Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;)V", "", "requiredBytes", "showLowStorageDialog", "(J)V", "showCancelDialog", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "handleStartDownloadRequest", "Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiViewModelFactory;)V", "Lcom/disney/wdpro/photopassdownloads/interfaces/NavigationProvider;", "navigationProvider", "Lcom/disney/wdpro/photopassdownloads/interfaces/NavigationProvider;", "getNavigationProvider", "()Lcom/disney/wdpro/photopassdownloads/interfaces/NavigationProvider;", "setNavigationProvider", "(Lcom/disney/wdpro/photopassdownloads/interfaces/NavigationProvider;)V", "Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiMediaDownloadViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiMediaDownloadViewModel;", "viewModel", "Lcom/disney/wdpro/photopassdownloads/databinding/FragmentDclDownloadsBinding;", "binding$delegate", "Lcom/disney/wdpro/photopassdownloads/commons/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/photopassdownloads/databinding/FragmentDclDownloadsBinding;", "binding", "Landroidx/appcompat/app/AlertDialog;", "lowStorageDialog", "Landroidx/appcompat/app/AlertDialog;", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nDclDownloadsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclDownloadsFragment.kt\ncom/disney/wdpro/photopassdownloads/ui/DclDownloadsFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,334:1\n106#2,15:335\n1#3:350\n28#4:351\n*S KotlinDebug\n*F\n+ 1 DclDownloadsFragment.kt\ncom/disney/wdpro/photopassdownloads/ui/DclDownloadsFragment\n*L\n58#1:335,15\n297#1:351\n*E\n"})
public final class DclDownloadsFragment extends Fragment implements TraceFieldInterface {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(DclDownloadsFragment.class, "binding", "getBinding()Lcom/disney/wdpro/photopassdownloads/databinding/FragmentDclDownloadsBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Trace _nr_trace;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final FragmentViewBindingDelegate binding;
    private AlertDialog lowStorageDialog;

    @Inject
    public NavigationProvider navigationProvider;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @Inject
    public DpiViewModelFactory viewModelFactory;

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public DclDownloadsFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getViewModelFactory();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(DpiMediaDownloadViewModel.class), new Function0<ViewModelStore>() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function3 = function2;
                if (function3 != null && (creationExtras = (CreationExtras) function3.invoke()) != null) {
                    return creationExtras;
                }
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return hasDefaultViewModelProviderFactory2 != null ? hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function0);
        this.binding = FragmentViewBindingDelegateKt.viewBinding(this, DclDownloadsFragment$binding$2.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final DpiViewModelFactory getViewModelFactory() throws UninitializedPropertyAccessException {
        DpiViewModelFactory dpiViewModelFactory = this.viewModelFactory;
        if (dpiViewModelFactory != null) {
            return dpiViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final NavigationProvider getNavigationProvider() throws UninitializedPropertyAccessException {
        NavigationProvider navigationProvider = this.navigationProvider;
        if (navigationProvider != null) {
            return navigationProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationProvider");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DpiMediaDownloadViewModel getViewModel() {
        return (DpiMediaDownloadViewModel) this.viewModel.getValue();
    }

    private final FragmentDclDownloadsBinding getBinding() {
        return (FragmentDclDownloadsBinding) this.binding.getValue2((Fragment) this, $$delegatedProperties[0]);
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopassdownloads.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "DclDownloadsFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "DclDownloadsFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_dcl_downloads, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupSystemBars();
        setupUI();
        setupObservers();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("START_DOWNLOAD", false)) {
            return;
        }
        getViewModel().startDownload(true);
    }

    public final void handleStartDownloadRequest() {
        getViewModel().startDownload(true);
    }

    private final void setupSystemBars() {
        Window window = requireActivity().getWindow();
        window.addFlags(IntCompanionObject.MIN_VALUE);
        window.setStatusBarColor(ContextCompat.getColor(requireContext(), R.color.white));
        ViewCompat.setOnApplyWindowInsetsListener(getBinding().getRoot(), new OnApplyWindowInsetsListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return DclDownloadsFragment.setupSystemBars$lambda$1(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat setupSystemBars$lambda$1(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(insets2.left, insets2.top, insets2.right, insets2.bottom);
        return insets;
    }

    private final void setupUI() {
        ((ImageView) getBinding().toolbar.findViewById(R$id.closeButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DclDownloadsFragment.setupUI$lambda$2(this.f$0, view);
            }
        });
        getBinding().dpiPrimaryBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DclDownloadsFragment.setupUI$lambda$3(this.f$0, view);
            }
        });
        getBinding().dpiSecondaryBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showCancelDialog();
            }
        });
        getBinding().dpiTertiaryBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                DclDownloadsFragment.setupUI$lambda$5(this.f$0, view);
            }
        });
        getBinding().partialFailedContainer.partialFailedProgressSecondaryBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DclDownloadsFragment.setupUI$lambda$6(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUI$lambda$2(DclDownloadsFragment dclDownloadsFragment, View view) {
        dclDownloadsFragment.requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUI$lambda$3(DclDownloadsFragment dclDownloadsFragment, View view) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.APP_GALLERY");
        dclDownloadsFragment.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setupUI$lambda$5(DclDownloadsFragment dclDownloadsFragment, View view) throws UninitializedPropertyAccessException {
        NavigationProvider navigationProvider = dclDownloadsFragment.getNavigationProvider();
        Context contextRequireContext = dclDownloadsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        navigationProvider.navigateToGallery(contextRequireContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUI$lambda$6(DclDownloadsFragment dclDownloadsFragment, View view) {
        dclDownloadsFragment.getViewModel().retryFailedDownloads();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$setupObservers$1, reason: invalid class name */
    /* JADX INFO: compiled from: DclDownloadsFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$setupObservers$1", f = "DclDownloadsFragment.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclDownloadsFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$setupObservers$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DclDownloadsFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$setupObservers$1$1", f = "DclDownloadsFragment.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
        static final class C00041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ DclDownloadsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00041(DclDownloadsFragment dclDownloadsFragment, Continuation<? super C00041> continuation) {
                super(2, continuation);
                this.this$0 = dclDownloadsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00041(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$setupObservers$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: DclDownloadsFragment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            /* synthetic */ class C00051 implements FlowCollector, FunctionAdapter {
                final /* synthetic */ DclDownloadsFragment $tmp0;

                C00051(DclDownloadsFragment dclDownloadsFragment) {
                    this.$tmp0 = dclDownloadsFragment;
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.FunctionAdapter
                public final Function<?> getFunctionDelegate() {
                    return new AdaptedFunctionReference(2, this.$tmp0, DclDownloadsFragment.class, "updateUi", "updateUi(Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object emit(DownloadsScreenState downloadsScreenState, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    Object objInvokeSuspend$updateUi = C00041.invokeSuspend$updateUi(this.$tmp0, downloadsScreenState, continuation);
                    return objInvokeSuspend$updateUi == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$updateUi : Unit.INSTANCE;
                }

                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit((DownloadsScreenState) obj, (Continuation<? super Unit>) continuation);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<DownloadsScreenState> uiState = this.this$0.getViewModel().getUiState();
                    C00051 c00051 = new C00051(this.this$0);
                    this.label = 1;
                    if (uiState.collect(c00051, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public static final /* synthetic */ Object invokeSuspend$updateUi(DclDownloadsFragment dclDownloadsFragment, DownloadsScreenState downloadsScreenState, Continuation continuation) throws NoWhenBranchMatchedException {
                dclDownloadsFragment.updateUi(downloadsScreenState);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle lifecycle = DclDownloadsFragment.this.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                Lifecycle.State state = Lifecycle.State.STARTED;
                C00041 c00041 = new C00041(DclDownloadsFragment.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c00041, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void setupObservers() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateUi(DownloadsScreenState state) throws NoWhenBranchMatchedException {
        updateProgress(state);
        updateUIElements(DownloadsUiMapperKt.toUiState(state));
        displayTerminalError(state.getTerminalError());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x0130  */
    private final void updateUIElements(UiState uiState) {
        String string;
        String string2;
        String string3;
        ConstraintLayout constraintLayout = getBinding().contentFrame;
        Intrinsics.checkNotNull(constraintLayout, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.beginDelayedTransition(constraintLayout, new Fade().setDuration(200L));
        HyperionButton dpiPrimaryBtn = getBinding().dpiPrimaryBtn;
        Intrinsics.checkNotNullExpressionValue(dpiPrimaryBtn, "dpiPrimaryBtn");
        DownloadExtKt.setVisible(dpiPrimaryBtn, uiState.getPrimaryBtnText() != null);
        HyperionButton hyperionButton = getBinding().dpiPrimaryBtn;
        Integer primaryBtnText = uiState.getPrimaryBtnText();
        String str = "";
        if (primaryBtnText != null) {
            string = getResources().getString(primaryBtnText.intValue());
            if (string == null) {
                string = "";
            }
        } else {
            string = "";
        }
        hyperionButton.setText(string);
        HyperionButton dpiSecondaryBtn = getBinding().dpiSecondaryBtn;
        Intrinsics.checkNotNullExpressionValue(dpiSecondaryBtn, "dpiSecondaryBtn");
        DownloadExtKt.setVisible(dpiSecondaryBtn, uiState.getSecondaryBtnText() != null);
        HyperionButton dpiTertiaryBtn = getBinding().dpiTertiaryBtn;
        Intrinsics.checkNotNullExpressionValue(dpiTertiaryBtn, "dpiTertiaryBtn");
        DownloadExtKt.setVisible(dpiTertiaryBtn, uiState.getTertiaryBtnText() != null);
        updatePrimary(uiState);
        TextView dpiDownloadTitle = getBinding().dpiDownloadTitle;
        Intrinsics.checkNotNullExpressionValue(dpiDownloadTitle, "dpiDownloadTitle");
        DownloadExtKt.setVisible(dpiDownloadTitle, uiState.getTitle() != null);
        TextView textView = getBinding().dpiDownloadTitle;
        Integer title = uiState.getTitle();
        if (title != null) {
            string2 = getResources().getString(title.intValue());
            if (string2 == null) {
                string2 = "";
            }
        } else {
            string2 = "";
        }
        textView.setText(string2);
        TextView dpiDownloadSubtitle = getBinding().dpiDownloadSubtitle;
        Intrinsics.checkNotNullExpressionValue(dpiDownloadSubtitle, "dpiDownloadSubtitle");
        DownloadExtKt.setVisible(dpiDownloadSubtitle, uiState.getSubtitle() != null);
        ImageView errorIcon = getBinding().errorIcon;
        Intrinsics.checkNotNullExpressionValue(errorIcon, "errorIcon");
        DownloadExtKt.setVisible(errorIcon, uiState.getErrorIconVisible());
        ProgressBar dpiDownloadProgressBar = getBinding().dpiDownloadProgressBar;
        Intrinsics.checkNotNullExpressionValue(dpiDownloadProgressBar, "dpiDownloadProgressBar");
        DownloadExtKt.setVisible(dpiDownloadProgressBar, uiState.getProgressBarVisible());
        TextView dpiDownloadProgressText = getBinding().dpiDownloadProgressText;
        Intrinsics.checkNotNullExpressionValue(dpiDownloadProgressText, "dpiDownloadProgressText");
        DownloadExtKt.setVisible(dpiDownloadProgressText, uiState.getProgressTextVisible());
        LinearLayout retriedContainer = getBinding().retriedContainer;
        Intrinsics.checkNotNullExpressionValue(retriedContainer, "retriedContainer");
        boolean z = uiState instanceof UiState.InProgressRetried;
        DownloadExtKt.setVisible(retriedContainer, z);
        TextView textView2 = getBinding().dpiRetriedTitle;
        Integer superTitle = uiState.getSuperTitle();
        if (superTitle != null) {
            string3 = getResources().getString(superTitle.intValue());
            if (string3 == null) {
                string3 = "";
            }
        } else {
            string3 = "";
        }
        textView2.setText(string3);
        ConstraintLayout root = getBinding().partialFailedContainer.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        boolean z2 = uiState instanceof UiState.PartialFailed;
        DownloadExtKt.setVisible(root, z2);
        if (z2) {
            UiState.PartialFailed partialFailed = (UiState.PartialFailed) uiState;
            getBinding().partialFailedContainer.partialFailedProgressSecondaryBtn.setText(getResources().getQuantityString(R$plurals.dpi_bulkdownload_status_failed_partially_body_subtitle, partialFailed.getFailedCount(), Integer.valueOf(partialFailed.getFailedCount())));
            getBinding().partialFailedContainer.partialFailedProgressMain.setText(getResources().getQuantityString(R$plurals.dpi_bulkdownload_status_failed_partially_body_title, partialFailed.getFailedCount(), Integer.valueOf(partialFailed.getFailedCount())));
            Integer subtitle = uiState.getSubtitle();
            if (subtitle != null) {
                getBinding().dpiDownloadSubtitle.setText(getResources().getQuantityString(subtitle.intValue(), partialFailed.getFailedCount(), Integer.valueOf(partialFailed.getFailedCount())));
                return;
            }
            return;
        }
        if (z) {
            TextView textView3 = getBinding().dpiRetriedSubtitle;
            Integer superSubtitle = uiState.getSuperSubtitle();
            if (superSubtitle != null) {
                UiState.InProgressRetried inProgressRetried = (UiState.InProgressRetried) uiState;
                String quantityString = getResources().getQuantityString(superSubtitle.intValue(), inProgressRetried.getRetriedCount(), Integer.valueOf(inProgressRetried.getRetriedCount()));
                if (quantityString != null) {
                    str = quantityString;
                }
            }
            textView3.setText(str);
            return;
        }
        TextView textView4 = getBinding().dpiDownloadSubtitle;
        Integer subtitle2 = uiState.getSubtitle();
        if (subtitle2 != null) {
            String string4 = getResources().getString(subtitle2.intValue());
            if (string4 != null) {
                str = string4;
            }
        }
        textView4.setText(str);
    }

    private final void updatePrimary(UiState uiState) {
        if (uiState instanceof UiState.AllCompleted) {
            getBinding().dpiPrimaryBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DclDownloadsFragment.updatePrimary$lambda$13(this.f$0, view);
                }
            });
        } else if ((uiState instanceof UiState.PartialFailed) || (uiState instanceof UiState.InProgressRetried)) {
            getBinding().dpiPrimaryBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DclDownloadsFragment.updatePrimary$lambda$14(this.f$0, view);
                }
            });
        } else {
            getBinding().dpiPrimaryBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DclDownloadsFragment.updatePrimary$lambda$15(this.f$0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updatePrimary$lambda$13(DclDownloadsFragment dclDownloadsFragment, View view) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.APP_GALLERY");
        dclDownloadsFragment.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updatePrimary$lambda$14(DclDownloadsFragment dclDownloadsFragment, View view) {
        dclDownloadsFragment.getViewModel().startDownload(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updatePrimary$lambda$15(DclDownloadsFragment dclDownloadsFragment, View view) {
        dclDownloadsFragment.getViewModel().startDownload(true);
    }

    private final void updateProgress(DownloadsScreenState state) {
        String quantityString;
        ProgressState progressState = state.getProgressState();
        if (progressState instanceof ProgressState.Idle) {
            getBinding().dpiDownloadProgressText.setText(getString(R$string.download_zero));
            getBinding().dpiDownloadProgressBar.setProgress(0);
            return;
        }
        if (progressState instanceof ProgressState.InProgress) {
            long estimatedRemainingMinutes = state.getEstimatedRemainingMinutes();
            if (1 <= estimatedRemainingMinutes && estimatedRemainingMinutes < 30) {
                int i = (int) estimatedRemainingMinutes;
                quantityString = getResources().getQuantityString(R$plurals.download_time_remaining_plural, i, Integer.valueOf(i));
            } else {
                quantityString = "";
            }
            Intrinsics.checkNotNull(quantityString);
            ProgressState.InProgress inProgress = (ProgressState.InProgress) progressState;
            String quantityString2 = getResources().getQuantityString(R$plurals.dpi_bulkdownload_notification_inprogress_subtitle, inProgress.getTotal(), Integer.valueOf(inProgress.getCompleted()), Integer.valueOf(inProgress.getTotal()));
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            getBinding().dpiDownloadProgressText.setText(quantityString2 + " " + quantityString);
            updateProgressBar(inProgress.getCompleted(), inProgress.getTotal());
            return;
        }
        if (progressState instanceof ProgressState.AllCompleted) {
            ProgressState.AllCompleted allCompleted = (ProgressState.AllCompleted) progressState;
            getBinding().dpiDownloadProgressText.setText(getResources().getQuantityString(R$plurals.dpi_bulkdownload_status_complete_subtitle, allCompleted.getTotal(), Integer.valueOf(allCompleted.getTotal())));
            updateProgressBar(allCompleted.getTotal(), allCompleted.getTotal());
        }
    }

    private final void updateProgressBar(int completed, int total) {
        ObjectAnimator.ofInt(getBinding().dpiDownloadProgressBar, "progress", (completed * 100) / total).setDuration(200L).start();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void displayTerminalError(TerminalError error) throws NoWhenBranchMatchedException {
        if (error instanceof TerminalError.InsufficientStorage) {
            AlertDialog alertDialog = this.lowStorageDialog;
            if (alertDialog == null || !alertDialog.isShowing()) {
                showLowStorageDialog(((TerminalError.InsufficientStorage) error).getRequiredBytes());
                return;
            }
            return;
        }
        if (error != null) {
            throw new NoWhenBranchMatchedException();
        }
        AlertDialog alertDialog2 = this.lowStorageDialog;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
        this.lowStorageDialog = null;
    }

    private final void showLowStorageDialog(long requiredBytes) {
        this.lowStorageDialog = new AlertDialog.Builder(requireContext()).setTitle(R$string.low_storage_dialog_title).setMessage(getString(R$string.low_storage_dialog_message, new Object[]{Formatter.formatShortFileSize(requireContext(), requiredBytes)})).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda10
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DclDownloadsFragment.showLowStorageDialog$lambda$16(this.f$0, dialogInterface, i);
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.lowStorageDialog = null;
            }
        }).setCancelable(false).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLowStorageDialog$lambda$16(DclDownloadsFragment dclDownloadsFragment, DialogInterface dialogInterface, int i) {
        dclDownloadsFragment.getViewModel().onErrorDismissed();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCancelDialog() {
        View viewInflate = getLayoutInflater().inflate(R$layout.download_cancel_dialog, (ViewGroup) null);
        final Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        TextView textView = (TextView) viewInflate.findViewById(R$id.cancelDialogNoBtn);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.cancelDialogYesBtn);
        ConstraintLayout constraintLayoutFindViewById = viewInflate.findViewById(R$id.cancelDialogContainer);
        constraintLayoutFindViewById.setClickable(true);
        constraintLayoutFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DclDownloadsFragment.showCancelDialog$lambda$21(this.f$0, dialog, view);
            }
        });
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCancelDialog$lambda$21(DclDownloadsFragment dclDownloadsFragment, Dialog dialog, View view) {
        dclDownloadsFragment.getViewModel().stopDownload();
        dialog.dismiss();
        dclDownloadsFragment.requireActivity().finish();
    }

    /* JADX INFO: compiled from: DclDownloadsFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/ui/DclDownloadsFragment$Companion;", "", "<init>", "()V", "ARG_START_DOWNLOAD", "", "STATE_TRANSITION_DURATION_MS", "", "newInstance", "Lcom/disney/wdpro/photopassdownloads/ui/DclDownloadsFragment;", "startDownload", "", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DclDownloadsFragment newInstance(boolean startDownload) {
            DclDownloadsFragment dclDownloadsFragment = new DclDownloadsFragment();
            dclDownloadsFragment.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("START_DOWNLOAD", Boolean.valueOf(startDownload))}));
            return dclDownloadsFragment;
        }
    }
}
