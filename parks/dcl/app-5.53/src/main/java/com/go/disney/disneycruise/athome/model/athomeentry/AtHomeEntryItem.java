package com.go.disney.disneycruise.athome.model.athomeentry;

import com.go.disney.disneycruise.athome.model.SingleCardItem;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.widget.CarouselPage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class AtHomeEntryItem {
    public static final String GROUP_DINNER = "lifestyle/0403ZT_1411AS_jrod_1-16x9.jpg";
    private static final String GROUP_DINNER_ACCESSIBILITY = "Group of people enjoying dinner";
    public static final String IMAGE_URL = "https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-global-assets/disney-cruise-line/";
    public static final String MICKEY_BOY = "youth-clubs/oceaneer-club/1214ZR_01617CM_1-16x9.jpg";
    private static final String MICKEY_BOY_ACCESSIBILITY = "Mickey and Boy";
    public static final String PARENT_CHILD = "lifestyle/1216ZR_06839CM-16x9.jpg";
    private static final String PARENT_CHILD_ACCESSIBILITY = "Parent carrying child in front of cruise";
    private List<CarouselPage> carouselPages;
    private boolean isEnabled = false;
    private SingleCardItem singleCardItem;

    public AtHomeEntryItem() {
        setCarouselPages();
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public void setIsEnabled(boolean enabled) {
        this.isEnabled = enabled;
    }

    public SingleCardItem getSingleCardItem() {
        return this.singleCardItem;
    }

    public List<CarouselPage> getCarouselPages() {
        if (this.carouselPages == null) {
            setCarouselPages();
        }
        return this.carouselPages;
    }

    public void setSingleCardItem(SingleCardItem singleCardItem) {
        singleCardItem.setCarouselList(getCarouselPages());
        this.singleCardItem = singleCardItem;
    }

    private void setCarouselPages() {
        ArrayList arrayList = new ArrayList();
        this.carouselPages = arrayList;
        arrayList.add(new CarouselPage("1", "https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-global-assets/disney-cruise-line/youth-clubs/oceaneer-club/1214ZR_01617CM_1-16x9.jpg", MICKEY_BOY_ACCESSIBILITY, Constants.IMAGE_DURATION));
        this.carouselPages.add(new CarouselPage("1", "https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-global-assets/disney-cruise-line/lifestyle/0403ZT_1411AS_jrod_1-16x9.jpg", GROUP_DINNER_ACCESSIBILITY, Constants.IMAGE_DURATION));
        this.carouselPages.add(new CarouselPage("1", "https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-global-assets/disney-cruise-line/lifestyle/1216ZR_06839CM-16x9.jpg", PARENT_CHILD_ACCESSIBILITY, Constants.IMAGE_DURATION));
    }
}
