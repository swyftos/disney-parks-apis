package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.PrivacyKeyset;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class AdminSelectAdfWithPrivacy extends SelectAdfWithPrivacy {
    AdminSelectAdfWithPrivacy(PrivacyKeyset privacyKeyset, Oid oid, Oid... oidArr) {
        super(privacyKeyset, oid, oidArr);
    }

    @Override // com.assaabloy.seos.access.commands.SelectAdfWithPrivacy, com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return SeosApduFactory.adminSelectAdfCommand(oids());
    }

    @Override // com.assaabloy.seos.access.commands.SelectAdfWithPrivacy
    public String toString() {
        StringBuilder sb = new StringBuilder("Select ADF by Sequence of OIDs {oids=");
        sb.append(Arrays.toString(getOids()));
        sb.append("}");
        return sb.toString();
    }
}
