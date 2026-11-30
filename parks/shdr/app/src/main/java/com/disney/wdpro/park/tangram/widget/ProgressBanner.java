package com.disney.wdpro.park.tangram.widget;

import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.progress_banner.ProgressBannerHelper;
import com.disney.wdpro.tangram_ui.progress_banner.cell.BaseProgressBannerCell;
import com.disney.wdpro.tangram_ui.progress_banner.view.ProgressBannerCellView;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0007H\u0002J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/park/tangram/widget/ProgressBanner;", "Lcom/disney/wdpro/tangram_ui/progress_banner/cell/BaseProgressBannerCell;", "<init>", "()V", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "initWrapperView", "", "wrapperView", "Lcom/disney/wdpro/tangram_ui/progress_banner/view/ProgressBannerCellView;", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "init", "initBannerData", "", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "baseDataList", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "CustomerData", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProgressBanner extends BaseProgressBannerCell {
    private FacilityDAO facilityDAO;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/tangram/widget/ProgressBanner$CustomerData;", "", "facilityId", "", "<init>", "(Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class CustomerData {

        @SerializedName("facilityId")
        private final String facilityId;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomerData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public CustomerData(String str) {
            this.facilityId = str;
        }

        public /* synthetic */ CustomerData(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public static /* synthetic */ CustomerData copy$default(CustomerData customerData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = customerData.facilityId;
            }
            return customerData.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        public final CustomerData copy(String facilityId) {
            return new CustomerData(facilityId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomerData) && Intrinsics.areEqual(this.facilityId, ((CustomerData) other).facilityId);
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public int hashCode() {
            String str = this.facilityId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "CustomerData(facilityId=" + this.facilityId + ")";
        }
    }

    private final void init() {
        if (this.facilityDAO != null) {
            return;
        }
        Object applicationContext = getTangramEngine().getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        this.facilityDAO = ((ParkLibComponentProvider) applicationContext).getParkLibComponent().getFacilityDao();
    }

    @Override // com.disney.wdpro.tangram_ui.progress_banner.cell.BaseProgressBannerCell
    public List<BannerDataBean> initBannerData(List<? extends BaseData> baseDataList) {
        Intrinsics.checkNotNullParameter(baseDataList, "baseDataList");
        List<? extends BaseData> list = baseDataList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BaseData baseData : list) {
            JsonElement customDataJsonElement = baseData.getCustomDataJsonElement();
            FacilityDAO facilityDAO = null;
            CustomerData customerData = (CustomerData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), CustomerData.class));
            if (customerData != null) {
                FacilityDAO facilityDAO2 = this.facilityDAO;
                if (facilityDAO2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityDAO");
                } else {
                    facilityDAO = facilityDAO2;
                }
                String facilityId = customerData.getFacilityId();
                if (facilityId == null) {
                    facilityId = "";
                }
                Facility facilityFindWithId = facilityDAO.findWithId(facilityId);
                if (facilityFindWithId != null) {
                    String title = baseData.getTitle();
                    if (title == null) {
                        title = facilityFindWithId.getName();
                    }
                    baseData.setTitle(title);
                    String subTitle = baseData.getSubTitle();
                    baseData.setSubTitle(subTitle != null ? subTitle : "");
                    String image = baseData.getImage();
                    if (image == null) {
                        image = facilityFindWithId.getDetailImageUrl();
                    }
                    baseData.setImage(image);
                    baseData.setBackground(facilityFindWithId.getDetailImageUrl());
                }
            }
            arrayList.add(ProgressBannerHelper.toBannerData(baseData));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.tangram_ui.progress_banner.cell.BaseProgressBannerCell, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(ProgressBannerCellView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        init();
        super.initWrapperView(wrapperView, cardData);
    }
}
