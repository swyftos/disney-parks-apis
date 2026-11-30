package com.disney.wdpro.profile_ui.lightbox;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.rxkotlin.SubscribersKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LightBoxNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00182\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigator;", "", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "lightBoxSessionManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;", "lightBoxNavigatorAction", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "Lio/reactivex/Maybe;", "navigateWithLightBox", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)Lio/reactivex/Maybe;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "lightBoxNavigationEntry", "Lcom/disney/wdpro/aligator/Navigator;", ChildPermissionToggleViewModel.KEY_APP_NAME, "", WebConstants.HYBRID_PLUGIN_CMD_NAVIGATE, "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;Lcom/disney/wdpro/aligator/Navigator;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "requiresHighTrust", "requiresAuthentication", "(Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/Boolean;)Z", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "getLightBoxSessionManager", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LightBoxNavigator {
    private final AuthenticationManager authenticationManager;
    private final LightBoxSessionManager lightBoxSessionManager;

    /* JADX INFO: compiled from: LightBoxNavigator.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LightBoxNavigatorAction.values().length];
            try {
                iArr[LightBoxNavigatorAction.SIGN_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightBoxNavigatorAction.REAUTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightBoxNavigatorAction.CREATE_ACCOUNT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LightBoxNavigatorAction.UPDATE_PROFILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LightBoxNavigatorAction.SECONDARY_SIGN_IN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LightBoxNavigator(LightBoxSessionManager lightBoxSessionManager, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightBoxSessionManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.lightBoxSessionManager = lightBoxSessionManager;
        this.authenticationManager = authenticationManager;
    }

    public final void navigate(final LightBoxNavigationEntry lightBoxNavigationEntry, final Navigator navigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        DLog.d("navigate() on Thread: " + Thread.currentThread().getName(), new Object[0]);
        this.lightBoxSessionManager.setStickyEventListenerIds(lightBoxNavigationEntry.getStickyEventListenerIds());
        LightBoxNavigatorAction target = lightBoxNavigationEntry.getTarget();
        if (target != null) {
            Maybe<?> maybeObserveOn = navigateWithLightBox(target, lightBoxNavigationEntry.getEventData()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(maybeObserveOn, "navigateWithLightBox(lig…dSchedulers.mainThread())");
            SubscribersKt.subscribeBy(maybeObserveOn, new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator$navigate$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable it) {
                    NavigationEntry<?> errorNavigationEntry;
                    Intrinsics.checkNotNullParameter(it, "it");
                    DLog.d("navigate() -> onError() on Thread: " + Thread.currentThread().getName(), new Object[0]);
                    if (!lightBoxNavigationEntry.getCallbacks().onError() || (errorNavigationEntry = lightBoxNavigationEntry.getErrorNavigationEntry()) == null) {
                        return;
                    }
                    navigator.navigateTo(errorNavigationEntry);
                }
            }, new Function0<Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator$navigate$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    NavigationEntry<?> cancelNavigationEntry;
                    DLog.d("navigate() -> onComplete() on Thread: " + Thread.currentThread().getName(), new Object[0]);
                    if (!lightBoxNavigationEntry.getCallbacks().onCancel() || (cancelNavigationEntry = lightBoxNavigationEntry.getCancelNavigationEntry()) == null) {
                        return;
                    }
                    navigator.navigateTo(cancelNavigationEntry);
                }
            }, new Function1<?, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator$navigate$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    invoke2((Object) obj);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object obj) {
                    NavigationEntry<?> successNavigationEntry;
                    DLog.d("navigate() -> onSuccess() on Thread: " + Thread.currentThread().getName(), new Object[0]);
                    if (!lightBoxNavigationEntry.getCallbacks().onSuccess() || (successNavigationEntry = lightBoxNavigationEntry.getSuccessNavigationEntry()) == null) {
                        return;
                    }
                    navigator.navigateTo(successNavigationEntry);
                }
            });
        }
    }

    private final Maybe<?> navigateWithLightBox(LightBoxNavigatorAction lightBoxNavigatorAction, NewRelicLogger.EventData eventData) {
        int i = WhenMappings.$EnumSwitchMapping$0[lightBoxNavigatorAction.ordinal()];
        if (i == 1) {
            DLog.d("navigate() -> startLogin() on Thread: " + Thread.currentThread().getName(), new Object[0]);
            return this.lightBoxSessionManager.startLogin(eventData);
        }
        if (i == 2) {
            DLog.d("navigate() -> startReauth() on Thread: " + Thread.currentThread().getName(), new Object[0]);
            return this.lightBoxSessionManager.startReauth(eventData);
        }
        if (i == 3) {
            DLog.d("navigate() -> startRegistration() on Thread: " + Thread.currentThread().getName(), new Object[0]);
            return this.lightBoxSessionManager.startRegistration(eventData);
        }
        if (i == 4) {
            DLog.d("navigate() -> startUpdateProfile() on Thread: " + Thread.currentThread().getName(), new Object[0]);
            return this.lightBoxSessionManager.startUpdateProfile();
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        DLog.d("navigate() -> startSecondarySignIn() on Thread: " + Thread.currentThread().getName(), new Object[0]);
        return this.lightBoxSessionManager.startSecondarySignIn(eventData);
    }

    @JvmOverloads
    public final boolean requiresAuthentication(NavigationEntry<?> navigationEntry, Boolean requiresHighTrust) {
        if (navigationEntry != null) {
            if (!navigationEntry.isLoginRequired()) {
                DLog.d("NavigationEntry doesn't require login.", new Object[0]);
                return false;
            }
            if (!this.authenticationManager.isUserAuthenticated()) {
                DLog.d("NavigationEntry requires login but guest isn't authenticated.", new Object[0]);
                return true;
            }
            DLog.d("Guest is authenticated as needed, but might require high trust.", new Object[0]);
            if (Intrinsics.areEqual(requiresHighTrust, Boolean.TRUE) && this.lightBoxSessionManager.isLowTrust()) {
                return true;
            }
        }
        return false;
    }
}
