package com.disney.wdpro.support.international_phone_numbers;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.base.Strings;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class UIPhone implements Serializable {
    public static final String TYPE_HOME = "NIGHT";
    public static final String TYPE_MOBILE = "MOBILE";
    private static final long serialVersionUID = 1;
    private String internationalPrefix;
    private final String number;
    private final String phoneGuid;

    @SerializedName(TtmlNode.ATTR_ID)
    private String phoneId;
    private final Boolean preferred;
    private final String type;

    public UIPhone(String phoneId, String number, String type, Boolean preferred) {
        this.phoneGuid = phoneId;
        this.number = number;
        this.type = type;
        this.preferred = preferred;
    }

    public String getId() {
        String str = this.phoneGuid;
        return str != null ? str : this.phoneId;
    }

    public String getInternationalPrefixNumber() {
        return !Strings.isNullOrEmpty(this.internationalPrefix) ? this.internationalPrefix + this.number : this.number;
    }

    public String getNumber() {
        return this.number;
    }

    public String getType() {
        return this.type;
    }

    public Boolean isPreferred() {
        return this.preferred;
    }
}
