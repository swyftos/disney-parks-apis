package com.disney.wdpro.facialpass.service.manager;

import com.disney.wdpro.facialpass.service.business.FacialPassApiClient;
import com.disney.wdpro.facialpass.service.models.AcsVerificationRequest;
import com.disney.wdpro.facialpass.service.models.AnnualPassBackGroundResponse;
import com.disney.wdpro.facialpass.service.models.AnnualPassInfoResponse;
import com.disney.wdpro.facialpass.service.models.BaseResponse;
import com.disney.wdpro.facialpass.service.models.FacialConfigsResponse;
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
import com.disney.wdpro.facialpass.service.models.tms.PassInfoResponse;
import java.util.HashMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacialPassManagerImpl implements FacialPassManager {
    private FacialPassApiClient apiClient;

    @Inject
    public FacialPassManagerImpl(FacialPassApiClient facialPassApiClient) {
        this.apiClient = facialPassApiClient;
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.ChangeUserNameEvent changeUserName(final String str, final String str2, final String str3) {
        return (FacialPassManager.ChangeUserNameEvent) new FacialPassManagerWrapper(FacialPassManager.ChangeUserNameEvent.class, new FacialPassManagerWrapper.HttpExecutor() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public final Object execute() {
                return this.f$0.apiClient.changeUserName(str, str2, str3);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.EntryPhotoCheckEvent checkEntryPhoto(final String str, final String str2, final HashMap map) {
        return (FacialPassManager.EntryPhotoCheckEvent) new FacialPassManagerWrapper(FacialPassManager.EntryPhotoCheckEvent.class, new FacialPassManagerWrapper.HttpExecutor<PhotoCheckResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public PhotoCheckResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.checkEntryPhoto(str, str2, map);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.GuestProfileCheckResultEvent checkGuestProfile(final GuestProfileCheckRequest guestProfileCheckRequest) {
        return (FacialPassManager.GuestProfileCheckResultEvent) new FacialPassManagerWrapper(FacialPassManager.GuestProfileCheckResultEvent.class, new FacialPassManagerWrapper.HttpExecutor<UserProfileResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public UserProfileResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.checkGuestProfile(guestProfileCheckRequest);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.SelfiePhotoCheckResultEvent checkSelfiePhoto(final String str, final byte[] bArr, final HashMap map) {
        return (FacialPassManager.SelfiePhotoCheckResultEvent) new FacialPassManagerWrapper(FacialPassManager.SelfiePhotoCheckResultEvent.class, new FacialPassManagerWrapper.HttpExecutor<PhotoCheckResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public PhotoCheckResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.checkSelfiePhoto(str, bArr, map);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.PassDatesEvent fetchPassInfo(final String str) {
        return (FacialPassManager.PassDatesEvent) new FacialPassManagerWrapper(FacialPassManager.PassDatesEvent.class, new FacialPassManagerWrapper.HttpExecutor<PassInfoResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public PassInfoResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.fetchPassInfo(str);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.AnnualPassBackGroundResponseEvent getAnnualPassBackGroundInfo(final String str) {
        return (FacialPassManager.AnnualPassBackGroundResponseEvent) new FacialPassManagerWrapper(FacialPassManager.AnnualPassBackGroundResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<AnnualPassBackGroundResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.15
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public AnnualPassBackGroundResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.getAnnualPassBackGroundInfo(str);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.FacialConfigsEvent getFacialConfigs(final String str, final String str2) {
        return (FacialPassManager.FacialConfigsEvent) new FacialPassManagerWrapper(FacialPassManager.FacialConfigsEvent.class, new FacialPassManagerWrapper.HttpExecutor<FacialConfigsResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public FacialConfigsResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.getFacialConfigs(str, str2);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.GidTypeListResponseEvent getGidTypeList() {
        return (FacialPassManager.GidTypeListResponseEvent) new FacialPassManagerWrapper(FacialPassManager.GidTypeListResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public final Object execute() {
                return this.f$0.apiClient.getGidTypeList();
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.AnnualPassInfoResponseEvent getPassInfoByVisualId(final String str) {
        return (FacialPassManager.AnnualPassInfoResponseEvent) new FacialPassManagerWrapper(FacialPassManager.AnnualPassInfoResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<AnnualPassInfoResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.14
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public AnnualPassInfoResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.getPassInfoByVisualId(str);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.UserInfoResponseEvent getUserInfoByVisualId(final String str, final String str2) {
        return (FacialPassManager.UserInfoResponseEvent) new FacialPassManagerWrapper(FacialPassManager.UserInfoResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<UserInfoResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.16
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public UserInfoResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.getUserInfoByVisualId(str, str2);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.OcrResponseEvent getUserProfileFromOcr(final OcrRequest ocrRequest) {
        return (FacialPassManager.OcrResponseEvent) new FacialPassManagerWrapper(FacialPassManager.OcrResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<UserProfileResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public UserProfileResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.getUserProfileFromOcr(ocrRequest);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.OcrResponseWithoutRealNameEvent getUserProfileFromOcrWithoutRealName(final OcrRequest ocrRequest) {
        return (FacialPassManager.OcrResponseWithoutRealNameEvent) new FacialPassManagerWrapper(FacialPassManager.OcrResponseWithoutRealNameEvent.class, new FacialPassManagerWrapper.HttpExecutor<UserProfileWithoutRealNameResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public UserProfileWithoutRealNameResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.getUserProfileFromOcrWithoutRealName(ocrRequest);
            }
        }).execute();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public FacialPassManager noCache() {
        throw new UnsupportedOperationException();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.OneOneCheckResponseEvent oneOneCheck(final OneOneCheckRequest oneOneCheckRequest) {
        return (FacialPassManager.OneOneCheckResponseEvent) new FacialPassManagerWrapper(FacialPassManager.OneOneCheckResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<OneOneCheckResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public OneOneCheckResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.oneOneCheck(oneOneCheckRequest);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.OptOutResponseEvent optOutFacialPass(final String str, final String str2) {
        return (FacialPassManager.OptOutResponseEvent) new FacialPassManagerWrapper(FacialPassManager.OptOutResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<BaseResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.11
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public BaseResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.optOutFacialPass(str, str2);
            }
        }).execute();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public FacialPassManager preload() {
        throw new UnsupportedOperationException();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.ResendActivationCodeResponseEvent resendActivationCode(final String str) {
        return (FacialPassManager.ResendActivationCodeResponseEvent) new FacialPassManagerWrapper(FacialPassManager.ResendActivationCodeResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<ResendActivationCodeResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.13
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public ResendActivationCodeResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.resendActivationCode(str);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.PassAcitvateResponseEvent updatePass(final PassActivateRequest passActivateRequest) {
        return (FacialPassManager.PassAcitvateResponseEvent) new FacialPassManagerWrapper(FacialPassManager.PassAcitvateResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<BaseResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public BaseResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.updatePass(passActivateRequest);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.BasePhotoUploadResponseEvent uploadBasePhoto(final UploadBasePhotoRequest uploadBasePhotoRequest) {
        return (FacialPassManager.BasePhotoUploadResponseEvent) new FacialPassManagerWrapper(FacialPassManager.BasePhotoUploadResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<BaseResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public BaseResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.uploadBasePhoto(uploadBasePhotoRequest);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.ValidateGidEvent validateGid(final String str, final String str2) {
        return (FacialPassManager.ValidateGidEvent) new FacialPassManagerWrapper(FacialPassManager.ValidateGidEvent.class, new FacialPassManagerWrapper.HttpExecutor() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl$$ExternalSyntheticLambda2
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public final Object execute() {
                return this.f$0.apiClient.validateGid(str, str2);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.VerifyAnnualPassResponseEvent verifyAnnualPassActivationCode(final String str, final String str2) {
        return (FacialPassManager.VerifyAnnualPassResponseEvent) new FacialPassManagerWrapper(FacialPassManager.VerifyAnnualPassResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<BaseResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.12
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public BaseResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.verifyAnnualPassActivationCode(str, str2);
            }
        }).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManager
    public FacialPassManager.AcsResponseEvent verifyUserInfoWithAcs(final AcsVerificationRequest acsVerificationRequest) {
        return (FacialPassManager.AcsResponseEvent) new FacialPassManagerWrapper(FacialPassManager.AcsResponseEvent.class, new FacialPassManagerWrapper.HttpExecutor<BaseResponse>() { // from class: com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl.17
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.facialpass.service.manager.FacialPassManagerWrapper.HttpExecutor
            public BaseResponse execute() throws Exception {
                return FacialPassManagerImpl.this.apiClient.verifyUserInfoWithAcs(acsVerificationRequest);
            }
        }).execute();
    }
}
