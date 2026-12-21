package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.DisneyUnchartedAdventureAnalytics;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository;
import com.disney.wdpro.R$dimen;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template313;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: DisneyUnchartedLearnMoreViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0006\u0010\u001f\u001a\u00020\u001aJ\u0012\u0010 \u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u000e\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u001aJ\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u0018H\u0002J\u0012\u0010)\u001a\u00020\u001a2\b\u0010*\u001a\u0004\u0018\u00010+H\u0002J\u000e\u0010,\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/viewmodel/DisneyUnchartedLearnMoreViewModel;", "Landroidx/lifecycle/ViewModel;", "router", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "disneyUnchartedAdventureLearnMoreRepository", "Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/DisneyUnchartedAdventureLearnMoreRepository;", "disneyUnchartedAdventureAnalytics", "Lcom/disney/cruise/disneycruise/analytics/DisneyUnchartedAdventureAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/DisneyUnchartedAdventureLearnMoreRepository;Lcom/disney/cruise/disneycruise/analytics/DisneyUnchartedAdventureAnalytics;)V", "_navigationStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationStateLiveData", "Landroidx/lifecycle/LiveData;", "getNavigationStateLiveData", "()Landroidx/lifecycle/LiveData;", "_screenStateLiveData", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "screenStateLiveData", "getScreenStateLiveData", "dismissAnalytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getScreenState", "", "getScreenState$disney_dcl_release", "buildDisneyUnchartedAdventureLearnMoreErrorRM", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "fetchDisneyUnchartedAdventureLearnMoreContent", "buildDisneyUnchartedAdventureLearnMoreState", "template38", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "onItemClicked", "action", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "trackDismissAnalytics", "trackDisneyUnchartedAdventureState", "stateAnalytics", "navigateToRoute", "path", "", "postNavigationEntry", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DisneyUnchartedLearnMoreViewModel extends ViewModel {
    private final MutableLiveData<NavigationEntry<?>> _navigationStateLiveData;
    private MutableLiveData<GenericServiceDrivenScreenState> _screenStateLiveData;
    private Template415 dismissAnalytics;
    private final DisneyUnchartedAdventureAnalytics disneyUnchartedAdventureAnalytics;
    private final DisneyUnchartedAdventureLearnMoreRepository disneyUnchartedAdventureLearnMoreRepository;
    private final LiveData<NavigationEntry<?>> navigationStateLiveData;
    private final ResourceProvider resourceProvider;
    private final OnBoardDclRouter router;
    private final LiveData<GenericServiceDrivenScreenState> screenStateLiveData;

    @Inject
    public DisneyUnchartedLearnMoreViewModel(OnBoardDclRouter onBoardDclRouter, ResourceProvider resourceProvider, DisneyUnchartedAdventureLearnMoreRepository disneyUnchartedAdventureLearnMoreRepository, DisneyUnchartedAdventureAnalytics disneyUnchartedAdventureAnalytics) {
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "router");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(disneyUnchartedAdventureLearnMoreRepository, "disneyUnchartedAdventureLearnMoreRepository");
        Intrinsics.checkNotNullParameter(disneyUnchartedAdventureAnalytics, "disneyUnchartedAdventureAnalytics");
        this.router = onBoardDclRouter;
        this.resourceProvider = resourceProvider;
        this.disneyUnchartedAdventureLearnMoreRepository = disneyUnchartedAdventureLearnMoreRepository;
        this.disneyUnchartedAdventureAnalytics = disneyUnchartedAdventureAnalytics;
        MutableLiveData<NavigationEntry<?>> mutableLiveData = new MutableLiveData<>();
        this._navigationStateLiveData = mutableLiveData;
        this.navigationStateLiveData = mutableLiveData;
        MutableLiveData<GenericServiceDrivenScreenState> mutableLiveData2 = new MutableLiveData<>((Object) null);
        this._screenStateLiveData = mutableLiveData2;
        this.screenStateLiveData = mutableLiveData2;
        getScreenState$disney_dcl_release();
    }

    public final LiveData<NavigationEntry<?>> getNavigationStateLiveData() {
        return this.navigationStateLiveData;
    }

    public final LiveData<GenericServiceDrivenScreenState> getScreenStateLiveData() {
        return this.screenStateLiveData;
    }

    public final void getScreenState$disney_dcl_release() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new DisneyUnchartedLearnMoreViewModel$getScreenState$1(this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecyclerViewType> buildDisneyUnchartedAdventureLearnMoreErrorRM() {
        return CollectionsKt.listOf(new MessageWithIconViewRM(new MessageWithIcon(ResourceProvider.getString$default(this.resourceProvider, R.string.more_screen_page_error_message, (Object[]) null, 2, (Object) null), ResourceProvider.getString$default(this.resourceProvider, R.string.dcl_logo_error_icon, (Object[]) null, 2, (Object) null), (String) null, (Integer) null, Integer.valueOf(R$dimen.zero_dimen), (Integer) null, (Integer) null, Integer.valueOf(R.dimen.font_size_30), Integer.valueOf(R.color.polaris_inactive_teal), (Integer) null, 620, (DefaultConstructorMarker) null)));
    }

    public final void fetchDisneyUnchartedAdventureLearnMoreContent() {
        this.disneyUnchartedAdventureLearnMoreRepository.fetchScreenContent$disney_dcl_release();
        this.disneyUnchartedAdventureLearnMoreRepository.fetchDisneyUnchartedAdventureLearnMoreContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GenericServiceDrivenScreenState buildDisneyUnchartedAdventureLearnMoreState(Template38 template38) {
        List listMapTemplatesListIntoRmsList$default = GenericSectionsMapper.mapTemplatesListIntoRmsList$default(template38 != null ? template38.getSections() : null, (Template313) null, 2, (Object) null);
        if (template38 == null) {
            return new GenericServiceDrivenScreenState.Error(buildDisneyUnchartedAdventureLearnMoreErrorRM());
        }
        return new GenericServiceDrivenScreenState.Success(listMapTemplatesListIntoRmsList$default, (Template210) null, 2, (DefaultConstructorMarker) null);
    }

    public final void onItemClicked(ActionEvent action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.disneyUnchartedAdventureAnalytics.trackAnalytics(action);
        if (action.getActionType() == ActionEvent.ActionType.DEEPLINK) {
            navigateToRoute(action.getDeepLink());
        }
    }

    public final void trackDismissAnalytics() {
        Template415 template415 = this.dismissAnalytics;
        if (template415 != null) {
            this.disneyUnchartedAdventureAnalytics.trackAction(template415.getValue(), template415.getData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackDisneyUnchartedAdventureState(Template415 stateAnalytics) {
        this.disneyUnchartedAdventureAnalytics.trackState(stateAnalytics.getValue(), stateAnalytics.getData());
    }

    private final void navigateToRoute(String path) {
        if (path != null) {
            postNavigationEntry(path);
        }
    }

    public final void postNavigationEntry(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        MutableLiveData<NavigationEntry<?>> mutableLiveData = this._navigationStateLiveData;
        OnBoardDclRouter onBoardDclRouter = this.router;
        Uri uri = Uri.parse(path);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        mutableLiveData.postValue(onBoardDclRouter.getNavigationEntry(uri));
    }
}
