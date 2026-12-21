package com.go.disney.disneycruise.common.model.alertmodel;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LeaveQueueAlertMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/common/model/alertmodel/LeaveQueueAlertMessage;", "Ljava/io/Serializable;", "content", "Lcom/go/disney/disneycruise/common/model/alertmodel/ContentModel;", "contentAccessibility", "buttons", "Lcom/go/disney/disneycruise/common/model/alertmodel/Buttons;", "<init>", "(Lcom/go/disney/disneycruise/common/model/alertmodel/ContentModel;Lcom/go/disney/disneycruise/common/model/alertmodel/ContentModel;Lcom/go/disney/disneycruise/common/model/alertmodel/Buttons;)V", "getContent", "()Lcom/go/disney/disneycruise/common/model/alertmodel/ContentModel;", "getContentAccessibility", "getButtons", "()Lcom/go/disney/disneycruise/common/model/alertmodel/Buttons;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class LeaveQueueAlertMessage implements Serializable {
    public static final int $stable = 0;
    private final Buttons buttons;
    private final ContentModel content;
    private final ContentModel contentAccessibility;

    public LeaveQueueAlertMessage() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ LeaveQueueAlertMessage copy$default(LeaveQueueAlertMessage leaveQueueAlertMessage, ContentModel contentModel, ContentModel contentModel2, Buttons buttons, int i, Object obj) {
        if ((i & 1) != 0) {
            contentModel = leaveQueueAlertMessage.content;
        }
        if ((i & 2) != 0) {
            contentModel2 = leaveQueueAlertMessage.contentAccessibility;
        }
        if ((i & 4) != 0) {
            buttons = leaveQueueAlertMessage.buttons;
        }
        return leaveQueueAlertMessage.copy(contentModel, contentModel2, buttons);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentModel getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Buttons getButtons() {
        return this.buttons;
    }

    public final LeaveQueueAlertMessage copy(ContentModel content, ContentModel contentAccessibility, Buttons buttons) {
        return new LeaveQueueAlertMessage(content, contentAccessibility, buttons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaveQueueAlertMessage)) {
            return false;
        }
        LeaveQueueAlertMessage leaveQueueAlertMessage = (LeaveQueueAlertMessage) other;
        return Intrinsics.areEqual(this.content, leaveQueueAlertMessage.content) && Intrinsics.areEqual(this.contentAccessibility, leaveQueueAlertMessage.contentAccessibility) && Intrinsics.areEqual(this.buttons, leaveQueueAlertMessage.buttons);
    }

    public int hashCode() {
        ContentModel contentModel = this.content;
        int iHashCode = (contentModel == null ? 0 : contentModel.hashCode()) * 31;
        ContentModel contentModel2 = this.contentAccessibility;
        int iHashCode2 = (iHashCode + (contentModel2 == null ? 0 : contentModel2.hashCode())) * 31;
        Buttons buttons = this.buttons;
        return iHashCode2 + (buttons != null ? buttons.hashCode() : 0);
    }

    public String toString() {
        return "LeaveQueueAlertMessage(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", buttons=" + this.buttons + ')';
    }

    public LeaveQueueAlertMessage(ContentModel contentModel, ContentModel contentModel2, Buttons buttons) {
        this.content = contentModel;
        this.contentAccessibility = contentModel2;
        this.buttons = buttons;
    }

    public /* synthetic */ LeaveQueueAlertMessage(ContentModel contentModel, ContentModel contentModel2, Buttons buttons, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentModel, (i & 2) != 0 ? null : contentModel2, (i & 4) != 0 ? null : buttons);
    }

    public final ContentModel getContent() {
        return this.content;
    }

    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Buttons getButtons() {
        return this.buttons;
    }
}
