package com.disney.wdpro.facialpass.service.business;

import android.text.TextUtils;
import android.util.Base64;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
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
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.HashMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacialPassApiClientImpl implements FacialPassApiClient {
    private static final String ACS_CHECK_PATH = "idCardNumberNamePhoto/verify";
    private static final String CARD_BACKGROUND_PATH = "pass/backgrounds/";
    private static final String CHANGE_NAME_PATH = "tickets/change-apholder-name";
    private static final String CHECK_BLACKLIST_QUALITY_PATH = "check/blacklist-and-quality";
    private static final String CHECK_QUALITY_PATH = "check/quality";
    private static final String CHECK_VID_PATH = "checkVid";
    private static final String CONFIG_PATH = "configs";
    private static final String GID_LIST_PATH = "api/v1/ext/validation/gid/dict";
    private static final String GUEST_PROFILE_CHECK_PATH = "guest-profile/check";
    private static final String NEW_OPT_OUT_PATH = "tickets/optout-with-auth";
    private static final String OCR_USER_PROFILE_IDENTIFIER = "ocr/identification_photo";
    private static final String OCR_USER_PROFILE_PATH = "ocr/guest-profile";
    private static final String ONE_ONE_CHECK_PATH = "one-one-check";
    private static final String OPT_OUT_PATH = "opt-out/";
    private static final String PARAM_PASS_ACTIVE = "ticket-management-service/v2/tickets/";
    private static final String PARAM_PASS_ACTIVE_OTHER = "?showVID=true&includeSpecialOffers=true&filterByConfirmationNumber=false";
    private static final String RESEND_AP_CODE_PATH = "resendAPActivationCode/";
    private static final String UPDATE_PASS_PATH = "update/pass";
    private static final String UPLOAD_BASE_PHOTO_PATH = "upload/basePhoto";
    private static final String VALIDATE_GID_PATH = "api/v1/ext/validation/gid";
    private static final String VERIFY_AP_PATH = "verifyAP";
    private AuthenticationManager authenticationManager;
    private FacialPassEnvironment environment;
    private OAuthApiClient oAuthApiClient;

    @Inject
    FacialPassApiClientImpl(OAuthApiClient oAuthApiClient, FacialPassEnvironment facialPassEnvironment, AuthenticationManager authenticationManager) {
        this.oAuthApiClient = oAuthApiClient;
        this.environment = facialPassEnvironment;
        this.authenticationManager = authenticationManager;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public ChangeUserNameResponse changeUserName(String str, String str2, String str3) throws IOException {
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_VISUAL_ID, str);
        NewHashMap.put("firstName", str2);
        NewHashMap.put("lastName", str3);
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrlV2();
        httpApiClientHolder.path = CHANGE_NAME_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = ChangeUserNameResponse.class;
        return (ChangeUserNameResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public PhotoCheckResponse checkEntryPhoto(String str, String str2, HashMap map) throws IOException {
        Preconditions.checkNotNull(str, "The visualId cannot be null");
        Preconditions.checkNotNull(map, "The pass User Info cannot be null");
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_VISUAL_ID, str);
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_ORIGINAL_VISUAL_ID, str2);
        NewHashMap.putAll(map);
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrl();
        httpApiClientHolder.path = CHECK_QUALITY_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = PhotoCheckResponse.class;
        return (PhotoCheckResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public UserProfileResponse checkGuestProfile(GuestProfileCheckRequest guestProfileCheckRequest) throws IOException {
        Preconditions.checkNotNull(guestProfileCheckRequest, "The requestData cannot be null");
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put("documentType", guestProfileCheckRequest.getDocumentType());
        NewHashMap.put("name", guestProfileCheckRequest.getName());
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_GUEST_NUMBER, guestProfileCheckRequest.getGuestNumber());
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrl();
        httpApiClientHolder.path = GUEST_PROFILE_CHECK_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = UserProfileResponse.class;
        return (UserProfileResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public PhotoCheckResponse checkSelfiePhoto(String str, byte[] bArr, HashMap map) throws IOException {
        Preconditions.checkNotNull(str, "The visualId cannot be null");
        Preconditions.checkNotNull(bArr, "The imageData cannot be null");
        Preconditions.checkNotNull(map, "The pass User Info cannot be null");
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_VISUAL_ID, str);
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_IMAGE_DATA, Base64.encodeToString(bArr, 3));
        NewHashMap.putAll(map);
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrl();
        httpApiClientHolder.path = CHECK_BLACKLIST_QUALITY_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = PhotoCheckResponse.class;
        return (PhotoCheckResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public PassInfoResponse fetchPassInfo(String str) throws Exception {
        Preconditions.checkArgument(!Strings.isNullOrEmpty(str), "confirmationId is null or empty");
        String ticketAndPasServiceBaseUrl = this.environment.getTicketAndPasServiceBaseUrl();
        if (ticketAndPasServiceBaseUrl == null || ticketAndPasServiceBaseUrl.equals("")) {
            ticketAndPasServiceBaseUrl = this.environment.getServiceBaseUrl();
        }
        return (PassInfoResponse) this.oAuthApiClient.get(ticketAndPasServiceBaseUrl, PassInfoResponse.class).withGuestAuthentication().appendEncodedPath(PARAM_PASS_ACTIVE).appendPath(str).appendEncodedPath(PARAM_PASS_ACTIVE_OTHER).setJsonContentType().acceptsJson().execute().getPayload();
    }

    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public AnnualPassBackGroundResponse getAnnualPassBackGroundInfo(String str) throws IOException {
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 1;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrlV2();
        httpApiClientHolder.path = CARD_BACKGROUND_PATH + str;
        httpApiClientHolder.responseClass = AnnualPassBackGroundResponse.class;
        return (AnnualPassBackGroundResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public FacialConfigsResponse getFacialConfigs(String str, String str2) throws IOException {
        ?? NewHashMap = Maps.newHashMap();
        if (!TextUtils.isEmpty(str)) {
            NewHashMap.put(FacialPassConstants.KEY_CONFIRMATION_ID, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            NewHashMap.put(FacialPassConstants.KEY_REQUEST_VISUAL_ID, str2);
        }
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrl();
        httpApiClientHolder.path = CONFIG_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = FacialConfigsResponse.class;
        return (FacialConfigsResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public GidTypeListResponse getGidTypeList() throws IOException {
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getProfileServiceBaseUrl();
        httpApiClientHolder.path = GID_LIST_PATH;
        httpApiClientHolder.responseClass = GidTypeListResponse.class;
        return (GidTypeListResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public AnnualPassInfoResponse getPassInfoByVisualId(String str) throws IOException {
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 1;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialEntitlementViewAssemblyServiceUrl();
        httpApiClientHolder.path = str;
        httpApiClientHolder.responseClass = AnnualPassInfoResponse.class;
        return (AnnualPassInfoResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public UserInfoResponse getUserInfoByVisualId(String str, String str2) throws IOException {
        ?? NewHashMap = Maps.newHashMap();
        if (!TextUtils.isEmpty(str)) {
            NewHashMap.put(FacialPassConstants.KEY_REQUEST_VISUAL_ID, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            NewHashMap.put(FacialPassConstants.KEY_REQUEST_ORDER_ID, str2);
        }
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_SOURCE, "mobile");
        NewHashMap.put("swid", this.authenticationManager.getUserSwid());
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrlV2();
        httpApiClientHolder.path = CHECK_VID_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = UserInfoResponse.class;
        return (UserInfoResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public UserProfileResponse getUserProfileFromOcr(OcrRequest ocrRequest) throws IOException {
        Preconditions.checkNotNull(ocrRequest, "The ocr request Data cannot be null");
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put("documentType", ocrRequest.getDocumentType());
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_IMAGE_DATA, ocrRequest.getImageData());
        String countryCode = ocrRequest.getCountryCode();
        if (!TextUtils.isEmpty(countryCode)) {
            NewHashMap.put(FacialPassConstants.KEY_REQUEST_COUNTRY_CODE, countryCode);
        }
        NewHashMap.putAll(ocrRequest.getPassUserHashMap());
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        if (TextUtils.isEmpty(ocrRequest.getPassUserInfo().getGuestReferenceId())) {
            httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrl();
        } else {
            httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrlV2();
        }
        httpApiClientHolder.path = OCR_USER_PROFILE_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = UserProfileResponse.class;
        return (UserProfileResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public UserProfileWithoutRealNameResponse getUserProfileFromOcrWithoutRealName(OcrRequest ocrRequest) throws IOException {
        Preconditions.checkNotNull(ocrRequest, "The ocr request Data cannot be null");
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put("documentType", ocrRequest.getDocumentType());
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_IMAGE_DATA, ocrRequest.getImageData());
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_NEED_PI_INFO, Boolean.valueOf(ocrRequest.isNeedPIInfo()));
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrl();
        httpApiClientHolder.path = OCR_USER_PROFILE_IDENTIFIER;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = UserProfileWithoutRealNameResponse.class;
        return (UserProfileWithoutRealNameResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public OneOneCheckResponse oneOneCheck(OneOneCheckRequest oneOneCheckRequest) throws IOException {
        Preconditions.checkNotNull(oneOneCheckRequest, "The one one check request Data cannot be null");
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_BASE_PHOTO, oneOneCheckRequest.getBasePhotoType());
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_FIRST_COMPARE_PHOTO, oneOneCheckRequest.getFirstComparePhotoType());
        if (!TextUtils.isEmpty(oneOneCheckRequest.getSecondComparePhotoType())) {
            NewHashMap.put(FacialPassConstants.KEY_REQUEST_SECOND_COMPARE_PHOTO, oneOneCheckRequest.getSecondComparePhotoType());
        }
        NewHashMap.putAll(oneOneCheckRequest.getPassUserHashMap());
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrl();
        httpApiClientHolder.path = ONE_ONE_CHECK_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = OneOneCheckResponse.class;
        return (OneOneCheckResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public BaseResponse optOutFacialPass(String str, String str2) throws IOException {
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, str2);
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_ID_CARD_NUMBER, str);
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrlV2();
        httpApiClientHolder.path = NEW_OPT_OUT_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = BaseResponse.class;
        return (BaseResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public ResendActivationCodeResponse resendActivationCode(String str) throws IOException {
        ?? NewHashMap = Maps.newHashMap();
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrlV2();
        httpApiClientHolder.path = RESEND_AP_CODE_PATH + str;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = ResendActivationCodeResponse.class;
        return (ResendActivationCodeResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public BaseResponse updatePass(PassActivateRequest passActivateRequest) throws IOException {
        Preconditions.checkNotNull(passActivateRequest, "Pass Activate Request Data cannot be null");
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_BASE_PHOTO, passActivateRequest.getBasePhotoType());
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_PROFILE, passActivateRequest.getProfileData().getRequestBodyMap());
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_EXIST_IN_FR, Boolean.valueOf(passActivateRequest.isExistedInFR()));
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_UPDATE_STATUS, passActivateRequest.getUpdateStatusTo());
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_DISABLED_PERSON, Boolean.valueOf(passActivateRequest.isDisabledPerson()));
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_AP_FIRST_NAME, passActivateRequest.getProfileData().getApHolderFirstName());
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_AP_LAST_NAME, passActivateRequest.getProfileData().getApHolderLastName());
        NewHashMap.putAll(passActivateRequest.getPassUserHashMap());
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrlV2();
        httpApiClientHolder.path = UPDATE_PASS_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = BaseResponse.class;
        return (BaseResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public BaseResponse uploadBasePhoto(UploadBasePhotoRequest uploadBasePhotoRequest) throws IOException {
        Preconditions.checkNotNull(uploadBasePhotoRequest, "Upload Photo request Data cannot be null");
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_BASE_PHOTO, uploadBasePhotoRequest.getBasePhotoType());
        NewHashMap.putAll(uploadBasePhotoRequest.getPassUserHashMap());
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrl();
        httpApiClientHolder.path = UPLOAD_BASE_PHOTO_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = BaseResponse.class;
        return (BaseResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public ValidateGidResponse validateGid(String str, String str2) throws IOException {
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_PROFILE_GID, str);
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_PROFILE_GID_TYPE, str2);
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_CHANNEL_CODE, "SHDR_APP_Android");
        NewHashMap.put("businessCode", "API_GW");
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getProfileServiceBaseUrl();
        httpApiClientHolder.path = VALIDATE_GID_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = ValidateGidResponse.class;
        return (ValidateGidResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public BaseResponse verifyAnnualPassActivationCode(String str, String str2) throws IOException {
        ?? NewHashMap = Maps.newHashMap();
        if (!TextUtils.isEmpty(str)) {
            NewHashMap.put(FacialPassConstants.KEY_REQUEST_VISUAL_ID, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            NewHashMap.put("activationCode", str2);
        }
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialPassServiceBaseUrlV2();
        httpApiClientHolder.path = VERIFY_AP_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = BaseResponse.class;
        return (BaseResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.facialpass.service.business.FacialPassApiClient
    public BaseResponse verifyUserInfoWithAcs(AcsVerificationRequest acsVerificationRequest) throws IOException {
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_VISUAL_ID, acsVerificationRequest.getVisualId());
        if (acsVerificationRequest.getIdCardNo() != null) {
            NewHashMap.put(FacialPassConstants.KEY_REQUEST_ID_CARD_NUMBER, acsVerificationRequest.getIdCardNo());
        }
        if (acsVerificationRequest.getFullName() != null) {
            NewHashMap.put(FacialPassConstants.KEY_REQUEST_FULLNAME, acsVerificationRequest.getFullName());
        }
        NewHashMap.put(FacialPassConstants.KEY_REQUEST_VISUAL_ID, acsVerificationRequest.getVisualId());
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        httpApiClientHolder.baseUrl = this.environment.getFacialAcsUrl();
        httpApiClientHolder.path = ACS_CHECK_PATH;
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = BaseResponse.class;
        return (BaseResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }
}
