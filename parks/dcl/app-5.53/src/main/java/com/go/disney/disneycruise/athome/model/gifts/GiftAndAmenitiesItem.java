package com.go.disney.disneycruise.athome.model.gifts;

import com.go.disney.disneycruise.athome.model.SingleCardItem;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.widget.CarouselPage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GiftAndAmenitiesItem {
    private static final String BASE_IMAGE_URL = "https://cdn1.parksmedia.wdprapps.disney.com/dam/disney-cruise-line/gifts-and-amenities/%s";
    private static final String FAMILY_NAUTICAL_BACKPACK = "color-n-cruise-backpack-04-16x9.jpg";
    private static final String FAMILY_NAUTICAL_BACKPACK_ACCESSIBILITY = "Family nautical backpack";
    private static final String LUXUTY_ROMANCE_PACKAGE = "romance-for-two-16x9.jpg";
    private static final String LUXUTY_ROMANCE_PACKAGE_ACCESSIBILITY = "Luxury at sea for two romance package";
    private static final String MY_CRUISE_PHOTOGRAPHS = "cruise-photographs-16x9.jpg";
    private static final String MY_CRUISE_PHOTOGRAPHS_ACCESSIBILITY = "My cruise photos";
    private static final String NAUTICAL_STATEROOM_DECOR = "family-nautical-package-00_16x9.jpg";
    private static final String NAUTICAL_STATEROOM_DECOR_ACCESSIBILITY = "Nautical stateroom decor";
    public static final String SHOP_URL = "gifts-and-amenities/link-reservation?origin=app&CMP=ILC-DCLApp-GiftsAndAmenities";
    private List<CarouselPage> carouselPages;
    private SingleCardItem singleCardItem;
    private boolean isRunning = false;
    private boolean isOnboardGiftFeatureEnabled = true;

    public GiftAndAmenitiesItem() {
        setCarouselPages();
    }

    public boolean isRunning() {
        return this.isRunning;
    }

    public void setRunning(boolean running) {
        this.isRunning = running;
    }

    public boolean isOnboardGiftFeatureEnabled() {
        return this.isOnboardGiftFeatureEnabled;
    }

    public void setOnboardGiftFeatureEnabled(boolean onboardGiftFeatureEnabled) {
        this.isOnboardGiftFeatureEnabled = onboardGiftFeatureEnabled;
    }

    public List<CarouselPage> getCarouselPages() {
        if (this.carouselPages == null) {
            setCarouselPages();
        }
        return this.carouselPages;
    }

    public SingleCardItem getSingleCardItem() {
        return this.singleCardItem;
    }

    public void setSingleCardItem(SingleCardItem singleCardItem) {
        singleCardItem.setCarouselList(getCarouselPages());
        this.singleCardItem = singleCardItem;
    }

    private void setCarouselPages() {
        ArrayList arrayList = new ArrayList();
        this.carouselPages = arrayList;
        arrayList.add(new CarouselPage("1", String.format(BASE_IMAGE_URL, NAUTICAL_STATEROOM_DECOR), NAUTICAL_STATEROOM_DECOR_ACCESSIBILITY, Constants.IMAGE_DURATION));
        this.carouselPages.add(new CarouselPage("1", String.format(BASE_IMAGE_URL, FAMILY_NAUTICAL_BACKPACK), FAMILY_NAUTICAL_BACKPACK_ACCESSIBILITY, Constants.IMAGE_DURATION));
        this.carouselPages.add(new CarouselPage("1", String.format(BASE_IMAGE_URL, LUXUTY_ROMANCE_PACKAGE), LUXUTY_ROMANCE_PACKAGE_ACCESSIBILITY, Constants.IMAGE_DURATION));
        this.carouselPages.add(new CarouselPage("1", String.format(BASE_IMAGE_URL, MY_CRUISE_PHOTOGRAPHS), MY_CRUISE_PHOTOGRAPHS_ACCESSIBILITY, Constants.IMAGE_DURATION));
    }
}
