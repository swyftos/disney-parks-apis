package com.urbanairship.android.layout.info;

import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.android.layout.environment.ThomasStateTrigger;
import com.urbanairship.android.layout.property.Border;
import com.urbanairship.android.layout.property.Color;
import com.urbanairship.android.layout.property.EnableBehaviorType;
import com.urbanairship.android.layout.property.EventHandler;
import com.urbanairship.android.layout.property.FormInputType;
import com.urbanairship.android.layout.property.Image;
import com.urbanairship.android.layout.property.SmsLocale;
import com.urbanairship.android.layout.property.TextInputTextAppearance;
import com.urbanairship.android.layout.property.ViewType;
import com.urbanairship.android.layout.reporting.AttributeName;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.json.matchers.ExactValueMatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002]^B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0096\u0005¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010*\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010&X\u0096\u0005¢\u0006\u0006\u001a\u0004\b,\u0010)R\u0013\u0010-\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0013\u0010/\u001a\u0004\u0018\u000100¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0012\u00103\u001a\u00020\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u0010 R\u0011\u00105\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0012\u00109\u001a\u00020\nX\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u0004\u0018\u00010<X\u0096\u0005¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010?\u001a\u0004\u0018\u00010@X\u0096\u0005¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010C\u001a\u0004\u0018\u00010@X\u0096\u0005¢\u0006\u0006\u001a\u0004\bD\u0010BR\u0014\u0010E\u001a\u0004\u0018\u00010@X\u0096\u0005¢\u0006\u0006\u001a\u0004\bF\u0010BR\u0019\u0010G\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bI\u0010)R\u001a\u0010J\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010&X\u0096\u0005¢\u0006\u0006\u001a\u0004\bL\u0010)R\u0011\u0010M\u001a\u00020N¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0012\u0010Q\u001a\u00020RX\u0096\u0005¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0013\u0010U\u001a\u0004\u0018\u00010V¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0014\u0010Y\u001a\u0004\u0018\u00010ZX\u0096\u0005¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006_"}, d2 = {"Lcom/urbanairship/android/layout/info/TextInputInfo;", "Lcom/urbanairship/android/layout/info/ViewInfo;", "Lcom/urbanairship/android/layout/info/View;", "Lcom/urbanairship/android/layout/info/Identifiable;", "Lcom/urbanairship/android/layout/info/Accessible;", "Lcom/urbanairship/android/layout/info/Validatable;", "json", "Lcom/urbanairship/json/JsonMap;", "(Lcom/urbanairship/json/JsonMap;)V", "accessibilityHidden", "", "getAccessibilityHidden", "()Ljava/lang/Boolean;", "attributeName", "Lcom/urbanairship/android/layout/reporting/AttributeName;", "getAttributeName", "()Lcom/urbanairship/android/layout/reporting/AttributeName;", "backgroundColor", "Lcom/urbanairship/android/layout/property/Color;", "getBackgroundColor", "()Lcom/urbanairship/android/layout/property/Color;", "border", "Lcom/urbanairship/android/layout/property/Border;", "getBorder", "()Lcom/urbanairship/android/layout/property/Border;", "commonViewOverrides", "Lcom/urbanairship/android/layout/info/CommonViewOverrides;", "getCommonViewOverrides", "()Lcom/urbanairship/android/layout/info/CommonViewOverrides;", "contentDescription", "", "getContentDescription", "()Ljava/lang/String;", "emailRegistrationOptions", "Lcom/urbanairship/android/layout/info/ThomasEmailRegistrationOptions;", "getEmailRegistrationOptions", "()Lcom/urbanairship/android/layout/info/ThomasEmailRegistrationOptions;", "enableBehaviors", "", "Lcom/urbanairship/android/layout/property/EnableBehaviorType;", "getEnableBehaviors", "()Ljava/util/List;", "eventHandlers", "Lcom/urbanairship/android/layout/property/EventHandler;", "getEventHandlers", "hintText", "getHintText", "iconEnd", "Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd;", "getIconEnd", "()Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd;", "identifier", "getIdentifier", "inputType", "Lcom/urbanairship/android/layout/property/FormInputType;", "getInputType", "()Lcom/urbanairship/android/layout/property/FormInputType;", "isRequired", "()Z", "localizedContentDescription", "Lcom/urbanairship/android/layout/info/LocalizedContentDescription;", "getLocalizedContentDescription", "()Lcom/urbanairship/android/layout/info/LocalizedContentDescription;", "onEdit", "Lcom/urbanairship/android/layout/info/ValidationAction;", "getOnEdit", "()Lcom/urbanairship/android/layout/info/ValidationAction;", "onError", "getOnError", "onValid", "getOnValid", "smsLocales", "Lcom/urbanairship/android/layout/property/SmsLocale;", "getSmsLocales", "stateTriggers", "Lcom/urbanairship/android/layout/environment/ThomasStateTrigger;", "getStateTriggers", "textAppearance", "Lcom/urbanairship/android/layout/property/TextInputTextAppearance;", "getTextAppearance", "()Lcom/urbanairship/android/layout/property/TextInputTextAppearance;", ThomasState.TYPE, "Lcom/urbanairship/android/layout/property/ViewType;", "getType", "()Lcom/urbanairship/android/layout/property/ViewType;", "viewOverrides", "Lcom/urbanairship/android/layout/info/TextInputInfo$ViewOverrides;", "getViewOverrides", "()Lcom/urbanairship/android/layout/info/TextInputInfo$ViewOverrides;", "visibility", "Lcom/urbanairship/android/layout/info/VisibilityInfo;", "getVisibility", "()Lcom/urbanairship/android/layout/info/VisibilityInfo;", "IconEnd", "ViewOverrides", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/TextInputInfo\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,944:1\n44#2,15:945\n79#2,16:960\n44#2,15:976\n79#2,16:991\n1#3:1007\n1549#4:1008\n1620#4,3:1009\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/TextInputInfo\n*L\n628#1:945,15\n629#1:960,16\n631#1:976,15\n633#1:991,16\n646#1:1008\n646#1:1009,3\n*E\n"})
public final class TextInputInfo extends ViewInfo implements View, Identifiable, Accessible, Validatable {
    private final /* synthetic */ View $$delegate_0;
    private final /* synthetic */ Identifiable $$delegate_1;
    private final /* synthetic */ Accessible $$delegate_2;
    private final /* synthetic */ ValidatableInfo $$delegate_3;
    private final AttributeName attributeName;
    private final ThomasEmailRegistrationOptions emailRegistrationOptions;
    private final String hintText;
    private final IconEnd iconEnd;
    private final FormInputType inputType;
    private final List smsLocales;
    private final TextInputTextAppearance textAppearance;
    private final ViewOverrides viewOverrides;

    @Override // com.urbanairship.android.layout.info.Accessible
    @Nullable
    public Boolean getAccessibilityHidden() {
        return this.$$delegate_2.getAccessibilityHidden();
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
        return this.$$delegate_2.getContentDescription();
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

    @Override // com.urbanairship.android.layout.info.Identifiable
    @NotNull
    public String getIdentifier() {
        return this.$$delegate_1.getIdentifier();
    }

    @Override // com.urbanairship.android.layout.info.Accessible
    @Nullable
    public LocalizedContentDescription getLocalizedContentDescription() {
        return this.$$delegate_2.getLocalizedContentDescription();
    }

    @Override // com.urbanairship.android.layout.info.Validatable
    @Nullable
    public ValidationAction getOnEdit() {
        return this.$$delegate_3.getOnEdit();
    }

    @Override // com.urbanairship.android.layout.info.Validatable
    @Nullable
    public ValidationAction getOnError() {
        return this.$$delegate_3.getOnError();
    }

    @Override // com.urbanairship.android.layout.info.Validatable
    @Nullable
    public ValidationAction getOnValid() {
        return this.$$delegate_3.getOnValid();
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

    @Override // com.urbanairship.android.layout.info.Validatable
    public boolean isRequired() {
        return this.$$delegate_3.isRequired();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00072\u00020\u0001:\u0003\u0007\b\tB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\n¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd;", "", ThomasState.TYPE, "Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Type;", "(Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Type;)V", "getType", "()Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Type;", "Companion", "Floating", "Type", "Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Floating;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class IconEnd {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final Type type;

        public /* synthetic */ IconEnd(Type type, DefaultConstructorMarker defaultConstructorMarker) {
            this(type);
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd;", "json", "Lcom/urbanairship/json/JsonMap;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Companion\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,944:1\n44#2,15:945\n44#2,15:961\n1#3:960\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Companion\n*L\n674#1:945,15\n678#1:961,15\n*E\n"})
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

            @NotNull
            public final IconEnd fromJson(@NotNull JsonMap json) throws JsonException {
                String strOptString;
                JsonMap jsonMapOptMap;
                Intrinsics.checkNotNullParameter(json, "json");
                JsonValue jsonValue = json.get(ThomasState.TYPE);
                if (jsonValue == null) {
                    throw new JsonException("Missing required field: '" + ThomasState.TYPE + '\'');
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
                    strOptString = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString = (String) Double.valueOf(jsonValue.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString = (String) Float.valueOf(jsonValue.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString = (String) Integer.valueOf(jsonValue.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    Object objOptList = jsonValue.optList();
                    if (objOptList == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) objOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    Object objOptMap = jsonValue.optMap();
                    if (objOptMap == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) objOptMap;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + ThomasState.TYPE + '\'');
                    }
                    Object jsonValue2 = jsonValue.getJsonValue();
                    if (jsonValue2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString = (String) jsonValue2;
                }
                if (WhenMappings.$EnumSwitchMapping$0[Type.INSTANCE.fromJson(strOptString).ordinal()] != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                JsonValue jsonValue3 = json.get("icon");
                if (jsonValue3 == null) {
                    throw new JsonException("Missing required field: 'icon'");
                }
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    Object objOptString = jsonValue3.optString();
                    if (objOptString == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = (JsonMap) objOptString;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    Object objOptString2 = jsonValue3.optString();
                    if (objOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = (JsonMap) objOptString2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap = (JsonMap) Boolean.valueOf(jsonValue3.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    jsonMapOptMap = (JsonMap) Long.valueOf(jsonValue3.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    jsonMapOptMap = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue3.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    jsonMapOptMap = (JsonMap) Double.valueOf(jsonValue3.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    jsonMapOptMap = (JsonMap) Float.valueOf(jsonValue3.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    jsonMapOptMap = (JsonMap) Integer.valueOf(jsonValue3.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    jsonMapOptMap = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue3.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    JsonSerializable jsonSerializableOptList = jsonValue3.optList();
                    if (jsonSerializableOptList == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = (JsonMap) jsonSerializableOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap = jsonValue3.optMap();
                    if (jsonMapOptMap == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'icon'");
                    }
                    JsonSerializable jsonValue4 = jsonValue3.getJsonValue();
                    if (jsonValue4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap = (JsonMap) jsonValue4;
                }
                Image.Icon iconFromJson = Image.Icon.fromJson(jsonMapOptMap);
                Intrinsics.checkNotNullExpressionValue(iconFromJson, "fromJson(...)");
                return new Floating(iconFromJson);
            }

            private Companion() {
            }
        }

        private IconEnd(Type type) {
            this.type = type;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Floating;", "Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd;", "icon", "Lcom/urbanairship/android/layout/property/Image$Icon;", "(Lcom/urbanairship/android/layout/property/Image$Icon;)V", "getIcon", "()Lcom/urbanairship/android/layout/property/Image$Icon;", "component1", "copy", ExactValueMatcher.EQUALS_VALUE_KEY, "", "other", "", "hashCode", "", "toString", "", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Floating extends IconEnd {
            private final Image.Icon icon;

            public static /* synthetic */ Floating copy$default(Floating floating, Image.Icon icon, int i, Object obj) {
                if ((i & 1) != 0) {
                    icon = floating.icon;
                }
                return floating.copy(icon);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Image.Icon getIcon() {
                return this.icon;
            }

            @NotNull
            public final Floating copy(@NotNull Image.Icon icon) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                return new Floating(icon);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Floating) && Intrinsics.areEqual(this.icon, ((Floating) other).icon);
            }

            public int hashCode() {
                return this.icon.hashCode();
            }

            @NotNull
            public String toString() {
                return "Floating(icon=" + this.icon + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Floating(@NotNull Image.Icon icon) {
                super(Type.FLOATING, null);
                Intrinsics.checkNotNullParameter(icon, "icon");
                this.icon = icon;
            }

            @NotNull
            public final Image.Icon getIcon() {
                return this.icon;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "FLOATING", "Companion", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Type$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Type;", "value", "", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Type$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,944:1\n288#2,2:945\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/TextInputInfo$IconEnd$Type$Companion\n*L\n665#1:945,2\n*E\n"})
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @NotNull
                public final Type fromJson(@NotNull String value) throws JsonException {
                    Type next;
                    Intrinsics.checkNotNullParameter(value, "value");
                    Iterator<Type> it = Type.getEntries().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!StringsKt.equals(next.getValue(), value, true));
                    Type type = next;
                    if (type != null) {
                        return type;
                    }
                    throw new JsonException("Invalid IconEnd type: " + value);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:159:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x0402  */
    /* JADX WARN: Code duplicated, block: B:162:0x0410  */
    /* JADX WARN: Code duplicated, block: B:164:0x0416  */
    /* JADX WARN: Code duplicated, block: B:165:0x041a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0420  */
    /* JADX WARN: Code duplicated, block: B:169:0x042a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0430  */
    /* JADX WARN: Code duplicated, block: B:172:0x0434  */
    /* JADX WARN: Code duplicated, block: B:174:0x043a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0446  */
    /* JADX WARN: Code duplicated, block: B:177:0x0453  */
    /* JADX WARN: Code duplicated, block: B:179:0x045f  */
    /* JADX WARN: Code duplicated, block: B:180:0x046d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0479  */
    /* JADX WARN: Code duplicated, block: B:183:0x0489  */
    /* JADX WARN: Code duplicated, block: B:185:0x0495  */
    /* JADX WARN: Code duplicated, block: B:186:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:188:0x04af  */
    /* JADX WARN: Code duplicated, block: B:189:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:197:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:198:0x0504  */
    /* JADX WARN: Code duplicated, block: B:200:0x050e  */
    /* JADX WARN: Code duplicated, block: B:202:0x0514  */
    /* JADX WARN: Code duplicated, block: B:203:0x0517  */
    /* JADX WARN: Code duplicated, block: B:205:0x051d  */
    /* JADX WARN: Code duplicated, block: B:207:0x0527  */
    /* JADX WARN: Code duplicated, block: B:210:0x052e  */
    /* JADX WARN: Code duplicated, block: B:212:0x0534  */
    /* JADX WARN: Code duplicated, block: B:214:0x053e  */
    /* JADX WARN: Code duplicated, block: B:216:0x0544  */
    /* JADX WARN: Code duplicated, block: B:218:0x0548  */
    /* JADX WARN: Code duplicated, block: B:219:0x054f  */
    /* JADX WARN: Code duplicated, block: B:222:0x055a  */
    /* JADX WARN: Code duplicated, block: B:223:0x0560  */
    /* JADX WARN: Code duplicated, block: B:229:0x0576  */
    /* JADX WARN: Code duplicated, block: B:232:0x0581  */
    /* JADX WARN: Code duplicated, block: B:235:0x0598 A[LOOP:0: B:233:0x0592->B:235:0x0598, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:237:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:240:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:242:0x05b2  */
    /* JADX WARN: Instruction removed from duplicated block: B:242:0x05b2, please report this as an issue */
    public TextInputInfo(@NotNull JsonMap json) throws JsonException {
        String strOptString;
        String strOptString2;
        String str;
        JsonMap jsonMapOptMap;
        JsonValue jsonValue;
        KClass orCreateKotlinClass;
        JsonSerializable jsonValue2;
        JsonMap jsonMapOptMap2;
        JsonSerializable jsonSerializableOptList;
        Object objOptString;
        Object objOptString2;
        IconEnd iconEndFromJson;
        JsonMap jsonMapOptionalMap;
        ViewOverrides viewOverrides;
        JsonValue jsonValue3;
        ThomasEmailRegistrationOptions thomasEmailRegistrationOptionsFromJson;
        JsonList jsonListOptionalList;
        ArrayList arrayList;
        SmsLocale.Companion companion;
        ArrayList arrayList2;
        Iterator<JsonValue> it;
        super(null);
        Intrinsics.checkNotNullParameter(json, "json");
        this.$$delegate_0 = ViewInfoKt.view(json);
        this.$$delegate_1 = ViewInfoKt.identifiable(json);
        this.$$delegate_2 = ViewInfoKt.accessible(json);
        this.$$delegate_3 = ViewInfoKt.validatable(json);
        JsonValue jsonValue4 = json.get("input_type");
        if (jsonValue4 == null) {
            throw new JsonException("Missing required field: 'input_type'");
        }
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
            strOptString = jsonValue4.optString();
            if (strOptString == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            strOptString = jsonValue4.optString();
            if (strOptString == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            strOptString = (String) Boolean.valueOf(jsonValue4.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            strOptString = (String) Long.valueOf(jsonValue4.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
            strOptString = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue4.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            strOptString = (String) Double.valueOf(jsonValue4.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            strOptString = (String) Float.valueOf(jsonValue4.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
            strOptString = (String) Integer.valueOf(jsonValue4.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
            strOptString = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue4.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            Object objOptList = jsonValue4.optList();
            if (objOptList == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString = (String) objOptList;
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            Object objOptMap = jsonValue4.optMap();
            if (objOptMap == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString = (String) objOptMap;
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'input_type'");
            }
            Object jsonValue5 = jsonValue4.getJsonValue();
            if (jsonValue5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            strOptString = (String) jsonValue5;
        }
        FormInputType formInputTypeFrom = FormInputType.from(strOptString);
        Intrinsics.checkNotNullExpressionValue(formInputTypeFrom, "from(...)");
        this.inputType = formInputTypeFrom;
        JsonValue jsonValue6 = json.get("place_holder");
        if (jsonValue6 == null) {
            strOptString2 = null;
        } else {
            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class)) || Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                strOptString2 = jsonValue6.optString();
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                strOptString2 = (String) Boolean.valueOf(jsonValue6.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                strOptString2 = (String) Long.valueOf(jsonValue6.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                strOptString2 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue6.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                strOptString2 = (String) Double.valueOf(jsonValue6.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                strOptString2 = (String) Float.valueOf(jsonValue6.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                strOptString2 = (String) Integer.valueOf(jsonValue6.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                strOptString2 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue6.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                strOptString2 = (String) jsonValue6.optList();
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                strOptString2 = (String) jsonValue6.optMap();
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'place_holder'");
                }
                strOptString2 = (String) jsonValue6.getJsonValue();
            }
        }
        this.hintText = strOptString2;
        JsonValue jsonValue7 = json.get("text_appearance");
        if (jsonValue7 == null) {
            throw new JsonException("Missing required field: 'text_appearance'");
        }
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(JsonMap.class);
        if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
            Object objOptString3 = jsonValue7.optString();
            if (objOptString3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
            }
            jsonMapOptMap = (JsonMap) objOptString3;
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap = (JsonMap) Boolean.valueOf(jsonValue7.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    str = "' for field '";
                    jsonMapOptMap = (JsonMap) Long.valueOf(jsonValue7.getLong(0L));
                } else {
                    str = "' for field '";
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        jsonMapOptMap = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue7.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        jsonMapOptMap = (JsonMap) Double.valueOf(jsonValue7.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        jsonMapOptMap = (JsonMap) Float.valueOf(jsonValue7.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        jsonMapOptMap = (JsonMap) Integer.valueOf(jsonValue7.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        jsonMapOptMap = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue7.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        JsonSerializable jsonSerializableOptList2 = jsonValue7.optList();
                        if (jsonSerializableOptList2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap = (JsonMap) jsonSerializableOptList2;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        jsonMapOptMap = jsonValue7.optMap();
                        if (jsonMapOptMap == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                    } else {
                        if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "text_appearance'");
                        }
                        JsonSerializable jsonValue8 = jsonValue7.getJsonValue();
                        if (jsonValue8 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap = (JsonMap) jsonValue8;
                    }
                }
                TextInputTextAppearance textInputTextAppearanceFromJson = TextInputTextAppearance.fromJson(jsonMapOptMap);
                Intrinsics.checkNotNullExpressionValue(textInputTextAppearanceFromJson, "fromJson(...)");
                this.textAppearance = textInputTextAppearanceFromJson;
                this.attributeName = AttributeName.attributeNameFromJson(json);
                jsonValue = json.get("icon_end");
                if (jsonValue == null) {
                    jsonMapOptMap2 = null;
                } else {
                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                        objOptString2 = jsonValue.optString();
                        if (objOptString2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) objOptString2;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        objOptString = jsonValue.optString();
                        if (objOptString != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) objOptString;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        jsonMapOptMap2 = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Double.valueOf(jsonValue.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Float.valueOf(jsonValue.getFloat(0.0f));
                    } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Integer.valueOf(jsonValue.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        jsonMapOptMap2 = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        jsonSerializableOptList = jsonValue.optList();
                        if (jsonSerializableOptList != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) jsonSerializableOptList;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        jsonMapOptMap2 = jsonValue.optMap();
                        if (jsonMapOptMap2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "icon_end'");
                        }
                        jsonValue2 = jsonValue.getJsonValue();
                        if (jsonValue2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) jsonValue2;
                    }
                }
                if (jsonMapOptMap2 != null) {
                    iconEndFromJson = IconEnd.INSTANCE.fromJson(jsonMapOptMap2);
                } else {
                    iconEndFromJson = null;
                }
                this.iconEnd = iconEndFromJson;
                jsonMapOptionalMap = JsonExtensionsKt.optionalMap(json, "view_overrides");
                if (jsonMapOptionalMap != null) {
                    viewOverrides = new ViewOverrides(jsonMapOptionalMap);
                } else {
                    viewOverrides = null;
                }
                this.viewOverrides = viewOverrides;
                jsonValue3 = json.get("email_registration");
                if (jsonValue3 == null && formInputTypeFrom == FormInputType.EMAIL) {
                    thomasEmailRegistrationOptionsFromJson = ThomasEmailRegistrationOptions.INSTANCE.fromJson(jsonValue3);
                } else {
                    thomasEmailRegistrationOptionsFromJson = null;
                }
                this.emailRegistrationOptions = thomasEmailRegistrationOptionsFromJson;
                jsonListOptionalList = JsonExtensionsKt.optionalList(json, "locales");
                if (jsonListOptionalList != null) {
                    companion = SmsLocale.INSTANCE;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListOptionalList, 10));
                    it = jsonListOptionalList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(companion.fromJson(it.next()));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = null;
                }
                this.smsLocales = arrayList;
            }
            Object objOptString4 = jsonValue7.optString();
            if (objOptString4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
            }
            jsonMapOptMap = (JsonMap) objOptString4;
        }
        str = "' for field '";
        TextInputTextAppearance textInputTextAppearanceFromJson2 = TextInputTextAppearance.fromJson(jsonMapOptMap);
        Intrinsics.checkNotNullExpressionValue(textInputTextAppearanceFromJson2, "fromJson(...)");
        this.textAppearance = textInputTextAppearanceFromJson2;
        this.attributeName = AttributeName.attributeNameFromJson(json);
        jsonValue = json.get("icon_end");
        if (jsonValue == null) {
            jsonMapOptMap2 = null;
        } else {
            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                objOptString2 = jsonValue.optString();
                if (objOptString2 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap2 = (JsonMap) objOptString2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                objOptString = jsonValue.optString();
                if (objOptString != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap2 = (JsonMap) objOptString;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                jsonMapOptMap2 = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                jsonMapOptMap2 = (JsonMap) Double.valueOf(jsonValue.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                jsonMapOptMap2 = (JsonMap) Float.valueOf(jsonValue.getFloat(0.0f));
            } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                jsonMapOptMap2 = (JsonMap) Integer.valueOf(jsonValue.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                jsonMapOptMap2 = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                jsonSerializableOptList = jsonValue.optList();
                if (jsonSerializableOptList != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap2 = (JsonMap) jsonSerializableOptList;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                jsonMapOptMap2 = jsonValue.optMap();
                if (jsonMapOptMap2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "icon_end'");
                }
                jsonValue2 = jsonValue.getJsonValue();
                if (jsonValue2 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap2 = (JsonMap) jsonValue2;
            }
        }
        if (jsonMapOptMap2 != null) {
            iconEndFromJson = IconEnd.INSTANCE.fromJson(jsonMapOptMap2);
        } else {
            iconEndFromJson = null;
        }
        this.iconEnd = iconEndFromJson;
        jsonMapOptionalMap = JsonExtensionsKt.optionalMap(json, "view_overrides");
        if (jsonMapOptionalMap != null) {
            viewOverrides = new ViewOverrides(jsonMapOptionalMap);
        } else {
            viewOverrides = null;
        }
        this.viewOverrides = viewOverrides;
        jsonValue3 = json.get("email_registration");
        if (jsonValue3 == null) {
            thomasEmailRegistrationOptionsFromJson = null;
        } else {
            thomasEmailRegistrationOptionsFromJson = null;
        }
        this.emailRegistrationOptions = thomasEmailRegistrationOptionsFromJson;
        jsonListOptionalList = JsonExtensionsKt.optionalList(json, "locales");
        if (jsonListOptionalList != null) {
            companion = SmsLocale.INSTANCE;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListOptionalList, 10));
            it = jsonListOptionalList.iterator();
            while (it.hasNext()) {
                arrayList2.add(companion.fromJson(it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        this.smsLocales = arrayList;
    }

    @NotNull
    public final FormInputType getInputType() {
        return this.inputType;
    }

    @Nullable
    public final String getHintText() {
        return this.hintText;
    }

    @NotNull
    public final TextInputTextAppearance getTextAppearance() {
        return this.textAppearance;
    }

    @Nullable
    public final AttributeName getAttributeName() {
        return this.attributeName;
    }

    @Nullable
    public final IconEnd getIconEnd() {
        return this.iconEnd;
    }

    @Nullable
    public final ViewOverrides getViewOverrides() {
        return this.viewOverrides;
    }

    @Nullable
    public final ThomasEmailRegistrationOptions getEmailRegistrationOptions() {
        return this.emailRegistrationOptions;
    }

    @Nullable
    public final List<SmsLocale> getSmsLocales() {
        return this.smsLocales;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001f\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/android/layout/info/TextInputInfo$ViewOverrides;", "", "json", "Lcom/urbanairship/json/JsonMap;", "(Lcom/urbanairship/json/JsonMap;)V", "iconEnd", "", "Lcom/urbanairship/android/layout/info/ViewPropertyOverride;", "Lcom/urbanairship/android/layout/info/TextInputInfo$IconEnd;", "getIconEnd", "()Ljava/util/List;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/TextInputInfo$ViewOverrides\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,944:1\n1549#2:945\n1620#2,3:946\n*S KotlinDebug\n*F\n+ 1 ViewInfo.kt\ncom/urbanairship/android/layout/info/TextInputInfo$ViewOverrides\n*L\n649#1:945\n649#1:946,3\n*E\n"})
    public static final class ViewOverrides {
        private final List iconEnd;

        public ViewOverrides(@NotNull JsonMap json) throws JsonException {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(json, "json");
            JsonList jsonListOptionalList = JsonExtensionsKt.optionalList(json, "icon_end");
            if (jsonListOptionalList != null) {
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListOptionalList, 10));
                for (JsonValue jsonValue : jsonListOptionalList) {
                    Intrinsics.checkNotNull(jsonValue);
                    arrayList.add(new ViewPropertyOverride(jsonValue, new Function1() { // from class: com.urbanairship.android.layout.info.TextInputInfo$ViewOverrides$iconEnd$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public final TextInputInfo.IconEnd invoke(JsonValue value) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            TextInputInfo.IconEnd.Companion companion = TextInputInfo.IconEnd.INSTANCE;
                            JsonMap jsonMapOptMap = value.optMap();
                            Intrinsics.checkNotNullExpressionValue(jsonMapOptMap, "optMap(...)");
                            return companion.fromJson(jsonMapOptMap);
                        }
                    }));
                }
            } else {
                arrayList = null;
            }
            this.iconEnd = arrayList;
        }

        @Nullable
        public final List<ViewPropertyOverride<IconEnd>> getIconEnd() {
            return this.iconEnd;
        }
    }
}
