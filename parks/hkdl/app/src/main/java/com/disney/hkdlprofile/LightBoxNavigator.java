package com.disney.hkdlprofile;

import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.wdpro.aligator.NavigationEntry;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/hkdlprofile/LightBoxNavigator;", "", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "lightBoxSessionManager", "<init>", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;)V", "Lcom/disney/hkdlprofile/LightBoxNavigatorAction;", "lightBoxNavigatorAction", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "lightBoxNavigationEntry", "Lqm0/c;", "navigateWithLightBox", "(Lcom/disney/hkdlprofile/LightBoxNavigatorAction;Lcom/disney/wdpro/aligator/c;Lcom/disney/hkdlprofile/LightBoxNavigationEntry;)Lqm0/c;", "", "navigate", "(Lcom/disney/hkdlprofile/LightBoxNavigationEntry;Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "requiresAuthentication", "(Lcom/disney/wdpro/aligator/NavigationEntry;)Z", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "getLightBoxSessionManager", "()Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class LightBoxNavigator {
    private final String TAG;
    private final LightBoxSessionManager lightBoxSessionManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LightBoxNavigatorAction.values().length];
            try {
                iArr[LightBoxNavigatorAction.SIGN_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightBoxNavigatorAction.WEB_SIGN_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightBoxNavigatorAction.REAUTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LightBoxNavigatorAction.CREATE_ACCOUNT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LightBoxNavigatorAction.UPDATE_PROFILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LightBoxNavigatorAction.SECONDARY_SIGN_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LightBoxNavigator(LightBoxSessionManager lightBoxSessionManager) {
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightBoxSessionManager");
        this.lightBoxSessionManager = lightBoxSessionManager;
        this.TAG = Reflection.getOrCreateKotlinClass(LightBoxNavigator.class).getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigate$lambda$0$0(LightBoxNavigationEntry lightBoxNavigationEntry, com.disney.wdpro.aligator.c cVar, Throwable th) {
        NavigationEntry<?> errorNavigationEntry;
        Intrinsics.checkNotNullParameter(th, "it");
        Thread.currentThread().getName();
        if (lightBoxNavigationEntry.getCallbacks().onError() && (errorNavigationEntry = lightBoxNavigationEntry.getErrorNavigationEntry()) != null) {
            cVar.o(errorNavigationEntry);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigate$lambda$0$1(LightBoxNavigationEntry lightBoxNavigationEntry, com.disney.wdpro.aligator.c cVar) {
        NavigationEntry<?> cancelNavigationEntry;
        Thread.currentThread().getName();
        if (lightBoxNavigationEntry.getCallbacks().onCancel() && (cancelNavigationEntry = lightBoxNavigationEntry.getCancelNavigationEntry()) != null) {
            cVar.o(cancelNavigationEntry);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigate$lambda$0$2(LightBoxNavigationEntry lightBoxNavigationEntry, com.disney.wdpro.aligator.c cVar, Object obj) {
        NavigationEntry<?> successNavigationEntry;
        Thread.currentThread().getName();
        if (lightBoxNavigationEntry.getCallbacks().onSuccess() && (successNavigationEntry = lightBoxNavigationEntry.getSuccessNavigationEntry()) != null) {
            cVar.o(successNavigationEntry);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final qm0.c<?> navigateWithLightBox(LightBoxNavigatorAction lightBoxNavigatorAction, com.disney.wdpro.aligator.c navigator, LightBoxNavigationEntry lightBoxNavigationEntry) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[lightBoxNavigatorAction.ordinal()]) {
            case 1:
                Thread.currentThread().getName();
                return this.lightBoxSessionManager.startLogin(navigator, lightBoxNavigationEntry);
            case 2:
                Thread.currentThread().getName();
                return this.lightBoxSessionManager.startWebLogin(navigator, lightBoxNavigationEntry);
            case 3:
                Thread.currentThread().getName();
                return this.lightBoxSessionManager.startLogin(navigator, lightBoxNavigationEntry);
            case 4:
                Thread.currentThread().getName();
                return this.lightBoxSessionManager.startRegistration(navigator, lightBoxNavigationEntry);
            case 5:
                Thread.currentThread().getName();
                return this.lightBoxSessionManager.startUpdateProfile(navigator, lightBoxNavigationEntry);
            case 6:
                Thread.currentThread().getName();
                return this.lightBoxSessionManager.startSecondaryLogin(navigator, lightBoxNavigationEntry);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean requiresAuthentication$default(LightBoxNavigator lightBoxNavigator, NavigationEntry navigationEntry, int i, Object obj) {
        if ((i & 1) != 0) {
            navigationEntry = null;
        }
        return lightBoxNavigator.requiresAuthentication(navigationEntry);
    }

    public final LightBoxSessionManager getLightBoxSessionManager() {
        return this.lightBoxSessionManager;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void navigate(final LightBoxNavigationEntry lightBoxNavigationEntry, final com.disney.wdpro.aligator.c navigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Thread.currentThread().getName();
        this.lightBoxSessionManager.setStickyEventListenerIds(lightBoxNavigationEntry.getStickyEventListenerIds());
        LightBoxNavigatorAction target = lightBoxNavigationEntry.getTarget();
        if (target != null) {
            qm0.c cVarC = navigateWithLightBox(target, navigator, lightBoxNavigationEntry).c(sm0.a.a());
            Intrinsics.checkNotNullExpressionValue(cVarC, "observeOn(...)");
            en0.a.d(cVarC, new Function1() { // from class: com.disney.hkdlprofile.g
                public final Object invoke(Object obj) {
                    return LightBoxNavigator.navigate$lambda$0$0(lightBoxNavigationEntry, navigator, (Throwable) obj);
                }
            }, new Function0() { // from class: com.disney.hkdlprofile.h
                public final Object invoke() {
                    return LightBoxNavigator.navigate$lambda$0$1(lightBoxNavigationEntry, navigator);
                }
            }, new Function1() { // from class: com.disney.hkdlprofile.i
                public final Object invoke(Object obj) {
                    return LightBoxNavigator.navigate$lambda$0$2(lightBoxNavigationEntry, navigator, obj);
                }
            });
        }
    }

    @JvmOverloads
    public final boolean requiresAuthentication() {
        return requiresAuthentication$default(this, null, 1, null);
    }

    @JvmOverloads
    public final boolean requiresAuthentication(NavigationEntry<?> navigationEntry) {
        LogInstrumentation.d(this.TAG, "requiresAuthentication: navigationEntry?.isLoginRequired: " + (navigationEntry != null ? Boolean.valueOf(navigationEntry.isLoginRequired()) : null));
        LogInstrumentation.d(this.TAG, "requiresAuthentication: lightBoxSessionManager.getIsLoggedIn(): " + this.lightBoxSessionManager.getIsLoggedIn());
        return (navigationEntry == null || navigationEntry.isLoginRequired()) && !this.lightBoxSessionManager.getIsLoggedIn();
    }
}
