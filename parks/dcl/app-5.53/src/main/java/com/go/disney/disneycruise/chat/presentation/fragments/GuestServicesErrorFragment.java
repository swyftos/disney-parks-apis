package com.go.disney.disneycruise.chat.presentation.fragments;

import android.R;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.presentation.viewmodels.GuestServicesErrorViewModel;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuestServicesErrorFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J&\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/fragments/GuestServicesErrorFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "viewModel", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/GuestServicesErrorViewModel;", "errorMessage", "Landroid/widget/TextView;", "headerChatTitle", "closeNavigationChatButton", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initComponents", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class GuestServicesErrorFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private TextView closeNavigationChatButton;
    private TextView errorMessage;
    private TextView headerChatTitle;
    private GuestServicesErrorViewModel viewModel;

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initComponents();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_guest_services_error, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.errorMessage = (TextView) view.findViewById(R$id.errorMessage);
        this.headerChatTitle = (TextView) view.findViewById(R$id.headerChatTitle);
        this.closeNavigationChatButton = (TextView) view.findViewById(R$id.closeNavigationChatButton);
        TextView textView = this.errorMessage;
        if (textView != null) {
            textView.setText(getString(R$string.queue_notice_under_18));
        }
        TextView textView2 = this.headerChatTitle;
        if (textView2 != null) {
            textView2.setText(getString(R$string.guest_service_error_screen_title));
        }
        GuestServicesErrorViewModel guestServicesErrorViewModel = this.viewModel;
        if (guestServicesErrorViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            guestServicesErrorViewModel = null;
        }
        guestServicesErrorViewModel.trackChatErrorAgeRestrictionState();
        TextView textView3 = this.closeNavigationChatButton;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.GuestServicesErrorFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GuestServicesErrorFragment.onViewCreated$lambda$0(this.f$0, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(GuestServicesErrorFragment guestServicesErrorFragment, View view) {
        guestServicesErrorFragment.requireActivity().finish();
    }

    private final void initComponents() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        this.viewModel = (GuestServicesErrorViewModel) ViewModelProviders.of(this, ((ChatComponentProvider) application).getChatComponent().provideGuestServicesErrorViewModelFactory()).get(GuestServicesErrorViewModel.class);
    }

    /* JADX INFO: compiled from: GuestServicesErrorFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/fragments/GuestServicesErrorFragment$Companion;", "", "<init>", "()V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Landroidx/fragment/app/Fragment;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<Fragment> getNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(new GuestServicesErrorFragment()).withContainerId(com.go.disney.disneycruise.R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R.anim.fade_in, R.anim.fade_out)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
