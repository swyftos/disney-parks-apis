package com.disney.wdpro.service.dto;

import com.disney.wdpro.service.model.fnf.AccessClassificationType;
import com.disney.wdpro.service.model.fnf.GroupClassificationType;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class FriendDTO {
    private AccessClassificationType accessClassificationCode;
    private GroupClassificationType groupClassificationCode;
    private String profileId;
    private String relationshipClassification;
    private String[] shareClassificationCode;

    public AccessClassificationType getAccessClassificationCode() {
        return this.accessClassificationCode;
    }

    public GroupClassificationType getGroupClassificationCode() {
        return this.groupClassificationCode;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public String getRelationshipClassification() {
        return this.relationshipClassification;
    }

    public String[] getShareClassificationCode() {
        return this.shareClassificationCode;
    }
}
