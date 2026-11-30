package com.disney.wdpro.profile_ui.avatar_selector.presentation.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.ProfileBannerConstant;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.adapters.AvatarTaxonomyAdapter;
import com.disney.wdpro.profile_ui.adapters.SelectedCharacter;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.model.AvatarError;
import com.disney.wdpro.profile_ui.model.AvatarTaxonomy;
import com.disney.wdpro.profile_ui.model.Character;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.a;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 Z2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001ZB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J\u0019\u0010(\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010-\u001a\u00020\u00072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0006J\u0017\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J'\u00109\u001a\u00020\u00072\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\u00072\b\u0010;\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b<\u0010)J\u0019\u0010=\u001a\u00020\u00072\b\u0010;\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b=\u0010)R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR\u0016\u0010R\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010X\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorView;", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/OnItemClickListener;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "", WalletWebAnalytics.STATUS_CLOSE, "", "visible", "showLoader", "(Z)V", "onAvatarCancel", "updateAvatar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "configureLoader", "onResume", "onPause", "idCharacter", "setUiAvatarValue", "(Ljava/lang/String;)V", "", "Lcom/disney/wdpro/profile_ui/model/AvatarTaxonomy;", "avatars", "showAllAvatarsTaxonomies", "(Ljava/util/List;)V", "updateCharacterSuccess", "Lcom/disney/wdpro/profile_ui/model/AvatarError;", "avatarError", "renderError", "(Lcom/disney/wdpro/profile_ui/model/AvatarError;)V", "Lcom/disney/wdpro/profile_ui/model/Character;", "character", "", "categoryPosition", "characterPosition", "onItemClick", "(Lcom/disney/wdpro/profile_ui/model/Character;II)V", "tag", "onErrorBannerRetry", "onErrorBannerDismiss", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;", "presenter", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;", "getPresenter", "()Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;", "setPresenter", "(Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;)V", "activityContext", "Landroid/content/Context;", "Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter;", "avatarTaxonomyAdapter", "Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter;", "avatarTaxonomies", "Ljava/util/List;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "currentCategoryPosition", "I", "currentCharacterPosition", "selectedCharacter", "Lcom/disney/wdpro/profile_ui/model/Character;", "Landroid/widget/Button;", "saveButton", "Landroid/widget/Button;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "avatarLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AvatarSelectorFragment extends ProfileBaseFragment implements AvatarSelectorView, OnItemClickListener, ErrorBannerFragment.d {

    @NotNull
    private static final String CANCEL_AVATAR_SELECTION = "CancelAvatarSelection";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private Context activityContext;
    private VistaRadialLoader avatarLoader;
    private List<AvatarTaxonomy> avatarTaxonomies;
    private AvatarTaxonomyAdapter avatarTaxonomyAdapter;
    private int currentCategoryPosition = -1;
    private int currentCharacterPosition = -1;

    @Inject
    public AvatarSelectorPresenter presenter;

    @Nullable
    private RecyclerView recyclerView;
    private Button saveButton;
    private Character selectedCharacter;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment$Companion;", "", "<init>", "()V", "CANCEL_AVATAR_SELECTION", "", "newInstance", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AvatarSelectorFragment newInstance() {
            return new AvatarSelectorFragment();
        }

        private Companion() {
        }
    }

    private final void close() {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @JvmStatic
    @NotNull
    public static final AvatarSelectorFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAvatarCancel() {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put("link.category", "Profile");
        ((f) this).analyticsHelper.b(CANCEL_AVATAR_SELECTION, mapR);
        close();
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAvatar() {
        TextView textView;
        View view = getView();
        if (view != null && (textView = (TextView) view.findViewById(R.id.loaderMessage)) != null) {
            textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.profile_editavatar_saving, new String[0]));
        }
        showLoader(true);
        Button button = this.saveButton;
        Character character = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            button = null;
        }
        button.setEnabled(false);
        AvatarSelectorPresenter presenter = getPresenter();
        Character character2 = this.selectedCharacter;
        if (character2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedCharacter");
            character2 = null;
        }
        presenter.trackUpdateAvatarAction(character2.getName());
        AvatarSelectorPresenter presenter2 = getPresenter();
        Character character3 = this.selectedCharacter;
        if (character3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedCharacter");
        } else {
            character = character3;
        }
        presenter2.sendUIAvatar(character);
    }

    public final void configureLoader() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        String strAsProfileGlueText = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.avatar_loading_message));
        g gVar = new g("genie_loader.json", new i(strAsProfileGlueText, strAsProfileGlueText, Integer.valueOf(context.getColor(R.color.black))), h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null);
        a aVar = new a("AvatarSelectorLoader", AvatarSelectorFragment.class.getSimpleName(), t.c.PROFILE, t.b.FULL, MapsKt.emptyMap());
        VistaRadialLoader vistaRadialLoader = this.avatarLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(gVar, aVar);
        vistaRadialLoader.u();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_AVATAR_CHANGE_CHARACTER;
    }

    @NotNull
    public final AvatarSelectorPresenter getPresenter() {
        AvatarSelectorPresenter avatarSelectorPresenter = this.presenter;
        if (avatarSelectorPresenter != null) {
            return avatarSelectorPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.activityContext = context;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Context context = this.activityContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityContext");
            context = null;
        }
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ((ProfileUIComponentProvider) applicationContext).getProfileUiComponent().inject(this);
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

    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.OnItemClickListener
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

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onPause() {
        super.onPause();
        getPresenter().unregister();
        getPresenter().detachView();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onResume() {
        super.onResume();
        getPresenter().attachView(this);
        getPresenter().register();
        getPresenter().getProfileManager().fetchAllAvatarsTaxonomies();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getSnowballHeaderActionsListener().setScreenTitle(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.avatar_change_your_character)));
        getAccessibilityListener().setScreenTitleContentDescription(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.avatar_loading, new String[0]));
        getAccessibilityListener().announceScreenName(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.profile_accessibility_change_character_screen_name)));
        showLoader(true);
        Button button = (Button) view.findViewById(R.id.btn_cancel);
        button.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(button.getContext(), R.array.profile_editavatar_button_cancel, new String[0]));
        button.setOnClickListener(new View.OnClickListener() { // from class: a50.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.onAvatarCancel();
            }
        });
        View viewFindViewById = view.findViewById(R.id.btn_save);
        Button button2 = (Button) viewFindViewById;
        button2.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(button2.getContext(), R.array.profile_editavatar_button_save, new String[0]));
        button2.setOnClickListener(new View.OnClickListener() { // from class: a50.b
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView
    public void renderError(@NotNull AvatarError avatarError) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(avatarError, "avatarError");
        if (Intrinsics.areEqual(avatarError, AvatarError.FetchError.INSTANCE)) {
            c.i(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.avatar_loading_error)), ProfileBannerConstant.FETCHING_AVATARS_FAILED_TAG, getActivity()).c(this).A().y();
        } else {
            if (!Intrinsics.areEqual(avatarError, AvatarError.UpdateError.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            c.i(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.update_avatar_error)), ProfileBannerConstant.UPDATING_AVATAR_FAILED_TAG, getActivity()).c(this).A().y();
        }
    }

    public final void setPresenter(@NotNull AvatarSelectorPresenter avatarSelectorPresenter) {
        Intrinsics.checkNotNullParameter(avatarSelectorPresenter, "<set-?>");
        this.presenter = avatarSelectorPresenter;
    }

    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView
    public void setUiAvatarValue(@Nullable String idCharacter) {
        List<AvatarTaxonomy> list = null;
        if (idCharacter != null) {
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
                    if (StringsKt.contains$default(list4.get(i).getCharacters().get(i2).getId(), idCharacter, false, 2, (Object) null)) {
                        List<AvatarTaxonomy> list5 = this.avatarTaxonomies;
                        if (list5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("avatarTaxonomies");
                            list5 = null;
                        }
                        list5.get(i).getCharacters().get(i2).setSelected(true);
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
            Context context = this.activityContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityContext");
                context = null;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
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

    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView
    public void showAllAvatarsTaxonomies(@NotNull List<AvatarTaxonomy> avatars) {
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        this.avatarTaxonomies = avatars;
        getPresenter().fetchCurrentCharacter();
    }

    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView
    public void updateCharacterSuccess() {
        close();
    }
}
