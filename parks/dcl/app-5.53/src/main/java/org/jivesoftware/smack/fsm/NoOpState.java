package org.jivesoftware.smack.fsm;

import org.jivesoftware.smack.c2s.ModularXmppClientToServerConnection;
import org.jivesoftware.smack.c2s.internal.ModularXmppClientToServerConnectionInternal;
import org.jivesoftware.smack.c2s.internal.WalkStateGraphContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class NoOpState extends State {
    protected NoOpState(ModularXmppClientToServerConnection modularXmppClientToServerConnection, StateDescriptor stateDescriptor, ModularXmppClientToServerConnectionInternal modularXmppClientToServerConnectionInternal) {
        super(stateDescriptor, modularXmppClientToServerConnectionInternal);
    }

    @Override // org.jivesoftware.smack.fsm.State
    public StateTransitionResult.Success transitionInto(WalkStateGraphContext walkStateGraphContext) {
        return StateTransitionResult.Success.EMPTY_INSTANCE;
    }
}
