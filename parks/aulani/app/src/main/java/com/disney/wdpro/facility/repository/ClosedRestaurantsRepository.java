package com.disney.wdpro.facility.repository;

import com.disney.wdpro.facility.model.ClosedRestaurantEntry;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ClosedRestaurantsRepository {
    List<ClosedRestaurantEntry> getClosedEntriesForRestaurant(String str);
}
