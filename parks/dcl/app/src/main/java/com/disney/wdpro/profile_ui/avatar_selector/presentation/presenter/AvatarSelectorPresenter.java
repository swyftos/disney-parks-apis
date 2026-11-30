package com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.mvp.BasePresenter;
import com.disney.wdpro.profile_ui.utils.AvatarUtils;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Profile;
import com.google.common.collect.Maps;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvatarSelectorPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020 H\u0007¢\u0006\u0004\b!\u0010\"R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;", "Lcom/disney/wdpro/profile_ui/mvp/BasePresenter;", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorView;", "Lcom/squareup/otto/Bus;", "bus", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/squareup/otto/Bus;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "", "init", "()V", "updateCurrentUIAvatar", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "selectedAvatar", "sendUIAvatar", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)V", "trackUpdateAvatarAction", "", "guests", "scrollPercentage", "trackScrollAvatarAction", "(II)V", "detachView", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "event", "onFetchAllAvatars", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "onUpdateAvatar", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;)V", "Lcom/squareup/otto/Bus;", "getBus", "()Lcom/squareup/otto/Bus;", "setBus", "(Lcom/squareup/otto/Bus;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "Lio/reactivex/disposables/CompositeDisposable;", "composeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AvatarSelectorPresenter extends BasePresenter<AvatarSelectorView> {
    private AnalyticsHelper analyticsHelper;
    private AuthenticationManager authenticationManager;
    private Bus bus;
    private final CompositeDisposable composeDisposable;
    private ProfileManager profileManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AvatarSelectorPresenter(Bus bus, AuthenticationManager authenticationManager, ProfileManager profileManager, AnalyticsHelper analyticsHelper) {
        super(bus);
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.bus = bus;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
        this.analyticsHelper = analyticsHelper;
        this.composeDisposable = new CompositeDisposable();
    }

    @Override // com.disney.wdpro.profile_ui.mvp.BasePresenter
    public void init() {
        super.init();
        updateCurrentUIAvatar();
    }

    public final void updateCurrentUIAvatar() {
        if (isViewAttached()) {
            Single<Profile> singleObserveOn = this.profileManager.getAggregatedProfileAsync().observeOn(AndroidSchedulers.mainThread());
            final Function1<Profile, Unit> function1 = new Function1<Profile, Unit>() { // from class: com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter.updateCurrentUIAvatar.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Profile profile) {
                    invoke2(profile);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Profile profile) {
                    AvatarSelectorView avatarSelectorView = (AvatarSelectorView) ((BasePresenter) AvatarSelectorPresenter.this).view;
                    if (avatarSelectorView != null) {
                        Avatar avatar = profile.getAvatar();
                        avatarSelectorView.setUiAvatarValue(avatar != null ? AvatarUtils.uiAvatarFromAvatar().apply(avatar) : null);
                    }
                }
            };
            Consumer<? super Profile> consumer = new Consumer() { // from class: com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter$$ExternalSyntheticLambda0
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AvatarSelectorPresenter.updateCurrentUIAvatar$lambda$0(function1, obj);
                }
            };
            final AnonymousClass2 anonymousClass2 = new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter.updateCurrentUIAvatar.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    DLog.e(th, "Avatar updating fail", new Object[0]);
                }
            };
            Disposable disposableSubscribe = singleObserveOn.subscribe(consumer, new Consumer() { // from class: com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter$$ExternalSyntheticLambda1
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AvatarSelectorPresenter.updateCurrentUIAvatar$lambda$1(anonymousClass2, obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "fun updateCurrentUIAvata…sposable)\n        }\n    }");
            DisposableKt.addTo(disposableSubscribe, this.composeDisposable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateCurrentUIAvatar$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateCurrentUIAvatar$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void sendUIAvatar(UiAvatar selectedAvatar) {
        Intrinsics.checkNotNullParameter(selectedAvatar, "selectedAvatar");
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid != null) {
            this.profileManager.updateAvatar(userSwid, selectedAvatar);
        }
    }

    public final void trackUpdateAvatarAction(UiAvatar selectedAvatar) {
        Intrinsics.checkNotNullParameter(selectedAvatar, "selectedAvatar");
        this.analyticsHelper.trackAction("SelectAvatar", AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, Maps.immutableEntry("selfservice.start", "1"), Maps.immutableEntry("selfservice.end", "1"), Maps.immutableEntry("selfservice.name", "ChangeAvatar:" + selectedAvatar.getName()), Maps.immutableEntry("caracter.name", selectedAvatar.getName()));
    }

    public final void trackScrollAvatarAction(int guests, int scrollPercentage) {
        this.analyticsHelper.trackAction("ScrollAvatar", AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, Maps.immutableEntry("TotalGuest", String.valueOf(guests)), Maps.immutableEntry("AvatarListProgressPercentage", scrollPercentage + "%"));
    }

    @Override // com.disney.wdpro.profile_ui.mvp.BasePresenter
    public void detachView() {
        super.detachView();
        this.composeDisposable.dispose();
    }

    @Subscribe
    public final void onFetchAllAvatars(ProfileManager.FetchAllAvatarsEvent event) {
        AvatarSelectorView avatarSelectorView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isViewAttached() || (avatarSelectorView = (AvatarSelectorView) this.view) == null) {
            return;
        }
        avatarSelectorView.showAllAvatars(event);
    }

    @Subscribe
    public final void onUpdateAvatar(ProfileManager.UpdateAvatarEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isViewAttached()) {
            boolean zIsSuccess = event.isSuccess();
            AvatarSelectorView avatarSelectorView = (AvatarSelectorView) this.view;
            if (zIsSuccess) {
                if (avatarSelectorView != null) {
                    avatarSelectorView.close();
                }
            } else if (avatarSelectorView != null) {
                avatarSelectorView.renderError();
            }
        }
    }
}
