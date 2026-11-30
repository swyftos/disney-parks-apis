package com.adobe.marketing.mobile.aepcomposeui;

import com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InboxEvent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0007B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/InboxEvent;", "", "inboxUIState", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;", "(Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;)V", "getInboxUIState", "()Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;", "Display", "Lcom/adobe/marketing/mobile/aepcomposeui/InboxEvent$Display;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class InboxEvent {
    public static final int $stable = 8;
    private final InboxUIState inboxUIState;

    public /* synthetic */ InboxEvent(InboxUIState inboxUIState, DefaultConstructorMarker defaultConstructorMarker) {
        this(inboxUIState);
    }

    private InboxEvent(InboxUIState inboxUIState) {
        this.inboxUIState = inboxUIState;
    }

    public InboxUIState getInboxUIState() {
        return this.inboxUIState;
    }

    /* JADX INFO: compiled from: InboxEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/InboxEvent$Display;", "Lcom/adobe/marketing/mobile/aepcomposeui/InboxEvent;", "inboxUIState", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Success;", "(Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Success;)V", "getInboxUIState", "()Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Success;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Display extends InboxEvent {
        public static final int $stable = 8;
        private final InboxUIState.Success inboxUIState;

        public static /* synthetic */ Display copy$default(Display display, InboxUIState.Success success, int i, Object obj) {
            if ((i & 1) != 0) {
                success = display.inboxUIState;
            }
            return display.copy(success);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InboxUIState.Success getInboxUIState() {
            return this.inboxUIState;
        }

        public final Display copy(InboxUIState.Success inboxUIState) {
            Intrinsics.checkNotNullParameter(inboxUIState, "inboxUIState");
            return new Display(inboxUIState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Display) && Intrinsics.areEqual(this.inboxUIState, ((Display) other).inboxUIState);
        }

        public int hashCode() {
            return this.inboxUIState.hashCode();
        }

        public String toString() {
            return "Display(inboxUIState=" + this.inboxUIState + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Display(InboxUIState.Success success) {
            super(success, null);
            Intrinsics.checkNotNullParameter(success, "inboxUIState");
            this.inboxUIState = success;
        }

        @Override // com.adobe.marketing.mobile.aepcomposeui.InboxEvent
        public InboxUIState.Success getInboxUIState() {
            return this.inboxUIState;
        }
    }
}
