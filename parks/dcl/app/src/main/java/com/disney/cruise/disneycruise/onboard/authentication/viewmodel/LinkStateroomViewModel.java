package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import android.app.Application;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.disney.cruise.disneycruise.cache.ContentETagCache;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.repositories.AuthenticationRepository;
import com.disney.cruise.disneycruise.utils.Utils;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.workers.ChatWorker;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.identity.AuthType;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalyticsConstants;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.MinorPermissionContent;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.model.AcceptanceResponse;
import com.go.disney.disneycruise.onboard.model.ReservationInfo;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: LinkStateroomViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0002æ\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010&J\u000f\u0010*\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010&J\u000f\u0010+\u001a\u00020$H\u0002¢\u0006\u0004\b+\u0010&J3\u00103\u001a\u00020$2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00100\u001a\u0004\u0018\u00010.2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020$¢\u0006\u0004\b5\u0010&J\r\u00106\u001a\u00020$¢\u0006\u0004\b6\u0010&J\r\u00108\u001a\u000207¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020$¢\u0006\u0004\b:\u0010&J\r\u0010;\u001a\u00020$¢\u0006\u0004\b;\u0010&J\u0010\u0010<\u001a\u00020$H\u0086@¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020$¢\u0006\u0004\b>\u0010&J\r\u0010?\u001a\u00020$¢\u0006\u0004\b?\u0010&J\u001d\u0010B\u001a\u00020$2\u0006\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u000207¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\u00020$2\u0006\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u000207¢\u0006\u0004\bD\u0010CJ\u0015\u0010F\u001a\u00020$2\u0006\u0010E\u001a\u00020.¢\u0006\u0004\bF\u0010GJ\u0015\u0010H\u001a\u00020$2\u0006\u0010A\u001a\u000207¢\u0006\u0004\bH\u0010IJ\u001d\u0010L\u001a\u00020$2\u0006\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020.¢\u0006\u0004\bL\u0010MJ\u001d\u0010Q\u001a\u00020$2\u000e\u0010P\u001a\n\u0018\u00010Nj\u0004\u0018\u0001`O¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u0004\u0018\u00010.¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020$H\u0000¢\u0006\u0004\bU\u0010&J\u000f\u0010X\u001a\u00020$H\u0000¢\u0006\u0004\bW\u0010&J\u000f\u0010Z\u001a\u00020$H\u0000¢\u0006\u0004\bY\u0010&J\u000f\u0010\\\u001a\u00020$H\u0000¢\u0006\u0004\b[\u0010&J\u000f\u0010^\u001a\u00020$H\u0000¢\u0006\u0004\b]\u0010&J\u000f\u0010`\u001a\u00020$H\u0000¢\u0006\u0004\b_\u0010&R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R&\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\b\u000f\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R'\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0011\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R'\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0013\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R'\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0015\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R'\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0017\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R'\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0019\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R'\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001b\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R\u001a\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\u000f\n\u0005\b\u001d\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R\u001a\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\u000f\n\u0005\b\u001f\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R\u001a\u0010!\u001a\u00020 8\u0006¢\u0006\u000f\n\u0005\b!\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R3\u0010\u00ad\u0001\u001a\f\u0012\u0005\u0012\u00030¬\u0001\u0018\u00010«\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R:\u0010¶\u0001\u001a\u0013\u0012\f\u0012\n\u0012\u0005\u0012\u00030µ\u00010´\u0001\u0018\u00010³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R,\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R:\u0010Ã\u0001\u001a\u0013\u0012\f\u0012\n\u0012\u0005\u0012\u00030µ\u00010´\u0001\u0018\u00010³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010·\u0001\u001a\u0006\bÄ\u0001\u0010¹\u0001\"\u0006\bÅ\u0001\u0010»\u0001R:\u0010Æ\u0001\u001a\u0013\u0012\f\u0012\n\u0012\u0005\u0012\u00030µ\u00010´\u0001\u0018\u00010³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÆ\u0001\u0010·\u0001\u001a\u0006\bÇ\u0001\u0010¹\u0001\"\u0006\bÈ\u0001\u0010»\u0001R8\u0010Ê\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030µ\u00010É\u00010«\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÊ\u0001\u0010®\u0001\u001a\u0006\bË\u0001\u0010°\u0001\"\u0006\bÌ\u0001\u0010²\u0001R3\u0010Ï\u0001\u001a\f\u0012\u0005\u0012\u00030Î\u0001\u0018\u00010Í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R,\u0010Ö\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R3\u0010Ü\u0001\u001a\f\u0012\u0005\u0012\u00030µ\u0001\u0018\u00010´\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R'\u0010â\u0001\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0005\bä\u0001\u00109\"\u0005\bå\u0001\u0010I¨\u0006ç\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroid/app/Application;", "application", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "smackConfigValues", "Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "fcmTokenData", "Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;", "authenticationRepository", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "contactRepository", "Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "notificationsSettings", "Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;", "myAccountAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "myAccountMetricsAnalytics", "Lcom/go/disney/disneycruise/authentication/AuthenticationListener;", "notificationAuthenticationListener", "Lcom/disney/cruise/disneycruise/cache/ContentETagCache;", "eTagCache", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "childPermissionManager", "Landroidx/work/WorkManager;", "workManager", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "helper", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "duaAssetManager", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "adobeIdentityHelper", "<init>", "(Landroid/app/Application;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;Lcom/go/disney/disneycruise/fcm/FcmTokenData;Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;Lcom/go/disney/disneycruise/authentication/AuthenticationListener;Lcom/disney/cruise/disneycruise/cache/ContentETagCache;Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;Landroidx/work/WorkManager;Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;)V", "", "finalAuthenticationSteps", "()V", "registerUserWithBraze", "handleDuaAssetsDownload", "loginChat", "executeChatWorker", "resetIdentities", "Ljava/util/Date;", "dateOfBirth", "", "firstName", "lastName", "", "stateroom", "attemptLogin", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;J)V", "forceLogin", "login", "", "canSetMinorPermission", "()Z", "checkChargingPrivileges", "getUserAcceptance", "fetchChildPermission", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeContentRefresh", "lookUpStateroomContacts", "tag", "atHomeDataMatch", "trackAnalyticsState", "(Ljava/lang/String;Z)V", "trackAnalyticsAction", "shipName", "trackWiFiInfoLoad", "(Ljava/lang/String;)V", "trackChangeWiFi", "(Z)V", "title", "message", "trackGeneralErrorBannerLoad", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "recordHandledException", "(Ljava/lang/Exception;)V", "checkAcceptanceState", "()Ljava/lang/String;", "accountNotEnabledAction$disney_dcl_release", "accountNotEnabledAction", "minorLocatePermissionSettingsAction$disney_dcl_release", "minorLocatePermissionSettingsAction", "halfStackShowAction$disney_dcl_release", "halfStackShowAction", "tryAgainAction$disney_dcl_release", "tryAgainAction", "childPermissionHalfStackCloseAction$disney_dcl_release", "childPermissionHalfStackCloseAction", "checkNavigationFlow$disney_dcl_release", "checkNavigationFlow", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "Lcom/go/disney/disneycruise/cache/GuestData;", "getGuestData", "()Lcom/go/disney/disneycruise/cache/GuestData;", "setGuestData", "(Lcom/go/disney/disneycruise/cache/GuestData;)V", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "getSmackConfigValues", "()Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "setSmackConfigValues", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;)V", "Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "getFcmTokenData", "()Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "setFcmTokenData", "(Lcom/go/disney/disneycruise/fcm/FcmTokenData;)V", "Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;", "getAuthenticationRepository", "()Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;", "setAuthenticationRepository", "(Lcom/disney/cruise/disneycruise/repositories/AuthenticationRepository;)V", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "getContactRepository", "()Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "setContactRepository", "(Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;)V", "Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "getNotificationsSettings", "()Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "setNotificationsSettings", "(Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;)V", "Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;", "getMyAccountAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;", "setMyAccountAnalytics", "(Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;)V", "Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "getMyAccountMetricsAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "setMyAccountMetricsAnalytics", "(Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;)V", "Lcom/go/disney/disneycruise/authentication/AuthenticationListener;", "getNotificationAuthenticationListener", "()Lcom/go/disney/disneycruise/authentication/AuthenticationListener;", "setNotificationAuthenticationListener", "(Lcom/go/disney/disneycruise/authentication/AuthenticationListener;)V", "Lcom/disney/cruise/disneycruise/cache/ContentETagCache;", "getETagCache", "()Lcom/disney/cruise/disneycruise/cache/ContentETagCache;", "setETagCache", "(Lcom/disney/cruise/disneycruise/cache/ContentETagCache;)V", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "getChildPermissionManager", "()Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "setChildPermissionManager", "(Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;)V", "Landroidx/work/WorkManager;", "getWorkManager", "()Landroidx/work/WorkManager;", "setWorkManager", "(Landroidx/work/WorkManager;)V", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "getHelper", "()Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "getDuaAssetManager", "()Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "getAdobeIdentityHelper", "()Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel$AuthenticationProcessViewState;", "authenticationProcessViewStateLiveData", "Landroidx/lifecycle/MediatorLiveData;", "getAuthenticationProcessViewStateLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "setAuthenticationProcessViewStateLiveData", "(Landroidx/lifecycle/MediatorLiveData;)V", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/vo/Resource;", "", "loginResourceLiveData", "Landroidx/lifecycle/LiveData;", "getLoginResourceLiveData", "()Landroidx/lifecycle/LiveData;", "setLoginResourceLiveData", "(Landroidx/lifecycle/LiveData;)V", "Lcom/go/disney/disneycruise/onboard/model/ReservationInfo;", "reservationInfo", "Lcom/go/disney/disneycruise/onboard/model/ReservationInfo;", "getReservationInfo", "()Lcom/go/disney/disneycruise/onboard/model/ReservationInfo;", "setReservationInfo", "(Lcom/go/disney/disneycruise/onboard/model/ReservationInfo;)V", "contactsResourceLiveData", "getContactsResourceLiveData", "setContactsResourceLiveData", "acceptanceResourceLiveData", "getAcceptanceResourceLiveData", "setAcceptanceResourceLiveData", "Lcom/go/disney/disneycruise/data/model/Resource$Error;", "resourceStateLiveData", "getResourceStateLiveData", "setResourceStateLiveData", "", "Lcom/go/disney/disneycruise/onboard/model/AcceptanceResponse;", "acceptanceResponseList", "Ljava/util/List;", "getAcceptanceResponseList", "()Ljava/util/List;", "setAcceptanceResponseList", "(Ljava/util/List;)V", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "acceptanceServiceManager", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "getAcceptanceServiceManager", "()Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "setAcceptanceServiceManager", "(Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;)V", "childPermissionResource", "Lcom/go/disney/disneycruise/vo/Resource;", "getChildPermissionResource", "()Lcom/go/disney/disneycruise/vo/Resource;", "setChildPermissionResource", "(Lcom/go/disney/disneycruise/vo/Resource;)V", "canShowAccountNotEnabledAlert", "Z", "getCanShowAccountNotEnabledAlert", "setCanShowAccountNotEnabledAlert", "AuthenticationProcessViewState", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkStateroomViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkStateroomViewModel.kt\ncom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,362:1\n1#2:363\n1863#3,2:364\n*S KotlinDebug\n*F\n+ 1 LinkStateroomViewModel.kt\ncom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel\n*L\n302#1:364,2\n*E\n"})
public final class LinkStateroomViewModel extends ViewModel {
    private LiveData<Resource<Object>> acceptanceResourceLiveData;
    private List<AcceptanceResponse> acceptanceResponseList;
    private AcceptanceServiceManager acceptanceServiceManager;
    private final AdobeIdentityHelper adobeIdentityHelper;
    private Application application;
    private MediatorLiveData<AuthenticationProcessViewState> authenticationProcessViewStateLiveData;
    private AuthenticationRepository authenticationRepository;
    private boolean canShowAccountNotEnabledAlert;
    private ChildPermissionManager childPermissionManager;
    private Resource<Object> childPermissionResource;
    private ContactRepository contactRepository;
    private LiveData<Resource<Object>> contactsResourceLiveData;
    private final DuaAssetManager duaAssetManager;
    private ContentETagCache eTagCache;
    private FcmTokenData fcmTokenData;
    private GuestData guestData;
    private final DclOnBoardAnalyticsHelper helper;
    private LiveData<Resource<Object>> loginResourceLiveData;
    private MyAccountAnalytics myAccountAnalytics;
    private MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private AuthenticationListener notificationAuthenticationListener;
    private NotificationsSettings notificationsSettings;
    private ReservationInfo reservationInfo;
    private MediatorLiveData<com.go.disney.disneycruise.data.model.Resource.Error<Object>> resourceStateLiveData;
    private SmackConfigValues smackConfigValues;
    private WorkManager workManager;

    /* JADX INFO: compiled from: LinkStateroomViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel$AuthenticationProcessViewState;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "CONFLICT", "UNAUTHORIZED_ERROR", "GENERAL_ERROR", "FORBIDDEN_ERROR", "START_CHILD_PERMISSION_FLOW", "START_DASHBOARD_OR_PIN_CREATION", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum AuthenticationProcessViewState {
        SUCCESS,
        CONFLICT,
        UNAUTHORIZED_ERROR,
        GENERAL_ERROR,
        FORBIDDEN_ERROR,
        START_CHILD_PERMISSION_FLOW,
        START_DASHBOARD_OR_PIN_CREATION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: LinkStateroomViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel$fetchChildPermission$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LinkStateroomViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel", f = "LinkStateroomViewModel.kt", i = {0}, l = {189}, m = "fetchChildPermission", n = {"this"}, s = {"L$0"})
    static final class C11641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11641(Continuation<? super C11641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LinkStateroomViewModel.this.fetchChildPermission(this);
        }
    }

    public LinkStateroomViewModel(Application application, GuestData guestData, SmackConfigValues smackConfigValues, FcmTokenData fcmTokenData, AuthenticationRepository authenticationRepository, ContactRepository contactRepository, NotificationsSettings notificationsSettings, MyAccountAnalytics myAccountAnalytics, MyAccountMetricsAnalytics myAccountMetricsAnalytics, AuthenticationListener notificationAuthenticationListener, ContentETagCache eTagCache, ChildPermissionManager childPermissionManager, WorkManager workManager, DclOnBoardAnalyticsHelper helper, DuaAssetManager duaAssetManager, AdobeIdentityHelper adobeIdentityHelper) {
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
        Intrinsics.checkNotNullParameter(eTagCache, "eTagCache");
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
        this.eTagCache = eTagCache;
        this.childPermissionManager = childPermissionManager;
        this.workManager = workManager;
        this.helper = helper;
        this.duaAssetManager = duaAssetManager;
        this.adobeIdentityHelper = adobeIdentityHelper;
        this.authenticationProcessViewStateLiveData = new MediatorLiveData<>();
        this.resourceStateLiveData = new MediatorLiveData<>();
        ComponentCallbacks2 componentCallbacks2 = this.application;
        Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        this.acceptanceServiceManager = ((DclOnBoardCommonsComponentProvider) componentCallbacks2).getDclOnBoardCommonsComponent().provideAcceptanceServiceManager();
    }

    public final MediatorLiveData<AuthenticationProcessViewState> getAuthenticationProcessViewStateLiveData() {
        return this.authenticationProcessViewStateLiveData;
    }

    public final MediatorLiveData<com.go.disney.disneycruise.data.model.Resource.Error<Object>> getResourceStateLiveData() {
        return this.resourceStateLiveData;
    }

    public final boolean getCanShowAccountNotEnabledAlert() {
        return this.canShowAccountNotEnabledAlert;
    }

    public final void attemptLogin(Date dateOfBirth, String firstName, String lastName, long stateroom) {
        String appInstanceId = this.smackConfigValues.getAppInstanceId();
        Intrinsics.checkNotNullExpressionValue(appInstanceId, "getAppInstanceId(...)");
        ReservationInfo reservationInfo = new ReservationInfo(appInstanceId, this.notificationsSettings.pushNotificationsEnabledByServiceToggle() ? this.fcmTokenData.getToken() : null, "release");
        this.reservationInfo = reservationInfo;
        reservationInfo.setThirteenPlusData(dateOfBirth, firstName, lastName, stateroom);
        ReservationInfo reservationInfo2 = this.reservationInfo;
        if (reservationInfo2 != null) {
            reservationInfo2.setOverrideDeviceConflict(false);
        }
        login();
    }

    public final void forceLogin() {
        ReservationInfo reservationInfo = this.reservationInfo;
        if (reservationInfo != null) {
            reservationInfo.setOverrideDeviceConflict(true);
        }
        login();
    }

    public final void login() {
        MediatorLiveData<AuthenticationProcessViewState> mediatorLiveData;
        MediatorLiveData<AuthenticationProcessViewState> mediatorLiveData2;
        LiveData<Resource<Object>> liveData = this.loginResourceLiveData;
        if (liveData != null && (mediatorLiveData2 = this.authenticationProcessViewStateLiveData) != null) {
            mediatorLiveData2.removeSource(liveData);
        }
        LiveData<Resource<Object>> liveDataLogin = this.authenticationRepository.login(this.reservationInfo);
        this.loginResourceLiveData = liveDataLogin;
        if (liveDataLogin == null || (mediatorLiveData = this.authenticationProcessViewStateLiveData) == null) {
            return;
        }
        mediatorLiveData.addSource(liveDataLogin, new LinkStateroomViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkStateroomViewModel.login$lambda$2$lambda$1(this.f$0, (Resource) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit login$lambda$2$lambda$1(LinkStateroomViewModel linkStateroomViewModel, Resource resource) {
        if (resource != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[resource.status.ordinal()];
            if (i == 1) {
                linkStateroomViewModel.lookUpStateroomContacts();
            } else if (i == 2) {
                T t = resource.data;
                Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Int");
                if (401 == ((Integer) t).intValue()) {
                    linkStateroomViewModel.canShowAccountNotEnabledAlert = false;
                    MediatorLiveData<AuthenticationProcessViewState> mediatorLiveData = linkStateroomViewModel.authenticationProcessViewStateLiveData;
                    if (mediatorLiveData != null) {
                        mediatorLiveData.setValue(AuthenticationProcessViewState.UNAUTHORIZED_ERROR);
                    }
                } else {
                    T t2 = resource.data;
                    Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.Int");
                    if (409 == ((Integer) t2).intValue()) {
                        linkStateroomViewModel.canShowAccountNotEnabledAlert = false;
                        MediatorLiveData<AuthenticationProcessViewState> mediatorLiveData2 = linkStateroomViewModel.authenticationProcessViewStateLiveData;
                        if (mediatorLiveData2 != null) {
                            mediatorLiveData2.setValue(AuthenticationProcessViewState.CONFLICT);
                        }
                    } else {
                        T t3 = resource.data;
                        Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Int");
                        if (403 == ((Integer) t3).intValue() && Intrinsics.areEqual(resource.message, Utils.MINOR_FORBIDDEN)) {
                            linkStateroomViewModel.canShowAccountNotEnabledAlert = true;
                            MediatorLiveData<AuthenticationProcessViewState> mediatorLiveData3 = linkStateroomViewModel.authenticationProcessViewStateLiveData;
                            if (mediatorLiveData3 != null) {
                                mediatorLiveData3.setValue(AuthenticationProcessViewState.FORBIDDEN_ERROR);
                            }
                        } else {
                            linkStateroomViewModel.canShowAccountNotEnabledAlert = false;
                            MediatorLiveData<AuthenticationProcessViewState> mediatorLiveData4 = linkStateroomViewModel.authenticationProcessViewStateLiveData;
                            if (mediatorLiveData4 != null) {
                                mediatorLiveData4.setValue(AuthenticationProcessViewState.GENERAL_ERROR);
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final boolean canSetMinorPermission() {
        return this.guestData.getCanSetMinorPermission();
    }

    public final void checkChargingPrivileges() {
        ChargingPrivilegesManager.getInstance().execute(true, new ChargingPrivilegesManager.Callback() { // from class: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel.checkChargingPrivileges.1
            @Override // com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager.Callback
            public void onExecutionSuccessful() {
                if (LinkStateroomViewModel.this.canSetMinorPermission()) {
                    LinkStateroomViewModel.this.getUserAcceptance();
                } else {
                    LinkStateroomViewModel.this.executeContentRefresh();
                }
            }

            @Override // com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager.Callback
            public void onExecutionFailure() {
                LinkStateroomViewModel.this.executeContentRefresh();
            }
        });
    }

    public final void getUserAcceptance() {
        MediatorLiveData<AuthenticationProcessViewState> mediatorLiveData;
        AcceptanceServiceManager acceptanceServiceManager = this.acceptanceServiceManager;
        LiveData<Resource<Object>> userAcceptance = acceptanceServiceManager != null ? acceptanceServiceManager.getUserAcceptance(AcceptanceServiceManager.ACCEPTANCE_NAME_FOR_CHILD_PRIVACY) : null;
        this.acceptanceResourceLiveData = userAcceptance;
        if (userAcceptance == null || (mediatorLiveData = this.authenticationProcessViewStateLiveData) == null) {
            return;
        }
        mediatorLiveData.addSource(userAcceptance, new LinkStateroomViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkStateroomViewModel.getUserAcceptance$lambda$4$lambda$3(this.f$0, (Resource) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUserAcceptance$lambda$4$lambda$3(LinkStateroomViewModel linkStateroomViewModel, Resource resource) {
        if (resource != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[resource.status.ordinal()];
            if (i == 1) {
                linkStateroomViewModel.acceptanceResponseList = (List) resource.data;
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(linkStateroomViewModel), null, null, new LinkStateroomViewModel$getUserAcceptance$1$1$1(linkStateroomViewModel, null), 3, null);
            } else if (i == 2) {
                linkStateroomViewModel.acceptanceResponseList = null;
                linkStateroomViewModel.executeContentRefresh();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchChildPermission(Continuation<? super Unit> continuation) {
        C11641 c11641;
        LinkStateroomViewModel linkStateroomViewModel;
        Exception e;
        if (continuation instanceof C11641) {
            c11641 = (C11641) continuation;
            int i = c11641.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c11641.label = i - Integer.MIN_VALUE;
            } else {
                c11641 = new C11641(continuation);
            }
        } else {
            c11641 = new C11641(continuation);
        }
        Object objFetchChildPermissionContent = c11641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c11641.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchChildPermissionContent);
            try {
                ChildPermissionManager childPermissionManager = this.childPermissionManager;
                c11641.L$0 = this;
                c11641.L$1 = this;
                c11641.label = 1;
                objFetchChildPermissionContent = childPermissionManager.fetchChildPermissionContent(c11641);
                if (objFetchChildPermissionContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                linkStateroomViewModel = this;
            } catch (Exception e2) {
                linkStateroomViewModel = this;
                e = e2;
                e.printStackTrace();
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (LinkStateroomViewModel) c11641.L$1;
            linkStateroomViewModel = (LinkStateroomViewModel) c11641.L$0;
            try {
                ResultKt.throwOnFailure(objFetchChildPermissionContent);
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
        }
        this.childPermissionResource = (Resource) objFetchChildPermissionContent;
        Resource<Object> resource = linkStateroomViewModel.childPermissionResource;
        if (resource == null) {
            linkStateroomViewModel.acceptanceResponseList = null;
            linkStateroomViewModel.executeContentRefresh();
        } else {
            if ((resource != null ? resource.status : null) == Status.SUCCESS) {
                MinorPermissionContent minorPermissionContent = MinorPermissionContent.INSTANCE;
                Object obj = resource != null ? resource.data : null;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo");
                minorPermissionContent.setMinorPermissionData((MinorPermissionContentInfo) obj);
                linkStateroomViewModel.executeContentRefresh();
            } else {
                linkStateroomViewModel.acceptanceResponseList = null;
                linkStateroomViewModel.executeContentRefresh();
            }
        }
        return Unit.INSTANCE;
    }

    public final void executeContentRefresh() {
        this.eTagCache.clear();
        RefreshManager.getInstance().force().execute(1, new RefreshManager.Callback() { // from class: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel.executeContentRefresh.1
            @Override // com.disney.cruise.disneycruise.manager.RefreshManager.Callback
            public void onExecutionStarted() {
            }

            @Override // com.disney.cruise.disneycruise.manager.RefreshManager.Callback
            public void onExecutionSuccessful() {
                LinkStateroomViewModel.this.finalAuthenticationSteps();
            }

            @Override // com.disney.cruise.disneycruise.manager.RefreshManager.Callback
            public void onExecutionFailure() {
                LinkStateroomViewModel.this.finalAuthenticationSteps();
            }
        });
    }

    public final void lookUpStateroomContacts() {
        final LiveData<Resource<Object>> liveDataStoreStateroomContacts = this.contactRepository.storeStateroomContacts();
        this.contactsResourceLiveData = liveDataStoreStateroomContacts;
        if (liveDataStoreStateroomContacts != null) {
            this.resourceStateLiveData.addSource(liveDataStoreStateroomContacts, new LinkStateroomViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LinkStateroomViewModel.lookUpStateroomContacts$lambda$6$lambda$5(this.f$0, liveDataStoreStateroomContacts, (Resource) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lookUpStateroomContacts$lambda$6$lambda$5(LinkStateroomViewModel linkStateroomViewModel, LiveData liveData, Resource resource) {
        linkStateroomViewModel.resourceStateLiveData.removeSource(liveData);
        if (Status.SUCCESS == resource.status) {
            linkStateroomViewModel.checkChargingPrivileges();
        } else {
            linkStateroomViewModel.resourceStateLiveData.setValue(new com.go.disney.disneycruise.data.model.Resource.Error<>(resource.message));
            linkStateroomViewModel.guestData.clear();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finalAuthenticationSteps() {
        checkNavigationFlow$disney_dcl_release();
        loginChat();
        registerUserWithBraze();
        handleDuaAssetsDownload();
        resetIdentities();
    }

    private final void registerUserWithBraze() {
        AuthenticationListener authenticationListener = this.notificationAuthenticationListener;
        String castawayId = this.guestData.getCastawayId();
        Intrinsics.checkNotNullExpressionValue(castawayId, "getCastawayId(...)");
        authenticationListener.onLogin(castawayId);
    }

    private final void handleDuaAssetsDownload() {
        DuaAssetManager.requestAssets$default(this.duaAssetManager, false, 1, null);
    }

    private final void loginChat() {
        executeChatWorker();
    }

    private final void executeChatWorker() {
        if (this.guestData.isAuthenticated()) {
            this.workManager.enqueue(OneTimeWorkRequest.INSTANCE.from(ChatWorker.class));
        }
    }

    private final void resetIdentities() {
        this.adobeIdentityHelper.resetIdentities(this.guestData.getCastawayId(), AuthType.CASTAWAY_ID);
    }

    public final void trackAnalyticsState(String tag, boolean atHomeDataMatch) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.myAccountAnalytics.trackLinkReservationState(atHomeDataMatch);
        this.myAccountMetricsAnalytics.trackLinkReservationState(tag);
    }

    public final void trackAnalyticsAction(String tag, boolean atHomeDataMatch) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.myAccountAnalytics.trackLinkReservationAction(atHomeDataMatch);
        this.myAccountMetricsAnalytics.trackLinkReservationAction(tag);
    }

    public final void trackWiFiInfoLoad(String shipName) {
        Intrinsics.checkNotNullParameter(shipName, "shipName");
        this.myAccountAnalytics.trackWiFiInfoLoad(shipName);
    }

    public final void trackChangeWiFi(boolean atHomeDataMatch) {
        this.myAccountAnalytics.trackChangeWiFi(atHomeDataMatch);
    }

    public final void trackGeneralErrorBannerLoad(String title, String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        this.myAccountAnalytics.trackGeneralErrorBannerLoad(title, message);
    }

    public final void recordHandledException(Exception exception) {
        if (exception != null) {
            this.myAccountMetricsAnalytics.recordHandledException(exception);
        }
    }

    public final String checkAcceptanceState() {
        List<AcceptanceResponse> list = this.acceptanceResponseList;
        if (list == null) {
            return null;
        }
        for (AcceptanceResponse acceptanceResponse : list) {
            if (Intrinsics.areEqual(acceptanceResponse.getAcceptanceName(), AcceptanceServiceManager.ACCEPTANCE_NAME_FOR_CHILD_PRIVACY)) {
                return acceptanceResponse.getAcceptanceState();
            }
        }
        return null;
    }

    public final void accountNotEnabledAction$disney_dcl_release() {
        this.helper.newAnalytics().addContextData(ChildPermissionAnalyticsConstants.INSTANCE.getACCOUNT_LINK_CATEGORY_CONTEXT()).trackAction(ChildPermissionAnalyticsConstants.MINOR_ACCOUNT_NOT_ENABLED);
    }

    public final void minorLocatePermissionSettingsAction$disney_dcl_release() {
        this.helper.newAnalytics().addContextData(ChildPermissionAnalyticsConstants.INSTANCE.getACCOUNT_LINK_CATEGORY_CONTEXT()).trackAction(ChildPermissionAnalyticsConstants.MINOR_LOCATE_PERMISSION_SETTINGS);
    }

    public final void halfStackShowAction$disney_dcl_release() {
        this.helper.newAnalytics().addContextData(ChildPermissionAnalyticsConstants.INSTANCE.getACCOUNT_LINK_CATEGORY_CONTEXT()).trackAction(ChildPermissionAnalyticsConstants.CHILD_PERMISSIONS_HALFSTACK);
    }

    public final void tryAgainAction$disney_dcl_release() {
        this.helper.newAnalytics().addContextData(ChildPermissionAnalyticsConstants.INSTANCE.getACCOUNT_LINK_CATEGORY_CONTEXT()).trackAction(ChildPermissionAnalyticsConstants.MINOR_TRY_AGAIN);
    }

    public final void childPermissionHalfStackCloseAction$disney_dcl_release() {
        this.helper.newAnalytics().addContextData(ChildPermissionAnalyticsConstants.INSTANCE.getACCOUNT_LINK_CATEGORY_CONTEXT()).trackAction(ChildPermissionAnalyticsConstants.CHILD_PERMISSION_HALFSTACK_CLOSE);
    }

    public final void checkNavigationFlow$disney_dcl_release() {
        AuthenticationProcessViewState authenticationProcessViewState;
        List<AcceptanceResponse> list;
        MediatorLiveData<AuthenticationProcessViewState> mediatorLiveData = this.authenticationProcessViewStateLiveData;
        if (mediatorLiveData != null) {
            if (canSetMinorPermission() && (list = this.acceptanceResponseList) != null) {
                if (list != null && (!list.isEmpty())) {
                    String strCheckAcceptanceState = checkAcceptanceState();
                    if (strCheckAcceptanceState == null || Intrinsics.areEqual(strCheckAcceptanceState, AcceptanceResponse.ACCEPTED) || Intrinsics.areEqual(strCheckAcceptanceState, AcceptanceResponse.VIEWED)) {
                        authenticationProcessViewState = AuthenticationProcessViewState.START_DASHBOARD_OR_PIN_CREATION;
                    } else {
                        authenticationProcessViewState = AuthenticationProcessViewState.START_CHILD_PERMISSION_FLOW;
                    }
                } else {
                    authenticationProcessViewState = AuthenticationProcessViewState.START_CHILD_PERMISSION_FLOW;
                }
            } else {
                authenticationProcessViewState = AuthenticationProcessViewState.START_DASHBOARD_OR_PIN_CREATION;
            }
            mediatorLiveData.setValue(authenticationProcessViewState);
        }
    }
}
