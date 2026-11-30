package com.disney.wdpro.facialpass.service.manager;

import com.disney.wdpro.facialpass.service.models.AcsVerificationRequest;
import com.disney.wdpro.facialpass.service.models.AnnualPassBackGroundResponse;
import com.disney.wdpro.facialpass.service.models.AnnualPassInfoResponse;
import com.disney.wdpro.facialpass.service.models.BaseResponse;
import com.disney.wdpro.facialpass.service.models.ChangeUserNameResponse;
import com.disney.wdpro.facialpass.service.models.FacialConfigsResponse;
import com.disney.wdpro.facialpass.service.models.GidTypeListResponse;
import com.disney.wdpro.facialpass.service.models.GuestProfileCheckRequest;
import com.disney.wdpro.facialpass.service.models.OcrRequest;
import com.disney.wdpro.facialpass.service.models.OneOneCheckRequest;
import com.disney.wdpro.facialpass.service.models.OneOneCheckResponse;
import com.disney.wdpro.facialpass.service.models.PassActivateRequest;
import com.disney.wdpro.facialpass.service.models.PhotoCheckResponse;
import com.disney.wdpro.facialpass.service.models.ResendActivationCodeResponse;
import com.disney.wdpro.facialpass.service.models.UploadBasePhotoRequest;
import com.disney.wdpro.facialpass.service.models.UserInfoResponse;
import com.disney.wdpro.facialpass.service.models.UserProfileResponse;
import com.disney.wdpro.facialpass.service.models.UserProfileWithoutRealNameResponse;
import com.disney.wdpro.facialpass.service.models.ValidateGidResponse;
import com.disney.wdpro.facialpass.service.models.tms.PassInfoResponse;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.support.remoteconfig.ResponseEvent;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FacialPassManager extends CacheContextModifier<FacialPassManager> {

    public static class AcsResponseEvent extends ResponseEvent<BaseResponse> {
    }

    public static class AnnualPassBackGroundResponseEvent extends ResponseEvent<AnnualPassBackGroundResponse> {
    }

    public static class AnnualPassInfoResponseEvent extends ResponseEvent<AnnualPassInfoResponse> {
    }

    public static class BasePhotoUploadResponseEvent extends ResponseEvent<BaseResponse> {
    }

    public static class ChangeUserNameEvent extends ResponseEvent<ChangeUserNameResponse> {
    }

    public static class EntryPhotoCheckEvent extends ResponseEvent<PhotoCheckResponse> {
    }

    public static class FacialConfigsEvent extends ResponseEvent<FacialConfigsResponse> {
    }

    public static class GidTypeListResponseEvent extends ResponseEvent<GidTypeListResponse> {
    }

    public static class GuestProfileCheckResultEvent extends ResponseEvent<UserProfileResponse> {
    }

    public static class OcrResponseEvent extends ResponseEvent<UserProfileResponse> {
    }

    public static class OcrResponseWithoutRealNameEvent extends ResponseEvent<UserProfileWithoutRealNameResponse> {
    }

    public static class OneOneCheckResponseEvent extends ResponseEvent<OneOneCheckResponse> {
    }

    public static class OptOutResponseEvent extends ResponseEvent<BaseResponse> {
    }

    public static class PassAcitvateResponseEvent extends ResponseEvent<BaseResponse> {
    }

    public static class PassDatesEvent extends ResponseEvent<PassInfoResponse> {
    }

    public static class ResendActivationCodeResponseEvent extends ResponseEvent<ResendActivationCodeResponse> {
    }

    public static class SelfiePhotoCheckResultEvent extends ResponseEvent<PhotoCheckResponse> {
    }

    public static class UserInfoResponseEvent extends ResponseEvent<UserInfoResponse> {
    }

    public static class ValidateGidEvent extends ResponseEvent<ValidateGidResponse> {
    }

    public static class VerifyAnnualPassResponseEvent extends ResponseEvent<BaseResponse> {
    }

    @UIEvent
    ChangeUserNameEvent changeUserName(String str, String str2, String str3);

    @UIEvent
    EntryPhotoCheckEvent checkEntryPhoto(String str, String str2, HashMap map);

    @UIEvent
    GuestProfileCheckResultEvent checkGuestProfile(GuestProfileCheckRequest guestProfileCheckRequest);

    @UIEvent
    SelfiePhotoCheckResultEvent checkSelfiePhoto(String str, byte[] bArr, HashMap map);

    @UIEvent
    PassDatesEvent fetchPassInfo(String str);

    @UIEvent
    AnnualPassBackGroundResponseEvent getAnnualPassBackGroundInfo(String str);

    @UIEvent
    FacialConfigsEvent getFacialConfigs(String str, String str2);

    @UIEvent
    GidTypeListResponseEvent getGidTypeList();

    @UIEvent
    AnnualPassInfoResponseEvent getPassInfoByVisualId(String str);

    @UIEvent
    UserInfoResponseEvent getUserInfoByVisualId(String str, String str2);

    @UIEvent
    OcrResponseEvent getUserProfileFromOcr(OcrRequest ocrRequest);

    @UIEvent
    OcrResponseWithoutRealNameEvent getUserProfileFromOcrWithoutRealName(OcrRequest ocrRequest);

    @UIEvent
    OneOneCheckResponseEvent oneOneCheck(OneOneCheckRequest oneOneCheckRequest);

    @UIEvent
    OptOutResponseEvent optOutFacialPass(String str, String str2);

    @UIEvent
    ResendActivationCodeResponseEvent resendActivationCode(String str);

    @UIEvent
    PassAcitvateResponseEvent updatePass(PassActivateRequest passActivateRequest);

    @UIEvent
    BasePhotoUploadResponseEvent uploadBasePhoto(UploadBasePhotoRequest uploadBasePhotoRequest);

    @UIEvent
    ValidateGidEvent validateGid(String str, String str2);

    @UIEvent
    VerifyAnnualPassResponseEvent verifyAnnualPassActivationCode(String str, String str2);

    @UIEvent
    AcsResponseEvent verifyUserInfoWithAcs(AcsVerificationRequest acsVerificationRequest);
}
