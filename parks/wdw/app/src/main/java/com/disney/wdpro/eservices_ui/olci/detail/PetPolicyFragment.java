package com.disney.wdpro.eservices_ui.olci.detail;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.d0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.utils.ClickableLinkSpan;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.base.OlciVMBaseFragment;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.KeyType;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyDescription;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicySection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.Section;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsSection;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentPetPolicyBinding;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.support.widget.CustomItemPicker;
import com.looksery.sdk.listener.AnalyticsListener;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0012\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J+\u00100\u001a\u00020/2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0005J\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010\u0005R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyFragment;", "Lcom/disney/wdpro/eservices_ui/olci/base/OlciVMBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel;", "Landroidx/lifecycle/d0;", "<init>", "()V", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$State$Loaded;", "state", "", "init", "(Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$State$Loaded;)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;", "section", "", "min", AnalyticsListener.ANALYTICS_COUNT_KEY, "", "firstTime", "configPetTermsGroup", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;IIZ)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "info", "savePetInfo", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;)V", "petCount", "", "getPrimaryText", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;IZ)Ljava/lang/String;", "loadObservers", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$State;", "handleStateChange", "(Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$State;)V", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event;", MMEConstants.CUSTOM_INFO_LOG, "handleEventChange", "(Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event;)V", "injectThis", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onPause", "goBack", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentPetPolicyBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentPetPolicyBinding;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PetPolicyFragment extends OlciVMBaseFragment<PetPolicyViewModel> implements d0 {
    private static final int ZERO = 0;
    private FragmentPetPolicyBinding binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyFragment$Companion;", "", "<init>", "()V", "ZERO", "", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PetPolicyFragment newInstance() {
            return new PetPolicyFragment();
        }

        private Companion() {
        }
    }

    private final void configPetTermsGroup(Section section, int min, int count, boolean firstTime) {
        String accept;
        FragmentPetPolicyBinding fragmentPetPolicyBinding = this.binding;
        if (fragmentPetPolicyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPetPolicyBinding = null;
        }
        if (section != null) {
            Button button = fragmentPetPolicyBinding.petsPrimaryBtn;
            if (count > min) {
                fragmentPetPolicyBinding.petsTermsGroup.setVisibility(0);
                accept = section.getAccept();
            } else if (count == min && firstTime) {
                fragmentPetPolicyBinding.petsTermsGroup.setVisibility(4);
                accept = section.getDone();
            } else if (count == min) {
                fragmentPetPolicyBinding.petsTermsDescription.setVisibility(4);
                accept = section.getDone();
            } else {
                fragmentPetPolicyBinding.petsTermsGroup.setVisibility(4);
                accept = section.getAccept();
            }
            button.setText(accept);
        }
    }

    private final String getPrimaryText(Section section, int petCount, boolean firstTime) {
        if (section == null) {
            return null;
        }
        if (!firstTime || petCount <= 0) {
            return (petCount == 0 && firstTime) ? section.getDone() : section.getAccept();
        }
        return section.getAccept();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleEventChange(PetPolicyViewModel.Event event) throws NoWhenBranchMatchedException {
        GeneralInfo generalInfo;
        String petTermsConditions;
        TermsAndConditionsSection termsAndConditionsSection;
        if (event instanceof PetPolicyViewModel.Event.SaveData) {
            savePetInfo(((PetPolicyViewModel.Event.SaveData) event).getInfo());
            return;
        }
        if (Intrinsics.areEqual(event, PetPolicyViewModel.Event.Cancel.INSTANCE)) {
            goBack();
            return;
        }
        if (!Intrinsics.areEqual(event, PetPolicyViewModel.Event.ShowTermsAndConditions.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails();
        if (roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null || (petTermsConditions = generalInfo.getPetTermsConditions()) == null) {
            return;
        }
        CheckInStaticContent olciStaticContent = getOlciStaticContent();
        if (olciStaticContent != null && (termsAndConditionsSection = olciStaticContent.getTermsAndConditionsSection()) != null) {
            setTitleAndContentDescription(termsAndConditionsSection.getTitle(), termsAndConditionsSection.getTitleAccessibility());
        }
        navigateToTermsAndConditionsFragment(petTermsConditions);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleStateChange(PetPolicyViewModel.State state) throws NoWhenBranchMatchedException {
        if (!(state instanceof PetPolicyViewModel.State.Loaded)) {
            throw new NoWhenBranchMatchedException();
        }
        init((PetPolicyViewModel.State.Loaded) state);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    private final void init(final PetPolicyViewModel.State.Loaded state) {
        String str;
        CommonContent commonContent;
        Section sections;
        PetPolicyDescription byType;
        PetPolicyDescription byType2;
        PetPolicySection petPolicySection = state.getPetPolicySection();
        Section sections2 = (petPolicySection == null || (byType2 = petPolicySection.getByType(KeyType.FORM_LABEL)) == null) ? null : byType2.getSections();
        PetPolicySection petPolicySection2 = state.getPetPolicySection();
        final Section sections3 = (petPolicySection2 == null || (byType = petPolicySection2.getByType(KeyType.PET_POLICY_TYC)) == null) ? null : byType.getSections();
        PetPolicySection petPolicySection3 = state.getPetPolicySection();
        if (petPolicySection3 != null && (sections = petPolicySection3.getSections()) != null) {
            setTitleAndContentDescription(sections.getTitle(), sections.getTitleAccessibility());
        }
        FragmentPetPolicyBinding fragmentPetPolicyBinding = this.binding;
        if (fragmentPetPolicyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPetPolicyBinding = null;
        }
        fragmentPetPolicyBinding.petsDescription.setText(sections2 != null ? sections2.getDescription() : null);
        fragmentPetPolicyBinding.petsStepperTitle.setText(sections2 != null ? sections2.getPetCount() : null);
        configPetTermsGroup(sections3, sections2 != null ? (int) sections2.getMinPetCount() : 0, state.getPetCount(), state.getFirstTime());
        fragmentPetPolicyBinding.petsPrimaryBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.detail.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PetPolicyFragment.init$lambda$0$1$0(this.a, view);
            }
        });
        Button button = fragmentPetPolicyBinding.petsSecondaryBtn;
        CheckInStaticContent olciStaticContent = getOlciStaticContent();
        button.setText((olciStaticContent == null || (commonContent = olciStaticContent.getCommonContent()) == null) ? null : commonContent.getCancelLabel());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.detail.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PetPolicyFragment.init$lambda$0$1$1$0(this.a, view);
            }
        });
        AppCompatTextView appCompatTextView = fragmentPetPolicyBinding.petsTermsDescription;
        if (sections3 != null) {
            str = sections3.getDescription() + " " + sections3.getLinkText();
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String str2 = str;
        String linkText = sections3 != null ? sections3.getLinkText() : null;
        int color = androidx.core.content.a.getColor(appCompatTextView.getContext(), R.color.disney_actionable_blue);
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(typeface, "DEFAULT");
        appCompatTextView.setText(new ClickableLinkSpan(str2, linkText, new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.detail.e
            public final Object invoke() {
                return PetPolicyFragment.init$lambda$0$1$2$1(this.a);
            }
        }, Integer.valueOf(color), Float.valueOf(requireContext().getResources().getDimension(R.dimen.font_size_14)), typeface, false, 64, (DefaultConstructorMarker) null));
        appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
        final CustomItemPicker customItemPicker = fragmentPetPolicyBinding.petsStepper;
        customItemPicker.setMinItemNumber(sections2 != null ? (int) sections2.getMinPetCount() : 0);
        customItemPicker.setMaxItemNumber(sections2 != null ? (int) sections2.getMaxPetCount() : 0);
        customItemPicker.m(state.getPetCount());
        customItemPicker.v();
        customItemPicker.w();
        customItemPicker.j(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.detail.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PetPolicyFragment.init$lambda$0$1$3$0(this.a, sections3, customItemPicker, state, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$1$0(PetPolicyFragment petPolicyFragment, View view) {
        ((PetPolicyViewModel) petPolicyFragment.getViewModel()).onContinue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$1$1$0(PetPolicyFragment petPolicyFragment, View view) {
        ((PetPolicyViewModel) petPolicyFragment.getViewModel()).onCancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$0$1$2$1(PetPolicyFragment petPolicyFragment) {
        ((PetPolicyViewModel) petPolicyFragment.getViewModel()).onLearnMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$1$3$0(PetPolicyFragment petPolicyFragment, Section section, CustomItemPicker customItemPicker, PetPolicyViewModel.State.Loaded loaded, View view) {
        petPolicyFragment.configPetTermsGroup(section, customItemPicker.getMinItemNumber(), customItemPicker.getValue(), loaded.getFirstTime());
        ((PetPolicyViewModel) petPolicyFragment.getViewModel()).setPetsCounter(customItemPicker.getValue());
    }

    private final void loadObservers() {
        PetPolicyViewModel petPolicyViewModel = (PetPolicyViewModel) getViewModel();
        petPolicyViewModel.getPetPolicyEventsLiveData().removeObservers(getViewLifecycleOwner());
        petPolicyViewModel.getPetPolicyEventsLiveData().observe(getViewLifecycleOwner(), new PetPolicyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.detail.a
            public final Object invoke(Object obj) {
                return PetPolicyFragment.loadObservers$lambda$0$0(this.a, (PetPolicyViewModel.Event) obj);
            }
        }));
        petPolicyViewModel.getPetPolicyStatesLiveData().removeObservers(getViewLifecycleOwner());
        petPolicyViewModel.getPetPolicyStatesLiveData().observe(getViewLifecycleOwner(), new PetPolicyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.detail.b
            public final Object invoke(Object obj) {
                return PetPolicyFragment.loadObservers$lambda$0$1(this.a, (PetPolicyViewModel.State) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$0$0(PetPolicyFragment petPolicyFragment, PetPolicyViewModel.Event event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(event);
        petPolicyFragment.handleEventChange(event);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$0$1(PetPolicyFragment petPolicyFragment, PetPolicyViewModel.State state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(state);
        petPolicyFragment.handleStateChange(state);
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final PetPolicyFragment newInstance() {
        return INSTANCE.newInstance();
    }

    private final void savePetInfo(PetInfo info) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails();
        if (roomCheckInDetails != null) {
            PetPolicyInfo preferences = roomCheckInDetails.getPreferences();
            if (preferences != null) {
                preferences.setPetInfo(info);
            } else {
                preferences = new PetPolicyInfo(info);
            }
            roomCheckInDetails.setPreferences(preferences);
        }
        saveRoomCheckInDetails();
        goBack();
    }

    public final void goBack() {
        ResortCheckInActivity activity = getActivity();
        ResortCheckInActivity resortCheckInActivity = activity instanceof ResortCheckInActivity ? activity : null;
        if (resortCheckInActivity != null) {
            resortCheckInActivity.goBack();
        }
    }

    public void injectThis() {
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((ResortOlciComponentProvider) applicationContext).getResortOlciComponentProvider().inject(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        PetPolicyInfo preferences;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentPetPolicyBinding fragmentPetPolicyBindingInflate = FragmentPetPolicyBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(fragmentPetPolicyBindingInflate);
        this.binding = fragmentPetPolicyBindingInflate;
        loadObservers();
        PetPolicyViewModel petPolicyViewModel = (PetPolicyViewModel) getViewModel();
        CheckInStaticContent olciStaticContent = getOlciStaticContent();
        PetInfo petInfo = null;
        PetPolicySection petPolicySection = olciStaticContent != null ? olciStaticContent.getPetPolicySection() : null;
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails();
        if (roomCheckInDetails != null && (preferences = roomCheckInDetails.getPreferences()) != null) {
            petInfo = preferences.getPetInfo();
        }
        petPolicyViewModel.loadData(petPolicySection, petInfo);
        ConstraintLayout root = fragmentPetPolicyBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onPause() {
        super/*com.disney.wdpro.commons.f*/.onPause();
        ((PetPolicyViewModel) getViewModel()).stopNetworkMonitoring();
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        ((PetPolicyViewModel) getViewModel()).startNetworkMonitoring();
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public PetPolicyViewModel m137getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (PetPolicyViewModel) v1.f(requireActivity(), factory).a(PetPolicyViewModel.class);
    }
}
