package com.disney.wdpro.service.model.resort;

import com.disney.wdpro.service.dto.AccommodationDTO;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DiningPlan implements Serializable {
    private static final long serialVersionUID = 894536431481023036L;
    private final String name;

    public static class Builder {
        private String name;

        public Builder(AccommodationDTO.DiningPlanDTO diningPlanDTO) {
            if (diningPlanDTO == null || !diningPlanDTO.getName().d()) {
                return;
            }
            this.name = (String) diningPlanDTO.getName().c();
        }

        public DiningPlan build() {
            return new DiningPlan(this);
        }
    }

    public String getName() {
        return this.name;
    }

    private DiningPlan(Builder builder) {
        this.name = builder.name;
    }
}
