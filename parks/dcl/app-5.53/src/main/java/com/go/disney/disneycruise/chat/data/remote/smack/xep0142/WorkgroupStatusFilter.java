package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jivesoftware.smack.filter.StanzaExtensionFilter;

/* JADX INFO: compiled from: WorkgroupStatusManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusFilter;", "Lorg/jivesoftware/smack/filter/StanzaExtensionFilter;", "namespace", "", "<init>", "(Ljava/lang/String;)V", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class WorkgroupStatusFilter extends StanzaExtensionFilter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final WorkgroupStatusFilter INSTANCE = new WorkgroupStatusFilter("http://jabber.org/protocol/workgroup");

    private WorkgroupStatusFilter(String str) {
        super(str);
    }

    /* JADX INFO: compiled from: WorkgroupStatusManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusFilter$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusFilter;", "getINSTANCE", "()Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusFilter;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WorkgroupStatusFilter getINSTANCE() {
            return WorkgroupStatusFilter.INSTANCE;
        }
    }
}
