package com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.model.GuestServicesContacts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskSelectionCategoryRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b \u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b'\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010\u0016¨\u0006+"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", OnBoardMetricsAnalyticsConstants.ACTION, "code", AnalyticsConstants.EVENT_ID, "title", "subtitle", "operatingHours", "operationHoursAccessibilityText", "opensAt", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "closedAction", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;", OnBoardMetricsAnalyticsConstants.MEDIA, "workgroupId", "state", "", "guestServicesContactSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;Ljava/lang/String;Ljava/lang/String;I)V", "getViewType", "()I", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "getCode", "getId", "getTitle", "getSubtitle", "getOperatingHours", "getOperationHoursAccessibilityText", "getOpensAt", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "getClosedAction", "()Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;", "getMedia", "()Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;", "getWorkgroupId", "getState", "I", "getGuestServicesContactSize", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DeskSelectionCategoryRM implements RecyclerViewType {
    private final String action;
    private final GuestServicesContacts.Section.ClosedAction closedAction;
    private final String code;
    private final int guestServicesContactSize;
    private final String id;
    private final GuestServicesContacts.Section.Media media;
    private final String opensAt;
    private final String operatingHours;
    private final String operationHoursAccessibilityText;
    private final String state;
    private final String subtitle;
    private final String title;
    private final String workgroupId;

    public int getViewType() {
        return 129;
    }

    public DeskSelectionCategoryRM(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, GuestServicesContacts.Section.ClosedAction closedAction, GuestServicesContacts.Section.Media media, String str9, String str10, int i) {
        Intrinsics.checkNotNullParameter(str, OnBoardMetricsAnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(str2, "code");
        Intrinsics.checkNotNullParameter(str3, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(str4, "title");
        Intrinsics.checkNotNullParameter(str5, "subtitle");
        Intrinsics.checkNotNullParameter(str6, "operatingHours");
        Intrinsics.checkNotNullParameter(str7, "operationHoursAccessibilityText");
        Intrinsics.checkNotNullParameter(str8, "opensAt");
        Intrinsics.checkNotNullParameter(str9, "workgroupId");
        Intrinsics.checkNotNullParameter(str10, "state");
        this.action = str;
        this.code = str2;
        this.id = str3;
        this.title = str4;
        this.subtitle = str5;
        this.operatingHours = str6;
        this.operationHoursAccessibilityText = str7;
        this.opensAt = str8;
        this.closedAction = closedAction;
        this.media = media;
        this.workgroupId = str9;
        this.state = str10;
        this.guestServicesContactSize = i;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getOperatingHours() {
        return this.operatingHours;
    }

    public final String getOperationHoursAccessibilityText() {
        return this.operationHoursAccessibilityText;
    }

    public final String getOpensAt() {
        return this.opensAt;
    }

    public final GuestServicesContacts.Section.ClosedAction getClosedAction() {
        return this.closedAction;
    }

    public final GuestServicesContacts.Section.Media getMedia() {
        return this.media;
    }

    public final String getWorkgroupId() {
        return this.workgroupId;
    }

    public final String getState() {
        return this.state;
    }

    public final int getGuestServicesContactSize() {
        return this.guestServicesContactSize;
    }
}
