package com.disney.wdpro.service.dto;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ProfileDTO {
    private int age;
    private String avatarId;
    private String id;
    private String swid;
    private String type;
    private p<NameDTO> name = p.a();

    @SerializedName("serialNumber")
    private p<String> mepSerialNumber = p.a();

    public static class NameDTO {
        private p<String> firstName = p.a();
        private p<String> lastName = p.a();

        public p<String> getFirstName() {
            return this.firstName;
        }

        public p<String> getLastName() {
            return this.lastName;
        }
    }

    public int getAge() {
        return this.age;
    }

    public String getAvatarId() {
        return this.avatarId;
    }

    public String getId() {
        return this.id;
    }

    public p<String> getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    public p<NameDTO> getName() {
        return this.name;
    }

    public String getSwid() {
        return this.swid;
    }

    public String getType() {
        return this.type;
    }
}
