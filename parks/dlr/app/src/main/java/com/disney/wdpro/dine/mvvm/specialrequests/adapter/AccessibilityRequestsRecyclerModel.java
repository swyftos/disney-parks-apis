package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\b\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Ljava/util/Calendar;", "selectedCalendar", "", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;", "specialRequests", "", "isDinnerShow", "<init>", "(Ljava/util/Calendar;Ljava/util/List;Z)V", "", "getViewType", "()I", "Ljava/util/Calendar;", "getSelectedCalendar", "()Ljava/util/Calendar;", "Ljava/util/List;", "getSpecialRequests", "()Ljava/util/List;", "Z", "()Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityRequestsRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private final boolean isDinnerShow;

    @Nullable
    private final Calendar selectedCalendar;

    @Nullable
    private final List<SpecialRequestSelectionModel> specialRequests;

    public AccessibilityRequestsRecyclerModel(@Nullable Calendar calendar, @Nullable List<SpecialRequestSelectionModel> list, boolean z) {
        this.selectedCalendar = calendar;
        this.specialRequests = list;
        this.isDinnerShow = z;
    }

    @Nullable
    public final Calendar getSelectedCalendar() {
        return this.selectedCalendar;
    }

    @Nullable
    public final List<SpecialRequestSelectionModel> getSpecialRequests() {
        return this.specialRequests;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 303;
    }

    /* JADX INFO: renamed from: isDinnerShow, reason: from getter */
    public final boolean getIsDinnerShow() {
        return this.isDinnerShow;
    }
}
