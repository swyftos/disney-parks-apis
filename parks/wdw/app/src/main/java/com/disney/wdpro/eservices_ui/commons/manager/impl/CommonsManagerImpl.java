package com.disney.wdpro.eservices_ui.commons.manager.impl;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClient;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.utils.FileSaverUtil;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.facility.model.Facility;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import gp.v;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import oo.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/impl/CommonsManagerImpl;", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClient;", "roomDetailsApiClient", "Loo/m;", "facilityRepository", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClient;Loo/m;Lcom/disney/wdpro/facilityui/manager/m;Landroid/content/Context;)V", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "facilityId", RoomDetailsApiClientImpl.QUERY_PARAM_HOTEL_CODE, "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$RoomDetailsEvent;", "fetchRoomDetails", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$RoomDetailsEvent;", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$FinderItemEvent;", "getFinderItem", "(Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$FinderItemEvent;", "url", "filename", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "downloadFileSync", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClient;", "Loo/m;", "Lcom/disney/wdpro/facilityui/manager/m;", "Landroid/content/Context;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class CommonsManagerImpl implements CommonsManager {

    @NotNull
    private final Context context;

    @NotNull
    private final m facilityRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @NotNull
    private final RoomDetailsApiClient roomDetailsApiClient;

    @Inject
    public CommonsManagerImpl(@NotNull RoomDetailsApiClient roomDetailsApiClient, @NotNull m mVar, @NotNull com.disney.wdpro.facilityui.manager.m mVar2, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(roomDetailsApiClient, "roomDetailsApiClient");
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mVar2, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.roomDetailsApiClient = roomDetailsApiClient;
        this.facilityRepository = mVar;
        this.facilityTypeContainer = mVar2;
        this.context = context;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.manager.CommonsManager
    @Nullable
    public Object downloadFileSync(@Nullable String str, @Nullable final String str2, @NotNull Continuation<? super Result<String>> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            safeContinuation.resumeWith(kotlin.Result.constructor-impl(new Result.Failure(new IOException("Url or filename can not be empty."))));
        } else {
            try {
                Callback callback = new Callback() { // from class: com.disney.wdpro.eservices_ui.commons.manager.impl.CommonsManagerImpl$downloadFileSync$2$callback$1
                    public void onFailure(Call call, IOException e) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(e, "e");
                        e.printStackTrace();
                        Continuation<Result<String>> continuation2 = safeContinuation;
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        continuation2.resumeWith(kotlin.Result.constructor-impl(new Result.Failure(e)));
                    }

                    public void onResponse(Call call, Response response) {
                        byte[] bArrBytes;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        ResponseBody responseBodyBody = response.body();
                        if (responseBodyBody == null || (bArrBytes = responseBodyBody.bytes()) == null) {
                            bArrBytes = new byte[1];
                        }
                        String strSaveFile = FileSaverUtil.INSTANCE.saveFile(this.context, bArrBytes, str2);
                        if (strSaveFile != null) {
                            Continuation<Result<String>> continuation2 = safeContinuation;
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            continuation2.resumeWith(kotlin.Result.constructor-impl(new Result.Success(strSaveFile)));
                        }
                    }
                };
                Request.Builder builderUrl = new Request.Builder().url(str);
                Request requestBuild = builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl);
                OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().build();
                (okHttpClientBuild == null ? okHttpClientBuild.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClientBuild, requestBuild)).enqueue(callback);
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                e.printStackTrace();
                new Result.Failure(e);
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.manager.CommonsManager
    @NotNull
    public CommonsManager.RoomDetailsEvent fetchRoomDetails(@Nullable String reservationNumber, @Nullable String facilityId, @Nullable String hotelCode) {
        CommonsManager.RoomDetailsEvent roomDetailsEvent = new CommonsManager.RoomDetailsEvent();
        if (reservationNumber == null || reservationNumber.length() == 0) {
            roomDetailsEvent.setException(new IllegalArgumentException("Reservation number cannot be null or empty"));
        }
        if ((facilityId == null || facilityId.length() == 0) && (hotelCode == null || hotelCode.length() == 0)) {
            roomDetailsEvent.setException(new IllegalArgumentException("Facility ID cannot be null or empty"));
        }
        if (roomDetailsEvent.getThrowable() == null) {
            try {
                RoomDetailsApiClient roomDetailsApiClient = this.roomDetailsApiClient;
                if (reservationNumber == null) {
                    reservationNumber = "";
                }
                roomDetailsEvent.setResult(roomDetailsApiClient.fetchRoomDetails(reservationNumber, facilityId, hotelCode));
            } catch (IOException e) {
                roomDetailsEvent.setException(e);
            }
        }
        return roomDetailsEvent;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.manager.CommonsManager
    @NotNull
    public CommonsManager.FinderItemEvent getFinderItem(@Nullable String facilityId) {
        Facility facilityFindWithId;
        CommonsManager.FinderItemEvent finderItemEvent = new CommonsManager.FinderItemEvent();
        if (facilityId != null && facilityId.length() != 0 && (facilityFindWithId = this.facilityRepository.findWithId(facilityId)) != null) {
            finderItemEvent.setResult(new v(facilityFindWithId, this.facilityTypeContainer.d(facilityFindWithId)));
        }
        return finderItemEvent;
    }
}
