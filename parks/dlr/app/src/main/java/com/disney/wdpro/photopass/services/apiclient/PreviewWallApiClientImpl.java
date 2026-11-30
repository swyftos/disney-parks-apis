package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.dto.PreviewWallApiClientResponse;
import com.disney.wdpro.photopass.services.dto.PreviewWallGuestPhotoSelections;
import com.disney.wdpro.photopass.services.dto.PreviewWallMediaResponse;
import com.disney.wdpro.photopass.services.dto.PreviewWallResponse;
import com.disney.wdpro.photopass.services.model.PreviewWall;
import com.disney.wdpro.photopass.services.model.PreviewWallApiClientPut;
import com.disney.wdpro.photopass.services.model.PreviewWallMedia;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001cR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClientImpl;", "Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;", "Lcom/disney/wdpro/httpclient/y;", "oauthApiClient", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "urlProvider", "Lcom/disney/wdpro/httpclient/authentication/f;", "oauthManager", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/photopass/services/dto/PreviewWallResponse;", "wallResponse", "Lcom/disney/wdpro/photopass/services/model/PreviewWall;", "transformPreviewWall", "(Lcom/disney/wdpro/photopass/services/dto/PreviewWallResponse;)Lcom/disney/wdpro/photopass/services/model/PreviewWall;", "Lcom/disney/wdpro/photopass/services/dto/PreviewWallMediaResponse;", "wallMediaResponse", "Lcom/disney/wdpro/photopass/services/model/PreviewWallMedia;", "transformPreviewWallMedia", "(Lcom/disney/wdpro/photopass/services/dto/PreviewWallMediaResponse;)Lcom/disney/wdpro/photopass/services/model/PreviewWallMedia;", "", "fetchPreviewWall", "()Ljava/util/List;", "guestPhotoSelections", "", "submitGuestPhotoSelectionsPreviewWall", "(Lcom/disney/wdpro/photopass/services/model/PreviewWall;)Z", "noCache", "()Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;", "preload", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "Lcom/disney/wdpro/httpclient/authentication/f;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nPreviewWallApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewWallApiClientImpl.kt\ncom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClientImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1563#2:97\n1634#2,3:98\n1563#2:101\n1634#2,3:102\n*S KotlinDebug\n*F\n+ 1 PreviewWallApiClientImpl.kt\ncom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClientImpl\n*L\n48#1:97\n48#1:98,3\n86#1:101\n86#1:102,3\n*E\n"})
public final class PreviewWallApiClientImpl implements PreviewWallApiClient {

    @NotNull
    private y oauthApiClient;

    @NotNull
    private f oauthManager;

    @NotNull
    private PhotoPassURLProvider urlProvider;

    @Inject
    public PreviewWallApiClientImpl(@NotNull y yVar, @NotNull PhotoPassURLProvider photoPassURLProvider, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(yVar, "oauthApiClient");
        Intrinsics.checkNotNullParameter(photoPassURLProvider, "urlProvider");
        Intrinsics.checkNotNullParameter(fVar, "oauthManager");
        this.oauthApiClient = yVar;
        this.urlProvider = photoPassURLProvider;
        this.oauthManager = fVar;
    }

    private final PreviewWall transformPreviewWall(PreviewWallResponse wallResponse) {
        String groupId = wallResponse.getGroupId();
        String park = wallResponse.getPark();
        String attraction = wallResponse.getAttraction();
        String stockImageUri = wallResponse.getStockImageUri();
        boolean hasVideo = wallResponse.getHasVideo();
        List<PreviewWallMediaResponse> previewWallMediaResponse = wallResponse.getPreviewWallMediaResponse();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(previewWallMediaResponse, 10));
        Iterator<T> it = previewWallMediaResponse.iterator();
        while (it.hasNext()) {
            arrayList.add(transformPreviewWallMedia((PreviewWallMediaResponse) it.next()));
        }
        return new PreviewWall(groupId, park, attraction, stockImageUri, hasVideo, arrayList);
    }

    private final PreviewWallMedia transformPreviewWallMedia(PreviewWallMediaResponse wallMediaResponse) {
        return new PreviewWallMedia(wallMediaResponse.getBundleId(), wallMediaResponse.getConfirm(), wallMediaResponse.getCaptureDate(), wallMediaResponse.getThumbUri(), wallMediaResponse.getMediumUri(), wallMediaResponse.getStatus());
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClient
    @NotNull
    public List<PreviewWall> fetchPreviewWall() {
        List<PreviewWall> listEmptyList = CollectionsKt.emptyList();
        l.d dVarD = y.a.d(this.oauthApiClient.c(this.urlProvider.getPhotoPassBaseServiceUrl(), PreviewWallApiClientResponse.class), (List) null, 1, (Object) null);
        dVarD.d();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PhotoPassConstants.CONVERSATION_ID_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarD.t(PhotoPassConstants.CONVERSATION_ID, str);
        dVarD.t(PhotoPassConstants.ACCEPT_LANGUAGE, Locale.getDefault().toString());
        dVarD.f("business-microservice");
        dVarD.f(PhotoPassConstants.PREVIEW_WALL);
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{k0.f(this.oauthManager.getUserSwid())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarD.f(str2);
        dVarD.y(new h.a(new i()));
        f0 f0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        if (f0VarI.d() != 200) {
            return listEmptyList;
        }
        List<PreviewWallResponse> previewWallResponse = ((PreviewWallApiClientResponse) f0VarI.c()).getPreviewWallResponse();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(previewWallResponse, 10));
        Iterator<T> it = previewWallResponse.iterator();
        while (it.hasNext()) {
            arrayList.add(transformPreviewWall((PreviewWallResponse) it.next()));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClient
    public boolean submitGuestPhotoSelectionsPreviewWall(@NotNull PreviewWall guestPhotoSelections) {
        Intrinsics.checkNotNullParameter(guestPhotoSelections, "guestPhotoSelections");
        l.d dVarD = y.a.d(this.oauthApiClient.e(this.urlProvider.getPhotoPassBaseServiceUrl(), PreviewWallGuestPhotoSelections.class), (List) null, 1, (Object) null);
        dVarD.d();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PhotoPassConstants.CONVERSATION_ID_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarD.t(PhotoPassConstants.CONVERSATION_ID, str);
        dVarD.t(PhotoPassConstants.ACCEPT_LANGUAGE, Locale.getDefault().toString());
        dVarD.f("business-microservice");
        dVarD.f(PhotoPassConstants.PREVIEW_WALL);
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{k0.f(this.oauthManager.getUserSwid())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarD.f(str2);
        dVarD.y(new h.a(new i()));
        dVarD.m().p(new PreviewWallApiClientPut(CollectionsKt.listOf(guestPhotoSelections)));
        f0 f0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        if (f0VarI.d() == 200) {
            return ((PreviewWallGuestPhotoSelections) f0VarI.c()).getSuccess();
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public PreviewWallApiClient m27noCache() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public PreviewWallApiClient m28preload() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }
}
