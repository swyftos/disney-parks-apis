package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/model/DSLScreenData;", C4Constants.LogDomain.DEFAULT, "screenType", C4Constants.LogDomain.DEFAULT, "templateId", "initialFocus", UXProxyConstants.FlowControl.CONTENT_KEY, C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/DSLContentElement;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getScreenType", "()Ljava/lang/String;", "getTemplateId", "getInitialFocus", "getContent", "()Ljava/util/Map;", "contentElements", "getContentElements", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDSLScreenData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DSLScreenData.kt\ncom/disney/id/android/model/DSLScreenData\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,44:1\n536#2:45\n521#2,6:46\n*S KotlinDebug\n*F\n+ 1 DSLScreenData.kt\ncom/disney/id/android/model/DSLScreenData\n*L\n32#1:45\n32#1:46,6\n*E\n"})
public final /* data */ class DSLScreenData {
    public static final int $stable = 8;

    @SerializedName(UXProxyConstants.FlowControl.CONTENT_KEY)
    @Nullable
    private final Map<String, DSLContentElement> content;

    @SerializedName("initialFocus")
    @Nullable
    private final String initialFocus;

    @SerializedName("screenType")
    @Nullable
    private final String screenType;

    @SerializedName("templateId")
    @Nullable
    private final String templateId;

    public DSLScreenData() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DSLScreenData copy$default(DSLScreenData dSLScreenData, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dSLScreenData.screenType;
        }
        if ((i & 2) != 0) {
            str2 = dSLScreenData.templateId;
        }
        if ((i & 4) != 0) {
            str3 = dSLScreenData.initialFocus;
        }
        if ((i & 8) != 0) {
            map = dSLScreenData.content;
        }
        return dSLScreenData.copy(str, str2, str3, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenType() {
        return this.screenType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInitialFocus() {
        return this.initialFocus;
    }

    @Nullable
    public final Map<String, DSLContentElement> component4() {
        return this.content;
    }

    @NotNull
    public final DSLScreenData copy(@Nullable String screenType, @Nullable String templateId, @Nullable String initialFocus, @Nullable Map<String, DSLContentElement> content) {
        return new DSLScreenData(screenType, templateId, initialFocus, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DSLScreenData)) {
            return false;
        }
        DSLScreenData dSLScreenData = (DSLScreenData) other;
        return Intrinsics.areEqual(this.screenType, dSLScreenData.screenType) && Intrinsics.areEqual(this.templateId, dSLScreenData.templateId) && Intrinsics.areEqual(this.initialFocus, dSLScreenData.initialFocus) && Intrinsics.areEqual(this.content, dSLScreenData.content);
    }

    @Nullable
    public final Map<String, DSLContentElement> getContent() {
        return this.content;
    }

    @NotNull
    public final Map<String, DSLContentElement> getContentElements() {
        Map<String, DSLContentElement> map = this.content;
        if (map == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, DSLContentElement> entry : map.entrySet()) {
            if (entry.getValue().getType() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Nullable
    public final String getInitialFocus() {
        return this.initialFocus;
    }

    @Nullable
    public final String getScreenType() {
        return this.screenType;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
    }

    public int hashCode() {
        String str = this.screenType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.templateId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.initialFocus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, DSLContentElement> map = this.content;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DSLScreenData(screenType=" + this.screenType + ", templateId=" + this.templateId + ", initialFocus=" + this.initialFocus + ", content=" + this.content + ")";
    }

    public DSLScreenData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, DSLContentElement> map) {
        this.screenType = str;
        this.templateId = str2;
        this.initialFocus = str3;
        this.content = map;
    }

    public /* synthetic */ DSLScreenData(String str, String str2, String str3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : map);
    }
}
