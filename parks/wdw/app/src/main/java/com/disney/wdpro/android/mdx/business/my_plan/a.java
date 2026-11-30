package com.disney.wdpro.android.mdx.business.my_plan;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import java.io.IOException;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public interface a extends CacheContextModifier<a> {
    @CacheEvict(regions = {"ticketsAndPasses_reservations"})
    boolean f(String str, Date date, Date date2, List<String> list, String str2, String str3, String str4, String str5) throws IOException;

    @CacheEvict(regions = {"ticketsAndPasses_reservations", "MyPlans"})
    boolean i(String str, Date date, Date date2, List<String> list, String str2, String str3) throws IOException;

    @CacheEvict(regions = {"ticketsAndPasses_reservations"})
    boolean m(String str) throws IOException;

    @CacheEvict(regions = {"ticketsAndPasses_reservations", "MyPlans"})
    boolean removeItineraryItem(String str) throws IOException;
}
