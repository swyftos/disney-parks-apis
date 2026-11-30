package com.disney.id.android.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.model.DeviceRegistrationStrategy;
import com.disney.id.android.model.Grant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"getGrantForStrategy", "Lcom/disney/id/android/model/Grant;", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "strategy", "Lcom/disney/id/android/model/DeviceRegistrationStrategy;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RegisteredDeviceHolderExtensionsKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceRegistrationStrategy.values().length];
            try {
                iArr[DeviceRegistrationStrategy.STREAMING_REGISTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceRegistrationStrategy.BOTH_REGISTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public static final Grant getGrantForStrategy(@NotNull RegisteredDeviceHolder registeredDeviceHolder, @NotNull DeviceRegistrationStrategy deviceRegistrationStrategy) {
        Grant streamingGrant;
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<this>");
        Intrinsics.checkNotNullParameter(deviceRegistrationStrategy, "strategy");
        int i = WhenMappings.$EnumSwitchMapping$0[deviceRegistrationStrategy.ordinal()];
        if (i != 1) {
            return (i == 2 && (streamingGrant = registeredDeviceHolder.getStreamingGrant()) != null) ? streamingGrant : registeredDeviceHolder.getUnifiedGrant();
        }
        return registeredDeviceHolder.getStreamingGrant();
    }
}
