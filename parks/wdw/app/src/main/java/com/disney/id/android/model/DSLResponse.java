package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u0002J\n\u0010 \u001a\u0004\u0018\u00010\u0003H\u0002J\n\u0010!\u001a\u0004\u0018\u00010\u0003H\u0002J\n\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0002J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003JK\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0001J\u0013\u0010)\u001a\u00020\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006."}, d2 = {"Lcom/disney/id/android/model/DSLResponse;", C4Constants.LogDomain.DEFAULT, "type", C4Constants.LogDomain.DEFAULT, "navigation", "Lcom/disney/id/android/model/Navigation;", "data", "Lcom/google/gson/JsonObject;", "metadata", "Lcom/disney/id/android/model/DSLMetadata;", "clientOnlyKeys", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Lcom/disney/id/android/model/Navigation;Lcom/google/gson/JsonObject;Lcom/disney/id/android/model/DSLMetadata;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getNavigation", "()Lcom/disney/id/android/model/Navigation;", "getData", "()Lcom/google/gson/JsonObject;", "getMetadata", "()Lcom/disney/id/android/model/DSLMetadata;", "getClientOnlyKeys", "()Ljava/util/List;", "responseType", "Lcom/disney/id/android/model/DSLResponseType;", "getResponseType", "()Lcom/disney/id/android/model/DSLResponseType;", "validate", C4Constants.LogDomain.DEFAULT, "validationErrorMessage", "validateScreen", "validateSemanticAction", "validateFormSubmit", "validateFinalState", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDSLResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DSLResponse.kt\ncom/disney/id/android/model/DSLResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1617#2,9:175\n1869#2:184\n1870#2:186\n1626#2:187\n1#3:185\n*S KotlinDebug\n*F\n+ 1 DSLResponse.kt\ncom/disney/id/android/model/DSLResponse\n*L\n113#1:175,9\n113#1:184\n113#1:186\n113#1:187\n113#1:185\n*E\n"})
public final /* data */ class DSLResponse {
    public static final int $stable = 8;

    @SerializedName("clientOnlyKeys")
    @Nullable
    private final List<String> clientOnlyKeys;

    @SerializedName("data")
    @Nullable
    private final JsonObject data;

    @SerializedName("metadata")
    @Nullable
    private final DSLMetadata metadata;

    @SerializedName("navigation")
    @Nullable
    private final Navigation navigation;

    @SerializedName("type")
    @Nullable
    private final String type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DSLResponseType.values().length];
            try {
                iArr[DSLResponseType.SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DSLResponseType.SEMANTIC_ACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DSLResponseType.FORM_SUBMIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DSLResponseType.FINAL_STATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DSLResponse() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DSLResponse copy$default(DSLResponse dSLResponse, String str, Navigation navigation, JsonObject jsonObject, DSLMetadata dSLMetadata, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dSLResponse.type;
        }
        if ((i & 2) != 0) {
            navigation = dSLResponse.navigation;
        }
        if ((i & 4) != 0) {
            jsonObject = dSLResponse.data;
        }
        if ((i & 8) != 0) {
            dSLMetadata = dSLResponse.metadata;
        }
        if ((i & 16) != 0) {
            list = dSLResponse.clientOnlyKeys;
        }
        List list2 = list;
        JsonObject jsonObject2 = jsonObject;
        return dSLResponse.copy(str, navigation, jsonObject2, dSLMetadata, list2);
    }

    private final String validateFinalState() {
        if (DSLResponseKt.has(this.data, "success")) {
            return null;
        }
        return UXProxyConstants.ResponseValidation.MISSING_SUCCESS_IN_DATA;
    }

    private final String validateFormSubmit() {
        JsonElement jsonElement;
        if (!DSLResponseKt.has(this.data, "success")) {
            return UXProxyConstants.ResponseValidation.MISSING_SUCCESS_IN_DATA;
        }
        JsonObject jsonObject = this.data;
        if (((jsonObject == null || (jsonElement = jsonObject.get("success")) == null) ? false : jsonElement.getAsBoolean()) || DSLResponseKt.has(this.data, "errors")) {
            return null;
        }
        return UXProxyConstants.ResponseValidation.MISSING_ERRORS_IN_DATA;
    }

    private final String validateScreen() {
        JsonObject jsonObject = this.data;
        if (jsonObject == null || jsonObject.size() == 0) {
            return UXProxyConstants.ResponseValidation.MISSING_DATA;
        }
        return null;
    }

    private final String validateSemanticAction() {
        JsonObject asJsonObject;
        if (!DSLResponseKt.has(this.data, "success")) {
            return UXProxyConstants.ResponseValidation.MISSING_SUCCESS_IN_ACTION;
        }
        JsonObject jsonObject = this.data;
        if (jsonObject != null && (asJsonObject = jsonObject.getAsJsonObject("action")) != null) {
            JsonElement jsonElement = asJsonObject.get("type");
            String asString = jsonElement != null ? jsonElement.getAsString() : null;
            JsonElement jsonElement2 = asJsonObject.get("version");
            String asString2 = jsonElement2 != null ? jsonElement2.getAsString() : null;
            if (asString != null && asString2 != null) {
                List listSplit$default = StringsKt.split$default(asString2, new String[]{"."}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                    if (intOrNull != null) {
                        arrayList.add(intOrNull);
                    }
                }
                if (arrayList.size() != 3) {
                    return StringsKt.replace$default(UXProxyConstants.ResponseValidation.INVALID_VERSION_FORMAT, "{{version}}", asString2, false, 4, (Object) null);
                }
                if (UXProxyConstants.SemanticAction.INSTANCE.getKNOWN_ACTION_TYPES().contains(asString)) {
                    return null;
                }
                return StringsKt.replace$default(UXProxyConstants.ResponseValidation.UNKNOWN_ACTION_TYPE, "{{type}}", asString, false, 4, (Object) null);
            }
        }
        return UXProxyConstants.ResponseValidation.MISSING_ACTION_IN_DATA;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Navigation getNavigation() {
        return this.navigation;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getData() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DSLMetadata getMetadata() {
        return this.metadata;
    }

    @Nullable
    public final List<String> component5() {
        return this.clientOnlyKeys;
    }

    @NotNull
    public final DSLResponse copy(@Nullable String type, @Nullable Navigation navigation, @Nullable JsonObject data, @Nullable DSLMetadata metadata, @Nullable List<String> clientOnlyKeys) {
        return new DSLResponse(type, navigation, data, metadata, clientOnlyKeys);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DSLResponse)) {
            return false;
        }
        DSLResponse dSLResponse = (DSLResponse) other;
        return Intrinsics.areEqual(this.type, dSLResponse.type) && Intrinsics.areEqual(this.navigation, dSLResponse.navigation) && Intrinsics.areEqual(this.data, dSLResponse.data) && Intrinsics.areEqual(this.metadata, dSLResponse.metadata) && Intrinsics.areEqual(this.clientOnlyKeys, dSLResponse.clientOnlyKeys);
    }

    @Nullable
    public final List<String> getClientOnlyKeys() {
        return this.clientOnlyKeys;
    }

    @Nullable
    public final JsonObject getData() {
        return this.data;
    }

    @Nullable
    public final DSLMetadata getMetadata() {
        return this.metadata;
    }

    @Nullable
    public final Navigation getNavigation() {
        return this.navigation;
    }

    @Nullable
    public final DSLResponseType getResponseType() {
        Navigation navigation = this.navigation;
        return navigation != null ? Intrinsics.areEqual(navigation.isFinalState(), Boolean.TRUE) : false ? DSLResponseType.FINAL_STATE : DSLResponseType.INSTANCE.fromValue(this.type);
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Navigation navigation = this.navigation;
        int iHashCode2 = (iHashCode + (navigation == null ? 0 : navigation.hashCode())) * 31;
        JsonObject jsonObject = this.data;
        int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        DSLMetadata dSLMetadata = this.metadata;
        int iHashCode4 = (iHashCode3 + (dSLMetadata == null ? 0 : dSLMetadata.hashCode())) * 31;
        List<String> list = this.clientOnlyKeys;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DSLResponse(type=" + this.type + ", navigation=" + this.navigation + ", data=" + this.data + ", metadata=" + this.metadata + ", clientOnlyKeys=" + this.clientOnlyKeys + ")";
    }

    public final boolean validate() {
        return validationErrorMessage() == null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final String validationErrorMessage() throws NoWhenBranchMatchedException {
        DSLResponseType responseType = getResponseType();
        int i = responseType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[responseType.ordinal()];
        if (i == -1) {
            return UXProxyConstants.ResponseValidation.INVALID_TYPE_PREFIX + this.type;
        }
        if (i == 1) {
            return validateScreen();
        }
        if (i == 2) {
            return validateSemanticAction();
        }
        if (i == 3) {
            return validateFormSubmit();
        }
        if (i == 4) {
            return validateFinalState();
        }
        throw new NoWhenBranchMatchedException();
    }

    public DSLResponse(@Nullable String str, @Nullable Navigation navigation, @Nullable JsonObject jsonObject, @Nullable DSLMetadata dSLMetadata, @Nullable List<String> list) {
        this.type = str;
        this.navigation = navigation;
        this.data = jsonObject;
        this.metadata = dSLMetadata;
        this.clientOnlyKeys = list;
    }

    public /* synthetic */ DSLResponse(String str, Navigation navigation, JsonObject jsonObject, DSLMetadata dSLMetadata, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : navigation, (i & 4) != 0 ? null : jsonObject, (i & 8) != 0 ? null : dSLMetadata, (i & 16) != 0 ? null : list);
    }
}
