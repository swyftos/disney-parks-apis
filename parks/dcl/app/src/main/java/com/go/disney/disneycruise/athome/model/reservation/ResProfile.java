package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.model.myplans.Avatar;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ResProfile implements Serializable {

    @SerializedName("avatar")
    private Avatar avatar;

    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private Name name;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public Name getName() {
        Name name = this.name;
        return name == null ? new Name("", "") : name;
    }

    public Avatar getAvatar() {
        Avatar avatar = this.avatar;
        return avatar != null ? avatar : new Avatar();
    }

    public void setAvatar(Avatar avatar) {
        this.avatar = avatar;
    }
}
