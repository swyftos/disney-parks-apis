package com.disney.wdpro.family_and_friends_ui.profile.activity;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.base.FnFRecyclerViewAdapter;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment;
import com.disney.wdpro.friendsservices.business.ResetPinApiClient;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.adapters.ResetPinDelegateAdapter;
import com.disney.wdpro.profile_ui.model.adapter_items.ResetPinItem;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.squareup.otto.Subscribe;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabResetPinFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseFragment;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getAnalyticsPageName", "()Ljava/lang/String;", "onStart", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$PinStatusEvent;", "event", "getPinStatus", "(Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$PinStatusEvent;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "resetPinManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "getResetPinManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "setResetPinManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;)V", "Lcom/disney/wdpro/analytics/t;", "timeTracker", "Lcom/disney/wdpro/analytics/t;", "getTimeTracker", "()Lcom/disney/wdpro/analytics/t;", "setTimeTracker", "(Lcom/disney/wdpro/analytics/t;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileTabResetPinFragment extends FriendBaseFragment {

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ResetPinManager resetPinManager;

    @Inject
    public t timeTracker;

    @NotNull
    public String getAnalyticsPageName() {
        return "tools/account/profile/paymentmethod";
    }

    @Subscribe
    public final void getPinStatus(@NotNull ResetPinManager.PinStatusEvent event) {
        RecyclerView recyclerViewFindViewById;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsPinAvailable = event.isSuccess() ? ((ResetPinApiClient.ChargeAccountPinStatus) event.getPayload()).isPinAvailable() : false;
        View view = getView();
        if (view != null && (recyclerViewFindViewById = view.findViewById(R.id.recycler_view_reset_pin)) != null) {
            recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(requireContext()));
            FnFRecyclerViewAdapter fnFRecyclerViewAdapter = new FnFRecyclerViewAdapter();
            m1 delegateAdapters = fnFRecyclerViewAdapter.getDelegateAdapters();
            IntentNavigationEntry resetPinNavEntry = getProfileConfiguration().getResetPinNavEntry();
            Intrinsics.checkNotNull(resetPinNavEntry);
            delegateAdapters.a(8, new ResetPinDelegateAdapter(resetPinNavEntry));
            fnFRecyclerViewAdapter.addViewTypeOnceAndNotify(new ResetPinItem(zIsPinAvailable));
            recyclerViewFindViewById.setAdapter(fnFRecyclerViewAdapter);
        }
        t.r(getTimeTracker(), "ProfilePaymentGuestPin", false, (Integer) null, 6, (Object) null);
        hideProgress();
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final ResetPinManager getResetPinManager() {
        ResetPinManager resetPinManager = this.resetPinManager;
        if (resetPinManager != null) {
            return resetPinManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resetPinManager");
        return null;
    }

    @NotNull
    public final t getTimeTracker() {
        t tVar = this.timeTracker;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeTracker");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        return inflater.inflate(R.layout.fragment_reset_pin_tab, container, false);
    }

    public void onStart() {
        super.onStart();
        showProgress();
        t timeTracker = getTimeTracker();
        String simpleName = ProfileTabResetPinFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        t.o(timeTracker, "ProfilePaymentGuestPin", simpleName, t.c.PROFILE, t.b.FULL, (Map) null, false, (Integer) null, 112, (Object) null);
        String userSwid = ((f) this).authenticationManager.getUserSwid();
        if (userSwid != null) {
            getResetPinManager().getChargeAccountStatusBySwid(userSwid);
        }
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setResetPinManager(@NotNull ResetPinManager resetPinManager) {
        Intrinsics.checkNotNullParameter(resetPinManager, "<set-?>");
        this.resetPinManager = resetPinManager;
    }

    public final void setTimeTracker(@NotNull t tVar) {
        Intrinsics.checkNotNullParameter(tVar, "<set-?>");
        this.timeTracker = tVar;
    }
}
