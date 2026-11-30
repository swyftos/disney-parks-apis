package com.contentsquare.android.api.bridge.xpf;

import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import di.b;
import di.c;
import di.d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0014\u0010\nJ\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/contentsquare/android/api/bridge/xpf/ExternalBridgeInterface;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "bridgeConfig", ResidentOffersDataFactory.EMPTY_STRING, "updateBridgeConfig", "(Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "enable", "notifySessionReplayEnabled", "(Z)V", "enabled", "notifyCsInAppEnabled", "Ldi/d;", "type", "Ldi/c;", f.KEY_TRACK_STATE, "notifySDKStateChanges", "(Ldi/d;Ldi/c;)V", "notifySrMaskingHasChanged", "notifySrMaskingIndicatorHasChanged", "Ldi/b;", "capture", "setSessionReplayCapture", "(Ldi/b;)V", "notifyShouldSendInitialInsertion", "()V", "Lcom/contentsquare/android/api/bridge/xpf/ExternalBridgeType;", "getBridgeType", "()Lcom/contentsquare/android/api/bridge/xpf/ExternalBridgeType;", "bridgeType", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ExternalBridgeInterface {
    @NotNull
    ExternalBridgeType getBridgeType();

    void notifyCsInAppEnabled(boolean enabled);

    void notifySDKStateChanges(@NotNull d type, @NotNull c state);

    void notifySessionReplayEnabled(boolean enable);

    void notifyShouldSendInitialInsertion();

    void notifySrMaskingHasChanged(boolean enabled);

    void notifySrMaskingIndicatorHasChanged(boolean enabled);

    void setSessionReplayCapture(@Nullable b capture);

    void updateBridgeConfig(@NotNull String bridgeConfig);
}
