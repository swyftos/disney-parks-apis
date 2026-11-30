package com.disney.flutter.oneid_flutter;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.flutter.oneid_flutter.model.EventResult;
import com.disney.flutter.oneid_flutter.model.EventType;
import com.disney.id.android.Guest;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDCallback;
import com.disney.id.android.OneIDError;
import com.disney.id.android.UpdateProfileCallbackData;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneidFlutterPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/disney/flutter/oneid_flutter/OneidFlutterPlugin$launchProfileCallback$1", "Lcom/disney/id/android/OneIDCallback;", "Lcom/disney/id/android/UpdateProfileCallbackData;", "onFailure", "", Guest.DATA, "onSuccess", "oneid_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneidFlutterPlugin$launchProfileCallback$1 implements OneIDCallback<UpdateProfileCallbackData> {
    final /* synthetic */ OneidFlutterPlugin this$0;

    OneidFlutterPlugin$launchProfileCallback$1(OneidFlutterPlugin oneidFlutterPlugin) {
        this.this$0 = oneidFlutterPlugin;
    }

    @Override // com.disney.id.android.OneIDCallback
    public void onFailure(UpdateProfileCallbackData data) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        OneIDError error = data.getError();
        if (Intrinsics.areEqual(error != null ? error.getCode() : null, "USER_CANCELLED")) {
            final OneidFlutterPlugin oneidFlutterPlugin = this.this$0;
            oneidFlutterPlugin.runOnUiThread(new Function0() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$launchProfileCallback$1$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return OneidFlutterPlugin$launchProfileCallback$1.onFailure$lambda$0(oneidFlutterPlugin);
                }
            });
        } else {
            OneIDError error2 = data.getError();
            if (Intrinsics.areEqual(error2 != null ? error2.getCode() : null, OneIDError.USER_LOGGED_OUT)) {
                OneID.logout$default(OneID.INSTANCE.shared(), null, 1, null);
                this.this$0.highTrustExpiration = null;
                final OneidFlutterPlugin oneidFlutterPlugin2 = this.this$0;
                oneidFlutterPlugin2.runOnUiThread(new Function0() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$launchProfileCallback$1$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return OneidFlutterPlugin$launchProfileCallback$1.onFailure$lambda$1(oneidFlutterPlugin2);
                    }
                });
                return;
            }
        }
        OneidFlutterPlugin oneidFlutterPlugin3 = this.this$0;
        OneIDError error3 = data.getError();
        OneidFlutterPlugin.handleError$default(oneidFlutterPlugin3, error3 != null ? error3.getMessage() : null, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFailure$lambda$0(OneidFlutterPlugin oneidFlutterPlugin) {
        EventChannel.EventSink eventSink = oneidFlutterPlugin.eventListener;
        if (eventSink != null) {
            eventSink.success(new EventResult(EventType.Close, null, null, 6, null).serialize());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFailure$lambda$1(OneidFlutterPlugin oneidFlutterPlugin) {
        EventChannel.EventSink eventSink = oneidFlutterPlugin.eventListener;
        if (eventSink != null) {
            eventSink.success(new EventResult(EventType.Logout, null, null, 6, null).serialize());
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.id.android.OneIDCallback
    public void onSuccess(UpdateProfileCallbackData data) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        this.this$0.handleLogin();
    }
}
