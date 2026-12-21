package com.go.disney.disneycruise.dcl_vga.manager;

import android.app.Application;
import co.ujet.android.UjetPayloadType;
import co.ujet.android.UjetTokenCallback;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: VirtualAssistantManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0011\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/manager/VirtualAssistantManager;", "", "Landroid/app/Application;", "application", "", "initialize", "(Landroid/app/Application;)V", "", "shipName", "startAgent", "(Ljava/lang/String;)V", "", "payload", "Lco/ujet/android/UjetPayloadType;", "payloadType", "Lco/ujet/android/UjetTokenCallback;", "tokenCallback", "onSignPayloadRequest", "(Ljava/util/Map;Lco/ujet/android/UjetPayloadType;Lco/ujet/android/UjetTokenCallback;)V", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface VirtualAssistantManager {
    void initialize(Application application);

    void onSignPayloadRequest(Map<String, Object> payload, UjetPayloadType payloadType, UjetTokenCallback tokenCallback);

    void startAgent(String shipName);
}
