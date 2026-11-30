package com.salesforce.android.smi.remote.internal.dto.request;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \n2\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest;", "", "pushServiceProvider", "", "<init>", "(Ljava/lang/String;)V", "getPushServiceProvider", "()Ljava/lang/String;", "RegisterPushNotificationsRequest", "RegisterCapabilitiesRequest", "Companion", "Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest$RegisterCapabilitiesRequest;", "Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest$RegisterPushNotificationsRequest;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RegisterDeviceRequest {

    @NotNull
    public static final String PUSH_SERVICE_PROVIDER = "FCM";

    @NotNull
    private final String pushServiceProvider;

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest$RegisterCapabilitiesRequest;", "Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest;", "pushServiceProvider", "", "<init>", "(Ljava/lang/String;)V", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RegisterCapabilitiesRequest extends RegisterDeviceRequest {
        /* JADX WARN: Illegal instructions before constructor call */
        public RegisterCapabilitiesRequest() {
            String str = null;
            this(str, 1, str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegisterCapabilitiesRequest(@NotNull String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "pushServiceProvider");
        }

        public /* synthetic */ RegisterCapabilitiesRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? RegisterDeviceRequest.PUSH_SERVICE_PROVIDER : str);
        }
    }

    public /* synthetic */ RegisterDeviceRequest(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getPushServiceProvider() {
        return this.pushServiceProvider;
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest$RegisterPushNotificationsRequest;", "Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest;", "deviceToken", "", "pushServiceProvider", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDeviceToken", "()Ljava/lang/String;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RegisterPushNotificationsRequest extends RegisterDeviceRequest {

        @NotNull
        private final String deviceToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegisterPushNotificationsRequest(@NotNull String str, @NotNull String str2) {
            super(str2, null);
            Intrinsics.checkNotNullParameter(str, "deviceToken");
            Intrinsics.checkNotNullParameter(str2, "pushServiceProvider");
            this.deviceToken = str;
        }

        @NotNull
        public final String getDeviceToken() {
            return this.deviceToken;
        }

        public /* synthetic */ RegisterPushNotificationsRequest(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? RegisterDeviceRequest.PUSH_SERVICE_PROVIDER : str2);
        }
    }

    private RegisterDeviceRequest(String str) {
        this.pushServiceProvider = str;
    }
}
