package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.CalendarData;
import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.exceptions.ServiceException;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManager;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.TicketOrders;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.google.common.base.p;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes29.dex */
@Singleton
@Deprecated
public class DLREntitlementsManagerImpl extends BaseEntitlementsManager implements EntitlementsManager {
    CalendarDataManager calendarDataManager;
    TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper;

    @Inject
    public DLREntitlementsManagerImpl(TicketsAndPassesConfiguration ticketsAndPassesConfiguration, UserApiClient userApiClient, ProfileManager profileManager, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, CalendarDataManager calendarDataManager, FriendsAndFamilyManager friendsAndFamilyManager, o oVar, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, AvatarApiClient avatarApiClient, AuthenticationManager authenticationManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        super(userApiClient, profileManager, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, friendsAndFamilyManager, oVar, ticketsAndPassesConfiguration, xVar, tnPClientServicesNewRelicCrashHelper, avatarApiClient, authenticationManager, remoteConfiguration, aVar);
        this.calendarDataManager = calendarDataManager;
        this.tnPClientServicesNewRelicCrashHelper = tnPClientServicesNewRelicCrashHelper;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.BaseEntitlementsManager
    public EntitlementsDataEvent getDataEvent(BaseEntitlementsManager.FetchResults fetchResults) {
        return null;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.BaseEntitlementsManager
    public List<Runnable> getRunnables(String str, p pVar, BaseEntitlementsManager.FetchResults fetchResults, DisneyThemePark disneyThemePark) {
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ticketsandpasses.exceptions.ServiceException */
    @Deprecated
    public EntitlementsDataEvent getDataEvent(BaseEntitlementsManager.ResultObjects resultObjects) {
        DLREntitlementsManagerImpl dLREntitlementsManagerImpl;
        ArrayList arrayListI = q1.i();
        TicketOrders ticketOrders = resultObjects.ticketOrders;
        if (ticketOrders != null) {
            try {
                getTicketsFetched(arrayListI, this.profile, ticketOrders);
            } catch (ServiceException e) {
                resultObjects.isTicketsContentComplete = false;
                e.getMessage();
            }
        }
        ArrayList arrayListI2 = q1.i();
        try {
            dLREntitlementsManagerImpl = this;
            try {
                dLREntitlementsManagerImpl.getEntitlements(arrayListI2, this.profile, resultObjects.userAffiliations, resultObjects.managedGuestAffiliations, resultObjects.avatarList);
            } catch (ServiceException e2) {
                e = e2;
                ServiceException serviceException = e;
                resultObjects.isUserAffiliationsContentComplete = false;
                serviceException.getMessage();
            }
        } catch (ServiceException e3) {
            e = e3;
            dLREntitlementsManagerImpl = this;
        }
        CalendarData calendarDataInstance = dLREntitlementsManagerImpl.calendarDataManager.getCalendarDataInstance();
        arrayListI2.addAll(arrayListI);
        EntitlementsDataEvent.Builder builder = new EntitlementsDataEvent.Builder();
        builder.setEntitlements(arrayListI2).setCalendarData(calendarDataInstance).setContainsCalendars(false);
        if (!resultObjects.isGuestsAffiliationsContentComplete && !resultObjects.isUserAffiliationsContentComplete && !resultObjects.isTicketsContentComplete) {
            builder.setError(new Throwable("No fetches successful"));
        }
        return builder.build();
    }

    @Deprecated
    public List<Runnable> getRunnables(String str, p pVar, BaseEntitlementsManager.ResultObjects resultObjects, DisneyThemePark disneyThemePark) {
        ArrayList arrayListI = q1.i();
        BaseEntitlementsManager.UserTicketsFetchTask userTicketsFetchTask = new BaseEntitlementsManager.UserTicketsFetchTask(resultObjects, str, pVar);
        resultObjects.downloadRequestsCount++;
        arrayListI.add(userTicketsFetchTask);
        BaseEntitlementsManager.GuestsAffiliationsFetchTask guestsAffiliationsFetchTask = new BaseEntitlementsManager.GuestsAffiliationsFetchTask(resultObjects, str, disneyThemePark);
        resultObjects.downloadRequestsCount++;
        arrayListI.add(guestsAffiliationsFetchTask);
        BaseEntitlementsManager.UserAffiliationsFetchTask userAffiliationsFetchTask = new BaseEntitlementsManager.UserAffiliationsFetchTask(resultObjects, str, disneyThemePark);
        resultObjects.downloadRequestsCount++;
        arrayListI.add(userAffiliationsFetchTask);
        return arrayListI;
    }
}
