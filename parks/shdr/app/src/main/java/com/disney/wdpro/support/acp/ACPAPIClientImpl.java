package com.disney.wdpro.support.acp;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.support.acp.model.ACPData;
import com.disney.wdpro.support.dataservice.ACPEnvironment;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.persistence.PersistenceManager;
import com.disney.wdpro.support.util.VdmUtils;
import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ACPAPIClientImpl implements ACPAPIClient {
    private final String acpUrl;
    private final ACPUtils acpUtils;
    private final Context context;
    private final String glimmerAcpUrl;
    private final OAuthApiClient httpApiClient;
    private final PersistenceManager persistenceManager;
    private final Vendomatic vendomatic;
    private final String zootopiaAcpUrl;

    /* JADX INFO: renamed from: $r8$lambda$b_VcuSayGHGdQPSa-_2DeWzeo8g, reason: not valid java name */
    public static /* synthetic */ Unit m2723$r8$lambda$b_VcuSayGHGdQPSa_2DeWzeo8g(ACPAPIClientImpl aCPAPIClientImpl, ACPData aCPData) {
        aCPAPIClientImpl.parseAndSaveZootopiaACPData(new ACPData[]{aCPData});
        return null;
    }

    /* JADX INFO: renamed from: $r8$lambda$mAZF5axmJfKCQw-WgkSCvmCJjTk, reason: not valid java name */
    public static /* synthetic */ Unit m2724$r8$lambda$mAZF5axmJfKCQwWgkSCvmCJjTk(Throwable th) {
        return null;
    }

    public static /* synthetic */ Unit $r8$lambda$rGVvt1YKPuL6x0_59VJQLD9aCVk(Throwable th) {
        return null;
    }

    public static /* synthetic */ Unit $r8$lambda$u5DhomfcRXNdLGbCo4o0krw0SLQ(ACPAPIClientImpl aCPAPIClientImpl, ACPData aCPData) {
        aCPAPIClientImpl.parseAndSaveData(new ACPData[]{aCPData});
        return null;
    }

    @Inject
    public ACPAPIClientImpl(OAuthApiClient oAuthApiClient, PersistenceManager persistenceManager, ACPEnvironment aCPEnvironment, Context context, Vendomatic vendomatic, ACPUtils aCPUtils) {
        this.httpApiClient = oAuthApiClient;
        this.persistenceManager = persistenceManager;
        this.acpUrl = aCPEnvironment.getACPUrl();
        this.context = context;
        this.acpUtils = aCPUtils;
        this.vendomatic = vendomatic;
        this.zootopiaAcpUrl = aCPEnvironment.getZootopiaACPUrl();
        this.glimmerAcpUrl = aCPEnvironment.getGlimmerAcpUrl();
    }

    private boolean isRecentlyData(ACPData aCPData, ACPData aCPData2) {
        if (aCPData.getUpdateDate() == null) {
            return false;
        }
        return !aCPData.getUpdateDate().equals(aCPData2.getUpdateDate());
    }

    private void parseAndSaveData(ACPData[] aCPDataArr) {
        if (aCPDataArr == null || aCPDataArr.length == 0) {
            return;
        }
        new Gson();
        for (ACPData aCPData : aCPDataArr) {
            if (aCPData.getProperties() != null && !TextUtils.isEmpty(aCPData.getProperties().getTitle())) {
                String str = aCPData.getProperties().getTitle() + ACPUtils.getLanguage();
                ACPData aCPData2 = (ACPData) this.persistenceManager.retrieveModelFromDiskWithoutSwid(str);
                if (aCPData2 == null || isRecentlyData(aCPData, aCPData2)) {
                    this.persistenceManager.writeModelToDiskWithoutSwid(str, aCPData);
                }
            }
        }
    }

    private void parseAndSaveZootopiaACPData(ACPData[] aCPDataArr) {
        if (aCPDataArr == null || aCPDataArr.length == 0) {
            return;
        }
        for (ACPData aCPData : aCPDataArr) {
            if (aCPData.getProperties() != null && !TextUtils.isEmpty(aCPData.getProperties().getTitle())) {
                String str = aCPData.getProperties().getTitle() + ACPUtils.getLanguage();
                ACPData aCPData2 = (ACPData) this.persistenceManager.retrieveModelFromDiskWithoutSwid(str);
                if (aCPData2 == null || isRecentlyData(aCPData, aCPData2) || aCPData2.isArGameToggle() != aCPData.isArGameToggle()) {
                    this.persistenceManager.writeModelToDiskWithoutSwid(str, aCPData);
                }
            }
        }
    }

    private void requestAcpData() {
        Preconditions.checkNotNull(this.httpApiClient);
        Preconditions.checkNotNull(this.acpUrl);
        try {
            parseAndSaveData((ACPData[]) this.httpApiClient.get(this.acpUrl + "?language=" + ACPUtils.getLanguage(), ACPData[].class).withPublicAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            PreferenceManager.getDefaultSharedPreferences(this.context).edit().putBoolean(SharedPreferenceUtility.ACP_RETRIEVED_KEY, true).commit();
            VdmUtils.INSTANCE.transferAndSaveWithAcp(this.acpUtils.getHiddenFacilities(), this.acpUtils.getVDMMigratedConfig(), this.vendomatic);
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    @Override // com.disney.wdpro.support.acp.ACPAPIClient
    public void retrieveACP() {
        retrieveZootopiaACP();
        retrieveGlimmerACP();
        requestAcpData();
    }

    @Override // com.disney.wdpro.support.acp.ACPAPIClient
    public void retrieveACPForWaitTime() {
        requestAcpData();
    }

    @Override // com.disney.wdpro.support.acp.ACPAPIClient
    public ACPAPIClient.AcpDataEvent retrieveACPWithResponse() {
        ACPAPIClient.AcpDataEvent acpDataEvent = new ACPAPIClient.AcpDataEvent();
        try {
            retrieveACP();
        } catch (Exception e) {
            acpDataEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
        }
        acpDataEvent.setResult(true);
        return acpDataEvent;
    }

    @Override // com.disney.wdpro.support.acp.ACPAPIClient
    public void retrieveGlimmerACP() {
        ZootopiaAcpRequestHelper.retrieveGlimmerACP(this.httpApiClient, this.glimmerAcpUrl, new Function1() { // from class: com.disney.wdpro.support.acp.ACPAPIClientImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ACPAPIClientImpl.$r8$lambda$u5DhomfcRXNdLGbCo4o0krw0SLQ(this.f$0, (ACPData) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.support.acp.ACPAPIClientImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ACPAPIClientImpl.$r8$lambda$rGVvt1YKPuL6x0_59VJQLD9aCVk((Throwable) obj);
            }
        });
    }

    @Override // com.disney.wdpro.support.acp.ACPAPIClient
    public void retrieveZootopiaACP() {
        ZootopiaAcpRequestHelper.retrieveZootopiaACP(this.httpApiClient, this.zootopiaAcpUrl, new Function1() { // from class: com.disney.wdpro.support.acp.ACPAPIClientImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ACPAPIClientImpl.m2723$r8$lambda$b_VcuSayGHGdQPSa_2DeWzeo8g(this.f$0, (ACPData) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.support.acp.ACPAPIClientImpl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ACPAPIClientImpl.m2724$r8$lambda$mAZF5axmJfKCQwWgkSCvmCJjTk((Throwable) obj);
            }
        });
    }
}
