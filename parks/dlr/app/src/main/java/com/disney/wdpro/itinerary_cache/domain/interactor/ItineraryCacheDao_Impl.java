package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.GuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\u00020\u0001:\u0001CB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b$\u0010%J#\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b*\u0010+J%\u0010-\u001a\u0004\u0018\u00010)2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010,\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\r2\u0010\u00102\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010(H\u0016¢\u0006\u0004\b3\u00104J-\u0010:\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010&2\b\u00107\u001a\u0004\u0018\u0001062\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J5\u0010:\u001a\u00020\r2\u0010\u00102\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010(2\b\u00107\u001a\u0004\u0018\u0001062\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001a0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001e0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00150>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@¨\u0006D"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "_map", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GuestWrapper;", "__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper", "Landroidx/collection/b0;", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;", "__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryGuestWrapper;", "__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryItemEntity;", "itineraryItemEntities", "insertItems", "(Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryItemEntity;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestEntity;", "itineraryGuestEntities", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "insertItineraryGuest", "(Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestEntity;)J", "list", "insertItineraryGuestRoles", "(Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", "userSwid", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryItemWrapper;", "getAllItineraryItems", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;)Ljava/util/List;", "planId", "getItineraryItemById", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryItemWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "cleanItineraryItems", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;)V", "ids", "deleteItineraryItems", "(Ljava/util/List;)V", "id", "Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;", "entityStatus", "Ljava/util/Date;", "lastUpdate", "updateEntityStatus", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;Ljava/util/Date;)V", "(Ljava/util/List;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;Ljava/util/Date;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfItineraryItemEntity", "Landroidx/room/j;", "__insertAdapterOfItineraryGuestEntity", "__insertAdapterOfItineraryGuestRoleEntity", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryCacheDao_Impl implements ItineraryCacheDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<ItineraryGuestEntity> __insertAdapterOfItineraryGuestEntity;

    @NotNull
    private final androidx.room.j<ItineraryGuestRoleEntity> __insertAdapterOfItineraryGuestRoleEntity;

    @NotNull
    private final androidx.room.j<ItineraryItemEntity> __insertAdapterOfItineraryItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ItineraryCacheDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfItineraryItemEntity = new androidx.room.j<ItineraryItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `itinerary_item` (`id`,`user_swid`,`entity_status`,`last_update`,`owner_id`,`type`,`manageable`,`start_date_time`,`end_date_time`,`party_mix`,`asset`,`links`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, ItineraryItemEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(entity.getUserSwid());
                if (strSecurityStringWrapperToString2 == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, strSecurityStringWrapperToString2);
                }
                String strEntityStatusToString = CommonTypesConverter.entityStatusToString(entity.getEntityStatus());
                if (strEntityStatusToString == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, strEntityStatusToString);
                }
                String strDateToString = CommonTypesConverter.dateToString(entity.getLastUpdate());
                if (strDateToString == null) {
                    statement.h(4);
                } else {
                    statement.U0(4, strDateToString);
                }
                String strSecurityStringWrapperToString3 = CommonTypesConverter.securityStringWrapperToString(entity.getOwnerId());
                if (strSecurityStringWrapperToString3 == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, strSecurityStringWrapperToString3);
                }
                String type = entity.getType();
                if (type == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, type);
                }
                statement.f(7, entity.isManageable() ? 1L : 0L);
                String strDateToString2 = CommonTypesConverter.dateToString(entity.getStartDateTime());
                if (strDateToString2 == null) {
                    statement.h(8);
                } else {
                    statement.U0(8, strDateToString2);
                }
                String strDateToString3 = CommonTypesConverter.dateToString(entity.getEndDateTime());
                if (strDateToString3 == null) {
                    statement.h(9);
                } else {
                    statement.U0(9, strDateToString3);
                }
                String strPartyMixDTOToString = CommonTypesConverter.partyMixDTOToString(entity.getPartyMix());
                if (strPartyMixDTOToString == null) {
                    statement.h(10);
                } else {
                    statement.U0(10, strPartyMixDTOToString);
                }
                String asset = entity.getAsset();
                if (asset == null) {
                    statement.h(11);
                } else {
                    statement.U0(11, asset);
                }
                String strMapToString = CommonTypesConverter.mapToString(entity.getLinks());
                if (strMapToString == null) {
                    statement.h(12);
                } else {
                    statement.U0(12, strMapToString);
                }
            }
        };
        this.__insertAdapterOfItineraryGuestEntity = new androidx.room.j<ItineraryGuestEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao_Impl.2
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `itinerary_guest` (`id`,`guest_id`,`itinerary_id`,`redeemable`,`redemptions_allowed`,`redemptions_remaining`,`entitlement_id`,`order_id`,`item_id`,`mep_serial_number`,`booking_id`,`modifiable`,`cancellable`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, ItineraryGuestEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.f(1, entity.getId());
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getGuestId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, strSecurityStringWrapperToString);
                }
                String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(entity.getItineraryId());
                if (strSecurityStringWrapperToString2 == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, strSecurityStringWrapperToString2);
                }
                statement.f(4, entity.isRedeemable() ? 1L : 0L);
                String strSecurityIntegerWrapperToInteger = CommonTypesConverter.securityIntegerWrapperToInteger(entity.getRedemptionsAllowed());
                if (strSecurityIntegerWrapperToInteger == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, strSecurityIntegerWrapperToInteger);
                }
                String strSecurityIntegerWrapperToInteger2 = CommonTypesConverter.securityIntegerWrapperToInteger(entity.getRedemptionsRemaining());
                if (strSecurityIntegerWrapperToInteger2 == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, strSecurityIntegerWrapperToInteger2);
                }
                String entitlementId = entity.getEntitlementId();
                if (entitlementId == null) {
                    statement.h(7);
                } else {
                    statement.U0(7, entitlementId);
                }
                String orderId = entity.getOrderId();
                if (orderId == null) {
                    statement.h(8);
                } else {
                    statement.U0(8, orderId);
                }
                String itemId = entity.getItemId();
                if (itemId == null) {
                    statement.h(9);
                } else {
                    statement.U0(9, itemId);
                }
                String mepSerialNumber = entity.getMepSerialNumber();
                if (mepSerialNumber == null) {
                    statement.h(10);
                } else {
                    statement.U0(10, mepSerialNumber);
                }
                String bookingId = entity.getBookingId();
                if (bookingId == null) {
                    statement.h(11);
                } else {
                    statement.U0(11, bookingId);
                }
                statement.f(12, entity.isModifiable() ? 1L : 0L);
                statement.f(13, entity.isCancellable() ? 1L : 0L);
            }
        };
        this.__insertAdapterOfItineraryGuestRoleEntity = new androidx.room.j<ItineraryGuestRoleEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao_Impl.3
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `itinerary_guest_role` (`itinerary_guest_id`,`role`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, ItineraryGuestRoleEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.f(1, entity.getItineraryGuestId());
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getRole());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, strSecurityStringWrapperToString);
                }
            }
        };
    }

    private final void __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(final q9.b _connection, androidx.collection.a<String, Set<GuestWrapper>> _map) {
        int i;
        GuestEntity guestEntity;
        Set<GuestIdentifierEntity> linkedHashSet;
        Set<GuestRelationshipEntity> linkedHashSet2;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i2 = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.n1
                public final Object invoke(Object obj) {
                    return ItineraryCacheDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`user_swid`,`swid`,`guid`,`age_group`,`profile_href`,`first_name`,`last_name`,`avatar_id`,`guest_id`,`group_id`,`access_classification`,`group_classification`,`group_classification_description`,`age`,`guest_type`,`avatar`,`emails`,`phones` FROM `guest` WHERE `id` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarD0 = _connection.D0(string);
        Iterator it = setKeySet.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            dVarD0.U0(i3, (String) it.next());
            i3++;
        }
        try {
            int iC = m9.o.c(dVarD0, "id");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<String, Set<GuestIdentifierEntity>> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, Set<GuestRelationshipEntity>> aVar2 = new androidx.collection.a<>();
            while (true) {
                i = 0;
                if (!dVarD0.B0()) {
                    break;
                }
                String strR1 = dVarD0.isNull(0) ? null : dVarD0.R1(0);
                if (strR1 != null && !aVar.containsKey(strR1)) {
                    aVar.put(strR1, new LinkedHashSet());
                }
                String strR2 = dVarD0.isNull(0) ? null : dVarD0.R1(0);
                if (strR2 != null && !aVar2.containsKey(strR2)) {
                    aVar2.put(strR2, new LinkedHashSet());
                }
            }
            dVarD0.reset();
            __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(_connection, aVar);
            __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(_connection, aVar2);
            while (dVarD0.B0()) {
                Set set = (Set) _map.get(dVarD0.R1(iC));
                if (set != null) {
                    if (dVarD0.isNull(i) && dVarD0.isNull(i2) && dVarD0.isNull(2) && dVarD0.isNull(3) && dVarD0.isNull(4) && dVarD0.isNull(5) && dVarD0.isNull(6) && dVarD0.isNull(7) && dVarD0.isNull(8) && dVarD0.isNull(9) && dVarD0.isNull(10) && dVarD0.isNull(11) && dVarD0.isNull(12) && dVarD0.isNull(13) && dVarD0.isNull(14) && dVarD0.isNull(15) && dVarD0.isNull(16) && dVarD0.isNull(17) && dVarD0.isNull(18)) {
                        guestEntity = null;
                    } else {
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(0) ? null : dVarD0.R1(0));
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                        guestEntity = new GuestEntity(securityStringWrapperStringToSecurityStringWrapper, dVarD0.isNull(i2) ? null : dVarD0.R1(i2));
                        guestEntity.setSwid(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(2) ? null : dVarD0.R1(2)));
                        guestEntity.setGuid(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(3) ? null : dVarD0.R1(3)));
                        guestEntity.setAgeGroup(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(4) ? null : dVarD0.R1(4)));
                        guestEntity.setProfileHref(dVarD0.isNull(5) ? null : dVarD0.R1(5));
                        guestEntity.setFirstName(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(6) ? null : dVarD0.R1(6)));
                        guestEntity.setLastName(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(7) ? null : dVarD0.R1(7)));
                        guestEntity.setAvatarId(dVarD0.isNull(8) ? null : dVarD0.R1(8));
                        guestEntity.setGuestId(dVarD0.isNull(9) ? null : dVarD0.R1(9));
                        guestEntity.setGroupId(dVarD0.isNull(10) ? null : dVarD0.R1(10));
                        guestEntity.setAccessClassification(GuestConverter.stringToAccessClassificationType(dVarD0.isNull(11) ? null : dVarD0.R1(11)));
                        guestEntity.setGroupClassification(GuestConverter.stringToGroupClassificationType(dVarD0.isNull(12) ? null : dVarD0.R1(12)));
                        guestEntity.setGroupClassificationDescription(dVarD0.isNull(13) ? null : dVarD0.R1(13));
                        guestEntity.setAge((int) dVarD0.getLong(14));
                        guestEntity.setGuestType(dVarD0.isNull(15) ? null : dVarD0.R1(15));
                        guestEntity.setAvatar(GuestConverter.stringToAvatar(dVarD0.isNull(16) ? null : dVarD0.R1(16)));
                        guestEntity.setEmails(GuestConverter.stringToEmails(dVarD0.isNull(17) ? null : dVarD0.R1(17)));
                        guestEntity.setPhones(GuestConverter.stringToPhones(dVarD0.isNull(18) ? null : dVarD0.R1(18)));
                    }
                    String strR3 = dVarD0.isNull(0) ? null : dVarD0.R1(0);
                    if (strR3 != null) {
                        Object value = MapsKt.getValue(aVar, strR3);
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        linkedHashSet = (Set) value;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    String strR4 = dVarD0.isNull(0) ? null : dVarD0.R1(0);
                    if (strR4 != null) {
                        Object value2 = MapsKt.getValue(aVar2, strR4);
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        linkedHashSet2 = (Set) value2;
                    } else {
                        linkedHashSet2 = new LinkedHashSet<>();
                    }
                    GuestWrapper guestWrapper = new GuestWrapper();
                    guestWrapper.setGuestEntity(guestEntity);
                    guestWrapper.setGuestIdentifierEntity(linkedHashSet);
                    guestWrapper.setRelationships(linkedHashSet2);
                    set.add(guestWrapper);
                    i = 0;
                    i2 = 1;
                }
            }
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(ItineraryCacheDao_Impl itineraryCacheDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        itineraryCacheDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestIdentifierEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.x1
                public final Object invoke(Object obj) {
                    return ItineraryCacheDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `guest_id`,`value`,`type` FROM `guest_identifier` WHERE `guest_id` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarD0 = _connection.D0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarD0.U0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarD0, "guest_id");
            if (iC == -1) {
                return;
            }
            while (dVarD0.B0()) {
                Set set = (Set) _map.get(dVarD0.R1(iC));
                if (set != null) {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(0) ? null : dVarD0.R1(0));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    set.add(new GuestIdentifierEntity(securityStringWrapperStringToSecurityStringWrapper, dVarD0.R1(1), dVarD0.R1(2)));
                }
            }
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(ItineraryCacheDao_Impl itineraryCacheDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        itineraryCacheDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestRelationshipEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.w1
                public final Object invoke(Object obj) {
                    return ItineraryCacheDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `guest_id`,`relationship` FROM `guest_relationship` WHERE `guest_id` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarD0 = _connection.D0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarD0.U0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarD0, "guest_id");
            if (iC == -1) {
                return;
            }
            while (dVarD0.B0()) {
                Set set = (Set) _map.get(dVarD0.R1(iC));
                if (set != null) {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(0) ? null : dVarD0.R1(0));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    set.add(new GuestRelationshipEntity(securityStringWrapperStringToSecurityStringWrapper, dVarD0.R1(1)));
                }
            }
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(ItineraryCacheDao_Impl itineraryCacheDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        itineraryCacheDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(final q9.b _connection, androidx.collection.a<String, Set<ItineraryGuestWrapper>> _map) {
        Set set;
        ItineraryGuestEntity itineraryGuestEntity;
        int i;
        Set<GuestWrapper> linkedHashSet;
        Set<ItineraryGuestRoleEntity> linkedHashSet2;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i2 = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.v1
                public final Object invoke(Object obj) {
                    return ItineraryCacheDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`guest_id`,`itinerary_id`,`redeemable`,`redemptions_allowed`,`redemptions_remaining`,`entitlement_id`,`order_id`,`item_id`,`mep_serial_number`,`booking_id`,`modifiable`,`cancellable` FROM `itinerary_guest` WHERE `itinerary_id` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarD0 = _connection.D0(string);
        Iterator it = setKeySet.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            dVarD0.U0(i3, (String) it.next());
            i3++;
        }
        try {
            int iC = m9.o.c(dVarD0, "itinerary_id");
            if (iC == -1) {
                dVarD0.close();
                return;
            }
            androidx.collection.a<String, Set<GuestWrapper>> aVar = new androidx.collection.a<>();
            int i4 = 0;
            String str = null;
            androidx.collection.b0<Set<ItineraryGuestRoleEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarD0.B0()) {
                String strR1 = dVarD0.isNull(1) ? null : dVarD0.R1(1);
                if (strR1 != null && !aVar.containsKey(strR1)) {
                    aVar.put(strR1, new LinkedHashSet());
                }
                Long lValueOf = dVarD0.isNull(0) ? null : Long.valueOf(dVarD0.getLong(0));
                if (lValueOf != null && !b0Var.c(lValueOf.longValue())) {
                    b0Var.h(lValueOf.longValue(), new LinkedHashSet());
                }
            }
            dVarD0.reset();
            __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(_connection, aVar);
            __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(_connection, b0Var);
            while (dVarD0.B0()) {
                String strR2 = dVarD0.isNull(iC) ? str : dVarD0.R1(iC);
                if (strR2 != null && (set = (Set) _map.get(strR2)) != null) {
                    if (dVarD0.isNull(i4) && dVarD0.isNull(i2) && dVarD0.isNull(2) && dVarD0.isNull(3) && dVarD0.isNull(4) && dVarD0.isNull(5) && dVarD0.isNull(6) && dVarD0.isNull(7) && dVarD0.isNull(8) && dVarD0.isNull(9) && dVarD0.isNull(10) && dVarD0.isNull(11) && dVarD0.isNull(12)) {
                        i = i2;
                        itineraryGuestEntity = null;
                    } else {
                        itineraryGuestEntity = new ItineraryGuestEntity(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(i2) ? null : dVarD0.R1(i2)), CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(2) ? null : dVarD0.R1(2)));
                        itineraryGuestEntity.setId(dVarD0.getLong(0));
                        itineraryGuestEntity.setRedeemable(((int) dVarD0.getLong(3)) != 0);
                        itineraryGuestEntity.setRedemptionsAllowed(CommonTypesConverter.integerToSecurityIntegerWrapper(dVarD0.isNull(4) ? null : dVarD0.R1(4)));
                        itineraryGuestEntity.setRedemptionsRemaining(CommonTypesConverter.integerToSecurityIntegerWrapper(dVarD0.isNull(5) ? null : dVarD0.R1(5)));
                        itineraryGuestEntity.setEntitlementId(dVarD0.isNull(6) ? null : dVarD0.R1(6));
                        itineraryGuestEntity.setOrderId(dVarD0.isNull(7) ? null : dVarD0.R1(7));
                        itineraryGuestEntity.setItemId(dVarD0.isNull(8) ? null : dVarD0.R1(8));
                        itineraryGuestEntity.setMepSerialNumber(dVarD0.isNull(9) ? null : dVarD0.R1(9));
                        itineraryGuestEntity.setBookingId(dVarD0.isNull(10) ? null : dVarD0.R1(10));
                        itineraryGuestEntity.setModifiable(((int) dVarD0.getLong(11)) != 0);
                        itineraryGuestEntity.setCancellable(((int) dVarD0.getLong(12)) != 0);
                        i = 1;
                    }
                    String strR3 = dVarD0.isNull(i) ? null : dVarD0.R1(i);
                    if (strR3 != null) {
                        Object value = MapsKt.getValue(aVar, strR3);
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        linkedHashSet = (Set) value;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    Long lValueOf2 = dVarD0.isNull(0) ? null : Long.valueOf(dVarD0.getLong(0));
                    if (lValueOf2 != null) {
                        Object objD = b0Var.d(lValueOf2.longValue());
                        if (objD == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        linkedHashSet2 = (Set) objD;
                    } else {
                        linkedHashSet2 = new LinkedHashSet<>();
                    }
                    ItineraryGuestWrapper itineraryGuestWrapper = new ItineraryGuestWrapper();
                    itineraryGuestWrapper.setItineraryGuestEntity(itineraryGuestEntity);
                    itineraryGuestWrapper.setGuests(linkedHashSet);
                    itineraryGuestWrapper.setRoles(linkedHashSet2);
                    set.add(itineraryGuestWrapper);
                    i2 = i;
                    i4 = 0;
                    str = null;
                }
            }
            dVarD0.close();
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(ItineraryCacheDao_Impl itineraryCacheDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        itineraryCacheDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<ItineraryGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.l() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.u1
                public final Object invoke(Object obj) {
                    return ItineraryCacheDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `itinerary_guest_id`,`role` FROM `itinerary_guest_role` WHERE `itinerary_guest_id` IN (");
        m9.s.a(sb, _map.l());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarD0 = _connection.D0(string);
        int iL = _map.l();
        int i = 1;
        for (int i2 = 0; i2 < iL; i2++) {
            dVarD0.f(i, _map.g(i2));
            i++;
        }
        try {
            int iC = m9.o.c(dVarD0, "itinerary_guest_id");
            if (iC == -1) {
                return;
            }
            while (dVarD0.B0()) {
                Set set = (Set) _map.d(dVarD0.getLong(iC));
                if (set != null) {
                    long j = dVarD0.getLong(0);
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(1) ? null : dVarD0.R1(1));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    set.add(new ItineraryGuestRoleEntity(j, securityStringWrapperStringToSecurityStringWrapper));
                }
            }
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(ItineraryCacheDao_Impl itineraryCacheDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        itineraryCacheDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cleanItineraryItems$lambda$0(String str, SecurityStringWrapper securityStringWrapper, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarD0.h(1);
            } else {
                dVarD0.U0(1, strSecurityStringWrapperToString);
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteItineraryItems$lambda$0(String str, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        int i = 1;
        try {
            if (list == null) {
                dVarD0.h(1);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString((SecurityStringWrapper) it.next());
                    if (strSecurityStringWrapperToString == null) {
                        dVarD0.h(i);
                    } else {
                        dVarD0.U0(i, strSecurityStringWrapperToString);
                    }
                    i++;
                }
            }
            dVarD0.B0();
            dVarD0.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f7 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:10:0x006b, B:12:0x0073, B:17:0x0083, B:19:0x0089, B:15:0x007c, B:21:0x0097, B:22:0x00a6, B:24:0x00ac, B:26:0x00b2, B:28:0x00b8, B:30:0x00be, B:32:0x00c4, B:34:0x00ca, B:36:0x00d0, B:38:0x00d6, B:40:0x00dc, B:42:0x00e2, B:44:0x00e8, B:46:0x00ee, B:51:0x0103, B:55:0x0110, B:59:0x0128, B:63:0x0140, B:67:0x0154, B:71:0x0168, B:75:0x017c, B:79:0x018b, B:83:0x019b, B:87:0x01af, B:91:0x01c3, B:95:0x01d7, B:99:0x01e7, B:100:0x01ee, B:105:0x01fd, B:107:0x020e, B:106:0x0209, B:103:0x01f7, B:98:0x01e3, B:94:0x01d3, B:90:0x01bf, B:86:0x01ab, B:82:0x0197, B:74:0x0178, B:70:0x0164, B:66:0x0150, B:62:0x013c, B:58:0x0124, B:54:0x010c, B:8:0x001b), top: B:113:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01fd A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:10:0x006b, B:12:0x0073, B:17:0x0083, B:19:0x0089, B:15:0x007c, B:21:0x0097, B:22:0x00a6, B:24:0x00ac, B:26:0x00b2, B:28:0x00b8, B:30:0x00be, B:32:0x00c4, B:34:0x00ca, B:36:0x00d0, B:38:0x00d6, B:40:0x00dc, B:42:0x00e2, B:44:0x00e8, B:46:0x00ee, B:51:0x0103, B:55:0x0110, B:59:0x0128, B:63:0x0140, B:67:0x0154, B:71:0x0168, B:75:0x017c, B:79:0x018b, B:83:0x019b, B:87:0x01af, B:91:0x01c3, B:95:0x01d7, B:99:0x01e7, B:100:0x01ee, B:105:0x01fd, B:107:0x020e, B:106:0x0209, B:103:0x01f7, B:98:0x01e3, B:94:0x01d3, B:90:0x01bf, B:86:0x01ab, B:82:0x0197, B:74:0x0178, B:70:0x0164, B:66:0x0150, B:62:0x013c, B:58:0x0124, B:54:0x010c, B:8:0x001b), top: B:113:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0209 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:10:0x006b, B:12:0x0073, B:17:0x0083, B:19:0x0089, B:15:0x007c, B:21:0x0097, B:22:0x00a6, B:24:0x00ac, B:26:0x00b2, B:28:0x00b8, B:30:0x00be, B:32:0x00c4, B:34:0x00ca, B:36:0x00d0, B:38:0x00d6, B:40:0x00dc, B:42:0x00e2, B:44:0x00e8, B:46:0x00ee, B:51:0x0103, B:55:0x0110, B:59:0x0128, B:63:0x0140, B:67:0x0154, B:71:0x0168, B:75:0x017c, B:79:0x018b, B:83:0x019b, B:87:0x01af, B:91:0x01c3, B:95:0x01d7, B:99:0x01e7, B:100:0x01ee, B:105:0x01fd, B:107:0x020e, B:106:0x0209, B:103:0x01f7, B:98:0x01e3, B:94:0x01d3, B:90:0x01bf, B:86:0x01ab, B:82:0x0197, B:74:0x0178, B:70:0x0164, B:66:0x0150, B:62:0x013c, B:58:0x0124, B:54:0x010c, B:8:0x001b), top: B:113:0x000d }] */
    public static final List getAllItineraryItems$lambda$0(String str, SecurityStringWrapper securityStringWrapper, ItineraryCacheDao_Impl itineraryCacheDao_Impl, q9.b bVar) {
        int i;
        ItineraryItemEntity itineraryItemEntity;
        String strR1;
        Set<ItineraryGuestWrapper> linkedHashSet;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarD0.h(1);
            } else {
                dVarD0.U0(1, strSecurityStringWrapperToString);
            }
            int iD = m9.o.d(dVarD0, "id");
            int iD2 = m9.o.d(dVarD0, "user_swid");
            int iD3 = m9.o.d(dVarD0, "entity_status");
            int iD4 = m9.o.d(dVarD0, "last_update");
            int iD5 = m9.o.d(dVarD0, "owner_id");
            int iD6 = m9.o.d(dVarD0, "type");
            int iD7 = m9.o.d(dVarD0, "manageable");
            int iD8 = m9.o.d(dVarD0, "start_date_time");
            int iD9 = m9.o.d(dVarD0, "end_date_time");
            int iD10 = m9.o.d(dVarD0, "party_mix");
            int iD11 = m9.o.d(dVarD0, "asset");
            int iD12 = m9.o.d(dVarD0, "links");
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                if (!dVarD0.B0()) {
                    break;
                }
                String strR2 = dVarD0.isNull(iD) ? null : dVarD0.R1(iD);
                if (strR2 != null && !aVar.containsKey(strR2)) {
                    aVar.put(strR2, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i2 = iD12;
            dVarD0.reset();
            itineraryCacheDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                    i = i2;
                    if (dVarD0.isNull(i)) {
                        itineraryItemEntity = null;
                    }
                    if (dVarD0.isNull(iD)) {
                        strR1 = null;
                    } else {
                        strR1 = dVarD0.R1(iD);
                    }
                    if (strR1 != null) {
                        Object value = MapsKt.getValue(aVar, strR1);
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        linkedHashSet = (Set) value;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    ItineraryItemWrapper itineraryItemWrapper = new ItineraryItemWrapper();
                    itineraryItemWrapper.setItineraryItem(itineraryItemEntity);
                    itineraryItemWrapper.setGuests(linkedHashSet);
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(itineraryItemWrapper);
                    iD3 = iD3;
                    i2 = i;
                    arrayList = arrayList2;
                    iD4 = iD4;
                    iD2 = iD2;
                } else {
                    i = i2;
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper, CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3)));
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4)));
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5)));
                itineraryItemEntity.setType(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6));
                itineraryItemEntity.setManageable(((int) dVarD0.getLong(iD7)) != 0);
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8)));
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9)));
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(dVarD0.isNull(iD10) ? null : dVarD0.R1(iD10)));
                itineraryItemEntity.setAsset(dVarD0.isNull(iD11) ? null : dVarD0.R1(iD11));
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(dVarD0.isNull(i) ? null : dVarD0.R1(i)));
                if (dVarD0.isNull(iD)) {
                    strR1 = null;
                } else {
                    strR1 = dVarD0.R1(iD);
                }
                if (strR1 != null) {
                    Object value2 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    linkedHashSet = (Set) value2;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                ItineraryItemWrapper itineraryItemWrapper2 = new ItineraryItemWrapper();
                itineraryItemWrapper2.setItineraryItem(itineraryItemEntity);
                itineraryItemWrapper2.setGuests(linkedHashSet);
                ArrayList arrayList3 = arrayList;
                arrayList3.add(itineraryItemWrapper2);
                iD3 = iD3;
                i2 = i;
                arrayList = arrayList3;
                iD4 = iD4;
                iD2 = iD2;
            }
            return arrayList;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x01f4 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0079, B:16:0x0081, B:21:0x0091, B:23:0x0097, B:19:0x008a, B:25:0x00a5, B:27:0x00b5, B:29:0x00bb, B:31:0x00c1, B:33:0x00c7, B:35:0x00cd, B:37:0x00d3, B:39:0x00d9, B:41:0x00df, B:43:0x00e5, B:45:0x00eb, B:47:0x00f1, B:49:0x00f7, B:54:0x0106, B:58:0x0113, B:62:0x0129, B:66:0x013f, B:70:0x0153, B:74:0x0167, B:78:0x017b, B:82:0x0188, B:86:0x0198, B:90:0x01ac, B:94:0x01c0, B:98:0x01d4, B:102:0x01e4, B:103:0x01eb, B:108:0x01fb, B:110:0x020c, B:109:0x0207, B:106:0x01f4, B:101:0x01e0, B:97:0x01d0, B:93:0x01bc, B:89:0x01a8, B:85:0x0194, B:77:0x0177, B:73:0x0163, B:69:0x014f, B:65:0x013b, B:61:0x0125, B:57:0x010f, B:12:0x0029, B:8:0x001b), top: B:116:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01fb A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0079, B:16:0x0081, B:21:0x0091, B:23:0x0097, B:19:0x008a, B:25:0x00a5, B:27:0x00b5, B:29:0x00bb, B:31:0x00c1, B:33:0x00c7, B:35:0x00cd, B:37:0x00d3, B:39:0x00d9, B:41:0x00df, B:43:0x00e5, B:45:0x00eb, B:47:0x00f1, B:49:0x00f7, B:54:0x0106, B:58:0x0113, B:62:0x0129, B:66:0x013f, B:70:0x0153, B:74:0x0167, B:78:0x017b, B:82:0x0188, B:86:0x0198, B:90:0x01ac, B:94:0x01c0, B:98:0x01d4, B:102:0x01e4, B:103:0x01eb, B:108:0x01fb, B:110:0x020c, B:109:0x0207, B:106:0x01f4, B:101:0x01e0, B:97:0x01d0, B:93:0x01bc, B:89:0x01a8, B:85:0x0194, B:77:0x0177, B:73:0x0163, B:69:0x014f, B:65:0x013b, B:61:0x0125, B:57:0x010f, B:12:0x0029, B:8:0x001b), top: B:116:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0207 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0079, B:16:0x0081, B:21:0x0091, B:23:0x0097, B:19:0x008a, B:25:0x00a5, B:27:0x00b5, B:29:0x00bb, B:31:0x00c1, B:33:0x00c7, B:35:0x00cd, B:37:0x00d3, B:39:0x00d9, B:41:0x00df, B:43:0x00e5, B:45:0x00eb, B:47:0x00f1, B:49:0x00f7, B:54:0x0106, B:58:0x0113, B:62:0x0129, B:66:0x013f, B:70:0x0153, B:74:0x0167, B:78:0x017b, B:82:0x0188, B:86:0x0198, B:90:0x01ac, B:94:0x01c0, B:98:0x01d4, B:102:0x01e4, B:103:0x01eb, B:108:0x01fb, B:110:0x020c, B:109:0x0207, B:106:0x01f4, B:101:0x01e0, B:97:0x01d0, B:93:0x01bc, B:89:0x01a8, B:85:0x0194, B:77:0x0177, B:73:0x0163, B:69:0x014f, B:65:0x013b, B:61:0x0125, B:57:0x010f, B:12:0x0029, B:8:0x001b), top: B:116:0x000d }] */
    public static final ItineraryItemWrapper getItineraryItemById$lambda$0(String str, SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, ItineraryCacheDao_Impl itineraryCacheDao_Impl, q9.b bVar) {
        ItineraryItemWrapper itineraryItemWrapper;
        int i;
        ItineraryItemEntity itineraryItemEntity;
        String strR1;
        Set<ItineraryGuestWrapper> linkedHashSet;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarD0.h(1);
            } else {
                dVarD0.U0(1, strSecurityStringWrapperToString);
            }
            String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper2);
            if (strSecurityStringWrapperToString2 == null) {
                dVarD0.h(2);
            } else {
                dVarD0.U0(2, strSecurityStringWrapperToString2);
            }
            int iD = m9.o.d(dVarD0, "id");
            int iD2 = m9.o.d(dVarD0, "user_swid");
            int iD3 = m9.o.d(dVarD0, "entity_status");
            int iD4 = m9.o.d(dVarD0, "last_update");
            int iD5 = m9.o.d(dVarD0, "owner_id");
            int iD6 = m9.o.d(dVarD0, "type");
            int iD7 = m9.o.d(dVarD0, "manageable");
            int iD8 = m9.o.d(dVarD0, "start_date_time");
            int iD9 = m9.o.d(dVarD0, "end_date_time");
            int iD10 = m9.o.d(dVarD0, "party_mix");
            int iD11 = m9.o.d(dVarD0, "asset");
            int iD12 = m9.o.d(dVarD0, "links");
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                itineraryItemWrapper = null;
                if (!dVarD0.B0()) {
                    break;
                }
                String strR2 = dVarD0.isNull(iD) ? null : dVarD0.R1(iD);
                if (strR2 != null && !aVar.containsKey(strR2)) {
                    aVar.put(strR2, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i2 = iD12;
            dVarD0.reset();
            itineraryCacheDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            if (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                    i = i2;
                    if (dVarD0.isNull(i)) {
                        itineraryItemEntity = null;
                    }
                    strR1 = dVarD0.isNull(iD) ? null : dVarD0.R1(iD);
                    if (strR1 != null) {
                        Object value = MapsKt.getValue(aVar, strR1);
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        linkedHashSet = (Set) value;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    ItineraryItemWrapper itineraryItemWrapper2 = new ItineraryItemWrapper();
                    itineraryItemWrapper2.setItineraryItem(itineraryItemEntity);
                    itineraryItemWrapper2.setGuests(linkedHashSet);
                    itineraryItemWrapper = itineraryItemWrapper2;
                } else {
                    i = i2;
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper, CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3)));
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4)));
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5)));
                itineraryItemEntity.setType(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6));
                itineraryItemEntity.setManageable(((int) dVarD0.getLong(iD7)) != 0);
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8)));
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9)));
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(dVarD0.isNull(iD10) ? null : dVarD0.R1(iD10)));
                itineraryItemEntity.setAsset(dVarD0.isNull(iD11) ? null : dVarD0.R1(iD11));
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(dVarD0.isNull(i) ? null : dVarD0.R1(i)));
                strR1 = dVarD0.isNull(iD) ? null : dVarD0.R1(iD);
                if (strR1 != null) {
                    Object value2 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    linkedHashSet = (Set) value2;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                ItineraryItemWrapper itineraryItemWrapper3 = new ItineraryItemWrapper();
                itineraryItemWrapper3.setItineraryItem(itineraryItemEntity);
                itineraryItemWrapper3.setGuests(linkedHashSet);
                itineraryItemWrapper = itineraryItemWrapper3;
            }
            return itineraryItemWrapper;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertItems$lambda$0(ItineraryCacheDao_Impl itineraryCacheDao_Impl, ItineraryItemEntity itineraryItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        itineraryCacheDao_Impl.__insertAdapterOfItineraryItemEntity.insert(bVar, itineraryItemEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertItineraryGuest$lambda$0(ItineraryCacheDao_Impl itineraryCacheDao_Impl, ItineraryGuestEntity itineraryGuestEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return itineraryCacheDao_Impl.__insertAdapterOfItineraryGuestEntity.insertAndReturnId(bVar, itineraryGuestEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertItineraryGuestRoles$lambda$0(ItineraryCacheDao_Impl itineraryCacheDao_Impl, ItineraryGuestRoleEntity itineraryGuestRoleEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        itineraryCacheDao_Impl.__insertAdapterOfItineraryGuestRoleEntity.insert(bVar, itineraryGuestRoleEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateEntityStatus$lambda$0(String str, EntityStatus entityStatus, Date date, SecurityStringWrapper securityStringWrapper, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            String strEntityStatusToString = CommonTypesConverter.entityStatusToString(entityStatus);
            if (strEntityStatusToString == null) {
                dVarD0.h(1);
            } else {
                dVarD0.U0(1, strEntityStatusToString);
            }
            String strDateToString = CommonTypesConverter.dateToString(date);
            if (strDateToString == null) {
                dVarD0.h(2);
            } else {
                dVarD0.U0(2, strDateToString);
            }
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarD0.h(3);
            } else {
                dVarD0.U0(3, strSecurityStringWrapperToString);
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateEntityStatus$lambda$1(String str, EntityStatus entityStatus, Date date, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            String strEntityStatusToString = CommonTypesConverter.entityStatusToString(entityStatus);
            if (strEntityStatusToString == null) {
                dVarD0.h(1);
            } else {
                dVarD0.U0(1, strEntityStatusToString);
            }
            String strDateToString = CommonTypesConverter.dateToString(date);
            if (strDateToString == null) {
                dVarD0.h(2);
            } else {
                dVarD0.U0(2, strDateToString);
            }
            int i = 3;
            if (list == null) {
                dVarD0.h(3);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString((SecurityStringWrapper) it.next());
                    if (strSecurityStringWrapperToString == null) {
                        dVarD0.h(i);
                    } else {
                        dVarD0.U0(i, strSecurityStringWrapperToString);
                    }
                    i++;
                }
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao
    public void cleanItineraryItems(@Nullable final SecurityStringWrapper swid) {
        final String str = "DELETE FROM itinerary_item WHERE user_swid != ?";
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.q1
            public final Object invoke(Object obj) {
                return ItineraryCacheDao_Impl.cleanItineraryItems$lambda$0(str, swid, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao
    public void deleteItineraryItems(@Nullable final List<SecurityStringWrapper> ids) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM itinerary_item WHERE id in (");
        m9.s.a(sb, ids == null ? 1 : ids.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.o1
            public final Object invoke(Object obj) {
                return ItineraryCacheDao_Impl.deleteItineraryItems$lambda$0(string, ids, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao
    @Nullable
    public List<ItineraryItemWrapper> getAllItineraryItems(@Nullable final SecurityStringWrapper userSwid) {
        final String str = "SELECT * FROM itinerary_item WHERE user_swid = ?";
        return (List) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.s1
            public final Object invoke(Object obj) {
                return ItineraryCacheDao_Impl.getAllItineraryItems$lambda$0(str, userSwid, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao
    @Nullable
    public ItineraryItemWrapper getItineraryItemById(@Nullable final SecurityStringWrapper userSwid, @Nullable final SecurityStringWrapper planId) {
        final String str = "SELECT * FROM itinerary_item WHERE user_swid = ? AND id = ?";
        return (ItineraryItemWrapper) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.m1
            public final Object invoke(Object obj) {
                return ItineraryCacheDao_Impl.getItineraryItemById$lambda$0(str, userSwid, planId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao
    public void insertItems(@Nullable final ItineraryItemEntity itineraryItemEntities) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.y1
            public final Object invoke(Object obj) {
                return ItineraryCacheDao_Impl.insertItems$lambda$0(this.a, itineraryItemEntities, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao
    public long insertItineraryGuest(@Nullable final ItineraryGuestEntity itineraryGuestEntities) {
        return ((Number) m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.p1
            public final Object invoke(Object obj) {
                return Long.valueOf(ItineraryCacheDao_Impl.insertItineraryGuest$lambda$0(this.a, itineraryGuestEntities, (q9.b) obj));
            }
        })).longValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao
    public void insertItineraryGuestRoles(@Nullable final ItineraryGuestRoleEntity list) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.z1
            public final Object invoke(Object obj) {
                return ItineraryCacheDao_Impl.insertItineraryGuestRoles$lambda$0(this.a, list, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao
    public void updateEntityStatus(@Nullable final SecurityStringWrapper id, @Nullable final EntityStatus entityStatus, @Nullable final Date lastUpdate) {
        final String str = "UPDATE itinerary_item SET entity_status = ?,last_update = ? WHERE id = ?";
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.r1
            public final Object invoke(Object obj) {
                return ItineraryCacheDao_Impl.updateEntityStatus$lambda$0(str, entityStatus, lastUpdate, id, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheDao
    public void updateEntityStatus(@Nullable final List<SecurityStringWrapper> ids, @Nullable final EntityStatus entityStatus, @Nullable final Date lastUpdate) {
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE itinerary_item SET entity_status = ");
        sb.append("?");
        sb.append(",last_update = ");
        sb.append("?");
        sb.append(" WHERE id in (");
        m9.s.a(sb, ids == null ? 1 : ids.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.t1
            public final Object invoke(Object obj) {
                return ItineraryCacheDao_Impl.updateEntityStatus$lambda$1(string, entityStatus, lastUpdate, ids, (q9.b) obj);
            }
        });
    }
}
