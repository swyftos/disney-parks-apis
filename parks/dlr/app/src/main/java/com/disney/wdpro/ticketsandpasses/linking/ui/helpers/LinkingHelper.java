package com.disney.wdpro.ticketsandpasses.linking.ui.helpers;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.disney.wdpro.ticketsandpasses.linking.data.EntitlementInfoDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.GuestData;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkEntitlementDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import com.google.common.base.y;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y70.c;
import y70.e;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u0016J%\u0010\u001f\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\u001f\u001a\u00020\u00142\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001f\u0010!J%\u0010'\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u0004\u0018\u00010+¢\u0006\u0004\b.\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00108\u001a\u0004\b9\u0010:R$\u0010<\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010C\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010P\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010V\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/helpers/LinkingHelper;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "linkResourceManager", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "kLinkManager", "Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "entitlementLinkingConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;)V", "", "processEntitlementInfoDataEvent", "()V", "fastPassDisabled", "Lcom/disney/wdpro/ticketsandpasses/service/FailureReason;", "failureReason", "", "getErrorMessage", "(Lcom/disney/wdpro/ticketsandpasses/service/FailureReason;)Ljava/lang/String;", "onGetEntitlementInfoSuccess", "errorMessage", "onValidationFail", "(Lcom/disney/wdpro/ticketsandpasses/service/FailureReason;Ljava/lang/String;)V", "(Ljava/lang/String;)V", TicketsAndPassesConstants.KEY_ID, "Ly70/c;", "tabType", "Ly70/e;", "callback", "validateLink", "(Ljava/lang/String;Ly70/c;Ly70/e;)V", "getUserSwid", "()Ljava/lang/String;", "", "isWillCallToOrder", "()Ljava/lang/Boolean;", "isValidEntitlement", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "getKLinkManager", "()Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "getEntitlementLinkingConfiguration", "()Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "Lcom/disney/wdpro/ticketsandpasses/linking/data/EntitlementInfoDataEvent;", "entitlementInfoDataEvent", "Lcom/disney/wdpro/ticketsandpasses/linking/data/EntitlementInfoDataEvent;", "getEntitlementInfoDataEvent", "()Lcom/disney/wdpro/ticketsandpasses/linking/data/EntitlementInfoDataEvent;", "setEntitlementInfoDataEvent", "(Lcom/disney/wdpro/ticketsandpasses/linking/data/EntitlementInfoDataEvent;)V", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkEntitlementDataEvent;", "linkEntitlementDataEvent", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkEntitlementDataEvent;", "getLinkEntitlementDataEvent", "()Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkEntitlementDataEvent;", "setLinkEntitlementDataEvent", "(Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkEntitlementDataEvent;)V", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "linkingEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "getLinkingEntitlement", "()Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "setLinkingEntitlement", "(Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;)V", "reservationLinkingListener", "Ly70/e;", "getReservationLinkingListener", "()Ly70/e;", "setReservationLinkingListener", "(Ly70/e;)V", "linkingTabType", "Ly70/c;", "getLinkingTabType", "()Ly70/c;", "setLinkingTabType", "(Ly70/c;)V", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkingHelper.kt\ncom/disney/wdpro/ticketsandpasses/linking/ui/helpers/LinkingHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
public final class LinkingHelper {

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final Context context;

    @Nullable
    private EntitlementInfoDataEvent entitlementInfoDataEvent;

    @NotNull
    private final EntitlementLinkingConfiguration entitlementLinkingConfiguration;

    @NotNull
    private final KLinkManager kLinkManager;

    @Nullable
    private LinkEntitlementDataEvent linkEntitlementDataEvent;

    @NotNull
    private final LinkResourceManager linkResourceManager;

    @Nullable
    private LinkingEntitlement linkingEntitlement;

    @Nullable
    private c linkingTabType;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @Nullable
    private e reservationLinkingListener;

    @Inject
    public LinkingHelper(@NotNull Context context, @NotNull RemoteConfiguration remoteConfiguration, @NotNull a aVar, @NotNull LinkResourceManager linkResourceManager, @NotNull n nVar, @NotNull f fVar, @NotNull KLinkManager kLinkManager, @NotNull EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(linkResourceManager, "linkResourceManager");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(kLinkManager, "kLinkManager");
        Intrinsics.checkNotNullParameter(entitlementLinkingConfiguration, "entitlementLinkingConfiguration");
        this.context = context;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.linkResourceManager = linkResourceManager;
        this.parkAppConfiguration = nVar;
        this.authenticationManager = fVar;
        this.kLinkManager = kLinkManager;
        this.entitlementLinkingConfiguration = entitlementLinkingConfiguration;
    }

    private final void fastPassDisabled() {
        LinkingEntitlement linkingEntitlement = this.linkingEntitlement;
        if ((linkingEntitlement != null ? linkingEntitlement.getType() : null) != LinkingEntitlement.Type.LINKING_ANNUAL_PASS) {
            onValidationFail$default(this, FailureReason.INVALID_INPUT, null, 2, null);
            return;
        }
        LinkingEntitlement linkingEntitlement2 = this.linkingEntitlement;
        if (y.b(linkingEntitlement2 != null ? linkingEntitlement2.getGuestId() : null)) {
            onGetEntitlementInfoSuccess();
        } else {
            onValidationFail$default(this, FailureReason.ALREADY_LINKED, null, 2, null);
        }
    }

    private final String getErrorMessage(FailureReason failureReason) {
        return this.linkResourceManager.getErrorMessage(failureReason);
    }

    private final void onGetEntitlementInfoSuccess() {
        FailureReason failureReason;
        t<y70.f> tVar = new t<y70.f>() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper$onGetEntitlementInfoSuccess$response$1
        };
        LinkingEntitlement linkingEntitlement = this.linkingEntitlement;
        String str = null;
        if (y.b(linkingEntitlement != null ? linkingEntitlement.getGuestId() : null)) {
            e eVar = this.reservationLinkingListener;
            if (eVar != null) {
                eVar.b();
                return;
            }
            return;
        }
        GuestData guestDataBuilder = GuestData.builder().setSwid(this.authenticationManager.getUserSwid()).isLinkAsPrimary(false).builder();
        KLinkManager kLinkManager = this.kLinkManager;
        LinkingEntitlement linkingEntitlement2 = this.linkingEntitlement;
        Intrinsics.checkNotNull(linkingEntitlement2);
        Intrinsics.checkNotNull(guestDataBuilder);
        LinkEntitlementDataEvent linkEntitlementDataEventLinkEntitlement = kLinkManager.linkEntitlement(linkingEntitlement2, guestDataBuilder);
        this.linkEntitlementDataEvent = linkEntitlementDataEventLinkEntitlement;
        if (linkEntitlementDataEventLinkEntitlement == null || !linkEntitlementDataEventLinkEntitlement.isSuccess()) {
            LinkEntitlementDataEvent linkEntitlementDataEvent = this.linkEntitlementDataEvent;
            if (linkEntitlementDataEvent != null && (failureReason = linkEntitlementDataEvent.getFailureReason()) != null) {
                String errorMessage = getErrorMessage(failureReason);
                if (errorMessage == null) {
                    errorMessage = "";
                }
                str = errorMessage;
            }
            tVar.setResult(new y70.f(false, str));
        } else {
            tVar.setResult(new y70.f(true, (String) null, 2, (DefaultConstructorMarker) null));
        }
        e eVar2 = this.reservationLinkingListener;
        if (eVar2 != null) {
            eVar2.a(tVar);
        }
    }

    private final void onValidationFail(FailureReason failureReason, String errorMessage) {
        String errorMessage2;
        t<y70.f> tVar = new t<y70.f>() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper$onValidationFail$response$1
        };
        if (failureReason != null && (errorMessage2 = getErrorMessage(failureReason)) != null) {
            errorMessage = errorMessage2;
        }
        tVar.setResult(new y70.f(false, errorMessage));
        e eVar = this.reservationLinkingListener;
        if (eVar != null) {
            eVar.a(tVar);
        }
    }

    static /* synthetic */ void onValidationFail$default(LinkingHelper linkingHelper, FailureReason failureReason, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = linkingHelper.context.getString(R.string.tickets_and_passes_linking_connectivity_error);
        }
        linkingHelper.onValidationFail(failureReason, str);
    }

    private final void processEntitlementInfoDataEvent() {
        EntitlementInfoDataEvent entitlementInfoDataEvent = this.entitlementInfoDataEvent;
        if (entitlementInfoDataEvent == null) {
            onValidationFail$default(this, FailureReason.SERVICE_ERROR, null, 2, null);
            return;
        }
        if (!entitlementInfoDataEvent.isSuccess()) {
            if (!entitlementInfoDataEvent.isWillCallOrder()) {
                onValidationFail$default(this, FailureReason.SERVICE_ERROR, null, 2, null);
                return;
            }
            e eVar = this.reservationLinkingListener;
            if (eVar != null) {
                eVar.b();
                return;
            }
            return;
        }
        if (!entitlementInfoDataEvent.isValidEntitlement()) {
            onValidationFail$default(this, entitlementInfoDataEvent.getFailedReason(), null, 2, null);
            return;
        }
        this.linkingEntitlement = entitlementInfoDataEvent.getValidatedEntitlement();
        if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForFastPass"), false) || !Intrinsics.areEqual(this.parkAppConfiguration.h(), "DLR")) {
            onGetEntitlementInfoSuccess();
        } else {
            fastPassDisabled();
        }
    }

    @Nullable
    public final EntitlementInfoDataEvent getEntitlementInfoDataEvent() {
        return this.entitlementInfoDataEvent;
    }

    @NotNull
    public final EntitlementLinkingConfiguration getEntitlementLinkingConfiguration() {
        return this.entitlementLinkingConfiguration;
    }

    @NotNull
    public final KLinkManager getKLinkManager() {
        return this.kLinkManager;
    }

    @Nullable
    public final LinkEntitlementDataEvent getLinkEntitlementDataEvent() {
        return this.linkEntitlementDataEvent;
    }

    @Nullable
    public final LinkingEntitlement getLinkingEntitlement() {
        return this.linkingEntitlement;
    }

    @Nullable
    public final c getLinkingTabType() {
        return this.linkingTabType;
    }

    @Nullable
    public final e getReservationLinkingListener() {
        return this.reservationLinkingListener;
    }

    @Nullable
    public final String getUserSwid() {
        return this.authenticationManager.getUserSwid();
    }

    @Nullable
    public final Boolean isValidEntitlement() {
        EntitlementInfoDataEvent entitlementInfoDataEvent = this.entitlementInfoDataEvent;
        boolean z = false;
        if (entitlementInfoDataEvent != null && entitlementInfoDataEvent.isValidEntitlement()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Nullable
    public final Boolean isWillCallToOrder() {
        EntitlementInfoDataEvent entitlementInfoDataEvent = this.entitlementInfoDataEvent;
        boolean z = false;
        if (entitlementInfoDataEvent != null && entitlementInfoDataEvent.isWillCallOrder()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final void setEntitlementInfoDataEvent(@Nullable EntitlementInfoDataEvent entitlementInfoDataEvent) {
        this.entitlementInfoDataEvent = entitlementInfoDataEvent;
    }

    public final void setLinkEntitlementDataEvent(@Nullable LinkEntitlementDataEvent linkEntitlementDataEvent) {
        this.linkEntitlementDataEvent = linkEntitlementDataEvent;
    }

    public final void setLinkingEntitlement(@Nullable LinkingEntitlement linkingEntitlement) {
        this.linkingEntitlement = linkingEntitlement;
    }

    public final void setLinkingTabType(@Nullable c cVar) {
        this.linkingTabType = cVar;
    }

    public final void setReservationLinkingListener(@Nullable e eVar) {
        this.reservationLinkingListener = eVar;
    }

    public final void validateLink(@NotNull String id, @NotNull c tabType, @NotNull e callback) {
        Intrinsics.checkNotNullParameter(id, TicketsAndPassesConstants.KEY_ID);
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.reservationLinkingListener = callback;
        this.linkingTabType = tabType;
        this.entitlementInfoDataEvent = this.kLinkManager.fetchEntitlementInfo(this.authenticationManager.getUserSwid(), id);
        processEntitlementInfoDataEvent();
    }

    static /* synthetic */ void onValidationFail$default(LinkingHelper linkingHelper, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkingHelper.context.getString(R.string.tickets_and_passes_linking_connectivity_error);
        }
        linkingHelper.onValidationFail(str);
    }

    private final void onValidationFail(String errorMessage) {
        t<y70.f> tVar = new t<y70.f>() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper$onValidationFail$response$2
        };
        tVar.setResult(new y70.f(false, errorMessage));
        e eVar = this.reservationLinkingListener;
        if (eVar != null) {
            eVar.a(tVar);
        }
    }
}
