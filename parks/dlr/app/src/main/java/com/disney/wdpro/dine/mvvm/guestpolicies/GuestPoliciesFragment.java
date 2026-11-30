package com.disney.wdpro.dine.mvvm.guestpolicies;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.FragmentDineUiTermsAndConditionsBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.support.anim.e;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/FragmentDineUiTermsAndConditionsBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/FragmentDineUiTermsAndConditionsBinding;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "", "onDestroyView", "displayGuestPolicies", "guestPoliciesModel", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestPoliciesFragment extends KDineBaseFragment {

    @NotNull
    private static final String ARG_GUEST_POLICIES = "ArgGuestPolicies";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private FragmentDineUiTermsAndConditionsBinding _binding;

    @Inject
    public HeaderActions headerActions;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesFragment$Companion;", "", "<init>", "()V", "ARG_GUEST_POLICIES", "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "guestPoliciesModel", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull GuestPoliciesModel guestPoliciesModel) {
            Intrinsics.checkNotNullParameter(guestPoliciesModel, "guestPoliciesModel");
            Bundle bundle = new Bundle();
            bundle.putSerializable(GuestPoliciesFragment.ARG_GUEST_POLICIES, guestPoliciesModel);
            GuestPoliciesFragment guestPoliciesFragment = new GuestPoliciesFragment();
            guestPoliciesFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(guestPoliciesFragment).withAnimations(new e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    private final void displayGuestPolicies(GuestPoliciesModel guestPoliciesModel) {
        getBinding().wvTermsAndConditions.loadDataWithBaseURL("file:///android_asset/", GuestPoliciesHtmlBuilder.INSTANCE.buildHtml(guestPoliciesModel.getPolicies()), "text/html; charset=utf-8", "utf-8", null);
    }

    private final FragmentDineUiTermsAndConditionsBinding getBinding() {
        FragmentDineUiTermsAndConditionsBinding fragmentDineUiTermsAndConditionsBinding = this._binding;
        Intrinsics.checkNotNull(fragmentDineUiTermsAndConditionsBinding);
        return fragmentDineUiTermsAndConditionsBinding;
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
        getHeaderActions().showTitle(true);
        getHeaderActions().updateTitle(getString(R.string.dine_booking_terms_and_conditions));
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(ARG_GUEST_POLICIES)) {
            return;
        }
        Object obj = arguments.get(ARG_GUEST_POLICIES);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel");
        displayGuestPolicies((GuestPoliciesModel) obj);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentDineUiTermsAndConditionsBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }
}
