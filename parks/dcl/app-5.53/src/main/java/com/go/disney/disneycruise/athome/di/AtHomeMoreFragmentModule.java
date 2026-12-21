package com.go.disney.disneycruise.athome.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.activity.AddReservationActivity;
import com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.fragment.AtHomePreferenceCenterFragment;
import com.go.disney.disneycruise.athome.fragment.PrivacyHelpFragment;
import com.go.disney.disneycruise.athome.manager.AccountSettingListener;
import com.go.disney.disneycruise.athome.model.gifts.GiftAndAmenitiesItem;
import com.go.disney.disneycruise.athome.model.more.AtHomeMoreViewModelDataManager;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMoreViewModel;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaSectionDelegateAdapter;
import com.go.disney.disneycruise.common.adapter.InformationProfileSectionDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.ListItemDividerDA;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.more.data.MoreDataManager;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import dagger.Module;
import dagger.Provides;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: AtHomeMoreFragmentModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J+\u0010\u0012\u001a\u00020\u00132!\b\u0001\u0010\u0014\u001a\u001b\u0012\u0004\u0012\u00020\u0016\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0017¢\u0006\u0002\b\u00180\u0015H\u0007J\u0018\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0018\u0010\u001c\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00172\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0017H\u0007J\u0018\u0010 \u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00172\u0006\u0010\u001d\u001a\u00020!H\u0007J\u0010\u0010\"\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0017H\u0007J\u0016\u0010#\u001a\u00020\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0007J\b\u0010'\u001a\u00020\u001eH\u0007J\b\u0010(\u001a\u00020!H\u0007J\b\u0010)\u001a\u00020*H\u0007J\b\u0010+\u001a\u00020,H\u0007J\b\u0010-\u001a\u00020.H\u0007J\u0010\u0010/\u001a\u0002002\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/athome/di/AtHomeMoreFragmentModule;", "", "fragment", "Landroidx/fragment/app/Fragment;", "activity", "Lcom/go/disney/disneycruise/athome/activity/AtHomeFoundationBaseActivity;", "<init>", "(Landroidx/fragment/app/Fragment;Lcom/go/disney/disneycruise/athome/activity/AtHomeFoundationBaseActivity;)V", "provideMoreDataManager", "Lcom/go/disney/disneycruise/more/data/MoreDataManager;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "provideMoreAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lkotlin/jvm/JvmSuppressWildcards;", "provideListItemCtaDelegateAdapter", "actionsListener", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ActionsListener;", "provideFeaturedListItemCtaSectionDelegateAdapter", "actionListener", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;", "provideListItemDividerDelegateAdapter", "provideSignOutItemDelegateAdapter", "Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA$ActionsListener;", "provideInformationProfileSectionDelegateAdapter", "provideListItemCtaDelegateAdapterActionListener", "factory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMoreViewModel;", "provideFeaturedListItemDelegateActionsListener", "provideSignOutItemDelegateActionsListener", "provideOnHyperlinkClickListener", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "provideNavigationExecutor", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "provideAccountSettingListener", "Lcom/go/disney/disneycruise/athome/manager/AccountSettingListener;", "provideDclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class AtHomeMoreFragmentModule {
    private static final String MORE_DELEGATE_ADAPTER_MAP = "MoreDelegateAdapterMap";
    private final AtHomeFoundationBaseActivity activity;
    private final Fragment fragment;
    public static final int $stable = 8;

    public AtHomeMoreFragmentModule(Fragment fragment, AtHomeFoundationBaseActivity atHomeFoundationBaseActivity) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(atHomeFoundationBaseActivity, "activity");
        this.fragment = fragment;
        this.activity = atHomeFoundationBaseActivity;
    }

    @Provides
    public final MoreDataManager provideMoreDataManager(AtHomeConfigPreference atHomeConfigPreference, ResourceProvider resourceProvider, AuthenticationManager authenticationManager, AtHomeGuestData atHomeGuestData) {
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        return new AtHomeMoreViewModelDataManager(atHomeConfigPreference, resourceProvider, authenticationManager, atHomeGuestData);
    }

    @Provides
    public final DclBaseAdapter provideMoreAdapter(@Named(MORE_DELEGATE_ADAPTER_MAP) Map<Integer, DelegateAdapter<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX);
        Context applicationContext = this.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new DclBaseAdapter(map, applicationContext);
    }

    @Provides
    @Named(MORE_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> provideListItemCtaDelegateAdapter(ListItemCtaDA.ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        return new ListItemCtaDA(actionsListener, null, 2, null);
    }

    @Provides
    @Named(MORE_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> provideFeaturedListItemCtaSectionDelegateAdapter(FeaturedListItemCtaDA.ActionsListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        return new FeaturedListItemCtaSectionDelegateAdapter(actionListener);
    }

    @Provides
    @Named(MORE_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> provideListItemDividerDelegateAdapter() {
        return new ListItemDividerDA();
    }

    @Provides
    @Named(MORE_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> provideSignOutItemDelegateAdapter(BorderedWhiteButtonDA.ActionsListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        return new BorderedWhiteButtonDA(actionListener);
    }

    @Provides
    @Named(MORE_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> provideInformationProfileSectionDelegateAdapter() {
        return new InformationProfileSectionDA();
    }

    @Provides
    public final ListItemCtaDA.ActionsListener provideListItemCtaDelegateAdapterActionListener(DclViewModelFactory<AtHomeMoreViewModel> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        ListItemCtaDA.ActionsListener actionsListener = this.fragment;
        Intrinsics.checkNotNull(actionsListener, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.ListItemCtaDA.ActionsListener");
        return actionsListener;
    }

    @Provides
    public final FeaturedListItemCtaDA.ActionsListener provideFeaturedListItemDelegateActionsListener() {
        FeaturedListItemCtaDA.ActionsListener actionsListener = this.fragment;
        Intrinsics.checkNotNull(actionsListener, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA.ActionsListener");
        return actionsListener;
    }

    @Provides
    public final BorderedWhiteButtonDA.ActionsListener provideSignOutItemDelegateActionsListener() {
        BorderedWhiteButtonDA.ActionsListener actionsListener = this.fragment;
        Intrinsics.checkNotNull(actionsListener, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonDA.ActionsListener");
        return actionsListener;
    }

    @Provides
    public final OnHyperlinkClickListener provideOnHyperlinkClickListener() {
        OnHyperlinkClickListener onHyperlinkClickListener = this.fragment;
        Intrinsics.checkNotNull(onHyperlinkClickListener, "null cannot be cast to non-null type com.go.disney.disneycruise.widget.OnHyperlinkClickListener");
        return onHyperlinkClickListener;
    }

    @Provides
    public final NavigationExecutor provideNavigationExecutor() {
        return this.activity;
    }

    @Provides
    public final AccountSettingListener provideAccountSettingListener() {
        return this.activity;
    }

    @Provides
    public final DclRouter provideDclRouter(final AtHomeConfigPreference atHomeConfigPreference) {
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        DclRouter dclRouter = new DclRouter(null, null, null, 7, null);
        dclRouter.addRoute("more/add_reservation", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return AtHomeMoreFragmentModule.provideDclRouter$lambda$5$lambda$0(this.f$0, (Uri) obj);
            }
        });
        dclRouter.addRoute("more/help", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return AtHomeMoreFragmentModule.provideDclRouter$lambda$5$lambda$1((Uri) obj);
            }
        });
        dclRouter.addRoute("more/privacy_legal", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return AtHomeMoreFragmentModule.provideDclRouter$lambda$5$lambda$2((Uri) obj);
            }
        });
        dclRouter.addRoute("more/preference_center", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return AtHomeMoreFragmentModule.provideDclRouter$lambda$5$lambda$3((Uri) obj);
            }
        });
        dclRouter.addRoute("more/onboard_gifts", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return AtHomeMoreFragmentModule.provideDclRouter$lambda$5$lambda$4(atHomeConfigPreference, (Uri) obj);
            }
        });
        return dclRouter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$5$lambda$0(AtHomeMoreFragmentModule atHomeMoreFragmentModule, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return AddReservationActivity.INSTANCE.getNavigationEntry(atHomeMoreFragmentModule.activity.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$5$lambda$1(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        NavigationEntry navigationEntry = PrivacyHelpFragment.getNavigationEntry(PrivacyHelpFragment.HELP_PAGE);
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$5$lambda$2(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        NavigationEntry navigationEntry = PrivacyHelpFragment.getNavigationEntry(PrivacyHelpFragment.PRIVACY_PAGE);
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$5$lambda$3(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return AtHomePreferenceCenterFragment.INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$5$lambda$4(AtHomeConfigPreference atHomeConfigPreference, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{atHomeConfigPreference.getBaseDisneyCruiseUrl(), GiftAndAmenitiesItem.SHOP_URL}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(new Intent("android.intent.action.VIEW", Uri.parse(str))).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
    }
}
