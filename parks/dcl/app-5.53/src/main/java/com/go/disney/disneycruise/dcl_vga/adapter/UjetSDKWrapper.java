package com.go.disney.disneycruise.dcl_vga.adapter;

import android.app.Application;
import co.ujet.android.UjetErrorListener;
import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetOption;
import co.ujet.android.UjetStartOptions;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;

/* JADX INFO: compiled from: UjetSDKWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/adapter/UjetSDKWrapper;", "", "Landroid/app/Application;", "application", "Lco/ujet/android/UjetOption;", "options", "", "init", "(Landroid/app/Application;Lco/ujet/android/UjetOption;)V", "Lco/ujet/android/UjetStartOptions;", "start", "(Lco/ujet/android/UjetStartOptions;)V", "Lco/ujet/android/UjetEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setUjetEventNotificationListener", "(Lco/ujet/android/UjetEventListener;)V", "hideSdk", "()V", "Lco/ujet/android/UjetErrorListener;", "setUjetErrorListener", "(Lco/ujet/android/UjetErrorListener;)V", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface UjetSDKWrapper {
    void hideSdk();

    void init(Application application, UjetOption options);

    void setUjetErrorListener(UjetErrorListener listener);

    void setUjetEventNotificationListener(UjetEventListener listener);

    void start(UjetStartOptions options);
}
