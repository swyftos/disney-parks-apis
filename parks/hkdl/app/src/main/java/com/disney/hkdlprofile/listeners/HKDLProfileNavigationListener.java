package com.disney.hkdlprofile.listeners;

import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.LightBoxNavigator;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.d;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/hkdlprofile/listeners/HKDLProfileNavigationListener;", "Lcom/disney/wdpro/aligator/c$b;", "Lcom/disney/hkdlprofile/LightBoxNavigator;", "lightBoxNavigator", "<init>", "(Lcom/disney/hkdlprofile/LightBoxNavigator;)V", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "onNavigate", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/aligator/NavigationEntry;)Z", "Lcom/disney/hkdlprofile/LightBoxNavigator;", "getLightBoxNavigator", "()Lcom/disney/hkdlprofile/LightBoxNavigator;", "", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HKDLProfileNavigationListener implements com.disney.wdpro.aligator.c.b {
    private final String TAG;
    private final LightBoxNavigator lightBoxNavigator;

    public HKDLProfileNavigationListener(LightBoxNavigator lightBoxNavigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigator, "lightBoxNavigator");
        this.lightBoxNavigator = lightBoxNavigator;
        this.TAG = Reflection.getOrCreateKotlinClass(HKDLProfileNavigationListener.class).getSimpleName();
    }

    public final LightBoxNavigator getLightBoxNavigator() {
        return this.lightBoxNavigator;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.disney.wdpro.aligator.c.b
    public boolean onNavigate(com.disney.wdpro.aligator.c navigator, NavigationEntry<?> navigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        if (this.lightBoxNavigator.requiresAuthentication(navigationEntry)) {
            LightBoxNavigationEntry.Builder builderWithCallbacks = LightBoxNavigationEntry.INSTANCE.getBuilderForSecondarySignIn().withCallbacks(new HKDLProfileNavigationListener$onNavigate$signInNavigationEntryBuilder$1(navigator));
            navigator.c(HKDLProfileNavigationListenerKt.PENDING_NAVIGATION, navigationEntry);
            navigator.o(builderWithCallbacks.build2());
            return true;
        }
        if (!(navigationEntry instanceof LightBoxNavigationEntry)) {
            return false;
        }
        Object objH = navigator.h();
        d dVar = objH instanceof d ? (d) objH : null;
        if (dVar != null) {
            Set<String> stickyEventListenerIds = ((LightBoxNavigationEntry) navigationEntry).getStickyEventListenerIds();
            String stickyListenerId = dVar.getStickyListenerId();
            Intrinsics.checkNotNullExpressionValue(stickyListenerId, "getStickyListenerId(...)");
            stickyEventListenerIds.add(stickyListenerId);
        }
        this.lightBoxNavigator.navigate((LightBoxNavigationEntry) navigationEntry, navigator);
        return true;
    }
}
