package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class ArrivalWindowsViewRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private final List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBrickModelList;
    private String defaultError;
    private String defaultErrorAccessibility;
    private final Long errorType;
    private String noWindowsAvailableError;
    private String noWindowsAvailableErrorAccessibility;
    private String selectArrivalWindow;
    private MobileOrderArrivalWindowTimeBrickModel selectedTimeBrick;

    private ArrivalWindowsViewRecyclerModel(List<MobileOrderArrivalWindowTimeBrickModel> list, long j, String str, String str2, String str3, String str4, String str5) {
        this.arrivalWindowTimeBrickModelList = list;
        this.errorType = Long.valueOf(j);
        this.noWindowsAvailableError = str;
        this.defaultError = str2;
        this.noWindowsAvailableErrorAccessibility = str3;
        this.selectArrivalWindow = str4;
        this.defaultErrorAccessibility = str5;
    }

    public List<MobileOrderArrivalWindowTimeBrickModel> getArrivalWindowTimeBrickModelList() {
        return this.arrivalWindowTimeBrickModelList;
    }

    public String getDefaultError() {
        return this.defaultError;
    }

    public String getDefaultErrorAccessibility() {
        return this.defaultErrorAccessibility;
    }

    public long getErrorType() {
        return this.errorType.longValue();
    }

    public String getNoWindowsAvailableError() {
        return this.noWindowsAvailableError;
    }

    public String getNoWindowsAvailableErrorAccessibility() {
        return this.noWindowsAvailableErrorAccessibility;
    }

    public String getSelectArrivalWindow() {
        return this.selectArrivalWindow;
    }

    public MobileOrderArrivalWindowTimeBrickModel getSelectedTimeBrick() {
        return this.selectedTimeBrick;
    }

    public int getViewType() {
        return OPPAdapterConstants.MENU_ARRIVAL_WINDOWS_VIEW_TYPE;
    }

    public boolean hasSelectedArrivalWindowTimeBrick() {
        return this.selectedTimeBrick != null;
    }

    public void setSelectedTimeBrick(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        this.selectedTimeBrick = mobileOrderArrivalWindowTimeBrickModel;
    }

    public ArrivalWindowsViewRecyclerModel(List<MobileOrderArrivalWindowTimeBrickModel> list, String str, String str2, String str3, String str4, String str5) {
        this(list == null ? new ArrayList<>(0) : list, 0L, str, str2, str3, str4, str5);
    }

    public ArrivalWindowsViewRecyclerModel(long j, String str, String str2, String str3, String str4, String str5) {
        this(new ArrayList(0), j, str, str2, str3, str4, str5);
    }
}
