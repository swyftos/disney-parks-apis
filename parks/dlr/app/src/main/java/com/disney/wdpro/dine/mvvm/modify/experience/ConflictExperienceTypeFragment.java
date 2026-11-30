package com.disney.wdpro.dine.mvvm.modify.experience;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.widget.i;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.FragmentExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.FragmentDineReservationConflictBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.Loader;
import java.util.Calendar;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 G2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0003R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R(\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001b\u0010@\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceTypeFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState;", "state", "", "onConflictExperienceState", "(Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState;)V", "", "title", "originalReservationExperience", "newReservationExperience", "onSetupConflictExperience", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onOrderCreationLoading", "onOrderCreationFailure", "Landroid/widget/TextView;", "textView", "setupReservationConflictOrTextViewFont", "(Landroid/widget/TextView;)V", "Landroid/text/SpannableString;", "getConflictExperienceMessage", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/SpannableString;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/dine/ui/databinding/FragmentDineReservationConflictBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/FragmentDineReservationConflictBinding;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "conflictExperienceModel", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceViewModel;", "conflictExperienceViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getConflictExperienceViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setConflictExperienceViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "conflictExperienceViewModel$delegate", "Lkotlin/Lazy;", "getConflictExperienceViewModel", "()Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceViewModel;", "conflictExperienceViewModel", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorCreateDineOrderListener", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/FragmentDineReservationConflictBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictExperienceTypeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictExperienceTypeFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceTypeFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,171:1\n41#2,2:172\n29#2:174\n43#2:175\n13#2,3:176\n16#2:180\n13#3:179\n*S KotlinDebug\n*F\n+ 1 ConflictExperienceTypeFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceTypeFragment\n*L\n80#1:172,2\n80#1:174\n80#1:175\n48#1:176,3\n48#1:180\n48#1:179\n*E\n"})
public final class ConflictExperienceTypeFragment extends KDineBaseFragment {

    @NotNull
    private static final String CONFLICT_EXPERIENCE_ITEM = "CONFLICT_EXPERIENCE_ITEM";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean ENABLE_BANNER_RETRY = true;

    @Nullable
    private FragmentDineReservationConflictBinding _binding;
    private ConflictExperienceModel conflictExperienceModel;

    @Inject
    public k<ConflictExperienceViewModel> conflictExperienceViewModelFactory;

    @Inject
    public HeaderActions headerActions;

    /* JADX INFO: renamed from: conflictExperienceViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy conflictExperienceViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.experience.b
        public final Object invoke() {
            return ConflictExperienceTypeFragment.conflictExperienceViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final ErrorBannerFragment.d errorCreateDineOrderListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceTypeFragment$errorCreateDineOrderListener$1
        public void onErrorBannerDismiss(String tag) {
        }

        public void onErrorBannerRetry(String tag) {
            this.this$0.getConflictExperienceViewModel().onErrorBannerRetry();
        }
    };

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceTypeFragment$Companion;", "", "<init>", "()V", ConflictExperienceTypeFragment.CONFLICT_EXPERIENCE_ITEM, "", "ENABLE_BANNER_RETRY", "", "newInstance", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceTypeFragment;", "conflictExperienceModel", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ConflictExperienceTypeFragment newInstance(@NotNull ConflictExperienceModel conflictExperienceModel) {
            Intrinsics.checkNotNullParameter(conflictExperienceModel, "conflictExperienceModel");
            ConflictExperienceTypeFragment conflictExperienceTypeFragment = new ConflictExperienceTypeFragment();
            Bundle bundle = new Bundle(1);
            bundle.putParcelable(ConflictExperienceTypeFragment.CONFLICT_EXPERIENCE_ITEM, conflictExperienceModel);
            conflictExperienceTypeFragment.setArguments(bundle);
            return conflictExperienceTypeFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConflictExperienceViewModel conflictExperienceViewModel_delegate$lambda$0(ConflictExperienceTypeFragment conflictExperienceTypeFragment) {
        return (ConflictExperienceViewModel) v1.d(conflictExperienceTypeFragment, conflictExperienceTypeFragment.getConflictExperienceViewModelFactory()).a(ConflictExperienceViewModel.class);
    }

    private final FragmentDineReservationConflictBinding getBinding() {
        FragmentDineReservationConflictBinding fragmentDineReservationConflictBinding = this._binding;
        Intrinsics.checkNotNull(fragmentDineReservationConflictBinding);
        return fragmentDineReservationConflictBinding;
    }

    private final SpannableString getConflictExperienceMessage(String originalReservationExperience, String newReservationExperience) {
        StringBuilder sb = new StringBuilder();
        sb.append(originalReservationExperience);
        sb.append(getString(R.string.dine_resume_experience_conflict_message_part1));
        int length = sb.length();
        sb.append(newReservationExperience);
        sb.append(getString(R.string.dine_resume_experience_conflict_message_part2));
        SpannableString spannableString = new SpannableString(sb.toString());
        spannableString.setSpan(new TextAppearanceSpan(requireContext(), R.style.TWDCFont_Heavy_H3_D_Bold), 0, originalReservationExperience.length(), 33);
        spannableString.setSpan(new TextAppearanceSpan(requireContext(), R.style.TWDCFont_Heavy_H3_D), originalReservationExperience.length(), length, 33);
        spannableString.setSpan(new TextAppearanceSpan(requireContext(), R.style.TWDCFont_Heavy_H3_D_Bold), length, newReservationExperience.length() + length, 33);
        spannableString.setSpan(new TextAppearanceSpan(requireContext(), R.style.TWDCFont_Heavy_H3_D), length + newReservationExperience.length(), sb.length(), 33);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConflictExperienceViewModel getConflictExperienceViewModel() {
        return (ConflictExperienceViewModel) this.conflictExperienceViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConflictExperienceState(ConflictExperienceState state) {
        if (state instanceof ConflictExperienceState.StartConflictExperienceFlow) {
            ConflictExperienceState.StartConflictExperienceFlow startConflictExperienceFlow = (ConflictExperienceState.StartConflictExperienceFlow) state;
            onSetupConflictExperience(startConflictExperienceFlow.getTitle(), startConflictExperienceFlow.getOriginalReservationExperience(), startConflictExperienceFlow.getNewReservationExperience());
        } else if (state instanceof ConflictExperienceState.OrderCreationLoading) {
            onOrderCreationLoading();
        } else if (state instanceof ConflictExperienceState.OrderCreationFailure) {
            onOrderCreationFailure();
        }
    }

    private final void onOrderCreationFailure() {
        ScrollView scrollView = getBinding().dineConflictScrollView;
        Intrinsics.checkNotNullExpressionValue(scrollView, "dineConflictScrollView");
        ViewExtensionsKt.setAsVisible(scrollView);
        Loader loader = getBinding().conflictExperienceLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "conflictExperienceLoader");
        ViewExtensionsKt.setAsGone(loader);
        String string = getString(R.string.dine_error_service_banner_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        FragmentExtensionsKt.showBanner$default(this, string, this.errorCreateDineOrderListener, true, null, 8, null);
        ConflictExperienceViewModel conflictExperienceViewModel = getConflictExperienceViewModel();
        String string2 = getString(R.string.dine_error_service_banner_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ConflictExperienceModel conflictExperienceModel = this.conflictExperienceModel;
        ConflictExperienceModel conflictExperienceModel2 = null;
        if (conflictExperienceModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conflictExperienceModel");
            conflictExperienceModel = null;
        }
        Calendar selectedDateTime = conflictExperienceModel.getCreateDineOrderModel().getSelectedDateTime();
        ConflictExperienceModel conflictExperienceModel3 = this.conflictExperienceModel;
        if (conflictExperienceModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conflictExperienceModel");
        } else {
            conflictExperienceModel2 = conflictExperienceModel3;
        }
        conflictExperienceViewModel.trackActionUserAlertForError("", string2, selectedDateTime, conflictExperienceModel2.getCreateDineOrderModel().getPartySize());
    }

    private final void onOrderCreationLoading() {
        ScrollView scrollView = getBinding().dineConflictScrollView;
        Intrinsics.checkNotNullExpressionValue(scrollView, "dineConflictScrollView");
        ViewExtensionsKt.setAsGone(scrollView);
        Loader loader = getBinding().conflictExperienceLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "conflictExperienceLoader");
        ViewExtensionsKt.setAsVisible(loader);
    }

    private final void onSetupConflictExperience(String title, String originalReservationExperience, String newReservationExperience) {
        TextView textView = getBinding().layoutDineConflictExperience.textviewDineExperienceConflict;
        Intrinsics.checkNotNullExpressionValue(textView, "textviewDineExperienceConflict");
        setupReservationConflictOrTextViewFont(textView);
        getBinding().tvDineConflictSelection.setText(title);
        getBinding().layoutDineConflictExperience.textviewDineExperienceConflict.setText(getConflictExperienceMessage(originalReservationExperience, newReservationExperience), TextView.BufferType.SPANNABLE);
        getBinding().layoutDineConflictExperience.buttonDineExperienceConflict.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.modify.experience.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConflictExperienceTypeFragment.onSetupConflictExperience$lambda$0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSetupConflictExperience$lambda$0(ConflictExperienceTypeFragment conflictExperienceTypeFragment, View view) {
        conflictExperienceTypeFragment.getConflictExperienceViewModel().onChangeExperienceButtonClicked();
    }

    private final void setupReservationConflictOrTextViewFont(TextView textView) {
        i.n(textView, R.style.TWDCFont_Heavy_B1_D_Bold);
        textView.setTypeface(com.disney.wdpro.support.font.a.d(textView.getContext()), 1);
    }

    @NotNull
    public final k<ConflictExperienceViewModel> getConflictExperienceViewModelFactory() {
        k<ConflictExperienceViewModel> kVar = this.conflictExperienceViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("conflictExperienceViewModelFactory");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m0<ConflictExperienceState> conflictExperienceStateLiveData$dine_ui_release = getConflictExperienceViewModel().getConflictExperienceStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, conflictExperienceStateLiveData$dine_ui_release);
        conflictExperienceStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceTypeFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onConflictExperienceState((ConflictExperienceState) t);
            }
        });
        Bundle arguments = getArguments();
        ConflictExperienceModel conflictExperienceModel = null;
        ConflictExperienceModel conflictExperienceModel2 = arguments != null ? (ConflictExperienceModel) arguments.getParcelable(CONFLICT_EXPERIENCE_ITEM) : null;
        if (conflictExperienceModel2 == null) {
            conflictExperienceModel2 = null;
        }
        if (conflictExperienceModel2 == null) {
            throw new IllegalStateException("CONFLICT_EXPERIENCE_ITEM must be set.");
        }
        this.conflictExperienceModel = conflictExperienceModel2;
        ConflictExperienceViewModel conflictExperienceViewModel = getConflictExperienceViewModel();
        ConflictExperienceModel conflictExperienceModel3 = this.conflictExperienceModel;
        if (conflictExperienceModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conflictExperienceModel");
        } else {
            conflictExperienceModel = conflictExperienceModel3;
        }
        conflictExperienceViewModel.initConflictExperienceFlow(conflictExperienceModel);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentDineReservationConflictBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        String string = getString(R.string.dine_conflict_just_a_moment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(getContext()).f(string).m(getString(R.string.dine_accessibility_heading_suffix));
        HeaderActions headerActions = getHeaderActions();
        headerActions.updateTitle(string);
        String string2 = dVarM.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        headerActions.updateTitleContentDescription(string2);
        headerActions.showTitle(true);
    }

    public final void setConflictExperienceViewModelFactory(@NotNull k<ConflictExperienceViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.conflictExperienceViewModelFactory = kVar;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }
}
