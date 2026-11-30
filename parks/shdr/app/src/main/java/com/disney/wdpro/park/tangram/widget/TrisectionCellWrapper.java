package com.disney.wdpro.park.tangram.widget;

import android.content.Context;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.trisectionGroup.BaseTrisectionCellWrapper;
import com.disney.wdpro.tangram_ui.trisectionGroup.TrisectionCellWrapperView;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/tangram/widget/TrisectionCellWrapper;", "Lcom/disney/wdpro/tangram_ui/trisectionGroup/BaseTrisectionCellWrapper;", "<init>", "()V", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDAO", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "wrapperContext", "Landroid/content/Context;", "init", "", "wrapperView", "Lcom/disney/wdpro/tangram_ui/trisectionGroup/TrisectionCellWrapperView;", "initWrapperData", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "CustomerData", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TrisectionCellWrapper extends BaseTrisectionCellWrapper {

    @Inject
    public FacilityDAO facilityDAO;
    private Context wrapperContext;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/park/tangram/widget/TrisectionCellWrapper$CustomerData;", "", "facilityId", "", "dummyType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getDummyType", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class CustomerData {

        @SerializedName("dummyType")
        private final String dummyType;

        @SerializedName("facilityId")
        private final String facilityId;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomerData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public CustomerData(String str, String str2) {
            this.facilityId = str;
            this.dummyType = str2;
        }

        public /* synthetic */ CustomerData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }

        public static /* synthetic */ CustomerData copy$default(CustomerData customerData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = customerData.facilityId;
            }
            if ((i & 2) != 0) {
                str2 = customerData.dummyType;
            }
            return customerData.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDummyType() {
            return this.dummyType;
        }

        public final CustomerData copy(String facilityId, String dummyType) {
            return new CustomerData(facilityId, dummyType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomerData)) {
                return false;
            }
            CustomerData customerData = (CustomerData) other;
            return Intrinsics.areEqual(this.facilityId, customerData.facilityId) && Intrinsics.areEqual(this.dummyType, customerData.dummyType);
        }

        public final String getDummyType() {
            return this.dummyType;
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public int hashCode() {
            String str = this.facilityId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.dummyType;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "CustomerData(facilityId=" + this.facilityId + ", dummyType=" + this.dummyType + ")";
        }
    }

    private final void init(TrisectionCellWrapperView wrapperView) {
        Context context = wrapperView.getContext();
        this.wrapperContext = context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wrapperContext");
            context = null;
        }
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        ((ParkLibComponentProvider) applicationContext).getParkLibComponent().inject(this);
    }

    public final FacilityDAO getFacilityDAO() {
        FacilityDAO facilityDAO = this.facilityDAO;
        if (facilityDAO != null) {
            return facilityDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDAO");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.trisectionGroup.BaseTrisectionCellWrapper
    public void initWrapperData(TrisectionCellWrapperView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        init(wrapperView);
        List<BaseData> items = getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (BaseData baseData : items) {
            JsonElement customDataJsonElement = baseData.getCustomDataJsonElement();
            BaseData baseData2 = null;
            CustomerData customerData = (CustomerData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), CustomerData.class));
            if (customerData != null) {
                FacilityDAO facilityDAO = getFacilityDAO();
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
                    String image = baseData.getImage();
                    if (image == null) {
                        image = facilityFindWithId.getDetailImageUrl();
                    }
                    baseData.setImage(image);
                } else {
                    baseData = null;
                }
                baseData2 = baseData;
            }
            arrayList.add(baseData2);
        }
    }

    public final void setFacilityDAO(FacilityDAO facilityDAO) {
        Intrinsics.checkNotNullParameter(facilityDAO, "<set-?>");
        this.facilityDAO = facilityDAO;
    }
}
