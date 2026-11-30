package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditRequestsViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditRequestsFragment;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0012J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0012J5\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u001c\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u001d\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u001e\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u001f\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010 \u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditRequestsModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "analyticsUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;)V", "getRequestViewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditRequestsViewModel;", "roomCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "checkInData", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "olciStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "getRequestsList", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "saveSelectedRequests", "", "activity", "Landroid/app/Activity;", "firstRequest", "secondRequest", "roomReadyOverLocation", "", "(Landroid/app/Activity;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;Ljava/lang/Boolean;)V", "getFirstRequestSelected", "getSecondRequestSelected", "trackStateRoomLocationRequestsScreen", "trackRoomLocationRequestsBackButton", "trackRoomLocationRequestsDismissButton", "trackRoomLocationRequestsContinueButton", "trackRoomLocationRequestsPrioritizeButton", "trackRoomLocationRequestsListButton", "hasSelectedEntry", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditRequestsModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditRequestsModel.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/model/EditRequestsModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1869#2,2:130\n1869#2,2:132\n*S KotlinDebug\n*F\n+ 1 EditRequestsModel.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/model/EditRequestsModel\n*L\n42#1:130,2\n46#1:132,2\n*E\n"})
public class EditRequestsModel extends OlciModel {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public EditRequestsModel(@NotNull OlciAnalyticsUtils olciAnalyticsUtils) {
        super(olciAnalyticsUtils);
        Intrinsics.checkNotNullParameter(olciAnalyticsUtils, "analyticsUtils");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    private com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditRequestsViewModel getRequestViewModel(com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails r19, com.disney.wdpro.eservices_ui.olci.domain.CheckInData r20, com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditRequestsViewModel r2 = new com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditRequestsViewModel
            java.util.List r3 = r18.getRequestsList(r19)
            r4 = r2
            java.lang.String r2 = r0.getFirstRequest(r1)
            r5 = r3
            java.lang.String r3 = r0.getSecondRequest(r1)
            boolean r0 = r0.isRoomReadyOverLocation(r1)
            if (r21 == 0) goto L20
            com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestSection r1 = r21.getRoomRequestSection()
            if (r1 != 0) goto L32
        L20:
            com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestSection r6 = new com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestSection
            r15 = 255(0xff, float:3.57E-43)
            r16 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1 = r6
        L32:
            if (r21 == 0) goto L46
            com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent r6 = r21.getCommonContent()
            if (r6 != 0) goto L3b
            goto L46
        L3b:
            r17 = r4
            r4 = r0
            r0 = r17
            r17 = r5
            r5 = r1
            r1 = r17
            goto L59
        L46:
            com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent r7 = new com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent
            r12 = 15
            r13 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r6 = r4
            r4 = r0
            r0 = r6
            r6 = r5
            r5 = r1
            r1 = r6
            r6 = r7
        L59:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.eservices_ui.olci.mvp.model.EditRequestsModel.getRequestViewModel(com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails, com.disney.wdpro.eservices_ui.olci.domain.CheckInData, com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent):com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditRequestsViewModel");
    }

    private List<AccommodationProfile> getRequestsList(RoomCheckInDetails roomCheckInDetails) {
        HashMap map = new HashMap();
        List<AccommodationProfile> accommodationProfiles = getAccommodationProfiles(roomCheckInDetails);
        Intrinsics.checkNotNull(accommodationProfiles);
        for (AccommodationProfile accommodationProfile : accommodationProfiles) {
            map.put(accommodationProfile != null ? accommodationProfile.getCode() : null, accommodationProfile);
        }
        if (hasProfiles(roomCheckInDetails)) {
            List<AccommodationProfile> accommodationProfileInfos = getAccommodationProfileInfos(roomCheckInDetails);
            Intrinsics.checkNotNullExpressionValue(accommodationProfileInfos, "getAccommodationProfileInfos(...)");
            for (AccommodationProfile accommodationProfile2 : accommodationProfileInfos) {
                if (map.get(accommodationProfile2.getCode()) == null) {
                    accommodationProfiles.add(new AccommodationProfile(accommodationProfile2.getId(), accommodationProfile2.getCode(), accommodationProfile2.getDescription(), accommodationProfile2.getExternalReferenceValue(), false));
                }
            }
        }
        accommodationProfiles.remove(map.get("TOPRR"));
        return accommodationProfiles;
    }

    @Nullable
    public AccommodationProfile getFirstRequestSelected(@Nullable Activity activity) {
        return getCheckInData(activity).getFirstRequest();
    }

    @Nullable
    public AccommodationProfile getSecondRequestSelected(@Nullable Activity activity) {
        return getCheckInData(activity).getSecondRequest();
    }

    public void saveSelectedRequests(@Nullable Activity activity, @Nullable AccommodationProfile firstRequest, @Nullable AccommodationProfile secondRequest, @Nullable Boolean roomReadyOverLocation) {
        CheckInData checkInData = getCheckInData(activity);
        checkInData.setFirstRequest(firstRequest);
        checkInData.setSecondRequest(secondRequest);
        AccommodationProfile roomReadyOverLocation2 = checkInData.getRoomReadyOverLocation();
        if (roomReadyOverLocation2 != null) {
            roomReadyOverLocation2.setSelected(roomReadyOverLocation != null ? roomReadyOverLocation.booleanValue() : false);
        }
    }

    public void trackRoomLocationRequestsBackButton(@Nullable Activity activity) {
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        if (olciAnalyticsUtils != null) {
            olciAnalyticsUtils.trackRoomLocationRequestsBackButton(getAnalyticsData(activity));
        }
    }

    public void trackRoomLocationRequestsContinueButton(@Nullable Activity activity) {
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        if (olciAnalyticsUtils != null) {
            olciAnalyticsUtils.trackRoomLocationRequestsContinueButton(getAnalyticsData(activity));
        }
    }

    public void trackRoomLocationRequestsDismissButton(@Nullable Activity activity) {
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        if (olciAnalyticsUtils != null) {
            olciAnalyticsUtils.trackRoomLocationRequestsDismissButton(getAnalyticsData(activity));
        }
    }

    public void trackRoomLocationRequestsListButton(boolean hasSelectedEntry, @Nullable Activity activity) {
        this.analyticsUtils.trackRoomLocationRequestsListButton(hasSelectedEntry, getAnalyticsData(activity));
    }

    public void trackRoomLocationRequestsPrioritizeButton(boolean roomReadyOverLocation, @Nullable Activity activity) {
        this.analyticsUtils.trackRoomLocationRequestsPrioritizeButton(roomReadyOverLocation, getAnalyticsData(activity));
    }

    public void trackStateRoomLocationRequestsScreen(@Nullable Activity activity) {
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        String simpleName = EditRequestsFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        olciAnalyticsUtils.trackStateRoomLocationRequestsScreen(simpleName, getAnalyticsData(activity));
    }

    @NotNull
    public EditRequestsViewModel getRequestViewModel(@Nullable Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        CheckInData checkInData = getCheckInData(activity);
        Intrinsics.checkNotNullExpressionValue(checkInData, "getCheckInData(...)");
        return getRequestViewModel(roomCheckInDetails, checkInData, getOlciStaticContent(activity));
    }
}
