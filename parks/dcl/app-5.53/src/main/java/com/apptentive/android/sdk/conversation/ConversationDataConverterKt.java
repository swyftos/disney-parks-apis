package com.apptentive.android.sdk.conversation;

import apptentive.com.android.core.TimeSource;
import apptentive.com.android.encryption.EncryptionKeyKt;
import apptentive.com.android.feedback.conversation.ConversationMetaData;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.model.Configuration;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.EngagementData;
import apptentive.com.android.feedback.model.EngagementManifest;
import apptentive.com.android.feedback.model.EngagementRecord;
import apptentive.com.android.feedback.model.EngagementRecords;
import apptentive.com.android.feedback.model.RandomSampling;
import apptentive.com.android.feedback.model.SDK;
import apptentive.com.android.feedback.utils.EncryptionUtilsKt;
import apptentive.com.android.feedback.utils.RosterUtilsKt;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.UUIDUtils;
import com.apptentive.android.sdk.DateTime;
import com.apptentive.android.sdk.Version;
import com.apptentive.android.sdk.storage.AppRelease;
import com.apptentive.android.sdk.storage.CustomData;
import com.apptentive.android.sdk.storage.Device;
import com.apptentive.android.sdk.storage.EventData;
import com.apptentive.android.sdk.storage.EventRecord;
import com.apptentive.android.sdk.storage.IntegrationConfig;
import com.apptentive.android.sdk.storage.IntegrationConfigItem;
import com.apptentive.android.sdk.storage.Person;
import com.apptentive.android.sdk.storage.Sdk;
import com.apptentive.android.sdk.storage.VersionHistory;
import com.apptentive.android.sdk.storage.VersionHistoryItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ConversationDataConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u0007*\u00060\bj\u0002`\tH\u0000\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\fH\u0000\u001a \u0010\r\u001a\u00020\u000e*\u00060\u000fj\u0002`\u00102\u000e\u0010\u0011\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u0013H\u0000\u001a\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060\u0018j\u0002`\u00190\u0017H\u0000\u001a&\u0010\u001a\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u001b0\u0015*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060\u0018j\u0002`\u00190\u0017H\u0000\u001a\u0010\u0010\u001c\u001a\u00020\u001d*\u00060\u0018j\u0002`\u0019H\u0002\u001a\f\u0010\u001e\u001a\u00020\u001f*\u00020 H\u0002\u001a\u0010\u0010!\u001a\u00020\"*\u00060#j\u0002`$H\u0000\u001a\u0010\u0010!\u001a\u00020%*\u00060&j\u0002`'H\u0000\u001a\u0010\u0010!\u001a\u00020\u001f*\u00060(j\u0002`)H\u0002\u001a\u0010\u0010!\u001a\u00020**\u00060+j\u0002`,H\u0000\u001a\u0010\u0010!\u001a\u00020-*\u00060.j\u0002`/H\u0000\u001a\u0010\u0010!\u001a\u000200*\u000601j\u0002`2H\u0002\u001a\u0010\u0010!\u001a\u000203*\u000604j\u0002`5H\u0000\u001a\u0010\u0010!\u001a\u000206*\u000607j\u0002`8H\u0000\u001a\u0012\u0010!\u001a\u0004\u0018\u000109*\u00060:j\u0002`;H\u0002\u001a\u0010\u0010!\u001a\u00020<*\u00060\u0012j\u0002`\u0013H\u0000\u001a\u0010\u0010!\u001a\u00020=*\u00060>j\u0002`?H\u0002*\f\b\u0000\u0010@\"\u00020#2\u00020#*\f\b\u0000\u0010A\"\u00020\b2\u00020\b*\f\b\u0000\u0010B\"\u00020C2\u00020C*\f\b\u0000\u0010D\"\u00020&2\u00020&*\f\b\u0000\u0010E\"\u00020(2\u00020(*\f\b\u0000\u0010F\"\u00020+2\u00020+*\f\b\u0000\u0010G\"\u00020\u000f2\u00020\u000f*\f\b\u0000\u0010H\"\u00020\u00182\u00020\u0018*\f\b\u0000\u0010I\"\u00020.2\u00020.*\f\b\u0000\u0010J\"\u0002012\u000201*\f\b\u0000\u0010K\"\u0002042\u000204*\f\b\u0000\u0010L\"\u0002072\u000207*\f\b\u0000\u0010M\"\u00020:2\u00020:*\f\b\u0000\u0010N\"\u00020\u00122\u00020\u0012*\f\b\u0000\u0010O\"\u00020>2\u00020>¨\u0006P"}, d2 = {"transformCustomDataValues", "", "it", "", "", "Ljava/io/Serializable;", "toConversation", "Lapptentive/com/android/feedback/model/Conversation;", "Lcom/apptentive/android/sdk/conversation/ConversationData;", "Lcom/apptentive/android/sdk/conversation/LegacyConversationData;", "toConversationRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "Lcom/apptentive/android/sdk/conversation/LegacyConversationMetadata;", "toEngagementData", "Lapptentive/com/android/feedback/model/EngagementData;", "Lcom/apptentive/android/sdk/storage/EventData;", "Lcom/apptentive/android/sdk/conversation/LegacyEventData;", "versionHistory", "Lcom/apptentive/android/sdk/storage/VersionHistory;", "Lcom/apptentive/android/sdk/conversation/LegacyVersionHistory;", "toEngagementEventsRecords", "Lapptentive/com/android/feedback/model/EngagementRecords;", "Lapptentive/com/android/feedback/engagement/Event;", "", "Lcom/apptentive/android/sdk/storage/EventRecord;", "Lcom/apptentive/android/sdk/conversation/LegacyEventRecord;", "toEngagementInteractionsRecords", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "toEngagementRecord", "Lapptentive/com/android/feedback/model/EngagementRecord;", "toLatestDateTime", "Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "", "toLatestFormat", "Lapptentive/com/android/feedback/model/AppRelease;", "Lcom/apptentive/android/sdk/storage/AppRelease;", "Lcom/apptentive/android/sdk/conversation/LegacyAppRelease;", "Lapptentive/com/android/feedback/model/CustomData;", "Lcom/apptentive/android/sdk/storage/CustomData;", "Lcom/apptentive/android/sdk/conversation/LegacyCustomData;", "Lcom/apptentive/android/sdk/DateTime;", "Lcom/apptentive/android/sdk/conversation/LegacyDateTime;", "Lapptentive/com/android/feedback/model/Device;", "Lcom/apptentive/android/sdk/storage/Device;", "Lcom/apptentive/android/sdk/conversation/LegacyDevice;", "Lapptentive/com/android/feedback/model/IntegrationConfig;", "Lcom/apptentive/android/sdk/storage/IntegrationConfig;", "Lcom/apptentive/android/sdk/conversation/LegacyIntegrationConfig;", "Lapptentive/com/android/feedback/model/IntegrationConfigItem;", "Lcom/apptentive/android/sdk/storage/IntegrationConfigItem;", "Lcom/apptentive/android/sdk/conversation/LegacyIntegrationConfigItem;", "Lapptentive/com/android/feedback/model/Person;", "Lcom/apptentive/android/sdk/storage/Person;", "Lcom/apptentive/android/sdk/conversation/LegacyPerson;", "Lapptentive/com/android/feedback/model/SDK;", "Lcom/apptentive/android/sdk/storage/Sdk;", "Lcom/apptentive/android/sdk/conversation/LegacySdk;", "Lapptentive/com/android/feedback/engagement/criteria/Version;", "Lcom/apptentive/android/sdk/Version;", "Lcom/apptentive/android/sdk/conversation/LegacyVersion;", "Lapptentive/com/android/feedback/model/VersionHistory;", "Lapptentive/com/android/feedback/model/VersionHistoryItem;", "Lcom/apptentive/android/sdk/storage/VersionHistoryItem;", "Lcom/apptentive/android/sdk/conversation/LegacyVersionHistoryItem;", "LegacyAppRelease", "LegacyConversationData", "LegacyConversationState", "Lcom/apptentive/android/sdk/conversation/ConversationState;", "LegacyCustomData", "LegacyDateTime", "LegacyDevice", "LegacyEventData", "LegacyEventRecord", "LegacyIntegrationConfig", "LegacyIntegrationConfigItem", "LegacyPerson", "LegacySdk", "LegacyVersion", "LegacyVersionHistory", "LegacyVersionHistoryItem", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ConversationDataConverterKt {
    public static final Conversation toConversation(ConversationData conversationData) {
        Intrinsics.checkNotNullParameter(conversationData, "<this>");
        String localIdentifier = conversationData.getLocalIdentifier();
        Intrinsics.checkNotNullExpressionValue(localIdentifier, "localIdentifier");
        String conversationToken = conversationData.getConversationToken();
        String conversationId = conversationData.getConversationId();
        Device device = conversationData.getDevice();
        Intrinsics.checkNotNullExpressionValue(device, "device");
        apptentive.com.android.feedback.model.Device latestFormat = toLatestFormat(device);
        Person person = conversationData.getPerson();
        Intrinsics.checkNotNullExpressionValue(person, "person");
        apptentive.com.android.feedback.model.Person latestFormat2 = toLatestFormat(person);
        Sdk sdk = conversationData.getSdk();
        Intrinsics.checkNotNullExpressionValue(sdk, "sdk");
        SDK latestFormat3 = toLatestFormat(sdk);
        AppRelease appRelease = conversationData.getAppRelease();
        Intrinsics.checkNotNullExpressionValue(appRelease, "appRelease");
        apptentive.com.android.feedback.model.AppRelease latestFormat4 = toLatestFormat(appRelease);
        EventData eventData = conversationData.getEventData();
        Intrinsics.checkNotNullExpressionValue(eventData, "eventData");
        return new Conversation(localIdentifier, conversationToken, conversationId, latestFormat, latestFormat2, latestFormat3, latestFormat4, (Configuration) null, (RandomSampling) null, toEngagementData(eventData, conversationData.getVersionHistory()), (EngagementManifest) null, 1408, (DefaultConstructorMarker) null);
    }

    public static final apptentive.com.android.feedback.model.Device toLatestFormat(Device device) {
        Intrinsics.checkNotNullParameter(device, "<this>");
        String osName = device.getOsName();
        Intrinsics.checkNotNullExpressionValue(osName, "osName");
        String osVersion = device.getOsVersion();
        Intrinsics.checkNotNullExpressionValue(osVersion, "osVersion");
        String osBuild = device.getOsBuild();
        Intrinsics.checkNotNullExpressionValue(osBuild, "osBuild");
        int osApiLevel = device.getOsApiLevel();
        String manufacturer = device.getManufacturer();
        Intrinsics.checkNotNullExpressionValue(manufacturer, "manufacturer");
        String model = device.getModel();
        Intrinsics.checkNotNullExpressionValue(model, "model");
        String board = device.getBoard();
        Intrinsics.checkNotNullExpressionValue(board, "board");
        String product = device.getProduct();
        Intrinsics.checkNotNullExpressionValue(product, "product");
        String brand = device.getBrand();
        Intrinsics.checkNotNullExpressionValue(brand, "brand");
        String cpu = device.getCpu();
        Intrinsics.checkNotNullExpressionValue(cpu, "cpu");
        String device2 = device.getDevice();
        Intrinsics.checkNotNullExpressionValue(device2, "device");
        String uuid = device.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
        String buildType = device.getBuildType();
        Intrinsics.checkNotNullExpressionValue(buildType, "buildType");
        String buildId = device.getBuildId();
        Intrinsics.checkNotNullExpressionValue(buildId, "buildId");
        String carrier = device.getCarrier();
        String currentCarrier = device.getCurrentCarrier();
        String networkType = device.getNetworkType();
        String bootloaderVersion = device.getBootloaderVersion();
        String radioVersion = device.getRadioVersion();
        String localeCountryCode = device.getLocaleCountryCode();
        Intrinsics.checkNotNullExpressionValue(localeCountryCode, "localeCountryCode");
        String localeLanguageCode = device.getLocaleLanguageCode();
        Intrinsics.checkNotNullExpressionValue(localeLanguageCode, "localeLanguageCode");
        String localeRaw = device.getLocaleRaw();
        Intrinsics.checkNotNullExpressionValue(localeRaw, "localeRaw");
        Integer num = StringUtilsKt.parseInt(device.getUtcOffset());
        int iIntValue = num != null ? num.intValue() : 0;
        CustomData customData = device.getCustomData();
        Intrinsics.checkNotNullExpressionValue(customData, "customData");
        apptentive.com.android.feedback.model.CustomData latestFormat = toLatestFormat(customData);
        IntegrationConfig integrationConfig = device.getIntegrationConfig();
        Intrinsics.checkNotNullExpressionValue(integrationConfig, "integrationConfig");
        return new apptentive.com.android.feedback.model.Device(osName, osVersion, osBuild, osApiLevel, manufacturer, model, board, product, brand, cpu, device2, uuid, buildType, buildId, carrier, currentCarrier, networkType, bootloaderVersion, radioVersion, localeCountryCode, localeLanguageCode, localeRaw, iIntValue, latestFormat, toLatestFormat(integrationConfig));
    }

    public static final apptentive.com.android.feedback.model.Person toLatestFormat(Person person) {
        Intrinsics.checkNotNullParameter(person, "<this>");
        String id = person.getId();
        String email = person.getEmail();
        String name = person.getName();
        String mParticleId = person.getMParticleId();
        CustomData customData = person.getCustomData();
        Intrinsics.checkNotNullExpressionValue(customData, "customData");
        return new apptentive.com.android.feedback.model.Person(id, email, name, mParticleId, toLatestFormat(customData));
    }

    public static final SDK toLatestFormat(Sdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "<this>");
        String version = sdk.getVersion();
        Intrinsics.checkNotNullExpressionValue(version, Version.TYPE);
        String platform = sdk.getPlatform();
        Intrinsics.checkNotNullExpressionValue(platform, "platform");
        return new SDK(version, platform, sdk.getDistribution(), sdk.getDistributionVersion(), sdk.getProgrammingLanguage(), sdk.getAuthorName(), sdk.getAuthorEmail());
    }

    public static final apptentive.com.android.feedback.model.AppRelease toLatestFormat(AppRelease appRelease) {
        Intrinsics.checkNotNullParameter(appRelease, "<this>");
        String type = appRelease.getType();
        Intrinsics.checkNotNullExpressionValue(type, "type");
        String identifier = appRelease.getIdentifier();
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier");
        long versionCode = appRelease.getVersionCode();
        String versionName = appRelease.getVersionName();
        Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
        String targetSdkVersion = appRelease.getTargetSdkVersion();
        Intrinsics.checkNotNullExpressionValue(targetSdkVersion, "targetSdkVersion");
        return new apptentive.com.android.feedback.model.AppRelease(type, identifier, versionCode, versionName, targetSdkVersion, "0", appRelease.isDebug(), appRelease.isInheritStyle(), appRelease.isOverrideStyle(), appRelease.getAppStore(), (String) null, 1024, (DefaultConstructorMarker) null);
    }

    private static final Object transformCustomDataValues(Map.Entry<String, ? extends Serializable> entry) {
        Serializable value = entry.getValue();
        if (value instanceof DateTime) {
            return toLatestFormat((DateTime) value);
        }
        return value instanceof Version ? toLatestFormat((Version) value) : value;
    }

    private static final apptentive.com.android.feedback.engagement.criteria.DateTime toLatestFormat(DateTime dateTime) {
        return new apptentive.com.android.feedback.engagement.criteria.DateTime(dateTime.getDateTime());
    }

    private static final apptentive.com.android.feedback.engagement.criteria.DateTime toLatestDateTime(double d) {
        return new apptentive.com.android.feedback.engagement.criteria.DateTime(d);
    }

    private static final apptentive.com.android.feedback.engagement.criteria.Version toLatestFormat(Version version) {
        return apptentive.com.android.feedback.engagement.criteria.Version.Companion.parse(version.getVersion());
    }

    public static final apptentive.com.android.feedback.model.IntegrationConfig toLatestFormat(IntegrationConfig integrationConfig) {
        Intrinsics.checkNotNullParameter(integrationConfig, "<this>");
        IntegrationConfigItem apptentive2 = integrationConfig.getApptentive();
        apptentive.com.android.feedback.model.IntegrationConfigItem latestFormat = apptentive2 != null ? toLatestFormat(apptentive2) : null;
        IntegrationConfigItem amazonAwsSns = integrationConfig.getAmazonAwsSns();
        apptentive.com.android.feedback.model.IntegrationConfigItem latestFormat2 = amazonAwsSns != null ? toLatestFormat(amazonAwsSns) : null;
        IntegrationConfigItem urbanAirship = integrationConfig.getUrbanAirship();
        apptentive.com.android.feedback.model.IntegrationConfigItem latestFormat3 = urbanAirship != null ? toLatestFormat(urbanAirship) : null;
        IntegrationConfigItem parse = integrationConfig.getParse();
        return new apptentive.com.android.feedback.model.IntegrationConfig(latestFormat, latestFormat2, latestFormat3, parse != null ? toLatestFormat(parse) : null);
    }

    private static final apptentive.com.android.feedback.model.IntegrationConfigItem toLatestFormat(IntegrationConfigItem integrationConfigItem) {
        HashMap<String, String> contents = integrationConfigItem.getContents();
        Intrinsics.checkNotNullExpressionValue(contents, "this.contents");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(contents.size()));
        Iterator<T> it = contents.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), (String) entry.getValue());
        }
        return new apptentive.com.android.feedback.model.IntegrationConfigItem(linkedHashMap);
    }

    public static final EngagementData toEngagementData(EventData eventData, VersionHistory versionHistory) {
        apptentive.com.android.feedback.model.VersionHistory versionHistory2;
        Intrinsics.checkNotNullParameter(eventData, "<this>");
        Map<String, EventRecord> events = eventData.getEvents();
        Intrinsics.checkNotNullExpressionValue(events, "events");
        EngagementRecords<Event> engagementEventsRecords = toEngagementEventsRecords(events);
        Map<String, EventRecord> interactions = eventData.getInteractions();
        Intrinsics.checkNotNullExpressionValue(interactions, "interactions");
        EngagementRecords<String> engagementInteractionsRecords = toEngagementInteractionsRecords(interactions);
        if (versionHistory == null || (versionHistory2 = toLatestFormat(versionHistory)) == null) {
            versionHistory2 = new apptentive.com.android.feedback.model.VersionHistory((List) null, (TimeSource) null, 3, (DefaultConstructorMarker) null);
        }
        return new EngagementData(engagementEventsRecords, engagementInteractionsRecords, (Map) null, versionHistory2, 4, (DefaultConstructorMarker) null);
    }

    public static final ConversationRoster toConversationRoster(LegacyConversationMetadata legacyConversationMetadata) {
        Intrinsics.checkNotNullParameter(legacyConversationMetadata, "<this>");
        ConversationRoster conversationRoster = new ConversationRoster((ConversationMetaData) null, (List) null, 3, (DefaultConstructorMarker) null);
        for (LegacyConversationMetadataItem legacyConversationMetadataItem : legacyConversationMetadata.getItems()) {
            Log.v(LogTags.MIGRATION, "Migrating conversation metadata: " + legacyConversationMetadataItem);
            String userId = legacyConversationMetadataItem.getUserId();
            String conversationEncryptionKey = legacyConversationMetadataItem.getConversationEncryptionKey();
            String conversationId = legacyConversationMetadataItem.getConversationId();
            if (legacyConversationMetadataItem.getConversationState() == ConversationState.LOGGED_IN && RosterUtilsKt.isMarshmallowOrGreater() && userId != null) {
                if ((conversationEncryptionKey != null ? EncryptionKeyKt.getKeyFromHexString(conversationEncryptionKey) : null) != null) {
                    conversationRoster.setActiveConversation(new ConversationMetaData(new apptentive.com.android.feedback.conversation.ConversationState.LoggedIn(userId, EncryptionUtilsKt.toSecretKeyBytes(EncryptionKeyKt.getKeyFromHexString(conversationEncryptionKey), userId)), "conversations/" + UUIDUtils.generateUUID()));
                }
            }
            if (legacyConversationMetadataItem.getConversationState() == ConversationState.LOGGED_OUT && conversationId != null && userId != null) {
                apptentive.com.android.feedback.conversation.ConversationState.LoggedOut loggedOut = new apptentive.com.android.feedback.conversation.ConversationState.LoggedOut(conversationId, userId);
                String path = legacyConversationMetadataItem.getDataFile().getPath();
                Intrinsics.checkNotNullExpressionValue(path, "item.dataFile.path");
                conversationRoster.setLoggedOut(CollectionsKt.plus(conversationRoster.getLoggedOut(), new ConversationMetaData(loggedOut, path)));
            } else if (legacyConversationMetadataItem.getConversationState() == ConversationState.ANONYMOUS) {
                conversationRoster.setActiveConversation(new ConversationMetaData(apptentive.com.android.feedback.conversation.ConversationState.Anonymous.INSTANCE, "conversations/" + UUIDUtils.generateUUID()));
            }
        }
        return conversationRoster;
    }

    public static final EngagementRecords<Event> toEngagementEventsRecords(Map<String, ? extends EventRecord> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Set<Map.Entry<String, ? extends EventRecord>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(Event.Companion.parse((String) entry.getKey()), toEngagementRecord((EventRecord) entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return new EngagementRecords<>(MapsKt.toMutableMap(linkedHashMap));
    }

    private static final EngagementRecord toEngagementRecord(EventRecord eventRecord) {
        long total = eventRecord.getTotal();
        Map<Integer, Long> versionCodes = eventRecord.getVersionCodes();
        Intrinsics.checkNotNullExpressionValue(versionCodes, "versionCodes");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(versionCodes.size()));
        Iterator<T> it = versionCodes.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(Long.valueOf(((Number) entry.getKey()).intValue()), entry.getValue());
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        Map<String, Long> versionNames = eventRecord.getVersionNames();
        Intrinsics.checkNotNullExpressionValue(versionNames, "versionNames");
        return new EngagementRecord(total, mutableMap, versionNames, toLatestDateTime(eventRecord.getLast()));
    }

    public static final EngagementRecords<String> toEngagementInteractionsRecords(Map<String, ? extends EventRecord> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Set<Map.Entry<String, ? extends EventRecord>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getKey(), toEngagementRecord((EventRecord) entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return new EngagementRecords<>(MapsKt.toMutableMap(linkedHashMap));
    }

    public static final apptentive.com.android.feedback.model.VersionHistory toLatestFormat(VersionHistory versionHistory) {
        Intrinsics.checkNotNullParameter(versionHistory, "<this>");
        List<VersionHistoryItem> versionHistoryItems = versionHistory.getVersionHistoryItems();
        Intrinsics.checkNotNullExpressionValue(versionHistoryItems, "versionHistoryItems");
        List<VersionHistoryItem> list = versionHistoryItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (VersionHistoryItem versionHistoryItem : list) {
            Intrinsics.checkNotNullExpressionValue(versionHistoryItem, "it");
            arrayList.add(toLatestFormat(versionHistoryItem));
        }
        return new apptentive.com.android.feedback.model.VersionHistory(arrayList, (TimeSource) null, 2, (DefaultConstructorMarker) null);
    }

    private static final apptentive.com.android.feedback.model.VersionHistoryItem toLatestFormat(VersionHistoryItem versionHistoryItem) {
        double timestamp = versionHistoryItem.getTimestamp();
        long versionCode = versionHistoryItem.getVersionCode();
        String versionName = versionHistoryItem.getVersionName();
        Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
        return new apptentive.com.android.feedback.model.VersionHistoryItem(timestamp, versionCode, versionName);
    }

    public static final apptentive.com.android.feedback.model.CustomData toLatestFormat(CustomData customData) {
        Intrinsics.checkNotNullParameter(customData, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(customData.size()));
        Iterator<T> it = customData.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), transformCustomDataValues(entry));
        }
        return new apptentive.com.android.feedback.model.CustomData(linkedHashMap);
    }
}
