package com.disney.wdpro.secommerce.ui.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.b;
import com.disney.wdpro.support.calendar.configurations.h;
import com.disney.wdpro.support.calendar.configurations.k;
import com.google.common.collect.n1;
import h70.c;
import h70.m;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class PriceCalendarConfiguration extends DefaultCalendarConfiguration {

    public static class Builder extends DefaultCalendarConfiguration.BaseBuilder<Builder> {
        private n70.a createDisabledCategory() {
            return new n70.a.C0026a().h(c.white).k(m.CalendarDisabledDate).l(false).j(new n70.c.a().j(k.NON_SELECTABLE_CATEGORY).i()).i();
        }

        private n70.a createEnabledCategory() {
            return new n70.a.C0026a().h(c.white).k(m.CalendarDate).o(true).l(true).j(new n70.c.a().j(k.SELECTABLE_CATEGORY).i()).i();
        }

        public Builder addItemDecoration(RecyclerView.p pVar) {
            if (this.itemDecorations == null) {
                this.itemDecorations = n1.i();
            }
            this.itemDecorations.add(pVar);
            return this;
        }

        public Builder withAccessibleDateFormatResId(int i) {
            this.accessibleDateFormatId = i;
            return this;
        }

        public Builder withCalendarMonthCellViewAdapter(b bVar) {
            this.calendarMonthCellViewAdapter = bVar;
            return this;
        }

        public Builder withDateAccessibilitySuffixProvider(h hVar) {
            this.dateAccessibilitySuffixProvider = hVar;
            return this;
        }

        @Override // com.disney.wdpro.secommerce.ui.calendar.configurations.DefaultCalendarConfiguration.BaseBuilder
        public PriceCalendarConfiguration build() {
            this.disabledDateStyle = new com.disney.wdpro.support.calendar.internal.k.a().v(m.CalendarDisabledDate).z(false).u(true).r();
            n70.a aVarCreateEnabledCategory = createEnabledCategory();
            this.defaultCalendarCategory = aVarCreateEnabledCategory;
            this.calendarCategoryList.add(aVarCreateEnabledCategory);
            this.calendarCategoryList.add(createDisabledCategory());
            return new PriceCalendarConfiguration(this);
        }
    }

    private PriceCalendarConfiguration(Builder builder) {
        super(builder);
    }
}
