package com.assaabloy.seos.access.commands;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
abstract class VoidResultCommand implements Command<Void> {
    VoidResultCommand() {
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public Void parseResponse(byte[] bArr) {
        return null;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return true;
    }
}
