package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import ac.a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.b;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.CartUpsellWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartUpSellModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.UpsellGif;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import hb.h;
import hb.n;
import hb.s;
import hb.v;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lb.c;
import lb.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.f;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b \u0010\u001eJ\u001b\u0010!\u001a\u00020\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b!\u0010\u001eJ\u0010\u0010\"\u001a\u00020\rH\u0096@¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b$\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase;", "Landroidx/vectordrawable/graphics/drawable/b;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "repository", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;Landroid/content/Context;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getGif", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getGifLoopCount", "()I", "productId", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "getExistingUpsellProduct", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase$Listener;", "listener", "getCartUpsell", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase$Listener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "drawable", "onAnimationEnd", "(Landroid/graphics/drawable/Drawable;)V", WasabiAnalyticsHelper.KEY_RESULT, "getGifSuccess", "getImageResourceError", "enqueueStaticImageRequest", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStaticImageSuccess", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "Landroid/content/Context;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartUpsellWrapper;", "upsellResponse", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartUpsellWrapper;", "staticImage", "Landroid/graphics/drawable/Drawable;", "animatedImage", "imageUrl", "Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetCartUpsellUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetCartUpsellUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCaseImpl\n+ 2 ImageRequest.kt\ncoil3/request/ImageRequest$Builder\n+ 3 ImageLoader.kt\ncoil3/ImageLoader$Builder\n*L\n1#1,155:1\n410#2,9:156\n410#2,9:166\n124#3:165\n124#3:175\n*S KotlinDebug\n*F\n+ 1 GetCartUpsellUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCaseImpl\n*L\n74#1:156,9\n117#1:166,9\n80#1:165\n123#1:175\n*E\n"})
public final class GetCartUpsellUseCaseImpl extends b implements GetCartUpsellUseCase {
    public static final int $stable = 8;
    private Drawable animatedImage;

    @NotNull
    private final Context context;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private String imageUrl;

    @Nullable
    private GetCartUpsellUseCase.Listener listener;

    @NotNull
    private final MobileOrderCartRepository repository;
    private Drawable staticImage;

    @Nullable
    private CartUpsellWrapper upsellResponse;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCaseImpl$getCartUpsell$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCaseImpl", f = "GetCartUpsellUseCaseImpl.kt", i = {0, 1}, l = {45, 51}, m = "getCartUpsell", n = {"listener", "listener"}, s = {"L$0", "L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetCartUpsellUseCaseImpl.this.getCartUpsell(null, this);
        }
    }

    @Inject
    public GetCartUpsellUseCaseImpl(@NotNull MobileOrderCartRepository mobileOrderCartRepository, @NotNull Context context, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderCartRepository, "repository");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderCartRepository;
        this.context = context;
        this.copyProvider = mobileOrderCopyProvider;
        this.imageUrl = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getGif(String str, Continuation<? super Unit> continuation) {
        f fVarA = new f.a(this.context).c(str).o(new a(this) { // from class: com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCaseImpl$getGif$$inlined$target$default$1
            public void onError(n error) {
                GetCartUpsellUseCaseImpl.getImageResourceError$default(this.this$0, null, 1, null);
            }

            public void onStart(n placeholder) {
            }

            public void onSuccess(n result) {
                GetCartUpsellUseCaseImpl getCartUpsellUseCaseImpl = this.this$0;
                Resources resources = getCartUpsellUseCaseImpl.context.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                getCartUpsellUseCaseImpl.getGifSuccess(v.a(result, resources));
            }
        }).a();
        s.a aVar = new s.a(this.context);
        h.a aVar2 = new h.a();
        aVar2.g(new ob.f.a(false, 1, (DefaultConstructorMarker) null));
        Object objD = aVar.h(aVar2.p()).d().d(fVarA, continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    private final int getGifLoopCount() {
        int gifLoopCount = this.repository.getGifLoopCount();
        if (gifLoopCount < 0) {
            return -1;
        }
        if (gifLoopCount > 0) {
            return gifLoopCount;
        }
        return 0;
    }

    public static /* synthetic */ void getImageResourceError$default(GetCartUpsellUseCaseImpl getCartUpsellUseCaseImpl, Drawable drawable, int i, Object obj) {
        if ((i & 1) != 0) {
            drawable = null;
        }
        getCartUpsellUseCaseImpl.getImageResourceError(drawable);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase
    @Nullable
    public Object enqueueStaticImageRequest(@NotNull Continuation<? super Unit> continuation) {
        f fVarA = new f.a(this.context).c(this.imageUrl).o(new a(this) { // from class: com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCaseImpl$enqueueStaticImageRequest$$inlined$target$default$1
            public void onError(n error) {
                GetCartUpsellUseCaseImpl.getImageResourceError$default(this.this$0, null, 1, null);
            }

            public void onStart(n placeholder) {
            }

            public void onSuccess(n result) {
                GetCartUpsellUseCaseImpl getCartUpsellUseCaseImpl = this.this$0;
                Resources resources = getCartUpsellUseCaseImpl.context.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                getCartUpsellUseCaseImpl.getStaticImageSuccess(v.a(result, resources));
            }
        }).a();
        s.a aVar = new s.a(this.context);
        h.a aVar2 = new h.a();
        aVar2.g(new c.c((gn0.h) null, (o) null, 3, (DefaultConstructorMarker) null));
        Object objD = aVar.h(aVar2.p()).d().d(fVarA, continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c5, code lost:
    
        if (getGif(r6, r0) == r1) goto L51;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getCartUpsell(@NotNull GetCartUpsellUseCase.Listener listener, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        GetCartUpsellUseCase.Listener listener2;
        GetCartUpsellUseCaseImpl getCartUpsellUseCaseImpl;
        MenuProduct upsellProduct;
        MenuProduct upsellProduct2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object cartUpsell = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                getCartUpsellUseCaseImpl = (GetCartUpsellUseCaseImpl) anonymousClass1.L$1;
                listener2 = (GetCartUpsellUseCase.Listener) anonymousClass1.L$0;
                ResultKt.throwOnFailure(cartUpsell);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(cartUpsell);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(cartUpsell);
        this.listener = listener;
        MobileOrderCartRepository mobileOrderCartRepository = this.repository;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(listener);
        anonymousClass1.L$1 = this;
        anonymousClass1.label = 1;
        cartUpsell = mobileOrderCartRepository.getCartUpsell(anonymousClass1);
        if (cartUpsell != coroutine_suspended) {
            listener2 = listener;
            getCartUpsellUseCaseImpl = this;
        }
        return coroutine_suspended;
        getCartUpsellUseCaseImpl.upsellResponse = (CartUpsellWrapper) cartUpsell;
        CartUpsellWrapper cartUpsellWrapper = this.upsellResponse;
        String upsellImageUrl = (cartUpsellWrapper == null || (upsellProduct2 = cartUpsellWrapper.getUpsellProduct()) == null) ? null : upsellProduct2.getUpsellImageUrl();
        if (upsellImageUrl == null) {
            upsellImageUrl = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        this.imageUrl = upsellImageUrl;
        CartUpsellWrapper cartUpsellWrapper2 = this.upsellResponse;
        if ((cartUpsellWrapper2 != null ? cartUpsellWrapper2.getUpsellError() : null) != null) {
            GetCartUpsellUseCase.Listener listener3 = this.listener;
            if (listener3 != null) {
                CartUpsellWrapper cartUpsellWrapper3 = this.upsellResponse;
                listener3.onUpsellError(cartUpsellWrapper3 != null ? cartUpsellWrapper3.getUpsellError() : null);
            }
        } else {
            CartUpsellWrapper cartUpsellWrapper4 = this.upsellResponse;
            if (cartUpsellWrapper4 != null && (upsellProduct = cartUpsellWrapper4.getUpsellProduct()) != null && upsellProduct.isAvailable()) {
                if (!y.g(this.imageUrl) || getGifLoopCount() == 0) {
                    GetCartUpsellUseCase.Listener listener4 = this.listener;
                    if (listener4 != null) {
                        CartUpsellWrapper cartUpsellWrapper5 = this.upsellResponse;
                        listener4.onUpsellSuccess(cartUpsellWrapper5 != null ? CartUpsellWrapper.toCartUpsellModel$default(cartUpsellWrapper5, this.copyProvider.getCartUpsellTitle(), null, 2, null) : null);
                    }
                } else {
                    String str = this.imageUrl;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(listener2);
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase
    @Nullable
    public MenuProduct getExistingUpsellProduct(@Nullable String productId) {
        return this.repository.getExistingUpsellProduct(productId);
    }

    public final void getGifSuccess(@Nullable Drawable result) {
        ob.h hVar = result instanceof ob.h ? (ob.h) result : null;
        if (hVar == null) {
            return;
        }
        int gifLoopCount = getGifLoopCount();
        if (gifLoopCount != -1) {
            gifLoopCount--;
        }
        hVar.e(gifLoopCount);
        hVar.c(this);
        this.animatedImage = hVar;
        GetCartUpsellUseCase.Listener listener = this.listener;
        if (listener != null) {
            listener.onGifFetchedSuccess();
        }
    }

    public final void getImageResourceError(@Nullable Drawable result) {
        GetCartUpsellUseCase.Listener listener = this.listener;
        if (listener != null) {
            CartUpsellWrapper cartUpsellWrapper = this.upsellResponse;
            listener.onUpsellSuccess(cartUpsellWrapper != null ? CartUpsellWrapper.toCartUpsellModel$default(cartUpsellWrapper, this.copyProvider.getCartUpsellTitle(), null, 2, null) : null);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void getStaticImageSuccess(@Nullable Drawable result) {
        MobileOrderCartUpSellModel cartUpsellModel = null;
        Drawable drawable = null;
        BitmapDrawable bitmapDrawable = result instanceof BitmapDrawable ? (BitmapDrawable) result : null;
        if (bitmapDrawable == null) {
            return;
        }
        this.staticImage = bitmapDrawable;
        GetCartUpsellUseCase.Listener listener = this.listener;
        if (listener != null) {
            CartUpsellWrapper cartUpsellWrapper = this.upsellResponse;
            if (cartUpsellWrapper != null) {
                String cartUpsellTitle = this.copyProvider.getCartUpsellTitle();
                Drawable drawable2 = this.staticImage;
                if (drawable2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("staticImage");
                    drawable2 = null;
                }
                Drawable drawable3 = this.animatedImage;
                if (drawable3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animatedImage");
                } else {
                    drawable = drawable3;
                }
                cartUpsellModel = cartUpsellWrapper.toCartUpsellModel(cartUpsellTitle, new UpsellGif(drawable2, drawable));
            }
            listener.onUpsellSuccess(cartUpsellModel);
        }
    }

    public void onAnimationEnd(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        GetCartUpsellUseCase.Listener listener = this.listener;
        if (listener != null) {
            CartUpsellWrapper cartUpsellWrapper = this.upsellResponse;
            listener.onUpsellGifAnimationEnd(cartUpsellWrapper != null ? CartUpsellWrapper.toCartUpsellModel$default(cartUpsellWrapper, this.copyProvider.getCartUpsellTitle(), null, 2, null) : null);
        }
    }
}
