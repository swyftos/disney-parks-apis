package com.disney.commerce.hkdlcommercelib.features.mypurchase.list;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.r;
import androidx.fragment.app.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseViewModel;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity;
import com.disney.commerce.hkdlcommercelib.models.enums.IntentRequest;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseResponse;
import com.disney.commerce.hkdlcommercelib.models.ui.DPAItemUsageStatus;
import com.disney.commerce.hkdlcommercelib.models.ui.DPAItemUsageStatusKt;
import com.disney.hkdlcore.databinding.EmptyViewBinding;
import com.disney.hkdlcore.extensions.MarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.utilities.EnumBundle;
import com.disney.hkdlcore.utilities.EnumBundleKt;
import com.disney.hkdlcore.viewmodels.HKDLBaseViewModel;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchasePagerFragment;", "Lcom/disney/commerce/hkdlcommercelib/features/base/BaseRecyclerViewFragment;", "<init>", "()V", "status", "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPAItemUsageStatus;", "getStatus", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/DPAItemUsageStatus;", "status$delegate", "Lcom/disney/hkdlcore/utilities/EnumBundle;", "myPurchaseViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;", "getMyPurchaseViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;", "myPurchaseViewModel$delegate", "Lkotlin/Lazy;", "adapter", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchaseItemAdapter;", "getAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchaseItemAdapter;", "adapter$delegate", "getAnalyticsPageName", C4Constants.LogDomain.DEFAULT, "observeViewModel", C4Constants.LogDomain.DEFAULT, "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initUI", "onIntentLauncherResult", "result", "Landroidx/activity/result/ActivityResult;", "requestCode", C4Constants.LogDomain.DEFAULT, "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyPurchasePagerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPurchasePagerFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchasePagerFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n172#2,9:118\n1400#3,2:127\n774#4:129\n865#4,2:130\n774#4:132\n865#4,2:133\n*S KotlinDebug\n*F\n+ 1 MyPurchasePagerFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchasePagerFragment\n*L\n39#1:118,9\n102#1:127,2\n53#1:129\n53#1:130,2\n55#1:132\n55#1:133,2\n*E\n"})
public final class MyPurchasePagerFragment extends BaseRecyclerViewFragment {

    /* JADX INFO: renamed from: myPurchaseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy myPurchaseViewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(MyPurchasePagerFragment.class, "status", "getStatus()Lcom/disney/commerce/hkdlcommercelib/models/ui/DPAItemUsageStatus;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: status$delegate, reason: from kotlin metadata */
    private final EnumBundle status = new EnumBundle();

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.i
        public final Object invoke() {
            return MyPurchasePagerFragment.adapter_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchasePagerFragment$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "create", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchasePagerFragment;", "status", "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPAItemUsageStatus;", "listingsId", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MyPurchasePagerFragment create(DPAItemUsageStatus status, String listingsId) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(listingsId, "listingsId");
            final MyPurchasePagerFragment myPurchasePagerFragment = new MyPurchasePagerFragment();
            Bundle bundle = EnumBundleKt.toBundle(status, new PropertyReference0Impl(myPurchasePagerFragment) { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchasePagerFragment$Companion$create$1$bundle$1
                public Object get() {
                    return ((MyPurchasePagerFragment) ((CallableReference) this).receiver).getStatus();
                }
            });
            bundle.putString("listingsId", listingsId);
            myPurchasePagerFragment.setArguments(bundle);
            return myPurchasePagerFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IntentRequest.values().length];
            try {
                iArr[IntentRequest.login.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MyPurchasePagerFragment() {
        final Function0 function0 = null;
        this.myPurchaseViewModel = r0.b(this, Reflection.getOrCreateKotlinClass(MyPurchaseViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchasePagerFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m184invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchasePagerFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0<u1.c>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchasePagerFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m186invoke() {
                u1.c defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MyPurchaseItemAdapter adapter_delegate$lambda$0(MyPurchasePagerFragment myPurchasePagerFragment) {
        return new MyPurchaseItemAdapter(myPurchasePagerFragment.getStatus(), myPurchasePagerFragment.getMyPurchaseViewModel());
    }

    private final MyPurchaseViewModel getMyPurchaseViewModel() {
        return (MyPurchaseViewModel) this.myPurchaseViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DPAItemUsageStatus getStatus() {
        return (DPAItemUsageStatus) this.status.getValue((Object) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void initUI() throws NoWhenBranchMatchedException {
        FrameLayout frameLayout = getBinding().loEmpty;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "loEmpty");
        EmptyViewBinding emptyViewBindingInflate = EmptyViewBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNull(emptyViewBindingInflate);
        ViewKt.set(emptyViewBindingInflate, DPAItemUsageStatusKt.emptyStatus(getStatus()));
        emptyViewBindingInflate.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPurchasePagerFragment.initUI$lambda$0$0(this.a, view);
            }
        });
        HyperionButton hyperionButton = emptyViewBindingInflate.btnAction;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnAction");
        ViewKt.gone(hyperionButton);
        Unit unit = Unit.INSTANCE;
        LinearLayout root = emptyViewBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewXKt.replaceViews(frameLayout, root);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.margin_xlarge);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.margin_normal);
        RecyclerView recyclerView = getBinding().recyclerView;
        recyclerView.setPadding(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset2);
        recyclerView.setClipToPadding(false);
        Intrinsics.checkNotNull(recyclerView);
        ViewKt.replaceItemDecorations(recyclerView, new MarginDecoration(0, 0, 0, dimensionPixelOffset, 7, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$0$0(MyPurchasePagerFragment myPurchasePagerFragment, View view) {
        myPurchasePagerFragment.getMyPurchaseViewModel().getAnalyticsTracker().trackAction(null, "ShopNow", MapsKt.mapOf(TuplesKt.to("link.category", "MyPurchases")));
        r activity = myPurchasePagerFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        Intent intent = new Intent(myPurchasePagerFragment.getContext(), (Class<?>) OnePlatformActivity.class);
        Bundle bundle = new Bundle();
        Bundle arguments = myPurchasePagerFragment.getArguments();
        bundle.putString("listingsId", arguments != null ? arguments.getString("listingsId") : null);
        intent.putExtras(bundle);
        Context context = myPurchasePagerFragment.getContext();
        if (context != null) {
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observeViewModel$lambda$0(MyPurchaseViewModel.ViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$observe");
        return viewModel.getMyPurchase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$1(MyPurchasePagerFragment myPurchasePagerFragment, List list) {
        if (list != null) {
            if (myPurchasePagerFragment.getStatus() == DPAItemUsageStatus.available) {
                MyPurchaseItemAdapter adapter = myPurchasePagerFragment.getAdapter();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((MyPurchaseResponse) obj).getActive()) {
                        arrayList.add(obj);
                    }
                }
                adapter.submit(arrayList);
            } else {
                MyPurchaseItemAdapter adapter2 = myPurchasePagerFragment.getAdapter();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (!((MyPurchaseResponse) obj2).getActive()) {
                        arrayList2.add(obj2);
                    }
                }
                adapter2.submit(arrayList2);
            }
            FrameLayout frameLayout = myPurchasePagerFragment.getBinding().loEmpty;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "loEmpty");
            ViewKt.visibleGone(frameLayout, list.isEmpty());
        }
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment, com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void observeViewModel() {
        super.observeViewModel();
        getMyPurchaseViewModel().observe(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.j
            public final Object invoke(Object obj) {
                return MyPurchasePagerFragment.observeViewModel$lambda$0((MyPurchaseViewModel.ViewModel) obj);
            }
        }, this, new s0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.k
            public final void onChanged(Object obj) {
                MyPurchasePagerFragment.observeViewModel$lambda$1(this.a, (List) obj);
            }
        });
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUI();
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment
    public MyPurchaseItemAdapter getAdapter() {
        return (MyPurchaseItemAdapter) this.adapter.getValue();
    }
}
