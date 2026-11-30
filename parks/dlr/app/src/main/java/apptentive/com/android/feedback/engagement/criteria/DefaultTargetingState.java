package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.core.k;
import apptentive.com.android.core.v;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponseData;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.EngagementData;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.RandomSampling;
import apptentive.com.android.feedback.model.SDK;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÂ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÂ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÂ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000eHÂ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$JV\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00107¨\u00068"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/DefaultTargetingState;", "Lapptentive/com/android/feedback/engagement/criteria/TargetingState;", "Lapptentive/com/android/feedback/model/Person;", "person", "Lapptentive/com/android/feedback/model/Device;", "device", "Lapptentive/com/android/feedback/model/SDK;", "sdk", "Lapptentive/com/android/feedback/model/AppRelease;", "appRelease", "Lapptentive/com/android/feedback/model/RandomSampling;", "randomSampling", "Lapptentive/com/android/feedback/model/EngagementData;", "engagementData", "Lapptentive/com/android/core/v;", "timeSource", "<init>", "(Lapptentive/com/android/feedback/model/Person;Lapptentive/com/android/feedback/model/Device;Lapptentive/com/android/feedback/model/SDK;Lapptentive/com/android/feedback/model/AppRelease;Lapptentive/com/android/feedback/model/RandomSampling;Lapptentive/com/android/feedback/model/EngagementData;Lapptentive/com/android/core/v;)V", "component1", "()Lapptentive/com/android/feedback/model/Person;", "component2", "()Lapptentive/com/android/feedback/model/Device;", "component3", "()Lapptentive/com/android/feedback/model/SDK;", "component4", "()Lapptentive/com/android/feedback/model/AppRelease;", "component5", "()Lapptentive/com/android/feedback/model/RandomSampling;", "component6", "()Lapptentive/com/android/feedback/model/EngagementData;", "component7", "()Lapptentive/com/android/core/v;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "field", "", "getValue", "(Lapptentive/com/android/feedback/engagement/criteria/Field;)Ljava/lang/Object;", "copy", "(Lapptentive/com/android/feedback/model/Person;Lapptentive/com/android/feedback/model/Device;Lapptentive/com/android/feedback/model/SDK;Lapptentive/com/android/feedback/model/AppRelease;Lapptentive/com/android/feedback/model/RandomSampling;Lapptentive/com/android/feedback/model/EngagementData;Lapptentive/com/android/core/v;)Lapptentive/com/android/feedback/engagement/criteria/DefaultTargetingState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lapptentive/com/android/feedback/model/Person;", "Lapptentive/com/android/feedback/model/Device;", "Lapptentive/com/android/feedback/model/SDK;", "Lapptentive/com/android/feedback/model/AppRelease;", "Lapptentive/com/android/feedback/model/RandomSampling;", "Lapptentive/com/android/feedback/model/EngagementData;", "Lapptentive/com/android/core/v;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DefaultTargetingState implements TargetingState {

    @NotNull
    private final AppRelease appRelease;

    @NotNull
    private final Device device;

    @NotNull
    private final EngagementData engagementData;

    @NotNull
    private final Person person;

    @NotNull
    private final RandomSampling randomSampling;

    @NotNull
    private final SDK sdk;

    @NotNull
    private final v timeSource;

    public DefaultTargetingState(@NotNull Person person, @NotNull Device device, @NotNull SDK sdk, @NotNull AppRelease appRelease, @NotNull RandomSampling randomSampling, @NotNull EngagementData engagementData, @NotNull v vVar) {
        Intrinsics.checkNotNullParameter(person, "person");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        Intrinsics.checkNotNullParameter(appRelease, "appRelease");
        Intrinsics.checkNotNullParameter(randomSampling, "randomSampling");
        Intrinsics.checkNotNullParameter(engagementData, "engagementData");
        Intrinsics.checkNotNullParameter(vVar, "timeSource");
        this.person = person;
        this.device = device;
        this.sdk = sdk;
        this.appRelease = appRelease;
        this.randomSampling = randomSampling;
        this.engagementData = engagementData;
        this.timeSource = vVar;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final Person getPerson() {
        return this.person;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final Device getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final SDK getSdk() {
        return this.sdk;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final AppRelease getAppRelease() {
        return this.appRelease;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final RandomSampling getRandomSampling() {
        return this.randomSampling;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final EngagementData getEngagementData() {
        return this.engagementData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final v getTimeSource() {
        return this.timeSource;
    }

    public static /* synthetic */ DefaultTargetingState copy$default(DefaultTargetingState defaultTargetingState, Person person, Device device, SDK sdk, AppRelease appRelease, RandomSampling randomSampling, EngagementData engagementData, v vVar, int i, Object obj) {
        if ((i & 1) != 0) {
            person = defaultTargetingState.person;
        }
        if ((i & 2) != 0) {
            device = defaultTargetingState.device;
        }
        if ((i & 4) != 0) {
            sdk = defaultTargetingState.sdk;
        }
        if ((i & 8) != 0) {
            appRelease = defaultTargetingState.appRelease;
        }
        if ((i & 16) != 0) {
            randomSampling = defaultTargetingState.randomSampling;
        }
        if ((i & 32) != 0) {
            engagementData = defaultTargetingState.engagementData;
        }
        if ((i & 64) != 0) {
            vVar = defaultTargetingState.timeSource;
        }
        EngagementData engagementData2 = engagementData;
        v vVar2 = vVar;
        RandomSampling randomSampling2 = randomSampling;
        SDK sdk2 = sdk;
        return defaultTargetingState.copy(person, device, sdk2, appRelease, randomSampling2, engagementData2, vVar2);
    }

    @NotNull
    public final DefaultTargetingState copy(@NotNull Person person, @NotNull Device device, @NotNull SDK sdk, @NotNull AppRelease appRelease, @NotNull RandomSampling randomSampling, @NotNull EngagementData engagementData, @NotNull v timeSource) {
        Intrinsics.checkNotNullParameter(person, "person");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        Intrinsics.checkNotNullParameter(appRelease, "appRelease");
        Intrinsics.checkNotNullParameter(randomSampling, "randomSampling");
        Intrinsics.checkNotNullParameter(engagementData, "engagementData");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        return new DefaultTargetingState(person, device, sdk, appRelease, randomSampling, engagementData, timeSource);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultTargetingState)) {
            return false;
        }
        DefaultTargetingState defaultTargetingState = (DefaultTargetingState) other;
        return Intrinsics.areEqual(this.person, defaultTargetingState.person) && Intrinsics.areEqual(this.device, defaultTargetingState.device) && Intrinsics.areEqual(this.sdk, defaultTargetingState.sdk) && Intrinsics.areEqual(this.appRelease, defaultTargetingState.appRelease) && Intrinsics.areEqual(this.randomSampling, defaultTargetingState.randomSampling) && Intrinsics.areEqual(this.engagementData, defaultTargetingState.engagementData) && Intrinsics.areEqual(this.timeSource, defaultTargetingState.timeSource);
    }

    @Override // apptentive.com.android.feedback.engagement.criteria.TargetingState
    @Nullable
    public Object getValue(@NotNull Field field) {
        Intrinsics.checkNotNullParameter(field, "field");
        if (field instanceof Field.application.build_type) {
            return Boolean.valueOf(this.appRelease.getDebug());
        }
        if (field instanceof Field.application.version_code) {
            return Long.valueOf(this.appRelease.getVersionCode());
        }
        if (field instanceof Field.application.version_name) {
            return Version.INSTANCE.parse(this.appRelease.getVersionName());
        }
        if (field instanceof Field.sdk.version) {
            return Version.INSTANCE.parse(this.sdk.getVersion());
        }
        if (field instanceof Field.current_time) {
            return new DateTime(this.timeSource.a());
        }
        if (field instanceof Field.is_update.version_code) {
            return Boolean.valueOf(this.engagementData.getVersionHistory().isUpdateForVersionCode());
        }
        if (field instanceof Field.is_update.version_name) {
            return Boolean.valueOf(this.engagementData.getVersionHistory().isUpdateForVersionName());
        }
        if (field instanceof Field.time_at_install.total) {
            return this.engagementData.getVersionHistory().getTimeAtInstallTotal();
        }
        if (field instanceof Field.time_at_install.version_code) {
            return this.engagementData.getVersionHistory().getTimeAtInstallForVersionCode(this.appRelease.getVersionCode());
        }
        if (field instanceof Field.time_at_install.version_name) {
            return this.engagementData.getVersionHistory().getTimeAtInstallForVersionName(this.appRelease.getVersionName());
        }
        if (field instanceof Field.code_point.invokes.total) {
            return Long.valueOf(this.engagementData.getEvents().totalInvokes(((Field.code_point.invokes.total) field).getEvent()));
        }
        if (field instanceof Field.code_point.invokes.version_code) {
            return Long.valueOf(this.engagementData.getEvents().invokesForVersionCode(((Field.code_point.invokes.version_code) field).getEvent(), this.appRelease.getVersionCode()));
        }
        if (field instanceof Field.code_point.invokes.version_name) {
            return Long.valueOf(this.engagementData.getEvents().invokesForVersionName(((Field.code_point.invokes.version_name) field).getEvent(), this.appRelease.getVersionName()));
        }
        if (field instanceof Field.code_point.last_invoked_at.total) {
            return this.engagementData.getEvents().lastInvoke(((Field.code_point.last_invoked_at.total) field).getEvent());
        }
        if (field instanceof Field.interactions.invokes.total) {
            return Long.valueOf(this.engagementData.getInteractions().totalInvokes(((Field.interactions.invokes.total) field).getInteractionId()));
        }
        if (field instanceof Field.interactions.invokes.version_code) {
            return Long.valueOf(this.engagementData.getInteractions().invokesForVersionCode(((Field.interactions.invokes.version_code) field).getInteractionId(), this.appRelease.getVersionCode()));
        }
        if (field instanceof Field.interactions.invokes.version_name) {
            return Long.valueOf(this.engagementData.getInteractions().invokesForVersionName(((Field.interactions.invokes.version_name) field).getInteractionId(), this.appRelease.getVersionName()));
        }
        if (field instanceof Field.interactions.last_invoked_at.total) {
            return this.engagementData.getInteractions().lastInvoke(((Field.interactions.last_invoked_at.total) field).getInteractionId());
        }
        if (field instanceof Field.interactions.answers.id) {
            InteractionResponseData interactionResponseData = this.engagementData.getInteractionResponses().get(((Field.interactions.answers.id) field).getResponseId());
            if (interactionResponseData != null) {
                return interactionResponseData.getResponses();
            }
            return null;
        }
        if (field instanceof Field.interactions.answers.value) {
            InteractionResponseData interactionResponseData2 = this.engagementData.getInteractionResponses().get(((Field.interactions.answers.value) field).getResponseId());
            if (interactionResponseData2 != null) {
                return interactionResponseData2.getResponses();
            }
            return null;
        }
        if (field instanceof Field.interactions.current_answer.id) {
            InteractionResponseData interactionResponseData3 = this.engagementData.getInteractionResponses().get(((Field.interactions.current_answer.id) field).getResponseId());
            if (interactionResponseData3 != null) {
                return interactionResponseData3.getCurrentResponses();
            }
            return null;
        }
        if (field instanceof Field.interactions.current_answer.value) {
            InteractionResponseData interactionResponseData4 = this.engagementData.getInteractionResponses().get(((Field.interactions.current_answer.value) field).getResponseId());
            if (interactionResponseData4 != null) {
                return interactionResponseData4.getCurrentResponses();
            }
            return null;
        }
        if (field instanceof Field.person.name) {
            return this.person.getName();
        }
        if (field instanceof Field.person.email) {
            return this.person.getEmail();
        }
        if (field instanceof Field.person.custom_data) {
            return this.person.getCustomData().get(((Field.person.custom_data) field).getKey());
        }
        if (field instanceof Field.device.os_name) {
            return this.device.getOsName();
        }
        if (field instanceof Field.device.os_version) {
            return Version.INSTANCE.parse(this.device.getOsVersion());
        }
        if (field instanceof Field.device.os_build) {
            return this.device.getOsBuild();
        }
        if (field instanceof Field.device.manufacturer) {
            return this.device.getManufacturer();
        }
        if (field instanceof Field.device.model) {
            return this.device.getModel();
        }
        if (field instanceof Field.device.board) {
            return this.device.getBoard();
        }
        if (field instanceof Field.device.product) {
            return this.device.getProduct();
        }
        if (field instanceof Field.device.brand) {
            return this.device.getBrand();
        }
        if (field instanceof Field.device.cpu) {
            return this.device.getCpu();
        }
        if (field instanceof Field.device.hardware) {
            return null;
        }
        if (field instanceof Field.device.C0005device) {
            return this.device.getDevice();
        }
        if (field instanceof Field.device.uuid) {
            return this.device.getUuid();
        }
        if (field instanceof Field.device.carrier) {
            return this.device.getCarrier();
        }
        if (field instanceof Field.device.current_carrier) {
            return this.device.getCurrentCarrier();
        }
        if (field instanceof Field.device.network_type) {
            return this.device.getNetworkType();
        }
        if (field instanceof Field.device.build_type) {
            return this.device.getBuildType();
        }
        if (field instanceof Field.device.build_id) {
            return this.device.getBuildId();
        }
        if (field instanceof Field.device.bootloader_version) {
            return this.device.getBootloaderVersion();
        }
        if (field instanceof Field.device.radio_version) {
            return this.device.getRadioVersion();
        }
        if (field instanceof Field.device.locale_country_code) {
            return this.device.getLocaleCountryCode();
        }
        if (field instanceof Field.device.locale_language_code) {
            return this.device.getLocaleLanguageCode();
        }
        if (field instanceof Field.device.locale_raw) {
            return this.device.getLocaleRaw();
        }
        if (field instanceof Field.device.os_api_level) {
            return Integer.valueOf(this.device.getOsApiLevel());
        }
        if (field instanceof Field.device.utc_offset) {
            return Long.valueOf(this.device.getUtcOffset());
        }
        if (field instanceof Field.device.custom_data) {
            return this.device.getCustomData().get(((Field.device.custom_data) field).getKey());
        }
        if (field instanceof Field.random.percent) {
            return Double.valueOf(this.randomSampling.getRandomValue());
        }
        if (field instanceof Field.random.percent_with_id) {
            return Double.valueOf(RandomSampling.getOrPutRandomValue$default(this.randomSampling, ((Field.random.percent_with_id) field).getRandomPercentId(), false, 2, null));
        }
        throw new IllegalArgumentException("Unknown/Unhandled field: " + field);
    }

    public int hashCode() {
        return (((((((((((this.person.hashCode() * 31) + this.device.hashCode()) * 31) + this.sdk.hashCode()) * 31) + this.appRelease.hashCode()) * 31) + this.randomSampling.hashCode()) * 31) + this.engagementData.hashCode()) * 31) + this.timeSource.hashCode();
    }

    @NotNull
    public String toString() {
        return "DefaultTargetingState(person=" + this.person + ", device=" + this.device + ", sdk=" + this.sdk + ", appRelease=" + this.appRelease + ", randomSampling=" + this.randomSampling + ", engagementData=" + this.engagementData + ", timeSource=" + this.timeSource + ')';
    }

    public /* synthetic */ DefaultTargetingState(Person person, Device device, SDK sdk, AppRelease appRelease, RandomSampling randomSampling, EngagementData engagementData, v vVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(person, device, sdk, appRelease, randomSampling, engagementData, (i & 64) != 0 ? k.a : vVar);
    }
}
