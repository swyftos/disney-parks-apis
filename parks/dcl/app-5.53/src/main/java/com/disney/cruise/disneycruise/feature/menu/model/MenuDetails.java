package com.disney.cruise.disneycruise.feature.menu.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuDetailsViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\u0015R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/model/MenuDetails;", "", "", "menuType", "scheduleId", "", "menuTypes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMenuType", "setMenuType", "(Ljava/lang/String;)V", "getScheduleId", "setScheduleId", "Ljava/util/List;", "getMenuTypes", "()Ljava/util/List;", "setMenuTypes", "(Ljava/util/List;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MenuDetails {
    private String menuType;
    private List<String> menuTypes;
    private String scheduleId;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuDetails)) {
            return false;
        }
        MenuDetails menuDetails = (MenuDetails) other;
        return Intrinsics.areEqual(this.menuType, menuDetails.menuType) && Intrinsics.areEqual(this.scheduleId, menuDetails.scheduleId) && Intrinsics.areEqual(this.menuTypes, menuDetails.menuTypes);
    }

    public int hashCode() {
        String str = this.menuType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scheduleId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.menuTypes;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MenuDetails(menuType=" + this.menuType + ", scheduleId=" + this.scheduleId + ", menuTypes=" + this.menuTypes + ")";
    }

    public MenuDetails(String str, String str2, List<String> list) {
        this.menuType = str;
        this.scheduleId = str2;
        this.menuTypes = list;
    }

    public final String getMenuType() {
        return this.menuType;
    }

    public final List<String> getMenuTypes() {
        return this.menuTypes;
    }

    public final String getScheduleId() {
        return this.scheduleId;
    }
}
