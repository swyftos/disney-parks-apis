package com.disney.wdpro.profile_ui.model.adapter_items;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\fJJ\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/AffiliationItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "affiliationType", "title", "description", "subDescription", "", "resourceIconId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/disney/wdpro/profile_ui/model/adapter_items/AffiliationItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAffiliationType", "setAffiliationType", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDescription", "setDescription", "getSubDescription", "setSubDescription", "I", "getResourceIconId", "setResourceIconId", "(I)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AffiliationItem implements g {

    @Nullable
    private String affiliationType;

    @Nullable
    private String description;
    private int resourceIconId;

    @Nullable
    private String subDescription;

    @Nullable
    private String title;

    public AffiliationItem() {
        this(null, null, null, null, 0, 31, null);
    }

    public static /* synthetic */ AffiliationItem copy$default(AffiliationItem affiliationItem, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = affiliationItem.affiliationType;
        }
        if ((i2 & 2) != 0) {
            str2 = affiliationItem.title;
        }
        if ((i2 & 4) != 0) {
            str3 = affiliationItem.description;
        }
        if ((i2 & 8) != 0) {
            str4 = affiliationItem.subDescription;
        }
        if ((i2 & 16) != 0) {
            i = affiliationItem.resourceIconId;
        }
        int i3 = i;
        String str5 = str3;
        return affiliationItem.copy(str, str2, str5, str4, i3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAffiliationType() {
        return this.affiliationType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubDescription() {
        return this.subDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getResourceIconId() {
        return this.resourceIconId;
    }

    @NotNull
    public final AffiliationItem copy(@Nullable String affiliationType, @Nullable String title, @Nullable String description, @Nullable String subDescription, int resourceIconId) {
        return new AffiliationItem(affiliationType, title, description, subDescription, resourceIconId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliationItem)) {
            return false;
        }
        AffiliationItem affiliationItem = (AffiliationItem) other;
        return Intrinsics.areEqual(this.affiliationType, affiliationItem.affiliationType) && Intrinsics.areEqual(this.title, affiliationItem.title) && Intrinsics.areEqual(this.description, affiliationItem.description) && Intrinsics.areEqual(this.subDescription, affiliationItem.subDescription) && this.resourceIconId == affiliationItem.resourceIconId;
    }

    @Nullable
    public final String getAffiliationType() {
        return this.affiliationType;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final int getResourceIconId() {
        return this.resourceIconId;
    }

    @Nullable
    public final String getSubDescription() {
        return this.subDescription;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return 4;
    }

    public int hashCode() {
        String str = this.affiliationType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subDescription;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.resourceIconId);
    }

    public final void setAffiliationType(@Nullable String str) {
        this.affiliationType = str;
    }

    public final void setDescription(@Nullable String str) {
        this.description = str;
    }

    public final void setResourceIconId(int i) {
        this.resourceIconId = i;
    }

    public final void setSubDescription(@Nullable String str) {
        this.subDescription = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        return "AffiliationItem(affiliationType=" + this.affiliationType + ", title=" + this.title + ", description=" + this.description + ", subDescription=" + this.subDescription + ", resourceIconId=" + this.resourceIconId + ")";
    }

    public AffiliationItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i) {
        this.affiliationType = str;
        this.title = str2;
        this.description = str3;
        this.subDescription = str4;
        this.resourceIconId = i;
    }

    public /* synthetic */ AffiliationItem(String str, String str2, String str3, String str4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? 0 : i);
    }
}
