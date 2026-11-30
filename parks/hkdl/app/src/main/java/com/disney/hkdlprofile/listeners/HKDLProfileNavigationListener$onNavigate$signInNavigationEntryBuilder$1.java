package com.disney.hkdlprofile.listeners;

import android.app.Activity;
import com.disney.hkdlprofile.lightbox.LightBoxCallbacks;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/disney/hkdlprofile/listeners/HKDLProfileNavigationListener$onNavigate$signInNavigationEntryBuilder$1", "Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;", "onSuccess", "", "onError", "onCancel", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HKDLProfileNavigationListener$onNavigate$signInNavigationEntryBuilder$1 implements LightBoxCallbacks {
    final /* synthetic */ com.disney.wdpro.aligator.c $navigator;

    HKDLProfileNavigationListener$onNavigate$signInNavigationEntryBuilder$1(com.disney.wdpro.aligator.c cVar) {
        this.$navigator = cVar;
    }

    @Override // com.disney.hkdlprofile.lightbox.LightBoxCallbacks
    public boolean onCancel() {
        Activity activityH = this.$navigator.h();
        final com.disney.wdpro.aligator.c cVar = this.$navigator;
        activityH.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.listeners.c
            @Override // java.lang.Runnable
            public final void run() {
                cVar.q(HKDLProfileNavigationListenerKt.PENDING_NAVIGATION);
            }
        });
        return true;
    }

    @Override // com.disney.hkdlprofile.lightbox.LightBoxCallbacks
    public boolean onError() {
        Activity activityH = this.$navigator.h();
        final com.disney.wdpro.aligator.c cVar = this.$navigator;
        activityH.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.listeners.a
            @Override // java.lang.Runnable
            public final void run() {
                cVar.q(HKDLProfileNavigationListenerKt.PENDING_NAVIGATION);
            }
        });
        return true;
    }

    @Override // com.disney.hkdlprofile.lightbox.LightBoxCallbacks
    public boolean onSuccess() {
        Activity activityH = this.$navigator.h();
        final com.disney.wdpro.aligator.c cVar = this.$navigator;
        activityH.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.listeners.b
            @Override // java.lang.Runnable
            public final void run() {
                cVar.e(HKDLProfileNavigationListenerKt.PENDING_NAVIGATION);
            }
        });
        return true;
    }
}
