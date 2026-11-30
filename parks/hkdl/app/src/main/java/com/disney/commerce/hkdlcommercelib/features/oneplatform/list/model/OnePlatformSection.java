package com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.model.TabAnalyticsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSection;", C4Constants.LogDomain.DEFAULT, "productTag", C4Constants.LogDomain.DEFAULT, "title", "sectionIndex", C4Constants.LogDomain.DEFAULT, "analyticsKeys", "Lcom/disney/hkdlcore/data/model/TabAnalyticsKeys;", "isSelected", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/disney/hkdlcore/data/model/TabAnalyticsKeys;Z)V", "getProductTag", "()Ljava/lang/String;", "getTitle", "getSectionIndex", "()I", "getAnalyticsKeys", "()Lcom/disney/hkdlcore/data/model/TabAnalyticsKeys;", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OnePlatformSection {
    public static final int $stable = 8;
    private final TabAnalyticsKeys analyticsKeys;
    private boolean isSelected;
    private final String productTag;
    private final int sectionIndex;
    private final String title;

    public OnePlatformSection(String str, String str2, int i, TabAnalyticsKeys tabAnalyticsKeys, boolean z) {
        Intrinsics.checkNotNullParameter(str, "productTag");
        Intrinsics.checkNotNullParameter(str2, "title");
        this.productTag = str;
        this.title = str2;
        this.sectionIndex = i;
        this.analyticsKeys = tabAnalyticsKeys;
        this.isSelected = z;
    }

    public static /* synthetic */ OnePlatformSection copy$default(OnePlatformSection onePlatformSection, String str, String str2, int i, TabAnalyticsKeys tabAnalyticsKeys, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onePlatformSection.productTag;
        }
        if ((i2 & 2) != 0) {
            str2 = onePlatformSection.title;
        }
        if ((i2 & 4) != 0) {
            i = onePlatformSection.sectionIndex;
        }
        if ((i2 & 8) != 0) {
            tabAnalyticsKeys = onePlatformSection.analyticsKeys;
        }
        if ((i2 & 16) != 0) {
            z = onePlatformSection.isSelected;
        }
        boolean z2 = z;
        int i3 = i;
        return onePlatformSection.copy(str, str2, i3, tabAnalyticsKeys, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductTag() {
        return this.productTag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSectionIndex() {
        return this.sectionIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TabAnalyticsKeys getAnalyticsKeys() {
        return this.analyticsKeys;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final OnePlatformSection copy(String productTag, String title, int sectionIndex, TabAnalyticsKeys analyticsKeys, boolean isSelected) {
        Intrinsics.checkNotNullParameter(productTag, "productTag");
        Intrinsics.checkNotNullParameter(title, "title");
        return new OnePlatformSection(productTag, title, sectionIndex, analyticsKeys, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnePlatformSection)) {
            return false;
        }
        OnePlatformSection onePlatformSection = (OnePlatformSection) other;
        return Intrinsics.areEqual(this.productTag, onePlatformSection.productTag) && Intrinsics.areEqual(this.title, onePlatformSection.title) && this.sectionIndex == onePlatformSection.sectionIndex && Intrinsics.areEqual(this.analyticsKeys, onePlatformSection.analyticsKeys) && this.isSelected == onePlatformSection.isSelected;
    }

    public final TabAnalyticsKeys getAnalyticsKeys() {
        return this.analyticsKeys;
    }

    public final String getProductTag() {
        return this.productTag;
    }

    public final int getSectionIndex() {
        return this.sectionIndex;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.productTag.hashCode() * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.sectionIndex)) * 31;
        TabAnalyticsKeys tabAnalyticsKeys = this.analyticsKeys;
        return ((iHashCode + (tabAnalyticsKeys == null ? 0 : tabAnalyticsKeys.hashCode())) * 31) + Boolean.hashCode(this.isSelected);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        return "OnePlatformSection(productTag=" + this.productTag + ", title=" + this.title + ", sectionIndex=" + this.sectionIndex + ", analyticsKeys=" + this.analyticsKeys + ", isSelected=" + this.isSelected + ")";
    }

    public /* synthetic */ OnePlatformSection(String str, String str2, int i, TabAnalyticsKeys tabAnalyticsKeys, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, tabAnalyticsKeys, (i2 & 16) != 0 ? false : z);
    }
}
