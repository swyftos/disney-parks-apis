package apptentive.com.android.feedback.conversation;

import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.criteria.DateTime;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponseData;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Configuration;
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
import apptentive.com.android.feedback.model.VersionHistory;
import apptentive.com.android.feedback.model.VersionHistoryItem;
import apptentive.com.android.feedback.platform.SDKEvent;
import apptentive.com.android.serialization.Decoder;
import apptentive.com.android.serialization.DoubleSerializer;
import apptentive.com.android.serialization.Encoder;
import apptentive.com.android.serialization.ExtensionsKt;
import apptentive.com.android.serialization.LongSerializer;
import apptentive.com.android.serialization.StringSerializer;
import apptentive.com.android.serialization.TypeDecoder;
import apptentive.com.android.serialization.TypeEncoder;
import apptentive.com.android.serialization.TypeSerializer;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DefaultSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\f\u0010\u0007R!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0010\u0010\u0007R!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\t\u001a\u0004\b\u0018\u0010\u0007R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\t\u001a\u0004\b\u001c\u0010\u0007R!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R!\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\t\u001a\u0004\b$\u0010\u0007R!\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\t\u001a\u0004\b(\u0010\u0007R!\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R!\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\t\u001a\u0004\b0\u0010\u0007R!\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\t\u001a\u0004\b4\u0010\u0007R\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R!\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\t\u001a\u0004\b<\u0010\u0007R!\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\t\u001a\u0004\b@\u0010\u0007R!\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\t\u001a\u0004\bD\u0010\u0007R!\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\t\u001a\u0004\bH\u0010\u0007R!\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\t\u001a\u0004\bL\u0010\u0007R!\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010\t\u001a\u0004\bP\u0010\u0007R\u0011\u0010R\u001a\u00020S¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0011\u0010V\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\bW\u00109¨\u0006X"}, d2 = {"Lapptentive/com/android/feedback/conversation/DefaultSerializers;", "", "()V", "appReleaseSerializer", "Lapptentive/com/android/serialization/TypeSerializer;", "Lapptentive/com/android/feedback/model/AppRelease;", "getAppReleaseSerializer", "()Lapptentive/com/android/serialization/TypeSerializer;", "appReleaseSerializer$delegate", "Lkotlin/Lazy;", "configurationSerializer", "Lapptentive/com/android/feedback/model/Configuration;", "getConfigurationSerializer", "configurationSerializer$delegate", "conversationMetadataSerializer", "Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "getConversationMetadataSerializer", "conversationMetadataSerializer$delegate", "conversationRosterSerializer", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "getConversationRosterSerializer", "conversationRosterSerializer$delegate", "conversationSerializer", "Lapptentive/com/android/feedback/model/Conversation;", "getConversationSerializer", "conversationSerializer$delegate", "conversationStateSerializer", "Lapptentive/com/android/feedback/conversation/ConversationState;", "getConversationStateSerializer", "conversationStateSerializer$delegate", "customDataSerializer", "Lapptentive/com/android/feedback/model/CustomData;", "getCustomDataSerializer", "customDataSerializer$delegate", "dateTimeSerializer", "Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "getDateTimeSerializer", "dateTimeSerializer$delegate", "deviceSerializer", "Lapptentive/com/android/feedback/model/Device;", "getDeviceSerializer", "deviceSerializer$delegate", "engagementDataSerializer", "Lapptentive/com/android/feedback/model/EngagementData;", "getEngagementDataSerializer", "engagementDataSerializer$delegate", "engagementRecordSerializer", "Lapptentive/com/android/feedback/model/EngagementRecord;", "getEngagementRecordSerializer", "engagementRecordSerializer$delegate", "eventSerializer", "Lapptentive/com/android/feedback/engagement/Event;", "getEventSerializer", "eventSerializer$delegate", "interactionIdSerializer", "Lapptentive/com/android/serialization/StringSerializer;", "getInteractionIdSerializer", "()Lapptentive/com/android/serialization/StringSerializer;", "interactionResponseDataSerializer", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponseData;", "getInteractionResponseDataSerializer", "interactionResponseDataSerializer$delegate", "interactionResponseSerializer", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "getInteractionResponseSerializer", "interactionResponseSerializer$delegate", "messageCenterConfigurationSerializer", "Lapptentive/com/android/feedback/model/Configuration$MessageCenter;", "getMessageCenterConfigurationSerializer", "messageCenterConfigurationSerializer$delegate", "personSerializer", "Lapptentive/com/android/feedback/model/Person;", "getPersonSerializer", "personSerializer$delegate", "randomSamplingSerializer", "Lapptentive/com/android/feedback/model/RandomSampling;", "getRandomSamplingSerializer", "randomSamplingSerializer$delegate", "sdkSerializer", "Lapptentive/com/android/feedback/model/SDK;", "getSdkSerializer", "sdkSerializer$delegate", "versionCodeSerializer", "Lapptentive/com/android/serialization/LongSerializer;", "getVersionCodeSerializer", "()Lapptentive/com/android/serialization/LongSerializer;", "versionNameSerializer", "getVersionNameSerializer", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultSerializers {

    /* JADX INFO: renamed from: appReleaseSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy appReleaseSerializer;

    /* JADX INFO: renamed from: configurationSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy configurationSerializer;

    /* JADX INFO: renamed from: conversationMetadataSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy conversationMetadataSerializer;

    /* JADX INFO: renamed from: conversationRosterSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy conversationRosterSerializer;

    /* JADX INFO: renamed from: conversationSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy conversationSerializer;

    /* JADX INFO: renamed from: conversationStateSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy conversationStateSerializer;

    /* JADX INFO: renamed from: customDataSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy customDataSerializer;

    /* JADX INFO: renamed from: dateTimeSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy dateTimeSerializer;

    /* JADX INFO: renamed from: deviceSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy deviceSerializer;

    /* JADX INFO: renamed from: engagementDataSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy engagementDataSerializer;

    /* JADX INFO: renamed from: engagementRecordSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy engagementRecordSerializer;

    /* JADX INFO: renamed from: eventSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy eventSerializer;
    private static final StringSerializer interactionIdSerializer;

    /* JADX INFO: renamed from: interactionResponseDataSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy interactionResponseDataSerializer;

    /* JADX INFO: renamed from: interactionResponseSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy interactionResponseSerializer;

    /* JADX INFO: renamed from: messageCenterConfigurationSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy messageCenterConfigurationSerializer;

    /* JADX INFO: renamed from: personSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy personSerializer;

    /* JADX INFO: renamed from: randomSamplingSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy randomSamplingSerializer;

    /* JADX INFO: renamed from: sdkSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy sdkSerializer;
    private static final StringSerializer versionNameSerializer;
    public static final DefaultSerializers INSTANCE = new DefaultSerializers();
    private static final LongSerializer versionCodeSerializer = LongSerializer.INSTANCE;

    private DefaultSerializers() {
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        versionNameSerializer = stringSerializer;
        interactionIdSerializer = stringSerializer;
        dateTimeSerializer = LazyKt.lazy(new Function0<DefaultSerializers$dateTimeSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$dateTimeSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$dateTimeSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m50invoke() {
                return new TypeSerializer<DateTime>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$dateTimeSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, DateTime value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeDouble(value.getSeconds());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public DateTime decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new DateTime(decoder.decodeDouble());
                    }
                };
            }
        });
        customDataSerializer = LazyKt.lazy(new Function0<DefaultSerializers$customDataSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$customDataSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$customDataSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m49invoke() {
                return new TypeSerializer<CustomData>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$customDataSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, CustomData value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        ExtensionsKt.encodeMap(encoder, value.getContent());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public CustomData decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new CustomData(ExtensionsKt.decodeMap(decoder));
                    }
                };
            }
        });
        deviceSerializer = LazyKt.lazy(new Function0<DefaultSerializers$deviceSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$deviceSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$deviceSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m51invoke() {
                return new TypeSerializer<Device>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$deviceSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, Device value) {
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
                        ExtensionsKt.encodeNullableString(encoder, value.getCarrier());
                        ExtensionsKt.encodeNullableString(encoder, value.getCurrentCarrier());
                        ExtensionsKt.encodeNullableString(encoder, value.getNetworkType());
                        ExtensionsKt.encodeNullableString(encoder, value.getBootloaderVersion());
                        ExtensionsKt.encodeNullableString(encoder, value.getRadioVersion());
                        encoder.encodeString(value.getLocaleCountryCode());
                        encoder.encodeString(value.getLocaleLanguageCode());
                        encoder.encodeString(value.getLocaleRaw());
                        encoder.encodeInt(value.getUtcOffset());
                        DefaultSerializers.INSTANCE.getCustomDataSerializer().encode(encoder, value.getCustomData());
                        encodeIntegrationConfigItem(encoder, value);
                    }

                    private final void encodeIntegrationConfigItem(Encoder encoder, Device value) {
                        encodeNullableIntegrationConfigItem(encoder, value.getIntegrationConfig().getApptentive());
                        encodeNullableIntegrationConfigItem(encoder, value.getIntegrationConfig().getAmazonAwsSns());
                        encodeNullableIntegrationConfigItem(encoder, value.getIntegrationConfig().getUrbanAirship());
                        encodeNullableIntegrationConfigItem(encoder, value.getIntegrationConfig().getParse());
                    }

                    private final void encodeNullableIntegrationConfigItem(Encoder encoder, IntegrationConfigItem obj) {
                        encoder.encodeBoolean(obj != null);
                        if (obj != null) {
                            encodeIntegrationConfigItem(encoder, obj);
                        }
                    }

                    private final void encodeIntegrationConfigItem(Encoder encoder, IntegrationConfigItem obj) {
                        ExtensionsKt.encodeMap(encoder, obj.getContents());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public Device decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new Device(decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeInt(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeInt(), DefaultSerializers.INSTANCE.getCustomDataSerializer().decode(decoder), decodeIntegrationConfig(decoder));
                    }

                    private final IntegrationConfig decodeIntegrationConfig(Decoder decoder) {
                        return new IntegrationConfig(decodeNullableIntegrationConfigItem(decoder), decodeNullableIntegrationConfigItem(decoder), decodeNullableIntegrationConfigItem(decoder), decodeNullableIntegrationConfigItem(decoder));
                    }

                    private final IntegrationConfigItem decodeNullableIntegrationConfigItem(Decoder decoder) {
                        if (decoder.decodeBoolean()) {
                            return decodeIntegrationConfigItem(decoder);
                        }
                        return null;
                    }

                    private final IntegrationConfigItem decodeIntegrationConfigItem(Decoder decoder) {
                        return new IntegrationConfigItem(ExtensionsKt.decodeMap(decoder));
                    }
                };
            }
        });
        personSerializer = LazyKt.lazy(new Function0<DefaultSerializers$personSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$personSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$personSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m58invoke() {
                return new TypeSerializer<Person>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$personSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, Person value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        ExtensionsKt.encodeNullableString(encoder, value.getId());
                        ExtensionsKt.encodeNullableString(encoder, value.getEmail());
                        ExtensionsKt.encodeNullableString(encoder, value.getName());
                        ExtensionsKt.encodeNullableString(encoder, value.getMParticleId());
                        DefaultSerializers.INSTANCE.getCustomDataSerializer().encode(encoder, value.getCustomData());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public Person decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new Person(ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), DefaultSerializers.INSTANCE.getCustomDataSerializer().decode(decoder));
                    }
                };
            }
        });
        sdkSerializer = LazyKt.lazy(new Function0<DefaultSerializers$sdkSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$sdkSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$sdkSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m60invoke() {
                return new TypeSerializer<SDK>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$sdkSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, SDK value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeString(value.getVersion());
                        encoder.encodeString(value.getPlatform());
                        ExtensionsKt.encodeNullableString(encoder, value.getDistribution());
                        ExtensionsKt.encodeNullableString(encoder, value.getDistributionVersion());
                        ExtensionsKt.encodeNullableString(encoder, value.getProgrammingLanguage());
                        ExtensionsKt.encodeNullableString(encoder, value.getAuthorName());
                        ExtensionsKt.encodeNullableString(encoder, value.getAuthorEmail());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public SDK decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new SDK(decoder.decodeString(), decoder.decodeString(), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder));
                    }
                };
            }
        });
        appReleaseSerializer = LazyKt.lazy(new Function0<DefaultSerializers$appReleaseSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$appReleaseSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$appReleaseSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m43invoke() {
                return new TypeSerializer<AppRelease>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$appReleaseSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, AppRelease value) {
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
                        ExtensionsKt.encodeNullableString(encoder, value.getAppStore());
                        ExtensionsKt.encodeNullableString(encoder, value.getCustomAppStoreURL());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public AppRelease decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new AppRelease(decoder.decodeString(), decoder.decodeString(), decoder.decodeLong(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString(), decoder.decodeBoolean(), decoder.decodeBoolean(), decoder.decodeBoolean(), ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder));
                    }
                };
            }
        });
        configurationSerializer = LazyKt.lazy(new Function0<DefaultSerializers$configurationSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$configurationSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$configurationSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m44invoke() {
                return new TypeSerializer<Configuration>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$configurationSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, Configuration value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeDouble(value.getExpiry());
                        DefaultSerializers.INSTANCE.getMessageCenterConfigurationSerializer().encode(encoder, value.getMessageCenter());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public Configuration decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new Configuration(decoder.decodeDouble(), DefaultSerializers.INSTANCE.getMessageCenterConfigurationSerializer().decode(decoder));
                    }
                };
            }
        });
        messageCenterConfigurationSerializer = LazyKt.lazy(new Function0<DefaultSerializers$messageCenterConfigurationSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$messageCenterConfigurationSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$messageCenterConfigurationSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m57invoke() {
                return new TypeSerializer<Configuration.MessageCenter>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$messageCenterConfigurationSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, Configuration.MessageCenter value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeDouble(value.getFgPoll());
                        encoder.encodeDouble(value.getBgPoll());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public Configuration.MessageCenter decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new Configuration.MessageCenter(decoder.decodeDouble(), decoder.decodeDouble());
                    }
                };
            }
        });
        randomSamplingSerializer = LazyKt.lazy(new Function0<DefaultSerializers$randomSamplingSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$randomSamplingSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$randomSamplingSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m59invoke() {
                return new TypeSerializer<RandomSampling>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$randomSamplingSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, RandomSampling value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        ExtensionsKt.encodeMap(encoder, value.getPercents(), DefaultSerializers.INSTANCE.getInteractionIdSerializer(), DoubleSerializer.INSTANCE);
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public RandomSampling decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new RandomSampling(ExtensionsKt.decodeMap(decoder, DefaultSerializers.INSTANCE.getInteractionIdSerializer(), DoubleSerializer.INSTANCE));
                    }
                };
            }
        });
        engagementRecordSerializer = LazyKt.lazy(new Function0<DefaultSerializers$engagementRecordSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$engagementRecordSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$engagementRecordSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m53invoke() {
                return new TypeSerializer<EngagementRecord>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$engagementRecordSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, EngagementRecord value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeLong(value.getTotalInvokes());
                        Map<Long, Long> versionCodes = value.getVersionCodes();
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        LongSerializer versionCodeSerializer2 = defaultSerializers.getVersionCodeSerializer();
                        LongSerializer longSerializer = LongSerializer.INSTANCE;
                        ExtensionsKt.encodeMap(encoder, versionCodes, versionCodeSerializer2, longSerializer);
                        ExtensionsKt.encodeMap(encoder, value.getVersionNames(), defaultSerializers.getVersionNameSerializer(), longSerializer);
                        defaultSerializers.getDateTimeSerializer().encode(encoder, value.getLastInvoked());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public EngagementRecord decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        long jDecodeLong = decoder.decodeLong();
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        LongSerializer versionCodeSerializer2 = defaultSerializers.getVersionCodeSerializer();
                        LongSerializer longSerializer = LongSerializer.INSTANCE;
                        return new EngagementRecord(jDecodeLong, ExtensionsKt.decodeMap(decoder, versionCodeSerializer2, longSerializer), ExtensionsKt.decodeMap(decoder, defaultSerializers.getVersionNameSerializer(), longSerializer), defaultSerializers.getDateTimeSerializer().decode(decoder));
                    }
                };
            }
        });
        eventSerializer = LazyKt.lazy(new Function0<DefaultSerializers$eventSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$eventSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$eventSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m54invoke() {
                return new TypeSerializer<Event>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$eventSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, Event value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeString(value.getFullName());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public Event decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return Event.INSTANCE.parse(decoder.decodeString());
                    }
                };
            }
        });
        interactionResponseDataSerializer = LazyKt.lazy(new Function0<DefaultSerializers$interactionResponseDataSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseDataSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseDataSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m55invoke() {
                return new TypeSerializer<InteractionResponseData>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseDataSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, InteractionResponseData value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        Set<InteractionResponse> responses = value.getResponses();
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        ExtensionsKt.encodeSet(encoder, responses, defaultSerializers.getInteractionResponseSerializer());
                        defaultSerializers.getEngagementRecordSerializer().encode(encoder, value.getRecord());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public InteractionResponseData decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        return new InteractionResponseData(ExtensionsKt.decodeSet(decoder, defaultSerializers.getInteractionResponseSerializer()), null, defaultSerializers.getEngagementRecordSerializer().decode(decoder), 2, null);
                    }
                };
            }
        });
        interactionResponseSerializer = LazyKt.lazy(new Function0<DefaultSerializers$interactionResponseSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m56invoke() {
                return new TypeSerializer<InteractionResponse>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$interactionResponseSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, InteractionResponse value) {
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
                            ExtensionsKt.encodeNullableString(encoder, otherResponse.getId());
                            ExtensionsKt.encodeNullableString(encoder, otherResponse.getResponse());
                        }
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public InteractionResponse decode(Decoder decoder) throws Exception {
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
                            return new InteractionResponse.OtherResponse(ExtensionsKt.decodeNullableString(decoder), ExtensionsKt.decodeNullableString(decoder));
                        }
                        throw new Exception("Unknown InteractionResponse type: " + strDecodeString);
                    }

                    private final String recoverResponse(String responseName) {
                        char cLast = StringsKt.last(responseName);
                        if (cLast == 'a') {
                            Log.d(LogTags.MIGRATION, "Decoding interaction response: " + responseName + ". Recovered as IdResponse");
                            String name = InteractionResponse.IdResponse.class.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "{\n                    Lo…va.name\n                }");
                            return name;
                        }
                        if (cLast == 'b') {
                            Log.d(LogTags.MIGRATION, "Decoding interaction response: " + responseName + ". Recovered as LongResponse");
                            String name2 = InteractionResponse.LongResponse.class.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "{\n                    Lo…va.name\n                }");
                            return name2;
                        }
                        if (cLast == 'd') {
                            Log.d(LogTags.MIGRATION, "Decoding interaction response: " + responseName + ". Recovered as StringResponse");
                            String name3 = InteractionResponse.StringResponse.class.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "{\n                    Lo…va.name\n                }");
                            return name3;
                        }
                        if (cLast == 'c') {
                            Log.d(LogTags.MIGRATION, "Decoding interaction response: " + responseName + ". Recovered as OtherResponse");
                            String name4 = InteractionResponse.OtherResponse.class.getName();
                            Intrinsics.checkNotNullExpressionValue(name4, "{\n                    Lo…va.name\n                }");
                            return name4;
                        }
                        return "Unknown or Backup not needed";
                    }
                };
            }
        });
        engagementDataSerializer = LazyKt.lazy(new Function0<DefaultSerializers$engagementDataSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$engagementDataSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$engagementDataSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m52invoke() {
                return new TypeSerializer<EngagementData>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$engagementDataSerializer$2.1
                    private final VersionHistory decodeVersionHistory(Decoder decoder) {
                        int iDecodeInt = decoder.decodeInt();
                        ArrayList arrayList = new ArrayList(iDecodeInt);
                        for (int i = 0; i < iDecodeInt; i++) {
                            arrayList.add(new VersionHistoryItem(decoder.decodeDouble(), decoder.decodeLong(), decoder.decodeString()));
                        }
                        return new VersionHistory(arrayList, null, 2, null);
                    }

                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, EngagementData value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encodeEventData(encoder, value.getEvents());
                        encodeInteractionData(encoder, value.getInteractions());
                        encodeInteractionResponsesData(encoder, value.getInteractionResponses());
                        encodeVersionHistory(encoder, value.getVersionHistory());
                    }

                    private final void encodeEventData(Encoder encoder, EngagementRecords<Event> events) {
                        encodeEngagementRecords(encoder, events, DefaultSerializers.INSTANCE.getEventSerializer());
                    }

                    private final void encodeInteractionData(Encoder encoder, EngagementRecords<String> interactions) {
                        encodeEngagementRecords(encoder, interactions, DefaultSerializers.INSTANCE.getInteractionIdSerializer());
                    }

                    private final void encodeInteractionResponsesData(Encoder encoder, Map<String, InteractionResponseData> interactionResponses) {
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        ExtensionsKt.encodeMap(encoder, interactionResponses, defaultSerializers.getInteractionIdSerializer(), defaultSerializers.getInteractionResponseDataSerializer());
                    }

                    private final <Key> void encodeEngagementRecords(Encoder encoder, EngagementRecords<Key> obj, TypeEncoder<? super Key> keyEncoder) {
                        ExtensionsKt.encodeMap(encoder, obj.getRecords(), keyEncoder, DefaultSerializers.INSTANCE.getEngagementRecordSerializer());
                    }

                    private final void encodeVersionHistory(Encoder encoder, VersionHistory versionHistory) {
                        List<VersionHistoryItem> items$apptentive_feedback_release = versionHistory.getItems$apptentive_feedback_release();
                        encoder.encodeInt(items$apptentive_feedback_release.size());
                        for (VersionHistoryItem versionHistoryItem : items$apptentive_feedback_release) {
                            encoder.encodeDouble(versionHistoryItem.getTimestamp());
                            encoder.encodeLong(versionHistoryItem.getVersionCode());
                            encoder.encodeString(versionHistoryItem.getVersionName());
                        }
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public EngagementData decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        EngagementRecords<Event> engagementRecordsDecodeEventRecords = decodeEventRecords(decoder);
                        EngagementRecords<String> engagementRecordsDecodeInteractionRecords = decodeInteractionRecords(decoder);
                        try {
                            return new EngagementData(engagementRecordsDecodeEventRecords, engagementRecordsDecodeInteractionRecords, decodeInteractionResponsesRecords(decoder), decodeVersionHistory(decoder));
                        } catch (Exception e) {
                            Log.e(LogTags.MIGRATION, "Failed to decode InteractionResponses. Skipping.", e);
                            return new EngagementData(engagementRecordsDecodeEventRecords, engagementRecordsDecodeInteractionRecords, null, null, 12, null);
                        }
                    }

                    private final EngagementRecords<Event> decodeEventRecords(Decoder decoder) {
                        return decodeEngagementRecords(decoder, DefaultSerializers.INSTANCE.getEventSerializer());
                    }

                    private final EngagementRecords<String> decodeInteractionRecords(Decoder decoder) {
                        return decodeEngagementRecords(decoder, DefaultSerializers.INSTANCE.getInteractionIdSerializer());
                    }

                    private final Map<String, InteractionResponseData> decodeInteractionResponsesRecords(Decoder decoder) {
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        return ExtensionsKt.decodeMap(decoder, defaultSerializers.getInteractionIdSerializer(), defaultSerializers.getInteractionResponseDataSerializer());
                    }

                    private final <Key> EngagementRecords<Key> decodeEngagementRecords(Decoder decoder, TypeDecoder<? extends Key> keyDecoder) {
                        return new EngagementRecords<>(ExtensionsKt.decodeMap(decoder, keyDecoder, DefaultSerializers.INSTANCE.getEngagementRecordSerializer()));
                    }
                };
            }
        });
        conversationSerializer = LazyKt.lazy(new Function0<DefaultSerializers$conversationSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$conversationSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m47invoke() {
                return new TypeSerializer<Conversation>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, Conversation value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeString(value.getLocalIdentifier());
                        ExtensionsKt.encodeNullableString(encoder, value.getConversationToken());
                        ExtensionsKt.encodeNullableString(encoder, value.getConversationId());
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        defaultSerializers.getDeviceSerializer().encode(encoder, value.getDevice());
                        defaultSerializers.getPersonSerializer().encode(encoder, value.getPerson());
                        defaultSerializers.getSdkSerializer().encode(encoder, value.getSdk());
                        defaultSerializers.getAppReleaseSerializer().encode(encoder, value.getAppRelease());
                        defaultSerializers.getConfigurationSerializer().encode(encoder, value.getConfiguration());
                        defaultSerializers.getRandomSamplingSerializer().encode(encoder, value.getRandomSampling());
                        defaultSerializers.getEngagementDataSerializer().encode(encoder, value.getEngagementData());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public Conversation decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        String strDecodeString = decoder.decodeString();
                        String strDecodeNullableString = ExtensionsKt.decodeNullableString(decoder);
                        String strDecodeNullableString2 = ExtensionsKt.decodeNullableString(decoder);
                        DefaultSerializers defaultSerializers = DefaultSerializers.INSTANCE;
                        return new Conversation(strDecodeString, strDecodeNullableString, strDecodeNullableString2, defaultSerializers.getDeviceSerializer().decode(decoder), defaultSerializers.getPersonSerializer().decode(decoder), defaultSerializers.getSdkSerializer().decode(decoder), defaultSerializers.getAppReleaseSerializer().decode(decoder), defaultSerializers.getConfigurationSerializer().decode(decoder), defaultSerializers.getRandomSamplingSerializer().decode(decoder), defaultSerializers.getEngagementDataSerializer().decode(decoder), new EngagementManifest(null, null, 0.0d, null, 15, null));
                    }
                };
            }
        });
        conversationRosterSerializer = LazyKt.lazy(new Function0<DefaultSerializers$conversationRosterSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationRosterSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$conversationRosterSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m46invoke() {
                return new TypeSerializer<ConversationRoster>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationRosterSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, ConversationRoster value) {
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

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public ConversationRoster decode(Decoder decoder) {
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
                };
            }
        });
        conversationMetadataSerializer = LazyKt.lazy(new Function0<DefaultSerializers$conversationMetadataSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationMetadataSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$conversationMetadataSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m45invoke() {
                return new TypeSerializer<ConversationMetaData>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationMetadataSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, ConversationMetaData value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        DefaultSerializers.INSTANCE.getConversationStateSerializer().encode(encoder, value.getState());
                        encoder.encodeString(value.getPath());
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public ConversationMetaData decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return new ConversationMetaData(DefaultSerializers.INSTANCE.getConversationStateSerializer().decode(decoder), decoder.decodeString());
                    }
                };
            }
        });
        conversationStateSerializer = LazyKt.lazy(new Function0<DefaultSerializers$conversationStateSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationStateSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.DefaultSerializers$conversationStateSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m48invoke() {
                return new TypeSerializer<ConversationState>() { // from class: apptentive.com.android.feedback.conversation.DefaultSerializers$conversationStateSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, ConversationState value) {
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
                        if (value instanceof ConversationState.LoggedOut) {
                            encoder.encodeString("LoggedOut");
                            ConversationState.LoggedOut loggedOut = (ConversationState.LoggedOut) value;
                            encoder.encodeString(loggedOut.getId());
                            encoder.encodeString(loggedOut.getSubject());
                            return;
                        }
                        if (value instanceof ConversationState.Null) {
                            encoder.encodeString("Null");
                        }
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public ConversationState decode(Decoder decoder) throws Exception {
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

                    private final void encodeByteArray(Encoder encoder, byte[] value) {
                        encoder.encodeInt(value.length);
                        for (byte b : value) {
                            encoder.encodeByte(b);
                        }
                    }

                    private final byte[] decodeByteArray(Decoder decoder) {
                        int iDecodeInt = decoder.decodeInt();
                        byte[] bArr = new byte[iDecodeInt];
                        for (int i = 0; i < iDecodeInt; i++) {
                            bArr[i] = decoder.decodeByte();
                        }
                        return bArr;
                    }
                };
            }
        });
    }

    public final LongSerializer getVersionCodeSerializer() {
        return versionCodeSerializer;
    }

    public final StringSerializer getVersionNameSerializer() {
        return versionNameSerializer;
    }

    public final StringSerializer getInteractionIdSerializer() {
        return interactionIdSerializer;
    }

    public final TypeSerializer<DateTime> getDateTimeSerializer() {
        return (TypeSerializer) dateTimeSerializer.getValue();
    }

    public final TypeSerializer<CustomData> getCustomDataSerializer() {
        return (TypeSerializer) customDataSerializer.getValue();
    }

    public final TypeSerializer<Device> getDeviceSerializer() {
        return (TypeSerializer) deviceSerializer.getValue();
    }

    public final TypeSerializer<Person> getPersonSerializer() {
        return (TypeSerializer) personSerializer.getValue();
    }

    public final TypeSerializer<SDK> getSdkSerializer() {
        return (TypeSerializer) sdkSerializer.getValue();
    }

    public final TypeSerializer<AppRelease> getAppReleaseSerializer() {
        return (TypeSerializer) appReleaseSerializer.getValue();
    }

    public final TypeSerializer<Configuration> getConfigurationSerializer() {
        return (TypeSerializer) configurationSerializer.getValue();
    }

    public final TypeSerializer<Configuration.MessageCenter> getMessageCenterConfigurationSerializer() {
        return (TypeSerializer) messageCenterConfigurationSerializer.getValue();
    }

    public final TypeSerializer<RandomSampling> getRandomSamplingSerializer() {
        return (TypeSerializer) randomSamplingSerializer.getValue();
    }

    public final TypeSerializer<EngagementRecord> getEngagementRecordSerializer() {
        return (TypeSerializer) engagementRecordSerializer.getValue();
    }

    public final TypeSerializer<Event> getEventSerializer() {
        return (TypeSerializer) eventSerializer.getValue();
    }

    public final TypeSerializer<InteractionResponseData> getInteractionResponseDataSerializer() {
        return (TypeSerializer) interactionResponseDataSerializer.getValue();
    }

    public final TypeSerializer<InteractionResponse> getInteractionResponseSerializer() {
        return (TypeSerializer) interactionResponseSerializer.getValue();
    }

    public final TypeSerializer<EngagementData> getEngagementDataSerializer() {
        return (TypeSerializer) engagementDataSerializer.getValue();
    }

    public final TypeSerializer<Conversation> getConversationSerializer() {
        return (TypeSerializer) conversationSerializer.getValue();
    }

    public final TypeSerializer<ConversationRoster> getConversationRosterSerializer() {
        return (TypeSerializer) conversationRosterSerializer.getValue();
    }

    public final TypeSerializer<ConversationMetaData> getConversationMetadataSerializer() {
        return (TypeSerializer) conversationMetadataSerializer.getValue();
    }

    public final TypeSerializer<ConversationState> getConversationStateSerializer() {
        return (TypeSerializer) conversationStateSerializer.getValue();
    }
}
