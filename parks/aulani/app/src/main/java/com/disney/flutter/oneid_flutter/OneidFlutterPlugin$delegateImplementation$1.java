package com.disney.flutter.oneid_flutter;

import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.flutter.oneid_flutter.common.ConstantsKt;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: OneidFlutterPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/disney/flutter/oneid_flutter/OneidFlutterPlugin$delegateImplementation$1", "Lcom/disney/id/android/OneIDListener;", "onLogout", "", "onTokenRefreshFailure", "onTokenRefreshSuccess", "oneid_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneidFlutterPlugin$delegateImplementation$1 implements OneIDListener {
    final /* synthetic */ OneidFlutterPlugin this$0;

    OneidFlutterPlugin$delegateImplementation$1(OneidFlutterPlugin oneidFlutterPlugin) {
        this.this$0 = oneidFlutterPlugin;
    }

    @Override // com.disney.id.android.OneIDListener
    public void onLogout() {
        Log.d(ConstantsKt.ONE_ID_TAG, "onTokenRefreshFailure called by SDK");
        final OneidFlutterPlugin oneidFlutterPlugin = this.this$0;
        oneidFlutterPlugin.runOnUiThread(new Function0() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$delegateImplementation$1$$ExternalSyntheticLambda0
            public final Object invoke() {
                return OneidFlutterPlugin$delegateImplementation$1.onLogout$lambda$0(oneidFlutterPlugin);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onLogout$lambda$0(OneidFlutterPlugin oneidFlutterPlugin) {
        oneidFlutterPlugin.handleLogOut();
        return Unit.INSTANCE;
    }

    @Override // com.disney.id.android.OneIDListener
    public void onTokenRefreshFailure() {
        Log.d(ConstantsKt.ONE_ID_TAG, "onTokenRefreshFailure called by SDK");
        if (OneID.INSTANCE.shared().isLoggedIn()) {
            return;
        }
        this.this$0.handleLogin();
    }

    @Override // com.disney.id.android.OneIDListener
    public void onTokenRefreshSuccess() {
        Log.d(ConstantsKt.ONE_ID_TAG, "onTokenRefreshSuccess called by SDK");
    }
}
