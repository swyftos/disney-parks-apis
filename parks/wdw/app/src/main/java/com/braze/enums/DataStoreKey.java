package com.braze.enums;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'GEOFENCES' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4¨\u00065"}, d2 = {"Lcom/braze/enums/DataStoreKey;", ResidentOffersDataFactory.EMPTY_STRING, "key", ResidentOffersDataFactory.EMPTY_STRING, "type", "Lcom/braze/enums/DataStoreValueType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/braze/enums/DataStoreValueType;)V", "getKey", "()Ljava/lang/String;", "getType", "()Lcom/braze/enums/DataStoreValueType;", "GEOFENCES", "REGISTERED_GEOFENCES", "GLOBAL_LAST_REQUEST", "GLOBAL_LAST_REPORT", "INDIVIDUAL_REELIGIBILITY_MAP", "FEATURE_FLAGS", "LAST_REFRESH_IN_SECONDS", "FEATURE_FLAGS_IMPRESSIONS_MAP", "CONTENT_CARDS", "DISMISSED_CARDS", "EXPIRED_CARDS", "TEST_CARDS", "LAST_CARD_UPDATED_AT", "LAST_FULL_CARD_SYNC_AT", "LAST_CARD_STORAGE_UPDATE_TIMESTAMP", "LAST_ACCESSED_SDK_VERSION", "TRIGGERED_ACTIONS", "TRIGGERED_ACTIONS_IMPRESSION_MAP", "BANNERS", "BANNERS_IMPRESSION_MAP", "MITE_KEY", "SDK_METADATA", "PUSH_MAX_LAST_UPDATE", "PUSH_MAX_CAMPAIGNS", "PUSH_DELIVERY_EVENTS", "SDK_AUTH", "SDK_ENABLEMENT", "PUSH_REGISTRATION_VERSION_CODE", "PUSH_REGISTRATION_PERSISTENT_DEVICE_ID", "PUSH_REGISTRATION_ID_KEY", "TEST_STRING_KEY", "TEST_STRING_KEY_2", "TEST_LONG_KEY", "TEST_INT_KEY", "TEST_INT_KEY_2", "TEST_DOUBLE_KEY", "TEST_FLOAT_KEY", "TEST_BOOLEAN_KEY", "TEST_BOOLEAN_KEY_2", "TEST_MAP_KEY", "TEST_LIST_KEY", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DataStoreKey {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DataStoreKey[] $VALUES;
    public static final DataStoreKey BANNERS;
    public static final DataStoreKey BANNERS_IMPRESSION_MAP;
    public static final DataStoreKey CONTENT_CARDS;
    public static final DataStoreKey DISMISSED_CARDS;
    public static final DataStoreKey EXPIRED_CARDS;
    public static final DataStoreKey FEATURE_FLAGS;
    public static final DataStoreKey FEATURE_FLAGS_IMPRESSIONS_MAP;
    public static final DataStoreKey GEOFENCES;
    public static final DataStoreKey GLOBAL_LAST_REPORT;
    public static final DataStoreKey GLOBAL_LAST_REQUEST;
    public static final DataStoreKey INDIVIDUAL_REELIGIBILITY_MAP;
    public static final DataStoreKey LAST_ACCESSED_SDK_VERSION;
    public static final DataStoreKey LAST_CARD_STORAGE_UPDATE_TIMESTAMP;
    public static final DataStoreKey LAST_CARD_UPDATED_AT;
    public static final DataStoreKey LAST_FULL_CARD_SYNC_AT;
    public static final DataStoreKey LAST_REFRESH_IN_SECONDS;
    public static final DataStoreKey MITE_KEY;
    public static final DataStoreKey PUSH_DELIVERY_EVENTS;
    public static final DataStoreKey PUSH_MAX_CAMPAIGNS;
    public static final DataStoreKey PUSH_MAX_LAST_UPDATE;
    public static final DataStoreKey PUSH_REGISTRATION_ID_KEY;
    public static final DataStoreKey PUSH_REGISTRATION_PERSISTENT_DEVICE_ID;
    public static final DataStoreKey PUSH_REGISTRATION_VERSION_CODE;
    public static final DataStoreKey REGISTERED_GEOFENCES;
    public static final DataStoreKey SDK_AUTH;
    public static final DataStoreKey SDK_ENABLEMENT;
    public static final DataStoreKey SDK_METADATA;
    public static final DataStoreKey TEST_BOOLEAN_KEY;
    public static final DataStoreKey TEST_BOOLEAN_KEY_2;
    public static final DataStoreKey TEST_CARDS;
    public static final DataStoreKey TEST_DOUBLE_KEY;
    public static final DataStoreKey TEST_FLOAT_KEY;
    public static final DataStoreKey TEST_INT_KEY;
    public static final DataStoreKey TEST_INT_KEY_2;
    public static final DataStoreKey TEST_LIST_KEY;
    public static final DataStoreKey TEST_LONG_KEY;
    public static final DataStoreKey TEST_MAP_KEY;
    public static final DataStoreKey TEST_STRING_KEY;
    public static final DataStoreKey TEST_STRING_KEY_2;
    public static final DataStoreKey TRIGGERED_ACTIONS;
    public static final DataStoreKey TRIGGERED_ACTIONS_IMPRESSION_MAP;
    private final String key;
    private final DataStoreValueType type;

    private static final /* synthetic */ DataStoreKey[] $values() {
        return new DataStoreKey[]{GEOFENCES, REGISTERED_GEOFENCES, GLOBAL_LAST_REQUEST, GLOBAL_LAST_REPORT, INDIVIDUAL_REELIGIBILITY_MAP, FEATURE_FLAGS, LAST_REFRESH_IN_SECONDS, FEATURE_FLAGS_IMPRESSIONS_MAP, CONTENT_CARDS, DISMISSED_CARDS, EXPIRED_CARDS, TEST_CARDS, LAST_CARD_UPDATED_AT, LAST_FULL_CARD_SYNC_AT, LAST_CARD_STORAGE_UPDATE_TIMESTAMP, LAST_ACCESSED_SDK_VERSION, TRIGGERED_ACTIONS, TRIGGERED_ACTIONS_IMPRESSION_MAP, BANNERS, BANNERS_IMPRESSION_MAP, MITE_KEY, SDK_METADATA, PUSH_MAX_LAST_UPDATE, PUSH_MAX_CAMPAIGNS, PUSH_DELIVERY_EVENTS, SDK_AUTH, SDK_ENABLEMENT, PUSH_REGISTRATION_VERSION_CODE, PUSH_REGISTRATION_PERSISTENT_DEVICE_ID, PUSH_REGISTRATION_ID_KEY, TEST_STRING_KEY, TEST_STRING_KEY_2, TEST_LONG_KEY, TEST_INT_KEY, TEST_INT_KEY_2, TEST_DOUBLE_KEY, TEST_FLOAT_KEY, TEST_BOOLEAN_KEY, TEST_BOOLEAN_KEY_2, TEST_MAP_KEY, TEST_LIST_KEY};
    }

    static {
        DataStoreValueType dataStoreValueType = DataStoreValueType.LIST;
        GEOFENCES = new DataStoreKey("GEOFENCES", 0, "geofences", dataStoreValueType);
        REGISTERED_GEOFENCES = new DataStoreKey("REGISTERED_GEOFENCES", 1, "registered_geofences", dataStoreValueType);
        DataStoreValueType dataStoreValueType2 = DataStoreValueType.LONG;
        GLOBAL_LAST_REQUEST = new DataStoreKey("GLOBAL_LAST_REQUEST", 2, "last_request_global", dataStoreValueType2);
        GLOBAL_LAST_REPORT = new DataStoreKey("GLOBAL_LAST_REPORT", 3, "last_report_global", dataStoreValueType2);
        DataStoreValueType dataStoreValueType3 = DataStoreValueType.MAP;
        INDIVIDUAL_REELIGIBILITY_MAP = new DataStoreKey("INDIVIDUAL_REELIGIBILITY_MAP", 4, "individual_reeligibility_map", dataStoreValueType3);
        FEATURE_FLAGS = new DataStoreKey("FEATURE_FLAGS", 5, "feature_flags", dataStoreValueType);
        LAST_REFRESH_IN_SECONDS = new DataStoreKey("LAST_REFRESH_IN_SECONDS", 6, "last_refresh", dataStoreValueType2);
        FEATURE_FLAGS_IMPRESSIONS_MAP = new DataStoreKey("FEATURE_FLAGS_IMPRESSIONS_MAP", 7, "ff_impressions_map", dataStoreValueType3);
        CONTENT_CARDS = new DataStoreKey("CONTENT_CARDS", 8, "content_cards", dataStoreValueType);
        DISMISSED_CARDS = new DataStoreKey("DISMISSED_CARDS", 9, "dismissed", dataStoreValueType);
        EXPIRED_CARDS = new DataStoreKey("EXPIRED_CARDS", 10, "expired", dataStoreValueType);
        TEST_CARDS = new DataStoreKey("TEST_CARDS", 11, "test", dataStoreValueType);
        LAST_CARD_UPDATED_AT = new DataStoreKey("LAST_CARD_UPDATED_AT", 12, "last_card_updated_at", dataStoreValueType2);
        LAST_FULL_CARD_SYNC_AT = new DataStoreKey("LAST_FULL_CARD_SYNC_AT", 13, "last_full_sync_at", dataStoreValueType2);
        LAST_CARD_STORAGE_UPDATE_TIMESTAMP = new DataStoreKey("LAST_CARD_STORAGE_UPDATE_TIMESTAMP", 14, "last_storage_update_timestamp", dataStoreValueType2);
        DataStoreValueType dataStoreValueType4 = DataStoreValueType.STRING;
        LAST_ACCESSED_SDK_VERSION = new DataStoreKey("LAST_ACCESSED_SDK_VERSION", 15, "last_accessed_sdk_version", dataStoreValueType4);
        TRIGGERED_ACTIONS = new DataStoreKey("TRIGGERED_ACTIONS", 16, "triggers", dataStoreValueType);
        TRIGGERED_ACTIONS_IMPRESSION_MAP = new DataStoreKey("TRIGGERED_ACTIONS_IMPRESSION_MAP", 17, "triggers_impression_map", dataStoreValueType3);
        BANNERS = new DataStoreKey("BANNERS", 18, "banners", dataStoreValueType);
        BANNERS_IMPRESSION_MAP = new DataStoreKey("BANNERS_IMPRESSION_MAP", 19, "banners_impression_map", dataStoreValueType3);
        MITE_KEY = new DataStoreKey("MITE_KEY", 20, "mite", dataStoreValueType4);
        SDK_METADATA = new DataStoreKey("SDK_METADATA", 21, "tags", dataStoreValueType);
        PUSH_MAX_LAST_UPDATE = new DataStoreKey("PUSH_MAX_LAST_UPDATE", 22, "lastUpdateTime", dataStoreValueType2);
        PUSH_MAX_CAMPAIGNS = new DataStoreKey("PUSH_MAX_CAMPAIGNS", 23, "push_max_campaigns", dataStoreValueType3);
        PUSH_DELIVERY_EVENTS = new DataStoreKey("PUSH_DELIVERY_EVENTS", 24, "push_delivery_events", dataStoreValueType3);
        SDK_AUTH = new DataStoreKey("SDK_AUTH", 25, "auth_signature", dataStoreValueType4);
        DataStoreValueType dataStoreValueType5 = DataStoreValueType.BOOLEAN;
        SDK_ENABLEMENT = new DataStoreKey("SDK_ENABLEMENT", 26, "appboy_sdk_disabled", dataStoreValueType5);
        DataStoreValueType dataStoreValueType6 = DataStoreValueType.INT;
        PUSH_REGISTRATION_VERSION_CODE = new DataStoreKey("PUSH_REGISTRATION_VERSION_CODE", 27, "version_code", dataStoreValueType6);
        PUSH_REGISTRATION_PERSISTENT_DEVICE_ID = new DataStoreKey("PUSH_REGISTRATION_PERSISTENT_DEVICE_ID", 28, "device_identifier", dataStoreValueType4);
        PUSH_REGISTRATION_ID_KEY = new DataStoreKey("PUSH_REGISTRATION_ID_KEY", 29, "registration_id", dataStoreValueType4);
        TEST_STRING_KEY = new DataStoreKey("TEST_STRING_KEY", 30, "string_key", dataStoreValueType4);
        TEST_STRING_KEY_2 = new DataStoreKey("TEST_STRING_KEY_2", 31, "string_key_2", dataStoreValueType4);
        TEST_LONG_KEY = new DataStoreKey("TEST_LONG_KEY", 32, "long_key", dataStoreValueType2);
        TEST_INT_KEY = new DataStoreKey("TEST_INT_KEY", 33, "int_key", dataStoreValueType6);
        TEST_INT_KEY_2 = new DataStoreKey("TEST_INT_KEY_2", 34, "int_key_2", dataStoreValueType6);
        TEST_DOUBLE_KEY = new DataStoreKey("TEST_DOUBLE_KEY", 35, "double_key", DataStoreValueType.DOUBLE);
        TEST_FLOAT_KEY = new DataStoreKey("TEST_FLOAT_KEY", 36, "float_key", DataStoreValueType.FLOAT);
        TEST_BOOLEAN_KEY = new DataStoreKey("TEST_BOOLEAN_KEY", 37, "boolean_key", dataStoreValueType5);
        TEST_BOOLEAN_KEY_2 = new DataStoreKey("TEST_BOOLEAN_KEY_2", 38, "boolean_key_2", dataStoreValueType5);
        TEST_MAP_KEY = new DataStoreKey("TEST_MAP_KEY", 39, "map_key", dataStoreValueType3);
        TEST_LIST_KEY = new DataStoreKey("TEST_LIST_KEY", 40, "list_key", dataStoreValueType);
        DataStoreKey[] dataStoreKeyArr$values = $values();
        $VALUES = dataStoreKeyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(dataStoreKeyArr$values);
    }

    private DataStoreKey(String str, int i, String str2, DataStoreValueType dataStoreValueType) {
        super(str, i);
        this.key = str2;
        this.type = dataStoreValueType;
    }

    public static EnumEntries<DataStoreKey> getEntries() {
        return $ENTRIES;
    }

    public static DataStoreKey valueOf(String str) {
        return (DataStoreKey) Enum.valueOf(DataStoreKey.class, str);
    }

    public static DataStoreKey[] values() {
        return (DataStoreKey[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }

    public final DataStoreValueType getType() {
        return this.type;
    }
}
