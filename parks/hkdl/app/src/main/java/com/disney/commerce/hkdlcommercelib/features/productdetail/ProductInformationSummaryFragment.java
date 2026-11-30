package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.u1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceFragmentProductInformationSummaryBinding;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.components.NavbarType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u000bR\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceFragmentProductInformationSummaryBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceFragmentProductInformationSummaryBinding;", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceFragmentProductInformationSummaryBinding;)V", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragmentArgs;", "args", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryViewModel;", "viewModel", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductInformationSummaryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n*L\n1#1,105:1\n42#2,3:106\n*S KotlinDebug\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment\n*L\n19#1:106,3\n*E\n"})
public final class ProductInformationSummaryFragment extends HKDLBaseFragment<CommerceFragmentProductInformationSummaryBinding> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final androidx.navigation.z args = new androidx.navigation.z(Reflection.getOrCreateKotlinClass(ProductInformationSummaryFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m206invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.j0
        public final Object invoke() {
            return ProductInformationSummaryFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$1", f = "ProductInformationSummaryFragment.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lkotlin/Triple;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$1$1", f = "ProductInformationSummaryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nProductInformationSummaryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,105:1\n257#2,2:106\n*S KotlinDebug\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$1$1\n*L\n41#1:106,2\n*E\n"})
        static final class C00771 extends SuspendLambda implements Function2<Triple<? extends String, ? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductInformationSummaryFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00771(ProductInformationSummaryFragment productInformationSummaryFragment, Continuation<? super C00771> continuation) {
                super(2, continuation);
                this.this$0 = productInformationSummaryFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00771 c00771 = new C00771(this.this$0, continuation);
                c00771.L$0 = obj;
                return c00771;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend(Object obj) {
                Triple triple = (Triple) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Toolbar toolbar = this.this$0.getBinding().toolbar;
                Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
                toolbar.setVisibility(triple.getFirst() != null ? 0 : 8);
                this.this$0.getBinding().toolbar.getBinding().toolbarIconLeft.setContentDescription((CharSequence) triple.getSecond());
                this.this$0.getBinding().toolbar.getBinding().toolbarTitle.setContentDescription((CharSequence) triple.getThird());
                String str = (String) triple.getFirst();
                if (str == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.getBinding().toolbar.setNavbarType(new NavbarType.Back(str, false, null, 6, null));
                return Unit.INSTANCE;
            }

            public final Object invoke(Triple<String, String, String> triple, Continuation<? super Unit> continuation) {
                return create(triple, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductInformationSummaryFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Triple<String, String, String>> toolbar = ProductInformationSummaryFragment.this.getViewModel().getToolbar();
                C00771 c00771 = new C00771(ProductInformationSummaryFragment.this, null);
                this.label = 1;
                if (ln0.k.l(toolbar, c00771, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$2", f = "ProductInformationSummaryFragment.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$2$1", f = "ProductInformationSummaryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nProductInformationSummaryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$2$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,105:1\n257#2,2:106\n*S KotlinDebug\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$2$1\n*L\n52#1:106,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductInformationSummaryFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductInformationSummaryFragment productInformationSummaryFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productInformationSummaryFragment;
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
                TextView textView = this.this$0.getBinding().title;
                Intrinsics.checkNotNullExpressionValue(textView, "title");
                textView.setVisibility(pair.getFirst() != null ? 0 : 8);
                this.this$0.getBinding().title.setContentDescription((CharSequence) pair.getSecond());
                String str = (String) pair.getFirst();
                if (str == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.getBinding().title.setText(str);
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductInformationSummaryFragment.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Pair<String, String>> title = ProductInformationSummaryFragment.this.getViewModel().getTitle();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductInformationSummaryFragment.this, null);
                this.label = 1;
                if (ln0.k.l(title, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$3", f = "ProductInformationSummaryFragment.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$3$1", f = "ProductInformationSummaryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nProductInformationSummaryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$3$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,105:1\n257#2,2:106\n*S KotlinDebug\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$3$1\n*L\n62#1:106,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductInformationSummaryFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductInformationSummaryFragment productInformationSummaryFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productInformationSummaryFragment;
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
                TextView textView = this.this$0.getBinding().subtitle;
                Intrinsics.checkNotNullExpressionValue(textView, "subtitle");
                textView.setVisibility(pair.getFirst() != null ? 0 : 8);
                this.this$0.getBinding().subtitle.setContentDescription((CharSequence) pair.getSecond());
                String str = (String) pair.getFirst();
                if (str == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.getBinding().subtitle.setText(str);
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductInformationSummaryFragment.this.new AnonymousClass3(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Pair<String, String>> subtitle = ProductInformationSummaryFragment.this.getViewModel().getSubtitle();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductInformationSummaryFragment.this, null);
                this.label = 1;
                if (ln0.k.l(subtitle, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$4", f = "ProductInformationSummaryFragment.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$4$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$4$1", f = "ProductInformationSummaryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nProductInformationSummaryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$4$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,105:1\n257#2,2:106\n*S KotlinDebug\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$4$1\n*L\n72#1:106,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductInformationSummaryFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductInformationSummaryFragment productInformationSummaryFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productInformationSummaryFragment;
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
                TextView textView = this.this$0.getBinding().remark;
                Intrinsics.checkNotNullExpressionValue(textView, "remark");
                textView.setVisibility(pair.getFirst() != null ? 0 : 8);
                String str = (String) pair.getFirst();
                if (str == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.getBinding().remark.setText(str);
                this.this$0.getBinding().remark.setContentDescription((CharSequence) pair.getSecond());
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductInformationSummaryFragment.this.new AnonymousClass4(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Pair<String, String>> remark = ProductInformationSummaryFragment.this.getViewModel().getRemark();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductInformationSummaryFragment.this, null);
                this.label = 1;
                if (ln0.k.l(remark, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$5", f = "ProductInformationSummaryFragment.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$5$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryFragment$onViewCreated$5$1", f = "ProductInformationSummaryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nProductInformationSummaryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$5$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,105:1\n257#2,2:106\n*S KotlinDebug\n*F\n+ 1 ProductInformationSummaryFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryFragment$onViewCreated$5$1\n*L\n82#1:106,2\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends ProductInformationSummaryItemDisplayModel>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProductInformationSummaryFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProductInformationSummaryFragment productInformationSummaryFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = productInformationSummaryFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                List<ProductInformationSummaryItemDisplayModel> list = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                RecyclerView recyclerView = this.this$0.getBinding().recyclerViewSummaryItem;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerViewSummaryItem");
                recyclerView.setVisibility(!list.isEmpty() ? 0 : 8);
                RecyclerView.h adapter = this.this$0.getBinding().recyclerViewSummaryItem.getAdapter();
                ProductInformationSummaryItemAdapter productInformationSummaryItemAdapter = adapter instanceof ProductInformationSummaryItemAdapter ? (ProductInformationSummaryItemAdapter) adapter : null;
                if (productInformationSummaryItemAdapter != null) {
                    productInformationSummaryItemAdapter.setSummaryItemList(list);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(List<ProductInformationSummaryItemDisplayModel> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductInformationSummaryFragment.this.new AnonymousClass5(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<ProductInformationSummaryItemDisplayModel>> displayModelList = ProductInformationSummaryFragment.this.getViewModel().getDisplayModelList();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProductInformationSummaryFragment.this, null);
                this.label = 1;
                if (ln0.k.l(displayModelList, anonymousClass1, this) == coroutine_suspended) {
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

    private final ProductInformationSummaryFragmentArgs getArgs() {
        return (ProductInformationSummaryFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductInformationSummaryViewModel getViewModel() {
        return (ProductInformationSummaryViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductInformationSummaryViewModel viewModel_delegate$lambda$0(ProductInformationSummaryFragment productInformationSummaryFragment) {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, productInformationSummaryFragment.requireActivity().getApplication());
        return (ProductInformationSummaryViewModel) ProductInformationSummaryViewModel.INSTANCE.getFactory().create(ProductInformationSummaryViewModel.class, dVar);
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
        return (String) ((Triple) getViewModel().getToolbar().getValue()).getThird();
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceFragmentProductInformationSummaryBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceFragmentProductInformationSummaryBinding commerceFragmentProductInformationSummaryBindingInflate = CommerceFragmentProductInformationSummaryBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceFragmentProductInformationSummaryBindingInflate, "inflate(...)");
        return commerceFragmentProductInformationSummaryBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceFragmentProductInformationSummaryBinding commerceFragmentProductInformationSummaryBinding) {
        Intrinsics.checkNotNullParameter(commerceFragmentProductInformationSummaryBinding, "<this>");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass3(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass4(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass5(null), 3, (Object) null);
        RecyclerView recyclerView = commerceFragmentProductInformationSummaryBinding.recyclerViewSummaryItem;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setAdapter(new ProductInformationSummaryItemAdapter());
        ProductInformationSummaryViewModel viewModel = getViewModel();
        String containerDisplayModelJsonString = getArgs().getContainerDisplayModelJsonString();
        Intrinsics.checkNotNullExpressionValue(containerDisplayModelJsonString, "getContainerDisplayModelJsonString(...)");
        String displayModelListJsonString = getArgs().getDisplayModelListJsonString();
        Intrinsics.checkNotNullExpressionValue(displayModelListJsonString, "getDisplayModelListJsonString(...)");
        viewModel.initDisplayModelWithJsonString(containerDisplayModelJsonString, displayModelListJsonString);
    }
}
