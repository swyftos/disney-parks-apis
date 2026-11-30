package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.service.model.CastAsGuest;
import com.google.common.base.s;
import java.io.Serializable;

/* JADX INFO: loaded from: classes32.dex */
public class a implements Serializable {
    private static final String CATEGORY_MEP = "MEP";
    private static final long serialVersionUID = 3095459480435398104L;
    private CastAsGuest castAsGuest;

    public a(CastAsGuest castAsGuest) {
        s.t(castAsGuest, "CastAsGuestBo cannot be null");
        this.castAsGuest = castAsGuest;
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        int size = this.castAsGuest.getCastGuestPasses().size() + 2;
        sb.append(CATEGORY_MEP);
        sb.append(";:::");
        sb.append(this.castAsGuest.getAtsCode());
        sb.append(";");
        sb.append(size);
        sb.append(";");
        sb.append("0.00");
        sb.append(";");
        sb.append("event90=");
        sb.append(size);
        return sb.toString();
    }

    public CastAsGuest b() {
        return this.castAsGuest;
    }
}
