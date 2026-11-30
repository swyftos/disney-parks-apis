package com.disney.wdpro.service.model.genie_plus;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.utils.ItineraryItemUtils;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class GeniePlusValidity implements Serializable {
    private static final long serialVersionUID = 4397895841482503675L;
    private final Date endDate;
    private final Date startDate;

    public static class Builder {
        private Date endDate;
        private Date startDate;

        public Builder(x xVar, ItineraryDTO.ValidityDTO validityDTO) {
            try {
                if (validityDTO.getStartDateTime().d()) {
                    this.startDate = xVar.b(ItineraryItemUtils.DATE_PATTERN_GENIE_VALIDITY).parse((String) validityDTO.getStartDateTime().c());
                }
                if (validityDTO.getEndDateTime().d()) {
                    this.endDate = xVar.b(ItineraryItemUtils.DATE_PATTERN_GENIE_VALIDITY).parse((String) validityDTO.getEndDateTime().c());
                }
            } catch (ParseException e) {
                this.startDate = null;
                this.endDate = null;
                e.getMessage();
            }
        }

        public GeniePlusValidity build() {
            return new GeniePlusValidity(this);
        }

        public Builder endDate(Date date) {
            this.endDate = date;
            return this;
        }

        public Builder startDate(Date date) {
            this.startDate = date;
            return this;
        }
    }

    protected GeniePlusValidity(Builder builder) {
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
    }

    public Date getEndDate() {
        return this.endDate;
    }

    public Date getStartDate() {
        return this.startDate;
    }
}
