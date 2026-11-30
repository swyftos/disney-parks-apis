package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.dto.ActivationResponse;
import com.disney.wdpro.photopass.services.dto.EntitlementApiClientResponse;
import com.disney.wdpro.photopass.services.dto.EntitlementResponse;
import com.disney.wdpro.photopass.services.model.Activation;
import com.disney.wdpro.photopass.services.model.Entitlement;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import com.google.ar.core.ImageMetadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u00010B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010#J\u000f\u0010$\u001a\u00020\u0001H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0001H\u0016¢\u0006\u0004\b&\u0010%R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010*R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010,\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010/\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010-¨\u00061"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClientImpl;", "Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClient;", "Lcom/disney/wdpro/httpclient/y;", "oauthApiClient", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "servicesConfig", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "urlProvider", "Lcom/disney/wdpro/httpclient/authentication/f;", "oauthManager", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "formatHelper", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;)V", "Lcom/disney/wdpro/photopass/services/dto/ActivationResponse;", "payload", "Lcom/disney/wdpro/photopass/services/model/Activation;", "parseActivationResponse", "(Lcom/disney/wdpro/photopass/services/dto/ActivationResponse;)Lcom/disney/wdpro/photopass/services/model/Activation;", "", "getErrorMessage", "(Lcom/disney/wdpro/photopass/services/dto/ActivationResponse;)Ljava/lang/String;", "Lcom/disney/wdpro/photopass/services/dto/EntitlementResponse;", "Lcom/disney/wdpro/photopass/services/model/Entitlement;", "parseEntitlementResponse", "(Lcom/disney/wdpro/photopass/services/dto/EntitlementResponse;)Lcom/disney/wdpro/photopass/services/model/Entitlement;", "", "fetchEntitlements", "()Ljava/util/List;", "entitlementId", "Ljava/util/Date;", "startDate", "activateEntitlement", "(Ljava/lang/String;Ljava/util/Date;)Lcom/disney/wdpro/photopass/services/model/Activation;", "mediaId", "(Ljava/lang/String;)Lcom/disney/wdpro/photopass/services/model/Activation;", "noCache", "()Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClient;", "preload", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "MSL_INCLUDE_ALL_ENTITLEMENTS", "Ljava/lang/String;", "MSL_ENT_REQUEST", "MSL_ENT_ACTIVATION", "ActivationRequest", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementApiClientImpl.kt\ncom/disney/wdpro/photopass/services/apiclient/EntitlementApiClientImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1563#2:150\n1634#2,3:151\n1#3:154\n*S KotlinDebug\n*F\n+ 1 EntitlementApiClientImpl.kt\ncom/disney/wdpro/photopass/services/apiclient/EntitlementApiClientImpl\n*L\n59#1:150\n59#1:151,3\n*E\n"})
public final class EntitlementApiClientImpl implements EntitlementApiClient {

    @NotNull
    private final String MSL_ENT_ACTIVATION;

    @NotNull
    private final String MSL_ENT_REQUEST;

    @NotNull
    private final String MSL_INCLUDE_ALL_ENTITLEMENTS;

    @NotNull
    private PhotoPassFormatHelper formatHelper;

    @NotNull
    private y oauthApiClient;

    @NotNull
    private f oauthManager;

    @NotNull
    private PhotoPassServicesConfig servicesConfig;

    @NotNull
    private PhotoPassURLProvider urlProvider;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClientImpl$ActivationRequest;", "", "startDate", "", "<init>", "(Ljava/lang/String;)V", "getStartDate", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* data */ class ActivationRequest {

        @NotNull
        private final String startDate;

        public ActivationRequest(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "startDate");
            this.startDate = str;
        }

        public static /* synthetic */ ActivationRequest copy$default(ActivationRequest activationRequest, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = activationRequest.startDate;
            }
            return activationRequest.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final ActivationRequest copy(@NotNull String startDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            return new ActivationRequest(startDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActivationRequest) && Intrinsics.areEqual(this.startDate, ((ActivationRequest) other).startDate);
        }

        @NotNull
        public final String getStartDate() {
            return this.startDate;
        }

        public int hashCode() {
            return this.startDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivationRequest(startDate=" + this.startDate + ")";
        }
    }

    @Inject
    public EntitlementApiClientImpl(@NotNull y yVar, @NotNull PhotoPassServicesConfig photoPassServicesConfig, @NotNull PhotoPassURLProvider photoPassURLProvider, @NotNull f fVar, @NotNull PhotoPassFormatHelper photoPassFormatHelper) {
        Intrinsics.checkNotNullParameter(yVar, "oauthApiClient");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "servicesConfig");
        Intrinsics.checkNotNullParameter(photoPassURLProvider, "urlProvider");
        Intrinsics.checkNotNullParameter(fVar, "oauthManager");
        Intrinsics.checkNotNullParameter(photoPassFormatHelper, "formatHelper");
        this.oauthApiClient = yVar;
        this.servicesConfig = photoPassServicesConfig;
        this.urlProvider = photoPassURLProvider;
        this.oauthManager = fVar;
        this.formatHelper = photoPassFormatHelper;
        this.MSL_INCLUDE_ALL_ENTITLEMENTS = "X-Entitlements";
        this.MSL_ENT_REQUEST = "entitlement/%s/%s";
        this.MSL_ENT_ACTIVATION = "entitlement/%s/%s/%s";
    }

    private final String getErrorMessage(ActivationResponse activationResponse) {
        if (activationResponse.getErrorMessage().d()) {
            Object objC = activationResponse.getErrorMessage().c();
            Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
            return (String) objC;
        }
        if (!activationResponse.getErrorMsg().d()) {
            return "";
        }
        Object objC2 = activationResponse.getErrorMsg().c();
        Intrinsics.checkNotNullExpressionValue(objC2, "get(...)");
        return (String) objC2;
    }

    private final Activation parseActivationResponse(ActivationResponse payload) {
        String str = payload.getEntitlementId().d() ? (String) payload.getEntitlementId().c() : "";
        Intrinsics.checkNotNull(str);
        String str2 = payload.getErrorCode().d() ? (String) payload.getErrorCode().c() : "";
        Intrinsics.checkNotNull(str2);
        return new Activation(str, str2, getErrorMessage(payload), payload.getNewlyRedeemed());
    }

    private final Entitlement parseEntitlementResponse(EntitlementResponse payload) {
        Date date;
        Date dateApplyInputDateFormat;
        Date dateApplyInputDateFormat2;
        String entitlementId = payload.getEntitlementId();
        String entitlementType = payload.getEntitlementType();
        if (payload.getPurchaseDateTime().d()) {
            PhotoPassFormatHelper photoPassFormatHelper = this.formatHelper;
            Object objC = payload.getPurchaseDateTime().c();
            Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
            date = photoPassFormatHelper.applyInputDateFormat((String) objC);
        } else {
            date = new Date();
        }
        Date dateApplyInputDateFormat3 = null;
        if (payload.getCaptureDate().d()) {
            PhotoPassFormatHelper photoPassFormatHelper2 = this.formatHelper;
            Object objC2 = payload.getCaptureDate().c();
            Intrinsics.checkNotNullExpressionValue(objC2, "get(...)");
            dateApplyInputDateFormat = photoPassFormatHelper2.applyInputDateFormat((String) objC2);
        } else {
            dateApplyInputDateFormat = null;
        }
        if (payload.getStartDateTime().d()) {
            PhotoPassFormatHelper photoPassFormatHelper3 = this.formatHelper;
            Object objC3 = payload.getStartDateTime().c();
            Intrinsics.checkNotNullExpressionValue(objC3, "get(...)");
            dateApplyInputDateFormat2 = photoPassFormatHelper3.applyInputDateFormat((String) objC3);
        } else {
            dateApplyInputDateFormat2 = null;
        }
        if (payload.getEndDateTime().d()) {
            PhotoPassFormatHelper photoPassFormatHelper4 = this.formatHelper;
            Object objC4 = payload.getEndDateTime().c();
            Intrinsics.checkNotNullExpressionValue(objC4, "get(...)");
            dateApplyInputDateFormat3 = photoPassFormatHelper4.applyInputDateFormat((String) objC4);
        }
        String str = payload.getGuestTypeOnEntitlement().d() ? (String) payload.getGuestTypeOnEntitlement().c() : "";
        Intrinsics.checkNotNull(str);
        return new Entitlement(entitlementId, entitlementType, date, dateApplyInputDateFormat, dateApplyInputDateFormat2, dateApplyInputDateFormat3, str, payload.getStatus());
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.EntitlementApiClient
    @NotNull
    public Activation activateEntitlement(@NotNull String entitlementId, @Nullable Date startDate) {
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        l.d dVarD = y.a.d(this.oauthApiClient.e(this.urlProvider.getPhotoPassServiceUrl(), ActivationResponse.class), (List) null, 1, (Object) null);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PhotoPassConstants.CONVERSATION_ID_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarD.t(PhotoPassConstants.CONVERSATION_ID, str).m();
        dVarD.w(new j.b());
        dVarD.y(new h.a(new i()));
        String str2 = String.format(this.MSL_ENT_ACTIVATION, Arrays.copyOf(new Object[]{"activate", k0.f(this.oauthManager.getUserSwid()), entitlementId}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarD.f(str2);
        dVarD.t(PhotoPassConstants.APP_IDENTIFIER, this.servicesConfig.getParkAffiliation().getAppId());
        if (startDate != null) {
            dVarD.p(new ActivationRequest(this.formatHelper.applyActivationDateFormat(startDate)));
        }
        dVarD.toString();
        Object objC = dVarD.i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return parseActivationResponse((ActivationResponse) objC);
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.EntitlementApiClient
    @NotNull
    public List<Entitlement> fetchEntitlements() {
        l.d dVarD = y.a.d(this.oauthApiClient.c(this.urlProvider.getPhotoPassServiceUrl(), EntitlementApiClientResponse.class), (List) null, 1, (Object) null);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PhotoPassConstants.CONVERSATION_ID_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarD.t(PhotoPassConstants.CONVERSATION_ID, str).m();
        dVarD.w(new j.b());
        dVarD.y(new h.a(new i()));
        String str2 = String.format(this.MSL_ENT_REQUEST, Arrays.copyOf(new Object[]{this.servicesConfig.getParkAffiliation().getPark(), k0.f(this.oauthManager.getUserSwid())}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarD.f(str2);
        dVarD.t(PhotoPassConstants.APP_IDENTIFIER, this.servicesConfig.getParkAffiliation().getAppId());
        dVarD.t(this.MSL_INCLUDE_ALL_ENTITLEMENTS, "true");
        dVarD.toString();
        f0 f0VarI = dVarD.i();
        if (f0VarI.d() != 200) {
            return CollectionsKt.emptyList();
        }
        List<EntitlementResponse> entitlements = ((EntitlementApiClientResponse) f0VarI.c()).getEntitlements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entitlements, 10));
        Iterator<T> it = entitlements.iterator();
        while (it.hasNext()) {
            arrayList.add(parseEntitlementResponse((EntitlementResponse) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public EntitlementApiClient m15noCache() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public EntitlementApiClient m16preload() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.EntitlementApiClient
    @NotNull
    public Activation activateEntitlement(@NotNull String mediaId) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        l.d dVarD = y.a.d(this.oauthApiClient.d(this.urlProvider.getPhotoPassServiceUrl(), ActivationResponse.class), (List) null, 1, (Object) null);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PhotoPassConstants.CONVERSATION_ID_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarD.t(PhotoPassConstants.CONVERSATION_ID, str).m();
        dVarD.w(new j.b());
        dVarD.y(new h.a(new i()));
        String str2 = String.format(this.MSL_ENT_ACTIVATION, Arrays.copyOf(new Object[]{"activate", k0.f(this.oauthManager.getUserSwid()), mediaId}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarD.f(str2);
        dVarD.t(PhotoPassConstants.APP_IDENTIFIER, this.servicesConfig.getParkAffiliation().getAppId());
        dVarD.toString();
        Object objC = dVarD.i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return parseActivationResponse((ActivationResponse) objC);
    }
}
