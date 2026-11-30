package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentEditArrivalTimeBinding;
import com.disney.wdpro.eservices_ui.olci.mvp.presenter.EditArrivalPresenter;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.TimeSliderAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditArrivalViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.TimeSliderItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J&\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u001a\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010%\u001a\u00020\u0018H\u0016J\b\u0010&\u001a\u00020\u0018H\u0016J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010(\u001a\u00020\u0018H\u0016J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0006H\u0016J\u0016\u0010+\u001a\u00020\u00182\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-H\u0016J\b\u0010/\u001a\u00020\u0018H\u0016J\b\u00100\u001a\u00020\u0018H\u0016J\b\u00101\u001a\u00020\u0018H\u0016J\b\u00102\u001a\u00020\u0018H\u0016J\b\u00103\u001a\u00020\u0018H\u0016J\b\u00104\u001a\u00020\u0018H\u0016J\u0018\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020\"2\u0006\u00107\u001a\u00020\"H\u0016J\b\u00108\u001a\u00020\u0018H\u0016J\b\u00109\u001a\u00020\u0018H\u0016J\b\u0010:\u001a\u00020\u0018H\u0012J\b\u0010;\u001a\u00020\u0018H\u0016J\b\u0010<\u001a\u00020\u0018H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0016@\u0016X\u0097.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092.¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006>"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditArrivalFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditArrivalView;", "<init>", "()V", "presenter", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditArrivalPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditArrivalPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditArrivalPresenter;)V", "viewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditArrivalViewModel;", "timeAccessibilityDelegate", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityDelegate;", "binding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentEditArrivalTimeBinding;", "adapter", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;", "getAdapter", "()Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;", "setAdapter", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "getAnalyticsPageName", "", "onViewCreated", "view", "onStart", "onDestroyView", "setViewModel", "setTitleAndContentDescription", "addListeners", "editArrivalPresenter", "setItems", "items", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "goBack", "setAccessibilityDelegate", "focusResortStandardCheckInTime", "displayArrivalInfo", "showPreselectedArrivalTimeDescription", "showDefaultArrivalTimeDescription", "updateArrivalTime", "time", "timeLabel", "scrollToSelectedTime", "setRecyclerAdapter", "initAccessibility", "onDismiss", "onBackPressed", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class EditArrivalFragment extends OlciBaseFragment implements EditArrivalView {
    private static final long DELAY_PERIOD_MILLIS = 3500;

    @Nullable
    private TimeSliderAdapter adapter;
    private FragmentEditArrivalTimeBinding binding;

    @Inject
    public EditArrivalPresenter presenter;
    private TimeAccessibilityDelegate timeAccessibilityDelegate;

    @Nullable
    private EditArrivalViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditArrivalFragment$Companion;", "", "<init>", "()V", "DELAY_PERIOD_MILLIS", "", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditArrivalFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EditArrivalFragment newInstance() {
            return new EditArrivalFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusResortStandardCheckInTime$lambda$0$0(TextView textView) {
        textView.sendAccessibilityEvent(8);
        textView.sendAccessibilityEvent(32768);
    }

    private void initAccessibility() {
        Object systemService = requireContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            FragmentEditArrivalTimeBinding fragmentEditArrivalTimeBinding = this.binding;
            TimeAccessibilityDelegate timeAccessibilityDelegate = null;
            if (fragmentEditArrivalTimeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentEditArrivalTimeBinding = null;
            }
            TextView textView = fragmentEditArrivalTimeBinding.txtExpectedArrivalDate;
            TimeAccessibilityDelegate timeAccessibilityDelegate2 = this.timeAccessibilityDelegate;
            if (timeAccessibilityDelegate2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeAccessibilityDelegate");
                timeAccessibilityDelegate2 = null;
            }
            r0.n0(textView, timeAccessibilityDelegate2);
            FragmentEditArrivalTimeBinding fragmentEditArrivalTimeBinding2 = this.binding;
            if (fragmentEditArrivalTimeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentEditArrivalTimeBinding2 = null;
            }
            TextView textView2 = fragmentEditArrivalTimeBinding2.txtStandardCheckinTime;
            TimeAccessibilityDelegate timeAccessibilityDelegate3 = this.timeAccessibilityDelegate;
            if (timeAccessibilityDelegate3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeAccessibilityDelegate");
            } else {
                timeAccessibilityDelegate = timeAccessibilityDelegate3;
            }
            r0.n0(textView2, timeAccessibilityDelegate);
        }
    }

    @JvmStatic
    @NotNull
    public static final EditArrivalFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(EditArrivalFragment editArrivalFragment, View view) {
        EditArrivalPresenter presenter = editArrivalFragment.getPresenter();
        EditArrivalViewModel editArrivalViewModel = editArrivalFragment.viewModel;
        String arrivalTime = editArrivalViewModel != null ? editArrivalViewModel.getArrivalTime() : null;
        EditArrivalViewModel editArrivalViewModel2 = editArrivalFragment.viewModel;
        String arrivalTimeLabel = editArrivalViewModel2 != null ? editArrivalViewModel2.getArrivalTimeLabel() : null;
        Intrinsics.checkNotNull(arrivalTimeLabel);
        presenter.saveArrivalTime(arrivalTime, arrivalTimeLabel);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void addListeners(@NotNull EditArrivalPresenter editArrivalPresenter) {
        Intrinsics.checkNotNullParameter(editArrivalPresenter, "editArrivalPresenter");
        TimeSliderAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.setListener(editArrivalPresenter);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void displayArrivalInfo() {
        FragmentEditArrivalTimeBinding fragmentEditArrivalTimeBinding = this.binding;
        if (fragmentEditArrivalTimeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditArrivalTimeBinding = null;
        }
        Button button = fragmentEditArrivalTimeBinding.btnContinue;
        EditArrivalViewModel editArrivalViewModel = this.viewModel;
        button.setText(editArrivalViewModel != null ? editArrivalViewModel.getContinueButtonText() : null);
        TimeSliderAdapter adapter = getAdapter();
        if (adapter != null) {
            EditArrivalViewModel editArrivalViewModel2 = this.viewModel;
            adapter.selectTime(editArrivalViewModel2 != null ? editArrivalViewModel2.getArrivalTime() : null);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void focusResortStandardCheckInTime() {
        Handler handler = new Handler(Looper.getMainLooper());
        FragmentEditArrivalTimeBinding fragmentEditArrivalTimeBinding = this.binding;
        if (fragmentEditArrivalTimeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditArrivalTimeBinding = null;
        }
        final TextView textView = fragmentEditArrivalTimeBinding.txtStandardCheckinTime;
        handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.d
            @Override // java.lang.Runnable
            public final void run() {
                EditArrivalFragment.focusResortStandardCheckInTime$lambda$0$0(textView);
            }
        }, DELAY_PERIOD_MILLIS);
    }

    @Nullable
    public TimeSliderAdapter getAdapter() {
        return this.adapter;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public EditArrivalPresenter getPresenter() {
        EditArrivalPresenter editArrivalPresenter = this.presenter;
        if (editArrivalPresenter != null) {
            return editArrivalPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void goBack() {
        ResortCheckInActivity activity = getActivity();
        ResortCheckInActivity resortCheckInActivity = activity instanceof ResortCheckInActivity ? activity : null;
        if (resortCheckInActivity != null) {
            resortCheckInActivity.goBack();
        }
    }

    public void onBackPressed() {
        getPresenter().trackEditArrivalBackButton();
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
        FragmentEditArrivalTimeBinding fragmentEditArrivalTimeBindingInflate = FragmentEditArrivalTimeBinding.inflate(LayoutInflater.from(getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentEditArrivalTimeBindingInflate, "inflate(...)");
        fragmentEditArrivalTimeBindingInflate.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditArrivalFragment.onCreateView$lambda$0$0(this.a, view);
            }
        });
        fragmentEditArrivalTimeBindingInflate.recyclerTimeSlider.setLayoutManager(new LinearLayoutManager(requireActivity().getApplicationContext(), 0, false));
        this.timeAccessibilityDelegate = new TimeAccessibilityDelegate();
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        RecyclerView recyclerView = fragmentEditArrivalTimeBindingInflate.recyclerTimeSlider;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerTimeSlider");
        TimeAccessibilityDelegate timeAccessibilityDelegate = this.timeAccessibilityDelegate;
        TimeAccessibilityDelegate timeAccessibilityDelegate2 = null;
        if (timeAccessibilityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeAccessibilityDelegate");
            timeAccessibilityDelegate = null;
        }
        setAdapter(new TimeSliderAdapter(rVarRequireActivity, recyclerView, timeAccessibilityDelegate));
        TimeAccessibilityDelegate timeAccessibilityDelegate3 = this.timeAccessibilityDelegate;
        if (timeAccessibilityDelegate3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeAccessibilityDelegate");
        } else {
            timeAccessibilityDelegate2 = timeAccessibilityDelegate3;
        }
        TimeSliderAdapter adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.TimeAccessibilityActions");
        timeAccessibilityDelegate2.setActions(adapter);
        this.binding = fragmentEditArrivalTimeBindingInflate;
        return fragmentEditArrivalTimeBindingInflate.getRoot();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        getPresenter().setView(null);
    }

    public void onDismiss() {
        getPresenter().trackEditArrivalDismissButton();
    }

    public void onStart() {
        super.onStart();
        getPresenter().loadData();
        FragmentEditArrivalTimeBinding fragmentEditArrivalTimeBinding = this.binding;
        if (fragmentEditArrivalTimeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditArrivalTimeBinding = null;
        }
        fragmentEditArrivalTimeBinding.txtExpectedArrivalDate.setAccessibilityTraversalBefore(R.id.btn_continue);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getPresenter().setView(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void scrollToSelectedTime() {
        FragmentEditArrivalTimeBinding fragmentEditArrivalTimeBinding = this.binding;
        if (fragmentEditArrivalTimeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditArrivalTimeBinding = null;
        }
        RecyclerView recyclerView = fragmentEditArrivalTimeBinding.recyclerTimeSlider;
        TimeSliderAdapter adapter = getAdapter();
        recyclerView.scrollToPosition(adapter != null ? adapter.getPreviousSelectedIndex() : 0);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void setAccessibilityDelegate() {
        initAccessibility();
    }

    public void setAdapter(@Nullable TimeSliderAdapter timeSliderAdapter) {
        this.adapter = timeSliderAdapter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void setItems(@NotNull List<? extends TimeSliderItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        TimeSliderAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.setItems(items);
        }
    }

    public void setPresenter(@NotNull EditArrivalPresenter editArrivalPresenter) {
        Intrinsics.checkNotNullParameter(editArrivalPresenter, "<set-?>");
        this.presenter = editArrivalPresenter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void setRecyclerAdapter() {
        FragmentEditArrivalTimeBinding fragmentEditArrivalTimeBinding = this.binding;
        if (fragmentEditArrivalTimeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditArrivalTimeBinding = null;
        }
        fragmentEditArrivalTimeBinding.recyclerTimeSlider.setAdapter(getAdapter());
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void setTitleAndContentDescription() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void setViewModel(@NotNull EditArrivalViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void showDefaultArrivalTimeDescription() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void showPreselectedArrivalTimeDescription() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView
    public void updateArrivalTime(@NotNull String time, @NotNull String timeLabel) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(timeLabel, "timeLabel");
        EditArrivalViewModel editArrivalViewModel = this.viewModel;
        if (editArrivalViewModel != null) {
            editArrivalViewModel.setArrivalTime(time);
        }
        EditArrivalViewModel editArrivalViewModel2 = this.viewModel;
        if (editArrivalViewModel2 != null) {
            editArrivalViewModel2.setArrivalTimeLabel(timeLabel);
        }
    }
}
