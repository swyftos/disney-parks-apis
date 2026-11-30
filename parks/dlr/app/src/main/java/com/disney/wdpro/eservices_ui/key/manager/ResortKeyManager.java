package com.disney.wdpro.eservices_ui.key.manager;

import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.eservices_ui.commons.utils.ServiceContent;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.key.dto.register.DeviceRegistrationResponse;
import com.disney.wdpro.eservices_ui.key.dto.status.DeviceStatusResponse;
import com.disney.wdpro.eservices_ui.key.dto.status.FirstTapInfo;
import com.disney.wdpro.eservices_ui.key.jobs.JobIdentifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001:\u0005 !\"#$J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH'J(\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH'J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H'J\u001a\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH'J\u001c\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH'J\u0012\u0010\u001f\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH'R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "", "deviceStatus", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$DeviceStatusEvent;", "getDeviceStatus", "()Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$DeviceStatusEvent;", "retrieveResortItemList", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$ResortItemListEvent;", "getPhoneNumber", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$PhoneNumberEvent;", "facilityId", "", "retrieveInvitationCode", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$InvitationCodeRetrievedEvent;", "deviceModel", "applicationName", "deviceManufactureName", "firstTap", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$FirstTapEvent;", "detail", "Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;", "serviceTrack", "", "serviceContent", "Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;", "jobIdentifier", "Lcom/disney/wdpro/eservices_ui/key/jobs/JobIdentifier;", "errorSilentPushTrack", "reservationId", "exception", "Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "digitalKeyDownloadSuccessTrack", "DeviceStatusEvent", "ResortItemListEvent", "InvitationCodeRetrievedEvent", "PhoneNumberEvent", "FirstTapEvent", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortKeyManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$DeviceStatusEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceStatusResponse;", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceStatusEvent extends t<DeviceStatusResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$FirstTapEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class FirstTapEvent extends t<FirstTapInfo> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$InvitationCodeRetrievedEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationResponse;", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvitationCodeRetrievedEvent extends t<DeviceRegistrationResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$PhoneNumberEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PhoneNumberEvent extends t<String> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$ResortItemListEvent;", "Lcom/disney/wdpro/commons/t;", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResortItemListEvent extends t<List<? extends DisneyResortItem>> {
    }

    @UIEvent
    void digitalKeyDownloadSuccessTrack(@Nullable String reservationId);

    @UIEvent
    void errorSilentPushTrack(@Nullable String reservationId, @Nullable MobileKeysException exception);

    @UIEvent
    @Nullable
    FirstTapEvent firstTap(@Nullable FirstTapInfo detail);

    @UIEvent
    @Nullable
    DeviceStatusEvent getDeviceStatus();

    @UIEvent
    @Nullable
    PhoneNumberEvent getPhoneNumber(@Nullable String facilityId);

    @UIEvent
    @Nullable
    InvitationCodeRetrievedEvent retrieveInvitationCode(@Nullable String deviceModel, @Nullable String applicationName, @Nullable String deviceManufactureName);

    @UIEvent
    @Nullable
    ResortItemListEvent retrieveResortItemList();

    @UIEvent
    void serviceTrack(@Nullable ServiceContent serviceContent, @NotNull JobIdentifier jobIdentifier);
}
