package com.disney.wdpro.facility.dto;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.model.Blockout;
import com.disney.wdpro.facility.model.BlockoutDisneyPass;
import com.disney.wdpro.facility.model.BlockoutInfo;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.common.base.Function;
import com.google.common.base.Predicates;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Lists;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class BlockoutDateDocument {
    private Map<String, List<String>> blockoutDates;
    private List<BlockoutDisneyPass> disneyAnnualPasses;

    private List<Blockout> getBlockoutsForType(final Time time, final String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        FluentIterable.from(this.blockoutDates.get(str) == null ? Lists.newArrayList() : this.blockoutDates.get(str)).transform(new Function<String, Blockout>() { // from class: com.disney.wdpro.facility.dto.BlockoutDateDocument.1
            public Blockout apply(String str2) {
                try {
                    return new Blockout(time.getServiceDateFormatter().parse(str2), str);
                } catch (ParseException e) {
                    DLog.e(e, "Unable to parse the document date", new Object[0]);
                    return null;
                }
            }
        }).filter(Predicates.notNull()).copyInto(arrayListNewArrayList);
        return arrayListNewArrayList;
    }

    public BlockoutInfo getBlockoutInfo(Time time, String str) {
        return new BlockoutInfo(getBlockoutsForType(time, str), this.disneyAnnualPasses, str);
    }
}
