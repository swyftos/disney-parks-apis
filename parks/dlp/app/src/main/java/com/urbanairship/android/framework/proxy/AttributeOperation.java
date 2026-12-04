package com.urbanairship.android.framework.proxy;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.Date;
import java.util.Locale;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BA\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000fHÆ\u0003JM\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/urbanairship/android/framework/proxy/AttributeOperation;", "", "json", "Lcom/urbanairship/json/JsonMap;", "(Lcom/urbanairship/json/JsonMap;)V", "attribute", "", "value", "Lcom/urbanairship/json/JsonValue;", "valueType", "Lcom/urbanairship/android/framework/proxy/AttributeValueType;", "action", "Lcom/urbanairship/android/framework/proxy/AttributeOperationAction;", "instanceId", "expiry", "Ljava/util/Date;", "(Ljava/lang/String;Lcom/urbanairship/json/JsonValue;Lcom/urbanairship/android/framework/proxy/AttributeValueType;Lcom/urbanairship/android/framework/proxy/AttributeOperationAction;Ljava/lang/String;Ljava/util/Date;)V", "getAction", "()Lcom/urbanairship/android/framework/proxy/AttributeOperationAction;", "getAttribute", "()Ljava/lang/String;", "getExpiry", "()Ljava/util/Date;", "getInstanceId", "getValue", "()Lcom/urbanairship/json/JsonValue;", "getValueType", "()Lcom/urbanairship/android/framework/proxy/AttributeValueType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttributeOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttributeOperation.kt\ncom/urbanairship/android/framework/proxy/AttributeOperation\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,75:1\n44#2,15:76\n79#2,16:91\n44#2,15:107\n79#2,16:122\n79#2,16:138\n*S KotlinDebug\n*F\n+ 1 AttributeOperation.kt\ncom/urbanairship/android/framework/proxy/AttributeOperation\n*L\n29#1:76,15\n31#1:91,16\n35#1:107,15\n37#1:122,16\n38#1:138,16\n*E\n"})
public final /* data */ class AttributeOperation {
    private final AttributeOperationAction action;
    private final String attribute;
    private final Date expiry;
    private final String instanceId;
    private final JsonValue value;
    private final AttributeValueType valueType;

    public static /* synthetic */ AttributeOperation copy$default(AttributeOperation attributeOperation, String str, JsonValue jsonValue, AttributeValueType attributeValueType, AttributeOperationAction attributeOperationAction, String str2, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attributeOperation.attribute;
        }
        if ((i & 2) != 0) {
            jsonValue = attributeOperation.value;
        }
        JsonValue jsonValue2 = jsonValue;
        if ((i & 4) != 0) {
            attributeValueType = attributeOperation.valueType;
        }
        AttributeValueType attributeValueType2 = attributeValueType;
        if ((i & 8) != 0) {
            attributeOperationAction = attributeOperation.action;
        }
        AttributeOperationAction attributeOperationAction2 = attributeOperationAction;
        if ((i & 16) != 0) {
            str2 = attributeOperation.instanceId;
        }
        String str3 = str2;
        if ((i & 32) != 0) {
            date = attributeOperation.expiry;
        }
        return attributeOperation.copy(str, jsonValue2, attributeValueType2, attributeOperationAction2, str3, date);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttribute() {
        return this.attribute;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonValue getValue() {
        return this.value;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AttributeValueType getValueType() {
        return this.valueType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AttributeOperationAction getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getExpiry() {
        return this.expiry;
    }

    @NotNull
    public final AttributeOperation copy(@NotNull String attribute, @Nullable JsonValue value, @Nullable AttributeValueType valueType, @NotNull AttributeOperationAction action, @Nullable String instanceId, @Nullable Date expiry) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(action, "action");
        return new AttributeOperation(attribute, value, valueType, action, instanceId, expiry);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttributeOperation)) {
            return false;
        }
        AttributeOperation attributeOperation = (AttributeOperation) other;
        return Intrinsics.areEqual(this.attribute, attributeOperation.attribute) && Intrinsics.areEqual(this.value, attributeOperation.value) && this.valueType == attributeOperation.valueType && this.action == attributeOperation.action && Intrinsics.areEqual(this.instanceId, attributeOperation.instanceId) && Intrinsics.areEqual(this.expiry, attributeOperation.expiry);
    }

    public int hashCode() {
        int iHashCode = this.attribute.hashCode() * 31;
        JsonValue jsonValue = this.value;
        int iHashCode2 = (iHashCode + (jsonValue == null ? 0 : jsonValue.hashCode())) * 31;
        AttributeValueType attributeValueType = this.valueType;
        int iHashCode3 = (((iHashCode2 + (attributeValueType == null ? 0 : attributeValueType.hashCode())) * 31) + this.action.hashCode()) * 31;
        String str = this.instanceId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.expiry;
        return iHashCode4 + (date != null ? date.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AttributeOperation(attribute=" + this.attribute + ", value=" + this.value + ", valueType=" + this.valueType + ", action=" + this.action + ", instanceId=" + this.instanceId + ", expiry=" + this.expiry + ")";
    }

    public AttributeOperation(@NotNull String str, @Nullable JsonValue jsonValue, @Nullable AttributeValueType attributeValueType, @NotNull AttributeOperationAction attributeOperationAction, @Nullable String str2, @Nullable Date date) {
        Intrinsics.checkNotNullParameter(str, "attribute");
        Intrinsics.checkNotNullParameter(attributeOperationAction, "action");
        this.attribute = str;
        this.value = jsonValue;
        this.valueType = attributeValueType;
        this.action = attributeOperationAction;
        this.instanceId = str2;
        this.expiry = date;
    }

    public /* synthetic */ AttributeOperation(String str, JsonValue jsonValue, AttributeValueType attributeValueType, AttributeOperationAction attributeOperationAction, String str2, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jsonValue, attributeValueType, attributeOperationAction, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : date);
    }

    @NotNull
    public final String getAttribute() {
        return this.attribute;
    }

    @Nullable
    public final JsonValue getValue() {
        return this.value;
    }

    @Nullable
    public final AttributeValueType getValueType() {
        return this.valueType;
    }

    @NotNull
    public final AttributeOperationAction getAction() {
        return this.action;
    }

    @Nullable
    public final String getInstanceId() {
        return this.instanceId;
    }

    @Nullable
    public final Date getExpiry() {
        return this.expiry;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    /* JADX WARN: Illegal instructions before constructor call */
    public AttributeOperation(@NotNull JsonMap jsonMap) throws JsonException {
        String strOptString;
        String str;
        String strOptString2;
        AttributeValueType attributeValueTypeValueOf;
        String strOptString3;
        String jsonValue;
        String str2;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(jsonMap, "json");
        JsonValue jsonValue2 = jsonMap.get(Action.KEY_ATTRIBUTE);
        if (jsonValue2 == null) {
            throw new JsonException("Missing required field: '" + Action.KEY_ATTRIBUTE + CoreConstants.SINGLE_QUOTE_CHAR);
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
                throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + Action.KEY_ATTRIBUTE + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            String jsonValue3 = jsonValue2.toJsonValue();
            if (jsonValue3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString = jsonValue3;
        }
        String str3 = strOptString;
        JsonValue jsonValue4 = jsonMap.get("value");
        JsonValue jsonValue5 = jsonMap.get(LiveUpdateRequest.TYPE);
        if (jsonValue5 == null) {
            str = "' for field '";
            strOptString2 = null;
        } else {
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                strOptString2 = jsonValue5.optString();
                if (strOptString2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                strOptString2 = jsonValue5.optString();
                if (strOptString2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                strOptString2 = (String) Boolean.valueOf(jsonValue5.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                str = "' for field '";
                strOptString2 = (String) Long.valueOf(jsonValue5.getLong(0L));
            } else {
                str = "' for field '";
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString2 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue5.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString2 = (String) Double.valueOf(jsonValue5.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString2 = (String) Float.valueOf(jsonValue5.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                    strOptString2 = (String) Integer.valueOf(jsonValue5.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString2 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue5.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    JsonList jsonListOptList2 = jsonValue5.optList();
                    if (jsonListOptList2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) jsonListOptList2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    JsonMap jsonMapOptMap2 = jsonValue5.optMap();
                    if (jsonMapOptMap2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) jsonMapOptMap2;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + str + LiveUpdateRequest.TYPE + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    String jsonValue6 = jsonValue5.toJsonValue();
                    if (jsonValue6 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = jsonValue6;
                }
            }
            str = "' for field '";
        }
        if (strOptString2 != null) {
            String upperCase = strOptString2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            attributeValueTypeValueOf = AttributeValueType.valueOf(upperCase);
        } else {
            attributeValueTypeValueOf = null;
        }
        JsonValue jsonValue7 = jsonMap.get("action");
        if (jsonValue7 == null) {
            throw new JsonException("Missing required field: 'action" + CoreConstants.SINGLE_QUOTE_CHAR);
        }
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
            strOptString3 = jsonValue7.optString();
            if (strOptString3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            strOptString3 = jsonValue7.optString();
            if (strOptString3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            strOptString3 = (String) Boolean.valueOf(jsonValue7.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            strOptString3 = (String) Long.valueOf(jsonValue7.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
            strOptString3 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue7.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            strOptString3 = (String) Double.valueOf(jsonValue7.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            strOptString3 = (String) Float.valueOf(jsonValue7.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
            strOptString3 = (String) Integer.valueOf(jsonValue7.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
            strOptString3 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue7.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            JsonList jsonListOptList3 = jsonValue7.optList();
            if (jsonListOptList3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString3 = (String) jsonListOptList3;
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            JsonMap jsonMapOptMap3 = jsonValue7.optMap();
            if (jsonMapOptMap3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString3 = (String) jsonMapOptMap3;
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + String.class.getSimpleName() + str + "action" + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            String jsonValue8 = jsonValue7.toJsonValue();
            if (jsonValue8 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString3 = jsonValue8;
        }
        String upperCase2 = strOptString3.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        AttributeOperationAction attributeOperationActionValueOf = AttributeOperationAction.valueOf(upperCase2);
        JsonValue jsonValue9 = jsonMap.get("instance_id");
        if (jsonValue9 == null) {
            str2 = null;
        } else {
            KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class)) || Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                jsonValue = jsonValue9.optString();
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                jsonValue = (String) Boolean.valueOf(jsonValue9.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                jsonValue = (String) Long.valueOf(jsonValue9.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                jsonValue = (String) ULong.box-impl(ULong.constructor-impl(jsonValue9.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                jsonValue = (String) Double.valueOf(jsonValue9.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                jsonValue = (String) Float.valueOf(jsonValue9.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                jsonValue = (String) Integer.valueOf(jsonValue9.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                jsonValue = (String) UInt.box-impl(UInt.constructor-impl(jsonValue9.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                jsonValue = (String) jsonValue9.optList();
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                jsonValue = (String) jsonValue9.optMap();
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + str + "instance_id" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                jsonValue = jsonValue9.toJsonValue();
            }
            str2 = jsonValue;
        }
        JsonValue jsonValue10 = jsonMap.get("expiration_milliseconds");
        if (jsonValue10 == null) {
            lValueOf = null;
        } else {
            KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Long.class);
            if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                Object objOptString = jsonValue10.optString();
                if (objOptString == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) objOptString;
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                Object objOptString2 = jsonValue10.optString();
                if (objOptString2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) objOptString2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                lValueOf = (Long) Boolean.valueOf(jsonValue10.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                lValueOf = Long.valueOf(jsonValue10.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(ULong.class))) {
                lValueOf = (Long) ULong.box-impl(ULong.constructor-impl(jsonValue10.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                lValueOf = (Long) Double.valueOf(jsonValue10.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                lValueOf = (Long) Float.valueOf(jsonValue10.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                lValueOf = (Long) Integer.valueOf(jsonValue10.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(UInt.class))) {
                lValueOf = (Long) UInt.box-impl(UInt.constructor-impl(jsonValue10.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                JsonList jsonListOptList4 = jsonValue10.optList();
                if (jsonListOptList4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) jsonListOptList4;
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                JsonMap jsonMapOptMap4 = jsonValue10.optMap();
                if (jsonMapOptMap4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) jsonMapOptMap4;
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + Long.class.getSimpleName() + str + "expiration_milliseconds" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                Long jsonValue11 = jsonValue10.toJsonValue();
                if (jsonValue11 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = jsonValue11;
            }
        }
        this(str3, jsonValue4, attributeValueTypeValueOf, attributeOperationActionValueOf, str2, lValueOf != null ? new Date(lValueOf.longValue()) : null);
    }
}
