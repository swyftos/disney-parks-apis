package com.disney.wdpro.my_plans_ui.presentation.analytics;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.my_plans_ui.NewRelicUtils;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.newrelic.agent.android.NewRelic;
import java.util.HashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0011H\u0016J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0011H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansNewRelicManager;", "", "authEnvironment", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "getAuthEnvironment", "()Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "setAuthEnvironment", "(Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;)V", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "EMPTY_STRING", "", "isTestingPurpose", "", "()Z", "setTestingPurpose", "(Z)V", "recordEECDetailScreenErrorDisplay", "", "uiEECItem", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "recordReservationCancelPhoneNumberType", "phoneType", "recordIndexOutOfBoundsException", "recordEECPlanFromCatchNotFound", EADetailsManagerImpl.PLAN_ID, "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MyPlansNewRelicManager {

    @NotNull
    private final String EMPTY_STRING;

    @NotNull
    private AuthEnvironment authEnvironment;

    @NotNull
    private AuthenticationManager authenticationManager;
    private boolean isTestingPurpose;

    @Inject
    public MyPlansNewRelicManager(@NotNull AuthEnvironment authEnvironment, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authEnvironment, "authEnvironment");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.authEnvironment = authEnvironment;
        this.authenticationManager = authenticationManager;
        this.EMPTY_STRING = "";
    }

    @NotNull
    public final AuthEnvironment getAuthEnvironment() {
        return this.authEnvironment;
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    /* JADX INFO: renamed from: isTestingPurpose, reason: from getter */
    public final boolean getIsTestingPurpose() {
        return this.isTestingPurpose;
    }

    public void recordEECDetailScreenErrorDisplay(@NotNull UIEECItem uiEECItem) {
        Intrinsics.checkNotNullParameter(uiEECItem, "uiEECItem");
        String authzClientId = this.authEnvironment.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        HashMap<String, Object> baseAttributes = NewRelicUtils.getBaseAttributes(NewRelicUtils.AttributeValue.ACTION_TYPE_SYSTEM_ERROR, authzClientId);
        NewRelicUtils newRelicUtils = NewRelicUtils.INSTANCE;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_SWID, userSwid);
        String id = uiEECItem.getId();
        if (id == null) {
            id = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_PLAN_ID, id);
        String facilityId = uiEECItem.getFacilityId();
        if (facilityId == null) {
            facilityId = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, "facilityId", facilityId);
        String name = uiEECItem.getName();
        if (name == null) {
            name = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_PLAN_NAME, name);
        String park = uiEECItem.getPark();
        if (park == null) {
            park = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_PARK_NAME, park);
        String land = uiEECItem.getLand();
        if (land == null) {
            land = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_LAND_NAME, land);
        if (this.isTestingPurpose) {
            return;
        }
        NewRelic.recordCustomEvent(NewRelicUtils.EventType.EVENT_TYPE_MY_PLANS, NewRelicUtils.EventName.EEC_DETAIL_SCREEN_ERROR, baseAttributes);
    }

    public void recordEECPlanFromCatchNotFound(@NotNull String planId) {
        Intrinsics.checkNotNullParameter(planId, EADetailsManagerImpl.PLAN_ID);
        String authzClientId = this.authEnvironment.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        HashMap<String, Object> baseAttributes = NewRelicUtils.getBaseAttributes(NewRelicUtils.AttributeValue.ACTION_TYPE_SYSTEM_ERROR, authzClientId);
        NewRelicUtils newRelicUtils = NewRelicUtils.INSTANCE;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_SWID, userSwid);
        String userSwid2 = this.authenticationManager.getUserSwid();
        if (userSwid2 == null) {
            userSwid2 = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_SWID, userSwid2);
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_PLAN_ID, planId);
        if (this.isTestingPurpose) {
            return;
        }
        NewRelic.recordCustomEvent(NewRelicUtils.EventType.EVENT_TYPE_MY_PLANS, NewRelicUtils.EventName.EVENT_NAME_EEC_IN_DB_NOT_FOUND, baseAttributes);
    }

    public void recordIndexOutOfBoundsException() {
        String authzClientId = this.authEnvironment.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        HashMap<String, Object> baseAttributes = NewRelicUtils.getBaseAttributes(NewRelicUtils.AttributeValue.ACTION_TYPE_SYSTEM_ERROR, authzClientId);
        NewRelicUtils newRelicUtils = NewRelicUtils.INSTANCE;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_SWID, userSwid);
        if (this.isTestingPurpose) {
            return;
        }
        NewRelic.recordCustomEvent(NewRelicUtils.EventType.EVENT_TYPE_MY_PLANS, NewRelicUtils.EventName.EVENT_NAME_RECYCLER_VIEW_IOOBE, baseAttributes);
    }

    public void recordReservationCancelPhoneNumberType(@NotNull UIEECItem uiEECItem, @NotNull String phoneType) {
        Intrinsics.checkNotNullParameter(uiEECItem, "uiEECItem");
        Intrinsics.checkNotNullParameter(phoneType, "phoneType");
        String authzClientId = this.authEnvironment.getAuthzClientId();
        Intrinsics.checkNotNull(authzClientId);
        HashMap<String, Object> baseAttributes = NewRelicUtils.getBaseAttributes(NewRelicUtils.AttributeValue.ACTION_TYPE_SYSTEM_LOG, authzClientId);
        NewRelicUtils newRelicUtils = NewRelicUtils.INSTANCE;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_SWID, userSwid);
        String id = uiEECItem.getId();
        if (id == null) {
            id = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_PLAN_ID, id);
        String facilityId = uiEECItem.getFacilityId();
        if (facilityId == null) {
            facilityId = this.EMPTY_STRING;
        }
        newRelicUtils.addStringToBeTracked(baseAttributes, "facilityId", facilityId);
        newRelicUtils.addStringToBeTracked(baseAttributes, NewRelicUtils.AttributeName.ATTRIBUTE_PHONE_NUMBER_TYPE, phoneType);
        if (this.isTestingPurpose) {
            return;
        }
        NewRelic.recordCustomEvent(NewRelicUtils.EventType.EVENT_TYPE_MY_PLANS, NewRelicUtils.EventName.EVENT_NAME_EEC_CANCELLATION_PHONE, baseAttributes);
    }

    public final void setAuthEnvironment(@NotNull AuthEnvironment authEnvironment) {
        Intrinsics.checkNotNullParameter(authEnvironment, "<set-?>");
        this.authEnvironment = authEnvironment;
    }

    public final void setAuthenticationManager(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setTestingPurpose(boolean z) {
        this.isTestingPurpose = z;
    }
}
