package com.disney.commerce.hkdlcommercelib.features.mypurchase.record;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.navigation.m1;
import androidx.navigation.n0;
import androidx.navigation.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaPurchaseRecordBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceMessageBarBinding;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.extensions.NavigationXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.base.ImageAdapter;
import com.disney.commerce.hkdlcommercelib.features.base.NestedAdapter;
import com.disney.commerce.hkdlcommercelib.features.base.RecyclerViewHorizontalScrollIndicator;
import com.disney.commerce.hkdlcommercelib.features.custom.detail.CustomDetailSectionAdapter;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseViewModel;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseProductGuest;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseProductPOI;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseResponse;
import com.disney.commerce.hkdlcommercelib.models.ui.DPADetailSection;
import com.disney.commerce.hkdlcommercelib.models.ui.DPADetailSectionType;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.Item;
import com.disney.commerce.hkdlcommercelib.models.ui.ItemDetail;
import com.disney.commerce.hkdlcommercelib.models.ui.POIInfo;
import com.disney.commerce.hkdlcommercelib.models.ui.ProductPackageType;
import com.disney.commerce.hkdlcommercelib.utilities.TabLayoutRecyclerViewMediator;
import com.disney.hkdlcore.data.model.OnePlatformImportantDetail;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.extensions.MarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityParkLocationDisplay;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\"\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R-\u0010\u001b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0018\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceDpaPurchaseRecordBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceDpaPurchaseRecordBinding;", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceDpaPurchaseRecordBinding;)V", "observeViewModel", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "listing", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "Lcom/disney/commerce/hkdlcommercelib/features/base/NestedAdapter;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductPOI;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem;", "guestAdapter$delegate", "Lkotlin/Lazy;", "getGuestAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/base/NestedAdapter;", "guestAdapter", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordFragmentArgs;", "args", "com/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordFragment$adapter$2$1", "adapter$delegate", "getAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordFragment$adapter$2$1;", "adapter", "Lcom/disney/commerce/hkdlcommercelib/features/base/ImageAdapter;", "imageAdapter$delegate", "getImageAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/base/ImageAdapter;", "imageAdapter", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;", "myPurchaseViewModel$delegate", "getMyPurchaseViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;", "myPurchaseViewModel", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "getProduct", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "product", "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse;", "getPurchase", "()Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse;", "purchase", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDPAPurchaseRecordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DPAPurchaseRecordFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,332:1\n42#2,3:333\n172#3,9:336\n1#4:345\n1#4:356\n1617#5,9:346\n1869#5:355\n1870#5:357\n1626#5:358\n1563#5:361\n1634#5,3:362\n774#5:365\n865#5,2:366\n1573#5:368\n1604#5,4:369\n216#6,2:359\n37#7,2:373\n*S KotlinDebug\n*F\n+ 1 DPAPurchaseRecordFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordFragment\n*L\n91#1:333,3\n129#1:336,9\n156#1:356\n156#1:346,9\n156#1:355\n156#1:357\n156#1:358\n321#1:361\n321#1:362,3\n62#1:365\n62#1:366,2\n80#1:368\n80#1:369,4\n196#1:359,2\n239#1:373,2\n*E\n"})
public final class DPAPurchaseRecordFragment extends HKDLBaseFragment<CommerceDpaPurchaseRecordBinding> {
    public static final int $stable = 8;
    private OnePlatformListing listing;

    /* JADX INFO: renamed from: myPurchaseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy myPurchaseViewModel;

    /* JADX INFO: renamed from: guestAdapter$delegate, reason: from kotlin metadata */
    private final Lazy guestAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.a
        public final Object invoke() {
            return DPAPurchaseRecordFragment.guestAdapter_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(DPAPurchaseRecordFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m190invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.b
        public final Object invoke() {
            return DPAPurchaseRecordFragment.adapter_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: imageAdapter$delegate, reason: from kotlin metadata */
    private final Lazy imageAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.c
        public final Object invoke() {
            return DPAPurchaseRecordFragment.imageAdapter_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$observeViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$observeViewModel$1", f = "DPAPurchaseRecordFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$observeViewModel$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$observeViewModel$1$1", f = "DPAPurchaseRecordFragment.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00461 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ DPAPurchaseRecordFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$observeViewModel$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$observeViewModel$1$1$1", f = "DPAPurchaseRecordFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00471 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ DPAPurchaseRecordFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00471(DPAPurchaseRecordFragment dPAPurchaseRecordFragment, Continuation<? super C00471> continuation) {
                    super(2, continuation);
                    this.this$0 = dPAPurchaseRecordFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00471 c00471 = new C00471(this.this$0, continuation);
                    c00471.L$0 = obj;
                    return c00471;
                }

                public final Object invokeSuspend(Object obj) {
                    Pair pair = (Pair) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    DPAPurchaseRecordFragment$adapter$2$1 adapter = this.this$0.getAdapter();
                    HKDLProductCatalog product = this.this$0.getProduct();
                    Context contextRequireContext = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    Map<String, OnePlatformImportantDetail> importDetails = this.this$0.getMyPurchaseViewModel().getImportDetails();
                    OnePlatformListing onePlatformListing = this.this$0.listing;
                    String str = null;
                    String howToUseDeeplink = onePlatformListing != null ? onePlatformListing.getHowToUseDeeplink() : null;
                    String str2 = (ya.m.b(pair != null ? (String) pair.getFirst() : null) && ya.m.b(this.this$0.getProduct().getTncUrl()) && pair != null) ? (String) pair.getFirst() : null;
                    if (ya.m.b(pair != null ? (String) pair.getSecond() : null) && ya.m.b(this.this$0.getProduct().getCancelPolicyUrl()) && pair != null) {
                        str = (String) pair.getSecond();
                    }
                    adapter.submit(HKDLProductCatalog.productDetailSection$default(product, contextRequireContext, true, importDetails, null, howToUseDeeplink, str, str2, 8, null));
                    return Unit.INSTANCE;
                }

                public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                    return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00461(DPAPurchaseRecordFragment dPAPurchaseRecordFragment, Continuation<? super C00461> continuation) {
                super(2, continuation);
                this.this$0 = dPAPurchaseRecordFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00461(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Pair<String, String>> tncAndCancelPolicy = this.this$0.getMyPurchaseViewModel().getTncAndCancelPolicy();
                    C00471 c00471 = new C00471(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(tncAndCancelPolicy, c00471, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DPAPurchaseRecordFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00461(DPAPurchaseRecordFragment.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public DPAPurchaseRecordFragment() {
        final Function0 function0 = null;
        this.myPurchaseViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(MyPurchaseViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m187invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0<u1.c>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m189invoke() {
                u1.c defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$adapter$2$1] */
    public static final DPAPurchaseRecordFragment$adapter$2$1 adapter_delegate$lambda$0(final DPAPurchaseRecordFragment dPAPurchaseRecordFragment) {
        return new CustomDetailSectionAdapter() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment$adapter$2$1
            /* JADX WARN: Illegal instructions before constructor call */
            {
                com.disney.wdpro.commons.d dVar = null;
                super(false, dVar, 2, dVar);
            }

            @Override // com.disney.hkdlcore.views.bases.HKDLBaseAdapter
            public void onClickRoot(HKDLViewHolder hKDLViewHolder, DPADetailSection dPADetailSection) {
                ItemDetail itemDetail;
                String howToUseDeeplink;
                Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
                Intrinsics.checkNotNullParameter(dPADetailSection, "model");
                if (dPADetailSection.getType() != DPADetailSectionType.HOW_TO_USE) {
                    n0 n0VarA = androidx.navigation.fragment.c.a(this.this$0);
                    DPADetailSection[] dPADetailSectionArr = (DPADetailSection[]) getData().toArray(new DPADetailSection[0]);
                    Item item = this.this$0.getProduct().getItem();
                    DPAPurchaseRecordFragmentDirections.ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment actionDPAPurchaseRecordFragmentToDPASectionDetailFragment = DPAPurchaseRecordFragmentDirections.actionDPAPurchaseRecordFragmentToDPASectionDetailFragment(dPADetailSectionArr, dPADetailSection, ((item == null || (itemDetail = item.getItemDetail()) == null) ? null : itemDetail.getPackageType()) == ProductPackageType.SINGLE);
                    Intrinsics.checkNotNullExpressionValue(actionDPAPurchaseRecordFragmentToDPASectionDetailFragment, "actionDPAPurchaseRecordF…ectionDetailFragment(...)");
                    n0VarA.M(actionDPAPurchaseRecordFragmentToDPASectionDetailFragment);
                    this.this$0.getMyPurchaseViewModel().getAnalyticsTracker().trackAction(null, dPADetailSection.getTitle(), MapsKt.mapOf(new Pair[]{TuplesKt.to("onesourceid", this.this$0.getProduct().getProductCode()), TuplesKt.to("link.category", "MyPurchases")}));
                    return;
                }
                OnePlatformListing onePlatformListing = this.this$0.listing;
                if (onePlatformListing == null || (howToUseDeeplink = onePlatformListing.getHowToUseDeeplink()) == null) {
                    return;
                }
                DPAPurchaseRecordFragment dPAPurchaseRecordFragment2 = this.this$0;
                if (StringsKt.isBlank(howToUseDeeplink)) {
                    return;
                }
                dPAPurchaseRecordFragment2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(howToUseDeeplink)));
                dPAPurchaseRecordFragment2.getMyPurchaseViewModel().getAnalyticsTracker().trackAction(null, dPADetailSection.getTitle());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DPAPurchaseRecordFragment$adapter$2$1 getAdapter() {
        return (DPAPurchaseRecordFragment$adapter$2$1) this.adapter.getValue();
    }

    private final DPAPurchaseRecordFragmentArgs getArgs() {
        return (DPAPurchaseRecordFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NestedAdapter<List<MyPurchaseProductPOI>, DPAPurchaseRecordLocationItem> getGuestAdapter() {
        return (NestedAdapter) this.guestAdapter.getValue();
    }

    private final ImageAdapter getImageAdapter() {
        return (ImageAdapter) this.imageAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MyPurchaseViewModel getMyPurchaseViewModel() {
        return (MyPurchaseViewModel) this.myPurchaseViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HKDLProductCatalog getProduct() {
        Context context = getContext();
        HKDLProductCatalog productInfo = context != null ? getArgs().getItem().getProductInfo(context) : null;
        Intrinsics.checkNotNull(productInfo);
        return productInfo;
    }

    private final MyPurchaseResponse getPurchase() {
        MyPurchaseResponse item = getArgs().getItem();
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        return item;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NestedAdapter guestAdapter_delegate$lambda$0(final DPAPurchaseRecordFragment dPAPurchaseRecordFragment) {
        return new NestedAdapter(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.h
            public final Object invoke(Object obj) {
                return DPAPurchaseRecordFragment.guestAdapter_delegate$lambda$0$0((RecyclerView) obj);
            }
        }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.i
            public final Object invoke(Object obj) {
                return DPAPurchaseRecordFragment.guestAdapter_delegate$lambda$0$1((List) obj);
            }
        }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.j
            public final Object invoke(Object obj) {
                return DPAPurchaseRecordFragment.guestAdapter_delegate$lambda$0$2(this.a, (List) obj);
            }
        }, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit guestAdapter_delegate$lambda$0$0(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "$this$NestedAdapter");
        ViewKt.replaceItemDecorations(recyclerView, new MarginDecoration(recyclerView.getResources().getDimensionPixelSize(j70.d.margin_normal), recyclerView.getResources().getDimensionPixelSize(j70.d.margin_normal), recyclerView.getResources().getDimensionPixelSize(j70.d.margin_normal), 0, 8, null));
        recyclerView.setPadding(0, 0, 0, recyclerView.getResources().getDimensionPixelSize(j70.d.margin_xlarge));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HKDLBaseAdapter guestAdapter_delegate$lambda$0$1(List list) {
        Intrinsics.checkNotNullParameter(list, "$this$NestedAdapter");
        return new DPAPurchaseRecordLocationItemAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 guestAdapter_delegate$lambda$0$2(DPAPurchaseRecordFragment dPAPurchaseRecordFragment, List list) {
        ItemDetail itemDetail;
        ItemDetail itemDetail2;
        Intrinsics.checkNotNullParameter(list, "$this$NestedAdapter");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((MyPurchaseProductPOI) obj).getIsUsed()) {
                arrayList.add(obj);
            }
        }
        String.valueOf(arrayList.size());
        Item item = dPAPurchaseRecordFragment.getProduct().getItem();
        int maxSelection = (item == null || (itemDetail2 = item.getItemDetail()) == null) ? 0 : itemDetail2.getMaxSelection();
        int size = maxSelection - arrayList.size();
        Item item2 = dPAPurchaseRecordFragment.getProduct().getItem();
        List listListOf = CollectionsKt.listOf(new DPAPurchaseRecordLocationItem[]{new DPAPurchaseRecordLocationItem.Remains(size, maxSelection, ((item2 == null || (itemDetail = item2.getItemDetail()) == null) ? null : itemDetail.getPackageType()) != ProductPackageType.SINGLE), new DPAPurchaseRecordLocationItem.Title(StringsKt.replace$default(ViewKt.localize((Fragment) dPAPurchaseRecordFragment, "my_purchases_detail_available_locations"), "{{#}}", String.valueOf(arrayList.size()), false, 4, (Object) null), false, arrayList.size(), 2, null)});
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(new DPAPurchaseRecordLocationItem.Item((MyPurchaseProductPOI) obj2, i, false, 4, null));
            i = i2;
        }
        return new androidx.lifecycle.r0(CollectionsKt.plus(listListOf, arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageAdapter imageAdapter_delegate$lambda$0() {
        return new ImageAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(DPAPurchaseRecordFragment dPAPurchaseRecordFragment, TabLayout.f fVar, int i) {
        Intrinsics.checkNotNullParameter(fVar, "tab");
        TabLayout.TabView tabView = fVar.i;
        Intrinsics.checkNotNullExpressionValue(tabView, "view");
        ViewXKt.setContentDesc(tabView, AutomationID.DPA_BUTTON_GUEST, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(i))));
        fVar.u(StringsKt.replace$default(ViewKt.localize((Fragment) dPAPurchaseRecordFragment, "my_purchases_detail_Guest"), "{{#}}", String.valueOf(i + 1), false, 4, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5(DPAPurchaseRecordFragment dPAPurchaseRecordFragment, View view) {
        n0 n0VarA = androidx.navigation.fragment.c.a(dPAPurchaseRecordFragment);
        m1 m1VarActionDPAPurchaseRecordFragmentToGuestNamingFragment = DPAPurchaseRecordFragmentDirections.actionDPAPurchaseRecordFragmentToGuestNamingFragment();
        Intrinsics.checkNotNullExpressionValue(m1VarActionDPAPurchaseRecordFragmentToGuestNamingFragment, "actionDPAPurchaseRecordF…oGuestNamingFragment(...)");
        n0VarA.N(m1VarActionDPAPurchaseRecordFragmentToGuestNamingFragment, NavigationXKt.popUpNavAnimation$default(null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6(DPAPurchaseRecordFragment dPAPurchaseRecordFragment, View view) {
        n0 n0VarA = androidx.navigation.fragment.c.a(dPAPurchaseRecordFragment);
        DPAPurchaseRecordFragmentDirections.ActionDPAPurchaseRecordFragmentToGuestQRCodeFragment actionDPAPurchaseRecordFragmentToGuestQRCodeFragment = DPAPurchaseRecordFragmentDirections.actionDPAPurchaseRecordFragmentToGuestQRCodeFragment((MyPurchaseProductGuest[]) dPAPurchaseRecordFragment.getPurchase().getGuests().toArray(new MyPurchaseProductGuest[0]));
        Intrinsics.checkNotNullExpressionValue(actionDPAPurchaseRecordFragmentToGuestQRCodeFragment, "actionDPAPurchaseRecordF…oGuestQRCodeFragment(...)");
        n0VarA.M(actionDPAPurchaseRecordFragmentToGuestQRCodeFragment);
        dPAPurchaseRecordFragment.getMyPurchaseViewModel().getAnalyticsTracker().trackAction(null, "RedeemDPA", MapsKt.mapOf(new Pair[]{TuplesKt.to("onesourceid", dPAPurchaseRecordFragment.getProduct().getProductCode()), TuplesKt.to("link.category", "MyPurchases")}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7(CommerceDpaPurchaseRecordBinding commerceDpaPurchaseRecordBinding, View view, int i, int i2, int i3, int i4) {
        if (commerceDpaPurchaseRecordBinding.fab.I()) {
            if (i2 > i4 + 12) {
                commerceDpaPurchaseRecordBinding.fab.O();
            }
        } else if (i2 == 0 || i2 < i4 - 12) {
            commerceDpaPurchaseRecordBinding.fab.G();
        }
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void observeViewModel() {
        super.observeViewModel();
        MyPurchaseViewModel myPurchaseViewModel = getMyPurchaseViewModel();
        String tncUrl = getProduct().getTncUrl();
        String str = C4Constants.LogDomain.DEFAULT;
        if (tncUrl == null) {
            tncUrl = C4Constants.LogDomain.DEFAULT;
        }
        String cancelPolicyUrl = getProduct().getCancelPolicyUrl();
        if (cancelPolicyUrl != null) {
            str = cancelPolicyUrl;
        }
        myPurchaseViewModel.getTncAndCancelPolicyFromUrl(tncUrl, str);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        ArrayList arrayList = new ArrayList();
        List<MyPurchaseProductGuest> guests = getPurchase().getGuests();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
        Iterator<T> it = guests.iterator();
        while (it.hasNext()) {
            arrayList2.add(Boolean.valueOf(arrayList.add(((MyPurchaseProductGuest) it.next()).toPoiFullList())));
        }
        getGuestAdapter().submit(arrayList);
        getMyPurchaseViewModel().getAnalyticsTracker().trackPage("content/mypurchases/detail/dpa", MapsKt.mapOf(TuplesKt.to("onesourceid", getProduct().getProductCode())));
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceDpaPurchaseRecordBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceDpaPurchaseRecordBinding commerceDpaPurchaseRecordBindingInflate = CommerceDpaPurchaseRecordBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceDpaPurchaseRecordBindingInflate, "inflate(...)");
        return commerceDpaPurchaseRecordBindingInflate;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01ec  */
    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(final CommerceDpaPurchaseRecordBinding commerceDpaPurchaseRecordBinding) {
        List listEmptyList;
        String strValueOf;
        String strYyyyMMdd;
        ItemDetail itemDetail;
        ItemDetail itemDetail2;
        String detailsFromList;
        ItemDetail itemDetail3;
        FacilityParkLocationDisplay locations;
        ItemDetail itemDetail4;
        ItemDetail itemDetail5;
        ItemDetail itemDetail6;
        ItemDetail itemDetail7;
        List<POIInfo> poiList;
        Intrinsics.checkNotNullParameter(commerceDpaPurchaseRecordBinding, "<this>");
        ImageButton imageButton = commerceDpaPurchaseRecordBinding.toolBar.getBinding().toolbarIconLeft;
        Intrinsics.checkNotNullExpressionValue(imageButton, "toolbarIconLeft");
        String notice = null;
        ViewXKt.setContentDesc$default(imageButton, AutomationID.DPA_BUTTON_NAVIGATION_BAR_BACK, null, 2, null);
        TextView textView = commerceDpaPurchaseRecordBinding.toolBar.getBinding().toolbarTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "toolbarTitle");
        ViewXKt.setContentDesc$default(textView, AutomationID.DPA_LABEL_NAVIGATION_BAR_TITLE, null, 2, null);
        TextView textView2 = commerceDpaPurchaseRecordBinding.tvLocation;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvLocation");
        ViewXKt.setContentDesc$default(textView2, AutomationID.DPA_LABEL_LAND, null, 2, null);
        TextView textView3 = commerceDpaPurchaseRecordBinding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(textView3, "tvTitle");
        ViewXKt.setContentDesc$default(textView3, AutomationID.DPA_LABEL_PRODUCT_TITLE, null, 2, null);
        TextView textView4 = commerceDpaPurchaseRecordBinding.tvDescription;
        Intrinsics.checkNotNullExpressionValue(textView4, "tvDescription");
        ViewXKt.setContentDesc$default(textView4, AutomationID.DPA_LABEL_PACKAGE_DESCRIPTION, null, 2, null);
        TextView textView5 = commerceDpaPurchaseRecordBinding.tvValidDate;
        Intrinsics.checkNotNullExpressionValue(textView5, "tvValidDate");
        ViewXKt.setContentDesc$default(textView5, AutomationID.DPA_LABEL_VALID_UNTIL, null, 2, null);
        TextView textView6 = commerceDpaPurchaseRecordBinding.tvYourDPA;
        Intrinsics.checkNotNullExpressionValue(textView6, "tvYourDPA");
        ViewXKt.setContentDesc$default(textView6, AutomationID.DPA_LABEL_TITLE, null, 2, null);
        TextView textView7 = commerceDpaPurchaseRecordBinding.tvYourDPADescription;
        Intrinsics.checkNotNullExpressionValue(textView7, "tvYourDPADescription");
        ViewXKt.setContentDesc$default(textView7, AutomationID.DPA_LABEL_DESCRIPTION, null, 2, null);
        TextView textView8 = commerceDpaPurchaseRecordBinding.tvEditName;
        Intrinsics.checkNotNullExpressionValue(textView8, "tvEditName");
        ViewXKt.setContentDesc$default(textView8, AutomationID.DPA_BUTTON_NAME_YOUR_FRIEND, null, 2, null);
        ExtendedFloatingActionButton extendedFloatingActionButton = commerceDpaPurchaseRecordBinding.fab;
        Intrinsics.checkNotNullExpressionValue(extendedFloatingActionButton, "fab");
        ViewXKt.setContentDesc$default(extendedFloatingActionButton, AutomationID.DPA_BUTTON_PRIMARY, null, 2, null);
        HKDLToolbar hKDLToolbar = commerceDpaPurchaseRecordBinding.toolBar;
        Intrinsics.checkNotNullExpressionValue(hKDLToolbar, "toolBar");
        AppBarLayout appBarLayout = commerceDpaPurchaseRecordBinding.appBarLayout;
        Intrinsics.checkNotNullExpressionValue(appBarLayout, "appBarLayout");
        ViewXKt.observe(hKDLToolbar, appBarLayout, ViewKt.localize((Fragment) this, "my_purchases_page_title"));
        commerceDpaPurchaseRecordBinding.rvImage.setAdapter(getImageAdapter());
        new v().attachToRecyclerView(commerceDpaPurchaseRecordBinding.rvImage);
        Item item = getProduct().getItem();
        if (item == null || (itemDetail7 = item.getItemDetail()) == null || (poiList = itemDetail7.getPoiList()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList();
            for (POIInfo pOIInfo : poiList) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Facility facilityFacilityInfo = pOIInfo.facilityInfo(contextRequireContext);
                String detailImageUrl = facilityFacilityInfo != null ? facilityFacilityInfo.getDetailImageUrl() : null;
                if (detailImageUrl != null) {
                    listEmptyList.add(detailImageUrl);
                }
            }
        }
        if (!getProduct().getIsSinglePOIOrNull()) {
            listEmptyList = CollectionsKt.flatten(CollectionsKt.listOf(new List[]{CollectionsKt.listOf(getProduct().getImageURL()), listEmptyList}));
        } else if (!StringsKt.isBlank(getProduct().getImageURL())) {
            listEmptyList = CollectionsKt.listOf(getProduct().getImageURL());
        }
        getImageAdapter().submit(listEmptyList);
        if (listEmptyList.size() > 1) {
            RecyclerView recyclerView = commerceDpaPurchaseRecordBinding.rvImage;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "rvImage");
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            ViewKt.replaceItemDecorations(recyclerView, new RecyclerViewHorizontalScrollIndicator(contextRequireContext2));
        }
        Item item2 = getProduct().getItem();
        if (item2 != null && (itemDetail6 = item2.getItemDetail()) != null) {
            itemDetail6.getTagline();
        }
        TextView textView9 = commerceDpaPurchaseRecordBinding.tvDescription;
        Item item3 = getProduct().getItem();
        textView9.setText((item3 == null || (itemDetail5 = item3.getItemDetail()) == null) ? null : itemDetail5.getTagline());
        Item item4 = getProduct().getItem();
        commerceDpaPurchaseRecordBinding.tvYourDPADescription.setText((item4 == null || (itemDetail4 = item4.getItemDetail()) == null) ? null : itemDetail4.getProductInclude());
        TextView textView10 = commerceDpaPurchaseRecordBinding.tvLocation;
        if (getProduct().getIsSinglePOIOrNull()) {
            Item item5 = getProduct().getItem();
            if (item5 == null || (itemDetail3 = item5.getItemDetail()) == null) {
                detailsFromList = null;
            } else {
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                Facility firstPOIFacility = itemDetail3.getFirstPOIFacility(true, contextRequireContext3);
                if (firstPOIFacility == null || (locations = firstPOIFacility.getLocations()) == null) {
                    detailsFromList = null;
                } else {
                    detailsFromList = locations.getDetailsFromList();
                }
            }
            strValueOf = String.valueOf(detailsFromList);
        } else {
            strValueOf = C4Constants.LogDomain.DEFAULT;
        }
        Pair pair = TuplesKt.to(textView10, strValueOf);
        Pair pair2 = TuplesKt.to(commerceDpaPurchaseRecordBinding.tvTitle, getProduct().getProductName());
        TextView textView11 = commerceDpaPurchaseRecordBinding.tvValidDate;
        String strLocalize = ViewKt.localize((Fragment) this, "my_purchases_detail_valid_date");
        Date validDate = getPurchase().getValidDate();
        if (validDate != null) {
            Context context = commerceDpaPurchaseRecordBinding.tvValidDate.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            strYyyyMMdd = CoreXKt.yyyyMMdd(validDate, context);
        } else {
            strYyyyMMdd = null;
        }
        for (Map.Entry entry : MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(textView11, StringsKt.replace$default(strLocalize, "{{date}}", String.valueOf(strYyyyMMdd), false, 4, (Object) null)), TuplesKt.to(commerceDpaPurchaseRecordBinding.tvYourDPA, ViewKt.localize((Fragment) this, "my_purchases_detail_your_dpa")), TuplesKt.to(commerceDpaPurchaseRecordBinding.tvEditName, ViewKt.localize((Fragment) this, "my_purchases_detail_name_your_friends")), TuplesKt.to(commerceDpaPurchaseRecordBinding.fab, ViewKt.localize((Fragment) this, "my_purchases_detail_View_QR_Code"))}).entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            TextView textView12 = (TextView) key;
            textView12.setText(ViewKt.localize((Fragment) this, (String) entry.getValue()));
            CharSequence text = textView12.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            ViewKt.visibleGone(textView12, text.length() > 0);
        }
        TextView textView13 = commerceDpaPurchaseRecordBinding.tvValidDate;
        Intrinsics.checkNotNullExpressionValue(textView13, "tvValidDate");
        ViewKt.visibleGone(textView13, getPurchase().getValidDate() != null);
        CommerceMessageBarBinding commerceMessageBarBinding = commerceDpaPurchaseRecordBinding.messageBar;
        Intrinsics.checkNotNullExpressionValue(commerceMessageBarBinding, "messageBar");
        String strLocalize2 = ViewKt.localize((Fragment) this, "my_purchases_detail_early_close");
        String strLocalize3 = ViewKt.localize((Fragment) this, "dpa_detail_page_show_more");
        String strLocalize4 = ViewKt.localize((Fragment) this, "dpa_detail_page_show_less");
        Item item6 = getProduct().getItem();
        ViewXKt.set$default(commerceMessageBarBinding, strLocalize2, String.valueOf((item6 == null || (itemDetail2 = item6.getItemDetail()) == null) ? null : itemDetail2.getNotice()), strLocalize3, strLocalize4, false, 16, null);
        LinearLayout linearLayout = commerceDpaPurchaseRecordBinding.containerMessageBar;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "containerMessageBar");
        Item item7 = getProduct().getItem();
        if (item7 != null && (itemDetail = item7.getItemDetail()) != null) {
            notice = itemDetail.getNotice();
        }
        ViewKt.visibleGone(linearLayout, !(notice == null || StringsKt.isBlank(notice)));
        commerceDpaPurchaseRecordBinding.rvGuest.setAdapter(getGuestAdapter());
        new v().attachToRecyclerView(commerceDpaPurchaseRecordBinding.rvGuest);
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        RecyclerView recyclerView2 = getBinding().rvGuest;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "rvGuest");
        TabLayout tabLayout = getBinding().tabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
        new TabLayoutRecyclerViewMediator(contextRequireContext4, recyclerView2, tabLayout, getArgs().getItem().getGuestCount(), false, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.d
            public final Object invoke(Object obj, Object obj2) {
                return DPAPurchaseRecordFragment.onViewCreated$lambda$4(this.a, (TabLayout.f) obj, ((Integer) obj2).intValue());
            }
        }, 16, null).attach();
        commerceDpaPurchaseRecordBinding.loEditName.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DPAPurchaseRecordFragment.onViewCreated$lambda$5(this.a, view);
            }
        });
        commerceDpaPurchaseRecordBinding.fab.G();
        commerceDpaPurchaseRecordBinding.fab.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DPAPurchaseRecordFragment.onViewCreated$lambda$6(this.a, view);
            }
        });
        commerceDpaPurchaseRecordBinding.nsv.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.g
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                DPAPurchaseRecordFragment.onViewCreated$lambda$7(commerceDpaPurchaseRecordBinding, view, i, i2, i3, i4);
            }
        });
        boolean z = getArgs().getItem().getGuestCount() == 1;
        TabLayout tabLayout2 = getBinding().tabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout2, "tabLayout");
        ViewKt.visibleGone(tabLayout2, !z);
        LinearLayout linearLayout2 = getBinding().loEditName;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "loEditName");
        ViewKt.visibleGone(linearLayout2, false);
        commerceDpaPurchaseRecordBinding.rvSection.setAdapter(getAdapter());
        commerceDpaPurchaseRecordBinding.rvGuest.w(new RecyclerView.v() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.record.DPAPurchaseRecordFragment.onViewCreated.8
            private boolean mScrolled;

            public final boolean getMScrolled() {
                return this.mScrolled;
            }

            public void onScrollStateChanged(RecyclerView recyclerView3, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                super.onScrollStateChanged(recyclerView3, newState);
                if (newState == 0 && this.mScrolled) {
                    this.mScrolled = false;
                    DPAPurchaseRecordFragment.this.getGuestAdapter().notifyDataSetChanged();
                }
            }

            public void onScrolled(RecyclerView recyclerView3, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                super.onScrolled(recyclerView3, dx, dy);
                this.mScrolled = true;
            }

            public final void setMScrolled(boolean z2) {
                this.mScrolled = z2;
            }
        });
    }
}
