package com.urbanairship.android.layout.info;

import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import com.urbanairship.android.layout.property.Margin;
import com.urbanairship.android.layout.property.Position;
import com.urbanairship.android.layout.property.Size;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/urbanairship/android/layout/info/ContainerLayoutItemInfo;", "Lcom/urbanairship/android/layout/info/ItemInfo;", "Lcom/urbanairship/android/layout/info/SafeAreaAware;", "json", "Lcom/urbanairship/json/JsonMap;", "(Lcom/urbanairship/json/JsonMap;)V", "ignoreSafeArea", "", "getIgnoreSafeArea", "()Z", "margin", "Lcom/urbanairship/android/layout/property/Margin;", "getMargin", "()Lcom/urbanairship/android/layout/property/Margin;", "position", "Lcom/urbanairship/android/layout/property/Position;", "getPosition", "()Lcom/urbanairship/android/layout/property/Position;", TCEventPropertiesNames.TCP_SIZE, "Lcom/urbanairship/android/layout/property/Size;", "getSize", "()Lcom/urbanairship/android/layout/property/Size;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/ContainerLayoutItemInfo\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,944:1\n44#2,15:945\n44#2,15:960\n44#2,15:975\n1#3:990\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/ContainerLayoutItemInfo\n*L\n480#1:945,15\n481#1:960,15\n482#1:975,15\n*E\n"})
public final class ContainerLayoutItemInfo extends ItemInfo implements SafeAreaAware {
    private final /* synthetic */ SafeAreaAware $$delegate_0;
    private final Margin margin;
    private final Position position;
    private final Size size;

    @Override // com.urbanairship.android.layout.info.SafeAreaAware
    public boolean getIgnoreSafeArea() {
        return this.$$delegate_0.getIgnoreSafeArea();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    /* JADX WARN: Code duplicated, block: B:100:0x026a  */
    /* JADX WARN: Code duplicated, block: B:101:0x026d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0273  */
    /* JADX WARN: Code duplicated, block: B:105:0x027d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0284  */
    /* JADX WARN: Code duplicated, block: B:110:0x028a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0294  */
    /* JADX WARN: Code duplicated, block: B:114:0x029a  */
    /* JADX WARN: Code duplicated, block: B:117:0x02af  */
    /* JADX WARN: Code duplicated, block: B:119:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:124:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:128:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:134:0x0300  */
    /* JADX WARN: Code duplicated, block: B:136:0x030c  */
    /* JADX WARN: Code duplicated, block: B:137:0x031a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0326  */
    /* JADX WARN: Code duplicated, block: B:140:0x0336  */
    /* JADX WARN: Code duplicated, block: B:142:0x0342  */
    /* JADX WARN: Code duplicated, block: B:143:0x0350  */
    /* JADX WARN: Code duplicated, block: B:145:0x035c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0369  */
    /* JADX WARN: Code duplicated, block: B:148:0x0373  */
    /* JADX WARN: Code duplicated, block: B:149:0x037f  */
    /* JADX WARN: Code duplicated, block: B:151:0x038a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0399  */
    /* JADX WARN: Code duplicated, block: B:154:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:159:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:161:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:166:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:168:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:173:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:177:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:179:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:181:0x041f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0439  */
    /* JADX WARN: Code duplicated, block: B:185:0x043f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0463  */
    /* JADX WARN: Code duplicated, block: B:61:0x0170  */
    /* JADX WARN: Code duplicated, block: B:63:0x017e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0184  */
    /* JADX WARN: Code duplicated, block: B:66:0x0188  */
    /* JADX WARN: Code duplicated, block: B:68:0x018e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0198  */
    /* JADX WARN: Code duplicated, block: B:72:0x019e  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01db  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x0203  */
    /* JADX WARN: Code duplicated, block: B:87:0x0211  */
    /* JADX WARN: Code duplicated, block: B:89:0x021d  */
    /* JADX WARN: Code duplicated, block: B:90:0x022a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0234  */
    /* JADX WARN: Code duplicated, block: B:93:0x0240  */
    /* JADX WARN: Code duplicated, block: B:95:0x024b  */
    /* JADX WARN: Code duplicated, block: B:96:0x025a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0264  */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Instruction removed from duplicated block: B:179:0x03fb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:181:0x041f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:185:0x043f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:187:0x0463, please report this as an issue */
    public ContainerLayoutItemInfo(@NotNull JsonMap jsonMap) throws JsonException {
        String str;
        JsonMap jsonMapOptMap;
        JsonValue jsonValue;
        KClass orCreateKotlinClass;
        JsonMap jsonValue2;
        JsonMap jsonMapOptMap2;
        JsonList jsonListOptList;
        String strOptString;
        JsonValue jsonValue3;
        KClass orCreateKotlinClass2;
        JsonMap jsonValue4;
        JsonMap jsonMapOptMap3;
        JsonList jsonListOptList2;
        String strOptString2;
        JsonMap jsonMapOptionalMap;
        Margin marginFromJson;
        String strOptString3;
        String strOptString4;
        Intrinsics.checkNotNullParameter(jsonMap, "json");
        ViewInfo.Companion companion = ViewInfo.INSTANCE;
        JsonValue jsonValue5 = jsonMap.get("view");
        if (jsonValue5 == null) {
            throw new JsonException("Missing required field: 'view'");
        }
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(JsonMap.class);
        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
            String strOptString5 = jsonValue5.optString();
            if (strOptString5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
            }
            jsonMapOptMap = (JsonMap) strOptString5;
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap = (JsonMap) Boolean.valueOf(jsonValue5.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    str = "null cannot be cast to non-null type com.urbanairship.json.JsonMap";
                    jsonMapOptMap = (JsonMap) Long.valueOf(jsonValue5.getLong(0L));
                } else {
                    str = "null cannot be cast to non-null type com.urbanairship.json.JsonMap";
                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        jsonMapOptMap = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue5.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        jsonMapOptMap = (JsonMap) Double.valueOf(jsonValue5.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        jsonMapOptMap = (JsonMap) Float.valueOf(jsonValue5.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        jsonMapOptMap = (JsonMap) Integer.valueOf(jsonValue5.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        jsonMapOptMap = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue5.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        JsonList jsonListOptList3 = jsonValue5.optList();
                        if (jsonListOptList3 == null) {
                            throw new NullPointerException(str);
                        }
                        jsonMapOptMap = (JsonMap) jsonListOptList3;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        jsonMapOptMap = jsonValue5.optMap();
                        if (jsonMapOptMap == null) {
                            throw new NullPointerException(str);
                        }
                    } else {
                        if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'view'");
                        }
                        JsonValue jsonValue6 = jsonValue5.toJsonValue();
                        if (jsonValue6 == null) {
                            throw new NullPointerException(str);
                        }
                        jsonMapOptMap = (JsonMap) jsonValue6;
                    }
                }
                super(companion.viewInfoFromJson(jsonMapOptMap), null);
                this.$$delegate_0 = ViewInfoKt.safeAreaAware(jsonMap);
                jsonValue = jsonMap.get("position");
                if (jsonValue != null) {
                    throw new JsonException("Missing required field: 'position'");
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString4 = jsonValue.optString();
                    if (strOptString4 != null) {
                        throw new NullPointerException(str);
                    }
                    jsonMapOptMap2 = (JsonMap) strOptString4;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString = jsonValue.optString();
                    if (strOptString != null) {
                        throw new NullPointerException(str);
                    }
                    jsonMapOptMap2 = (JsonMap) strOptString;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    jsonMapOptMap2 = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Double.valueOf(jsonValue.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    jsonMapOptMap2 = (JsonMap) Float.valueOf(jsonValue.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    jsonMapOptMap2 = (JsonMap) Integer.valueOf(jsonValue.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    jsonMapOptMap2 = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList = jsonValue.optList();
                    if (jsonListOptList != null) {
                        throw new NullPointerException(str);
                    }
                    jsonMapOptMap2 = (JsonMap) jsonListOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap2 = jsonValue.optMap();
                    if (jsonMapOptMap2 == null) {
                        throw new NullPointerException(str);
                    }
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'position'");
                    }
                    jsonValue2 = jsonValue.toJsonValue();
                    if (jsonValue2 != null) {
                        throw new NullPointerException(str);
                    }
                    jsonMapOptMap2 = jsonValue2;
                }
                Position positionFromJson = Position.fromJson(jsonMapOptMap2);
                Intrinsics.checkNotNullExpressionValue(positionFromJson, "fromJson(...)");
                this.position = positionFromJson;
                jsonValue3 = jsonMap.get(TCEventPropertiesNames.TCP_SIZE);
                if (jsonValue3 != null) {
                    throw new JsonException("Missing required field: '" + TCEventPropertiesNames.TCP_SIZE + '\'');
                }
                orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString3 = jsonValue3.optString();
                    if (strOptString3 != null) {
                        throw new NullPointerException(str);
                    }
                    jsonMapOptMap3 = (JsonMap) strOptString3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString2 = jsonValue3.optString();
                    if (strOptString2 != null) {
                        throw new NullPointerException(str);
                    }
                    jsonMapOptMap3 = (JsonMap) strOptString2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap3 = (JsonMap) Boolean.valueOf(jsonValue3.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    jsonMapOptMap3 = (JsonMap) Long.valueOf(jsonValue3.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    jsonMapOptMap3 = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue3.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    jsonMapOptMap3 = (JsonMap) Double.valueOf(jsonValue3.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    jsonMapOptMap3 = (JsonMap) Float.valueOf(jsonValue3.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    jsonMapOptMap3 = (JsonMap) Integer.valueOf(jsonValue3.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    jsonMapOptMap3 = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue3.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList2 = jsonValue3.optList();
                    if (jsonListOptList2 != null) {
                        throw new NullPointerException(str);
                    }
                    jsonMapOptMap3 = (JsonMap) jsonListOptList2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap3 = jsonValue3.optMap();
                    if (jsonMapOptMap3 == null) {
                        throw new NullPointerException(str);
                    }
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field '" + TCEventPropertiesNames.TCP_SIZE + '\'');
                    }
                    jsonValue4 = jsonValue3.toJsonValue();
                    if (jsonValue4 != null) {
                        throw new NullPointerException(str);
                    }
                    jsonMapOptMap3 = jsonValue4;
                }
                Size sizeFromJson = Size.fromJson(jsonMapOptMap3);
                Intrinsics.checkNotNullExpressionValue(sizeFromJson, "fromJson(...)");
                this.size = sizeFromJson;
                jsonMapOptionalMap = JsonExtensionsKt.optionalMap(jsonMap, "margin");
                if (jsonMapOptionalMap != null) {
                    marginFromJson = Margin.fromJson(jsonMapOptionalMap);
                } else {
                    marginFromJson = null;
                }
                this.margin = marginFromJson;
            }
            String strOptString6 = jsonValue5.optString();
            if (strOptString6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
            }
            jsonMapOptMap = (JsonMap) strOptString6;
        }
        str = "null cannot be cast to non-null type com.urbanairship.json.JsonMap";
        super(companion.viewInfoFromJson(jsonMapOptMap), null);
        this.$$delegate_0 = ViewInfoKt.safeAreaAware(jsonMap);
        jsonValue = jsonMap.get("position");
        if (jsonValue != null) {
            throw new JsonException("Missing required field: 'position'");
        }
        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            strOptString4 = jsonValue.optString();
            if (strOptString4 != null) {
                throw new NullPointerException(str);
            }
            jsonMapOptMap2 = (JsonMap) strOptString4;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            strOptString = jsonValue.optString();
            if (strOptString != null) {
                throw new NullPointerException(str);
            }
            jsonMapOptMap2 = (JsonMap) strOptString;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
            jsonMapOptMap2 = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            jsonMapOptMap2 = (JsonMap) Double.valueOf(jsonValue.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            jsonMapOptMap2 = (JsonMap) Float.valueOf(jsonValue.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
            jsonMapOptMap2 = (JsonMap) Integer.valueOf(jsonValue.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
            jsonMapOptMap2 = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            jsonListOptList = jsonValue.optList();
            if (jsonListOptList != null) {
                throw new NullPointerException(str);
            }
            jsonMapOptMap2 = (JsonMap) jsonListOptList;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            jsonMapOptMap2 = jsonValue.optMap();
            if (jsonMapOptMap2 == null) {
                throw new NullPointerException(str);
            }
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'position'");
            }
            jsonValue2 = jsonValue.toJsonValue();
            if (jsonValue2 != null) {
                throw new NullPointerException(str);
            }
            jsonMapOptMap2 = jsonValue2;
        }
        Position positionFromJson2 = Position.fromJson(jsonMapOptMap2);
        Intrinsics.checkNotNullExpressionValue(positionFromJson2, "fromJson(...)");
        this.position = positionFromJson2;
        jsonValue3 = jsonMap.get(TCEventPropertiesNames.TCP_SIZE);
        if (jsonValue3 != null) {
            throw new JsonException("Missing required field: '" + TCEventPropertiesNames.TCP_SIZE + '\'');
        }
        orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
            strOptString3 = jsonValue3.optString();
            if (strOptString3 != null) {
                throw new NullPointerException(str);
            }
            jsonMapOptMap3 = (JsonMap) strOptString3;
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            strOptString2 = jsonValue3.optString();
            if (strOptString2 != null) {
                throw new NullPointerException(str);
            }
            jsonMapOptMap3 = (JsonMap) strOptString2;
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            jsonMapOptMap3 = (JsonMap) Boolean.valueOf(jsonValue3.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            jsonMapOptMap3 = (JsonMap) Long.valueOf(jsonValue3.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
            jsonMapOptMap3 = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue3.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            jsonMapOptMap3 = (JsonMap) Double.valueOf(jsonValue3.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            jsonMapOptMap3 = (JsonMap) Float.valueOf(jsonValue3.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
            jsonMapOptMap3 = (JsonMap) Integer.valueOf(jsonValue3.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
            jsonMapOptMap3 = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue3.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            jsonListOptList2 = jsonValue3.optList();
            if (jsonListOptList2 != null) {
                throw new NullPointerException(str);
            }
            jsonMapOptMap3 = (JsonMap) jsonListOptList2;
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            jsonMapOptMap3 = jsonValue3.optMap();
            if (jsonMapOptMap3 == null) {
                throw new NullPointerException(str);
            }
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field '" + TCEventPropertiesNames.TCP_SIZE + '\'');
            }
            jsonValue4 = jsonValue3.toJsonValue();
            if (jsonValue4 != null) {
                throw new NullPointerException(str);
            }
            jsonMapOptMap3 = jsonValue4;
        }
        Size sizeFromJson2 = Size.fromJson(jsonMapOptMap3);
        Intrinsics.checkNotNullExpressionValue(sizeFromJson2, "fromJson(...)");
        this.size = sizeFromJson2;
        jsonMapOptionalMap = JsonExtensionsKt.optionalMap(jsonMap, "margin");
        if (jsonMapOptionalMap != null) {
            marginFromJson = Margin.fromJson(jsonMapOptionalMap);
        } else {
            marginFromJson = null;
        }
        this.margin = marginFromJson;
    }

    @NotNull
    public final Position getPosition() {
        return this.position;
    }

    @NotNull
    public final Size getSize() {
        return this.size;
    }

    @Nullable
    public final Margin getMargin() {
        return this.margin;
    }
}
