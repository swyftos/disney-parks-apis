package org.jivesoftware.smackx.xroster;

import java.util.Iterator;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: classes7.dex */
public interface RosterExchangeListener {
    void entriesReceived(Jid jid, Iterator<RemoteRosterEntry> it);
}
