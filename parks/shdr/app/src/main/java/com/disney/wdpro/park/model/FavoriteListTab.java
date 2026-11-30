package com.disney.wdpro.park.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/park/model/FavoriteListTab;", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "", "entityName", "ids", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getEntityType", "()Ljava/lang/String;", "getEntityName", "getIds", "()Ljava/util/List;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FavoriteListTab {
    private final String entityName;
    private final String entityType;
    private final List<String> ids;

    public FavoriteListTab(String entityType, String entityName, List<String> ids) {
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(entityName, "entityName");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.entityType = entityType;
        this.entityName = entityName;
        this.ids = ids;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavoriteListTab copy$default(FavoriteListTab favoriteListTab, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = favoriteListTab.entityType;
        }
        if ((i & 2) != 0) {
            str2 = favoriteListTab.entityName;
        }
        if ((i & 4) != 0) {
            list = favoriteListTab.ids;
        }
        return favoriteListTab.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntityName() {
        return this.entityName;
    }

    public final List<String> component3() {
        return this.ids;
    }

    public final FavoriteListTab copy(String entityType, String entityName, List<String> ids) {
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(entityName, "entityName");
        Intrinsics.checkNotNullParameter(ids, "ids");
        return new FavoriteListTab(entityType, entityName, ids);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteListTab)) {
            return false;
        }
        FavoriteListTab favoriteListTab = (FavoriteListTab) other;
        return Intrinsics.areEqual(this.entityType, favoriteListTab.entityType) && Intrinsics.areEqual(this.entityName, favoriteListTab.entityName) && Intrinsics.areEqual(this.ids, favoriteListTab.ids);
    }

    public final String getEntityName() {
        return this.entityName;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final List<String> getIds() {
        return this.ids;
    }

    public int hashCode() {
        return (((this.entityType.hashCode() * 31) + this.entityName.hashCode()) * 31) + this.ids.hashCode();
    }

    public String toString() {
        return "FavoriteListTab(entityType=" + this.entityType + ", entityName=" + this.entityName + ", ids=" + this.ids + ")";
    }
}
