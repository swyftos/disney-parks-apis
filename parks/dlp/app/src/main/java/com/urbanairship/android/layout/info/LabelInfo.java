package com.urbanairship.android.layout.info;

import com.tagcommander.lib.p000serverside.ETCPaymentMethod;
import com.urbanairship.android.layout.environment.ThomasStateTrigger;
import com.urbanairship.android.layout.property.Border;
import com.urbanairship.android.layout.property.Color;
import com.urbanairship.android.layout.property.EnableBehaviorType;
import com.urbanairship.android.layout.property.EventHandler;
import com.urbanairship.android.layout.property.Image;
import com.urbanairship.android.layout.property.MarkdownOptions;
import com.urbanairship.android.layout.property.TextAppearance;
import com.urbanairship.android.layout.property.ViewType;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004LMNOB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010%R\u001a\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\"X\u0096\u0005¢\u0006\u0006\u001a\u0004\b(\u0010%R\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u0004\u0018\u00010.X\u0096\u0005¢\u0006\u0006\u001a\u0004\b/\u00100R\u0013\u00101\u001a\u0004\u0018\u000102¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u00105\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010 R\u001a\u00107\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\"X\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010%R\u0011\u0010:\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010 R\u0011\u0010<\u001a\u00020=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0012\u0010@\u001a\u00020AX\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0013\u0010D\u001a\u0004\u0018\u00010E¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0014\u0010H\u001a\u0004\u0018\u00010IX\u0096\u0005¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006P"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo;", "Lcom/urbanairship/android/layout/info/ViewInfo;", "Lcom/urbanairship/android/layout/info/View;", "Lcom/urbanairship/android/layout/info/Accessible;", "json", "Lcom/urbanairship/json/JsonMap;", "(Lcom/urbanairship/json/JsonMap;)V", "accessibilityHidden", "", "getAccessibilityHidden", "()Ljava/lang/Boolean;", "accessibilityRole", "Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole;", "getAccessibilityRole", "()Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole;", "setAccessibilityRole", "(Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole;)V", "backgroundColor", "Lcom/urbanairship/android/layout/property/Color;", "getBackgroundColor", "()Lcom/urbanairship/android/layout/property/Color;", "border", "Lcom/urbanairship/android/layout/property/Border;", "getBorder", "()Lcom/urbanairship/android/layout/property/Border;", "commonViewOverrides", "Lcom/urbanairship/android/layout/info/CommonViewOverrides;", "getCommonViewOverrides", "()Lcom/urbanairship/android/layout/info/CommonViewOverrides;", "contentDescription", "", "getContentDescription", "()Ljava/lang/String;", "enableBehaviors", "", "Lcom/urbanairship/android/layout/property/EnableBehaviorType;", "getEnableBehaviors", "()Ljava/util/List;", "eventHandlers", "Lcom/urbanairship/android/layout/property/EventHandler;", "getEventHandlers", "iconStart", "Lcom/urbanairship/android/layout/info/LabelInfo$IconStart;", "getIconStart", "()Lcom/urbanairship/android/layout/info/LabelInfo$IconStart;", "localizedContentDescription", "Lcom/urbanairship/android/layout/info/LocalizedContentDescription;", "getLocalizedContentDescription", "()Lcom/urbanairship/android/layout/info/LocalizedContentDescription;", "markdownOptions", "Lcom/urbanairship/android/layout/property/MarkdownOptions;", "getMarkdownOptions", "()Lcom/urbanairship/android/layout/property/MarkdownOptions;", "ref", "getRef", "stateTriggers", "Lcom/urbanairship/android/layout/environment/ThomasStateTrigger;", "getStateTriggers", "text", "getText", "textAppearance", "Lcom/urbanairship/android/layout/property/TextAppearance;", "getTextAppearance", "()Lcom/urbanairship/android/layout/property/TextAppearance;", "type", "Lcom/urbanairship/android/layout/property/ViewType;", "getType", "()Lcom/urbanairship/android/layout/property/ViewType;", "viewOverrides", "Lcom/urbanairship/android/layout/info/LabelInfo$ViewOverrides;", "getViewOverrides", "()Lcom/urbanairship/android/layout/info/LabelInfo$ViewOverrides;", "visibility", "Lcom/urbanairship/android/layout/info/VisibilityInfo;", "getVisibility", "()Lcom/urbanairship/android/layout/info/VisibilityInfo;", "AccessibilityRole", "AccessibilityRoleType", "IconStart", "ViewOverrides", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,944:1\n44#2,15:945\n79#2,16:960\n44#2,15:977\n1#3:976\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo\n*L\n509#1:945,15\n510#1:960,16\n513#1:977,15\n*E\n"})
public final class LabelInfo extends ViewInfo implements View, Accessible {
    private final /* synthetic */ View $$delegate_0;
    private final /* synthetic */ Accessible $$delegate_1;
    private AccessibilityRole accessibilityRole;
    private final IconStart iconStart;
    private final MarkdownOptions markdownOptions;
    private final String ref;
    private final String text;
    private final TextAppearance textAppearance;
    private final ViewOverrides viewOverrides;

    @Override // com.urbanairship.android.layout.info.Accessible
    @Nullable
    public Boolean getAccessibilityHidden() {
        return this.$$delegate_1.getAccessibilityHidden();
    }

    @Override // com.urbanairship.android.layout.info.View
    @Nullable
    public Color getBackgroundColor() {
        return this.$$delegate_0.getBackgroundColor();
    }

    @Override // com.urbanairship.android.layout.info.View
    @Nullable
    public Border getBorder() {
        return this.$$delegate_0.getBorder();
    }

    @Override // com.urbanairship.android.layout.info.View
    @Nullable
    public CommonViewOverrides getCommonViewOverrides() {
        return this.$$delegate_0.getCommonViewOverrides();
    }

    @Override // com.urbanairship.android.layout.info.Accessible
    @Nullable
    public String getContentDescription() {
        return this.$$delegate_1.getContentDescription();
    }

    @Override // com.urbanairship.android.layout.info.View
    @Nullable
    public List<EnableBehaviorType> getEnableBehaviors() {
        return this.$$delegate_0.getEnableBehaviors();
    }

    @Override // com.urbanairship.android.layout.info.View
    @Nullable
    public List<EventHandler> getEventHandlers() {
        return this.$$delegate_0.getEventHandlers();
    }

    @Override // com.urbanairship.android.layout.info.Accessible
    @Nullable
    public LocalizedContentDescription getLocalizedContentDescription() {
        return this.$$delegate_1.getLocalizedContentDescription();
    }

    @Override // com.urbanairship.android.layout.info.View
    @Nullable
    public List<ThomasStateTrigger> getStateTriggers() {
        return this.$$delegate_0.getStateTriggers();
    }

    @Override // com.urbanairship.android.layout.info.View
    @NotNull
    public ViewType getType() {
        return this.$$delegate_0.getType();
    }

    @Override // com.urbanairship.android.layout.info.View
    @Nullable
    public VisibilityInfo getVisibility() {
        return this.$$delegate_0.getVisibility();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u000b2\u00020\u0001:\u0003\u000b\f\rB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0001\u000e¨\u0006\u000f"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$IconStart;", "", "type", "Lcom/urbanairship/android/layout/info/LabelInfo$IconStart$Type;", "(Lcom/urbanairship/android/layout/info/LabelInfo$IconStart$Type;)V", "space", "", "getSpace", "()I", "getType", "()Lcom/urbanairship/android/layout/info/LabelInfo$IconStart$Type;", "Companion", "Floating", "Type", "Lcom/urbanairship/android/layout/info/LabelInfo$IconStart$Floating;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class IconStart {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final Type type;

        public /* synthetic */ IconStart(Type type, DefaultConstructorMarker defaultConstructorMarker) {
            this(type);
        }

        public abstract int getSpace();

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$IconStart$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/android/layout/info/LabelInfo$IconStart;", "json", "Lcom/urbanairship/json/JsonMap;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo$IconStart$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,944:1\n44#2,15:945\n44#2,15:961\n44#2,15:976\n1#3:960\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo$IconStart$Companion\n*L\n540#1:945,15\n541#1:961,15\n545#1:976,15\n*E\n"})
        public static final class Companion {

            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Type.values().length];
                    try {
                        iArr[Type.FLOATING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:117:0x029b  */
            /* JADX WARN: Code duplicated, block: B:119:0x02a3  */
            /* JADX WARN: Code duplicated, block: B:121:0x02b3  */
            /* JADX WARN: Code duplicated, block: B:123:0x02b9  */
            /* JADX WARN: Code duplicated, block: B:124:0x02bd  */
            /* JADX WARN: Code duplicated, block: B:126:0x02c3  */
            /* JADX WARN: Code duplicated, block: B:128:0x02cd  */
            /* JADX WARN: Code duplicated, block: B:130:0x02d3  */
            /* JADX WARN: Code duplicated, block: B:131:0x02d7  */
            /* JADX WARN: Code duplicated, block: B:133:0x02dd  */
            /* JADX WARN: Code duplicated, block: B:135:0x02e9  */
            /* JADX WARN: Code duplicated, block: B:136:0x02f6  */
            /* JADX WARN: Code duplicated, block: B:138:0x0302  */
            /* JADX WARN: Code duplicated, block: B:139:0x0310  */
            /* JADX WARN: Code duplicated, block: B:141:0x031c  */
            /* JADX WARN: Code duplicated, block: B:142:0x032c  */
            /* JADX WARN: Code duplicated, block: B:144:0x0338  */
            /* JADX WARN: Code duplicated, block: B:145:0x0346  */
            /* JADX WARN: Code duplicated, block: B:147:0x0352  */
            /* JADX WARN: Code duplicated, block: B:148:0x035f  */
            /* JADX WARN: Code duplicated, block: B:150:0x0369  */
            /* JADX WARN: Code duplicated, block: B:151:0x0375  */
            /* JADX WARN: Code duplicated, block: B:153:0x0380  */
            /* JADX WARN: Code duplicated, block: B:154:0x038f  */
            /* JADX WARN: Code duplicated, block: B:156:0x0399  */
            /* JADX WARN: Code duplicated, block: B:158:0x039f  */
            /* JADX WARN: Code duplicated, block: B:159:0x03a2  */
            /* JADX WARN: Code duplicated, block: B:161:0x03a8  */
            /* JADX WARN: Code duplicated, block: B:163:0x03b2  */
            /* JADX WARN: Code duplicated, block: B:166:0x03b9  */
            /* JADX WARN: Code duplicated, block: B:168:0x03bf  */
            /* JADX WARN: Code duplicated, block: B:170:0x03c9  */
            /* JADX WARN: Code duplicated, block: B:172:0x03cf  */
            /* JADX WARN: Code duplicated, block: B:175:0x03e0  */
            /* JADX WARN: Code duplicated, block: B:177:0x03e6  */
            /* JADX WARN: Code duplicated, block: B:179:0x040a  */
            /* JADX WARN: Code duplicated, block: B:181:0x0424  */
            /* JADX WARN: Instruction removed from duplicated block: B:177:0x03e6, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:179:0x040a, please report this as an issue */
            @NotNull
            public final IconStart fromJson(@NotNull JsonMap json) throws NoWhenBranchMatchedException, JsonException {
                String strOptString;
                String str;
                Integer numValueOf;
                int iIntValue;
                JsonValue jsonValue;
                KClass orCreateKotlinClass;
                JsonMap jsonValue2;
                JsonMap jsonMapOptMap;
                JsonList jsonListOptList;
                String strOptString2;
                String strOptString3;
                Intrinsics.checkNotNullParameter(json, "json");
                JsonValue jsonValue3 = json.get("type");
                if (jsonValue3 == null) {
                    throw new JsonException("Missing required field: 'type'");
                }
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString = jsonValue3.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString = jsonValue3.optString();
                    if (strOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString = (String) Boolean.valueOf(jsonValue3.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString = (String) Long.valueOf(jsonValue3.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString = (String) ULong.box-impl(ULong.constructor-impl(jsonValue3.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString = (String) Double.valueOf(jsonValue3.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString = (String) Float.valueOf(jsonValue3.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString = (String) Integer.valueOf(jsonValue3.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString = (String) UInt.box-impl(UInt.constructor-impl(jsonValue3.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    JsonList jsonListOptList2 = jsonValue3.optList();
                    if (jsonListOptList2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonListOptList2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    JsonMap jsonMapOptMap2 = jsonValue3.optMap();
                    if (jsonMapOptMap2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonMapOptMap2;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'type'");
                    }
                    String jsonValue4 = jsonValue3.toJsonValue();
                    if (jsonValue4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = jsonValue4;
                }
                Type typeFromJson = Type.INSTANCE.fromJson(strOptString);
                JsonValue jsonValue5 = json.get("space");
                if (jsonValue5 == null) {
                    throw new JsonException("Missing required field: 'space'");
                }
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Integer.class);
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    Object objOptString = jsonValue5.optString();
                    if (objOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    numValueOf = (Integer) objOptString;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            numValueOf = (Integer) Boolean.valueOf(jsonValue5.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            str = "Missing required field: '";
                            numValueOf = (Integer) Long.valueOf(jsonValue5.getLong(0L));
                        } else {
                            str = "Missing required field: '";
                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                                numValueOf = (Integer) ULong.box-impl(ULong.constructor-impl(jsonValue5.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                numValueOf = (Integer) Double.valueOf(jsonValue5.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                numValueOf = (Integer) Float.valueOf(jsonValue5.getFloat(0.0f));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                numValueOf = Integer.valueOf(jsonValue5.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                numValueOf = (Integer) UInt.box-impl(UInt.constructor-impl(jsonValue5.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                JsonList jsonListOptList3 = jsonValue5.optList();
                                if (jsonListOptList3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                                }
                                numValueOf = (Integer) jsonListOptList3;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                JsonMap jsonMapOptMap3 = jsonValue5.optMap();
                                if (jsonMapOptMap3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                                }
                                numValueOf = (Integer) jsonMapOptMap3;
                            } else {
                                if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException("Invalid type '" + Integer.class.getSimpleName() + "' for field 'space'");
                                }
                                Integer jsonValue6 = jsonValue5.toJsonValue();
                                if (jsonValue6 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                                }
                                numValueOf = jsonValue6;
                            }
                        }
                        iIntValue = numValueOf.intValue();
                        if (WhenMappings.$EnumSwitchMapping$0[typeFromJson.ordinal()] == 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        jsonValue = json.get("icon");
                        if (jsonValue != null) {
                            throw new JsonException(str + "icon'");
                        }
                        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                            strOptString3 = jsonValue.optString();
                            if (strOptString3 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap = (JsonMap) strOptString3;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            strOptString2 = jsonValue.optString();
                            if (strOptString2 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap = (JsonMap) strOptString2;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            jsonMapOptMap = (JsonMap) Boolean.valueOf(jsonValue.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            jsonMapOptMap = (JsonMap) Long.valueOf(jsonValue.getLong(0L));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                            jsonMapOptMap = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue.getLong(0L)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            jsonMapOptMap = (JsonMap) Double.valueOf(jsonValue.getDouble(0.0d));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                            jsonMapOptMap = (JsonMap) Float.valueOf(jsonValue.getFloat(0.0f));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                            jsonMapOptMap = (JsonMap) Integer.valueOf(jsonValue.getInt(0));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                            jsonMapOptMap = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue.getInt(0)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            jsonListOptList = jsonValue.optList();
                            if (jsonListOptList != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap = (JsonMap) jsonListOptList;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            jsonMapOptMap = jsonValue.optMap();
                            if (jsonMapOptMap == null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'icon'");
                            }
                            jsonValue2 = jsonValue.toJsonValue();
                            if (jsonValue2 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap = jsonValue2;
                        }
                        Image.Icon iconFromJson = Image.Icon.fromJson(jsonMapOptMap);
                        Intrinsics.checkNotNullExpressionValue(iconFromJson, "fromJson(...)");
                        return new Floating(iconFromJson, iIntValue);
                    }
                    Object objOptString2 = jsonValue5.optString();
                    if (objOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    numValueOf = (Integer) objOptString2;
                }
                str = "Missing required field: '";
                iIntValue = numValueOf.intValue();
                if (WhenMappings.$EnumSwitchMapping$0[typeFromJson.ordinal()] == 1) {
                    throw new NoWhenBranchMatchedException();
                }
                jsonValue = json.get("icon");
                if (jsonValue != null) {
                    throw new JsonException(str + "icon'");
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString3 = jsonValue.optString();
                    if (strOptString3 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = (JsonMap) strOptString3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString2 = jsonValue.optString();
                    if (strOptString2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = (JsonMap) strOptString2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap = (JsonMap) Boolean.valueOf(jsonValue.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    jsonMapOptMap = (JsonMap) Long.valueOf(jsonValue.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    jsonMapOptMap = (JsonMap) ULong.box-impl(ULong.constructor-impl(jsonValue.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    jsonMapOptMap = (JsonMap) Double.valueOf(jsonValue.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    jsonMapOptMap = (JsonMap) Float.valueOf(jsonValue.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    jsonMapOptMap = (JsonMap) Integer.valueOf(jsonValue.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    jsonMapOptMap = (JsonMap) UInt.box-impl(UInt.constructor-impl(jsonValue.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList = jsonValue.optList();
                    if (jsonListOptList != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = (JsonMap) jsonListOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap = jsonValue.optMap();
                    if (jsonMapOptMap == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'icon'");
                    }
                    jsonValue2 = jsonValue.toJsonValue();
                    if (jsonValue2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = jsonValue2;
                }
                Image.Icon iconFromJson2 = Image.Icon.fromJson(jsonMapOptMap);
                Intrinsics.checkNotNullExpressionValue(iconFromJson2, "fromJson(...)");
                return new Floating(iconFromJson2, iIntValue);
            }

            private Companion() {
            }
        }

        private IconStart(Type type) {
            this.type = type;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$IconStart$Floating;", "Lcom/urbanairship/android/layout/info/LabelInfo$IconStart;", "icon", "Lcom/urbanairship/android/layout/property/Image$Icon;", "space", "", "(Lcom/urbanairship/android/layout/property/Image$Icon;I)V", "getIcon", "()Lcom/urbanairship/android/layout/property/Image$Icon;", "getSpace", "()I", "component1", "component2", "copy", "equals", "", ETCPaymentMethod.OTHER, "", "hashCode", "toString", "", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Floating extends IconStart {
            private final Image.Icon icon;
            private final int space;

            public static /* synthetic */ Floating copy$default(Floating floating, Image.Icon icon, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    icon = floating.icon;
                }
                if ((i2 & 2) != 0) {
                    i = floating.space;
                }
                return floating.copy(icon, i);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Image.Icon getIcon() {
                return this.icon;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getSpace() {
                return this.space;
            }

            @NotNull
            public final Floating copy(@NotNull Image.Icon icon, int space) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                return new Floating(icon, space);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Floating)) {
                    return false;
                }
                Floating floating = (Floating) other;
                return Intrinsics.areEqual(this.icon, floating.icon) && this.space == floating.space;
            }

            public int hashCode() {
                return (this.icon.hashCode() * 31) + Integer.hashCode(this.space);
            }

            @NotNull
            public String toString() {
                return "Floating(icon=" + this.icon + ", space=" + this.space + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Floating(@NotNull Image.Icon icon, int i) {
                super(Type.FLOATING, null);
                Intrinsics.checkNotNullParameter(icon, "icon");
                this.icon = icon;
                this.space = i;
            }

            @NotNull
            public final Image.Icon getIcon() {
                return this.icon;
            }

            @Override // com.urbanairship.android.layout.info.LabelInfo.IconStart
            public int getSpace() {
                return this.space;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$IconStart$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "FLOATING", "Companion", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public enum Type {
            FLOATING("floating");

            private final String value;
            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            Type(String str) {
                this.value = str;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$IconStart$Type$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/android/layout/info/LabelInfo$IconStart$Type;", "value", "", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo$IconStart$Type$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,944:1\n288#2,2:945\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo$IconStart$Type$Companion\n*L\n531#1:945,2\n*E\n"})
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
                @NotNull
                public final Type fromJson(@NotNull String value) throws JsonException {
                    Object next;
                    Intrinsics.checkNotNullParameter(value, "value");
                    Iterator it = Type.getEntries().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!StringsKt.equals(((Type) next).getValue(), value, true));
                    Type type = (Type) next;
                    if (type != null) {
                        return type;
                    }
                    throw new JsonException("Invalid IconStart type: " + value);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00072\u00020\u0001:\u0002\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole;", "", "()V", "type", "Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRoleType;", "getType", "()Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRoleType;", "Companion", "Heading", "Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole$Heading;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class AccessibilityRole {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        public /* synthetic */ AccessibilityRole(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public abstract AccessibilityRoleType getType();

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole;", "json", "Lcom/urbanairship/json/JsonMap;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,944:1\n79#2,16:945\n79#2,16:961\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole$Companion\n*L\n575#1:945,16\n578#1:961,16\n*E\n"})
        public static final class Companion {

            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AccessibilityRoleType.values().length];
                    try {
                        iArr[AccessibilityRoleType.HEADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Nullable
            public final AccessibilityRole fromJson(@NotNull JsonMap json) throws NoWhenBranchMatchedException, JsonException {
                String strOptString;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(json, "json");
                JsonValue jsonValue = json.get("type");
                Integer num = null;
                if (jsonValue == null) {
                    strOptString = null;
                } else {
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
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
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
                        String jsonValue2 = jsonValue.toJsonValue();
                        if (jsonValue2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString = jsonValue2;
                    }
                }
                if (strOptString == null) {
                    return null;
                }
                AccessibilityRoleType accessibilityRoleTypeFromString = AccessibilityRoleType.INSTANCE.fromString(strOptString);
                int i = accessibilityRoleTypeFromString == null ? -1 : WhenMappings.$EnumSwitchMapping$0[accessibilityRoleTypeFromString.ordinal()];
                if (i == -1) {
                    return null;
                }
                if (i == 1) {
                    JsonValue jsonValue3 = json.get("level");
                    if (jsonValue3 != null) {
                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Integer.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class)) || Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            numValueOf = (Integer) jsonValue3.optString();
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            numValueOf = (Integer) Boolean.valueOf(jsonValue3.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            numValueOf = (Integer) Long.valueOf(jsonValue3.getLong(0L));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                            numValueOf = (Integer) ULong.box-impl(ULong.constructor-impl(jsonValue3.getLong(0L)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            numValueOf = (Integer) Double.valueOf(jsonValue3.getDouble(0.0d));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                            numValueOf = (Integer) Float.valueOf(jsonValue3.getFloat(0.0f));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                            numValueOf = Integer.valueOf(jsonValue3.getInt(0));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                            numValueOf = (Integer) UInt.box-impl(UInt.constructor-impl(jsonValue3.getInt(0)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            numValueOf = (Integer) jsonValue3.optList();
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            numValueOf = (Integer) jsonValue3.optMap();
                        } else {
                            if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException("Invalid type '" + Integer.class.getSimpleName() + "' for field 'level'");
                            }
                            numValueOf = (Integer) jsonValue3.toJsonValue();
                        }
                        num = numValueOf;
                    }
                    return new Heading(num != null ? num.intValue() : 1);
                }
                throw new NoWhenBranchMatchedException();
            }

            private Companion() {
            }
        }

        private AccessibilityRole() {
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole$Heading;", "Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRole;", "level", "", "(I)V", "getLevel", "()I", "type", "Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRoleType;", "getType", "()Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRoleType;", "component1", "copy", "equals", "", ETCPaymentMethod.OTHER, "", "hashCode", "toString", "", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Heading extends AccessibilityRole {
            private final int level;
            private final AccessibilityRoleType type;

            public static /* synthetic */ Heading copy$default(Heading heading, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = heading.level;
                }
                return heading.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getLevel() {
                return this.level;
            }

            @NotNull
            public final Heading copy(int level) {
                return new Heading(level);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Heading) && this.level == ((Heading) other).level;
            }

            public int hashCode() {
                return Integer.hashCode(this.level);
            }

            @NotNull
            public String toString() {
                return "Heading(level=" + this.level + ')';
            }

            public final int getLevel() {
                return this.level;
            }

            public Heading(int i) {
                super(null);
                this.level = i;
                this.type = AccessibilityRoleType.HEADING;
            }

            @Override // com.urbanairship.android.layout.info.LabelInfo.AccessibilityRole
            @NotNull
            public AccessibilityRoleType getType() {
                return this.type;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelInfo(@NotNull JsonMap jsonMap) throws JsonException {
        String strOptString;
        String jsonValue;
        JsonMap jsonMapOptMap;
        super(null);
        Intrinsics.checkNotNullParameter(jsonMap, "json");
        this.$$delegate_0 = ViewInfoKt.view(jsonMap);
        this.$$delegate_1 = ViewInfoKt.accessible(jsonMap);
        JsonValue jsonValue2 = jsonMap.get("text");
        if (jsonValue2 == null) {
            throw new JsonException("Missing required field: 'text'");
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
            JsonMap jsonMapOptMap2 = jsonValue2.optMap();
            if (jsonMapOptMap2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString = (String) jsonMapOptMap2;
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'text'");
            }
            String jsonValue3 = jsonValue2.toJsonValue();
            if (jsonValue3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString = jsonValue3;
        }
        this.text = strOptString;
        JsonValue jsonValue4 = jsonMap.get("ref");
        if (jsonValue4 == null) {
            jsonValue = null;
        } else {
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class)) || Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                jsonValue = jsonValue4.optString();
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                jsonValue = (String) Boolean.valueOf(jsonValue4.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                jsonValue = (String) Long.valueOf(jsonValue4.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                jsonValue = (String) ULong.box-impl(ULong.constructor-impl(jsonValue4.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                jsonValue = (String) Double.valueOf(jsonValue4.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                jsonValue = (String) Float.valueOf(jsonValue4.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                jsonValue = (String) Integer.valueOf(jsonValue4.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                jsonValue = (String) UInt.box-impl(UInt.constructor-impl(jsonValue4.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                jsonValue = (String) jsonValue4.optList();
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                jsonValue = (String) jsonValue4.optMap();
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'ref'");
                }
                jsonValue = jsonValue4.toJsonValue();
            }
        }
        this.ref = jsonValue;
        JsonMap jsonMapOptionalMap = JsonExtensionsKt.optionalMap(jsonMap, "icon_start");
        this.iconStart = jsonMapOptionalMap != null ? IconStart.INSTANCE.fromJson(jsonMapOptionalMap) : null;
        JsonValue jsonValue5 = jsonMap.get("text_appearance");
        if (jsonValue5 == null) {
            throw new JsonException("Missing required field: 'text_appearance'");
        }
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(JsonMap.class);
        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
            String strOptString2 = jsonValue5.optString();
            if (strOptString2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
            }
            jsonMapOptMap = (JsonMap) strOptString2;
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            String strOptString3 = jsonValue5.optString();
            if (strOptString3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
            }
            jsonMapOptMap = (JsonMap) strOptString3;
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            jsonMapOptMap = (JsonMap) Boolean.valueOf(jsonValue5.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            jsonMapOptMap = (JsonMap) Long.valueOf(jsonValue5.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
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
            JsonList jsonListOptList2 = jsonValue5.optList();
            if (jsonListOptList2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
            }
            jsonMapOptMap = (JsonMap) jsonListOptList2;
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            jsonMapOptMap = jsonValue5.optMap();
            if (jsonMapOptMap == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
            }
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'text_appearance'");
            }
            JsonMap jsonValue6 = jsonValue5.toJsonValue();
            if (jsonValue6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
            }
            jsonMapOptMap = jsonValue6;
        }
        TextAppearance textAppearanceFromJson = TextAppearance.fromJson(jsonMapOptMap);
        Intrinsics.checkNotNullExpressionValue(textAppearanceFromJson, "fromJson(...)");
        this.textAppearance = textAppearanceFromJson;
        JsonMap jsonMapOptionalMap2 = JsonExtensionsKt.optionalMap(jsonMap, "markdown");
        this.markdownOptions = jsonMapOptionalMap2 != null ? new MarkdownOptions(jsonMapOptionalMap2) : null;
        JsonMap jsonMapOptionalMap3 = JsonExtensionsKt.optionalMap(jsonMap, "accessibility_role");
        this.accessibilityRole = jsonMapOptionalMap3 != null ? AccessibilityRole.INSTANCE.fromJson(jsonMapOptionalMap3) : null;
        JsonMap jsonMapOptionalMap4 = JsonExtensionsKt.optionalMap(jsonMap, "view_overrides");
        this.viewOverrides = jsonMapOptionalMap4 != null ? new ViewOverrides(jsonMapOptionalMap4) : null;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getRef() {
        return this.ref;
    }

    @Nullable
    public final IconStart getIconStart() {
        return this.iconStart;
    }

    @NotNull
    public final TextAppearance getTextAppearance() {
        return this.textAppearance;
    }

    @Nullable
    public final MarkdownOptions getMarkdownOptions() {
        return this.markdownOptions;
    }

    @Nullable
    public final AccessibilityRole getAccessibilityRole() {
        return this.accessibilityRole;
    }

    public final void setAccessibilityRole(@Nullable AccessibilityRole accessibilityRole) {
        this.accessibilityRole = accessibilityRole;
    }

    @Nullable
    public final ViewOverrides getViewOverrides() {
        return this.viewOverrides;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0005"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRoleType;", "", "(Ljava/lang/String;I)V", "HEADING", "Companion", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum AccessibilityRoleType {
        HEADING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        public static EnumEntries<AccessibilityRoleType> getEntries() {
            return $ENTRIES;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRoleType$Companion;", "", "()V", "fromString", "Lcom/urbanairship/android/layout/info/LabelInfo$AccessibilityRoleType;", "value", "", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @Nullable
            public final AccessibilityRoleType fromString(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                String lowerCase = value.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "heading")) {
                    return AccessibilityRoleType.HEADING;
                }
                return null;
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001f\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u001f\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/urbanairship/android/layout/info/LabelInfo$ViewOverrides;", "", "json", "Lcom/urbanairship/json/JsonMap;", "(Lcom/urbanairship/json/JsonMap;)V", "iconStart", "", "Lcom/urbanairship/android/layout/info/ViewPropertyOverride;", "Lcom/urbanairship/android/layout/info/LabelInfo$IconStart;", "getIconStart", "()Ljava/util/List;", "ref", "", "getRef", "text", "getText", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo$ViewOverrides\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,944:1\n1549#2:945\n1620#2,3:946\n1549#2:949\n1620#2,3:950\n1549#2:953\n1620#2,3:954\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/LabelInfo$ViewOverrides\n*L\n587#1:945\n587#1:946,3\n590#1:949\n590#1:950,3\n593#1:953\n593#1:954,3\n*E\n"})
    public static final class ViewOverrides {
        private final List iconStart;
        private final List ref;
        private final List text;

        public ViewOverrides(@NotNull JsonMap jsonMap) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(jsonMap, "json");
            JsonList<JsonValue> jsonListOptionalList = JsonExtensionsKt.optionalList(jsonMap, "text");
            ArrayList arrayList3 = null;
            if (jsonListOptionalList != null) {
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListOptionalList, 10));
                for (JsonValue jsonValue : jsonListOptionalList) {
                    Intrinsics.checkNotNull(jsonValue);
                    arrayList.add(new ViewPropertyOverride(jsonValue, new Function1() { // from class: com.urbanairship.android.layout.info.LabelInfo$ViewOverrides$text$1$1
                        public final String invoke(JsonValue jsonValue2) {
                            Intrinsics.checkNotNullParameter(jsonValue2, "value");
                            return jsonValue2.optString();
                        }
                    }));
                }
            } else {
                arrayList = null;
            }
            this.text = arrayList;
            JsonList<JsonValue> jsonListOptionalList2 = JsonExtensionsKt.optionalList(jsonMap, "icon_start");
            if (jsonListOptionalList2 != null) {
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListOptionalList2, 10));
                for (JsonValue jsonValue2 : jsonListOptionalList2) {
                    Intrinsics.checkNotNull(jsonValue2);
                    arrayList2.add(new ViewPropertyOverride(jsonValue2, new Function1() { // from class: com.urbanairship.android.layout.info.LabelInfo$ViewOverrides$iconStart$1$1
                        public final LabelInfo.IconStart invoke(JsonValue jsonValue3) {
                            Intrinsics.checkNotNullParameter(jsonValue3, "value");
                            LabelInfo.IconStart.Companion companion = LabelInfo.IconStart.INSTANCE;
                            JsonMap jsonMapOptMap = jsonValue3.optMap();
                            Intrinsics.checkNotNullExpressionValue(jsonMapOptMap, "optMap(...)");
                            return companion.fromJson(jsonMapOptMap);
                        }
                    }));
                }
            } else {
                arrayList2 = null;
            }
            this.iconStart = arrayList2;
            JsonList<JsonValue> jsonListOptionalList3 = JsonExtensionsKt.optionalList(jsonMap, "ref");
            if (jsonListOptionalList3 != null) {
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListOptionalList3, 10));
                for (JsonValue jsonValue3 : jsonListOptionalList3) {
                    Intrinsics.checkNotNull(jsonValue3);
                    arrayList3.add(new ViewPropertyOverride(jsonValue3, new Function1() { // from class: com.urbanairship.android.layout.info.LabelInfo$ViewOverrides$ref$1$1
                        public final String invoke(JsonValue jsonValue4) {
                            Intrinsics.checkNotNullParameter(jsonValue4, "value");
                            return jsonValue4.optString();
                        }
                    }));
                }
            }
            this.ref = arrayList3;
        }

        @Nullable
        public final List<ViewPropertyOverride<String>> getText() {
            return this.text;
        }

        @Nullable
        public final List<ViewPropertyOverride<IconStart>> getIconStart() {
            return this.iconStart;
        }

        @Nullable
        public final List<ViewPropertyOverride<String>> getRef() {
            return this.ref;
        }
    }
}
