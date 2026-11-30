package com.braze.events;

import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.JsonUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, d2 = {"Lcom/braze/events/InAppMessageEvent;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/braze/triggers/events/b;", "triggerEvent", "Lcom/braze/triggers/actions/a;", "triggerAction", "Lcom/braze/models/inappmessage/IInAppMessage;", "inAppMessage", ResidentOffersDataFactory.EMPTY_STRING, "userId", "<init>", "(Lcom/braze/triggers/events/b;Lcom/braze/triggers/actions/a;Lcom/braze/models/inappmessage/IInAppMessage;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Lcom/braze/triggers/events/b;", "getTriggerEvent", "()Lcom/braze/triggers/events/b;", "Lcom/braze/triggers/actions/a;", "getTriggerAction", "()Lcom/braze/triggers/actions/a;", "Lcom/braze/models/inappmessage/IInAppMessage;", "getInAppMessage", "()Lcom/braze/models/inappmessage/IInAppMessage;", "Ljava/lang/String;", "getUserId", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InAppMessageEvent {
    private final IInAppMessage inAppMessage;
    private final com.braze.triggers.actions.a triggerAction;
    private final com.braze.triggers.events.b triggerEvent;
    private final String userId;

    public InAppMessageEvent(com.braze.triggers.events.b bVar, com.braze.triggers.actions.a aVar, IInAppMessage iInAppMessage, String str) {
        Intrinsics.checkNotNullParameter(bVar, "triggerEvent");
        Intrinsics.checkNotNullParameter(aVar, "triggerAction");
        Intrinsics.checkNotNullParameter(iInAppMessage, "inAppMessage");
        this.triggerEvent = bVar;
        this.triggerAction = aVar;
        this.inAppMessage = iInAppMessage;
        this.userId = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InAppMessageEvent)) {
            return false;
        }
        InAppMessageEvent inAppMessageEvent = (InAppMessageEvent) other;
        return Intrinsics.areEqual(this.triggerEvent, inAppMessageEvent.triggerEvent) && Intrinsics.areEqual(this.triggerAction, inAppMessageEvent.triggerAction) && Intrinsics.areEqual(this.inAppMessage, inAppMessageEvent.inAppMessage) && Intrinsics.areEqual(this.userId, inAppMessageEvent.userId);
    }

    public final IInAppMessage getInAppMessage() {
        return this.inAppMessage;
    }

    public final com.braze.triggers.actions.a getTriggerAction() {
        return this.triggerAction;
    }

    public final com.braze.triggers.events.b getTriggerEvent() {
        return this.triggerEvent;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = (this.inAppMessage.hashCode() + ((this.triggerAction.hashCode() + (this.triggerEvent.hashCode() * 31)) * 31)) * 31;
        String str = this.userId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return JsonUtils.getPrettyPrintedString(this.inAppMessage.getJsonKey());
    }
}
