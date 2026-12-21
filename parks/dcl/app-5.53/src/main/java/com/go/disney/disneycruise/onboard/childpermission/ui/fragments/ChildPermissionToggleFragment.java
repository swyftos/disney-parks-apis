package com.go.disney.disneycruise.onboard.childpermission.ui.fragments;

import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.onboard.childpermission.R;
import com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponentProvider;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionToggleAdapter;
import com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionProcessViewState;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionsFlowType;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModelFactory;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsScreen;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.onboard.pin.data.model.PinUiModel;
import com.go.disney.disneycruise.onboard.pin.di.InjectorKt;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.HeaderView;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ChildPermissionToggleFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J&\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020'2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010.\u001a\u00020#H\u0002J\b\u0010/\u001a\u00020#H\u0002J\b\u00100\u001a\u00020#H\u0002J\b\u00101\u001a\u00020#H\u0002J\u0012\u00102\u001a\u00020#2\b\u00103\u001a\u0004\u0018\u000104H\u0002J\u0012\u00105\u001a\u00020#2\b\u00106\u001a\u0004\u0018\u00010'H\u0016J\b\u00107\u001a\u00020#H\u0002J\b\u00108\u001a\u00020#H\u0014J\u0010\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020\u000eH\u0002J\b\u0010;\u001a\u00020#H\u0002J\u0010\u0010<\u001a\u00020#2\u0006\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020#H\u0002J\b\u0010@\u001a\u00020#H\u0016J\b\u0010A\u001a\u00020#H\u0016J\b\u0010B\u001a\u00020#H\u0002J\b\u0010C\u001a\u00020#H\u0002J\b\u0010D\u001a\u00020#H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006F"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPermissionToggleFragment;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPermissionBaseFragment;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionToggleAdapter$OnClickChildPrivacyDisclosureListener;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "headerView", "Lcom/go/disney/disneycruise/widget/HeaderView;", ChildPermissionToggleFragment.KEY_DONE_CTA, "Landroid/widget/Button;", "skipNowCTA", "Landroid/widget/TextView;", "toggleTermsCondition", "isToggleChanged", "", "pinViewModel", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;", "childPermissionToggleViewModel", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionToggleViewModel;", "adapter", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionToggleAdapter;", "mListener", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/listener/OnLinkStateroomListener;", "flowType", "", "Ljava/lang/Integer;", "loaderDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "childPermissionToggleViewModelFactory", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionToggleViewModelFactory;", "getChildPermissionToggleViewModelFactory", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionToggleViewModelFactory;", "setChildPermissionToggleViewModelFactory", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionToggleViewModelFactory;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setUpLoader", "setUpHeader", "updateWidgetText", "setUpAccessibility", "permissionProcessState", "childPermissionProcessViewState", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "onClick", "v", "setMinorPermission", "trackState", "processPinScreenResult", "value", "proceedLogin", "onAttach", "context", "Landroid/content/Context;", "showSkipForNowDialog", "onChildPrivacyDisclosureClick", "onToggleChange", "showLoader", "hideLoaderInstantly", "onNetworkConnectivityLost", "Companion", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionToggleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionToggleFragment.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPermissionToggleFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1#2:301\n*E\n"})
public final class ChildPermissionToggleFragment extends ChildPermissionBaseFragment implements ChildPermissionToggleAdapter.OnClickChildPrivacyDisclosureListener, View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_ARGS_FLOW = "argFlow";
    private static final String KEY_DONE_CTA = "doneButton";
    private static final String KEY_SKIP_FOR_NOW_CTA = "skipForNowLink";
    private ChildPermissionToggleAdapter adapter;
    private ChildPermissionToggleViewModel childPermissionToggleViewModel;

    @Inject
    public ChildPermissionToggleViewModelFactory childPermissionToggleViewModelFactory;
    private Button doneButton;
    private Integer flowType;
    private HeaderView headerView;
    private boolean isToggleChanged;
    private ContentLoadingDialog loaderDialog;
    private OnLinkStateroomListener mListener;
    private PinViewModel pinViewModel;
    private TextView skipNowCTA;
    private TextView toggleTermsCondition;

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final ChildPermissionToggleViewModelFactory getChildPermissionToggleViewModelFactory() {
        ChildPermissionToggleViewModelFactory childPermissionToggleViewModelFactory = this.childPermissionToggleViewModelFactory;
        if (childPermissionToggleViewModelFactory != null) {
            return childPermissionToggleViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModelFactory");
        return null;
    }

    public final void setChildPermissionToggleViewModelFactory(ChildPermissionToggleViewModelFactory childPermissionToggleViewModelFactory) {
        Intrinsics.checkNotNullParameter(childPermissionToggleViewModelFactory, "<set-?>");
        this.childPermissionToggleViewModelFactory = childPermissionToggleViewModelFactory;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponentProvider");
        ((ChildPermissionsComponentProvider) application).provideChildPermissionsComponent().inject(this);
        this.childPermissionToggleViewModel = (ChildPermissionToggleViewModel) ViewModelProviders.of(this, getChildPermissionToggleViewModelFactory()).get(ChildPermissionToggleViewModel.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_child_permission_toggle, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        RecyclerView.Adapter adapter = null;
        this.flowType = arguments != null ? Integer.valueOf(arguments.getInt(KEY_ARGS_FLOW)) : null;
        PinViewModel pinViewModel = (PinViewModel) ViewModelProviders.of(this, InjectorKt.getPinComponent(this).providePinViewModelFactory()).get(PinViewModel.class);
        this.pinViewModel = pinViewModel;
        if (pinViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
            pinViewModel = null;
        }
        pinViewModel.getActionsLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                ChildPermissionToggleFragment.onViewCreated$lambda$0(this.f$0, (PinUiModel) obj);
            }
        });
        ChildPermissionToggleViewModel childPermissionToggleViewModel = this.childPermissionToggleViewModel;
        if (childPermissionToggleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
            childPermissionToggleViewModel = null;
        }
        childPermissionToggleViewModel.getChildPermissionProcessViewState().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                ChildPermissionToggleFragment.onViewCreated$lambda$1(this.f$0, (ChildPermissionProcessViewState) obj);
            }
        });
        this.stackListener.showHeader(8);
        this.headerView = (HeaderView) view.findViewById(R.id.header_view);
        this.doneButton = (Button) view.findViewById(R.id.btn_done);
        this.skipNowCTA = (TextView) view.findViewById(R.id.tv_skipNow);
        this.toggleTermsCondition = (TextView) view.findViewById(R.id.tv_set_toggle_tc);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.child_permission_toggle_recycleView);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        setUpLoader();
        setUpHeader();
        updateWidgetText();
        RecyclerView.Adapter adapter2 = this.adapter;
        if (adapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            adapter = adapter2;
        }
        recyclerViewFindViewById.setAdapter(adapter);
        TextView textView = this.skipNowCTA;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChildPermissionToggleFragment.onViewCreated$lambda$2(this.f$0, view2);
                }
            });
        }
        Button button = this.doneButton;
        if (button != null) {
            button.setOnClickListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ChildPermissionToggleFragment childPermissionToggleFragment, PinUiModel pinUiModel) {
        if (pinUiModel instanceof PinUiModel.ShowPinCreation) {
            childPermissionToggleFragment.processPinScreenResult(((PinUiModel.ShowPinCreation) pinUiModel).getLaunch());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(ChildPermissionToggleFragment childPermissionToggleFragment, ChildPermissionProcessViewState childPermissionProcessViewState) {
        Intrinsics.checkNotNullParameter(childPermissionProcessViewState, "it");
        childPermissionToggleFragment.permissionProcessState(childPermissionProcessViewState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(ChildPermissionToggleFragment childPermissionToggleFragment, View view) {
        ChildPermissionToggleViewModel childPermissionToggleViewModel = childPermissionToggleFragment.childPermissionToggleViewModel;
        PinViewModel pinViewModel = null;
        if (childPermissionToggleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
            childPermissionToggleViewModel = null;
        }
        childPermissionToggleViewModel.skipForNowAction$dcl_onboard_child_permissions_release();
        if (childPermissionToggleFragment.isToggleChanged) {
            childPermissionToggleFragment.showSkipForNowDialog();
            return;
        }
        PinViewModel pinViewModel2 = childPermissionToggleFragment.pinViewModel;
        if (pinViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
        } else {
            pinViewModel = pinViewModel2;
        }
        pinViewModel.onAuthenticationFinished();
    }

    private final void setUpLoader() {
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(getContext());
        contentLoadingDialog.setMessage(R.string.loading);
        contentLoadingDialog.setCancelable(false);
        contentLoadingDialog.setPosition(ContentLoadingDialog.Position.CENTER);
        this.loaderDialog = contentLoadingDialog;
    }

    private final void setUpHeader() {
        TextView upNavigationButton;
        Integer num = this.flowType;
        int iOrdinal = ChildPermissionsFlowType.ACCOUNT_FLOW.ordinal();
        if (num != null && num.intValue() == iOrdinal) {
            HeaderView headerView = this.headerView;
            if (headerView != null) {
                headerView.setUpNavigationButtonEnabled(true);
            }
            TextView textView = this.skipNowCTA;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.toggleTermsCondition;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            HeaderView headerView2 = this.headerView;
            if (headerView2 != null && (upNavigationButton = headerView2.getUpNavigationButton()) != null) {
                upNavigationButton.setOnClickListener(this);
            }
            HeaderView headerView3 = this.headerView;
            if (headerView3 != null) {
                headerView3.setUpNavigationButtonEnabled(true);
            }
            HeaderView headerView4 = this.headerView;
            if (headerView4 != null) {
                headerView4.setUpNavigationButtonAsCloseButton(true);
                return;
            }
            return;
        }
        HeaderView headerView5 = this.headerView;
        if (headerView5 != null) {
            headerView5.setUpNavigationButtonEnabled(false);
        }
        TextView textView3 = this.skipNowCTA;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.toggleTermsCondition;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
    }

    private final void updateWidgetText() {
        TextView titleTextView;
        ChildPermissionsScreen childPermissionsScreen;
        ChildPermissionsScreen childPermissionsScreen2;
        ChildPermissionsScreen.Footer footer;
        ChildPermissionsScreen childPermissionsScreen3;
        ChildPermissionsScreen.Footer footer2;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        ChildPermissionsScreen childPermissionsScreen4;
        ChildPermissionsScreen.Footer footer3;
        Map<String, AssemblyButtonModel> ctas2;
        AssemblyButtonModel assemblyButtonModel2;
        Button button = this.doneButton;
        if (button != null) {
            button.setEnabled(this.isToggleChanged);
        }
        Button button2 = this.doneButton;
        ChildPermissionToggleViewModel childPermissionToggleViewModel = null;
        if (button2 != null) {
            ChildPermissionToggleViewModel childPermissionToggleViewModel2 = this.childPermissionToggleViewModel;
            if (childPermissionToggleViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                childPermissionToggleViewModel2 = null;
            }
            MinorPermissionContentInfo childPermissionResponse = childPermissionToggleViewModel2.getChildPermissionResponse();
            button2.setText((childPermissionResponse == null || (childPermissionsScreen4 = childPermissionResponse.getChildPermissionsScreen()) == null || (footer3 = childPermissionsScreen4.getFooter()) == null || (ctas2 = footer3.getCtas()) == null || (assemblyButtonModel2 = ctas2.get(KEY_DONE_CTA)) == null) ? null : assemblyButtonModel2.getLabel());
        }
        TextView textView = this.skipNowCTA;
        if (textView != null) {
            ChildPermissionToggleViewModel childPermissionToggleViewModel3 = this.childPermissionToggleViewModel;
            if (childPermissionToggleViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                childPermissionToggleViewModel3 = null;
            }
            MinorPermissionContentInfo childPermissionResponse2 = childPermissionToggleViewModel3.getChildPermissionResponse();
            textView.setText((childPermissionResponse2 == null || (childPermissionsScreen3 = childPermissionResponse2.getChildPermissionsScreen()) == null || (footer2 = childPermissionsScreen3.getFooter()) == null || (ctas = footer2.getCtas()) == null || (assemblyButtonModel = ctas.get(KEY_SKIP_FOR_NOW_CTA)) == null) ? null : assemblyButtonModel.getLabel());
        }
        TextView textView2 = this.toggleTermsCondition;
        if (textView2 != null) {
            ChildPermissionToggleViewModel childPermissionToggleViewModel4 = this.childPermissionToggleViewModel;
            if (childPermissionToggleViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                childPermissionToggleViewModel4 = null;
            }
            MinorPermissionContentInfo childPermissionResponse3 = childPermissionToggleViewModel4.getChildPermissionResponse();
            textView2.setText((childPermissionResponse3 == null || (childPermissionsScreen2 = childPermissionResponse3.getChildPermissionsScreen()) == null || (footer = childPermissionsScreen2.getFooter()) == null) ? null : footer.getNotes());
        }
        HeaderView headerView = this.headerView;
        if (headerView != null && (titleTextView = headerView.getTitleTextView()) != null) {
            ChildPermissionToggleViewModel childPermissionToggleViewModel5 = this.childPermissionToggleViewModel;
            if (childPermissionToggleViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                childPermissionToggleViewModel5 = null;
            }
            MinorPermissionContentInfo childPermissionResponse4 = childPermissionToggleViewModel5.getChildPermissionResponse();
            titleTextView.setText((childPermissionResponse4 == null || (childPermissionsScreen = childPermissionResponse4.getChildPermissionsScreen()) == null) ? null : childPermissionsScreen.getTitle());
        }
        setUpAccessibility();
        ChildPermissionToggleViewModel childPermissionToggleViewModel6 = this.childPermissionToggleViewModel;
        if (childPermissionToggleViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
        } else {
            childPermissionToggleViewModel = childPermissionToggleViewModel6;
        }
        ChildPermissionsScreen.Apps childPermissionsAppData = childPermissionToggleViewModel.getChildPermissionsAppData();
        if (childPermissionsAppData != null) {
            this.adapter = new ChildPermissionToggleAdapter(childPermissionsAppData, this);
        }
    }

    private final void setUpAccessibility() {
        TextView upNavigationButton;
        TextView titleTextView;
        ChildPermissionsScreen childPermissionsScreen;
        ChildPermissionsScreen childPermissionsScreen2;
        String titleAccessibility;
        String notes;
        ChildPermissionsScreen childPermissionsScreen3;
        ChildPermissionsScreen.Footer footer;
        ChildPermissionsScreen childPermissionsScreen4;
        ChildPermissionsScreen.Footer footer2;
        ChildPermissionsScreen childPermissionsScreen5;
        ChildPermissionsScreen.Footer footer3;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        ChildPermissionsScreen childPermissionsScreen6;
        ChildPermissionsScreen.Footer footer4;
        Map<String, AssemblyButtonModel> ctas2;
        AssemblyButtonModel assemblyButtonModel2;
        Button button = this.doneButton;
        String title = null;
        if (button != null) {
            ChildPermissionToggleViewModel childPermissionToggleViewModel = this.childPermissionToggleViewModel;
            if (childPermissionToggleViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                childPermissionToggleViewModel = null;
            }
            MinorPermissionContentInfo childPermissionResponse = childPermissionToggleViewModel.getChildPermissionResponse();
            button.setContentDescription((childPermissionResponse == null || (childPermissionsScreen6 = childPermissionResponse.getChildPermissionsScreen()) == null || (footer4 = childPermissionsScreen6.getFooter()) == null || (ctas2 = footer4.getCtas()) == null || (assemblyButtonModel2 = ctas2.get(KEY_DONE_CTA)) == null) ? null : assemblyButtonModel2.getLabel());
        }
        TextView textView = this.skipNowCTA;
        if (textView != null) {
            int i = com.disney.wdpro.R.string.accessibility_dashboard_link;
            ChildPermissionToggleViewModel childPermissionToggleViewModel2 = this.childPermissionToggleViewModel;
            if (childPermissionToggleViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                childPermissionToggleViewModel2 = null;
            }
            MinorPermissionContentInfo childPermissionResponse2 = childPermissionToggleViewModel2.getChildPermissionResponse();
            textView.setContentDescription(getString(i, new Object[]{(childPermissionResponse2 == null || (childPermissionsScreen5 = childPermissionResponse2.getChildPermissionsScreen()) == null || (footer3 = childPermissionsScreen5.getFooter()) == null || (ctas = footer3.getCtas()) == null || (assemblyButtonModel = ctas.get(KEY_SKIP_FOR_NOW_CTA)) == null) ? null : assemblyButtonModel.getLabel()}));
        }
        TextView textView2 = this.toggleTermsCondition;
        if (textView2 != null) {
            ChildPermissionToggleViewModel childPermissionToggleViewModel3 = this.childPermissionToggleViewModel;
            if (childPermissionToggleViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                childPermissionToggleViewModel3 = null;
            }
            MinorPermissionContentInfo childPermissionResponse3 = childPermissionToggleViewModel3.getChildPermissionResponse();
            if (childPermissionResponse3 == null || (childPermissionsScreen4 = childPermissionResponse3.getChildPermissionsScreen()) == null || (footer2 = childPermissionsScreen4.getFooter()) == null || (notes = footer2.getNotesAccessibility()) == null) {
                ChildPermissionToggleViewModel childPermissionToggleViewModel4 = this.childPermissionToggleViewModel;
                if (childPermissionToggleViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                    childPermissionToggleViewModel4 = null;
                }
                MinorPermissionContentInfo childPermissionResponse4 = childPermissionToggleViewModel4.getChildPermissionResponse();
                notes = (childPermissionResponse4 == null || (childPermissionsScreen3 = childPermissionResponse4.getChildPermissionsScreen()) == null || (footer = childPermissionsScreen3.getFooter()) == null) ? null : footer.getNotes();
            }
            textView2.setContentDescription(notes);
        }
        HeaderView headerView = this.headerView;
        if (headerView != null && (titleTextView = headerView.getTitleTextView()) != null) {
            int i2 = R$string.accessibility_label_comma_separate_heading;
            ChildPermissionToggleViewModel childPermissionToggleViewModel5 = this.childPermissionToggleViewModel;
            if (childPermissionToggleViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                childPermissionToggleViewModel5 = null;
            }
            MinorPermissionContentInfo childPermissionResponse5 = childPermissionToggleViewModel5.getChildPermissionResponse();
            if (childPermissionResponse5 == null || (childPermissionsScreen2 = childPermissionResponse5.getChildPermissionsScreen()) == null || (titleAccessibility = childPermissionsScreen2.getTitleAccessibility()) == null) {
                ChildPermissionToggleViewModel childPermissionToggleViewModel6 = this.childPermissionToggleViewModel;
                if (childPermissionToggleViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                    childPermissionToggleViewModel6 = null;
                }
                MinorPermissionContentInfo childPermissionResponse6 = childPermissionToggleViewModel6.getChildPermissionResponse();
                if (childPermissionResponse6 != null && (childPermissionsScreen = childPermissionResponse6.getChildPermissionsScreen()) != null) {
                    title = childPermissionsScreen.getTitle();
                }
            } else {
                title = titleAccessibility;
            }
            titleTextView.setContentDescription(getString(i2, new Object[]{title}));
        }
        HeaderView headerView2 = this.headerView;
        if (headerView2 == null || (upNavigationButton = headerView2.getUpNavigationButton()) == null) {
            return;
        }
        upNavigationButton.setContentDescription(getString(R$string.accessibility_dismiss_button));
    }

    private final void permissionProcessState(ChildPermissionProcessViewState childPermissionProcessViewState) {
        if (Intrinsics.areEqual(childPermissionProcessViewState, ChildPermissionProcessViewState.Success.INSTANCE)) {
            hideLoaderInstantly();
            Integer num = this.flowType;
            int iOrdinal = ChildPermissionsFlowType.ACCOUNT_FLOW.ordinal();
            if (num != null && num.intValue() == iOrdinal) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            PinViewModel pinViewModel = this.pinViewModel;
            if (pinViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
                pinViewModel = null;
            }
            pinViewModel.onAuthenticationFinished();
            return;
        }
        if (Intrinsics.areEqual(childPermissionProcessViewState, ChildPermissionProcessViewState.GeneralError.INSTANCE)) {
            hideLoaderInstantly();
            showServiceErrorBanner(getString(R.string.child_permission_service_fail_error_message), getString(com.go.disney.disneycruise.onboard.pin.R.string.something_went_wrong_text));
        } else if (Intrinsics.areEqual(childPermissionProcessViewState, ChildPermissionProcessViewState.Loading.INSTANCE)) {
            showLoader();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Integer numValueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int i = R$id.upNavigationButton;
        if (numValueOf != null && numValueOf.intValue() == i) {
            if (this.isToggleChanged) {
                showSkipForNowDialog();
                return;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        int i2 = R.id.btn_done;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            setMinorPermission();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment$setMinorPermission$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChildPermissionToggleFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment$setMinorPermission$1", f = "ChildPermissionToggleFragment.kt", i = {}, l = {Constants.TWO_ONE_ONE_VALUE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChildPermissionToggleFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChildPermissionToggleViewModel childPermissionToggleViewModel = ChildPermissionToggleFragment.this.childPermissionToggleViewModel;
                if (childPermissionToggleViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
                    childPermissionToggleViewModel = null;
                }
                this.label = 1;
                if (childPermissionToggleViewModel.setMinorPermissions$dcl_onboard_child_permissions_release(this) == coroutine_suspended) {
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

    private final void setMinorPermission() {
        ChildPermissionToggleViewModel childPermissionToggleViewModel = this.childPermissionToggleViewModel;
        if (childPermissionToggleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
            childPermissionToggleViewModel = null;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(childPermissionToggleViewModel), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionBaseFragment
    protected void trackState() {
        ChildPermissionToggleViewModel childPermissionToggleViewModel = this.childPermissionToggleViewModel;
        if (childPermissionToggleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
            childPermissionToggleViewModel = null;
        }
        childPermissionToggleViewModel.trackStateAnalytics$dcl_onboard_child_permissions_release();
    }

    private final void processPinScreenResult(boolean value) {
        if (value) {
            OnLinkStateroomListener onLinkStateroomListener = this.mListener;
            if (onLinkStateroomListener != null) {
                onLinkStateroomListener.onPinFlowStarted();
                return;
            }
            return;
        }
        proceedLogin();
    }

    private final void proceedLogin() {
        OnLinkStateroomListener onLinkStateroomListener = this.mListener;
        if (onLinkStateroomListener != null) {
            onLinkStateroomListener.onAuthenticated();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof OnLinkStateroomListener) {
            this.mListener = (OnLinkStateroomListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement OnLinkStateroomListener");
    }

    private final void showSkipForNowDialog() {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(requireContext()).setTitle(R.string.child_permission_skip_dialog_title).setMessage(R.string.child_permission_skip_dialog_message).setCancelable(false).setPositiveButton(R.string.dialog_skip, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChildPermissionToggleFragment.showSkipForNowDialog$lambda$4(this.f$0, dialogInterface, i);
            }
        }).setNegativeButton(R$string.dcl_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChildPermissionToggleFragment.showSkipForNowDialog$lambda$5(this.f$0, dialogInterface, i);
            }
        }).create();
        alertDialogCreate.show();
        alertDialogCreate.getButton(-1).setAllCaps(false);
        alertDialogCreate.getButton(-2).setAllCaps(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSkipForNowDialog$lambda$4(ChildPermissionToggleFragment childPermissionToggleFragment, DialogInterface dialogInterface, int i) {
        ChildPermissionToggleViewModel childPermissionToggleViewModel = childPermissionToggleFragment.childPermissionToggleViewModel;
        PinViewModel pinViewModel = null;
        if (childPermissionToggleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
            childPermissionToggleViewModel = null;
        }
        childPermissionToggleViewModel.onSkipConfirm$dcl_onboard_child_permissions_release();
        Integer num = childPermissionToggleFragment.flowType;
        int iOrdinal = ChildPermissionsFlowType.ACCOUNT_FLOW.ordinal();
        if (num != null && num.intValue() == iOrdinal) {
            FragmentActivity activity = childPermissionToggleFragment.getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        PinViewModel pinViewModel2 = childPermissionToggleFragment.pinViewModel;
        if (pinViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
        } else {
            pinViewModel = pinViewModel2;
        }
        pinViewModel.onAuthenticationFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSkipForNowDialog$lambda$5(ChildPermissionToggleFragment childPermissionToggleFragment, DialogInterface dialogInterface, int i) {
        ChildPermissionToggleViewModel childPermissionToggleViewModel = childPermissionToggleFragment.childPermissionToggleViewModel;
        if (childPermissionToggleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
            childPermissionToggleViewModel = null;
        }
        childPermissionToggleViewModel.onSkipCancel$dcl_onboard_child_permissions_release();
        dialogInterface.cancel();
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionToggleAdapter.OnClickChildPrivacyDisclosureListener
    public void onChildPrivacyDisclosureClick() {
        ChildPermissionToggleAdapter childPermissionToggleAdapter = this.adapter;
        ChildPermissionToggleViewModel childPermissionToggleViewModel = null;
        if (childPermissionToggleAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            childPermissionToggleAdapter = null;
        }
        ChildPermissionsScreen.Apps childPermissionsScreen = childPermissionToggleAdapter.getChildPermissionsScreen();
        if (childPermissionsScreen != null) {
            ChildPermissionToggleViewModel childPermissionToggleViewModel2 = this.childPermissionToggleViewModel;
            if (childPermissionToggleViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
            } else {
                childPermissionToggleViewModel = childPermissionToggleViewModel2;
            }
            childPermissionToggleViewModel.privacyDisclosure$dcl_onboard_child_permissions_release(childPermissionsScreen);
        }
        OnLinkStateroomListener onLinkStateroomListener = this.mListener;
        if (onLinkStateroomListener != null) {
            onLinkStateroomListener.onChildPrivacyDisclosure();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionToggleAdapter.OnClickChildPrivacyDisclosureListener
    public void onToggleChange() {
        this.isToggleChanged = true;
        Button button = this.doneButton;
        if (button != null) {
            button.setEnabled(true);
        }
    }

    private final void showLoader() {
        Button button = this.doneButton;
        if (button != null) {
            button.setEnabled(false);
        }
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.show();
        }
    }

    private final void hideLoaderInstantly() {
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.instantDismiss();
        }
        Button button = this.doneButton;
        if (button != null) {
            button.setEnabled(true);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
        super.onNetworkConnectivityLost();
        ChildPermissionToggleViewModel childPermissionToggleViewModel = this.childPermissionToggleViewModel;
        if (childPermissionToggleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionToggleViewModel");
            childPermissionToggleViewModel = null;
        }
        childPermissionToggleViewModel.childPermissionConnectionErrorAction$dcl_onboard_child_permissions_release();
    }

    /* JADX INFO: compiled from: ChildPermissionToggleFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPermissionToggleFragment$Companion;", "", "<init>", "()V", "KEY_ARGS_FLOW", "", "KEY_DONE_CTA", "KEY_SKIP_FOR_NOW_CTA", "newInstance", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPermissionToggleFragment;", "flowType", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionsFlowType;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChildPermissionToggleFragment newInstance(ChildPermissionsFlowType flowType) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            Bundle bundle = new Bundle();
            bundle.putInt(ChildPermissionToggleFragment.KEY_ARGS_FLOW, flowType.ordinal());
            ChildPermissionToggleFragment childPermissionToggleFragment = new ChildPermissionToggleFragment();
            childPermissionToggleFragment.setArguments(bundle);
            return childPermissionToggleFragment;
        }
    }
}
