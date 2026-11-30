package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.navigation.n0;
import androidx.navigation.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.constants.DeeplinkConstants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceProductDetailFragmentBinding;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.base.ImageAdapter;
import com.disney.commerce.hkdlcommercelib.features.base.RecyclerViewHorizontalScrollIndicator;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.AllergenDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.TimeBoundDpaDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.productdetail.section.AllergenSectionKt;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogDisplayModel;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogFragment;
import com.disney.hkdlcore.databinding.EmptyViewBinding;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.LoadingXKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlcore.views.textInstruction.TextInstructionRoute;
import com.disney.hkdluilib.view.noticebar.NoticeBarDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogKt;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerComposeDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerKt;
import com.disney.hkdluilib.view.selectquantity.SelectQuantityButton;
import com.disney.hkdluilib.view.selectquantity.SelectQuantityDisplayModel;
import com.disney.hkdluilib.view.textbutton.TextIconButton;
import com.disney.hkdluilib.view.textbutton.TextIconButtonDisplayModel;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.appbar.AppBarLayout;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k1.q3;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0007*\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u0014R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u00100R\u0016\u00102\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u00103¨\u00064"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceProductDetailFragmentBinding;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "isExpanded", C4Constants.LogDomain.DEFAULT, "rotateArrow", "(Z)V", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenDisplayModel;", "model", "updateAllergenCompose", "(Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenDisplayModel;)V", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceProductDetailFragmentBinding;", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceProductDetailFragmentBinding;)V", "observeViewModel", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragmentArgs;", "args", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel;", "viewModel", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "_productViewModel$delegate", "get_productViewModel", "()Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "_productViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/base/ImageAdapter;", "imageAdapter$delegate", "getImageAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/base/ImageAdapter;", "imageAdapter", "isAllergenSectExpanded", "Z", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nProductDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,763:1\n42#2,3:764\n172#3,9:767\n1282#4,6:776\n*S KotlinDebug\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment\n*L\n66#1:764,3\n75#1:767,9\n753#1:776,6\n*E\n"})
public final class ProductDetailFragment extends HKDLBaseFragment<CommerceProductDetailFragmentBinding> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: _productViewModel$delegate, reason: from kotlin metadata */
    private final Lazy _productViewModel;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final androidx.navigation.z args = new androidx.navigation.z(Reflection.getOrCreateKotlinClass(ProductDetailFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m204invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.h
        public final Object invoke() {
            return ProductDetailFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: imageAdapter$delegate, reason: from kotlin metadata */
    private final Lazy imageAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.j
        public final Object invoke() {
            return ProductDetailFragment.imageAdapter_delegate$lambda$0();
        }
    });
    private boolean isAllergenSectExpanded = true;
    private boolean isExpanded = true;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$1", f = "ProductDetailFragment.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$1$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00711 extends SuspendLambda implements Function2<CharSequence, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00711(ProductDetailFragment productDetailFragment, Continuation<? super C00711> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00711 c00711 = new C00711(this.this$0, continuation);
                c00711.L$0 = obj;
                return c00711;
            }

            public final Object invoke(CharSequence charSequence, Continuation<? super Unit> continuation) {
                return create(charSequence, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                CharSequence charSequence = (CharSequence) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CommerceProductDetailFragmentBinding binding = this.this$0.getBinding();
                HKDLToolbar hKDLToolbar = binding.toolBar;
                Intrinsics.checkNotNullExpressionValue(hKDLToolbar, "toolBar");
                AppBarLayout appBarLayout = binding.appBarLayout;
                Intrinsics.checkNotNullExpressionValue(appBarLayout, "appBarLayout");
                ViewXKt.observe(hKDLToolbar, appBarLayout, charSequence.toString());
                return Unit.INSTANCE;
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> headerTitle = ProductDetailFragment.this.getViewModel().getHeaderTitle();
                if (headerTitle != null) {
                    C00711 c00711 = new C00711(ProductDetailFragment.this, null);
                    this.label = 1;
                    if (ln0.k.l(headerTitle, c00711, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$10, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$10", f = "ProductDetailFragment.kt", i = {}, l = {328}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass10 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass10(Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass10(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<CharSequence> viewLocationLabel = ProductDetailFragment.this.getViewModel().getViewLocationLabel();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.10.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        LinearLayout linearLayout = productDetailFragment.getBinding().loLocation;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "loLocation");
                        linearLayout.setVisibility(charSequence != null ? 0 : 8);
                        if (charSequence != null) {
                            productDetailFragment.getBinding().tvViewLocation.setText(charSequence);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (viewLocationLabel.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$11, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$11", f = "ProductDetailFragment.kt", i = {}, l = {335}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass11 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass11(Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass11(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<CharSequence> content = ProductDetailFragment.this.getViewModel().getContent();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.11.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        LinearLayout linearLayout = productDetailFragment.getBinding().contentContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "contentContainer");
                        linearLayout.setVisibility(charSequence == null || charSequence.length() == 0 ? 8 : 0);
                        productDetailFragment.getBinding().content.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (content.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$12, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$12", f = "ProductDetailFragment.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass12 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass12(Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass12(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<CharSequence> importantNoteTitle = ProductDetailFragment.this.getViewModel().getImportantNoteTitle();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.12.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        LinearLayout linearLayout = productDetailFragment.getBinding().importantNoteContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "importantNoteContainer");
                        linearLayout.setVisibility(charSequence != null ? 0 : 8);
                        View view = productDetailFragment.getBinding().importantNoteDivider;
                        Intrinsics.checkNotNullExpressionValue(view, "importantNoteDivider");
                        view.setVisibility(charSequence != null ? 0 : 8);
                        productDetailFragment.getBinding().importantNoteTitle.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (importantNoteTitle.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$13, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$13", f = "ProductDetailFragment.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass13 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass13(Continuation<? super AnonymousClass13> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass13(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<CharSequence> importantNoteContent = ProductDetailFragment.this.getViewModel().getImportantNoteContent();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.13.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        productDetailFragment.getBinding().importantNoteContent.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (importantNoteContent.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$14, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$14", f = "ProductDetailFragment.kt", i = {}, l = {356}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass14 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass14(Continuation<? super AnonymousClass14> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass14(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Pair<CharSequence, String>> poiInformationTitle = ProductDetailFragment.this.getViewModel().getPoiInformationTitle();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.14.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Pair<? extends CharSequence, String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Pair<? extends CharSequence, String> pair, Continuation<? super Unit> continuation) {
                        TextView textView = productDetailFragment.getBinding().poiInformationTitle;
                        Intrinsics.checkNotNullExpressionValue(textView, "poiInformationTitle");
                        textView.setVisibility(pair.getFirst() != null ? 0 : 8);
                        productDetailFragment.getBinding().poiInformationTitle.setText((CharSequence) pair.getFirst());
                        productDetailFragment.getBinding().poiInformationTitle.setContentDescription((CharSequence) pair.getSecond());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (poiInformationTitle.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$15, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$15", f = "ProductDetailFragment.kt", i = {}, l = {364}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass15 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass15(Continuation<? super AnonymousClass15> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass15(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<CharSequence> poiInformationContent = ProductDetailFragment.this.getViewModel().getPoiInformationContent();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.15.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        TextView textView = productDetailFragment.getBinding().poiInformationContent;
                        Intrinsics.checkNotNullExpressionValue(textView, "poiInformationContent");
                        textView.setVisibility(charSequence != null ? 0 : 8);
                        productDetailFragment.getBinding().poiInformationContent.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (poiInformationContent.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$16, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$16", f = "ProductDetailFragment.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass16 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass16(Continuation<? super AnonymousClass16> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass16(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Pair<CharSequence, String>> poiInformationRemarks = ProductDetailFragment.this.getViewModel().getPoiInformationRemarks();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.16.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Pair<? extends CharSequence, String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Pair<? extends CharSequence, String> pair, Continuation<? super Unit> continuation) {
                        TextView textView = productDetailFragment.getBinding().poiInformationRemark;
                        Intrinsics.checkNotNullExpressionValue(textView, "poiInformationRemark");
                        textView.setVisibility(pair.getFirst() != null ? 0 : 8);
                        productDetailFragment.getBinding().poiInformationRemark.setText((CharSequence) pair.getFirst());
                        productDetailFragment.getBinding().poiInformationRemark.setContentDescription((CharSequence) pair.getSecond());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (poiInformationRemarks.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$17, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$17", f = "ProductDetailFragment.kt", i = {}, l = {379}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass17 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass17(Continuation<? super AnonymousClass17> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass17(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<List<PoiInformationContainerDisplayModel>> poiInformationContainerDisplayModelList = ProductDetailFragment.this.getViewModel().getPoiInformationContainerDisplayModelList();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.17.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<PoiInformationContainerDisplayModel>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<PoiInformationContainerDisplayModel> list, Continuation<? super Unit> continuation) {
                        RecyclerView recyclerView = productDetailFragment.getBinding().recyclerViewPoiInformation;
                        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerViewPoiInformation");
                        recyclerView.setVisibility(list != null ? 0 : 8);
                        LinearLayout linearLayout = productDetailFragment.getBinding().poiInformationContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "poiInformationContainer");
                        linearLayout.setVisibility(list != null ? 0 : 8);
                        View view = productDetailFragment.getBinding().poiInformationDivider;
                        Intrinsics.checkNotNullExpressionValue(view, "poiInformationDivider");
                        view.setVisibility(list != null ? 0 : 8);
                        RecyclerView.h adapter = productDetailFragment.getBinding().recyclerViewPoiInformation.getAdapter();
                        PoiInformationListAdapter poiInformationListAdapter = adapter instanceof PoiInformationListAdapter ? (PoiInformationListAdapter) adapter : null;
                        if (poiInformationListAdapter != null) {
                            if (list == null) {
                                list = CollectionsKt.emptyList();
                            }
                            poiInformationListAdapter.setPoiInformationContainerDisplayModelList(list);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (poiInformationContainerDisplayModelList.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$18, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$18", f = "ProductDetailFragment.kt", i = {}, l = {391}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass18 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$18$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nProductDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$18$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,763:1\n257#2,2:764\n257#2,2:766\n257#2,2:768\n*S KotlinDebug\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$18$1\n*L\n392#1:764,2\n393#1:766,2\n398#1:768,2\n*E\n"})
        static final class AnonymousClass1<T> implements ln0.j {
            final /* synthetic */ ProductDetailFragment this$0;

            AnonymousClass1(ProductDetailFragment productDetailFragment) {
                this.this$0 = productDetailFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$0(ProductDetailFragment productDetailFragment, View view) {
                productDetailFragment.isExpanded = !productDetailFragment.isExpanded;
                productDetailFragment.rotateArrow(productDetailFragment.isExpanded);
                LinearLayout linearLayout = productDetailFragment.getBinding().additionalInformationContentList;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "additionalInformationContentList");
                linearLayout.setVisibility(productDetailFragment.isExpanded ? 0 : 8);
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((CharSequence) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                LinearLayout linearLayout = this.this$0.getBinding().additionalInformationContainer;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "additionalInformationContainer");
                linearLayout.setVisibility(charSequence != null ? 0 : 8);
                View view = this.this$0.getBinding().additionalInformationDivider;
                Intrinsics.checkNotNullExpressionValue(view, "additionalInformationDivider");
                view.setVisibility(charSequence != null ? 0 : 8);
                this.this$0.getBinding().additionalInformationTitle.setText(charSequence);
                LinearLayout linearLayout2 = this.this$0.getBinding().additionalInformationTitleContainer;
                final ProductDetailFragment productDetailFragment = this.this$0;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ProductDetailFragment.AnonymousClass18.AnonymousClass1.emit$lambda$0(productDetailFragment, view2);
                    }
                });
                return Unit.INSTANCE;
            }
        }

        AnonymousClass18(Continuation<? super AnonymousClass18> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass18(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> additionalInformationTitle = ProductDetailFragment.this.getViewModel().getAdditionalInformationTitle();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductDetailFragment.this);
                this.label = 1;
                if (additionalInformationTitle.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$19, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$19", f = "ProductDetailFragment.kt", i = {}, l = {404}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass19 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass19(Continuation<? super AnonymousClass19> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass19(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<AdditionalInformationDisplayModel>> additionalInformationContentList = ProductDetailFragment.this.getViewModel().getAdditionalInformationContentList();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.19.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<AdditionalInformationDisplayModel>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<AdditionalInformationDisplayModel> list, Continuation<? super Unit> continuation) {
                        if (list == null) {
                            return Unit.INSTANCE;
                        }
                        LinearLayout linearLayout = productDetailFragment.getBinding().additionalInformationContentList;
                        linearLayout.setImportantForAccessibility(1);
                        linearLayout.setContentDescription(AutomationID.GENERAL_CON_ADDITIONAL_INFO_LBL_DESCR.getValue());
                        linearLayout.removeAllViews();
                        List<AdditionalInformationDisplayModel> list2 = list;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        int i2 = 0;
                        for (T t : list2) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            AdditionalInformationDisplayModel additionalInformationDisplayModel = (AdditionalInformationDisplayModel) t;
                            TextView textView = new TextView(linearLayout.getContext());
                            textView.setImportantForAccessibility(1);
                            textView.setContentDescription(additionalInformationDisplayModel.getTitleContentDescription());
                            textView.setText(additionalInformationDisplayModel.getTitle());
                            textView.setTextSize(0, textView.getResources().getDimension(R.dimen.font_size_16));
                            textView.setTypeface(h4.h.h(textView.getContext(), R.font.twdc_font_heavy));
                            textView.setTextColor(textView.getContext().getColor(j70.c.hyperion_slate_900));
                            linearLayout.addView(textView);
                            TextView textView2 = new TextView(linearLayout.getContext());
                            textView2.setImportantForAccessibility(1);
                            textView2.setContentDescription(additionalInformationDisplayModel.getContentContentDescription());
                            textView2.setText(additionalInformationDisplayModel.getContent());
                            textView2.setTextSize(0, textView2.getResources().getDimension(R.dimen.font_size_16));
                            textView2.setTypeface(h4.h.h(textView2.getContext(), R.font.twdc_font_medium));
                            textView2.setTextColor(textView2.getContext().getColor(j70.c.hyperion_slate_900));
                            if (i2 != CollectionsKt.getLastIndex(list)) {
                                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
                                textView2.setPadding(0, 0, 0, 16);
                                textView2.setLayoutParams(layoutParams);
                            }
                            linearLayout.addView(textView2);
                            arrayList.add(Unit.INSTANCE);
                            i2 = i3;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (additionalInformationContentList.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$2", f = "ProductDetailFragment.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/views/loading/LoadingState;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$2$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<LoadingState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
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

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<LoadingState> loadingState = ProductDetailFragment.this.getViewModel().getLoadingState();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductDetailFragment.this, null);
                this.label = 1;
                if (ln0.k.l(loadingState, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$20, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$20", f = "ProductDetailFragment.kt", i = {}, l = {453}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass20 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$20$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nProductDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$20$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,763:1\n257#2,2:764\n1573#3:766\n1604#3,4:767\n*S KotlinDebug\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$20$1\n*L\n454#1:764,2\n461#1:766\n461#1:767,4\n*E\n"})
        static final class AnonymousClass1<T> implements ln0.j {
            final /* synthetic */ ProductDetailFragment this$0;

            AnonymousClass1(ProductDetailFragment productDetailFragment) {
                this.this$0 = productDetailFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$0$0$0$0(ProductDetailFragment productDetailFragment, TextIconButtonDisplayModel textIconButtonDisplayModel, View view) {
                productDetailFragment.getViewModel().onTextIconButtonClick(textIconButtonDisplayModel.getId());
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((List<TextIconButtonDisplayModel>) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(List<TextIconButtonDisplayModel> list, Continuation<? super Unit> continuation) {
                LinearLayout linearLayout = this.this$0.getBinding().textIconListContainer;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "textIconListContainer");
                int i = 0;
                linearLayout.setVisibility(list != null ? 0 : 8);
                if (list == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.getBinding().textIconListContainer.removeAllViews();
                LinearLayout linearLayout2 = this.this$0.getBinding().textIconListContainer;
                final ProductDetailFragment productDetailFragment = this.this$0;
                linearLayout2.removeAllViews();
                List<TextIconButtonDisplayModel> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (T t : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final TextIconButtonDisplayModel textIconButtonDisplayModel = (TextIconButtonDisplayModel) t;
                    Context context = linearLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    TextIconButton textIconButton = new TextIconButton(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
                    textIconButton.bind(textIconButtonDisplayModel);
                    textIconButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.o
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ProductDetailFragment.AnonymousClass20.AnonymousClass1.emit$lambda$0$0$0$0(productDetailFragment, textIconButtonDisplayModel, view);
                        }
                    });
                    linearLayout2.addView(textIconButton);
                    if (i != CollectionsKt.getLastIndex(list)) {
                        View view = new View(linearLayout2.getContext());
                        view.setLayoutParams(new ViewGroup.LayoutParams(-1, view.getContext().getResources().getDimensionPixelSize(R.dimen.tip_board_seperator_width)));
                        view.setBackgroundResource(j70.c.hyperion_cool_gray_300);
                        linearLayout2.addView(view);
                    }
                    arrayList.add(Unit.INSTANCE);
                    i = i2;
                }
                return Unit.INSTANCE;
            }
        }

        AnonymousClass20(Continuation<? super AnonymousClass20> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass20(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<List<TextIconButtonDisplayModel>> textIconButtonList = ProductDetailFragment.this.getViewModel().getTextIconButtonList();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductDetailFragment.this);
                this.label = 1;
                if (textIconButtonList.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$21, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$21", f = "ProductDetailFragment.kt", i = {}, l = {484}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass21 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass21(Continuation<? super AnonymousClass21> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass21(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<CharSequence> itemPrice = ProductDetailFragment.this.getViewModel().getItemPrice();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.21.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        productDetailFragment.getBinding().itemPrice.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (itemPrice.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$22, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$22", f = "ProductDetailFragment.kt", i = {}, l = {490}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass22 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$22$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        static final class AnonymousClass1<T> implements ln0.j {
            final /* synthetic */ ProductDetailFragment this$0;

            AnonymousClass1(ProductDetailFragment productDetailFragment) {
                this.this$0 = productDetailFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$0(ProductDetailFragment productDetailFragment, int i) {
                productDetailFragment.getViewModel().onQuantityUpdate(i);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$1(ProductDetailFragment productDetailFragment, int i) {
                productDetailFragment.getViewModel().onQuantityUpdate(i);
                return Unit.INSTANCE;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((SelectQuantityDisplayModel) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(SelectQuantityDisplayModel selectQuantityDisplayModel, Continuation<? super Unit> continuation) {
                SelectQuantityButton selectQuantityButton = this.this$0.getBinding().selectQuantity;
                final ProductDetailFragment productDetailFragment = this.this$0;
                Function1 function1 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.p
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.AnonymousClass22.AnonymousClass1.emit$lambda$0(productDetailFragment, ((Integer) obj).intValue());
                    }
                };
                final ProductDetailFragment productDetailFragment2 = this.this$0;
                selectQuantityButton.bind(selectQuantityDisplayModel, function1, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.q
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.AnonymousClass22.AnonymousClass1.emit$lambda$1(productDetailFragment2, ((Integer) obj).intValue());
                    }
                });
                return Unit.INSTANCE;
            }
        }

        AnonymousClass22(Continuation<? super AnonymousClass22> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass22(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarA = ln0.k.A(ProductDetailFragment.this.getViewModel().getQuantityDisplayModel());
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductDetailFragment.this);
                this.label = 1;
                if (iVarA.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$23, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$23", f = "ProductDetailFragment.kt", i = {}, l = {504}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass23 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass23(Continuation<? super AnonymousClass23> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass23(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Pair<CharSequence, String>> addToBasket = ProductDetailFragment.this.getViewModel().getAddToBasket();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.23.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Pair<? extends CharSequence, String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Pair<? extends CharSequence, String> pair, Continuation<? super Unit> continuation) {
                        HyperionButton hyperionButton = productDetailFragment.getBinding().addToBasket;
                        Intrinsics.checkNotNullExpressionValue(hyperionButton, "addToBasket");
                        hyperionButton.setVisibility(pair != null ? 0 : 8);
                        productDetailFragment.getBinding().addToBasket.setText(pair != null ? (CharSequence) pair.getFirst() : null);
                        productDetailFragment.getBinding().addToBasket.setContentDescription(pair != null ? (String) pair.getSecond() : null);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (addToBasket.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$24, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$24", f = "ProductDetailFragment.kt", i = {}, l = {512}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass24 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass24(Continuation<? super AnonymousClass24> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass24(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<TimeBoundDpaDisplayModel> timeBoundDpaDisplayModel = ProductDetailFragment.this.getViewModel().getTimeBoundDpaDisplayModel();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.24.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TimeBoundDpaDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TimeBoundDpaDisplayModel timeBoundDpaDisplayModel2, Continuation<? super Unit> continuation) {
                        LinearLayout linearLayout = productDetailFragment.getBinding().timeBoundDPASection;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "timeBoundDPASection");
                        linearLayout.setVisibility(timeBoundDpaDisplayModel2 != null ? 0 : 8);
                        if (timeBoundDpaDisplayModel2 == null) {
                            return Unit.INSTANCE;
                        }
                        productDetailFragment.getBinding().timeBoundDPATitle.setText(timeBoundDpaDisplayModel2.getTitle());
                        productDetailFragment.getBinding().timeBoundDPAContent.setText(timeBoundDpaDisplayModel2.getContent());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (timeBoundDpaDisplayModel.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$25, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$25", f = "ProductDetailFragment.kt", i = {}, l = {521}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass25 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass25(Continuation<? super AnonymousClass25> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass25(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<HyperionButton.b> addToBasketStyleType = ProductDetailFragment.this.getViewModel().getAddToBasketStyleType();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.25.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((HyperionButton.b) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(HyperionButton.b bVar, Continuation<? super Unit> continuation) {
                        productDetailFragment.getBinding().addToBasket.setButtonType(bVar);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (addToBasketStyleType.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$26, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$26", f = "ProductDetailFragment.kt", i = {}, l = {527}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass26 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass26(Continuation<? super AnonymousClass26> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass26(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsAddToBasketEnable = ProductDetailFragment.this.getViewModel().isAddToBasketEnable();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.26.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        productDetailFragment.getBinding().addToBasket.setEnabled(z);
                        productDetailFragment.getBinding().addToBasket.setAlpha(z ? 1.0f : 0.5f);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateFlowIsAddToBasketEnable.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$27, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$27", f = "ProductDetailFragment.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass27 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass27(Continuation<? super AnonymousClass27> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass27(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> buyNow = ProductDetailFragment.this.getViewModel().getBuyNow();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.27.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        HyperionButton hyperionButton = productDetailFragment.getBinding().buyNow;
                        Intrinsics.checkNotNullExpressionValue(hyperionButton, "buyNow");
                        hyperionButton.setVisibility(charSequence != null ? 0 : 8);
                        productDetailFragment.getBinding().buyNow.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (buyNow.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$28, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$28", f = "ProductDetailFragment.kt", i = {}, l = {541}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass28 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass28(Continuation<? super AnonymousClass28> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass28(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsBuyNowEnable = ProductDetailFragment.this.getViewModel().isBuyNowEnable();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.28.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        productDetailFragment.getBinding().buyNow.setEnabled(z);
                        productDetailFragment.getBinding().buyNow.setAlpha(z ? 1.0f : 0.5f);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateFlowIsBuyNowEnable.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$29, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$29", f = "ProductDetailFragment.kt", i = {0}, l = {548}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass29 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$29$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$29$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nProductDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$29$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,763:1\n29#2:764\n*S KotlinDebug\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$29$1\n*L\n550#1:764\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            final /* synthetic */ p0 $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(p0 p0Var, ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$launch = p0Var;
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launch, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProductDetailFragment productDetailFragment = this.this$0;
                try {
                    Result.Companion companion = Result.Companion;
                    productDetailFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass29(Continuation<? super AnonymousClass29> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass29 anonymousClass29 = ProductDetailFragment.this.new AnonymousClass29(continuation);
            anonymousClass29.L$0 = obj;
            return anonymousClass29;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<String> routeToExternalLinkEvent = ProductDetailFragment.this.getViewModel().getRouteToExternalLinkEvent();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(p0Var, ProductDetailFragment.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (ln0.k.l(routeToExternalLinkEvent, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$3", f = "ProductDetailFragment.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass3(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarS = ln0.k.s(ProductDetailFragment.this.getViewModel().getImageUrlList(), 1000L);
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.3.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<String> list, Continuation<? super Unit> continuation) {
                        if (list.size() > 1) {
                            RecyclerView recyclerView = productDetailFragment.getBinding().rvImage;
                            Intrinsics.checkNotNullExpressionValue(recyclerView, "rvImage");
                            Context contextRequireContext = productDetailFragment.requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                            ViewKt.replaceItemDecorations(recyclerView, new RecyclerViewHorizontalScrollIndicator(contextRequireContext));
                        }
                        productDetailFragment.getImageAdapter().submit(list);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (iVarS.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$30, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$30", f = "ProductDetailFragment.kt", i = {0}, l = {556}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass30 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$30$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$30$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            final /* synthetic */ p0 $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(p0 p0Var, ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$launch = p0Var;
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launch, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                Unit unit;
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProductDetailFragment productDetailFragment = this.this$0;
                try {
                    Result.Companion companion = Result.Companion;
                    Context context = productDetailFragment.getContext();
                    if (context != null) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass30(Continuation<? super AnonymousClass30> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass30 anonymousClass30 = ProductDetailFragment.this.new AnonymousClass30(continuation);
            anonymousClass30.L$0 = obj;
            return anonymousClass30;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<String> routeToNewActivityEvent = ProductDetailFragment.this.getViewModel().getRouteToNewActivityEvent();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(p0Var, ProductDetailFragment.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (ln0.k.l(routeToNewActivityEvent, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$31, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$31", f = "ProductDetailFragment.kt", i = {0}, l = {564}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass31 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$31$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$31$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            final /* synthetic */ p0 $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(p0 p0Var, ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$launch = p0Var;
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launch, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProductDetailFragment productDetailFragment = this.this$0;
                try {
                    Result.Companion companion = Result.Companion;
                    productDetailFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(new DeeplinkConstants().getFindOnMapDeeplink(str))));
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass31(Continuation<? super AnonymousClass31> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass31 anonymousClass31 = ProductDetailFragment.this.new AnonymousClass31(continuation);
            anonymousClass31.L$0 = obj;
            return anonymousClass31;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<String> routeToViewLocationEvent = ProductDetailFragment.this.getViewModel().getRouteToViewLocationEvent();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(p0Var, ProductDetailFragment.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (ln0.k.l(routeToViewLocationEvent, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$32, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$32", f = "ProductDetailFragment.kt", i = {0}, l = {578}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass32 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$32$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lau/x;", "result", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lau/x;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$32$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<au.x, Continuation<? super Unit>, Object> {
            final /* synthetic */ p0 $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(p0 p0Var, ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$launch = p0Var;
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launch, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(au.x xVar, Continuation<? super Unit> continuation) {
                return create(xVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Unit unit;
                au.x xVar = (au.x) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProductDetailFragment productDetailFragment = this.this$0;
                try {
                    Result.Companion companion = Result.Companion;
                    Context context = productDetailFragment.getContext();
                    if (context != null) {
                        Intent intentC = FinderDetailsActivity.a.c(FinderDetailsActivity.Companion, context, xVar, false, (au.q) null, 0, (String) null, (String) null, (com.disney.wdpro.aligator.d) null, (String) null, (ArrayList) null, (String) null, (String) null, (ArrayList) null, 8184, (Object) null);
                        com.disney.wdpro.commons.d activity = productDetailFragment.getActivity();
                        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.BaseActivity");
                        activity.navigate("facility", new IntentNavigationEntry.b(intentC).m());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }

        AnonymousClass32(Continuation<? super AnonymousClass32> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass32 anonymousClass32 = ProductDetailFragment.this.new AnonymousClass32(continuation);
            anonymousClass32.L$0 = obj;
            return anonymousClass32;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<au.x> routeToPoiEntityPageEvent = ProductDetailFragment.this.getViewModel().getRouteToPoiEntityPageEvent();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(p0Var, ProductDetailFragment.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (ln0.k.l(routeToPoiEntityPageEvent, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$33, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$33", f = "ProductDetailFragment.kt", i = {}, l = {593}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass33 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$33$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryContainerDisplayModel;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$33$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends ProductInformationSummaryContainerDisplayModel, ? extends List<? extends ProductInformationSummaryItemDisplayModel>>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                new ProductDetailRouter().route(androidx.navigation.fragment.c.a(this.this$0), new ProductInformationSummaryRoute((ProductInformationSummaryContainerDisplayModel) pair.component1(), (List) pair.component2()));
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<ProductInformationSummaryContainerDisplayModel, ? extends List<ProductInformationSummaryItemDisplayModel>> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass33(Continuation<? super AnonymousClass33> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass33(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Pair<ProductInformationSummaryContainerDisplayModel, List<ProductInformationSummaryItemDisplayModel>>> routeToShowtimePageEvent = ProductDetailFragment.this.getViewModel().getRouteToShowtimePageEvent();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductDetailFragment.this, null);
                this.label = 1;
                if (ln0.k.l(routeToShowtimePageEvent, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$34, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$34", f = "ProductDetailFragment.kt", i = {}, l = {605}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass34 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$34$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$34$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                new ProductDetailRouter().route(androidx.navigation.fragment.c.a(this.this$0), new TextInstructionRoute((String) pair.component1(), (String) pair.component2(), MaintenanceDomain.COMMERCE.getDomainName()));
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass34(Continuation<? super AnonymousClass34> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass34(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Pair<String, String>> routeToTextInstructionPageEvent = ProductDetailFragment.this.getViewModel().getRouteToTextInstructionPageEvent();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductDetailFragment.this, null);
                this.label = 1;
                if (ln0.k.l(routeToTextInstructionPageEvent, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$35, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$35", f = "ProductDetailFragment.kt", i = {}, l = {614}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass35 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$35$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$35$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                n0 n0VarA = androidx.navigation.fragment.c.a(this.this$0);
                ProductDetailFragmentDirections.ActionProductDetailFragmentToCheckoutFragment actionProductDetailFragmentToCheckoutFragment = ProductDetailFragmentDirections.actionProductDetailFragmentToCheckoutFragment(str);
                Intrinsics.checkNotNullExpressionValue(actionProductDetailFragmentToCheckoutFragment, "actionProductDetailFragmentToCheckoutFragment(...)");
                n0VarA.M(actionProductDetailFragmentToCheckoutFragment);
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass35(Continuation<? super AnonymousClass35> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass35(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<String> routeToCheckOut = ProductDetailFragment.this.getViewModel().getRouteToCheckOut();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductDetailFragment.this, null);
                this.label = 1;
                if (ln0.k.l(routeToCheckOut, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass36 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$1", f = "ProductDetailFragment.kt", i = {}, l = {625}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$1$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @Instrumented
            static final class C00721 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ProductDetailFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00721(ProductDetailFragment productDetailFragment, Continuation<? super C00721> continuation) {
                    super(2, continuation);
                    this.this$0 = productDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00721(this.this$0, continuation);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    v1 v1VarA = androidx.navigation.fragment.c.a(this.this$0);
                    if (v1VarA instanceof v1) {
                        NavigationController.popBackStack(v1VarA);
                    } else {
                        v1VarA.S();
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Boolean> routeBack = this.this$0.getViewModel().getRouteBack();
                    C00721 c00721 = new C00721(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(routeBack, c00721, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$2", f = "ProductDetailFragment.kt", i = {}, l = {631}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$2$1, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nProductDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$36$2$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,763:1\n1282#2,6:764\n1282#2,6:770\n*S KotlinDebug\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$36$2$1\n*L\n636#1:764,6\n643#1:770,6\n*E\n"})
            static final class AnonymousClass1<T> implements ln0.j {
                final /* synthetic */ ProductDetailFragment this$0;

                AnonymousClass1(ProductDetailFragment productDetailFragment) {
                    this.this$0 = productDetailFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit emit$lambda$0(OptionDialogDisplayModel optionDialogDisplayModel, final ProductDetailFragment productDetailFragment, Composer composer, int i) {
                    if (composer.g((i & 3) != 2, i & 1)) {
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(967620716, i, -1, "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailFragment.kt:633)");
                        }
                        boolean zR = composer.R(productDetailFragment);
                        Object objO = composer.O();
                        if (zR || objO == Composer.a.a()) {
                            objO = new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.r
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return ProductDetailFragment.AnonymousClass36.AnonymousClass2.AnonymousClass1.emit$lambda$0$0$0(productDetailFragment, (String) obj, (String) obj2, (String) obj3);
                                }
                            };
                            composer.I(objO);
                        }
                        Function3 function3 = (Function3) objO;
                        boolean zR2 = composer.R(productDetailFragment);
                        Object objO2 = composer.O();
                        if (zR2 || objO2 == Composer.a.a()) {
                            objO2 = new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.s
                                public final Object invoke(Object obj, Object obj2) {
                                    return ProductDetailFragment.AnonymousClass36.AnonymousClass2.AnonymousClass1.emit$lambda$0$1$0(productDetailFragment, (String) obj, (String) obj2);
                                }
                            };
                            composer.I(objO2);
                        }
                        OptionDialogKt.OptionDialog(optionDialogDisplayModel, function3, (Function2) objO2, composer, 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composer.r();
                    }
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit emit$lambda$0$0$0(ProductDetailFragment productDetailFragment, String str, String str2, String str3) {
                    Intrinsics.checkNotNullParameter(str, "pickerId");
                    Intrinsics.checkNotNullParameter(str2, "dialogId");
                    Intrinsics.checkNotNullParameter(str3, "optionId");
                    productDetailFragment.getViewModel().onClickOptionDialogOptionCompose(str, str2, str3);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit emit$lambda$0$1$0(ProductDetailFragment productDetailFragment, String str, String str2) {
                    Intrinsics.checkNotNullParameter(str, "pickerId");
                    Intrinsics.checkNotNullParameter(str2, "dialogId");
                    productDetailFragment.getViewModel().onClickOptionDialogConfirmCompose(str, str2);
                    return Unit.INSTANCE;
                }

                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit((OptionDialogDisplayModel) obj, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(final OptionDialogDisplayModel optionDialogDisplayModel, Continuation<? super Unit> continuation) {
                    if (optionDialogDisplayModel == null) {
                        return Unit.INSTANCE;
                    }
                    ComposeView composeView = this.this$0.getBinding().composeDialog;
                    final ProductDetailFragment productDetailFragment = this.this$0;
                    composeView.setContent(s1.v.c(967620716, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.t
                        public final Object invoke(Object obj, Object obj2) {
                            return ProductDetailFragment.AnonymousClass36.AnonymousClass2.AnonymousClass1.emit$lambda$0(optionDialogDisplayModel, productDetailFragment, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }));
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<OptionDialogDisplayModel> optionDialogState = this.this$0.getViewModel().getOptionDialogState();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0);
                    this.label = 1;
                    if (optionDialogState.collect(anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$3", f = "ProductDetailFragment.kt", i = {}, l = {652}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Unit> showFullBasketDialog = this.this$0.getViewModel().getShowFullBasketDialog();
                    final ProductDetailFragment productDetailFragment = this.this$0;
                    ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.36.3.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                            GenericPopUpDialogFragment.INSTANCE.newInstance(ProductDetailViewModel.REQUEST_KEY_PRODUCT_DETAIL_POP_UP, new GenericPopUpDialogDisplayModel(ProductDetailPopUpType.BasketFull.INSTANCE, ViewKt.localize((Fragment) productDetailFragment, "select_quantity_popup_basket_full_title"), CollectionsKt.listOf(ViewKt.localize((Fragment) productDetailFragment, "select_quantity_popup_basket_full_description")), null, ViewKt.localize((Fragment) productDetailFragment, "select_quantity_popup_got_it"), null, null, null, null, null, null, 0, 4072, null)).show(productDetailFragment.getParentFragmentManager(), (String) null);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (showFullBasketDialog.collect(jVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$36$4", f = "ProductDetailFragment.kt", i = {}, l = {666}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<Integer> showFullProductDialog = this.this$0.getViewModel().getShowFullProductDialog();
                    final ProductDetailFragment productDetailFragment = this.this$0;
                    ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.36.4.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(int i2, Continuation<? super Unit> continuation) {
                            GenericPopUpDialogFragment.INSTANCE.newInstance(ProductDetailViewModel.REQUEST_KEY_PRODUCT_DETAIL_POP_UP, new GenericPopUpDialogDisplayModel(ProductDetailPopUpType.ProductFull.INSTANCE, ViewKt.localize((Fragment) productDetailFragment, "select_quantity_popup_maximum_quantity_title"), CollectionsKt.listOf(StringsKt.replace$default(ViewKt.localize((Fragment) productDetailFragment, "select_quantity_popup_maximum_quantity_description"), "{{x}}", String.valueOf(i2), false, 4, (Object) null)), null, ViewKt.localize((Fragment) productDetailFragment, "select_quantity_popup_got_it"), null, null, null, null, null, null, 0, 4072, null)).show(productDetailFragment.getParentFragmentManager(), (String) null);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (showFullProductDialog.collect(jVar, this) == coroutine_suspended) {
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

        AnonymousClass36(Continuation<? super AnonymousClass36> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass36 anonymousClass36 = ProductDetailFragment.this.new AnonymousClass36(continuation);
            anonymousClass36.L$0 = obj;
            return anonymousClass36;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass1(ProductDetailFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(ProductDetailFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass3(ProductDetailFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass4(ProductDetailFragment.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$37, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$37", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass37 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$37$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$37$1", f = "ProductDetailFragment.kt", i = {}, l = {685}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$37$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$37$1$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00731 extends SuspendLambda implements Function2<EmptyStatus, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ ProductDetailFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00731(ProductDetailFragment productDetailFragment, Continuation<? super C00731> continuation) {
                    super(2, continuation);
                    this.this$0 = productDetailFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invokeSuspend$lambda$0$0(ProductDetailFragment productDetailFragment, View view) {
                    ProductDetailViewModel viewModel = productDetailFragment.getViewModel();
                    String productID = productDetailFragment.getArgs().getProductID();
                    Intrinsics.checkNotNullExpressionValue(productID, "getProductID(...)");
                    String listingsId = productDetailFragment.getArgs().getListingsId();
                    Intrinsics.checkNotNullExpressionValue(listingsId, "getListingsId(...)");
                    viewModel.refresh(productID, listingsId, productDetailFragment.getArgs().getBasketIds());
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00731 c00731 = new C00731(this.this$0, continuation);
                    c00731.L$0 = obj;
                    return c00731;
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
                    if (emptyStatus == null) {
                        this.this$0.getBinding().emptyViewContainer.setVisibility(8);
                        emptyViewBindingBind.viewContainer.setVisibility(8);
                    } else {
                        this.this$0.getBinding().emptyViewContainer.setVisibility(0);
                        emptyViewBindingBind.viewContainer.setVisibility(0);
                        final ProductDetailFragment productDetailFragment = this.this$0;
                        ViewKt.set(emptyViewBindingBind, emptyStatus);
                        emptyViewBindingBind.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.u
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ProductDetailFragment.AnonymousClass37.AnonymousClass1.C00731.invokeSuspend$lambda$0$0(productDetailFragment, view);
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<EmptyStatus> emptyViewState = this.this$0.getViewModel().getEmptyViewState();
                    C00731 c00731 = new C00731(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(emptyViewState, c00731, this) == coroutine_suspended) {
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

        AnonymousClass37(Continuation<? super AnonymousClass37> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass37 anonymousClass37 = ProductDetailFragment.this.new AnonymousClass37(continuation);
            anonymousClass37.L$0 = obj;
            return anonymousClass37;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass1(ProductDetailFragment.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$4", f = "ProductDetailFragment.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$4$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$4$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nProductDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$4$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,763:1\n257#2,2:764\n257#2,2:766\n*S KotlinDebug\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$4$1\n*L\n268#1:764,2\n269#1:766,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<AllergenDisplayModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(AllergenDisplayModel allergenDisplayModel, ProductDetailFragment productDetailFragment, Composer composer, int i) {
                if (composer.g((i & 3) != 2, i & 1)) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1735079184, i, -1, "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.<anonymous>.<anonymous>.<anonymous> (ProductDetailFragment.kt:270)");
                    }
                    if (allergenDisplayModel != null) {
                        productDetailFragment.updateAllergenCompose(allergenDisplayModel);
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composer.r();
                }
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(AllergenDisplayModel allergenDisplayModel, Continuation<? super Unit> continuation) {
                return create(allergenDisplayModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                final AllergenDisplayModel allergenDisplayModel = (AllergenDisplayModel) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                View view = this.this$0.getBinding().allergenDivider;
                Intrinsics.checkNotNullExpressionValue(view, "allergenDivider");
                view.setVisibility(allergenDisplayModel != null ? 0 : 8);
                ComposeView composeView = this.this$0.getBinding().allergenCompose;
                Intrinsics.checkNotNullExpressionValue(composeView, "allergenCompose");
                composeView.setVisibility(allergenDisplayModel != null ? 0 : 8);
                ComposeView composeView2 = this.this$0.getBinding().allergenCompose;
                final ProductDetailFragment productDetailFragment = this.this$0;
                composeView2.setContent(s1.v.c(1735079184, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.v
                    public final Object invoke(Object obj2, Object obj3) {
                        return ProductDetailFragment.AnonymousClass4.AnonymousClass1.invokeSuspend$lambda$0(allergenDisplayModel, productDetailFragment, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }));
                return Unit.INSTANCE;
            }
        }

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass4(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<AllergenDisplayModel> allergenDisplayModel = ProductDetailFragment.this.getViewModel().getAllergenDisplayModel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductDetailFragment.this, null);
                this.label = 1;
                if (ln0.k.l(allergenDisplayModel, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$5", f = "ProductDetailFragment.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$5$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$5$1", f = "ProductDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nProductDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$5$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,763:1\n257#2,2:764\n257#2,2:766\n87#3:768\n83#3,10:769\n94#3:823\n80#4,6:779\n87#4,3:794\n90#4,2:803\n94#4:822\n391#5,9:785\n400#5:805\n401#5,2:820\n4360#6,6:797\n1869#7:806\n1870#7:819\n1282#8,6:807\n1282#8,6:813\n*S KotlinDebug\n*F\n+ 1 ProductDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailFragment$observeViewModel$5$1\n*L\n281#1:764,2\n282#1:766,2\n284#1:768\n284#1:769,10\n284#1:823\n284#1:779,6\n284#1:794,3\n284#1:803,2\n284#1:822\n284#1:785,9\n284#1:805\n284#1:820,2\n284#1:797,6\n285#1:806\n285#1:819\n289#1:807,6\n292#1:813,6\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends OptionPickerComposeDisplayModel>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductDetailFragment productDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productDetailFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(List list, final ProductDetailFragment productDetailFragment, Composer composer, int i) {
                if (composer.g((i & 3) != 2, i & 1)) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(846291964, i, -1, "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.<anonymous>.<anonymous>.<anonymous> (ProductDetailFragment.kt:283)");
                    }
                    Modifier.a aVar = Modifier.a;
                    u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
                    int iHashCode = Long.hashCode(k1.g.b(composer, 0));
                    k1.c0 c0VarI = composer.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
                    w2.g.a aVar2 = w2.g.y0;
                    Function0 function0A = aVar2.a();
                    if (composer.E() == null) {
                        k1.g.d();
                    }
                    composer.n();
                    if (composer.C()) {
                        composer.V(function0A);
                    } else {
                        composer.j();
                    }
                    Composer composerA = q3.a(composer);
                    q3.b(composerA, d0VarA, aVar2.e());
                    q3.b(composerA, c0VarI, aVar2.g());
                    Function2 function2B = aVar2.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar2.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    composer.v(797736273);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        final OptionPickerComposeDisplayModel optionPickerComposeDisplayModel = (OptionPickerComposeDisplayModel) it.next();
                        Modifier modifierH = g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                        boolean zR = composer.R(productDetailFragment) | composer.changed(optionPickerComposeDisplayModel);
                        Object objO = composer.O();
                        if (zR || objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.x
                                public final Object invoke(Object obj) {
                                    return ProductDetailFragment.AnonymousClass5.AnonymousClass1.invokeSuspend$lambda$0$0$0$0$0(productDetailFragment, optionPickerComposeDisplayModel, (String) obj);
                                }
                            };
                            composer.I(objO);
                        }
                        Function1 function1 = (Function1) objO;
                        boolean zR2 = composer.R(productDetailFragment) | composer.changed(optionPickerComposeDisplayModel);
                        Object objO2 = composer.O();
                        if (zR2 || objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.y
                                public final Object invoke(Object obj) {
                                    return ProductDetailFragment.AnonymousClass5.AnonymousClass1.invokeSuspend$lambda$0$0$0$1$0(productDetailFragment, optionPickerComposeDisplayModel, (String) obj);
                                }
                            };
                            composer.I(objO2);
                        }
                        OptionPickerKt.OptionPicker(modifierH, optionPickerComposeDisplayModel, function1, (Function1) objO2, composer, 6, 0);
                    }
                    composer.t();
                    composer.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composer.r();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$0$0(ProductDetailFragment productDetailFragment, OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, String str) {
                productDetailFragment.getViewModel().onClickOptionCompose(optionPickerComposeDisplayModel.getId(), str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0$0$0$1$0(ProductDetailFragment productDetailFragment, OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, String str) {
                productDetailFragment.getViewModel().onClickOptionButtonCompose(optionPickerComposeDisplayModel.getId(), str);
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                final List list = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                View view = this.this$0.getBinding().optionDivider;
                Intrinsics.checkNotNullExpressionValue(view, "optionDivider");
                List list2 = list;
                view.setVisibility(!list2.isEmpty() ? 0 : 8);
                ComposeView composeView = this.this$0.getBinding().optionPickerCompose;
                Intrinsics.checkNotNullExpressionValue(composeView, "optionPickerCompose");
                composeView.setVisibility(list2.isEmpty() ? 8 : 0);
                ComposeView composeView2 = this.this$0.getBinding().optionPickerCompose;
                final ProductDetailFragment productDetailFragment = this.this$0;
                composeView2.setContent(s1.v.c(846291964, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.w
                    public final Object invoke(Object obj2, Object obj3) {
                        return ProductDetailFragment.AnonymousClass5.AnonymousClass1.invokeSuspend$lambda$0(list, productDetailFragment, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }));
                return Unit.INSTANCE;
            }

            public final Object invoke(List<OptionPickerComposeDisplayModel> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass5(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<OptionPickerComposeDisplayModel>> optionPickerComposeList = ProductDetailFragment.this.getViewModel().getOptionPickerComposeList();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductDetailFragment.this, null);
                this.label = 1;
                if (ln0.k.l(optionPickerComposeList, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$6", f = "ProductDetailFragment.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass6(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CharSequence> headerTitle = ProductDetailFragment.this.getViewModel().getHeaderTitle();
                if (headerTitle == null) {
                    return Unit.INSTANCE;
                }
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.6.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        productDetailFragment.getBinding().headerTitle.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (headerTitle.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$7, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$7", f = "ProductDetailFragment.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass7(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<CharSequence> headerSubtitle = ProductDetailFragment.this.getViewModel().getHeaderSubtitle();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.7.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        productDetailFragment.getBinding().headerSubtitle.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (headerSubtitle.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$8, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$8", f = "ProductDetailFragment.kt", i = {}, l = {315}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass8(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<CharSequence> headerSubtitleLabel = ProductDetailFragment.this.getViewModel().getHeaderSubtitleLabel();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.8.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CharSequence charSequence, Continuation<? super Unit> continuation) {
                        productDetailFragment.getBinding().headerSubtitleLabel.setText(charSequence);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (headerSubtitleLabel.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$9, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$observeViewModel$9", f = "ProductDetailFragment.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass9 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass9(Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new AnonymousClass9(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<NoticeBarDisplayModel> noticeBar = ProductDetailFragment.this.getViewModel().getNoticeBar();
                final ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.observeViewModel.9.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((NoticeBarDisplayModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(NoticeBarDisplayModel noticeBarDisplayModel, Continuation<? super Unit> continuation) {
                        LinearLayout linearLayout = productDetailFragment.getBinding().noticeBarContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "noticeBarContainer");
                        linearLayout.setVisibility(noticeBarDisplayModel != null ? 0 : 8);
                        if (noticeBarDisplayModel != null) {
                            productDetailFragment.getBinding().noticeBar.bind(noticeBarDisplayModel);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (noticeBar.collect(jVar, this) == coroutine_suspended) {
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

    public ProductDetailFragment() {
        final Function0 function0 = null;
        this._productViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(ProductViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m201invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.i
            public final Object invoke() {
                return ProductDetailFragment._productViewModel_delegate$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c _productViewModel_delegate$lambda$0() {
        return ProductViewModel.INSTANCE.getFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductDetailFragmentArgs getArgs() {
        return (ProductDetailFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageAdapter getImageAdapter() {
        return (ImageAdapter) this.imageAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductDetailViewModel getViewModel() {
        return (ProductDetailViewModel) this.viewModel.getValue();
    }

    private final ProductViewModel get_productViewModel() {
        return (ProductViewModel) this._productViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageAdapter imageAdapter_delegate$lambda$0() {
        return new ImageAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$0(ProductDetailFragment productDetailFragment, View view) {
        ProductDetailViewModel.addToBasket$default(productDetailFragment.getViewModel(), false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModel$lambda$1(ProductDetailFragment productDetailFragment, View view) {
        productDetailFragment.getViewModel().addToBasket(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$14(ProductDetailFragment productDetailFragment, View view) {
        productDetailFragment.getViewModel().onViewLocationClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$15$0(ProductDetailFragment productDetailFragment) {
        v1 v1VarA = androidx.navigation.fragment.c.a(productDetailFragment);
        if (v1VarA instanceof v1) {
            NavigationController.popBackStack(v1VarA);
        } else {
            v1VarA.S();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$16$0(ProductDetailFragment productDetailFragment) {
        v1 v1VarA = androidx.navigation.fragment.c.a(productDetailFragment);
        if (v1VarA instanceof v1) {
            NavigationController.popBackStack(v1VarA);
        } else {
            v1VarA.S();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$17$0(ProductDetailFragment productDetailFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        productDetailFragment.getViewModel().onClickPoiInfoItem(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rotateArrow(boolean isExpanded) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getBinding().iconAdditionalInformationArrow, "rotation", !isExpanded ? 0.0f : -90.0f, isExpanded ? 0.0f : -90.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setRepeatCount(0);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAllergenCompose(final AllergenDisplayModel model) {
        getBinding().allergenCompose.setContent(s1.v.c(-128311208, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.f
            public final Object invoke(Object obj, Object obj2) {
                return ProductDetailFragment.updateAllergenCompose$lambda$0(model, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateAllergenCompose$lambda$0(final AllergenDisplayModel allergenDisplayModel, final ProductDetailFragment productDetailFragment, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-128311208, i, -1, "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailFragment.updateAllergenCompose.<anonymous> (ProductDetailFragment.kt:749)");
            }
            boolean z = productDetailFragment.isAllergenSectExpanded;
            boolean zR = composer.R(productDetailFragment) | composer.changed(allergenDisplayModel);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.g
                    public final Object invoke() {
                        return ProductDetailFragment.updateAllergenCompose$lambda$0$0$0(this.a, allergenDisplayModel);
                    }
                };
                composer.I(objO);
            }
            AllergenSectionKt.AllergenSection(allergenDisplayModel, z, (Function0) objO, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateAllergenCompose$lambda$0$0$0(ProductDetailFragment productDetailFragment, AllergenDisplayModel allergenDisplayModel) {
        productDetailFragment.isAllergenSectExpanded = !productDetailFragment.isAllergenSectExpanded;
        productDetailFragment.updateAllergenCompose(allergenDisplayModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductDetailViewModel viewModel_delegate$lambda$0(ProductDetailFragment productDetailFragment) {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, productDetailFragment.requireActivity().getApplication());
        return (ProductDetailViewModel) ProductDetailViewModel.INSTANCE.getFactory().create(ProductDetailViewModel.class, dVar);
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public MaintenanceDomain maintenanceDomainIfRequired() {
        return MaintenanceDomain.COMMERCE;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public String maintenanceTitle() {
        StateFlow<CharSequence> headerTitle = getViewModel().getHeaderTitle();
        return String.valueOf(headerTitle != null ? (CharSequence) headerTitle.getValue() : null);
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void observeViewModel() {
        super.observeViewModel();
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        ProductDetailViewModel viewModel = getViewModel();
        String productID = getArgs().getProductID();
        Intrinsics.checkNotNullExpressionValue(productID, "getProductID(...)");
        String listingsId = getArgs().getListingsId();
        Intrinsics.checkNotNullExpressionValue(listingsId, "getListingsId(...)");
        viewModel.refresh(productID, listingsId, getArgs().getBasketIds());
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass3(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass4(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass5(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass6(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass7(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass8(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass9(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass10(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass11(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass12(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass13(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass14(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass15(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass16(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass17(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass18(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass19(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass20(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass21(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass22(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass23(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass24(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass25(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass26(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass27(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass28(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass29(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass30(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass31(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass32(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass33(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass34(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass35(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass36(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass37(null), 3, (Object) null);
        getBinding().addToBasket.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductDetailFragment.observeViewModel$lambda$0(this.a, view);
            }
        });
        getBinding().buyNow.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductDetailFragment.observeViewModel$lambda$1(this.a, view);
            }
        });
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceProductDetailFragmentBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceProductDetailFragmentBinding commerceProductDetailFragmentBindingInflate = CommerceProductDetailFragmentBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceProductDetailFragmentBindingInflate, "inflate(...)");
        return commerceProductDetailFragmentBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceProductDetailFragmentBinding commerceProductDetailFragmentBinding) {
        Intrinsics.checkNotNullParameter(commerceProductDetailFragmentBinding, "<this>");
        commerceProductDetailFragmentBinding.headerContainer.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_SUMMARY.getValue());
        commerceProductDetailFragmentBinding.rvImage.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_IMG_IMG_CAROUSEL.getValue());
        commerceProductDetailFragmentBinding.headerTitle.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_LBL_NAME.getValue());
        TextView textView = commerceProductDetailFragmentBinding.headerSubtitle;
        textView.setImportantForAccessibility(1);
        textView.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_LBL_PRICE.getValue());
        TextView textView2 = commerceProductDetailFragmentBinding.content;
        textView2.setImportantForAccessibility(1);
        textView2.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_LBL_PRODUCT_DESCR.getValue());
        LinearLayout linearLayout = commerceProductDetailFragmentBinding.importantNoteContainer;
        linearLayout.setImportantForAccessibility(1);
        linearLayout.setContentDescription(AutomationID.GENERAL_CON_IMPORTANT_NOTES.getValue());
        TextView textView3 = commerceProductDetailFragmentBinding.importantNoteTitle;
        textView3.setImportantForAccessibility(1);
        textView3.setContentDescription(AutomationID.GENERAL_CON_IMPORTANT_NOTES_LBL_TITLE.getValue());
        TextView textView4 = commerceProductDetailFragmentBinding.importantNoteContent;
        textView4.setImportantForAccessibility(1);
        textView4.setContentDescription(AutomationID.GENERAL_CON_IMPORTANT_NOTES_LBL_DESCR.getValue());
        LinearLayout linearLayout2 = commerceProductDetailFragmentBinding.additionalInformationContainer;
        linearLayout2.setImportantForAccessibility(1);
        linearLayout2.setContentDescription(AutomationID.GENERAL_CON_ADDITIONAL_INFO.getValue());
        TextView textView5 = commerceProductDetailFragmentBinding.additionalInformationTitle;
        textView5.setImportantForAccessibility(1);
        textView5.setContentDescription(AutomationID.GENERAL_CON_ADDITIONAL_INFO_LBL_TITLE.getValue());
        LinearLayout linearLayout3 = commerceProductDetailFragmentBinding.textIconListContainer;
        linearLayout3.setImportantForAccessibility(1);
        linearLayout3.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_DETAIL_BUTTONS.getValue());
        LinearLayout linearLayout4 = commerceProductDetailFragmentBinding.stickyBottomContainer;
        linearLayout4.setImportantForAccessibility(1);
        linearLayout4.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY.getValue());
        TextView textView6 = commerceProductDetailFragmentBinding.itemPrice;
        textView6.setImportantForAccessibility(1);
        textView6.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_LBL_PRICE.getValue());
        HyperionButton hyperionButton = commerceProductDetailFragmentBinding.addToBasket;
        hyperionButton.setImportantForAccessibility(1);
        hyperionButton.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_BTN_ADD_TO_BASKET.getValue());
        HyperionButton hyperionButton2 = commerceProductDetailFragmentBinding.buyNow;
        hyperionButton2.setImportantForAccessibility(1);
        hyperionButton2.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_BTN_BUY_NOW.getValue());
        TextView textView7 = commerceProductDetailFragmentBinding.timeBoundDPAContent;
        textView7.setImportantForAccessibility(1);
        textView7.setContentDescription(AutomationID.GENERAL_CON_TIMEBOUND_DPA_CONTENT.getValue());
        TextView textView8 = commerceProductDetailFragmentBinding.tvViewLocation;
        textView8.setImportantForAccessibility(1);
        textView8.setContentDescription(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_LBL_VIEW_LOCATION.getValue());
        getViewModel().setProductViewModel(get_productViewModel());
        commerceProductDetailFragmentBinding.tvViewLocation.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductDetailFragment.onViewCreated$lambda$14(this.a, view);
            }
        });
        commerceProductDetailFragmentBinding.rvImage.setAdapter(getImageAdapter());
        new androidx.recyclerview.widget.v().attachToRecyclerView(commerceProductDetailFragmentBinding.rvImage);
        HKDLToolbar hKDLToolbar = commerceProductDetailFragmentBinding.toolBar;
        hKDLToolbar.getBinding().toolbarTitle.setMaxLines(1);
        hKDLToolbar.getBinding().toolbarTitle.setEllipsize(TextUtils.TruncateAt.END);
        hKDLToolbar.setNavbarType(new NavbarType.Back(C4Constants.LogDomain.DEFAULT, true, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.l
            public final Object invoke() {
                return ProductDetailFragment.onViewCreated$lambda$15$0(this.a);
            }
        }));
        FrameLayout root = hKDLToolbar.getBinding().getRoot();
        root.setImportantForAccessibility(1);
        root.setContentDescription(AutomationID.GENERAL_CON_HEADER.getValue());
        hKDLToolbar.getBinding().toolbarIconLeft.setContentDescription(AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue());
        TextView textView9 = hKDLToolbar.getBinding().toolbarTitle;
        hKDLToolbar.getBinding().toolbarTitle.setContentDescription(AutomationID.GENERAL_CON_HEADER_LBL_TITLE.getValue());
        textView9.setImportantForAccessibility(1);
        commerceProductDetailFragmentBinding.toolBarError.setNavbarType(new NavbarType.Back(C4Constants.LogDomain.DEFAULT, true, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.m
            public final Object invoke() {
                return ProductDetailFragment.onViewCreated$lambda$16$0(this.a);
            }
        }));
        RecyclerView recyclerView = getBinding().recyclerViewPoiInformation;
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(new PoiInformationListAdapter(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.d
            public final Object invoke(Object obj) {
                return ProductDetailFragment.onViewCreated$lambda$17$0(this.a, (String) obj);
            }
        }));
    }
}
