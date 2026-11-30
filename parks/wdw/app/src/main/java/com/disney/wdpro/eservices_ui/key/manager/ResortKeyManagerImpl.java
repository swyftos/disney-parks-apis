package com.disney.wdpro.eservices_ui.key.manager;

import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ListUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ServiceContent;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClient;
import com.disney.wdpro.eservices_ui.key.dto.status.FirstTapInfo;
import com.disney.wdpro.eservices_ui.key.jobs.JobIdentifier;
import com.disney.wdpro.eservices_ui.key.utils.DeviceUtils;
import com.disney.wdpro.eservices_ui.key.utils.ErrorCodesUtils;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.httpclient.e0;
import gp.v;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import oo.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 F2\u00020\u0001:\u0001FBQ\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010 \u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\"\u0010#J\u001b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J!\u0010.\u001a\u00020-2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010/J#\u00103\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010\u00192\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u00109R\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0014\u0010\r\u001a\u00020\f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010<R\u0014\u0010\u000f\u001a\u00020\u000e8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010=R\u0014\u0010\u0011\u001a\u00020\u00108\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010>R\u0014\u0010\u0013\u001a\u00020\u00128\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010?R\u001a\u0010E\u001a\u00020@8VX\u0096\u0004¢\u0006\f\u0012\u0004\bC\u0010D\u001a\u0004\bA\u0010B¨\u0006G"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManagerImpl;", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClient;", "apiClient", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "reservationRetriever", "Loo/m;", "facilityRepository", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "resortConfiguration", "Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "keyAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "commonNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/DeviceUtils;", "deviceUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/ErrorCodesUtils;", "errorCodesUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClient;Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;Loo/m;Lcom/disney/wdpro/facilityui/manager/m;Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;Lcom/disney/wdpro/eservices_ui/key/utils/DeviceUtils;Lcom/disney/wdpro/eservices_ui/key/utils/ErrorCodesUtils;)V", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$ResortItemListEvent;", "retrieveResortItemList", "()Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$ResortItemListEvent;", "", "facilityId", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$PhoneNumberEvent;", "getPhoneNumber", "(Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$PhoneNumberEvent;", "deviceModel", "applicationName", "deviceManufactureName", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$InvitationCodeRetrievedEvent;", "retrieveInvitationCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$InvitationCodeRetrievedEvent;", "Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;", "detail", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$FirstTapEvent;", "firstTap", "(Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;)Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$FirstTapEvent;", "Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;", "serviceContent", "Lcom/disney/wdpro/eservices_ui/key/jobs/JobIdentifier;", "jobIdentifier", "", "serviceTrack", "(Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;Lcom/disney/wdpro/eservices_ui/key/jobs/JobIdentifier;)V", "reservationId", "Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "exception", "errorSilentPushTrack", "(Ljava/lang/String;Lcom/assaabloy/mobilekeys/api/MobileKeysException;)V", "digitalKeyDownloadSuccessTrack", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClient;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "Loo/m;", "Lcom/disney/wdpro/facilityui/manager/m;", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "Lcom/disney/wdpro/eservices_ui/key/utils/DeviceUtils;", "Lcom/disney/wdpro/eservices_ui/key/utils/ErrorCodesUtils;", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$DeviceStatusEvent;", "getDeviceStatus", "()Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$DeviceStatusEvent;", "getDeviceStatus$annotations", "()V", "deviceStatus", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResortKeyManagerImpl implements ResortKeyManager {
    public static final int STATUS_CODE = 200;

    @NotNull
    private final ResortKeyApiClient apiClient;

    @NotNull
    private final CommonNewRelicUtils commonNewRelicUtils;

    @NotNull
    private final DeviceUtils deviceUtils;

    @NotNull
    private final ErrorCodesUtils errorCodesUtils;

    @NotNull
    private final m facilityRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @NotNull
    private final KeyAnalyticsUtils keyAnalyticsUtils;

    @NotNull
    private final ReservationRetriever reservationRetriever;

    @NotNull
    private final ResortConfiguration resortConfiguration;

    @Inject
    public ResortKeyManagerImpl(@NotNull ResortKeyApiClient resortKeyApiClient, @NotNull ReservationRetriever reservationRetriever, @NotNull m mVar, @NotNull com.disney.wdpro.facilityui.manager.m mVar2, @NotNull ResortConfiguration resortConfiguration, @NotNull KeyAnalyticsUtils keyAnalyticsUtils, @NotNull CommonNewRelicUtils commonNewRelicUtils, @NotNull DeviceUtils deviceUtils, @NotNull ErrorCodesUtils errorCodesUtils) {
        Intrinsics.checkNotNullParameter(resortKeyApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(reservationRetriever, "reservationRetriever");
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mVar2, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(resortConfiguration, "resortConfiguration");
        Intrinsics.checkNotNullParameter(keyAnalyticsUtils, "keyAnalyticsUtils");
        Intrinsics.checkNotNullParameter(commonNewRelicUtils, "commonNewRelicUtils");
        Intrinsics.checkNotNullParameter(deviceUtils, "deviceUtils");
        Intrinsics.checkNotNullParameter(errorCodesUtils, "errorCodesUtils");
        this.apiClient = resortKeyApiClient;
        this.reservationRetriever = reservationRetriever;
        this.facilityRepository = mVar;
        this.facilityTypeContainer = mVar2;
        this.resortConfiguration = resortConfiguration;
        this.keyAnalyticsUtils = keyAnalyticsUtils;
        this.commonNewRelicUtils = commonNewRelicUtils;
        this.deviceUtils = deviceUtils;
        this.errorCodesUtils = errorCodesUtils;
    }

    public static /* synthetic */ void getDeviceStatus$annotations() {
    }

    @Override // com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager
    public void digitalKeyDownloadSuccessTrack(@Nullable String reservationId) {
        try {
            this.commonNewRelicUtils.trackDigitalKeyDownloadSuccessEvent(this.reservationRetriever.fetchResortItemFromItinerary(reservationId, 0), this.deviceUtils.getDeviceId(), new Pair("-", "-"));
        } catch (IOException unused) {
        }
    }

    @Override // com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager
    public void errorSilentPushTrack(@Nullable String reservationId, @Nullable MobileKeysException exception) {
        try {
            CommonNewRelicUtils.trackError$default(this.commonNewRelicUtils, this.reservationRetriever.fetchResortItemFromItinerary(reservationId, 0), "ACTIVATION", this.errorCodesUtils.getAssaAbloyError(exception != null ? exception.getErrorCode() : null).getCode(), (String) null, (String) null, this.deviceUtils.getDeviceId(), true, (String) null, exception, (String) null, (String) null, 1664, (Object) null);
        } catch (IOException unused) {
        }
    }

    @Override // com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager
    @Nullable
    public ResortKeyManager.FirstTapEvent firstTap(@Nullable FirstTapInfo detail) {
        ResortKeyManager.FirstTapEvent firstTapEvent = new ResortKeyManager.FirstTapEvent();
        try {
            e0<?> e0VarSendFirstTap = this.apiClient.sendFirstTap(detail);
            boolean z = false;
            if (e0VarSendFirstTap != null && e0VarSendFirstTap.d() == 200) {
                z = true;
            }
            firstTapEvent.setResult(z);
            firstTapEvent.setResult(detail);
            return firstTapEvent;
        } catch (Exception e) {
            firstTapEvent.setException(e);
            return firstTapEvent;
        }
    }

    @Override // com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager
    @NotNull
    public ResortKeyManager.DeviceStatusEvent getDeviceStatus() {
        ResortKeyManager.DeviceStatusEvent deviceStatusEvent = new ResortKeyManager.DeviceStatusEvent();
        try {
            deviceStatusEvent.setResult(this.apiClient.getDeviceStatus());
            return deviceStatusEvent;
        } catch (Exception e) {
            deviceStatusEvent.setException(e);
            return deviceStatusEvent;
        }
    }

    @Override // com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager
    @Nullable
    public ResortKeyManager.PhoneNumberEvent getPhoneNumber(@Nullable String facilityId) {
        Facility facilityFindWithId;
        ResortKeyManager.PhoneNumberEvent phoneNumberEvent = new ResortKeyManager.PhoneNumberEvent();
        String resortCallCenterPhoneNumber = this.resortConfiguration.getResortCallCenterPhoneNumber();
        if (facilityId != null && facilityId.length() != 0 && (facilityFindWithId = this.facilityRepository.findWithId(facilityId)) != null) {
            resortCallCenterPhoneNumber = new v(facilityFindWithId, this.facilityTypeContainer.d(facilityFindWithId)).h();
        }
        phoneNumberEvent.setResult(resortCallCenterPhoneNumber);
        return phoneNumberEvent;
    }

    @Override // com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager
    @Nullable
    public ResortKeyManager.InvitationCodeRetrievedEvent retrieveInvitationCode(@Nullable String deviceModel, @Nullable String applicationName, @Nullable String deviceManufactureName) {
        ResortKeyManager.InvitationCodeRetrievedEvent invitationCodeRetrievedEvent = new ResortKeyManager.InvitationCodeRetrievedEvent();
        try {
            invitationCodeRetrievedEvent.setResult(this.apiClient.getInvitationCode(deviceModel, applicationName, deviceManufactureName));
            return invitationCodeRetrievedEvent;
        } catch (Exception e) {
            invitationCodeRetrievedEvent.setException(e);
            return invitationCodeRetrievedEvent;
        }
    }

    @Override // com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager
    @Nullable
    public ResortKeyManager.ResortItemListEvent retrieveResortItemList() {
        ResortKeyManager.ResortItemListEvent resortItemListEvent = new ResortKeyManager.ResortItemListEvent();
        try {
            this.reservationRetriever.invalidateCache();
            List reservationListInternal = this.reservationRetriever.getReservationListInternal(0);
            if (ListUtils.isEmpty(reservationListInternal)) {
                return resortItemListEvent;
            }
            resortItemListEvent.setResult(reservationListInternal);
            return resortItemListEvent;
        } catch (IOException e) {
            resortItemListEvent.setException(e);
            return resortItemListEvent;
        }
    }

    @Override // com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager
    public void serviceTrack(@Nullable ServiceContent serviceContent, @NotNull JobIdentifier jobIdentifier) {
        Intrinsics.checkNotNullParameter(jobIdentifier, "jobIdentifier");
        try {
            DisneyResortItem disneyResortItemFetchResortItemFromItinerary = this.reservationRetriever.fetchResortItemFromItinerary(serviceContent != null ? serviceContent.getReservationNumber() : null, 0);
            if (disneyResortItemFetchResortItemFromItinerary != null) {
                this.keyAnalyticsUtils.trackSilentPushAction(disneyResortItemFetchResortItemFromItinerary.getName(), jobIdentifier.getAnalytics());
            }
            CommonNewRelicUtils commonNewRelicUtils = this.commonNewRelicUtils;
            String action = jobIdentifier.getAction();
            String deviceId = this.deviceUtils.getDeviceId();
            Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
            commonNewRelicUtils.trackSilentPushEvent(action, disneyResortItemFetchResortItemFromItinerary, serviceContent, deviceId);
        } catch (IOException unused) {
        }
    }
}
