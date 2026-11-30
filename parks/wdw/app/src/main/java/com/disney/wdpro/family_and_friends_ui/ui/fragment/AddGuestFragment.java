package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.AddGuestAdapter;
import com.disney.wdpro.family_and_friends_ui.adapter.ManagedGuestFormAdapter;
import com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter;
import com.disney.wdpro.family_and_friends_ui.analytics.AddAGuestAnalyticsHelper;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlphaLoader;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextAccessibilityStatefulBehavior;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.utils.ProfileUIViewUtils;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.views.HyperionButton;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u0087\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0004\u0088\u0001\u0087\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\tJ!\u0010\u0019\u001a\u00020\n2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u001bH\u0016¢\u0006\u0004\b*\u0010\u001eJ\u000f\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\tJ\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b2\u00101J\u0017\u00105\u001a\u00020\n2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u0012\u0012\u0004\u0012\u00020807j\b\u0012\u0004\u0012\u000208`9H\u0016¢\u0006\u0004\b:\u0010;J%\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020<2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0011H\u0016¢\u0006\u0004\bA\u0010\u0014J\u0017\u0010B\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0011H\u0016¢\u0006\u0004\bB\u0010\u0014J\u0017\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010D\u001a\u00020GH\u0007¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\n2\u0006\u0010D\u001a\u00020JH\u0007¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\n2\u0006\u0010D\u001a\u00020MH\u0007¢\u0006\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010uR\u0016\u0010z\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010xR\u0016\u0010|\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R\u001c\u0010~\u001a\b\u0012\u0004\u0012\u0002080\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0019\u0010\u0080\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0019\u0010\u0082\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0081\u0001R\u0016\u0010\u0084\u0001\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010,R\u0016\u0010\u0086\u0001\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010,¨\u0006\u0089\u0001"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseSecondLevelFragment;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnSaveGuestsListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnAnnounceAddAGuest;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter$OnCheckOptionListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;", "Lcom/disney/wdpro/support/dialog/p$d;", "<init>", "()V", "", "setKeyboardVisibilityListener", "fetchSuggestedFriends", "checkSelectedOptionAndAddGuests", "validateNewGuest", "addSuggestedFriends", "addManagedFriend", "", "msg", "showInlineLoader", "(Ljava/lang/String;)V", "hideInlineLoader", "", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "fieldsWithErrors", "updateButtonState", "(Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "getAnalyticsPageName", "()Ljava/lang/String;", "onSaveStatusChanged", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "friend", "onSelectedGuest", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "onUnselectedGuest", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "selectedOption", "onCheckOptionSelected", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;)V", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "Lkotlin/collections/ArrayList;", "provideFriendsToManagedGuestForm", "()Ljava/util/ArrayList;", "", "isValid", "onFormValidationListener", "(ZLjava/util/List;)V", "tag", "onErrorBannerRetry", "onErrorBannerDismiss", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AddSuggestedFriendsEvent;", "event", "onAddSuggestedFriendsEvent", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AddSuggestedFriendsEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedEvent;", "onManagedGuestCreated", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedAndInvitedEvent;", "onManagedGuestCreatedAndInvited", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedAndInvitedEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SuggestedFriendsEvent;", "onFriendsSuggestionsEvent", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SuggestedFriendsEvent;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "Lcom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper;", "addAGuestAnalyticsHelper", "Lcom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper;", "getAddAGuestAnalyticsHelper", "()Lcom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper;", "setAddAGuestAnalyticsHelper", "(Lcom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment$OnGuestAddedListener;", "onGuestAddedListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment$OnGuestAddedListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "addFriendByQrCodeListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter;", "addGuestAdapter", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AddGuestAdapter;", "rootView", "Landroid/view/View;", "Landroidx/recyclerview/widget/RecyclerView;", "friendLandingRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/support/views/HyperionButton;", "addGuestButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAccessibilityStatefulBehavior;", "accessibilityAddGuestButton", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAccessibilityStatefulBehavior;", "useCameraButton", "accessibilityUseCameraButton", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader;", "footerLoader", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader;", "friendsList", "Ljava/util/List;", "formValid", "Z", "addingGuest", "getHeaderTitle", "headerTitle", "getHeaderContentDescription", "headerContentDescription", "Companion", "OnGuestAddedListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddGuestFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddGuestFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,594:1\n774#2:595\n865#2,2:596\n*S KotlinDebug\n*F\n+ 1 AddGuestFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment\n*L\n469#1:595\n469#1:596,2\n*E\n"})
public final class AddGuestFragment extends FriendBaseSecondLevelFragment implements AddGuestAdapter.OnSaveGuestsListener, AddGuestAdapter.OnAnnounceAddAGuest, AddGuestAdapter.OnCheckOptionListener, ManagedGuestFormAdapter.FriendProvider, ManagedGuestFormAdapter.ManagedGuestOnValidationListener, com.disney.wdpro.support.dialog.p.d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EMPTY_SECTION_IS_SHOWING_KEY = "EMPTY_SECTION_IS_SHOWING";

    @NotNull
    private static final String FORM_VALID_KEY = "FORM_VALID_KEY";

    @NotNull
    private static final String FRIENDS_LIST_KEY = "FRIENDS_LIST";

    @NotNull
    private static final String LEFT_OUT_SUGGESTIONS_LIST_KEY = "LEFT_OUT_SUGGESTIONS_LIST";

    @NotNull
    private static final String MANAGED_GUEST_FORM_DATA_KEY = "MANAGED_GUEST_FORM_DATA";
    private static final int MAX_SUGGESTED_FRIENDS_TO_ADD = 10;

    @NotNull
    private static final String OPTION_ADD_GUEST_SELECTED_KEY = "OPTION_ADD_GUEST_SELECTED";

    @NotNull
    private static final String SELECTED_SUGGESTIONS_LIST_KEY = "SELECTED_SUGGESTIONS_LIST";
    private static final int SINGLE_QUANTITY = 1;
    private GlueTextAccessibilityStatefulBehavior accessibilityAddGuestButton;
    private GlueTextAccessibilityStatefulBehavior accessibilityUseCameraButton;

    @Inject
    public AddAGuestAnalyticsHelper addAGuestAnalyticsHelper;
    private AddFriendByQRCodeFragment.AddFriendByQRCodeListener addFriendByQrCodeListener;
    private AddGuestAdapter addGuestAdapter;
    private HyperionButton addGuestButton;
    private boolean addingGuest;
    private AlphaLoader footerLoader;
    private boolean formValid;
    private RecyclerView friendLandingRecyclerView;

    @Inject
    public FriendManager friendManager;

    @NotNull
    private List<? extends UIPerson> friendsList = CollectionsKt.emptyList();
    private OnGuestAddedListener onGuestAddedListener;

    @Inject
    public ProfileConfiguration profileConfiguration;
    private View rootView;
    private HyperionButton useCameraButton;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment$Companion;", "", "<init>", "()V", AddGuestFragment.FORM_VALID_KEY, "", "OPTION_ADD_GUEST_SELECTED_KEY", "MANAGED_GUEST_FORM_DATA_KEY", "SELECTED_SUGGESTIONS_LIST_KEY", "LEFT_OUT_SUGGESTIONS_LIST_KEY", "EMPTY_SECTION_IS_SHOWING_KEY", "FRIENDS_LIST_KEY", "MAX_SUGGESTED_FRIENDS_TO_ADD", "", "SINGLE_QUANTITY", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment;", Constants.FRIENDS, "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AddGuestFragment newInstance(@NotNull List<? extends UIPerson> friends) {
            Intrinsics.checkNotNullParameter(friends, Constants.FRIENDS);
            AddGuestFragment addGuestFragment = new AddGuestFragment();
            addGuestFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to(AddGuestFragment.FRIENDS_LIST_KEY, com.google.common.collect.q1.j(friends))}));
            return addGuestFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment$OnGuestAddedListener;", "", "onGuestAdded", "", "onDuplicatedGuest", "duplicatedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "existingGuests", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnGuestAddedListener {
        void onDuplicatedGuest(@NotNull UIManagedFriend duplicatedFriend, @NotNull List<? extends UIPerson> existingGuests);

        void onGuestAdded();
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RadioButtonAdapter.OptionSelectedListener.SelectedOption.values().length];
            try {
                iArr[RadioButtonAdapter.OptionSelectedListener.SelectedOption.FIRST_OPTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RadioButtonAdapter.OptionSelectedListener.SelectedOption.SECOND_OPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RadioButtonAdapter.OptionSelectedListener.SelectedOption.THIRD_OPTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void addManagedFriend() {
        AddGuestAdapter addGuestAdapter = this.addGuestAdapter;
        if (addGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter = null;
        }
        UIManagedFriend managedFriendToCreate = addGuestAdapter.getManagedFriendToCreate();
        String email = managedFriendToCreate.getEmail();
        if (email == null || email.length() == 0) {
            getFriendManager().createManagedFriend(managedFriendToCreate);
        } else {
            getFriendManager().createManagedFriendAndInvite(managedFriendToCreate);
        }
        getAddAGuestAnalyticsHelper().sendAddManualGuestClickedEvent(1);
        showInlineLoader(ProfileGlueTextUtilsKt.resolveGlueTextForPluralsRes(getResources(), R.array.fnf_add_guests_footer_loader_msg, 1, new String[0]));
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [android.app.Dialog, com.disney.wdpro.family_and_friends_ui.ui.view.AlphaLoader] */
    private final void addSuggestedFriends() {
        AddGuestAdapter addGuestAdapter = this.addGuestAdapter;
        if (addGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter = null;
        }
        List<UIPerson> suggestedFriendsToAdd = addGuestAdapter.getSuggestedFriendsToAdd();
        if (suggestedFriendsToAdd.size() > 10) {
            Banner.from(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.banner_error_above_suggested_friends_limit, new String[0]), FriendBannerConstants.SUGGESTED_FRIENDS_MAX_INVITATIONS_LIMIT_FAILED, getActivity()).y();
            return;
        }
        String strResolveGlueTextForPluralsRes = ProfileGlueTextUtilsKt.resolveGlueTextForPluralsRes(getResources(), R.array.fnf_add_guests_footer_loader_msg, suggestedFriendsToAdd.size(), new String[0]);
        getFriendManager().addSuggestedFriends(suggestedFriendsToAdd);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        ?? alphaLoader = new AlphaLoader((Context) rVarRequireActivity, strResolveGlueTextForPluralsRes, AlphaLoader.Alignment.BOTTOM);
        this.footerLoader = alphaLoader;
        alphaLoader.show();
        getAddAGuestAnalyticsHelper().sendAddConnectedGuestClickedEvent(getAddAGuestAnalyticsHelper().checkSelectedGuestsTypeForAnalytics(suggestedFriendsToAdd), suggestedFriendsToAdd.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkSelectedOptionAndAddGuests() {
        AddGuestAdapter addGuestAdapter = this.addGuestAdapter;
        if (addGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[addGuestAdapter.getHowToAddFriendSelectedOption().ordinal()];
        if (i == 1) {
            addSuggestedFriends();
            return;
        }
        if (i == 2) {
            validateNewGuest();
            return;
        }
        AddFriendByQRCodeFragment.AddFriendByQRCodeListener addFriendByQRCodeListener = this.addFriendByQrCodeListener;
        if (addFriendByQRCodeListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addFriendByQrCodeListener");
            addFriendByQRCodeListener = null;
        }
        addFriendByQRCodeListener.onAddFriendByQRCode(null);
    }

    private final void fetchSuggestedFriends() {
        AddGuestAdapter addGuestAdapter = this.addGuestAdapter;
        AddGuestAdapter addGuestAdapter2 = null;
        if (addGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter = null;
        }
        if (!addGuestAdapter.isLoaderAdded()) {
            AddGuestAdapter addGuestAdapter3 = this.addGuestAdapter;
            if (addGuestAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            } else {
                addGuestAdapter2 = addGuestAdapter3;
            }
            addGuestAdapter2.showLoadingScreen();
        }
        String userSwid = ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid();
        if (userSwid != null) {
            getFriendManager().fetchSuggestedFriends(userSwid);
        }
    }

    private final void hideInlineLoader() {
        this.addingGuest = false;
        AddGuestAdapter addGuestAdapter = this.addGuestAdapter;
        View view = null;
        if (addGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter = null;
        }
        addGuestAdapter.hideAddingGuestLoader();
        getSnowballHeaderActionsListener().showHeader();
        View view2 = this.addGuestButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
        } else {
            view = view2;
        }
        view.setVisibility(0);
    }

    @JvmStatic
    @NotNull
    public static final AddGuestFragment newInstance(@NotNull List<? extends UIPerson> list) {
        return INSTANCE.newInstance(list);
    }

    private final void setKeyboardVisibilityListener() {
        androidx.core.view.r0.A0(requireActivity().getWindow().getDecorView().getRootView(), new androidx.core.view.d0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.m
            public final androidx.core.view.l1 a(View view, androidx.core.view.l1 l1Var) {
                return AddGuestFragment.setKeyboardVisibilityListener$lambda$0(this.a, view, l1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.core.view.l1 setKeyboardVisibilityListener$lambda$0(AddGuestFragment addGuestFragment, View view, androidx.core.view.l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        View view2 = null;
        if (l1Var.v(androidx.core.view.l1.r.d())) {
            View view3 = addGuestFragment.addGuestButton;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
            } else {
                view2 = view3;
            }
            view2.setVisibility(8);
            return l1Var;
        }
        View view4 = addGuestFragment.addGuestButton;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
            view4 = null;
        }
        view4.setVisibility(0);
        updateButtonState$default(addGuestFragment, null, 1, null);
        return l1Var;
    }

    private final void showInlineLoader(String msg) {
        this.addingGuest = true;
        AddGuestAdapter addGuestAdapter = this.addGuestAdapter;
        View view = null;
        if (addGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter = null;
        }
        RecyclerView recyclerView = this.friendLandingRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingRecyclerView");
            recyclerView = null;
        }
        addGuestAdapter.showAddingGuestLoader(recyclerView, msg);
        getSnowballHeaderActionsListener().hideHeader();
        View view2 = this.addGuestButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    private final void updateButtonState(List<? extends AbstractFloatLabelTextField> fieldsWithErrors) {
        if (this.addingGuest) {
            return;
        }
        AddGuestAdapter addGuestAdapter = this.addGuestAdapter;
        HyperionButton hyperionButton = null;
        if (addGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[addGuestAdapter.getHowToAddFriendSelectedOption().ordinal()];
        if (i == 1) {
            View view = this.useCameraButton;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("useCameraButton");
                view = null;
            }
            view.setVisibility(8);
            View view2 = this.addGuestButton;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
                view2 = null;
            }
            view2.setVisibility(0);
            GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior = this.accessibilityAddGuestButton;
            if (glueTextAccessibilityStatefulBehavior == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityAddGuestButton");
                glueTextAccessibilityStatefulBehavior = null;
            }
            AddGuestAdapter addGuestAdapter2 = this.addGuestAdapter;
            if (addGuestAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                addGuestAdapter2 = null;
            }
            glueTextAccessibilityStatefulBehavior.setEnabled(addGuestAdapter2.isConnectWithSectionAdded());
            GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior2 = this.accessibilityAddGuestButton;
            if (glueTextAccessibilityStatefulBehavior2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityAddGuestButton");
                glueTextAccessibilityStatefulBehavior2 = null;
            }
            HyperionButton hyperionButton2 = this.addGuestAdapter;
            if (hyperionButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            } else {
                hyperionButton = hyperionButton2;
            }
            glueTextAccessibilityStatefulBehavior2.setText(hyperionButton.getSuggestedFriendsToAdd().size() > 1 ? R.array.fnf_add_multiple_guests_btn_text : R.array.fnf_add_single_guest_btn_text);
            return;
        }
        if (i == 3) {
            View view3 = this.addGuestButton;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
                view3 = null;
            }
            view3.setVisibility(8);
            HyperionButton hyperionButton3 = this.useCameraButton;
            if (hyperionButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("useCameraButton");
            } else {
                hyperionButton = hyperionButton3;
            }
            hyperionButton.setVisibility(0);
            return;
        }
        View view4 = this.useCameraButton;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useCameraButton");
            view4 = null;
        }
        view4.setVisibility(8);
        View view5 = this.addGuestButton;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
            view5 = null;
        }
        view5.setVisibility(0);
        String strExtractErrorMessages = ProfileUIViewUtils.extractErrorMessages(new com.disney.wdpro.support.accessibility.d(getContext()), fieldsWithErrors);
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior3 = this.accessibilityAddGuestButton;
        if (glueTextAccessibilityStatefulBehavior3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityAddGuestButton");
            glueTextAccessibilityStatefulBehavior3 = null;
        }
        glueTextAccessibilityStatefulBehavior3.setEnabled(this.formValid, strExtractErrorMessages);
        HyperionButton hyperionButton4 = this.accessibilityAddGuestButton;
        if (hyperionButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityAddGuestButton");
        } else {
            hyperionButton = hyperionButton4;
        }
        hyperionButton.setText(R.array.fnf_add_single_guest_btn_text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void updateButtonState$default(AddGuestFragment addGuestFragment, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        addGuestFragment.updateButtonState(list);
    }

    private final void validateNewGuest() {
        String userEmail = ((com.disney.wdpro.commons.f) this).authenticationManager.getUserEmail();
        AddGuestAdapter addGuestAdapter = null;
        if (userEmail != null) {
            AddGuestAdapter addGuestAdapter2 = this.addGuestAdapter;
            if (addGuestAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                addGuestAdapter2 = null;
            }
            if (StringsKt.equals(userEmail, addGuestAdapter2.getManagedFriendToCreate().getEmail(), true)) {
                Banner.from(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.banner_error_adding_guest_own, new String[0]), getTag(), getActivity()).c(this).g().y();
                return;
            }
        }
        AddGuestAdapter addGuestAdapter3 = this.addGuestAdapter;
        if (addGuestAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter3 = null;
        }
        UIManagedFriend managedFriendToCreate = addGuestAdapter3.getManagedFriendToCreate();
        List<? extends UIPerson> list = this.friendsList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            UIPerson uIPerson = (UIPerson) obj;
            if (StringsKt.equals(StringsKt.trim((CharSequence) uIPerson.getFirstName()).toString(), StringsKt.trim((CharSequence) managedFriendToCreate.getFirstName()).toString(), true) && StringsKt.equals(StringsKt.trim((CharSequence) uIPerson.getLastName()).toString(), StringsKt.trim((CharSequence) managedFriendToCreate.getLastName()).toString(), true)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            addManagedFriend();
            return;
        }
        AddGuestAdapter addGuestAdapter4 = this.addGuestAdapter;
        if (addGuestAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter4 = null;
        }
        addGuestAdapter4.setUiManagedFriendForm();
        OnGuestAddedListener onGuestAddedListener = this.onGuestAddedListener;
        if (onGuestAddedListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onGuestAddedListener");
            onGuestAddedListener = null;
        }
        AddGuestAdapter addGuestAdapter5 = this.addGuestAdapter;
        if (addGuestAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
        } else {
            addGuestAdapter = addGuestAdapter5;
        }
        onGuestAddedListener.onDuplicatedGuest(addGuestAdapter.getManagedFriendToCreate(), arrayList);
    }

    @NotNull
    public final AddAGuestAnalyticsHelper getAddAGuestAnalyticsHelper() {
        AddAGuestAnalyticsHelper addAGuestAnalyticsHelper = this.addAGuestAnalyticsHelper;
        if (addAGuestAnalyticsHelper != null) {
            return addAGuestAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("addAGuestAnalyticsHelper");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_ADD_GUEST;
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
    protected String getHeaderContentDescription() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_button_add_a_guest, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_button_add_a_guest, new String[0]);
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

    @Subscribe
    public final void onAddSuggestedFriendsEvent(@NotNull FriendManager.AddSuggestedFriendsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        androidx.appcompat.app.m mVar = this.footerLoader;
        OnGuestAddedListener onGuestAddedListener = null;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("footerLoader");
            mVar = null;
        }
        mVar.dismiss();
        if (!event.isSuccess()) {
            showErrorBanner(R.array.banner_error_adding_guest, FriendBannerConstants.ADDING_FRIENDS_FAILED, this);
            return;
        }
        OnGuestAddedListener onGuestAddedListener2 = this.onGuestAddedListener;
        if (onGuestAddedListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onGuestAddedListener");
        } else {
            onGuestAddedListener = onGuestAddedListener2;
        }
        onGuestAddedListener.onGuestAdded();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.family_and_friends_ui.adapter.AddGuestAdapter.OnCheckOptionListener
    public void onCheckOptionSelected(@NotNull RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        View view = null;
        if (selectedOption == RadioButtonAdapter.OptionSelectedListener.SelectedOption.THIRD_OPTION) {
            View view2 = this.addGuestButton;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = this.useCameraButton;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("useCameraButton");
            } else {
                view = view3;
            }
            view.setVisibility(0);
            getAddAGuestAnalyticsHelper().sendConnectionMethodSelected(selectedOption);
            return;
        }
        View view4 = this.useCameraButton;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useCameraButton");
            view4 = null;
        }
        view4.setVisibility(8);
        View view5 = this.addGuestButton;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
        } else {
            view = view5;
        }
        view.setVisibility(0);
        getAddAGuestAnalyticsHelper().sendConnectionMethodSelected(selectedOption);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            OnGuestAddedListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment.OnGuestAddedListener");
            this.onGuestAddedListener = activity;
            try {
                AddFriendByQRCodeFragment.AddFriendByQRCodeListener activity2 = getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener");
                this.addFriendByQrCodeListener = activity2;
                getAccessibilityListener().announceScreenName(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_add_a_guest_fragment_screen, new String[0]));
                requireArguments().setClassLoader(AddGuestFragment.class.getClassLoader());
                Object obj = requireArguments().get(FRIENDS_LIST_KEY);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.family_and_friends_ui.model.UIPerson>");
                this.friendsList = (List) obj;
                if (savedInstanceState != null) {
                    this.formValid = savedInstanceState.getBoolean(FORM_VALID_KEY, false);
                }
                setKeyboardVisibilityListener();
            } catch (ClassCastException unused) {
                throw new ClassCastException(getActivity() + " must implement AddFriendByQRCodeListener");
            }
        } catch (ClassCastException unused2) {
            throw new ClassCastException(getActivity() + " must implement OnGuestAddedListener");
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_add_guest, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewInflate = null;
        }
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.recycler_view_add_a_guest);
        RecyclerView recyclerView = recyclerViewFindViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "apply(...)");
        this.friendLandingRecyclerView = recyclerView;
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        HyperionButton hyperionButtonFindViewById = view.findViewById(R.id.add_guest_btn);
        HyperionButton hyperionButton = hyperionButtonFindViewById;
        hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.checkSelectedOptionAndAddGuests();
            }
        });
        Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById, "apply(...)");
        this.addGuestButton = hyperionButton;
        if (hyperionButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
            hyperionButton = null;
        }
        this.accessibilityAddGuestButton = new GlueTextAccessibilityStatefulBehavior(hyperionButton, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_add_single_guest_btn_text, new String[0]), "", "");
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        HyperionButton hyperionButtonFindViewById2 = view2.findViewById(R.id.use_camera_btn);
        HyperionButton hyperionButton2 = hyperionButtonFindViewById2;
        hyperionButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.checkSelectedOptionAndAddGuests();
            }
        });
        Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById2, "apply(...)");
        this.useCameraButton = hyperionButton2;
        if (hyperionButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useCameraButton");
            hyperionButton2 = null;
        }
        this.accessibilityUseCameraButton = new GlueTextAccessibilityStatefulBehavior(hyperionButton2, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_use_camera_btn_text, new String[0]), "", "");
        View view3 = this.rootView;
        if (view3 != null) {
            return view3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public void onErrorBannerDismiss(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public void onErrorBannerRetry(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        int iHashCode = tag.hashCode();
        if (iHashCode == -126043037) {
            if (tag.equals(FriendBannerConstants.LOADING_FRIEND_LANDING_FAILED)) {
                fetchSuggestedFriends();
            }
        } else if (iHashCode == -77338971) {
            if (tag.equals(FriendBannerConstants.ADDING_FRIENDS_FAILED)) {
                addSuggestedFriends();
            }
        } else if (iHashCode == -47963936 && tag.equals(FriendBannerConstants.ADDING_FRIEND_FAILED)) {
            addManagedFriend();
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.ManagedGuestFormAdapter.ManagedGuestOnValidationListener
    public void onFormValidationListener(boolean isValid, @NotNull List<? extends AbstractFloatLabelTextField> fieldsWithErrors) {
        Intrinsics.checkNotNullParameter(fieldsWithErrors, "fieldsWithErrors");
        this.formValid = isValid;
        updateButtonState(fieldsWithErrors);
    }

    @Subscribe
    public final void onFriendsSuggestionsEvent(@NotNull FriendManager.SuggestedFriendsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AddGuestAdapter addGuestAdapter = null;
        if (!event.isSuccess()) {
            AddGuestAdapter addGuestAdapter2 = this.addGuestAdapter;
            if (addGuestAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            } else {
                addGuestAdapter = addGuestAdapter2;
            }
            addGuestAdapter.showEmptyScreen();
            showErrorBanner(R.array.banner_error_getting_friend_of_friends, FriendBannerConstants.LOADING_FRIEND_LANDING_FAILED, this);
            return;
        }
        RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption = RadioButtonAdapter.OptionSelectedListener.SelectedOption.SECOND_OPTION;
        AddGuestAdapter addGuestAdapter3 = this.addGuestAdapter;
        if (addGuestAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter3 = null;
        }
        if (selectedOption != addGuestAdapter3.getHowToAddFriendSelectedOption()) {
            AddGuestAdapter addGuestAdapter4 = this.addGuestAdapter;
            if (addGuestAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            } else {
                addGuestAdapter = addGuestAdapter4;
            }
            Object payload = event.getPayload();
            Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.family_and_friends_ui.model.UIPerson>");
            addGuestAdapter.setFriendsSuggestions((List) payload);
            return;
        }
        AddGuestAdapter addGuestAdapter5 = this.addGuestAdapter;
        if (addGuestAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
        } else {
            addGuestAdapter = addGuestAdapter5;
        }
        ArrayList arrayListI = com.google.common.collect.q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        Object payload2 = event.getPayload();
        Intrinsics.checkNotNull(payload2, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.family_and_friends_ui.model.UIPerson>");
        addGuestAdapter.setFriendsSuggestions(arrayListI, (List) payload2);
    }

    @Subscribe
    public final void onManagedGuestCreated(@NotNull FriendManager.ManagedFriendCreatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        hideInlineLoader();
        if (!event.isSuccess()) {
            showErrorBanner(R.array.banner_error_adding_guest, FriendBannerConstants.ADDING_FRIEND_FAILED, this);
            return;
        }
        OnGuestAddedListener onGuestAddedListener = this.onGuestAddedListener;
        if (onGuestAddedListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onGuestAddedListener");
            onGuestAddedListener = null;
        }
        onGuestAddedListener.onGuestAdded();
    }

    @Subscribe
    public final void onManagedGuestCreatedAndInvited(@NotNull FriendManager.ManagedFriendCreatedAndInvitedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            hideInlineLoader();
            showErrorBanner(R.array.banner_error_adding_guest, FriendBannerConstants.ADDING_FRIENDS_FAILED, this);
            return;
        }
        OnGuestAddedListener onGuestAddedListener = this.onGuestAddedListener;
        if (onGuestAddedListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onGuestAddedListener");
            onGuestAddedListener = null;
        }
        onGuestAddedListener.onGuestAdded();
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean(FORM_VALID_KEY, this.formValid);
        AddGuestAdapter addGuestAdapter = this.addGuestAdapter;
        HyperionButton hyperionButton = null;
        if (addGuestAdapter != null) {
            if (addGuestAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                addGuestAdapter = null;
            }
            RadioButtonAdapter.OptionSelectedListener.SelectedOption howToAddFriendSelectedOption = addGuestAdapter.getHowToAddFriendSelectedOption();
            outState.putInt(OPTION_ADD_GUEST_SELECTED_KEY, howToAddFriendSelectedOption.ordinal());
            if (RadioButtonAdapter.OptionSelectedListener.SelectedOption.SECOND_OPTION == howToAddFriendSelectedOption) {
                AddGuestAdapter addGuestAdapter2 = this.addGuestAdapter;
                if (addGuestAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                    addGuestAdapter2 = null;
                }
                outState.putParcelable(MANAGED_GUEST_FORM_DATA_KEY, addGuestAdapter2.getManagedFriendToCreate());
                AddGuestAdapter addGuestAdapter3 = this.addGuestAdapter;
                if (addGuestAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                    addGuestAdapter3 = null;
                }
                outState.putParcelableArrayList(SELECTED_SUGGESTIONS_LIST_KEY, com.google.common.collect.q1.j(addGuestAdapter3.getSuggestedFriendsToAdd()));
                HyperionButton hyperionButton2 = this.addGuestAdapter;
                if (hyperionButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                } else {
                    hyperionButton = hyperionButton2;
                }
                outState.putParcelableArrayList(LEFT_OUT_SUGGESTIONS_LIST_KEY, com.google.common.collect.q1.j(hyperionButton.getSuggestedFriendsLeftOut()));
            } else {
                AddGuestAdapter addGuestAdapter4 = this.addGuestAdapter;
                if (addGuestAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                    addGuestAdapter4 = null;
                }
                if (addGuestAdapter4.isEmptySectionAdded()) {
                    outState.putBoolean(EMPTY_SECTION_IS_SHOWING_KEY, true);
                } else {
                    AddGuestAdapter addGuestAdapter5 = this.addGuestAdapter;
                    if (addGuestAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                        addGuestAdapter5 = null;
                    }
                    outState.putParcelableArrayList(SELECTED_SUGGESTIONS_LIST_KEY, com.google.common.collect.q1.j(addGuestAdapter5.getSuggestedFriendsToAdd()));
                    HyperionButton hyperionButton3 = this.addGuestAdapter;
                    if (hyperionButton3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                    } else {
                        hyperionButton = hyperionButton3;
                    }
                    outState.putParcelableArrayList(LEFT_OUT_SUGGESTIONS_LIST_KEY, com.google.common.collect.q1.j(hyperionButton.getSuggestedFriendsLeftOut()));
                }
            }
        } else {
            HyperionButton hyperionButton4 = this.addGuestButton;
            if (hyperionButton4 != null) {
                if (hyperionButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
                } else {
                    hyperionButton = hyperionButton4;
                }
                hyperionButton.setVisibility(8);
                this.addingGuest = false;
            }
        }
        super.onSaveInstanceState(outState);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.AddGuestAdapter.OnSaveGuestsListener
    public void onSaveStatusChanged() {
        Banner.dismissCurrentBanner();
        updateButtonState$default(this, null, 1, null);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.AddGuestAdapter.OnAnnounceAddAGuest
    public void onSelectedGuest(@NotNull UIFriend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        dVar.f(FriendUtils.getGuestFullNameForAccessibility(contextRequireContext, friend));
        dVar.a(R.string.accessibility_selected);
        view.announceForAccessibility(dVar.toString());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.AddGuestAdapter.OnAnnounceAddAGuest
    public void onUnselectedGuest(@NotNull UIFriend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        dVar.f(FriendUtils.getGuestFullNameForAccessibility(contextRequireContext, friend));
        dVar.a(R.string.accessibility_unselected);
        view.announceForAccessibility(dVar.toString());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        this.addGuestAdapter = new AddGuestAdapter(getContext(), this, this, this, this, this, getProfileConfiguration().getQrCodeLinkingConfig());
        RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption = RadioButtonAdapter.OptionSelectedListener.SelectedOption.FIRST_OPTION;
        AddGuestAdapter addGuestAdapter = null;
        if (savedInstanceState != null) {
            RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption2 = RadioButtonAdapter.OptionSelectedListener.SelectedOption.values()[savedInstanceState.getInt(OPTION_ADD_GUEST_SELECTED_KEY)];
            if (selectedOption != selectedOption2) {
                UIManagedFriend uIManagedFriend = (UIManagedFriend) savedInstanceState.getParcelable(MANAGED_GUEST_FORM_DATA_KEY);
                ArrayList parcelableArrayList = savedInstanceState.getParcelableArrayList(SELECTED_SUGGESTIONS_LIST_KEY);
                ArrayList parcelableArrayList2 = savedInstanceState.getParcelableArrayList(LEFT_OUT_SUGGESTIONS_LIST_KEY);
                AddGuestAdapter addGuestAdapter2 = this.addGuestAdapter;
                if (addGuestAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                    addGuestAdapter2 = null;
                }
                Intrinsics.checkNotNull(parcelableArrayList);
                Intrinsics.checkNotNull(parcelableArrayList2);
                addGuestAdapter2.setFriendsSuggestions(parcelableArrayList, parcelableArrayList2);
                AddGuestAdapter addGuestAdapter3 = this.addGuestAdapter;
                if (addGuestAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                    addGuestAdapter3 = null;
                }
                addGuestAdapter3.showCreateManagedGuestForm(uIManagedFriend);
            } else if (savedInstanceState.getBoolean(EMPTY_SECTION_IS_SHOWING_KEY)) {
                AddGuestAdapter addGuestAdapter4 = this.addGuestAdapter;
                if (addGuestAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                    addGuestAdapter4 = null;
                }
                addGuestAdapter4.showEmptyScreen();
            } else {
                ArrayList parcelableArrayList3 = savedInstanceState.getParcelableArrayList(SELECTED_SUGGESTIONS_LIST_KEY);
                ArrayList parcelableArrayList4 = savedInstanceState.getParcelableArrayList(LEFT_OUT_SUGGESTIONS_LIST_KEY);
                AddGuestAdapter addGuestAdapter5 = this.addGuestAdapter;
                if (addGuestAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                    addGuestAdapter5 = null;
                }
                Intrinsics.checkNotNull(parcelableArrayList3);
                Intrinsics.checkNotNull(parcelableArrayList4);
                addGuestAdapter5.setFriendsSuggestions(parcelableArrayList3, parcelableArrayList4);
                AddGuestAdapter addGuestAdapter6 = this.addGuestAdapter;
                if (addGuestAdapter6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
                    addGuestAdapter6 = null;
                }
                addGuestAdapter6.showFriendsSuggestions();
            }
            updateButtonState$default(this, null, 1, null);
            selectedOption = selectedOption2;
        } else {
            fetchSuggestedFriends();
        }
        AddGuestAdapter addGuestAdapter7 = this.addGuestAdapter;
        if (addGuestAdapter7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter7 = null;
        }
        addGuestAdapter7.setOptionToAddGuestSelected(selectedOption);
        RecyclerView recyclerView = this.friendLandingRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingRecyclerView");
            recyclerView = null;
        }
        RecyclerView.h hVar = this.addGuestAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        RecyclerView recyclerView2 = this.friendLandingRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingRecyclerView");
            recyclerView2 = null;
        }
        AddGuestAdapter addGuestAdapter8 = this.addGuestAdapter;
        if (addGuestAdapter8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
        } else {
            addGuestAdapter = addGuestAdapter8;
        }
        recyclerView2.addItemDecoration(new com.disney.wdpro.support.sticky_header.m(addGuestAdapter));
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.ManagedGuestFormAdapter.FriendProvider
    @NotNull
    public ArrayList<UIPerson> provideFriendsToManagedGuestForm() {
        AddGuestAdapter addGuestAdapter = this.addGuestAdapter;
        if (addGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            addGuestAdapter = null;
        }
        ArrayList<UIPerson> arrayListJ = com.google.common.collect.q1.j(addGuestAdapter.getSuggestedFriendsLeftOut());
        Intrinsics.checkNotNullExpressionValue(arrayListJ, "newArrayList(...)");
        return arrayListJ;
    }

    public final void setAddAGuestAnalyticsHelper(@NotNull AddAGuestAnalyticsHelper addAGuestAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(addAGuestAnalyticsHelper, "<set-?>");
        this.addAGuestAnalyticsHelper = addAGuestAnalyticsHelper;
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }
}
