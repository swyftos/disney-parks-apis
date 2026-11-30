package com.disney.wdpro.service.model.itinerary;

import com.disney.wdpro.service.dto.ItineraryDTO;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class Allergy implements Serializable {
    private static final long serialVersionUID = 1;
    private final String code;

    public static class Builder {
        private String code;

        public Builder(ItineraryDTO.AllergyDTO allergyDTO) {
            if (allergyDTO.getCode().d()) {
                this.code = (String) allergyDTO.getCode().c();
            }
        }

        public Allergy build() {
            return new Allergy(this);
        }

        public Builder code(String str) {
            this.code = str;
            return this;
        }
    }

    public String getCode() {
        return this.code;
    }

    private Allergy(Builder builder) {
        this.code = builder.code;
    }
}
