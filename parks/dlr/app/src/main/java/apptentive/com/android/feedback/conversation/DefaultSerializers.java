package apptentive.com.android.feedback.conversation;

import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.criteria.DateTime;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponseData;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.CustomData;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.EngagementData;
import apptentive.com.android.feedback.model.EngagementManifest;
import apptentive.com.android.feedback.model.EngagementRecord;
import apptentive.com.android.feedback.model.EngagementRecords;
import apptentive.com.android.feedback.model.IntegrationConfig;
import apptentive.com.android.feedback.model.IntegrationConfigItem;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.RandomSampling;
import apptentive.com.android.feedback.model.SDK;
import apptentive.com.android.feedback.model.SDKStatus;
import apptentive.com.android.feedback.model.VersionHistory;
import apptentive.com.android.feedback.model.VersionHistoryItem;
import apptentive.com.android.feedback.platform.SDKEvent;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import cb.a;
import db.d;
import db.e;
import db.f;
import db.g;
import db.h;
import db.i;
import db.j;
import db.k;
import db.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0015R!\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0015R!\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0013\u001a\u0004\b)\u0010\u0015R!\u0010.\u001a\b\u0012\u0004\u0012\u00020+0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0013\u001a\u0004\b-\u0010\u0015R!\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0013\u001a\u0004\b1\u0010\u0015R!\u00106\u001a\b\u0012\u0004\u0012\u0002030\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0013\u001a\u0004\b5\u0010\u0015R!\u0010:\u001a\b\u0012\u0004\u0012\u0002070\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u0013\u001a\u0004\b9\u0010\u0015R!\u0010>\u001a\b\u0012\u0004\u0012\u00020;0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u0013\u001a\u0004\b=\u0010\u0015R!\u0010B\u001a\b\u0012\u0004\u0012\u00020?0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u0013\u001a\u0004\bA\u0010\u0015R!\u0010F\u001a\b\u0012\u0004\u0012\u00020C0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\u0013\u001a\u0004\bE\u0010\u0015R!\u0010J\u001a\b\u0012\u0004\u0012\u00020G0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u0013\u001a\u0004\bI\u0010\u0015R!\u0010N\u001a\b\u0012\u0004\u0012\u00020K0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u0013\u001a\u0004\bM\u0010\u0015R!\u0010R\u001a\b\u0012\u0004\u0012\u00020O0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bP\u0010\u0013\u001a\u0004\bQ\u0010\u0015R!\u0010V\u001a\b\u0012\u0004\u0012\u00020S0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010\u0013\u001a\u0004\bU\u0010\u0015R!\u0010Z\u001a\b\u0012\u0004\u0012\u00020W0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010\u0013\u001a\u0004\bY\u0010\u0015¨\u0006["}, d2 = {"Lapptentive/com/android/feedback/conversation/DefaultSerializers;", "", "<init>", "()V", "Ldb/h;", "versionCodeSerializer", "Ldb/h;", "getVersionCodeSerializer", "()Ldb/h;", "Ldb/i;", "versionNameSerializer", "Ldb/i;", "getVersionNameSerializer", "()Ldb/i;", "interactionIdSerializer", "getInteractionIdSerializer", "Ldb/l;", "Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "dateTimeSerializer$delegate", "Lkotlin/Lazy;", "getDateTimeSerializer", "()Ldb/l;", "dateTimeSerializer", "Lapptentive/com/android/feedback/model/CustomData;", "customDataSerializer$delegate", "getCustomDataSerializer", "customDataSerializer", "Lapptentive/com/android/feedback/model/Device;", "deviceSerializer$delegate", "getDeviceSerializer", "deviceSerializer", "Lapptentive/com/android/feedback/model/Person;", "personSerializer$delegate", "getPersonSerializer", "personSerializer", "Lapptentive/com/android/feedback/model/SDK;", "sdkSerializer$delegate", "getSdkSerializer", "sdkSerializer", "Lapptentive/com/android/feedback/model/AppRelease;", "appReleaseSerializer$delegate", "getAppReleaseSerializer", "appReleaseSerializer", "Lapptentive/com/android/feedback/model/SDKStatus;", "configurationSerializer$delegate", "getConfigurationSerializer", "configurationSerializer", "Lapptentive/com/android/feedback/model/SDKStatus$MessageCenter;", "messageCenterConfigurationSerializer$delegate", "getMessageCenterConfigurationSerializer", "messageCenterConfigurationSerializer", "Lapptentive/com/android/feedback/model/RandomSampling;", "randomSamplingSerializer$delegate", "getRandomSamplingSerializer", "randomSamplingSerializer", "Lapptentive/com/android/feedback/model/EngagementRecord;", "engagementRecordSerializer$delegate", "getEngagementRecordSerializer", "engagementRecordSerializer", "Lapptentive/com/android/feedback/engagement/Event;", "eventSerializer$delegate", "getEventSerializer", "eventSerializer", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponseData;", "interactionResponseDataSerializer$delegate", "getInteractionResponseDataSerializer", "interactionResponseDataSerializer", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "interactionResponseSerializer$delegate", "getInteractionResponseSerializer", "interactionResponseSerializer", "Lapptentive/com/android/feedback/model/EngagementData;", "engagementDataSerializer$delegate", "getEngagementDataSerializer", "engagementDataSerializer", "Lapptentive/com/android/feedback/model/Conversation;", "conversationSerializer$delegate", "getConversationSerializer", "conversationSerializer", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "conversationRosterSerializer$delegate", "getConversationRosterSerializer", "conversationRosterSerializer", "Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "conversationMetadataSerializer$delegate", "getConversationMetadataSerializer", "conversationMetadataSerializer", "Lapptentive/com/android/feedback/conversation/ConversationState;", "conversationStateSerializer$delegate", "getConversationStateSerializer", "conversationStateSerializer", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultSerializers {

    /* JADX INFO: renamed from: appReleaseSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy appReleaseSerializer;

    /* JADX INFO: renamed from: configurationSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy configurationSerializer;

    /* JADX INFO: renamed from: conversationMetadataSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy conversationMetadataSerializer;

    /* JADX INFO: renamed from: conversationRosterSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy conversationRosterSerializer;

    /* JADX INFO: renamed from: conversationSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy conversationSerializer;

    /* JADX INFO: renamed from: conversationStateSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy conversationStateSerializer;

    /* JADX INFO: renamed from: customDataSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy customDataSerializer;

    /* JADX INFO: renamed from: dateTimeSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy dateTimeSerializer;

    /* JADX INFO: renamed from: deviceSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy deviceSerializer;

    /* JADX INFO: renamed from: engagementDataSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy engagementDataSerializer;

    /* JADX INFO: renamed from: engagementRecordSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy engagementRecordSerializer;

    /* JADX INFO: renamed from: eventSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy eventSerializer;

    @NotNull
    private static final i interactionIdSerializer;

    /* JADX INFO: renamed from: interactionResponseDataSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy interactionResponseDataSerializer;

    /* JADX INFO: renamed from: interactionResponseSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy interactionResponseSerializer;

    /* JADX INFO: renamed from: messageCenterConfigurationSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy messageCenterConfigurationSerializer;

    /* JADX INFO: renamed from: personSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy personSerializer;

    /* JADX INFO: renamed from: randomSamplingSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy randomSamplingSerializer;

    /* JADX INFO: renamed from: sdkSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy sdkSerializer;

    @NotNull
    private static final i versionNameSerializer;

    @NotNull
    public static final DefaultSerializers INSTANCE = new DefaultSerializers();

    @NotNull
    private static final h versionCodeSerializer = h.a;

    static {
        i iVar = i.a;
        versionNameSerializer = iVar;
        interactionIdSerializer = iVar;
        dateTimeSerializer = LazyKt.lazy(new Function0<DefaultSerializers$dateTimeSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$dateTimeSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$dateTimeSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m56invoke() {
                return new l<DateTime>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$dateTimeSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public DateTime decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new DateTime(decoder.decodeDouble());
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull DateTime value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeDouble(value.getSeconds());
                    }
                };
            }
        });
        customDataSerializer = LazyKt.lazy(new Function0<DefaultSerializers$customDataSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$customDataSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$customDataSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m55invoke() {
                return new l<CustomData>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$customDataSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public CustomData decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new CustomData(g.a(decoder));
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull CustomData value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        g.g(encoder, value.getContent());
                    }
                };
            }
        });
        deviceSerializer = LazyKt.lazy(new Function0<DefaultSerializers$deviceSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$deviceSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$deviceSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m57invoke() {
                return new l<Device>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$deviceSerializer$2.1
                    private final IntegrationConfig decodeIntegrationConfig(d decoder) {
                        return new IntegrationConfig(decodeNullableIntegrationConfigItem(decoder), decodeNullableIntegrationConfigItem(decoder), decodeNullableIntegrationConfigItem(decoder), decodeNullableIntegrationConfigItem(decoder));
                    }

                    private final IntegrationConfigItem decodeIntegrationConfigItem(d decoder) {
                        return new IntegrationConfigItem(g.a(decoder));
                    }

                    private final IntegrationConfigItem decodeNullableIntegrationConfigItem(d decoder) {
                        if (decoder.decodeBoolean()) {
                            return decodeIntegrationConfigItem(decoder);
                        }
                        return null;
                    }

                    private final void encodeIntegrationConfigItem(f encoder, Device value) {
                        encodeNullableIntegrationConfigItem(encoder, value.getIntegrationConfig().getApptentive());
                        encodeNullableIntegrationConfigItem(encoder, value.getIntegrationConfig().getAmazonAwsSns());
                        encodeNullableIntegrationConfigItem(encoder, value.getIntegrationConfig().getUrbanAirship());
                        encodeNullableIntegrationConfigItem(encoder, value.getIntegrationConfig().getParse());
                    }

                    private final void encodeNullableIntegrationConfigItem(f encoder, IntegrationConfigItem obj) {
                        encoder.encodeBoolean(obj != null);
                        if (obj != null) {
                            encodeIntegrationConfigItem(encoder, obj);
                        }
                    }

                    @Override // db.j
                    @NotNull
                    public Device decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new Device(decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeInt(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), g.d(decoder), g.d(decoder), g.d(decoder), g.d(decoder), g.d(decoder), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeInt(), DefaultSerializers.INSTANCE.getCustomDataSerializer().decode(decoder), decodeIntegrationConfig(decoder));
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull Device value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeString(value.getOsName());
                        encoder.encodeString(value.getOsVersion());
                        encoder.encodeString(value.getOsBuild());
                        encoder.encodeInt(value.getOsApiLevel());
                        encoder.encodeString(value.getManufacturer());
                        encoder.encodeString(value.getModel());
                        encoder.encodeString(value.getBoard());
                        encoder.encodeString(value.getProduct());
                        encoder.encodeString(value.getBrand());
                        encoder.encodeString(value.getCpu());
                        encoder.encodeString(value.getDevice());
                        encoder.encodeString(value.getUuid());
                        encoder.encodeString(value.getBuildType());
                        encoder.encodeString(value.getBuildId());
                        g.j(encoder, value.getCarrier());
                        g.j(encoder, value.getCurrentCarrier());
                        g.j(encoder, value.getNetworkType());
                        g.j(encoder, value.getBootloaderVersion());
                        g.j(encoder, value.getRadioVersion());
                        encoder.encodeString(value.getLocaleCountryCode());
                        encoder.encodeString(value.getLocaleLanguageCode());
                        encoder.encodeString(value.getLocaleRaw());
                        encoder.encodeInt(value.getUtcOffset());
                        DefaultSerializers.INSTANCE.getCustomDataSerializer().encode(encoder, value.getCustomData());
                        encodeIntegrationConfigItem(encoder, value);
                    }

                    private final void encodeIntegrationConfigItem(f encoder, IntegrationConfigItem obj) {
                        g.g(encoder, obj.getContents());
                    }
                };
            }
        });
        personSerializer = LazyKt.lazy(new Function0<DefaultSerializers$personSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$personSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$personSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m64invoke() {
                return new l<Person>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$personSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public Person decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new Person(g.d(decoder), g.d(decoder), g.d(decoder), g.d(decoder), DefaultSerializers.INSTANCE.getCustomDataSerializer().decode(decoder));
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull Person value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        g.j(encoder, value.getId());
                        g.j(encoder, value.getEmail());
                        g.j(encoder, value.getName());
                        g.j(encoder, value.getMParticleId());
                        DefaultSerializers.INSTANCE.getCustomDataSerializer().encode(encoder, value.getCustomData());
                    }
                };
            }
        });
        sdkSerializer = LazyKt.lazy(new Function0<DefaultSerializers$sdkSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$sdkSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$sdkSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m66invoke() {
                return new l<SDK>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$sdkSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public SDK decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new SDK(decoder.decodeString(), decoder.decodeString(), g.d(decoder), g.d(decoder), g.d(decoder), g.d(decoder), g.d(decoder));
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull SDK value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeString(value.getVersion());
                        encoder.encodeString(value.getPlatform());
                        g.j(encoder, value.getDistribution());
                        g.j(encoder, value.getDistributionVersion());
                        g.j(encoder, value.getProgrammingLanguage());
                        g.j(encoder, value.getAuthorName());
                        g.j(encoder, value.getAuthorEmail());
                    }
                };
            }
        });
        appReleaseSerializer = LazyKt.lazy(new Function0<DefaultSerializers$appReleaseSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$appReleaseSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$appReleaseSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m49invoke() {
                return new l<AppRelease>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$appReleaseSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public AppRelease decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new AppRelease(decoder.decodeString(), decoder.decodeString(), decoder.decodeLong(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeBoolean(), decoder.decodeBoolean(), decoder.decodeBoolean(), g.d(decoder), g.d(decoder));
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull AppRelease value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeString(value.getType());
                        encoder.encodeString(value.getIdentifier());
                        encoder.encodeLong(value.getVersionCode());
                        encoder.encodeString(value.getVersionName());
                        encoder.encodeString(value.getTargetSdkVersion());
                        encoder.encodeString(value.getMinSdkVersion());
                        encoder.encodeBoolean(value.getDebug());
                        encoder.encodeBoolean(value.getInheritStyle());
                        encoder.encodeBoolean(value.getOverrideStyle());
                        g.j(encoder, value.getAppStore());
                        g.j(encoder, value.getCustomAppStoreURL());
                    }
                };
            }
        });
        configurationSerializer = LazyKt.lazy(new Function0<DefaultSerializers$configurationSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$configurationSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$configurationSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m50invoke() {
                return new l<SDKStatus>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$configurationSerializer$2.1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                    @Override // db.j
                    @NotNull
                    public SDKStatus decode(@NotNull d decoder) throws p {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        s sVar = (s) apptentive.com.android.core.l.a.b().get(a.class);
                        if (sVar == null) {
                            throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                        }
                        Object obj = sVar.get();
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
                        }
                        String strC = a.C0013a.c((a) obj, "com.apptentive.sdk.coreinfo", "sdk_version", null, 4, null);
                        return StringUtilsKt.isVersionLessThan610(strC.length() != 0 ? strC : null) ? new SDKStatus(decoder.decodeDouble(), DefaultSerializers.INSTANCE.getMessageCenterConfigurationSerializer().decode(decoder), 0.0d, false, null, 28, null) : new SDKStatus(decoder.decodeDouble(), DefaultSerializers.INSTANCE.getMessageCenterConfigurationSerializer().decode(decoder), decoder.decodeDouble(), decoder.decodeBoolean(), g.c(decoder));
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull SDKStatus value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeDouble(value.getExpiry());
                        DefaultSerializers.INSTANCE.getMessageCenterConfigurationSerializer().encode(encoder, value.getMessageCenter());
                        encoder.encodeDouble(value.getLastUpdate());
                        encoder.encodeBoolean(value.getMetricsEnabled());
                        g.i(encoder, value.getHibernateUntil());
                    }
                };
            }
        });
        messageCenterConfigurationSerializer = LazyKt.lazy(new Function0<DefaultSerializers$messageCenterConfigurationSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$messageCenterConfigurationSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$messageCenterConfigurationSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m63invoke() {
                return new l<SDKStatus.MessageCenter>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$messageCenterConfigurationSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public SDKStatus.MessageCenter decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new SDKStatus.MessageCenter(decoder.decodeDouble(), decoder.decodeDouble());
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull SDKStatus.MessageCenter value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeDouble(value.getFgPoll());
                        encoder.encodeDouble(value.getBgPoll());
                    }
                };
            }
        });
        randomSamplingSerializer = LazyKt.lazy(new Function0<DefaultSerializers$randomSamplingSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$randomSamplingSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$randomSamplingSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m65invoke() {
                return new l<RandomSampling>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$randomSamplingSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public RandomSampling decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new RandomSampling(g.b(decoder, DefaultSerializers.INSTANCE.getInteractionIdSerializer(), e.a));
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull RandomSampling value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        g.h(encoder, value.getPercents(), DefaultSerializers.INSTANCE.getInteractionIdSerializer(), e.a);
                    }
                };
            }
        });
        engagementRecordSerializer = LazyKt.lazy(new Function0<DefaultSerializers$engagementRecordSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$engagementRecordSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$engagementRecordSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m59invoke() {
                return new l<EngagementRecord>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$engagementRecordSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public EngagementRecord decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        long jDecodeLong = decoder.decodeLong();
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        h versionCodeSerializer2 = defaultSerializers.getVersionCodeSerializer();
                        h hVar = h.a;
                        return new EngagementRecord(jDecodeLong, g.b(decoder, versionCodeSerializer2, hVar), g.b(decoder, defaultSerializers.getVersionNameSerializer(), hVar), defaultSerializers.getDateTimeSerializer().decode(decoder));
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull EngagementRecord value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeLong(value.getTotalInvokes());
                        Map<Long, Long> versionCodes = value.getVersionCodes();
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        h versionCodeSerializer2 = defaultSerializers.getVersionCodeSerializer();
                        h hVar = h.a;
                        g.h(encoder, versionCodes, versionCodeSerializer2, hVar);
                        g.h(encoder, value.getVersionNames(), defaultSerializers.getVersionNameSerializer(), hVar);
                        defaultSerializers.getDateTimeSerializer().encode(encoder, value.getLastInvoked());
                    }
                };
            }
        });
        eventSerializer = LazyKt.lazy(new Function0<DefaultSerializers$eventSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$eventSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$eventSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m60invoke() {
                return new l<Event>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$eventSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public Event decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return Event.INSTANCE.parse(decoder.decodeString());
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull Event value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeString(value.getFullName());
                    }
                };
            }
        });
        interactionResponseDataSerializer = LazyKt.lazy(new Function0<DefaultSerializers$interactionResponseDataSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseDataSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseDataSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m61invoke() {
                return new l<InteractionResponseData>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseDataSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public InteractionResponseData decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        return new InteractionResponseData(g.e(decoder, defaultSerializers.getInteractionResponseSerializer()), null, defaultSerializers.getEngagementRecordSerializer().decode(decoder), 2, null);
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull InteractionResponseData value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        Set<InteractionResponse> responses = value.getResponses();
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        g.k(encoder, responses, defaultSerializers.getInteractionResponseSerializer());
                        defaultSerializers.getEngagementRecordSerializer().encode(encoder, value.getRecord());
                    }
                };
            }
        });
        interactionResponseSerializer = LazyKt.lazy(new Function0<DefaultSerializers$interactionResponseSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m62invoke() {
                return new l<InteractionResponse>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseSerializer$2.1
                    private final String recoverResponse(String responseName) {
                        char cLast = StringsKt.last(responseName);
                        if (cLast == 'a') {
                            fb.d.b(fb.g.MIGRATION, "Decoding interaction response: " + responseName + ". Recovered as IdResponse");
                            String name = InteractionResponse.IdResponse.class.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "{\n                    Lo…va.name\n                }");
                            return name;
                        }
                        if (cLast == 'b') {
                            fb.d.b(fb.g.MIGRATION, "Decoding interaction response: " + responseName + ". Recovered as LongResponse");
                            String name2 = InteractionResponse.LongResponse.class.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "{\n                    Lo…va.name\n                }");
                            return name2;
                        }
                        if (cLast == 'd') {
                            fb.d.b(fb.g.MIGRATION, "Decoding interaction response: " + responseName + ". Recovered as StringResponse");
                            String name3 = InteractionResponse.StringResponse.class.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "{\n                    Lo…va.name\n                }");
                            return name3;
                        }
                        if (cLast != 'c') {
                            return "Unknown or Backup not needed";
                        }
                        fb.d.b(fb.g.MIGRATION, "Decoding interaction response: " + responseName + ". Recovered as OtherResponse");
                        String name4 = InteractionResponse.OtherResponse.class.getName();
                        Intrinsics.checkNotNullExpressionValue(name4, "{\n                    Lo…va.name\n                }");
                        return name4;
                    }

                    @Override // db.j
                    @NotNull
                    public InteractionResponse decode(@NotNull d decoder) throws Exception {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        String strDecodeString = decoder.decodeString();
                        String strRecoverResponse = recoverResponse(strDecodeString);
                        if (Intrinsics.areEqual(strDecodeString, InteractionResponse.IdResponse.class.getName()) || Intrinsics.areEqual(strRecoverResponse, InteractionResponse.IdResponse.class.getName())) {
                            return new InteractionResponse.IdResponse(decoder.decodeString());
                        }
                        if (Intrinsics.areEqual(strDecodeString, InteractionResponse.LongResponse.class.getName()) || Intrinsics.areEqual(strRecoverResponse, InteractionResponse.LongResponse.class.getName())) {
                            return new InteractionResponse.LongResponse(decoder.decodeLong());
                        }
                        if (Intrinsics.areEqual(strDecodeString, InteractionResponse.StringResponse.class.getName()) || Intrinsics.areEqual(strRecoverResponse, InteractionResponse.StringResponse.class.getName())) {
                            return new InteractionResponse.StringResponse(decoder.decodeString());
                        }
                        if (Intrinsics.areEqual(strDecodeString, InteractionResponse.OtherResponse.class.getName()) || Intrinsics.areEqual(strRecoverResponse, InteractionResponse.OtherResponse.class.getName())) {
                            return new InteractionResponse.OtherResponse(g.d(decoder), g.d(decoder));
                        }
                        throw new Exception("Unknown InteractionResponse type: " + strDecodeString);
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull InteractionResponse value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        String name = value.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "responseName");
                        encoder.encodeString(name);
                        if (Intrinsics.areEqual(name, InteractionResponse.IdResponse.class.getName())) {
                            encoder.encodeString(((InteractionResponse.IdResponse) value).getId());
                            return;
                        }
                        if (Intrinsics.areEqual(name, InteractionResponse.LongResponse.class.getName())) {
                            encoder.encodeLong(((InteractionResponse.LongResponse) value).getResponse());
                            return;
                        }
                        if (Intrinsics.areEqual(name, InteractionResponse.StringResponse.class.getName())) {
                            encoder.encodeString(((InteractionResponse.StringResponse) value).getResponse());
                        } else if (Intrinsics.areEqual(name, InteractionResponse.OtherResponse.class.getName())) {
                            InteractionResponse.OtherResponse otherResponse = (InteractionResponse.OtherResponse) value;
                            g.j(encoder, otherResponse.getId());
                            g.j(encoder, otherResponse.getResponse());
                        }
                    }
                };
            }
        });
        engagementDataSerializer = LazyKt.lazy(new Function0<DefaultSerializers$engagementDataSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$engagementDataSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$engagementDataSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m58invoke() {
                return new l<EngagementData>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$engagementDataSerializer$2.1
                    private final <Key> EngagementRecords<Key> decodeEngagementRecords(d decoder, j<? extends Key> keyDecoder) {
                        return new EngagementRecords<>(g.b(decoder, keyDecoder, DefaultSerializers.INSTANCE.getEngagementRecordSerializer()));
                    }

                    private final EngagementRecords<Event> decodeEventRecords(d decoder) {
                        return decodeEngagementRecords(decoder, DefaultSerializers.INSTANCE.getEventSerializer());
                    }

                    private final EngagementRecords<String> decodeInteractionRecords(d decoder) {
                        return decodeEngagementRecords(decoder, DefaultSerializers.INSTANCE.getInteractionIdSerializer());
                    }

                    private final Map<String, InteractionResponseData> decodeInteractionResponsesRecords(d decoder) {
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        return g.b(decoder, defaultSerializers.getInteractionIdSerializer(), defaultSerializers.getInteractionResponseDataSerializer());
                    }

                    private final VersionHistory decodeVersionHistory(d decoder) {
                        int iDecodeInt = decoder.decodeInt();
                        ArrayList arrayList = new ArrayList(iDecodeInt);
                        for (int i = 0; i < iDecodeInt; i++) {
                            arrayList.add(new VersionHistoryItem(decoder.decodeDouble(), decoder.decodeLong(), decoder.decodeString()));
                        }
                        return new VersionHistory(arrayList, null, 2, null);
                    }

                    private final <Key> void encodeEngagementRecords(f encoder, EngagementRecords<Key> obj, k<? super Key> keyEncoder) {
                        g.h(encoder, obj.getRecords(), keyEncoder, DefaultSerializers.INSTANCE.getEngagementRecordSerializer());
                    }

                    private final void encodeEventData(f encoder, EngagementRecords<Event> events) {
                        encodeEngagementRecords(encoder, events, DefaultSerializers.INSTANCE.getEventSerializer());
                    }

                    private final void encodeInteractionData(f encoder, EngagementRecords<String> interactions) {
                        encodeEngagementRecords(encoder, interactions, DefaultSerializers.INSTANCE.getInteractionIdSerializer());
                    }

                    private final void encodeInteractionResponsesData(f encoder, Map<String, InteractionResponseData> interactionResponses) {
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        g.h(encoder, interactionResponses, defaultSerializers.getInteractionIdSerializer(), defaultSerializers.getInteractionResponseDataSerializer());
                    }

                    private final void encodeVersionHistory(f encoder, VersionHistory versionHistory) {
                        List<VersionHistoryItem> items$apptentive_feedback_release = versionHistory.getItems$apptentive_feedback_release();
                        encoder.encodeInt(items$apptentive_feedback_release.size());
                        for (VersionHistoryItem versionHistoryItem : items$apptentive_feedback_release) {
                            encoder.encodeDouble(versionHistoryItem.getTimestamp());
                            encoder.encodeLong(versionHistoryItem.getVersionCode());
                            encoder.encodeString(versionHistoryItem.getVersionName());
                        }
                    }

                    @Override // db.j
                    @NotNull
                    public EngagementData decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        EngagementRecords<Event> engagementRecordsDecodeEventRecords = decodeEventRecords(decoder);
                        EngagementRecords<String> engagementRecordsDecodeInteractionRecords = decodeInteractionRecords(decoder);
                        try {
                            return new EngagementData(engagementRecordsDecodeEventRecords, engagementRecordsDecodeInteractionRecords, decodeInteractionResponsesRecords(decoder), decodeVersionHistory(decoder));
                        } catch (Exception e) {
                            fb.d.e(fb.g.MIGRATION, "Failed to decode InteractionResponses. Skipping.", e);
                            return new EngagementData(engagementRecordsDecodeEventRecords, engagementRecordsDecodeInteractionRecords, null, null, 12, null);
                        }
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull EngagementData value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encodeEventData(encoder, value.getEvents());
                        encodeInteractionData(encoder, value.getInteractions());
                        encodeInteractionResponsesData(encoder, value.getInteractionResponses());
                        encodeVersionHistory(encoder, value.getVersionHistory());
                    }
                };
            }
        });
        conversationSerializer = LazyKt.lazy(new Function0<DefaultSerializers$conversationSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$conversationSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m53invoke() {
                return new l<Conversation>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public Conversation decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        String strDecodeString = decoder.decodeString();
                        String strD = g.d(decoder);
                        String strD2 = g.d(decoder);
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        return new Conversation(strDecodeString, strD, strD2, defaultSerializers.getDeviceSerializer().decode(decoder), defaultSerializers.getPersonSerializer().decode(decoder), defaultSerializers.getSdkSerializer().decode(decoder), defaultSerializers.getAppReleaseSerializer().decode(decoder), defaultSerializers.getConfigurationSerializer().decode(decoder), defaultSerializers.getRandomSamplingSerializer().decode(decoder), defaultSerializers.getEngagementDataSerializer().decode(decoder), new EngagementManifest(null, null, null, 0.0d, null, 31, null));
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull Conversation value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeString(value.getLocalIdentifier());
                        g.j(encoder, value.getConversationToken());
                        g.j(encoder, value.getConversationId());
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        defaultSerializers.getDeviceSerializer().encode(encoder, value.getDevice());
                        defaultSerializers.getPersonSerializer().encode(encoder, value.getPerson());
                        defaultSerializers.getSdkSerializer().encode(encoder, value.getSdk());
                        defaultSerializers.getAppReleaseSerializer().encode(encoder, value.getAppRelease());
                        defaultSerializers.getConfigurationSerializer().encode(encoder, value.getSdkStatus());
                        defaultSerializers.getRandomSamplingSerializer().encode(encoder, value.getRandomSampling());
                        defaultSerializers.getEngagementDataSerializer().encode(encoder, value.getEngagementData());
                    }
                };
            }
        });
        conversationRosterSerializer = LazyKt.lazy(new Function0<DefaultSerializers$conversationRosterSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationRosterSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$conversationRosterSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m52invoke() {
                return new l<ConversationRoster>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationRosterSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public ConversationRoster decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        ConversationMetaData conversationMetaDataDecode = DefaultSerializers.INSTANCE.getConversationMetadataSerializer().decode(decoder);
                        if (Intrinsics.areEqual(conversationMetaDataDecode.getState(), ConversationState.Null.INSTANCE)) {
                            conversationMetaDataDecode = null;
                        }
                        int iDecodeInt = decoder.decodeInt();
                        ArrayList arrayList = new ArrayList(iDecodeInt);
                        for (int i = 0; i < iDecodeInt; i++) {
                            arrayList.add(DefaultSerializers.INSTANCE.getConversationMetadataSerializer().decode(decoder));
                        }
                        return new ConversationRoster(conversationMetaDataDecode, arrayList);
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull ConversationRoster value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        if (value.getActiveConversation() == null) {
                            DefaultSerializers.INSTANCE.getConversationMetadataSerializer().encode(encoder, new ConversationMetaData(ConversationState.Null.INSTANCE, ""));
                        } else {
                            ConversationMetaData activeConversation = value.getActiveConversation();
                            if (activeConversation != null) {
                                DefaultSerializers.INSTANCE.getConversationMetadataSerializer().encode(encoder, activeConversation);
                            }
                        }
                        List<ConversationMetaData> loggedOut = value.getLoggedOut();
                        encoder.encodeInt(loggedOut.size());
                        Iterator<ConversationMetaData> it = loggedOut.iterator();
                        while (it.hasNext()) {
                            DefaultSerializers.INSTANCE.getConversationMetadataSerializer().encode(encoder, it.next());
                        }
                    }
                };
            }
        });
        conversationMetadataSerializer = LazyKt.lazy(new Function0<DefaultSerializers$conversationMetadataSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationMetadataSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$conversationMetadataSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m51invoke() {
                return new l<ConversationMetaData>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationMetadataSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public ConversationMetaData decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new ConversationMetaData(DefaultSerializers.INSTANCE.getConversationStateSerializer().decode(decoder), decoder.decodeString());
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull ConversationMetaData value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        DefaultSerializers.INSTANCE.getConversationStateSerializer().encode(encoder, value.getState());
                        encoder.encodeString(value.getPath());
                    }
                };
            }
        });
        conversationStateSerializer = LazyKt.lazy(new Function0<DefaultSerializers$conversationStateSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationStateSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$conversationStateSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m54invoke() {
                return new l<ConversationState>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationStateSerializer$2.1
                    private final byte[] decodeByteArray(d decoder) {
                        int iDecodeInt = decoder.decodeInt();
                        byte[] bArr = new byte[iDecodeInt];
                        for (int i = 0; i < iDecodeInt; i++) {
                            bArr[i] = decoder.decodeByte();
                        }
                        return bArr;
                    }

                    private final void encodeByteArray(f encoder, byte[] value) {
                        encoder.encodeInt(value.length);
                        for (byte b : value) {
                            encoder.encodeByte(b);
                        }
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // db.j
                    @NotNull
                    public ConversationState decode(@NotNull d decoder) throws Exception {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        String strDecodeString = decoder.decodeString();
                        switch (strDecodeString.hashCode()) {
                            case -370242422:
                                if (strDecodeString.equals("AnonymousPending")) {
                                    return ConversationState.AnonymousPending.INSTANCE;
                                }
                                break;
                            case -91843507:
                                if (strDecodeString.equals("Anonymous")) {
                                    return ConversationState.Anonymous.INSTANCE;
                                }
                                break;
                            case 2439591:
                                if (strDecodeString.equals("Null")) {
                                    return ConversationState.Null.INSTANCE;
                                }
                                break;
                            case 219568716:
                                if (strDecodeString.equals("LoggedOut")) {
                                    return new ConversationState.LoggedOut(decoder.decodeString(), decoder.decodeString());
                                }
                                break;
                            case 965837104:
                                if (strDecodeString.equals("Undefined")) {
                                    return ConversationState.Undefined.INSTANCE;
                                }
                                break;
                            case 2085292647:
                                if (strDecodeString.equals(SDKEvent.LoggedIn.name)) {
                                    return new ConversationState.LoggedIn(decoder.decodeString(), decodeByteArray(decoder));
                                }
                                break;
                        }
                        throw new Exception("Unknown ConversationState type");
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull ConversationState value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        if (value instanceof ConversationState.Undefined) {
                            encoder.encodeString("Undefined");
                            return;
                        }
                        if (value instanceof ConversationState.AnonymousPending) {
                            encoder.encodeString("AnonymousPending");
                            return;
                        }
                        if (value instanceof ConversationState.Anonymous) {
                            encoder.encodeString("Anonymous");
                            return;
                        }
                        if (value instanceof ConversationState.LoggedIn) {
                            encoder.encodeString(SDKEvent.LoggedIn.name);
                            ConversationState.LoggedIn loggedIn = (ConversationState.LoggedIn) value;
                            encoder.encodeString(loggedIn.getSubject());
                            encodeByteArray(encoder, loggedIn.getEncryptionWrapperBytes());
                            return;
                        }
                        if (!(value instanceof ConversationState.LoggedOut)) {
                            if (value instanceof ConversationState.Null) {
                                encoder.encodeString("Null");
                            }
                        } else {
                            encoder.encodeString("LoggedOut");
                            ConversationState.LoggedOut loggedOut = (ConversationState.LoggedOut) value;
                            encoder.encodeString(loggedOut.getId());
                            encoder.encodeString(loggedOut.getSubject());
                        }
                    }
                };
            }
        });
    }

    private DefaultSerializers() {
    }

    @NotNull
    public final l<AppRelease> getAppReleaseSerializer() {
        return (l) appReleaseSerializer.getValue();
    }

    @NotNull
    public final l<SDKStatus> getConfigurationSerializer() {
        return (l) configurationSerializer.getValue();
    }

    @NotNull
    public final l<ConversationMetaData> getConversationMetadataSerializer() {
        return (l) conversationMetadataSerializer.getValue();
    }

    @NotNull
    public final l<ConversationRoster> getConversationRosterSerializer() {
        return (l) conversationRosterSerializer.getValue();
    }

    @NotNull
    public final l<Conversation> getConversationSerializer() {
        return (l) conversationSerializer.getValue();
    }

    @NotNull
    public final l<ConversationState> getConversationStateSerializer() {
        return (l) conversationStateSerializer.getValue();
    }

    @NotNull
    public final l<CustomData> getCustomDataSerializer() {
        return (l) customDataSerializer.getValue();
    }

    @NotNull
    public final l<DateTime> getDateTimeSerializer() {
        return (l) dateTimeSerializer.getValue();
    }

    @NotNull
    public final l<Device> getDeviceSerializer() {
        return (l) deviceSerializer.getValue();
    }

    @NotNull
    public final l<EngagementData> getEngagementDataSerializer() {
        return (l) engagementDataSerializer.getValue();
    }

    @NotNull
    public final l<EngagementRecord> getEngagementRecordSerializer() {
        return (l) engagementRecordSerializer.getValue();
    }

    @NotNull
    public final l<Event> getEventSerializer() {
        return (l) eventSerializer.getValue();
    }

    @NotNull
    public final i getInteractionIdSerializer() {
        return interactionIdSerializer;
    }

    @NotNull
    public final l<InteractionResponseData> getInteractionResponseDataSerializer() {
        return (l) interactionResponseDataSerializer.getValue();
    }

    @NotNull
    public final l<InteractionResponse> getInteractionResponseSerializer() {
        return (l) interactionResponseSerializer.getValue();
    }

    @NotNull
    public final l<SDKStatus.MessageCenter> getMessageCenterConfigurationSerializer() {
        return (l) messageCenterConfigurationSerializer.getValue();
    }

    @NotNull
    public final l<Person> getPersonSerializer() {
        return (l) personSerializer.getValue();
    }

    @NotNull
    public final l<RandomSampling> getRandomSamplingSerializer() {
        return (l) randomSamplingSerializer.getValue();
    }

    @NotNull
    public final l<SDK> getSdkSerializer() {
        return (l) sdkSerializer.getValue();
    }

    @NotNull
    public final h getVersionCodeSerializer() {
        return versionCodeSerializer;
    }

    @NotNull
    public final i getVersionNameSerializer() {
        return versionNameSerializer;
    }
}
