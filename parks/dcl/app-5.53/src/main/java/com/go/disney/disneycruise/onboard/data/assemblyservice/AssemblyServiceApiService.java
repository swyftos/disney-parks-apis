package com.go.disney.disneycruise.onboard.data.assemblyservice;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.data.guest.model.GuestCapabilities;
import com.go.disney.disneycruise.onboard.model.AcceptanceResponse;
import com.go.disney.disneycruise.onboard.model.AssemblyStationCheckInRequestBody;
import com.go.disney.disneycruise.onboard.model.DisneyUnchartedAdventureLearnMore;
import com.go.disney.disneycruise.onboard.model.LearnMoreResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandFirmwareUpdateResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandGuidePageResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandLandingPageResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import com.go.disney.disneycruise.onboard.model.MusterDrillLandingPageResponse;
import com.go.disney.disneycruise.onboard.model.MusterDrillStation;
import com.go.disney.disneycruise.onboard.model.PartySelectRequestBody;
import com.go.disney.disneycruise.onboard.model.RecognitionModel;
import com.go.disney.disneycruise.onboard.model.TransactionalPin;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import com.go.disney.disneycruise.onboard.model.folio.FolioResponse;
import com.go.disney.disneycruise.onboard.model.folio.GratuityAddRequest;
import com.go.disney.disneycruise.onboard.model.folio.GratuityAddResponse;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsRequest;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.onboard.model.more.MoreScreenContent;
import com.go.disney.disneycruise.onboard.model.paymentmethod.ResponsePaymentMethodModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Url;

/* JADX INFO: compiled from: AssemblyServiceApiService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J,\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u000fH'J\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cJ(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cJ(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cJ(\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cJ\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J$\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\u0006H'J,\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010)\u001a\u00020*H'J(\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cJ*\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010\u001cJ2\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u00101\u001a\u000202H§@¢\u0006\u0002\u00103J\"\u00104\u001a\b\u0012\u0004\u0012\u0002050\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J,\u00106\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u00107\u001a\u000208H'J(\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cJ2\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u00107\u001a\u000208H§@¢\u0006\u0002\u0010<J(\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J(\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cJ(\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cJ2\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010D\u001a\u00020EH§@¢\u0006\u0002\u0010FJ(\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\u001a2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006IÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiService;", "", "getHomeScreenContentInfo", "Lretrofit2/Call;", "Lcom/go/disney/disneycruise/home/HomeScreenContent;", "path", "", "authorization", "getVirtualGuestServiceContacts", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo;", "getVirtualQueue", "Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "joinQueue", "", "partySelectRequestBody", "Lcom/go/disney/disneycruise/onboard/model/PartySelectRequestBody;", "leaveQueue", "getRotationalDiningLearnMore", "Lcom/go/disney/disneycruise/onboard/model/LearnMoreResponse;", "fetchMusterDrillContent", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation;", "getGuestFolioDownload", "Lokhttp3/ResponseBody;", "fetchAssemblyDrillContent", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse;", "fetchAssemblyMagicBandGuideContent", "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAssemblyMagicBandContent", "Lcom/go/disney/disneycruise/onboard/model/MagicBandLandingPageResponse;", "fetchAssemblyMagicBandFirmwareUpdate", "Lcom/go/disney/disneycruise/onboard/model/MagicBandFirmwareUpdateResponse;", "fetchAssemblyMagicBandFirmwareUpdateFile", "fetchAssemblyMagicBandUpdateMediaInformation", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "downloadAssemblyModel", "fetchDownloadModelInfo", "Lcom/go/disney/disneycruise/onboard/model/RecognitionModel;", "etag", "checkInMusterDill", "assemblyStationCheckInRequestBody", "Lcom/go/disney/disneycruise/onboard/model/AssemblyStationCheckInRequestBody;", "getFolioOrders", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioResponse;", "getMoreScreenContent", "Lcom/go/disney/disneycruise/onboard/model/more/MoreScreenContent;", "addFolioOrderGratuities", "Lcom/go/disney/disneycruise/onboard/model/folio/GratuityAddResponse;", "gratuityAddRequest", "Lcom/go/disney/disneycruise/onboard/model/folio/GratuityAddRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/GratuityAddRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestCapabilities", "Lcom/go/disney/disneycruise/onboard/data/guest/model/GuestCapabilities;", "createPin", "transactionalPin", "Lcom/go/disney/disneycruise/onboard/model/TransactionalPin;", "getPaymentsMethod", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/ResponsePaymentMethodModel;", "validatePin", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/TransactionalPin;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAcceptance", "", "Lcom/go/disney/disneycruise/onboard/model/AcceptanceResponse;", "getMinorPermissions", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "setAcceptance", "setMinorPermissions", "childPermissionsRequest", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDisneyUnchartedAdventureLearnMore", "Lcom/go/disney/disneycruise/onboard/model/DisneyUnchartedAdventureLearnMore;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface AssemblyServiceApiService {
    @POST
    Object addFolioOrderGratuities(@Url String str, @Header("Authorization") String str2, @Body GratuityAddRequest gratuityAddRequest, Continuation<? super Response<GratuityAddResponse>> continuation);

    @PUT
    Call<Unit> checkInMusterDill(@Url String path, @Header("Authorization") String authorization, @Body AssemblyStationCheckInRequestBody assemblyStationCheckInRequestBody);

    @PUT
    Call<ResponseBody> createPin(@Url String path, @Header("Authorization") String authorization, @Body TransactionalPin transactionalPin);

    @GET
    Call<ResponseBody> downloadAssemblyModel(@Url String path);

    @GET
    Call<MusterDrillLandingPageResponse> fetchAssemblyDrillContent(@Url String path, @Header("Authorization") String authorization);

    @GET
    Object fetchAssemblyMagicBandContent(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<MagicBandLandingPageResponse>> continuation);

    @GET
    Object fetchAssemblyMagicBandFirmwareUpdate(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<MagicBandFirmwareUpdateResponse>> continuation);

    @GET
    Object fetchAssemblyMagicBandFirmwareUpdateFile(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<ResponseBody>> continuation);

    @GET
    Object fetchAssemblyMagicBandGuideContent(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<MagicBandGuidePageResponse>> continuation);

    @GET
    Object fetchAssemblyMagicBandUpdateMediaInformation(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<MagicBandUpdateMediaInformationResponse>> continuation);

    @GET
    Call<RecognitionModel> fetchDownloadModelInfo(@Url String path, @Header("If-None-Match") String etag);

    @GET
    Call<MusterDrillStation> fetchMusterDrillContent(@Url String path, @Header("Authorization") String authorization);

    @GET
    Call<List<AcceptanceResponse>> getAcceptance(@Url String path, @Header("Authorization") String authorization);

    @GET
    Object getDisneyUnchartedAdventureLearnMore(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<DisneyUnchartedAdventureLearnMore>> continuation);

    @GET
    Object getFolioOrders(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<FolioResponse>> continuation);

    @GET
    Call<GuestCapabilities> getGuestCapabilities(@Url String path, @Header("Authorization") String authorization);

    @GET
    Call<ResponseBody> getGuestFolioDownload(@Url String path, @Header("Authorization") String authorization);

    @GET
    Call<HomeScreenContent> getHomeScreenContentInfo(@Url String path, @Header("Authorization") String authorization);

    @GET
    Object getMinorPermissions(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<MinorPermissionContentInfo>> continuation);

    @GET
    Object getMoreScreenContent(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<MoreScreenContent>> continuation);

    @GET
    Object getPaymentsMethod(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<ResponsePaymentMethodModel>> continuation);

    @GET
    Call<LearnMoreResponse> getRotationalDiningLearnMore(@Url String path);

    @GET
    Call<VirtualGuestServicesInfo> getVirtualGuestServiceContacts(@Url String path, @Header("Authorization") String authorization);

    @GET
    Call<VirtualQueue> getVirtualQueue(@Url String path, @Header("Authorization") String authorization);

    @PUT
    Call<Unit> joinQueue(@Url String path, @Header("Authorization") String authorization, @Body PartySelectRequestBody partySelectRequestBody);

    @DELETE
    Call<Unit> leaveQueue(@Url String path, @Header("Authorization") String authorization);

    @PUT
    Object setAcceptance(@Url String str, @Header("Authorization") String str2, Continuation<? super Response<ResponseBody>> continuation);

    @PUT
    Object setMinorPermissions(@Url String str, @Header("Authorization") String str2, @Body ChildPermissionsRequest childPermissionsRequest, Continuation<? super Response<ResponseBody>> continuation);

    @POST
    Object validatePin(@Url String str, @Header("Authorization") String str2, @Body TransactionalPin transactionalPin, Continuation<? super Response<ResponseBody>> continuation);
}
