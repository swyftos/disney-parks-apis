package apptentive.com.android.feedback.backend;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.SDK;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\t\u001a\u00020\u0003HÂ\u0003J\t\u0010\n\u001a\u00020\u0005HÂ\u0003J\t\u0010\u000b\u001a\u00020\u0007HÂ\u0003J'\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/backend/ConversationTokenRequestData;", "", "device", "Lapptentive/com/android/feedback/backend/DeviceRequestData;", "appRelease", "Lapptentive/com/android/feedback/backend/AppReleaseSdkRequestData;", "person", "Lapptentive/com/android/feedback/backend/PersonRequestData;", "(Lapptentive/com/android/feedback/backend/DeviceRequestData;Lapptentive/com/android/feedback/backend/AppReleaseSdkRequestData;Lapptentive/com/android/feedback/backend/PersonRequestData;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConversationTokenRequestData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final AppReleaseSdkRequestData appRelease;

    @NotNull
    private final DeviceRequestData device;

    @NotNull
    private final PersonRequestData person;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lapptentive/com/android/feedback/backend/ConversationTokenRequestData$Companion;", "", "()V", "from", "Lapptentive/com/android/feedback/backend/ConversationTokenRequestData;", "device", "Lapptentive/com/android/feedback/model/Device;", "sdk", "Lapptentive/com/android/feedback/model/SDK;", "appRelease", "Lapptentive/com/android/feedback/model/AppRelease;", "person", "Lapptentive/com/android/feedback/model/Person;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ConversationTokenRequestData from(@NotNull Device device, @NotNull SDK sdk, @NotNull AppRelease appRelease, @NotNull Person person) {
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(sdk, "sdk");
            Intrinsics.checkNotNullParameter(appRelease, "appRelease");
            Intrinsics.checkNotNullParameter(person, "person");
            return new ConversationTokenRequestData(DeviceRequestData.INSTANCE.from(device), AppReleaseSdkRequestData.INSTANCE.from(appRelease, sdk), PersonRequestData.INSTANCE.from(person), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ ConversationTokenRequestData(DeviceRequestData deviceRequestData, AppReleaseSdkRequestData appReleaseSdkRequestData, PersonRequestData personRequestData, DefaultConstructorMarker defaultConstructorMarker) {
        this(deviceRequestData, appReleaseSdkRequestData, personRequestData);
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

    public static /* synthetic */ ConversationTokenRequestData copy$default(ConversationTokenRequestData conversationTokenRequestData, DeviceRequestData deviceRequestData, AppReleaseSdkRequestData appReleaseSdkRequestData, PersonRequestData personRequestData, int i, Object obj) {
        if ((i & 1) != 0) {
            deviceRequestData = conversationTokenRequestData.device;
        }
        if ((i & 2) != 0) {
            appReleaseSdkRequestData = conversationTokenRequestData.appRelease;
        }
        if ((i & 4) != 0) {
            personRequestData = conversationTokenRequestData.person;
        }
        return conversationTokenRequestData.copy(deviceRequestData, appReleaseSdkRequestData, personRequestData);
    }

    @NotNull
    public final ConversationTokenRequestData copy(@NotNull DeviceRequestData device, @NotNull AppReleaseSdkRequestData appRelease, @NotNull PersonRequestData person) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(appRelease, "appRelease");
        Intrinsics.checkNotNullParameter(person, "person");
        return new ConversationTokenRequestData(device, appRelease, person);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationTokenRequestData)) {
            return false;
        }
        ConversationTokenRequestData conversationTokenRequestData = (ConversationTokenRequestData) other;
        return Intrinsics.areEqual(this.device, conversationTokenRequestData.device) && Intrinsics.areEqual(this.appRelease, conversationTokenRequestData.appRelease) && Intrinsics.areEqual(this.person, conversationTokenRequestData.person);
    }

    public int hashCode() {
        return (((this.device.hashCode() * 31) + this.appRelease.hashCode()) * 31) + this.person.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConversationTokenRequestData(device=" + this.device + ", appRelease=" + this.appRelease + ", person=" + this.person + ')';
    }

    private ConversationTokenRequestData(DeviceRequestData deviceRequestData, AppReleaseSdkRequestData appReleaseSdkRequestData, PersonRequestData personRequestData) {
        this.device = deviceRequestData;
        this.appRelease = appReleaseSdkRequestData;
        this.person = personRequestData;
    }
}
