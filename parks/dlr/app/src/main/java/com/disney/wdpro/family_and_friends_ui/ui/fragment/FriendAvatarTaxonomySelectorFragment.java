package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.util.VistaRadialLoaderFactory;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.adapters.AvatarTaxonomyAdapter;
import com.disney.wdpro.profile_ui.adapters.SelectedCharacter;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.OnItemClickListener;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.AvatarTaxonomy;
import com.disney.wdpro.profile_ui.model.Character;
import com.disney.wdpro.profile_ui.model.MappersKt;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.service.model.avatar.CategorizedAvatarServiceResponse;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.squareup.otto.Subscribe;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 W2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001WB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&J'\u0010,\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010$\u001a\u00020.H\u0007¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b4\u00103R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010MR\u0016\u0010O\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarTaxonomySelectorFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/OnItemClickListener;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "", "configureLoader", "setCurrentAvatarSelection", "updateAvatar", "trackUpdateAvatarAnalytics", "showFetchError", "", "visible", "showLoader", "(Z)V", "close", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;", "event", "onFetchAllTaxonomies", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;)V", "Lcom/disney/wdpro/profile_ui/model/Character;", "character", "", "categoryPosition", "characterPosition", "onItemClick", "(Lcom/disney/wdpro/profile_ui/model/Character;II)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateManagedFriendEvent;", "onUpdateManagedFriendAvatar", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateManagedFriendEvent;)V", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment$UpdateAvatarListener;", "updateAvatarListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment$UpdateAvatarListener;", "Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter;", "avatarTaxonomyAdapter", "Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter;", "", "Lcom/disney/wdpro/profile_ui/model/AvatarTaxonomy;", "avatarTaxonomies", "Ljava/util/List;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "currentCategoryPosition", "I", "currentCharacterPosition", "selectedCharacter", "Lcom/disney/wdpro/profile_ui/model/Character;", "Landroid/widget/Button;", "saveButton", "Landroid/widget/Button;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "avatarLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FriendAvatarTaxonomySelectorFragment extends ProfileBaseFragment implements OnItemClickListener, ErrorBannerFragment.d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FRIEND = "friend";

    @NotNull
    private static final String LOADER_TAG = "FriendAvatarTaxonomyLoader";
    private VistaRadialLoader avatarLoader;
    private List<AvatarTaxonomy> avatarTaxonomies;
    private AvatarTaxonomyAdapter avatarTaxonomyAdapter;
    private int currentCategoryPosition = -1;
    private int currentCharacterPosition = -1;

    @Inject
    public FriendManager friendManager;

    @Nullable
    private RecyclerView recyclerView;
    private Button saveButton;
    private Character selectedCharacter;
    private UIFriend uiFriend;
    private FriendAvatarSelectorFragment.UpdateAvatarListener updateAvatarListener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarTaxonomySelectorFragment$Companion;", "", "<init>", "()V", "FRIEND", "", "LOADER_TAG", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarTaxonomySelectorFragment;", "friend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FriendAvatarTaxonomySelectorFragment newInstance(@NotNull UIFriend friend) {
            Intrinsics.checkNotNullParameter(friend, "friend");
            FriendAvatarTaxonomySelectorFragment friendAvatarTaxonomySelectorFragment = new FriendAvatarTaxonomySelectorFragment();
            friendAvatarTaxonomySelectorFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to("friend", friend)}));
            return friendAvatarTaxonomySelectorFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void close() {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void configureLoader() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        VistaRadialLoaderFactory vistaRadialLoaderFactory = VistaRadialLoaderFactory.INSTANCE;
        com.disney.wdpro.support.radial_spinner.g gVarCreateModel = vistaRadialLoaderFactory.createModel(context, R.array.avatar_loading);
        String simpleName = FriendAvatarTaxonomySelectorFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        com.disney.wdpro.support.radial_spinner.a aVarCreateReportModel = vistaRadialLoaderFactory.createReportModel(LOADER_TAG, simpleName);
        VistaRadialLoader vistaRadialLoader = this.avatarLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(gVarCreateModel, aVarCreateReportModel);
        vistaRadialLoader.u();
    }

    @JvmStatic
    @NotNull
    public static final FriendAvatarTaxonomySelectorFragment newInstance(@NotNull UIFriend uIFriend) {
        return INSTANCE.newInstance(uIFriend);
    }

    private final void setCurrentAvatarSelection() {
        UIFriend uIFriend = this.uiFriend;
        List<AvatarTaxonomy> list = null;
        if (uIFriend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
            uIFriend = null;
        }
        String avatarId = uIFriend.getAvatarId();
        if (avatarId != null) {
            List<AvatarTaxonomy> list2 = this.avatarTaxonomies;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarTaxonomies");
                list2 = null;
            }
            int size = list2.size();
            loop0: for (int i = 0; i < size; i++) {
                List<AvatarTaxonomy> list3 = this.avatarTaxonomies;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarTaxonomies");
                    list3 = null;
                }
                int size2 = list3.get(i).getCharacters().size();
                for (int i2 = 0; i2 < size2; i2++) {
                    List<AvatarTaxonomy> list4 = this.avatarTaxonomies;
                    if (list4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avatarTaxonomies");
                        list4 = null;
                    }
                    if (StringsKt.contains$default(((Character) list4.get(i).getCharacters().get(i2)).getId(), avatarId, false, 2, (Object) null)) {
                        List<AvatarTaxonomy> list5 = this.avatarTaxonomies;
                        if (list5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("avatarTaxonomies");
                            list5 = null;
                        }
                        ((Character) list5.get(i).getCharacters().get(i2)).setSelected(true);
                        this.currentCategoryPosition = i;
                        this.currentCharacterPosition = i2;
                        break loop0;
                    }
                }
            }
        }
        View view = getView();
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.rvAvatarTaxonomies) : null;
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        }
        List<AvatarTaxonomy> list6 = this.avatarTaxonomies;
        if (list6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarTaxonomies");
        } else {
            list = list6;
        }
        AvatarTaxonomyAdapter avatarTaxonomyAdapter = new AvatarTaxonomyAdapter(list, this, new SelectedCharacter(this.currentCategoryPosition, this.currentCharacterPosition));
        this.avatarTaxonomyAdapter = avatarTaxonomyAdapter;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(avatarTaxonomyAdapter);
        }
        showLoader(false);
    }

    private final void showFetchError() {
        com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.avatar_loading_error)), "FETCHING_AVATARS_FAILED", getActivity()).c(this).A().y();
    }

    private final void showLoader(boolean visible) {
        ConstraintLayout constraintLayoutFindViewById;
        LinearLayout linearLayout;
        ConstraintLayout constraintLayoutFindViewById2;
        ConstraintLayout constraintLayoutFindViewById3;
        LinearLayout linearLayout2;
        ConstraintLayout constraintLayoutFindViewById4;
        if (visible) {
            View view = getView();
            if (view != null && (constraintLayoutFindViewById4 = view.findViewById(R.id.main_view)) != null) {
                constraintLayoutFindViewById4.setVisibility(4);
            }
            View view2 = getView();
            if (view2 != null && (linearLayout2 = (LinearLayout) view2.findViewById(R.id.buttonsContainer)) != null) {
                linearLayout2.setVisibility(4);
            }
            View view3 = getView();
            if (view3 == null || (constraintLayoutFindViewById3 = view3.findViewById(R.id.loader_container)) == null) {
                return;
            }
            constraintLayoutFindViewById3.setVisibility(0);
            return;
        }
        View view4 = getView();
        if (view4 != null && (constraintLayoutFindViewById2 = view4.findViewById(R.id.main_view)) != null) {
            constraintLayoutFindViewById2.setVisibility(0);
        }
        View view5 = getView();
        if (view5 != null && (linearLayout = (LinearLayout) view5.findViewById(R.id.buttonsContainer)) != null) {
            linearLayout.setVisibility(0);
        }
        View view6 = getView();
        if (view6 == null || (constraintLayoutFindViewById = view6.findViewById(R.id.loader_container)) == null) {
            return;
        }
        constraintLayoutFindViewById.setVisibility(8);
    }

    private final void trackUpdateAvatarAnalytics() {
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        Character character = this.selectedCharacter;
        if (character == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedCharacter");
            character = null;
        }
        kVar.e("SelectCharacter", new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, com.google.common.collect.q1.m("page.detailName", character.getName())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAvatar() {
        TextView textView;
        View view = getView();
        if (view != null && (textView = (TextView) view.findViewById(R.id.loaderMessage)) != null) {
            textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.profile_editavatar_saving, new String[0]));
        }
        showLoader(true);
        Button button = this.saveButton;
        UIFriend uIFriend = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            button = null;
        }
        button.setEnabled(false);
        Character character = this.selectedCharacter;
        if (character == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedCharacter");
            character = null;
        }
        UiAvatar uiAvatar = MappersKt.toUiAvatar(character);
        UIFriend uIFriend2 = this.uiFriend;
        if (uIFriend2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
            uIFriend2 = null;
        }
        uIFriend2.setAvatarId(uiAvatar.getId());
        UIFriend uIFriend3 = this.uiFriend;
        if (uIFriend3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
            uIFriend3 = null;
        }
        uIFriend3.setAvatarURL(uiAvatar.getImageAvatar());
        trackUpdateAvatarAnalytics();
        FriendManager friendManager = getFriendManager();
        UIFriend uIFriend4 = this.uiFriend;
        if (uIFriend4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
        } else {
            uIFriend = uIFriend4;
        }
        friendManager.updateManagedFriendAvatar(uIFriend);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "tools/account/profile/changecharacter";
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

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        Bundle bundleRequireArguments = requireArguments();
        bundleRequireArguments.setClassLoader(FriendAvatarTaxonomySelectorFragment.class.getClassLoader());
        Object obj = bundleRequireArguments.get("friend");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIFriend");
        this.uiFriend = (UIFriend) obj;
        if (getActivity() instanceof FriendAvatarSelectorFragment.UpdateAvatarListener) {
            FriendAvatarSelectorFragment.UpdateAvatarListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarSelectorFragment.UpdateAvatarListener");
            this.updateAvatarListener = activity;
        } else {
            throw new ClassCastException(getActivity() + " must implement UpdateAvatarListener");
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_avatar, container, false);
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        close();
    }

    public void onErrorBannerRetry(@Nullable String tag) {
    }

    @Subscribe
    public final void onFetchAllTaxonomies(@NotNull ProfileManager.FetchAllAvatarsTaxonomiesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            showFetchError();
            return;
        }
        Object payload = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        this.avatarTaxonomies = MappersKt.toAvatarTaxonomyList((CategorizedAvatarServiceResponse) payload);
        setCurrentAvatarSelection();
    }

    public void onItemClick(@NotNull Character character, int categoryPosition, int characterPosition) {
        HyperionButton hyperionButtonFindViewById;
        Intrinsics.checkNotNullParameter(character, "character");
        AvatarTaxonomyAdapter avatarTaxonomyAdapter = this.avatarTaxonomyAdapter;
        if (avatarTaxonomyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarTaxonomyAdapter");
            avatarTaxonomyAdapter = null;
        }
        avatarTaxonomyAdapter.onCharacterClicked(categoryPosition, characterPosition);
        View view = getView();
        if (view != null && (hyperionButtonFindViewById = view.findViewById(R.id.btn_save)) != null) {
            hyperionButtonFindViewById.setEnabled((this.currentCharacterPosition == characterPosition && this.currentCategoryPosition == categoryPosition) ? false : true);
        }
        this.selectedCharacter = character;
    }

    public void onResume() {
        super.onResume();
        getProfileManager().fetchAllAvatarsTaxonomies();
    }

    @Subscribe
    public final void onUpdateManagedFriendAvatar(@NotNull FriendManager.UpdateManagedFriendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Button button = null;
        UIFriend uIFriend = null;
        if (!event.isSuccess()) {
            showLoader(false);
            Button button2 = this.saveButton;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            } else {
                button = button2;
            }
            button.setEnabled(true);
            com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.update_avatar_error)), "UPDATING_AVATAR_FAILED", getActivity()).c(this).A().y();
            return;
        }
        FriendAvatarSelectorFragment.UpdateAvatarListener updateAvatarListener = this.updateAvatarListener;
        if (updateAvatarListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateAvatarListener");
            updateAvatarListener = null;
        }
        UIFriend uIFriend2 = this.uiFriend;
        if (uIFriend2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
        } else {
            uIFriend = uIFriend2;
        }
        updateAvatarListener.onUpdateAvatarListener(uIFriend);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getSnowballHeaderActionsListener().setScreenTitle(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.avatar_change_your_character)));
        getAccessibilityListener().setScreenTitleContentDescription(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.avatar_loading, new String[0]));
        getAccessibilityListener().announceScreenName(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.profile_accessibility_change_character_screen_name)));
        showLoader(true);
        Button button = (Button) view.findViewById(R.id.btn_cancel);
        button.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(button.getContext(), R.array.profile_editavatar_button_cancel, new String[0]));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.close();
            }
        });
        View viewFindViewById = view.findViewById(R.id.btn_save);
        Button button2 = (Button) viewFindViewById;
        button2.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(button2.getContext(), R.array.profile_editavatar_button_save, new String[0]));
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.updateAvatar();
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.saveButton = button2;
        TextView textView = (TextView) view.findViewById(R.id.selectCharacterTextView);
        textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(textView.getContext(), R.array.select_avatar, new String[0]));
        VistaRadialLoader vistaRadialLoaderFindViewById = view.findViewById(R.id.loader);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        this.avatarLoader = vistaRadialLoaderFindViewById;
        configureLoader();
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }
}
