package com.disney.cruise.disneycruise.feature.more.viewmodel;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.disney.cruise.disneycruise.analytics.MoreAnalytics;
import com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository;
import com.disney.wdpro.R$dimen;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.common.adapter.MessageWithIconFullScreenViewRM;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template43;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.onboard.data.guest.model.GuestChatInfo;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.google.android.gms.location.GeofenceStatusCodes;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MoreScreenViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020 J\u0012\u0010\"\u001a\u00020\u00182\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u000e\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*J\u0010\u0010+\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010-J\u0012\u0010.\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0002J\u000e\u00102\u001a\u00020 2\u0006\u0010)\u001a\u00020*J\u0010\u00103\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020-H\u0002J\u0006\u00106\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016¨\u00067"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/more/viewmodel/MoreScreenViewModel;", "Landroidx/lifecycle/ViewModel;", "guestRepository", "Lcom/go/disney/disneycruise/onboard/data/guest/GuestRepository;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "router", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "moreAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MoreAnalytics;", "moreScreenRepository", "Lcom/disney/cruise/disneycruise/feature/more/data/MoreScreenRepository;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/guest/GuestRepository;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/navigation/DclRouter;Lcom/disney/cruise/disneycruise/analytics/MoreAnalytics;Lcom/disney/cruise/disneycruise/feature/more/data/MoreScreenRepository;Lcom/go/disney/disneycruise/util/ResourceProvider;)V", "_navigationStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationStateLiveData", "Landroidx/lifecycle/LiveData;", "getNavigationStateLiveData", "()Landroidx/lifecycle/LiveData;", "_screenStateLiveData", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "screenStateLiveData", "getScreenStateLiveData", "_guestDeactivatedStateLiveData", "", "guestDeactivatedStateLiveData", "getGuestDeactivatedStateLiveData", "fetchMoreScreenContent", "", "onChatSelected", "buildMoreScreenState", "template43", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template43;", "onItemClicked", "action", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "navigateToRoute", "path", "", "trackAction", "analytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "checkGuestStillDeactivatedBeforeNavigate", "buildMoreScreenErrorRM", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "postNavigationEntry", "needPermission", "trackMoreState", "stateAnalytics", "trackMoreTapChatCtaAction", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreScreenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreScreenViewModel.kt\ncom/disney/cruise/disneycruise/feature/more/viewmodel/MoreScreenViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
public final class MoreScreenViewModel extends ViewModel {
    private final MutableLiveData<Boolean> _guestDeactivatedStateLiveData;
    private final MutableLiveData<NavigationEntry<?>> _navigationStateLiveData;
    private LiveData<GenericServiceDrivenScreenState> _screenStateLiveData;
    private final GuestData guestData;
    private final LiveData<Boolean> guestDeactivatedStateLiveData;
    private final GuestRepository guestRepository;
    private final MoreAnalytics moreAnalytics;
    private final MoreScreenRepository moreScreenRepository;
    private final LiveData<NavigationEntry<?>> navigationStateLiveData;
    private final ResourceProvider resourceProvider;
    private final DclRouter router;
    private final LiveData<GenericServiceDrivenScreenState> screenStateLiveData;

    @Inject
    public MoreScreenViewModel(GuestRepository guestRepository, GuestData guestData, DclRouter router, MoreAnalytics moreAnalytics, MoreScreenRepository moreScreenRepository, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(guestRepository, "guestRepository");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(moreAnalytics, "moreAnalytics");
        Intrinsics.checkNotNullParameter(moreScreenRepository, "moreScreenRepository");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.guestRepository = guestRepository;
        this.guestData = guestData;
        this.router = router;
        this.moreAnalytics = moreAnalytics;
        this.moreScreenRepository = moreScreenRepository;
        this.resourceProvider = resourceProvider;
        MutableLiveData<NavigationEntry<?>> mutableLiveData = new MutableLiveData<>();
        this._navigationStateLiveData = mutableLiveData;
        this.navigationStateLiveData = mutableLiveData;
        LiveData<GenericServiceDrivenScreenState> map = Transformations.map(moreScreenRepository.getMoreScreenContent(), new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.viewmodel.MoreScreenViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenViewModel._screenStateLiveData$lambda$2(this.f$0, (Resource) obj);
            }
        });
        this._screenStateLiveData = map;
        this.screenStateLiveData = map;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this._guestDeactivatedStateLiveData = mutableLiveData2;
        this.guestDeactivatedStateLiveData = mutableLiveData2;
    }

    public final LiveData<NavigationEntry<?>> getNavigationStateLiveData() {
        return this.navigationStateLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final GenericServiceDrivenScreenState _screenStateLiveData$lambda$2(MoreScreenViewModel moreScreenViewModel, Resource it) {
        Template stateAnalytics;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof Resource.Loading) {
            return new GenericServiceDrivenScreenState.Loading(null, 1, null);
        }
        if (it instanceof Resource.Success) {
            Resource.Success success = (Resource.Success) it;
            Template43 template43 = (Template43) success.getData();
            if (template43 != null && (stateAnalytics = template43.getStateAnalytics()) != null) {
                Template template = stateAnalytics instanceof Template415 ? stateAnalytics : null;
                if (template != null) {
                    moreScreenViewModel.trackMoreState((Template415) template);
                }
            }
            return moreScreenViewModel.buildMoreScreenState((Template43) success.getData());
        }
        if (!(it instanceof Resource.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        return new GenericServiceDrivenScreenState.Error(moreScreenViewModel.buildMoreScreenErrorRM());
    }

    public final LiveData<GenericServiceDrivenScreenState> getScreenStateLiveData() {
        return this.screenStateLiveData;
    }

    public final LiveData<Boolean> getGuestDeactivatedStateLiveData() {
        return this.guestDeactivatedStateLiveData;
    }

    public final void fetchMoreScreenContent() {
        this.moreScreenRepository.fetchMoreScreenContent();
    }

    public final void onChatSelected() {
        if (this.guestData.isDeactivated()) {
            this._guestDeactivatedStateLiveData.setValue(Boolean.TRUE);
        } else {
            this._guestDeactivatedStateLiveData.setValue(Boolean.FALSE);
            postNavigationEntry("dcl://chat/inbox");
        }
    }

    private final GenericServiceDrivenScreenState buildMoreScreenState(Template43 template43) {
        List listMapTemplatesListIntoRmsList$default = GenericSectionsMapper.mapTemplatesListIntoRmsList$default(template43 != null ? template43.getSections() : null, null, 2, null);
        if (template43 == null) {
            return new GenericServiceDrivenScreenState.Error(buildMoreScreenErrorRM());
        }
        Template header = template43.getHeader();
        return new GenericServiceDrivenScreenState.Success(listMapTemplatesListIntoRmsList$default, header instanceof Template210 ? (Template210) header : null);
    }

    public final void onItemClicked(Template414 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        trackAction(action.getAnalytics());
        if (Intrinsics.areEqual(action.getType(), OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK)) {
            navigateToRoute(action.getValue());
        }
    }

    public final void navigateToRoute(String path) {
        if (path != null) {
            if (this.guestData.isDeactivated() && needPermission(path)) {
                checkGuestStillDeactivatedBeforeNavigate(path);
            } else {
                this._guestDeactivatedStateLiveData.setValue(Boolean.FALSE);
                postNavigationEntry(path);
            }
        }
    }

    public final void trackAction(Template415 analytics) {
        if (analytics != null) {
            this.moreAnalytics.trackMoreActions(analytics);
        }
    }

    private final void checkGuestStillDeactivatedBeforeNavigate(final String path) {
        this.guestRepository.checkGuestStatus(new MegalodonCallback<GuestChatInfo>() { // from class: com.disney.cruise.disneycruise.feature.more.viewmodel.MoreScreenViewModel.checkGuestStillDeactivatedBeforeNavigate.1
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                MoreScreenViewModel.this._guestDeactivatedStateLiveData.setValue(Boolean.TRUE);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                MoreScreenViewModel.this._guestDeactivatedStateLiveData.setValue(Boolean.TRUE);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(GuestChatInfo guestChatInfo, boolean fromCache) {
                Intrinsics.checkNotNullParameter(guestChatInfo, "guestChatInfo");
                if (AccountStatus.DEACTIVATED == guestChatInfo.getAccountStatus()) {
                    MoreScreenViewModel.this._guestDeactivatedStateLiveData.setValue(Boolean.TRUE);
                    return;
                }
                MoreScreenViewModel.this.guestData.activate();
                MoreScreenViewModel.this._guestDeactivatedStateLiveData.setValue(Boolean.FALSE);
                String str = path;
                if (str != null) {
                    MoreScreenViewModel.this.postNavigationEntry(str);
                }
            }
        });
    }

    private final List<RecyclerViewType> buildMoreScreenErrorRM() {
        return CollectionsKt.listOf(new MessageWithIconFullScreenViewRM(new MessageWithIcon(ResourceProvider.getString$default(this.resourceProvider, R$string.more_screen_page_error_message, null, 2, null), ResourceProvider.getString$default(this.resourceProvider, R$string.dcl_logo_error_icon, null, 2, null), null, null, Integer.valueOf(R$dimen.zero_dimen), null, null, null, null, null, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION, null)));
    }

    public final void postNavigationEntry(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        MutableLiveData<NavigationEntry<?>> mutableLiveData = this._navigationStateLiveData;
        DclRouter dclRouter = this.router;
        Uri uri = Uri.parse(path);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        mutableLiveData.postValue(dclRouter.getNavigationEntry(uri));
    }

    private final boolean needPermission(String path) {
        return StringsKt.contains$default((CharSequence) path, (CharSequence) "more/my_account", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) path, (CharSequence) "more/dining_schedule", false, 2, (Object) null);
    }

    private final void trackMoreState(Template415 stateAnalytics) {
        this.moreAnalytics.trackMoreState(stateAnalytics);
    }

    public final void trackMoreTapChatCtaAction() {
        this.moreAnalytics.trackMoreTapChatCtaAction();
    }
}
