package com.disney.wdpro.secommerce.ui.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.b;
import com.disney.wdpro.support.calendar.configurations.f;
import com.disney.wdpro.support.calendar.internal.k;
import com.google.common.collect.q1;
import h80.c;
import h80.m;

/* JADX INFO: loaded from: classes27.dex */
public final class PriceCalendarConfiguration extends DefaultCalendarConfiguration {

    public static class Builder extends DefaultCalendarConfiguration.BaseBuilder<Builder> {
        private n80.a createDisabledCategory() {
            return new n80.a.a().h(c.white).k(m.CalendarDisabledDate).l(false).j(new n80.c.a().h("NON_SELECTABLE_CATEGORY").g()).i();
        }

        private n80.a createEnabledCategory() {
            return new n80.a.a().h(c.white).k(m.CalendarDate).o(true).l(true).j(new n80.c.a().h("SELECTABLE_CATEGORY").g()).i();
        }

        public Builder addItemDecoration(RecyclerView.p pVar) {
            if (this.itemDecorations == null) {
                this.itemDecorations = q1.i();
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

        public Builder withDateAccessibilitySuffixProvider(f fVar) {
            this.dateAccessibilitySuffixProvider = fVar;
            return this;
        }

        @Override // com.disney.wdpro.secommerce.ui.calendar.configurations.DefaultCalendarConfiguration.BaseBuilder
        public PriceCalendarConfiguration build() {
            this.disabledDateStyle = new k.a().v(m.CalendarDisabledDate).z(false).u(true).r();
            n80.a aVarCreateEnabledCategory = createEnabledCategory();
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
