package com.disney.commerce.hkdlcommercelib.repos.database;

import androidx.room.f0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntityWithItemOptionEntity;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001RB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t0\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010 J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\"H\u0016¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\"2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010&J%\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\"2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001dH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001dH\u0016¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020/0\"2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b0\u0010&J%\u00101\u001a\b\u0012\u0004\u0012\u00020/0\"2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001dH\u0016¢\u0006\u0004\b1\u0010)J#\u00103\u001a\b\u0012\u0004\u0012\u00020/0\"2\f\u00102\u001a\b\u0012\u0004\u0012\u00020*0\"H\u0016¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\b\u0012\u0004\u0012\u00020/0\"H\u0016¢\u0006\u0004\b5\u0010$J\u001d\u00107\u001a\u00020\f2\f\u00106\u001a\b\u0012\u0004\u0012\u00020*0\"H\u0016¢\u0006\u0004\b7\u00108J%\u0010;\u001a\u00020\f2\f\u00109\u001a\b\u0012\u0004\u0012\u00020*0\"2\u0006\u0010:\u001a\u00020\u001dH\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b=\u0010 J\u001d\u0010>\u001a\u00020\f2\f\u00109\u001a\b\u0012\u0004\u0012\u00020*0\"H\u0016¢\u0006\u0004\b>\u00108J\u0017\u0010?\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b?\u0010 J\u000f\u0010@\u001a\u00020\fH\u0016¢\u0006\u0004\b@\u0010AJ\u001d\u0010C\u001a\u00020\f2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130\"H\u0016¢\u0006\u0004\bC\u00108J\u001d\u0010D\u001a\u00020\f2\f\u00109\u001a\b\u0012\u0004\u0012\u00020*0\"H\u0016¢\u0006\u0004\bD\u00108J\u0017\u0010E\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bE\u0010 J\u0017\u0010F\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bF\u0010 J\u0017\u0010G\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bG\u0010 J\u0017\u0010H\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bH\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00110J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00160J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\n0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010L¨\u0006S"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/BasketDao_Impl;", "Lcom/disney/commerce/hkdlcommercelib/repos/database/BasketDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lj9/b;", "_connection", "Landroidx/collection/b0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionEntity;", "_map", C4Constants.LogDomain.DEFAULT, "__fetchRelationshipitemOptionEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionEntity", "(Lj9/b;Landroidx/collection/b0;)V", "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntityWithItemOptionEntity;", "__fetchRelationshipitemOptionGroupEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionGroupEntityWithItemOptionEntity", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;", "basketItemEntity", C4Constants.LogDomain.DEFAULT, "insertBasketItemEntity", "(Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;)J", "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;", "itemOptionGroupEntity", "insertItemOptionGroupEntity", "(Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;)J", "itemOptionEntity", "insertItemOptionEntity", "(Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionEntity;)J", C4Constants.LogDomain.DEFAULT, "listingsId", "resetBasketItems", "(Ljava/lang/String;)V", "updateBasketItemsIfCalculateSuccess", C4Constants.LogDomain.DEFAULT, "allBasketList", "()Ljava/util/List;", "basketList", "(Ljava/lang/String;)Ljava/util/List;", "productId", "product", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", C4Constants.LogDomain.DEFAULT, "count", "(Ljava/lang/String;)I", "productCount", "(Ljava/lang/String;Ljava/lang/String;)I", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "getBasketItemsWithOptions", "getBasketItemWithOptions", "basketEntityIds", "getBasketItemWithOptionsByIds", "(Ljava/util/List;)Ljava/util/List;", "getNotReadyBasketItemsWithOptions", "entityIds", "updateUnavailableEntities", "(Ljava/util/List;)V", "basketItemEntityIds", "referenceId", "updateReferenceIdByEntityIds", "(Ljava/util/List;Ljava/lang/String;)V", "removeUnavailableItems", "removeItems", "removeAll", "removeAllBasket", "()V", "itemOptionGroupEntityIds", "removeItemOptionGroupEntityByIds", "markBasketItemsAsDeleted", "resetNotReadyBasketItems", "resetMarkAsDeletedBasketItems", "setBasketItemsReady", "removeMarkAsDeletedBasketItems", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfBasketItemEntity", "Landroidx/room/j;", "Lcom/disney/commerce/hkdlcommercelib/repos/database/CommerceRoomConverter;", "__commerceRoomConverter", "Lcom/disney/commerce/hkdlcommercelib/repos/database/CommerceRoomConverter;", "__insertAdapterOfItemOptionGroupEntity", "__insertAdapterOfItemOptionEntity", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BasketDao_Impl implements BasketDao {
    private final CommerceRoomConverter __commerceRoomConverter;
    private final f0 __db;
    private final androidx.room.j<BasketItemEntity> __insertAdapterOfBasketItemEntity;
    private final androidx.room.j<ItemOptionEntity> __insertAdapterOfItemOptionEntity;
    private final androidx.room.j<ItemOptionGroupEntity> __insertAdapterOfItemOptionGroupEntity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/BasketDao_Impl$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getRequiredConverters", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public BasketDao_Impl(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__commerceRoomConverter = new CommerceRoomConverter();
        this.__db = f0Var;
        this.__insertAdapterOfBasketItemEntity = new androidx.room.j<BasketItemEntity>() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.BasketDao_Impl.1
            protected String createQuery() {
                return "INSERT OR ABORT INTO `BasketItemEntity` (`id`,`productId`,`quantity`,`poi`,`eventID`,`showtime`,`showtimeTo`,`isAvailable`,`listingsId`,`isMarkAsDeleted`,`isReady`,`referenceId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(j9.d statement, BasketItemEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.d(1, entity.getId());
                statement.S0(2, entity.getProductId());
                statement.d(3, entity.getQuantity());
                statement.S0(4, entity.getPoi());
                statement.d(5, entity.getEventID());
                Long lFromDate = BasketDao_Impl.this.__commerceRoomConverter.fromDate(entity.getShowtime());
                if (lFromDate == null) {
                    statement.p(6);
                } else {
                    statement.d(6, lFromDate.longValue());
                }
                Long lFromDate2 = BasketDao_Impl.this.__commerceRoomConverter.fromDate(entity.getShowtimeTo());
                if (lFromDate2 == null) {
                    statement.p(7);
                } else {
                    statement.d(7, lFromDate2.longValue());
                }
                statement.d(8, entity.isAvailable() ? 1L : 0L);
                statement.S0(9, entity.getListingsId());
                statement.d(10, entity.isMarkAsDeleted() ? 1L : 0L);
                statement.d(11, entity.isReady() ? 1L : 0L);
                String referenceId = entity.getReferenceId();
                if (referenceId == null) {
                    statement.p(12);
                } else {
                    statement.S0(12, referenceId);
                }
            }
        };
        this.__insertAdapterOfItemOptionGroupEntity = new androidx.room.j<ItemOptionGroupEntity>() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.BasketDao_Impl.2
            protected String createQuery() {
                return "INSERT OR ABORT INTO `item_option_group_entity` (`item_option_group_entity_id`,`basket_item_entity_id`,`parent_item_id`,`parent_item_option_group_id`,`parent_item_option_entity_id`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(j9.d statement, ItemOptionGroupEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.d(1, entity.getItemOptionGroupEntityId());
                statement.d(2, entity.getBasketItemEntityId());
                statement.S0(3, entity.getParentItemId());
                statement.S0(4, entity.getParentItemOptionGroupId());
                Long parentItemOptionEntityId = entity.getParentItemOptionEntityId();
                if (parentItemOptionEntityId == null) {
                    statement.p(5);
                } else {
                    statement.d(5, parentItemOptionEntityId.longValue());
                }
            }
        };
        this.__insertAdapterOfItemOptionEntity = new androidx.room.j<ItemOptionEntity>() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.BasketDao_Impl.3
            protected String createQuery() {
                return "INSERT OR ABORT INTO `item_option_entity` (`item_option_entity_id`,`item_option_group_entity_id`,`item_option_id`) VALUES (nullif(?, 0),?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(j9.d statement, ItemOptionEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.d(1, entity.getItemOptionEntityId());
                statement.d(2, entity.getItemOptionGroupEntityId());
                statement.S0(3, entity.getItemOptionId());
            }
        };
    }

    private final void __fetchRelationshipitemOptionEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionEntity(final j9.b _connection, androidx.collection.b0<List<ItemOptionEntity>> _map) {
        if (_map.g()) {
            return;
        }
        if (_map.n() > 999) {
            f9.k.c(_map, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.w
                public final Object invoke(Object obj) {
                    return BasketDao_Impl.__fetchRelationshipitemOptionEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `item_option_entity_id`,`item_option_group_entity_id`,`item_option_id` FROM `item_option_entity` WHERE `item_option_group_entity_id` IN (");
        f9.s.a(sb, _map.n());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        j9.d dVarD0 = _connection.D0(string);
        int iN = _map.n();
        int i = 1;
        for (int i2 = 0; i2 < iN; i2++) {
            dVarD0.d(i, _map.h(i2));
            i++;
        }
        try {
            int iC = f9.o.c(dVarD0, "item_option_group_entity_id");
            if (iC == -1) {
                dVarD0.close();
                return;
            }
            while (dVarD0.B0()) {
                List list = (List) _map.d(dVarD0.getLong(iC));
                if (list != null) {
                    list.add(new ItemOptionEntity(dVarD0.getLong(0), dVarD0.getLong(1), dVarD0.V1(2)));
                }
            }
            dVarD0.close();
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipitemOptionEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionEntity$lambda$0(BasketDao_Impl basketDao_Impl, j9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        basketDao_Impl.__fetchRelationshipitemOptionEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitemOptionGroupEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionGroupEntityWithItemOptionEntity(final j9.b _connection, androidx.collection.b0<List<ItemOptionGroupEntityWithItemOptionEntity>> _map) {
        if (_map.g()) {
            return;
        }
        if (_map.n() > 999) {
            f9.k.c(_map, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.b0
                public final Object invoke(Object obj) {
                    return BasketDao_Impl.__fetchRelationshipitemOptionGroupEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionGroupEntityWithItemOptionEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `item_option_group_entity_id`,`basket_item_entity_id`,`parent_item_id`,`parent_item_option_group_id`,`parent_item_option_entity_id` FROM `item_option_group_entity` WHERE `basket_item_entity_id` IN (");
        f9.s.a(sb, _map.n());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        j9.d dVarD0 = _connection.D0(string);
        int iN = _map.n();
        int i = 1;
        for (int i2 = 0; i2 < iN; i2++) {
            dVarD0.d(i, _map.h(i2));
            i++;
        }
        try {
            int iC = f9.o.c(dVarD0, "basket_item_entity_id");
            if (iC == -1) {
                dVarD0.close();
                return;
            }
            androidx.collection.b0<List<ItemOptionEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarD0.B0()) {
                long j = dVarD0.getLong(0);
                if (!b0Var.c(j)) {
                    b0Var.j(j, new ArrayList());
                }
            }
            dVarD0.reset();
            __fetchRelationshipitemOptionEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionEntity(_connection, b0Var);
            while (dVarD0.B0()) {
                List list = (List) _map.d(dVarD0.getLong(iC));
                if (list != null) {
                    ItemOptionGroupEntity itemOptionGroupEntity = new ItemOptionGroupEntity(dVarD0.getLong(0), (int) dVarD0.getLong(1), dVarD0.V1(2), dVarD0.V1(3), dVarD0.isNull(4) ? null : Long.valueOf(dVarD0.getLong(4)));
                    Object objD = b0Var.d(dVarD0.getLong(0));
                    if (objD == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list.add(new ItemOptionGroupEntityWithItemOptionEntity(itemOptionGroupEntity, (List) objD));
                }
            }
            dVarD0.close();
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipitemOptionGroupEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionGroupEntityWithItemOptionEntity$lambda$0(BasketDao_Impl basketDao_Impl, j9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        basketDao_Impl.__fetchRelationshipitemOptionGroupEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionGroupEntityWithItemOptionEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List allBasketList$lambda$0(String str, BasketDao_Impl basketDao_Impl, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            int iD = f9.o.d(dVarD0, MethodChannelParams.ID);
            int iD2 = f9.o.d(dVarD0, "productId");
            int iD3 = f9.o.d(dVarD0, "quantity");
            int iD4 = f9.o.d(dVarD0, CommerceConstants.DEEPLINK_PARAM_POI);
            int iD5 = f9.o.d(dVarD0, "eventID");
            int iD6 = f9.o.d(dVarD0, "showtime");
            int iD7 = f9.o.d(dVarD0, "showtimeTo");
            int iD8 = f9.o.d(dVarD0, "isAvailable");
            int iD9 = f9.o.d(dVarD0, "listingsId");
            int iD10 = f9.o.d(dVarD0, "isMarkAsDeleted");
            int iD11 = f9.o.d(dVarD0, "isReady");
            int iD12 = f9.o.d(dVarD0, "referenceId");
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                ArrayList arrayList2 = arrayList;
                int i = (int) dVarD0.getLong(iD);
                int i2 = iD;
                int i3 = iD2;
                int i4 = iD3;
                arrayList2.add(new BasketItemEntity(i, dVarD0.V1(iD2), (int) dVarD0.getLong(iD3), dVarD0.V1(iD4), (int) dVarD0.getLong(iD5), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD6) ? null : Long.valueOf(dVarD0.getLong(iD6))), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD7) ? null : Long.valueOf(dVarD0.getLong(iD7))), ((int) dVarD0.getLong(iD8)) != 0, dVarD0.V1(iD9), ((int) dVarD0.getLong(iD10)) != 0, ((int) dVarD0.getLong(iD11)) != 0, dVarD0.isNull(iD12) ? null : dVarD0.V1(iD12)));
                arrayList = arrayList2;
                iD2 = i3;
                iD3 = i4;
                iD = i2;
            }
            return arrayList;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List basketList$lambda$0(String str, String str2, BasketDao_Impl basketDao_Impl, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            int iD = f9.o.d(dVarD0, MethodChannelParams.ID);
            int iD2 = f9.o.d(dVarD0, "productId");
            int iD3 = f9.o.d(dVarD0, "quantity");
            int iD4 = f9.o.d(dVarD0, CommerceConstants.DEEPLINK_PARAM_POI);
            int iD5 = f9.o.d(dVarD0, "eventID");
            int iD6 = f9.o.d(dVarD0, "showtime");
            int iD7 = f9.o.d(dVarD0, "showtimeTo");
            int iD8 = f9.o.d(dVarD0, "isAvailable");
            int iD9 = f9.o.d(dVarD0, "listingsId");
            int iD10 = f9.o.d(dVarD0, "isMarkAsDeleted");
            int iD11 = f9.o.d(dVarD0, "isReady");
            int iD12 = f9.o.d(dVarD0, "referenceId");
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                int i = iD12;
                ArrayList arrayList2 = arrayList;
                int i2 = iD;
                int i3 = iD2;
                arrayList2.add(new BasketItemEntity((int) dVarD0.getLong(iD), dVarD0.V1(iD2), (int) dVarD0.getLong(iD3), dVarD0.V1(iD4), (int) dVarD0.getLong(iD5), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD6) ? null : Long.valueOf(dVarD0.getLong(iD6))), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD7) ? null : Long.valueOf(dVarD0.getLong(iD7))), ((int) dVarD0.getLong(iD8)) != 0, dVarD0.V1(iD9), ((int) dVarD0.getLong(iD10)) != 0, ((int) dVarD0.getLong(iD11)) != 0, dVarD0.isNull(i) ? null : dVarD0.V1(i)));
                iD12 = i;
                iD = i2;
                arrayList = arrayList2;
                iD2 = i3;
            }
            return arrayList;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int count$lambda$0(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            return dVarD0.B0() ? (int) dVarD0.getLong(0) : 0;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getBasketItemWithOptions$lambda$0(String str, String str2, String str3, BasketDao_Impl basketDao_Impl, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.S0(2, str3);
            int iD = f9.o.d(dVarD0, MethodChannelParams.ID);
            int iD2 = f9.o.d(dVarD0, "productId");
            int iD3 = f9.o.d(dVarD0, "quantity");
            int iD4 = f9.o.d(dVarD0, CommerceConstants.DEEPLINK_PARAM_POI);
            int iD5 = f9.o.d(dVarD0, "eventID");
            int iD6 = f9.o.d(dVarD0, "showtime");
            int iD7 = f9.o.d(dVarD0, "showtimeTo");
            int iD8 = f9.o.d(dVarD0, "isAvailable");
            int iD9 = f9.o.d(dVarD0, "listingsId");
            int iD10 = f9.o.d(dVarD0, "isMarkAsDeleted");
            int iD11 = f9.o.d(dVarD0, "isReady");
            int iD12 = f9.o.d(dVarD0, "referenceId");
            int i = iD11;
            int i2 = iD10;
            androidx.collection.b0<List<ItemOptionGroupEntityWithItemOptionEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarD0.B0()) {
                long j = dVarD0.getLong(iD);
                if (!b0Var.c(j)) {
                    b0Var.j(j, new ArrayList());
                }
            }
            dVarD0.reset();
            basketDao_Impl.__fetchRelationshipitemOptionGroupEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionGroupEntityWithItemOptionEntity(bVar, b0Var);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                int i3 = (int) dVarD0.getLong(iD);
                String strV1 = dVarD0.V1(iD2);
                int i4 = (int) dVarD0.getLong(iD3);
                String strV2 = dVarD0.V1(iD4);
                int i5 = iD2;
                int i6 = iD3;
                int i7 = i2;
                int i8 = iD4;
                int i9 = i;
                int i10 = iD5;
                int i11 = iD12;
                BasketItemEntity basketItemEntity = new BasketItemEntity(i3, strV1, i4, strV2, (int) dVarD0.getLong(iD5), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD6) ? null : Long.valueOf(dVarD0.getLong(iD6))), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD7) ? null : Long.valueOf(dVarD0.getLong(iD7))), ((int) dVarD0.getLong(iD8)) != 0, dVarD0.V1(iD9), ((int) dVarD0.getLong(i7)) != 0, ((int) dVarD0.getLong(i9)) != 0, dVarD0.isNull(i11) ? null : dVarD0.V1(i11));
                Object objD = b0Var.d(dVarD0.getLong(iD));
                if (objD == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                arrayList.add(new BasketItemWithItemOptionGroupEntity(basketItemEntity, (List) objD));
                iD5 = i10;
                i = i9;
                iD12 = i11;
                iD4 = i8;
                iD3 = i6;
                i2 = i7;
                iD2 = i5;
            }
            dVarD0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getBasketItemWithOptionsByIds$lambda$0(String str, List list, BasketDao_Impl basketDao_Impl, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                dVarD0.d(i, ((Number) it.next()).intValue());
                i++;
            }
            int iD = f9.o.d(dVarD0, MethodChannelParams.ID);
            int iD2 = f9.o.d(dVarD0, "productId");
            int iD3 = f9.o.d(dVarD0, "quantity");
            int iD4 = f9.o.d(dVarD0, CommerceConstants.DEEPLINK_PARAM_POI);
            int iD5 = f9.o.d(dVarD0, "eventID");
            int iD6 = f9.o.d(dVarD0, "showtime");
            int iD7 = f9.o.d(dVarD0, "showtimeTo");
            int iD8 = f9.o.d(dVarD0, "isAvailable");
            int iD9 = f9.o.d(dVarD0, "listingsId");
            int iD10 = f9.o.d(dVarD0, "isMarkAsDeleted");
            int iD11 = f9.o.d(dVarD0, "isReady");
            int iD12 = f9.o.d(dVarD0, "referenceId");
            int i2 = iD11;
            int i3 = iD10;
            androidx.collection.b0<List<ItemOptionGroupEntityWithItemOptionEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarD0.B0()) {
                long j = dVarD0.getLong(iD);
                if (!b0Var.c(j)) {
                    b0Var.j(j, new ArrayList());
                }
            }
            dVarD0.reset();
            basketDao_Impl.__fetchRelationshipitemOptionGroupEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionGroupEntityWithItemOptionEntity(bVar, b0Var);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                int i4 = (int) dVarD0.getLong(iD);
                String strV1 = dVarD0.V1(iD2);
                int i5 = (int) dVarD0.getLong(iD3);
                String strV2 = dVarD0.V1(iD4);
                int i6 = iD2;
                int i7 = iD3;
                int i8 = i3;
                int i9 = iD4;
                int i10 = i2;
                int i11 = iD5;
                int i12 = iD12;
                BasketItemEntity basketItemEntity = new BasketItemEntity(i4, strV1, i5, strV2, (int) dVarD0.getLong(iD5), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD6) ? null : Long.valueOf(dVarD0.getLong(iD6))), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD7) ? null : Long.valueOf(dVarD0.getLong(iD7))), ((int) dVarD0.getLong(iD8)) != 0, dVarD0.V1(iD9), ((int) dVarD0.getLong(i8)) != 0, ((int) dVarD0.getLong(i10)) != 0, dVarD0.isNull(i12) ? null : dVarD0.V1(i12));
                Object objD = b0Var.d(dVarD0.getLong(iD));
                if (objD == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                arrayList.add(new BasketItemWithItemOptionGroupEntity(basketItemEntity, (List) objD));
                iD12 = i12;
                iD5 = i11;
                iD4 = i9;
                i3 = i8;
                i2 = i10;
                iD2 = i6;
                iD3 = i7;
            }
            dVarD0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getBasketItemsWithOptions$lambda$0(String str, String str2, BasketDao_Impl basketDao_Impl, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            int iD = f9.o.d(dVarD0, MethodChannelParams.ID);
            int iD2 = f9.o.d(dVarD0, "productId");
            int iD3 = f9.o.d(dVarD0, "quantity");
            int iD4 = f9.o.d(dVarD0, CommerceConstants.DEEPLINK_PARAM_POI);
            int iD5 = f9.o.d(dVarD0, "eventID");
            int iD6 = f9.o.d(dVarD0, "showtime");
            int iD7 = f9.o.d(dVarD0, "showtimeTo");
            int iD8 = f9.o.d(dVarD0, "isAvailable");
            int iD9 = f9.o.d(dVarD0, "listingsId");
            int iD10 = f9.o.d(dVarD0, "isMarkAsDeleted");
            int iD11 = f9.o.d(dVarD0, "isReady");
            int iD12 = f9.o.d(dVarD0, "referenceId");
            int i = iD11;
            int i2 = iD10;
            androidx.collection.b0<List<ItemOptionGroupEntityWithItemOptionEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarD0.B0()) {
                long j = dVarD0.getLong(iD);
                if (!b0Var.c(j)) {
                    b0Var.j(j, new ArrayList());
                }
            }
            dVarD0.reset();
            basketDao_Impl.__fetchRelationshipitemOptionGroupEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionGroupEntityWithItemOptionEntity(bVar, b0Var);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                int i3 = (int) dVarD0.getLong(iD);
                String strV1 = dVarD0.V1(iD2);
                int i4 = (int) dVarD0.getLong(iD3);
                String strV2 = dVarD0.V1(iD4);
                int i5 = iD2;
                int i6 = iD3;
                int i7 = i2;
                int i8 = iD4;
                int i9 = i;
                int i10 = iD5;
                int i11 = iD12;
                BasketItemEntity basketItemEntity = new BasketItemEntity(i3, strV1, i4, strV2, (int) dVarD0.getLong(iD5), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD6) ? null : Long.valueOf(dVarD0.getLong(iD6))), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD7) ? null : Long.valueOf(dVarD0.getLong(iD7))), ((int) dVarD0.getLong(iD8)) != 0, dVarD0.V1(iD9), ((int) dVarD0.getLong(i7)) != 0, ((int) dVarD0.getLong(i9)) != 0, dVarD0.isNull(i11) ? null : dVarD0.V1(i11));
                Object objD = b0Var.d(dVarD0.getLong(iD));
                if (objD == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                arrayList.add(new BasketItemWithItemOptionGroupEntity(basketItemEntity, (List) objD));
                iD12 = i11;
                iD5 = i10;
                iD4 = i8;
                i2 = i7;
                i = i9;
                iD2 = i5;
                iD3 = i6;
            }
            dVarD0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getNotReadyBasketItemsWithOptions$lambda$0(String str, BasketDao_Impl basketDao_Impl, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            int iD = f9.o.d(dVarD0, MethodChannelParams.ID);
            int iD2 = f9.o.d(dVarD0, "productId");
            int iD3 = f9.o.d(dVarD0, "quantity");
            int iD4 = f9.o.d(dVarD0, CommerceConstants.DEEPLINK_PARAM_POI);
            int iD5 = f9.o.d(dVarD0, "eventID");
            int iD6 = f9.o.d(dVarD0, "showtime");
            int iD7 = f9.o.d(dVarD0, "showtimeTo");
            int iD8 = f9.o.d(dVarD0, "isAvailable");
            int iD9 = f9.o.d(dVarD0, "listingsId");
            int iD10 = f9.o.d(dVarD0, "isMarkAsDeleted");
            int iD11 = f9.o.d(dVarD0, "isReady");
            int iD12 = f9.o.d(dVarD0, "referenceId");
            int i = iD11;
            int i2 = iD10;
            androidx.collection.b0<List<ItemOptionGroupEntityWithItemOptionEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarD0.B0()) {
                long j = dVarD0.getLong(iD);
                if (!b0Var.c(j)) {
                    b0Var.j(j, new ArrayList());
                }
            }
            dVarD0.reset();
            basketDao_Impl.__fetchRelationshipitemOptionGroupEntityAscomDisneyCommerceHkdlcommercelibModelsDatabaseItemOptionGroupEntityWithItemOptionEntity(bVar, b0Var);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                int i3 = (int) dVarD0.getLong(iD);
                String strV1 = dVarD0.V1(iD2);
                int i4 = (int) dVarD0.getLong(iD3);
                String strV2 = dVarD0.V1(iD4);
                int i5 = iD2;
                int i6 = iD3;
                int i7 = i2;
                int i8 = iD4;
                int i9 = i;
                int i10 = iD5;
                int i11 = iD12;
                BasketItemEntity basketItemEntity = new BasketItemEntity(i3, strV1, i4, strV2, (int) dVarD0.getLong(iD5), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD6) ? null : Long.valueOf(dVarD0.getLong(iD6))), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD7) ? null : Long.valueOf(dVarD0.getLong(iD7))), ((int) dVarD0.getLong(iD8)) != 0, dVarD0.V1(iD9), ((int) dVarD0.getLong(i7)) != 0, ((int) dVarD0.getLong(i9)) != 0, dVarD0.isNull(i11) ? null : dVarD0.V1(i11));
                Object objD = b0Var.d(dVarD0.getLong(iD));
                if (objD == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                arrayList.add(new BasketItemWithItemOptionGroupEntity(basketItemEntity, (List) objD));
                iD12 = i11;
                iD5 = i10;
                iD4 = i8;
                i2 = i7;
                i = i9;
                iD2 = i5;
                iD3 = i6;
            }
            dVarD0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertBasketItemEntity$lambda$0(BasketDao_Impl basketDao_Impl, BasketItemEntity basketItemEntity, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return basketDao_Impl.__insertAdapterOfBasketItemEntity.insertAndReturnId(bVar, basketItemEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertItemOptionEntity$lambda$0(BasketDao_Impl basketDao_Impl, ItemOptionEntity itemOptionEntity, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return basketDao_Impl.__insertAdapterOfItemOptionEntity.insertAndReturnId(bVar, itemOptionEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertItemOptionGroupEntity$lambda$0(BasketDao_Impl basketDao_Impl, ItemOptionGroupEntity itemOptionGroupEntity, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return basketDao_Impl.__insertAdapterOfItemOptionGroupEntity.insertAndReturnId(bVar, itemOptionGroupEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit markBasketItemsAsDeleted$lambda$0(String str, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                dVarD0.d(i, ((Number) it.next()).intValue());
                i++;
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List product$lambda$0(String str, String str2, String str3, BasketDao_Impl basketDao_Impl, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.S0(2, str3);
            int iD = f9.o.d(dVarD0, MethodChannelParams.ID);
            int iD2 = f9.o.d(dVarD0, "productId");
            int iD3 = f9.o.d(dVarD0, "quantity");
            int iD4 = f9.o.d(dVarD0, CommerceConstants.DEEPLINK_PARAM_POI);
            int iD5 = f9.o.d(dVarD0, "eventID");
            int iD6 = f9.o.d(dVarD0, "showtime");
            int iD7 = f9.o.d(dVarD0, "showtimeTo");
            int iD8 = f9.o.d(dVarD0, "isAvailable");
            int iD9 = f9.o.d(dVarD0, "listingsId");
            int iD10 = f9.o.d(dVarD0, "isMarkAsDeleted");
            int iD11 = f9.o.d(dVarD0, "isReady");
            int iD12 = f9.o.d(dVarD0, "referenceId");
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                int i = iD12;
                ArrayList arrayList2 = arrayList;
                int i2 = iD;
                int i3 = iD2;
                arrayList2.add(new BasketItemEntity((int) dVarD0.getLong(iD), dVarD0.V1(iD2), (int) dVarD0.getLong(iD3), dVarD0.V1(iD4), (int) dVarD0.getLong(iD5), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD6) ? null : Long.valueOf(dVarD0.getLong(iD6))), basketDao_Impl.__commerceRoomConverter.toDate(dVarD0.isNull(iD7) ? null : Long.valueOf(dVarD0.getLong(iD7))), ((int) dVarD0.getLong(iD8)) != 0, dVarD0.V1(iD9), ((int) dVarD0.getLong(iD10)) != 0, ((int) dVarD0.getLong(iD11)) != 0, dVarD0.isNull(i) ? null : dVarD0.V1(i)));
                iD2 = i3;
                arrayList = arrayList2;
                iD12 = i;
                iD = i2;
            }
            return arrayList;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int productCount$lambda$0(String str, String str2, String str3, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.S0(2, str3);
            return dVarD0.B0() ? (int) dVarD0.getLong(0) : 0;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeAll$lambda$0(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeAllBasket$lambda$0(String str, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeItemOptionGroupEntityByIds$lambda$0(String str, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                dVarD0.d(i, ((Number) it.next()).longValue());
                i++;
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeItems$lambda$0(String str, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                dVarD0.d(i, ((Number) it.next()).intValue());
                i++;
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeMarkAsDeletedBasketItems$lambda$0(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeUnavailableItems$lambda$0(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resetBasketItems$lambda$0(BasketDao_Impl basketDao_Impl, String str, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<unused var>");
        super.resetBasketItems(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resetMarkAsDeletedBasketItems$lambda$0(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resetNotReadyBasketItems$lambda$0(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setBasketItemsReady$lambda$0(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateBasketItemsIfCalculateSuccess$lambda$0(BasketDao_Impl basketDao_Impl, String str, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<unused var>");
        super.updateBasketItemsIfCalculateSuccess(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateReferenceIdByEntityIds$lambda$0(String str, String str2, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            Iterator it = list.iterator();
            int i = 2;
            while (it.hasNext()) {
                dVarD0.d(i, ((Number) it.next()).intValue());
                i++;
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateUnavailableEntities$lambda$0(String str, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                dVarD0.d(i, ((Number) it.next()).intValue());
                i++;
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public List<BasketItemEntity> allBasketList() {
        final String str = "SELECT * FROM basketitementity";
        return (List) f9.c.e(this.__db, true, false, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.i
            public final Object invoke(Object obj) {
                return BasketDao_Impl.allBasketList$lambda$0(str, this, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public List<BasketItemEntity> basketList(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        final String str = "SELECT * FROM BasketItemEntity WHERE listingsId = ? AND isMarkAsDeleted = 0";
        return (List) f9.c.e(this.__db, true, false, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.l
            public final Object invoke(Object obj) {
                return BasketDao_Impl.basketList$lambda$0(str, listingsId, this, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public int count(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        final String str = "SELECT SUM(quantity) FROM BasketItemEntity WHERE listingsId = ? AND isMarkAsDeleted = 0";
        return ((Number) f9.c.e(this.__db, true, false, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.q
            public final Object invoke(Object obj) {
                return Integer.valueOf(BasketDao_Impl.count$lambda$0(str, listingsId, (j9.b) obj));
            }
        })).intValue();
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public List<BasketItemWithItemOptionGroupEntity> getBasketItemWithOptions(final String listingsId, final String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        final String str = "SELECT * FROM BasketItemEntity WHERE listingsId = ? AND productId = ? AND isMarkAsDeleted = 0";
        return (List) f9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.y
            public final Object invoke(Object obj) {
                return BasketDao_Impl.getBasketItemWithOptions$lambda$0(str, listingsId, productId, this, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public List<BasketItemWithItemOptionGroupEntity> getBasketItemWithOptionsByIds(final List<Integer> basketEntityIds) {
        Intrinsics.checkNotNullParameter(basketEntityIds, "basketEntityIds");
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM BasketItemEntity WHERE id IN (");
        f9.s.a(sb, basketEntityIds.size());
        sb.append(") AND isMarkAsDeleted = 0");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return (List) f9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.c
            public final Object invoke(Object obj) {
                return BasketDao_Impl.getBasketItemWithOptionsByIds$lambda$0(string, basketEntityIds, this, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public List<BasketItemWithItemOptionGroupEntity> getBasketItemsWithOptions(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        final String str = "SELECT * FROM BasketItemEntity WHERE listingsId = ? AND isMarkAsDeleted = 0 ORDER BY productId";
        return (List) f9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.j
            public final Object invoke(Object obj) {
                return BasketDao_Impl.getBasketItemsWithOptions$lambda$0(str, listingsId, this, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public List<BasketItemWithItemOptionGroupEntity> getNotReadyBasketItemsWithOptions() {
        final String str = "SELECT * FROM BasketItemEntity WHERE isReady == 0";
        return (List) f9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.f
            public final Object invoke(Object obj) {
                return BasketDao_Impl.getNotReadyBasketItemsWithOptions$lambda$0(str, this, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public long insertBasketItemEntity(final BasketItemEntity basketItemEntity) {
        Intrinsics.checkNotNullParameter(basketItemEntity, "basketItemEntity");
        return ((Number) f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.s
            public final Object invoke(Object obj) {
                return Long.valueOf(BasketDao_Impl.insertBasketItemEntity$lambda$0(this.a, basketItemEntity, (j9.b) obj));
            }
        })).longValue();
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public long insertItemOptionEntity(final ItemOptionEntity itemOptionEntity) {
        Intrinsics.checkNotNullParameter(itemOptionEntity, "itemOptionEntity");
        return ((Number) f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.t
            public final Object invoke(Object obj) {
                return Long.valueOf(BasketDao_Impl.insertItemOptionEntity$lambda$0(this.a, itemOptionEntity, (j9.b) obj));
            }
        })).longValue();
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public long insertItemOptionGroupEntity(final ItemOptionGroupEntity itemOptionGroupEntity) {
        Intrinsics.checkNotNullParameter(itemOptionGroupEntity, "itemOptionGroupEntity");
        return ((Number) f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.a
            public final Object invoke(Object obj) {
                return Long.valueOf(BasketDao_Impl.insertItemOptionGroupEntity$lambda$0(this.a, itemOptionGroupEntity, (j9.b) obj));
            }
        })).longValue();
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void markBasketItemsAsDeleted(final List<Integer> basketItemEntityIds) {
        Intrinsics.checkNotNullParameter(basketItemEntityIds, "basketItemEntityIds");
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE BasketItemEntity SET isMarkAsDeleted = 1 WHERE id IN (");
        f9.s.a(sb, basketItemEntityIds.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.p
            public final Object invoke(Object obj) {
                return BasketDao_Impl.markBasketItemsAsDeleted$lambda$0(string, basketItemEntityIds, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public List<BasketItemEntity> product(final String listingsId, final String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        final String str = "SELECT * FROM BasketItemEntity WHERE listingsId = ? AND productId = ? AND isMarkAsDeleted = 0";
        return (List) f9.c.e(this.__db, true, false, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.r
            public final Object invoke(Object obj) {
                return BasketDao_Impl.product$lambda$0(str, listingsId, productId, this, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public int productCount(final String listingsId, final String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        final String str = "SELECT SUM(quantity) FROM BasketItemEntity WHERE listingsId = ? AND productId = ? AND isMarkAsDeleted = 0";
        return ((Number) f9.c.e(this.__db, true, false, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.m
            public final Object invoke(Object obj) {
                return Integer.valueOf(BasketDao_Impl.productCount$lambda$0(str, listingsId, productId, (j9.b) obj));
            }
        })).intValue();
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void removeAll(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        final String str = "DELETE FROM BasketItemEntity WHERE listingsId = ?";
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.h
            public final Object invoke(Object obj) {
                return BasketDao_Impl.removeAll$lambda$0(str, listingsId, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void removeAllBasket() {
        final String str = "DELETE FROM BasketItemEntity";
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.e
            public final Object invoke(Object obj) {
                return BasketDao_Impl.removeAllBasket$lambda$0(str, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void removeItemOptionGroupEntityByIds(final List<Long> itemOptionGroupEntityIds) {
        Intrinsics.checkNotNullParameter(itemOptionGroupEntityIds, "itemOptionGroupEntityIds");
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM item_option_group_entity WHERE item_option_group_entity_id IN (");
        f9.s.a(sb, itemOptionGroupEntityIds.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.k
            public final Object invoke(Object obj) {
                return BasketDao_Impl.removeItemOptionGroupEntityByIds$lambda$0(string, itemOptionGroupEntityIds, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void removeItems(final List<Integer> basketItemEntityIds) {
        Intrinsics.checkNotNullParameter(basketItemEntityIds, "basketItemEntityIds");
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM BasketItemEntity where id IN (");
        f9.s.a(sb, basketItemEntityIds.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.g
            public final Object invoke(Object obj) {
                return BasketDao_Impl.removeItems$lambda$0(string, basketItemEntityIds, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void removeMarkAsDeletedBasketItems(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        final String str = "DELETE FROM BasketItemEntity WHERE listingsId = ? AND isMarkAsDeleted = 1";
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.x
            public final Object invoke(Object obj) {
                return BasketDao_Impl.removeMarkAsDeletedBasketItems$lambda$0(str, listingsId, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void removeUnavailableItems(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        final String str = "DELETE FROM BasketItemEntity where listingsId = ? AND isAvailable = 0";
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.d
            public final Object invoke(Object obj) {
                return BasketDao_Impl.removeUnavailableItems$lambda$0(str, listingsId, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void resetBasketItems(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.z
            public final Object invoke(Object obj) {
                return BasketDao_Impl.resetBasketItems$lambda$0(this.a, listingsId, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void resetMarkAsDeletedBasketItems(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        final String str = "UPDATE BasketItemEntity SET isMarkAsDeleted = 0 WHERE listingsId = ?";
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.o
            public final Object invoke(Object obj) {
                return BasketDao_Impl.resetMarkAsDeletedBasketItems$lambda$0(str, listingsId, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void resetNotReadyBasketItems(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        final String str = "DELETE FROM BasketItemEntity WHERE listingsId = ? AND isReady = 0";
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.u
            public final Object invoke(Object obj) {
                return BasketDao_Impl.resetNotReadyBasketItems$lambda$0(str, listingsId, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void setBasketItemsReady(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        final String str = "UPDATE BasketItemEntity SET isReady = 1 WHERE listingsId = ?";
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.v
            public final Object invoke(Object obj) {
                return BasketDao_Impl.setBasketItemsReady$lambda$0(str, listingsId, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void updateBasketItemsIfCalculateSuccess(final String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.n
            public final Object invoke(Object obj) {
                return BasketDao_Impl.updateBasketItemsIfCalculateSuccess$lambda$0(this.a, listingsId, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void updateReferenceIdByEntityIds(final List<Integer> basketItemEntityIds, final String referenceId) {
        Intrinsics.checkNotNullParameter(basketItemEntityIds, "basketItemEntityIds");
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE BasketItemEntity SET referenceId = ");
        sb.append("?");
        sb.append(" WHERE id IN (");
        f9.s.a(sb, basketItemEntityIds.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.a0
            public final Object invoke(Object obj) {
                return BasketDao_Impl.updateReferenceIdByEntityIds$lambda$0(string, referenceId, basketItemEntityIds, (j9.b) obj);
            }
        });
    }

    @Override // com.disney.commerce.hkdlcommercelib.repos.database.BasketDao
    public void updateUnavailableEntities(final List<Integer> entityIds) {
        Intrinsics.checkNotNullParameter(entityIds, "entityIds");
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE BasketItemEntity SET isAvailable = 0 WHERE id IN (");
        f9.s.a(sb, entityIds.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.repos.database.b
            public final Object invoke(Object obj) {
                return BasketDao_Impl.updateUnavailableEntities$lambda$0(string, entityIds, (j9.b) obj);
            }
        });
    }
}
