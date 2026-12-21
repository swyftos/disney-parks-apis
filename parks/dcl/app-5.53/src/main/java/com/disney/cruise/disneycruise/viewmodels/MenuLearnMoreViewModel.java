package com.disney.cruise.disneycruise.viewmodels;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.CBLError;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.repositories.MenuLearnMoreRepository;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.common.adapter.CommonImageViewDA;
import com.go.disney.disneycruise.common.adapter.CommonImageViewRM;
import com.go.disney.disneycruise.common.adapter.LoaderBorderRoundedRM;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.adapter.MoreInfoViewDA;
import com.go.disney.disneycruise.common.adapter.MoreInfoViewRM;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleWithTextAppearance;
import com.go.disney.disneycruise.common.model.CommonPleaseNoteViewState;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.common.model.MoreInfoItem;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.model.LearnMore;
import com.go.disney.disneycruise.onboard.model.LearnMoreResponse;
import com.go.disney.disneycruise.onboard.model.PageContent;
import com.go.disney.disneycruise.onboard.model.Section;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ViewDAHelper;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MenuLearnMoreViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ!\u0010\u0014\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b&\u0010\u001aJ\r\u0010'\u001a\u00020\u0018¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\n¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\n0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u00102\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R#\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0 8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010#R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u0002040 8F¢\u0006\u0006\u001a\u0004\b:\u0010#¨\u0006<"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "resourceProvider", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "dclRouter", "Lcom/disney/cruise/disneycruise/repositories/MenuLearnMoreRepository;", "repository", "<init>", "(Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/navigation/DclRouter;Lcom/disney/cruise/disneycruise/repositories/MenuLearnMoreRepository;)V", "Lcom/go/disney/disneycruise/onboard/model/LearnMore;", "response", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "buildRMs", "(Lcom/go/disney/disneycruise/onboard/model/LearnMore;)Ljava/util/List;", "Lcom/go/disney/disneycruise/onboard/model/Section;", "getSectionList", "section", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "getDaFromSection", "(Lcom/go/disney/disneycruise/onboard/model/Section;)Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "", "path", "", "postNavigationEntry", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/adapter/CommonImageViewRM;", "buildHeaderImage", "()Lcom/go/disney/disneycruise/common/adapter/CommonImageViewRM;", "buildErrorSections", "()Ljava/util/List;", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationStateLiveData", "()Landroidx/lifecycle/LiveData;", "getLearnMorePath", "()Ljava/lang/String;", "actionLearnMore", "retrieveLearnMoreData", "()V", "learnMore", "updateLearnMoreData", "(Lcom/go/disney/disneycruise/onboard/model/LearnMore;)V", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "Lcom/disney/cruise/disneycruise/repositories/MenuLearnMoreRepository;", "Landroidx/lifecycle/MutableLiveData;", "learnMoreMutableLiveData", "Landroidx/lifecycle/MutableLiveData;", "navigationStateLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreScreenState;", "_screenStateLiveData", "Landroidx/lifecycle/MediatorLiveData;", "learnMoreRMs", "Landroidx/lifecycle/LiveData;", "getLearnMoreRMs", "getScreenStateLiveData", "screenStateLiveData", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMenuLearnMoreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuLearnMoreViewModel.kt\ncom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1863#2,2:248\n1863#2,2:250\n*S KotlinDebug\n*F\n+ 1 MenuLearnMoreViewModel.kt\ncom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModel\n*L\n65#1:248,2\n125#1:250,2\n*E\n"})
public final class MenuLearnMoreViewModel extends ViewModel {
    private final MediatorLiveData<MenuLearnMoreScreenState> _screenStateLiveData;
    private final DclRouter dclRouter;
    private MutableLiveData<LearnMore> learnMoreMutableLiveData;
    private final LiveData<List<RecyclerViewType>> learnMoreRMs;
    private final MutableLiveData<NavigationEntry<?>> navigationStateLiveData;
    private final MenuLearnMoreRepository repository;
    private final ResourceProvider resourceProvider;

    @Inject
    public MenuLearnMoreViewModel(ResourceProvider resourceProvider, DclRouter dclRouter, MenuLearnMoreRepository menuLearnMoreRepository) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(dclRouter, "dclRouter");
        Intrinsics.checkNotNullParameter(menuLearnMoreRepository, "repository");
        this.resourceProvider = resourceProvider;
        this.dclRouter = dclRouter;
        this.repository = menuLearnMoreRepository;
        this.learnMoreMutableLiveData = new MutableLiveData<>();
        this.navigationStateLiveData = new MutableLiveData<>();
        this._screenStateLiveData = new MediatorLiveData<>();
        this.learnMoreRMs = Transformations.map(this.learnMoreMutableLiveData, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MenuLearnMoreViewModel.learnMoreRMs$lambda$0(this.f$0, (LearnMore) obj);
            }
        });
    }

    public final LiveData<MenuLearnMoreScreenState> getScreenStateLiveData() {
        return this._screenStateLiveData;
    }

    public final LiveData<List<RecyclerViewType>> getLearnMoreRMs() {
        return this.learnMoreRMs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List learnMoreRMs$lambda$0(MenuLearnMoreViewModel menuLearnMoreViewModel, LearnMore learnMore) {
        Intrinsics.checkNotNull(learnMore);
        return menuLearnMoreViewModel.buildRMs(learnMore);
    }

    public final LiveData<NavigationEntry<?>> getNavigationStateLiveData() {
        return this.navigationStateLiveData;
    }

    private final List<RecyclerViewType> buildRMs(LearnMore response) {
        ArrayList arrayList = new ArrayList();
        List<Section> sectionList = getSectionList(response);
        if (sectionList != null) {
            for (Section section : sectionList) {
                DelegateAdapter<?, ?> daFromSection = getDaFromSection(section);
                if (daFromSection != null) {
                    if (daFromSection instanceof CommonImageViewDA) {
                        Media media = section.getMedia();
                        arrayList.add(new CommonImageViewRM((Integer) null, (Integer) null, (Bitmap) null, (Drawable) null, ImageView.ScaleType.FIT_XY, -1, Integer.valueOf(R.dimen.height0), (Integer) null, (Integer) null, (Integer) null, media != null ? media.getMediaPath() : null, ResourceProvider.getString$default(this.resourceProvider, R.string.menu_learn_more_header_constraint_ratio, (Object[]) null, 2, (Object) null), (String) null, CBLError.Code.TLS_CERT_EXPIRED, (DefaultConstructorMarker) null));
                    } else if (daFromSection instanceof MoreInfoViewDA) {
                        arrayList.add(new MoreInfoViewRM(new MoreInfoItem(new CardTitleSubtitleWithTextAppearance(section.getTitle(), section.getSubtitle(), (String) null, Integer.valueOf(R.style.LearnMoreTitleStyle), Integer.valueOf(R.style.LearnMoreSubTitleStyle), (Integer) null, false, (Integer) null, (Integer) null, (Integer) null, Integer.valueOf(R.dimen.margin20), Integer.valueOf(R.dimen.margin15), (Integer) null, true, false, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, 16765924, (DefaultConstructorMarker) null), (CommonPleaseNoteViewState) null)));
                    }
                }
            }
        }
        return arrayList;
    }

    private final List<Section> getSectionList(LearnMore response) {
        PageContent pageContent = response.getPageContent();
        if (pageContent == null || !StringsKt.equals$default(pageContent.getCode(), "00000038", false, 2, (Object) null)) {
            return null;
        }
        return pageContent.getSections();
    }

    private final DelegateAdapter<?, ?> getDaFromSection(Section section) {
        String code = section.getCode();
        if (code == null) {
            return null;
        }
        Media media = section.getMedia();
        if (media != null && Intrinsics.areEqual(section.getCode(), "00000210")) {
            code = media.getCode();
        }
        return ViewDAHelper.INSTANCE.getCommonViewDA(code);
    }

    public final String getLearnMorePath() {
        return "dcl://menu/learn_more";
    }

    public final void actionLearnMore(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        postNavigationEntry(path);
    }

    private final void postNavigationEntry(String path) {
        MutableLiveData<NavigationEntry<?>> mutableLiveData = this.navigationStateLiveData;
        DclRouter dclRouter = this.dclRouter;
        Uri uri = Uri.parse(path);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        mutableLiveData.postValue(dclRouter.getNavigationEntry(uri));
    }

    public final void retrieveLearnMoreData() {
        this._screenStateLiveData.setValue(new MenuLearnMoreScreenState.Loading(CollectionsKt.listOf(new RecyclerViewType[]{buildHeaderImage(), new LoaderBorderRoundedRM(R.string.msg_loading_accessibility_screen)})));
        final LiveData<LearnMoreResponse> rotationalDiningLearnMore = this.repository.getRotationalDiningLearnMore();
        this._screenStateLiveData.addSource(rotationalDiningLearnMore, new MenuLearnMoreViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return MenuLearnMoreViewModel.retrieveLearnMoreData$lambda$13(this.f$0, rotationalDiningLearnMore, (LearnMoreResponse) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retrieveLearnMoreData$lambda$13(MenuLearnMoreViewModel menuLearnMoreViewModel, LiveData liveData, LearnMoreResponse learnMoreResponse) {
        menuLearnMoreViewModel._screenStateLiveData.removeSource(liveData);
        LearnMore learnMore = learnMoreResponse.getLearnMore();
        if (learnMore != null) {
            menuLearnMoreViewModel._screenStateLiveData.setValue(new MenuLearnMoreScreenState.Success(learnMore));
        } else {
            menuLearnMoreViewModel._screenStateLiveData.setValue(new MenuLearnMoreScreenState.Error(menuLearnMoreViewModel.buildErrorSections()));
        }
        return Unit.INSTANCE;
    }

    private final CommonImageViewRM buildHeaderImage() {
        int i = R.drawable.ship_placeholder_4_by_3;
        return new CommonImageViewRM((Integer) null, Integer.valueOf(i), (Bitmap) null, (Drawable) null, ImageView.ScaleType.FIT_XY, -1, Integer.valueOf(R.dimen.height0), (Integer) null, (Integer) null, (Integer) null, (String) null, ResourceProvider.getString$default(this.resourceProvider, R.string.menu_learn_more_header_constraint_ratio, (Object[]) null, 2, (Object) null), (String) null, 6029, (DefaultConstructorMarker) null);
    }

    private final List<RecyclerViewType> buildErrorSections() {
        return CollectionsKt.listOf(new RecyclerViewType[]{buildHeaderImage(), new MessageWithIconViewRM(new MessageWithIcon(ResourceProvider.getString$default(this.resourceProvider, R.string.msg_error_loading_screen, (Object[]) null, 2, (Object) null), ResourceProvider.getString$default(this.resourceProvider, R.string.warning_icon, (Object[]) null, 2, (Object) null), ResourceProvider.getString$default(this.resourceProvider, R.string.msg_error_accessibility_screen, (Object[]) null, 2, (Object) null), Integer.valueOf(R.dimen.margin_xxxlarge), Integer.valueOf(R.dimen.margin_small), (Integer) null, (Integer) null, (Integer) null, (Integer) null, Integer.valueOf(R.drawable.half_stack_background), 480, (DefaultConstructorMarker) null))});
    }

    public final void updateLearnMoreData(LearnMore learnMore) {
        Intrinsics.checkNotNullParameter(learnMore, "learnMore");
        this.learnMoreMutableLiveData.postValue(learnMore);
    }
}
