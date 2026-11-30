package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import android.os.Build;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.google.android.gms.iid.InstanceID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getDeviceId", "", "getDeviceModel", "getSystemVersion", "hasTelephonyAccess", "", "isDeviceEligible", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DeviceUtils {
    private final Context context;

    @Inject
    public DeviceUtils(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final boolean isDeviceEligible() {
        return MobileKeysApi.defaultEligibility(this.context).bleVerified();
    }

    public final boolean hasTelephonyAccess() {
        return this.context.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    public final String getDeviceModel() {
        return Build.MANUFACTURER + ' ' + Build.MODEL;
    }

    public final String getDeviceId() {
        InstanceID instanceID = InstanceID.getInstance(this.context);
        Intrinsics.checkNotNullExpressionValue(instanceID, "getInstance(context)");
        String id = instanceID.getId();
        Intrinsics.checkNotNullExpressionValue(id, "instanceID.getId()");
        return id;
    }

    public final String getSystemVersion() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }
}
