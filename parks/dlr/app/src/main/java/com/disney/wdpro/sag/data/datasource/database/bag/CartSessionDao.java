package com.disney.wdpro.sag.data.datasource.database.bag;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0002\u0010\rJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0097@¢\u0006\u0002\u0010\bJ2\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0097@¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;", "", "<init>", "()V", "insert", "", "cartSessionRoom", "Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionRoom;", "(Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionRoom;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSavedCartSession", "swidUser", "", "storeId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCartSession", "", "clearAndSaveCartSession", "getSavedCartSessionInTime", "currentTimeInMillis", "allowedTimeWindowInMillis", "(Ljava/lang/String;Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class CartSessionDao {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao$clearAndSaveCartSession$1, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao", f = "CartSessionDao.kt", i = {0, 0, 0, 0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX}, l = {23, 24}, m = "clearAndSaveCartSession$suspendImpl", n = {"$this", "cartSessionRoom", "it", "$i$a$-let-CartSessionDao$clearAndSaveCartSession$2", "$this", "cartSessionRoom", "it", "$i$a$-let-CartSessionDao$clearAndSaveCartSession$2"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CartSessionDao.clearAndSaveCartSession$suspendImpl(CartSessionDao.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao$getSavedCartSessionInTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao", f = "CartSessionDao.kt", i = {0, 0, 0, 0, 0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX}, l = {35, 39}, m = "getSavedCartSessionInTime$suspendImpl", n = {"$this", "swidUser", "storeId", "currentTimeInMillis", "allowedTimeWindowInMillis", "$this", "swidUser", "storeId", "savedCart", "it", "currentTimeInMillis", "allowedTimeWindowInMillis", "$i$a$-let-CartSessionDao$getSavedCartSessionInTime$2", "diffTimeInSeconds"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "I$0", "J$2"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00591 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00591(Continuation<? super C00591> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CartSessionDao.getSavedCartSessionInTime$suspendImpl(CartSessionDao.this, null, null, 0L, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0094, code lost:
    
        if (r8 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object clearAndSaveCartSession$suspendImpl(CartSessionDao cartSessionDao, CartSessionRoom cartSessionRoom, Continuation<? super Long> continuation) {
        AnonymousClass1 anonymousClass1;
        int i;
        CartSessionRoom cartSessionRoom2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = cartSessionDao.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = cartSessionDao.new AnonymousClass1(continuation);
        }
        Object objInsert = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objInsert);
            if (cartSessionRoom == null) {
                return null;
            }
            String swidUser = cartSessionRoom.getSwidUser();
            String storeId = cartSessionRoom.getStoreId();
            anonymousClass1.L$0 = cartSessionDao;
            anonymousClass1.L$1 = cartSessionRoom;
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(cartSessionRoom);
            i = 0;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            if (cartSessionDao.deleteCartSession(swidUser, storeId, anonymousClass1) != coroutine_suspended) {
                cartSessionRoom2 = cartSessionRoom;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            int i4 = anonymousClass1.I$0;
            CartSessionRoom cartSessionRoom3 = (CartSessionRoom) anonymousClass1.L$2;
            CartSessionRoom cartSessionRoom4 = (CartSessionRoom) anonymousClass1.L$1;
            CartSessionDao cartSessionDao2 = (CartSessionDao) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInsert);
            i = i4;
            cartSessionRoom2 = cartSessionRoom3;
            cartSessionRoom = cartSessionRoom4;
            cartSessionDao = cartSessionDao2;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInsert);
        }
        return Boxing.boxLong(((Number) objInsert).longValue());
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(cartSessionDao);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cartSessionRoom);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(cartSessionRoom2);
        anonymousClass1.I$0 = i;
        anonymousClass1.label = 2;
        objInsert = cartSessionDao.insert(cartSessionRoom, anonymousClass1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object getSavedCartSessionInTime$suspendImpl(CartSessionDao cartSessionDao, String str, String str2, long j, long j2, Continuation<? super CartSessionRoom> continuation) {
        C00591 c00591;
        if (continuation instanceof C00591) {
            c00591 = (C00591) continuation;
            int i = c00591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00591.label = i - Integer.MIN_VALUE;
            } else {
                c00591 = cartSessionDao.new C00591(continuation);
            }
        } else {
            c00591 = cartSessionDao.new C00591(continuation);
        }
        Object savedCartSession = c00591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00591.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(savedCartSession);
            c00591.L$0 = cartSessionDao;
            c00591.L$1 = str;
            c00591.L$2 = str2;
            c00591.J$0 = j;
            c00591.J$1 = j2;
            c00591.label = 1;
            savedCartSession = cartSessionDao.getSavedCartSession(str, str2, c00591);
            if (savedCartSession != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            j2 = c00591.J$1;
            j = c00591.J$0;
            str2 = (String) c00591.L$2;
            str = (String) c00591.L$1;
            cartSessionDao = (CartSessionDao) c00591.L$0;
            ResultKt.throwOnFailure(savedCartSession);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(savedCartSession);
        }
        return null;
        CartSessionRoom cartSessionRoom = (CartSessionRoom) savedCartSession;
        if (cartSessionRoom == null) {
            return null;
        }
        long savedDate = j - cartSessionRoom.getSavedDate();
        if (savedDate <= j2) {
            return cartSessionRoom;
        }
        c00591.L$0 = SpillingKt.nullOutSpilledVariable(cartSessionDao);
        c00591.L$1 = SpillingKt.nullOutSpilledVariable(str);
        c00591.L$2 = SpillingKt.nullOutSpilledVariable(str2);
        c00591.L$3 = SpillingKt.nullOutSpilledVariable(cartSessionRoom);
        c00591.L$4 = SpillingKt.nullOutSpilledVariable(cartSessionRoom);
        c00591.J$0 = j;
        c00591.J$1 = j2;
        c00591.I$0 = 0;
        c00591.J$2 = savedDate;
        c00591.label = 2;
        if (cartSessionDao.deleteCartSession(str, str2, c00591) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return null;
    }

    @Nullable
    public Object clearAndSaveCartSession(@Nullable CartSessionRoom cartSessionRoom, @NotNull Continuation<? super Long> continuation) {
        return clearAndSaveCartSession$suspendImpl(this, cartSessionRoom, continuation);
    }

    @Nullable
    public abstract Object deleteCartSession(@NotNull String str, @Nullable String str2, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object getSavedCartSession(@NotNull String str, @Nullable String str2, @NotNull Continuation<? super CartSessionRoom> continuation);

    @Nullable
    public Object getSavedCartSessionInTime(@NotNull String str, @Nullable String str2, long j, long j2, @NotNull Continuation<? super CartSessionRoom> continuation) {
        return getSavedCartSessionInTime$suspendImpl(this, str, str2, j, j2, continuation);
    }

    @Nullable
    public abstract Object insert(@NotNull CartSessionRoom cartSessionRoom, @NotNull Continuation<? super Long> continuation);
}
