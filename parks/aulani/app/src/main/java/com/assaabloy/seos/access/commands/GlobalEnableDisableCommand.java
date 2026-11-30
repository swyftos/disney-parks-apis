package com.assaabloy.seos.access.commands;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.SelectionResult;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
        return GeneratedOutlineSupport.outline1("Globally Enable Disable ADF Selection {").append(this.enable ? "enable" : "disable").append('}').toString();
    }
}
