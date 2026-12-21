package com.disney.cruise.disneycruise.navigation;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclBaseApplication;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclNavigationListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/navigation/DclNavigationListener;", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "Lcom/disney/cruise/disneycruise/DclBaseApplication;", "application", "<init>", "(Lcom/disney/cruise/disneycruise/DclBaseApplication;)V", "Lcom/disney/wdpro/aligator/Navigator;", "navigator", "Lcom/disney/wdpro/aligator/NavigationEntry;", "entry", "", "onNavigate", "(Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/aligator/NavigationEntry;)Z", "Lcom/disney/cruise/disneycruise/DclBaseApplication;", "getApplication", "()Lcom/disney/cruise/disneycruise/DclBaseApplication;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DclNavigationListener implements Navigator.NavigationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static NavigationEntry<?> pendingEntry;
    private final DclBaseApplication application;

    /* JADX INFO: compiled from: DclNavigationListener.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/navigation/DclNavigationListener$Companion;", "", "<init>", "()V", "pendingEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getPendingEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "setPendingEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavigationEntry<?> getPendingEntry() {
            return DclNavigationListener.pendingEntry;
        }

        public final void setPendingEntry(NavigationEntry<?> navigationEntry) {
            DclNavigationListener.pendingEntry = navigationEntry;
        }
    }

    @Inject
    public DclNavigationListener(DclBaseApplication dclBaseApplication) {
        Intrinsics.checkNotNullParameter(dclBaseApplication, "application");
        this.application = dclBaseApplication;
    }

    @Override // com.disney.wdpro.aligator.Navigator.NavigationListener
    public boolean onNavigate(Navigator navigator, NavigationEntry<?> entry) {
        boolean zIsAuthenticated;
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (this.application.getDclOnBoardCommonsComponent().provideVoyageStateManager().calculateNextState() == AppVoyageState.PRE_VOYAGE) {
            zIsAuthenticated = this.application.getAtHomeComponent().getAuthenticationManager().isUserAuthenticated();
        } else {
            zIsAuthenticated = this.application.getDclOnBoardCommonsComponent().provideGuestData().isAuthenticated();
        }
        if (!entry.isLoginRequired() || zIsAuthenticated) {
            return false;
        }
        pendingEntry = entry;
        navigator.addPendingNavigation("100", entry);
        AuthenticationActivity.Companion companion = AuthenticationActivity.INSTANCE;
        DclBaseApplication dclBaseApplication = this.application;
        Intrinsics.checkNotNull(dclBaseApplication, "null cannot be cast to non-null type android.content.Context");
        navigator.to(companion.getAuthenticationIntent(dclBaseApplication, true)).withRequestCode(100).withAnimations(new NavigationEntry.CustomAnimations(R$anim.pull_up_from_bottom, R$anim.do_nothing)).withFlags(131072).navigate();
        return true;
    }
}
