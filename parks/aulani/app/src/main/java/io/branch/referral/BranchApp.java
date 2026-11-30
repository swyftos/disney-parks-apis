package io.branch.referral;

import android.app.Application;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BranchApp extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Branch.getAutoInstance(this);
    }
}
