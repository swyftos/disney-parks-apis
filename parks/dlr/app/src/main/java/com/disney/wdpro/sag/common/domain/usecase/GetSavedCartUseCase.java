package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.common.domain.usecase.model.GetSavedCartUseCaseModel;
import com.disney.wdpro.sag.common.domain.usecase.model.RestoredCartCopyModel;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\tH\u0086B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/common/domain/usecase/GetSavedCartUseCase;", "", "shoppingBagRepository", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "copyProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "<init>", "(Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "invoke", "Lcom/disney/wdpro/sag/common/domain/usecase/model/GetSavedCartUseCaseModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class GetSavedCartUseCase {
    public static final int $stable = 0;

    @NotNull
    private static final String TAG = "GetSavedCartUseCase";

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final ShoppingBagRepository shoppingBagRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.domain.usecase.GetSavedCartUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.common.domain.usecase.GetSavedCartUseCase", f = "GetSavedCartUseCase.kt", i = {}, l = {22}, m = "invoke", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetSavedCartUseCase.this.invoke(this);
        }
    }

    @Inject
    public GetSavedCartUseCase(@NotNull ShoppingBagRepository shoppingBagRepository, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(shoppingBagRepository, "shoppingBagRepository");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        this.shoppingBagRepository = shoppingBagRepository;
        this.copyProvider = scanAndGoCopyProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super GetSavedCartUseCaseModel> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object savedCart = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(savedCart);
                ShoppingBagRepository shoppingBagRepository = this.shoppingBagRepository;
                anonymousClass1.label = 1;
                savedCart = shoppingBagRepository.getSavedCart(anonymousClass1);
                if (savedCart == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(savedCart);
            }
            CartSession cartSession = (CartSession) savedCart;
            if (cartSession == null) {
                return null;
            }
            return new GetSavedCartUseCaseModel(cartSession, new RestoredCartCopyModel(this.copyProvider.getStoreListUpLiftSavedItemsDialogTitle(), this.copyProvider.getStoreListUpLiftSavedItemsDialogMessage(), this.copyProvider.getStoreListUpLiftSavedItemsDialogYesCTA(), this.copyProvider.getStoreListUpLiftSavedItemsDialogNoCTA()));
        } catch (Exception unused) {
            return null;
        }
    }
}
