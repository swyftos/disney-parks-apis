package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import android.view.View;
import u4.j;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class c extends androidx.core.view.a {
    public final /* synthetic */ String a;

    public c(String str) {
        this.a = str;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.b(new j.a(16, this.a));
    }
}
