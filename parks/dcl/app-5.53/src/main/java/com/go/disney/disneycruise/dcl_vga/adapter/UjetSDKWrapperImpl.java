package com.go.disney.disneycruise.dcl_vga.adapter;

import android.app.Application;
import co.ujet.android.Ujet;
import co.ujet.android.UjetErrorListener;
import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetOption;
import co.ujet.android.UjetStartOptions;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UjetSdkWrapperImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/adapter/UjetSDKWrapperImpl;", "Lcom/go/disney/disneycruise/dcl_vga/adapter/UjetSDKWrapper;", "<init>", "()V", "Landroid/app/Application;", "application", "Lco/ujet/android/UjetOption;", "options", "", "init", "(Landroid/app/Application;Lco/ujet/android/UjetOption;)V", "Lco/ujet/android/UjetStartOptions;", "start", "(Lco/ujet/android/UjetStartOptions;)V", "Lco/ujet/android/UjetEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setUjetEventNotificationListener", "(Lco/ujet/android/UjetEventListener;)V", "hideSdk", "Lco/ujet/android/UjetErrorListener;", "setUjetErrorListener", "(Lco/ujet/android/UjetErrorListener;)V", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class UjetSDKWrapperImpl implements UjetSDKWrapper {
    @Override // com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapper
    public void init(Application application, UjetOption options) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(options, "options");
        Ujet.init(application, options);
    }

    @Override // com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapper
    public void start(UjetStartOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        Ujet.start(options);
    }

    @Override // com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapper
    public void setUjetEventNotificationListener(UjetEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Ujet.setUjetEventNotificationListener(listener);
    }

    @Override // com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapper
    public void hideSdk() {
        Ujet.hideSDK();
    }

    @Override // com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapper
    public void setUjetErrorListener(UjetErrorListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Ujet.setUjetErrorListener(listener);
    }
}
