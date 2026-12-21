package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningRotationDateHeader implements RecyclerViewType, Serializable {
    private String date;
    private String dateContentDescription;
    private String day;

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDay() {
        return this.day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getDateContentDescription() {
        return this.dateContentDescription;
    }

    public void setDateContentDescription(String dateContentDescription) {
        this.dateContentDescription = dateContentDescription;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.DINING_DATE_HEADER.ordinal();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DiningRotationDateHeader)) {
            return false;
        }
        DiningRotationDateHeader diningRotationDateHeader = (DiningRotationDateHeader) o;
        return Objects.equals(getDate(), diningRotationDateHeader.getDate()) && Objects.equals(getDay(), diningRotationDateHeader.getDay()) && Objects.equals(getDateContentDescription(), diningRotationDateHeader.getDateContentDescription());
    }

    public int hashCode() {
        return Objects.hash(getDate(), getDay(), getDateContentDescription());
    }
}
