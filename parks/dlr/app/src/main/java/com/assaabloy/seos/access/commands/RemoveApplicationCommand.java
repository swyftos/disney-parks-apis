package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class RemoveApplicationCommand extends VoidResultCommand {
    private final Oid oidToRemove;

    RemoveApplicationCommand(Oid oid) {
        this.oidToRemove = oid;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return SeosApduFactory.removeApplicationCommand(this.oidToRemove);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Remove Application {oid=");
        sb.append(this.oidToRemove);
        sb.append('}');
        return sb.toString();
    }
}
