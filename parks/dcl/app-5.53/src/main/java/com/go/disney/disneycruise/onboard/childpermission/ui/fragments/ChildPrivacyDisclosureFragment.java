package com.go.disney.disneycruise.onboard.childpermission.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.TextItemModel;
import com.go.disney.disneycruise.onboard.childpermission.R;
import com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponentProvider;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionsFlowType;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.MinorPermissionContent;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.PrivacyDisclosureViewModel;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.PrivacyDisclosureViewModelFactory;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyDisclosure;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyDisclosureDetailsScreen;
import com.go.disney.disneycruise.util.DialogUtils;
import com.go.disney.disneycruise.widget.HeaderLayout;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChildPrivacyDisclosureFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0014J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J\u0012\u0010!\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPrivacyDisclosureFragment;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPermissionBaseFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "privacyDisclosureViewModel", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/PrivacyDisclosureViewModel;", "privacyDisclosureViewModelFactory", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/PrivacyDisclosureViewModelFactory;", "getPrivacyDisclosureViewModelFactory", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/PrivacyDisclosureViewModelFactory;", "setPrivacyDisclosureViewModelFactory", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/PrivacyDisclosureViewModelFactory;)V", "flowType", "", "Ljava/lang/Integer;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "trackState", "setupHeaderView", "headerLayout", "Lcom/go/disney/disneycruise/widget/HeaderLayout;", "setWidgetText", "setAccessibility", "onClick", "v", "Companion", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPrivacyDisclosureFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPrivacyDisclosureFragment.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPrivacyDisclosureFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
public final class ChildPrivacyDisclosureFragment extends ChildPermissionBaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_ARGS_FLOW = "argFlow";
    private Integer flowType;
    private PrivacyDisclosureViewModel privacyDisclosureViewModel;

    @Inject
    public PrivacyDisclosureViewModelFactory privacyDisclosureViewModelFactory;

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final PrivacyDisclosureViewModelFactory getPrivacyDisclosureViewModelFactory() {
        PrivacyDisclosureViewModelFactory privacyDisclosureViewModelFactory = this.privacyDisclosureViewModelFactory;
        if (privacyDisclosureViewModelFactory != null) {
            return privacyDisclosureViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModelFactory");
        return null;
    }

    public final void setPrivacyDisclosureViewModelFactory(PrivacyDisclosureViewModelFactory privacyDisclosureViewModelFactory) {
        Intrinsics.checkNotNullParameter(privacyDisclosureViewModelFactory, "<set-?>");
        this.privacyDisclosureViewModelFactory = privacyDisclosureViewModelFactory;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_child_privacy_disclosure, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.flowType = arguments != null ? Integer.valueOf(arguments.getInt(KEY_ARGS_FLOW)) : null;
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponentProvider");
        ((ChildPermissionsComponentProvider) application).provideChildPermissionsComponent().inject(this);
        this.privacyDisclosureViewModel = (PrivacyDisclosureViewModel) ViewModelProviders.of(this, getPrivacyDisclosureViewModelFactory()).get(PrivacyDisclosureViewModel.class);
        Object objFindViewById = view.findViewById(R.id.child_privacy_container);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        setupHeaderView((HeaderLayout) objFindViewById);
        setWidgetText();
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionBaseFragment
    protected void trackState() {
        PrivacyDisclosureViewModel privacyDisclosureViewModel = this.privacyDisclosureViewModel;
        if (privacyDisclosureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModel");
            privacyDisclosureViewModel = null;
        }
        privacyDisclosureViewModel.trackStateAnalytics$dcl_onboard_child_permissions_release();
    }

    private final void setupHeaderView(HeaderLayout headerLayout) {
        PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen;
        PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen2;
        String titleAccessibility;
        PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen3;
        headerLayout.getHeaderView().getUpNavigationButton().setOnClickListener(this);
        headerLayout.getHeaderView().setUpNavigationButtonEnabled(true);
        Integer num = this.flowType;
        int iOrdinal = ChildPermissionsFlowType.AUTHENTICATION_FLOW.ordinal();
        if (num != null && num.intValue() == iOrdinal) {
            headerLayout.getHeaderView().setUpNavigationButtonAsCloseButton(true);
        } else {
            headerLayout.getHeaderView().setUpNavigationButtonAsCloseButton(false);
        }
        MinorPermissionContent minorPermissionContent = MinorPermissionContent.INSTANCE;
        MinorPermissionContentInfo minorPermissionData = minorPermissionContent.getMinorPermissionData();
        String title = null;
        headerLayout.setHeaderText((minorPermissionData == null || (privacyDisclosureDetailsScreen3 = minorPermissionData.getPrivacyDisclosureDetailsScreen()) == null) ? null : privacyDisclosureDetailsScreen3.getTitle());
        TextView titleTextView = headerLayout.getHeaderView().getTitleTextView();
        int i = R$string.accessibility_label_comma_separate_heading;
        MinorPermissionContentInfo minorPermissionData2 = minorPermissionContent.getMinorPermissionData();
        if (minorPermissionData2 == null || (privacyDisclosureDetailsScreen2 = minorPermissionData2.getPrivacyDisclosureDetailsScreen()) == null || (titleAccessibility = privacyDisclosureDetailsScreen2.getTitleAccessibility()) == null) {
            MinorPermissionContentInfo minorPermissionData3 = minorPermissionContent.getMinorPermissionData();
            if (minorPermissionData3 != null && (privacyDisclosureDetailsScreen = minorPermissionData3.getPrivacyDisclosureDetailsScreen()) != null) {
                title = privacyDisclosureDetailsScreen.getTitle();
            }
        } else {
            title = titleAccessibility;
        }
        titleTextView.setContentDescription(getString(i, new Object[]{title}));
        headerLayout.getHeaderView().getUpNavigationButton().setContentDescription(getString(R$string.accessibility_dismiss_button));
    }

    private final void setWidgetText() {
        PrivacyDisclosure privacyDisclosure;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        PrivacyDisclosure privacyDisclosure2;
        Map<String, AssemblyButtonModel> ctas2;
        AssemblyButtonModel assemblyButtonModel2;
        PrivacyDisclosure privacyDisclosure3;
        Map<String, AssemblyButtonModel> ctas3;
        PrivacyDisclosure privacyDisclosure4;
        Map<String, AssemblyButtonModel> ctas4;
        AppCompatTextView appCompatTextViewFindViewById;
        PrivacyDisclosure privacyDisclosure5;
        ContentModel content;
        AppCompatTextView appCompatTextViewFindViewById2;
        PrivacyDisclosure privacyDisclosure6;
        ContentModel content2;
        View view = getView();
        String label = null;
        if (view != null && (appCompatTextViewFindViewById2 = view.findViewById(R.id.tvPdTitle)) != null) {
            PrivacyDisclosureViewModel privacyDisclosureViewModel = this.privacyDisclosureViewModel;
            if (privacyDisclosureViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModel");
                privacyDisclosureViewModel = null;
            }
            MinorPermissionContentInfo privacyScreenData = privacyDisclosureViewModel.getPrivacyScreenData();
            appCompatTextViewFindViewById2.setText((privacyScreenData == null || (privacyDisclosure6 = privacyScreenData.getPrivacyDisclosure()) == null || (content2 = privacyDisclosure6.getContent()) == null) ? null : content2.getTitle());
        }
        PrivacyDisclosureViewModel privacyDisclosureViewModel2 = this.privacyDisclosureViewModel;
        if (privacyDisclosureViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModel");
            privacyDisclosureViewModel2 = null;
        }
        MinorPermissionContentInfo privacyScreenData2 = privacyDisclosureViewModel2.getPrivacyScreenData();
        List<TextItemModel> descriptions = (privacyScreenData2 == null || (privacyDisclosure5 = privacyScreenData2.getPrivacyDisclosure()) == null || (content = privacyDisclosure5.getContent()) == null) ? null : content.getDescriptions();
        View view2 = getView();
        if (view2 != null && (appCompatTextViewFindViewById = view2.findViewById(R.id.tvPdContent)) != null) {
            appCompatTextViewFindViewById.setText(descriptions != null ? CollectionsKt.joinToString$default(descriptions, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ChildPrivacyDisclosureFragment.setWidgetText$lambda$0((TextItemModel) obj);
                }
            }, 30, (Object) null) : null);
        }
        setAccessibility();
        View view3 = getView();
        TextView textView = view3 != null ? (TextView) view3.findViewById(R.id.privacyPolicy_cta) : null;
        View view4 = getView();
        TextView textView2 = view4 != null ? (TextView) view4.findViewById(R.id.childrenOnlinePrivacyPolicy_cta) : null;
        int i = 8;
        if (textView != null) {
            MinorPermissionContentInfo minorPermissionData = MinorPermissionContent.INSTANCE.getMinorPermissionData();
            textView.setVisibility((minorPermissionData == null || (privacyDisclosure4 = minorPermissionData.getPrivacyDisclosure()) == null || (ctas4 = privacyDisclosure4.getCtas()) == null || !ctas4.containsKey("privacyPolicy")) ? 8 : 0);
        }
        if (textView2 != null) {
            MinorPermissionContentInfo minorPermissionData2 = MinorPermissionContent.INSTANCE.getMinorPermissionData();
            if (minorPermissionData2 != null && (privacyDisclosure3 = minorPermissionData2.getPrivacyDisclosure()) != null && (ctas3 = privacyDisclosure3.getCtas()) != null && ctas3.containsKey("childrensOnlinePrivacyPolicy")) {
                i = 0;
            }
            textView2.setVisibility(i);
        }
        if (textView != null) {
            MinorPermissionContentInfo minorPermissionData3 = MinorPermissionContent.INSTANCE.getMinorPermissionData();
            textView.setText((minorPermissionData3 == null || (privacyDisclosure2 = minorPermissionData3.getPrivacyDisclosure()) == null || (ctas2 = privacyDisclosure2.getCtas()) == null || (assemblyButtonModel2 = ctas2.get("privacyPolicy")) == null) ? null : assemblyButtonModel2.getLabel());
        }
        if (textView2 != null) {
            MinorPermissionContentInfo minorPermissionData4 = MinorPermissionContent.INSTANCE.getMinorPermissionData();
            if (minorPermissionData4 != null && (privacyDisclosure = minorPermissionData4.getPrivacyDisclosure()) != null && (ctas = privacyDisclosure.getCtas()) != null && (assemblyButtonModel = ctas.get("childrensOnlinePrivacyPolicy")) != null) {
                label = assemblyButtonModel.getLabel();
            }
            textView2.setText(label);
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ChildPrivacyDisclosureFragment.setWidgetText$lambda$3(this.f$0, view5);
                }
            });
        }
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ChildPrivacyDisclosureFragment.setWidgetText$lambda$6(this.f$0, view5);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence setWidgetText$lambda$0(TextItemModel textItemModel) {
        Intrinsics.checkNotNullParameter(textItemModel, "it");
        return String.valueOf(textItemModel.getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setWidgetText$lambda$3(ChildPrivacyDisclosureFragment childPrivacyDisclosureFragment, View view) {
        PrivacyDisclosure privacyDisclosure;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        String action;
        Context activity;
        PrivacyDisclosureViewModel privacyDisclosureViewModel = childPrivacyDisclosureFragment.privacyDisclosureViewModel;
        if (privacyDisclosureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModel");
            privacyDisclosureViewModel = null;
        }
        privacyDisclosureViewModel.trackActionPrivacyPolicyLinkButton$dcl_onboard_child_permissions_release();
        MinorPermissionContentInfo minorPermissionData = MinorPermissionContent.INSTANCE.getMinorPermissionData();
        if (minorPermissionData == null || (privacyDisclosure = minorPermissionData.getPrivacyDisclosure()) == null || (ctas = privacyDisclosure.getCtas()) == null || (assemblyButtonModel = ctas.get("privacyPolicy")) == null || (action = assemblyButtonModel.getAction()) == null || (activity = childPrivacyDisclosureFragment.getActivity()) == null) {
            return;
        }
        DialogUtils.INSTANCE.showBrowserAlertDialog(activity, action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setWidgetText$lambda$6(ChildPrivacyDisclosureFragment childPrivacyDisclosureFragment, View view) {
        PrivacyDisclosure privacyDisclosure;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        String action;
        Context activity;
        PrivacyDisclosureViewModel privacyDisclosureViewModel = childPrivacyDisclosureFragment.privacyDisclosureViewModel;
        if (privacyDisclosureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModel");
            privacyDisclosureViewModel = null;
        }
        privacyDisclosureViewModel.trackActionChildrenOnlinePrivacyPolicyLinkButton$dcl_onboard_child_permissions_release();
        MinorPermissionContentInfo minorPermissionData = MinorPermissionContent.INSTANCE.getMinorPermissionData();
        if (minorPermissionData == null || (privacyDisclosure = minorPermissionData.getPrivacyDisclosure()) == null || (ctas = privacyDisclosure.getCtas()) == null || (assemblyButtonModel = ctas.get("childrensOnlinePrivacyPolicy")) == null || (action = assemblyButtonModel.getAction()) == null || (activity = childPrivacyDisclosureFragment.getActivity()) == null) {
            return;
        }
        DialogUtils.INSTANCE.showBrowserAlertDialog(activity, action);
    }

    private final void setAccessibility() {
        String title;
        PrivacyDisclosure privacyDisclosure;
        ContentModel content;
        PrivacyDisclosure privacyDisclosure2;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        PrivacyDisclosure privacyDisclosure3;
        Map<String, AssemblyButtonModel> ctas2;
        AssemblyButtonModel assemblyButtonModel2;
        PrivacyDisclosure privacyDisclosure4;
        ContentModel contentAccessibility;
        List<TextItemModel> descriptions;
        PrivacyDisclosure privacyDisclosure5;
        ContentModel contentAccessibility2;
        PrivacyDisclosureViewModel privacyDisclosureViewModel = this.privacyDisclosureViewModel;
        String alt = null;
        if (privacyDisclosureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModel");
            privacyDisclosureViewModel = null;
        }
        MinorPermissionContentInfo privacyScreenData = privacyDisclosureViewModel.getPrivacyScreenData();
        if (privacyScreenData == null || (privacyDisclosure5 = privacyScreenData.getPrivacyDisclosure()) == null || (contentAccessibility2 = privacyDisclosure5.getContentAccessibility()) == null || (title = contentAccessibility2.getTitle()) == null) {
            PrivacyDisclosureViewModel privacyDisclosureViewModel2 = this.privacyDisclosureViewModel;
            if (privacyDisclosureViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModel");
                privacyDisclosureViewModel2 = null;
            }
            MinorPermissionContentInfo privacyScreenData2 = privacyDisclosureViewModel2.getPrivacyScreenData();
            title = (privacyScreenData2 == null || (privacyDisclosure = privacyScreenData2.getPrivacyDisclosure()) == null || (content = privacyDisclosure.getContent()) == null) ? null : content.getTitle();
        }
        PrivacyDisclosureViewModel privacyDisclosureViewModel3 = this.privacyDisclosureViewModel;
        if (privacyDisclosureViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModel");
            privacyDisclosureViewModel3 = null;
        }
        MinorPermissionContentInfo privacyScreenData3 = privacyDisclosureViewModel3.getPrivacyScreenData();
        String str = title + "\n" + ((privacyScreenData3 == null || (privacyDisclosure4 = privacyScreenData3.getPrivacyDisclosure()) == null || (contentAccessibility = privacyDisclosure4.getContentAccessibility()) == null || (descriptions = contentAccessibility.getDescriptions()) == null) ? null : CollectionsKt.joinToString$default(descriptions, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return ChildPrivacyDisclosureFragment.setAccessibility$lambda$7((TextItemModel) obj);
            }
        }, 30, (Object) null));
        View view = getView();
        TextView textView = view != null ? (TextView) view.findViewById(R.id.privacyPolicy_cta) : null;
        View view2 = getView();
        ConstraintLayout constraintLayoutFindViewById = view2 != null ? view2.findViewById(R.id.privacyMainCl) : null;
        View view3 = getView();
        TextView textView2 = view3 != null ? (TextView) view3.findViewById(R.id.childrenOnlinePrivacyPolicy_cta) : null;
        if (constraintLayoutFindViewById != null) {
            constraintLayoutFindViewById.setContentDescription(str);
        }
        if (textView != null) {
            int i = R$string.accessibility_label_comma_separate_link;
            MinorPermissionContentInfo minorPermissionData = MinorPermissionContent.INSTANCE.getMinorPermissionData();
            textView.setContentDescription(getString(i, new Object[]{(minorPermissionData == null || (privacyDisclosure3 = minorPermissionData.getPrivacyDisclosure()) == null || (ctas2 = privacyDisclosure3.getCtas()) == null || (assemblyButtonModel2 = ctas2.get("privacyPolicy")) == null) ? null : assemblyButtonModel2.getAlt()}));
        }
        if (textView2 != null) {
            int i2 = R$string.accessibility_label_comma_separate_link;
            MinorPermissionContentInfo minorPermissionData2 = MinorPermissionContent.INSTANCE.getMinorPermissionData();
            if (minorPermissionData2 != null && (privacyDisclosure2 = minorPermissionData2.getPrivacyDisclosure()) != null && (ctas = privacyDisclosure2.getCtas()) != null && (assemblyButtonModel = ctas.get("childrensOnlinePrivacyPolicy")) != null) {
                alt = assemblyButtonModel.getAlt();
            }
            textView2.setContentDescription(getString(i2, new Object[]{alt}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence setAccessibility$lambda$7(TextItemModel textItemModel) {
        Intrinsics.checkNotNullParameter(textItemModel, "it");
        String text = textItemModel.getText();
        return text == null ? "" : text;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        PrivacyDisclosureViewModel privacyDisclosureViewModel = null;
        Integer numValueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int i = R$id.upNavigationButton;
        if (numValueOf != null && numValueOf.intValue() == i) {
            PrivacyDisclosureViewModel privacyDisclosureViewModel2 = this.privacyDisclosureViewModel;
            if (privacyDisclosureViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("privacyDisclosureViewModel");
            } else {
                privacyDisclosureViewModel = privacyDisclosureViewModel2;
            }
            privacyDisclosureViewModel.trackActionNavigationButton$dcl_onboard_child_permissions_release();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }
    }

    /* JADX INFO: compiled from: ChildPrivacyDisclosureFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPrivacyDisclosureFragment$Companion;", "", "<init>", "()V", "KEY_ARGS_FLOW", "", "newInstance", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPrivacyDisclosureFragment;", "flowType", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionsFlowType;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChildPrivacyDisclosureFragment newInstance(ChildPermissionsFlowType flowType) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            Bundle bundle = new Bundle();
            bundle.putInt(ChildPrivacyDisclosureFragment.KEY_ARGS_FLOW, flowType.ordinal());
            ChildPrivacyDisclosureFragment childPrivacyDisclosureFragment = new ChildPrivacyDisclosureFragment();
            childPrivacyDisclosureFragment.setArguments(bundle);
            return childPrivacyDisclosureFragment;
        }
    }
}
