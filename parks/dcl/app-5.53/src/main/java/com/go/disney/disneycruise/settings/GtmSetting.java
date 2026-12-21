package com.go.disney.disneycruise.settings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
enum GtmSetting {
    APP_MIN_SUPPORTED_VERSION("base.android.minSupportedVersion", "6000"),
    APP_MIN_SUPPORTED_VERSION_NAME("base.android.minSupportedVersionName", "3.0.0"),
    APP_PLAY_STORE_URL("base.googlePlayUrl", "https://play.google.com/store/apps/details?id=com.disney.cruise.sept_goo"),
    SHIP_NETWORK_REQUIRED("settings.ship.network.required", "true"),
    SHIP_NETWORK_SSID("settings.ship.network.ssid", "WLAN-TWDC|Globant-Mobile|Globant"),
    HTTP_REQUEST_CONNECTION_TIMEOUT("settings.request.timeout.connectMaxTime", "10000"),
    HTTP_REQUEST_RETRY_ATTEMPTS("settings.request.retry.maxAmount", "3"),
    HTTP_REQUEST_RETRY_DELAY("settings.request.retry.delayTime", "1000"),
    ANALYTICS_SEND_ENTRY_MAX_AMOUNT("settings.analytics.send.entryMaxAmount", "25"),
    ANALYTICS_SEND_FREQUENCY_TIME("settings.analytics.send.frequencyTime", "1800000"),
    BASE_URL("settings.url.megalodon.base", null),
    BASE_IMAGE_URL("settings.url.kraken.image.base", null),
    ENDPOINT_PATH_CONFIG("settings.context.megalodon.config", "/megalodon/v2/service/config"),
    STATIC_ENV_TOGGLE("settings.env.static.toggle", "false"),
    CHAT_USER_DOMAIN("settings.chat.user.domain", ""),
    CHAT_GROUP_DOMAIN("settings.chat.group.domain", ""),
    OPENFIRE_CHAT_DOMAIN("settings.openfire.chat.domain", ""),
    OPENFIRE_CHAT_PORT("settings.openfire.chat.port", "0"),
    GLOBAL_EAGLE_PUBLIC_KEY("settings.globalEagle.login.key", null),
    GLOBAL_EAGLE_SECRET_KEY("settings.globalEagle.login.secret", null),
    SKIP_ENDED_VOYAGE("settings.skipEndedVoyage", "false"),
    PUSH_NOTIFICATIONS_TOGGLE("feature.pushNotifications", "false"),
    PUSH_NOTIFICATIONS_MIN_VERSION("feature.pushNotifications.minVersion", ""),
    FORCE_AT_HOME_TOGGLE("settings.ship.network.forceAtHome", "false"),
    MAGIC_BAND_PLUS_TOGGLE("settings.magic.band.plus", "false"),
    GJE_TOGGLE("settings.guest.journey.dashboard", "false"),
    SYSTEM_DATE_OVERRIDE_TOGGLE("settings.ship.request.isSystemDateOverride", "false"),
    OVERRIDDEN_SYSTEM_DATE("settings.ship.request.overriddenSystemDate", ""),
    OVERRIDE_VIRTUAL_QUEUE_TOGGLE("overrideVirtualQueueToggle", "false"),
    OVERRIDE_FOLIO_DIGITAL_RECEIPTS_TOGGLE("overrideFolioDigitalReceiptsToggle", "false"),
    AVOID_SHOW_ONBOARD_NOTIFICATION("avoidShowOnboardNotification", "false"),
    OVERRIDE_MINOR_PERMISSION_TOGGLE("overrideMinorPermissionToggle", "false"),
    OVERRIDE_CONTEXTUAL_DASHBOARD_TOGGLE("overrideContextualDashboardToggle", "false"),
    PAST_VOYAGES_CONVERTER_TOGGLE("pastVoyagesConverterToggle", "false"),
    PAST_VOYAGES_CONVERTER_VALUES("pastVoyagesConverterValues", "{}"),
    DEBUG_UNITY("debugUnity", "false"),
    DEBUG_UNITY_QUEST("debugUnityQuest", "false"),
    UNITY_OVERRIDE_MORE_CHAT_ICON("overrideMoreChatIcon", "false"),
    CONNECTED_TO_SHIP_NETWORK("connected.to.ship.network", "false"),
    AUTHENTICATION_BASE_URL("settings.url.authentication.base", null),
    FAVORITE_BASE_URL("settings.url.favorite.base", null),
    GUEST_BASE_URL("settings.url.guest.base", null),
    MEGALODON_V1_BASE_URL("settings.url.megalodon.v1.base", null),
    SHIPBOARD_SVC_BASE_URL("settings.url.shipboardsvc.base", null),
    ASSEMBLY_SERVICE_BASE_URL("settings.context.assemblyService.baseUrl", null),
    PLAY_ASSEMBLY_SERVICE_BASE_URL("settings.context.playAssemblyService.baseUrl", null),
    ENDPOINT_PATH_REGISTER_DEVICE_IP("settings.context.assemblyService.registerDevice", null);

    public final String code;
    public final String defaultValue;

    GtmSetting(String str, String str2) {
        this.code = str;
        this.defaultValue = str2;
    }
}
