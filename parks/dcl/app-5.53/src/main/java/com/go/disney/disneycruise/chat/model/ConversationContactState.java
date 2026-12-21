package com.go.disney.disneycruise.chat.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ConversationContactState {
    private boolean contactBlocked;
    private String conversationType;
    private boolean joinedGroup;
    private String status;

    public boolean isJoinedGroup() {
        return this.joinedGroup;
    }

    public void setJoinedGroup(boolean joinedGroup) {
        this.joinedGroup = joinedGroup;
    }

    public boolean isContactBlocked() {
        return this.contactBlocked;
    }

    public void setContactBlocked(boolean contactBlocked) {
        this.contactBlocked = contactBlocked;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getConversationType() {
        return this.conversationType;
    }

    public void setConversationType(String conversationType) {
        this.conversationType = conversationType;
    }
}
