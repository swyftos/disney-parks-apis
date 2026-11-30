package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J}\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010-\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\bHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/CollectablesSection;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "cardImageUrl", "detailImageUrl", "description", "displayOrder", C4Constants.LogDomain.DEFAULT, "isVisible", C4Constants.LogDomain.DEFAULT, "isAvailable", "scope", "actionLink", "requestLogin", "collectables", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/Collectable;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getCardImageUrl", "getDetailImageUrl", "getDescription", "getDisplayOrder", "()I", "()Z", "getScope", "getActionLink", "getRequestLogin", "getCollectables", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CollectablesSection {
    public static final int $stable = 8;
    private final String actionLink;
    private final String cardImageUrl;
    private final List<Collectable> collectables;
    private final String description;
    private final String detailImageUrl;
    private final int displayOrder;
    private final boolean isAvailable;
    private final boolean isVisible;
    private final boolean requestLogin;
    private final String scope;
    private final String title;

    public CollectablesSection(String str, String str2, String str3, String str4, int i, boolean z, boolean z2, String str5, String str6, boolean z3, List<Collectable> list) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "cardImageUrl");
        Intrinsics.checkNotNullParameter(str3, "detailImageUrl");
        Intrinsics.checkNotNullParameter(str4, "description");
        Intrinsics.checkNotNullParameter(str5, "scope");
        Intrinsics.checkNotNullParameter(str6, "actionLink");
        Intrinsics.checkNotNullParameter(list, "collectables");
        this.title = str;
        this.cardImageUrl = str2;
        this.detailImageUrl = str3;
        this.description = str4;
        this.displayOrder = i;
        this.isVisible = z;
        this.isAvailable = z2;
        this.scope = str5;
        this.actionLink = str6;
        this.requestLogin = z3;
        this.collectables = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectablesSection copy$default(CollectablesSection collectablesSection, String str, String str2, String str3, String str4, int i, boolean z, boolean z2, String str5, String str6, boolean z3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = collectablesSection.title;
        }
        if ((i2 & 2) != 0) {
            str2 = collectablesSection.cardImageUrl;
        }
        if ((i2 & 4) != 0) {
            str3 = collectablesSection.detailImageUrl;
        }
        if ((i2 & 8) != 0) {
            str4 = collectablesSection.description;
        }
        if ((i2 & 16) != 0) {
            i = collectablesSection.displayOrder;
        }
        if ((i2 & 32) != 0) {
            z = collectablesSection.isVisible;
        }
        if ((i2 & 64) != 0) {
            z2 = collectablesSection.isAvailable;
        }
        if ((i2 & 128) != 0) {
            str5 = collectablesSection.scope;
        }
        if ((i2 & 256) != 0) {
            str6 = collectablesSection.actionLink;
        }
        if ((i2 & 512) != 0) {
            z3 = collectablesSection.requestLogin;
        }
        if ((i2 & 1024) != 0) {
            list = collectablesSection.collectables;
        }
        boolean z4 = z3;
        List list2 = list;
        String str7 = str5;
        String str8 = str6;
        boolean z5 = z;
        boolean z6 = z2;
        int i3 = i;
        String str9 = str3;
        return collectablesSection.copy(str, str2, str9, str4, i3, z5, z6, str7, str8, z4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getRequestLogin() {
        return this.requestLogin;
    }

    public final List<Collectable> component11() {
        return this.collectables;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardImageUrl() {
        return this.cardImageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDetailImageUrl() {
        return this.detailImageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActionLink() {
        return this.actionLink;
    }

    public final CollectablesSection copy(String title, String cardImageUrl, String detailImageUrl, String description, int displayOrder, boolean isVisible, boolean isAvailable, String scope, String actionLink, boolean requestLogin, List<Collectable> collectables) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cardImageUrl, "cardImageUrl");
        Intrinsics.checkNotNullParameter(detailImageUrl, "detailImageUrl");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(actionLink, "actionLink");
        Intrinsics.checkNotNullParameter(collectables, "collectables");
        return new CollectablesSection(title, cardImageUrl, detailImageUrl, description, displayOrder, isVisible, isAvailable, scope, actionLink, requestLogin, collectables);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectablesSection)) {
            return false;
        }
        CollectablesSection collectablesSection = (CollectablesSection) other;
        return Intrinsics.areEqual(this.title, collectablesSection.title) && Intrinsics.areEqual(this.cardImageUrl, collectablesSection.cardImageUrl) && Intrinsics.areEqual(this.detailImageUrl, collectablesSection.detailImageUrl) && Intrinsics.areEqual(this.description, collectablesSection.description) && this.displayOrder == collectablesSection.displayOrder && this.isVisible == collectablesSection.isVisible && this.isAvailable == collectablesSection.isAvailable && Intrinsics.areEqual(this.scope, collectablesSection.scope) && Intrinsics.areEqual(this.actionLink, collectablesSection.actionLink) && this.requestLogin == collectablesSection.requestLogin && Intrinsics.areEqual(this.collectables, collectablesSection.collectables);
    }

    public final String getActionLink() {
        return this.actionLink;
    }

    public final String getCardImageUrl() {
        return this.cardImageUrl;
    }

    public final List<Collectable> getCollectables() {
        return this.collectables;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDetailImageUrl() {
        return this.detailImageUrl;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final boolean getRequestLogin() {
        return this.requestLogin;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((((((this.title.hashCode() * 31) + this.cardImageUrl.hashCode()) * 31) + this.detailImageUrl.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.displayOrder)) * 31) + Boolean.hashCode(this.isVisible)) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + this.scope.hashCode()) * 31) + this.actionLink.hashCode()) * 31) + Boolean.hashCode(this.requestLogin)) * 31) + this.collectables.hashCode();
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public String toString() {
        return "CollectablesSection(title=" + this.title + ", cardImageUrl=" + this.cardImageUrl + ", detailImageUrl=" + this.detailImageUrl + ", description=" + this.description + ", displayOrder=" + this.displayOrder + ", isVisible=" + this.isVisible + ", isAvailable=" + this.isAvailable + ", scope=" + this.scope + ", actionLink=" + this.actionLink + ", requestLogin=" + this.requestLogin + ", collectables=" + this.collectables + ")";
    }
}
