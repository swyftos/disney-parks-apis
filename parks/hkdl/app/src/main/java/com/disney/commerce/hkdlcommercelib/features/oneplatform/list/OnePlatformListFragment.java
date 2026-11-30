package com.disney.commerce.hkdlcommercelib.features.oneplatform.list;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.f0;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.z0;
import androidx.navigation.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceOnePlatformListFragmentBinding;
import com.disney.commerce.hkdlcommercelib.domain.entity.ListingsInfo;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableViewModel;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.OnePlatformListAdapter;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model.OnePlatformSection;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model.OnePlatformSectionItem;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.route.OnePlatformListFragmentRouter;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel;
import com.disney.commerce.hkdlcommercelib.utilities.LinearLayoutManagerWithAccurateOffset;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.databinding.EmptyViewBinding;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.LoadingXKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.hkdlcore.views.bases.route.ErrorRoute;
import com.disney.hkdlcore.views.bases.route.IRoute;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0002>C\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\t*\u00020\u0002H\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010\u0014R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u00109R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010-\u001a\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceOnePlatformListFragmentBinding;", "<init>", "()V", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Product;", "model", C4Constants.LogDomain.DEFAULT, "isRoot", C4Constants.LogDomain.DEFAULT, "onSelectedItem", "(Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Product;Z)V", "Landroid/view/View;", "getFilterTabSectionView", "()Landroid/view/View;", "linkUpStaticDisplay", "linkUpScrolling", "linkTableFromDeeplink", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceOnePlatformListFragmentBinding;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceOnePlatformListFragmentBinding;)V", "onPause", "onResume", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragmentArgs;", "args", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel;", "viewModel", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "_productViewModel$delegate", "get_productViewModel", "()Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "_productViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel;", "linkTableViewModel$delegate", "getLinkTableViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel;", "linkTableViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/route/OnePlatformListFragmentRouter;", "router", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/route/OnePlatformListFragmentRouter;", "com/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$listAdapter$2$1", "listAdapter$delegate", "getListAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$listAdapter$2$1;", "listAdapter", "com/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$scrollListener$1", "scrollListener", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$scrollListener$1;", "TopSnappedSmoothScroller", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOnePlatformListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,418:1\n42#2,3:419\n172#3,9:422\n172#3,9:431\n808#4,11:440\n*S KotlinDebug\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment\n*L\n57#1:419,3\n66#1:422,9\n68#1:431,9\n226#1:440,11\n*E\n"})
public final class OnePlatformListFragment extends HKDLBaseFragment<CommerceOnePlatformListFragmentBinding> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: _productViewModel$delegate, reason: from kotlin metadata */
    private final Lazy _productViewModel;

    /* JADX INFO: renamed from: linkTableViewModel$delegate, reason: from kotlin metadata */
    private final Lazy linkTableViewModel;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(OnePlatformListFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m197invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.f
        public final Object invoke() {
            return OnePlatformListFragment.viewModel_delegate$lambda$0(this.a);
        }
    });
    private final OnePlatformListFragmentRouter router = new OnePlatformListFragmentRouter();

    /* JADX INFO: renamed from: listAdapter$delegate, reason: from kotlin metadata */
    private final Lazy listAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.h
        public final Object invoke() {
            return OnePlatformListFragment.listAdapter_delegate$lambda$0(this.a);
        }
    });
    private final OnePlatformListFragment$scrollListener$1 scrollListener = new RecyclerView.v() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$scrollListener$1
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            this.this$0.getViewModel().onScrollStateChange(newState);
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
            LinearLayoutManagerWithAccurateOffset layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManagerWithAccurateOffset linearLayoutManagerWithAccurateOffset = layoutManager instanceof LinearLayoutManagerWithAccurateOffset ? layoutManager : null;
            if (linearLayoutManagerWithAccurateOffset == null) {
                return;
            }
            this.this$0.getViewModel().onScrolled(dy, linearLayoutManagerWithAccurateOffset.findFirstCompletelyVisibleItemPosition(), linearLayoutManagerWithAccurateOffset.findFirstVisibleItemPosition(), linearLayoutManagerWithAccurateOffset.findLastCompletelyVisibleItemPosition() == linearLayoutManagerWithAccurateOffset.getItemCount() - 1);
        }
    };

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpScrolling$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpScrolling$1", f = "OnePlatformListFragment.kt", i = {}, l = {373}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpScrolling$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpScrolling$1$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00481 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OnePlatformListFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpScrolling$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpScrolling$1$1$1", f = "OnePlatformListFragment.kt", i = {}, l = {375}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00491 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpScrolling$1$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpScrolling$1$1$1$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00501 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
                    /* synthetic */ int I$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00501(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00501> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invokeSuspend$lambda$0$0(View view, int i, RecyclerView recyclerView) {
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        TopSnappedSmoothScroller topSnappedSmoothScroller = new TopSnappedSmoothScroller(context, 0, 2, null);
                        topSnappedSmoothScroller.setTargetPosition(i);
                        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
                        if (layoutManager != null) {
                            layoutManager.startSmoothScroll(topSnappedSmoothScroller);
                        }
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00501 c00501 = new C00501(this.this$0, continuation);
                        c00501.I$0 = ((Number) obj).intValue();
                        return c00501;
                    }

                    public final Object invoke(int i, Continuation<? super Unit> continuation) {
                        return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        final int i = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        final RecyclerView recyclerView = this.this$0.getBinding().recyclerView;
                        final View filterTabSectionView = this.this$0.getFilterTabSectionView();
                        if (filterTabSectionView != null) {
                            filterTabSectionView.post(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.i
                                @Override // java.lang.Runnable
                                public final void run() {
                                    OnePlatformListFragment.AnonymousClass1.C00481.C00491.C00501.invokeSuspend$lambda$0$0(filterTabSectionView, i, recyclerView);
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00491(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00491> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00491(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i iVarA = ln0.k.A(this.this$0.getViewModel().getItemsScrollToPosition());
                        C00501 c00501 = new C00501(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(iVarA, c00501, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00481(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00481> continuation) {
                super(2, continuation);
                this.this$0 = onePlatformListFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00481 c00481 = new C00481(this.this$0, continuation);
                c00481.L$0 = obj;
                return c00481;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00491(this.this$0, null), 3, (Object) null);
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
            return OnePlatformListFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnePlatformListFragment onePlatformListFragment = OnePlatformListFragment.this;
                u.b bVar = u.b.RESUMED;
                C00481 c00481 = new C00481(onePlatformListFragment, null);
                this.label = 1;
                if (z0.b(onePlatformListFragment, bVar, c00481, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1", f = "OnePlatformListFragment.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02501 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00511 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OnePlatformListFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$1", f = "OnePlatformListFragment.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00521 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$1$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00531 extends SuspendLambda implements Function2<CustomError, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00531(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00531> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00531 c00531 = new C00531(this.this$0, continuation);
                        c00531.L$0 = obj;
                        return c00531;
                    }

                    public final Object invoke(CustomError customError, Continuation<? super Unit> continuation) {
                        return create(customError, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        CustomError customError = (CustomError) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        if (customError instanceof SessionExpiredError) {
                            new OnePlatformListFragmentRouter().route(androidx.navigation.fragment.c.a(this.this$0), new ErrorRoute(customError, this.this$0.requireActivity(), this.this$0, false, 8, null));
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00521(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00521> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00521(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i<CustomError> errorEvent = this.this$0.getViewModel().getErrorEvent();
                        C00531 c00531 = new C00531(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(errorEvent, c00531, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$10, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$10", f = "OnePlatformListFragment.kt", i = {}, l = {357}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass10 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$10$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/views/loading/LoadingState;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$10$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00541 extends SuspendLambda implements Function2<LoadingState, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00541(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00541> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00541 c00541 = new C00541(this.this$0, continuation);
                        c00541.L$0 = obj;
                        return c00541;
                    }

                    public final Object invoke(LoadingState loadingState, Continuation<? super Unit> continuation) {
                        return create(loadingState, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                        LoadingState loadingState = (LoadingState) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        LoadingXKt.setLoading(this.this$0, loadingState);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass10(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass10> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass10(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<LoadingState> loadingState = this.this$0.getViewModel().getLoadingState();
                        C00541 c00541 = new C00541(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(loadingState, c00541, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$11, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$11", f = "OnePlatformListFragment.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass11 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$11$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$11$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOnePlatformListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$linkUpStaticDisplay$1$1$11$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,418:1\n257#2,2:419\n*S KotlinDebug\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$linkUpStaticDisplay$1$1$11$1\n*L\n364#1:419,2\n*E\n"})
                static final class C00551 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                    /* synthetic */ boolean Z$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00551(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00551> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00551 c00551 = new C00551(this.this$0, continuation);
                        c00551.Z$0 = ((Boolean) obj).booleanValue();
                        return c00551;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                    }

                    public final Object invokeSuspend(Object obj) {
                        boolean z = this.Z$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        HorizontalScrollView horizontalScrollView = this.this$0.getBinding().stickyTabSection.sectionScrollView;
                        Intrinsics.checkNotNullExpressionValue(horizontalScrollView, "sectionScrollView");
                        horizontalScrollView.setVisibility(z ? 0 : 8);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                        return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass11(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass11> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass11(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Boolean> stateFlowIsStickyHeaderVisible = this.this$0.getViewModel().isStickyHeaderVisible();
                        C00551 c00551 = new C00551(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(stateFlowIsStickyHeaderVisible, c00551, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$2", f = "OnePlatformListFragment.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$2$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$2$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00561 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00561(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00561> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invokeSuspend$lambda$0$0(OnePlatformListFragment onePlatformListFragment) {
                        onePlatformListFragment.getViewModel().onClickBackButton();
                        return Unit.INSTANCE;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00561 c00561 = new C00561(this.this$0, continuation);
                        c00561.L$0 = obj;
                        return c00561;
                    }

                    public final Object invokeSuspend(Object obj) {
                        String str = (String) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        HKDLToolbar hKDLToolbar = this.this$0.getBinding().toolBar;
                        final OnePlatformListFragment onePlatformListFragment = this.this$0;
                        hKDLToolbar.setNavbarType(new NavbarType.Back(str, false, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.j
                            public final Object invoke() {
                                return OnePlatformListFragment.C02501.C00511.AnonymousClass2.C00561.invokeSuspend$lambda$0$0(onePlatformListFragment);
                            }
                        }, 2, null));
                        FrameLayout root = hKDLToolbar.getBinding().getRoot();
                        root.setImportantForAccessibility(1);
                        root.setContentDescription(AutomationID.GENERAL_CON_HEADER.getValue());
                        hKDLToolbar.getBinding().toolbarIconLeft.setContentDescription(AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue());
                        TextView textView = hKDLToolbar.getBinding().toolbarTitle;
                        hKDLToolbar.getBinding().toolbarTitle.setContentDescription(AutomationID.GENERAL_CON_HEADER_LBL_TITLE.getValue());
                        textView.setImportantForAccessibility(1);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(String str, Continuation<? super Unit> continuation) {
                        return create(str, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<String> toolBarTitle = this.this$0.getViewModel().getToolBarTitle();
                        C00561 c00561 = new C00561(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(toolBarTitle, c00561, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$3, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$3", f = "OnePlatformListFragment.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$3$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$3$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOnePlatformListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$linkUpStaticDisplay$1$1$3$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,418:1\n257#2,2:419\n*S KotlinDebug\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$linkUpStaticDisplay$1$1$3$1\n*L\n287#1:419,2\n*E\n"})
                static final class C00571 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00571(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00571> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00571 c00571 = new C00571(this.this$0, continuation);
                        c00571.L$0 = obj;
                        return c00571;
                    }

                    public final Object invokeSuspend(Object obj) {
                        Pair pair = (Pair) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        String str = (String) pair.component1();
                        String str2 = (String) pair.component2();
                        TextView textView = this.this$0.getBinding().viewBasketIconRedDot;
                        Intrinsics.checkNotNullExpressionValue(textView, "viewBasketIconRedDot");
                        textView.setVisibility(str.length() > 0 ? 0 : 8);
                        this.this$0.getBinding().viewBasketIconRedDot.setText(str);
                        this.this$0.getBinding().viewBasketIconRedDot.setContentDescription(str2);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                        return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass3(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Pair<String, String>> viewBasketRedDotText = this.this$0.getViewModel().getViewBasketRedDotText();
                        C00571 c00571 = new C00571(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(viewBasketRedDotText, c00571, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$4, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$4", f = "OnePlatformListFragment.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$4$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$4$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00581 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00581(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00581> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00581 c00581 = new C00581(this.this$0, continuation);
                        c00581.L$0 = obj;
                        return c00581;
                    }

                    public final Object invokeSuspend(Object obj) {
                        Pair pair = (Pair) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        String str = (String) pair.component1();
                        this.this$0.getBinding().viewBasketButton.setContentDescription((String) pair.component2());
                        this.this$0.getBinding().viewBasketButton.setText(str);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                        return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass4> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass4(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Pair<String, String>> viewBasketText = this.this$0.getViewModel().getViewBasketText();
                        C00581 c00581 = new C00581(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(viewBasketText, c00581, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$5, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$5", f = "OnePlatformListFragment.kt", i = {}, l = {301}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$5$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ListingsInfo;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$5$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00591 extends SuspendLambda implements Function2<ListingsInfo, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00591(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00591> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00591 c00591 = new C00591(this.this$0, continuation);
                        c00591.L$0 = obj;
                        return c00591;
                    }

                    public final Object invoke(ListingsInfo listingsInfo, Continuation<? super Unit> continuation) {
                        return create(listingsInfo, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        ListingsInfo listingsInfo = (ListingsInfo) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.router.route(androidx.navigation.fragment.c.a(this.this$0), this.this$0.getViewModel().routeToCheckout(listingsInfo.getListingsId()));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass5> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass5(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ln0.i<ListingsInfo> routeToCheckoutEvent = this.this$0.getViewModel().getRouteToCheckoutEvent();
                        C00591 c00591 = new C00591(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(routeToCheckoutEvent, c00591, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$6, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$6", f = "OnePlatformListFragment.kt", i = {}, l = {310}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass6 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$6$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$6$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00601 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
                    /* synthetic */ int I$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00601(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00601> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00601 c00601 = new C00601(this.this$0, continuation);
                        c00601.I$0 = ((Number) obj).intValue();
                        return c00601;
                    }

                    public final Object invoke(int i, Continuation<? super Unit> continuation) {
                        return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        int i = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getBinding().viewContainer.setVisibility(i);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass6(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass6> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass6(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Integer> viewContainerVisibility = this.this$0.getViewModel().getViewContainerVisibility();
                        C00601 c00601 = new C00601(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(viewContainerVisibility, c00601, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$7, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$7", f = "OnePlatformListFragment.kt", i = {}, l = {316}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass7 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$7$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$7$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00611 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
                    /* synthetic */ int I$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00611(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00611> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00611 c00611 = new C00611(this.this$0, continuation);
                        c00611.I$0 = ((Number) obj).intValue();
                        return c00611;
                    }

                    public final Object invoke(int i, Continuation<? super Unit> continuation) {
                        return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        int i = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getBinding().viewBasketButton.setVisibility(i);
                        this.this$0.getBinding().viewBasketIconContainer.setVisibility(i);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass7(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass7> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass7(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Integer> viewBasketContainerVisibility = this.this$0.getViewModel().getViewBasketContainerVisibility();
                        C00611 c00611 = new C00611(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(viewBasketContainerVisibility, c00611, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$8, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$8", f = "OnePlatformListFragment.kt", i = {}, l = {323}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass8 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$8$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$8$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00621 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
                    /* synthetic */ int I$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00621(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00621> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00621 c00621 = new C00621(this.this$0, continuation);
                        c00621.I$0 = ((Number) obj).intValue();
                        return c00621;
                    }

                    public final Object invoke(int i, Continuation<? super Unit> continuation) {
                        return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        int i = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getBinding().viewBasketSeparator.setVisibility(i);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass8(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass8> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass8(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Integer> viewBasketSeparatorVisibility = this.this$0.getViewModel().getViewBasketSeparatorVisibility();
                        C00621 c00621 = new C00621(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(viewBasketSeparatorVisibility, c00621, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$9, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$9", f = "OnePlatformListFragment.kt", i = {}, l = {329}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass9 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ OnePlatformListFragment this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$9$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$linkUpStaticDisplay$1$1$9$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nOnePlatformListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$linkUpStaticDisplay$1$1$9$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,418:1\n257#2,2:419\n*S KotlinDebug\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$linkUpStaticDisplay$1$1$9$1\n*L\n331#1:419,2\n*E\n"})
                static final class C00631 extends SuspendLambda implements Function2<EmptyStatus, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ OnePlatformListFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00631(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00631> continuation) {
                        super(2, continuation);
                        this.this$0 = onePlatformListFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invokeSuspend$lambda$0$0(OnePlatformListFragment onePlatformListFragment, View view) {
                        String stringExtra;
                        OnePlatformListViewModel viewModel = onePlatformListFragment.getViewModel();
                        Intent intent = onePlatformListFragment.requireActivity().getIntent();
                        String stringExtra2 = intent != null ? intent.getStringExtra(OnePlatformActivity.KEY_POI_DEEPLINK) : null;
                        String listingsId = onePlatformListFragment.getArgs().getListingsId();
                        Intent intent2 = onePlatformListFragment.requireActivity().getIntent();
                        if (intent2 == null || (stringExtra = intent2.getStringExtra(OnePlatformActivity.KEY_SUB_FEATURE)) == null) {
                            stringExtra = C4Constants.LogDomain.DEFAULT;
                        }
                        Intent intent3 = onePlatformListFragment.requireActivity().getIntent();
                        viewModel.onErrorRefresh(stringExtra2, listingsId, stringExtra, intent3 != null ? intent3.getStringExtra(OnePlatformActivity.KEY_PARAMS_VALUE) : null);
                        onePlatformListFragment.linkTableFromDeeplink();
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00631 c00631 = new C00631(this.this$0, continuation);
                        c00631.L$0 = obj;
                        return c00631;
                    }

                    public final Object invoke(EmptyStatus emptyStatus, Continuation<? super Unit> continuation) {
                        return create(emptyStatus, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                        EmptyStatus emptyStatus = (EmptyStatus) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        EmptyViewBinding emptyViewBindingBind = EmptyViewBinding.bind(this.this$0.getBinding().emptyView);
                        Intrinsics.checkNotNullExpressionValue(emptyViewBindingBind, "bind(...)");
                        LinearLayout linearLayout = emptyViewBindingBind.viewContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "viewContainer");
                        linearLayout.setVisibility(emptyStatus != null ? 0 : 8);
                        if (emptyStatus == null) {
                            return Unit.INSTANCE;
                        }
                        final OnePlatformListFragment onePlatformListFragment = this.this$0;
                        ViewKt.set(emptyViewBindingBind, emptyStatus);
                        emptyViewBindingBind.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.k
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                OnePlatformListFragment.C02501.C00511.AnonymousClass9.C00631.invokeSuspend$lambda$0$0(onePlatformListFragment, view);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass9(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass9> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass9(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<EmptyStatus> emptyViewState = this.this$0.getViewModel().getEmptyViewState();
                        C00631 c00631 = new C00631(this.this$0, null);
                        this.label = 1;
                        if (ln0.k.l(emptyViewState, c00631, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00511(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00511> continuation) {
                super(2, continuation);
                this.this$0 = onePlatformListFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00511 c00511 = new C00511(this.this$0, continuation);
                c00511.L$0 = obj;
                return c00511;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00521(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass3(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass4(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass5(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass6(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass7(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass8(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass9(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass10(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass11(this.this$0, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        C02501(Continuation<? super C02501> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListFragment.this.new C02501(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnePlatformListFragment onePlatformListFragment = OnePlatformListFragment.this;
                u.b bVar = u.b.RESUMED;
                C00511 c00511 = new C00511(onePlatformListFragment, null);
                this.label = 1;
                if (z0.b(onePlatformListFragment, bVar, c00511, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onResume$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onResume$1", f = "OnePlatformListFragment.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02511 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onResume$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onResume$1$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00641 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ OnePlatformListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00641(OnePlatformListFragment onePlatformListFragment, Continuation<? super C00641> continuation) {
                super(2, continuation);
                this.this$0 = onePlatformListFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00641 c00641 = new C00641(this.this$0, continuation);
                c00641.Z$0 = ((Boolean) obj).booleanValue();
                return c00641;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (z) {
                    this.this$0.getViewModel().refresh();
                    this.this$0.getViewModel().startPollingWaitTimeProperty();
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        C02511(Continuation<? super C02511> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListFragment.this.new C02511(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsInitializationReady = OnePlatformListFragment.this.getViewModel().isInitializationReady();
                C00641 c00641 = new C00641(OnePlatformListFragment.this, null);
                this.label = 1;
                if (ln0.k.l(stateFlowIsInitializationReady, c00641, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onResume$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onResume$2", f = "OnePlatformListFragment.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onResume$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onResume$2$1", f = "OnePlatformListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nOnePlatformListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$onResume$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,418:1\n808#2,11:419\n*S KotlinDebug\n*F\n+ 1 OnePlatformListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$onResume$2$1\n*L\n211#1:419,11\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends OnePlatformSectionItem>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OnePlatformListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(OnePlatformListFragment onePlatformListFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = onePlatformListFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(OnePlatformListFragment onePlatformListFragment, int i, String str) {
                onePlatformListFragment.getViewModel().setSelectedSectionIndex(i, str);
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0054  */
            public final Object invokeSuspend(Object obj) {
                List<OnePlatformSection> list;
                List list2 = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getListAdapter().submit(list2 == null ? CollectionsKt.emptyList() : list2);
                OnePlatformListAdapter.Companion companion = OnePlatformListAdapter.INSTANCE;
                final OnePlatformListFragment onePlatformListFragment = this.this$0;
                Function2<? super Integer, ? super String, Unit> function2 = new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.l
                    public final Object invoke(Object obj2, Object obj3) {
                        return OnePlatformListFragment.AnonymousClass2.AnonymousClass1.invokeSuspend$lambda$0(onePlatformListFragment, ((Integer) obj2).intValue(), (String) obj3);
                    }
                };
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        if (obj2 instanceof OnePlatformSectionItem.ItemFilterTabSection) {
                            arrayList.add(obj2);
                        }
                    }
                    OnePlatformSectionItem.ItemFilterTabSection itemFilterTabSection = (OnePlatformSectionItem.ItemFilterTabSection) CollectionsKt.firstOrNull(arrayList);
                    if (itemFilterTabSection != null) {
                        list = itemFilterTabSection.getList();
                    } else {
                        list = null;
                    }
                } else {
                    list = null;
                }
                HorizontalScrollView horizontalScrollView = this.this$0.getBinding().stickyTabSection.sectionScrollView;
                Intrinsics.checkNotNullExpressionValue(horizontalScrollView, "sectionScrollView");
                LinearLayout linearLayout = this.this$0.getBinding().stickyTabSection.tabScrollContentView;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "tabScrollContentView");
                companion.invalidateFilterTabSection(function2, list, horizontalScrollView, linearLayout);
                return Unit.INSTANCE;
            }

            public final Object invoke(List<? extends OnePlatformSectionItem> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListFragment.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarS = ln0.k.s(OnePlatformListFragment.this.getViewModel().getItems(), 500L);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(OnePlatformListFragment.this, null);
                this.label = 1;
                if (ln0.k.l(iVarS, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onViewCreated$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onViewCreated$3", f = "OnePlatformListFragment.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListFragment.this.new AnonymousClass3(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<IRoute> routeFlow = OnePlatformListFragment.this.getViewModel().getRouteFlow();
                final OnePlatformListFragment onePlatformListFragment = OnePlatformListFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment.onViewCreated.3.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((IRoute) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(IRoute iRoute, Continuation<? super Unit> continuation) {
                        onePlatformListFragment.router.route(androidx.navigation.fragment.c.a(onePlatformListFragment), iRoute);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (routeFlow.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onViewCreated$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$onViewCreated$4", f = "OnePlatformListFragment.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListFragment.this.new AnonymousClass4(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Unit> finishActivityFlow = OnePlatformListFragment.this.getViewModel().getFinishActivityFlow();
                final OnePlatformListFragment onePlatformListFragment = OnePlatformListFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment.onViewCreated.4.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        onePlatformListFragment.requireActivity().finish();
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (finishActivityFlow.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX WARN: Type inference failed for: r0v11, types: [com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$scrollListener$1] */
    public OnePlatformListFragment() {
        final Function0 function0 = null;
        this._productViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(ProductViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m191invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.g
            public final Object invoke() {
                return OnePlatformListFragment._productViewModel_delegate$lambda$0();
            }
        });
        this.linkTableViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(LinkTableViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$special$$inlined$activityViewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m194invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$special$$inlined$activityViewModels$default$5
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
        }, new Function0<u1.c>() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$special$$inlined$activityViewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m196invoke() {
                u1.c defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c _productViewModel_delegate$lambda$0() {
        return ProductViewModel.INSTANCE.getFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnePlatformListFragmentArgs getArgs() {
        return (OnePlatformListFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getFilterTabSectionView() {
        View childAt;
        LinearLayoutManagerWithAccurateOffset layoutManager = getBinding().recyclerView.getLayoutManager();
        LinearLayoutManagerWithAccurateOffset linearLayoutManagerWithAccurateOffset = layoutManager instanceof LinearLayoutManagerWithAccurateOffset ? layoutManager : null;
        if (linearLayoutManagerWithAccurateOffset == null) {
            return null;
        }
        Iterable data = getListAdapter().getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (obj instanceof OnePlatformSectionItem.ItemFilterTabSection) {
                arrayList.add(obj);
            }
        }
        OnePlatformSectionItem.ItemFilterTabSection itemFilterTabSection = (OnePlatformSectionItem.ItemFilterTabSection) CollectionsKt.firstOrNull(arrayList);
        if (itemFilterTabSection == null || (childAt = linearLayoutManagerWithAccurateOffset.getChildAt(getListAdapter().getData().indexOf(itemFilterTabSection))) == null) {
            return null;
        }
        return childAt;
    }

    private final LinkTableViewModel getLinkTableViewModel() {
        return (LinkTableViewModel) this.linkTableViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnePlatformListFragment$listAdapter$2$1 getListAdapter() {
        return (OnePlatformListFragment$listAdapter$2$1) this.listAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnePlatformListViewModel getViewModel() {
        return (OnePlatformListViewModel) this.viewModel.getValue();
    }

    private final ProductViewModel get_productViewModel() {
        return (ProductViewModel) this._productViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void linkTableFromDeeplink() {
        Intent intent = requireActivity().getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("fulfillmentLocation") : null;
        if (ya.m.b(stringExtra)) {
            getLinkTableViewModel().updateTableNumber(stringExtra);
            intent.removeExtra("fulfillmentLocation");
        }
    }

    private final void linkUpScrolling() {
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final void linkUpStaticDisplay() {
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new C02501(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$listAdapter$2$1] */
    public static final OnePlatformListFragment$listAdapter$2$1 listAdapter_delegate$lambda$0(final OnePlatformListFragment onePlatformListFragment) {
        final Function1 function1 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.b
            public final Object invoke(Object obj) {
                return OnePlatformListFragment.listAdapter_delegate$lambda$0$0(this.a, (String) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.c
            public final Object invoke(Object obj) {
                return OnePlatformListFragment.listAdapter_delegate$lambda$0$1(this.a, (OnePlatformSectionItem.Product) obj);
            }
        };
        final Function0 function0 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.d
            public final Object invoke() {
                return OnePlatformListFragment.listAdapter_delegate$lambda$0$2(this.a);
            }
        };
        final Function2 function3 = new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.e
            public final Object invoke(Object obj, Object obj2) {
                return OnePlatformListFragment.listAdapter_delegate$lambda$0$3(this.a, ((Integer) obj).intValue(), (String) obj2);
            }
        };
        return new OnePlatformListAdapter(function1, function2, function0, function3) { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment$listAdapter$2$1
            @Override // com.disney.hkdlcore.views.bases.HKDLBaseAdapter
            public void onClickRoot(HKDLViewHolder hKDLViewHolder, OnePlatformSectionItem onePlatformSectionItem) {
                Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
                Intrinsics.checkNotNullParameter(onePlatformSectionItem, "model");
                if (onePlatformSectionItem instanceof OnePlatformSectionItem.Product) {
                    this.this$0.onSelectedItem((OnePlatformSectionItem.Product) onePlatformSectionItem, true);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit listAdapter_delegate$lambda$0$0(OnePlatformListFragment onePlatformListFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        onePlatformListFragment.getViewModel().onClickNoticeBar(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit listAdapter_delegate$lambda$0$1(OnePlatformListFragment onePlatformListFragment, OnePlatformSectionItem.Product product) {
        Intrinsics.checkNotNullParameter(product, "it");
        onePlatformListFragment.onSelectedItem(product, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit listAdapter_delegate$lambda$0$2(OnePlatformListFragment onePlatformListFragment) {
        onePlatformListFragment.getViewModel().toggleDescExpansion();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit listAdapter_delegate$lambda$0$3(OnePlatformListFragment onePlatformListFragment, int i, String str) {
        Intrinsics.checkNotNullParameter(str, "tabName");
        onePlatformListFragment.getViewModel().setSelectedSectionIndex(i, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSelectedItem(OnePlatformSectionItem.Product model, boolean isRoot) {
        if (!isRoot && !model.isSelectButton()) {
            getViewModel().addProduct(model);
        } else {
            getViewModel().trackActionOnClickSelectButtonOrItem(model.getProductId());
            this.router.route(androidx.navigation.fragment.c.a(this), OnePlatformListViewModel.routeToProductDetail$default(getViewModel(), false, model.getProductId(), null, 4, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1$0(OnePlatformListFragment onePlatformListFragment, View view) {
        onePlatformListFragment.getViewModel().onClickViewBasket();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnePlatformListViewModel viewModel_delegate$lambda$0(OnePlatformListFragment onePlatformListFragment) {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, onePlatformListFragment.requireActivity().getApplication());
        return (OnePlatformListViewModel) OnePlatformListViewModel.INSTANCE.getFactory().create(OnePlatformListViewModel.class, dVar);
    }

    public String getAnalyticsPageName() {
        return "OnePlatformListFragment";
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public MaintenanceDomain maintenanceDomainIfRequired() {
        return MaintenanceDomain.COMMERCE;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public String maintenanceTitle() {
        return (String) getViewModel().getToolBarTitle().getValue();
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getViewModel().setProductViewModel(get_productViewModel());
    }

    public void onPause() {
        super.onPause();
        getViewModel().stopPollingWaitTimeProperty();
    }

    public void onResume() {
        super.onResume();
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new C02511(null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceOnePlatformListFragmentBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceOnePlatformListFragmentBinding commerceOnePlatformListFragmentBindingInflate = CommerceOnePlatformListFragmentBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceOnePlatformListFragmentBindingInflate, "inflate(...)");
        return commerceOnePlatformListFragmentBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(CommerceOnePlatformListFragmentBinding commerceOnePlatformListFragmentBinding) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(commerceOnePlatformListFragmentBinding, "<this>");
        Intent intent = requireActivity().getIntent();
        OnePlatformListViewModel viewModel = getViewModel();
        String stringExtra2 = intent != null ? intent.getStringExtra(OnePlatformActivity.KEY_POI_DEEPLINK) : null;
        String listingsId = getArgs().getListingsId();
        if (intent == null || (stringExtra = intent.getStringExtra(OnePlatformActivity.KEY_SUB_FEATURE)) == null) {
            stringExtra = C4Constants.LogDomain.DEFAULT;
        }
        viewModel.onStart(stringExtra2, listingsId, stringExtra, intent != null ? intent.getStringExtra(OnePlatformActivity.KEY_PARAMS_VALUE) : null);
        HyperionButton hyperionButton = getBinding().viewBasketButton;
        hyperionButton.setPadding(hyperionButton.getContext().getResources().getDimensionPixelSize(R.dimen.view_basket_padding_start), hyperionButton.getPaddingTop(), hyperionButton.getContext().getResources().getDimensionPixelSize(R.dimen.hyperion_button_large_horizontal_padding), hyperionButton.getPaddingBottom());
        commerceOnePlatformListFragmentBinding.recyclerView.setLayoutManager(new LinearLayoutManagerWithAccurateOffset(getContext()));
        commerceOnePlatformListFragmentBinding.recyclerView.setAdapter(getListAdapter());
        getBinding().recyclerView.w(this.scrollListener);
        getBinding().viewBasketButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnePlatformListFragment.onViewCreated$lambda$1$0(this.a, view);
            }
        });
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass3(null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass4(null), 3, (Object) null);
        linkTableFromDeeplink();
        linkUpStaticDisplay();
        linkUpScrolling();
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/OnePlatformListFragment$TopSnappedSmoothScroller;", "Landroidx/recyclerview/widget/p;", "Landroid/content/Context;", "context", C4Constants.LogDomain.DEFAULT, "extraOffsetPx", "<init>", "(Landroid/content/Context;I)V", "getVerticalSnapPreference", "()I", "Landroid/view/View;", "view", "snapPreference", "calculateDyToMakeVisible", "(Landroid/view/View;I)I", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "I", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class TopSnappedSmoothScroller extends p {
        public static final int $stable = 8;
        private final Context context;
        private final int extraOffsetPx;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopSnappedSmoothScroller(Context context, int i) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.extraOffsetPx = i;
        }

        public int calculateDyToMakeVisible(View view, int snapPreference) {
            return super.calculateDyToMakeVisible(view, snapPreference) + ((int) ViewXKt.dpToPx(this.extraOffsetPx, this.context));
        }

        public final Context getContext() {
            return this.context;
        }

        protected int getVerticalSnapPreference() {
            return -1;
        }

        public /* synthetic */ TopSnappedSmoothScroller(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i2 & 2) != 0 ? 70 : i);
        }
    }
}
