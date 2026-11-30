package com.disney.cruise.disneycruise.feature.dmuster.repositories;

import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillStatus;
import com.disney.cruise.disneycruise.manager.MusterDillLandingDatabaseHandler;
import com.disney.cruise.disneycruise.manager.MusterDrillFlowDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillLandingDeleteData;
import com.disney.cruise.disneycruise.manager.MusterDrillLandingPageDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillLearnMoreDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillScanSignDataProvider;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener;
import com.go.disney.disneycruise.onboard.model.MusterDrillLandingPageResponse;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import org.jivesoftware.smack.sasl.packet.SaslNonza;

/* JADX INFO: compiled from: MusterDrillRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001f\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012¢\u0006\u0004\b\u001f\u0010\u001dJ\u001b\u0010 \u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012¢\u0006\u0004\b \u0010\u001dJ\u001b\u0010!\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012¢\u0006\u0004\b!\u0010\u001dJ\u001b\u0010\"\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\"\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(¨\u0006)"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "", "Lcom/go/disney/disneycruise/onboard/data/muster/MusterDrillManager;", "musterDrillManager", "Lcom/disney/cruise/disneycruise/manager/MusterDrillLandingPageDataProvider;", "musterDrillLandingPageDataProvider", "Lcom/disney/cruise/disneycruise/manager/MusterDrillLearnMoreDataProvider;", "musterDrillLearnMoreDataProvider", "Lcom/disney/cruise/disneycruise/manager/MusterDrillFlowDataProvider;", "musterDrillFlowDataProvider", "Lcom/disney/cruise/disneycruise/manager/MusterDrillLandingDeleteData;", "musterDrillLandingDeleteData", "Lcom/disney/cruise/disneycruise/manager/MusterDrillScanSignDataProvider;", "musterDrillScanSignDataProvider", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/muster/MusterDrillManager;Lcom/disney/cruise/disneycruise/manager/MusterDrillLandingPageDataProvider;Lcom/disney/cruise/disneycruise/manager/MusterDrillLearnMoreDataProvider;Lcom/disney/cruise/disneycruise/manager/MusterDrillFlowDataProvider;Lcom/disney/cruise/disneycruise/manager/MusterDrillLandingDeleteData;Lcom/disney/cruise/disneycruise/manager/MusterDrillScanSignDataProvider;)V", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse;", SaslNonza.Response.ELEMENT, "Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "storeMusterDrillLandingContent", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse;Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;)V", "Lcom/go/disney/disneycruise/onboard/data/muster/OnMusterDrillListener;", "fetchMusterLandingContent", "(Lcom/go/disney/disneycruise/onboard/data/muster/OnMusterDrillListener;)V", "", "getMusterLandingData", "(Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;)V", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "getScanSignFlowData", "getMusterLearnMoreData", "getMusterMapData", "deleteData", "Lcom/go/disney/disneycruise/onboard/data/muster/MusterDrillManager;", "Lcom/disney/cruise/disneycruise/manager/MusterDrillLandingPageDataProvider;", "Lcom/disney/cruise/disneycruise/manager/MusterDrillLearnMoreDataProvider;", "Lcom/disney/cruise/disneycruise/manager/MusterDrillFlowDataProvider;", "Lcom/disney/cruise/disneycruise/manager/MusterDrillLandingDeleteData;", "Lcom/disney/cruise/disneycruise/manager/MusterDrillScanSignDataProvider;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusterDrillRepository {
    private final MusterDrillFlowDataProvider musterDrillFlowDataProvider;
    private final MusterDrillLandingDeleteData musterDrillLandingDeleteData;
    private final MusterDrillLandingPageDataProvider musterDrillLandingPageDataProvider;
    private final MusterDrillLearnMoreDataProvider musterDrillLearnMoreDataProvider;
    private final MusterDrillManager musterDrillManager;
    private final MusterDrillScanSignDataProvider musterDrillScanSignDataProvider;

    @Inject
    public MusterDrillRepository(MusterDrillManager musterDrillManager, MusterDrillLandingPageDataProvider musterDrillLandingPageDataProvider, MusterDrillLearnMoreDataProvider musterDrillLearnMoreDataProvider, MusterDrillFlowDataProvider musterDrillFlowDataProvider, MusterDrillLandingDeleteData musterDrillLandingDeleteData, MusterDrillScanSignDataProvider musterDrillScanSignDataProvider) {
        Intrinsics.checkNotNullParameter(musterDrillManager, "musterDrillManager");
        Intrinsics.checkNotNullParameter(musterDrillLandingPageDataProvider, "musterDrillLandingPageDataProvider");
        Intrinsics.checkNotNullParameter(musterDrillLearnMoreDataProvider, "musterDrillLearnMoreDataProvider");
        Intrinsics.checkNotNullParameter(musterDrillFlowDataProvider, "musterDrillFlowDataProvider");
        Intrinsics.checkNotNullParameter(musterDrillLandingDeleteData, "musterDrillLandingDeleteData");
        Intrinsics.checkNotNullParameter(musterDrillScanSignDataProvider, "musterDrillScanSignDataProvider");
        this.musterDrillManager = musterDrillManager;
        this.musterDrillLandingPageDataProvider = musterDrillLandingPageDataProvider;
        this.musterDrillLearnMoreDataProvider = musterDrillLearnMoreDataProvider;
        this.musterDrillFlowDataProvider = musterDrillFlowDataProvider;
        this.musterDrillLandingDeleteData = musterDrillLandingDeleteData;
        this.musterDrillScanSignDataProvider = musterDrillScanSignDataProvider;
    }

    public final void fetchMusterLandingContent(final OnMusterDrillListener<MusterDrillLandingPageResponse> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        deleteData(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository.fetchMusterLandingContent.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                onSuccess(bool.booleanValue());
            }

            public void onSuccess(boolean data) {
                MusterDrillManager musterDrillManager = MusterDrillRepository.this.musterDrillManager;
                final MusterDrillRepository musterDrillRepository = MusterDrillRepository.this;
                final OnMusterDrillListener<MusterDrillLandingPageResponse> onMusterDrillListener = listener;
                musterDrillManager.fetchMusterDrillLanding(new OnMusterDrillListener<MusterDrillLandingPageResponse>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository$fetchMusterLandingContent$1$onSuccess$1
                    @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
                    public void onSuccess(final MusterDrillLandingPageResponse response, Headers headers) {
                        MusterDrillRepository musterDrillRepository2 = musterDrillRepository;
                        final OnMusterDrillListener<MusterDrillLandingPageResponse> onMusterDrillListener2 = onMusterDrillListener;
                        musterDrillRepository2.storeMusterDrillLandingContent(response, new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository$fetchMusterLandingContent$1$onSuccess$1$onSuccess$1
                            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                            public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                                onSuccess(bool.booleanValue());
                            }

                            /* JADX WARN: Code duplicated, block: B:20:0x003c  */
                            public void onSuccess(boolean data2) {
                                boolean z;
                                MusterDrillLandingPageResponse.CheckInFlow checkInFlow;
                                MusterDrillLandingPageResponse.CheckInFlow checkInFlow2;
                                MusterDrillLandingPageResponse musterDrillLandingPageResponse = response;
                                if (Intrinsics.areEqual((musterDrillLandingPageResponse == null || (checkInFlow2 = musterDrillLandingPageResponse.getCheckInFlow()) == null) ? null : checkInFlow2.getStatus(), MusterDrillStatus.INCOMPLETE.getStatusString())) {
                                    z = true;
                                } else {
                                    MusterDrillLandingPageResponse musterDrillLandingPageResponse2 = response;
                                    if (Intrinsics.areEqual((musterDrillLandingPageResponse2 == null || (checkInFlow = musterDrillLandingPageResponse2.getCheckInFlow()) == null) ? null : checkInFlow.getStatus(), MusterDrillStatus.COMPLETE_NOW.getStatusString())) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                }
                                AppFlowControlPreferences.getInstance().shouldDownloadModelByStatus(z);
                                OnMusterDrillListener.onSuccess$default(onMusterDrillListener2, response, null, 2, null);
                            }

                            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                            public void onFailure(Exception e) {
                                OnMusterDrillListener.onFailed$default(onMusterDrillListener2, null, null, 3, null);
                            }
                        });
                    }

                    @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
                    public void onNoContent() {
                        onMusterDrillListener.onNoContent();
                    }

                    @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
                    public void onUnauthorized() {
                        onMusterDrillListener.onUnauthorized();
                    }

                    @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
                    public void onFailed(String errorCode, String url) {
                        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                        Intrinsics.checkNotNullParameter(url, "url");
                        OnMusterDrillListener.onFailed$default(onMusterDrillListener, null, null, 3, null);
                    }

                    @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
                    public void onInternalServerError() {
                        OnMusterDrillListener.onFailed$default(onMusterDrillListener, null, null, 3, null);
                    }
                });
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                OnMusterDrillListener.onFailed$default(listener, null, null, 3, null);
            }
        });
    }

    public final void getMusterLandingData(DatabaseCallback<String> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.musterDrillLandingPageDataProvider.executeTransaction(listener);
    }

    public final void getScanSignFlowData(DatabaseCallback<CheckInFlow> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.musterDrillFlowDataProvider.executeTransaction(listener);
    }

    public final void getMusterLearnMoreData(DatabaseCallback<String> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.musterDrillLearnMoreDataProvider.executeTransaction(listener);
    }

    public final void getMusterMapData(DatabaseCallback<CheckInFlow> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.musterDrillFlowDataProvider.executeTransaction(listener);
    }

    public final void deleteData(DatabaseCallback<Boolean> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.musterDrillLandingDeleteData.executeTransaction(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void storeMusterDrillLandingContent(MusterDrillLandingPageResponse response, DatabaseCallback<Boolean> listener) {
        new MusterDillLandingDatabaseHandler(response).executeTransaction(listener);
    }
}
