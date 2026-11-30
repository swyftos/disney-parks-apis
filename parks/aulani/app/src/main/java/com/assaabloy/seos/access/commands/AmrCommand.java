package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.Adf;
import com.assaabloy.seos.access.domain.SelectionResult;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AmrCommand extends VoidResultCommand implements KekProtected {
    private final Adf adf;

    AmrCommand(Adf adf) {
        this.adf = adf;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandAmrCommand = SeosApduFactory.amrCommand();
        apduCommandAmrCommand.setData(this.adf.toApplicationManagementRequestData(selectionResult.encryptionAlgorithm(), selectionResult.hashAlgorithm(), 5));
        return apduCommandAmrCommand;
    }

    @Override // com.assaabloy.seos.access.commands.KekProtected
    public void protect(SymmetricKeyPair symmetricKeyPair) {
        this.adf.protectWith(symmetricKeyPair);
    }

    public String toString() {
        return "Application Management Request";
    }
}
