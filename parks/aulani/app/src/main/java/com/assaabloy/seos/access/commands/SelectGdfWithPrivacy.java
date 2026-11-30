package com.assaabloy.seos.access.commands;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.PrivacyKeyset;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.util.HexUtils;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class SelectGdfWithPrivacy implements Command<SelectionResult> {
    private final PrivacyKeyset privacyKeyset;

    SelectGdfWithPrivacy(PrivacyKeyset privacyKeyset) {
        this.privacyKeyset = privacyKeyset;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return SeosApduFactory.selectGlobalAdfWithResponseCommand(this.privacyKeyset.keyReference());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.assaabloy.seos.access.commands.Command
    public SelectionResult parseResponse(byte[] bArr) {
        return PrivacyUtils.parseSelectResponse(this.privacyKeyset, bArr);
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("Select GDF with Privacy {privacyKeyset=").append(HexUtils.toHex(this.privacyKeyset.keyReference())).append('}').toString();
    }
}
