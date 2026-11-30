package com.disney.wdpro.service.model.dining.dinnershows;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DinnerShowSection implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> title = p.a();
    private p<String> header = p.a();
    private p<String> body = p.a();
    private p<String> subHeader = p.a();
    private p<String> readMore = p.a();
    private p<String> readAll = p.a();
    private p<String> columnHeading3 = p.a();
    private p<String> columnHeading2 = p.a();
    private p<String> columnHeading1 = p.a();
    private p<String> tooltip = p.a();
    private p<String> eligibility = p.a();
    private p<String> category = p.a();
    private p<String> priceAge10AndOlder = p.a();
    private p<String> priceAges3To9 = p.a();

    public String getBody() {
        return (String) this.body.h();
    }

    public String getCategory() {
        return (String) this.category.h();
    }

    public String getColumnHeading1() {
        return (String) this.columnHeading1.h();
    }

    public String getColumnHeading2() {
        return (String) this.columnHeading2.h();
    }

    public String getColumnHeading3() {
        return (String) this.columnHeading3.h();
    }

    public String getEligibility() {
        return (String) this.eligibility.h();
    }

    public String getHeader() {
        return (String) this.header.h();
    }

    public String getPriceAge10AndOlder() {
        return (String) this.priceAge10AndOlder.h();
    }

    public String getPriceAges3To9() {
        return (String) this.priceAges3To9.h();
    }

    public String getReadAll() {
        return (String) this.readAll.h();
    }

    public String getReadMore() {
        return (String) this.readMore.h();
    }

    public String getSubHeader() {
        return (String) this.subHeader.h();
    }

    public String getTitle() {
        return (String) this.title.h();
    }

    public String getTooltip() {
        return (String) this.tooltip.h();
    }
}
