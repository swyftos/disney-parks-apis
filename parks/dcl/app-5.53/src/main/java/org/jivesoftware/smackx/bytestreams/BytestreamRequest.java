package org.jivesoftware.smackx.bytestreams;

import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smackx.bytestreams.socks5.Socks5Exception;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface BytestreamRequest {
    BytestreamSession accept() throws SmackException.NotConnectedException, InterruptedException, Socks5Exception.NoSocks5StreamHostsProvided, Socks5Exception.CouldNotConnectToAnyProvidedSocks5Host, XMPPException.XMPPErrorException;

    Jid getFrom();

    String getSessionID();

    void reject() throws SmackException.NotConnectedException, InterruptedException;
}
