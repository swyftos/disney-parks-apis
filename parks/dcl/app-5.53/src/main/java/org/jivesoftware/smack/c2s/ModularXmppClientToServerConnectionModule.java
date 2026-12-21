package org.jivesoftware.smack.c2s;

import org.jivesoftware.smack.c2s.ModularXmppClientToServerConnectionModuleDescriptor;
import org.jivesoftware.smack.c2s.internal.ModularXmppClientToServerConnectionInternal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class ModularXmppClientToServerConnectionModule<MD extends ModularXmppClientToServerConnectionModuleDescriptor> {
    protected final ModularXmppClientToServerConnectionInternal connectionInternal;
    protected final MD moduleDescriptor;

    protected XmppClientToServerTransport getTransport() {
        return null;
    }

    protected ModularXmppClientToServerConnectionModule(MD md, ModularXmppClientToServerConnectionInternal modularXmppClientToServerConnectionInternal) {
        this.moduleDescriptor = md;
        this.connectionInternal = modularXmppClientToServerConnectionInternal;
    }

    public MD getModuleDescriptor() {
        return this.moduleDescriptor;
    }
}
