package com.disney.wdpro.facilityui.manager;

import android.text.TextUtils;
import com.disney.wdpro.facility.business.FavoriteFacetGroupDecoder;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facilityui.model.FavoriteResult;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.gson.Gson;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FavoriteManagerImpl implements FavoriteManager {
    private static final String FAVORITE_CATEGORY = "/resource-assembler-platform/favorite/finderFavoriteCategory";
    private final AuthenticationManager authenticationManager;
    private final FacilityEnvironment environment;
    private FavoriteFacetGroupDecoder favoriteFacetGroupDecoder;
    private final OAuthApiClient httpApiClient;

    public static /* synthetic */ void $r8$lambda$CT2SAUyTdHHJCyITaJqinuNnDXs(FavoriteManagerImpl favoriteManagerImpl, boolean z, FavoriteManager.FavoriteInfoEvent favoriteInfoEvent) {
        favoriteManagerImpl.getClass();
        if (!z || favoriteInfoEvent.getPayload() == null) {
            return;
        }
        String json = new Gson().toJson(favoriteInfoEvent.getPayload().getData().getFacetBO());
        if (TextUtils.isEmpty(json)) {
            return;
        }
        try {
            favoriteManagerImpl.favoriteFacetGroupDecoder.decode(new ByteArrayInputStream(json.getBytes()), null);
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    @Inject
    public FavoriteManagerImpl(OAuthApiClient oAuthApiClient, AuthenticationManager authenticationManager, FacilityEnvironment facilityEnvironment, FavoriteFacetGroupDecoder favoriteFacetGroupDecoder) {
        this.httpApiClient = oAuthApiClient;
        this.authenticationManager = authenticationManager;
        this.environment = facilityEnvironment;
        this.favoriteFacetGroupDecoder = favoriteFacetGroupDecoder;
    }

    @Override // com.disney.wdpro.facilityui.manager.FavoriteManager
    public FavoriteManager.FavoriteInfoEvent getFavoriteIds(final boolean z) {
        final FavoriteManager.FavoriteInfoEvent favoriteInfoEvent = new FavoriteManager.FavoriteInfoEvent();
        try {
            favoriteInfoEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + FAVORITE_CATEGORY, FavoriteResult.class).withGuestAuthentication().withHeader("x-guest-id", this.authenticationManager.getUserSwid()).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            favoriteInfoEvent.setCheckEmpty(z);
        } catch (IOException e) {
            favoriteInfoEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
        }
        CompletableFuture.runAsync(new Runnable() { // from class: com.disney.wdpro.facilityui.manager.FavoriteManagerImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FavoriteManagerImpl.$r8$lambda$CT2SAUyTdHHJCyITaJqinuNnDXs(this.f$0, z, favoriteInfoEvent);
            }
        });
        return favoriteInfoEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FavoriteManager
    public FavoriteManager.FinderListFavoriteRefreshEvent sendFinderListFavoriteRefreshEvent(boolean z) {
        return new FavoriteManager.FinderListFavoriteRefreshEvent(z);
    }
}
