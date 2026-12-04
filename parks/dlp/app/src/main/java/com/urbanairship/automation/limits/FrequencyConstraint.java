package com.urbanairship.automation.limits;

import ch.qos.logback.core.CoreConstants;
import com.urbanairship.automation.limits.storage.ConstraintEntity;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u0011\u001a\u00020\u0005HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000eJ\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\r\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Lcom/urbanairship/automation/limits/FrequencyConstraint;", "", "identifier", "", "range", "Lkotlin/time/Duration;", "count", "", "(Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCount", "()I", "getIdentifier", "()Ljava/lang/String;", "getRange-UwyO8pc", "()J", "J", "component1", "component2", "component2-UwyO8pc", "component3", "copy", "copy-8Mi8wO0", "(Ljava/lang/String;JI)Lcom/urbanairship/automation/limits/FrequencyConstraint;", "equals", "", "other", "hashCode", "makeEntity", "Lcom/urbanairship/automation/limits/storage/ConstraintEntity;", "makeEntity$urbanairship_automation_release", "toString", "Companion", "Period", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FrequencyConstraint {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int count;
    private final String identifier;
    private final long range;

    public /* synthetic */ FrequencyConstraint(String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, i);
    }

    /* JADX INFO: renamed from: copy-8Mi8wO0$default, reason: not valid java name */
    public static /* synthetic */ FrequencyConstraint m408copy8Mi8wO0$default(FrequencyConstraint frequencyConstraint, String str, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = frequencyConstraint.identifier;
        }
        if ((i2 & 2) != 0) {
            j = frequencyConstraint.range;
        }
        if ((i2 & 4) != 0) {
            i = frequencyConstraint.count;
        }
        return frequencyConstraint.m410copy8Mi8wO0(str, j, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2-UwyO8pc, reason: not valid java name and from getter */
    public final long getRange() {
        return this.range;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-8Mi8wO0, reason: not valid java name */
    public final FrequencyConstraint m410copy8Mi8wO0(@NotNull String identifier, long range, int count) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new FrequencyConstraint(identifier, range, count, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrequencyConstraint)) {
            return false;
        }
        FrequencyConstraint frequencyConstraint = (FrequencyConstraint) other;
        return Intrinsics.areEqual(this.identifier, frequencyConstraint.identifier) && Duration.equals-impl0(this.range, frequencyConstraint.range) && this.count == frequencyConstraint.count;
    }

    public int hashCode() {
        return (((this.identifier.hashCode() * 31) + Duration.hashCode-impl(this.range)) * 31) + Integer.hashCode(this.count);
    }

    @NotNull
    public String toString() {
        return "FrequencyConstraint(identifier=" + this.identifier + ", range=" + ((Object) Duration.toString-impl(this.range)) + ", count=" + this.count + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    private FrequencyConstraint(String str, long j, int i) {
        Intrinsics.checkNotNullParameter(str, "identifier");
        this.identifier = str;
        this.range = j;
        this.count = i;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: getRange-UwyO8pc, reason: not valid java name */
    public final long m411getRangeUwyO8pc() {
        return this.range;
    }

    public final int getCount() {
        return this.count;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/urbanairship/automation/limits/FrequencyConstraint$Companion;", "", "()V", "BOUNDARY", "", "IDENTIFIER", "PERIOD", "RANGE", "fromJson", "Lcom/urbanairship/automation/limits/FrequencyConstraint;", "value", "Lcom/urbanairship/json/JsonValue;", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFrequencyConstraint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrequencyConstraint.kt\ncom/urbanairship/automation/limits/FrequencyConstraint$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,77:1\n44#2,15:78\n44#2,15:93\n44#2,15:108\n*S KotlinDebug\n*F\n+ 1 FrequencyConstraint.kt\ncom/urbanairship/automation/limits/FrequencyConstraint$Companion\n*L\n26#1:78,15\n30#1:93,15\n32#1:108,15\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:118:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:120:0x02d6  */
        /* JADX WARN: Code duplicated, block: B:122:0x02dc  */
        /* JADX WARN: Code duplicated, block: B:123:0x02e0  */
        /* JADX WARN: Code duplicated, block: B:125:0x02e6  */
        /* JADX WARN: Code duplicated, block: B:127:0x02f0  */
        /* JADX WARN: Code duplicated, block: B:129:0x02f6  */
        /* JADX WARN: Code duplicated, block: B:130:0x02fa  */
        /* JADX WARN: Code duplicated, block: B:132:0x0300  */
        /* JADX WARN: Code duplicated, block: B:134:0x030c  */
        /* JADX WARN: Code duplicated, block: B:135:0x0319  */
        /* JADX WARN: Code duplicated, block: B:137:0x0325  */
        /* JADX WARN: Code duplicated, block: B:138:0x0333  */
        /* JADX WARN: Code duplicated, block: B:140:0x033f  */
        /* JADX WARN: Code duplicated, block: B:141:0x034f  */
        /* JADX WARN: Code duplicated, block: B:143:0x035b  */
        /* JADX WARN: Code duplicated, block: B:144:0x0369  */
        /* JADX WARN: Code duplicated, block: B:146:0x0375  */
        /* JADX WARN: Code duplicated, block: B:147:0x0382  */
        /* JADX WARN: Code duplicated, block: B:149:0x038c  */
        /* JADX WARN: Code duplicated, block: B:150:0x0396  */
        /* JADX WARN: Code duplicated, block: B:152:0x03a1  */
        /* JADX WARN: Code duplicated, block: B:153:0x03b0  */
        /* JADX WARN: Code duplicated, block: B:155:0x03ba  */
        /* JADX WARN: Code duplicated, block: B:157:0x03c0  */
        /* JADX WARN: Code duplicated, block: B:158:0x03c3  */
        /* JADX WARN: Code duplicated, block: B:160:0x03c9  */
        /* JADX WARN: Code duplicated, block: B:162:0x03d3  */
        /* JADX WARN: Code duplicated, block: B:164:0x03d9  */
        /* JADX WARN: Code duplicated, block: B:165:0x03dc  */
        /* JADX WARN: Code duplicated, block: B:167:0x03e2  */
        /* JADX WARN: Code duplicated, block: B:169:0x03ec  */
        /* JADX WARN: Code duplicated, block: B:171:0x03f2  */
        /* JADX WARN: Code duplicated, block: B:174:0x0402  */
        /* JADX WARN: Code duplicated, block: B:176:0x0408  */
        /* JADX WARN: Code duplicated, block: B:178:0x042e  */
        /* JADX WARN: Instruction removed from duplicated block: B:176:0x0408, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:178:0x042e, please report this as an issue */
        @NotNull
        public final FrequencyConstraint fromJson(@NotNull JsonValue value) throws NoWhenBranchMatchedException, JsonException {
            Long lValueOf;
            String str;
            String str2;
            String str3;
            String str4;
            String strOptString;
            long jM412toSeconds5sfh64U;
            JsonValue jsonValue;
            KClass orCreateKotlinClass;
            Integer jsonValue2;
            Integer numValueOf;
            JsonMap jsonMapOptMap;
            JsonList jsonListOptList;
            Object objOptString;
            Object objOptString2;
            Intrinsics.checkNotNullParameter(value, "value");
            JsonMap jsonMapRequireMap = value.requireMap();
            Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
            JsonValue jsonValue3 = jsonMapRequireMap.get("range");
            if (jsonValue3 == null) {
                throw new JsonException("Missing required field: 'range" + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Long.class);
            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                Object objOptString3 = jsonValue3.optString();
                if (objOptString3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) objOptString3;
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                Object objOptString4 = jsonValue3.optString();
                if (objOptString4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) objOptString4;
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                lValueOf = (Long) Boolean.valueOf(jsonValue3.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                lValueOf = Long.valueOf(jsonValue3.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                lValueOf = (Long) ULong.box-impl(ULong.constructor-impl(jsonValue3.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                lValueOf = (Long) Double.valueOf(jsonValue3.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                lValueOf = (Long) Float.valueOf(jsonValue3.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                lValueOf = (Long) Integer.valueOf(jsonValue3.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                lValueOf = (Long) UInt.box-impl(UInt.constructor-impl(jsonValue3.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                JsonList jsonListOptList2 = jsonValue3.optList();
                if (jsonListOptList2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) jsonListOptList2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                JsonMap jsonMapOptMap2 = jsonValue3.optMap();
                if (jsonMapOptMap2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) jsonMapOptMap2;
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + Long.class.getSimpleName() + "' for field 'range" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                Long jsonValue4 = jsonValue3.toJsonValue();
                if (jsonValue4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = jsonValue4;
            }
            long jLongValue = lValueOf.longValue();
            Period.Companion companion = Period.Companion;
            JsonValue jsonValueRequire = jsonMapRequireMap.require("period");
            Intrinsics.checkNotNullExpressionValue(jsonValueRequire, "require(...)");
            Period periodFromJson = companion.fromJson(jsonValueRequire);
            JsonValue jsonValue5 = jsonMapRequireMap.get("id");
            if (jsonValue5 == null) {
                throw new JsonException("Missing required field: 'id" + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
            if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString = jsonValue5.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    str4 = (String) Boolean.valueOf(jsonValue5.getBoolean(false));
                    str = "' for field '";
                    str2 = "Invalid type '";
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    str = "' for field '";
                    str2 = "Invalid type '";
                    str4 = (String) Long.valueOf(jsonValue5.getLong(0L));
                } else {
                    str = "' for field '";
                    str2 = "Invalid type '";
                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        str4 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue5.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        str4 = (String) Double.valueOf(jsonValue5.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        str4 = (String) Float.valueOf(jsonValue5.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        str4 = (String) Integer.valueOf(jsonValue5.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        str4 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue5.getInt(0)));
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            JsonList jsonListOptList3 = jsonValue5.optList();
                            if (jsonListOptList3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            str3 = (String) jsonListOptList3;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            JsonMap jsonMapOptMap3 = jsonValue5.optMap();
                            if (jsonMapOptMap3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            str3 = (String) jsonMapOptMap3;
                        } else {
                            if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException(str2 + String.class.getSimpleName() + str + "id" + CoreConstants.SINGLE_QUOTE_CHAR);
                            }
                            String jsonValue6 = jsonValue5.toJsonValue();
                            if (jsonValue6 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            str3 = jsonValue6;
                        }
                        str4 = str3;
                    }
                }
                jM412toSeconds5sfh64U = periodFromJson.m412toSeconds5sfh64U(jLongValue);
                jsonValue = jsonMapRequireMap.get("boundary");
                if (jsonValue != null) {
                    throw new JsonException("Missing required field: 'boundary" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    objOptString2 = jsonValue.optString();
                    if (objOptString2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    numValueOf = (Integer) objOptString2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    objOptString = jsonValue.optString();
                    if (objOptString != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    numValueOf = (Integer) objOptString;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    numValueOf = (Integer) Boolean.valueOf(jsonValue.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    numValueOf = (Integer) Long.valueOf(jsonValue.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    numValueOf = (Integer) ULong.box-impl(ULong.constructor-impl(jsonValue.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    numValueOf = (Integer) Double.valueOf(jsonValue.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    numValueOf = (Integer) Float.valueOf(jsonValue.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    numValueOf = Integer.valueOf(jsonValue.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    numValueOf = (Integer) UInt.box-impl(UInt.constructor-impl(jsonValue.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList = jsonValue.optList();
                    if (jsonListOptList != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    numValueOf = (Integer) jsonListOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap = jsonValue.optMap();
                    if (jsonMapOptMap != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    numValueOf = (Integer) jsonMapOptMap;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException(str2 + Integer.class.getSimpleName() + str + "boundary" + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    jsonValue2 = jsonValue.toJsonValue();
                    if (jsonValue2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    numValueOf = jsonValue2;
                }
                return new FrequencyConstraint(str4, jM412toSeconds5sfh64U, numValueOf.intValue(), null);
            }
            strOptString = jsonValue5.optString();
            if (strOptString == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            str4 = strOptString;
            str = "' for field '";
            str2 = "Invalid type '";
            jM412toSeconds5sfh64U = periodFromJson.m412toSeconds5sfh64U(jLongValue);
            jsonValue = jsonMapRequireMap.get("boundary");
            if (jsonValue != null) {
                throw new JsonException("Missing required field: 'boundary" + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                objOptString2 = jsonValue.optString();
                if (objOptString2 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                numValueOf = (Integer) objOptString2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                objOptString = jsonValue.optString();
                if (objOptString != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                numValueOf = (Integer) objOptString;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                numValueOf = (Integer) Boolean.valueOf(jsonValue.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                numValueOf = (Integer) Long.valueOf(jsonValue.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                numValueOf = (Integer) ULong.box-impl(ULong.constructor-impl(jsonValue.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                numValueOf = (Integer) Double.valueOf(jsonValue.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                numValueOf = (Integer) Float.valueOf(jsonValue.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                numValueOf = Integer.valueOf(jsonValue.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                numValueOf = (Integer) UInt.box-impl(UInt.constructor-impl(jsonValue.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                jsonListOptList = jsonValue.optList();
                if (jsonListOptList != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                numValueOf = (Integer) jsonListOptList;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                jsonMapOptMap = jsonValue.optMap();
                if (jsonMapOptMap != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                numValueOf = (Integer) jsonMapOptMap;
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException(str2 + Integer.class.getSimpleName() + str + "boundary" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                jsonValue2 = jsonValue.toJsonValue();
                if (jsonValue2 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                numValueOf = jsonValue2;
            }
            return new FrequencyConstraint(str4, jM412toSeconds5sfh64U, numValueOf.intValue(), null);
        }
    }

    private enum Period {
        SECONDS("seconds"),
        MINUTES("minutes"),
        HOURS("hours"),
        DAYS("days"),
        WEEKS("weeks"),
        MONTHS("months"),
        YEARS("years");

        private final String json;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final Companion Companion = new Companion(null);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Period.values().length];
                try {
                    iArr[Period.SECONDS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Period.MINUTES.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Period.HOURS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Period.DAYS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Period.WEEKS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Period.MONTHS.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Period.YEARS.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        Period(String str) {
            this.json = str;
        }

        public final String getJson() {
            return this.json;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/automation/limits/FrequencyConstraint$Period$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/automation/limits/FrequencyConstraint$Period;", "value", "Lcom/urbanairship/json/JsonValue;", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFrequencyConstraint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrequencyConstraint.kt\ncom/urbanairship/automation/limits/FrequencyConstraint$Period$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,77:1\n288#2,2:78\n*S KotlinDebug\n*F\n+ 1 FrequencyConstraint.kt\ncom/urbanairship/automation/limits/FrequencyConstraint$Period$Companion\n*L\n51#1:78,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            @NotNull
            public final Period fromJson(@NotNull JsonValue value) throws JsonException {
                Object next;
                Intrinsics.checkNotNullParameter(value, "value");
                String strRequireString = value.requireString();
                Intrinsics.checkNotNullExpressionValue(strRequireString, "requireString(...)");
                Iterator it = Period.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((Period) next).getJson(), strRequireString));
                Period period = (Period) next;
                if (period != null) {
                    return period;
                }
                throw new JsonException("Invalid period " + strRequireString);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: toSeconds-5sfh64U, reason: not valid java name */
        public final long m412toSeconds5sfh64U(long j) throws NoWhenBranchMatchedException {
            long j2;
            int i;
            Duration.Companion companion = Duration.Companion;
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return DurationKt.toDuration(j, DurationUnit.SECONDS);
                case 2:
                    j2 = 60;
                    j *= j2;
                    return DurationKt.toDuration(j, DurationUnit.SECONDS);
                case 3:
                    j2 = 60;
                    j *= j2;
                    j *= j2;
                    return DurationKt.toDuration(j, DurationUnit.SECONDS);
                case 4:
                    long j3 = 60;
                    j = j * j3 * j3;
                    j2 = 24;
                    j *= j2;
                    return DurationKt.toDuration(j, DurationUnit.SECONDS);
                case 5:
                    long j4 = 60;
                    j = j * j4 * j4 * ((long) 24);
                    i = 7;
                    j2 = i;
                    j *= j2;
                    return DurationKt.toDuration(j, DurationUnit.SECONDS);
                case 6:
                    long j5 = 60;
                    j = j * j5 * j5 * ((long) 24);
                    i = 30;
                    j2 = i;
                    j *= j2;
                    return DurationKt.toDuration(j, DurationUnit.SECONDS);
                case 7:
                    long j6 = 60;
                    j = j * j6 * j6 * ((long) 24);
                    i = 365;
                    j2 = i;
                    j *= j2;
                    return DurationKt.toDuration(j, DurationUnit.SECONDS);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @NotNull
    public final ConstraintEntity makeEntity$urbanairship_automation_release() {
        ConstraintEntity constraintEntity = new ConstraintEntity();
        constraintEntity.setConstraintId(this.identifier);
        constraintEntity.m417setRangeLRDsOJo(this.range);
        constraintEntity.setCount(this.count);
        return constraintEntity;
    }
}
