package com.go.disney.disneycruise.chat.data.remote.smack.unexpected_disc;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jivesoftware.smack.filter.FlexibleStanzaTypeFilter;
import org.jivesoftware.smack.packet.Presence;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.parts.Localpart;

/* JADX INFO: compiled from: UnexpectedDisconnectionFilter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/unexpected_disc/UnexpectedDisconnectionFilter;", "Lorg/jivesoftware/smack/filter/FlexibleStanzaTypeFilter;", "Lorg/jivesoftware/smack/packet/Presence;", "userLocalPart", "", "<init>", "(Ljava/lang/String;)V", "acceptSpecific", "", "presence", "toString", "getLocalPart", "jid", "Lorg/jxmpp/jid/Jid;", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class UnexpectedDisconnectionFilter extends FlexibleStanzaTypeFilter<Presence> {
    private final String userLocalPart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnexpectedDisconnectionFilter(String str) {
        super(Presence.class);
        Intrinsics.checkNotNullParameter(str, "userLocalPart");
        this.userLocalPart = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean acceptSpecific(Presence presence) {
        Intrinsics.checkNotNullParameter(presence, "presence");
        if (Presence.Type.unavailable != presence.getType()) {
            return false;
        }
        String localPart = getLocalPart(presence.getFrom());
        String localPart2 = getLocalPart(presence.getTo());
        if (localPart != null && localPart2 != null) {
            return StringsKt.equals(localPart, this.userLocalPart, true) && StringsKt.equals(localPart2, this.userLocalPart, true);
        }
        LogInstrumentation.e("smack filter", "there was a problem processing an unavailable presence: couldn't obtain the LocalPart");
        return false;
    }

    public String toString() {
        String simpleName = UnexpectedDisconnectionFilter.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final String getLocalPart(Jid jid) {
        Localpart localpartOrNull;
        if (jid == null || (localpartOrNull = jid.getLocalpartOrNull()) == null) {
            return null;
        }
        return localpartOrNull.toString();
    }
}
