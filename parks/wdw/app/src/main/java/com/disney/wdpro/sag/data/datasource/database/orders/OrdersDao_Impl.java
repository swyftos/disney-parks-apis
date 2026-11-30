package com.disney.wdpro.sag.data.datasource.database.orders;

import androidx.room.f0;
import androidx.room.j;
import com.disney.wdpro.sag.data.datasource.database.orders.converter.OrderDiscountsTypeConverter;
import com.disney.wdpro.sag.data.datasource.database.orders.converter.OrderFeeTypeConverter;
import com.disney.wdpro.sag.data.datasource.database.orders.converter.OrderItemsTypeConverter;
import com.disney.wdpro.sag.data.datasource.database.orders.converter.OrderPaymentMethodTypeConverter;
import com.disney.wdpro.sag.data.datasource.database.orders.converter.OrderStoreTypeConverter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import m9.n;
import m9.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao_Impl;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", ScanAndGoApiPathConstants.PATH_ORDER, "", "insert", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "swidUser", "", "getAllUserOrders", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orderId", "getOrderById", "", "deleteAll", "()I", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfOrder", "Landroidx/room/j;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderItemsTypeConverter;", "__orderItemsTypeConverter", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderItemsTypeConverter;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderPaymentMethodTypeConverter;", "__orderPaymentMethodTypeConverter", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderPaymentMethodTypeConverter;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderStoreTypeConverter;", "__orderStoreTypeConverter", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderStoreTypeConverter;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderDiscountsTypeConverter;", "__orderDiscountsTypeConverter", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderDiscountsTypeConverter;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderFeeTypeConverter;", "__orderFeeTypeConverter", "Lcom/disney/wdpro/sag/data/datasource/database/orders/converter/OrderFeeTypeConverter;", "Companion", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrdersDao_Impl implements OrdersDao {

    @NotNull
    private final f0 __db;

    @NotNull
    private final j<Order> __insertAdapterOfOrder;

    @NotNull
    private final OrderDiscountsTypeConverter __orderDiscountsTypeConverter;

    @NotNull
    private final OrderFeeTypeConverter __orderFeeTypeConverter;

    @NotNull
    private final OrderItemsTypeConverter __orderItemsTypeConverter;

    @NotNull
    private final OrderPaymentMethodTypeConverter __orderPaymentMethodTypeConverter;

    @NotNull
    private final OrderStoreTypeConverter __orderStoreTypeConverter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public OrdersDao_Impl(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__orderItemsTypeConverter = new OrderItemsTypeConverter();
        this.__orderPaymentMethodTypeConverter = new OrderPaymentMethodTypeConverter();
        this.__orderStoreTypeConverter = new OrderStoreTypeConverter();
        this.__orderDiscountsTypeConverter = new OrderDiscountsTypeConverter();
        this.__orderFeeTypeConverter = new OrderFeeTypeConverter();
        this.__db = f0Var;
        this.__insertAdapterOfOrder = new j<Order>() { // from class: com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao_Impl.1
            protected String createQuery() {
                return "INSERT OR ABORT INTO `order_table` (`orderId`,`total`,`subTotal`,`taxes`,`purchase_date`,`items`,`totalDiscount`,`originalPrice`,`paymentMethods`,`confirmationId`,`orderStore`,`swidUser`,`discounts`,`fees`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, Order entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.R0(1, entity.getOrderId());
                statement.i(2, entity.getTotal());
                statement.i(3, entity.getSubTotal());
                statement.i(4, entity.getTaxes());
                statement.f(5, entity.getPurchaseDate());
                statement.R0(6, OrdersDao_Impl.this.__orderItemsTypeConverter.fromOrderItemListToString(entity.getItems()));
                statement.i(7, entity.getTotalDiscount());
                statement.i(8, entity.getOriginalPrice());
                statement.R0(9, OrdersDao_Impl.this.__orderPaymentMethodTypeConverter.fromOrderPaymentMethodListToString(entity.getPaymentMethods()));
                statement.R0(10, entity.getConfirmationId());
                statement.R0(11, OrdersDao_Impl.this.__orderStoreTypeConverter.fromOrderStoreToString(entity.getOrderStore()));
                statement.R0(12, entity.getSwidUser());
                List<OrderDiscount> discounts = entity.getDiscounts();
                String strFromOrderDiscountListToString = discounts == null ? null : OrdersDao_Impl.this.__orderDiscountsTypeConverter.fromOrderDiscountListToString(discounts);
                if (strFromOrderDiscountListToString == null) {
                    statement.h(13);
                } else {
                    statement.R0(13, strFromOrderDiscountListToString);
                }
                List<OrderFee> fees = entity.getFees();
                String strFromOrderFeeList = fees != null ? OrdersDao_Impl.this.__orderFeeTypeConverter.fromOrderFeeList(fees) : null;
                if (strFromOrderFeeList == null) {
                    statement.h(14);
                } else {
                    statement.R0(14, strFromOrderFeeList);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteAll$lambda$0(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.A0();
            return n.b(bVar);
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAllUserOrders$lambda$0(String str, String str2, OrdersDao_Impl ordersDao_Impl, q9.b bVar) throws Throwable {
        q9.d dVar;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, str2);
            int iD = o.d(dVarC0, "orderId");
            int iD2 = o.d(dVarC0, "total");
            int iD3 = o.d(dVarC0, "subTotal");
            int iD4 = o.d(dVarC0, "taxes");
            int iD5 = o.d(dVarC0, "purchase_date");
            int iD6 = o.d(dVarC0, "items");
            int iD7 = o.d(dVarC0, "totalDiscount");
            int iD8 = o.d(dVarC0, "originalPrice");
            int iD9 = o.d(dVarC0, "paymentMethods");
            int iD10 = o.d(dVarC0, "confirmationId");
            int iD11 = o.d(dVarC0, "orderStore");
            int iD12 = o.d(dVarC0, "swidUser");
            int iD13 = o.d(dVarC0, "discounts");
            int iD14 = o.d(dVarC0, "fees");
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(iD);
                int i = iD13;
                ArrayList arrayList2 = arrayList;
                float f = (float) dVarC0.getDouble(iD2);
                int i2 = iD;
                int i3 = iD2;
                float f2 = (float) dVarC0.getDouble(iD3);
                float f3 = (float) dVarC0.getDouble(iD4);
                long j = dVarC0.getLong(iD5);
                List<OrderItem> orderItemListFromString = ordersDao_Impl.__orderItemsTypeConverter.toOrderItemListFromString(dVarC0.L1(iD6));
                float f4 = (float) dVarC0.getDouble(iD7);
                float f5 = (float) dVarC0.getDouble(iD8);
                List<OrderPaymentMethod> orderPaymentMethodListFromString = ordersDao_Impl.__orderPaymentMethodTypeConverter.toOrderPaymentMethodListFromString(dVarC0.L1(iD9));
                String strL2 = dVarC0.L1(iD10);
                OrderStore orderStoreFromString = ordersDao_Impl.__orderStoreTypeConverter.toOrderStoreFromString(dVarC0.L1(iD11));
                String strL3 = dVarC0.L1(iD12);
                String strL4 = dVarC0.isNull(i) ? null : dVarC0.L1(i);
                int i4 = iD14;
                dVar = dVarC0;
                try {
                    arrayList2.add(new Order(strL1, f, f2, f3, j, orderItemListFromString, f4, f5, orderPaymentMethodListFromString, strL2, orderStoreFromString, strL3, strL4 == null ? null : ordersDao_Impl.__orderDiscountsTypeConverter.toOrderDiscountListFromString(strL4), ordersDao_Impl.__orderFeeTypeConverter.toOrderFeeList(dVarC0.isNull(i4) ? null : dVarC0.L1(i4))));
                    dVarC0 = dVar;
                    iD13 = i;
                    iD14 = i4;
                    iD = i2;
                    arrayList = arrayList2;
                    iD2 = i3;
                } catch (Throwable th) {
                    th = th;
                    dVar.close();
                    throw th;
                }
            }
            ArrayList arrayList3 = arrayList;
            dVarC0.close();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            dVar = dVarC0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Order getOrderById$lambda$0(String str, String str2, OrdersDao_Impl ordersDao_Impl, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, str2);
            int iD = o.d(dVarC0, "orderId");
            int iD2 = o.d(dVarC0, "total");
            int iD3 = o.d(dVarC0, "subTotal");
            int iD4 = o.d(dVarC0, "taxes");
            int iD5 = o.d(dVarC0, "purchase_date");
            int iD6 = o.d(dVarC0, "items");
            int iD7 = o.d(dVarC0, "totalDiscount");
            int iD8 = o.d(dVarC0, "originalPrice");
            int iD9 = o.d(dVarC0, "paymentMethods");
            int iD10 = o.d(dVarC0, "confirmationId");
            int iD11 = o.d(dVarC0, "orderStore");
            int iD12 = o.d(dVarC0, "swidUser");
            int iD13 = o.d(dVarC0, "discounts");
            int iD14 = o.d(dVarC0, "fees");
            if (!dVarC0.A0()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.disney.wdpro.sag.`data`.datasource.database.orders.Order'.");
            }
            String strL1 = dVarC0.L1(iD);
            float f = (float) dVarC0.getDouble(iD2);
            float f2 = (float) dVarC0.getDouble(iD3);
            float f3 = (float) dVarC0.getDouble(iD4);
            long j = dVarC0.getLong(iD5);
            List<OrderItem> orderItemListFromString = ordersDao_Impl.__orderItemsTypeConverter.toOrderItemListFromString(dVarC0.L1(iD6));
            float f4 = (float) dVarC0.getDouble(iD7);
            float f5 = (float) dVarC0.getDouble(iD8);
            List<OrderPaymentMethod> orderPaymentMethodListFromString = ordersDao_Impl.__orderPaymentMethodTypeConverter.toOrderPaymentMethodListFromString(dVarC0.L1(iD9));
            String strL2 = dVarC0.L1(iD10);
            OrderStore orderStoreFromString = ordersDao_Impl.__orderStoreTypeConverter.toOrderStoreFromString(dVarC0.L1(iD11));
            String strL3 = dVarC0.L1(iD12);
            String strL4 = null;
            String strL5 = dVarC0.isNull(iD13) ? null : dVarC0.L1(iD13);
            List<OrderDiscount> orderDiscountListFromString = strL5 == null ? null : ordersDao_Impl.__orderDiscountsTypeConverter.toOrderDiscountListFromString(strL5);
            if (!dVarC0.isNull(iD14)) {
                strL4 = dVarC0.L1(iD14);
            }
            Order order = new Order(strL1, f, f2, f3, j, orderItemListFromString, f4, f5, orderPaymentMethodListFromString, strL2, orderStoreFromString, strL3, orderDiscountListFromString, ordersDao_Impl.__orderFeeTypeConverter.toOrderFeeList(strL4));
            dVarC0.close();
            return order;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(OrdersDao_Impl ordersDao_Impl, Order order, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return ordersDao_Impl.__insertAdapterOfOrder.insertAndReturnId(bVar, order);
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao
    public int deleteAll() {
        final String str = "DELETE FROM order_table";
        return ((Number) m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.sag.data.datasource.database.orders.a
            public final Object invoke(Object obj) {
                return Integer.valueOf(OrdersDao_Impl.deleteAll$lambda$0(str, (q9.b) obj));
            }
        })).intValue();
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao
    @Nullable
    public Object getAllUserOrders(@NotNull final String str, @NotNull Continuation<? super List<Order>> continuation) {
        final String str2 = "SELECT * FROM order_table WHERE swidUser= ?";
        return m9.c.h(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.sag.data.datasource.database.orders.c
            public final Object invoke(Object obj) {
                return OrdersDao_Impl.getAllUserOrders$lambda$0(str2, str, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao
    @Nullable
    public Object getOrderById(@NotNull final String str, @NotNull Continuation<? super Order> continuation) {
        final String str2 = "SELECT * FROM order_table WHERE orderId= ?";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.sag.data.datasource.database.orders.b
            public final Object invoke(Object obj) {
                return OrdersDao_Impl.getOrderById$lambda$0(str2, str, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao
    @Nullable
    public Object insert(@NotNull final Order order, @NotNull Continuation<? super Long> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.sag.data.datasource.database.orders.d
            public final Object invoke(Object obj) {
                return Long.valueOf(OrdersDao_Impl.insert$lambda$0(this.a, order, (q9.b) obj));
            }
        }, continuation);
    }
}
