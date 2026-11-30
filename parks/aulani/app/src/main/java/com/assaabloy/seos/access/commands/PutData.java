package com.assaabloy.seos.access.commands;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.AdfAware;
import com.assaabloy.seos.access.domain.KeysetObject;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.WritableSeosObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class PutData extends VoidResultCommand implements KekProtected {
    private final WritableSeosObject seosObject;

    PutData(WritableSeosObject writableSeosObject) {
        this.seosObject = writableSeosObject;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        WritableSeosObject writableSeosObject = this.seosObject;
        if (writableSeosObject instanceof AdfAware) {
            ((AdfAware) writableSeosObject).writtenTo(selectionResult.selectedAdf(), selectionResult.diversifier(), selectionResult.encryptionAlgorithm(), selectionResult.hashAlgorithm(), 5);
        }
        ApduCommand apduCommandPutDataCommand = SeosApduFactory.putDataCommand();
        apduCommandPutDataCommand.setData(this.seosObject.tlvEncode());
        return apduCommandPutDataCommand;
    }

    @Override // com.assaabloy.seos.access.commands.KekProtected
    public void protect(SymmetricKeyPair symmetricKeyPair) {
        WritableSeosObject writableSeosObject = this.seosObject;
        if (writableSeosObject instanceof KeysetObject) {
            ((KeysetObject) writableSeosObject).protectWithKek(symmetricKeyPair);
        }
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("Put Data {tag=").append(this.seosObject.seosTag().toHexString()).append('}').toString();
    }
}
