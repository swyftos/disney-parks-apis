package com.disney.wdpro.recommender.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.DatePickerErrorData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.databinding.ExperiencesNotFoundMenuFragmentBinding;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "<init>", "()V", "binding", "Lcom/disney/wdpro/recommender/databinding/ExperiencesNotFoundMenuFragmentBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ExperiencesNotFoundMenuFragmentBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "actions", "Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment$ExperiencesNotFoundActions;", "getActions", "()Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment$ExperiencesNotFoundActions;", "setActions", "(Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment$ExperiencesNotFoundActions;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "ExperiencesNotFoundActions", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExperiencesNotFoundMenuFragment extends RecommenderBaseFragment {
    public ExperiencesNotFoundActions actions;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, ExperiencesNotFoundMenuFragment$binding$2.INSTANCE);
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ExperiencesNotFoundMenuFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ExperiencesNotFoundMenuFragmentBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ExperiencesNotFoundMenuFragment newInstance() {
            return new ExperiencesNotFoundMenuFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment$ExperiencesNotFoundActions;", "", "clickAffirmative", "", "clickNegative", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ExperiencesNotFoundActions {
        void clickAffirmative();

        void clickNegative();
    }

    private final ExperiencesNotFoundMenuFragmentBinding getBinding() {
        return (ExperiencesNotFoundMenuFragmentBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ExperiencesNotFoundMenuFragment experiencesNotFoundMenuFragment, View view) {
        experiencesNotFoundMenuFragment.getActions().clickAffirmative();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(ExperiencesNotFoundMenuFragment experiencesNotFoundMenuFragment, View view) {
        experiencesNotFoundMenuFragment.getActions().clickNegative();
    }

    @NotNull
    public final ExperiencesNotFoundActions getActions() {
        ExperiencesNotFoundActions experiencesNotFoundActions = this.actions;
        if (experiencesNotFoundActions != null) {
            return experiencesNotFoundActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("actions");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.experiences_not_found_menu_fragment, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TextView textView = getBinding().errorTitle;
        DatePickerErrorData datePickerErrorData = getRecommenderThemer().getDatePickerErrorData();
        textView.setText(datePickerErrorData != null ? datePickerErrorData.getUnableToDisplayTitle() : null);
        TextView textView2 = getBinding().errorDescription;
        DatePickerErrorData datePickerErrorData2 = getRecommenderThemer().getDatePickerErrorData();
        textView2.setText(datePickerErrorData2 != null ? datePickerErrorData2.getUnableToDisplayText() : null);
        Button button = getBinding().tryAgainButton;
        DatePickerErrorData datePickerErrorData3 = getRecommenderThemer().getDatePickerErrorData();
        button.setText(datePickerErrorData3 != null ? datePickerErrorData3.getAffirmativeTextCta() : null);
        Button button2 = getBinding().closeButton;
        DatePickerErrorData datePickerErrorData4 = getRecommenderThemer().getDatePickerErrorData();
        button2.setText(datePickerErrorData4 != null ? datePickerErrorData4.getNegativeTextCta() : null);
        getBinding().tryAgainButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExperiencesNotFoundMenuFragment.onViewCreated$lambda$0(this.a, view2);
            }
        });
        getBinding().closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExperiencesNotFoundMenuFragment.onViewCreated$lambda$1(this.a, view2);
            }
        });
    }

    public final void setActions(@NotNull ExperiencesNotFoundActions experiencesNotFoundActions) {
        Intrinsics.checkNotNullParameter(experiencesNotFoundActions, "<set-?>");
        this.actions = experiencesNotFoundActions;
    }
}
