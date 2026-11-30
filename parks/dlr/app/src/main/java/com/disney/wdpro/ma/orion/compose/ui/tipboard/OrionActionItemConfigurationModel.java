package com.disney.wdpro.ma.orion.compose.ui.tipboard;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import j3.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0012\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010 J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0098\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b2\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b6\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b7\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b9\u0010#R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b:\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\b<\u0010&R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b>\u0010(R\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\b\u000e\u0010#R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010?\u001a\u0004\b@\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u00105\u001a\u0004\bA\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u00105\u001a\u0004\bB\u0010 R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010C\u001a\u0004\bD\u0010/¨\u0006E"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemIconConfiguration;", "itemTypeIconConfiguration", "", "itemTypeText", "ctaText", "", "showEllipsis", "showBookingIcon", "Lj3/e;", "infoText", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceActionItemColorInformation;", "colorInformation", "isEnabled", "highlightInfoText", "contentDescription", "flexSelectionNavigation", "Lkotlin/Function0;", "", "onClick", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemIconConfiguration;Ljava/lang/String;Ljava/lang/String;ZZLj3/e;Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceActionItemColorInformation;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemIconConfiguration;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Z", "component5", "component6", "()Lj3/e;", "component7", "()Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceActionItemColorInformation;", "component8", "component9", "()Ljava/lang/Boolean;", "component10", "component11", "component12", "()Lkotlin/jvm/functions/Function0;", "copy", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemIconConfiguration;Ljava/lang/String;Ljava/lang/String;ZZLj3/e;Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceActionItemColorInformation;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "toString", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemIconConfiguration;", "getItemTypeIconConfiguration", "Ljava/lang/String;", "getItemTypeText", "getCtaText", "Z", "getShowEllipsis", "getShowBookingIcon", "Lj3/e;", "getInfoText", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceActionItemColorInformation;", "getColorInformation", "Ljava/lang/Boolean;", "getHighlightInfoText", "getContentDescription", "getFlexSelectionNavigation", "Lkotlin/jvm/functions/Function0;", "getOnClick", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionActionItemConfigurationModel {
    public static final int $stable = 8;

    @NotNull
    private final OrionExperienceActionItemColorInformation colorInformation;

    @Nullable
    private final String contentDescription;

    @Nullable
    private final String ctaText;

    @Nullable
    private final String flexSelectionNavigation;

    @Nullable
    private final Boolean highlightInfoText;

    @NotNull
    private final e infoText;
    private final boolean isEnabled;

    @Nullable
    private final OrionActionItemIconConfiguration itemTypeIconConfiguration;

    @NotNull
    private final String itemTypeText;

    @NotNull
    private final Function0<Unit> onClick;
    private final boolean showBookingIcon;
    private final boolean showEllipsis;

    public OrionActionItemConfigurationModel(@Nullable OrionActionItemIconConfiguration orionActionItemIconConfiguration, @NotNull String str, @Nullable String str2, boolean z, boolean z2, @NotNull e eVar, @NotNull OrionExperienceActionItemColorInformation orionExperienceActionItemColorInformation, boolean z3, @Nullable Boolean bool, @Nullable String str3, @Nullable String str4, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "itemTypeText");
        Intrinsics.checkNotNullParameter(eVar, "infoText");
        Intrinsics.checkNotNullParameter(orionExperienceActionItemColorInformation, "colorInformation");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        this.itemTypeIconConfiguration = orionActionItemIconConfiguration;
        this.itemTypeText = str;
        this.ctaText = str2;
        this.showEllipsis = z;
        this.showBookingIcon = z2;
        this.infoText = eVar;
        this.colorInformation = orionExperienceActionItemColorInformation;
        this.isEnabled = z3;
        this.highlightInfoText = bool;
        this.contentDescription = str3;
        this.flexSelectionNavigation = str4;
        this.onClick = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionActionItemConfigurationModel copy$default(OrionActionItemConfigurationModel orionActionItemConfigurationModel, OrionActionItemIconConfiguration orionActionItemIconConfiguration, String str, String str2, boolean z, boolean z2, e eVar, OrionExperienceActionItemColorInformation orionExperienceActionItemColorInformation, boolean z3, Boolean bool, String str3, String str4, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            orionActionItemIconConfiguration = orionActionItemConfigurationModel.itemTypeIconConfiguration;
        }
        if ((i & 2) != 0) {
            str = orionActionItemConfigurationModel.itemTypeText;
        }
        if ((i & 4) != 0) {
            str2 = orionActionItemConfigurationModel.ctaText;
        }
        if ((i & 8) != 0) {
            z = orionActionItemConfigurationModel.showEllipsis;
        }
        if ((i & 16) != 0) {
            z2 = orionActionItemConfigurationModel.showBookingIcon;
        }
        if ((i & 32) != 0) {
            eVar = orionActionItemConfigurationModel.infoText;
        }
        if ((i & 64) != 0) {
            orionExperienceActionItemColorInformation = orionActionItemConfigurationModel.colorInformation;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            z3 = orionActionItemConfigurationModel.isEnabled;
        }
        if ((i & 256) != 0) {
            bool = orionActionItemConfigurationModel.highlightInfoText;
        }
        if ((i & 512) != 0) {
            str3 = orionActionItemConfigurationModel.contentDescription;
        }
        if ((i & Defaults.RESPONSE_BODY_LIMIT) != 0) {
            str4 = orionActionItemConfigurationModel.flexSelectionNavigation;
        }
        if ((i & 2048) != 0) {
            function0 = orionActionItemConfigurationModel.onClick;
        }
        String str5 = str4;
        Function0 function1 = function0;
        Boolean bool2 = bool;
        String str6 = str3;
        OrionExperienceActionItemColorInformation orionExperienceActionItemColorInformation2 = orionExperienceActionItemColorInformation;
        boolean z4 = z3;
        boolean z5 = z2;
        e eVar2 = eVar;
        return orionActionItemConfigurationModel.copy(orionActionItemIconConfiguration, str, str2, z, z5, eVar2, orionExperienceActionItemColorInformation2, z4, bool2, str6, str5, function1);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionActionItemIconConfiguration getItemTypeIconConfiguration() {
        return this.itemTypeIconConfiguration;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @NotNull
    public final Function0<Unit> component12() {
        return this.onClick;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemTypeText() {
        return this.itemTypeText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowEllipsis() {
        return this.showEllipsis;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowBookingIcon() {
        return this.showBookingIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final e getInfoText() {
        return this.infoText;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionExperienceActionItemColorInformation getColorInformation() {
        return this.colorInformation;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getHighlightInfoText() {
        return this.highlightInfoText;
    }

    @NotNull
    public final OrionActionItemConfigurationModel copy(@Nullable OrionActionItemIconConfiguration itemTypeIconConfiguration, @NotNull String itemTypeText, @Nullable String ctaText, boolean showEllipsis, boolean showBookingIcon, @NotNull e infoText, @NotNull OrionExperienceActionItemColorInformation colorInformation, boolean isEnabled, @Nullable Boolean highlightInfoText, @Nullable String contentDescription, @Nullable String flexSelectionNavigation, @NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(itemTypeText, "itemTypeText");
        Intrinsics.checkNotNullParameter(infoText, "infoText");
        Intrinsics.checkNotNullParameter(colorInformation, "colorInformation");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new OrionActionItemConfigurationModel(itemTypeIconConfiguration, itemTypeText, ctaText, showEllipsis, showBookingIcon, infoText, colorInformation, isEnabled, highlightInfoText, contentDescription, flexSelectionNavigation, onClick);
    }

    public boolean equals(@Nullable Object other) {
        if (other instanceof OrionActionItemConfigurationModel) {
            OrionActionItemConfigurationModel orionActionItemConfigurationModel = (OrionActionItemConfigurationModel) other;
            if (Intrinsics.areEqual(this.itemTypeIconConfiguration, orionActionItemConfigurationModel.itemTypeIconConfiguration) && Intrinsics.areEqual(this.itemTypeText, orionActionItemConfigurationModel.itemTypeText) && Intrinsics.areEqual(this.ctaText, orionActionItemConfigurationModel.ctaText) && this.showEllipsis == orionActionItemConfigurationModel.showEllipsis && this.showBookingIcon == orionActionItemConfigurationModel.showBookingIcon && Intrinsics.areEqual(this.infoText, orionActionItemConfigurationModel.infoText) && Intrinsics.areEqual(this.colorInformation, orionActionItemConfigurationModel.colorInformation) && this.isEnabled == orionActionItemConfigurationModel.isEnabled && Intrinsics.areEqual(this.highlightInfoText, orionActionItemConfigurationModel.highlightInfoText) && Intrinsics.areEqual(this.contentDescription, orionActionItemConfigurationModel.contentDescription) && Intrinsics.areEqual(this.flexSelectionNavigation, orionActionItemConfigurationModel.flexSelectionNavigation)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final OrionExperienceActionItemColorInformation getColorInformation() {
        return this.colorInformation;
    }

    @Nullable
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @Nullable
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    public final String getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @Nullable
    public final Boolean getHighlightInfoText() {
        return this.highlightInfoText;
    }

    @NotNull
    public final e getInfoText() {
        return this.infoText;
    }

    @Nullable
    public final OrionActionItemIconConfiguration getItemTypeIconConfiguration() {
        return this.itemTypeIconConfiguration;
    }

    @NotNull
    public final String getItemTypeText() {
        return this.itemTypeText;
    }

    @NotNull
    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final boolean getShowBookingIcon() {
        return this.showBookingIcon;
    }

    public final boolean getShowEllipsis() {
        return this.showEllipsis;
    }

    public int hashCode() {
        OrionActionItemIconConfiguration orionActionItemIconConfiguration = this.itemTypeIconConfiguration;
        int iHashCode = (((orionActionItemIconConfiguration != null ? orionActionItemIconConfiguration.hashCode() : 0) * 31) + this.itemTypeText.hashCode()) * 31;
        String str = this.ctaText;
        int iHashCode2 = (((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.showEllipsis)) * 31) + Boolean.hashCode(this.showBookingIcon)) * 31) + this.infoText.hashCode()) * 31) + this.colorInformation.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        Boolean bool = this.highlightInfoText;
        int iHashCode3 = (iHashCode2 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        String str2 = this.contentDescription;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "OrionActionItemConfigurationModel(itemTypeIconConfiguration=" + this.itemTypeIconConfiguration + ", itemTypeText=" + this.itemTypeText + ", ctaText=" + this.ctaText + ", showEllipsis=" + this.showEllipsis + ", showBookingIcon=" + this.showBookingIcon + ", infoText=" + this.infoText + ", colorInformation=" + this.colorInformation + ", isEnabled=" + this.isEnabled + ", highlightInfoText=" + this.highlightInfoText + ", contentDescription=" + this.contentDescription + ", flexSelectionNavigation=" + this.flexSelectionNavigation + ", onClick=" + this.onClick + ")";
    }

    public /* synthetic */ OrionActionItemConfigurationModel(OrionActionItemIconConfiguration orionActionItemIconConfiguration, String str, String str2, boolean z, boolean z2, e eVar, OrionExperienceActionItemColorInformation orionExperienceActionItemColorInformation, boolean z3, Boolean bool, String str3, String str4, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : orionActionItemIconConfiguration, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, eVar, orionExperienceActionItemColorInformation, (i & Gestures.TYPE_LONG_PRESS) != 0 ? true : z3, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : str3, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? null : str4, (i & 2048) != 0 ? new Function0() { // from class: n00.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }
}
