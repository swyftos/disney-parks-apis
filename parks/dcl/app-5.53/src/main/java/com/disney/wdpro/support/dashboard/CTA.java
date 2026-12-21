package com.disney.wdpro.support.dashboard;

import com.braze.models.FeatureFlag;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Bá\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0016\b\u0003\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\f\u001a\u00020\u000b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0010\b\u0003\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010*R%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b/\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b0\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u00103R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b4\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b5\u0010\u001dR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b6\u0010\u001dR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b7\u0010\u001dR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b8\u0010\u001dR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b9\u0010\u001dR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b:\u0010\u001dR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b;\u0010\u001dR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b<\u0010\u001dR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010=\u001a\u0004\b>\u0010?R\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010@\u001a\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CTA;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/support/dashboard/Text;", "text", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "", "analytics", "accessibleHint", InAppMessageBase.ICON, "", FeatureFlag.ENABLED, "defaultColorHex", "defaultBackgroundColorHex", "defaultBorderColorHex", "activeColorHex", "activeBackgroundColorHex", "activeBorderColorHex", "disabledColorHex", "disabledBackgroundColorHex", "disabledBorderColorHex", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "dynamicAnalytics", "", "forceAnalyticsKeys", "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/DynamicAnalytics;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/Text;", "getText", "()Lcom/disney/wdpro/support/dashboard/Text;", "Lcom/disney/wdpro/support/dashboard/Action;", "getAction", "()Lcom/disney/wdpro/support/dashboard/Action;", "Ljava/util/Map;", "getAnalytics", "()Ljava/util/Map;", "Ljava/lang/String;", "getAccessibleHint", "getIcon", "Z", "getEnabled", "()Z", "getDefaultColorHex", "getDefaultBackgroundColorHex", "getDefaultBorderColorHex", "getActiveColorHex", "getActiveBackgroundColorHex", "getActiveBorderColorHex", "getDisabledColorHex", "getDisabledBackgroundColorHex", "getDisabledBorderColorHex", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "getDynamicAnalytics", "()Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "Ljava/util/Set;", "getForceAnalyticsKeys", "()Ljava/util/Set;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nmodels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 models.kt\ncom/disney/wdpro/support/dashboard/CTA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1846:1\n1#2:1847\n*E\n"})
public final /* data */ class CTA implements Serializable {
    private final String accessibleHint;
    private final Action action;
    private final String activeBackgroundColorHex;
    private final String activeBorderColorHex;
    private final String activeColorHex;
    private final Map<String, String> analytics;
    private final String defaultBackgroundColorHex;
    private final String defaultBorderColorHex;
    private final String defaultColorHex;
    private final String disabledBackgroundColorHex;
    private final String disabledBorderColorHex;
    private final String disabledColorHex;
    private final DynamicAnalytics dynamicAnalytics;
    private final boolean enabled;
    private final Set<String> forceAnalyticsKeys;
    private final String icon;
    private final Text text;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTA)) {
            return false;
        }
        CTA cta = (CTA) other;
        return Intrinsics.areEqual(this.text, cta.text) && Intrinsics.areEqual(this.action, cta.action) && Intrinsics.areEqual(this.analytics, cta.analytics) && Intrinsics.areEqual(this.accessibleHint, cta.accessibleHint) && Intrinsics.areEqual(this.icon, cta.icon) && this.enabled == cta.enabled && Intrinsics.areEqual(this.defaultColorHex, cta.defaultColorHex) && Intrinsics.areEqual(this.defaultBackgroundColorHex, cta.defaultBackgroundColorHex) && Intrinsics.areEqual(this.defaultBorderColorHex, cta.defaultBorderColorHex) && Intrinsics.areEqual(this.activeColorHex, cta.activeColorHex) && Intrinsics.areEqual(this.activeBackgroundColorHex, cta.activeBackgroundColorHex) && Intrinsics.areEqual(this.activeBorderColorHex, cta.activeBorderColorHex) && Intrinsics.areEqual(this.disabledColorHex, cta.disabledColorHex) && Intrinsics.areEqual(this.disabledBackgroundColorHex, cta.disabledBackgroundColorHex) && Intrinsics.areEqual(this.disabledBorderColorHex, cta.disabledBorderColorHex) && Intrinsics.areEqual(this.dynamicAnalytics, cta.dynamicAnalytics) && Intrinsics.areEqual(this.forceAnalyticsKeys, cta.forceAnalyticsKeys);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v57 */
    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.action.hashCode()) * 31;
        Map<String, String> map = this.analytics;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.accessibleHint;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z = this.enabled;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode4 + r1) * 31;
        String str3 = this.defaultColorHex;
        int iHashCode5 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.defaultBackgroundColorHex;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.defaultBorderColorHex;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.activeColorHex;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.activeBackgroundColorHex;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.activeBorderColorHex;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.disabledColorHex;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.disabledBackgroundColorHex;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.disabledBorderColorHex;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        DynamicAnalytics dynamicAnalytics = this.dynamicAnalytics;
        int iHashCode14 = (iHashCode13 + (dynamicAnalytics == null ? 0 : dynamicAnalytics.hashCode())) * 31;
        Set<String> set = this.forceAnalyticsKeys;
        return iHashCode14 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "CTA(text=" + this.text + ", action=" + this.action + ", analytics=" + this.analytics + ", accessibleHint=" + this.accessibleHint + ", icon=" + this.icon + ", enabled=" + this.enabled + ", defaultColorHex=" + this.defaultColorHex + ", defaultBackgroundColorHex=" + this.defaultBackgroundColorHex + ", defaultBorderColorHex=" + this.defaultBorderColorHex + ", activeColorHex=" + this.activeColorHex + ", activeBackgroundColorHex=" + this.activeBackgroundColorHex + ", activeBorderColorHex=" + this.activeBorderColorHex + ", disabledColorHex=" + this.disabledColorHex + ", disabledBackgroundColorHex=" + this.disabledBackgroundColorHex + ", disabledBorderColorHex=" + this.disabledBorderColorHex + ", dynamicAnalytics=" + this.dynamicAnalytics + ", forceAnalyticsKeys=" + this.forceAnalyticsKeys + ")";
    }

    @JsonCreator
    public CTA(@JsonProperty("text") Text text, @JsonProperty("action") Action action, @JsonProperty("analytics") Map<String, String> map, @JsonProperty("accessibleHint") String str, @JsonProperty(InAppMessageBase.ICON) String str2, @JsonProperty(FeatureFlag.ENABLED) boolean z, @JsonProperty("defaultColorHex") String str3, @JsonProperty("defaultBackgroundColorHex") String str4, @JsonProperty("defaultBorderColorHex") String str5, @JsonProperty("activeColorHex") String str6, @JsonProperty("activeBackgroundColorHex") String str7, @JsonProperty("activeBorderColorHex") String str8, @JsonProperty("disabledColorHex") String str9, @JsonProperty("disabledBackgroundColorHex") String str10, @JsonProperty("disabledBorderColorHex") String str11, @JsonProperty("dynamicAnalytics") DynamicAnalytics dynamicAnalytics, @JsonProperty("forceAnalyticsKeys") Set<String> set) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(action, "action");
        this.text = text;
        this.action = action;
        this.analytics = map;
        this.accessibleHint = str;
        this.icon = str2;
        this.enabled = z;
        this.defaultColorHex = str3;
        this.defaultBackgroundColorHex = str4;
        this.defaultBorderColorHex = str5;
        this.activeColorHex = str6;
        this.activeBackgroundColorHex = str7;
        this.activeBorderColorHex = str8;
        this.disabledColorHex = str9;
        this.disabledBackgroundColorHex = str10;
        this.disabledBorderColorHex = str11;
        this.dynamicAnalytics = dynamicAnalytics;
        this.forceAnalyticsKeys = set;
    }

    public /* synthetic */ CTA(Text text, Action action, Map map, String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, DynamicAnalytics dynamicAnalytics, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(text, action, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? true : z, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : str8, (i & C4Constants.DocumentFlags.EXISTS) != 0 ? null : str9, (i & 8192) != 0 ? null : str10, (i & 16384) != 0 ? null : str11, (32768 & i) != 0 ? null : dynamicAnalytics, (i & 65536) != 0 ? null : set);
    }

    public final Text getText() {
        return this.text;
    }

    public final Action getAction() {
        return this.action;
    }

    public final Map<String, String> getAnalytics() {
        return this.analytics;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getDefaultColorHex() {
        return this.defaultColorHex;
    }

    public final String getDefaultBackgroundColorHex() {
        return this.defaultBackgroundColorHex;
    }

    public final String getDefaultBorderColorHex() {
        return this.defaultBorderColorHex;
    }

    public final String getActiveColorHex() {
        return this.activeColorHex;
    }

    public final String getActiveBackgroundColorHex() {
        return this.activeBackgroundColorHex;
    }

    public final String getActiveBorderColorHex() {
        return this.activeBorderColorHex;
    }

    public final String getDisabledColorHex() {
        return this.disabledColorHex;
    }

    public final String getDisabledBackgroundColorHex() {
        return this.disabledBackgroundColorHex;
    }

    public final String getDisabledBorderColorHex() {
        return this.disabledBorderColorHex;
    }

    public final DynamicAnalytics getDynamicAnalytics() {
        return this.dynamicAnalytics;
    }
}
