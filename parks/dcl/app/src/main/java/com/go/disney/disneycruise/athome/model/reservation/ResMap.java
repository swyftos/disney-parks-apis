package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import org.jivesoftware.smackx.xhtmlim.XHTMLText;

/* JADX INFO: loaded from: classes5.dex */
public class ResMap implements Serializable {

    @SerializedName(XHTMLText.HREF)
    private String href;

    public void setHref(String href) {
        this.href = href;
    }

    public String getHref() {
        return this.href;
    }
}
