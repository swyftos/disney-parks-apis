package com.disney.wdpro.facility.dto;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Blockout;
import com.disney.wdpro.facility.model.BlockoutDisneyPass;
import com.disney.wdpro.facility.model.BlockoutInfo;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.common.base.k;
import com.google.common.base.u;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class BlockoutDateDocument {
    private Map<String, List<String>> blockoutDates;
    private List<BlockoutDisneyPass> disneyAnnualPasses;

    private List<Blockout> getBlockoutsForType(final x xVar, final String str) {
        ArrayList arrayListI = n1.i();
        e0.p(this.blockoutDates.get(str) == null ? n1.i() : this.blockoutDates.get(str)).y(new k<String, Blockout>() { // from class: com.disney.wdpro.facility.dto.BlockoutDateDocument.1
            public Blockout apply(String str2) {
                try {
                    return new Blockout(xVar.y().parse(str2), str);
                } catch (ParseException unused) {
                    return null;
                }
            }
        }).k(u.j()).j(arrayListI);
        return arrayListI;
    }

    public BlockoutInfo getBlockoutInfo(x xVar, String str) {
        return new BlockoutInfo(getBlockoutsForType(xVar, str), this.disneyAnnualPasses, str);
    }
}
