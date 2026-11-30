package org.jivesoftware.smackx.workgroup.agent;

/* JADX INFO: loaded from: classes7.dex */
public interface OfferListener {
    void offerReceived(Offer offer);

    void offerRevoked(RevokedOffer revokedOffer);
}
