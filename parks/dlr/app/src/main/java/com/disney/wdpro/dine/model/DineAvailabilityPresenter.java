package com.disney.wdpro.dine.model;

import android.content.Context;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.TimeFormatUtility;
import com.disney.wdpro.service.business.dining.DineAvailabilityOffer;
import com.disney.wdpro.service.dto.LinkDTO;
import com.google.common.collect.n1;
import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class DineAvailabilityPresenter implements Serializable {
    public static final String DINING_PRODUCT = "diningProduct";
    public static final String REASON_NO_AVAILABILITY = "NO_AVAILABILITY";
    public static final String REASON_NO_SCHEDULE_FOR_DATE_TIME = "NO_SCHEDULE_FOR_DATE_TIME";
    public static final String REASON_PARTY_SIZE_TOO_LARGE = "PARTY_SIZE_TOO_LARGE";
    public static final String SELF = "self";
    private DineAvailabilityOffer.ExistingDiningReservation.AddOns currentReservationAddOns;
    private final List<Offer> mOffers;
    private List<DineAvailabilityOffer.Restaurant.ReasonUnavailable> reasonsUnavailable;

    public class Offer implements Serializable {
        private final String mLink;
        private final String mMealPeriod;
        private final Date mTime;
        private final List<String> unavailableAddOnIds;

        public Offer(Date date, String str, String str2, List<String> list) {
            this.mTime = date;
            this.mLink = str;
            this.mMealPeriod = str2;
            this.unavailableAddOnIds = list;
        }

        public String getLink() {
            return this.mLink;
        }

        public String getMealPeriod() {
            return this.mMealPeriod;
        }

        public Date getTime() {
            return this.mTime;
        }

        public String getTimeToShow(Context context, x xVar) {
            return TimeFormatUtility.getShortTimeFormatterBasedOnSystemSettings(context, xVar).format(this.mTime);
        }

        @Nullable
        public List<String> getUnavailableAddOnIds() {
            return this.unavailableAddOnIds;
        }
    }

    public DineAvailabilityPresenter(DineAvailabilityOffer dineAvailabilityOffer, x xVar) {
        DineAvailabilityPresenter dineAvailabilityPresenter;
        DineAvailabilityPresenter dineAvailabilityPresenter2;
        TreeMap restaurants = dineAvailabilityOffer.getRestaurants();
        this.mOffers = n1.i();
        if (d.b(restaurants) || restaurants.firstEntry() == null || restaurants.firstEntry().getValue() == null) {
            return;
        }
        DineAvailabilityOffer.Restaurant restaurant = (DineAvailabilityOffer.Restaurant) restaurants.firstEntry().getValue();
        if (!d.a(restaurant.getReasonsUnavailable())) {
            this.reasonsUnavailable = restaurant.getReasonsUnavailable();
        }
        if (d.a(restaurant.getOffers())) {
            dineAvailabilityPresenter = this;
        } else {
            for (DineAvailabilityOffer.Restaurant.Offer offer : restaurant.getOffers()) {
                Date date = TimeFormatUtility.parse(xVar.m(), offer.getServiceDatetime());
                if (offer.getLinks().get(SELF) == null || offer.getLinks().get(DINING_PRODUCT) == null) {
                    dineAvailabilityPresenter2 = this;
                } else {
                    String href = ((LinkDTO) offer.getLinks().get(DINING_PRODUCT)).getHref();
                    dineAvailabilityPresenter2 = this;
                    dineAvailabilityPresenter2.mOffers.add(dineAvailabilityPresenter2.new Offer(date, ((LinkDTO) offer.getLinks().get(SELF)).getHref(), (href == null || !href.contains(StringUtils.SLASH_SYMBOL)) ? null : href.substring(href.lastIndexOf(StringUtils.SLASH_SYMBOL) + 1), offer.getUnavailableAddOns()));
                }
                this = dineAvailabilityPresenter2;
            }
            dineAvailabilityPresenter = this;
            Collections.sort(dineAvailabilityPresenter.mOffers, new Comparator() { // from class: com.disney.wdpro.dine.model.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((DineAvailabilityPresenter.Offer) obj).getTime().compareTo(((DineAvailabilityPresenter.Offer) obj2).getTime());
                }
            });
        }
        DineAvailabilityOffer.ExistingDiningReservation existingDiningReservation = dineAvailabilityOffer.getExistingDiningReservation();
        if (existingDiningReservation != null) {
            dineAvailabilityPresenter.currentReservationAddOns = existingDiningReservation.getAddOns();
        }
    }

    @Nullable
    public DineAvailabilityOffer.ExistingDiningReservation.AddOns getCurrentReservationAddOns() {
        return this.currentReservationAddOns;
    }

    @Nullable
    public List<Offer> getOffers() {
        return this.mOffers;
    }

    @Nullable
    public List<DineAvailabilityOffer.Restaurant.ReasonUnavailable> getReasonsUnavailable() {
        return this.reasonsUnavailable;
    }
}
