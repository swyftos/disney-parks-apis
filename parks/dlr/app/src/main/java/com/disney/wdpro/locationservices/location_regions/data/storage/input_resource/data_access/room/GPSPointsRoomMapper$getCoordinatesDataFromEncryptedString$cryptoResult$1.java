package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room;

import android.util.Base64;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.AESCryptoWorker;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoResult;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoResult;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoResult;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GPSPointsRoomMapper$getCoordinatesDataFromEncryptedString$cryptoResult$1", f = "GPSPointsRoomMapper.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class GPSPointsRoomMapper$getCoordinatesDataFromEncryptedString$cryptoResult$1 extends SuspendLambda implements Function2<p0, Continuation<? super CryptoResult<? extends byte[]>>, Object> {
    final /* synthetic */ String $secret;
    int label;
    final /* synthetic */ GPSPointsRoomMapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GPSPointsRoomMapper$getCoordinatesDataFromEncryptedString$cryptoResult$1(GPSPointsRoomMapper gPSPointsRoomMapper, String str, Continuation<? super GPSPointsRoomMapper$getCoordinatesDataFromEncryptedString$cryptoResult$1> continuation) {
        super(2, continuation);
        this.this$0 = gPSPointsRoomMapper;
        this.$secret = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GPSPointsRoomMapper$getCoordinatesDataFromEncryptedString$cryptoResult$1(this.this$0, this.$secret, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        AESCryptoWorker aESCryptoWorker = this.this$0.aesCryptoWorker;
        Key key = this.this$0.keyStoreManager.getKey();
        IvParameterSpec fixedIV = this.this$0.keyStoreManager.getFixedIV();
        byte[] bArrDecode = Base64.decode(this.$secret, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        this.label = 1;
        Object objDecrypt = aESCryptoWorker.decrypt(key, fixedIV, bArrDecode, this);
        return objDecrypt == coroutine_suspended ? coroutine_suspended : objDecrypt;
    }

    public final Object invoke(p0 p0Var, Continuation<? super CryptoResult<byte[]>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
