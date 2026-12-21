package org.jivesoftware.smackx.workgroup.agent;

import java.util.Date;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class RevokedOffer {
    private final String reason;
    private final String sessionID;
    private final Date timestamp;
    private final Jid userID;
    private final Jid userJID;
    private final Jid workgroupName;

    RevokedOffer(Jid jid, Jid jid2, Jid jid3, String str, String str2, Date date) {
        this.userJID = jid;
        this.userID = jid2;
        this.workgroupName = jid3;
        this.sessionID = str;
        this.reason = str2;
        this.timestamp = date;
    }

    public Jid getUserJID() {
        return this.userJID;
    }

    public Jid getUserID() {
        return this.userID;
    }

    public Jid getWorkgroupName() {
        return this.workgroupName;
    }

    public String getSessionID() {
        return this.sessionID;
    }

    public String getReason() {
        return this.reason;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }
}
