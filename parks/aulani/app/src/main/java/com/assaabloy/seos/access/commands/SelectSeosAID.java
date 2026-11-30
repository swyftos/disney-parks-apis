package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.util.SeosConstants;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class SelectSeosAID extends VoidResultCommand {
    SelectSeosAID() {
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return SeosApduFactory.selectAidCommand(SeosConstants.getSeosAppletAid());
    }

    public String toString() {
        return "Select Seos Application by AID";
    }
}
