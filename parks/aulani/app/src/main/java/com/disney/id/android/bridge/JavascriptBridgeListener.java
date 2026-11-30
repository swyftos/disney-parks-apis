package com.disney.id.android.bridge;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: JavascriptBridgeListener.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000bH&J\b\u0010\u000e\u001a\u00020\u000bH&J\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fR\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/bridge/JavascriptBridgeListener;", "", "apiEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "getApiEventKey", "()Lcom/disney/id/android/telemetry/TelemetryEventKey;", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "getIdentityOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "pageReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showLoader", "hideLoader", "setCloseBehavior", "showClose", "", "preventBack", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openUrl", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface JavascriptBridgeListener {
    Object complete(Continuation<? super Unit> continuation);

    TelemetryEventKey getApiEventKey();

    IdentityOptions getIdentityOptions();

    void hideLoader();

    Object openUrl(String str, Continuation<? super Unit> continuation);

    Object pageReady(Continuation<? super Unit> continuation);

    Object setCloseBehavior(boolean z, boolean z2, Continuation<? super Unit> continuation);

    void showLoader();
}
