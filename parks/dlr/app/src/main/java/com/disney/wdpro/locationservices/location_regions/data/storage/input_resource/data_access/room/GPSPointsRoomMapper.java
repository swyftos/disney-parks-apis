package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room;

import android.util.Base64;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.CoordinatesData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GPSPointData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestIDTypeData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestLocationsData;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.AESCryptoWorker;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoResult;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0014\u001a\u00020\u0004H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GPSPointsRoomMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataMapper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationEntity;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestLocationsData;", "gson", "Lcom/google/gson/Gson;", "keyStoreManager", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", "aesCryptoWorker", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker;", "<init>", "(Lcom/google/gson/Gson;Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker;)V", "mapToData", "obj", "getCoordinatesDataFromEncryptedString", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/model/CoordinatesData;", "secret", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "mapFrom", "data", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGPSPointsRoomMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GPSPointsRoomMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GPSPointsRoomMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1563#2:97\n1634#2,3:98\n1563#2:101\n1634#2,3:102\n*S KotlinDebug\n*F\n+ 1 GPSPointsRoomMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GPSPointsRoomMapper\n*L\n23#1:97\n23#1:98,3\n65#1:101\n65#1:102,3\n*E\n"})
public final class GPSPointsRoomMapper implements DataMapper<List<? extends GuestLocationEntity>, GuestLocationsData> {

    @NotNull
    private final AESCryptoWorker aesCryptoWorker;

    @NotNull
    private final Gson gson;

    @NotNull
    private final KeyStoreManager keyStoreManager;

    public GPSPointsRoomMapper(@NotNull Gson gson, @NotNull KeyStoreManager keyStoreManager, @NotNull AESCryptoWorker aESCryptoWorker) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(keyStoreManager, "keyStoreManager");
        Intrinsics.checkNotNullParameter(aESCryptoWorker, "aesCryptoWorker");
        this.gson = gson;
        this.keyStoreManager = keyStoreManager;
        this.aesCryptoWorker = aESCryptoWorker;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final CoordinatesData getCoordinatesDataFromEncryptedString(String secret) throws Exception {
        CryptoResult cryptoResult = (CryptoResult) i.e(g1.a(), new GPSPointsRoomMapper$getCoordinatesDataFromEncryptedString$cryptoResult$1(this, secret, null));
        if (!(cryptoResult instanceof CryptoResult.Success)) {
            if (cryptoResult instanceof CryptoResult.Error) {
                throw ((CryptoResult.Error) cryptoResult).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        Gson gson = this.gson;
        byte[] bArr = (byte[]) ((CryptoResult.Success) cryptoResult).getData();
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        String str = new String(bArr, charset);
        Object objFromJson = gson == null ? gson.fromJson(str, CoordinatesData.class) : GsonInstrumentation.fromJson(gson, str, CoordinatesData.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (CoordinatesData) objFromJson;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    public /* bridge */ /* synthetic */ GuestLocationsData mapToData(List<? extends GuestLocationEntity> list) {
        return mapToData2((List<GuestLocationEntity>) list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    @NotNull
    public List<GuestLocationEntity> mapFrom(@NotNull GuestLocationsData data) throws Exception {
        Intrinsics.checkNotNullParameter(data, "data");
        List<GPSPointData> gpsPoints = data.getGpsPoints();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(gpsPoints, 10));
        for (GPSPointData gPSPointData : gpsPoints) {
            CryptoResult cryptoResult = (CryptoResult) i.e(g1.a(), new GPSPointsRoomMapper$mapFrom$1$cryptoResult$1(this, gPSPointData, null));
            if (!(cryptoResult instanceof CryptoResult.Success)) {
                if (cryptoResult instanceof CryptoResult.Error) {
                    throw ((CryptoResult.Error) cryptoResult).getException();
                }
                throw new NoWhenBranchMatchedException();
            }
            String strEncodeToString = Base64.encodeToString((byte[]) ((CryptoResult.Success) cryptoResult).getData(), 2);
            String uuid = gPSPointData.getUuid();
            String guestId = gPSPointData.getGuestId();
            GuestIDTypeData guestIDType = gPSPointData.getGuestIDType();
            float accuracyInMeters = gPSPointData.getAccuracyInMeters();
            float altitudeInMeters = gPSPointData.getAltitudeInMeters();
            Intrinsics.checkNotNull(strEncodeToString);
            arrayList.add(new GuestLocationEntity(uuid, guestId, guestIDType, accuracyInMeters, altitudeInMeters, strEncodeToString, gPSPointData.getCourseInDegreesFromNorth(), gPSPointData.getEventTimestamp(), gPSPointData.getSpeedInMetersPerSecond(), gPSPointData.getType(), gPSPointData.getVerticalAccuracyInMeters(), data.getUser(), data.getUserType()));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: mapToData, reason: avoid collision after fix types in other method */
    public GuestLocationsData mapToData2(@NotNull List<GuestLocationEntity> obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        List<GuestLocationEntity> list = obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (GuestLocationEntity guestLocationEntity : list) {
            arrayList.add(new GPSPointData(guestLocationEntity.getUuid(), guestLocationEntity.getGuestId(), guestLocationEntity.getGuestIDType(), guestLocationEntity.getAccuracyInMeters(), guestLocationEntity.getAltitudeInMeters(), getCoordinatesDataFromEncryptedString(guestLocationEntity.getEncryptedCoordinates()), guestLocationEntity.getCourseInDegreesFromNorth(), guestLocationEntity.getEventTimestamp(), guestLocationEntity.getSpeedInMetersPerSecond(), guestLocationEntity.getGpsPointType(), guestLocationEntity.getVerticalAccuracyInMeters()));
        }
        return new GuestLocationsData(arrayList, null, null, 6, null);
    }
}
