package com.urbanairship.android.layout.property;

import com.google.firebase.messaging.Constants;
import com.tagcommander.lib.p000serverside.ETCPaymentMethod;
import com.urbanairship.actions.EnableFeatureAction;
import com.urbanairship.android.layout.info.Identifiable;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00072\u00020\u0001:\u0004\u0007\b\t\nB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/urbanairship/android/layout/property/PagerGesture;", "Lcom/urbanairship/android/layout/info/Identifiable;", "()V", "reportingMetadata", "Lcom/urbanairship/json/JsonValue;", "getReportingMetadata", "()Lcom/urbanairship/json/JsonValue;", "Companion", "Hold", "Swipe", "Tap", "Lcom/urbanairship/android/layout/property/PagerGesture$Hold;", "Lcom/urbanairship/android/layout/property/PagerGesture$Swipe;", "Lcom/urbanairship/android/layout/property/PagerGesture$Tap;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class PagerGesture implements Identifiable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ PagerGesture(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public abstract JsonValue getReportingMetadata();

    private PagerGesture() {
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/urbanairship/android/layout/property/PagerGesture$Tap;", "Lcom/urbanairship/android/layout/property/PagerGesture;", "identifier", "", "reportingMetadata", "Lcom/urbanairship/json/JsonValue;", EnableFeatureAction.FEATURE_LOCATION, "Lcom/urbanairship/android/layout/property/GestureLocation;", "behavior", "Lcom/urbanairship/android/layout/property/PagerGestureBehavior;", "(Ljava/lang/String;Lcom/urbanairship/json/JsonValue;Lcom/urbanairship/android/layout/property/GestureLocation;Lcom/urbanairship/android/layout/property/PagerGestureBehavior;)V", "getBehavior", "()Lcom/urbanairship/android/layout/property/PagerGestureBehavior;", "getIdentifier", "()Ljava/lang/String;", "getLocation", "()Lcom/urbanairship/android/layout/property/GestureLocation;", "getReportingMetadata", "()Lcom/urbanairship/json/JsonValue;", "component1", "component2", "component3", "component4", "copy", "equals", "", ETCPaymentMethod.OTHER, "", "hashCode", "", "toString", "Companion", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Tap extends PagerGesture {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final PagerGestureBehavior behavior;
        private final String identifier;
        private final GestureLocation location;
        private final JsonValue reportingMetadata;

        public static /* synthetic */ Tap copy$default(Tap tap, String str, JsonValue jsonValue, GestureLocation gestureLocation, PagerGestureBehavior pagerGestureBehavior, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tap.identifier;
            }
            if ((i & 2) != 0) {
                jsonValue = tap.reportingMetadata;
            }
            if ((i & 4) != 0) {
                gestureLocation = tap.location;
            }
            if ((i & 8) != 0) {
                pagerGestureBehavior = tap.behavior;
            }
            return tap.copy(str, jsonValue, gestureLocation, pagerGestureBehavior);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonValue getReportingMetadata() {
            return this.reportingMetadata;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final GestureLocation getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PagerGestureBehavior getBehavior() {
            return this.behavior;
        }

        @NotNull
        public final Tap copy(@NotNull String identifier, @Nullable JsonValue reportingMetadata, @NotNull GestureLocation location, @NotNull PagerGestureBehavior behavior) {
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            Intrinsics.checkNotNullParameter(location, EnableFeatureAction.FEATURE_LOCATION);
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            return new Tap(identifier, reportingMetadata, location, behavior);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tap)) {
                return false;
            }
            Tap tap = (Tap) other;
            return Intrinsics.areEqual(this.identifier, tap.identifier) && Intrinsics.areEqual(this.reportingMetadata, tap.reportingMetadata) && this.location == tap.location && Intrinsics.areEqual(this.behavior, tap.behavior);
        }

        public int hashCode() {
            int iHashCode = this.identifier.hashCode() * 31;
            JsonValue jsonValue = this.reportingMetadata;
            return ((((iHashCode + (jsonValue == null ? 0 : jsonValue.hashCode())) * 31) + this.location.hashCode()) * 31) + this.behavior.hashCode();
        }

        @NotNull
        public String toString() {
            return "Tap(identifier=" + this.identifier + ", reportingMetadata=" + this.reportingMetadata + ", location=" + this.location + ", behavior=" + this.behavior + ')';
        }

        @Override // com.urbanairship.android.layout.info.Identifiable
        @NotNull
        public String getIdentifier() {
            return this.identifier;
        }

        @Override // com.urbanairship.android.layout.property.PagerGesture
        @Nullable
        public JsonValue getReportingMetadata() {
            return this.reportingMetadata;
        }

        @NotNull
        public final GestureLocation getLocation() {
            return this.location;
        }

        @NotNull
        public final PagerGestureBehavior getBehavior() {
            return this.behavior;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/property/PagerGesture$Tap$Companion;", "", "()V", Constants.MessagePayloadKeys.FROM, "Lcom/urbanairship/android/layout/property/PagerGesture$Tap;", "json", "Lcom/urbanairship/json/JsonMap;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPagerGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerGestures.kt\ncom/urbanairship/android/layout/property/PagerGesture$Tap$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,163:1\n44#2,15:164\n79#2,16:179\n44#2,15:195\n44#2,15:210\n*S KotlinDebug\n*F\n+ 1 PagerGestures.kt\ncom/urbanairship/android/layout/property/PagerGesture$Tap$Companion\n*L\n23#1:164,15\n24#1:179,16\n25#1:195,15\n26#1:210,15\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            /* JADX WARN: Code duplicated, block: B:121:0x02b0  */
            /* JADX WARN: Code duplicated, block: B:123:0x02be  */
            /* JADX WARN: Code duplicated, block: B:126:0x02c8  */
            /* JADX WARN: Code duplicated, block: B:128:0x02ce  */
            /* JADX WARN: Code duplicated, block: B:130:0x02d8  */
            /* JADX WARN: Code duplicated, block: B:133:0x02df  */
            /* JADX WARN: Code duplicated, block: B:135:0x02e5  */
            /* JADX WARN: Code duplicated, block: B:137:0x02f1  */
            /* JADX WARN: Code duplicated, block: B:138:0x02fe  */
            /* JADX WARN: Code duplicated, block: B:140:0x030a  */
            /* JADX WARN: Code duplicated, block: B:141:0x031b  */
            /* JADX WARN: Code duplicated, block: B:143:0x0327  */
            /* JADX WARN: Code duplicated, block: B:144:0x033a  */
            /* JADX WARN: Code duplicated, block: B:146:0x0346  */
            /* JADX WARN: Code duplicated, block: B:147:0x0355  */
            /* JADX WARN: Code duplicated, block: B:149:0x0361  */
            /* JADX WARN: Code duplicated, block: B:150:0x036f  */
            /* JADX WARN: Code duplicated, block: B:152:0x0379  */
            /* JADX WARN: Code duplicated, block: B:153:0x0386  */
            /* JADX WARN: Code duplicated, block: B:155:0x0391  */
            /* JADX WARN: Code duplicated, block: B:156:0x03a1  */
            /* JADX WARN: Code duplicated, block: B:158:0x03ab  */
            /* JADX WARN: Code duplicated, block: B:160:0x03b1  */
            /* JADX WARN: Code duplicated, block: B:161:0x03b4  */
            /* JADX WARN: Code duplicated, block: B:163:0x03ba  */
            /* JADX WARN: Code duplicated, block: B:165:0x03c4  */
            /* JADX WARN: Code duplicated, block: B:167:0x03ca  */
            /* JADX WARN: Code duplicated, block: B:168:0x03cd  */
            /* JADX WARN: Code duplicated, block: B:170:0x03d3  */
            /* JADX WARN: Code duplicated, block: B:172:0x03dd  */
            /* JADX WARN: Code duplicated, block: B:174:0x03e3  */
            /* JADX WARN: Code duplicated, block: B:177:0x03f3  */
            /* JADX WARN: Code duplicated, block: B:179:0x0403  */
            /* JADX WARN: Code duplicated, block: B:181:0x0409  */
            /* JADX WARN: Code duplicated, block: B:182:0x040d  */
            /* JADX WARN: Code duplicated, block: B:184:0x0413  */
            /* JADX WARN: Code duplicated, block: B:186:0x041d  */
            /* JADX WARN: Code duplicated, block: B:188:0x0423  */
            /* JADX WARN: Code duplicated, block: B:189:0x0427  */
            /* JADX WARN: Code duplicated, block: B:191:0x042d  */
            /* JADX WARN: Code duplicated, block: B:193:0x0439  */
            /* JADX WARN: Code duplicated, block: B:194:0x0446  */
            /* JADX WARN: Code duplicated, block: B:196:0x0452  */
            /* JADX WARN: Code duplicated, block: B:197:0x0460  */
            /* JADX WARN: Code duplicated, block: B:199:0x046e  */
            /* JADX WARN: Code duplicated, block: B:200:0x047e  */
            /* JADX WARN: Code duplicated, block: B:202:0x048a  */
            /* JADX WARN: Code duplicated, block: B:203:0x0498  */
            /* JADX WARN: Code duplicated, block: B:205:0x04a4  */
            /* JADX WARN: Code duplicated, block: B:206:0x04b1  */
            /* JADX WARN: Code duplicated, block: B:208:0x04bb  */
            /* JADX WARN: Code duplicated, block: B:209:0x04c7  */
            /* JADX WARN: Code duplicated, block: B:211:0x04d2  */
            /* JADX WARN: Code duplicated, block: B:212:0x04e1  */
            /* JADX WARN: Code duplicated, block: B:214:0x04eb  */
            /* JADX WARN: Code duplicated, block: B:216:0x04f1  */
            /* JADX WARN: Code duplicated, block: B:217:0x04f4  */
            /* JADX WARN: Code duplicated, block: B:219:0x04fa  */
            /* JADX WARN: Code duplicated, block: B:221:0x0504  */
            /* JADX WARN: Code duplicated, block: B:224:0x050b  */
            /* JADX WARN: Code duplicated, block: B:226:0x0511  */
            /* JADX WARN: Code duplicated, block: B:228:0x051b  */
            /* JADX WARN: Code duplicated, block: B:230:0x0521  */
            /* JADX WARN: Code duplicated, block: B:233:0x052b  */
            /* JADX WARN: Code duplicated, block: B:235:0x0531  */
            /* JADX WARN: Code duplicated, block: B:237:0x0557  */
            /* JADX WARN: Code duplicated, block: B:239:0x0573  */
            /* JADX WARN: Code duplicated, block: B:241:0x0579  */
            /* JADX WARN: Code duplicated, block: B:243:0x059e  */
            /* JADX WARN: Instruction removed from duplicated block: B:235:0x0531, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:237:0x0557, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:241:0x0579, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:243:0x059e, please report this as an issue */
            @NotNull
            public final Tap from(@NotNull JsonMap json) throws JsonException {
                String strOptString;
                String str;
                JsonValue jsonValue;
                GestureLocation.Companion companion;
                JsonValue jsonValue2;
                KClass orCreateKotlinClass;
                String str2;
                JsonValue jsonValue3;
                String strOptString2;
                JsonMap jsonMapOptMap;
                JsonList jsonListOptList;
                GestureLocation gestureLocationFrom;
                PagerGestureBehavior.Companion companion2;
                JsonValue jsonValue4;
                KClass orCreateKotlinClass2;
                JsonValue jsonValue5;
                JsonMap jsonMapOptMap2;
                JsonList jsonListOptList2;
                String strOptString3;
                String strOptString4;
                Intrinsics.checkNotNullParameter(json, "json");
                JsonValue jsonValue6 = json.get("identifier");
                if (jsonValue6 == null) {
                    throw new JsonException("Missing required field: 'identifier'");
                }
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString = jsonValue6.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString = jsonValue6.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString = (String) Long.valueOf(jsonValue6.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString = (String) Integer.valueOf(jsonValue6.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    JsonList jsonListOptList3 = jsonValue6.optList();
                    if (jsonListOptList3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonListOptList3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    JsonMap jsonMapOptMap3 = jsonValue6.optMap();
                    if (jsonMapOptMap3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonMapOptMap3;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'identifier'");
                    }
                    String jsonValue7 = jsonValue6.toJsonValue();
                    if (jsonValue7 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = jsonValue7;
                }
                JsonValue jsonValue8 = json.get("reporting_metadata");
                if (jsonValue8 == null) {
                    jsonValue = null;
                } else {
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(JsonValue.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                        String strOptString5 = jsonValue8.optString();
                        if (strOptString5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                        }
                        jsonValue = (JsonValue) strOptString5;
                    } else {
                        if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                jsonValue = (JsonValue) Boolean.valueOf(jsonValue8.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                str = "Missing required field: '";
                                jsonValue = (JsonValue) Long.valueOf(jsonValue8.getLong(0L));
                            } else {
                                str = "Missing required field: '";
                                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                                    jsonValue = (JsonValue) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                    jsonValue = (JsonValue) Double.valueOf(jsonValue8.getDouble(0.0d));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    jsonValue = (JsonValue) Float.valueOf(jsonValue8.getFloat(0.0f));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                    JsonValue jsonValue9 = (JsonValue) Integer.valueOf(jsonValue8.getInt(0));
                                    jsonValue = jsonValue9;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                    jsonValue = (JsonValue) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                    JsonList jsonListOptList4 = jsonValue8.optList();
                                    if (jsonListOptList4 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                    jsonValue = (JsonValue) jsonListOptList4;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                    JsonMap jsonMapOptMap4 = jsonValue8.optMap();
                                    if (jsonMapOptMap4 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                    jsonValue = (JsonValue) jsonMapOptMap4;
                                } else {
                                    if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                        throw new JsonException("Invalid type '" + JsonValue.class.getSimpleName() + "' for field 'reporting_metadata'");
                                    }
                                    jsonValue = jsonValue8.toJsonValue();
                                    if (jsonValue == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                }
                            }
                            companion = GestureLocation.INSTANCE;
                            jsonValue2 = json.get(EnableFeatureAction.FEATURE_LOCATION);
                            if (jsonValue2 != null) {
                                throw new JsonException(str + EnableFeatureAction.FEATURE_LOCATION + '\'');
                            }
                            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString2 = jsonValue2.optString();
                                if (strOptString2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        strOptString2 = (String) Boolean.valueOf(jsonValue2.getBoolean(false));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        str2 = str;
                                        strOptString2 = (String) Long.valueOf(jsonValue2.getLong(0L));
                                    } else {
                                        str2 = str;
                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                                throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + EnableFeatureAction.FEATURE_LOCATION + '\'');
                                            }
                                            jsonValue3 = jsonValue2.toJsonValue();
                                            if (jsonValue3 != null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            strOptString2 = (String) jsonValue3;
                                        }
                                    }
                                    gestureLocationFrom = companion.from(strOptString2);
                                    companion2 = PagerGestureBehavior.INSTANCE;
                                    jsonValue4 = json.get("behavior");
                                    if (jsonValue4 != null) {
                                        throw new JsonException(str2 + "behavior'");
                                    }
                                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                        strOptString4 = jsonValue4.optString();
                                        if (strOptString4 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                        }
                                        jsonMapOptMap2 = (JsonMap) strOptString4;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                        strOptString3 = jsonValue4.optString();
                                        if (strOptString3 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                        }
                                        jsonMapOptMap2 = (JsonMap) strOptString3;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'behavior'");
                                        }
                                        jsonValue5 = jsonValue4.toJsonValue();
                                        if (jsonValue5 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                        }
                                        jsonMapOptMap2 = (JsonMap) jsonValue5;
                                    }
                                    return new Tap(strOptString, jsonValue, gestureLocationFrom, companion2.from(jsonMapOptMap2));
                                }
                                strOptString2 = jsonValue2.optString();
                                if (strOptString2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            }
                            str2 = str;
                            gestureLocationFrom = companion.from(strOptString2);
                            companion2 = PagerGestureBehavior.INSTANCE;
                            jsonValue4 = json.get("behavior");
                            if (jsonValue4 != null) {
                                throw new JsonException(str2 + "behavior'");
                            }
                            orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString4 = jsonValue4.optString();
                                if (strOptString4 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap2 = (JsonMap) strOptString4;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString3 = jsonValue4.optString();
                                if (strOptString3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap2 = (JsonMap) strOptString3;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'behavior'");
                                }
                                jsonValue5 = jsonValue4.toJsonValue();
                                if (jsonValue5 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap2 = (JsonMap) jsonValue5;
                            }
                            return new Tap(strOptString, jsonValue, gestureLocationFrom, companion2.from(jsonMapOptMap2));
                        }
                        String strOptString6 = jsonValue8.optString();
                        if (strOptString6 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                        }
                        jsonValue = (JsonValue) strOptString6;
                    }
                }
                str = "Missing required field: '";
                companion = GestureLocation.INSTANCE;
                jsonValue2 = json.get(EnableFeatureAction.FEATURE_LOCATION);
                if (jsonValue2 != null) {
                    throw new JsonException(str + EnableFeatureAction.FEATURE_LOCATION + '\'');
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString2 = jsonValue2.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            strOptString2 = (String) Boolean.valueOf(jsonValue2.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            str2 = str;
                            strOptString2 = (String) Long.valueOf(jsonValue2.getLong(0L));
                        } else {
                            str2 = str;
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + EnableFeatureAction.FEATURE_LOCATION + '\'');
                                }
                                jsonValue3 = jsonValue2.toJsonValue();
                                if (jsonValue3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString2 = (String) jsonValue3;
                            }
                        }
                        gestureLocationFrom = companion.from(strOptString2);
                        companion2 = PagerGestureBehavior.INSTANCE;
                        jsonValue4 = json.get("behavior");
                        if (jsonValue4 != null) {
                            throw new JsonException(str2 + "behavior'");
                        }
                        orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                            strOptString4 = jsonValue4.optString();
                            if (strOptString4 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap2 = (JsonMap) strOptString4;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            strOptString3 = jsonValue4.optString();
                            if (strOptString3 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap2 = (JsonMap) strOptString3;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'behavior'");
                            }
                            jsonValue5 = jsonValue4.toJsonValue();
                            if (jsonValue5 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap2 = (JsonMap) jsonValue5;
                        }
                        return new Tap(strOptString, jsonValue, gestureLocationFrom, companion2.from(jsonMapOptMap2));
                    }
                    strOptString2 = jsonValue2.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
                str2 = str;
                gestureLocationFrom = companion.from(strOptString2);
                companion2 = PagerGestureBehavior.INSTANCE;
                jsonValue4 = json.get("behavior");
                if (jsonValue4 != null) {
                    throw new JsonException(str2 + "behavior'");
                }
                orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString4 = jsonValue4.optString();
                    if (strOptString4 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap2 = (JsonMap) strOptString4;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString3 = jsonValue4.optString();
                    if (strOptString3 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap2 = (JsonMap) strOptString3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'behavior'");
                    }
                    jsonValue5 = jsonValue4.toJsonValue();
                    if (jsonValue5 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap2 = (JsonMap) jsonValue5;
                }
                return new Tap(strOptString, jsonValue, gestureLocationFrom, companion2.from(jsonMapOptMap2));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Tap(@NotNull String str, @Nullable JsonValue jsonValue, @NotNull GestureLocation gestureLocation, @NotNull PagerGestureBehavior pagerGestureBehavior) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "identifier");
            Intrinsics.checkNotNullParameter(gestureLocation, EnableFeatureAction.FEATURE_LOCATION);
            Intrinsics.checkNotNullParameter(pagerGestureBehavior, "behavior");
            this.identifier = str;
            this.reportingMetadata = jsonValue;
            this.location = gestureLocation;
            this.behavior = pagerGestureBehavior;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/urbanairship/android/layout/property/PagerGesture$Swipe;", "Lcom/urbanairship/android/layout/property/PagerGesture;", "identifier", "", "reportingMetadata", "Lcom/urbanairship/json/JsonValue;", "direction", "Lcom/urbanairship/android/layout/property/GestureDirection;", "behavior", "Lcom/urbanairship/android/layout/property/PagerGestureBehavior;", "(Ljava/lang/String;Lcom/urbanairship/json/JsonValue;Lcom/urbanairship/android/layout/property/GestureDirection;Lcom/urbanairship/android/layout/property/PagerGestureBehavior;)V", "getBehavior", "()Lcom/urbanairship/android/layout/property/PagerGestureBehavior;", "getDirection", "()Lcom/urbanairship/android/layout/property/GestureDirection;", "getIdentifier", "()Ljava/lang/String;", "getReportingMetadata", "()Lcom/urbanairship/json/JsonValue;", "component1", "component2", "component3", "component4", "copy", "equals", "", ETCPaymentMethod.OTHER, "", "hashCode", "", "toString", "Companion", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Swipe extends PagerGesture {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final PagerGestureBehavior behavior;
        private final GestureDirection direction;
        private final String identifier;
        private final JsonValue reportingMetadata;

        public static /* synthetic */ Swipe copy$default(Swipe swipe, String str, JsonValue jsonValue, GestureDirection gestureDirection, PagerGestureBehavior pagerGestureBehavior, int i, Object obj) {
            if ((i & 1) != 0) {
                str = swipe.identifier;
            }
            if ((i & 2) != 0) {
                jsonValue = swipe.reportingMetadata;
            }
            if ((i & 4) != 0) {
                gestureDirection = swipe.direction;
            }
            if ((i & 8) != 0) {
                pagerGestureBehavior = swipe.behavior;
            }
            return swipe.copy(str, jsonValue, gestureDirection, pagerGestureBehavior);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonValue getReportingMetadata() {
            return this.reportingMetadata;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final GestureDirection getDirection() {
            return this.direction;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PagerGestureBehavior getBehavior() {
            return this.behavior;
        }

        @NotNull
        public final Swipe copy(@NotNull String identifier, @Nullable JsonValue reportingMetadata, @NotNull GestureDirection direction, @NotNull PagerGestureBehavior behavior) {
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            Intrinsics.checkNotNullParameter(direction, "direction");
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            return new Swipe(identifier, reportingMetadata, direction, behavior);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Swipe)) {
                return false;
            }
            Swipe swipe = (Swipe) other;
            return Intrinsics.areEqual(this.identifier, swipe.identifier) && Intrinsics.areEqual(this.reportingMetadata, swipe.reportingMetadata) && this.direction == swipe.direction && Intrinsics.areEqual(this.behavior, swipe.behavior);
        }

        public int hashCode() {
            int iHashCode = this.identifier.hashCode() * 31;
            JsonValue jsonValue = this.reportingMetadata;
            return ((((iHashCode + (jsonValue == null ? 0 : jsonValue.hashCode())) * 31) + this.direction.hashCode()) * 31) + this.behavior.hashCode();
        }

        @NotNull
        public String toString() {
            return "Swipe(identifier=" + this.identifier + ", reportingMetadata=" + this.reportingMetadata + ", direction=" + this.direction + ", behavior=" + this.behavior + ')';
        }

        @Override // com.urbanairship.android.layout.info.Identifiable
        @NotNull
        public String getIdentifier() {
            return this.identifier;
        }

        @Override // com.urbanairship.android.layout.property.PagerGesture
        @Nullable
        public JsonValue getReportingMetadata() {
            return this.reportingMetadata;
        }

        @NotNull
        public final GestureDirection getDirection() {
            return this.direction;
        }

        @NotNull
        public final PagerGestureBehavior getBehavior() {
            return this.behavior;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/property/PagerGesture$Swipe$Companion;", "", "()V", Constants.MessagePayloadKeys.FROM, "Lcom/urbanairship/android/layout/property/PagerGesture$Swipe;", "json", "Lcom/urbanairship/json/JsonMap;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPagerGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerGestures.kt\ncom/urbanairship/android/layout/property/PagerGesture$Swipe$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,163:1\n44#2,15:164\n79#2,16:179\n44#2,15:195\n44#2,15:210\n*S KotlinDebug\n*F\n+ 1 PagerGestures.kt\ncom/urbanairship/android/layout/property/PagerGesture$Swipe$Companion\n*L\n39#1:164,15\n40#1:179,16\n41#1:195,15\n42#1:210,15\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            /* JADX WARN: Code duplicated, block: B:121:0x02b0  */
            /* JADX WARN: Code duplicated, block: B:123:0x02be  */
            /* JADX WARN: Code duplicated, block: B:126:0x02c8  */
            /* JADX WARN: Code duplicated, block: B:128:0x02ce  */
            /* JADX WARN: Code duplicated, block: B:130:0x02d8  */
            /* JADX WARN: Code duplicated, block: B:133:0x02df  */
            /* JADX WARN: Code duplicated, block: B:135:0x02e5  */
            /* JADX WARN: Code duplicated, block: B:137:0x02f1  */
            /* JADX WARN: Code duplicated, block: B:138:0x02fe  */
            /* JADX WARN: Code duplicated, block: B:140:0x030a  */
            /* JADX WARN: Code duplicated, block: B:141:0x031b  */
            /* JADX WARN: Code duplicated, block: B:143:0x0327  */
            /* JADX WARN: Code duplicated, block: B:144:0x033a  */
            /* JADX WARN: Code duplicated, block: B:146:0x0346  */
            /* JADX WARN: Code duplicated, block: B:147:0x0355  */
            /* JADX WARN: Code duplicated, block: B:149:0x0361  */
            /* JADX WARN: Code duplicated, block: B:150:0x036f  */
            /* JADX WARN: Code duplicated, block: B:152:0x0379  */
            /* JADX WARN: Code duplicated, block: B:153:0x0386  */
            /* JADX WARN: Code duplicated, block: B:155:0x0391  */
            /* JADX WARN: Code duplicated, block: B:156:0x03a1  */
            /* JADX WARN: Code duplicated, block: B:158:0x03ab  */
            /* JADX WARN: Code duplicated, block: B:160:0x03b1  */
            /* JADX WARN: Code duplicated, block: B:161:0x03b4  */
            /* JADX WARN: Code duplicated, block: B:163:0x03ba  */
            /* JADX WARN: Code duplicated, block: B:165:0x03c4  */
            /* JADX WARN: Code duplicated, block: B:167:0x03ca  */
            /* JADX WARN: Code duplicated, block: B:168:0x03cd  */
            /* JADX WARN: Code duplicated, block: B:170:0x03d3  */
            /* JADX WARN: Code duplicated, block: B:172:0x03dd  */
            /* JADX WARN: Code duplicated, block: B:174:0x03e3  */
            /* JADX WARN: Code duplicated, block: B:177:0x03f3  */
            /* JADX WARN: Code duplicated, block: B:179:0x0403  */
            /* JADX WARN: Code duplicated, block: B:181:0x0409  */
            /* JADX WARN: Code duplicated, block: B:182:0x040d  */
            /* JADX WARN: Code duplicated, block: B:184:0x0413  */
            /* JADX WARN: Code duplicated, block: B:186:0x041d  */
            /* JADX WARN: Code duplicated, block: B:188:0x0423  */
            /* JADX WARN: Code duplicated, block: B:189:0x0427  */
            /* JADX WARN: Code duplicated, block: B:191:0x042d  */
            /* JADX WARN: Code duplicated, block: B:193:0x0439  */
            /* JADX WARN: Code duplicated, block: B:194:0x0446  */
            /* JADX WARN: Code duplicated, block: B:196:0x0452  */
            /* JADX WARN: Code duplicated, block: B:197:0x0460  */
            /* JADX WARN: Code duplicated, block: B:199:0x046e  */
            /* JADX WARN: Code duplicated, block: B:200:0x047e  */
            /* JADX WARN: Code duplicated, block: B:202:0x048a  */
            /* JADX WARN: Code duplicated, block: B:203:0x0498  */
            /* JADX WARN: Code duplicated, block: B:205:0x04a4  */
            /* JADX WARN: Code duplicated, block: B:206:0x04b1  */
            /* JADX WARN: Code duplicated, block: B:208:0x04bb  */
            /* JADX WARN: Code duplicated, block: B:209:0x04c7  */
            /* JADX WARN: Code duplicated, block: B:211:0x04d2  */
            /* JADX WARN: Code duplicated, block: B:212:0x04e1  */
            /* JADX WARN: Code duplicated, block: B:214:0x04eb  */
            /* JADX WARN: Code duplicated, block: B:216:0x04f1  */
            /* JADX WARN: Code duplicated, block: B:217:0x04f4  */
            /* JADX WARN: Code duplicated, block: B:219:0x04fa  */
            /* JADX WARN: Code duplicated, block: B:221:0x0504  */
            /* JADX WARN: Code duplicated, block: B:224:0x050b  */
            /* JADX WARN: Code duplicated, block: B:226:0x0511  */
            /* JADX WARN: Code duplicated, block: B:228:0x051b  */
            /* JADX WARN: Code duplicated, block: B:230:0x0521  */
            /* JADX WARN: Code duplicated, block: B:233:0x052b  */
            /* JADX WARN: Code duplicated, block: B:235:0x0531  */
            /* JADX WARN: Code duplicated, block: B:237:0x0557  */
            /* JADX WARN: Code duplicated, block: B:239:0x0573  */
            /* JADX WARN: Code duplicated, block: B:241:0x0579  */
            /* JADX WARN: Code duplicated, block: B:243:0x059e  */
            /* JADX WARN: Instruction removed from duplicated block: B:235:0x0531, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:237:0x0557, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:241:0x0579, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:243:0x059e, please report this as an issue */
            @NotNull
            public final Swipe from(@NotNull JsonMap json) throws JsonException {
                String strOptString;
                String str;
                JsonValue jsonValue;
                GestureDirection.Companion companion;
                JsonValue jsonValue2;
                KClass orCreateKotlinClass;
                String str2;
                JsonValue jsonValue3;
                String strOptString2;
                JsonMap jsonMapOptMap;
                JsonList jsonListOptList;
                GestureDirection gestureDirectionFrom;
                PagerGestureBehavior.Companion companion2;
                JsonValue jsonValue4;
                KClass orCreateKotlinClass2;
                JsonValue jsonValue5;
                JsonMap jsonMapOptMap2;
                JsonList jsonListOptList2;
                String strOptString3;
                String strOptString4;
                Intrinsics.checkNotNullParameter(json, "json");
                JsonValue jsonValue6 = json.get("identifier");
                if (jsonValue6 == null) {
                    throw new JsonException("Missing required field: 'identifier'");
                }
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString = jsonValue6.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString = jsonValue6.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString = (String) Long.valueOf(jsonValue6.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString = (String) Integer.valueOf(jsonValue6.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    JsonList jsonListOptList3 = jsonValue6.optList();
                    if (jsonListOptList3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonListOptList3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    JsonMap jsonMapOptMap3 = jsonValue6.optMap();
                    if (jsonMapOptMap3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonMapOptMap3;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'identifier'");
                    }
                    String jsonValue7 = jsonValue6.toJsonValue();
                    if (jsonValue7 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = jsonValue7;
                }
                JsonValue jsonValue8 = json.get("reporting_metadata");
                if (jsonValue8 == null) {
                    jsonValue = null;
                } else {
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(JsonValue.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                        String strOptString5 = jsonValue8.optString();
                        if (strOptString5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                        }
                        jsonValue = (JsonValue) strOptString5;
                    } else {
                        if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                jsonValue = (JsonValue) Boolean.valueOf(jsonValue8.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                str = "Missing required field: '";
                                jsonValue = (JsonValue) Long.valueOf(jsonValue8.getLong(0L));
                            } else {
                                str = "Missing required field: '";
                                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                                    jsonValue = (JsonValue) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                    jsonValue = (JsonValue) Double.valueOf(jsonValue8.getDouble(0.0d));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    jsonValue = (JsonValue) Float.valueOf(jsonValue8.getFloat(0.0f));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                    JsonValue jsonValue9 = (JsonValue) Integer.valueOf(jsonValue8.getInt(0));
                                    jsonValue = jsonValue9;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                    jsonValue = (JsonValue) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                    JsonList jsonListOptList4 = jsonValue8.optList();
                                    if (jsonListOptList4 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                    jsonValue = (JsonValue) jsonListOptList4;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                    JsonMap jsonMapOptMap4 = jsonValue8.optMap();
                                    if (jsonMapOptMap4 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                    jsonValue = (JsonValue) jsonMapOptMap4;
                                } else {
                                    if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                        throw new JsonException("Invalid type '" + JsonValue.class.getSimpleName() + "' for field 'reporting_metadata'");
                                    }
                                    jsonValue = jsonValue8.toJsonValue();
                                    if (jsonValue == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                }
                            }
                            companion = GestureDirection.INSTANCE;
                            jsonValue2 = json.get("direction");
                            if (jsonValue2 != null) {
                                throw new JsonException(str + "direction'");
                            }
                            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString2 = jsonValue2.optString();
                                if (strOptString2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        strOptString2 = (String) Boolean.valueOf(jsonValue2.getBoolean(false));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        str2 = str;
                                        strOptString2 = (String) Long.valueOf(jsonValue2.getLong(0L));
                                    } else {
                                        str2 = str;
                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                                throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'direction'");
                                            }
                                            jsonValue3 = jsonValue2.toJsonValue();
                                            if (jsonValue3 != null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            strOptString2 = (String) jsonValue3;
                                        }
                                    }
                                    gestureDirectionFrom = companion.from(strOptString2);
                                    companion2 = PagerGestureBehavior.INSTANCE;
                                    jsonValue4 = json.get("behavior");
                                    if (jsonValue4 != null) {
                                        throw new JsonException(str2 + "behavior'");
                                    }
                                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                        strOptString4 = jsonValue4.optString();
                                        if (strOptString4 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                        }
                                        jsonMapOptMap2 = (JsonMap) strOptString4;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                        strOptString3 = jsonValue4.optString();
                                        if (strOptString3 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                        }
                                        jsonMapOptMap2 = (JsonMap) strOptString3;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'behavior'");
                                        }
                                        jsonValue5 = jsonValue4.toJsonValue();
                                        if (jsonValue5 != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                        }
                                        jsonMapOptMap2 = (JsonMap) jsonValue5;
                                    }
                                    return new Swipe(strOptString, jsonValue, gestureDirectionFrom, companion2.from(jsonMapOptMap2));
                                }
                                strOptString2 = jsonValue2.optString();
                                if (strOptString2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            }
                            str2 = str;
                            gestureDirectionFrom = companion.from(strOptString2);
                            companion2 = PagerGestureBehavior.INSTANCE;
                            jsonValue4 = json.get("behavior");
                            if (jsonValue4 != null) {
                                throw new JsonException(str2 + "behavior'");
                            }
                            orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString4 = jsonValue4.optString();
                                if (strOptString4 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap2 = (JsonMap) strOptString4;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString3 = jsonValue4.optString();
                                if (strOptString3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap2 = (JsonMap) strOptString3;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'behavior'");
                                }
                                jsonValue5 = jsonValue4.toJsonValue();
                                if (jsonValue5 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap2 = (JsonMap) jsonValue5;
                            }
                            return new Swipe(strOptString, jsonValue, gestureDirectionFrom, companion2.from(jsonMapOptMap2));
                        }
                        String strOptString6 = jsonValue8.optString();
                        if (strOptString6 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                        }
                        jsonValue = (JsonValue) strOptString6;
                    }
                }
                str = "Missing required field: '";
                companion = GestureDirection.INSTANCE;
                jsonValue2 = json.get("direction");
                if (jsonValue2 != null) {
                    throw new JsonException(str + "direction'");
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString2 = jsonValue2.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            strOptString2 = (String) Boolean.valueOf(jsonValue2.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            str2 = str;
                            strOptString2 = (String) Long.valueOf(jsonValue2.getLong(0L));
                        } else {
                            str2 = str;
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'direction'");
                                }
                                jsonValue3 = jsonValue2.toJsonValue();
                                if (jsonValue3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                strOptString2 = (String) jsonValue3;
                            }
                        }
                        gestureDirectionFrom = companion.from(strOptString2);
                        companion2 = PagerGestureBehavior.INSTANCE;
                        jsonValue4 = json.get("behavior");
                        if (jsonValue4 != null) {
                            throw new JsonException(str2 + "behavior'");
                        }
                        orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                            strOptString4 = jsonValue4.optString();
                            if (strOptString4 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap2 = (JsonMap) strOptString4;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            strOptString3 = jsonValue4.optString();
                            if (strOptString3 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap2 = (JsonMap) strOptString3;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'behavior'");
                            }
                            jsonValue5 = jsonValue4.toJsonValue();
                            if (jsonValue5 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap2 = (JsonMap) jsonValue5;
                        }
                        return new Swipe(strOptString, jsonValue, gestureDirectionFrom, companion2.from(jsonMapOptMap2));
                    }
                    strOptString2 = jsonValue2.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
                str2 = str;
                gestureDirectionFrom = companion.from(strOptString2);
                companion2 = PagerGestureBehavior.INSTANCE;
                jsonValue4 = json.get("behavior");
                if (jsonValue4 != null) {
                    throw new JsonException(str2 + "behavior'");
                }
                orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString4 = jsonValue4.optString();
                    if (strOptString4 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap2 = (JsonMap) strOptString4;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString3 = jsonValue4.optString();
                    if (strOptString3 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap2 = (JsonMap) strOptString3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'behavior'");
                    }
                    jsonValue5 = jsonValue4.toJsonValue();
                    if (jsonValue5 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap2 = (JsonMap) jsonValue5;
                }
                return new Swipe(strOptString, jsonValue, gestureDirectionFrom, companion2.from(jsonMapOptMap2));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Swipe(@NotNull String str, @Nullable JsonValue jsonValue, @NotNull GestureDirection gestureDirection, @NotNull PagerGestureBehavior pagerGestureBehavior) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "identifier");
            Intrinsics.checkNotNullParameter(gestureDirection, "direction");
            Intrinsics.checkNotNullParameter(pagerGestureBehavior, "behavior");
            this.identifier = str;
            this.reportingMetadata = jsonValue;
            this.direction = gestureDirection;
            this.behavior = pagerGestureBehavior;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/urbanairship/android/layout/property/PagerGesture$Hold;", "Lcom/urbanairship/android/layout/property/PagerGesture;", "identifier", "", "reportingMetadata", "Lcom/urbanairship/json/JsonValue;", "pressBehavior", "Lcom/urbanairship/android/layout/property/PagerGestureBehavior;", "releaseBehavior", "(Ljava/lang/String;Lcom/urbanairship/json/JsonValue;Lcom/urbanairship/android/layout/property/PagerGestureBehavior;Lcom/urbanairship/android/layout/property/PagerGestureBehavior;)V", "getIdentifier", "()Ljava/lang/String;", "getPressBehavior", "()Lcom/urbanairship/android/layout/property/PagerGestureBehavior;", "getReleaseBehavior", "getReportingMetadata", "()Lcom/urbanairship/json/JsonValue;", "component1", "component2", "component3", "component4", "copy", "equals", "", ETCPaymentMethod.OTHER, "", "hashCode", "", "toString", "Companion", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Hold extends PagerGesture {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final String identifier;
        private final PagerGestureBehavior pressBehavior;
        private final PagerGestureBehavior releaseBehavior;
        private final JsonValue reportingMetadata;

        public static /* synthetic */ Hold copy$default(Hold hold, String str, JsonValue jsonValue, PagerGestureBehavior pagerGestureBehavior, PagerGestureBehavior pagerGestureBehavior2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hold.identifier;
            }
            if ((i & 2) != 0) {
                jsonValue = hold.reportingMetadata;
            }
            if ((i & 4) != 0) {
                pagerGestureBehavior = hold.pressBehavior;
            }
            if ((i & 8) != 0) {
                pagerGestureBehavior2 = hold.releaseBehavior;
            }
            return hold.copy(str, jsonValue, pagerGestureBehavior, pagerGestureBehavior2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonValue getReportingMetadata() {
            return this.reportingMetadata;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PagerGestureBehavior getPressBehavior() {
            return this.pressBehavior;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PagerGestureBehavior getReleaseBehavior() {
            return this.releaseBehavior;
        }

        @NotNull
        public final Hold copy(@NotNull String identifier, @Nullable JsonValue reportingMetadata, @NotNull PagerGestureBehavior pressBehavior, @NotNull PagerGestureBehavior releaseBehavior) {
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            Intrinsics.checkNotNullParameter(pressBehavior, "pressBehavior");
            Intrinsics.checkNotNullParameter(releaseBehavior, "releaseBehavior");
            return new Hold(identifier, reportingMetadata, pressBehavior, releaseBehavior);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hold)) {
                return false;
            }
            Hold hold = (Hold) other;
            return Intrinsics.areEqual(this.identifier, hold.identifier) && Intrinsics.areEqual(this.reportingMetadata, hold.reportingMetadata) && Intrinsics.areEqual(this.pressBehavior, hold.pressBehavior) && Intrinsics.areEqual(this.releaseBehavior, hold.releaseBehavior);
        }

        public int hashCode() {
            int iHashCode = this.identifier.hashCode() * 31;
            JsonValue jsonValue = this.reportingMetadata;
            return ((((iHashCode + (jsonValue == null ? 0 : jsonValue.hashCode())) * 31) + this.pressBehavior.hashCode()) * 31) + this.releaseBehavior.hashCode();
        }

        @NotNull
        public String toString() {
            return "Hold(identifier=" + this.identifier + ", reportingMetadata=" + this.reportingMetadata + ", pressBehavior=" + this.pressBehavior + ", releaseBehavior=" + this.releaseBehavior + ')';
        }

        @Override // com.urbanairship.android.layout.info.Identifiable
        @NotNull
        public String getIdentifier() {
            return this.identifier;
        }

        @Override // com.urbanairship.android.layout.property.PagerGesture
        @Nullable
        public JsonValue getReportingMetadata() {
            return this.reportingMetadata;
        }

        @NotNull
        public final PagerGestureBehavior getPressBehavior() {
            return this.pressBehavior;
        }

        @NotNull
        public final PagerGestureBehavior getReleaseBehavior() {
            return this.releaseBehavior;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/property/PagerGesture$Hold$Companion;", "", "()V", Constants.MessagePayloadKeys.FROM, "Lcom/urbanairship/android/layout/property/PagerGesture$Hold;", "json", "Lcom/urbanairship/json/JsonMap;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPagerGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerGestures.kt\ncom/urbanairship/android/layout/property/PagerGesture$Hold$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,163:1\n44#2,15:164\n79#2,16:179\n44#2,15:195\n44#2,15:210\n*S KotlinDebug\n*F\n+ 1 PagerGestures.kt\ncom/urbanairship/android/layout/property/PagerGesture$Hold$Companion\n*L\n55#1:164,15\n56#1:179,16\n57#1:195,15\n58#1:210,15\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            /* JADX WARN: Code duplicated, block: B:120:0x02af  */
            /* JADX WARN: Code duplicated, block: B:122:0x02c1  */
            /* JADX WARN: Code duplicated, block: B:124:0x02c7  */
            /* JADX WARN: Code duplicated, block: B:127:0x02ce  */
            /* JADX WARN: Code duplicated, block: B:129:0x02d4  */
            /* JADX WARN: Code duplicated, block: B:131:0x02de  */
            /* JADX WARN: Code duplicated, block: B:133:0x02e4  */
            /* JADX WARN: Code duplicated, block: B:134:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:136:0x02ed  */
            /* JADX WARN: Code duplicated, block: B:138:0x02f9  */
            /* JADX WARN: Code duplicated, block: B:140:0x0309  */
            /* JADX WARN: Code duplicated, block: B:142:0x0315  */
            /* JADX WARN: Code duplicated, block: B:143:0x0324  */
            /* JADX WARN: Code duplicated, block: B:145:0x0330  */
            /* JADX WARN: Code duplicated, block: B:146:0x0342  */
            /* JADX WARN: Code duplicated, block: B:148:0x034e  */
            /* JADX WARN: Code duplicated, block: B:149:0x035d  */
            /* JADX WARN: Code duplicated, block: B:151:0x0369  */
            /* JADX WARN: Code duplicated, block: B:152:0x0377  */
            /* JADX WARN: Code duplicated, block: B:154:0x0381  */
            /* JADX WARN: Code duplicated, block: B:155:0x038e  */
            /* JADX WARN: Code duplicated, block: B:157:0x0399  */
            /* JADX WARN: Code duplicated, block: B:158:0x03a8  */
            /* JADX WARN: Code duplicated, block: B:160:0x03b2  */
            /* JADX WARN: Code duplicated, block: B:162:0x03b8  */
            /* JADX WARN: Code duplicated, block: B:163:0x03bb  */
            /* JADX WARN: Code duplicated, block: B:165:0x03c1  */
            /* JADX WARN: Code duplicated, block: B:167:0x03cb  */
            /* JADX WARN: Code duplicated, block: B:170:0x03d2  */
            /* JADX WARN: Code duplicated, block: B:172:0x03d8  */
            /* JADX WARN: Code duplicated, block: B:174:0x03e2  */
            /* JADX WARN: Code duplicated, block: B:176:0x03e8  */
            /* JADX WARN: Code duplicated, block: B:179:0x03f6  */
            /* JADX WARN: Code duplicated, block: B:181:0x0404  */
            /* JADX WARN: Code duplicated, block: B:183:0x040a  */
            /* JADX WARN: Code duplicated, block: B:184:0x040e  */
            /* JADX WARN: Code duplicated, block: B:186:0x0414  */
            /* JADX WARN: Code duplicated, block: B:188:0x041e  */
            /* JADX WARN: Code duplicated, block: B:190:0x0424  */
            /* JADX WARN: Code duplicated, block: B:191:0x0428  */
            /* JADX WARN: Code duplicated, block: B:193:0x042e  */
            /* JADX WARN: Code duplicated, block: B:195:0x043a  */
            /* JADX WARN: Code duplicated, block: B:196:0x0447  */
            /* JADX WARN: Code duplicated, block: B:198:0x0453  */
            /* JADX WARN: Code duplicated, block: B:199:0x0461  */
            /* JADX WARN: Code duplicated, block: B:201:0x046d  */
            /* JADX WARN: Code duplicated, block: B:202:0x047d  */
            /* JADX WARN: Code duplicated, block: B:204:0x0489  */
            /* JADX WARN: Code duplicated, block: B:205:0x0497  */
            /* JADX WARN: Code duplicated, block: B:207:0x04a3  */
            /* JADX WARN: Code duplicated, block: B:208:0x04b0  */
            /* JADX WARN: Code duplicated, block: B:210:0x04ba  */
            /* JADX WARN: Code duplicated, block: B:211:0x04c6  */
            /* JADX WARN: Code duplicated, block: B:213:0x04d1  */
            /* JADX WARN: Code duplicated, block: B:214:0x04e0  */
            /* JADX WARN: Code duplicated, block: B:216:0x04ea  */
            /* JADX WARN: Code duplicated, block: B:218:0x04f0  */
            /* JADX WARN: Code duplicated, block: B:219:0x04f3  */
            /* JADX WARN: Code duplicated, block: B:221:0x04f9  */
            /* JADX WARN: Code duplicated, block: B:223:0x0503  */
            /* JADX WARN: Code duplicated, block: B:226:0x050a  */
            /* JADX WARN: Code duplicated, block: B:228:0x0510  */
            /* JADX WARN: Code duplicated, block: B:230:0x051a  */
            /* JADX WARN: Code duplicated, block: B:232:0x0520  */
            /* JADX WARN: Code duplicated, block: B:235:0x052a  */
            /* JADX WARN: Code duplicated, block: B:237:0x0530  */
            /* JADX WARN: Code duplicated, block: B:239:0x0556  */
            /* JADX WARN: Code duplicated, block: B:241:0x0570  */
            /* JADX WARN: Code duplicated, block: B:243:0x0576  */
            /* JADX WARN: Code duplicated, block: B:245:0x059e  */
            /* JADX WARN: Instruction removed from duplicated block: B:237:0x0530, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:239:0x0556, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:243:0x0576, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:245:0x059e, please report this as an issue */
            @NotNull
            public final Hold from(@NotNull JsonMap json) throws JsonException {
                String strOptString;
                String str;
                JsonValue jsonValue;
                PagerGestureBehavior.Companion companion;
                JsonValue jsonValue2;
                KClass orCreateKotlinClass;
                JsonValue jsonValue3;
                JsonMap jsonMapOptMap;
                JsonList jsonListOptList;
                JsonMap jsonMap;
                JsonMap jsonMap2;
                String strOptString2;
                PagerGestureBehavior pagerGestureBehaviorFrom;
                JsonValue jsonValue4;
                KClass orCreateKotlinClass2;
                JsonValue jsonValue5;
                JsonMap jsonMapOptMap2;
                JsonList jsonListOptList2;
                String strOptString3;
                String strOptString4;
                String strOptString5;
                Intrinsics.checkNotNullParameter(json, "json");
                JsonValue jsonValue6 = json.get("identifier");
                if (jsonValue6 == null) {
                    throw new JsonException("Missing required field: 'identifier'");
                }
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString = jsonValue6.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString = jsonValue6.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString = (String) Long.valueOf(jsonValue6.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString = (String) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString = (String) Integer.valueOf(jsonValue6.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString = (String) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    JsonList jsonListOptList3 = jsonValue6.optList();
                    if (jsonListOptList3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonListOptList3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    JsonMap jsonMapOptMap3 = jsonValue6.optMap();
                    if (jsonMapOptMap3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonMapOptMap3;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'identifier'");
                    }
                    String jsonValue7 = jsonValue6.toJsonValue();
                    if (jsonValue7 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = jsonValue7;
                }
                JsonValue jsonValue8 = json.get("reporting_metadata");
                if (jsonValue8 == null) {
                    jsonValue = null;
                } else {
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(JsonValue.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                        String strOptString6 = jsonValue8.optString();
                        if (strOptString6 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                        }
                        jsonValue = (JsonValue) strOptString6;
                    } else {
                        if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                jsonValue = (JsonValue) Boolean.valueOf(jsonValue8.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                str = "' for field '";
                                jsonValue = (JsonValue) Long.valueOf(jsonValue8.getLong(0L));
                            } else {
                                str = "' for field '";
                                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                                    jsonValue = (JsonValue) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                    jsonValue = (JsonValue) Double.valueOf(jsonValue8.getDouble(0.0d));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    jsonValue = (JsonValue) Float.valueOf(jsonValue8.getFloat(0.0f));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                    jsonValue = (JsonValue) Integer.valueOf(jsonValue8.getInt(0));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                    jsonValue = (JsonValue) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                    JsonList jsonListOptList4 = jsonValue8.optList();
                                    if (jsonListOptList4 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                    jsonValue = (JsonValue) jsonListOptList4;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                    JsonMap jsonMapOptMap4 = jsonValue8.optMap();
                                    if (jsonMapOptMap4 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                    jsonValue = (JsonValue) jsonMapOptMap4;
                                } else {
                                    if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                        throw new JsonException("Invalid type '" + JsonValue.class.getSimpleName() + str + "reporting_metadata'");
                                    }
                                    jsonValue = jsonValue8.toJsonValue();
                                    if (jsonValue == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                }
                            }
                            companion = PagerGestureBehavior.INSTANCE;
                            jsonValue2 = json.get("press_behavior");
                            if (jsonValue2 != null) {
                                throw new JsonException("Missing required field: 'press_behavior'");
                            }
                            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                    strOptString2 = jsonValue2.optString();
                                    if (strOptString2 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                    jsonMap = (JsonMap) strOptString2;
                                } else {
                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        jsonMap2 = (JsonMap) Boolean.valueOf(jsonValue2.getBoolean(false));
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        jsonMap2 = (JsonMap) Long.valueOf(jsonValue2.getLong(0L));
                                    } else {
                                        str = str;
                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                                            jsonMap = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue2.getLong(0L)));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            jsonMap = (JsonMap) Double.valueOf(jsonValue2.getDouble(0.0d));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            jsonMap = (JsonMap) Float.valueOf(jsonValue2.getFloat(0.0f));
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                            jsonMap = (JsonMap) Integer.valueOf(jsonValue2.getInt(0));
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
                                                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "press_behavior'");
                                            }
                                            jsonValue3 = jsonValue2.toJsonValue();
                                            if (jsonValue3 != null) {
                                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                            }
                                            jsonMapOptMap = (JsonMap) jsonValue3;
                                        }
                                        jsonMapOptMap = jsonMap;
                                    }
                                    jsonMapOptMap = jsonMap2;
                                }
                                pagerGestureBehaviorFrom = companion.from(jsonMapOptMap);
                                jsonValue4 = json.get("release_behavior");
                                if (jsonValue4 != null) {
                                    throw new JsonException("Missing required field: 'release_behavior'");
                                }
                                orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                    strOptString4 = jsonValue4.optString();
                                    if (strOptString4 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                    jsonMapOptMap2 = (JsonMap) strOptString4;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                    strOptString3 = jsonValue4.optString();
                                    if (strOptString3 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                    jsonMapOptMap2 = (JsonMap) strOptString3;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                    jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                    jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "release_behavior'");
                                    }
                                    jsonValue5 = jsonValue4.toJsonValue();
                                    if (jsonValue5 != null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                    jsonMapOptMap2 = (JsonMap) jsonValue5;
                                }
                                return new Hold(strOptString, jsonValue, pagerGestureBehaviorFrom, companion.from(jsonMapOptMap2));
                            }
                            strOptString5 = jsonValue2.optString();
                            if (strOptString5 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMap = (JsonMap) strOptString5;
                            str = str;
                            jsonMapOptMap = jsonMap;
                            pagerGestureBehaviorFrom = companion.from(jsonMapOptMap);
                            jsonValue4 = json.get("release_behavior");
                            if (jsonValue4 != null) {
                                throw new JsonException("Missing required field: 'release_behavior'");
                            }
                            orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                strOptString4 = jsonValue4.optString();
                                if (strOptString4 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap2 = (JsonMap) strOptString4;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                                strOptString3 = jsonValue4.optString();
                                if (strOptString3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap2 = (JsonMap) strOptString3;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "release_behavior'");
                                }
                                jsonValue5 = jsonValue4.toJsonValue();
                                if (jsonValue5 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap2 = (JsonMap) jsonValue5;
                            }
                            return new Hold(strOptString, jsonValue, pagerGestureBehaviorFrom, companion.from(jsonMapOptMap2));
                        }
                        String strOptString7 = jsonValue8.optString();
                        if (strOptString7 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                        }
                        jsonValue = (JsonValue) strOptString7;
                    }
                }
                str = "' for field '";
                companion = PagerGestureBehavior.INSTANCE;
                jsonValue2 = json.get("press_behavior");
                if (jsonValue2 != null) {
                    throw new JsonException("Missing required field: 'press_behavior'");
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString2 = jsonValue2.optString();
                        if (strOptString2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMap = (JsonMap) strOptString2;
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            jsonMap2 = (JsonMap) Boolean.valueOf(jsonValue2.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            jsonMap2 = (JsonMap) Long.valueOf(jsonValue2.getLong(0L));
                        } else {
                            str = str;
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                                jsonMap = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue2.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                jsonMap = (JsonMap) Double.valueOf(jsonValue2.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                jsonMap = (JsonMap) Float.valueOf(jsonValue2.getFloat(0.0f));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                jsonMap = (JsonMap) Integer.valueOf(jsonValue2.getInt(0));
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
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "press_behavior'");
                                }
                                jsonValue3 = jsonValue2.toJsonValue();
                                if (jsonValue3 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                }
                                jsonMapOptMap = (JsonMap) jsonValue3;
                            }
                            jsonMapOptMap = jsonMap;
                        }
                        jsonMapOptMap = jsonMap2;
                    }
                    pagerGestureBehaviorFrom = companion.from(jsonMapOptMap);
                    jsonValue4 = json.get("release_behavior");
                    if (jsonValue4 != null) {
                        throw new JsonException("Missing required field: 'release_behavior'");
                    }
                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                        strOptString4 = jsonValue4.optString();
                        if (strOptString4 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) strOptString4;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString3 = jsonValue4.optString();
                        if (strOptString3 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) strOptString3;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "release_behavior'");
                        }
                        jsonValue5 = jsonValue4.toJsonValue();
                        if (jsonValue5 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) jsonValue5;
                    }
                    return new Hold(strOptString, jsonValue, pagerGestureBehaviorFrom, companion.from(jsonMapOptMap2));
                }
                strOptString5 = jsonValue2.optString();
                if (strOptString5 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMap = (JsonMap) strOptString5;
                str = str;
                jsonMapOptMap = jsonMap;
                pagerGestureBehaviorFrom = companion.from(jsonMapOptMap);
                jsonValue4 = json.get("release_behavior");
                if (jsonValue4 != null) {
                    throw new JsonException("Missing required field: 'release_behavior'");
                }
                orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString4 = jsonValue4.optString();
                    if (strOptString4 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap2 = (JsonMap) strOptString4;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString3 = jsonValue4.optString();
                    if (strOptString3 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap2 = (JsonMap) strOptString3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue4.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue4.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "release_behavior'");
                    }
                    jsonValue5 = jsonValue4.toJsonValue();
                    if (jsonValue5 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap2 = (JsonMap) jsonValue5;
                }
                return new Hold(strOptString, jsonValue, pagerGestureBehaviorFrom, companion.from(jsonMapOptMap2));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Hold(@NotNull String str, @Nullable JsonValue jsonValue, @NotNull PagerGestureBehavior pagerGestureBehavior, @NotNull PagerGestureBehavior pagerGestureBehavior2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "identifier");
            Intrinsics.checkNotNullParameter(pagerGestureBehavior, "pressBehavior");
            Intrinsics.checkNotNullParameter(pagerGestureBehavior2, "releaseBehavior");
            this.identifier = str;
            this.reportingMetadata = jsonValue;
            this.pressBehavior = pagerGestureBehavior;
            this.releaseBehavior = pagerGestureBehavior2;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/urbanairship/android/layout/property/PagerGesture$Companion;", "", "()V", Constants.MessagePayloadKeys.FROM, "Lcom/urbanairship/android/layout/property/PagerGesture;", "json", "Lcom/urbanairship/json/JsonMap;", "fromList", "", "Lcom/urbanairship/json/JsonList;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPagerGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerGestures.kt\ncom/urbanairship/android/layout/property/PagerGesture$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n44#2,15:164\n1549#3:179\n1620#3,3:180\n*S KotlinDebug\n*F\n+ 1 PagerGestures.kt\ncom/urbanairship/android/layout/property/PagerGesture$Companion\n*L\n66#1:164,15\n75#1:179\n75#1:180,3\n*E\n"})
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GestureType.values().length];
                try {
                    iArr[GestureType.TAP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GestureType.SWIPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GestureType.HOLD.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final PagerGesture from(@NotNull JsonMap json) throws NoWhenBranchMatchedException, JsonException {
            String strOptString;
            Intrinsics.checkNotNullParameter(json, "json");
            GestureType.Companion companion = GestureType.INSTANCE;
            JsonValue jsonValue = json.get("type");
            if (jsonValue == null) {
                throw new JsonException("Missing required field: 'type'");
            }
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                strOptString = jsonValue.optString();
                if (strOptString == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                strOptString = jsonValue.optString();
                if (strOptString == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                strOptString = (String) Boolean.valueOf(jsonValue.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                strOptString = (String) Long.valueOf(jsonValue.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                strOptString = (String) ULong.box-impl(ULong.constructor-impl(jsonValue.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                strOptString = (String) Double.valueOf(jsonValue.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                strOptString = (String) Float.valueOf(jsonValue.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                strOptString = (String) Integer.valueOf(jsonValue.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                strOptString = (String) UInt.box-impl(UInt.constructor-impl(jsonValue.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                JsonList jsonListOptList = jsonValue.optList();
                if (jsonListOptList == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strOptString = (String) jsonListOptList;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                JsonMap jsonMapOptMap = jsonValue.optMap();
                if (jsonMapOptMap == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strOptString = (String) jsonMapOptMap;
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'type'");
                }
                JsonValue jsonValue2 = jsonValue.toJsonValue();
                if (jsonValue2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strOptString = (String) jsonValue2;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[companion.from(strOptString).ordinal()];
            if (i == 1) {
                return Tap.INSTANCE.from(json);
            }
            if (i == 2) {
                return Swipe.INSTANCE.from(json);
            }
            if (i == 3) {
                return Hold.INSTANCE.from(json);
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        public final List<PagerGesture> fromList(@NotNull JsonList json) throws JsonException {
            Intrinsics.checkNotNullParameter(json, "json");
            if (json.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(json, 10));
            Iterator it = json.iterator();
            while (it.hasNext()) {
                JsonValue jsonValue = (JsonValue) it.next();
                Companion companion = PagerGesture.INSTANCE;
                JsonMap jsonMapOptMap = jsonValue.optMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapOptMap, "optMap(...)");
                arrayList.add(companion.from(jsonMapOptMap));
            }
            return arrayList;
        }
    }
}
