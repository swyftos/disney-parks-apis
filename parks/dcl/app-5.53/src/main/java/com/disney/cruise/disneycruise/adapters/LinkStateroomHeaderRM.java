package com.disney.cruise.disneycruise.adapters;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import java.io.Serializable;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkStateroomHeaderRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/LinkStateroomHeaderRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Ljava/util/Calendar;", "birthDate", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "atHomeToOnboardLoginData", "<init>", "(Ljava/util/Calendar;Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Calendar;", "getBirthDate", "()Ljava/util/Calendar;", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "getAtHomeToOnboardLoginData", "()Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LinkStateroomHeaderRM implements RecyclerViewType, Serializable {
    private final AtHomeToOnboardLoginData atHomeToOnboardLoginData;
    private final Calendar birthDate;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkStateroomHeaderRM)) {
            return false;
        }
        LinkStateroomHeaderRM linkStateroomHeaderRM = (LinkStateroomHeaderRM) other;
        return Intrinsics.areEqual(this.birthDate, linkStateroomHeaderRM.birthDate) && Intrinsics.areEqual(this.atHomeToOnboardLoginData, linkStateroomHeaderRM.atHomeToOnboardLoginData);
    }

    public int hashCode() {
        Calendar calendar = this.birthDate;
        int iHashCode = (calendar == null ? 0 : calendar.hashCode()) * 31;
        AtHomeToOnboardLoginData atHomeToOnboardLoginData = this.atHomeToOnboardLoginData;
        return iHashCode + (atHomeToOnboardLoginData != null ? atHomeToOnboardLoginData.hashCode() : 0);
    }

    public String toString() {
        return "LinkStateroomHeaderRM(birthDate=" + this.birthDate + ", atHomeToOnboardLoginData=" + this.atHomeToOnboardLoginData + ")";
    }

    public LinkStateroomHeaderRM(Calendar calendar, AtHomeToOnboardLoginData atHomeToOnboardLoginData) {
        this.birthDate = calendar;
        this.atHomeToOnboardLoginData = atHomeToOnboardLoginData;
    }

    public /* synthetic */ LinkStateroomHeaderRM(Calendar calendar, AtHomeToOnboardLoginData atHomeToOnboardLoginData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(calendar, (i & 2) != 0 ? null : atHomeToOnboardLoginData);
    }

    public final Calendar getBirthDate() {
        return this.birthDate;
    }

    public final AtHomeToOnboardLoginData getAtHomeToOnboardLoginData() {
        return this.atHomeToOnboardLoginData;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return LinkStateroomAdapter.LinkStateroomViewType.LINK_STATEROOM_HEADER.ordinal();
    }
}
