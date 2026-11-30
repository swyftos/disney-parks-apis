package com.disney.wdpro.facilityui.fragments.filters;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.viewmodels.d0;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001d\u0010,\u001a\u0004\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/filters/k;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "", "U", "Landroid/view/View;", "bottomSheet", "Z", "(Landroid/view/View;)V", "a0", "", "T", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/viewmodels/d0;", "filterViewModel$delegate", "Lkotlin/Lazy;", "getFilterViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/d0;", "filterViewModel", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k extends com.google.android.material.bottomsheet.b {

    @NotNull
    private static final String ARG_FILTER_STATE = "filter_state";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "FinderFiltersBottomSheetFragment";

    /* JADX INFO: renamed from: filterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy filterViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.filters.i
        public final Object invoke() {
            return k.V(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.filters.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/filters/k$a;", "", "<init>", "()V", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "Lcom/disney/wdpro/facilityui/fragments/filters/k;", "a", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)Lcom/disney/wdpro/facilityui/fragments/filters/k;", "", "ARG_FILTER_STATE", "Ljava/lang/String;", "TAG", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final k a(@NotNull FilterState filterState) {
            Intrinsics.checkNotNullParameter(filterState, "filterState");
            k kVar = new k();
            Bundle bundle = new Bundle();
            bundle.putSerializable(k.ARG_FILTER_STATE, filterState);
            kVar.setArguments(bundle);
            return kVar;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final int T() {
        return (int) (((double) requireContext().getResources().getDisplayMetrics().heightPixels) * 0.75d);
    }

    private final void U() {
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog == null || (viewFindViewById = dialog.findViewById(j2.design_bottom_sheet)) == null) {
            return;
        }
        Z(viewFindViewById);
        a0(viewFindViewById);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 V(k kVar) {
        r activity = kVar.getActivity();
        if (activity != null) {
            return (d0) v1.f(activity, kVar.getViewModelFactory()).a(d0.class);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(k kVar, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        kVar.dismiss();
        return Unit.INSTANCE;
    }

    private final void Z(View bottomSheet) {
        bottomSheet.setBackground(j.a.b(requireContext(), h2.bottom_sheet_background));
        bottomSheet.getLayoutParams().height = -2;
    }

    private final void a0(View bottomSheet) {
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(bottomSheet);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setMaxHeight(T());
        bottomSheetBehaviorFrom.setPeekHeight(0);
        bottomSheetBehaviorFrom.setSkipCollapsed(true);
        bottomSheetBehaviorFrom.setHideable(true);
    }

    private final d0 getFilterViewModel() {
        return (d0) this.filterViewModel.getValue();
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

    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super/*androidx.fragment.app.l*/.onCancel(dialog);
        d0 filterViewModel = getFilterViewModel();
        if (filterViewModel != null) {
            filterViewModel.G();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.l*/.onCreate(savedInstanceState);
        r activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((com.disney.wdpro.facilityui.b) application).m().b(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(l2.fragment_finder_filters_bottom_sheet, container, false);
    }

    public void onStart() {
        super.onStart();
        U();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        com.disney.wdpro.commons.livedata.b<Unit> bVarH0;
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (serializable = arguments.getSerializable(ARG_FILTER_STATE)) != null) {
            FilterState filterState = serializable instanceof FilterState ? (FilterState) serializable : null;
            if (filterState != null) {
                getChildFragmentManager().r().v(j2.bottom_sheet_content_container, g.INSTANCE.a(filterState, true, false)).k();
            }
        }
        d0 filterViewModel = getFilterViewModel();
        if (filterViewModel == null || (bVarH0 = filterViewModel.h0()) == null) {
            return;
        }
        bVarH0.observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.filters.j
            public final Object invoke(Object obj) {
                return k.X(this.a, (Unit) obj);
            }
        }));
    }
}
