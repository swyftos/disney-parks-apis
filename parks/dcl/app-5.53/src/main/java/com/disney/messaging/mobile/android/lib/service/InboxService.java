package com.disney.messaging.mobile.android.lib.service;

import com.disney.messaging.mobile.android.lib.config.SettingsProvider;
import com.disney.messaging.mobile.android.lib.model.errors.InvalidSettingError;
import com.disney.messaging.mobile.android.lib.model.errors.NoInboxDomainIdError;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxMessage;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxPage;
import com.disney.messaging.mobile.android.lib.util.ResponseUtils;
import com.disney.messaging.mobile.android.lib.util.UmLog;
import com.disney.messaging.mobile.android.lib.webService.WebServiceFactory;
import com.disney.messaging.mobile.android.lib.webService.inbox.InboxWebService;
import com.disney.messaging.mobile.android.lib.webService.session.SessionHolder;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InboxService {
    private SessionHolder sessionHolder;
    private SettingsProvider settingsProvider;
    private WebServiceFactory webServiceFactory;

    public InboxService(WebServiceFactory webServiceFactory, SessionHolder sessionHolder, SettingsProvider settingsProvider) {
        this.webServiceFactory = webServiceFactory;
        this.sessionHolder = sessionHolder;
        this.settingsProvider = settingsProvider;
    }

    public InboxPage getList(int i) {
        try {
            return getList(i, this.settingsProvider.getDefaultInboxPageSize());
        } catch (NumberFormatException unused) {
            throw new InvalidSettingError("defaultInboxListPageSize");
        }
    }

    public InboxPage getList(String str, int i) {
        try {
            return getList(str, i, this.settingsProvider.getDefaultInboxPageSize());
        } catch (NumberFormatException unused) {
            throw new InvalidSettingError("defaultInboxListPageSize");
        }
    }

    public InboxPage getList(int i, int i2) {
        if (!this.settingsProvider.hasInboxDomainId()) {
            throw new NoInboxDomainIdError();
        }
        return getList(this.settingsProvider.getInboxDomainId(), i, i2);
    }

    public InboxPage getList(String str, int i, int i2) {
        int iCheckLimit = checkLimit(i2);
        try {
            return (InboxPage) ResponseUtils.handleHttpError(((InboxWebService) this.webServiceFactory.getWebService(InboxWebService.class)).getInboxList(this.sessionHolder.getExternalId(), str, i, iCheckLimit).execute()).body();
        } catch (Exception e) {
            ResponseUtils.handleException(e);
            return null;
        }
    }

    public InboxMessage getItemDetail(String str) {
        return getItemDetail(this.settingsProvider.getInboxDomainId(), str);
    }

    public InboxMessage getItemDetail(String str, String str2) {
        try {
            return (InboxMessage) ResponseUtils.handleHttpError(((InboxWebService) this.webServiceFactory.getWebService(InboxWebService.class)).getItemDetail(this.sessionHolder.getExternalId(), str2, str).execute()).body();
        } catch (IOException e) {
            ResponseUtils.handleException(e);
            return null;
        }
    }

    public void markMessage(String str, boolean z) {
        markMessage(this.settingsProvider.getInboxDomainId(), str, z);
    }

    public void markMessage(String str, String str2, boolean z) {
        String externalId = this.sessionHolder.getExternalId();
        InboxWebService inboxWebService = (InboxWebService) this.webServiceFactory.getWebService(InboxWebService.class);
        try {
            if (z) {
                ResponseUtils.handleHttpError(inboxWebService.markAsRead(externalId, str2, str).execute());
            } else {
                ResponseUtils.handleHttpError(inboxWebService.markAsUnread(externalId, str2, str).execute());
            }
        } catch (IOException e) {
            ResponseUtils.handleException(e);
        }
    }

    public void deleteMessage(String str) {
        deleteMessage(this.settingsProvider.getInboxDomainId(), str);
    }

    public void deleteMessage(String str, String str2) {
        try {
            ResponseUtils.handleHttpError(((InboxWebService) this.webServiceFactory.getWebService(InboxWebService.class)).deleteMessage(this.sessionHolder.getExternalId(), str2, str).execute());
        } catch (IOException e) {
            ResponseUtils.handleException(e);
        }
    }

    public void deleteMessages(Iterable<String> iterable) {
        deleteMessages(this.settingsProvider.getInboxDomainId(), iterable);
    }

    public void deleteMessages(String str, Iterable<String> iterable) {
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            deleteMessage(str, it.next());
        }
    }

    private int checkLimit(int i) {
        if (i >= 1) {
            return i;
        }
        UmLog.error("The page size cant be smaller than %d", 1);
        throw new InvalidSettingError("Inbox List page size");
    }

    public void markMessages(Iterable<String> iterable, boolean z) {
        markMessages(this.settingsProvider.getInboxDomainId(), iterable, z);
    }

    public void markMessages(String str, Iterable<String> iterable, boolean z) {
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            markMessage(str, it.next(), z);
        }
    }
}
