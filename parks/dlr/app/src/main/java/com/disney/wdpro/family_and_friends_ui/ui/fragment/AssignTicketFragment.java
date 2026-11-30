package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.AssignTicketAdapter;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.VistaRadialLoaderFactory;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.squareup.otto.Subscribe;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 F2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003GHFB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0005J\u0015\u0010(\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b(\u0010\u000bR\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u0010-\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001e0>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006I"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter$OnGuestSelectionListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter$OnAddGuestItemClickListener;", "<init>", "()V", "", "retrieveInformation", "", "show", "showLandingLoader", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "friendItem", "onSelectedGuestChange", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "onAddGuestItemClick", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsAndUserEvent;", "event", "onFriendsAndUserEvent", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsAndUserEvent;)V", "configureLoader", "updateConfirmLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "landingLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "confirmLoader", "transparentLayer", "Landroid/view/View;", "Landroidx/recyclerview/widget/RecyclerView;", "assignTicketRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/Button;", "confirmButton", "Landroid/widget/Button;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter;", "assignTicketAdapter", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment$AssignTicketFragmentAddGuestListener;", "assignTicketFragmentAddGuestListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment$AssignTicketFragmentAddGuestListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment$AssignTicketFragmentConfirmListener;", "assignTicketFragmentConfirmListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment$AssignTicketFragmentConfirmListener;", "", "friendsList", "Ljava/util/List;", "selectedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "Companion", "AssignTicketFragmentAddGuestListener", "AssignTicketFragmentConfirmListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAssignTicketFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssignTicketFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1869#2,2:232\n*S KotlinDebug\n*F\n+ 1 AssignTicketFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment\n*L\n134#1:232,2\n*E\n"})
public final class AssignTicketFragment extends com.disney.wdpro.commons.f implements AssignTicketAdapter.OnGuestSelectionListener, AssignTicketAdapter.OnAddGuestItemClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String GUEST_IDS = "guestIds";
    private AssignTicketAdapter assignTicketAdapter;
    private AssignTicketFragmentAddGuestListener assignTicketFragmentAddGuestListener;
    private AssignTicketFragmentConfirmListener assignTicketFragmentConfirmListener;
    private RecyclerView assignTicketRecyclerView;
    private Button confirmButton;
    private VistaRadialLoader confirmLoader;
    private FriendManager friendManager;

    @NotNull
    private List<? extends UIFriend> friendsList = CollectionsKt.emptyList();
    private VistaRadialLoader landingLoader;
    private UIFriend selectedFriend;
    private View transparentLayer;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment$AssignTicketFragmentAddGuestListener;", "", "onAddGuestItemClick", "", "assignTicketFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment;", "friends", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AssignTicketFragmentAddGuestListener {
        void onAddGuestItemClick(@NotNull AssignTicketFragment assignTicketFragment, @NotNull List<? extends UIPerson> friends);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment$AssignTicketFragmentConfirmListener;", "", "onConfirmClick", "", "selectedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "onFriendsLoaded", "totalFriends", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AssignTicketFragmentConfirmListener {
        void onConfirmClick(@NotNull UIFriend selectedFriend);

        void onFriendsLoaded(int totalFriends);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment$Companion;", "", "<init>", "()V", "GUEST_IDS", "", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AssignTicketFragment newInstance() {
            return new AssignTicketFragment();
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final AssignTicketFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$0(AssignTicketFragment assignTicketFragment, View view) {
        assignTicketFragment.updateConfirmLoader(true);
        AssignTicketFragmentConfirmListener assignTicketFragmentConfirmListener = assignTicketFragment.assignTicketFragmentConfirmListener;
        UIFriend uIFriend = null;
        if (assignTicketFragmentConfirmListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketFragmentConfirmListener");
            assignTicketFragmentConfirmListener = null;
        }
        UIFriend uIFriend2 = assignTicketFragment.selectedFriend;
        if (uIFriend2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedFriend");
        } else {
            uIFriend = uIFriend2;
        }
        assignTicketFragmentConfirmListener.onConfirmClick(uIFriend);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrieveInformation() {
        showLandingLoader(true);
        String userSwid = ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid();
        if (userSwid != null) {
            FriendManager friendManager = this.friendManager;
            if (friendManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendManager");
                friendManager = null;
            }
            friendManager.fetchFriendsAndUser(userSwid, CollectionsKt.listOf(new GroupClassificationType[]{GroupClassificationType.FRIENDS, GroupClassificationType.TRAVELLING_PARTY}));
        }
    }

    private final void showLandingLoader(boolean show) {
        View view = this.landingLoader;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingLoader");
            view = null;
        }
        view.setVisibility(show ? 0 : 8);
        Button button = this.confirmButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmButton");
            button = null;
        }
        button.setVisibility(show ? 8 : 0);
        View view3 = this.assignTicketRecyclerView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketRecyclerView");
        } else {
            view2 = view3;
        }
        view2.setVisibility(show ? 8 : 0);
    }

    public final void configureLoader() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        VistaRadialLoaderFactory vistaRadialLoaderFactory = VistaRadialLoaderFactory.INSTANCE;
        com.disney.wdpro.support.radial_spinner.g gVarCreateModel = vistaRadialLoaderFactory.createModel(context, R.array.fnf_assign_ticket_confirm_loader_text);
        String simpleName = AssignTicketFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        com.disney.wdpro.support.radial_spinner.a aVarCreateReportModel = vistaRadialLoaderFactory.createReportModel("AssignTicketLoader", simpleName);
        VistaRadialLoader vistaRadialLoader = this.confirmLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(gVarCreateModel, aVarCreateReportModel);
        vistaRadialLoader.u();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "AssignTicketFragment";
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.AssignTicketAdapter.OnAddGuestItemClickListener
    public void onAddGuestItemClick() {
        AssignTicketFragmentAddGuestListener assignTicketFragmentAddGuestListener = this.assignTicketFragmentAddGuestListener;
        if (assignTicketFragmentAddGuestListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketFragmentAddGuestListener");
            assignTicketFragmentAddGuestListener = null;
        }
        assignTicketFragmentAddGuestListener.onAddGuestItemClick(this, this.friendsList);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        AssignTicketFragmentConfirmListener assignTicketFragmentConfirmListener;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        this.friendManager = ((FriendsUIComponentProvider) application).getFriendsComponent().getFriendManager();
        try {
            AssignTicketFragmentAddGuestListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment.AssignTicketFragmentAddGuestListener");
            this.assignTicketFragmentAddGuestListener = activity;
            try {
                if (getParentFragment() != null) {
                    Fragment parentFragment = getParentFragment();
                    Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment.AssignTicketFragmentConfirmListener");
                    assignTicketFragmentConfirmListener = (AssignTicketFragmentConfirmListener) parentFragment;
                } else {
                    AssignTicketFragmentConfirmListener activity2 = getActivity();
                    Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment.AssignTicketFragmentConfirmListener");
                    assignTicketFragmentConfirmListener = activity2;
                }
                this.assignTicketFragmentConfirmListener = assignTicketFragmentConfirmListener;
                Bundle arguments = getArguments();
                this.assignTicketAdapter = new AssignTicketAdapter(this, this, arguments != null ? arguments.getStringArrayList(GUEST_IDS) : null);
            } catch (ClassCastException unused) {
                throw new ClassCastException(getParentFragment() + "must implement AssignTicketFragmentConfirmListener");
            }
        } catch (ClassCastException unused2) {
            throw new ClassCastException(getActivity() + " must implement AssignTicketFragmentAddGuestListener");
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_assign_ticket, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Subscribe
    public final void onFriendsAndUserEvent(@NotNull FriendManager.FriendsAndUserEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        showLandingLoader(false);
        if (!event.isSuccess()) {
            com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.banner_error_general_error, new String[0]), FriendBannerConstants.SHARING_FRIENDS, getActivity()).B().c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment.onFriendsAndUserEvent.1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    AssignTicketFragment.this.retrieveInformation();
                }
            }).g().y();
            return;
        }
        Object payload = event.getPayload();
        Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.family_and_friends_ui.model.UIFriend>");
        this.friendsList = (List) payload;
        AssignTicketAdapter assignTicketAdapter = this.assignTicketAdapter;
        AssignTicketFragmentConfirmListener assignTicketFragmentConfirmListener = null;
        if (assignTicketAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketAdapter");
            assignTicketAdapter = null;
        }
        assignTicketAdapter.setFriendsAndUser(this.friendsList);
        Button button = this.confirmButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmButton");
            button = null;
        }
        button.setEnabled(true);
        onSelectedGuestChange(this.friendsList.get(0));
        AssignTicketFragmentConfirmListener assignTicketFragmentConfirmListener2 = this.assignTicketFragmentConfirmListener;
        if (assignTicketFragmentConfirmListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketFragmentConfirmListener");
        } else {
            assignTicketFragmentConfirmListener = assignTicketFragmentConfirmListener2;
        }
        assignTicketFragmentConfirmListener.onFriendsLoaded(this.friendsList.size());
    }

    public void onResume() {
        super.onResume();
        retrieveInformation();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.AssignTicketAdapter.OnGuestSelectionListener
    public void onSelectedGuestChange(@NotNull UIFriend friendItem) {
        Intrinsics.checkNotNullParameter(friendItem, "friendItem");
        for (UIFriend uIFriend : this.friendsList) {
            uIFriend.setSelected(Intrinsics.areEqual(uIFriend, friendItem));
        }
        this.selectedFriend = friendItem;
        RecyclerView.h hVar = this.assignTicketAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketAdapter");
            hVar = null;
        }
        hVar.notifyDataSetChanged();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        VistaRadialLoader vistaRadialLoaderFindViewById = view.findViewById(R.id.assign_ticket_loader);
        Intrinsics.checkNotNull(vistaRadialLoaderFindViewById, "null cannot be cast to non-null type com.disney.wdpro.support.radial_spinner.VistaRadialLoader");
        this.landingLoader = vistaRadialLoaderFindViewById;
        View viewFindViewById = view.findViewById(R.id.confirm_friends_and_family_button);
        Button button = (Button) viewFindViewById;
        button.setEnabled(false);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AssignTicketFragment.onViewCreated$lambda$0$0(this.a, view2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.confirmButton = button;
        VistaRadialLoader vistaRadialLoaderFindViewById2 = view.findViewById(R.id.confirm_loader);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById2, "findViewById(...)");
        this.confirmLoader = vistaRadialLoaderFindViewById2;
        configureLoader();
        View viewFindViewById2 = view.findViewById(R.id.confirm_transparency);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.transparentLayer = viewFindViewById2;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.recycler_view_assign_ticket);
        RecyclerView recyclerView = recyclerViewFindViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView.h hVar = this.assignTicketAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "apply(...)");
        this.assignTicketRecyclerView = recyclerView;
    }

    public final void updateConfirmLoader(boolean show) {
        Button button = this.confirmButton;
        View view = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmButton");
            button = null;
        }
        button.setVisibility(show ? 8 : 0);
        View view2 = this.assignTicketRecyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketRecyclerView");
            view2 = null;
        }
        view2.setFocusable(!show);
        View view3 = this.assignTicketRecyclerView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketRecyclerView");
            view3 = null;
        }
        view3.setImportantForAccessibility(show ? 4 : 1);
        View view4 = this.transparentLayer;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transparentLayer");
            view4 = null;
        }
        view4.setVisibility(show ? 0 : 8);
        View view5 = this.transparentLayer;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transparentLayer");
            view5 = null;
        }
        view5.setClickable(true);
        View view6 = this.confirmLoader;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmLoader");
        } else {
            view = view6;
        }
        view.setVisibility(show ? 0 : 8);
    }
}
