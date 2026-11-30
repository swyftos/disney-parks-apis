package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlphaLoader;
import com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestForm;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.squareup.otto.Subscribe;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 F2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002GFB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010!J%\u0010'\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00104\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u001eR\u0014\u0010E\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u001e¨\u0006H"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestEditFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseSecondLevelFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm$OnFormValidationListener;", "<init>", "()V", "", "updateManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "original", "edited", "", "areFieldsEdited", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "isValid", "", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "floatLabelTextFields", "onFormValidation", "(ZLjava/util/List;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateManagedFriendEvent;", "event", "onUpdatedFriend", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateManagedFriendEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "uiManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestEditFragment$UpdateFriendListener;", "updateFriendListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestEditFragment$UpdateFriendListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;", "form", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;", "Landroid/widget/Button;", "saveBtn", "Landroid/widget/Button;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader;", "footerLoader", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader;", "getHeaderTitle", "headerTitle", "getHeaderContentDescription", "headerContentDescription", "Companion", "UpdateFriendListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OwnedGuestEditFragment extends FriendBaseSecondLevelFragment implements ErrorBannerFragment.d, ManagedGuestForm.OnFormValidationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String SELECT_USER_KEY = "SELECT_USER_KEY";

    @Nullable
    private AlphaLoader footerLoader;
    private ManagedGuestForm form;

    @Inject
    public FriendManager friendManager;
    private Button saveBtn;
    private UIManagedFriend uiManagedFriend;
    private UpdateFriendListener updateFriendListener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestEditFragment$Companion;", "", "<init>", "()V", "SELECT_USER_KEY", "", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestEditFragment;", "uiManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OwnedGuestEditFragment newInstance(@NotNull UIManagedFriend uiManagedFriend) {
            Intrinsics.checkNotNullParameter(uiManagedFriend, "uiManagedFriend");
            OwnedGuestEditFragment ownedGuestEditFragment = new OwnedGuestEditFragment();
            ownedGuestEditFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to("SELECT_USER_KEY", uiManagedFriend)}));
            return ownedGuestEditFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestEditFragment$UpdateFriendListener;", "", "onUpdatedFriendListener", "", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface UpdateFriendListener {
        void onUpdatedFriendListener(@NotNull UIFriend uiFriend);
    }

    private final boolean areFieldsEdited(UIManagedFriend original, UIManagedFriend edited) {
        return ComparisonsKt.compareValuesBy(original, edited, new Function1[]{new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.c0
            public final Object invoke(Object obj) {
                return OwnedGuestEditFragment.areFieldsEdited$lambda$0((UIManagedFriend) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.d0
            public final Object invoke(Object obj) {
                return OwnedGuestEditFragment.areFieldsEdited$lambda$1((UIManagedFriend) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.e0
            public final Object invoke(Object obj) {
                return OwnedGuestEditFragment.areFieldsEdited$lambda$2((UIManagedFriend) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.f0
            public final Object invoke(Object obj) {
                return OwnedGuestEditFragment.areFieldsEdited$lambda$3((UIManagedFriend) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.g0
            public final Object invoke(Object obj) {
                return OwnedGuestEditFragment.areFieldsEdited$lambda$4((UIManagedFriend) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.h0
            public final Object invoke(Object obj) {
                return OwnedGuestEditFragment.areFieldsEdited$lambda$5((UIManagedFriend) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.i0
            public final Object invoke(Object obj) {
                return OwnedGuestEditFragment.areFieldsEdited$lambda$6((UIManagedFriend) obj);
            }
        }}) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable areFieldsEdited$lambda$0(UIManagedFriend uIManagedFriend) {
        Intrinsics.checkNotNullParameter(uIManagedFriend, "it");
        String title = uIManagedFriend.getTitle();
        return title == null ? "" : title;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable areFieldsEdited$lambda$1(UIManagedFriend uIManagedFriend) {
        Intrinsics.checkNotNullParameter(uIManagedFriend, "it");
        return uIManagedFriend.getFirstName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable areFieldsEdited$lambda$2(UIManagedFriend uIManagedFriend) {
        Intrinsics.checkNotNullParameter(uIManagedFriend, "it");
        String middleName = uIManagedFriend.getMiddleName();
        return middleName == null ? "" : middleName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable areFieldsEdited$lambda$3(UIManagedFriend uIManagedFriend) {
        Intrinsics.checkNotNullParameter(uIManagedFriend, "it");
        return uIManagedFriend.getLastName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable areFieldsEdited$lambda$4(UIManagedFriend uIManagedFriend) {
        Intrinsics.checkNotNullParameter(uIManagedFriend, "it");
        String suffix = uIManagedFriend.getSuffix();
        return suffix == null ? "" : suffix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable areFieldsEdited$lambda$5(UIManagedFriend uIManagedFriend) {
        Intrinsics.checkNotNullParameter(uIManagedFriend, "it");
        String dateOfBirth = uIManagedFriend.getDateOfBirth();
        return dateOfBirth == null ? "" : dateOfBirth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable areFieldsEdited$lambda$6(UIManagedFriend uIManagedFriend) {
        Intrinsics.checkNotNullParameter(uIManagedFriend, "it");
        return Integer.valueOf(uIManagedFriend.getAge());
    }

    @JvmStatic
    @NotNull
    public static final OwnedGuestEditFragment newInstance(@NotNull UIManagedFriend uIManagedFriend) {
        return INSTANCE.newInstance(uIManagedFriend);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1$0(OwnedGuestEditFragment ownedGuestEditFragment, View view) {
        ownedGuestEditFragment.updateManagedFriend();
        ((com.disney.wdpro.commons.f) ownedGuestEditFragment).analyticsHelper.e(AnalyticsConstants.ACTION_SAVE_GUEST_INFO, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.app.Dialog, com.disney.wdpro.family_and_friends_ui.ui.view.AlphaLoader] */
    private final void updateManagedFriend() {
        ManagedGuestForm managedGuestForm = this.form;
        UIManagedFriend uIManagedFriend = null;
        if (managedGuestForm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("form");
            managedGuestForm = null;
        }
        if (managedGuestForm.isFormValid()) {
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            ?? alphaLoader = new AlphaLoader((Context) rVarRequireActivity, R.array.fnf_owned_guest_footer_loader_msg, AlphaLoader.Alignment.BOTTOM);
            this.footerLoader = alphaLoader;
            alphaLoader.show();
            FriendManager friendManager = getFriendManager();
            ManagedGuestForm managedGuestForm2 = this.form;
            if (managedGuestForm2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("form");
                managedGuestForm2 = null;
            }
            UIManagedFriend uIManagedFriend2 = this.uiManagedFriend;
            if (uIManagedFriend2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
                uIManagedFriend2 = null;
            }
            String xid = uIManagedFriend2.getXid();
            UIManagedFriend uIManagedFriend3 = this.uiManagedFriend;
            if (uIManagedFriend3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
            } else {
                uIManagedFriend = uIManagedFriend3;
            }
            friendManager.updateManagedFriend(managedGuestForm2.getUIManagedFriendFromForm(xid, uIManagedFriend.getGuid()));
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_MANAGED_GUEST_EDIT;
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
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_update_guest_info, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_update_guest_info, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!(getActivity() instanceof UpdateFriendListener)) {
            throw new ClassCastException(getActivity() + " must implement UpdateFriendListener");
        }
        UpdateFriendListener activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestEditFragment.UpdateFriendListener");
        this.updateFriendListener = activity;
        Bundle bundleRequireArguments = requireArguments();
        bundleRequireArguments.setClassLoader(OwnedGuestEditFragment.class.getClassLoader());
        Object obj = bundleRequireArguments.get("SELECT_USER_KEY");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend");
        this.uiManagedFriend = (UIManagedFriend) obj;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_owned_guest_edit, container, false);
        View viewFindViewById = viewInflate.findViewById(R.id.owned_guest_edit_form);
        ManagedGuestForm managedGuestForm = (ManagedGuestForm) viewFindViewById;
        managedGuestForm.setOnFormValidationListener(this);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "also(...)");
        this.form = managedGuestForm;
        View viewFindViewById2 = viewInflate.findViewById(R.id.owned_guest_edit_btn);
        Button button = (Button) viewFindViewById2;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OwnedGuestEditFragment.onCreateView$lambda$1$0(this.a, view);
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        this.saveBtn = button;
        UIManagedFriend uIManagedFriend = this.uiManagedFriend;
        UIManagedFriend uIManagedFriend2 = null;
        if (uIManagedFriend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
            uIManagedFriend = null;
        }
        if (uIManagedFriend.getDateOfBirth() != null) {
            UIManagedFriend uIManagedFriend3 = this.uiManagedFriend;
            if (uIManagedFriend3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
                uIManagedFriend3 = null;
            }
            UIManagedFriend uIManagedFriend4 = this.uiManagedFriend;
            if (uIManagedFriend4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
                uIManagedFriend4 = null;
            }
            String dateOfBirth = uIManagedFriend4.getDateOfBirth();
            Locale locale = Locale.US;
            uIManagedFriend3.setDateOfBirth(com.disney.wdpro.commons.x.g(dateOfBirth, new SimpleDateFormat(Constants.FRIEND_SERVICE_DATE_FORMAT, locale), new SimpleDateFormat("MMMM dd, yyyy", locale)));
        }
        ManagedGuestForm managedGuestForm2 = this.form;
        if (managedGuestForm2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("form");
            managedGuestForm2 = null;
        }
        UIManagedFriend uIManagedFriend5 = this.uiManagedFriend;
        if (uIManagedFriend5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
        } else {
            uIManagedFriend2 = uIManagedFriend5;
        }
        managedGuestForm2.setFormInformation(uIManagedFriend2);
        return viewInflate;
    }

    public void onErrorBannerDismiss(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public void onErrorBannerRetry(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        updateManagedFriend();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestForm.OnFormValidationListener
    public void onFormValidation(boolean isValid, @NotNull List<? extends AbstractFloatLabelTextField> floatLabelTextFields) {
        Intrinsics.checkNotNullParameter(floatLabelTextFields, "floatLabelTextFields");
        UIManagedFriend uIManagedFriend = this.uiManagedFriend;
        Button button = null;
        if (uIManagedFriend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
            uIManagedFriend = null;
        }
        ManagedGuestForm managedGuestForm = this.form;
        if (managedGuestForm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("form");
            managedGuestForm = null;
        }
        UIManagedFriend uIManagedFriend2 = this.uiManagedFriend;
        if (uIManagedFriend2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
            uIManagedFriend2 = null;
        }
        String xid = uIManagedFriend2.getXid();
        UIManagedFriend uIManagedFriend3 = this.uiManagedFriend;
        if (uIManagedFriend3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
            uIManagedFriend3 = null;
        }
        boolean zAreFieldsEdited = areFieldsEdited(uIManagedFriend, managedGuestForm.getUIManagedFriendFromForm(xid, uIManagedFriend3.getGuid()));
        Button button2 = this.saveBtn;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
        } else {
            button = button2;
        }
        button.setVisibility((isValid && zAreFieldsEdited) ? 0 : 8);
    }

    @Subscribe
    public final void onUpdatedFriend(@NotNull FriendManager.UpdateManagedFriendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AlphaLoader alphaLoader = this.footerLoader;
        if (alphaLoader != null) {
            alphaLoader.dismiss();
        }
        if (!event.isSuccess()) {
            showErrorBanner(R.array.banner_error_modifying_managed_guest, FriendBannerConstants.SAVING_MANAGED_GUEST, this);
            return;
        }
        UIManagedFriend uIManagedFriend = (UIManagedFriend) event.getPayload();
        UIManagedFriend uIManagedFriend2 = this.uiManagedFriend;
        UpdateFriendListener updateFriendListener = null;
        if (uIManagedFriend2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiManagedFriend");
            uIManagedFriend2 = null;
        }
        uIManagedFriend.setQrCodeEligible(uIManagedFriend2.getIsQrCodeEligible());
        UpdateFriendListener updateFriendListener2 = this.updateFriendListener;
        if (updateFriendListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateFriendListener");
        } else {
            updateFriendListener = updateFriendListener2;
        }
        Object payload = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        updateFriendListener.onUpdatedFriendListener((UIFriend) payload);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        getAccessibilityListener().announceScreenName(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_owned_guest_edit_fragment_screen, new String[0]));
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }
}
