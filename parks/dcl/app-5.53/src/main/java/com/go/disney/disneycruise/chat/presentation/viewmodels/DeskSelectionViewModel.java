package com.go.disney.disneycruise.chat.presentation.viewmodels;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatConversation;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryRM;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.model.GuestServicesContacts;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DeskSelectionViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 k2\u00020\u0001:\u0003ijkB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010<\u001a\u00020=J\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010?\u001a\b\u0012\u0004\u0012\u0002000\u0012H\u0002J\u000e\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020BJ\u000e\u0010C\u001a\u00020=2\u0006\u0010A\u001a\u00020BJ\b\u0010D\u001a\u00020=H\u0007J\u001a\u0010E\u001a\u00020=2\u0006\u0010A\u001a\u00020B2\b\u0010F\u001a\u0004\u0018\u00010GH\u0002J\u0006\u0010H\u001a\u00020=J\u0006\u0010I\u001a\u00020=J\u0006\u0010J\u001a\u00020=J\b\u0010K\u001a\u00020=H\u0002J\b\u0010L\u001a\u00020=H\u0002J\b\u0010M\u001a\u00020=H\u0002J\b\u0010N\u001a\u00020=H\u0002J\u0006\u0010O\u001a\u00020=J\u0006\u0010P\u001a\u00020=J\u0018\u0010Q\u001a\u00020=2\u0006\u0010R\u001a\u00020&2\u0006\u0010S\u001a\u00020&H\u0002J\u0018\u0010T\u001a\u00020=2\u0006\u0010R\u001a\u00020&2\u0006\u0010S\u001a\u00020&H\u0002J\u0006\u0010U\u001a\u00020=J\u0010\u0010V\u001a\u00020&2\u0006\u0010W\u001a\u00020XH\u0002J\u0016\u0010Y\u001a\u00020\u00192\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020X0\u0012H\u0002J\u001e\u0010[\u001a\u00020\u00192\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020X0\u00122\u0006\u0010\\\u001a\u00020\u0019H\u0002J\u0014\u0010]\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010\u0012*\u000200H\u0002J\b\u0010^\u001a\u00020=H\u0014J\u0010\u0010_\u001a\u00020=2\u0006\u0010`\u001a\u00020GH\u0002J\u0010\u0010a\u001a\u00020=2\u0006\u0010b\u001a\u000200H\u0002J\u0018\u0010c\u001a\u00020=2\u0006\u0010d\u001a\u00020\u00192\u0006\u0010e\u001a\u00020\u0019H\u0002J\u0006\u0010f\u001a\u00020=J\b\u0010g\u001a\u00020hH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u001a\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001d0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001d0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0015¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0015¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020&0\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0017R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020&0\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0017R\u0016\u0010/\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00105\u001a\u00020&2\u0006\u00104\u001a\u00020&@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b6\u00107R\u001e\u00108\u001a\u00020&2\u0006\u00104\u001a\u00020&@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b9\u00107R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020&0;X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006l"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "contactRepository", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "router", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "chatAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "_categories", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "categories", "Landroidx/lifecycle/LiveData;", "getCategories", "()Landroidx/lifecycle/LiveData;", "_title", "", "title", "getTitle", "_navigateToScreen", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateToScreen", "getNavigateToScreen", "()Landroidx/lifecycle/MutableLiveData;", "_navigateChatScreen", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModel$DeskChat;", "navigateChatScreen", "getNavigateChatScreen", "_showContent", "", "showContent", "getShowContent", "_showLoader", "showLoader", "getShowLoader", "_showError", "showError", "getShowError", "guestServicesContactSections", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section;", "currentViewState", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModel$ViewState;", "initialRequestDone", "value", "isInRefreshDataProcess", "setInRefreshDataProcess", "(Z)V", "isInRefreshProcessFromDataBase", "setInRefreshProcessFromDataBase", "observer", "Landroidx/lifecycle/Observer;", "requestCategories", "", "buildGuestServiceContactsList", OnBoardMetricsAnalyticsConstants.SECTIONS, "onSectionSelected", "deskSelectionCategoryRM", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", "onGuestServiceChatButtonClicked", "requestRefreshData", "sectionSelected", OnBoardMetricsAnalyticsConstants.ACTION, "Landroid/net/Uri;", "viewCreated", "loaderAnimationFinished", "dismissLoadingAnimationEnded", "safeDismissLoader", "safeShowLoader", "showViewAccordingToDataValidation", "hideCurrentView", "refreshDataStarted", "refreshDataEnded", "validateChangeStateRefreshData", "oldRefreshDataState", "newRefreshDataState", "validateChangeStateRefreshFromDataBase", "minuteChange", "matchDeviceTimeWithOperatingHour", "operatingHour", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$OperatingHour;", "getOpensAtFormatted", "openHours", "getOperatingHourFormat", "timeSeparator", "filterUsefulOpenHours", "onCleared", "trackNewRelicDeskSelectionInvalidDeepLink", "uri", "trackNewRelicServicesDeskMissingData", "section", "sendTrackNewRelicServicesDeskMissingData", "type", AnalyticsConstants.EVENT_ID, "trackDeskSelectionState", "getDeviceTimeInMinutes", "Ljava/util/Date;", "DeskChat", "ViewState", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDeskSelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeskSelectionViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,411:1\n1863#2,2:412\n1863#2,2:415\n774#2:417\n865#2,2:418\n1#3:414\n*S KotlinDebug\n*F\n+ 1 DeskSelectionViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModel\n*L\n114#1:412,2\n328#1:415,2\n341#1:417\n341#1:418,2\n*E\n"})
public final class DeskSelectionViewModel extends ViewModel {
    private final MutableLiveData<List<RecyclerViewType>> _categories;
    private MutableLiveData<DeskChat> _navigateChatScreen;
    private MutableLiveData<NavigationEntry<?>> _navigateToScreen;
    private MutableLiveData<Boolean> _showContent;
    private MutableLiveData<Boolean> _showError;
    private MutableLiveData<Boolean> _showLoader;
    private final MutableLiveData<String> _title;
    private final AppMetricsHelper appMetricsHelper;
    private final LiveData<List<RecyclerViewType>> categories;
    private final ChatAnalytics chatAnalytics;
    private final ContactRepository contactRepository;
    private ViewState currentViewState;
    private List<GuestServicesContacts.Section> guestServicesContactSections;
    private boolean initialRequestDone;
    private boolean isInRefreshDataProcess;
    private boolean isInRefreshProcessFromDataBase;
    private final LiveData<DeskChat> navigateChatScreen;
    private final MutableLiveData<NavigationEntry<?>> navigateToScreen;
    private final Observer<Boolean> observer;
    private final DeskSelectionRepository repository;
    private final ResourceProvider resourceProvider;
    private final OnBoardDclRouter router;
    private final LiveData<Boolean> showContent;
    private final LiveData<Boolean> showError;
    private final LiveData<Boolean> showLoader;
    private final LiveData<String> title;

    /* JADX INFO: compiled from: DeskSelectionViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModel$ViewState;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "CREATED", "FADE_IN_LOADER", "LOADER", "FADE_OUT_LOADER", "CONTENT", "ERROR", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private enum ViewState {
        NONE,
        CREATED,
        FADE_IN_LOADER,
        LOADER,
        FADE_OUT_LOADER,
        CONTENT,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: DeskSelectionViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewState.values().length];
            try {
                iArr[ViewState.LOADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewState.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewState.CONTENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ViewState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DeskSelectionViewModel(DeskSelectionRepository deskSelectionRepository, ContactRepository contactRepository, OnBoardDclRouter onBoardDclRouter, ResourceProvider resourceProvider, ChatAnalytics chatAnalytics, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(deskSelectionRepository, "repository");
        Intrinsics.checkNotNullParameter(contactRepository, "contactRepository");
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "router");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(chatAnalytics, "chatAnalytics");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.repository = deskSelectionRepository;
        this.contactRepository = contactRepository;
        this.router = onBoardDclRouter;
        this.resourceProvider = resourceProvider;
        this.chatAnalytics = chatAnalytics;
        this.appMetricsHelper = appMetricsHelper;
        MutableLiveData<List<RecyclerViewType>> mutableLiveData = new MutableLiveData<>();
        this._categories = mutableLiveData;
        this.categories = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._title = mutableLiveData2;
        this.title = mutableLiveData2;
        MutableLiveData<NavigationEntry<?>> mutableLiveData3 = new MutableLiveData<>();
        this._navigateToScreen = mutableLiveData3;
        this.navigateToScreen = mutableLiveData3;
        MutableLiveData<DeskChat> mutableLiveData4 = new MutableLiveData<>();
        this._navigateChatScreen = mutableLiveData4;
        this.navigateChatScreen = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this._showContent = mutableLiveData5;
        this.showContent = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this._showLoader = mutableLiveData6;
        this.showLoader = mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        this._showError = mutableLiveData7;
        this.showError = mutableLiveData7;
        this.currentViewState = ViewState.NONE;
        Observer<Boolean> observer = new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.DeskSelectionViewModel$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                DeskSelectionViewModel.observer$lambda$1(this.f$0, ((Boolean) obj).booleanValue());
            }
        };
        this.observer = observer;
        deskSelectionRepository.getRefreshInProgress().observeForever(observer);
    }

    public final LiveData<List<RecyclerViewType>> getCategories() {
        return this.categories;
    }

    public final LiveData<String> getTitle() {
        return this.title;
    }

    public final MutableLiveData<NavigationEntry<?>> getNavigateToScreen() {
        return this.navigateToScreen;
    }

    public final LiveData<DeskChat> getNavigateChatScreen() {
        return this.navigateChatScreen;
    }

    public final LiveData<Boolean> getShowContent() {
        return this.showContent;
    }

    public final LiveData<Boolean> getShowLoader() {
        return this.showLoader;
    }

    public final LiveData<Boolean> getShowError() {
        return this.showError;
    }

    private final void setInRefreshDataProcess(boolean z) {
        validateChangeStateRefreshData(this.isInRefreshDataProcess, z);
        this.isInRefreshDataProcess = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInRefreshProcessFromDataBase(boolean z) {
        validateChangeStateRefreshFromDataBase(this.isInRefreshProcessFromDataBase, z);
        this.isInRefreshProcessFromDataBase = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$1(DeskSelectionViewModel deskSelectionViewModel, boolean z) {
        if (z || deskSelectionViewModel.isInRefreshDataProcess || deskSelectionViewModel.isInRefreshProcessFromDataBase || ViewState.NONE == deskSelectionViewModel.currentViewState) {
            return;
        }
        deskSelectionViewModel.initialRequestDone = true;
        deskSelectionViewModel.requestCategories();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.viewmodels.DeskSelectionViewModel$requestCategories$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskSelectionViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.DeskSelectionViewModel$requestCategories$1", f = "DeskSelectionViewModel.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeskSelectionViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeskSelectionRepository deskSelectionRepository = DeskSelectionViewModel.this.repository;
                this.label = 1;
                obj = deskSelectionRepository.getGuestServicesContacts(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GuestServicesContacts guestServicesContacts = (GuestServicesContacts) obj;
            if (guestServicesContacts != null) {
                DeskSelectionViewModel deskSelectionViewModel = DeskSelectionViewModel.this;
                deskSelectionViewModel.guestServicesContactSections = guestServicesContacts.getSections();
                deskSelectionViewModel._title.setValue(guestServicesContacts.getTitle());
                deskSelectionViewModel._categories.setValue(deskSelectionViewModel.buildGuestServiceContactsList(guestServicesContacts.getSections()));
            }
            DeskSelectionViewModel.this.setInRefreshProcessFromDataBase(false);
            return Unit.INSTANCE;
        }
    }

    public final void requestCategories() {
        setInRefreshProcessFromDataBase(true);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecyclerViewType> buildGuestServiceContactsList(List<GuestServicesContacts.Section> sections) {
        String str;
        String str2;
        String str3;
        String operatingHourFormat;
        String operatingHourFormat2;
        ArrayList arrayList = new ArrayList();
        for (GuestServicesContacts.Section section : sections) {
            List<GuestServicesContacts.Section.OperatingHour> listFilterUsefulOpenHours = filterUsefulOpenHours(section);
            String opensAtFormatted = "";
            if (listFilterUsefulOpenHours != null) {
                if (listFilterUsefulOpenHours.isEmpty()) {
                    operatingHourFormat = "";
                    operatingHourFormat2 = operatingHourFormat;
                } else {
                    opensAtFormatted = getOpensAtFormatted(listFilterUsefulOpenHours);
                    operatingHourFormat2 = getOperatingHourFormat(listFilterUsefulOpenHours, ResourceProvider.getString$default(this.resourceProvider, R$string.desk_category_guest_services_time_separator, null, 2, null));
                    operatingHourFormat = getOperatingHourFormat(listFilterUsefulOpenHours, ResourceProvider.getString$default(this.resourceProvider, R$string.accessibility_to, null, 2, null));
                }
                str2 = operatingHourFormat;
                str3 = opensAtFormatted;
                str = operatingHourFormat2;
            } else {
                str = "";
                str2 = str;
                str3 = str2;
            }
            arrayList.add(new DeskSelectionCategoryRM(section.getAction(), section.getCode(), section.getAssetId(), section.getTitle(), section.getSubtitle(), str, str2, str3, section.getClosedAction(), section.getMedia(), section.getWorkgroupId(), section.getState(), sections.size()));
            trackNewRelicServicesDeskMissingData(section);
        }
        return arrayList;
    }

    public final void onSectionSelected(DeskSelectionCategoryRM deskSelectionCategoryRM) {
        Intrinsics.checkNotNullParameter(deskSelectionCategoryRM, "deskSelectionCategoryRM");
        this.chatAnalytics.trackDeskSelectionAction(deskSelectionCategoryRM.getTitle());
        sectionSelected(deskSelectionCategoryRM, Uri.parse(deskSelectionCategoryRM.getAction()));
    }

    public final void onGuestServiceChatButtonClicked(DeskSelectionCategoryRM deskSelectionCategoryRM) {
        Intrinsics.checkNotNullParameter(deskSelectionCategoryRM, "deskSelectionCategoryRM");
        GuestServicesContacts.Section.ClosedAction closedAction = deskSelectionCategoryRM.getClosedAction();
        Uri uri = null;
        if (closedAction != null) {
            this.chatAnalytics.trackDeskSelectionCtaAction(deskSelectionCategoryRM.getTitle(), closedAction.getTitle());
            if (Intrinsics.areEqual(OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, closedAction.getType())) {
                uri = Uri.parse(closedAction.getAction());
            }
        }
        sectionSelected(deskSelectionCategoryRM, uri);
    }

    public final void requestRefreshData() {
        if (!this.initialRequestDone) {
            safeShowLoader();
        }
        this.repository.refreshGuestServicesContacts();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.viewmodels.DeskSelectionViewModel$sectionSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskSelectionViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.DeskSelectionViewModel$sectionSelected$1", f = "DeskSelectionViewModel.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    static final class C05341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $action;
        final /* synthetic */ DeskSelectionCategoryRM $deskSelectionCategoryRM;
        int label;
        final /* synthetic */ DeskSelectionViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05341(Uri uri, DeskSelectionViewModel deskSelectionViewModel, DeskSelectionCategoryRM deskSelectionCategoryRM, Continuation<? super C05341> continuation) {
            super(2, continuation);
            this.$action = uri;
            this.this$0 = deskSelectionViewModel;
            this.$deskSelectionCategoryRM = deskSelectionCategoryRM;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05341(this.$action, this.this$0, this.$deskSelectionCategoryRM, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io = Dispatchers.getIO();
                DeskSelectionViewModel$sectionSelected$1$chatConversation$1 deskSelectionViewModel$sectionSelected$1$chatConversation$1 = new DeskSelectionViewModel$sectionSelected$1$chatConversation$1(this.this$0, this.$deskSelectionCategoryRM, null);
                this.label = 1;
                obj = BuildersKt.withContext(io, deskSelectionViewModel$sectionSelected$1$chatConversation$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ChatConversation chatConversation = (ChatConversation) obj;
            if (chatConversation != null ? chatConversation.getStatus() : false) {
                if (chatConversation != null) {
                    DeskSelectionCategoryRM deskSelectionCategoryRM = this.$deskSelectionCategoryRM;
                    DeskSelectionViewModel deskSelectionViewModel = this.this$0;
                    String chatId = chatConversation.getChatId();
                    Intrinsics.checkNotNullExpressionValue(chatId, "getChatId(...)");
                    deskSelectionViewModel._navigateChatScreen.postValue(new DeskChat(deskSelectionCategoryRM, chatId));
                }
            } else if (this.$action != null) {
                NavigationEntry<?> navigationEntry = this.this$0.router.getNavigationEntry(this.$action);
                this.this$0._navigateToScreen.postValue(navigationEntry);
                if (navigationEntry == null) {
                    this.this$0.trackNewRelicDeskSelectionInvalidDeepLink(this.$action);
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void sectionSelected(DeskSelectionCategoryRM deskSelectionCategoryRM, Uri action) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C05341(action, this, deskSelectionCategoryRM, null), 3, (Object) null);
    }

    public final void viewCreated() {
        this.currentViewState = ViewState.CREATED;
        requestCategories();
        requestRefreshData();
    }

    public final void loaderAnimationFinished() {
        this.currentViewState = ViewState.LOADER;
        if (this.isInRefreshDataProcess || this.isInRefreshProcessFromDataBase || !this.initialRequestDone) {
            return;
        }
        safeDismissLoader();
    }

    public final void dismissLoadingAnimationEnded() {
        this.currentViewState = ViewState.CREATED;
        showViewAccordingToDataValidation();
    }

    private final void safeDismissLoader() {
        if (WhenMappings.$EnumSwitchMapping$0[this.currentViewState.ordinal()] == 1) {
            this._showLoader.setValue(Boolean.FALSE);
            this.currentViewState = ViewState.FADE_OUT_LOADER;
        }
    }

    private final void safeShowLoader() {
        if (WhenMappings.$EnumSwitchMapping$0[this.currentViewState.ordinal()] == 2) {
            this._showLoader.setValue(Boolean.TRUE);
            this.currentViewState = ViewState.FADE_IN_LOADER;
        }
    }

    private final void showViewAccordingToDataValidation() {
        if (WhenMappings.$EnumSwitchMapping$0[this.currentViewState.ordinal()] == 2) {
            List<GuestServicesContacts.Section> list = this.guestServicesContactSections;
            if (list == null || list.isEmpty()) {
                this._showError.setValue(Boolean.TRUE);
                this.currentViewState = ViewState.ERROR;
            } else {
                this._showContent.setValue(Boolean.TRUE);
                this.currentViewState = ViewState.CONTENT;
            }
        }
    }

    private final void hideCurrentView() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentViewState.ordinal()];
        if (i == 3) {
            this._showContent.setValue(Boolean.FALSE);
            this.currentViewState = ViewState.CREATED;
        } else {
            if (i != 4) {
                return;
            }
            this._showError.setValue(Boolean.FALSE);
            this.currentViewState = ViewState.CREATED;
        }
    }

    public final void refreshDataStarted() {
        setInRefreshDataProcess(true);
    }

    public final void refreshDataEnded() {
        setInRefreshDataProcess(false);
    }

    private final void validateChangeStateRefreshData(boolean oldRefreshDataState, boolean newRefreshDataState) {
        if (oldRefreshDataState != newRefreshDataState) {
            if (newRefreshDataState) {
                hideCurrentView();
                safeShowLoader();
            } else {
                requestCategories();
            }
        }
    }

    private final void validateChangeStateRefreshFromDataBase(boolean oldRefreshDataState, boolean newRefreshDataState) {
        if (oldRefreshDataState != newRefreshDataState) {
            if (newRefreshDataState) {
                hideCurrentView();
                safeShowLoader();
            } else {
                safeDismissLoader();
            }
        }
    }

    public final void minuteChange() {
        List<GuestServicesContacts.Section> list;
        Object obj;
        List<GuestServicesContacts.Section.OperatingHour> operatingHours;
        if (this.isInRefreshDataProcess || (list = this.guestServicesContactSections) == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            GuestServicesContacts.Section section = (GuestServicesContacts.Section) next;
            if (section != null && (operatingHours = section.getOperatingHours()) != null) {
                for (Object obj2 : operatingHours) {
                    if (matchDeviceTimeWithOperatingHour((GuestServicesContacts.Section.OperatingHour) obj2)) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (GuestServicesContacts.Section.OperatingHour) obj;
            }
            if (obj != null) {
                obj = next;
                break;
            }
        }
        if (((GuestServicesContacts.Section) obj) != null) {
            requestRefreshData();
        }
    }

    private final boolean matchDeviceTimeWithOperatingHour(GuestServicesContacts.Section.OperatingHour operatingHour) {
        Date deviceTimeInMinutes = getDeviceTimeInMinutes();
        Date localDateTime = DateUtils.parseLocalDateTime(operatingHour.getDate(), operatingHour.getStartTime());
        Date localDateTime2 = DateUtils.parseLocalDateTime(operatingHour.getDate(), operatingHour.getEndTime());
        TimeUnit timeUnit = TimeUnit.MINUTES;
        return DateUtils.getDateDiff(localDateTime, deviceTimeInMinutes, timeUnit) == 0 || DateUtils.getDateDiff(localDateTime2, deviceTimeInMinutes, timeUnit) == 1;
    }

    private final String getOpensAtFormatted(List<GuestServicesContacts.Section.OperatingHour> openHours) {
        GuestServicesContacts.Section.OperatingHour operatingHour = (GuestServicesContacts.Section.OperatingHour) CollectionsKt.firstOrNull(openHours);
        if (operatingHour == null) {
            return "";
        }
        String str = DateUtils.format12HourTime(DateUtils.parseLocalDateTime(operatingHour.getDate(), operatingHour.getStartTime()));
        StringBuilder sb = new StringBuilder();
        sb.append((Object) "");
        sb.append((Object) str);
        return sb.toString();
    }

    private final String getOperatingHourFormat(List<GuestServicesContacts.Section.OperatingHour> openHours, String timeSeparator) {
        String string = "";
        for (GuestServicesContacts.Section.OperatingHour operatingHour : openHours) {
            Date localDateTime = DateUtils.parseLocalDateTime(operatingHour.getDate(), operatingHour.getStartTime());
            Date localDateTime2 = DateUtils.parseLocalDateTime(operatingHour.getDate(), operatingHour.getEndTime());
            String str = DateUtils.format12HourTime(localDateTime) + " " + timeSeparator + " " + DateUtils.format12HourTime(localDateTime2) + ", ";
            StringBuilder sb = new StringBuilder();
            sb.append((Object) string);
            sb.append((Object) str);
            string = sb.toString();
        }
        String strSubstring = string.substring(0, string.length() - 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final List<GuestServicesContacts.Section.OperatingHour> filterUsefulOpenHours(GuestServicesContacts.Section section) {
        List<GuestServicesContacts.Section.OperatingHour> operatingHours = section.getOperatingHours();
        if (operatingHours == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : operatingHours) {
            GuestServicesContacts.Section.OperatingHour operatingHour = (GuestServicesContacts.Section.OperatingHour) obj;
            Date localDateTime = DateUtils.parseLocalDateTime(operatingHour.getDate(), operatingHour.getEndTime());
            Date currentDate = OnBoardDateUtils.getCurrentDate();
            if (Intrinsics.areEqual(DeskSelectionCategoryDelegate.State.CLOSED.getValue(), section.getState()) || DateUtils.isSameDay(currentDate, localDateTime)) {
                if (DateUtils.getDateDiff(currentDate, localDateTime, TimeUnit.SECONDS) >= 0) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    protected void onCleared() {
        super.onCleared();
        this.repository.getRefreshInProgress().removeObserver(this.observer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackNewRelicDeskSelectionInvalidDeepLink(Uri uri) {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        HashMap map = new HashMap();
        map.put("errorInfo", string);
        this.appMetricsHelper.recordCustomEvent("deepLinkEvent", "invalid.url", map);
    }

    private final void trackNewRelicServicesDeskMissingData(GuestServicesContacts.Section section) {
        if (!Intrinsics.areEqual(section.getState(), DeskSelectionCategoryDelegate.State.OPEN.getValue()) && !Intrinsics.areEqual(section.getState(), DeskSelectionCategoryDelegate.State.CLOSED.getValue())) {
            sendTrackNewRelicServicesDeskMissingData(section.getState(), section.getId());
        }
        if (!Intrinsics.areEqual(section.getState(), DeskSelectionCategoryDelegate.State.CLOSED.getValue()) || Intrinsics.areEqual(section.getId(), "sensesSpa")) {
            return;
        }
        GuestServicesContacts.Section.ClosedAction closedAction = section.getClosedAction();
        if (Strings.isNullOrEmpty(closedAction != null ? closedAction.getTitle() : null)) {
            sendTrackNewRelicServicesDeskMissingData(OnBoardMetricsAnalyticsConstants.SECTION_CLOSED_ACTION_TITLE, section.getId());
        }
        GuestServicesContacts.Section.ClosedAction closedAction2 = section.getClosedAction();
        if (Strings.isNullOrEmpty(closedAction2 != null ? closedAction2.getCode() : null)) {
            sendTrackNewRelicServicesDeskMissingData(OnBoardMetricsAnalyticsConstants.SECTION_CLOSED_ACTION_CODE, section.getId());
        }
        GuestServicesContacts.Section.ClosedAction closedAction3 = section.getClosedAction();
        if (Strings.isNullOrEmpty(closedAction3 != null ? closedAction3.getType() : null)) {
            sendTrackNewRelicServicesDeskMissingData(OnBoardMetricsAnalyticsConstants.SECTION_CLOSED_ACTION_TYPE, section.getId());
        }
        GuestServicesContacts.Section.ClosedAction closedAction4 = section.getClosedAction();
        if (Strings.isNullOrEmpty(closedAction4 != null ? closedAction4.getAction() : null)) {
            Uri uri = Uri.parse("");
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            trackNewRelicDeskSelectionInvalidDeepLink(uri);
        }
    }

    private final void sendTrackNewRelicServicesDeskMissingData(String type, String id) {
        HashMap map = new HashMap();
        map.put("typeValue", type);
        map.put("errorInfo", id);
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.SERVICE_DESK_EVENT_TYPE, "missing.required.parameters", map);
    }

    public final void trackDeskSelectionState() {
        this.chatAnalytics.trackDeskSelectionState();
    }

    private final Date getDeviceTimeInMinutes() {
        Calendar currentCalendar = OnBoardDateUtils.getCurrentCalendar();
        currentCalendar.set(13, 0);
        currentCalendar.set(14, 0);
        Date time = currentCalendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    /* JADX INFO: compiled from: DeskSelectionViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/DeskSelectionViewModel$DeskChat;", "", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", "deskSelectionCategoryRM", "", "chatId", "<init>", "(Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", "getDeskSelectionCategoryRM", "()Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryRM;", "Ljava/lang/String;", "getChatId", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class DeskChat {
        private final String chatId;
        private final DeskSelectionCategoryRM deskSelectionCategoryRM;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeskChat)) {
                return false;
            }
            DeskChat deskChat = (DeskChat) other;
            return Intrinsics.areEqual(this.deskSelectionCategoryRM, deskChat.deskSelectionCategoryRM) && Intrinsics.areEqual(this.chatId, deskChat.chatId);
        }

        public int hashCode() {
            return (this.deskSelectionCategoryRM.hashCode() * 31) + this.chatId.hashCode();
        }

        public String toString() {
            return "DeskChat(deskSelectionCategoryRM=" + this.deskSelectionCategoryRM + ", chatId=" + this.chatId + ")";
        }

        public DeskChat(DeskSelectionCategoryRM deskSelectionCategoryRM, String str) {
            Intrinsics.checkNotNullParameter(deskSelectionCategoryRM, "deskSelectionCategoryRM");
            Intrinsics.checkNotNullParameter(str, "chatId");
            this.deskSelectionCategoryRM = deskSelectionCategoryRM;
            this.chatId = str;
        }

        public final String getChatId() {
            return this.chatId;
        }

        public final DeskSelectionCategoryRM getDeskSelectionCategoryRM() {
            return this.deskSelectionCategoryRM;
        }
    }
}
