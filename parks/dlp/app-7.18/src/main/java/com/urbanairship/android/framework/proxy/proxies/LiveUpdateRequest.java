package com.urbanairship.android.framework.proxy.proxies;

import ch.qos.logback.core.CoreConstants;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.DateUtils;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest;", "", "()V", "Companion", "End", "List", "Start", "Update", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$End;", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$List;", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Start;", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Update;", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class LiveUpdateRequest {

    @Deprecated
    @NotNull
    public static final String CONTENT = "content";
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String DISMISSAL_TIMESTAMP = "dismissalTimestamp";

    @Deprecated
    @NotNull
    public static final String NAME = "name";

    @Deprecated
    @NotNull
    public static final String TIMESTAMP = "timestamp";

    @Deprecated
    @NotNull
    public static final String TYPE = "type";

    public /* synthetic */ LiveUpdateRequest(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private LiveUpdateRequest() {
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\rJ:\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\r¨\u0006 "}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Update;", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest;", "name", "", LiveUpdateRequest.CONTENT, "Lcom/urbanairship/json/JsonMap;", LiveUpdateRequest.TIMESTAMP, "", LiveUpdateRequest.DISMISSAL_TIMESTAMP, "(Ljava/lang/String;Lcom/urbanairship/json/JsonMap;Ljava/lang/Long;Ljava/lang/Long;)V", "getContent", "()Lcom/urbanairship/json/JsonMap;", "getDismissalTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "()Ljava/lang/String;", "getTimestamp", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/urbanairship/json/JsonMap;Ljava/lang/Long;Ljava/lang/Long;)Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Update;", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Update extends LiveUpdateRequest {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final JsonMap content;
        private final Long dismissalTimestamp;
        private final String name;
        private final Long timestamp;

        public static /* synthetic */ Update copy$default(Update update, String str, JsonMap jsonMap, Long l, Long l2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = update.name;
            }
            if ((i & 2) != 0) {
                jsonMap = update.content;
            }
            if ((i & 4) != 0) {
                l = update.timestamp;
            }
            if ((i & 8) != 0) {
                l2 = update.dismissalTimestamp;
            }
            return update.copy(str, jsonMap, l, l2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonMap getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getTimestamp() {
            return this.timestamp;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getDismissalTimestamp() {
            return this.dismissalTimestamp;
        }

        @NotNull
        public final Update copy(@NotNull String name, @NotNull JsonMap content, @Nullable Long timestamp, @Nullable Long dismissalTimestamp) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(content, LiveUpdateRequest.CONTENT);
            return new Update(name, content, timestamp, dismissalTimestamp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Update)) {
                return false;
            }
            Update update = (Update) other;
            return Intrinsics.areEqual(this.name, update.name) && Intrinsics.areEqual(this.content, update.content) && Intrinsics.areEqual(this.timestamp, update.timestamp) && Intrinsics.areEqual(this.dismissalTimestamp, update.dismissalTimestamp);
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + this.content.hashCode()) * 31;
            Long l = this.timestamp;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.dismissalTimestamp;
            return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Update(name=" + this.name + ", content=" + this.content + ", timestamp=" + this.timestamp + ", dismissalTimestamp=" + this.dismissalTimestamp + ")";
        }

        public /* synthetic */ Update(String str, JsonMap jsonMap, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, jsonMap, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2);
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final JsonMap getContent() {
            return this.content;
        }

        @Nullable
        public final Long getTimestamp() {
            return this.timestamp;
        }

        @Nullable
        public final Long getDismissalTimestamp() {
            return this.dismissalTimestamp;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Update$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Update;", "jsonValue", "Lcom/urbanairship/json/JsonValue;", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLiveUpdatesManagerProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveUpdatesManagerProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Update$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,173:1\n44#2,15:174\n44#2,15:189\n79#2,16:204\n79#2,16:220\n*S KotlinDebug\n*F\n+ 1 LiveUpdatesManagerProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Update$Companion\n*L\n88#1:174,15\n89#1:189,15\n90#1:204,16\n93#1:220,16\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            /* JADX WARN: Code duplicated, block: B:100:0x0262  */
            /* JADX WARN: Code duplicated, block: B:101:0x0265  */
            /* JADX WARN: Code duplicated, block: B:103:0x026b  */
            /* JADX WARN: Code duplicated, block: B:105:0x0275  */
            /* JADX WARN: Code duplicated, block: B:108:0x027c  */
            /* JADX WARN: Code duplicated, block: B:110:0x0282  */
            /* JADX WARN: Code duplicated, block: B:112:0x028c  */
            /* JADX WARN: Code duplicated, block: B:114:0x0292  */
            /* JADX WARN: Code duplicated, block: B:117:0x029d  */
            /* JADX WARN: Code duplicated, block: B:118:0x02a2  */
            /* JADX WARN: Code duplicated, block: B:120:0x02b0  */
            /* JADX WARN: Code duplicated, block: B:123:0x02ba  */
            /* JADX WARN: Code duplicated, block: B:125:0x02c0  */
            /* JADX WARN: Code duplicated, block: B:127:0x02ca  */
            /* JADX WARN: Code duplicated, block: B:130:0x02d1  */
            /* JADX WARN: Code duplicated, block: B:132:0x02d7  */
            /* JADX WARN: Code duplicated, block: B:134:0x02e3  */
            /* JADX WARN: Code duplicated, block: B:135:0x02ef  */
            /* JADX WARN: Code duplicated, block: B:137:0x02fb  */
            /* JADX WARN: Code duplicated, block: B:138:0x030b  */
            /* JADX WARN: Code duplicated, block: B:140:0x0319  */
            /* JADX WARN: Code duplicated, block: B:141:0x0329  */
            /* JADX WARN: Code duplicated, block: B:143:0x0335  */
            /* JADX WARN: Code duplicated, block: B:144:0x0343  */
            /* JADX WARN: Code duplicated, block: B:146:0x034f  */
            /* JADX WARN: Code duplicated, block: B:147:0x035c  */
            /* JADX WARN: Code duplicated, block: B:149:0x0366 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Code duplicated, block: B:150:0x0373  */
            /* JADX WARN: Code duplicated, block: B:155:0x0395  */
            /* JADX WARN: Code duplicated, block: B:156:0x03a4  */
            /* JADX WARN: Code duplicated, block: B:158:0x03ae  */
            /* JADX WARN: Code duplicated, block: B:160:0x03b4  */
            /* JADX WARN: Code duplicated, block: B:161:0x03b7  */
            /* JADX WARN: Code duplicated, block: B:163:0x03bd  */
            /* JADX WARN: Code duplicated, block: B:165:0x03c7  */
            /* JADX WARN: Code duplicated, block: B:167:0x03cd  */
            /* JADX WARN: Code duplicated, block: B:168:0x03d0  */
            /* JADX WARN: Code duplicated, block: B:170:0x03d6  */
            /* JADX WARN: Code duplicated, block: B:172:0x03e0  */
            /* JADX WARN: Code duplicated, block: B:174:0x03e6  */
            /* JADX WARN: Code duplicated, block: B:176:0x03ea  */
            /* JADX WARN: Code duplicated, block: B:177:0x03f3  */
            /* JADX WARN: Code duplicated, block: B:180:0x03fc  */
            /* JADX WARN: Code duplicated, block: B:181:0x03ff  */
            /* JADX WARN: Code duplicated, block: B:183:0x040d  */
            /* JADX WARN: Code duplicated, block: B:186:0x0415  */
            /* JADX WARN: Code duplicated, block: B:188:0x041b  */
            /* JADX WARN: Code duplicated, block: B:190:0x0425  */
            /* JADX WARN: Code duplicated, block: B:193:0x042d  */
            /* JADX WARN: Code duplicated, block: B:195:0x0433  */
            /* JADX WARN: Code duplicated, block: B:197:0x043f  */
            /* JADX WARN: Code duplicated, block: B:198:0x044c  */
            /* JADX WARN: Code duplicated, block: B:200:0x0458  */
            /* JADX WARN: Code duplicated, block: B:201:0x0466  */
            /* JADX WARN: Code duplicated, block: B:203:0x0473  */
            /* JADX WARN: Code duplicated, block: B:204:0x0483  */
            /* JADX WARN: Code duplicated, block: B:206:0x048f  */
            /* JADX WARN: Code duplicated, block: B:207:0x049d  */
            /* JADX WARN: Code duplicated, block: B:209:0x04a9  */
            /* JADX WARN: Code duplicated, block: B:210:0x04b6  */
            /* JADX WARN: Code duplicated, block: B:212:0x04c0 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Code duplicated, block: B:213:0x04cd  */
            /* JADX WARN: Code duplicated, block: B:218:0x04ef  */
            /* JADX WARN: Code duplicated, block: B:219:0x04fe  */
            /* JADX WARN: Code duplicated, block: B:221:0x0508  */
            /* JADX WARN: Code duplicated, block: B:223:0x050e  */
            /* JADX WARN: Code duplicated, block: B:224:0x0511  */
            /* JADX WARN: Code duplicated, block: B:226:0x0517  */
            /* JADX WARN: Code duplicated, block: B:228:0x0521  */
            /* JADX WARN: Code duplicated, block: B:230:0x0527  */
            /* JADX WARN: Code duplicated, block: B:231:0x052a  */
            /* JADX WARN: Code duplicated, block: B:233:0x0530  */
            /* JADX WARN: Code duplicated, block: B:235:0x053a  */
            /* JADX WARN: Code duplicated, block: B:237:0x0540  */
            /* JADX WARN: Code duplicated, block: B:239:0x0544  */
            /* JADX WARN: Code duplicated, block: B:240:0x054d  */
            /* JADX WARN: Code duplicated, block: B:243:0x0554  */
            /* JADX WARN: Code duplicated, block: B:245:0x055a  */
            /* JADX WARN: Code duplicated, block: B:247:0x0581  */
            /* JADX WARN: Code duplicated, block: B:249:0x0587  */
            /* JADX WARN: Code duplicated, block: B:251:0x05ae  */
            /* JADX WARN: Code duplicated, block: B:253:0x05b4  */
            /* JADX WARN: Code duplicated, block: B:255:0x05da  */
            /* JADX WARN: Code duplicated, block: B:60:0x0165  */
            /* JADX WARN: Code duplicated, block: B:62:0x0175  */
            /* JADX WARN: Code duplicated, block: B:64:0x017b  */
            /* JADX WARN: Code duplicated, block: B:66:0x0180  */
            /* JADX WARN: Code duplicated, block: B:68:0x0186  */
            /* JADX WARN: Code duplicated, block: B:70:0x0190  */
            /* JADX WARN: Code duplicated, block: B:72:0x0196  */
            /* JADX WARN: Code duplicated, block: B:73:0x0199  */
            /* JADX WARN: Code duplicated, block: B:75:0x019f  */
            /* JADX WARN: Code duplicated, block: B:77:0x01ab  */
            /* JADX WARN: Code duplicated, block: B:78:0x01b7  */
            /* JADX WARN: Code duplicated, block: B:80:0x01c3  */
            /* JADX WARN: Code duplicated, block: B:81:0x01d2  */
            /* JADX WARN: Code duplicated, block: B:83:0x01dd  */
            /* JADX WARN: Code duplicated, block: B:84:0x01ef  */
            /* JADX WARN: Code duplicated, block: B:86:0x01fb  */
            /* JADX WARN: Code duplicated, block: B:87:0x0209  */
            /* JADX WARN: Code duplicated, block: B:89:0x0215  */
            /* JADX WARN: Code duplicated, block: B:90:0x0222  */
            /* JADX WARN: Code duplicated, block: B:92:0x022c  */
            /* JADX WARN: Code duplicated, block: B:93:0x0238  */
            /* JADX WARN: Code duplicated, block: B:95:0x0243  */
            /* JADX WARN: Code duplicated, block: B:96:0x0252  */
            /* JADX WARN: Code duplicated, block: B:98:0x025c  */
            /* JADX WARN: Instruction removed from duplicated block: B:245:0x055a, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:249:0x0587, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:253:0x05b4, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:255:0x05da, please report this as an issue */
            @NotNull
            public final Update fromJson(@NotNull JsonValue jsonValue) throws JsonException {
                Class cls;
                String strOptString;
                JsonValue jsonValue2;
                KClass orCreateKotlinClass;
                String str;
                JsonMap jsonValue3;
                JsonMap jsonMapOptMap;
                JsonList jsonListOptList;
                String strOptString2;
                JsonValue jsonValue4;
                KClass orCreateKotlinClass2;
                String str2;
                String jsonValue5;
                String strOptString3;
                JsonMap jsonMapOptMap2;
                JsonList jsonListOptList2;
                Long lValueOf;
                JsonValue jsonValue6;
                KClass orCreateKotlinClass3;
                String jsonValue7;
                String strOptString4;
                JsonMap jsonMapOptMap3;
                JsonList jsonListOptList3;
                Long lValueOf2;
                String strOptString5;
                Intrinsics.checkNotNullParameter(jsonValue, "jsonValue");
                JsonMap jsonMapRequireMap = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
                JsonValue jsonValue8 = jsonMapRequireMap.get("name");
                if (jsonValue8 == null) {
                    throw new JsonException("Missing required field: 'name" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString = jsonValue8.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            strOptString = (String) Boolean.valueOf(jsonValue8.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            cls = ULong.class;
                            strOptString = (String) Long.valueOf(jsonValue8.getLong(0L));
                        } else {
                            cls = ULong.class;
                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls))) {
                                strOptString = (String) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                strOptString = (String) Double.valueOf(jsonValue8.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                strOptString = (String) Float.valueOf(jsonValue8.getFloat(0.0f));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                strOptString = (String) Integer.valueOf(jsonValue8.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                strOptString = (String) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                JsonList jsonListOptList4 = jsonValue8.optList();
                                if (jsonListOptList4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString = (String) jsonListOptList4;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                JsonMap jsonMapOptMap4 = jsonValue8.optMap();
                                if (jsonMapOptMap4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString = (String) jsonMapOptMap4;
                            } else {
                                if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'name" + CoreConstants.SINGLE_QUOTE_CHAR);
                                }
                                String jsonValue9 = jsonValue8.toJsonValue();
                                if (jsonValue9 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString = jsonValue9;
                            }
                        }
                        jsonValue2 = jsonMapRequireMap.get(LiveUpdateRequest.CONTENT);
                        if (jsonValue2 != null) {
                            throw new JsonException("Missing required field: '" + LiveUpdateRequest.CONTENT + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                            strOptString5 = jsonValue2.optString();
                            if (strOptString5 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap = (JsonMap) strOptString5;
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                    jsonMapOptMap = (JsonMap) Boolean.valueOf(jsonValue2.getBoolean(false));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                    str = "' for field '";
                                    jsonMapOptMap = (JsonMap) Long.valueOf(jsonValue2.getLong(0L));
                                } else {
                                    str = "' for field '";
                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                        jsonMapOptMap = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue2.getLong(0L)));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                        jsonMapOptMap = (JsonMap) Double.valueOf(jsonValue2.getDouble(0.0d));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                        jsonMapOptMap = (JsonMap) Float.valueOf(jsonValue2.getFloat(0.0f));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                        jsonMapOptMap = (JsonMap) Integer.valueOf(jsonValue2.getInt(0));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                        jsonMapOptMap = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue2.getInt(0)));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                        jsonListOptList = jsonValue2.optList();
                                        if (jsonListOptList != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                        }
                                        jsonMapOptMap = (JsonMap) jsonListOptList;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                        jsonMapOptMap = jsonValue2.optMap();
                                        if (jsonMapOptMap == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                        }
                                    } else {
                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + LiveUpdateRequest.CONTENT + CoreConstants.SINGLE_QUOTE_CHAR);
                                        }
                                        jsonValue3 = jsonValue2.toJsonValue();
                                        if (jsonValue3 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                        }
                                        jsonMapOptMap = jsonValue3;
                                    }
                                }
                                jsonValue4 = jsonMapRequireMap.get(LiveUpdateRequest.TIMESTAMP);
                                if (jsonValue4 == null) {
                                    str2 = "Invalid type '";
                                    strOptString3 = null;
                                } else {
                                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                        strOptString3 = jsonValue4.optString();
                                        if (strOptString3 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                        strOptString3 = jsonValue4.optString();
                                        if (strOptString3 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        strOptString3 = (String) Boolean.valueOf(jsonValue4.getBoolean(false));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        str2 = "Invalid type '";
                                        strOptString3 = (String) Long.valueOf(jsonValue4.getLong(0L));
                                    } else {
                                        str2 = "Invalid type '";
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                            strOptString3 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue4.getLong(0L)));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            strOptString3 = (String) Double.valueOf(jsonValue4.getDouble(0.0d));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            strOptString3 = (String) Float.valueOf(jsonValue4.getFloat(0.0f));
                                        } else if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            strOptString3 = (String) Integer.valueOf(jsonValue4.getInt(0));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                            strOptString3 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue4.getInt(0)));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                            jsonListOptList2 = jsonValue4.optList();
                                            if (jsonListOptList2 != null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            strOptString3 = (String) jsonListOptList2;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                            jsonMapOptMap2 = jsonValue4.optMap();
                                            if (jsonMapOptMap2 != null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            strOptString3 = (String) jsonMapOptMap2;
                                        } else {
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                                throw new JsonException(str2 + String.class.getSimpleName() + str + LiveUpdateRequest.TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                            }
                                            jsonValue5 = jsonValue4.toJsonValue();
                                            if (jsonValue5 != null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            strOptString3 = jsonValue5;
                                        }
                                    }
                                    str2 = "Invalid type '";
                                }
                                if (strOptString3 != null) {
                                    lValueOf = Long.valueOf(DateUtils.parseIso8601(strOptString3));
                                } else {
                                    lValueOf = null;
                                }
                                jsonValue6 = jsonMapRequireMap.get(LiveUpdateRequest.DISMISSAL_TIMESTAMP);
                                if (jsonValue6 == null) {
                                    strOptString4 = null;
                                } else {
                                    orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                        strOptString4 = jsonValue6.optString();
                                        if (strOptString4 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                        strOptString4 = jsonValue6.optString();
                                        if (strOptString4 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        strOptString4 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        strOptString4 = (String) Long.valueOf(jsonValue6.getLong(0L));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                        strOptString4 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                        strOptString4 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                        strOptString4 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                                    } else if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                        strOptString4 = (String) Integer.valueOf(jsonValue6.getInt(0));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                        strOptString4 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                        jsonListOptList3 = jsonValue6.optList();
                                        if (jsonListOptList3 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        strOptString4 = (String) jsonListOptList3;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                        jsonMapOptMap3 = jsonValue6.optMap();
                                        if (jsonMapOptMap3 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        strOptString4 = (String) jsonMapOptMap3;
                                    } else {
                                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                            throw new JsonException(str2 + String.class.getSimpleName() + str + LiveUpdateRequest.DISMISSAL_TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                        }
                                        jsonValue7 = jsonValue6.toJsonValue();
                                        if (jsonValue7 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        strOptString4 = jsonValue7;
                                    }
                                }
                                if (strOptString4 != null) {
                                    lValueOf2 = Long.valueOf(DateUtils.parseIso8601(strOptString4));
                                } else {
                                    lValueOf2 = null;
                                }
                                return new Update(strOptString, jsonMapOptMap, lValueOf, lValueOf2);
                            }
                            strOptString2 = jsonValue2.optString();
                            if (strOptString2 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap = (JsonMap) strOptString2;
                        }
                        str = "' for field '";
                        jsonValue4 = jsonMapRequireMap.get(LiveUpdateRequest.TIMESTAMP);
                        if (jsonValue4 == null) {
                            str2 = "Invalid type '";
                            strOptString3 = null;
                        } else {
                            orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString3 = jsonValue4.optString();
                                if (strOptString3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString3 = jsonValue4.optString();
                                if (strOptString3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                strOptString3 = (String) Boolean.valueOf(jsonValue4.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                str2 = "Invalid type '";
                                strOptString3 = (String) Long.valueOf(jsonValue4.getLong(0L));
                            } else {
                                str2 = "Invalid type '";
                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                    strOptString3 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue4.getLong(0L)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                    strOptString3 = (String) Double.valueOf(jsonValue4.getDouble(0.0d));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    strOptString3 = (String) Float.valueOf(jsonValue4.getFloat(0.0f));
                                } else if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                    strOptString3 = (String) Integer.valueOf(jsonValue4.getInt(0));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                    strOptString3 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue4.getInt(0)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                    jsonListOptList2 = jsonValue4.optList();
                                    if (jsonListOptList2 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    strOptString3 = (String) jsonListOptList2;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                    jsonMapOptMap2 = jsonValue4.optMap();
                                    if (jsonMapOptMap2 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    strOptString3 = (String) jsonMapOptMap2;
                                } else {
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                        throw new JsonException(str2 + String.class.getSimpleName() + str + LiveUpdateRequest.TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                    }
                                    jsonValue5 = jsonValue4.toJsonValue();
                                    if (jsonValue5 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    strOptString3 = jsonValue5;
                                }
                            }
                            str2 = "Invalid type '";
                        }
                        if (strOptString3 != null) {
                            lValueOf = Long.valueOf(DateUtils.parseIso8601(strOptString3));
                        } else {
                            lValueOf = null;
                        }
                        jsonValue6 = jsonMapRequireMap.get(LiveUpdateRequest.DISMISSAL_TIMESTAMP);
                        if (jsonValue6 == null) {
                            strOptString4 = null;
                        } else {
                            orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString4 = jsonValue6.optString();
                                if (strOptString4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString4 = jsonValue6.optString();
                                if (strOptString4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                strOptString4 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                strOptString4 = (String) Long.valueOf(jsonValue6.getLong(0L));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                strOptString4 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                strOptString4 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                strOptString4 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                            } else if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                strOptString4 = (String) Integer.valueOf(jsonValue6.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                strOptString4 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                jsonListOptList3 = jsonValue6.optList();
                                if (jsonListOptList3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = (String) jsonListOptList3;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                jsonMapOptMap3 = jsonValue6.optMap();
                                if (jsonMapOptMap3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = (String) jsonMapOptMap3;
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException(str2 + String.class.getSimpleName() + str + LiveUpdateRequest.DISMISSAL_TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                }
                                jsonValue7 = jsonValue6.toJsonValue();
                                if (jsonValue7 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = jsonValue7;
                            }
                        }
                        if (strOptString4 != null) {
                            lValueOf2 = Long.valueOf(DateUtils.parseIso8601(strOptString4));
                        } else {
                            lValueOf2 = null;
                        }
                        return new Update(strOptString, jsonMapOptMap, lValueOf, lValueOf2);
                    }
                    strOptString = jsonValue8.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
                cls = ULong.class;
                jsonValue2 = jsonMapRequireMap.get(LiveUpdateRequest.CONTENT);
                if (jsonValue2 != null) {
                    throw new JsonException("Missing required field: '" + LiveUpdateRequest.CONTENT + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString5 = jsonValue2.optString();
                    if (strOptString5 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = (JsonMap) strOptString5;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            jsonMapOptMap = (JsonMap) Boolean.valueOf(jsonValue2.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            str = "' for field '";
                            jsonMapOptMap = (JsonMap) Long.valueOf(jsonValue2.getLong(0L));
                        } else {
                            str = "' for field '";
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                jsonMapOptMap = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue2.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                jsonMapOptMap = (JsonMap) Double.valueOf(jsonValue2.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                jsonMapOptMap = (JsonMap) Float.valueOf(jsonValue2.getFloat(0.0f));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                jsonMapOptMap = (JsonMap) Integer.valueOf(jsonValue2.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                jsonMapOptMap = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue2.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                jsonListOptList = jsonValue2.optList();
                                if (jsonListOptList != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap = (JsonMap) jsonListOptList;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                jsonMapOptMap = jsonValue2.optMap();
                                if (jsonMapOptMap == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + LiveUpdateRequest.CONTENT + CoreConstants.SINGLE_QUOTE_CHAR);
                                }
                                jsonValue3 = jsonValue2.toJsonValue();
                                if (jsonValue3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap = jsonValue3;
                            }
                        }
                        jsonValue4 = jsonMapRequireMap.get(LiveUpdateRequest.TIMESTAMP);
                        if (jsonValue4 == null) {
                            str2 = "Invalid type '";
                            strOptString3 = null;
                        } else {
                            orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString3 = jsonValue4.optString();
                                if (strOptString3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString3 = jsonValue4.optString();
                                if (strOptString3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                strOptString3 = (String) Boolean.valueOf(jsonValue4.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                str2 = "Invalid type '";
                                strOptString3 = (String) Long.valueOf(jsonValue4.getLong(0L));
                            } else {
                                str2 = "Invalid type '";
                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                    strOptString3 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue4.getLong(0L)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                    strOptString3 = (String) Double.valueOf(jsonValue4.getDouble(0.0d));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    strOptString3 = (String) Float.valueOf(jsonValue4.getFloat(0.0f));
                                } else if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                    strOptString3 = (String) Integer.valueOf(jsonValue4.getInt(0));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                    strOptString3 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue4.getInt(0)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                    jsonListOptList2 = jsonValue4.optList();
                                    if (jsonListOptList2 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    strOptString3 = (String) jsonListOptList2;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                    jsonMapOptMap2 = jsonValue4.optMap();
                                    if (jsonMapOptMap2 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    strOptString3 = (String) jsonMapOptMap2;
                                } else {
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                        throw new JsonException(str2 + String.class.getSimpleName() + str + LiveUpdateRequest.TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                    }
                                    jsonValue5 = jsonValue4.toJsonValue();
                                    if (jsonValue5 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    strOptString3 = jsonValue5;
                                }
                            }
                            str2 = "Invalid type '";
                        }
                        if (strOptString3 != null) {
                            lValueOf = Long.valueOf(DateUtils.parseIso8601(strOptString3));
                        } else {
                            lValueOf = null;
                        }
                        jsonValue6 = jsonMapRequireMap.get(LiveUpdateRequest.DISMISSAL_TIMESTAMP);
                        if (jsonValue6 == null) {
                            strOptString4 = null;
                        } else {
                            orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString4 = jsonValue6.optString();
                                if (strOptString4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString4 = jsonValue6.optString();
                                if (strOptString4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                strOptString4 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                strOptString4 = (String) Long.valueOf(jsonValue6.getLong(0L));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                strOptString4 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                strOptString4 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                strOptString4 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                            } else if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                strOptString4 = (String) Integer.valueOf(jsonValue6.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                strOptString4 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                jsonListOptList3 = jsonValue6.optList();
                                if (jsonListOptList3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = (String) jsonListOptList3;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                jsonMapOptMap3 = jsonValue6.optMap();
                                if (jsonMapOptMap3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = (String) jsonMapOptMap3;
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException(str2 + String.class.getSimpleName() + str + LiveUpdateRequest.DISMISSAL_TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                }
                                jsonValue7 = jsonValue6.toJsonValue();
                                if (jsonValue7 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = jsonValue7;
                            }
                        }
                        if (strOptString4 != null) {
                            lValueOf2 = Long.valueOf(DateUtils.parseIso8601(strOptString4));
                        } else {
                            lValueOf2 = null;
                        }
                        return new Update(strOptString, jsonMapOptMap, lValueOf, lValueOf2);
                    }
                    strOptString2 = jsonValue2.optString();
                    if (strOptString2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = (JsonMap) strOptString2;
                }
                str = "' for field '";
                jsonValue4 = jsonMapRequireMap.get(LiveUpdateRequest.TIMESTAMP);
                if (jsonValue4 == null) {
                    str2 = "Invalid type '";
                    strOptString3 = null;
                } else {
                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                        strOptString3 = jsonValue4.optString();
                        if (strOptString3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString3 = jsonValue4.optString();
                        if (strOptString3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        strOptString3 = (String) Boolean.valueOf(jsonValue4.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        str2 = "Invalid type '";
                        strOptString3 = (String) Long.valueOf(jsonValue4.getLong(0L));
                    } else {
                        str2 = "Invalid type '";
                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                            strOptString3 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue4.getLong(0L)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            strOptString3 = (String) Double.valueOf(jsonValue4.getDouble(0.0d));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                            strOptString3 = (String) Float.valueOf(jsonValue4.getFloat(0.0f));
                        } else if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                            strOptString3 = (String) Integer.valueOf(jsonValue4.getInt(0));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                            strOptString3 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue4.getInt(0)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            jsonListOptList2 = jsonValue4.optList();
                            if (jsonListOptList2 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString3 = (String) jsonListOptList2;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            jsonMapOptMap2 = jsonValue4.optMap();
                            if (jsonMapOptMap2 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString3 = (String) jsonMapOptMap2;
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException(str2 + String.class.getSimpleName() + str + LiveUpdateRequest.TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                            }
                            jsonValue5 = jsonValue4.toJsonValue();
                            if (jsonValue5 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString3 = jsonValue5;
                        }
                    }
                    str2 = "Invalid type '";
                }
                if (strOptString3 != null) {
                    lValueOf = Long.valueOf(DateUtils.parseIso8601(strOptString3));
                } else {
                    lValueOf = null;
                }
                jsonValue6 = jsonMapRequireMap.get(LiveUpdateRequest.DISMISSAL_TIMESTAMP);
                if (jsonValue6 == null) {
                    strOptString4 = null;
                } else {
                    orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                        strOptString4 = jsonValue6.optString();
                        if (strOptString4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString4 = jsonValue6.optString();
                        if (strOptString4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        strOptString4 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        strOptString4 = (String) Long.valueOf(jsonValue6.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                        strOptString4 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        strOptString4 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        strOptString4 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                    } else if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        strOptString4 = (String) Integer.valueOf(jsonValue6.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        strOptString4 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        jsonListOptList3 = jsonValue6.optList();
                        if (jsonListOptList3 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString4 = (String) jsonListOptList3;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        jsonMapOptMap3 = jsonValue6.optMap();
                        if (jsonMapOptMap3 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString4 = (String) jsonMapOptMap3;
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException(str2 + String.class.getSimpleName() + str + LiveUpdateRequest.DISMISSAL_TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        jsonValue7 = jsonValue6.toJsonValue();
                        if (jsonValue7 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString4 = jsonValue7;
                    }
                }
                if (strOptString4 != null) {
                    lValueOf2 = Long.valueOf(DateUtils.parseIso8601(strOptString4));
                } else {
                    lValueOf2 = null;
                }
                return new Update(strOptString, jsonMapOptMap, lValueOf, lValueOf2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Update(@NotNull String str, @NotNull JsonMap jsonMap, @Nullable Long l, @Nullable Long l2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(jsonMap, LiveUpdateRequest.CONTENT);
            this.name = str;
            this.content = jsonMap;
            this.timestamp = l;
            this.dismissalTimestamp = l2;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\rJ<\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\r¨\u0006 "}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$End;", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest;", "name", "", LiveUpdateRequest.CONTENT, "Lcom/urbanairship/json/JsonMap;", LiveUpdateRequest.TIMESTAMP, "", LiveUpdateRequest.DISMISSAL_TIMESTAMP, "(Ljava/lang/String;Lcom/urbanairship/json/JsonMap;Ljava/lang/Long;Ljava/lang/Long;)V", "getContent", "()Lcom/urbanairship/json/JsonMap;", "getDismissalTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "()Ljava/lang/String;", "getTimestamp", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/urbanairship/json/JsonMap;Ljava/lang/Long;Ljava/lang/Long;)Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$End;", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class End extends LiveUpdateRequest {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final JsonMap content;
        private final Long dismissalTimestamp;
        private final String name;
        private final Long timestamp;

        public static /* synthetic */ End copy$default(End end, String str, JsonMap jsonMap, Long l, Long l2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = end.name;
            }
            if ((i & 2) != 0) {
                jsonMap = end.content;
            }
            if ((i & 4) != 0) {
                l = end.timestamp;
            }
            if ((i & 8) != 0) {
                l2 = end.dismissalTimestamp;
            }
            return end.copy(str, jsonMap, l, l2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonMap getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getTimestamp() {
            return this.timestamp;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getDismissalTimestamp() {
            return this.dismissalTimestamp;
        }

        @NotNull
        public final End copy(@NotNull String name, @Nullable JsonMap content, @Nullable Long timestamp, @Nullable Long dismissalTimestamp) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new End(name, content, timestamp, dismissalTimestamp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof End)) {
                return false;
            }
            End end = (End) other;
            return Intrinsics.areEqual(this.name, end.name) && Intrinsics.areEqual(this.content, end.content) && Intrinsics.areEqual(this.timestamp, end.timestamp) && Intrinsics.areEqual(this.dismissalTimestamp, end.dismissalTimestamp);
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            JsonMap jsonMap = this.content;
            int iHashCode2 = (iHashCode + (jsonMap == null ? 0 : jsonMap.hashCode())) * 31;
            Long l = this.timestamp;
            int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.dismissalTimestamp;
            return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "End(name=" + this.name + ", content=" + this.content + ", timestamp=" + this.timestamp + ", dismissalTimestamp=" + this.dismissalTimestamp + ")";
        }

        public /* synthetic */ End(String str, JsonMap jsonMap, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, jsonMap, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2);
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final JsonMap getContent() {
            return this.content;
        }

        @Nullable
        public final Long getTimestamp() {
            return this.timestamp;
        }

        @Nullable
        public final Long getDismissalTimestamp() {
            return this.dismissalTimestamp;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$End$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$End;", "jsonValue", "Lcom/urbanairship/json/JsonValue;", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLiveUpdatesManagerProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveUpdatesManagerProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$End$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,173:1\n44#2,15:174\n79#2,16:189\n79#2,16:205\n79#2,16:221\n*S KotlinDebug\n*F\n+ 1 LiveUpdatesManagerProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$End$Companion\n*L\n112#1:174,15\n113#1:189,16\n114#1:205,16\n117#1:221,16\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            @NotNull
            public final End fromJson(@NotNull JsonValue jsonValue) throws JsonException {
                String strOptString;
                String str;
                JsonMap jsonValue2;
                String strOptString2;
                String strOptString3;
                Intrinsics.checkNotNullParameter(jsonValue, "jsonValue");
                JsonMap jsonMapRequireMap = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
                JsonValue jsonValue3 = jsonMapRequireMap.get("name");
                if (jsonValue3 == null) {
                    throw new JsonException("Missing required field: 'name" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString = jsonValue3.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString = jsonValue3.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString = (String) Boolean.valueOf(jsonValue3.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString = (String) Long.valueOf(jsonValue3.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString = (String) ULong.box-impl(ULong.constructor-impl(jsonValue3.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString = (String) Double.valueOf(jsonValue3.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString = (String) Float.valueOf(jsonValue3.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString = (String) Integer.valueOf(jsonValue3.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString = (String) UInt.box-impl(UInt.constructor-impl(jsonValue3.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    JsonList jsonListOptList = jsonValue3.optList();
                    if (jsonListOptList == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonListOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    JsonMap jsonMapOptMap = jsonValue3.optMap();
                    if (jsonMapOptMap == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonMapOptMap;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'name" + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    String jsonValue4 = jsonValue3.toJsonValue();
                    if (jsonValue4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = jsonValue4;
                }
                JsonValue jsonValue5 = jsonMapRequireMap.get(LiveUpdateRequest.CONTENT);
                if (jsonValue5 == null) {
                    str = "null cannot be cast to non-null type kotlin.String";
                    jsonValue2 = null;
                } else {
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class)) || Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        jsonValue2 = (JsonMap) jsonValue5.optString();
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        jsonValue2 = (JsonMap) Boolean.valueOf(jsonValue5.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        str = "null cannot be cast to non-null type kotlin.String";
                        jsonValue2 = (JsonMap) Long.valueOf(jsonValue5.getLong(0L));
                    } else {
                        str = "null cannot be cast to non-null type kotlin.String";
                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                            jsonValue2 = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue5.getLong(0L)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            jsonValue2 = (JsonMap) Double.valueOf(jsonValue5.getDouble(0.0d));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                            jsonValue2 = (JsonMap) Float.valueOf(jsonValue5.getFloat(0.0f));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                            jsonValue2 = (JsonMap) Integer.valueOf(jsonValue5.getInt(0));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                            jsonValue2 = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue5.getInt(0)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            jsonValue2 = (JsonMap) jsonValue5.optList();
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            jsonValue2 = jsonValue5.optMap();
                        } else {
                            if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field '" + LiveUpdateRequest.CONTENT + CoreConstants.SINGLE_QUOTE_CHAR);
                            }
                            jsonValue2 = jsonValue5.toJsonValue();
                        }
                    }
                    str = "null cannot be cast to non-null type kotlin.String";
                }
                JsonValue jsonValue6 = jsonMapRequireMap.get(LiveUpdateRequest.TIMESTAMP);
                if (jsonValue6 == null) {
                    strOptString2 = null;
                } else {
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                        strOptString2 = jsonValue6.optString();
                        if (strOptString2 == null) {
                            throw new NullPointerException(str);
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString2 = jsonValue6.optString();
                        if (strOptString2 == null) {
                            throw new NullPointerException(str);
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        strOptString2 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        strOptString2 = (String) Long.valueOf(jsonValue6.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        strOptString2 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        strOptString2 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        strOptString2 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        strOptString2 = (String) Integer.valueOf(jsonValue6.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        strOptString2 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        JsonList jsonListOptList2 = jsonValue6.optList();
                        if (jsonListOptList2 == null) {
                            throw new NullPointerException(str);
                        }
                        strOptString2 = (String) jsonListOptList2;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        JsonMap jsonMapOptMap2 = jsonValue6.optMap();
                        if (jsonMapOptMap2 == null) {
                            throw new NullPointerException(str);
                        }
                        strOptString2 = (String) jsonMapOptMap2;
                    } else {
                        if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + LiveUpdateRequest.TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        String jsonValue7 = jsonValue6.toJsonValue();
                        if (jsonValue7 == null) {
                            throw new NullPointerException(str);
                        }
                        strOptString2 = jsonValue7;
                    }
                }
                Long lValueOf = strOptString2 != null ? Long.valueOf(DateUtils.parseIso8601(strOptString2)) : null;
                JsonValue jsonValue8 = jsonMapRequireMap.get(LiveUpdateRequest.DISMISSAL_TIMESTAMP);
                if (jsonValue8 == null) {
                    strOptString3 = null;
                } else {
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                        strOptString3 = jsonValue8.optString();
                        if (strOptString3 == null) {
                            throw new NullPointerException(str);
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString3 = jsonValue8.optString();
                        if (strOptString3 == null) {
                            throw new NullPointerException(str);
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        strOptString3 = (String) Boolean.valueOf(jsonValue8.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        strOptString3 = (String) Long.valueOf(jsonValue8.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        strOptString3 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        strOptString3 = (String) Double.valueOf(jsonValue8.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        strOptString3 = (String) Float.valueOf(jsonValue8.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        strOptString3 = (String) Integer.valueOf(jsonValue8.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        strOptString3 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        JsonList jsonListOptList3 = jsonValue8.optList();
                        if (jsonListOptList3 == null) {
                            throw new NullPointerException(str);
                        }
                        strOptString3 = (String) jsonListOptList3;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        JsonMap jsonMapOptMap3 = jsonValue8.optMap();
                        if (jsonMapOptMap3 == null) {
                            throw new NullPointerException(str);
                        }
                        strOptString3 = (String) jsonMapOptMap3;
                    } else {
                        if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + LiveUpdateRequest.DISMISSAL_TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        String jsonValue9 = jsonValue8.toJsonValue();
                        if (jsonValue9 == null) {
                            throw new NullPointerException(str);
                        }
                        strOptString3 = jsonValue9;
                    }
                }
                return new End(strOptString, jsonValue2, lValueOf, strOptString3 != null ? Long.valueOf(DateUtils.parseIso8601(strOptString3)) : null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public End(@NotNull String str, @Nullable JsonMap jsonMap, @Nullable Long l, @Nullable Long l2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "name");
            this.name = str;
            this.content = jsonMap;
            this.timestamp = l;
            this.dismissalTimestamp = l2;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000eJD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006#"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Start;", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest;", "name", "", LiveUpdateRequest.TYPE, LiveUpdateRequest.CONTENT, "Lcom/urbanairship/json/JsonMap;", LiveUpdateRequest.TIMESTAMP, "", LiveUpdateRequest.DISMISSAL_TIMESTAMP, "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/json/JsonMap;Ljava/lang/Long;Ljava/lang/Long;)V", "getContent", "()Lcom/urbanairship/json/JsonMap;", "getDismissalTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "()Ljava/lang/String;", "getTimestamp", "getType", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/json/JsonMap;Ljava/lang/Long;Ljava/lang/Long;)Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Start;", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Start extends LiveUpdateRequest {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final JsonMap content;
        private final Long dismissalTimestamp;
        private final String name;
        private final Long timestamp;
        private final String type;

        public static /* synthetic */ Start copy$default(Start start, String str, String str2, JsonMap jsonMap, Long l, Long l2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = start.name;
            }
            if ((i & 2) != 0) {
                str2 = start.type;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                jsonMap = start.content;
            }
            JsonMap jsonMap2 = jsonMap;
            if ((i & 8) != 0) {
                l = start.timestamp;
            }
            Long l3 = l;
            if ((i & 16) != 0) {
                l2 = start.dismissalTimestamp;
            }
            return start.copy(str, str3, jsonMap2, l3, l2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonMap getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getTimestamp() {
            return this.timestamp;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getDismissalTimestamp() {
            return this.dismissalTimestamp;
        }

        @NotNull
        public final Start copy(@NotNull String name, @NotNull String type, @NotNull JsonMap content, @Nullable Long timestamp, @Nullable Long dismissalTimestamp) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, LiveUpdateRequest.TYPE);
            Intrinsics.checkNotNullParameter(content, LiveUpdateRequest.CONTENT);
            return new Start(name, type, content, timestamp, dismissalTimestamp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Start)) {
                return false;
            }
            Start start = (Start) other;
            return Intrinsics.areEqual(this.name, start.name) && Intrinsics.areEqual(this.type, start.type) && Intrinsics.areEqual(this.content, start.content) && Intrinsics.areEqual(this.timestamp, start.timestamp) && Intrinsics.areEqual(this.dismissalTimestamp, start.dismissalTimestamp);
        }

        public int hashCode() {
            int iHashCode = ((((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + this.content.hashCode()) * 31;
            Long l = this.timestamp;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.dismissalTimestamp;
            return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Start(name=" + this.name + ", type=" + this.type + ", content=" + this.content + ", timestamp=" + this.timestamp + ", dismissalTimestamp=" + this.dismissalTimestamp + ")";
        }

        public /* synthetic */ Start(String str, String str2, JsonMap jsonMap, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, jsonMap, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2);
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final JsonMap getContent() {
            return this.content;
        }

        @Nullable
        public final Long getTimestamp() {
            return this.timestamp;
        }

        @Nullable
        public final Long getDismissalTimestamp() {
            return this.dismissalTimestamp;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Start$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Start;", "jsonValue", "Lcom/urbanairship/json/JsonValue;", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLiveUpdatesManagerProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveUpdatesManagerProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Start$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,173:1\n44#2,15:174\n44#2,15:189\n44#2,15:204\n79#2,16:219\n79#2,16:235\n*S KotlinDebug\n*F\n+ 1 LiveUpdatesManagerProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$Start$Companion\n*L\n137#1:174,15\n138#1:189,15\n139#1:204,15\n140#1:219,16\n143#1:235,16\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            /* JADX WARN: Code duplicated, block: B:100:0x0262  */
            /* JADX WARN: Code duplicated, block: B:101:0x0266  */
            /* JADX WARN: Code duplicated, block: B:103:0x026c  */
            /* JADX WARN: Code duplicated, block: B:105:0x0276  */
            /* JADX WARN: Code duplicated, block: B:107:0x027c  */
            /* JADX WARN: Code duplicated, block: B:108:0x0280  */
            /* JADX WARN: Code duplicated, block: B:110:0x0286  */
            /* JADX WARN: Code duplicated, block: B:112:0x0290  */
            /* JADX WARN: Code duplicated, block: B:114:0x0296  */
            /* JADX WARN: Code duplicated, block: B:117:0x02a2  */
            /* JADX WARN: Code duplicated, block: B:119:0x02b2  */
            /* JADX WARN: Code duplicated, block: B:121:0x02b8  */
            /* JADX WARN: Code duplicated, block: B:123:0x02bf  */
            /* JADX WARN: Code duplicated, block: B:125:0x02c5  */
            /* JADX WARN: Code duplicated, block: B:127:0x02cf  */
            /* JADX WARN: Code duplicated, block: B:129:0x02d5  */
            /* JADX WARN: Code duplicated, block: B:130:0x02d8  */
            /* JADX WARN: Code duplicated, block: B:132:0x02de  */
            /* JADX WARN: Code duplicated, block: B:134:0x02ea  */
            /* JADX WARN: Code duplicated, block: B:135:0x02f6  */
            /* JADX WARN: Code duplicated, block: B:137:0x0302  */
            /* JADX WARN: Code duplicated, block: B:139:0x0313  */
            /* JADX WARN: Code duplicated, block: B:141:0x0320  */
            /* JADX WARN: Code duplicated, block: B:142:0x032f  */
            /* JADX WARN: Code duplicated, block: B:144:0x033b  */
            /* JADX WARN: Code duplicated, block: B:145:0x0348  */
            /* JADX WARN: Code duplicated, block: B:147:0x0354  */
            /* JADX WARN: Code duplicated, block: B:148:0x0360  */
            /* JADX WARN: Code duplicated, block: B:150:0x036a  */
            /* JADX WARN: Code duplicated, block: B:151:0x0376  */
            /* JADX WARN: Code duplicated, block: B:153:0x0381  */
            /* JADX WARN: Code duplicated, block: B:154:0x0391  */
            /* JADX WARN: Code duplicated, block: B:156:0x039b  */
            /* JADX WARN: Code duplicated, block: B:158:0x03a1  */
            /* JADX WARN: Code duplicated, block: B:159:0x03a5  */
            /* JADX WARN: Code duplicated, block: B:161:0x03ab  */
            /* JADX WARN: Code duplicated, block: B:163:0x03b5  */
            /* JADX WARN: Code duplicated, block: B:166:0x03bd  */
            /* JADX WARN: Code duplicated, block: B:168:0x03c3  */
            /* JADX WARN: Code duplicated, block: B:170:0x03cd  */
            /* JADX WARN: Code duplicated, block: B:172:0x03d3  */
            /* JADX WARN: Code duplicated, block: B:175:0x03e0  */
            /* JADX WARN: Code duplicated, block: B:176:0x03e3  */
            /* JADX WARN: Code duplicated, block: B:178:0x03f1  */
            /* JADX WARN: Code duplicated, block: B:181:0x03f9  */
            /* JADX WARN: Code duplicated, block: B:183:0x03ff  */
            /* JADX WARN: Code duplicated, block: B:185:0x0409  */
            /* JADX WARN: Code duplicated, block: B:188:0x0411  */
            /* JADX WARN: Code duplicated, block: B:190:0x0417  */
            /* JADX WARN: Code duplicated, block: B:192:0x0423  */
            /* JADX WARN: Code duplicated, block: B:193:0x0430  */
            /* JADX WARN: Code duplicated, block: B:195:0x043c  */
            /* JADX WARN: Code duplicated, block: B:196:0x044a  */
            /* JADX WARN: Code duplicated, block: B:198:0x0456  */
            /* JADX WARN: Code duplicated, block: B:199:0x0466  */
            /* JADX WARN: Code duplicated, block: B:201:0x0472  */
            /* JADX WARN: Code duplicated, block: B:202:0x0480  */
            /* JADX WARN: Code duplicated, block: B:204:0x048c  */
            /* JADX WARN: Code duplicated, block: B:205:0x0499  */
            /* JADX WARN: Code duplicated, block: B:207:0x04a3 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Code duplicated, block: B:208:0x04b0  */
            /* JADX WARN: Code duplicated, block: B:213:0x04d2  */
            /* JADX WARN: Code duplicated, block: B:214:0x04e1  */
            /* JADX WARN: Code duplicated, block: B:216:0x04eb  */
            /* JADX WARN: Code duplicated, block: B:218:0x04f1  */
            /* JADX WARN: Code duplicated, block: B:219:0x04f4  */
            /* JADX WARN: Code duplicated, block: B:221:0x04fa  */
            /* JADX WARN: Code duplicated, block: B:223:0x0504  */
            /* JADX WARN: Code duplicated, block: B:225:0x050a  */
            /* JADX WARN: Code duplicated, block: B:226:0x050d  */
            /* JADX WARN: Code duplicated, block: B:228:0x0513  */
            /* JADX WARN: Code duplicated, block: B:230:0x051d  */
            /* JADX WARN: Code duplicated, block: B:232:0x0523  */
            /* JADX WARN: Code duplicated, block: B:234:0x0527  */
            /* JADX WARN: Code duplicated, block: B:235:0x0532  */
            /* JADX WARN: Code duplicated, block: B:238:0x053c  */
            /* JADX WARN: Code duplicated, block: B:239:0x053f  */
            /* JADX WARN: Code duplicated, block: B:241:0x054d  */
            /* JADX WARN: Code duplicated, block: B:244:0x0555  */
            /* JADX WARN: Code duplicated, block: B:246:0x055b  */
            /* JADX WARN: Code duplicated, block: B:248:0x0565  */
            /* JADX WARN: Code duplicated, block: B:251:0x056d  */
            /* JADX WARN: Code duplicated, block: B:253:0x0573  */
            /* JADX WARN: Code duplicated, block: B:255:0x057f  */
            /* JADX WARN: Code duplicated, block: B:256:0x058c  */
            /* JADX WARN: Code duplicated, block: B:258:0x0598  */
            /* JADX WARN: Code duplicated, block: B:259:0x05a6  */
            /* JADX WARN: Code duplicated, block: B:261:0x05b2  */
            /* JADX WARN: Code duplicated, block: B:262:0x05c2  */
            /* JADX WARN: Code duplicated, block: B:264:0x05ce  */
            /* JADX WARN: Code duplicated, block: B:265:0x05dc  */
            /* JADX WARN: Code duplicated, block: B:267:0x05e8  */
            /* JADX WARN: Code duplicated, block: B:268:0x05f5  */
            /* JADX WARN: Code duplicated, block: B:270:0x05ff A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Code duplicated, block: B:271:0x060c  */
            /* JADX WARN: Code duplicated, block: B:276:0x062e  */
            /* JADX WARN: Code duplicated, block: B:277:0x063d  */
            /* JADX WARN: Code duplicated, block: B:279:0x0647  */
            /* JADX WARN: Code duplicated, block: B:281:0x064d  */
            /* JADX WARN: Code duplicated, block: B:282:0x0650  */
            /* JADX WARN: Code duplicated, block: B:284:0x0656  */
            /* JADX WARN: Code duplicated, block: B:286:0x0660  */
            /* JADX WARN: Code duplicated, block: B:288:0x0666  */
            /* JADX WARN: Code duplicated, block: B:289:0x0669  */
            /* JADX WARN: Code duplicated, block: B:291:0x066f  */
            /* JADX WARN: Code duplicated, block: B:293:0x0679  */
            /* JADX WARN: Code duplicated, block: B:295:0x067f  */
            /* JADX WARN: Code duplicated, block: B:297:0x0683  */
            /* JADX WARN: Code duplicated, block: B:298:0x068e  */
            /* JADX WARN: Code duplicated, block: B:301:0x0698  */
            /* JADX WARN: Code duplicated, block: B:303:0x069e  */
            /* JADX WARN: Code duplicated, block: B:305:0x06c2  */
            /* JADX WARN: Code duplicated, block: B:307:0x06c8  */
            /* JADX WARN: Code duplicated, block: B:309:0x06ec  */
            /* JADX WARN: Code duplicated, block: B:311:0x06f2  */
            /* JADX WARN: Code duplicated, block: B:313:0x0716  */
            /* JADX WARN: Code duplicated, block: B:315:0x0730  */
            /* JADX WARN: Code duplicated, block: B:317:0x0736  */
            /* JADX WARN: Code duplicated, block: B:319:0x075b  */
            /* JADX WARN: Code duplicated, block: B:61:0x016c  */
            /* JADX WARN: Code duplicated, block: B:63:0x017a  */
            /* JADX WARN: Code duplicated, block: B:66:0x0184  */
            /* JADX WARN: Code duplicated, block: B:68:0x018a  */
            /* JADX WARN: Code duplicated, block: B:70:0x0194  */
            /* JADX WARN: Code duplicated, block: B:73:0x019b  */
            /* JADX WARN: Code duplicated, block: B:75:0x01a1  */
            /* JADX WARN: Code duplicated, block: B:77:0x01ad  */
            /* JADX WARN: Code duplicated, block: B:78:0x01b9  */
            /* JADX WARN: Code duplicated, block: B:80:0x01c5  */
            /* JADX WARN: Code duplicated, block: B:81:0x01d2  */
            /* JADX WARN: Code duplicated, block: B:83:0x01de  */
            /* JADX WARN: Code duplicated, block: B:84:0x01ed  */
            /* JADX WARN: Code duplicated, block: B:86:0x01f9  */
            /* JADX WARN: Code duplicated, block: B:87:0x0207  */
            /* JADX WARN: Code duplicated, block: B:89:0x0213  */
            /* JADX WARN: Code duplicated, block: B:90:0x0220  */
            /* JADX WARN: Code duplicated, block: B:92:0x022a  */
            /* JADX WARN: Code duplicated, block: B:93:0x0237  */
            /* JADX WARN: Code duplicated, block: B:95:0x0242  */
            /* JADX WARN: Code duplicated, block: B:96:0x0252  */
            /* JADX WARN: Code duplicated, block: B:98:0x025c  */
            /* JADX WARN: Instruction removed from duplicated block: B:303:0x069e, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:307:0x06c8, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:311:0x06f2, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:313:0x0716, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:317:0x0736, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:319:0x075b, please report this as an issue */
            @NotNull
            public final Start fromJson(@NotNull JsonValue jsonValue) throws JsonException {
                Class cls;
                String str;
                String str2;
                String strOptString;
                JsonValue jsonValue2;
                KClass orCreateKotlinClass;
                String jsonValue3;
                String strOptString2;
                JsonMap jsonMapOptMap;
                JsonList jsonListOptList;
                String str3;
                JsonValue jsonValue4;
                KClass orCreateKotlinClass2;
                String str4;
                JsonMap jsonValue5;
                JsonMap jsonMapOptMap2;
                JsonList jsonListOptList2;
                JsonMap jsonMap;
                JsonMap jsonMap2;
                String strOptString3;
                JsonValue jsonValue6;
                KClass orCreateKotlinClass3;
                String jsonValue7;
                String strOptString4;
                JsonMap jsonMapOptMap3;
                JsonList jsonListOptList3;
                Long lValueOf;
                JsonValue jsonValue8;
                KClass orCreateKotlinClass4;
                String jsonValue9;
                String strOptString5;
                JsonMap jsonMapOptMap4;
                JsonList jsonListOptList4;
                Long lValueOf2;
                String strOptString6;
                Intrinsics.checkNotNullParameter(jsonValue, "jsonValue");
                JsonMap jsonMapRequireMap = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
                JsonValue jsonValue10 = jsonMapRequireMap.get("name");
                if (jsonValue10 == null) {
                    throw new JsonException("Missing required field: 'name" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString = jsonValue10.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            strOptString = (String) Boolean.valueOf(jsonValue10.getBoolean(false));
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                cls = ULong.class;
                                str = (String) Long.valueOf(jsonValue10.getLong(0L));
                            } else {
                                cls = ULong.class;
                                if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls))) {
                                    str = (String) ULong.box-impl(ULong.constructor-impl(jsonValue10.getLong(0L)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                    str = (String) Double.valueOf(jsonValue10.getDouble(0.0d));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    str = (String) Float.valueOf(jsonValue10.getFloat(0.0f));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                    str = (String) Integer.valueOf(jsonValue10.getInt(0));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                    str = (String) UInt.box-impl(UInt.constructor-impl(jsonValue10.getInt(0)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                    JsonList jsonListOptList5 = jsonValue10.optList();
                                    if (jsonListOptList5 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    str = (String) jsonListOptList5;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                    JsonMap jsonMapOptMap5 = jsonValue10.optMap();
                                    if (jsonMapOptMap5 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    str = (String) jsonMapOptMap5;
                                } else {
                                    if (!Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'name" + CoreConstants.SINGLE_QUOTE_CHAR);
                                    }
                                    String jsonValue11 = jsonValue10.toJsonValue();
                                    if (jsonValue11 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    str = jsonValue11;
                                }
                            }
                            str2 = str;
                        }
                        jsonValue2 = jsonMapRequireMap.get(LiveUpdateRequest.TYPE);
                        if (jsonValue2 != null) {
                            throw new JsonException("Missing required field: '" + LiveUpdateRequest.TYPE + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                            strOptString2 = jsonValue2.optString();
                            if (strOptString2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            strOptString2 = jsonValue2.optString();
                            if (strOptString2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            strOptString2 = (String) Boolean.valueOf(jsonValue2.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            strOptString2 = (String) Long.valueOf(jsonValue2.getLong(0L));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                            strOptString2 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue2.getLong(0L)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            strOptString2 = (String) Double.valueOf(jsonValue2.getDouble(0.0d));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                            strOptString2 = (String) Float.valueOf(jsonValue2.getFloat(0.0f));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                            strOptString2 = (String) Integer.valueOf(jsonValue2.getInt(0));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                            strOptString2 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue2.getInt(0)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            jsonListOptList = jsonValue2.optList();
                            if (jsonListOptList != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString2 = (String) jsonListOptList;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            jsonMapOptMap = jsonValue2.optMap();
                            if (jsonMapOptMap != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString2 = (String) jsonMapOptMap;
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + LiveUpdateRequest.TYPE + CoreConstants.SINGLE_QUOTE_CHAR);
                            }
                            jsonValue3 = jsonValue2.toJsonValue();
                            if (jsonValue3 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString2 = jsonValue3;
                        }
                        str3 = strOptString2;
                        jsonValue4 = jsonMapRequireMap.get(LiveUpdateRequest.CONTENT);
                        if (jsonValue4 != null) {
                            throw new JsonException("Missing required field: '" + LiveUpdateRequest.CONTENT + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                            strOptString6 = jsonValue4.optString();
                            if (strOptString6 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMap2 = (JsonMap) strOptString6;
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                    jsonMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                                } else {
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        str4 = "' for field '";
                                        jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                                    } else {
                                        str4 = "' for field '";
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                            jsonMapOptMap2 = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue4.getLong(0L)));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            jsonMapOptMap2 = (JsonMap) Double.valueOf(jsonValue4.getDouble(0.0d));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            jsonMapOptMap2 = (JsonMap) Float.valueOf(jsonValue4.getFloat(0.0f));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                            jsonMapOptMap2 = (JsonMap) Integer.valueOf(jsonValue4.getInt(0));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                            jsonMapOptMap2 = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue4.getInt(0)));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                            jsonListOptList2 = jsonValue4.optList();
                                            if (jsonListOptList2 != null) {
                                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                            }
                                            jsonMapOptMap2 = (JsonMap) jsonListOptList2;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                            jsonMapOptMap2 = jsonValue4.optMap();
                                            if (jsonMapOptMap2 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                            }
                                        } else {
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str4 + LiveUpdateRequest.CONTENT + CoreConstants.SINGLE_QUOTE_CHAR);
                                            }
                                            jsonValue5 = jsonValue4.toJsonValue();
                                            if (jsonValue5 != null) {
                                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                            }
                                            jsonMapOptMap2 = jsonValue5;
                                        }
                                    }
                                    jsonMap = jsonMapOptMap2;
                                }
                                jsonValue6 = jsonMapRequireMap.get(LiveUpdateRequest.TIMESTAMP);
                                if (jsonValue6 == null) {
                                    strOptString4 = null;
                                } else {
                                    orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                        strOptString4 = jsonValue6.optString();
                                        if (strOptString4 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                        strOptString4 = jsonValue6.optString();
                                        if (strOptString4 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        strOptString4 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        strOptString4 = (String) Long.valueOf(jsonValue6.getLong(0L));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                        strOptString4 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                        strOptString4 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                        strOptString4 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                                    } else if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                        strOptString4 = (String) Integer.valueOf(jsonValue6.getInt(0));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                        strOptString4 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                        jsonListOptList3 = jsonValue6.optList();
                                        if (jsonListOptList3 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        strOptString4 = (String) jsonListOptList3;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                        jsonMapOptMap3 = jsonValue6.optMap();
                                        if (jsonMapOptMap3 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        strOptString4 = (String) jsonMapOptMap3;
                                    } else {
                                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + LiveUpdateRequest.TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                        }
                                        jsonValue7 = jsonValue6.toJsonValue();
                                        if (jsonValue7 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        strOptString4 = jsonValue7;
                                    }
                                }
                                if (strOptString4 != null) {
                                    lValueOf = Long.valueOf(DateUtils.parseIso8601(strOptString4));
                                } else {
                                    lValueOf = null;
                                }
                                jsonValue8 = jsonMapRequireMap.get(LiveUpdateRequest.DISMISSAL_TIMESTAMP);
                                if (jsonValue8 == null) {
                                    strOptString5 = null;
                                } else {
                                    orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                                        strOptString5 = jsonValue8.optString();
                                        if (strOptString5 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                        strOptString5 = jsonValue8.optString();
                                        if (strOptString5 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        strOptString5 = (String) Boolean.valueOf(jsonValue8.getBoolean(false));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        strOptString5 = (String) Long.valueOf(jsonValue8.getLong(0L));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls))) {
                                        strOptString5 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                        strOptString5 = (String) Double.valueOf(jsonValue8.getDouble(0.0d));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                        strOptString5 = (String) Float.valueOf(jsonValue8.getFloat(0.0f));
                                    } else if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                        strOptString5 = (String) Integer.valueOf(jsonValue8.getInt(0));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                        strOptString5 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                        jsonListOptList4 = jsonValue8.optList();
                                        if (jsonListOptList4 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        strOptString5 = (String) jsonListOptList4;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                        jsonMapOptMap4 = jsonValue8.optMap();
                                        if (jsonMapOptMap4 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        strOptString5 = (String) jsonMapOptMap4;
                                    } else {
                                        if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + LiveUpdateRequest.DISMISSAL_TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                        }
                                        jsonValue9 = jsonValue8.toJsonValue();
                                        if (jsonValue9 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        strOptString5 = jsonValue9;
                                    }
                                }
                                if (strOptString5 != null) {
                                    lValueOf2 = Long.valueOf(DateUtils.parseIso8601(strOptString5));
                                } else {
                                    lValueOf2 = null;
                                }
                                return new Start(str2, str3, jsonMap, lValueOf, lValueOf2);
                            }
                            strOptString3 = jsonValue4.optString();
                            if (strOptString3 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMap2 = (JsonMap) strOptString3;
                        }
                        jsonMap = jsonMap2;
                        str4 = "' for field '";
                        jsonValue6 = jsonMapRequireMap.get(LiveUpdateRequest.TIMESTAMP);
                        if (jsonValue6 == null) {
                            strOptString4 = null;
                        } else {
                            orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString4 = jsonValue6.optString();
                                if (strOptString4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString4 = jsonValue6.optString();
                                if (strOptString4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                strOptString4 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                strOptString4 = (String) Long.valueOf(jsonValue6.getLong(0L));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                strOptString4 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                strOptString4 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                strOptString4 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                            } else if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                strOptString4 = (String) Integer.valueOf(jsonValue6.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                strOptString4 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                jsonListOptList3 = jsonValue6.optList();
                                if (jsonListOptList3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = (String) jsonListOptList3;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                jsonMapOptMap3 = jsonValue6.optMap();
                                if (jsonMapOptMap3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = (String) jsonMapOptMap3;
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + LiveUpdateRequest.TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                }
                                jsonValue7 = jsonValue6.toJsonValue();
                                if (jsonValue7 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = jsonValue7;
                            }
                        }
                        if (strOptString4 != null) {
                            lValueOf = Long.valueOf(DateUtils.parseIso8601(strOptString4));
                        } else {
                            lValueOf = null;
                        }
                        jsonValue8 = jsonMapRequireMap.get(LiveUpdateRequest.DISMISSAL_TIMESTAMP);
                        if (jsonValue8 == null) {
                            strOptString5 = null;
                        } else {
                            orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString5 = jsonValue8.optString();
                                if (strOptString5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString5 = jsonValue8.optString();
                                if (strOptString5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                strOptString5 = (String) Boolean.valueOf(jsonValue8.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                strOptString5 = (String) Long.valueOf(jsonValue8.getLong(0L));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls))) {
                                strOptString5 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                strOptString5 = (String) Double.valueOf(jsonValue8.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                strOptString5 = (String) Float.valueOf(jsonValue8.getFloat(0.0f));
                            } else if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                strOptString5 = (String) Integer.valueOf(jsonValue8.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                strOptString5 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                jsonListOptList4 = jsonValue8.optList();
                                if (jsonListOptList4 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString5 = (String) jsonListOptList4;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                jsonMapOptMap4 = jsonValue8.optMap();
                                if (jsonMapOptMap4 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString5 = (String) jsonMapOptMap4;
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + LiveUpdateRequest.DISMISSAL_TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                }
                                jsonValue9 = jsonValue8.toJsonValue();
                                if (jsonValue9 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString5 = jsonValue9;
                            }
                        }
                        if (strOptString5 != null) {
                            lValueOf2 = Long.valueOf(DateUtils.parseIso8601(strOptString5));
                        } else {
                            lValueOf2 = null;
                        }
                        return new Start(str2, str3, jsonMap, lValueOf, lValueOf2);
                    }
                    strOptString = jsonValue10.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
                str2 = strOptString;
                cls = ULong.class;
                jsonValue2 = jsonMapRequireMap.get(LiveUpdateRequest.TYPE);
                if (jsonValue2 != null) {
                    throw new JsonException("Missing required field: '" + LiveUpdateRequest.TYPE + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString2 = jsonValue2.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString2 = jsonValue2.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString2 = (String) Boolean.valueOf(jsonValue2.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString2 = (String) Long.valueOf(jsonValue2.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                    strOptString2 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue2.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString2 = (String) Double.valueOf(jsonValue2.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString2 = (String) Float.valueOf(jsonValue2.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString2 = (String) Integer.valueOf(jsonValue2.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString2 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue2.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList = jsonValue2.optList();
                    if (jsonListOptList != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) jsonListOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap = jsonValue2.optMap();
                    if (jsonMapOptMap != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) jsonMapOptMap;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + LiveUpdateRequest.TYPE + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    jsonValue3 = jsonValue2.toJsonValue();
                    if (jsonValue3 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = jsonValue3;
                }
                str3 = strOptString2;
                jsonValue4 = jsonMapRequireMap.get(LiveUpdateRequest.CONTENT);
                if (jsonValue4 != null) {
                    throw new JsonException("Missing required field: '" + LiveUpdateRequest.CONTENT + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString6 = jsonValue4.optString();
                    if (strOptString6 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMap2 = (JsonMap) strOptString6;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            jsonMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                str4 = "' for field '";
                                jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                            } else {
                                str4 = "' for field '";
                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                    jsonMapOptMap2 = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue4.getLong(0L)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                    jsonMapOptMap2 = (JsonMap) Double.valueOf(jsonValue4.getDouble(0.0d));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    jsonMapOptMap2 = (JsonMap) Float.valueOf(jsonValue4.getFloat(0.0f));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                    jsonMapOptMap2 = (JsonMap) Integer.valueOf(jsonValue4.getInt(0));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                    jsonMapOptMap2 = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue4.getInt(0)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                    jsonListOptList2 = jsonValue4.optList();
                                    if (jsonListOptList2 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                    jsonMapOptMap2 = (JsonMap) jsonListOptList2;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                    jsonMapOptMap2 = jsonValue4.optMap();
                                    if (jsonMapOptMap2 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else {
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str4 + LiveUpdateRequest.CONTENT + CoreConstants.SINGLE_QUOTE_CHAR);
                                    }
                                    jsonValue5 = jsonValue4.toJsonValue();
                                    if (jsonValue5 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                    jsonMapOptMap2 = jsonValue5;
                                }
                            }
                            jsonMap = jsonMapOptMap2;
                        }
                        jsonValue6 = jsonMapRequireMap.get(LiveUpdateRequest.TIMESTAMP);
                        if (jsonValue6 == null) {
                            strOptString4 = null;
                        } else {
                            orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString4 = jsonValue6.optString();
                                if (strOptString4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString4 = jsonValue6.optString();
                                if (strOptString4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                strOptString4 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                strOptString4 = (String) Long.valueOf(jsonValue6.getLong(0L));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                strOptString4 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                strOptString4 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                strOptString4 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                            } else if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                strOptString4 = (String) Integer.valueOf(jsonValue6.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                strOptString4 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                jsonListOptList3 = jsonValue6.optList();
                                if (jsonListOptList3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = (String) jsonListOptList3;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                jsonMapOptMap3 = jsonValue6.optMap();
                                if (jsonMapOptMap3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = (String) jsonMapOptMap3;
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + LiveUpdateRequest.TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                }
                                jsonValue7 = jsonValue6.toJsonValue();
                                if (jsonValue7 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString4 = jsonValue7;
                            }
                        }
                        if (strOptString4 != null) {
                            lValueOf = Long.valueOf(DateUtils.parseIso8601(strOptString4));
                        } else {
                            lValueOf = null;
                        }
                        jsonValue8 = jsonMapRequireMap.get(LiveUpdateRequest.DISMISSAL_TIMESTAMP);
                        if (jsonValue8 == null) {
                            strOptString5 = null;
                        } else {
                            orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString5 = jsonValue8.optString();
                                if (strOptString5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString5 = jsonValue8.optString();
                                if (strOptString5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                strOptString5 = (String) Boolean.valueOf(jsonValue8.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                strOptString5 = (String) Long.valueOf(jsonValue8.getLong(0L));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls))) {
                                strOptString5 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                strOptString5 = (String) Double.valueOf(jsonValue8.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                strOptString5 = (String) Float.valueOf(jsonValue8.getFloat(0.0f));
                            } else if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                strOptString5 = (String) Integer.valueOf(jsonValue8.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                strOptString5 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                jsonListOptList4 = jsonValue8.optList();
                                if (jsonListOptList4 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString5 = (String) jsonListOptList4;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                jsonMapOptMap4 = jsonValue8.optMap();
                                if (jsonMapOptMap4 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString5 = (String) jsonMapOptMap4;
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + LiveUpdateRequest.DISMISSAL_TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                                }
                                jsonValue9 = jsonValue8.toJsonValue();
                                if (jsonValue9 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString5 = jsonValue9;
                            }
                        }
                        if (strOptString5 != null) {
                            lValueOf2 = Long.valueOf(DateUtils.parseIso8601(strOptString5));
                        } else {
                            lValueOf2 = null;
                        }
                        return new Start(str2, str3, jsonMap, lValueOf, lValueOf2);
                    }
                    strOptString3 = jsonValue4.optString();
                    if (strOptString3 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMap2 = (JsonMap) strOptString3;
                }
                jsonMap = jsonMap2;
                str4 = "' for field '";
                jsonValue6 = jsonMapRequireMap.get(LiveUpdateRequest.TIMESTAMP);
                if (jsonValue6 == null) {
                    strOptString4 = null;
                } else {
                    orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                        strOptString4 = jsonValue6.optString();
                        if (strOptString4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString4 = jsonValue6.optString();
                        if (strOptString4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        strOptString4 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        strOptString4 = (String) Long.valueOf(jsonValue6.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                        strOptString4 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        strOptString4 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        strOptString4 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                    } else if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        strOptString4 = (String) Integer.valueOf(jsonValue6.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        strOptString4 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        jsonListOptList3 = jsonValue6.optList();
                        if (jsonListOptList3 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString4 = (String) jsonListOptList3;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        jsonMapOptMap3 = jsonValue6.optMap();
                        if (jsonMapOptMap3 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString4 = (String) jsonMapOptMap3;
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + LiveUpdateRequest.TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        jsonValue7 = jsonValue6.toJsonValue();
                        if (jsonValue7 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString4 = jsonValue7;
                    }
                }
                if (strOptString4 != null) {
                    lValueOf = Long.valueOf(DateUtils.parseIso8601(strOptString4));
                } else {
                    lValueOf = null;
                }
                jsonValue8 = jsonMapRequireMap.get(LiveUpdateRequest.DISMISSAL_TIMESTAMP);
                if (jsonValue8 == null) {
                    strOptString5 = null;
                } else {
                    orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                        strOptString5 = jsonValue8.optString();
                        if (strOptString5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString5 = jsonValue8.optString();
                        if (strOptString5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        strOptString5 = (String) Boolean.valueOf(jsonValue8.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        strOptString5 = (String) Long.valueOf(jsonValue8.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls))) {
                        strOptString5 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        strOptString5 = (String) Double.valueOf(jsonValue8.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        strOptString5 = (String) Float.valueOf(jsonValue8.getFloat(0.0f));
                    } else if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        strOptString5 = (String) Integer.valueOf(jsonValue8.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        strOptString5 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        jsonListOptList4 = jsonValue8.optList();
                        if (jsonListOptList4 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString5 = (String) jsonListOptList4;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        jsonMapOptMap4 = jsonValue8.optMap();
                        if (jsonMapOptMap4 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString5 = (String) jsonMapOptMap4;
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + LiveUpdateRequest.DISMISSAL_TIMESTAMP + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        jsonValue9 = jsonValue8.toJsonValue();
                        if (jsonValue9 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString5 = jsonValue9;
                    }
                }
                if (strOptString5 != null) {
                    lValueOf2 = Long.valueOf(DateUtils.parseIso8601(strOptString5));
                } else {
                    lValueOf2 = null;
                }
                return new Start(str2, str3, jsonMap, lValueOf, lValueOf2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Start(@NotNull String str, @NotNull String str2, @NotNull JsonMap jsonMap, @Nullable Long l, @Nullable Long l2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(str2, LiveUpdateRequest.TYPE);
            Intrinsics.checkNotNullParameter(jsonMap, LiveUpdateRequest.CONTENT);
            this.name = str;
            this.type = str2;
            this.content = jsonMap;
            this.timestamp = l;
            this.dismissalTimestamp = l2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$List;", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest;", LiveUpdateRequest.TYPE, "", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class List extends LiveUpdateRequest {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final String type;

        public static /* synthetic */ List copy$default(List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = list.type;
            }
            return list.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final List copy(@NotNull String type) {
            Intrinsics.checkNotNullParameter(type, LiveUpdateRequest.TYPE);
            return new List(type);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof List) && Intrinsics.areEqual(this.type, ((List) other).type);
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "List(type=" + this.type + ")";
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$List$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$List;", "jsonValue", "Lcom/urbanairship/json/JsonValue;", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLiveUpdatesManagerProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveUpdatesManagerProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$List$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,173:1\n44#2,15:174\n*S KotlinDebug\n*F\n+ 1 LiveUpdatesManagerProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/LiveUpdateRequest$List$Companion\n*L\n159#1:174,15\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            @NotNull
            public final List fromJson(@NotNull JsonValue jsonValue) throws JsonException {
                String strOptString;
                Intrinsics.checkNotNullParameter(jsonValue, "jsonValue");
                JsonMap jsonMapRequireMap = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
                JsonValue jsonValue2 = jsonMapRequireMap.get(LiveUpdateRequest.TYPE);
                if (jsonValue2 == null) {
                    throw new JsonException("Missing required field: '" + LiveUpdateRequest.TYPE + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString = jsonValue2.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString = jsonValue2.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString = (String) Boolean.valueOf(jsonValue2.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString = (String) Long.valueOf(jsonValue2.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString = (String) ULong.box-impl(ULong.constructor-impl(jsonValue2.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString = (String) Double.valueOf(jsonValue2.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString = (String) Float.valueOf(jsonValue2.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString = (String) Integer.valueOf(jsonValue2.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString = (String) UInt.box-impl(UInt.constructor-impl(jsonValue2.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    JsonList jsonListOptList = jsonValue2.optList();
                    if (jsonListOptList == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonListOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    JsonMap jsonMapOptMap = jsonValue2.optMap();
                    if (jsonMapOptMap == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonMapOptMap;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + LiveUpdateRequest.TYPE + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    String jsonValue3 = jsonValue2.toJsonValue();
                    if (jsonValue3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = jsonValue3;
                }
                return new List(strOptString);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public List(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, LiveUpdateRequest.TYPE);
            this.type = str;
        }
    }

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
