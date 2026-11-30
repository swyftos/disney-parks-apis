package com.disney.wdpro.base_sales_ui_lib.utils;

import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.service.model.PersonName;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes34.dex */
public class StringNameBuilder {
    private boolean needFirstName;
    private boolean needLastName;
    private boolean needMiddleName;
    private boolean needSuffix;
    private boolean needTitle;
    private final PersonName personName;
    private boolean prependSpace = false;
    private StringBuilder nameBuilder = new StringBuilder();

    public StringNameBuilder(PersonName personName) {
        this.personName = (PersonName) s.t(personName, "personName == null");
    }

    private void addSpaceAndNameToBuilder(p<String> pVar) {
        if (!pVar.d() || y.b(pVar.c())) {
            return;
        }
        if (this.prependSpace) {
            this.nameBuilder.append(TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE);
        }
        this.prependSpace = true;
        this.nameBuilder.append(pVar.c());
    }

    public String buildStringName() {
        if (this.needTitle) {
            addSpaceAndNameToBuilder(this.personName.getTitle());
        }
        if (this.needFirstName) {
            addSpaceAndNameToBuilder(this.personName.getFirstName());
        }
        if (this.needMiddleName) {
            addSpaceAndNameToBuilder(this.personName.getMiddleName());
        }
        if (this.needLastName) {
            addSpaceAndNameToBuilder(this.personName.getLastName());
        }
        if (this.needSuffix) {
            addSpaceAndNameToBuilder(this.personName.getSuffix());
        }
        return this.nameBuilder.toString();
    }

    public StringNameBuilder needFirstName() {
        this.needFirstName = true;
        return this;
    }

    public StringNameBuilder needLastName() {
        this.needLastName = true;
        return this;
    }

    public StringNameBuilder needMiddleName() {
        this.needMiddleName = true;
        return this;
    }

    public StringNameBuilder needSuffix() {
        this.needSuffix = true;
        return this;
    }

    public StringNameBuilder needTitle() {
        this.needTitle = true;
        return this;
    }
}
