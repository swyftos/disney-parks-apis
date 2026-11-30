package com.disney.commerce.hkdlcommercelib.features.productdetail.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenDisplayModel;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "description", "accessibility", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenAccessibility;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getAccessibility", "()Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenAccessibility;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AllergenDisplayModel {
    public static final int $stable = 0;
    private final AllergenAccessibility accessibility;
    private final String description;
    private final String title;

    public AllergenDisplayModel(String str, String str2, AllergenAccessibility allergenAccessibility) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "description");
        this.title = str;
        this.description = str2;
        this.accessibility = allergenAccessibility;
    }

    public static /* synthetic */ AllergenDisplayModel copy$default(AllergenDisplayModel allergenDisplayModel, String str, String str2, AllergenAccessibility allergenAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            str = allergenDisplayModel.title;
        }
        if ((i & 2) != 0) {
            str2 = allergenDisplayModel.description;
        }
        if ((i & 4) != 0) {
            allergenAccessibility = allergenDisplayModel.accessibility;
        }
        return allergenDisplayModel.copy(str, str2, allergenAccessibility);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AllergenAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final AllergenDisplayModel copy(String title, String description, AllergenAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        return new AllergenDisplayModel(title, description, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllergenDisplayModel)) {
            return false;
        }
        AllergenDisplayModel allergenDisplayModel = (AllergenDisplayModel) other;
        return Intrinsics.areEqual(this.title, allergenDisplayModel.title) && Intrinsics.areEqual(this.description, allergenDisplayModel.description) && Intrinsics.areEqual(this.accessibility, allergenDisplayModel.accessibility);
    }

    public final AllergenAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.description.hashCode()) * 31;
        AllergenAccessibility allergenAccessibility = this.accessibility;
        return iHashCode + (allergenAccessibility == null ? 0 : allergenAccessibility.hashCode());
    }

    public String toString() {
        return "AllergenDisplayModel(title=" + this.title + ", description=" + this.description + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ AllergenDisplayModel(String str, String str2, AllergenAccessibility allergenAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : allergenAccessibility);
    }
}
