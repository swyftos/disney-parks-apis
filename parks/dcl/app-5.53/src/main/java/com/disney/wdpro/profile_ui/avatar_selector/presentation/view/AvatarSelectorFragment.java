package com.disney.wdpro.profile_ui.avatar_selector.presentation.view;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment;
import com.disney.wdpro.profile_ui.utils.AvatarUtils;
import com.squareup.otto.Subscribe;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvatarSelectorFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 -2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001-B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0005R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/BaseAvatarSelectorFragment;", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorView;", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarDismissListener;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "avatar", "setUiAvatarValue", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)V", "onResume", "onPause", "injectAndExtractArgs", "selectedAvatar", "updateAvatar", "trackUpdateAvatarAnalytics", "setCurrentAvatarInformation", "", "guests", "scrollPercentage", "trackScrollAvatarAnalytics", "(II)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "event", "showAllAvatars", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;)V", "close", "renderError", "onAvatarDismiss", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;", "presenter", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;", "getPresenter", "()Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;", "setPresenter", "(Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;)V", "currentUiAvatar", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "activityContext", "Landroid/content/Context;", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AvatarSelectorFragment extends BaseAvatarSelectorFragment implements AvatarSelectorView, AvatarDismissListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Context activityContext;
    private UiAvatar currentUiAvatar;

    @Inject
    public AvatarSelectorPresenter presenter;

    public final AvatarSelectorPresenter getPresenter() {
        AvatarSelectorPresenter avatarSelectorPresenter = this.presenter;
        if (avatarSelectorPresenter != null) {
            return avatarSelectorPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    /* JADX INFO: compiled from: AvatarSelectorFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment$Companion;", "", "()V", "CANCEL_AVATAR_SELECTION", "", "newInstance", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final AvatarSelectorFragment newInstance() {
            return new AvatarSelectorFragment();
        }
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment, com.disney.wdpro.commons.BaseFragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.activityContext = context;
    }

    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView
    public void setUiAvatarValue(UiAvatar avatar) {
        this.currentUiAvatar = avatar;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment, com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment
    public void onResume() {
        super.onResume();
        getPresenter().attachView(this);
        getPresenter().register();
        getPresenter().init();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment
    public void onPause() {
        super.onPause();
        getPresenter().unregister();
        getPresenter().detachView();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment
    protected void injectAndExtractArgs() {
        Context context = this.activityContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityContext");
            context = null;
        }
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ((ProfileUIComponentProvider) applicationContext).getProfileUiComponent().inject(this);
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment
    protected void updateAvatar(UiAvatar selectedAvatar) {
        Intrinsics.checkNotNullParameter(selectedAvatar, "selectedAvatar");
        getPresenter().sendUIAvatar(selectedAvatar);
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment
    protected void trackUpdateAvatarAnalytics(UiAvatar selectedAvatar) {
        Intrinsics.checkNotNullParameter(selectedAvatar, "selectedAvatar");
        getPresenter().trackUpdateAvatarAction(selectedAvatar);
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment
    protected void setCurrentAvatarInformation() {
        UiAvatar uiAvatar = this.currentUiAvatar;
        if (uiAvatar == null || isDefaultAvatar(uiAvatar)) {
            return;
        }
        setCurrentAvatarId(AvatarUtils.splitAvatarId(uiAvatar.getId()));
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment
    protected void trackScrollAvatarAnalytics(int guests, int scrollPercentage) {
        getPresenter().trackScrollAvatarAction(guests, scrollPercentage);
    }

    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView
    @Subscribe
    public void showAllAvatars(ProfileManager.FetchAllAvatarsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsSuccess = event.isSuccess();
        List<UiAvatar> listEmptyList = (List) event.getPayload();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        super.onFetchAllAvatars(zIsSuccess, listEmptyList);
    }

    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView
    public void close() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView
    public void renderError() {
        onFailedUpdateAvatar();
    }

    @Override // com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarDismissListener
    public void onAvatarDismiss() {
        Map<String, String> defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.put("link.category", "Profile");
        this.analyticsHelper.trackAction("CancelAvatarSelection", defaultContext);
    }
}
