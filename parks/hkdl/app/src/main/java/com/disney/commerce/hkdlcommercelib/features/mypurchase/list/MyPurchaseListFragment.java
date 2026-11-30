package com.disney.commerce.hkdlcommercelib.features.mypurchase.list;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.fragment.app.r0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.navigation.z;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceBasePagerFragmentBinding;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.base.BasePagerFragment;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseViewModel;
import com.disney.commerce.hkdlcommercelib.models.enums.IntentRequest;
import com.disney.commerce.hkdlcommercelib.models.ui.DPAItemUsageStatus;
import com.disney.commerce.hkdlcommercelib.models.ui.DPAItemUsageStatusKt;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import com.disney.hkdlcore.extensions.LoadingXKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.viewmodels.HKDLBaseViewModel;
import com.disney.hkdlcore.viewmodels.HKDLBaseViewModelKt;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0017H\u0016¢\u0006\u0004\b\u0011\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R!\u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchaseListFragment;", "Lcom/disney/commerce/hkdlcommercelib/features/base/BasePagerFragment;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "onDpaReady", "checkIsDPAReady", C4Constants.LogDomain.DEFAULT, "title", "()Ljava/lang/String;", "Landroidx/viewpager2/adapter/a;", "createPagerFragmentAdapter", "()Landroidx/viewpager2/adapter/a;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", C4Constants.LogDomain.DEFAULT, "index", "tabName", "(I)Ljava/lang/String;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceBasePagerFragmentBinding;", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceBasePagerFragmentBinding;)V", "observeViewModel", "Landroidx/activity/result/ActivityResult;", "result", "requestCode", "onIntentLauncherResult", "(Landroidx/activity/result/ActivityResult;I)V", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchaseListFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchaseListFragmentArgs;", "args", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPAItemUsageStatus;", "status$delegate", "Lkotlin/Lazy;", "getStatus", "()Ljava/util/List;", "status", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;", "myPurchaseViewModel$delegate", "getMyPurchaseViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;", "myPurchaseViewModel", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyPurchaseListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPurchaseListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchaseListFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,125:1\n42#2,3:126\n172#3,9:129\n1400#4,2:138\n*S KotlinDebug\n*F\n+ 1 MyPurchaseListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchaseListFragment\n*L\n30#1:126,3\n35#1:129,9\n88#1:138,2\n*E\n"})
public final class MyPurchaseListFragment extends BasePagerFragment {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: myPurchaseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy myPurchaseViewModel;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(MyPurchaseListFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchaseListFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m183invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: status$delegate, reason: from kotlin metadata */
    private final Lazy status = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.d
        public final Object invoke() {
            return MyPurchaseListFragment.status_delegate$lambda$0();
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[IntentRequest.values().length];
            try {
                iArr[IntentRequest.login.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CommonResourceStatus.values().length];
            try {
                iArr2[CommonResourceStatus.loading.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public MyPurchaseListFragment() {
        final Function0 function0 = null;
        this.myPurchaseViewModel = r0.b(this, Reflection.getOrCreateKotlinClass(MyPurchaseViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchaseListFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m180invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchaseListFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t5.a invoke() {
                t5.a aVar;
                Function0 function1 = function0;
                if (function1 != null && (aVar = (t5.a) function1.invoke()) != null) {
                    return aVar;
                }
                t5.a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<u1.c>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchaseListFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m182invoke() {
                u1.c defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void checkIsDPAReady() throws NoWhenBranchMatchedException {
        LoadingXKt.setLoading(this, CommerceXKt.getDPAReadyStatus(getMyPurchaseViewModel()) != CommonResourceStatus.loading ? LoadingState.Completed.INSTANCE : LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
        CommonResourceStatus dPAReadyStatus = CommerceXKt.getDPAReadyStatus(getMyPurchaseViewModel());
        if ((dPAReadyStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$1[dPAReadyStatus.ordinal()]) == 1) {
            CommerceXKt.commonResourceManager(getMyPurchaseViewModel()).isResourceUpdated().observe(getViewLifecycleOwner(), new MyPurchaseListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.e
                public final Object invoke(Object obj) {
                    return MyPurchaseListFragment.checkIsDPAReady$lambda$0(this.a, (CommonResourceStatus) obj);
                }
            }));
        } else {
            onDpaReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkIsDPAReady$lambda$0(MyPurchaseListFragment myPurchaseListFragment, CommonResourceStatus commonResourceStatus) {
        if (commonResourceStatus != CommonResourceStatus.loading) {
            myPurchaseListFragment.onDpaReady();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MyPurchaseListFragmentArgs getArgs() {
        return (MyPurchaseListFragmentArgs) this.args.getValue();
    }

    private final MyPurchaseViewModel getMyPurchaseViewModel() {
        return (MyPurchaseViewModel) this.myPurchaseViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DPAItemUsageStatus> getStatus() {
        return (List) this.status.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit observeViewModel$lambda$0(MyPurchaseListFragment myPurchaseListFragment, Boolean bool) throws NoWhenBranchMatchedException {
        LoadingXKt.setLoading(myPurchaseListFragment, (bool.booleanValue() || CommerceXKt.getDPAReadyStatus(myPurchaseListFragment.getMyPurchaseViewModel()) == CommonResourceStatus.loading) ? LoadingState.FullScreenLoadingEnableToolbar.INSTANCE : LoadingState.Completed.INSTANCE);
        return Unit.INSTANCE;
    }

    private final void onDpaReady() {
        getBinding().toolBar.setNavbarType(new NavbarType.Back(title(), false, null, 6, null));
        getBinding().viewPager.setAdapter(createPagerFragmentAdapter());
        HKDLBaseViewModel.dispatch$default(getMyPurchaseViewModel(), MyPurchaseViewModel.Input.Fetch.INSTANCE, true, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List status_delegate$lambda$0() {
        return ArraysKt.toList(DPAItemUsageStatus.values());
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BasePagerFragment
    public androidx.viewpager2.adapter.a createPagerFragmentAdapter() {
        return new androidx.viewpager2.adapter.a() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchaseListFragment.createPagerFragmentAdapter.1
            {
                super(MyPurchaseListFragment.this);
            }

            public Fragment createFragment(int position) {
                MyPurchasePagerFragment.Companion companion = MyPurchasePagerFragment.INSTANCE;
                DPAItemUsageStatus dPAItemUsageStatus = (DPAItemUsageStatus) MyPurchaseListFragment.this.getStatus().get(position);
                String listingsId = MyPurchaseListFragment.this.getArgs().getListingsId();
                if (listingsId == null) {
                    listingsId = C4Constants.LogDomain.DEFAULT;
                }
                return companion.create(dPAItemUsageStatus, listingsId);
            }

            public int getItemCount() {
                return MyPurchaseListFragment.this.getStatus().size();
            }
        };
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void observeViewModel() {
        super.observeViewModel();
        HKDLBaseViewModelKt.init(getMyPurchaseViewModel(), this);
        getMyPurchaseViewModel().isProcessing().observe(this, new MyPurchaseListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.f
            public final Object invoke(Object obj) {
                return MyPurchaseListFragment.observeViewModel$lambda$0(this.a, (Boolean) obj);
            }
        }));
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onIntentLauncherResult(ActivityResult result, int requestCode) {
        IntentRequest intentRequest;
        r activity;
        Intrinsics.checkNotNullParameter(result, "result");
        super.onIntentLauncherResult(result, requestCode);
        IntentRequest[] intentRequestArrValues = IntentRequest.values();
        int length = intentRequestArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                intentRequest = null;
                break;
            }
            intentRequest = intentRequestArrValues[i];
            if (intentRequest.ordinal() == requestCode) {
                break;
            } else {
                i++;
            }
        }
        if ((intentRequest == null ? -1 : WhenMappings.$EnumSwitchMapping$0[intentRequest.ordinal()]) == 1 && (activity = getActivity()) != null) {
            if (HKDLProfileUtils.isLoggedIn(requireContext()).booleanValue()) {
                HKDLBaseViewModel.dispatch$default(getMyPurchaseViewModel(), MyPurchaseViewModel.Input.Fetch.INSTANCE, true, null, null, 12, null);
            } else {
                activity.finish();
            }
        }
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BasePagerFragment
    public String tabName(int index) {
        DPAItemUsageStatus dPAItemUsageStatus = getStatus().get(index);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return DPAItemUsageStatusKt.displayName(dPAItemUsageStatus, contextRequireContext);
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BasePagerFragment
    public String title() {
        return ViewKt.localize((Fragment) this, "my_purchases_page_title");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        checkIsDPAReady();
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BasePagerFragment, com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceBasePagerFragmentBinding commerceBasePagerFragmentBinding) {
        Intrinsics.checkNotNullParameter(commerceBasePagerFragmentBinding, "<this>");
        ImageButton imageButton = getBinding().toolBar.getBinding().toolbarIconLeft;
        Intrinsics.checkNotNullExpressionValue(imageButton, "toolbarIconLeft");
        ViewXKt.setContentDesc$default(imageButton, AutomationID.DPA_BUTTON_NAVIGATION_BAR_BACK, null, 2, null);
        TextView textView = getBinding().toolBar.getBinding().toolbarTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "toolbarTitle");
        ViewXKt.setContentDesc$default(textView, AutomationID.DPA_LABEL_NAVIGATION_BAR_TITLE, null, 2, null);
        TabLayout tabLayout = commerceBasePagerFragmentBinding.tabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
        ViewKt.visibleGone(tabLayout, false);
        getMyPurchaseViewModel().getAnalyticsTracker().trackPage("commerce/mypurchases/");
    }
}
