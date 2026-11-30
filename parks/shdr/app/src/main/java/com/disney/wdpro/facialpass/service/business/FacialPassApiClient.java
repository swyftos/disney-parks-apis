package com.disney.wdpro.facialpass.service.business;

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
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FacialPassApiClient {
    ChangeUserNameResponse changeUserName(String str, String str2, String str3) throws IOException;

    PhotoCheckResponse checkEntryPhoto(String str, String str2, HashMap map) throws IOException;

    UserProfileResponse checkGuestProfile(GuestProfileCheckRequest guestProfileCheckRequest) throws IOException;

    PhotoCheckResponse checkSelfiePhoto(String str, byte[] bArr, HashMap map) throws IOException;

    PassInfoResponse fetchPassInfo(String str) throws Exception;

    AnnualPassBackGroundResponse getAnnualPassBackGroundInfo(String str) throws IOException;

    FacialConfigsResponse getFacialConfigs(String str, String str2) throws IOException;

    GidTypeListResponse getGidTypeList() throws IOException;

    AnnualPassInfoResponse getPassInfoByVisualId(String str) throws IOException;

    UserInfoResponse getUserInfoByVisualId(String str, String str2) throws IOException;

    UserProfileResponse getUserProfileFromOcr(OcrRequest ocrRequest) throws IOException;

    UserProfileWithoutRealNameResponse getUserProfileFromOcrWithoutRealName(OcrRequest ocrRequest) throws IOException;

    OneOneCheckResponse oneOneCheck(OneOneCheckRequest oneOneCheckRequest) throws IOException;

    BaseResponse optOutFacialPass(String str, String str2) throws IOException;

    ResendActivationCodeResponse resendActivationCode(String str) throws IOException;

    BaseResponse updatePass(PassActivateRequest passActivateRequest) throws IOException;

    BaseResponse uploadBasePhoto(UploadBasePhotoRequest uploadBasePhotoRequest) throws IOException;

    ValidateGidResponse validateGid(String str, String str2) throws IOException;

    BaseResponse verifyAnnualPassActivationCode(String str, String str2) throws IOException;

    BaseResponse verifyUserInfoWithAcs(AcsVerificationRequest acsVerificationRequest) throws IOException;
}
