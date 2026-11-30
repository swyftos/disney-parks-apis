package com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorView;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.AvatarError;
import com.disney.wdpro.profile_ui.model.Character;
import com.disney.wdpro.profile_ui.model.MappersKt;
import com.disney.wdpro.profile_ui.mvp.BasePresenter;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.avatar.CategorizedAvatarServiceResponse;
import com.google.common.collect.t1;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00106R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106¨\u00067"}, d2 = {"Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/presenter/AvatarSelectorPresenter;", "Lcom/disney/wdpro/profile_ui/mvp/BasePresenter;", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorView;", "Lcom/squareup/otto/Bus;", "bus", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lkotlinx/coroutines/l0;", "ioDispatcher", "mainDispatcher", "<init>", "(Lcom/squareup/otto/Bus;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/analytics/k;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "", "fetchCurrentCharacter", "()V", "Lcom/disney/wdpro/profile_ui/model/Character;", "selectedAvatar", "sendUIAvatar", "(Lcom/disney/wdpro/profile_ui/model/Character;)V", "", "avatarName", "trackUpdateAvatarAction", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;", "event", "fetchAllTaxonomies", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "updateCharacter", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;)V", "Lcom/squareup/otto/Bus;", "getBus", "()Lcom/squareup/otto/Bus;", "setBus", "(Lcom/squareup/otto/Bus;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Lkotlinx/coroutines/l0;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AvatarSelectorPresenter extends BasePresenter<AvatarSelectorView> {

    @NotNull
    private k analyticsHelper;

    @NotNull
    private AuthenticationManager authenticationManager;

    @NotNull
    private Bus bus;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final l0 mainDispatcher;

    @NotNull
    private ProfileManager profileManager;

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter$fetchCurrentCharacter$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter$fetchCurrentCharacter$1", f = "AvatarSelectorPresenter.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter$fetchCurrentCharacter$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter$fetchCurrentCharacter$1$1", f = "AvatarSelectorPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00351 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Profile $profile;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AvatarSelectorPresenter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00351(Profile profile, AvatarSelectorPresenter avatarSelectorPresenter, Continuation<? super C00351> continuation) {
                super(2, continuation);
                this.$profile = profile;
                this.this$0 = avatarSelectorPresenter;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00351 c00351 = new C00351(this.$profile, this.this$0, continuation);
                c00351.L$0 = obj;
                return c00351;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x002e  */
            /* JADX WARN: Code duplicated, block: B:15:0x0038  */
            public final Object invokeSuspend(Object obj) {
                AvatarSelectorView avatarSelectorView;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Profile profile = this.$profile;
                if (profile != null) {
                    AvatarSelectorView avatarSelectorView2 = (AvatarSelectorView) ((BasePresenter) this.this$0).view;
                    String str = null;
                    if (avatarSelectorView2 != null) {
                        Avatar avatar = profile.getAvatar();
                        avatarSelectorView2.setUiAvatarValue(avatar != null ? avatar.getId() : null);
                        str = Unit.INSTANCE;
                    }
                    if (str == null) {
                        avatarSelectorView = (AvatarSelectorView) ((BasePresenter) this.this$0).view;
                        if (avatarSelectorView != null) {
                            avatarSelectorView.renderError(AvatarError.FetchError.INSTANCE);
                        }
                    }
                } else {
                    avatarSelectorView = (AvatarSelectorView) ((BasePresenter) this.this$0).view;
                    if (avatarSelectorView != null) {
                        avatarSelectorView.renderError(AvatarError.FetchError.INSTANCE);
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AvatarSelectorPresenter.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Profile profile;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProfileManager profileManager = AvatarSelectorPresenter.this.getProfileManager();
                    this.label = 1;
                    obj = profileManager.getAggregatedProfileAsync(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                profile = (Profile) obj;
            } catch (Exception unused) {
                profile = null;
            }
            i.d(q0.a(AvatarSelectorPresenter.this.mainDispatcher), (CoroutineContext) null, (r0) null, new C00351(profile, AvatarSelectorPresenter.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AvatarSelectorPresenter(@NotNull Bus bus, @NotNull AuthenticationManager authenticationManager, @NotNull ProfileManager profileManager, @NotNull k kVar, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2) {
        super(bus);
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        this.bus = bus;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
        this.analyticsHelper = kVar;
        this.ioDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
    }

    @Subscribe
    public final void fetchAllTaxonomies(@NotNull ProfileManager.FetchAllAvatarsTaxonomiesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            AvatarSelectorView avatarSelectorView = (AvatarSelectorView) this.view;
            if (avatarSelectorView != null) {
                avatarSelectorView.renderError(AvatarError.FetchError.INSTANCE);
                return;
            }
            return;
        }
        AvatarSelectorView avatarSelectorView2 = (AvatarSelectorView) this.view;
        if (avatarSelectorView2 != null) {
            Object payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            avatarSelectorView2.showAllAvatarsTaxonomies(MappersKt.toAvatarTaxonomyList((CategorizedAvatarServiceResponse) payload));
        }
    }

    public final void fetchCurrentCharacter() {
        if (isViewAttached()) {
            i.d(q0.a(this.ioDispatcher), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    @NotNull
    public final k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @NotNull
    public final Bus getBus() {
        return this.bus;
    }

    @NotNull
    public final ProfileManager getProfileManager() {
        return this.profileManager;
    }

    public final void sendUIAvatar(@NotNull Character selectedAvatar) {
        Intrinsics.checkNotNullParameter(selectedAvatar, "selectedAvatar");
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid != null) {
            this.profileManager.updateAvatar(userSwid, MappersKt.toUiAvatar(selectedAvatar));
        }
    }

    public final void setAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    public final void setAuthenticationManager(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setBus(@NotNull Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.bus = bus;
    }

    public final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final void trackUpdateAvatarAction(@NotNull String avatarName) {
        Intrinsics.checkNotNullParameter(avatarName, "avatarName");
        this.analyticsHelper.e("SelectAvatar", new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, t1.m("selfservice.start", AnalyticsConstants.CONTEXT_VALUE_ONE), t1.m("selfservice.end", AnalyticsConstants.CONTEXT_VALUE_ONE), t1.m("selfservice.name", "ChangeAvatar:" + avatarName), t1.m("caracter.name", avatarName)});
    }

    @Subscribe
    public final void updateCharacter(@NotNull ProfileManager.UpdateAvatarEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            AvatarSelectorView avatarSelectorView = (AvatarSelectorView) this.view;
            if (avatarSelectorView != null) {
                avatarSelectorView.updateCharacterSuccess();
                return;
            }
            return;
        }
        AvatarSelectorView avatarSelectorView2 = (AvatarSelectorView) this.view;
        if (avatarSelectorView2 != null) {
            avatarSelectorView2.renderError(AvatarError.UpdateError.INSTANCE);
        }
    }
}
