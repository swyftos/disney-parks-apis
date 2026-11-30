package org.jivesoftware.smackx.jingle;

import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smackx.jingle.element.Jingle;

/* JADX INFO: loaded from: classes7.dex */
public interface JingleSessionHandler {
    IQ handleJingleSessionRequest(Jingle jingle);
}
