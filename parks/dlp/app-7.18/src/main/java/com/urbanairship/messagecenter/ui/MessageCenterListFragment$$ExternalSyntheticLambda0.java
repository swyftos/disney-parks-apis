package com.urbanairship.messagecenter.ui;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final /* synthetic */ class MessageCenterListFragment$$ExternalSyntheticLambda0 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final /* synthetic */ MessageCenterListFragment f$0;

    public /* synthetic */ MessageCenterListFragment$$ExternalSyntheticLambda0(MessageCenterListFragment messageCenterListFragment) {
        this.f$0 = messageCenterListFragment;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.f$0.updateTouchExplorationEnabled(z);
    }
}
