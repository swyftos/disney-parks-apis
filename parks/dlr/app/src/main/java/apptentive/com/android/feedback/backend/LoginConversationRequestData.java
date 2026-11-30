package apptentive.com.android.feedback.backend;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.SDK;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u000b\u001a\u00020\u0003HÂ\u0003J\t\u0010\f\u001a\u00020\u0005HÂ\u0003J\t\u0010\r\u001a\u00020\u0007HÂ\u0003J\t\u0010\u000e\u001a\u00020\tHÂ\u0003J1\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\tHÖ\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/feedback/backend/LoginConversationRequestData;", "", "device", "Lapptentive/com/android/feedback/backend/DeviceRequestData;", "appRelease", "Lapptentive/com/android/feedback/backend/AppReleaseSdkRequestData;", "person", "Lapptentive/com/android/feedback/backend/PersonRequestData;", NotificationUtils.KEY_TOKEN, "", "(Lapptentive/com/android/feedback/backend/DeviceRequestData;Lapptentive/com/android/feedback/backend/AppReleaseSdkRequestData;Lapptentive/com/android/feedback/backend/PersonRequestData;Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LoginConversationRequestData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final AppReleaseSdkRequestData appRelease;

    @NotNull
    private final DeviceRequestData device;

    @NotNull
    private final PersonRequestData person;

    @NotNull
    private final String token;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/backend/LoginConversationRequestData$Companion;", "", "()V", "from", "Lapptentive/com/android/feedback/backend/LoginConversationRequestData;", "device", "Lapptentive/com/android/feedback/model/Device;", "sdk", "Lapptentive/com/android/feedback/model/SDK;", "appRelease", "Lapptentive/com/android/feedback/model/AppRelease;", "person", "Lapptentive/com/android/feedback/model/Person;", NotificationUtils.KEY_TOKEN, "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LoginConversationRequestData from(@NotNull Device device, @NotNull SDK sdk, @NotNull AppRelease appRelease, @NotNull Person person, @NotNull String token) {
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(sdk, "sdk");
            Intrinsics.checkNotNullParameter(appRelease, "appRelease");
            Intrinsics.checkNotNullParameter(person, "person");
            Intrinsics.checkNotNullParameter(token, NotificationUtils.KEY_TOKEN);
            return new LoginConversationRequestData(DeviceRequestData.INSTANCE.from(device), AppReleaseSdkRequestData.INSTANCE.from(appRelease, sdk), PersonRequestData.INSTANCE.from(person), token, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ LoginConversationRequestData(DeviceRequestData deviceRequestData, AppReleaseSdkRequestData appReleaseSdkRequestData, PersonRequestData personRequestData, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(deviceRequestData, appReleaseSdkRequestData, personRequestData, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final DeviceRequestData getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final AppReleaseSdkRequestData getAppRelease() {
        return this.appRelease;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final PersonRequestData getPerson() {
        return this.person;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getToken() {
        return this.token;
    }

    public static /* synthetic */ LoginConversationRequestData copy$default(LoginConversationRequestData loginConversationRequestData, DeviceRequestData deviceRequestData, AppReleaseSdkRequestData appReleaseSdkRequestData, PersonRequestData personRequestData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            deviceRequestData = loginConversationRequestData.device;
        }
        if ((i & 2) != 0) {
            appReleaseSdkRequestData = loginConversationRequestData.appRelease;
        }
        if ((i & 4) != 0) {
            personRequestData = loginConversationRequestData.person;
        }
        if ((i & 8) != 0) {
            str = loginConversationRequestData.token;
        }
        return loginConversationRequestData.copy(deviceRequestData, appReleaseSdkRequestData, personRequestData, str);
    }

    @NotNull
    public final LoginConversationRequestData copy(@NotNull DeviceRequestData device, @NotNull AppReleaseSdkRequestData appRelease, @NotNull PersonRequestData person, @NotNull String token) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(appRelease, "appRelease");
        Intrinsics.checkNotNullParameter(person, "person");
        Intrinsics.checkNotNullParameter(token, NotificationUtils.KEY_TOKEN);
        return new LoginConversationRequestData(device, appRelease, person, token);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginConversationRequestData)) {
            return false;
        }
        LoginConversationRequestData loginConversationRequestData = (LoginConversationRequestData) other;
        return Intrinsics.areEqual(this.device, loginConversationRequestData.device) && Intrinsics.areEqual(this.appRelease, loginConversationRequestData.appRelease) && Intrinsics.areEqual(this.person, loginConversationRequestData.person) && Intrinsics.areEqual(this.token, loginConversationRequestData.token);
    }

    public int hashCode() {
        return (((((this.device.hashCode() * 31) + this.appRelease.hashCode()) * 31) + this.person.hashCode()) * 31) + this.token.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoginConversationRequestData(device=" + this.device + ", appRelease=" + this.appRelease + ", person=" + this.person + ", token=" + this.token + ')';
    }

    private LoginConversationRequestData(DeviceRequestData deviceRequestData, AppReleaseSdkRequestData appReleaseSdkRequestData, PersonRequestData personRequestData, String str) {
        this.device = deviceRequestData;
        this.appRelease = appReleaseSdkRequestData;
        this.person = personRequestData;
        this.token = str;
    }
}
