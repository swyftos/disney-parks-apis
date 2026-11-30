package qt;

import au.UICalendarBlockoutFilter;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class e implements a {
    private final js.b blockoutsRepository;
    private final LiveConfigurations liveConfigurations;

    @Inject
    public e(js.b bVar, LiveConfigurations liveConfigurations) {
        this.blockoutsRepository = bVar;
        this.liveConfigurations = liveConfigurations;
    }

    public static /* synthetic */ boolean b(Date date, Calendar calendar, Blockout blockout) {
        return blockout.getDate().before(date) && blockout.getDate().after(calendar.getTime());
    }

    public static /* synthetic */ ParkHoursHeader.b c(BlockoutDisneyPass blockoutDisneyPass) {
        return new UICalendarBlockoutFilter(blockoutDisneyPass.getId(), blockoutDisneyPass.getDisplayName(), blockoutDisneyPass.getWebViewLink(), blockoutDisneyPass.getWebViewTitle());
    }

    private a.C0119a d(String str, int i) {
        a.C0119a c0119a = new a.C0119a();
        c0119a.setResult(f(str, i));
        return c0119a;
    }

    private List<ParkHoursHeader.b> e(BlockoutInfo blockoutInfo) {
        return com.google.common.collect.x.m(blockoutInfo.getBlockoutDisneyPasses()).r(new com.google.common.base.h() { // from class: qt.d
            public final Object apply(Object obj) {
                return e.c((BlockoutDisneyPass) obj);
            }
        }).o();
    }

    @Override // qt.a
    public Future<a.C0119a> a(ParkHoursHeader.b bVar, int i) {
        return com.google.common.util.concurrent.i.d(d(bVar != null ? bVar.getFilterBlockoutType() : null, i));
    }

    public a.b f(String str, int i) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.add(5, i);
        final Date time = gregorianCalendar.getTime();
        final Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        BlockoutInfo blockoutInfoA = this.blockoutsRepository.a(str);
        return new a.b(e(blockoutInfoA), (List) blockoutInfoA.getBlockoutDates().stream().filter(new Predicate() { // from class: qt.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return e.b(time, calendar, (Blockout) obj);
            }
        }).map(new Function() { // from class: qt.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Blockout) obj).getDate();
            }
        }).collect(Collectors.toList()), blockoutInfoA.getType());
    }
}
