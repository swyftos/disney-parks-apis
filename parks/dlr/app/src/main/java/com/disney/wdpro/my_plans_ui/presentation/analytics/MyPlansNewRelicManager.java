package com.disney.wdpro.my_plans_ui.presentation.analytics;

import com.disney.wdpro.httpclient.authentication.b;
import com.disney.wdpro.httpclient.authentication.f;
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

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansNewRelicManager;", "", "Lcom/disney/wdpro/httpclient/authentication/b;", "authEnvironment", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/b;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "uiEECItem", "", "recordEECDetailScreenErrorDisplay", "(Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;)V", "", "phoneType", "recordReservationCancelPhoneNumberType", "(Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;Ljava/lang/String;)V", "recordIndexOutOfBoundsException", "()V", EADetailsManagerImpl.PLAN_ID, "recordEECPlanFromCatchNotFound", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/httpclient/authentication/b;", "getAuthEnvironment", "()Lcom/disney/wdpro/httpclient/authentication/b;", "setAuthEnvironment", "(Lcom/disney/wdpro/httpclient/authentication/b;)V", "Lcom/disney/wdpro/httpclient/authentication/f;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/f;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/f;)V", "EMPTY_STRING", "Ljava/lang/String;", "", "isTestingPurpose", "Z", "()Z", "setTestingPurpose", "(Z)V", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MyPlansNewRelicManager {

    @NotNull
    private final String EMPTY_STRING;

    @NotNull
    private b authEnvironment;

    @NotNull
    private f authenticationManager;
    private boolean isTestingPurpose;

    @Inject
    public MyPlansNewRelicManager(@NotNull b bVar, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(bVar, "authEnvironment");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.authEnvironment = bVar;
        this.authenticationManager = fVar;
        this.EMPTY_STRING = "";
    }

    @NotNull
    public final b getAuthEnvironment() {
        return this.authEnvironment;
    }

    @NotNull
    public final f getAuthenticationManager() {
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

    public final void setAuthEnvironment(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.authEnvironment = bVar;
    }

    public final void setAuthenticationManager(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.authenticationManager = fVar;
    }

    public final void setTestingPurpose(boolean z) {
        this.isTestingPurpose = z;
    }
}
