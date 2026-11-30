package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.activity.ComponentActivity;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.BDLocation;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.viewmodels.FinderViewModel;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.activities.MyFavoriteActivity;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.disney.wdpro.park.databinding.FragmentMyFavoriteBinding;
import com.disney.wdpro.park.fragments.adapter.MyFavoriteAdapter;
import com.disney.wdpro.park.manager.MyFavoriteManager;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.CollectBean;
import com.disney.wdpro.support.acp.model.MyFavoriteUnavailableSavedItem;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.Subscribe;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 [2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J&\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010A2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u001a\u0010B\u001a\u0002092\u0006\u0010C\u001a\u00020=2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0010\u0010D\u001a\u0002092\u0006\u0010E\u001a\u000202H\u0002J\u0018\u0010F\u001a\u0002092\u0006\u0010G\u001a\u00020)2\u0006\u0010H\u001a\u00020+H\u0002J\u0018\u0010I\u001a\u0002092\u0006\u0010G\u001a\u00020)2\u0006\u0010H\u001a\u00020+H\u0002J\b\u0010J\u001a\u000209H\u0002J\b\u0010K\u001a\u00020+H\u0016J\u0010\u0010L\u001a\u0002092\u0006\u0010M\u001a\u00020NH\u0007J\"\u0010O\u001a\u0002092\b\u0010P\u001a\u0004\u0018\u00010+2\u0006\u0010Q\u001a\u00020+2\u0006\u0010R\u001a\u000205H\u0002J\u0010\u0010S\u001a\u0002092\u0006\u0010Q\u001a\u00020+H\u0002J \u0010T\u001a\u0002092\u0006\u0010G\u001a\u00020)2\u0006\u0010H\u001a\u00020+2\u0006\u0010U\u001a\u000205H\u0002J\u000e\u0010V\u001a\u00020+2\u0006\u0010W\u001a\u00020+J\u0018\u0010X\u001a\u0002092\b\u0010H\u001a\u0004\u0018\u00010+2\u0006\u0010U\u001a\u000205J\b\u0010Y\u001a\u0004\u0018\u00010ZR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000R\u0016\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/park/fragments/MyFavoriteFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "myFavoriteAdapter", "Lcom/disney/wdpro/park/fragments/adapter/MyFavoriteAdapter;", "getMyFavoriteAdapter", "()Lcom/disney/wdpro/park/fragments/adapter/MyFavoriteAdapter;", "setMyFavoriteAdapter", "(Lcom/disney/wdpro/park/fragments/adapter/MyFavoriteAdapter;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "myFavoriteManager", "Lcom/disney/wdpro/park/manager/MyFavoriteManager;", "getMyFavoriteManager", "()Lcom/disney/wdpro/park/manager/MyFavoriteManager;", "setMyFavoriteManager", "(Lcom/disney/wdpro/park/manager/MyFavoriteManager;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "assembleUpsellManager", "Lcom/disney/wdpro/facilityui/manager/AssembleUpsellManager;", "getAssembleUpsellManager", "()Lcom/disney/wdpro/facilityui/manager/AssembleUpsellManager;", "setAssembleUpsellManager", "(Lcom/disney/wdpro/facilityui/manager/AssembleUpsellManager;)V", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDAO", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "currentPosition", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "", "finderViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderViewModel;", "navigator", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "findItems", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "deletePosition", "loaded", "", "viewBinding", "Lcom/disney/wdpro/park/databinding/FragmentMyFavoriteBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "navigateFinderDetail", "findItem", "deleteItem", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "id", "showDeleteExpiredConfirmDialog", "observeLiveData", "getAnalyticsPageName", "onFacilityItemDelete", "event", "Lcom/disney/wdpro/facilityui/manager/AssembleUpsellManager$FacilityCollectCallResponseEvent;", "showCollectBanner", "content", "trackingMsg", "failed", "deleteTrack", "deleteData", "deleteIdOrTab", "splitFacilityId", "facilityId", "deleteDataById", "getSelectRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyFavoriteFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int MY_FAVORITE_BANNER_CANCEL_TIME = 3000;
    public static final String MY_FAVORITE_FRAGMENT_ENTITY_TYPE = "entityType";
    public static final String MY_FAVORITE_FRAGMENT_POSITION = "position";
    public static final int MY_FAVORITE_REQUEST_CODE = 100;

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AssembleUpsellManager assembleUpsellManager;
    private int currentPosition;
    private int deletePosition = -1;
    private String entityType;

    @Inject
    public FacilityDAO facilityDAO;
    private List<FinderItem> findItems;
    private FinderViewModel finderViewModel;
    private boolean loaded;

    @Inject
    public MyFavoriteAdapter myFavoriteAdapter;

    @Inject
    public MyFavoriteManager myFavoriteManager;
    private NavigationExecutor navigator;
    private FragmentMyFavoriteBinding viewBinding;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/fragments/MyFavoriteFragment$Companion;", "", "<init>", "()V", "MY_FAVORITE_FRAGMENT_POSITION", "", "MY_FAVORITE_FRAGMENT_ENTITY_TYPE", "MY_FAVORITE_REQUEST_CODE", "", "MY_FAVORITE_BANNER_CANCEL_TIME", "newInstance", "Lcom/disney/wdpro/park/fragments/MyFavoriteFragment;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "findItems", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/park/fragments/MyFavoriteFragment;", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MyFavoriteFragment newInstance(Integer position, String entityType, List<FinderItem> findItems) {
            Intrinsics.checkNotNullParameter(findItems, "findItems");
            MyFavoriteFragment myFavoriteFragment = new MyFavoriteFragment();
            myFavoriteFragment.findItems = findItems;
            myFavoriteFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, position), TuplesKt.to(MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, entityType)));
            return myFavoriteFragment;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.fragments.MyFavoriteFragment$navigateFinderDetail$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.fragments.MyFavoriteFragment$navigateFinderDetail$1", f = "MyFavoriteFragment.kt", l = {BDLocation.TypeNetWorkLocation}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FinderItem $findItem;
        int label;
        final /* synthetic */ MyFavoriteFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FinderItem finderItem, MyFavoriteFragment myFavoriteFragment, Continuation continuation) {
            super(2, continuation);
            this.$findItem = finderItem;
            this.this$0 = myFavoriteFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$findItem, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                MyFavoriteFragment$navigateFinderDetail$1$relatedFacilities$1 myFavoriteFragment$navigateFinderDetail$1$relatedFacilities$1 = new MyFavoriteFragment$navigateFinderDetail$1$relatedFacilities$1(this.this$0, this.$findItem, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, myFavoriteFragment$navigateFinderDetail$1$relatedFacilities$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FacilityFinderItem facilityFinderItem = new FacilityFinderItem(this.$findItem.getFacility(), (List<Facility>) obj, this.$findItem.getFacilityType());
            IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createDummyTypeIntentForFacility(this.this$0.requireContext(), facilityFinderItem, facilityFinderItem.getType().getType(), "", "", false)).withAnimations(new SlidingFromRightAnimation())).withRequestCode(100).build();
            NavigationExecutor navigationExecutor = this.this$0.navigator;
            if (navigationExecutor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigator");
                navigationExecutor = null;
            }
            navigationExecutor.navigate(null, intentNavigationEntryBuild);
            return Unit.INSTANCE;
        }
    }

    private final void deleteData(int position, String id, boolean deleteIdOrTab) {
        List<FinderItem> list = this.findItems;
        if (list != null) {
            list.remove(position);
        }
        String str = null;
        if (this.loaded) {
            getMyFavoriteAdapter().notifyItemRemoved(position);
            MyFavoriteAdapter myFavoriteAdapter = getMyFavoriteAdapter();
            List<FinderItem> list2 = this.findItems;
            Integer numValueOf = list2 != null ? Integer.valueOf(list2.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            myFavoriteAdapter.notifyItemRangeChanged(position, numValueOf.intValue() - position);
        }
        if (deleteIdOrTab) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.park.activities.MyFavoriteActivity");
            MyFavoriteActivity myFavoriteActivity = (MyFavoriteActivity) activity;
            String str2 = this.entityType;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MY_FAVORITE_FRAGMENT_ENTITY_TYPE);
            } else {
                str = str2;
            }
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.park.activities.MyFavoriteActivity");
            myFavoriteActivity.deleteIdOrTab(str, id, ((MyFavoriteActivity) activity2).getSelectPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteItem(int position, String id) {
        this.deletePosition = position;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.park.activities.MyFavoriteActivity");
        ((MyFavoriteActivity) activity).showDialog();
        AssembleUpsellManager assembleUpsellManager = getAssembleUpsellManager();
        AuthenticationManager authenticationManager = this.authenticationManager;
        assembleUpsellManager.callCancelCollect(authenticationManager != null ? authenticationManager.getUserSwid() : null, id);
    }

    private final void deleteTrack(String trackingMsg) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.park.activities.MyFavoriteActivity");
        if (this.currentPosition == ((MyFavoriteActivity) activity).getSelectPosition()) {
            this.analyticsHelper.trackEvent("user_alert_view", Maps.immutableEntry("screen_type", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_SCREEN_TYPE), Maps.immutableEntry("page_name", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_PAGE_NAME), Maps.immutableEntry("alert_text", trackingMsg));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateFinderDetail(FinderItem findItem) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_SCREEN_TYPE);
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_PAGE_NAME);
        String id = findItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        analyticsHelper.trackEvent(ParkLibAnalyticsConstants.MY_FAVORITE_EVENT_FACILITY_CLICK, entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry("facility_id", splitFacilityId(id)), Maps.immutableEntry("entity_type", findItem.getType().getType()));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(findItem, this, null), 3, null);
    }

    private final void observeLiveData() {
        FinderViewModel finderViewModel = this.finderViewModel;
        FinderViewModel finderViewModel2 = null;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        manage(finderViewModel.waitTimesEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.fragments.MyFavoriteFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyFavoriteFragment.observeLiveData$lambda$2(this.f$0, (WaitTimesEvent) obj);
            }
        });
        FinderViewModel finderViewModel3 = this.finderViewModel;
        if (finderViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel3 = null;
        }
        manage(finderViewModel3.schedulesEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.fragments.MyFavoriteFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyFavoriteFragment.observeLiveData$lambda$3(this.f$0, (SchedulesEvent) obj);
            }
        });
        FinderViewModel finderViewModel4 = this.finderViewModel;
        if (finderViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel4 = null;
        }
        manage(finderViewModel4.facilityFacetsEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.fragments.MyFavoriteFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyFavoriteFragment.observeLiveData$lambda$4(this.f$0, (FacilityUIManager.GroupedFacilityFacetQueryEvent) obj);
            }
        });
        FinderViewModel finderViewModel5 = this.finderViewModel;
        if (finderViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel5 = null;
        }
        manage(finderViewModel5.facilityTicketsEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.fragments.MyFavoriteFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyFavoriteFragment.observeLiveData$lambda$5(this.f$0, (FacilityUIManager.GroupedFacilityTicketQueryEvent) obj);
            }
        });
        FinderViewModel finderViewModel6 = this.finderViewModel;
        if (finderViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderViewModel2 = finderViewModel6;
        }
        manage(finderViewModel2.facilityCouponsEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.fragments.MyFavoriteFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyFavoriteFragment.observeLiveData$lambda$6(this.f$0, (FacilityUIManager.GroupedFacilityCouponQueryEvent) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$2(MyFavoriteFragment myFavoriteFragment, WaitTimesEvent waitTimesEvent) {
        myFavoriteFragment.getMyFavoriteAdapter().setWaitTimes(waitTimesEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$3(MyFavoriteFragment myFavoriteFragment, SchedulesEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        myFavoriteFragment.getMyFavoriteAdapter().setSchedules(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$4(MyFavoriteFragment myFavoriteFragment, FacilityUIManager.GroupedFacilityFacetQueryEvent groupedFacilityFacetQueryEvent) {
        if (groupedFacilityFacetQueryEvent.getPayload() != null) {
            myFavoriteFragment.getMyFavoriteAdapter().setFacets(groupedFacilityFacetQueryEvent.getPayload());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$5(MyFavoriteFragment myFavoriteFragment, FacilityUIManager.GroupedFacilityTicketQueryEvent groupedFacilityTicketQueryEvent) {
        if (groupedFacilityTicketQueryEvent.getPayload() != null) {
            myFavoriteFragment.getMyFavoriteAdapter().setTickets(groupedFacilityTicketQueryEvent.getPayload());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$6(MyFavoriteFragment myFavoriteFragment, FacilityUIManager.GroupedFacilityCouponQueryEvent groupedFacilityCouponQueryEvent) {
        if (groupedFacilityCouponQueryEvent.getPayload() != null) {
            myFavoriteFragment.getMyFavoriteAdapter().setCoupons(groupedFacilityCouponQueryEvent.getPayload());
        }
    }

    private final void showCollectBanner(String content, String trackingMsg, boolean failed) {
        deleteTrack(trackingMsg);
        MulanBanner.Builder autoCancelTime = MulanBanner.from(content, getActivity()).withMessageMultiLine().setAutoCancelTime(3000);
        Intrinsics.checkNotNullExpressionValue(autoCancelTime, "setAutoCancelTime(...)");
        if (failed) {
            autoCancelTime.setBannerType(MulanBanner.BannerType.ERROR);
        } else {
            autoCancelTime.setBannerType(MulanBanner.BannerType.SUCCESS);
        }
        autoCancelTime.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDeleteExpiredConfirmDialog(final int position, final String id) {
        String unavailableItemTitle;
        String unavailableItemDescription;
        String popUpDelete;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MulanStyleDialog.Builder builder = new MulanStyleDialog.Builder(contextRequireContext);
        String popUpCancel = null;
        if (getAcpUtils().getCollectAcpConfigure().getUnavailableSavedItem() == null) {
            unavailableItemTitle = builder.getContext().getString(R.string.my_favorite_unavailable_title);
        } else {
            MyFavoriteUnavailableSavedItem unavailableSavedItem = getAcpUtils().getCollectAcpConfigure().getUnavailableSavedItem();
            unavailableItemTitle = unavailableSavedItem != null ? unavailableSavedItem.getUnavailableItemTitle() : null;
        }
        builder.setMulanTitle(unavailableItemTitle);
        if (getAcpUtils().getCollectAcpConfigure().getUnavailableSavedItem() == null) {
            unavailableItemDescription = builder.getContext().getString(R.string.my_favorite_unavailable_content);
        } else {
            MyFavoriteUnavailableSavedItem unavailableSavedItem2 = getAcpUtils().getCollectAcpConfigure().getUnavailableSavedItem();
            unavailableItemDescription = unavailableSavedItem2 != null ? unavailableSavedItem2.getUnavailableItemDescription() : null;
        }
        builder.setMulanMessage(unavailableItemDescription);
        if (getAcpUtils().getCollectAcpConfigure().getUnavailableSavedItem() == null) {
            popUpDelete = builder.getContext().getString(com.disney.wdpro.message_center.R.string.menu_delete);
        } else {
            MyFavoriteUnavailableSavedItem unavailableSavedItem3 = getAcpUtils().getCollectAcpConfigure().getUnavailableSavedItem();
            popUpDelete = unavailableSavedItem3 != null ? unavailableSavedItem3.getPopUpDelete() : null;
        }
        builder.setPositiveButton(popUpDelete);
        if (getAcpUtils().getCollectAcpConfigure().getUnavailableSavedItem() == null) {
            popUpCancel = builder.getContext().getString(R.string.my_favorite_go_back);
        } else {
            MyFavoriteUnavailableSavedItem unavailableSavedItem4 = getAcpUtils().getCollectAcpConfigure().getUnavailableSavedItem();
            if (unavailableSavedItem4 != null) {
                popUpCancel = unavailableSavedItem4.getPopUpCancel();
            }
        }
        builder.setNegativeButton(popUpCancel);
        builder.setMulanCancelable(true);
        builder.setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.fragments.MyFavoriteFragment$showDeleteExpiredConfirmDialog$1$1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                this.this$0.deleteItem(position, id);
            }
        });
        builder.show();
    }

    public final void deleteDataById(String id, boolean deleteIdOrTab) {
        if (id != null) {
            List<FinderItem> list = this.findItems;
            IntRange indices = list != null ? CollectionsKt.getIndices(list) : null;
            Intrinsics.checkNotNull(indices);
            int first = indices.getFirst();
            int last = indices.getLast();
            int i = -1;
            if (first <= last) {
                while (true) {
                    List<FinderItem> list2 = this.findItems;
                    Intrinsics.checkNotNull(list2);
                    if (Intrinsics.areEqual(list2.get(first).getId(), id)) {
                        i = first;
                    }
                    if (first == last) {
                        break;
                    } else {
                        first++;
                    }
                }
            }
            if (i != -1) {
                deleteData(i, id, deleteIdOrTab);
            }
        }
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final AssembleUpsellManager getAssembleUpsellManager() {
        AssembleUpsellManager assembleUpsellManager = this.assembleUpsellManager;
        if (assembleUpsellManager != null) {
            return assembleUpsellManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assembleUpsellManager");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityDAO getFacilityDAO() {
        FacilityDAO facilityDAO = this.facilityDAO;
        if (facilityDAO != null) {
            return facilityDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDAO");
        return null;
    }

    public final MyFavoriteAdapter getMyFavoriteAdapter() {
        MyFavoriteAdapter myFavoriteAdapter = this.myFavoriteAdapter;
        if (myFavoriteAdapter != null) {
            return myFavoriteAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myFavoriteAdapter");
        return null;
    }

    public final MyFavoriteManager getMyFavoriteManager() {
        MyFavoriteManager myFavoriteManager = this.myFavoriteManager;
        if (myFavoriteManager != null) {
            return myFavoriteManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myFavoriteManager");
        return null;
    }

    public final RecyclerView getSelectRecycleView() {
        FragmentMyFavoriteBinding fragmentMyFavoriteBinding = this.viewBinding;
        if (fragmentMyFavoriteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentMyFavoriteBinding = null;
        }
        return fragmentMyFavoriteBinding.myFavoriteListView;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        ((ParkLibComponentProvider) application).getParkLibComponent().inject(this);
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt(MY_FAVORITE_FRAGMENT_POSITION)) : null;
        Intrinsics.checkNotNull(numValueOf);
        this.currentPosition = numValueOf.intValue();
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString(MY_FAVORITE_FRAGMENT_ENTITY_TYPE) : null;
        Intrinsics.checkNotNull(string);
        this.entityType = string;
        this.finderViewModel = (FinderViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(FinderViewModel.class);
        ComponentActivity componentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(componentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        this.navigator = (NavigationExecutor) componentActivityRequireActivity;
        this.loaded = true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentMyFavoriteBinding fragmentMyFavoriteBindingInflate = FragmentMyFavoriteBinding.inflate(inflater);
        this.viewBinding = fragmentMyFavoriteBindingInflate;
        if (fragmentMyFavoriteBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentMyFavoriteBindingInflate = null;
        }
        RelativeLayout root = fragmentMyFavoriteBindingInflate.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Subscribe
    public final void onFacilityItemDelete(AssembleUpsellManager.FacilityCollectCallResponseEvent event) {
        String title;
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.park.activities.MyFavoriteActivity");
        ((MyFavoriteActivity) activity).dismissDialog();
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.park.activities.MyFavoriteActivity");
        int selectPosition = ((MyFavoriteActivity) activity2).getSelectPosition();
        if (!event.isSuccess() || event.getPayload() == null || event.getPayload().getData() == null) {
            CollectBean unCollectFail = getAcpUtils().getCollectAcpConfigure().getUnCollectFail();
            title = unCollectFail != null ? unCollectFail.getTitle() : null;
            String string = getString(R.string.my_favorite_delete_failed_tracking);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showCollectBanner(title, string, true);
            return;
        }
        List<FinderItem> list = this.findItems;
        if (list != null) {
            Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 0 && this.deletePosition >= 0 && this.currentPosition == selectPosition) {
                FinderUtils finderUtils = FinderUtils.INSTANCE;
                List<FinderItem> list2 = this.findItems;
                Intrinsics.checkNotNull(list2);
                String id = list2.get(this.deletePosition).getId();
                AuthenticationManager authenticationManager = this.authenticationManager;
                finderUtils.removeCollectFacilityId(id + (authenticationManager != null ? authenticationManager.getUserSwid() : null));
                int i = this.deletePosition;
                List<FinderItem> list3 = this.findItems;
                Intrinsics.checkNotNull(list3);
                String id2 = list3.get(this.deletePosition).getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                deleteData(i, id2, true);
            }
        }
        CollectBean unCollectSuccess = getAcpUtils().getCollectAcpConfigure().getUnCollectSuccess();
        title = unCollectSuccess != null ? unCollectSuccess.getTitle() : null;
        String string2 = getString(R.string.my_favorite_delete_success_tracking);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        showCollectBanner(title, string2, false);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentMyFavoriteBinding fragmentMyFavoriteBinding = this.viewBinding;
        FragmentMyFavoriteBinding fragmentMyFavoriteBinding2 = null;
        if (fragmentMyFavoriteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentMyFavoriteBinding = null;
        }
        fragmentMyFavoriteBinding.myFavoriteListView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        if (getAcpUtils().getCollectAcpConfigure() != null) {
            getMyFavoriteAdapter().setItemInfo(getAcpUtils().getCollectAcpConfigure().getDelete(), getAcpUtils().getCollectAcpConfigure().getUnavailableSavedItem());
        }
        FragmentMyFavoriteBinding fragmentMyFavoriteBinding3 = this.viewBinding;
        if (fragmentMyFavoriteBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentMyFavoriteBinding2 = fragmentMyFavoriteBinding3;
        }
        fragmentMyFavoriteBinding2.myFavoriteListView.setAdapter(getMyFavoriteAdapter());
        getMyFavoriteAdapter().setOnClickListener(new MyFavoriteAdapter.OnClickLister() { // from class: com.disney.wdpro.park.fragments.MyFavoriteFragment.onViewCreated.2
            @Override // com.disney.wdpro.park.fragments.adapter.MyFavoriteAdapter.OnClickLister
            public void onDeleteClick(String id, int position, boolean normalState) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (MyFavoriteFragment.this.findItems != null) {
                    List list = MyFavoriteFragment.this.findItems;
                    Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
                    Intrinsics.checkNotNull(numValueOf);
                    if (numValueOf.intValue() > 0) {
                        AnalyticsHelper analyticsHelper = ((BaseFragment) MyFavoriteFragment.this).analyticsHelper;
                        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_SCREEN_TYPE);
                        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_PAGE_NAME);
                        MyFavoriteFragment myFavoriteFragment = MyFavoriteFragment.this;
                        List list2 = myFavoriteFragment.findItems;
                        Intrinsics.checkNotNull(list2);
                        String id2 = ((FinderItem) list2.get(position)).getId();
                        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                        Map.Entry entryImmutableEntry3 = Maps.immutableEntry("facility_id", myFavoriteFragment.splitFacilityId(id2));
                        List list3 = MyFavoriteFragment.this.findItems;
                        Intrinsics.checkNotNull(list3);
                        analyticsHelper.trackEvent(ParkLibAnalyticsConstants.MY_FAVORITE_EVENT_DELETE_CLICK, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("entity_type", ((FinderItem) list3.get(position)).getType().getType()));
                    }
                }
                MyFavoriteFragment.this.deleteItem(position, id);
            }

            @Override // com.disney.wdpro.park.fragments.adapter.MyFavoriteAdapter.OnClickLister
            public void onItemClick(FinderItem findItem, String id, int position, boolean normalState) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (!normalState) {
                    MyFavoriteFragment.this.showDeleteExpiredConfirmDialog(position, id);
                    return;
                }
                MyFavoriteFragment myFavoriteFragment = MyFavoriteFragment.this;
                Intrinsics.checkNotNull(findItem);
                myFavoriteFragment.navigateFinderDetail(findItem);
            }
        });
        getMyFavoriteAdapter().setFacilities(this.findItems);
        observeLiveData();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAssembleUpsellManager(AssembleUpsellManager assembleUpsellManager) {
        Intrinsics.checkNotNullParameter(assembleUpsellManager, "<set-?>");
        this.assembleUpsellManager = assembleUpsellManager;
    }

    public final void setFacilityDAO(FacilityDAO facilityDAO) {
        Intrinsics.checkNotNullParameter(facilityDAO, "<set-?>");
        this.facilityDAO = facilityDAO;
    }

    public final void setMyFavoriteAdapter(MyFavoriteAdapter myFavoriteAdapter) {
        Intrinsics.checkNotNullParameter(myFavoriteAdapter, "<set-?>");
        this.myFavoriteAdapter = myFavoriteAdapter;
    }

    public final void setMyFavoriteManager(MyFavoriteManager myFavoriteManager) {
        Intrinsics.checkNotNullParameter(myFavoriteManager, "<set-?>");
        this.myFavoriteManager = myFavoriteManager;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public final String splitFacilityId(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        if (!StringsKt.contains$default((CharSequence) facilityId, (CharSequence) Constants.SEMICOLON_STRING, false, 2, (Object) null)) {
            return facilityId;
        }
        String strSubstring = facilityId.substring(0, StringsKt.indexOf$default((CharSequence) facilityId, Constants.SEMICOLON_STRING, 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
