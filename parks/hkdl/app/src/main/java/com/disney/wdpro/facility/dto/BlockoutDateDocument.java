package com.disney.wdpro.facility.dto;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Blockout;
import com.disney.wdpro.facility.model.BlockoutDisneyPass;
import com.disney.wdpro.facility.model.BlockoutInfo;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.common.base.h;
import com.google.common.base.r;
import com.google.common.collect.u0;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class BlockoutDateDocument {
    private Map<String, List<String>> blockoutDates;
    private List<BlockoutDisneyPass> disneyAnnualPasses;

    private List<Blockout> getBlockoutsForType(final x xVar, final String str) {
        ArrayList arrayListH = u0.h();
        com.google.common.collect.x.m(this.blockoutDates.get(str) == null ? u0.h() : this.blockoutDates.get(str)).r(new h<String, Blockout>() { // from class: com.disney.wdpro.facility.dto.BlockoutDateDocument.1
            public Blockout apply(String str2) {
                try {
                    return new Blockout(xVar.q().parse(str2), str);
                } catch (ParseException unused) {
                    return null;
                }
            }
        }).i(r.h()).h(arrayListH);
        return arrayListH;
    }

    public BlockoutInfo getBlockoutInfo(x xVar, String str) {
        return new BlockoutInfo(getBlockoutsForType(xVar, str), this.disneyAnnualPasses, str);
    }
}
