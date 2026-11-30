package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Blockout;
import com.disney.wdpro.facility.model.BlockoutDisneyPass;
import com.disney.wdpro.facility.model.BlockoutInfo;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import gp.UICalendarBlockoutFilter;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.concurrent.Future;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class e implements a {
    private final oo.b blockoutsRepository;
    private final LiveConfigurations liveConfigurations;

    @Inject
    public e(oo.b bVar, LiveConfigurations liveConfigurations) {
        this.blockoutsRepository = bVar;
        this.liveConfigurations = liveConfigurations;
    }

    public static /* synthetic */ boolean b(Date date, Calendar calendar, Blockout blockout) {
        return blockout.getDate().before(date) && blockout.getDate().after(calendar.getTime());
    }

    public static /* synthetic */ ParkHoursHeader.b c(BlockoutDisneyPass blockoutDisneyPass) {
        return new UICalendarBlockoutFilter(blockoutDisneyPass.getId(), blockoutDisneyPass.getDisplayName(), blockoutDisneyPass.getWebViewLink(), blockoutDisneyPass.getWebViewTitle());
    }

    private a.C0019a d(String str, int i) {
        a.C0019a c0019a = new a.C0019a();
        c0019a.setResult(f(str, i));
        return c0019a;
    }

    private List<ParkHoursHeader.b> e(BlockoutInfo blockoutInfo) {
        return com.google.common.collect.g0.q(blockoutInfo.getBlockoutDisneyPasses()).y(new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.manager.d
            public final Object apply(Object obj) {
                return e.c((BlockoutDisneyPass) obj);
            }
        }).u();
    }

    @Override // com.disney.wdpro.facilityui.manager.a
    public Future<a.C0019a> a(ParkHoursHeader.b bVar, int i) {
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
