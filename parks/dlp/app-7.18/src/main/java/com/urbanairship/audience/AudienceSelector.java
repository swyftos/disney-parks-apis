package com.urbanairship.audience;

import androidx.annotation.RestrictTo;
import androidx.core.os.LocaleListCompat;
import androidx.core.util.ObjectsCompat;
import com.urbanairship.UALog;
import com.urbanairship.contacts.StableContactInfo;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonPredicate;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.json.ValueMatcher;
import com.urbanairship.json.matchers.ExactValueMatcher;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.util.UAStringUtil;
import com.urbanairship.util.VersionUtils;
import io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 N2\u00020\u0001:\u0003MNOB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020\u00112\u0006\u0010.\u001a\u00020/H\u0002J\u0016\u00101\u001a\u00020\u00112\u0006\u0010.\u001a\u00020/H\u0082@¢\u0006\u0002\u00102J\u0010\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020/H\u0002J\u0018\u00105\u001a\u00020\u00112\u0006\u0010.\u001a\u00020/2\u0006\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u00020\u00112\u0006\u00104\u001a\u00020/H\u0002J\u0016\u00109\u001a\u00020\u00112\u0006\u0010.\u001a\u00020/H\u0082@¢\u0006\u0002\u00102J\u0010\u0010:\u001a\u00020\u00112\u0006\u0010.\u001a\u00020/H\u0002J\u0016\u0010;\u001a\u00020\u00112\u0006\u0010.\u001a\u00020/H\u0082@¢\u0006\u0002\u00102J\u0010\u0010<\u001a\u00020\u00112\u0006\u0010.\u001a\u00020/H\u0002J\u0013\u0010=\u001a\u00020\u00112\b\u0010>\u001a\u0004\u0018\u00010?H\u0096\u0002J&\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u0002072\u0006\u0010.\u001a\u00020/2\u0006\u0010C\u001a\u00020DH\u0086@¢\u0006\u0002\u0010EJ\b\u0010F\u001a\u00020GH\u0016J\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00070I2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\b\u0010J\u001a\u00020KH\u0016J\b\u0010L\u001a\u00020\u0007H\u0016R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001a\u0010\u0013R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010!\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\"\u0010\u0013R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\tR\u0013\u0010+\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 ¨\u0006P"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector;", "Lcom/urbanairship/json/JsonSerializable;", "builder", "Lcom/urbanairship/audience/AudienceSelector$Builder;", "(Lcom/urbanairship/audience/AudienceSelector$Builder;)V", "deviceTypes", "", "", "getDeviceTypes$urbanairship_core_release", "()Ljava/util/List;", "hashSelector", "Lcom/urbanairship/audience/AudienceHashSelector;", "getHashSelector$urbanairship_core_release", "()Lcom/urbanairship/audience/AudienceHashSelector;", "languageTags", "getLanguageTags", "locationOptIn", "", "getLocationOptIn", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "missBehavior", "Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "getMissBehavior", "()Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "newUser", "getNewUser", "notificationsOptIn", "getNotificationsOptIn", "permissionsPredicate", "Lcom/urbanairship/json/JsonPredicate;", "getPermissionsPredicate", "()Lcom/urbanairship/json/JsonPredicate;", "requiresAnalytics", "getRequiresAnalytics", "tagSelector", "Lcom/urbanairship/audience/DeviceTagSelector;", "getTagSelector", "()Lcom/urbanairship/audience/DeviceTagSelector;", "setTagSelector", "(Lcom/urbanairship/audience/DeviceTagSelector;)V", "testDevices", "getTestDevices", "versionPredicate", "getVersionPredicate", "checkAnalytics", "infoProvider", "Lcom/urbanairship/audience/DeviceInfoProvider;", "checkDeviceType", "checkHash", "(Lcom/urbanairship/audience/DeviceInfoProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkLocale", "dataProvider", "checkNewUser", "cutOffDate", "", "checkNotificationOptInStatus", "checkPermissions", "checkTags", "checkTestDevice", "checkVersion", ExactValueMatcher.EQUALS_VALUE_KEY, "other", "", "evaluate", "Lcom/urbanairship/audience/AirshipDeviceAudienceResult;", "newEvaluationDate", "hashChecker", "Lcom/urbanairship/audience/HashChecker;", "(JLcom/urbanairship/audience/DeviceInfoProvider;Lcom/urbanairship/audience/HashChecker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hashCode", "", "sanitizedLanguageTags", "", "toJsonValue", "Lcom/urbanairship/json/JsonValue;", "toString", "Builder", "Companion", "MissBehavior", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nAudienceSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceSelector.kt\ncom/urbanairship/audience/AudienceSelector\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,664:1\n125#2:665\n152#2,3:666\n1603#3,9:669\n1855#3:678\n1856#3:680\n1612#3:681\n1#4:679\n*S KotlinDebug\n*F\n+ 1 AudienceSelector.kt\ncom/urbanairship/audience/AudienceSelector\n*L\n622#1:665\n622#1:666,3\n654#1:669,9\n654#1:678\n654#1:680\n654#1:681\n654#1:679\n*E\n"})
public final class AudienceSelector implements JsonSerializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final List deviceTypes;

    /* JADX INFO: renamed from: hashSelector, reason: from kotlin metadata and from toString */
    private final AudienceHashSelector audienceHash;
    private final List languageTags;
    private final Boolean locationOptIn;
    private final MissBehavior missBehavior;
    private final Boolean newUser;
    private final Boolean notificationsOptIn;
    private final JsonPredicate permissionsPredicate;
    private final Boolean requiresAnalytics;
    private DeviceTagSelector tagSelector;
    private final List testDevices;
    private final JsonPredicate versionPredicate;

    /* JADX INFO: renamed from: com.urbanairship.audience.AudienceSelector$checkHash$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AudienceSelector.this.checkHash(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.audience.AudienceSelector$checkPermissions$1, reason: invalid class name and case insensitive filesystem */
    static final class C05111 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05111(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AudienceSelector.this.checkPermissions(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.audience.AudienceSelector$checkTestDevice$1, reason: invalid class name and case insensitive filesystem */
    static final class C05121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05121(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AudienceSelector.this.checkTestDevice(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.audience.AudienceSelector$evaluate$1, reason: invalid class name and case insensitive filesystem */
    static final class C05131 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05131(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AudienceSelector.this.evaluate(0L, null, null, this);
        }
    }

    public /* synthetic */ AudienceSelector(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private AudienceSelector(Builder builder) {
        this.newUser = builder.getNewUser();
        this.notificationsOptIn = builder.getNotificationsOptIn();
        this.locationOptIn = builder.getLocationOptIn();
        this.requiresAnalytics = builder.getRequiresAnalytics();
        this.languageTags = builder.getLanguageTags$urbanairship_core_release();
        this.versionPredicate = builder.getVersionPredicate();
        this.testDevices = builder.getTestDevices$urbanairship_core_release();
        this.missBehavior = builder.getMissBehavior();
        this.permissionsPredicate = builder.getPermissionsPredicate();
        this.tagSelector = builder.getTagSelector();
        this.audienceHash = builder.getHashSelector();
        this.deviceTypes = builder.getDeviceTypes$urbanairship_core_release();
    }

    @Nullable
    public final Boolean getNewUser() {
        return this.newUser;
    }

    @Nullable
    public final Boolean getNotificationsOptIn() {
        return this.notificationsOptIn;
    }

    @Nullable
    public final Boolean getLocationOptIn() {
        return this.locationOptIn;
    }

    @Nullable
    public final Boolean getRequiresAnalytics() {
        return this.requiresAnalytics;
    }

    @Nullable
    public final JsonPredicate getVersionPredicate() {
        return this.versionPredicate;
    }

    @Nullable
    public final JsonPredicate getPermissionsPredicate() {
        return this.permissionsPredicate;
    }

    @NotNull
    public final MissBehavior getMissBehavior() {
        return this.missBehavior;
    }

    @Nullable
    public final DeviceTagSelector getTagSelector() {
        return this.tagSelector;
    }

    public final void setTagSelector(@Nullable DeviceTagSelector deviceTagSelector) {
        this.tagSelector = deviceTagSelector;
    }

    @NotNull
    public final List<String> getLanguageTags() {
        return this.languageTags;
    }

    @NotNull
    public final List<String> getTestDevices() {
        return this.testDevices;
    }

    @Nullable
    /* JADX INFO: renamed from: getHashSelector$urbanairship_core_release, reason: from getter */
    public final AudienceHashSelector getAudienceHash() {
        return this.audienceHash;
    }

    @Nullable
    public final List<String> getDeviceTypes$urbanairship_core_release() {
        return this.deviceTypes;
    }

    @Override // com.urbanairship.json.JsonSerializable
    @NotNull
    /* JADX INFO: renamed from: toJsonValue */
    public JsonValue getJsonValue() {
        JsonMap.Builder builderPut = JsonMap.newBuilder().putOpt("new_user", this.newUser).putOpt("notification_opt_in", this.notificationsOptIn).putOpt("location_opt_in", this.locationOptIn).putOpt("requires_analytics", this.requiresAnalytics).put("locale", this.languageTags.isEmpty() ? null : JsonValue.wrapOpt(this.languageTags)).put("test_devices", this.testDevices.isEmpty() ? null : JsonValue.wrapOpt(this.testDevices)).put("tags", this.tagSelector);
        AudienceHashSelector audienceHashSelector = this.audienceHash;
        JsonValue jsonValue = builderPut.put("hash", audienceHashSelector != null ? audienceHashSelector.getJsonValue() : null).put("app_version", this.versionPredicate).put("miss_behavior", this.missBehavior).put("permissions", this.permissionsPredicate).putOpt("device_types", this.deviceTypes).build().getJsonValue();
        Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
        return jsonValue;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector$Companion;", "", "()V", "APP_VERSION_KEY", "", "DEVICE_TYPES_KEY", "HASH_KEY", "LOCALE_KEY", "LOCATION_OPT_IN_KEY", "MISS_BEHAVIOR_KEY", "NEW_USER_KEY", "NOTIFICATION_OPT_IN_KEY", "PERMISSIONS_KEY", "REQUIRES_ANALYTICS_KEY", "TAGS_KEY", "TEST_DEVICES_KEY", "fromJson", "Lcom/urbanairship/audience/AudienceSelector;", "value", "Lcom/urbanairship/json/JsonValue;", "newBuilder", "Lcom/urbanairship/audience/AudienceSelector$Builder;", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAudienceSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceSelector.kt\ncom/urbanairship/audience/AudienceSelector$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,664:1\n1549#2:665\n1620#2,3:666\n*S KotlinDebug\n*F\n+ 1 AudienceSelector.kt\ncom/urbanairship/audience/AudienceSelector$Companion\n*L\n231#1:665\n231#1:666,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final Builder newBuilder() {
            return new Builder();
        }

        @NotNull
        public final AudienceSelector fromJson(@NotNull JsonValue value) throws JsonException {
            Intrinsics.checkNotNullParameter(value, "value");
            JsonMap jsonMapOptMap = value.optMap();
            Intrinsics.checkNotNullExpressionValue(jsonMapOptMap, "optMap(...)");
            Builder builderNewBuilder = newBuilder();
            if (jsonMapOptMap.containsKey("new_user")) {
                if (!jsonMapOptMap.opt("new_user").isBoolean()) {
                    throw new JsonException("new_user must be a boolean: " + jsonMapOptMap.get("new_user"));
                }
                builderNewBuilder.setNewUser(jsonMapOptMap.opt("new_user").getBoolean(false));
            }
            if (jsonMapOptMap.containsKey("notification_opt_in")) {
                if (!jsonMapOptMap.opt("notification_opt_in").isBoolean()) {
                    throw new JsonException("notification_opt_in must be a boolean: " + jsonMapOptMap.get("notification_opt_in"));
                }
                builderNewBuilder.setNotificationsOptIn(jsonMapOptMap.opt("notification_opt_in").getBoolean(false));
            }
            if (jsonMapOptMap.containsKey("location_opt_in")) {
                if (!jsonMapOptMap.opt("location_opt_in").isBoolean()) {
                    throw new JsonException("location_opt_in must be a boolean: " + jsonMapOptMap.get("location_opt_in"));
                }
                builderNewBuilder.setLocationOptIn(jsonMapOptMap.opt("location_opt_in").getBoolean(false));
            }
            if (jsonMapOptMap.containsKey("requires_analytics")) {
                if (!jsonMapOptMap.opt("requires_analytics").isBoolean()) {
                    throw new JsonException("requires_analytics must be a boolean: " + jsonMapOptMap.get("requires_analytics"));
                }
                builderNewBuilder.setRequiresAnalytics(jsonMapOptMap.opt("requires_analytics").getBoolean(false));
            }
            if (jsonMapOptMap.containsKey("locale")) {
                if (!jsonMapOptMap.opt("locale").isJsonList()) {
                    throw new JsonException("locales must be an array: " + jsonMapOptMap.get("locale"));
                }
                for (JsonValue jsonValue : jsonMapOptMap.opt("locale").optList()) {
                    String string = jsonValue.getString();
                    if (string == null) {
                        throw new JsonException("Invalid locale: " + jsonValue);
                    }
                    builderNewBuilder.addLanguageTag(string);
                }
            }
            if (jsonMapOptMap.containsKey("app_version")) {
                builderNewBuilder.setVersionPredicate(JsonPredicate.parse(jsonMapOptMap.get("app_version")));
            }
            if (jsonMapOptMap.containsKey("permissions")) {
                JsonPredicate jsonPredicate = JsonPredicate.parse(jsonMapOptMap.get("permissions"));
                Intrinsics.checkNotNullExpressionValue(jsonPredicate, "parse(...)");
                builderNewBuilder.setPermissionsPredicate(jsonPredicate);
            }
            if (jsonMapOptMap.containsKey("tags")) {
                DeviceTagSelector.Companion companion = DeviceTagSelector.INSTANCE;
                JsonValue jsonValueOpt = jsonMapOptMap.opt("tags");
                Intrinsics.checkNotNullExpressionValue(jsonValueOpt, "opt(...)");
                builderNewBuilder.setTagSelector(companion.fromJson(jsonValueOpt));
            }
            if (jsonMapOptMap.containsKey("test_devices")) {
                if (!jsonMapOptMap.opt("test_devices").isJsonList()) {
                    throw new JsonException("test devices must be an array: " + jsonMapOptMap.get("locale"));
                }
                for (JsonValue jsonValue2 : jsonMapOptMap.opt("test_devices").optList()) {
                    if (!jsonValue2.isString()) {
                        throw new JsonException("Invalid test device: " + jsonValue2);
                    }
                    String string2 = jsonValue2.getString();
                    Intrinsics.checkNotNull(string2);
                    builderNewBuilder.addTestDevice(string2);
                }
            }
            if (jsonMapOptMap.containsKey("miss_behavior")) {
                if (!jsonMapOptMap.opt("miss_behavior").isString()) {
                    throw new JsonException("miss_behavior must be a string: " + jsonMapOptMap.get("miss_behavior"));
                }
                MissBehavior.Companion companion2 = MissBehavior.INSTANCE;
                String strOptString = jsonMapOptMap.opt("miss_behavior").optString();
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                MissBehavior missBehavior = companion2.parse(strOptString);
                if (missBehavior == null) {
                    throw new JsonException("Invalid miss behavior: " + jsonMapOptMap.opt("miss_behavior"));
                }
                builderNewBuilder.setMissBehavior(missBehavior);
            }
            if (jsonMapOptMap.containsKey("hash")) {
                if (!jsonMapOptMap.opt("hash").isJsonMap()) {
                    throw new JsonException("hash must be a json map: " + jsonMapOptMap.get("hash"));
                }
                AudienceHashSelector.Companion companion3 = AudienceHashSelector.INSTANCE;
                JsonMap jsonMapOptMap2 = jsonMapOptMap.opt("hash").optMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapOptMap2, "optMap(...)");
                AudienceHashSelector audienceHashSelectorFromJson$urbanairship_core_release = companion3.fromJson$urbanairship_core_release(jsonMapOptMap2);
                if (audienceHashSelectorFromJson$urbanairship_core_release == null) {
                    throw new JsonException("failed to parse audience hash from: " + jsonMapOptMap.get("hash"));
                }
                builderNewBuilder.setAudienceHashSelector$urbanairship_core_release(audienceHashSelectorFromJson$urbanairship_core_release);
            }
            if (jsonMapOptMap.containsKey("device_types")) {
                if (!jsonMapOptMap.opt("device_types").isJsonList()) {
                    throw new JsonException("device types must be a json list: " + jsonMapOptMap.get("device_types"));
                }
                JsonList jsonListOptList = jsonMapOptMap.opt("device_types").optList();
                Intrinsics.checkNotNullExpressionValue(jsonListOptList, "optList(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListOptList, 10));
                Iterator<JsonValue> it = jsonListOptList.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().requireString());
                }
                builderNewBuilder.setDeviceTypes$urbanairship_core_release(arrayList);
            }
            return builderNewBuilder.build();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "", "Lcom/urbanairship/json/JsonSerializable;", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toJsonValue", "Lcom/urbanairship/json/JsonValue;", "CANCEL", "SKIP", "PENALIZE", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum MissBehavior implements JsonSerializable {
        CANCEL("cancel"),
        SKIP("skip"),
        PENALIZE("penalize");

        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        public static EnumEntries<MissBehavior> getEntries() {
            return $ENTRIES;
        }

        MissBehavior(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector$MissBehavior$Companion;", "", "()V", "parse", "Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "input", "", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @SourceDebugExtension({"SMAP\nAudienceSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceSelector.kt\ncom/urbanairship/audience/AudienceSelector$MissBehavior$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,664:1\n288#2,2:665\n*S KotlinDebug\n*F\n+ 1 AudienceSelector.kt\ncom/urbanairship/audience/AudienceSelector$MissBehavior$Companion\n*L\n260#1:665,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            @Nullable
            public final MissBehavior parse(@NotNull String input) {
                MissBehavior next;
                Intrinsics.checkNotNullParameter(input, "input");
                Iterator<MissBehavior> it = MissBehavior.getEntries().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getValue(), input)) {
                        return next;
                    }
                }
                next = null;
                return next;
            }
        }

        @Override // com.urbanairship.json.JsonSerializable
        @NotNull
        /* JADX INFO: renamed from: toJsonValue */
        public JsonValue getJsonValue() {
            JsonValue jsonValueWrap = JsonValue.wrap(this.value);
            Intrinsics.checkNotNullExpressionValue(jsonValueWrap, "wrap(...)");
            return jsonValueWrap;
        }
    }

    @NotNull
    public String toString() {
        return "AudienceSelector{newUser=" + this.newUser + ", notificationsOptIn=" + this.notificationsOptIn + ", locationOptIn=" + this.locationOptIn + ", requiresAnalytics=" + this.requiresAnalytics + ", languageTags=" + this.languageTags + ", testDevices=" + this.testDevices + ", tagSelector=" + this.tagSelector + ", audienceHash=" + this.audienceHash + ", versionPredicate=" + this.versionPredicate + ", permissionsPredicate=" + this.permissionsPredicate + ", missBehavior='" + this.missBehavior + "'}";
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.areEqual(AudienceSelector.class, other.getClass())) {
            return false;
        }
        AudienceSelector audienceSelector = (AudienceSelector) other;
        return ObjectsCompat.equals(this.newUser, audienceSelector.newUser) && ObjectsCompat.equals(this.notificationsOptIn, audienceSelector.notificationsOptIn) && ObjectsCompat.equals(this.locationOptIn, audienceSelector.locationOptIn) && ObjectsCompat.equals(this.requiresAnalytics, audienceSelector.requiresAnalytics) && ObjectsCompat.equals(this.languageTags, audienceSelector.languageTags) && ObjectsCompat.equals(this.testDevices, audienceSelector.testDevices) && ObjectsCompat.equals(this.tagSelector, audienceSelector.tagSelector) && ObjectsCompat.equals(this.versionPredicate, audienceSelector.versionPredicate) && ObjectsCompat.equals(this.permissionsPredicate, audienceSelector.permissionsPredicate) && ObjectsCompat.equals(this.missBehavior, audienceSelector.missBehavior);
    }

    public int hashCode() {
        return ObjectsCompat.hash(new Object[]{this.newUser, this.notificationsOptIn, this.locationOptIn, this.requiresAnalytics, this.languageTags, this.testDevices, this.tagSelector, this.versionPredicate, this.permissionsPredicate, this.missBehavior});
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u0005J\u0010\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0005H\u0007J\u0006\u0010>\u001a\u00020?J\u0015\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u000bH\u0000¢\u0006\u0002\bBJ\u0016\u0010C\u001a\u00020\u00002\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J\u000e\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0014J\u000e\u0010G\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010H\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0014H\u0007J\u000e\u0010I\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0014J\u000e\u0010J\u001a\u00020\u00002\u0006\u0010K\u001a\u00020'J\u000e\u0010L\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0014J\u0010\u0010M\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u000100J\u0010\u0010N\u001a\u00020\u00002\b\u0010O\u001a\u0004\u0018\u00010PJ\u0010\u0010Q\u001a\u00020\u00002\b\u0010K\u001a\u0004\u0018\u00010'R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001e\u0010#\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u0018R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0007R\u001c\u00107\u001a\u0004\u0018\u00010'X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010)\"\u0004\b9\u0010+¨\u0006R"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector$Builder;", "", "()V", "deviceTypes", "", "", "getDeviceTypes$urbanairship_core_release", "()Ljava/util/List;", "setDeviceTypes$urbanairship_core_release", "(Ljava/util/List;)V", "hashSelector", "Lcom/urbanairship/audience/AudienceHashSelector;", "getHashSelector$urbanairship_core_release", "()Lcom/urbanairship/audience/AudienceHashSelector;", "setHashSelector$urbanairship_core_release", "(Lcom/urbanairship/audience/AudienceHashSelector;)V", "languageTags", "", "getLanguageTags$urbanairship_core_release", "locationOptIn", "", "getLocationOptIn$urbanairship_core_release", "()Ljava/lang/Boolean;", "setLocationOptIn$urbanairship_core_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "missBehavior", "Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "getMissBehavior$urbanairship_core_release", "()Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "setMissBehavior$urbanairship_core_release", "(Lcom/urbanairship/audience/AudienceSelector$MissBehavior;)V", "newUser", "getNewUser$urbanairship_core_release", "setNewUser$urbanairship_core_release", "notificationsOptIn", "getNotificationsOptIn$urbanairship_core_release", "setNotificationsOptIn$urbanairship_core_release", "permissionsPredicate", "Lcom/urbanairship/json/JsonPredicate;", "getPermissionsPredicate$urbanairship_core_release", "()Lcom/urbanairship/json/JsonPredicate;", "setPermissionsPredicate$urbanairship_core_release", "(Lcom/urbanairship/json/JsonPredicate;)V", "requiresAnalytics", "getRequiresAnalytics$urbanairship_core_release", "setRequiresAnalytics$urbanairship_core_release", "tagSelector", "Lcom/urbanairship/audience/DeviceTagSelector;", "getTagSelector$urbanairship_core_release", "()Lcom/urbanairship/audience/DeviceTagSelector;", "setTagSelector$urbanairship_core_release", "(Lcom/urbanairship/audience/DeviceTagSelector;)V", "testDevices", "getTestDevices$urbanairship_core_release", "versionPredicate", "getVersionPredicate$urbanairship_core_release", "setVersionPredicate$urbanairship_core_release", "addLanguageTag", "languageTag", "addTestDevice", "hash", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/urbanairship/audience/AudienceSelector;", "setAudienceHashSelector", "selector", "setAudienceHashSelector$urbanairship_core_release", "setDeviceTypes", "types", "setLocationOptIn", "optIn", "setMissBehavior", "setNewUser", "setNotificationsOptIn", "setPermissionsPredicate", "predicate", "setRequiresAnalytics", "setTagSelector", "setVersionMatcher", "valueMatcher", "Lcom/urbanairship/json/ValueMatcher;", "setVersionPredicate", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        private List deviceTypes;
        private AudienceHashSelector hashSelector;
        private Boolean locationOptIn;
        private Boolean newUser;
        private Boolean notificationsOptIn;
        private JsonPredicate permissionsPredicate;
        private Boolean requiresAnalytics;
        private DeviceTagSelector tagSelector;
        private JsonPredicate versionPredicate;
        private final List languageTags = new ArrayList();
        private final List testDevices = new ArrayList();
        private MissBehavior missBehavior = MissBehavior.PENALIZE;

        @Nullable
        /* JADX INFO: renamed from: getNewUser$urbanairship_core_release, reason: from getter */
        public final Boolean getNewUser() {
            return this.newUser;
        }

        public final void setNewUser$urbanairship_core_release(@Nullable Boolean bool) {
            this.newUser = bool;
        }

        @Nullable
        /* JADX INFO: renamed from: getNotificationsOptIn$urbanairship_core_release, reason: from getter */
        public final Boolean getNotificationsOptIn() {
            return this.notificationsOptIn;
        }

        public final void setNotificationsOptIn$urbanairship_core_release(@Nullable Boolean bool) {
            this.notificationsOptIn = bool;
        }

        @Nullable
        /* JADX INFO: renamed from: getLocationOptIn$urbanairship_core_release, reason: from getter */
        public final Boolean getLocationOptIn() {
            return this.locationOptIn;
        }

        public final void setLocationOptIn$urbanairship_core_release(@Nullable Boolean bool) {
            this.locationOptIn = bool;
        }

        @Nullable
        /* JADX INFO: renamed from: getRequiresAnalytics$urbanairship_core_release, reason: from getter */
        public final Boolean getRequiresAnalytics() {
            return this.requiresAnalytics;
        }

        public final void setRequiresAnalytics$urbanairship_core_release(@Nullable Boolean bool) {
            this.requiresAnalytics = bool;
        }

        @NotNull
        public final List<String> getLanguageTags$urbanairship_core_release() {
            return this.languageTags;
        }

        @NotNull
        public final List<String> getTestDevices$urbanairship_core_release() {
            return this.testDevices;
        }

        @NotNull
        /* JADX INFO: renamed from: getMissBehavior$urbanairship_core_release, reason: from getter */
        public final MissBehavior getMissBehavior() {
            return this.missBehavior;
        }

        public final void setMissBehavior$urbanairship_core_release(@NotNull MissBehavior missBehavior) {
            Intrinsics.checkNotNullParameter(missBehavior, "<set-?>");
            this.missBehavior = missBehavior;
        }

        @Nullable
        /* JADX INFO: renamed from: getVersionPredicate$urbanairship_core_release, reason: from getter */
        public final JsonPredicate getVersionPredicate() {
            return this.versionPredicate;
        }

        public final void setVersionPredicate$urbanairship_core_release(@Nullable JsonPredicate jsonPredicate) {
            this.versionPredicate = jsonPredicate;
        }

        @Nullable
        /* JADX INFO: renamed from: getPermissionsPredicate$urbanairship_core_release, reason: from getter */
        public final JsonPredicate getPermissionsPredicate() {
            return this.permissionsPredicate;
        }

        public final void setPermissionsPredicate$urbanairship_core_release(@Nullable JsonPredicate jsonPredicate) {
            this.permissionsPredicate = jsonPredicate;
        }

        @Nullable
        /* JADX INFO: renamed from: getTagSelector$urbanairship_core_release, reason: from getter */
        public final DeviceTagSelector getTagSelector() {
            return this.tagSelector;
        }

        public final void setTagSelector$urbanairship_core_release(@Nullable DeviceTagSelector deviceTagSelector) {
            this.tagSelector = deviceTagSelector;
        }

        @Nullable
        /* JADX INFO: renamed from: getHashSelector$urbanairship_core_release, reason: from getter */
        public final AudienceHashSelector getHashSelector() {
            return this.hashSelector;
        }

        public final void setHashSelector$urbanairship_core_release(@Nullable AudienceHashSelector audienceHashSelector) {
            this.hashSelector = audienceHashSelector;
        }

        @Nullable
        public final List<String> getDeviceTypes$urbanairship_core_release() {
            return this.deviceTypes;
        }

        public final void setDeviceTypes$urbanairship_core_release(@Nullable List<String> list) {
            this.deviceTypes = list;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @NotNull
        public final Builder setNewUser(boolean newUser) {
            this.newUser = Boolean.valueOf(newUser);
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @NotNull
        public final Builder addTestDevice(@NotNull String hash) {
            Intrinsics.checkNotNullParameter(hash, "hash");
            this.testDevices.add(hash);
            return this;
        }

        @NotNull
        public final Builder setAudienceHashSelector$urbanairship_core_release(@NotNull AudienceHashSelector selector) {
            Intrinsics.checkNotNullParameter(selector, "selector");
            this.hashSelector = selector;
            return this;
        }

        @NotNull
        public final Builder setLocationOptIn(boolean optIn) {
            this.locationOptIn = Boolean.valueOf(optIn);
            return this;
        }

        @NotNull
        public final Builder setRequiresAnalytics(boolean requiresAnalytics) {
            this.requiresAnalytics = Boolean.valueOf(requiresAnalytics);
            return this;
        }

        @NotNull
        public final Builder setNotificationsOptIn(boolean optIn) {
            this.notificationsOptIn = Boolean.valueOf(optIn);
            return this;
        }

        @NotNull
        public final Builder addLanguageTag(@NotNull String languageTag) {
            Intrinsics.checkNotNullParameter(languageTag, "languageTag");
            this.languageTags.add(languageTag);
            return this;
        }

        @NotNull
        public final Builder setVersionPredicate(@Nullable JsonPredicate predicate) {
            this.versionPredicate = predicate;
            return this;
        }

        @NotNull
        public final Builder setPermissionsPredicate(@NotNull JsonPredicate predicate) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            this.permissionsPredicate = predicate;
            return this;
        }

        @NotNull
        public final Builder setVersionMatcher(@Nullable ValueMatcher valueMatcher) {
            return setVersionPredicate(valueMatcher == null ? null : VersionUtils.createVersionPredicate(valueMatcher));
        }

        @NotNull
        public final Builder setTagSelector(@Nullable DeviceTagSelector tagSelector) {
            this.tagSelector = tagSelector;
            return this;
        }

        @NotNull
        public final Builder setMissBehavior(@NotNull MissBehavior missBehavior) {
            Intrinsics.checkNotNullParameter(missBehavior, "missBehavior");
            this.missBehavior = missBehavior;
            return this;
        }

        @NotNull
        public final Builder setDeviceTypes(@Nullable List<String> types) {
            this.deviceTypes = types;
            return this;
        }

        @NotNull
        public final AudienceSelector build() {
            return new AudienceSelector(this, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x011f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object evaluate(long j, @NotNull DeviceInfoProvider deviceInfoProvider, @NotNull HashChecker hashChecker, @NotNull Continuation<? super AirshipDeviceAudienceResult> continuation) {
        C05131 c05131;
        AirshipDeviceAudienceResult airshipDeviceAudienceResult;
        if (continuation instanceof C05131) {
            c05131 = (C05131) continuation;
            int i = c05131.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05131.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05131 = new C05131(continuation);
            }
        } else {
            c05131 = new C05131(continuation);
        }
        Object objCheckTestDevice = c05131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05131.label;
        if (i2 != 0) {
            if (i2 == 1) {
                j = c05131.J$0;
                hashChecker = (HashChecker) c05131.L$2;
                deviceInfoProvider = (DeviceInfoProvider) c05131.L$1;
                this = (AudienceSelector) c05131.L$0;
                ResultKt.throwOnFailure(objCheckTestDevice);
            } else {
                if (i2 == 2) {
                    long j2 = c05131.J$0;
                    HashChecker hashChecker2 = (HashChecker) c05131.L$2;
                    deviceInfoProvider = (DeviceInfoProvider) c05131.L$1;
                    AudienceSelector audienceSelector = (AudienceSelector) c05131.L$0;
                    ResultKt.throwOnFailure(objCheckTestDevice);
                    hashChecker = hashChecker2;
                    j = j2;
                    this = audienceSelector;
                    if (!((Boolean) objCheckTestDevice).booleanValue() && this.checkVersion(deviceInfoProvider) && this.checkNewUser(deviceInfoProvider, j)) {
                        AudienceHashSelector audienceHashSelector = this.audienceHash;
                        c05131.L$0 = this;
                        c05131.L$1 = null;
                        c05131.L$2 = null;
                        c05131.label = 3;
                        objCheckTestDevice = hashChecker.evaluate(audienceHashSelector, deviceInfoProvider, c05131);
                        if (objCheckTestDevice == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return AirshipDeviceAudienceResult.INSTANCE.getMiss();
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (AudienceSelector) c05131.L$0;
                ResultKt.throwOnFailure(objCheckTestDevice);
            }
            airshipDeviceAudienceResult = (AirshipDeviceAudienceResult) objCheckTestDevice;
            if (!airshipDeviceAudienceResult.isMatch()) {
                UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.audience.AudienceSelector.evaluate.2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Hash condition not met for audience: " + AudienceSelector.this;
                    }
                }, 1, (Object) null);
            }
            return airshipDeviceAudienceResult;
        }
        ResultKt.throwOnFailure(objCheckTestDevice);
        if (!checkDeviceType(deviceInfoProvider)) {
            return AirshipDeviceAudienceResult.INSTANCE.getMiss();
        }
        c05131.L$0 = this;
        c05131.L$1 = deviceInfoProvider;
        c05131.L$2 = hashChecker;
        c05131.J$0 = j;
        c05131.label = 1;
        objCheckTestDevice = checkTestDevice(deviceInfoProvider, c05131);
        if (objCheckTestDevice == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (((Boolean) objCheckTestDevice).booleanValue() && this.checkNotificationOptInStatus(deviceInfoProvider) && this.checkLocale(deviceInfoProvider) && this.checkTags(deviceInfoProvider) && this.checkAnalytics(deviceInfoProvider)) {
            c05131.L$0 = this;
            c05131.L$1 = deviceInfoProvider;
            c05131.L$2 = hashChecker;
            c05131.J$0 = j;
            c05131.label = 2;
            objCheckTestDevice = this.checkPermissions(deviceInfoProvider, c05131);
            if (objCheckTestDevice == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (!((Boolean) objCheckTestDevice).booleanValue()) {
                return AirshipDeviceAudienceResult.INSTANCE.getMiss();
            }
            AudienceHashSelector audienceHashSelector2 = this.audienceHash;
            c05131.L$0 = this;
            c05131.L$1 = null;
            c05131.L$2 = null;
            c05131.label = 3;
            objCheckTestDevice = hashChecker.evaluate(audienceHashSelector2, deviceInfoProvider, c05131);
            if (objCheckTestDevice == coroutine_suspended) {
                return coroutine_suspended;
            }
            airshipDeviceAudienceResult = (AirshipDeviceAudienceResult) objCheckTestDevice;
            if (!airshipDeviceAudienceResult.isMatch()) {
                UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.audience.AudienceSelector.evaluate.2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Hash condition not met for audience: " + AudienceSelector.this;
                    }
                }, 1, (Object) null);
            }
            return airshipDeviceAudienceResult;
        }
        return AirshipDeviceAudienceResult.INSTANCE.getMiss();
    }

    private final boolean checkDeviceType(DeviceInfoProvider infoProvider) {
        List list = this.deviceTypes;
        if (list != null) {
            return list.contains(infoProvider.getPlatform());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object checkTestDevice(DeviceInfoProvider deviceInfoProvider, Continuation continuation) {
        C05121 c05121;
        if (continuation instanceof C05121) {
            c05121 = (C05121) continuation;
            int i = c05121.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05121.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05121 = new C05121(continuation);
            }
        } else {
            c05121 = new C05121(continuation);
        }
        Object channelId = c05121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05121.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(channelId);
            if (this.testDevices.isEmpty()) {
                return Boxing.boxBoolean(true);
            }
            if (!deviceInfoProvider.getChannelCreated()) {
                return Boxing.boxBoolean(false);
            }
            c05121.L$0 = this;
            c05121.label = 1;
            channelId = deviceInfoProvider.getChannelId(c05121);
            if (channelId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AudienceSelector) c05121.L$0;
            ResultKt.throwOnFailure(channelId);
        }
        byte[] bArrSha256Digest = UAStringUtil.sha256Digest((String) channelId);
        if (bArrSha256Digest == null || bArrSha256Digest.length < 16) {
            return Boxing.boxBoolean(false);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArrSha256Digest, 16);
        Iterator it = this.testDevices.iterator();
        while (it.hasNext()) {
            if (Arrays.equals(bArrCopyOf, UAStringUtil.base64Decode((String) it.next()))) {
                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(false);
    }

    private final boolean checkNotificationOptInStatus(DeviceInfoProvider dataProvider) {
        Boolean bool = this.notificationsOptIn;
        return bool == null || bool.booleanValue() == dataProvider.isNotificationsOptedIn();
    }

    private final boolean checkLocale(DeviceInfoProvider dataProvider) {
        if (this.languageTags.isEmpty()) {
            return true;
        }
        Locale locale = dataProvider.getLocale();
        try {
            String strJoin = UAStringUtil.join(sanitizedLanguageTags(this.languageTags), ",");
            Intrinsics.checkNotNullExpressionValue(strJoin, "join(...)");
            LocaleListCompat localeListCompatForLanguageTags = LocaleListCompat.forLanguageTags(strJoin);
            Intrinsics.checkNotNullExpressionValue(localeListCompatForLanguageTags, "forLanguageTags(...)");
            int size = localeListCompatForLanguageTags.size();
            for (int i = 0; i < size; i++) {
                Locale locale2 = localeListCompatForLanguageTags.get(i);
                String language = locale.getLanguage();
                Intrinsics.checkNotNull(locale2);
                if (Intrinsics.areEqual(language, locale2.getLanguage()) && (UAStringUtil.isEmpty(locale2.getCountry()) || Intrinsics.areEqual(locale2.getCountry(), locale.getCountry()))) {
                    return true;
                }
            }
        } catch (Exception e) {
            UALog.e("Unable to construct locale list: ", new Object[]{e});
        }
        return false;
    }

    private final boolean checkTags(DeviceInfoProvider infoProvider) {
        DeviceTagSelector deviceTagSelector = this.tagSelector;
        if (deviceTagSelector == null) {
            return true;
        }
        return deviceTagSelector.apply(infoProvider.getChannelTags());
    }

    private final boolean checkAnalytics(DeviceInfoProvider infoProvider) {
        Boolean bool = this.requiresAnalytics;
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        return infoProvider.getAnalyticsEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object checkPermissions(DeviceInfoProvider deviceInfoProvider, Continuation continuation) {
        C05111 c05111;
        if (continuation instanceof C05111) {
            c05111 = (C05111) continuation;
            int i = c05111.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c05111.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c05111 = new C05111(continuation);
            }
        } else {
            c05111 = new C05111(continuation);
        }
        Object permissionStatuses = c05111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05111.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(permissionStatuses);
            if (this.locationOptIn == null && this.permissionsPredicate == null) {
                return Boxing.boxBoolean(true);
            }
            c05111.L$0 = this;
            c05111.label = 1;
            permissionStatuses = deviceInfoProvider.getPermissionStatuses(c05111);
            if (permissionStatuses == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AudienceSelector) c05111.L$0;
            ResultKt.throwOnFailure(permissionStatuses);
        }
        Map map = (Map) permissionStatuses;
        if (this.locationOptIn != null) {
            PermissionStatus permissionStatus = (PermissionStatus) map.get(Permission.LOCATION);
            if (permissionStatus == null) {
                permissionStatus = PermissionStatus.NOT_DETERMINED;
            }
            if (!Intrinsics.areEqual(Boxing.boxBoolean(PermissionStatus.GRANTED == permissionStatus), this.locationOptIn)) {
                return Boxing.boxBoolean(false);
            }
        }
        if (this.permissionsPredicate != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(TuplesKt.to(((Permission) entry.getKey()).getValue(), ((PermissionStatus) entry.getValue()).getValue()));
            }
            if (!this.permissionsPredicate.apply((JsonSerializable) JsonValue.wrap(MapsKt.toMap(arrayList)))) {
                return Boxing.boxBoolean(false);
            }
        }
        return Boxing.boxBoolean(true);
    }

    private final boolean checkVersion(DeviceInfoProvider infoProvider) {
        JsonPredicate jsonPredicate = this.versionPredicate;
        if (jsonPredicate == null) {
            return true;
        }
        JsonSerializable jsonSerializableCreateVersionObject = VersionUtils.createVersionObject(infoProvider.getAppVersionCode());
        Intrinsics.checkNotNullExpressionValue(jsonSerializableCreateVersionObject, "createVersionObject(...)");
        return jsonPredicate.apply(jsonSerializableCreateVersionObject);
    }

    private final boolean checkNewUser(DeviceInfoProvider infoProvider, long cutOffDate) {
        Boolean bool = this.newUser;
        if (bool != null) {
            return bool.booleanValue() == ((infoProvider.getInstallDateMilliseconds() > cutOffDate ? 1 : (infoProvider.getInstallDateMilliseconds() == cutOffDate ? 0 : -1)) >= 0);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object checkHash(DeviceInfoProvider deviceInfoProvider, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        AudienceHashSelector audienceHashSelector;
        AudienceHashSelector audienceHashSelector2;
        String str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object channelId = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(channelId);
            audienceHashSelector = this.audienceHash;
            if (audienceHashSelector == null) {
                return Boxing.boxBoolean(true);
            }
            anonymousClass1.L$0 = deviceInfoProvider;
            anonymousClass1.L$1 = audienceHashSelector;
            anonymousClass1.label = 1;
            channelId = deviceInfoProvider.getChannelId(anonymousClass1);
            if (channelId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                audienceHashSelector = (AudienceHashSelector) anonymousClass1.L$1;
                deviceInfoProvider = (DeviceInfoProvider) anonymousClass1.L$0;
                ResultKt.throwOnFailure(channelId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) anonymousClass1.L$1;
                audienceHashSelector2 = (AudienceHashSelector) anonymousClass1.L$0;
                ResultKt.throwOnFailure(channelId);
            }
            return Boxing.boxBoolean(audienceHashSelector2.evaluate$urbanairship_core_release(str, ((StableContactInfo) channelId).getContactId()));
        }
        String str2 = (String) channelId;
        anonymousClass1.L$0 = audienceHashSelector;
        anonymousClass1.L$1 = str2;
        anonymousClass1.label = 2;
        Object stableContactInfo = deviceInfoProvider.getStableContactInfo(anonymousClass1);
        if (stableContactInfo == coroutine_suspended) {
            return coroutine_suspended;
        }
        audienceHashSelector2 = audienceHashSelector;
        str = str2;
        channelId = stableContactInfo;
        return Boxing.boxBoolean(audienceHashSelector2.evaluate$urbanairship_core_release(str, ((StableContactInfo) channelId).getContactId()));
    }

    private final Set sanitizedLanguageTags(List languageTags) {
        ArrayList arrayList = new ArrayList();
        Iterator it = languageTags.iterator();
        while (it.hasNext()) {
            String strDropLast = (String) it.next();
            if (strDropLast.length() == 0) {
                strDropLast = null;
            } else if (StringsKt.endsWith$default(strDropLast, "_", false, 2, (Object) null) || StringsKt.endsWith$default(strDropLast, "-", false, 2, (Object) null)) {
                strDropLast = StringsKt.dropLast(strDropLast, 1);
            }
            if (strDropLast != null) {
                arrayList.add(strDropLast);
            }
        }
        return CollectionsKt.toSet(arrayList);
    }
}
