package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.WorkManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.disney.cruise.disneycruise.cache.ContentETagCache;
import com.disney.cruise.disneycruise.repositories.AuthenticationRepository;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkStateroomViewModelFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bK\b\u0007\u0018\u00002\u00020\u0001B\u0085\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J'\u0010&\u001a\u00028\u0000\"\b\b\u0000\u0010#*\u00020\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0016¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010iR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010n¨\u0006o"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroid/app/Application;", "application", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "smackConfigValues", "Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "fcmTokenData", "Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;", "authenticationRepository", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "contactRepository", "Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "notificationsSettings", "Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;", "myAccountAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "myAccountMetricsAnalytics", "Lcom/go/disney/disneycruise/authentication/AuthenticationListener;", "notificationAuthenticationListener", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "childPermissionManager", "Landroidx/work/WorkManager;", "workManager", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "helper", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "duaAssetManager", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "adobeIdentityHelper", "<init>", "(Landroid/app/Application;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;Lcom/go/disney/disneycruise/fcm/FcmTokenData;Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;Lcom/go/disney/disneycruise/authentication/AuthenticationListener;Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;Landroidx/work/WorkManager;Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "Lcom/go/disney/disneycruise/cache/GuestData;", "getGuestData", "()Lcom/go/disney/disneycruise/cache/GuestData;", "setGuestData", "(Lcom/go/disney/disneycruise/cache/GuestData;)V", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "getSmackConfigValues", "()Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "setSmackConfigValues", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;)V", "Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "getFcmTokenData", "()Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "setFcmTokenData", "(Lcom/go/disney/disneycruise/fcm/FcmTokenData;)V", "Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;", "getAuthenticationRepository", "()Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;", "setAuthenticationRepository", "(Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;)V", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "getContactRepository", "()Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "setContactRepository", "(Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;)V", "Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "getNotificationsSettings", "()Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "setNotificationsSettings", "(Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;)V", "Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;", "getMyAccountAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;", "setMyAccountAnalytics", "(Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;)V", "Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "getMyAccountMetricsAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "setMyAccountMetricsAnalytics", "(Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;)V", "Lcom/go/disney/disneycruise/authentication/AuthenticationListener;", "getNotificationAuthenticationListener", "()Lcom/go/disney/disneycruise/authentication/AuthenticationListener;", "setNotificationAuthenticationListener", "(Lcom/go/disney/disneycruise/authentication/AuthenticationListener;)V", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "getChildPermissionManager", "()Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "setChildPermissionManager", "(Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;)V", "Landroidx/work/WorkManager;", "getWorkManager", "()Landroidx/work/WorkManager;", "setWorkManager", "(Landroidx/work/WorkManager;)V", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "getHelper", "()Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "setHelper", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "getAdobeIdentityHelper", "()Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "setAdobeIdentityHelper", "(Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LinkStateroomViewModelFactory implements ViewModelProvider.Factory {
    private AdobeIdentityHelper adobeIdentityHelper;
    private Application application;
    private AuthenticationRepository authenticationRepository;
    private ChildPermissionManager childPermissionManager;
    private ContactRepository contactRepository;
    private final DuaAssetManager duaAssetManager;
    private FcmTokenData fcmTokenData;
    private GuestData guestData;
    private DclOnBoardAnalyticsHelper helper;
    private MyAccountAnalytics myAccountAnalytics;
    private MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private AuthenticationListener notificationAuthenticationListener;
    private NotificationsSettings notificationsSettings;
    private SmackConfigValues smackConfigValues;
    private WorkManager workManager;

    @Inject
    public LinkStateroomViewModelFactory(Application application, GuestData guestData, SmackConfigValues smackConfigValues, FcmTokenData fcmTokenData, AuthenticationRepository authenticationRepository, ContactRepository contactRepository, NotificationsSettings notificationsSettings, MyAccountAnalytics myAccountAnalytics, MyAccountMetricsAnalytics myAccountMetricsAnalytics, @Named("NotificationAuthenticationListener") AuthenticationListener notificationAuthenticationListener, ChildPermissionManager childPermissionManager, WorkManager workManager, DclOnBoardAnalyticsHelper helper, @Named(OnboardDuaAssetManager.NAME) DuaAssetManager duaAssetManager, AdobeIdentityHelper adobeIdentityHelper) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(smackConfigValues, "smackConfigValues");
        Intrinsics.checkNotNullParameter(fcmTokenData, "fcmTokenData");
        Intrinsics.checkNotNullParameter(authenticationRepository, "authenticationRepository");
        Intrinsics.checkNotNullParameter(contactRepository, "contactRepository");
        Intrinsics.checkNotNullParameter(notificationsSettings, "notificationsSettings");
        Intrinsics.checkNotNullParameter(myAccountAnalytics, "myAccountAnalytics");
        Intrinsics.checkNotNullParameter(myAccountMetricsAnalytics, "myAccountMetricsAnalytics");
        Intrinsics.checkNotNullParameter(notificationAuthenticationListener, "notificationAuthenticationListener");
        Intrinsics.checkNotNullParameter(childPermissionManager, "childPermissionManager");
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(duaAssetManager, "duaAssetManager");
        Intrinsics.checkNotNullParameter(adobeIdentityHelper, "adobeIdentityHelper");
        this.application = application;
        this.guestData = guestData;
        this.smackConfigValues = smackConfigValues;
        this.fcmTokenData = fcmTokenData;
        this.authenticationRepository = authenticationRepository;
        this.contactRepository = contactRepository;
        this.notificationsSettings = notificationsSettings;
        this.myAccountAnalytics = myAccountAnalytics;
        this.myAccountMetricsAnalytics = myAccountMetricsAnalytics;
        this.notificationAuthenticationListener = notificationAuthenticationListener;
        this.childPermissionManager = childPermissionManager;
        this.workManager = workManager;
        this.helper = helper;
        this.duaAssetManager = duaAssetManager;
        this.adobeIdentityHelper = adobeIdentityHelper;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (LinkStateroomViewModel.class.isAssignableFrom(modelClass)) {
            Application application = this.application;
            GuestData guestData = this.guestData;
            SmackConfigValues smackConfigValues = this.smackConfigValues;
            FcmTokenData fcmTokenData = this.fcmTokenData;
            AuthenticationRepository authenticationRepository = this.authenticationRepository;
            ContactRepository contactRepository = this.contactRepository;
            NotificationsSettings notificationsSettings = this.notificationsSettings;
            MyAccountAnalytics myAccountAnalytics = this.myAccountAnalytics;
            MyAccountMetricsAnalytics myAccountMetricsAnalytics = this.myAccountMetricsAnalytics;
            AuthenticationListener authenticationListener = this.notificationAuthenticationListener;
            ContentETagCache contentETagCache = ContentETagCache.getInstance();
            Intrinsics.checkNotNullExpressionValue(contentETagCache, "getInstance(...)");
            return new LinkStateroomViewModel(application, guestData, smackConfigValues, fcmTokenData, authenticationRepository, contactRepository, notificationsSettings, myAccountAnalytics, myAccountMetricsAnalytics, authenticationListener, contentETagCache, this.childPermissionManager, this.workManager, this.helper, this.duaAssetManager, this.adobeIdentityHelper);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
