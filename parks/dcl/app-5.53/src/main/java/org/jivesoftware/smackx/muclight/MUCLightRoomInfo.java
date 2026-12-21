package org.jivesoftware.smackx.muclight;

import java.util.HashMap;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MUCLightRoomInfo {
    private final MUCLightRoomConfiguration configuration;
    private final HashMap<Jid, MUCLightAffiliation> occupants;
    private final Jid room;
    private final String version;

    public MUCLightRoomInfo(String str, Jid jid, MUCLightRoomConfiguration mUCLightRoomConfiguration, HashMap<Jid, MUCLightAffiliation> map) {
        this.version = str;
        this.room = jid;
        this.configuration = mUCLightRoomConfiguration;
        this.occupants = map;
    }

    public String getVersion() {
        return this.version;
    }

    public Jid getRoom() {
        return this.room;
    }

    public MUCLightRoomConfiguration getConfiguration() {
        return this.configuration;
    }

    public HashMap<Jid, MUCLightAffiliation> getOccupants() {
        return this.occupants;
    }
}
