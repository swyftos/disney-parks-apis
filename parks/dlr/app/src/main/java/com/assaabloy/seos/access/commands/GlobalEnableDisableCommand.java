package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.SelectionResult;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class GlobalEnableDisableCommand extends VoidResultCommand {
    private final boolean enable;

    GlobalEnableDisableCommand(boolean z) {
        this.enable = z;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return this.enable ? SeosApduFactory.activateGlobal() : SeosApduFactory.deactivateGlobalCommand();
    }

    @Override // com.assaabloy.seos.access.commands.VoidResultCommand, com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Globally Enable Disable ADF Selection {");
        sb.append(this.enable ? "enable" : "disable");
        sb.append('}');
        return sb.toString();
    }
}
