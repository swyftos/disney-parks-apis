package com.urbanairship.messagecenter;

import android.net.Uri;
import com.urbanairship.UALog;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.config.UrlBuilder;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestBody;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.ResponseParser;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAHttpStatusUtil;
import io.cucumber.datatable.dependency.com.fasterxml.jackson.core.JsonPointer;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00110\f\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u00020\bH\u0002J.\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0002\u0010\u0017J#\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001b\"\u00020\bH\u0002¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\rH\u0002J2\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\f2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0086@¢\u0006\u0002\u0010$J2\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\f2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0086@¢\u0006\u0002\u0010$J$\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\f2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010(R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/urbanairship/messagecenter/InboxApiClient;", "", "runtimeConfig", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "session", "Lcom/urbanairship/http/SuspendingRequestSession;", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;)V", "payloadChannelsKey", "", "getPayloadChannelsKey", "()Ljava/lang/String;", "createUser", "Lcom/urbanairship/http/RequestResult;", "Lcom/urbanairship/messagecenter/UserCredentials;", "channelId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "errorResult", "T", MessageCenter.MESSAGE_DATA_SCHEME, "fetchMessages", "Lcom/urbanairship/json/JsonList;", "user", "ifModifiedSince", "(Lcom/urbanairship/messagecenter/UserCredentials;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserApiUrl", "Landroid/net/Uri;", "paths", "", "([Ljava/lang/String;)Landroid/net/Uri;", "getUserAuth", "Lcom/urbanairship/http/RequestAuth;", "syncDeletedMessageState", "", "reportingsToDelete", "", "Lcom/urbanairship/json/JsonValue;", "(Lcom/urbanairship/messagecenter/UserCredentials;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncReadMessageState", "reportingsToUpdate", "updateUser", "(Lcom/urbanairship/messagecenter/UserCredentials;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "urbanairship-message-center_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInboxApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InboxApiClient.kt\ncom/urbanairship/messagecenter/InboxApiClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,192:1\n1#2:193\n44#3,15:194\n44#3,15:209\n*S KotlinDebug\n*F\n+ 1 InboxApiClient.kt\ncom/urbanairship/messagecenter/InboxApiClient\n*L\n112#1:194,15\n113#1:209,15\n*E\n"})
public final class InboxApiClient {
    private static final Companion Companion = new Companion(null);
    private final AirshipRuntimeConfig runtimeConfig;
    private final SuspendingRequestSession session;

    public InboxApiClient(@NotNull AirshipRuntimeConfig runtimeConfig, @NotNull SuspendingRequestSession session) {
        Intrinsics.checkNotNullParameter(runtimeConfig, "runtimeConfig");
        Intrinsics.checkNotNullParameter(session, "session");
        this.runtimeConfig = runtimeConfig;
        this.session = session;
    }

    public /* synthetic */ InboxApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession);
    }

    @Nullable
    public final Object fetchMessages(@NotNull UserCredentials userCredentials, @NotNull String str, @Nullable String str2, @NotNull Continuation<? super RequestResult<JsonList>> continuation) {
        Uri userApiUrl = getUserApiUrl(userCredentials.getUsername(), "messages/");
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("X-UA-Channel-ID", str)});
        if (str2 != null) {
            mapMutableMapOf.put("If-Modified-Since", str2);
        }
        return this.session.execute(new Request(userApiUrl, "GET", getUserAuth(userCredentials), null, MapsKt.toMap(mapMutableMapOf), false, 32, null), new ResponseParser() { // from class: com.urbanairship.messagecenter.InboxApiClient$$ExternalSyntheticLambda1
            @Override // com.urbanairship.http.ResponseParser
            public final Object parseResponse(int i, Map map, String str3) {
                return InboxApiClient.fetchMessages$lambda$1(i, map, str3);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonList fetchMessages$lambda$1(int i, Map map, String str) {
        Intrinsics.checkNotNullParameter(map, "<anonymous parameter 1>");
        if (UAHttpStatusUtil.inSuccessRange(i)) {
            return JsonValue.parseString(str).optMap().opt("messages").requireList();
        }
        return null;
    }

    @Nullable
    public final Object syncDeletedMessageState(@NotNull UserCredentials userCredentials, @NotNull String str, @NotNull List<? extends JsonValue> list, @NotNull Continuation<? super RequestResult<Unit>> continuation) throws JsonException {
        Uri userApiUrl = getUserApiUrl(userCredentials.getUsername(), "messages/delete/");
        final JsonMap jsonMapJsonMapOf = JsonExtensionsKt.jsonMapOf(TuplesKt.to("messages", JsonValue.wrapOpt(list)));
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxApiClient.syncDeletedMessageState.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Deleting inbox messages with payload: " + jsonMapJsonMapOf;
            }
        }, 1, (Object) null);
        return this.session.execute(new Request(userApiUrl, "POST", getUserAuth(userCredentials), new RequestBody.Json(jsonMapJsonMapOf), MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("X-UA-Channel-ID", str)}), false, 32, null), continuation);
    }

    @Nullable
    public final Object syncReadMessageState(@NotNull UserCredentials userCredentials, @NotNull String str, @NotNull List<? extends JsonValue> list, @NotNull Continuation<? super RequestResult<Unit>> continuation) throws JsonException {
        Uri userApiUrl = getUserApiUrl(userCredentials.getUsername(), "messages/unread/");
        final JsonMap jsonMapJsonMapOf = JsonExtensionsKt.jsonMapOf(TuplesKt.to("messages", JsonValue.wrapOpt(list)));
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxApiClient.syncReadMessageState.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Marking inbox messages read request with payload: " + jsonMapJsonMapOf;
            }
        }, 1, (Object) null);
        return this.session.execute(new Request(userApiUrl, "POST", getUserAuth(userCredentials), new RequestBody.Json(jsonMapJsonMapOf), MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("X-UA-Channel-ID", str)}), false, 32, null), continuation);
    }

    @Nullable
    public final Object createUser(@NotNull String str, @NotNull Continuation<? super RequestResult<UserCredentials>> continuation) {
        Uri userApiUrl = getUserApiUrl(new String[0]);
        String payloadChannelsKey = getPayloadChannelsKey();
        if (payloadChannelsKey == null) {
            return errorResult("Missing platform");
        }
        JsonMap jsonMapBuild = JsonMap.newBuilder().putOpt(payloadChannelsKey, CollectionsKt.listOf(str)).build();
        Intrinsics.checkNotNullExpressionValue(jsonMapBuild, "build(...)");
        UALog.v("Creating Rich Push user with payload: %s", new Object[]{jsonMapBuild});
        return this.session.execute(new Request(userApiUrl, "POST", new RequestAuth.ChannelTokenAuth(str), new RequestBody.Json(jsonMapBuild), MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("X-UA-Channel-ID", str)}), false, 32, null), new ResponseParser() { // from class: com.urbanairship.messagecenter.InboxApiClient$$ExternalSyntheticLambda0
            @Override // com.urbanairship.http.ResponseParser
            public final Object parseResponse(int i, Map map, String str2) {
                return InboxApiClient.createUser$lambda$2(i, map, str2);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0265  */
    /* JADX WARN: Code duplicated, block: B:102:0x0268  */
    /* JADX WARN: Code duplicated, block: B:104:0x026e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0278  */
    /* JADX WARN: Code duplicated, block: B:108:0x027e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0281  */
    /* JADX WARN: Code duplicated, block: B:111:0x0287  */
    /* JADX WARN: Code duplicated, block: B:113:0x0291  */
    /* JADX WARN: Code duplicated, block: B:115:0x0297  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x016f  */
    /* JADX WARN: Code duplicated, block: B:64:0x017d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0185  */
    /* JADX WARN: Code duplicated, block: B:69:0x018b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x019d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01af  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x020c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0218  */
    /* JADX WARN: Code duplicated, block: B:91:0x0225  */
    /* JADX WARN: Code duplicated, block: B:93:0x022f  */
    /* JADX WARN: Code duplicated, block: B:94:0x023b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0246  */
    /* JADX WARN: Code duplicated, block: B:97:0x0255  */
    /* JADX WARN: Code duplicated, block: B:99:0x025f  */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x02a6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x02ca, please report this as an issue */
    public static final UserCredentials createUser$lambda$2(int i, Map map, String str) throws JsonException {
        String str2;
        String strOptString;
        JsonValue jsonValue;
        KClass orCreateKotlinClass;
        Object jsonValue2;
        String strOptString2;
        Object objOptMap;
        Object objOptList;
        Intrinsics.checkNotNullParameter(map, "<anonymous parameter 1>");
        if (!UAHttpStatusUtil.inSuccessRange(i)) {
            return null;
        }
        JsonMap jsonMapRequireMap = JsonValue.parseString(str).requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
        JsonValue jsonValue3 = jsonMapRequireMap.get("user_id");
        if (jsonValue3 == null) {
            throw new JsonException("Missing required field: 'user_id'");
        }
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
            strOptString = jsonValue3.optString();
            if (strOptString == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString = (String) Boolean.valueOf(jsonValue3.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    str2 = "' for field '";
                    strOptString = (String) Long.valueOf(jsonValue3.getLong(0L));
                } else {
                    str2 = "' for field '";
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        strOptString = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue3.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        strOptString = (String) Double.valueOf(jsonValue3.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        strOptString = (String) Float.valueOf(jsonValue3.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        strOptString = (String) Integer.valueOf(jsonValue3.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        strOptString = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue3.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        Object objOptList2 = jsonValue3.optList();
                        if (objOptList2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString = (String) objOptList2;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        Object objOptMap2 = jsonValue3.optMap();
                        if (objOptMap2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString = (String) objOptMap2;
                    } else {
                        if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + str2 + "user_id'");
                        }
                        Object jsonValue4 = jsonValue3.getJsonValue();
                        if (jsonValue4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString = (String) jsonValue4;
                    }
                }
                jsonValue = jsonMapRequireMap.get("password");
                if (jsonValue != null) {
                    throw new JsonException("Missing required field: 'password'");
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString2 = jsonValue.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString2 = jsonValue.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString2 = (String) Boolean.valueOf(jsonValue.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString2 = (String) Long.valueOf(jsonValue.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString2 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString2 = (String) Double.valueOf(jsonValue.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString2 = (String) Float.valueOf(jsonValue.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString2 = (String) Integer.valueOf(jsonValue.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString2 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    objOptList = jsonValue.optList();
                    if (objOptList != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) objOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    objOptMap = jsonValue.optMap();
                    if (objOptMap != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) objOptMap;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + str2 + "password'");
                    }
                    jsonValue2 = jsonValue.getJsonValue();
                    if (jsonValue2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) jsonValue2;
                }
                return new UserCredentials(strOptString, strOptString2);
            }
            strOptString = jsonValue3.optString();
            if (strOptString == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        }
        str2 = "' for field '";
        jsonValue = jsonMapRequireMap.get("password");
        if (jsonValue != null) {
            throw new JsonException("Missing required field: 'password'");
        }
        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            strOptString2 = jsonValue.optString();
            if (strOptString2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            strOptString2 = jsonValue.optString();
            if (strOptString2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            strOptString2 = (String) Boolean.valueOf(jsonValue.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            strOptString2 = (String) Long.valueOf(jsonValue.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
            strOptString2 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            strOptString2 = (String) Double.valueOf(jsonValue.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            strOptString2 = (String) Float.valueOf(jsonValue.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
            strOptString2 = (String) Integer.valueOf(jsonValue.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
            strOptString2 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            objOptList = jsonValue.optList();
            if (objOptList != null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString2 = (String) objOptList;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            objOptMap = jsonValue.optMap();
            if (objOptMap != null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString2 = (String) objOptMap;
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + String.class.getSimpleName() + str2 + "password'");
            }
            jsonValue2 = jsonValue.getJsonValue();
            if (jsonValue2 != null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString2 = (String) jsonValue2;
        }
        return new UserCredentials(strOptString, strOptString2);
    }

    @Nullable
    public final Object updateUser(@NotNull UserCredentials userCredentials, @NotNull String str, @NotNull Continuation<? super RequestResult<Unit>> continuation) {
        String payloadChannelsKey = getPayloadChannelsKey();
        if (payloadChannelsKey == null) {
            return errorResult("Missing platform");
        }
        final JsonMap jsonMapJsonMapOf = JsonExtensionsKt.jsonMapOf(TuplesKt.to(payloadChannelsKey, JsonExtensionsKt.jsonMapOf(TuplesKt.to("add", CollectionsKt.listOf(str)))));
        Uri userApiUrl = getUserApiUrl(userCredentials.getUsername());
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxApiClient.updateUser.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Updating user with payload: " + jsonMapJsonMapOf;
            }
        }, 1, (Object) null);
        return this.session.execute(new Request(userApiUrl, "POST", getUserAuth(userCredentials), new RequestBody.Json(jsonMapJsonMapOf), MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("X-UA-Channel-ID", str)}), false, 32, null), continuation);
    }

    private final Uri getUserApiUrl(String... paths) {
        UrlBuilder urlBuilderAppendEncodedPath = this.runtimeConfig.getDeviceUrl().appendEncodedPath("api/user/");
        Intrinsics.checkNotNullExpressionValue(urlBuilderAppendEncodedPath, "appendEncodedPath(...)");
        for (String str : paths) {
            if (!StringsKt.endsWith$default(str, "/", false, 2, (Object) null)) {
                str = str + JsonPointer.SEPARATOR;
            }
            urlBuilderAppendEncodedPath.appendEncodedPath(str);
        }
        return urlBuilderAppendEncodedPath.build();
    }

    private final String getPayloadChannelsKey() {
        int platform = this.runtimeConfig.getPlatform();
        if (platform == 1) {
            return "amazon_channels";
        }
        if (platform != 2) {
            return null;
        }
        return "android_channels";
    }

    private final RequestAuth getUserAuth(UserCredentials user) {
        return new RequestAuth.BasicAuth(user.getUsername(), user.getPassword());
    }

    private final RequestResult errorResult(String message) {
        return new RequestResult(new RequestException(message));
    }

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
