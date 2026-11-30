package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestSection;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentEditRoomLocationRequestBinding;
import com.disney.wdpro.eservices_ui.olci.mvp.presenter.EditRequestsPresenter;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditRequestsViewModel;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAccessibilityUtils;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.disney.wdpro.support.input.PickerTextField;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 D2\u00020\u00012\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003:\u0001DB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0012¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0012¢\u0006\u0004\b\u0011\u0010\u0006J\u0019\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0006J\u0019\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\u0006J!\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u001c2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010\u0006J\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u0010\u0006J\u0019\u00101\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u0010\u0006J\u000f\u00106\u001a\u00020\u000eH\u0016¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u000eH\u0016¢\u0006\u0004\b7\u0010\u0006R\u0018\u00108\u001a\u0004\u0018\u00010+8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0012@\u0012X\u0092.¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditRequestsFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditRequestsView;", "Lcom/disney/wdpro/support/input/PickerTextField$a;", "", "<init>", "()V", "Lcom/disney/wdpro/support/input/PickerTextField;", "picker", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", ActivationAction.CONTENT, "", "title", "", "loadPickerContent", "(Lcom/disney/wdpro/support/input/PickerTextField;Ljava/util/List;Ljava/lang/String;)V", "setCheckBoxOnClickListener", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "setTitleAndContentDescription", "setContentInfo", "entry", "onSelectionChanged", "(Ljava/lang/Object;)V", "clearFirstRequest", "clearSecondRequest", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onDestroyView", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditRequestsViewModel;", "editRequestsViewModel", "setViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditRequestsViewModel;)V", "goBack", "accommodationProfile", "setFirstRequest", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;)V", "setSecondRequest", "setRoomReadyOverLocation", "updatePickersContent", "trackBackButton", "trackDismissButton", "viewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditRequestsViewModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditRequestsPresenter;", "presenter", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditRequestsPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditRequestsPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditRequestsPresenter;)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentEditRoomLocationRequestBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentEditRoomLocationRequestBinding;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditRequestsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditRequestsFragment.kt\ncom/disney/wdpro/eservices_ui/olci/ui/fragments/EditRequestsFragment\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,227:1\n37#2,2:228\n*S KotlinDebug\n*F\n+ 1 EditRequestsFragment.kt\ncom/disney/wdpro/eservices_ui/olci/ui/fragments/EditRequestsFragment\n*L\n193#1:228,2\n*E\n"})
public class EditRequestsFragment extends OlciBaseFragment implements EditRequestsView, PickerTextField.a<Object> {
    private FragmentEditRoomLocationRequestBinding binding;

    @Inject
    public EditRequestsPresenter presenter;

    @Nullable
    private EditRequestsViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditRequestsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditRequestsFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EditRequestsFragment newInstance() {
            return new EditRequestsFragment();
        }

        private Companion() {
        }
    }

    private void loadPickerContent(PickerTextField<Object> picker, List<? extends AccommodationProfile> content, String title) {
        picker.loadContent(content.toArray(new AccommodationProfile[0]), title, getContext());
    }

    @JvmStatic
    @NotNull
    public static final EditRequestsFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(EditRequestsFragment editRequestsFragment, FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding, View view) {
        EditRequestsPresenter presenter = editRequestsFragment.getPresenter();
        Object selectedEntry = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestOne.getSelectedEntry();
        AccommodationProfile accommodationProfile = selectedEntry instanceof AccommodationProfile ? (AccommodationProfile) selectedEntry : null;
        Object selectedEntry2 = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestTwo.getSelectedEntry();
        presenter.saveSelectedRequests(accommodationProfile, selectedEntry2 instanceof AccommodationProfile ? (AccommodationProfile) selectedEntry2 : null, Boolean.valueOf(fragmentEditRoomLocationRequestBinding.chkBoxRoomReadyOverLocation.f()));
    }

    private void setCheckBoxOnClickListener() {
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = this.binding;
        if (fragmentEditRoomLocationRequestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding = null;
        }
        DisneyCheckBox disneyCheckBox = fragmentEditRoomLocationRequestBinding.chkBoxRoomReadyOverLocation;
        int childCount = disneyCheckBox.getChildCount();
        for (int i = 0; i < childCount; i++) {
            final View childAt = disneyCheckBox.getChildAt(i);
            if (childAt instanceof CheckBox) {
                ((CheckBox) childAt).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.q
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        EditRequestsFragment.setCheckBoxOnClickListener$lambda$0$0(childAt, this, compoundButton, z);
                    }
                });
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCheckBoxOnClickListener$lambda$0$0(View view, EditRequestsFragment editRequestsFragment, CompoundButton compoundButton, boolean z) {
        if (((CheckBox) view).isPressed()) {
            editRequestsFragment.getPresenter().trackRoomLocationRequestsPrioritizeButton(z);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void clearFirstRequest() {
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = this.binding;
        if (fragmentEditRoomLocationRequestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding = null;
        }
        fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestOne.clear();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void clearSecondRequest() {
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = this.binding;
        if (fragmentEditRoomLocationRequestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding = null;
        }
        fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestTwo.clear();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public EditRequestsPresenter getPresenter() {
        EditRequestsPresenter editRequestsPresenter = this.presenter;
        if (editRequestsPresenter != null) {
            return editRequestsPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void goBack() {
        ResortCheckInActivity activity = getActivity();
        ResortCheckInActivity resortCheckInActivity = activity instanceof ResortCheckInActivity ? activity : null;
        if (resortCheckInActivity != null) {
            resortCheckInActivity.goBack();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((ResortOlciComponentProvider) application).getResortOlciComponentProvider().inject(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBindingInflate = FragmentEditRoomLocationRequestBinding.inflate(LayoutInflater.from(getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentEditRoomLocationRequestBindingInflate, "inflate(...)");
        fragmentEditRoomLocationRequestBindingInflate.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditRequestsFragment.onCreateView$lambda$0$0(this.a, fragmentEditRoomLocationRequestBindingInflate, view);
            }
        });
        fragmentEditRoomLocationRequestBindingInflate.pickerRoomLocationRequestOne.isEmptyAllowed();
        fragmentEditRoomLocationRequestBindingInflate.pickerRoomLocationRequestOne.addOnEntryChangeListener(this);
        fragmentEditRoomLocationRequestBindingInflate.pickerRoomLocationRequestOne.getEditText().setSingleLine(false);
        fragmentEditRoomLocationRequestBindingInflate.pickerRoomLocationRequestTwo.isEmptyAllowed();
        fragmentEditRoomLocationRequestBindingInflate.pickerRoomLocationRequestTwo.addOnEntryChangeListener(this);
        fragmentEditRoomLocationRequestBindingInflate.pickerRoomLocationRequestTwo.getEditText().setSingleLine(false);
        this.binding = fragmentEditRoomLocationRequestBindingInflate;
        setCheckBoxOnClickListener();
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = this.binding;
        if (fragmentEditRoomLocationRequestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding = null;
        }
        return fragmentEditRoomLocationRequestBinding.getRoot();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        getPresenter().setView(null);
    }

    public void onSelectionChanged(@Nullable Object entry) {
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = this.binding;
        if (fragmentEditRoomLocationRequestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding = null;
        }
        EditRequestsPresenter presenter = getPresenter();
        Object selectedEntry = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestOne.getSelectedEntry();
        AccommodationProfile accommodationProfile = selectedEntry instanceof AccommodationProfile ? (AccommodationProfile) selectedEntry : null;
        Object selectedEntry2 = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestTwo.getSelectedEntry();
        presenter.setRoomLocationRequests(accommodationProfile, selectedEntry2 instanceof AccommodationProfile ? (AccommodationProfile) selectedEntry2 : null, entry instanceof AccommodationProfile ? (AccommodationProfile) entry : null);
    }

    public void onStart() {
        super.onStart();
        getPresenter().loadData();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getPresenter().setView(this);
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = this.binding;
        if (fragmentEditRoomLocationRequestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding = null;
        }
        fragmentEditRoomLocationRequestBinding.llContainer.setAccessibilityTraversalBefore(R.id.btn_continue);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void setContentInfo() {
        String additionalInformation;
        String preferRoomReady;
        CommonContent commonContent;
        String continueLabel;
        RoomRequestSection roomRequestSection;
        RoomRequestSection roomRequestSection2;
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = this.binding;
        if (fragmentEditRoomLocationRequestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding = null;
        }
        TextView textView = fragmentEditRoomLocationRequestBinding.txtRoomLocationDisclaimer;
        EditRequestsViewModel editRequestsViewModel = this.viewModel;
        String str = "";
        if (editRequestsViewModel == null || (roomRequestSection2 = editRequestsViewModel.getRoomRequestSection()) == null || (additionalInformation = roomRequestSection2.getAdditionalInformation()) == null) {
            additionalInformation = "";
        }
        textView.setText(additionalInformation);
        DisneyCheckBox disneyCheckBox = fragmentEditRoomLocationRequestBinding.chkBoxRoomReadyOverLocation;
        EditRequestsViewModel editRequestsViewModel2 = this.viewModel;
        if (editRequestsViewModel2 == null || (roomRequestSection = editRequestsViewModel2.getRoomRequestSection()) == null || (preferRoomReady = roomRequestSection.getPreferRoomReady()) == null) {
            preferRoomReady = "";
        }
        disneyCheckBox.setText(preferRoomReady);
        Button button = fragmentEditRoomLocationRequestBinding.btnContinue;
        EditRequestsViewModel editRequestsViewModel3 = this.viewModel;
        if (editRequestsViewModel3 != null && (commonContent = editRequestsViewModel3.getCommonContent()) != null && (continueLabel = commonContent.getContinueLabel()) != null) {
            str = continueLabel;
        }
        button.setText(str);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void setFirstRequest(@Nullable AccommodationProfile accommodationProfile) {
        EditRequestsViewModel editRequestsViewModel = this.viewModel;
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = null;
        if (editRequestsViewModel != null) {
            editRequestsViewModel.setFirstRequest(accommodationProfile != null ? accommodationProfile.getDescription() : null);
        }
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding2 = this.binding;
        if (fragmentEditRoomLocationRequestBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding2 = null;
        }
        PickerTextField pickerTextField = fragmentEditRoomLocationRequestBinding2.pickerRoomLocationRequestOne;
        pickerTextField.setSelectedEntry(accommodationProfile);
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding3 = this.binding;
        if (fragmentEditRoomLocationRequestBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentEditRoomLocationRequestBinding = fragmentEditRoomLocationRequestBinding3;
        }
        String text = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestOne.getText();
        boolean z = false;
        if (text != null && text.length() > 0) {
            z = true;
        }
        pickerTextField.setClearButtonEnable(z);
    }

    public void setPresenter(@NotNull EditRequestsPresenter editRequestsPresenter) {
        Intrinsics.checkNotNullParameter(editRequestsPresenter, "<set-?>");
        this.presenter = editRequestsPresenter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void setRoomReadyOverLocation() {
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = this.binding;
        if (fragmentEditRoomLocationRequestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding = null;
        }
        DisneyCheckBox disneyCheckBox = fragmentEditRoomLocationRequestBinding.chkBoxRoomReadyOverLocation;
        EditRequestsViewModel editRequestsViewModel = this.viewModel;
        disneyCheckBox.setCheckedWithOutTalk(editRequestsViewModel != null ? editRequestsViewModel.getIsRoomReadyOverLocation() : false);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void setSecondRequest(@Nullable AccommodationProfile accommodationProfile) {
        EditRequestsViewModel editRequestsViewModel = this.viewModel;
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = null;
        if (editRequestsViewModel != null) {
            editRequestsViewModel.setSecondRequest(accommodationProfile != null ? accommodationProfile.getDescription() : null);
        }
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding2 = this.binding;
        if (fragmentEditRoomLocationRequestBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentEditRoomLocationRequestBinding = fragmentEditRoomLocationRequestBinding2;
        }
        PickerTextField pickerTextField = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestTwo;
        pickerTextField.setSelectedEntry(accommodationProfile);
        String text = pickerTextField.getText();
        boolean z = false;
        if (text != null && text.length() > 0) {
            z = true;
        }
        pickerTextField.setClearButtonEnable(z);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void setTitleAndContentDescription() {
        String title;
        RoomRequestSection roomRequestSection;
        String titleAccessibility;
        RoomRequestSection roomRequestSection2;
        EditRequestsViewModel editRequestsViewModel = this.viewModel;
        String str = "";
        if (editRequestsViewModel == null || (roomRequestSection2 = editRequestsViewModel.getRoomRequestSection()) == null || (title = roomRequestSection2.getTitle()) == null) {
            title = "";
        }
        EditRequestsViewModel editRequestsViewModel2 = this.viewModel;
        if (editRequestsViewModel2 != null && (roomRequestSection = editRequestsViewModel2.getRoomRequestSection()) != null && (titleAccessibility = roomRequestSection.getTitleAccessibility()) != null) {
            str = titleAccessibility;
        }
        super.setTitleAndContentDescription(title, str);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void setViewModel(@NotNull EditRequestsViewModel editRequestsViewModel) {
        Intrinsics.checkNotNullParameter(editRequestsViewModel, "editRequestsViewModel");
        this.viewModel = editRequestsViewModel;
    }

    public void trackBackButton() {
        getPresenter().trackRoomLocationRequestsBackButton();
    }

    public void trackDismissButton() {
        getPresenter().trackRoomLocationRequestsDismissButton();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditRequestsView
    public void updatePickersContent() {
        RoomRequestSection roomRequestSection;
        RoomRequestSection roomRequestSection2;
        RoomRequestSection roomRequestSection3;
        RoomRequestSection roomRequestSection4;
        RoomRequestSection roomRequestSection5;
        RoomRequestSection roomRequestSection6;
        FragmentEditRoomLocationRequestBinding fragmentEditRoomLocationRequestBinding = this.binding;
        String roomRequestSecondPlaceHolder = null;
        if (fragmentEditRoomLocationRequestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditRoomLocationRequestBinding = null;
        }
        EditRequestsPresenter presenter = getPresenter();
        EditRequestsViewModel editRequestsViewModel = this.viewModel;
        List<AccommodationProfile> roomLocationRequestsList = editRequestsViewModel != null ? editRequestsViewModel.getRoomLocationRequestsList() : null;
        Object selectedEntry = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestOne.getSelectedEntry();
        AccommodationProfile accommodationProfile = selectedEntry instanceof AccommodationProfile ? (AccommodationProfile) selectedEntry : null;
        Object selectedEntry2 = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestTwo.getSelectedEntry();
        List<AccommodationProfile> listUpdatedContent = presenter.updatedContent(roomLocationRequestsList, accommodationProfile, selectedEntry2 instanceof AccommodationProfile ? (AccommodationProfile) selectedEntry2 : null);
        PickerTextField<Object> pickerTextField = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestOne;
        Intrinsics.checkNotNullExpressionValue(pickerTextField, "pickerRoomLocationRequestOne");
        EditRequestsViewModel editRequestsViewModel2 = this.viewModel;
        loadPickerContent(pickerTextField, listUpdatedContent, (editRequestsViewModel2 == null || (roomRequestSection6 = editRequestsViewModel2.getRoomRequestSection()) == null) ? null : roomRequestSection6.getRoomRequestFirstPlaceHolder());
        PickerTextField<Object> pickerTextField2 = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestTwo;
        Intrinsics.checkNotNullExpressionValue(pickerTextField2, "pickerRoomLocationRequestTwo");
        EditRequestsViewModel editRequestsViewModel3 = this.viewModel;
        loadPickerContent(pickerTextField2, listUpdatedContent, (editRequestsViewModel3 == null || (roomRequestSection5 = editRequestsViewModel3.getRoomRequestSection()) == null) ? null : roomRequestSection5.getRoomRequestSecondPlaceHolder());
        PickerTextField pickerTextField3 = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestOne;
        EditRequestsViewModel editRequestsViewModel4 = this.viewModel;
        pickerTextField3.setLabel((editRequestsViewModel4 == null || (roomRequestSection4 = editRequestsViewModel4.getRoomRequestSection()) == null) ? null : roomRequestSection4.getRoomRequestFirstPlaceHolder());
        PickerTextField pickerTextField4 = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestTwo;
        EditRequestsViewModel editRequestsViewModel5 = this.viewModel;
        pickerTextField4.setLabel((editRequestsViewModel5 == null || (roomRequestSection3 = editRequestsViewModel5.getRoomRequestSection()) == null) ? null : roomRequestSection3.getRoomRequestSecondPlaceHolder());
        PickerTextField pickerTextField5 = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestOne;
        OlciAccessibilityUtils olciAccessibilityUtils = this.olciAccessibilityUtils;
        EditRequestsViewModel editRequestsViewModel6 = this.viewModel;
        pickerTextField5.setContentDescription(olciAccessibilityUtils.getRoomLocationRequestContentDescription((editRequestsViewModel6 == null || (roomRequestSection2 = editRequestsViewModel6.getRoomRequestSection()) == null) ? null : roomRequestSection2.getRoomRequestFirstPlaceHolder(), fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestOne.getText()));
        PickerTextField pickerTextField6 = fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestTwo;
        OlciAccessibilityUtils olciAccessibilityUtils2 = this.olciAccessibilityUtils;
        EditRequestsViewModel editRequestsViewModel7 = this.viewModel;
        if (editRequestsViewModel7 != null && (roomRequestSection = editRequestsViewModel7.getRoomRequestSection()) != null) {
            roomRequestSecondPlaceHolder = roomRequestSection.getRoomRequestSecondPlaceHolder();
        }
        pickerTextField6.setContentDescription(olciAccessibilityUtils2.getRoomLocationRequestContentDescription(roomRequestSecondPlaceHolder, fragmentEditRoomLocationRequestBinding.pickerRoomLocationRequestTwo.getText()));
    }
}
