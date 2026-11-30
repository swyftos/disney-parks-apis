package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.facility.model.CTAStateColors;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.StylizedCTA;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bá\u0001\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0003\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0003\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bB3\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001eJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u0017\u00109\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010<\u001a\u00020\fHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0019HÆ\u0003Já\u0001\u0010H\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\u0016\b\u0003\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\u000b\u001a\u00020\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0010\b\u0003\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0019HÆ\u0001J\u0013\u0010I\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\t\u0010L\u001a\u00020MHÖ\u0001J\t\u0010N\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006O"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CTA;", "Ljava/io/Serializable;", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "action", "Lcom/disney/wdpro/support/dashboard/Action;", "analytics", "", "", "accessibleHint", CBSpecialEventsConstants.ICON, "enabled", "", "defaultColorHex", "defaultBackgroundColorHex", "defaultBorderColorHex", "activeColorHex", "activeBackgroundColorHex", "activeBorderColorHex", "disabledColorHex", "disabledBackgroundColorHex", "disabledBorderColorHex", "dynamicAnalytics", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "forceAnalyticsKeys", "", "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/DynamicAnalytics;Ljava/util/Set;)V", "stylizedCTA", "Lcom/disney/wdpro/facility/model/StylizedCTA;", "(Lcom/disney/wdpro/facility/model/StylizedCTA;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/Action;)V", "getText", "()Lcom/disney/wdpro/support/dashboard/Text;", "getAction", "()Lcom/disney/wdpro/support/dashboard/Action;", "getAnalytics", "()Ljava/util/Map;", "getAccessibleHint", "()Ljava/lang/String;", "getIcon", "getEnabled", "()Z", "getDefaultColorHex", "getDefaultBackgroundColorHex", "getDefaultBorderColorHex", "getActiveColorHex", "getActiveBackgroundColorHex", "getActiveBorderColorHex", "getDisabledColorHex", "getDisabledBackgroundColorHex", "getDisabledBorderColorHex", "getDynamicAnalytics", "()Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "getForceAnalyticsKeys", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nmodels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 models.kt\ncom/disney/wdpro/support/dashboard/CTA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1928:1\n1#2:1929\n*E\n"})
public final /* data */ class CTA implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private final String accessibleHint;

    @NotNull
    private final Action action;

    @Nullable
    private final String activeBackgroundColorHex;

    @Nullable
    private final String activeBorderColorHex;

    @Nullable
    private final String activeColorHex;

    @Nullable
    private final Map<String, String> analytics;

    @Nullable
    private final String defaultBackgroundColorHex;

    @Nullable
    private final String defaultBorderColorHex;

    @Nullable
    private final String defaultColorHex;

    @Nullable
    private final String disabledBackgroundColorHex;

    @Nullable
    private final String disabledBorderColorHex;

    @Nullable
    private final String disabledColorHex;

    @Nullable
    private final DynamicAnalytics dynamicAnalytics;
    private final boolean enabled;

    @Nullable
    private final Set<String> forceAnalyticsKeys;

    @Nullable
    private final String icon;

    @NotNull
    private final Text text;

    @JsonCreator
    public CTA(@JsonProperty("text") @NotNull Text text, @JsonProperty("action") @NotNull Action action, @JsonProperty("analytics") @Nullable Map<String, String> map, @JsonProperty("accessibleHint") @Nullable String str, @JsonProperty(CBSpecialEventsConstants.ICON) @Nullable String str2, @JsonProperty("enabled") boolean z, @JsonProperty("defaultColorHex") @Nullable String str3, @JsonProperty("defaultBackgroundColorHex") @Nullable String str4, @JsonProperty("defaultBorderColorHex") @Nullable String str5, @JsonProperty("activeColorHex") @Nullable String str6, @JsonProperty("activeBackgroundColorHex") @Nullable String str7, @JsonProperty("activeBorderColorHex") @Nullable String str8, @JsonProperty("disabledColorHex") @Nullable String str9, @JsonProperty("disabledBackgroundColorHex") @Nullable String str10, @JsonProperty("disabledBorderColorHex") @Nullable String str11, @JsonProperty("dynamicAnalytics") @Nullable DynamicAnalytics dynamicAnalytics, @JsonProperty("forceAnalyticsKeys") @Nullable Set<String> set) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CTA copy$default(CTA cta, Text text, Action action, Map map, String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, DynamicAnalytics dynamicAnalytics, Set set, int i, Object obj) {
        Set set2;
        DynamicAnalytics dynamicAnalytics2;
        Text text2 = (i & 1) != 0 ? cta.text : text;
        Action action2 = (i & 2) != 0 ? cta.action : action;
        Map map2 = (i & 4) != 0 ? cta.analytics : map;
        String str12 = (i & 8) != 0 ? cta.accessibleHint : str;
        String str13 = (i & 16) != 0 ? cta.icon : str2;
        boolean z2 = (i & 32) != 0 ? cta.enabled : z;
        String str14 = (i & 64) != 0 ? cta.defaultColorHex : str3;
        String str15 = (i & 128) != 0 ? cta.defaultBackgroundColorHex : str4;
        String str16 = (i & 256) != 0 ? cta.defaultBorderColorHex : str5;
        String str17 = (i & 512) != 0 ? cta.activeColorHex : str6;
        String str18 = (i & 1024) != 0 ? cta.activeBackgroundColorHex : str7;
        String str19 = (i & 2048) != 0 ? cta.activeBorderColorHex : str8;
        String str20 = (i & 4096) != 0 ? cta.disabledColorHex : str9;
        String str21 = (i & 8192) != 0 ? cta.disabledBackgroundColorHex : str10;
        Text text3 = text2;
        String str22 = (i & 16384) != 0 ? cta.disabledBorderColorHex : str11;
        DynamicAnalytics dynamicAnalytics3 = (i & 32768) != 0 ? cta.dynamicAnalytics : dynamicAnalytics;
        if ((i & 65536) != 0) {
            dynamicAnalytics2 = dynamicAnalytics3;
            set2 = cta.forceAnalyticsKeys;
        } else {
            set2 = set;
            dynamicAnalytics2 = dynamicAnalytics3;
        }
        return cta.copy(text3, action2, map2, str12, str13, z2, str14, str15, str16, str17, str18, str19, str20, str21, str22, dynamicAnalytics2, set2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Text getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getActiveColorHex() {
        return this.activeColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getActiveBackgroundColorHex() {
        return this.activeBackgroundColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getActiveBorderColorHex() {
        return this.activeBorderColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDisabledColorHex() {
        return this.disabledColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDisabledBackgroundColorHex() {
        return this.disabledBackgroundColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDisabledBorderColorHex() {
        return this.disabledBorderColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final DynamicAnalytics getDynamicAnalytics() {
        return this.dynamicAnalytics;
    }

    @Nullable
    public final Set<String> component17() {
        return this.forceAnalyticsKeys;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessibleHint() {
        return this.accessibleHint;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDefaultColorHex() {
        return this.defaultColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDefaultBackgroundColorHex() {
        return this.defaultBackgroundColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDefaultBorderColorHex() {
        return this.defaultBorderColorHex;
    }

    @NotNull
    public final CTA copy(@JsonProperty("text") @NotNull Text text, @JsonProperty("action") @NotNull Action action, @JsonProperty("analytics") @Nullable Map<String, String> analytics, @JsonProperty("accessibleHint") @Nullable String accessibleHint, @JsonProperty(CBSpecialEventsConstants.ICON) @Nullable String icon, @JsonProperty("enabled") boolean enabled, @JsonProperty("defaultColorHex") @Nullable String defaultColorHex, @JsonProperty("defaultBackgroundColorHex") @Nullable String defaultBackgroundColorHex, @JsonProperty("defaultBorderColorHex") @Nullable String defaultBorderColorHex, @JsonProperty("activeColorHex") @Nullable String activeColorHex, @JsonProperty("activeBackgroundColorHex") @Nullable String activeBackgroundColorHex, @JsonProperty("activeBorderColorHex") @Nullable String activeBorderColorHex, @JsonProperty("disabledColorHex") @Nullable String disabledColorHex, @JsonProperty("disabledBackgroundColorHex") @Nullable String disabledBackgroundColorHex, @JsonProperty("disabledBorderColorHex") @Nullable String disabledBorderColorHex, @JsonProperty("dynamicAnalytics") @Nullable DynamicAnalytics dynamicAnalytics, @JsonProperty("forceAnalyticsKeys") @Nullable Set<String> forceAnalyticsKeys) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(action, "action");
        return new CTA(text, action, analytics, accessibleHint, icon, enabled, defaultColorHex, defaultBackgroundColorHex, defaultBorderColorHex, activeColorHex, activeBackgroundColorHex, activeBorderColorHex, disabledColorHex, disabledBackgroundColorHex, disabledBorderColorHex, dynamicAnalytics, forceAnalyticsKeys);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTA)) {
            return false;
        }
        CTA cta = (CTA) other;
        return Intrinsics.areEqual(this.text, cta.text) && Intrinsics.areEqual(this.action, cta.action) && Intrinsics.areEqual(this.analytics, cta.analytics) && Intrinsics.areEqual(this.accessibleHint, cta.accessibleHint) && Intrinsics.areEqual(this.icon, cta.icon) && this.enabled == cta.enabled && Intrinsics.areEqual(this.defaultColorHex, cta.defaultColorHex) && Intrinsics.areEqual(this.defaultBackgroundColorHex, cta.defaultBackgroundColorHex) && Intrinsics.areEqual(this.defaultBorderColorHex, cta.defaultBorderColorHex) && Intrinsics.areEqual(this.activeColorHex, cta.activeColorHex) && Intrinsics.areEqual(this.activeBackgroundColorHex, cta.activeBackgroundColorHex) && Intrinsics.areEqual(this.activeBorderColorHex, cta.activeBorderColorHex) && Intrinsics.areEqual(this.disabledColorHex, cta.disabledColorHex) && Intrinsics.areEqual(this.disabledBackgroundColorHex, cta.disabledBackgroundColorHex) && Intrinsics.areEqual(this.disabledBorderColorHex, cta.disabledBorderColorHex) && Intrinsics.areEqual(this.dynamicAnalytics, cta.dynamicAnalytics) && Intrinsics.areEqual(this.forceAnalyticsKeys, cta.forceAnalyticsKeys);
    }

    @Nullable
    public final String getAccessibleHint() {
        return this.accessibleHint;
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    @Nullable
    public final String getActiveBackgroundColorHex() {
        return this.activeBackgroundColorHex;
    }

    @Nullable
    public final String getActiveBorderColorHex() {
        return this.activeBorderColorHex;
    }

    @Nullable
    public final String getActiveColorHex() {
        return this.activeColorHex;
    }

    @Nullable
    public final Map<String, String> getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final String getDefaultBackgroundColorHex() {
        return this.defaultBackgroundColorHex;
    }

    @Nullable
    public final String getDefaultBorderColorHex() {
        return this.defaultBorderColorHex;
    }

    @Nullable
    public final String getDefaultColorHex() {
        return this.defaultColorHex;
    }

    @Nullable
    public final String getDisabledBackgroundColorHex() {
        return this.disabledBackgroundColorHex;
    }

    @Nullable
    public final String getDisabledBorderColorHex() {
        return this.disabledBorderColorHex;
    }

    @Nullable
    public final String getDisabledColorHex() {
        return this.disabledColorHex;
    }

    @Nullable
    public final DynamicAnalytics getDynamicAnalytics() {
        return this.dynamicAnalytics;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    public final Set<String> getForceAnalyticsKeys() {
        return this.forceAnalyticsKeys;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final Text getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.action.hashCode()) * 31;
        Map<String, String> map = this.analytics;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.accessibleHint;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str3 = this.defaultColorHex;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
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

    @NotNull
    public String toString() {
        return "CTA(text=" + this.text + ", action=" + this.action + ", analytics=" + this.analytics + ", accessibleHint=" + this.accessibleHint + ", icon=" + this.icon + ", enabled=" + this.enabled + ", defaultColorHex=" + this.defaultColorHex + ", defaultBackgroundColorHex=" + this.defaultBackgroundColorHex + ", defaultBorderColorHex=" + this.defaultBorderColorHex + ", activeColorHex=" + this.activeColorHex + ", activeBackgroundColorHex=" + this.activeBackgroundColorHex + ", activeBorderColorHex=" + this.activeBorderColorHex + ", disabledColorHex=" + this.disabledColorHex + ", disabledBackgroundColorHex=" + this.disabledBackgroundColorHex + ", disabledBorderColorHex=" + this.disabledBorderColorHex + ", dynamicAnalytics=" + this.dynamicAnalytics + ", forceAnalyticsKeys=" + this.forceAnalyticsKeys + ")";
    }

    public /* synthetic */ CTA(Text text, Action action, Map map, String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, DynamicAnalytics dynamicAnalytics, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(text, action, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? true : z, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : str8, (i & 4096) != 0 ? null : str9, (i & 8192) != 0 ? null : str10, (i & 16384) != 0 ? null : str11, (32768 & i) != 0 ? null : dynamicAnalytics, (i & 65536) != 0 ? null : set);
    }

    public /* synthetic */ CTA(StylizedCTA stylizedCTA, Map map, Action action, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String action2;
        if ((i & 2) != 0) {
            DynamicAnalytics analytics = stylizedCTA.getAnalytics();
            Map mapMapOf = (analytics == null || (action2 = analytics.getAction()) == null) ? null : MapsKt.mapOf(TuplesKt.to("action", action2));
            mapMapOf = mapMapOf == null ? MapsKt.emptyMap() : mapMapOf;
            DynamicAnalytics analytics2 = stylizedCTA.getAnalytics();
            Map data = analytics2 != null ? analytics2.getData() : null;
            map = MapsKt.plus(mapMapOf, data == null ? MapsKt.emptyMap() : data);
        }
        if ((i & 4) != 0) {
            String deeplink = stylizedCTA.getDeeplink();
            action = new Action.DeepLink(deeplink == null ? "" : deeplink, null, null, 6, null);
        }
        this(stylizedCTA, map, action);
    }

    public CTA(@NotNull StylizedCTA stylizedCTA, @Nullable Map<String, String> map, @NotNull Action action) {
        Intrinsics.checkNotNullParameter(stylizedCTA, "stylizedCTA");
        Intrinsics.checkNotNullParameter(action, "action");
        String text = stylizedCTA.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Text text2 = new Text(text, stylizedCTA.getAccessibility(), null, null, null, null, 60, null);
        CTAStateColors defaultColors = stylizedCTA.getDefaultColors();
        String textColor = defaultColors != null ? defaultColors.getTextColor() : null;
        CTAStateColors defaultColors2 = stylizedCTA.getDefaultColors();
        String backgroundColor = defaultColors2 != null ? defaultColors2.getBackgroundColor() : null;
        CTAStateColors defaultColors3 = stylizedCTA.getDefaultColors();
        String borderColor = defaultColors3 != null ? defaultColors3.getBorderColor() : null;
        CTAStateColors filledColors = stylizedCTA.getFilledColors();
        String textColor2 = filledColors != null ? filledColors.getTextColor() : null;
        CTAStateColors filledColors2 = stylizedCTA.getFilledColors();
        String backgroundColor2 = filledColors2 != null ? filledColors2.getBackgroundColor() : null;
        CTAStateColors filledColors3 = stylizedCTA.getFilledColors();
        String borderColor2 = filledColors3 != null ? filledColors3.getBorderColor() : null;
        CTAStateColors disabledColors = stylizedCTA.getDisabledColors();
        String textColor3 = disabledColors != null ? disabledColors.getTextColor() : null;
        CTAStateColors disabledColors2 = stylizedCTA.getDisabledColors();
        String backgroundColor3 = disabledColors2 != null ? disabledColors2.getBackgroundColor() : null;
        CTAStateColors disabledColors3 = stylizedCTA.getDisabledColors();
        this(text2, action, map, null, null, stylizedCTA.isEnabled(), textColor, backgroundColor, borderColor, textColor2, backgroundColor2, borderColor2, textColor3, backgroundColor3, disabledColors3 != null ? disabledColors3.getBorderColor() : null, null, null, 98328, null);
    }
}
