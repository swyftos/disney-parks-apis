package com.disney.wdpro.secommerce.mvp.models;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DscribeSection {

    @SerializedName("body")
    private p<String> body;

    @SerializedName("boldText")
    private p<String> boldText;

    @SerializedName("link")
    private p<String> link;

    @SerializedName("linkText")
    private p<String> linkText;

    @SerializedName(CBSpecialEventsConstants.TITLE)
    private p<String> title;

    public p<String> getBody() {
        return this.body;
    }

    public p<String> getBoldText() {
        return this.boldText;
    }

    public p<String> getLink() {
        return this.link;
    }

    public p<String> getLinkText() {
        return this.linkText;
    }

    public p<String> getTitle() {
        return this.title;
    }
}
