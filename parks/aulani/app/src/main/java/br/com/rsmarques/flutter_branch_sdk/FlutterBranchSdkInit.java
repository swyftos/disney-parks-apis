package br.com.rsmarques.flutter_branch_sdk;

import android.content.Context;
import io.branch.referral.Branch;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class FlutterBranchSdkInit {
    private static final String DEBUG_NAME = "FlutterBranchSDK";
    private static final String PLUGIN_NAME = "Flutter";

    public static void init(Context context) {
        LogUtils.debug(DEBUG_NAME, "SDK Init");
        Branch.expectDelayedSessionInitialization(true);
        Branch.registerPlugin(PLUGIN_NAME, BuildConfig.FBRANCH_VERSION);
        Branch.getAutoInstance(context);
    }
}
