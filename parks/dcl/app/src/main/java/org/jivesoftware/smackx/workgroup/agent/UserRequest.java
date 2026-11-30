package org.jivesoftware.smackx.workgroup.agent;

/* JADX INFO: loaded from: classes7.dex */
public class UserRequest extends OfferContent {
    private static final UserRequest instance = new UserRequest();

    @Override // org.jivesoftware.smackx.workgroup.agent.OfferContent
    boolean isInvitation() {
        return false;
    }

    @Override // org.jivesoftware.smackx.workgroup.agent.OfferContent
    boolean isTransfer() {
        return false;
    }

    @Override // org.jivesoftware.smackx.workgroup.agent.OfferContent
    boolean isUserRequest() {
        return true;
    }

    public static OfferContent getInstance() {
        return instance;
    }
}
