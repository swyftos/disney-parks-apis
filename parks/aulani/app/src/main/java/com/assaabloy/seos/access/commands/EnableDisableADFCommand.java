package com.assaabloy.seos.access.commands;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class EnableDisableADFCommand extends VoidResultCommand {
    private boolean enable;
    private Oid oid;

    EnableDisableADFCommand(Oid oid, boolean z) {
        this.oid = oid;
        this.enable = z;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return this.enable ? SeosApduFactory.activateAdfCommand(this.oid.seosData(), this.oid.relative()) : SeosApduFactory.deactivateAdfCommand(this.oid.seosData(), this.oid.relative());
    }

    Oid oid() {
        return this.oid;
    }

    @Override // com.assaabloy.seos.access.commands.VoidResultCommand, com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("Enable Disable ADF by OID {oid=").append(this.oid).append(", enable=").append(this.enable).append('}').toString();
    }
}
