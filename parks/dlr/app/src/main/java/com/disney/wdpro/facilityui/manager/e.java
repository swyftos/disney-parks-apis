package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Blockout;
import com.disney.wdpro.facility.model.BlockoutDisneyPass;
import com.disney.wdpro.facility.model.BlockoutInfo;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.concurrent.Future;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.inject.Inject;
import ro.UICalendarBlockoutFilter;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class e implements a {
    private final yn.b blockoutsRepository;
    private final LiveConfigurations liveConfigurations;

    @Inject
    public e(yn.b bVar, LiveConfigurations liveConfigurations) {
        this.blockoutsRepository = bVar;
        this.liveConfigurations = liveConfigurations;
    }

    public static /* synthetic */ boolean b(Date date, Calendar calendar, Blockout blockout) {
        return blockout.getDate().before(date) && blockout.getDate().after(calendar.getTime());
    }

    public static /* synthetic */ ParkHoursHeader.b c(BlockoutDisneyPass blockoutDisneyPass) {
        return new UICalendarBlockoutFilter(blockoutDisneyPass.getId(), blockoutDisneyPass.getDisplayName(), blockoutDisneyPass.getWebViewLink(), blockoutDisneyPass.getWebViewTitle());
    }

    private a.C0014a d(String str, int i) {
        a.C0014a c0014a = new a.C0014a();
        c0014a.setResult(f(str, i));
        return c0014a;
    }

    private List<ParkHoursHeader.b> e(BlockoutInfo blockoutInfo) {
        return com.google.common.collect.e0.p(blockoutInfo.getBlockoutDisneyPasses()).y(new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.manager.d
            public final Object apply(Object obj) {
                return e.c((BlockoutDisneyPass) obj);
            }
        }).t();
    }

    @Override // com.disney.wdpro.facilityui.manager.a
    public Future<a.C0014a> a(ParkHoursHeader.b bVar, int i) {
        return com.google.common.util.concurrent.i.e(d(bVar != null ? bVar.getFilterBlockoutType() : null, i));
    }

    public a.b f(String str, int i) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.add(5, i);
        final Date time = gregorianCalendar.getTime();
        final Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        BlockoutInfo blockoutInfoA = this.blockoutsRepository.a(str);
        return new a.b(e(blockoutInfoA), (List) blockoutInfoA.getBlockoutDates().stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return e.b(time, calendar, (Blockout) obj);
            }
        }).map(new Function() { // from class: com.disney.wdpro.facilityui.manager.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Blockout) obj).getDate();
            }
        }).collect(Collectors.toList()), blockoutInfoA.getType());
    }
}
