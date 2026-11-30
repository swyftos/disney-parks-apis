package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.ExistingGuestsAdapter;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriendDuplicated;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.squareup.otto.Subscribe;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0002UTB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020 H\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0004¢\u0006\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R(\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020\u00188TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u001a¨\u0006V"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseSecondLevelFragment;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter$DuplicatedGuestActionsListener;", "<init>", "()V", "Lcom/disney/wdpro/commons/t;", "event", "", "manageResponseFlow", "(Lcom/disney/wdpro/commons/t;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "doNotAddGuest", "addGuestAnyway", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedAndInvitedEvent;", "onManagedFriendCreatedAndInvitedEvent", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedAndInvitedEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedEvent;", "onManagedFriendCreatedEvent", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedEvent;)V", "", "enableActions", "enableActionsInScreen", "(Z)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment$OnDuplicatedGuestListener;", "onDuplicatedGuestListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment$OnDuplicatedGuestListener;", "getOnDuplicatedGuestListener", "()Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment$OnDuplicatedGuestListener;", "setOnDuplicatedGuestListener", "(Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment$OnDuplicatedGuestListener;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "newGuest", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "getNewGuest", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "setNewGuest", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "existingGuests", "Ljava/util/List;", "getExistingGuests", "()Ljava/util/List;", "setExistingGuests", "(Ljava/util/List;)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter;", "existingGuestsAdapter", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter;", "getExistingGuestsAdapter", "()Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter;", "setExistingGuestsAdapter", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;", "duplicatedNewGuest", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;", "getDuplicatedNewGuest", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;", "setDuplicatedNewGuest", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;)V", "getHeaderTitle", "headerTitle", "Companion", "OnDuplicatedGuestListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DuplicatedGuestFragment extends FriendBaseSecondLevelFragment implements ExistingGuestsAdapter.DuplicatedGuestActionsListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String KEY_EXISTING_GUEST_DUPLICATED = "KEY_EXISTING_GUEST_DUPLICATED";

    @NotNull
    public static final String NEW_GUEST_KEY = "NEW_GUEST_KEY";
    protected UIManagedFriendDuplicated duplicatedNewGuest;
    protected List<? extends UIPerson> existingGuests;
    protected ExistingGuestsAdapter existingGuestsAdapter;

    @Inject
    public FriendManager friendManager;
    protected UIManagedFriend newGuest;
    protected OnDuplicatedGuestListener onDuplicatedGuestListener;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment$Companion;", "", "<init>", "()V", DuplicatedGuestFragment.NEW_GUEST_KEY, "", DuplicatedGuestFragment.KEY_EXISTING_GUEST_DUPLICATED, "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment;", "newGuest", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "existingGuests", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DuplicatedGuestFragment newInstance(@NotNull UIManagedFriend newGuest, @NotNull List<? extends UIPerson> existingGuests) {
            Intrinsics.checkNotNullParameter(newGuest, "newGuest");
            Intrinsics.checkNotNullParameter(existingGuests, "existingGuests");
            DuplicatedGuestFragment duplicatedGuestFragment = new DuplicatedGuestFragment();
            duplicatedGuestFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to(DuplicatedGuestFragment.NEW_GUEST_KEY, newGuest), TuplesKt.to(DuplicatedGuestFragment.KEY_EXISTING_GUEST_DUPLICATED, existingGuests)}));
            return duplicatedGuestFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment$OnDuplicatedGuestListener;", "", "onAddGuest", "", "newGuest", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "existingGuests", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "doNotAddGuest", "preventBack", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnDuplicatedGuestListener {
        void doNotAddGuest();

        void onAddGuest(@NotNull UIManagedFriend newGuest, @NotNull List<? extends UIPerson> existingGuests);

        void preventBack(boolean preventBack);
    }

    private final void manageResponseFlow(com.disney.wdpro.commons.t<?> event) {
        enableActionsInScreen(true);
        getExistingGuestsAdapter().setNewGuestCallInProgress(false);
        if (event.isSuccess()) {
            getOnDuplicatedGuestListener().onAddGuest(getNewGuest(), getExistingGuests());
        } else {
            getExistingGuestsAdapter().showNewGuestProgressWheel(getDuplicatedNewGuest(), false);
            showErrorBanner(R.array.banner_error_adding_duplicated_guest, FriendBannerConstants.ADDING_DUPLICATED_GUEST, new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.q
                public final Object invoke() {
                    return DuplicatedGuestFragment.manageResponseFlow$lambda$0(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit manageResponseFlow$lambda$0(DuplicatedGuestFragment duplicatedGuestFragment) {
        duplicatedGuestFragment.getExistingGuestsAdapter().addNewGuest(duplicatedGuestFragment.getDuplicatedNewGuest());
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final DuplicatedGuestFragment newInstance(@NotNull UIManagedFriend uIManagedFriend, @NotNull List<? extends UIPerson> list) {
        return INSTANCE.newInstance(uIManagedFriend, list);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.ExistingGuestsAdapter.DuplicatedGuestActionsListener
    public void addGuestAnyway() {
        enableActionsInScreen(false);
        String email = getNewGuest().getEmail();
        if (email == null || email.length() == 0) {
            getFriendManager().createManagedFriend(getNewGuest());
        } else {
            getFriendManager().createManagedFriendAndInvite(getNewGuest());
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.ExistingGuestsAdapter.DuplicatedGuestActionsListener
    public void doNotAddGuest() {
        getOnDuplicatedGuestListener().doNotAddGuest();
    }

    protected final void enableActionsInScreen(boolean enableActions) {
        if (enableActions) {
            getSnowballHeaderActionsListener().showHeader();
            getOnDuplicatedGuestListener().preventBack(false);
        } else {
            getSnowballHeaderActionsListener().hideHeader();
            getOnDuplicatedGuestListener().preventBack(true);
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_ADD_GUEST_DUPLICATE;
    }

    @NotNull
    protected final UIManagedFriendDuplicated getDuplicatedNewGuest() {
        UIManagedFriendDuplicated uIManagedFriendDuplicated = this.duplicatedNewGuest;
        if (uIManagedFriendDuplicated != null) {
            return uIManagedFriendDuplicated;
        }
        Intrinsics.throwUninitializedPropertyAccessException("duplicatedNewGuest");
        return null;
    }

    @NotNull
    protected final List<UIPerson> getExistingGuests() {
        List list = this.existingGuests;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("existingGuests");
        return null;
    }

    @NotNull
    protected final ExistingGuestsAdapter getExistingGuestsAdapter() {
        ExistingGuestsAdapter existingGuestsAdapter = this.existingGuestsAdapter;
        if (existingGuestsAdapter != null) {
            return existingGuestsAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("existingGuestsAdapter");
        return null;
    }

    @NotNull
    public final FriendManager getFriendManager() {
        FriendManager friendManager = this.friendManager;
        if (friendManager != null) {
            return friendManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("friendManager");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_add_guest_duplicated_screen_title, new String[0]);
    }

    @NotNull
    protected final UIManagedFriend getNewGuest() {
        UIManagedFriend uIManagedFriend = this.newGuest;
        if (uIManagedFriend != null) {
            return uIManagedFriend;
        }
        Intrinsics.throwUninitializedPropertyAccessException("newGuest");
        return null;
    }

    @NotNull
    protected final OnDuplicatedGuestListener getOnDuplicatedGuestListener() {
        OnDuplicatedGuestListener onDuplicatedGuestListener = this.onDuplicatedGuestListener;
        if (onDuplicatedGuestListener != null) {
            return onDuplicatedGuestListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onDuplicatedGuestListener");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        if (!(getActivity() instanceof OnDuplicatedGuestListener)) {
            throw new ClassCastException(getActivity() + " must implement OnDuplicatedGuestListener");
        }
        androidx.fragment.app.r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment.OnDuplicatedGuestListener");
        setOnDuplicatedGuestListener((OnDuplicatedGuestListener) activity);
        Object obj = requireArguments().get(NEW_GUEST_KEY);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend");
        setNewGuest((UIManagedFriend) obj);
        Object obj2 = requireArguments().get(KEY_EXISTING_GUEST_DUPLICATED);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.family_and_friends_ui.model.UIPerson>");
        setExistingGuests((List) obj2);
        getAccessibilityListener().announceScreenName(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_add_a_guest_fragment_screen, new String[0]));
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_duplicated_guest, container, false);
    }

    @Subscribe
    public final void onManagedFriendCreatedAndInvitedEvent(@NotNull FriendManager.ManagedFriendCreatedAndInvitedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        manageResponseFlow(event);
    }

    @Subscribe
    public final void onManagedFriendCreatedEvent(@NotNull FriendManager.ManagedFriendCreatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        manageResponseFlow(event);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        setExistingGuestsAdapter(new ExistingGuestsAdapter(rVarRequireActivity, this));
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.scrollable_child);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        recyclerViewFindViewById.setLayoutManager(linearLayoutManager);
        recyclerViewFindViewById.setAdapter(getExistingGuestsAdapter());
        setDuplicatedNewGuest(new UIManagedFriendDuplicated(getNewGuest()));
        getExistingGuestsAdapter().init(getDuplicatedNewGuest(), getExistingGuests());
    }

    protected final void setDuplicatedNewGuest(@NotNull UIManagedFriendDuplicated uIManagedFriendDuplicated) {
        Intrinsics.checkNotNullParameter(uIManagedFriendDuplicated, "<set-?>");
        this.duplicatedNewGuest = uIManagedFriendDuplicated;
    }

    protected final void setExistingGuests(@NotNull List<? extends UIPerson> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.existingGuests = list;
    }

    protected final void setExistingGuestsAdapter(@NotNull ExistingGuestsAdapter existingGuestsAdapter) {
        Intrinsics.checkNotNullParameter(existingGuestsAdapter, "<set-?>");
        this.existingGuestsAdapter = existingGuestsAdapter;
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }

    protected final void setNewGuest(@NotNull UIManagedFriend uIManagedFriend) {
        Intrinsics.checkNotNullParameter(uIManagedFriend, "<set-?>");
        this.newGuest = uIManagedFriend;
    }

    protected final void setOnDuplicatedGuestListener(@NotNull OnDuplicatedGuestListener onDuplicatedGuestListener) {
        Intrinsics.checkNotNullParameter(onDuplicatedGuestListener, "<set-?>");
        this.onDuplicatedGuestListener = onDuplicatedGuestListener;
    }
}
