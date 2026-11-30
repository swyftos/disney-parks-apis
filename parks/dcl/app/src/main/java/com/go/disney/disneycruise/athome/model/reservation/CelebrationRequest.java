package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class CelebrationRequest implements Serializable {

    @SerializedName("filed")
    private boolean filed;

    @SerializedName("modifiable")
    private boolean modifiable;

    public void setFiled(boolean filed) {
        this.filed = filed;
    }

    public boolean isFiled() {
        return this.filed;
    }

    public void setModifiable(boolean modifiable) {
        this.modifiable = modifiable;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }
}
