package com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.model.GuestServicesContacts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskSelectionCategoryRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b \u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b'\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010\u0016¨\u0006+"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "action", "code", "id", "title", "subtitle", "operatingHours", "operationHoursAccessibilityText", "opensAt", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "closedAction", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;", "media", "workgroupId", "state", "", "guestServicesContactSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;Ljava/lang/String;Ljava/lang/String;I)V", "getViewType", "()I", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "getCode", "getId", "getTitle", "getSubtitle", "getOperatingHours", "getOperationHoursAccessibilityText", "getOpensAt", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "getClosedAction", "()Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;", "getMedia", "()Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;", "getWorkgroupId", "getState", "I", "getGuestServicesContactSize", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return 129;
    }

    public DeskSelectionCategoryRM(String action, String code, String id, String title, String subtitle, String operatingHours, String operationHoursAccessibilityText, String opensAt, GuestServicesContacts.Section.ClosedAction closedAction, GuestServicesContacts.Section.Media media, String workgroupId, String state, int i) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(operatingHours, "operatingHours");
        Intrinsics.checkNotNullParameter(operationHoursAccessibilityText, "operationHoursAccessibilityText");
        Intrinsics.checkNotNullParameter(opensAt, "opensAt");
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        Intrinsics.checkNotNullParameter(state, "state");
        this.action = action;
        this.code = code;
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.operatingHours = operatingHours;
        this.operationHoursAccessibilityText = operationHoursAccessibilityText;
        this.opensAt = opensAt;
        this.closedAction = closedAction;
        this.media = media;
        this.workgroupId = workgroupId;
        this.state = state;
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
