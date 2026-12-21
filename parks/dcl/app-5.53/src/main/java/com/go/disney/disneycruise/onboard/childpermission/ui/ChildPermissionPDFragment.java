package com.go.disney.disneycruise.onboard.childpermission.ui;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.onboard.childpermission.R;
import com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponentProvider;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionScreenAdapter;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenTermsConditionDA;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionBaseFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionsFlowType;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionViewModel;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionViewModelFactory;
import com.go.disney.disneycruise.onboard.model.AcceptanceResponse;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyInterstitialScreen;
import com.go.disney.disneycruise.onboard.pin.data.model.PinUiModel;
import com.go.disney.disneycruise.onboard.pin.di.InjectorKt;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel;
import com.go.disney.disneycruise.util.DialogUtils;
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

/* JADX INFO: compiled from: ChildPermissionPDFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 G2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001GB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)H\u0016J&\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020+2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0018\u00102\u001a\u00020$2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u00020$H\u0002J\b\u00106\u001a\u00020$H\u0002J\b\u00107\u001a\u00020$H\u0002J\u0012\u00108\u001a\u00020$2\b\u00109\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010:\u001a\u00020$2\b\u0010:\u001a\u0004\u0018\u00010;H\u0002J\b\u0010<\u001a\u00020$H\u0002J\b\u0010=\u001a\u00020$H\u0002J\b\u0010>\u001a\u00020$H\u0002J\u0010\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020\u0010H\u0002J\b\u0010A\u001a\u00020$H\u0002J\b\u0010B\u001a\u00020$H\u0014J\u0012\u0010C\u001a\u00020$2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0012\u0010F\u001a\u00020$2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/ChildPermissionPDFragment;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPermissionBaseFragment;", "Landroid/view/View$OnClickListener;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$OnClickPrivacyPolicyLinkListener;", "<init>", "()V", "setPermissionButton", "Landroid/widget/Button;", "skipNowCTA", "Landroid/widget/TextView;", "setPermissionTermsCondition", "headerView", "Lcom/go/disney/disneycruise/widget/HeaderView;", "loaderDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "isSkip", "", "closeCTA", "pinViewModel", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;", "mListener", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/listener/OnLinkStateroomListener;", "flowType", "", "Ljava/lang/Integer;", "childPermissionViewModel", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModel;", "childPermissionViewModelFactory", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModelFactory;", "getChildPermissionViewModelFactory", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModelFactory;", "setChildPermissionViewModelFactory", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModelFactory;)V", "adapter", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionScreenAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setUserAcceptance", "status", "", "setUpHeader", "updateWidgetText", "setAccessibility", "onClick", "v", "acceptanceProcessStatus", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModel$AcceptanceProcessViewState;", "showLoader", "hideLoader", "hideLoaderInstantly", "processPinScreenResult", "value", "proceedLogin", "trackState", "onPrivacyPolicyLinkClick", "assemblyButtonModel", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "onChildrenOnlinePrivacyPolicyLinkClick", "Companion", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionPDFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionPDFragment.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/ChildPermissionPDFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1#2:300\n*E\n"})
public final class ChildPermissionPDFragment extends ChildPermissionBaseFragment implements View.OnClickListener, ChildPermissionScreenTermsConditionDA.OnClickPrivacyPolicyLinkListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_ARGS_FLOW = "argFlow";
    private static final String KEY_SET_PERMISSIONS_CTA = "setPermissionsButton";
    private static final String KEY_SKIP_FOR_NOW_LINK_CTA = "skipForNowLink";
    private ChildPermissionScreenAdapter adapter;
    private ChildPermissionViewModel childPermissionViewModel;

    @Inject
    public ChildPermissionViewModelFactory childPermissionViewModelFactory;
    private TextView closeCTA;
    private Integer flowType;
    private HeaderView headerView;
    private boolean isSkip;
    private ContentLoadingDialog loaderDialog;
    private OnLinkStateroomListener mListener;
    private PinViewModel pinViewModel;
    private Button setPermissionButton;
    private TextView setPermissionTermsCondition;
    private TextView skipNowCTA;

    /* JADX INFO: compiled from: ChildPermissionPDFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChildPermissionViewModel.AcceptanceProcessViewState.values().length];
            try {
                iArr[ChildPermissionViewModel.AcceptanceProcessViewState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChildPermissionViewModel.AcceptanceProcessViewState.UNAUTHORIZED_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChildPermissionViewModel.AcceptanceProcessViewState.GENERAL_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChildPermissionViewModel.AcceptanceProcessViewState.INTERNAL_SERVER_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final ChildPermissionViewModelFactory getChildPermissionViewModelFactory() {
        ChildPermissionViewModelFactory childPermissionViewModelFactory = this.childPermissionViewModelFactory;
        if (childPermissionViewModelFactory != null) {
            return childPermissionViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModelFactory");
        return null;
    }

    public final void setChildPermissionViewModelFactory(ChildPermissionViewModelFactory childPermissionViewModelFactory) {
        Intrinsics.checkNotNullParameter(childPermissionViewModelFactory, "<set-?>");
        this.childPermissionViewModelFactory = childPermissionViewModelFactory;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponentProvider");
        ((ChildPermissionsComponentProvider) application).provideChildPermissionsComponent().inject(this);
        this.childPermissionViewModel = (ChildPermissionViewModel) ViewModelProviders.of(this, getChildPermissionViewModelFactory()).get(ChildPermissionViewModel.class);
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

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_child_permission_privacy_disclosure, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        PinViewModel pinViewModel = null;
        this.flowType = arguments != null ? Integer.valueOf(arguments.getInt(KEY_ARGS_FLOW)) : null;
        this.stackListener.showHeader(8);
        this.headerView = (HeaderView) view.findViewById(R.id.header_view);
        this.setPermissionButton = (Button) view.findViewById(R.id.btn_set_permission);
        this.skipNowCTA = (TextView) view.findViewById(R.id.tv_skipNow);
        this.setPermissionTermsCondition = (TextView) view.findViewById(R.id.tv_set_permission_tc);
        TextView textView = (TextView) view.findViewById(R.id.tvClose);
        this.closeCTA = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.child_permission_tc_recycleView);
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        recyclerViewFindViewById.setLayoutManager(linearLayoutManager);
        setUpHeader();
        updateWidgetText();
        RecyclerView.Adapter adapter = this.adapter;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            adapter = null;
        }
        recyclerViewFindViewById.setAdapter(adapter);
        recyclerViewFindViewById.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment.onViewCreated.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1 */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r0v6 */
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                TextView textView2;
                TextView textView3;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                ?? r0 = 0;
                ?? r1 = 0;
                if (linearLayoutManager.findFirstVisibleItemPosition() > 0) {
                    HeaderView headerView = this.headerView;
                    if (headerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("headerView");
                    } else {
                        r1 = headerView;
                    }
                    r1.setVisibility(0);
                    Integer num = this.flowType;
                    int iOrdinal = ChildPermissionsFlowType.ACCOUNT_FLOW.ordinal();
                    if (num == null || num.intValue() != iOrdinal || (textView3 = this.closeCTA) == null) {
                        return;
                    }
                    textView3.setVisibility(8);
                    return;
                }
                HeaderView headerView2 = this.headerView;
                if (headerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerView");
                } else {
                    r0 = headerView2;
                }
                r0.setVisibility(8);
                Integer num2 = this.flowType;
                int iOrdinal2 = ChildPermissionsFlowType.ACCOUNT_FLOW.ordinal();
                if (num2 == null || num2.intValue() != iOrdinal2 || (textView2 = this.closeCTA) == null) {
                    return;
                }
                textView2.setVisibility(0);
            }
        });
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(getContext());
        contentLoadingDialog.setMessage(R.string.loading);
        contentLoadingDialog.setCancelable(false);
        contentLoadingDialog.setPosition(ContentLoadingDialog.Position.CENTER);
        this.loaderDialog = contentLoadingDialog;
        Button button = this.setPermissionButton;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChildPermissionPDFragment.onViewCreated$lambda$1(this.f$0, view2);
                }
            });
        }
        TextView textView2 = this.skipNowCTA;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChildPermissionPDFragment.onViewCreated$lambda$2(this.f$0, view2);
                }
            });
        }
        ChildPermissionViewModel childPermissionViewModel = this.childPermissionViewModel;
        if (childPermissionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel = null;
        }
        MediatorLiveData<ChildPermissionViewModel.AcceptanceProcessViewState> acceptanceProcessViewStateLiveData = childPermissionViewModel.getAcceptanceProcessViewStateLiveData();
        if (acceptanceProcessViewStateLiveData != null) {
            acceptanceProcessViewStateLiveData.observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment$$ExternalSyntheticLambda2
                public final void onChanged(Object obj) {
                    ChildPermissionPDFragment.onViewCreated$lambda$3(this.f$0, (ChildPermissionViewModel.AcceptanceProcessViewState) obj);
                }
            });
        }
        PinViewModel pinViewModel2 = (PinViewModel) ViewModelProviders.of(this, InjectorKt.getPinComponent(this).providePinViewModelFactory()).get(PinViewModel.class);
        this.pinViewModel = pinViewModel2;
        if (pinViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
        } else {
            pinViewModel = pinViewModel2;
        }
        pinViewModel.getActionsLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                ChildPermissionPDFragment.onViewCreated$lambda$4(this.f$0, (PinUiModel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(ChildPermissionPDFragment childPermissionPDFragment, View view) {
        ChildPermissionViewModel childPermissionViewModel = childPermissionPDFragment.childPermissionViewModel;
        if (childPermissionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel = null;
        }
        childPermissionViewModel.trackActionSetAppPermissionsCta$dcl_onboard_child_permissions_release();
        childPermissionPDFragment.setUserAcceptance(false, AcceptanceResponse.ACCEPTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(ChildPermissionPDFragment childPermissionPDFragment, View view) {
        ChildPermissionViewModel childPermissionViewModel = childPermissionPDFragment.childPermissionViewModel;
        if (childPermissionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel = null;
        }
        childPermissionViewModel.trackActionSkipForNowCta$dcl_onboard_child_permissions_release();
        childPermissionPDFragment.setUserAcceptance(true, AcceptanceResponse.VIEWED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(ChildPermissionPDFragment childPermissionPDFragment, ChildPermissionViewModel.AcceptanceProcessViewState acceptanceProcessViewState) {
        Intrinsics.checkNotNullParameter(acceptanceProcessViewState, "it");
        childPermissionPDFragment.acceptanceProcessStatus(acceptanceProcessViewState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(ChildPermissionPDFragment childPermissionPDFragment, PinUiModel pinUiModel) {
        if (pinUiModel instanceof PinUiModel.ShowPinCreation) {
            childPermissionPDFragment.processPinScreenResult(((PinUiModel.ShowPinCreation) pinUiModel).getLaunch());
        }
    }

    private final void setUserAcceptance(boolean isSkip, String status) {
        showLoader();
        this.isSkip = isSkip;
        ChildPermissionViewModel childPermissionViewModel = this.childPermissionViewModel;
        if (childPermissionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel = null;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(childPermissionViewModel), (CoroutineContext) null, (CoroutineStart) null, new C05931(status, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment$setUserAcceptance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChildPermissionPDFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment$setUserAcceptance$1", f = "ChildPermissionPDFragment.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    static final class C05931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05931(String str, Continuation<? super C05931> continuation) {
            super(2, continuation);
            this.$status = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChildPermissionPDFragment.this.new C05931(this.$status, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChildPermissionViewModel childPermissionViewModel = ChildPermissionPDFragment.this.childPermissionViewModel;
                if (childPermissionViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
                    childPermissionViewModel = null;
                }
                String str = this.$status;
                this.label = 1;
                if (childPermissionViewModel.setUserAcceptance(str, this) == coroutine_suspended) {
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

    private final void setUpHeader() {
        PrivacyInterstitialScreen privacyInterstitialScreen;
        PrivacyInterstitialScreen.Footer footer;
        ChildPermissionViewModel childPermissionViewModel = this.childPermissionViewModel;
        HeaderView headerView = null;
        if (childPermissionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel = null;
        }
        MinorPermissionContentInfo childPermissionResponse = childPermissionViewModel.getChildPermissionResponse();
        String notes = (childPermissionResponse == null || (privacyInterstitialScreen = childPermissionResponse.getPrivacyInterstitialScreen()) == null || (footer = privacyInterstitialScreen.getFooter()) == null) ? null : footer.getNotes();
        Integer num = this.flowType;
        int iOrdinal = ChildPermissionsFlowType.ACCOUNT_FLOW.ordinal();
        if (num != null && num.intValue() == iOrdinal) {
            HeaderView headerView2 = this.headerView;
            if (headerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
                headerView2 = null;
            }
            headerView2.setUpNavigationButtonEnabled(true);
            TextView textView = this.skipNowCTA;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.setPermissionTermsCondition;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            HeaderView headerView3 = this.headerView;
            if (headerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
                headerView3 = null;
            }
            TextView upNavigationButton = headerView3.getUpNavigationButton();
            if (upNavigationButton != null) {
                upNavigationButton.setOnClickListener(this);
            }
            HeaderView headerView4 = this.headerView;
            if (headerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
            } else {
                headerView = headerView4;
            }
            headerView.setUpNavigationButtonAsCloseButton(true);
            return;
        }
        HeaderView headerView5 = this.headerView;
        if (headerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        } else {
            headerView = headerView5;
        }
        headerView.setUpNavigationButtonEnabled(false);
        TextView textView3 = this.closeCTA;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.skipNowCTA;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        if (notes == null || notes.length() == 0) {
            TextView textView5 = this.setPermissionTermsCondition;
            if (textView5 != null) {
                textView5.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView6 = this.setPermissionTermsCondition;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
    }

    private final void updateWidgetText() {
        PrivacyInterstitialScreen privacyInterstitialScreen;
        ContentModel content;
        PrivacyInterstitialScreen privacyInterstitialScreen2;
        PrivacyInterstitialScreen.Footer footer;
        PrivacyInterstitialScreen privacyInterstitialScreen3;
        PrivacyInterstitialScreen.Footer footer2;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        PrivacyInterstitialScreen privacyInterstitialScreen4;
        PrivacyInterstitialScreen.Footer footer3;
        Map<String, AssemblyButtonModel> ctas2;
        AssemblyButtonModel assemblyButtonModel2;
        Button button = this.setPermissionButton;
        ChildPermissionViewModel childPermissionViewModel = null;
        if (button != null) {
            ChildPermissionViewModel childPermissionViewModel2 = this.childPermissionViewModel;
            if (childPermissionViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
                childPermissionViewModel2 = null;
            }
            MinorPermissionContentInfo childPermissionResponse = childPermissionViewModel2.getChildPermissionResponse();
            button.setText((childPermissionResponse == null || (privacyInterstitialScreen4 = childPermissionResponse.getPrivacyInterstitialScreen()) == null || (footer3 = privacyInterstitialScreen4.getFooter()) == null || (ctas2 = footer3.getCtas()) == null || (assemblyButtonModel2 = ctas2.get(KEY_SET_PERMISSIONS_CTA)) == null) ? null : assemblyButtonModel2.getLabel());
        }
        TextView textView = this.skipNowCTA;
        if (textView != null) {
            ChildPermissionViewModel childPermissionViewModel3 = this.childPermissionViewModel;
            if (childPermissionViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
                childPermissionViewModel3 = null;
            }
            MinorPermissionContentInfo childPermissionResponse2 = childPermissionViewModel3.getChildPermissionResponse();
            textView.setText((childPermissionResponse2 == null || (privacyInterstitialScreen3 = childPermissionResponse2.getPrivacyInterstitialScreen()) == null || (footer2 = privacyInterstitialScreen3.getFooter()) == null || (ctas = footer2.getCtas()) == null || (assemblyButtonModel = ctas.get(KEY_SKIP_FOR_NOW_LINK_CTA)) == null) ? null : assemblyButtonModel.getLabel());
        }
        TextView textView2 = this.setPermissionTermsCondition;
        if (textView2 != null) {
            ChildPermissionViewModel childPermissionViewModel4 = this.childPermissionViewModel;
            if (childPermissionViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
                childPermissionViewModel4 = null;
            }
            MinorPermissionContentInfo childPermissionResponse3 = childPermissionViewModel4.getChildPermissionResponse();
            textView2.setText((childPermissionResponse3 == null || (privacyInterstitialScreen2 = childPermissionResponse3.getPrivacyInterstitialScreen()) == null || (footer = privacyInterstitialScreen2.getFooter()) == null) ? null : footer.getNotes());
        }
        HeaderView headerView = this.headerView;
        if (headerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            headerView = null;
        }
        TextView titleTextView = headerView.getTitleTextView();
        ChildPermissionViewModel childPermissionViewModel5 = this.childPermissionViewModel;
        if (childPermissionViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel5 = null;
        }
        MinorPermissionContentInfo childPermissionResponse4 = childPermissionViewModel5.getChildPermissionResponse();
        titleTextView.setText((childPermissionResponse4 == null || (privacyInterstitialScreen = childPermissionResponse4.getPrivacyInterstitialScreen()) == null || (content = privacyInterstitialScreen.getContent()) == null) ? null : content.getTitle());
        setAccessibility();
        ChildPermissionViewModel childPermissionViewModel6 = this.childPermissionViewModel;
        if (childPermissionViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
        } else {
            childPermissionViewModel = childPermissionViewModel6;
        }
        MinorPermissionContentInfo childPermissionResponse5 = childPermissionViewModel.getChildPermissionResponse();
        if (childPermissionResponse5 != null) {
            this.adapter = new ChildPermissionScreenAdapter(childPermissionResponse5, this);
        }
    }

    private final void setAccessibility() {
        String title;
        PrivacyInterstitialScreen privacyInterstitialScreen;
        ContentModel content;
        PrivacyInterstitialScreen privacyInterstitialScreen2;
        ContentModel contentAccessibility;
        String notes;
        PrivacyInterstitialScreen privacyInterstitialScreen3;
        PrivacyInterstitialScreen.Footer footer;
        PrivacyInterstitialScreen privacyInterstitialScreen4;
        PrivacyInterstitialScreen.Footer footer2;
        PrivacyInterstitialScreen privacyInterstitialScreen5;
        PrivacyInterstitialScreen.Footer footer3;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        PrivacyInterstitialScreen privacyInterstitialScreen6;
        PrivacyInterstitialScreen.Footer footer4;
        Map<String, AssemblyButtonModel> ctas2;
        AssemblyButtonModel assemblyButtonModel2;
        Button button = this.setPermissionButton;
        HeaderView headerView = null;
        if (button != null) {
            ChildPermissionViewModel childPermissionViewModel = this.childPermissionViewModel;
            if (childPermissionViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
                childPermissionViewModel = null;
            }
            MinorPermissionContentInfo childPermissionResponse = childPermissionViewModel.getChildPermissionResponse();
            button.setContentDescription((childPermissionResponse == null || (privacyInterstitialScreen6 = childPermissionResponse.getPrivacyInterstitialScreen()) == null || (footer4 = privacyInterstitialScreen6.getFooter()) == null || (ctas2 = footer4.getCtas()) == null || (assemblyButtonModel2 = ctas2.get(KEY_SET_PERMISSIONS_CTA)) == null) ? null : assemblyButtonModel2.getLabel());
        }
        TextView textView = this.skipNowCTA;
        if (textView != null) {
            int i = com.disney.wdpro.R.string.accessibility_dashboard_link;
            ChildPermissionViewModel childPermissionViewModel2 = this.childPermissionViewModel;
            if (childPermissionViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
                childPermissionViewModel2 = null;
            }
            MinorPermissionContentInfo childPermissionResponse2 = childPermissionViewModel2.getChildPermissionResponse();
            textView.setContentDescription(getString(i, new Object[]{(childPermissionResponse2 == null || (privacyInterstitialScreen5 = childPermissionResponse2.getPrivacyInterstitialScreen()) == null || (footer3 = privacyInterstitialScreen5.getFooter()) == null || (ctas = footer3.getCtas()) == null || (assemblyButtonModel = ctas.get(KEY_SKIP_FOR_NOW_LINK_CTA)) == null) ? null : assemblyButtonModel.getLabel()}));
        }
        TextView textView2 = this.setPermissionTermsCondition;
        if (textView2 != null) {
            ChildPermissionViewModel childPermissionViewModel3 = this.childPermissionViewModel;
            if (childPermissionViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
                childPermissionViewModel3 = null;
            }
            MinorPermissionContentInfo childPermissionResponse3 = childPermissionViewModel3.getChildPermissionResponse();
            if (childPermissionResponse3 == null || (privacyInterstitialScreen4 = childPermissionResponse3.getPrivacyInterstitialScreen()) == null || (footer2 = privacyInterstitialScreen4.getFooter()) == null || (notes = footer2.getNotesAccessibility()) == null) {
                ChildPermissionViewModel childPermissionViewModel4 = this.childPermissionViewModel;
                if (childPermissionViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
                    childPermissionViewModel4 = null;
                }
                MinorPermissionContentInfo childPermissionResponse4 = childPermissionViewModel4.getChildPermissionResponse();
                notes = (childPermissionResponse4 == null || (privacyInterstitialScreen3 = childPermissionResponse4.getPrivacyInterstitialScreen()) == null || (footer = privacyInterstitialScreen3.getFooter()) == null) ? null : footer.getNotes();
            }
            textView2.setContentDescription(notes);
        }
        HeaderView headerView2 = this.headerView;
        if (headerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            headerView2 = null;
        }
        TextView titleTextView = headerView2.getTitleTextView();
        int i2 = R$string.accessibility_label_comma_separate_heading;
        ChildPermissionViewModel childPermissionViewModel5 = this.childPermissionViewModel;
        if (childPermissionViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel5 = null;
        }
        MinorPermissionContentInfo childPermissionResponse5 = childPermissionViewModel5.getChildPermissionResponse();
        if (childPermissionResponse5 == null || (privacyInterstitialScreen2 = childPermissionResponse5.getPrivacyInterstitialScreen()) == null || (contentAccessibility = privacyInterstitialScreen2.getContentAccessibility()) == null || (title = contentAccessibility.getTitle()) == null) {
            ChildPermissionViewModel childPermissionViewModel6 = this.childPermissionViewModel;
            if (childPermissionViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
                childPermissionViewModel6 = null;
            }
            MinorPermissionContentInfo childPermissionResponse6 = childPermissionViewModel6.getChildPermissionResponse();
            title = (childPermissionResponse6 == null || (privacyInterstitialScreen = childPermissionResponse6.getPrivacyInterstitialScreen()) == null || (content = privacyInterstitialScreen.getContent()) == null) ? null : content.getTitle();
        }
        titleTextView.setContentDescription(getString(i2, new Object[]{title}));
        HeaderView headerView3 = this.headerView;
        if (headerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        } else {
            headerView = headerView3;
        }
        headerView.getUpNavigationButton().setContentDescription(getString(R$string.accessibility_dismiss_button));
        TextView textView3 = this.closeCTA;
        if (textView3 != null) {
            textView3.setContentDescription(getString(R$string.accessibility_dismiss_button));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Integer numValueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int i = R$id.upNavigationButton;
        if (numValueOf == null || numValueOf.intValue() != i) {
            int i2 = R.id.tvClose;
            if (numValueOf == null || numValueOf.intValue() != i2) {
                return;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void acceptanceProcessStatus(ChildPermissionViewModel.AcceptanceProcessViewState acceptanceProcessStatus) {
        int i = acceptanceProcessStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[acceptanceProcessStatus.ordinal()];
        if (i != 1) {
            if (i == 2) {
                hideLoaderInstantly();
                showGeneralServiceErrorBannerModal();
                return;
            } else {
                if (i == 3 || i == 4) {
                    hideLoaderInstantly();
                    showGeneralServiceErrorBannerModal();
                    return;
                }
                return;
            }
        }
        hideLoaderInstantly();
        if (this.isSkip) {
            PinViewModel pinViewModel = this.pinViewModel;
            if (pinViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
                pinViewModel = null;
            }
            pinViewModel.onAuthenticationFinished();
            return;
        }
        OnLinkStateroomListener onLinkStateroomListener = this.mListener;
        if (onLinkStateroomListener != null) {
            onLinkStateroomListener.onChildPermissionToggleStarted();
        }
    }

    private final void showLoader() {
        TextView textView = this.skipNowCTA;
        if (textView != null) {
            textView.setEnabled(false);
        }
        Button button = this.setPermissionButton;
        if (button != null) {
            button.setEnabled(false);
        }
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.show();
        }
    }

    private final void hideLoader() {
        TextView textView = this.skipNowCTA;
        if (textView != null) {
            textView.setEnabled(true);
        }
        Button button = this.setPermissionButton;
        if (button != null) {
            button.setEnabled(true);
        }
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.dismiss();
        }
    }

    private final void hideLoaderInstantly() {
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.instantDismiss();
        }
        TextView textView = this.skipNowCTA;
        if (textView != null) {
            textView.setEnabled(true);
        }
        Button button = this.setPermissionButton;
        if (button != null) {
            button.setEnabled(true);
        }
    }

    private final void processPinScreenResult(boolean value) {
        if (value) {
            hideLoader();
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
        hideLoader();
        OnLinkStateroomListener onLinkStateroomListener = this.mListener;
        if (onLinkStateroomListener != null) {
            onLinkStateroomListener.onAuthenticated();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionBaseFragment
    protected void trackState() {
        ChildPermissionViewModel childPermissionViewModel = this.childPermissionViewModel;
        if (childPermissionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel = null;
        }
        childPermissionViewModel.trackStateAnalytics$dcl_onboard_child_permissions_release();
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenTermsConditionDA.OnClickPrivacyPolicyLinkListener
    public void onPrivacyPolicyLinkClick(AssemblyButtonModel assemblyButtonModel) {
        String action;
        ChildPermissionViewModel childPermissionViewModel = this.childPermissionViewModel;
        if (childPermissionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel = null;
        }
        childPermissionViewModel.trackActionPrivacyPolicyLinkButton$dcl_onboard_child_permissions_release();
        if (assemblyButtonModel == null || (action = assemblyButtonModel.getAction()) == null) {
            return;
        }
        DialogUtils.INSTANCE.showBrowserAlertDialog(getContext(), action);
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenTermsConditionDA.OnClickPrivacyPolicyLinkListener
    public void onChildrenOnlinePrivacyPolicyLinkClick(AssemblyButtonModel assemblyButtonModel) {
        String action;
        ChildPermissionViewModel childPermissionViewModel = this.childPermissionViewModel;
        if (childPermissionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childPermissionViewModel");
            childPermissionViewModel = null;
        }
        childPermissionViewModel.trackActionChildrenOnlinePrivacyPolicyLinkButton$dcl_onboard_child_permissions_release();
        if (assemblyButtonModel == null || (action = assemblyButtonModel.getAction()) == null) {
            return;
        }
        DialogUtils.INSTANCE.showBrowserAlertDialog(getContext(), action);
    }

    /* JADX INFO: compiled from: ChildPermissionPDFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/ChildPermissionPDFragment$Companion;", "", "<init>", "()V", "KEY_ARGS_FLOW", "", "KEY_SET_PERMISSIONS_CTA", "KEY_SKIP_FOR_NOW_LINK_CTA", "newInstance", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/ChildPermissionPDFragment;", "flowType", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionsFlowType;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChildPermissionPDFragment newInstance(ChildPermissionsFlowType flowType) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            Bundle bundle = new Bundle();
            bundle.putInt(ChildPermissionPDFragment.KEY_ARGS_FLOW, flowType.ordinal());
            ChildPermissionPDFragment childPermissionPDFragment = new ChildPermissionPDFragment();
            childPermissionPDFragment.setArguments(bundle);
            return childPermissionPDFragment;
        }
    }
}
