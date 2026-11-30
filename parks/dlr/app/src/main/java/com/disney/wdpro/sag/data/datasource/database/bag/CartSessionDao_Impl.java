package com.disney.wdpro.sag.data.datasource.database.bag;

import androidx.room.f0;
import androidx.room.j;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.data.datasource.database.bag.converter.SignedCartTypeConverter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import m9.n;
import m9.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q9.d;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\nJ4\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao_Impl;", "Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionRoom;", "cartSessionRoom", "", "insert", "(Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionRoom;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAndSaveCartSession", "", "swidUser", "storeId", "currentTimeInMillis", "allowedTimeWindowInMillis", "getSavedCartSessionInTime", "(Ljava/lang/String;Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSavedCartSession", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deleteCartSession", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfCartSessionRoom", "Landroidx/room/j;", "Lcom/disney/wdpro/sag/data/datasource/database/bag/converter/SignedCartTypeConverter;", "__signedCartTypeConverter", "Lcom/disney/wdpro/sag/data/datasource/database/bag/converter/SignedCartTypeConverter;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCartSessionDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CartSessionDao_Impl.kt\ncom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao_Impl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
public final class CartSessionDao_Impl extends CartSessionDao {

    @NotNull
    private final f0 __db;

    @NotNull
    private final j<CartSessionRoom> __insertAdapterOfCartSessionRoom;

    @NotNull
    private final SignedCartTypeConverter __signedCartTypeConverter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao_Impl$clearAndSaveCartSession$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao_Impl$clearAndSaveCartSession$2", f = "CartSessionDao_Impl.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
        final /* synthetic */ CartSessionRoom $cartSessionRoom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CartSessionRoom cartSessionRoom, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$cartSessionRoom = cartSessionRoom;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CartSessionDao_Impl.this.new AnonymousClass2(this.$cartSessionRoom, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CartSessionDao_Impl cartSessionDao_Impl = CartSessionDao_Impl.this;
            CartSessionRoom cartSessionRoom = this.$cartSessionRoom;
            this.label = 1;
            Object objClearAndSaveCartSession = CartSessionDao_Impl.super.clearAndSaveCartSession(cartSessionRoom, this);
            return objClearAndSaveCartSession == coroutine_suspended ? coroutine_suspended : objClearAndSaveCartSession;
        }

        public final Object invoke(Continuation<? super Long> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao_Impl$getSavedCartSessionInTime$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionRoom;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao_Impl$getSavedCartSessionInTime$2", f = "CartSessionDao_Impl.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00602 extends SuspendLambda implements Function1<Continuation<? super CartSessionRoom>, Object> {
        final /* synthetic */ long $allowedTimeWindowInMillis;
        final /* synthetic */ long $currentTimeInMillis;
        final /* synthetic */ String $storeId;
        final /* synthetic */ String $swidUser;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00602(String str, String str2, long j, long j2, Continuation<? super C00602> continuation) {
            super(1, continuation);
            this.$swidUser = str;
            this.$storeId = str2;
            this.$currentTimeInMillis = j;
            this.$allowedTimeWindowInMillis = j2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CartSessionDao_Impl.this.new C00602(this.$swidUser, this.$storeId, this.$currentTimeInMillis, this.$allowedTimeWindowInMillis, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CartSessionDao_Impl cartSessionDao_Impl = CartSessionDao_Impl.this;
            String str = this.$swidUser;
            String str2 = this.$storeId;
            long j = this.$currentTimeInMillis;
            long j2 = this.$allowedTimeWindowInMillis;
            this.label = 1;
            Object savedCartSessionInTime = CartSessionDao_Impl.super.getSavedCartSessionInTime(str, str2, j, j2, this);
            return savedCartSessionInTime == coroutine_suspended ? coroutine_suspended : savedCartSessionInTime;
        }

        public final Object invoke(Continuation<? super CartSessionRoom> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CartSessionDao_Impl(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__signedCartTypeConverter = new SignedCartTypeConverter();
        this.__db = f0Var;
        this.__insertAdapterOfCartSessionRoom = new j<CartSessionRoom>() { // from class: com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao_Impl.1
            protected String createQuery() {
                return "INSERT OR ABORT INTO `cart_table` (`id`,`storeId`,`swidUser`,`signedCart`,`isDisneyVisaCardDiscountApplied`,`isDisneyVisaCardAffiliation`,`savedDate`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(d statement, CartSessionRoom entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.f(1, entity.getId());
                String storeId = entity.getStoreId();
                if (storeId == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, storeId);
                }
                statement.U0(3, entity.getSwidUser());
                statement.U0(4, CartSessionDao_Impl.this.__signedCartTypeConverter.fromSignedCartToString(entity.getSignedCart()));
                Boolean boolIsDisneyVisaCardDiscountApplied = entity.isDisneyVisaCardDiscountApplied();
                Integer numValueOf = boolIsDisneyVisaCardDiscountApplied != null ? Integer.valueOf(boolIsDisneyVisaCardDiscountApplied.booleanValue() ? 1 : 0) : null;
                if (numValueOf == null) {
                    statement.h(5);
                } else {
                    statement.f(5, numValueOf.intValue());
                }
                Boolean boolIsDisneyVisaCardAffiliation = entity.isDisneyVisaCardAffiliation();
                Integer numValueOf2 = boolIsDisneyVisaCardAffiliation != null ? Integer.valueOf(boolIsDisneyVisaCardAffiliation.booleanValue() ? 1 : 0) : null;
                if (numValueOf2 == null) {
                    statement.h(6);
                } else {
                    statement.f(6, numValueOf2.intValue());
                }
                statement.f(7, entity.getSavedDate());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteCartSession$lambda$0(String str, String str2, String str3, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        d dVarD0 = bVar.D0(str);
        try {
            dVarD0.U0(1, str2);
            if (str3 == null) {
                dVarD0.h(2);
            } else {
                dVarD0.U0(2, str3);
            }
            dVarD0.B0();
            return n.b(bVar);
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CartSessionRoom getSavedCartSession$lambda$0(String str, String str2, String str3, CartSessionDao_Impl cartSessionDao_Impl, q9.b bVar) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        d dVarD0 = bVar.D0(str);
        boolean z = true;
        try {
            dVarD0.U0(1, str2);
            if (str3 == null) {
                dVarD0.h(2);
            } else {
                dVarD0.U0(2, str3);
            }
            int iD = o.d(dVarD0, "id");
            int iD2 = o.d(dVarD0, "storeId");
            int iD3 = o.d(dVarD0, "swidUser");
            int iD4 = o.d(dVarD0, "signedCart");
            int iD5 = o.d(dVarD0, "isDisneyVisaCardDiscountApplied");
            int iD6 = o.d(dVarD0, "isDisneyVisaCardAffiliation");
            int iD7 = o.d(dVarD0, "savedDate");
            CartSessionRoom cartSessionRoom = null;
            Boolean boolValueOf2 = null;
            if (dVarD0.B0()) {
                int i = (int) dVarD0.getLong(iD);
                String strR1 = dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2);
                String strR2 = dVarD0.R1(iD3);
                SignedCart signedCartFromString = cartSessionDao_Impl.__signedCartTypeConverter.toSignedCartFromString(dVarD0.R1(iD4));
                Integer numValueOf = dVarD0.isNull(iD5) ? null : Integer.valueOf((int) dVarD0.getLong(iD5));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                } else {
                    boolValueOf = null;
                }
                Integer numValueOf2 = dVarD0.isNull(iD6) ? null : Integer.valueOf((int) dVarD0.getLong(iD6));
                if (numValueOf2 != null) {
                    if (numValueOf2.intValue() == 0) {
                        z = false;
                    }
                    boolValueOf2 = Boolean.valueOf(z);
                }
                cartSessionRoom = new CartSessionRoom(i, strR1, strR2, signedCartFromString, boolValueOf, boolValueOf2, dVarD0.getLong(iD7));
            }
            return cartSessionRoom;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(CartSessionDao_Impl cartSessionDao_Impl, CartSessionRoom cartSessionRoom, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return cartSessionDao_Impl.__insertAdapterOfCartSessionRoom.insertAndReturnId(bVar, cartSessionRoom);
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao
    @Nullable
    public Object clearAndSaveCartSession(@Nullable CartSessionRoom cartSessionRoom, @NotNull Continuation<? super Long> continuation) {
        return m9.c.f(this.__db, new AnonymousClass2(cartSessionRoom, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao
    @Nullable
    public Object deleteCartSession(@NotNull final String str, @Nullable final String str2, @NotNull Continuation<? super Integer> continuation) {
        final String str3 = "DELETE FROM cart_table WHERE swidUser= ? AND storeId= ?";
        return m9.c.g(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.sag.data.datasource.database.bag.b
            public final Object invoke(Object obj) {
                return Integer.valueOf(CartSessionDao_Impl.deleteCartSession$lambda$0(str3, str, str2, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao
    @Nullable
    public Object getSavedCartSession(@NotNull final String str, @Nullable final String str2, @NotNull Continuation<? super CartSessionRoom> continuation) {
        final String str3 = "SELECT * FROM cart_table WHERE swidUser= ? AND storeId= ? ORDER BY savedDate DESC LIMIT 1";
        return m9.c.g(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.sag.data.datasource.database.bag.a
            public final Object invoke(Object obj) {
                return CartSessionDao_Impl.getSavedCartSession$lambda$0(str3, str, str2, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao
    @Nullable
    public Object getSavedCartSessionInTime(@NotNull String str, @Nullable String str2, long j, long j2, @NotNull Continuation<? super CartSessionRoom> continuation) {
        return m9.c.f(this.__db, new C00602(str, str2, j, j2, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao
    @Nullable
    public Object insert(@NotNull final CartSessionRoom cartSessionRoom, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.sag.data.datasource.database.bag.c
            public final Object invoke(Object obj) {
                return Long.valueOf(CartSessionDao_Impl.insert$lambda$0(this.a, cartSessionRoom, (q9.b) obj));
            }
        }, continuation);
    }
}
