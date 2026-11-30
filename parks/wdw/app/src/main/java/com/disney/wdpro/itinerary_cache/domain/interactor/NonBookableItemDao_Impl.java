package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.GuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryFacilityItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.NonBookableItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.NonBookableItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/NonBookableItemDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/NonBookableItemDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/a;", "", "", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "_map", "", "__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GuestWrapper;", "__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper", "Landroidx/collection/b0;", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;", "__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryGuestWrapper;", "__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/NonBookableItemEntity;", "nonBookableItemEntity", "insertNonBookableItemEntity", "(Lcom/disney/wdpro/itinerary_cache/model/entity/NonBookableItemEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;", "deleteStatus", "", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/NonBookableItemWrapper;", "getAllNonBookableItems", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Ljava/util/List;", ItineraryCacheNewRelicUtils.ATTRIBUTE_ITINERARY_ID, "getNonBookableItem", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/NonBookableItemWrapper;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfNonBookableItemEntity", "Landroidx/room/j;", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NonBookableItemDao_Impl implements NonBookableItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<NonBookableItemEntity> __insertAdapterOfNonBookableItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/NonBookableItemDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public NonBookableItemDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfNonBookableItemEntity = new androidx.room.j<NonBookableItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.NonBookableItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `non_bookable_item` (`itinerary_id`,`sub_type`,`entitlement_name`,`mobile_order_available`) VALUES (?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, NonBookableItemEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getItineraryId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.R0(1, strSecurityStringWrapperToString);
                }
                String subType = entity.getSubType();
                if (subType == null) {
                    statement.h(2);
                } else {
                    statement.R0(2, subType);
                }
                String entitlementName = entity.getEntitlementName();
                if (entitlementName == null) {
                    statement.h(3);
                } else {
                    statement.R0(3, entitlementName);
                }
                statement.f(4, entity.isMobileOrderAvailable() ? 1L : 0L);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.m3
                public final Object invoke(Object obj) {
                    return NonBookableItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            dVarC0.R0(i3, (String) it.next());
            i3++;
        }
        try {
            int iC = m9.o.c(dVarC0, "id");
            if (iC == -1) {
                return;
            }
            androidx.collection.a<String, Set<GuestIdentifierEntity>> aVar = new androidx.collection.a<>();
            androidx.collection.a<String, Set<GuestRelationshipEntity>> aVar2 = new androidx.collection.a<>();
            while (true) {
                i = 0;
                if (!dVarC0.A0()) {
                    break;
                }
                String strL1 = dVarC0.isNull(0) ? null : dVarC0.L1(0);
                if (strL1 != null && !aVar.containsKey(strL1)) {
                    aVar.put(strL1, new LinkedHashSet());
                }
                String strL2 = dVarC0.isNull(0) ? null : dVarC0.L1(0);
                if (strL2 != null && !aVar2.containsKey(strL2)) {
                    aVar2.put(strL2, new LinkedHashSet());
                }
            }
            dVarC0.reset();
            __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(_connection, aVar);
            __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(_connection, aVar2);
            while (dVarC0.A0()) {
                Set set = (Set) _map.get(dVarC0.L1(iC));
                if (set != null) {
                    if (dVarC0.isNull(i) && dVarC0.isNull(i2) && dVarC0.isNull(2) && dVarC0.isNull(3) && dVarC0.isNull(4) && dVarC0.isNull(5) && dVarC0.isNull(6) && dVarC0.isNull(7) && dVarC0.isNull(8) && dVarC0.isNull(9) && dVarC0.isNull(10) && dVarC0.isNull(11) && dVarC0.isNull(12) && dVarC0.isNull(13) && dVarC0.isNull(14) && dVarC0.isNull(15) && dVarC0.isNull(16) && dVarC0.isNull(17) && dVarC0.isNull(18)) {
                        guestEntity = null;
                    } else {
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(0) ? null : dVarC0.L1(0));
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                        guestEntity = new GuestEntity(securityStringWrapperStringToSecurityStringWrapper, dVarC0.isNull(i2) ? null : dVarC0.L1(i2));
                        guestEntity.setSwid(CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(2) ? null : dVarC0.L1(2)));
                        guestEntity.setGuid(CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(3) ? null : dVarC0.L1(3)));
                        guestEntity.setAgeGroup(CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(4) ? null : dVarC0.L1(4)));
                        guestEntity.setProfileHref(dVarC0.isNull(5) ? null : dVarC0.L1(5));
                        guestEntity.setFirstName(CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(6) ? null : dVarC0.L1(6)));
                        guestEntity.setLastName(CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(7) ? null : dVarC0.L1(7)));
                        guestEntity.setAvatarId(dVarC0.isNull(8) ? null : dVarC0.L1(8));
                        guestEntity.setGuestId(dVarC0.isNull(9) ? null : dVarC0.L1(9));
                        guestEntity.setGroupId(dVarC0.isNull(10) ? null : dVarC0.L1(10));
                        guestEntity.setAccessClassification(GuestConverter.stringToAccessClassificationType(dVarC0.isNull(11) ? null : dVarC0.L1(11)));
                        guestEntity.setGroupClassification(GuestConverter.stringToGroupClassificationType(dVarC0.isNull(12) ? null : dVarC0.L1(12)));
                        guestEntity.setGroupClassificationDescription(dVarC0.isNull(13) ? null : dVarC0.L1(13));
                        guestEntity.setAge((int) dVarC0.getLong(14));
                        guestEntity.setGuestType(dVarC0.isNull(15) ? null : dVarC0.L1(15));
                        guestEntity.setAvatar(GuestConverter.stringToAvatar(dVarC0.isNull(16) ? null : dVarC0.L1(16)));
                        guestEntity.setEmails(GuestConverter.stringToEmails(dVarC0.isNull(17) ? null : dVarC0.L1(17)));
                        guestEntity.setPhones(GuestConverter.stringToPhones(dVarC0.isNull(18) ? null : dVarC0.L1(18)));
                    }
                    String strL3 = dVarC0.isNull(0) ? null : dVarC0.L1(0);
                    if (strL3 != null) {
                        Object value = MapsKt.getValue(aVar, strL3);
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        linkedHashSet = (Set) value;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    String strL4 = dVarC0.isNull(0) ? null : dVarC0.L1(0);
                    if (strL4 != null) {
                        Object value2 = MapsKt.getValue(aVar2, strL4);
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
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(NonBookableItemDao_Impl nonBookableItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        nonBookableItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestIdentifierEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.l3
                public final Object invoke(Object obj) {
                    return NonBookableItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "guest_id");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                Set set = (Set) _map.get(dVarC0.L1(iC));
                if (set != null) {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(0) ? null : dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    set.add(new GuestIdentifierEntity(securityStringWrapperStringToSecurityStringWrapper, dVarC0.L1(1), dVarC0.L1(2)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(NonBookableItemDao_Impl nonBookableItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        nonBookableItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestRelationshipEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.s3
                public final Object invoke(Object obj) {
                    return NonBookableItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            dVarC0.R0(i, (String) it.next());
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "guest_id");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                Set set = (Set) _map.get(dVarC0.L1(iC));
                if (set != null) {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(0) ? null : dVarC0.L1(0));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    set.add(new GuestRelationshipEntity(securityStringWrapperStringToSecurityStringWrapper, dVarC0.L1(1)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(NonBookableItemDao_Impl nonBookableItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        nonBookableItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(bVar, aVar);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.o3
                public final Object invoke(Object obj) {
                    return NonBookableItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
        q9.d dVarC0 = _connection.C0(string);
        Iterator it = setKeySet.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            dVarC0.R0(i3, (String) it.next());
            i3++;
        }
        try {
            int iC = m9.o.c(dVarC0, "itinerary_id");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.a<String, Set<GuestWrapper>> aVar = new androidx.collection.a<>();
            int i4 = 0;
            String str = null;
            androidx.collection.b0<Set<ItineraryGuestRoleEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                String strL1 = dVarC0.isNull(1) ? null : dVarC0.L1(1);
                if (strL1 != null && !aVar.containsKey(strL1)) {
                    aVar.put(strL1, new LinkedHashSet());
                }
                Long lValueOf = dVarC0.isNull(0) ? null : Long.valueOf(dVarC0.getLong(0));
                if (lValueOf != null && !b0Var.c(lValueOf.longValue())) {
                    b0Var.h(lValueOf.longValue(), new LinkedHashSet());
                }
            }
            dVarC0.reset();
            __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(_connection, aVar);
            __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(_connection, b0Var);
            while (dVarC0.A0()) {
                String strL2 = dVarC0.isNull(iC) ? str : dVarC0.L1(iC);
                if (strL2 != null && (set = (Set) _map.get(strL2)) != null) {
                    if (dVarC0.isNull(i4) && dVarC0.isNull(i2) && dVarC0.isNull(2) && dVarC0.isNull(3) && dVarC0.isNull(4) && dVarC0.isNull(5) && dVarC0.isNull(6) && dVarC0.isNull(7) && dVarC0.isNull(8) && dVarC0.isNull(9) && dVarC0.isNull(10) && dVarC0.isNull(11) && dVarC0.isNull(12)) {
                        i = i2;
                        itineraryGuestEntity = null;
                    } else {
                        itineraryGuestEntity = new ItineraryGuestEntity(CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(i2) ? null : dVarC0.L1(i2)), CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(2) ? null : dVarC0.L1(2)));
                        itineraryGuestEntity.setId(dVarC0.getLong(0));
                        itineraryGuestEntity.setRedeemable(((int) dVarC0.getLong(3)) != 0);
                        itineraryGuestEntity.setRedemptionsAllowed(CommonTypesConverter.integerToSecurityIntegerWrapper(dVarC0.isNull(4) ? null : dVarC0.L1(4)));
                        itineraryGuestEntity.setRedemptionsRemaining(CommonTypesConverter.integerToSecurityIntegerWrapper(dVarC0.isNull(5) ? null : dVarC0.L1(5)));
                        itineraryGuestEntity.setEntitlementId(dVarC0.isNull(6) ? null : dVarC0.L1(6));
                        itineraryGuestEntity.setOrderId(dVarC0.isNull(7) ? null : dVarC0.L1(7));
                        itineraryGuestEntity.setItemId(dVarC0.isNull(8) ? null : dVarC0.L1(8));
                        itineraryGuestEntity.setMepSerialNumber(dVarC0.isNull(9) ? null : dVarC0.L1(9));
                        itineraryGuestEntity.setBookingId(dVarC0.isNull(10) ? null : dVarC0.L1(10));
                        itineraryGuestEntity.setModifiable(((int) dVarC0.getLong(11)) != 0);
                        itineraryGuestEntity.setCancellable(((int) dVarC0.getLong(12)) != 0);
                        i = 1;
                    }
                    String strL3 = dVarC0.isNull(i) ? null : dVarC0.L1(i);
                    if (strL3 != null) {
                        Object value = MapsKt.getValue(aVar, strL3);
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        linkedHashSet = (Set) value;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    Long lValueOf2 = dVarC0.isNull(0) ? null : Long.valueOf(dVarC0.getLong(0));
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
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(NonBookableItemDao_Impl nonBookableItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        nonBookableItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<ItineraryGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.n3
                public final Object invoke(Object obj) {
                    return NonBookableItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `itinerary_guest_id`,`role` FROM `itinerary_guest_role` WHERE `itinerary_guest_id` IN (");
        m9.s.a(sb, _map.m());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarC0 = _connection.C0(string);
        int iM = _map.m();
        int i = 1;
        for (int i2 = 0; i2 < iM; i2++) {
            dVarC0.f(i, _map.g(i2));
            i++;
        }
        try {
            int iC = m9.o.c(dVarC0, "itinerary_guest_id");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                Set set = (Set) _map.d(dVarC0.getLong(iC));
                if (set != null) {
                    long j = dVarC0.getLong(0);
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(1) ? null : dVarC0.L1(1));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    set.add(new ItineraryGuestRoleEntity(j, securityStringWrapperStringToSecurityStringWrapper));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(NonBookableItemDao_Impl nonBookableItemDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        nonBookableItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0255  */
    /* JADX WARN: Code duplicated, block: B:101:0x0258 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0269  */
    /* JADX WARN: Code duplicated, block: B:105:0x026c A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:108:0x027d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0280 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0291  */
    /* JADX WARN: Code duplicated, block: B:113:0x0294 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:120:0x02af  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b2 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c6 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:129:0x02da A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ee A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:137:0x02fe A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0311 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0319 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0323 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:147:0x032d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0337 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0341 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:153:0x034b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0355 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:157:0x035f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0369  */
    /* JADX WARN: Code duplicated, block: B:160:0x036b  */
    /* JADX WARN: Code duplicated, block: B:169:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:170:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:171:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:174:0x03db  */
    /* JADX WARN: Code duplicated, block: B:176:0x03e0 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:179:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f5 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:183:0x040a  */
    /* JADX WARN: Code duplicated, block: B:184:0x040d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:187:0x041a  */
    /* JADX WARN: Code duplicated, block: B:188:0x041d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:191:0x042a  */
    /* JADX WARN: Code duplicated, block: B:192:0x042d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:195:0x043a  */
    /* JADX WARN: Code duplicated, block: B:196:0x043d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:199:0x044a  */
    /* JADX WARN: Code duplicated, block: B:200:0x044d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:203:0x045a  */
    /* JADX WARN: Code duplicated, block: B:204:0x045d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:207:0x046a  */
    /* JADX WARN: Code duplicated, block: B:208:0x046d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:211:0x047a  */
    /* JADX WARN: Code duplicated, block: B:212:0x047d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:216:0x048a  */
    /* JADX WARN: Code duplicated, block: B:217:0x048d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0493 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:220:0x04a3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0223  */
    /* JADX WARN: Code duplicated, block: B:92:0x0228 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:95:0x023a  */
    /* JADX WARN: Code duplicated, block: B:97:0x023f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e9, B:16:0x00f1, B:21:0x0103, B:23:0x0109, B:19:0x00fc, B:25:0x011b, B:26:0x012c, B:28:0x0132, B:31:0x013a, B:33:0x0140, B:35:0x0146, B:56:0x01a0, B:58:0x01a6, B:60:0x01ac, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c4, B:70:0x01ca, B:72:0x01d2, B:74:0x01da, B:76:0x01e4, B:78:0x01ee, B:88:0x021d, B:93:0x022d, B:98:0x0244, B:102:0x025c, B:106:0x0270, B:110:0x0284, B:114:0x0298, B:118:0x02a6, B:122:0x02b6, B:126:0x02ca, B:130:0x02de, B:134:0x02f2, B:138:0x0302, B:139:0x030b, B:141:0x0311, B:143:0x0319, B:145:0x0323, B:147:0x032d, B:149:0x0337, B:151:0x0341, B:153:0x034b, B:155:0x0355, B:157:0x035f, B:172:0x03d5, B:177:0x03e5, B:181:0x03f9, B:185:0x0411, B:189:0x0421, B:193:0x0431, B:197:0x0441, B:201:0x0451, B:205:0x0461, B:209:0x0471, B:213:0x0481, B:214:0x0484, B:219:0x0493, B:221:0x04ac, B:220:0x04a3, B:217:0x048d, B:212:0x047d, B:208:0x046d, B:204:0x045d, B:200:0x044d, B:196:0x043d, B:192:0x042d, B:188:0x041d, B:184:0x040d, B:180:0x03f5, B:176:0x03e0, B:137:0x02fe, B:133:0x02ee, B:129:0x02da, B:125:0x02c6, B:121:0x02b2, B:113:0x0294, B:109:0x0280, B:105:0x026c, B:101:0x0258, B:97:0x023f, B:92:0x0228, B:39:0x0155, B:43:0x0162, B:47:0x017d, B:51:0x018d, B:55:0x019d, B:50:0x0189, B:46:0x0179, B:42:0x015e, B:12:0x002b, B:8:0x001d), top: B:231:0x000d }] */
    public static final List getAllNonBookableItems$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, NonBookableItemDao_Impl nonBookableItemDao_Impl, q9.b bVar) throws Throwable {
        q9.d dVar;
        NonBookableItemEntity nonBookableItemEntity;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList;
        int i7;
        ItineraryItemEntity itineraryItemEntity;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        ItineraryFacilityItemEntity itineraryFacilityItemEntity;
        String strL1;
        Map map;
        Set<ItineraryGuestWrapper> linkedHashSet;
        String strL2;
        String strL3;
        String strL4;
        String strL5;
        String strL6;
        String strL7;
        String strL8;
        String strL9;
        String strL10;
        String strL11;
        String strL12;
        String strL13;
        String strL14;
        String strL15;
        String strL16;
        String strL17;
        boolean z;
        String strL18;
        String strL19;
        String strL20;
        String strL21;
        String strL22;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarC0.h(1);
            } else {
                dVarC0.R0(1, strSecurityStringWrapperToString);
            }
            String strEntityStatusToString = CommonTypesConverter.entityStatusToString(entityStatus);
            if (strEntityStatusToString == null) {
                dVarC0.h(2);
            } else {
                dVarC0.R0(2, strEntityStatusToString);
            }
            int iD = m9.o.d(dVarC0, "itinerary_id");
            int iD2 = m9.o.d(dVarC0, "sub_type");
            int iD3 = m9.o.d(dVarC0, "entitlement_name");
            int iD4 = m9.o.d(dVarC0, "mobile_order_available");
            int iD5 = m9.o.d(dVarC0, "id");
            int iD6 = m9.o.d(dVarC0, "user_swid");
            int iD7 = m9.o.d(dVarC0, "entity_status");
            int iD8 = m9.o.d(dVarC0, "last_update");
            int iD9 = m9.o.d(dVarC0, "owner_id");
            int iD10 = m9.o.d(dVarC0, "type");
            int iD11 = m9.o.d(dVarC0, "manageable");
            int iD12 = m9.o.d(dVarC0, "start_date_time");
            int iD13 = m9.o.d(dVarC0, "end_date_time");
            int iD14 = m9.o.d(dVarC0, "party_mix");
            int iD15 = m9.o.d(dVarC0, "asset");
            int iD16 = m9.o.d(dVarC0, OTUXParamsKeys.OT_UX_LINKS);
            int iD17 = m9.o.d(dVarC0, "facility_itinerary_id");
            int iD18 = m9.o.d(dVarC0, "facility_id");
            int iD19 = m9.o.d(dVarC0, "facility_name");
            int iD20 = m9.o.d(dVarC0, "facility_avatar_url");
            int iD21 = m9.o.d(dVarC0, "land");
            int iD22 = m9.o.d(dVarC0, "location");
            int iD23 = m9.o.d(dVarC0, "resort_area");
            int iD24 = m9.o.d(dVarC0, "resort_check_in_time");
            int iD25 = m9.o.d(dVarC0, "resort_check_out_time");
            int iD26 = m9.o.d(dVarC0, "dine_event");
            Map aVar = new androidx.collection.a();
            while (true) {
                if (!dVarC0.A0()) {
                    break;
                }
                iD13 = iD13;
                String strL23 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                if (strL23 != null && !aVar.containsKey(strL23)) {
                    aVar.put(strL23, new LinkedHashSet());
                    iD12 = iD12;
                }
                dVar.close();
                throw th;
            }
            int i25 = iD12;
            int i26 = iD13;
            dVarC0.reset();
            nonBookableItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            ArrayList arrayList2 = new ArrayList();
            while (dVarC0.A0()) {
                if (dVarC0.isNull(iD) && dVarC0.isNull(iD2) && dVarC0.isNull(iD3) && dVarC0.isNull(iD4)) {
                    nonBookableItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD) ? null : dVarC0.L1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    nonBookableItemEntity = new NonBookableItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    nonBookableItemEntity.setSubType(dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2));
                    nonBookableItemEntity.setEntitlementName(dVarC0.isNull(iD3) ? null : dVarC0.L1(iD3));
                    nonBookableItemEntity.setMobileOrderAvailable(((int) dVarC0.getLong(iD4)) != 0);
                }
                try {
                    if (dVarC0.isNull(iD5) && dVarC0.isNull(iD6) && dVarC0.isNull(iD7) && dVarC0.isNull(iD8) && dVarC0.isNull(iD9) && dVarC0.isNull(iD10) && dVarC0.isNull(iD11)) {
                        i2 = i25;
                        if (dVarC0.isNull(i2)) {
                            i = i26;
                            if (dVarC0.isNull(i)) {
                                i3 = iD4;
                                i4 = iD14;
                                if (dVarC0.isNull(i4)) {
                                    i5 = iD2;
                                    i6 = iD15;
                                    if (dVarC0.isNull(i6)) {
                                        arrayList = arrayList2;
                                        i7 = iD16;
                                        if (dVarC0.isNull(i7)) {
                                            itineraryItemEntity = null;
                                        }
                                        i8 = iD17;
                                        if (dVarC0.isNull(i8)) {
                                            i11 = iD18;
                                            if (dVarC0.isNull(i11)) {
                                                i9 = i7;
                                                i12 = iD19;
                                                if (dVarC0.isNull(i12)) {
                                                    i10 = iD7;
                                                    i13 = iD20;
                                                    if (dVarC0.isNull(i13)) {
                                                        i14 = i2;
                                                        i17 = iD21;
                                                        if (dVarC0.isNull(i17)) {
                                                            i15 = i;
                                                            i18 = iD22;
                                                            if (dVarC0.isNull(i18)) {
                                                                i16 = i4;
                                                                i19 = iD23;
                                                                if (dVarC0.isNull(i19)) {
                                                                    i20 = iD8;
                                                                    i21 = iD24;
                                                                    if (dVarC0.isNull(i21)) {
                                                                        iD9 = iD9;
                                                                        i22 = iD25;
                                                                        if (dVarC0.isNull(i22)) {
                                                                            iD10 = iD10;
                                                                            i23 = iD26;
                                                                            if (dVarC0.isNull(i23)) {
                                                                                i24 = i11;
                                                                                itineraryFacilityItemEntity = null;
                                                                            } else {
                                                                                if (dVarC0.isNull(i8)) {
                                                                                    strL2 = null;
                                                                                } else {
                                                                                    strL2 = dVarC0.L1(i8);
                                                                                }
                                                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                                                if (dVarC0.isNull(i11)) {
                                                                                    strL3 = null;
                                                                                } else {
                                                                                    strL3 = dVarC0.L1(i11);
                                                                                }
                                                                                i24 = i11;
                                                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                                                if (dVarC0.isNull(i12)) {
                                                                                    strL4 = null;
                                                                                } else {
                                                                                    strL4 = dVarC0.L1(i12);
                                                                                }
                                                                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                                                                if (dVarC0.isNull(i13)) {
                                                                                    strL5 = null;
                                                                                } else {
                                                                                    strL5 = dVarC0.L1(i13);
                                                                                }
                                                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                                                if (dVarC0.isNull(i17)) {
                                                                                    strL6 = null;
                                                                                } else {
                                                                                    strL6 = dVarC0.L1(i17);
                                                                                }
                                                                                itineraryFacilityItemEntity.setLand(strL6);
                                                                                if (dVarC0.isNull(i18)) {
                                                                                    strL7 = null;
                                                                                } else {
                                                                                    strL7 = dVarC0.L1(i18);
                                                                                }
                                                                                itineraryFacilityItemEntity.setLocation(strL7);
                                                                                if (dVarC0.isNull(i19)) {
                                                                                    strL8 = null;
                                                                                } else {
                                                                                    strL8 = dVarC0.L1(i19);
                                                                                }
                                                                                itineraryFacilityItemEntity.setResortArea(strL8);
                                                                                if (dVarC0.isNull(i21)) {
                                                                                    strL9 = null;
                                                                                } else {
                                                                                    strL9 = dVarC0.L1(i21);
                                                                                }
                                                                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                                                if (dVarC0.isNull(i22)) {
                                                                                    strL10 = null;
                                                                                } else {
                                                                                    strL10 = dVarC0.L1(i22);
                                                                                }
                                                                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                                                if (dVarC0.isNull(i23)) {
                                                                                    strL11 = null;
                                                                                } else {
                                                                                    strL11 = dVarC0.L1(i23);
                                                                                }
                                                                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (dVarC0.isNull(iD5)) {
                                                                    strL1 = null;
                                                                } else {
                                                                    strL1 = dVarC0.L1(iD5);
                                                                }
                                                                if (strL1 != null) {
                                                                    map = aVar;
                                                                    Object value = MapsKt.getValue(map, strL1);
                                                                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                                                    linkedHashSet = (Set) value;
                                                                } else {
                                                                    map = aVar;
                                                                    linkedHashSet = new LinkedHashSet<>();
                                                                }
                                                                NonBookableItemWrapper nonBookableItemWrapper = new NonBookableItemWrapper();
                                                                dVar = dVarC0;
                                                                nonBookableItemWrapper.setNonBookableItem(nonBookableItemEntity);
                                                                nonBookableItemWrapper.setItineraryItem(itineraryItemEntity);
                                                                nonBookableItemWrapper.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                nonBookableItemWrapper.setGuests(linkedHashSet);
                                                                ArrayList arrayList3 = arrayList;
                                                                arrayList3.add(nonBookableItemWrapper);
                                                                iD7 = i10;
                                                                arrayList2 = arrayList3;
                                                                iD15 = i6;
                                                                aVar = map;
                                                                i25 = i14;
                                                                iD18 = i24;
                                                                dVarC0 = dVar;
                                                                iD6 = iD6;
                                                                iD24 = i21;
                                                                iD26 = i23;
                                                                iD8 = i20;
                                                                iD10 = iD10;
                                                                iD21 = i17;
                                                                iD23 = i19;
                                                                iD4 = i3;
                                                                iD2 = i5;
                                                                i26 = i15;
                                                                iD14 = i16;
                                                                iD20 = i13;
                                                                iD19 = i12;
                                                                iD16 = i9;
                                                                iD17 = i8;
                                                                iD = iD;
                                                                iD25 = i22;
                                                                iD9 = iD9;
                                                                iD22 = i18;
                                                                iD3 = iD3;
                                                            }
                                                            iD10 = iD10;
                                                            i23 = iD26;
                                                            if (dVarC0.isNull(i8)) {
                                                                strL2 = null;
                                                            } else {
                                                                strL2 = dVarC0.L1(i8);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                            if (dVarC0.isNull(i11)) {
                                                                strL3 = null;
                                                            } else {
                                                                strL3 = dVarC0.L1(i11);
                                                            }
                                                            i24 = i11;
                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                            if (dVarC0.isNull(i12)) {
                                                                strL4 = null;
                                                            } else {
                                                                strL4 = dVarC0.L1(i12);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                                            if (dVarC0.isNull(i13)) {
                                                                strL5 = null;
                                                            } else {
                                                                strL5 = dVarC0.L1(i13);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                            if (dVarC0.isNull(i17)) {
                                                                strL6 = null;
                                                            } else {
                                                                strL6 = dVarC0.L1(i17);
                                                            }
                                                            itineraryFacilityItemEntity.setLand(strL6);
                                                            if (dVarC0.isNull(i18)) {
                                                                strL7 = null;
                                                            } else {
                                                                strL7 = dVarC0.L1(i18);
                                                            }
                                                            itineraryFacilityItemEntity.setLocation(strL7);
                                                            if (dVarC0.isNull(i19)) {
                                                                strL8 = null;
                                                            } else {
                                                                strL8 = dVarC0.L1(i19);
                                                            }
                                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                                            if (dVarC0.isNull(i21)) {
                                                                strL9 = null;
                                                            } else {
                                                                strL9 = dVarC0.L1(i21);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                            if (dVarC0.isNull(i22)) {
                                                                strL10 = null;
                                                            } else {
                                                                strL10 = dVarC0.L1(i22);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                            if (dVarC0.isNull(i23)) {
                                                                strL11 = null;
                                                            } else {
                                                                strL11 = dVarC0.L1(i23);
                                                            }
                                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                                            if (dVarC0.isNull(iD5)) {
                                                                strL1 = null;
                                                            } else {
                                                                strL1 = dVarC0.L1(iD5);
                                                            }
                                                            if (strL1 != null) {
                                                                map = aVar;
                                                                Object value2 = MapsKt.getValue(map, strL1);
                                                                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                                                linkedHashSet = (Set) value2;
                                                            } else {
                                                                map = aVar;
                                                                linkedHashSet = new LinkedHashSet<>();
                                                            }
                                                            NonBookableItemWrapper nonBookableItemWrapper2 = new NonBookableItemWrapper();
                                                            dVar = dVarC0;
                                                            nonBookableItemWrapper2.setNonBookableItem(nonBookableItemEntity);
                                                            nonBookableItemWrapper2.setItineraryItem(itineraryItemEntity);
                                                            nonBookableItemWrapper2.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                            nonBookableItemWrapper2.setGuests(linkedHashSet);
                                                            ArrayList arrayList4 = arrayList;
                                                            arrayList4.add(nonBookableItemWrapper2);
                                                            iD7 = i10;
                                                            arrayList2 = arrayList4;
                                                            iD15 = i6;
                                                            aVar = map;
                                                            i25 = i14;
                                                            iD18 = i24;
                                                            dVarC0 = dVar;
                                                            iD6 = iD6;
                                                            iD24 = i21;
                                                            iD26 = i23;
                                                            iD8 = i20;
                                                            iD10 = iD10;
                                                            iD21 = i17;
                                                            iD23 = i19;
                                                            iD4 = i3;
                                                            iD2 = i5;
                                                            i26 = i15;
                                                            iD14 = i16;
                                                            iD20 = i13;
                                                            iD19 = i12;
                                                            iD16 = i9;
                                                            iD17 = i8;
                                                            iD = iD;
                                                            iD25 = i22;
                                                            iD9 = iD9;
                                                            iD22 = i18;
                                                            iD3 = iD3;
                                                        }
                                                        i22 = iD25;
                                                        i23 = iD26;
                                                        if (dVarC0.isNull(i8)) {
                                                            strL2 = null;
                                                        } else {
                                                            strL2 = dVarC0.L1(i8);
                                                        }
                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                                        if (dVarC0.isNull(i11)) {
                                                            strL3 = null;
                                                        } else {
                                                            strL3 = dVarC0.L1(i11);
                                                        }
                                                        i24 = i11;
                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                        if (dVarC0.isNull(i12)) {
                                                            strL4 = null;
                                                        } else {
                                                            strL4 = dVarC0.L1(i12);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                                        if (dVarC0.isNull(i13)) {
                                                            strL5 = null;
                                                        } else {
                                                            strL5 = dVarC0.L1(i13);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                        if (dVarC0.isNull(i17)) {
                                                            strL6 = null;
                                                        } else {
                                                            strL6 = dVarC0.L1(i17);
                                                        }
                                                        itineraryFacilityItemEntity.setLand(strL6);
                                                        if (dVarC0.isNull(i18)) {
                                                            strL7 = null;
                                                        } else {
                                                            strL7 = dVarC0.L1(i18);
                                                        }
                                                        itineraryFacilityItemEntity.setLocation(strL7);
                                                        if (dVarC0.isNull(i19)) {
                                                            strL8 = null;
                                                        } else {
                                                            strL8 = dVarC0.L1(i19);
                                                        }
                                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                                        if (dVarC0.isNull(i21)) {
                                                            strL9 = null;
                                                        } else {
                                                            strL9 = dVarC0.L1(i21);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                        if (dVarC0.isNull(i22)) {
                                                            strL10 = null;
                                                        } else {
                                                            strL10 = dVarC0.L1(i22);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                        if (dVarC0.isNull(i23)) {
                                                            strL11 = null;
                                                        } else {
                                                            strL11 = dVarC0.L1(i23);
                                                        }
                                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                                        if (dVarC0.isNull(iD5)) {
                                                            strL1 = null;
                                                        } else {
                                                            strL1 = dVarC0.L1(iD5);
                                                        }
                                                        if (strL1 != null) {
                                                            map = aVar;
                                                            Object value3 = MapsKt.getValue(map, strL1);
                                                            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                                            linkedHashSet = (Set) value3;
                                                        } else {
                                                            map = aVar;
                                                            linkedHashSet = new LinkedHashSet<>();
                                                        }
                                                        NonBookableItemWrapper nonBookableItemWrapper3 = new NonBookableItemWrapper();
                                                        dVar = dVarC0;
                                                        nonBookableItemWrapper3.setNonBookableItem(nonBookableItemEntity);
                                                        nonBookableItemWrapper3.setItineraryItem(itineraryItemEntity);
                                                        nonBookableItemWrapper3.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                        nonBookableItemWrapper3.setGuests(linkedHashSet);
                                                        ArrayList arrayList5 = arrayList;
                                                        arrayList5.add(nonBookableItemWrapper3);
                                                        iD7 = i10;
                                                        arrayList2 = arrayList5;
                                                        iD15 = i6;
                                                        aVar = map;
                                                        i25 = i14;
                                                        iD18 = i24;
                                                        dVarC0 = dVar;
                                                        iD6 = iD6;
                                                        iD24 = i21;
                                                        iD26 = i23;
                                                        iD8 = i20;
                                                        iD10 = iD10;
                                                        iD21 = i17;
                                                        iD23 = i19;
                                                        iD4 = i3;
                                                        iD2 = i5;
                                                        i26 = i15;
                                                        iD14 = i16;
                                                        iD20 = i13;
                                                        iD19 = i12;
                                                        iD16 = i9;
                                                        iD17 = i8;
                                                        iD = iD;
                                                        iD25 = i22;
                                                        iD9 = iD9;
                                                        iD22 = i18;
                                                        iD3 = iD3;
                                                    }
                                                    i20 = iD8;
                                                    i21 = iD24;
                                                    i22 = iD25;
                                                    i23 = iD26;
                                                    if (dVarC0.isNull(i8)) {
                                                        strL2 = null;
                                                    } else {
                                                        strL2 = dVarC0.L1(i8);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                                    if (dVarC0.isNull(i11)) {
                                                        strL3 = null;
                                                    } else {
                                                        strL3 = dVarC0.L1(i11);
                                                    }
                                                    i24 = i11;
                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                    if (dVarC0.isNull(i12)) {
                                                        strL4 = null;
                                                    } else {
                                                        strL4 = dVarC0.L1(i12);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                                    if (dVarC0.isNull(i13)) {
                                                        strL5 = null;
                                                    } else {
                                                        strL5 = dVarC0.L1(i13);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                    if (dVarC0.isNull(i17)) {
                                                        strL6 = null;
                                                    } else {
                                                        strL6 = dVarC0.L1(i17);
                                                    }
                                                    itineraryFacilityItemEntity.setLand(strL6);
                                                    if (dVarC0.isNull(i18)) {
                                                        strL7 = null;
                                                    } else {
                                                        strL7 = dVarC0.L1(i18);
                                                    }
                                                    itineraryFacilityItemEntity.setLocation(strL7);
                                                    if (dVarC0.isNull(i19)) {
                                                        strL8 = null;
                                                    } else {
                                                        strL8 = dVarC0.L1(i19);
                                                    }
                                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                                    if (dVarC0.isNull(i21)) {
                                                        strL9 = null;
                                                    } else {
                                                        strL9 = dVarC0.L1(i21);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                    if (dVarC0.isNull(i22)) {
                                                        strL10 = null;
                                                    } else {
                                                        strL10 = dVarC0.L1(i22);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                    if (dVarC0.isNull(i23)) {
                                                        strL11 = null;
                                                    } else {
                                                        strL11 = dVarC0.L1(i23);
                                                    }
                                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                                    if (dVarC0.isNull(iD5)) {
                                                        strL1 = null;
                                                    } else {
                                                        strL1 = dVarC0.L1(iD5);
                                                    }
                                                    if (strL1 != null) {
                                                        map = aVar;
                                                        Object value4 = MapsKt.getValue(map, strL1);
                                                        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                                        linkedHashSet = (Set) value4;
                                                    } else {
                                                        map = aVar;
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NonBookableItemWrapper nonBookableItemWrapper4 = new NonBookableItemWrapper();
                                                    dVar = dVarC0;
                                                    nonBookableItemWrapper4.setNonBookableItem(nonBookableItemEntity);
                                                    nonBookableItemWrapper4.setItineraryItem(itineraryItemEntity);
                                                    nonBookableItemWrapper4.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nonBookableItemWrapper4.setGuests(linkedHashSet);
                                                    ArrayList arrayList6 = arrayList;
                                                    arrayList6.add(nonBookableItemWrapper4);
                                                    iD7 = i10;
                                                    arrayList2 = arrayList6;
                                                    iD15 = i6;
                                                    aVar = map;
                                                    i25 = i14;
                                                    iD18 = i24;
                                                    dVarC0 = dVar;
                                                    iD6 = iD6;
                                                    iD24 = i21;
                                                    iD26 = i23;
                                                    iD8 = i20;
                                                    iD10 = iD10;
                                                    iD21 = i17;
                                                    iD23 = i19;
                                                    iD4 = i3;
                                                    iD2 = i5;
                                                    i26 = i15;
                                                    iD14 = i16;
                                                    iD20 = i13;
                                                    iD19 = i12;
                                                    iD16 = i9;
                                                    iD17 = i8;
                                                    iD = iD;
                                                    iD25 = i22;
                                                    iD9 = iD9;
                                                    iD22 = i18;
                                                    iD3 = iD3;
                                                } else {
                                                    i10 = iD7;
                                                    i14 = i2;
                                                    i15 = i;
                                                    i13 = iD20;
                                                    i17 = iD21;
                                                    i18 = iD22;
                                                }
                                                i16 = i4;
                                                i20 = iD8;
                                                iD9 = iD9;
                                                i19 = iD23;
                                                i21 = iD24;
                                                i22 = iD25;
                                                iD10 = iD10;
                                                i23 = iD26;
                                                if (dVarC0.isNull(i8)) {
                                                    strL2 = null;
                                                } else {
                                                    strL2 = dVarC0.L1(i8);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                                                if (dVarC0.isNull(i11)) {
                                                    strL3 = null;
                                                } else {
                                                    strL3 = dVarC0.L1(i11);
                                                }
                                                i24 = i11;
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                if (dVarC0.isNull(i12)) {
                                                    strL4 = null;
                                                } else {
                                                    strL4 = dVarC0.L1(i12);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                                if (dVarC0.isNull(i13)) {
                                                    strL5 = null;
                                                } else {
                                                    strL5 = dVarC0.L1(i13);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                if (dVarC0.isNull(i17)) {
                                                    strL6 = null;
                                                } else {
                                                    strL6 = dVarC0.L1(i17);
                                                }
                                                itineraryFacilityItemEntity.setLand(strL6);
                                                if (dVarC0.isNull(i18)) {
                                                    strL7 = null;
                                                } else {
                                                    strL7 = dVarC0.L1(i18);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strL7);
                                                if (dVarC0.isNull(i19)) {
                                                    strL8 = null;
                                                } else {
                                                    strL8 = dVarC0.L1(i19);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strL8);
                                                if (dVarC0.isNull(i21)) {
                                                    strL9 = null;
                                                } else {
                                                    strL9 = dVarC0.L1(i21);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                if (dVarC0.isNull(i22)) {
                                                    strL10 = null;
                                                } else {
                                                    strL10 = dVarC0.L1(i22);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                if (dVarC0.isNull(i23)) {
                                                    strL11 = null;
                                                } else {
                                                    strL11 = dVarC0.L1(i23);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                                if (dVarC0.isNull(iD5)) {
                                                    strL1 = null;
                                                } else {
                                                    strL1 = dVarC0.L1(iD5);
                                                }
                                                if (strL1 != null) {
                                                    map = aVar;
                                                    Object value5 = MapsKt.getValue(map, strL1);
                                                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                                    linkedHashSet = (Set) value5;
                                                } else {
                                                    map = aVar;
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NonBookableItemWrapper nonBookableItemWrapper5 = new NonBookableItemWrapper();
                                                dVar = dVarC0;
                                                nonBookableItemWrapper5.setNonBookableItem(nonBookableItemEntity);
                                                nonBookableItemWrapper5.setItineraryItem(itineraryItemEntity);
                                                nonBookableItemWrapper5.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nonBookableItemWrapper5.setGuests(linkedHashSet);
                                                ArrayList arrayList7 = arrayList;
                                                arrayList7.add(nonBookableItemWrapper5);
                                                iD7 = i10;
                                                arrayList2 = arrayList7;
                                                iD15 = i6;
                                                aVar = map;
                                                i25 = i14;
                                                iD18 = i24;
                                                dVarC0 = dVar;
                                                iD6 = iD6;
                                                iD24 = i21;
                                                iD26 = i23;
                                                iD8 = i20;
                                                iD10 = iD10;
                                                iD21 = i17;
                                                iD23 = i19;
                                                iD4 = i3;
                                                iD2 = i5;
                                                i26 = i15;
                                                iD14 = i16;
                                                iD20 = i13;
                                                iD19 = i12;
                                                iD16 = i9;
                                                iD17 = i8;
                                                iD = iD;
                                                iD25 = i22;
                                                iD9 = iD9;
                                                iD22 = i18;
                                                iD3 = iD3;
                                            } else {
                                                i9 = i7;
                                                i10 = iD7;
                                                i14 = i2;
                                                i12 = iD19;
                                                i13 = iD20;
                                                i17 = iD21;
                                            }
                                            i15 = i;
                                            i16 = i4;
                                            i20 = iD8;
                                            i18 = iD22;
                                            i19 = iD23;
                                            i21 = iD24;
                                            i22 = iD25;
                                            i23 = iD26;
                                            if (dVarC0.isNull(i8)) {
                                                strL2 = null;
                                            } else {
                                                strL2 = dVarC0.L1(i8);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                                            if (dVarC0.isNull(i11)) {
                                                strL3 = null;
                                            } else {
                                                strL3 = dVarC0.L1(i11);
                                            }
                                            i24 = i11;
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                            if (dVarC0.isNull(i12)) {
                                                strL4 = null;
                                            } else {
                                                strL4 = dVarC0.L1(i12);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                            if (dVarC0.isNull(i13)) {
                                                strL5 = null;
                                            } else {
                                                strL5 = dVarC0.L1(i13);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                            if (dVarC0.isNull(i17)) {
                                                strL6 = null;
                                            } else {
                                                strL6 = dVarC0.L1(i17);
                                            }
                                            itineraryFacilityItemEntity.setLand(strL6);
                                            if (dVarC0.isNull(i18)) {
                                                strL7 = null;
                                            } else {
                                                strL7 = dVarC0.L1(i18);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strL7);
                                            if (dVarC0.isNull(i19)) {
                                                strL8 = null;
                                            } else {
                                                strL8 = dVarC0.L1(i19);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                            if (dVarC0.isNull(i21)) {
                                                strL9 = null;
                                            } else {
                                                strL9 = dVarC0.L1(i21);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                            if (dVarC0.isNull(i22)) {
                                                strL10 = null;
                                            } else {
                                                strL10 = dVarC0.L1(i22);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                            if (dVarC0.isNull(i23)) {
                                                strL11 = null;
                                            } else {
                                                strL11 = dVarC0.L1(i23);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                            if (dVarC0.isNull(iD5)) {
                                                strL1 = null;
                                            } else {
                                                strL1 = dVarC0.L1(iD5);
                                            }
                                            if (strL1 != null) {
                                                map = aVar;
                                                Object value6 = MapsKt.getValue(map, strL1);
                                                Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                                                linkedHashSet = (Set) value6;
                                            } else {
                                                map = aVar;
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NonBookableItemWrapper nonBookableItemWrapper6 = new NonBookableItemWrapper();
                                            dVar = dVarC0;
                                            nonBookableItemWrapper6.setNonBookableItem(nonBookableItemEntity);
                                            nonBookableItemWrapper6.setItineraryItem(itineraryItemEntity);
                                            nonBookableItemWrapper6.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nonBookableItemWrapper6.setGuests(linkedHashSet);
                                            ArrayList arrayList8 = arrayList;
                                            arrayList8.add(nonBookableItemWrapper6);
                                            iD7 = i10;
                                            arrayList2 = arrayList8;
                                            iD15 = i6;
                                            aVar = map;
                                            i25 = i14;
                                            iD18 = i24;
                                            dVarC0 = dVar;
                                            iD6 = iD6;
                                            iD24 = i21;
                                            iD26 = i23;
                                            iD8 = i20;
                                            iD10 = iD10;
                                            iD21 = i17;
                                            iD23 = i19;
                                            iD4 = i3;
                                            iD2 = i5;
                                            i26 = i15;
                                            iD14 = i16;
                                            iD20 = i13;
                                            iD19 = i12;
                                            iD16 = i9;
                                            iD17 = i8;
                                            iD = iD;
                                            iD25 = i22;
                                            iD9 = iD9;
                                            iD22 = i18;
                                            iD3 = iD3;
                                        } else {
                                            i9 = i7;
                                            i10 = iD7;
                                            i11 = iD18;
                                            i12 = iD19;
                                            i13 = iD20;
                                        }
                                        i14 = i2;
                                        i15 = i;
                                        i16 = i4;
                                        i17 = iD21;
                                        i18 = iD22;
                                        i19 = iD23;
                                        i20 = iD8;
                                        i21 = iD24;
                                        i22 = iD25;
                                        i23 = iD26;
                                        if (dVarC0.isNull(i8)) {
                                            strL2 = null;
                                        } else {
                                            strL2 = dVarC0.L1(i8);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                                        if (dVarC0.isNull(i11)) {
                                            strL3 = null;
                                        } else {
                                            strL3 = dVarC0.L1(i11);
                                        }
                                        i24 = i11;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                        if (dVarC0.isNull(i12)) {
                                            strL4 = null;
                                        } else {
                                            strL4 = dVarC0.L1(i12);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                        if (dVarC0.isNull(i13)) {
                                            strL5 = null;
                                        } else {
                                            strL5 = dVarC0.L1(i13);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                        if (dVarC0.isNull(i17)) {
                                            strL6 = null;
                                        } else {
                                            strL6 = dVarC0.L1(i17);
                                        }
                                        itineraryFacilityItemEntity.setLand(strL6);
                                        if (dVarC0.isNull(i18)) {
                                            strL7 = null;
                                        } else {
                                            strL7 = dVarC0.L1(i18);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strL7);
                                        if (dVarC0.isNull(i19)) {
                                            strL8 = null;
                                        } else {
                                            strL8 = dVarC0.L1(i19);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                        if (dVarC0.isNull(i21)) {
                                            strL9 = null;
                                        } else {
                                            strL9 = dVarC0.L1(i21);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                        if (dVarC0.isNull(i22)) {
                                            strL10 = null;
                                        } else {
                                            strL10 = dVarC0.L1(i22);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                        if (dVarC0.isNull(i23)) {
                                            strL11 = null;
                                        } else {
                                            strL11 = dVarC0.L1(i23);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                        if (dVarC0.isNull(iD5)) {
                                            strL1 = null;
                                        } else {
                                            strL1 = dVarC0.L1(iD5);
                                        }
                                        if (strL1 != null) {
                                            map = aVar;
                                            Object value7 = MapsKt.getValue(map, strL1);
                                            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                                            linkedHashSet = (Set) value7;
                                        } else {
                                            map = aVar;
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NonBookableItemWrapper nonBookableItemWrapper7 = new NonBookableItemWrapper();
                                        dVar = dVarC0;
                                        nonBookableItemWrapper7.setNonBookableItem(nonBookableItemEntity);
                                        nonBookableItemWrapper7.setItineraryItem(itineraryItemEntity);
                                        nonBookableItemWrapper7.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nonBookableItemWrapper7.setGuests(linkedHashSet);
                                        ArrayList arrayList9 = arrayList;
                                        arrayList9.add(nonBookableItemWrapper7);
                                        iD7 = i10;
                                        arrayList2 = arrayList9;
                                        iD15 = i6;
                                        aVar = map;
                                        i25 = i14;
                                        iD18 = i24;
                                        dVarC0 = dVar;
                                        iD6 = iD6;
                                        iD24 = i21;
                                        iD26 = i23;
                                        iD8 = i20;
                                        iD10 = iD10;
                                        iD21 = i17;
                                        iD23 = i19;
                                        iD4 = i3;
                                        iD2 = i5;
                                        i26 = i15;
                                        iD14 = i16;
                                        iD20 = i13;
                                        iD19 = i12;
                                        iD16 = i9;
                                        iD17 = i8;
                                        iD = iD;
                                        iD25 = i22;
                                        iD9 = iD9;
                                        iD22 = i18;
                                        iD3 = iD3;
                                    }
                                    if (dVarC0.isNull(iD5)) {
                                        strL12 = null;
                                    } else {
                                        strL12 = dVarC0.L1(iD5);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper9 = CommonTypesConverter.stringToSecurityStringWrapper(strL12);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper9, "stringToSecurityStringWrapper(...)");
                                    if (dVarC0.isNull(iD6)) {
                                        strL13 = null;
                                    } else {
                                        strL13 = dVarC0.L1(iD6);
                                    }
                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper9, CommonTypesConverter.stringToSecurityStringWrapper(strL13));
                                    if (dVarC0.isNull(iD7)) {
                                        strL14 = null;
                                    } else {
                                        strL14 = dVarC0.L1(iD7);
                                    }
                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strL14));
                                    if (dVarC0.isNull(iD8)) {
                                        strL15 = null;
                                    } else {
                                        strL15 = dVarC0.L1(iD8);
                                    }
                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strL15));
                                    if (dVarC0.isNull(iD9)) {
                                        strL16 = null;
                                    } else {
                                        strL16 = dVarC0.L1(iD9);
                                    }
                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strL16));
                                    if (dVarC0.isNull(iD10)) {
                                        strL17 = null;
                                    } else {
                                        strL17 = dVarC0.L1(iD10);
                                    }
                                    itineraryItemEntity.setType(strL17);
                                    if (((int) dVarC0.getLong(iD11)) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    itineraryItemEntity.setManageable(z);
                                    if (dVarC0.isNull(i2)) {
                                        strL18 = null;
                                    } else {
                                        strL18 = dVarC0.L1(i2);
                                    }
                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strL18));
                                    if (dVarC0.isNull(i)) {
                                        strL19 = null;
                                    } else {
                                        strL19 = dVarC0.L1(i);
                                    }
                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strL19));
                                    if (dVarC0.isNull(i4)) {
                                        strL20 = null;
                                    } else {
                                        strL20 = dVarC0.L1(i4);
                                    }
                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strL20));
                                    if (dVarC0.isNull(i6)) {
                                        strL21 = null;
                                    } else {
                                        strL21 = dVarC0.L1(i6);
                                    }
                                    itineraryItemEntity.setAsset(strL21);
                                    if (dVarC0.isNull(i7)) {
                                        strL22 = null;
                                    } else {
                                        strL22 = dVarC0.L1(i7);
                                    }
                                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strL22));
                                    i8 = iD17;
                                    if (dVarC0.isNull(i8)) {
                                        i11 = iD18;
                                        if (dVarC0.isNull(i11)) {
                                            i9 = i7;
                                            i12 = iD19;
                                            if (dVarC0.isNull(i12)) {
                                                i10 = iD7;
                                                i13 = iD20;
                                                if (dVarC0.isNull(i13)) {
                                                    i14 = i2;
                                                    i17 = iD21;
                                                    if (dVarC0.isNull(i17)) {
                                                        i15 = i;
                                                        i18 = iD22;
                                                        if (dVarC0.isNull(i18)) {
                                                            i16 = i4;
                                                            i19 = iD23;
                                                            if (dVarC0.isNull(i19)) {
                                                                i20 = iD8;
                                                                i21 = iD24;
                                                                if (dVarC0.isNull(i21)) {
                                                                    iD9 = iD9;
                                                                    i22 = iD25;
                                                                    if (dVarC0.isNull(i22)) {
                                                                        iD10 = iD10;
                                                                        i23 = iD26;
                                                                        if (dVarC0.isNull(i23)) {
                                                                            if (dVarC0.isNull(i8)) {
                                                                                strL2 = null;
                                                                            } else {
                                                                                strL2 = dVarC0.L1(i8);
                                                                            }
                                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper10 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper10, "stringToSecurityStringWrapper(...)");
                                                                            if (dVarC0.isNull(i11)) {
                                                                                strL3 = null;
                                                                            } else {
                                                                                strL3 = dVarC0.L1(i11);
                                                                            }
                                                                            i24 = i11;
                                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper10, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                                            if (dVarC0.isNull(i12)) {
                                                                                strL4 = null;
                                                                            } else {
                                                                                strL4 = dVarC0.L1(i12);
                                                                            }
                                                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                                                            if (dVarC0.isNull(i13)) {
                                                                                strL5 = null;
                                                                            } else {
                                                                                strL5 = dVarC0.L1(i13);
                                                                            }
                                                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                                            if (dVarC0.isNull(i17)) {
                                                                                strL6 = null;
                                                                            } else {
                                                                                strL6 = dVarC0.L1(i17);
                                                                            }
                                                                            itineraryFacilityItemEntity.setLand(strL6);
                                                                            if (dVarC0.isNull(i18)) {
                                                                                strL7 = null;
                                                                            } else {
                                                                                strL7 = dVarC0.L1(i18);
                                                                            }
                                                                            itineraryFacilityItemEntity.setLocation(strL7);
                                                                            if (dVarC0.isNull(i19)) {
                                                                                strL8 = null;
                                                                            } else {
                                                                                strL8 = dVarC0.L1(i19);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                                                            if (dVarC0.isNull(i21)) {
                                                                                strL9 = null;
                                                                            } else {
                                                                                strL9 = dVarC0.L1(i21);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                                            if (dVarC0.isNull(i22)) {
                                                                                strL10 = null;
                                                                            } else {
                                                                                strL10 = dVarC0.L1(i22);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                                            if (dVarC0.isNull(i23)) {
                                                                                strL11 = null;
                                                                            } else {
                                                                                strL11 = dVarC0.L1(i23);
                                                                            }
                                                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                                                        } else {
                                                                            i24 = i11;
                                                                            itineraryFacilityItemEntity = null;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (dVarC0.isNull(iD5)) {
                                                                strL1 = null;
                                                            } else {
                                                                strL1 = dVarC0.L1(iD5);
                                                            }
                                                            if (strL1 != null) {
                                                                map = aVar;
                                                                Object value8 = MapsKt.getValue(map, strL1);
                                                                Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                                                                linkedHashSet = (Set) value8;
                                                            } else {
                                                                map = aVar;
                                                                linkedHashSet = new LinkedHashSet<>();
                                                            }
                                                            NonBookableItemWrapper nonBookableItemWrapper8 = new NonBookableItemWrapper();
                                                            dVar = dVarC0;
                                                            nonBookableItemWrapper8.setNonBookableItem(nonBookableItemEntity);
                                                            nonBookableItemWrapper8.setItineraryItem(itineraryItemEntity);
                                                            nonBookableItemWrapper8.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                            nonBookableItemWrapper8.setGuests(linkedHashSet);
                                                            ArrayList arrayList10 = arrayList;
                                                            arrayList10.add(nonBookableItemWrapper8);
                                                            iD7 = i10;
                                                            arrayList2 = arrayList10;
                                                            iD15 = i6;
                                                            aVar = map;
                                                            i25 = i14;
                                                            iD18 = i24;
                                                            dVarC0 = dVar;
                                                            iD6 = iD6;
                                                            iD24 = i21;
                                                            iD26 = i23;
                                                            iD8 = i20;
                                                            iD10 = iD10;
                                                            iD21 = i17;
                                                            iD23 = i19;
                                                            iD4 = i3;
                                                            iD2 = i5;
                                                            i26 = i15;
                                                            iD14 = i16;
                                                            iD20 = i13;
                                                            iD19 = i12;
                                                            iD16 = i9;
                                                            iD17 = i8;
                                                            iD = iD;
                                                            iD25 = i22;
                                                            iD9 = iD9;
                                                            iD22 = i18;
                                                            iD3 = iD3;
                                                        }
                                                        iD10 = iD10;
                                                        i23 = iD26;
                                                        if (dVarC0.isNull(i8)) {
                                                            strL2 = null;
                                                        } else {
                                                            strL2 = dVarC0.L1(i8);
                                                        }
                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper11 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper11, "stringToSecurityStringWrapper(...)");
                                                        if (dVarC0.isNull(i11)) {
                                                            strL3 = null;
                                                        } else {
                                                            strL3 = dVarC0.L1(i11);
                                                        }
                                                        i24 = i11;
                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper11, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                        if (dVarC0.isNull(i12)) {
                                                            strL4 = null;
                                                        } else {
                                                            strL4 = dVarC0.L1(i12);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                                        if (dVarC0.isNull(i13)) {
                                                            strL5 = null;
                                                        } else {
                                                            strL5 = dVarC0.L1(i13);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                        if (dVarC0.isNull(i17)) {
                                                            strL6 = null;
                                                        } else {
                                                            strL6 = dVarC0.L1(i17);
                                                        }
                                                        itineraryFacilityItemEntity.setLand(strL6);
                                                        if (dVarC0.isNull(i18)) {
                                                            strL7 = null;
                                                        } else {
                                                            strL7 = dVarC0.L1(i18);
                                                        }
                                                        itineraryFacilityItemEntity.setLocation(strL7);
                                                        if (dVarC0.isNull(i19)) {
                                                            strL8 = null;
                                                        } else {
                                                            strL8 = dVarC0.L1(i19);
                                                        }
                                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                                        if (dVarC0.isNull(i21)) {
                                                            strL9 = null;
                                                        } else {
                                                            strL9 = dVarC0.L1(i21);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                        if (dVarC0.isNull(i22)) {
                                                            strL10 = null;
                                                        } else {
                                                            strL10 = dVarC0.L1(i22);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                        if (dVarC0.isNull(i23)) {
                                                            strL11 = null;
                                                        } else {
                                                            strL11 = dVarC0.L1(i23);
                                                        }
                                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                                        if (dVarC0.isNull(iD5)) {
                                                            strL1 = null;
                                                        } else {
                                                            strL1 = dVarC0.L1(iD5);
                                                        }
                                                        if (strL1 != null) {
                                                            map = aVar;
                                                            Object value9 = MapsKt.getValue(map, strL1);
                                                            Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                                                            linkedHashSet = (Set) value9;
                                                        } else {
                                                            map = aVar;
                                                            linkedHashSet = new LinkedHashSet<>();
                                                        }
                                                        NonBookableItemWrapper nonBookableItemWrapper9 = new NonBookableItemWrapper();
                                                        dVar = dVarC0;
                                                        nonBookableItemWrapper9.setNonBookableItem(nonBookableItemEntity);
                                                        nonBookableItemWrapper9.setItineraryItem(itineraryItemEntity);
                                                        nonBookableItemWrapper9.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                        nonBookableItemWrapper9.setGuests(linkedHashSet);
                                                        ArrayList arrayList11 = arrayList;
                                                        arrayList11.add(nonBookableItemWrapper9);
                                                        iD7 = i10;
                                                        arrayList2 = arrayList11;
                                                        iD15 = i6;
                                                        aVar = map;
                                                        i25 = i14;
                                                        iD18 = i24;
                                                        dVarC0 = dVar;
                                                        iD6 = iD6;
                                                        iD24 = i21;
                                                        iD26 = i23;
                                                        iD8 = i20;
                                                        iD10 = iD10;
                                                        iD21 = i17;
                                                        iD23 = i19;
                                                        iD4 = i3;
                                                        iD2 = i5;
                                                        i26 = i15;
                                                        iD14 = i16;
                                                        iD20 = i13;
                                                        iD19 = i12;
                                                        iD16 = i9;
                                                        iD17 = i8;
                                                        iD = iD;
                                                        iD25 = i22;
                                                        iD9 = iD9;
                                                        iD22 = i18;
                                                        iD3 = iD3;
                                                    }
                                                    i22 = iD25;
                                                    i23 = iD26;
                                                    if (dVarC0.isNull(i8)) {
                                                        strL2 = null;
                                                    } else {
                                                        strL2 = dVarC0.L1(i8);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper12 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper12, "stringToSecurityStringWrapper(...)");
                                                    if (dVarC0.isNull(i11)) {
                                                        strL3 = null;
                                                    } else {
                                                        strL3 = dVarC0.L1(i11);
                                                    }
                                                    i24 = i11;
                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper12, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                    if (dVarC0.isNull(i12)) {
                                                        strL4 = null;
                                                    } else {
                                                        strL4 = dVarC0.L1(i12);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                                    if (dVarC0.isNull(i13)) {
                                                        strL5 = null;
                                                    } else {
                                                        strL5 = dVarC0.L1(i13);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                    if (dVarC0.isNull(i17)) {
                                                        strL6 = null;
                                                    } else {
                                                        strL6 = dVarC0.L1(i17);
                                                    }
                                                    itineraryFacilityItemEntity.setLand(strL6);
                                                    if (dVarC0.isNull(i18)) {
                                                        strL7 = null;
                                                    } else {
                                                        strL7 = dVarC0.L1(i18);
                                                    }
                                                    itineraryFacilityItemEntity.setLocation(strL7);
                                                    if (dVarC0.isNull(i19)) {
                                                        strL8 = null;
                                                    } else {
                                                        strL8 = dVarC0.L1(i19);
                                                    }
                                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                                    if (dVarC0.isNull(i21)) {
                                                        strL9 = null;
                                                    } else {
                                                        strL9 = dVarC0.L1(i21);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                    if (dVarC0.isNull(i22)) {
                                                        strL10 = null;
                                                    } else {
                                                        strL10 = dVarC0.L1(i22);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                    if (dVarC0.isNull(i23)) {
                                                        strL11 = null;
                                                    } else {
                                                        strL11 = dVarC0.L1(i23);
                                                    }
                                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                                    if (dVarC0.isNull(iD5)) {
                                                        strL1 = null;
                                                    } else {
                                                        strL1 = dVarC0.L1(iD5);
                                                    }
                                                    if (strL1 != null) {
                                                        map = aVar;
                                                        Object value10 = MapsKt.getValue(map, strL1);
                                                        Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                                                        linkedHashSet = (Set) value10;
                                                    } else {
                                                        map = aVar;
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NonBookableItemWrapper nonBookableItemWrapper10 = new NonBookableItemWrapper();
                                                    dVar = dVarC0;
                                                    nonBookableItemWrapper10.setNonBookableItem(nonBookableItemEntity);
                                                    nonBookableItemWrapper10.setItineraryItem(itineraryItemEntity);
                                                    nonBookableItemWrapper10.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nonBookableItemWrapper10.setGuests(linkedHashSet);
                                                    ArrayList arrayList12 = arrayList;
                                                    arrayList12.add(nonBookableItemWrapper10);
                                                    iD7 = i10;
                                                    arrayList2 = arrayList12;
                                                    iD15 = i6;
                                                    aVar = map;
                                                    i25 = i14;
                                                    iD18 = i24;
                                                    dVarC0 = dVar;
                                                    iD6 = iD6;
                                                    iD24 = i21;
                                                    iD26 = i23;
                                                    iD8 = i20;
                                                    iD10 = iD10;
                                                    iD21 = i17;
                                                    iD23 = i19;
                                                    iD4 = i3;
                                                    iD2 = i5;
                                                    i26 = i15;
                                                    iD14 = i16;
                                                    iD20 = i13;
                                                    iD19 = i12;
                                                    iD16 = i9;
                                                    iD17 = i8;
                                                    iD = iD;
                                                    iD25 = i22;
                                                    iD9 = iD9;
                                                    iD22 = i18;
                                                    iD3 = iD3;
                                                }
                                                i20 = iD8;
                                                i21 = iD24;
                                                i22 = iD25;
                                                i23 = iD26;
                                                if (dVarC0.isNull(i8)) {
                                                    strL2 = null;
                                                } else {
                                                    strL2 = dVarC0.L1(i8);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper13 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper13, "stringToSecurityStringWrapper(...)");
                                                if (dVarC0.isNull(i11)) {
                                                    strL3 = null;
                                                } else {
                                                    strL3 = dVarC0.L1(i11);
                                                }
                                                i24 = i11;
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper13, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                if (dVarC0.isNull(i12)) {
                                                    strL4 = null;
                                                } else {
                                                    strL4 = dVarC0.L1(i12);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                                if (dVarC0.isNull(i13)) {
                                                    strL5 = null;
                                                } else {
                                                    strL5 = dVarC0.L1(i13);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                if (dVarC0.isNull(i17)) {
                                                    strL6 = null;
                                                } else {
                                                    strL6 = dVarC0.L1(i17);
                                                }
                                                itineraryFacilityItemEntity.setLand(strL6);
                                                if (dVarC0.isNull(i18)) {
                                                    strL7 = null;
                                                } else {
                                                    strL7 = dVarC0.L1(i18);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strL7);
                                                if (dVarC0.isNull(i19)) {
                                                    strL8 = null;
                                                } else {
                                                    strL8 = dVarC0.L1(i19);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strL8);
                                                if (dVarC0.isNull(i21)) {
                                                    strL9 = null;
                                                } else {
                                                    strL9 = dVarC0.L1(i21);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                if (dVarC0.isNull(i22)) {
                                                    strL10 = null;
                                                } else {
                                                    strL10 = dVarC0.L1(i22);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                if (dVarC0.isNull(i23)) {
                                                    strL11 = null;
                                                } else {
                                                    strL11 = dVarC0.L1(i23);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                                if (dVarC0.isNull(iD5)) {
                                                    strL1 = null;
                                                } else {
                                                    strL1 = dVarC0.L1(iD5);
                                                }
                                                if (strL1 != null) {
                                                    map = aVar;
                                                    Object value11 = MapsKt.getValue(map, strL1);
                                                    Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                                                    linkedHashSet = (Set) value11;
                                                } else {
                                                    map = aVar;
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NonBookableItemWrapper nonBookableItemWrapper11 = new NonBookableItemWrapper();
                                                dVar = dVarC0;
                                                nonBookableItemWrapper11.setNonBookableItem(nonBookableItemEntity);
                                                nonBookableItemWrapper11.setItineraryItem(itineraryItemEntity);
                                                nonBookableItemWrapper11.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nonBookableItemWrapper11.setGuests(linkedHashSet);
                                                ArrayList arrayList13 = arrayList;
                                                arrayList13.add(nonBookableItemWrapper11);
                                                iD7 = i10;
                                                arrayList2 = arrayList13;
                                                iD15 = i6;
                                                aVar = map;
                                                i25 = i14;
                                                iD18 = i24;
                                                dVarC0 = dVar;
                                                iD6 = iD6;
                                                iD24 = i21;
                                                iD26 = i23;
                                                iD8 = i20;
                                                iD10 = iD10;
                                                iD21 = i17;
                                                iD23 = i19;
                                                iD4 = i3;
                                                iD2 = i5;
                                                i26 = i15;
                                                iD14 = i16;
                                                iD20 = i13;
                                                iD19 = i12;
                                                iD16 = i9;
                                                iD17 = i8;
                                                iD = iD;
                                                iD25 = i22;
                                                iD9 = iD9;
                                                iD22 = i18;
                                                iD3 = iD3;
                                            } else {
                                                i10 = iD7;
                                                i14 = i2;
                                                i15 = i;
                                                i13 = iD20;
                                                i17 = iD21;
                                                i18 = iD22;
                                            }
                                            i16 = i4;
                                            i20 = iD8;
                                            iD9 = iD9;
                                            i19 = iD23;
                                            i21 = iD24;
                                            i22 = iD25;
                                            iD10 = iD10;
                                            i23 = iD26;
                                            if (dVarC0.isNull(i8)) {
                                                strL2 = null;
                                            } else {
                                                strL2 = dVarC0.L1(i8);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper14 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper14, "stringToSecurityStringWrapper(...)");
                                            if (dVarC0.isNull(i11)) {
                                                strL3 = null;
                                            } else {
                                                strL3 = dVarC0.L1(i11);
                                            }
                                            i24 = i11;
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper14, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                            if (dVarC0.isNull(i12)) {
                                                strL4 = null;
                                            } else {
                                                strL4 = dVarC0.L1(i12);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                            if (dVarC0.isNull(i13)) {
                                                strL5 = null;
                                            } else {
                                                strL5 = dVarC0.L1(i13);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                            if (dVarC0.isNull(i17)) {
                                                strL6 = null;
                                            } else {
                                                strL6 = dVarC0.L1(i17);
                                            }
                                            itineraryFacilityItemEntity.setLand(strL6);
                                            if (dVarC0.isNull(i18)) {
                                                strL7 = null;
                                            } else {
                                                strL7 = dVarC0.L1(i18);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strL7);
                                            if (dVarC0.isNull(i19)) {
                                                strL8 = null;
                                            } else {
                                                strL8 = dVarC0.L1(i19);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                            if (dVarC0.isNull(i21)) {
                                                strL9 = null;
                                            } else {
                                                strL9 = dVarC0.L1(i21);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                            if (dVarC0.isNull(i22)) {
                                                strL10 = null;
                                            } else {
                                                strL10 = dVarC0.L1(i22);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                            if (dVarC0.isNull(i23)) {
                                                strL11 = null;
                                            } else {
                                                strL11 = dVarC0.L1(i23);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                            if (dVarC0.isNull(iD5)) {
                                                strL1 = null;
                                            } else {
                                                strL1 = dVarC0.L1(iD5);
                                            }
                                            if (strL1 != null) {
                                                map = aVar;
                                                Object value12 = MapsKt.getValue(map, strL1);
                                                Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                                                linkedHashSet = (Set) value12;
                                            } else {
                                                map = aVar;
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NonBookableItemWrapper nonBookableItemWrapper12 = new NonBookableItemWrapper();
                                            dVar = dVarC0;
                                            nonBookableItemWrapper12.setNonBookableItem(nonBookableItemEntity);
                                            nonBookableItemWrapper12.setItineraryItem(itineraryItemEntity);
                                            nonBookableItemWrapper12.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nonBookableItemWrapper12.setGuests(linkedHashSet);
                                            ArrayList arrayList14 = arrayList;
                                            arrayList14.add(nonBookableItemWrapper12);
                                            iD7 = i10;
                                            arrayList2 = arrayList14;
                                            iD15 = i6;
                                            aVar = map;
                                            i25 = i14;
                                            iD18 = i24;
                                            dVarC0 = dVar;
                                            iD6 = iD6;
                                            iD24 = i21;
                                            iD26 = i23;
                                            iD8 = i20;
                                            iD10 = iD10;
                                            iD21 = i17;
                                            iD23 = i19;
                                            iD4 = i3;
                                            iD2 = i5;
                                            i26 = i15;
                                            iD14 = i16;
                                            iD20 = i13;
                                            iD19 = i12;
                                            iD16 = i9;
                                            iD17 = i8;
                                            iD = iD;
                                            iD25 = i22;
                                            iD9 = iD9;
                                            iD22 = i18;
                                            iD3 = iD3;
                                        } else {
                                            i9 = i7;
                                            i10 = iD7;
                                            i14 = i2;
                                            i12 = iD19;
                                            i13 = iD20;
                                            i17 = iD21;
                                        }
                                        i15 = i;
                                        i16 = i4;
                                        i20 = iD8;
                                        i18 = iD22;
                                        i19 = iD23;
                                        i21 = iD24;
                                        i22 = iD25;
                                        i23 = iD26;
                                        if (dVarC0.isNull(i8)) {
                                            strL2 = null;
                                        } else {
                                            strL2 = dVarC0.L1(i8);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper15 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper15, "stringToSecurityStringWrapper(...)");
                                        if (dVarC0.isNull(i11)) {
                                            strL3 = null;
                                        } else {
                                            strL3 = dVarC0.L1(i11);
                                        }
                                        i24 = i11;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper15, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                        if (dVarC0.isNull(i12)) {
                                            strL4 = null;
                                        } else {
                                            strL4 = dVarC0.L1(i12);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                        if (dVarC0.isNull(i13)) {
                                            strL5 = null;
                                        } else {
                                            strL5 = dVarC0.L1(i13);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                        if (dVarC0.isNull(i17)) {
                                            strL6 = null;
                                        } else {
                                            strL6 = dVarC0.L1(i17);
                                        }
                                        itineraryFacilityItemEntity.setLand(strL6);
                                        if (dVarC0.isNull(i18)) {
                                            strL7 = null;
                                        } else {
                                            strL7 = dVarC0.L1(i18);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strL7);
                                        if (dVarC0.isNull(i19)) {
                                            strL8 = null;
                                        } else {
                                            strL8 = dVarC0.L1(i19);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                        if (dVarC0.isNull(i21)) {
                                            strL9 = null;
                                        } else {
                                            strL9 = dVarC0.L1(i21);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                        if (dVarC0.isNull(i22)) {
                                            strL10 = null;
                                        } else {
                                            strL10 = dVarC0.L1(i22);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                        if (dVarC0.isNull(i23)) {
                                            strL11 = null;
                                        } else {
                                            strL11 = dVarC0.L1(i23);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                        if (dVarC0.isNull(iD5)) {
                                            strL1 = null;
                                        } else {
                                            strL1 = dVarC0.L1(iD5);
                                        }
                                        if (strL1 != null) {
                                            map = aVar;
                                            Object value13 = MapsKt.getValue(map, strL1);
                                            Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                                            linkedHashSet = (Set) value13;
                                        } else {
                                            map = aVar;
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NonBookableItemWrapper nonBookableItemWrapper13 = new NonBookableItemWrapper();
                                        dVar = dVarC0;
                                        nonBookableItemWrapper13.setNonBookableItem(nonBookableItemEntity);
                                        nonBookableItemWrapper13.setItineraryItem(itineraryItemEntity);
                                        nonBookableItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nonBookableItemWrapper13.setGuests(linkedHashSet);
                                        ArrayList arrayList15 = arrayList;
                                        arrayList15.add(nonBookableItemWrapper13);
                                        iD7 = i10;
                                        arrayList2 = arrayList15;
                                        iD15 = i6;
                                        aVar = map;
                                        i25 = i14;
                                        iD18 = i24;
                                        dVarC0 = dVar;
                                        iD6 = iD6;
                                        iD24 = i21;
                                        iD26 = i23;
                                        iD8 = i20;
                                        iD10 = iD10;
                                        iD21 = i17;
                                        iD23 = i19;
                                        iD4 = i3;
                                        iD2 = i5;
                                        i26 = i15;
                                        iD14 = i16;
                                        iD20 = i13;
                                        iD19 = i12;
                                        iD16 = i9;
                                        iD17 = i8;
                                        iD = iD;
                                        iD25 = i22;
                                        iD9 = iD9;
                                        iD22 = i18;
                                        iD3 = iD3;
                                    } else {
                                        i9 = i7;
                                        i10 = iD7;
                                        i11 = iD18;
                                        i12 = iD19;
                                        i13 = iD20;
                                    }
                                    i14 = i2;
                                    i15 = i;
                                    i16 = i4;
                                    i17 = iD21;
                                    i18 = iD22;
                                    i19 = iD23;
                                    i20 = iD8;
                                    i21 = iD24;
                                    i22 = iD25;
                                    i23 = iD26;
                                    if (dVarC0.isNull(i8)) {
                                        strL2 = null;
                                    } else {
                                        strL2 = dVarC0.L1(i8);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper16 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper16, "stringToSecurityStringWrapper(...)");
                                    if (dVarC0.isNull(i11)) {
                                        strL3 = null;
                                    } else {
                                        strL3 = dVarC0.L1(i11);
                                    }
                                    i24 = i11;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper16, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                    if (dVarC0.isNull(i12)) {
                                        strL4 = null;
                                    } else {
                                        strL4 = dVarC0.L1(i12);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                    if (dVarC0.isNull(i13)) {
                                        strL5 = null;
                                    } else {
                                        strL5 = dVarC0.L1(i13);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                    if (dVarC0.isNull(i17)) {
                                        strL6 = null;
                                    } else {
                                        strL6 = dVarC0.L1(i17);
                                    }
                                    itineraryFacilityItemEntity.setLand(strL6);
                                    if (dVarC0.isNull(i18)) {
                                        strL7 = null;
                                    } else {
                                        strL7 = dVarC0.L1(i18);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strL7);
                                    if (dVarC0.isNull(i19)) {
                                        strL8 = null;
                                    } else {
                                        strL8 = dVarC0.L1(i19);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                    if (dVarC0.isNull(i21)) {
                                        strL9 = null;
                                    } else {
                                        strL9 = dVarC0.L1(i21);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                    if (dVarC0.isNull(i22)) {
                                        strL10 = null;
                                    } else {
                                        strL10 = dVarC0.L1(i22);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                    if (dVarC0.isNull(i23)) {
                                        strL11 = null;
                                    } else {
                                        strL11 = dVarC0.L1(i23);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                    if (dVarC0.isNull(iD5)) {
                                        strL1 = null;
                                    } else {
                                        strL1 = dVarC0.L1(iD5);
                                    }
                                    if (strL1 != null) {
                                        map = aVar;
                                        Object value14 = MapsKt.getValue(map, strL1);
                                        Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                                        linkedHashSet = (Set) value14;
                                    } else {
                                        map = aVar;
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NonBookableItemWrapper nonBookableItemWrapper14 = new NonBookableItemWrapper();
                                    dVar = dVarC0;
                                    nonBookableItemWrapper14.setNonBookableItem(nonBookableItemEntity);
                                    nonBookableItemWrapper14.setItineraryItem(itineraryItemEntity);
                                    nonBookableItemWrapper14.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nonBookableItemWrapper14.setGuests(linkedHashSet);
                                    ArrayList arrayList16 = arrayList;
                                    arrayList16.add(nonBookableItemWrapper14);
                                    iD7 = i10;
                                    arrayList2 = arrayList16;
                                    iD15 = i6;
                                    aVar = map;
                                    i25 = i14;
                                    iD18 = i24;
                                    dVarC0 = dVar;
                                    iD6 = iD6;
                                    iD24 = i21;
                                    iD26 = i23;
                                    iD8 = i20;
                                    iD10 = iD10;
                                    iD21 = i17;
                                    iD23 = i19;
                                    iD4 = i3;
                                    iD2 = i5;
                                    i26 = i15;
                                    iD14 = i16;
                                    iD20 = i13;
                                    iD19 = i12;
                                    iD16 = i9;
                                    iD17 = i8;
                                    iD = iD;
                                    iD25 = i22;
                                    iD9 = iD9;
                                    iD22 = i18;
                                    iD3 = iD3;
                                }
                                arrayList = arrayList2;
                                i7 = iD16;
                                if (dVarC0.isNull(iD5)) {
                                    strL12 = null;
                                } else {
                                    strL12 = dVarC0.L1(iD5);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper17 = CommonTypesConverter.stringToSecurityStringWrapper(strL12);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper17, "stringToSecurityStringWrapper(...)");
                                if (dVarC0.isNull(iD6)) {
                                    strL13 = null;
                                } else {
                                    strL13 = dVarC0.L1(iD6);
                                }
                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper17, CommonTypesConverter.stringToSecurityStringWrapper(strL13));
                                if (dVarC0.isNull(iD7)) {
                                    strL14 = null;
                                } else {
                                    strL14 = dVarC0.L1(iD7);
                                }
                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strL14));
                                if (dVarC0.isNull(iD8)) {
                                    strL15 = null;
                                } else {
                                    strL15 = dVarC0.L1(iD8);
                                }
                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strL15));
                                if (dVarC0.isNull(iD9)) {
                                    strL16 = null;
                                } else {
                                    strL16 = dVarC0.L1(iD9);
                                }
                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strL16));
                                if (dVarC0.isNull(iD10)) {
                                    strL17 = null;
                                } else {
                                    strL17 = dVarC0.L1(iD10);
                                }
                                itineraryItemEntity.setType(strL17);
                                if (((int) dVarC0.getLong(iD11)) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                itineraryItemEntity.setManageable(z);
                                if (dVarC0.isNull(i2)) {
                                    strL18 = null;
                                } else {
                                    strL18 = dVarC0.L1(i2);
                                }
                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strL18));
                                if (dVarC0.isNull(i)) {
                                    strL19 = null;
                                } else {
                                    strL19 = dVarC0.L1(i);
                                }
                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strL19));
                                if (dVarC0.isNull(i4)) {
                                    strL20 = null;
                                } else {
                                    strL20 = dVarC0.L1(i4);
                                }
                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strL20));
                                if (dVarC0.isNull(i6)) {
                                    strL21 = null;
                                } else {
                                    strL21 = dVarC0.L1(i6);
                                }
                                itineraryItemEntity.setAsset(strL21);
                                if (dVarC0.isNull(i7)) {
                                    strL22 = null;
                                } else {
                                    strL22 = dVarC0.L1(i7);
                                }
                                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strL22));
                                i8 = iD17;
                                if (dVarC0.isNull(i8)) {
                                    i11 = iD18;
                                    if (dVarC0.isNull(i11)) {
                                        i9 = i7;
                                        i12 = iD19;
                                        if (dVarC0.isNull(i12)) {
                                            i10 = iD7;
                                            i13 = iD20;
                                            if (dVarC0.isNull(i13)) {
                                                i14 = i2;
                                                i17 = iD21;
                                                if (dVarC0.isNull(i17)) {
                                                    i15 = i;
                                                    i18 = iD22;
                                                    if (dVarC0.isNull(i18)) {
                                                        i16 = i4;
                                                        i19 = iD23;
                                                        if (dVarC0.isNull(i19)) {
                                                            i20 = iD8;
                                                            i21 = iD24;
                                                            if (dVarC0.isNull(i21)) {
                                                                iD9 = iD9;
                                                                i22 = iD25;
                                                                if (dVarC0.isNull(i22)) {
                                                                    iD10 = iD10;
                                                                    i23 = iD26;
                                                                    if (dVarC0.isNull(i23)) {
                                                                        if (dVarC0.isNull(i8)) {
                                                                            strL2 = null;
                                                                        } else {
                                                                            strL2 = dVarC0.L1(i8);
                                                                        }
                                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper18 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper18, "stringToSecurityStringWrapper(...)");
                                                                        if (dVarC0.isNull(i11)) {
                                                                            strL3 = null;
                                                                        } else {
                                                                            strL3 = dVarC0.L1(i11);
                                                                        }
                                                                        i24 = i11;
                                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper18, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                                        if (dVarC0.isNull(i12)) {
                                                                            strL4 = null;
                                                                        } else {
                                                                            strL4 = dVarC0.L1(i12);
                                                                        }
                                                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                                                        if (dVarC0.isNull(i13)) {
                                                                            strL5 = null;
                                                                        } else {
                                                                            strL5 = dVarC0.L1(i13);
                                                                        }
                                                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                                        if (dVarC0.isNull(i17)) {
                                                                            strL6 = null;
                                                                        } else {
                                                                            strL6 = dVarC0.L1(i17);
                                                                        }
                                                                        itineraryFacilityItemEntity.setLand(strL6);
                                                                        if (dVarC0.isNull(i18)) {
                                                                            strL7 = null;
                                                                        } else {
                                                                            strL7 = dVarC0.L1(i18);
                                                                        }
                                                                        itineraryFacilityItemEntity.setLocation(strL7);
                                                                        if (dVarC0.isNull(i19)) {
                                                                            strL8 = null;
                                                                        } else {
                                                                            strL8 = dVarC0.L1(i19);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                                                        if (dVarC0.isNull(i21)) {
                                                                            strL9 = null;
                                                                        } else {
                                                                            strL9 = dVarC0.L1(i21);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                                        if (dVarC0.isNull(i22)) {
                                                                            strL10 = null;
                                                                        } else {
                                                                            strL10 = dVarC0.L1(i22);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                                        if (dVarC0.isNull(i23)) {
                                                                            strL11 = null;
                                                                        } else {
                                                                            strL11 = dVarC0.L1(i23);
                                                                        }
                                                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                                                    } else {
                                                                        i24 = i11;
                                                                        itineraryFacilityItemEntity = null;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (dVarC0.isNull(iD5)) {
                                                            strL1 = null;
                                                        } else {
                                                            strL1 = dVarC0.L1(iD5);
                                                        }
                                                        if (strL1 != null) {
                                                            map = aVar;
                                                            Object value15 = MapsKt.getValue(map, strL1);
                                                            Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                                                            linkedHashSet = (Set) value15;
                                                        } else {
                                                            map = aVar;
                                                            linkedHashSet = new LinkedHashSet<>();
                                                        }
                                                        NonBookableItemWrapper nonBookableItemWrapper15 = new NonBookableItemWrapper();
                                                        dVar = dVarC0;
                                                        nonBookableItemWrapper15.setNonBookableItem(nonBookableItemEntity);
                                                        nonBookableItemWrapper15.setItineraryItem(itineraryItemEntity);
                                                        nonBookableItemWrapper15.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                        nonBookableItemWrapper15.setGuests(linkedHashSet);
                                                        ArrayList arrayList17 = arrayList;
                                                        arrayList17.add(nonBookableItemWrapper15);
                                                        iD7 = i10;
                                                        arrayList2 = arrayList17;
                                                        iD15 = i6;
                                                        aVar = map;
                                                        i25 = i14;
                                                        iD18 = i24;
                                                        dVarC0 = dVar;
                                                        iD6 = iD6;
                                                        iD24 = i21;
                                                        iD26 = i23;
                                                        iD8 = i20;
                                                        iD10 = iD10;
                                                        iD21 = i17;
                                                        iD23 = i19;
                                                        iD4 = i3;
                                                        iD2 = i5;
                                                        i26 = i15;
                                                        iD14 = i16;
                                                        iD20 = i13;
                                                        iD19 = i12;
                                                        iD16 = i9;
                                                        iD17 = i8;
                                                        iD = iD;
                                                        iD25 = i22;
                                                        iD9 = iD9;
                                                        iD22 = i18;
                                                        iD3 = iD3;
                                                    }
                                                    iD10 = iD10;
                                                    i23 = iD26;
                                                    if (dVarC0.isNull(i8)) {
                                                        strL2 = null;
                                                    } else {
                                                        strL2 = dVarC0.L1(i8);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper19 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper19, "stringToSecurityStringWrapper(...)");
                                                    if (dVarC0.isNull(i11)) {
                                                        strL3 = null;
                                                    } else {
                                                        strL3 = dVarC0.L1(i11);
                                                    }
                                                    i24 = i11;
                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper19, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                    if (dVarC0.isNull(i12)) {
                                                        strL4 = null;
                                                    } else {
                                                        strL4 = dVarC0.L1(i12);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                                    if (dVarC0.isNull(i13)) {
                                                        strL5 = null;
                                                    } else {
                                                        strL5 = dVarC0.L1(i13);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                    if (dVarC0.isNull(i17)) {
                                                        strL6 = null;
                                                    } else {
                                                        strL6 = dVarC0.L1(i17);
                                                    }
                                                    itineraryFacilityItemEntity.setLand(strL6);
                                                    if (dVarC0.isNull(i18)) {
                                                        strL7 = null;
                                                    } else {
                                                        strL7 = dVarC0.L1(i18);
                                                    }
                                                    itineraryFacilityItemEntity.setLocation(strL7);
                                                    if (dVarC0.isNull(i19)) {
                                                        strL8 = null;
                                                    } else {
                                                        strL8 = dVarC0.L1(i19);
                                                    }
                                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                                    if (dVarC0.isNull(i21)) {
                                                        strL9 = null;
                                                    } else {
                                                        strL9 = dVarC0.L1(i21);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                    if (dVarC0.isNull(i22)) {
                                                        strL10 = null;
                                                    } else {
                                                        strL10 = dVarC0.L1(i22);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                    if (dVarC0.isNull(i23)) {
                                                        strL11 = null;
                                                    } else {
                                                        strL11 = dVarC0.L1(i23);
                                                    }
                                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                                    if (dVarC0.isNull(iD5)) {
                                                        strL1 = null;
                                                    } else {
                                                        strL1 = dVarC0.L1(iD5);
                                                    }
                                                    if (strL1 != null) {
                                                        map = aVar;
                                                        Object value16 = MapsKt.getValue(map, strL1);
                                                        Intrinsics.checkNotNullExpressionValue(value16, "getValue(...)");
                                                        linkedHashSet = (Set) value16;
                                                    } else {
                                                        map = aVar;
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NonBookableItemWrapper nonBookableItemWrapper16 = new NonBookableItemWrapper();
                                                    dVar = dVarC0;
                                                    nonBookableItemWrapper16.setNonBookableItem(nonBookableItemEntity);
                                                    nonBookableItemWrapper16.setItineraryItem(itineraryItemEntity);
                                                    nonBookableItemWrapper16.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nonBookableItemWrapper16.setGuests(linkedHashSet);
                                                    ArrayList arrayList18 = arrayList;
                                                    arrayList18.add(nonBookableItemWrapper16);
                                                    iD7 = i10;
                                                    arrayList2 = arrayList18;
                                                    iD15 = i6;
                                                    aVar = map;
                                                    i25 = i14;
                                                    iD18 = i24;
                                                    dVarC0 = dVar;
                                                    iD6 = iD6;
                                                    iD24 = i21;
                                                    iD26 = i23;
                                                    iD8 = i20;
                                                    iD10 = iD10;
                                                    iD21 = i17;
                                                    iD23 = i19;
                                                    iD4 = i3;
                                                    iD2 = i5;
                                                    i26 = i15;
                                                    iD14 = i16;
                                                    iD20 = i13;
                                                    iD19 = i12;
                                                    iD16 = i9;
                                                    iD17 = i8;
                                                    iD = iD;
                                                    iD25 = i22;
                                                    iD9 = iD9;
                                                    iD22 = i18;
                                                    iD3 = iD3;
                                                }
                                                i22 = iD25;
                                                i23 = iD26;
                                                if (dVarC0.isNull(i8)) {
                                                    strL2 = null;
                                                } else {
                                                    strL2 = dVarC0.L1(i8);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper110 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper110, "stringToSecurityStringWrapper(...)");
                                                if (dVarC0.isNull(i11)) {
                                                    strL3 = null;
                                                } else {
                                                    strL3 = dVarC0.L1(i11);
                                                }
                                                i24 = i11;
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper110, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                if (dVarC0.isNull(i12)) {
                                                    strL4 = null;
                                                } else {
                                                    strL4 = dVarC0.L1(i12);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                                if (dVarC0.isNull(i13)) {
                                                    strL5 = null;
                                                } else {
                                                    strL5 = dVarC0.L1(i13);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                if (dVarC0.isNull(i17)) {
                                                    strL6 = null;
                                                } else {
                                                    strL6 = dVarC0.L1(i17);
                                                }
                                                itineraryFacilityItemEntity.setLand(strL6);
                                                if (dVarC0.isNull(i18)) {
                                                    strL7 = null;
                                                } else {
                                                    strL7 = dVarC0.L1(i18);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strL7);
                                                if (dVarC0.isNull(i19)) {
                                                    strL8 = null;
                                                } else {
                                                    strL8 = dVarC0.L1(i19);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strL8);
                                                if (dVarC0.isNull(i21)) {
                                                    strL9 = null;
                                                } else {
                                                    strL9 = dVarC0.L1(i21);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                if (dVarC0.isNull(i22)) {
                                                    strL10 = null;
                                                } else {
                                                    strL10 = dVarC0.L1(i22);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                if (dVarC0.isNull(i23)) {
                                                    strL11 = null;
                                                } else {
                                                    strL11 = dVarC0.L1(i23);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                                if (dVarC0.isNull(iD5)) {
                                                    strL1 = null;
                                                } else {
                                                    strL1 = dVarC0.L1(iD5);
                                                }
                                                if (strL1 != null) {
                                                    map = aVar;
                                                    Object value17 = MapsKt.getValue(map, strL1);
                                                    Intrinsics.checkNotNullExpressionValue(value17, "getValue(...)");
                                                    linkedHashSet = (Set) value17;
                                                } else {
                                                    map = aVar;
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NonBookableItemWrapper nonBookableItemWrapper17 = new NonBookableItemWrapper();
                                                dVar = dVarC0;
                                                nonBookableItemWrapper17.setNonBookableItem(nonBookableItemEntity);
                                                nonBookableItemWrapper17.setItineraryItem(itineraryItemEntity);
                                                nonBookableItemWrapper17.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nonBookableItemWrapper17.setGuests(linkedHashSet);
                                                ArrayList arrayList19 = arrayList;
                                                arrayList19.add(nonBookableItemWrapper17);
                                                iD7 = i10;
                                                arrayList2 = arrayList19;
                                                iD15 = i6;
                                                aVar = map;
                                                i25 = i14;
                                                iD18 = i24;
                                                dVarC0 = dVar;
                                                iD6 = iD6;
                                                iD24 = i21;
                                                iD26 = i23;
                                                iD8 = i20;
                                                iD10 = iD10;
                                                iD21 = i17;
                                                iD23 = i19;
                                                iD4 = i3;
                                                iD2 = i5;
                                                i26 = i15;
                                                iD14 = i16;
                                                iD20 = i13;
                                                iD19 = i12;
                                                iD16 = i9;
                                                iD17 = i8;
                                                iD = iD;
                                                iD25 = i22;
                                                iD9 = iD9;
                                                iD22 = i18;
                                                iD3 = iD3;
                                            }
                                            i20 = iD8;
                                            i21 = iD24;
                                            i22 = iD25;
                                            i23 = iD26;
                                            if (dVarC0.isNull(i8)) {
                                                strL2 = null;
                                            } else {
                                                strL2 = dVarC0.L1(i8);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper111 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper111, "stringToSecurityStringWrapper(...)");
                                            if (dVarC0.isNull(i11)) {
                                                strL3 = null;
                                            } else {
                                                strL3 = dVarC0.L1(i11);
                                            }
                                            i24 = i11;
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper111, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                            if (dVarC0.isNull(i12)) {
                                                strL4 = null;
                                            } else {
                                                strL4 = dVarC0.L1(i12);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                            if (dVarC0.isNull(i13)) {
                                                strL5 = null;
                                            } else {
                                                strL5 = dVarC0.L1(i13);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                            if (dVarC0.isNull(i17)) {
                                                strL6 = null;
                                            } else {
                                                strL6 = dVarC0.L1(i17);
                                            }
                                            itineraryFacilityItemEntity.setLand(strL6);
                                            if (dVarC0.isNull(i18)) {
                                                strL7 = null;
                                            } else {
                                                strL7 = dVarC0.L1(i18);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strL7);
                                            if (dVarC0.isNull(i19)) {
                                                strL8 = null;
                                            } else {
                                                strL8 = dVarC0.L1(i19);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                            if (dVarC0.isNull(i21)) {
                                                strL9 = null;
                                            } else {
                                                strL9 = dVarC0.L1(i21);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                            if (dVarC0.isNull(i22)) {
                                                strL10 = null;
                                            } else {
                                                strL10 = dVarC0.L1(i22);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                            if (dVarC0.isNull(i23)) {
                                                strL11 = null;
                                            } else {
                                                strL11 = dVarC0.L1(i23);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                            if (dVarC0.isNull(iD5)) {
                                                strL1 = null;
                                            } else {
                                                strL1 = dVarC0.L1(iD5);
                                            }
                                            if (strL1 != null) {
                                                map = aVar;
                                                Object value18 = MapsKt.getValue(map, strL1);
                                                Intrinsics.checkNotNullExpressionValue(value18, "getValue(...)");
                                                linkedHashSet = (Set) value18;
                                            } else {
                                                map = aVar;
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NonBookableItemWrapper nonBookableItemWrapper18 = new NonBookableItemWrapper();
                                            dVar = dVarC0;
                                            nonBookableItemWrapper18.setNonBookableItem(nonBookableItemEntity);
                                            nonBookableItemWrapper18.setItineraryItem(itineraryItemEntity);
                                            nonBookableItemWrapper18.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nonBookableItemWrapper18.setGuests(linkedHashSet);
                                            ArrayList arrayList110 = arrayList;
                                            arrayList110.add(nonBookableItemWrapper18);
                                            iD7 = i10;
                                            arrayList2 = arrayList110;
                                            iD15 = i6;
                                            aVar = map;
                                            i25 = i14;
                                            iD18 = i24;
                                            dVarC0 = dVar;
                                            iD6 = iD6;
                                            iD24 = i21;
                                            iD26 = i23;
                                            iD8 = i20;
                                            iD10 = iD10;
                                            iD21 = i17;
                                            iD23 = i19;
                                            iD4 = i3;
                                            iD2 = i5;
                                            i26 = i15;
                                            iD14 = i16;
                                            iD20 = i13;
                                            iD19 = i12;
                                            iD16 = i9;
                                            iD17 = i8;
                                            iD = iD;
                                            iD25 = i22;
                                            iD9 = iD9;
                                            iD22 = i18;
                                            iD3 = iD3;
                                        } else {
                                            i10 = iD7;
                                            i14 = i2;
                                            i15 = i;
                                            i13 = iD20;
                                            i17 = iD21;
                                            i18 = iD22;
                                        }
                                        i16 = i4;
                                        i20 = iD8;
                                        iD9 = iD9;
                                        i19 = iD23;
                                        i21 = iD24;
                                        i22 = iD25;
                                        iD10 = iD10;
                                        i23 = iD26;
                                        if (dVarC0.isNull(i8)) {
                                            strL2 = null;
                                        } else {
                                            strL2 = dVarC0.L1(i8);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper112 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper112, "stringToSecurityStringWrapper(...)");
                                        if (dVarC0.isNull(i11)) {
                                            strL3 = null;
                                        } else {
                                            strL3 = dVarC0.L1(i11);
                                        }
                                        i24 = i11;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper112, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                        if (dVarC0.isNull(i12)) {
                                            strL4 = null;
                                        } else {
                                            strL4 = dVarC0.L1(i12);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                        if (dVarC0.isNull(i13)) {
                                            strL5 = null;
                                        } else {
                                            strL5 = dVarC0.L1(i13);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                        if (dVarC0.isNull(i17)) {
                                            strL6 = null;
                                        } else {
                                            strL6 = dVarC0.L1(i17);
                                        }
                                        itineraryFacilityItemEntity.setLand(strL6);
                                        if (dVarC0.isNull(i18)) {
                                            strL7 = null;
                                        } else {
                                            strL7 = dVarC0.L1(i18);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strL7);
                                        if (dVarC0.isNull(i19)) {
                                            strL8 = null;
                                        } else {
                                            strL8 = dVarC0.L1(i19);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                        if (dVarC0.isNull(i21)) {
                                            strL9 = null;
                                        } else {
                                            strL9 = dVarC0.L1(i21);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                        if (dVarC0.isNull(i22)) {
                                            strL10 = null;
                                        } else {
                                            strL10 = dVarC0.L1(i22);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                        if (dVarC0.isNull(i23)) {
                                            strL11 = null;
                                        } else {
                                            strL11 = dVarC0.L1(i23);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                        if (dVarC0.isNull(iD5)) {
                                            strL1 = null;
                                        } else {
                                            strL1 = dVarC0.L1(iD5);
                                        }
                                        if (strL1 != null) {
                                            map = aVar;
                                            Object value19 = MapsKt.getValue(map, strL1);
                                            Intrinsics.checkNotNullExpressionValue(value19, "getValue(...)");
                                            linkedHashSet = (Set) value19;
                                        } else {
                                            map = aVar;
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NonBookableItemWrapper nonBookableItemWrapper19 = new NonBookableItemWrapper();
                                        dVar = dVarC0;
                                        nonBookableItemWrapper19.setNonBookableItem(nonBookableItemEntity);
                                        nonBookableItemWrapper19.setItineraryItem(itineraryItemEntity);
                                        nonBookableItemWrapper19.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nonBookableItemWrapper19.setGuests(linkedHashSet);
                                        ArrayList arrayList111 = arrayList;
                                        arrayList111.add(nonBookableItemWrapper19);
                                        iD7 = i10;
                                        arrayList2 = arrayList111;
                                        iD15 = i6;
                                        aVar = map;
                                        i25 = i14;
                                        iD18 = i24;
                                        dVarC0 = dVar;
                                        iD6 = iD6;
                                        iD24 = i21;
                                        iD26 = i23;
                                        iD8 = i20;
                                        iD10 = iD10;
                                        iD21 = i17;
                                        iD23 = i19;
                                        iD4 = i3;
                                        iD2 = i5;
                                        i26 = i15;
                                        iD14 = i16;
                                        iD20 = i13;
                                        iD19 = i12;
                                        iD16 = i9;
                                        iD17 = i8;
                                        iD = iD;
                                        iD25 = i22;
                                        iD9 = iD9;
                                        iD22 = i18;
                                        iD3 = iD3;
                                    } else {
                                        i9 = i7;
                                        i10 = iD7;
                                        i14 = i2;
                                        i12 = iD19;
                                        i13 = iD20;
                                        i17 = iD21;
                                    }
                                    i15 = i;
                                    i16 = i4;
                                    i20 = iD8;
                                    i18 = iD22;
                                    i19 = iD23;
                                    i21 = iD24;
                                    i22 = iD25;
                                    i23 = iD26;
                                    if (dVarC0.isNull(i8)) {
                                        strL2 = null;
                                    } else {
                                        strL2 = dVarC0.L1(i8);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper113 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper113, "stringToSecurityStringWrapper(...)");
                                    if (dVarC0.isNull(i11)) {
                                        strL3 = null;
                                    } else {
                                        strL3 = dVarC0.L1(i11);
                                    }
                                    i24 = i11;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper113, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                    if (dVarC0.isNull(i12)) {
                                        strL4 = null;
                                    } else {
                                        strL4 = dVarC0.L1(i12);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                    if (dVarC0.isNull(i13)) {
                                        strL5 = null;
                                    } else {
                                        strL5 = dVarC0.L1(i13);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                    if (dVarC0.isNull(i17)) {
                                        strL6 = null;
                                    } else {
                                        strL6 = dVarC0.L1(i17);
                                    }
                                    itineraryFacilityItemEntity.setLand(strL6);
                                    if (dVarC0.isNull(i18)) {
                                        strL7 = null;
                                    } else {
                                        strL7 = dVarC0.L1(i18);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strL7);
                                    if (dVarC0.isNull(i19)) {
                                        strL8 = null;
                                    } else {
                                        strL8 = dVarC0.L1(i19);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                    if (dVarC0.isNull(i21)) {
                                        strL9 = null;
                                    } else {
                                        strL9 = dVarC0.L1(i21);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                    if (dVarC0.isNull(i22)) {
                                        strL10 = null;
                                    } else {
                                        strL10 = dVarC0.L1(i22);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                    if (dVarC0.isNull(i23)) {
                                        strL11 = null;
                                    } else {
                                        strL11 = dVarC0.L1(i23);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                    if (dVarC0.isNull(iD5)) {
                                        strL1 = null;
                                    } else {
                                        strL1 = dVarC0.L1(iD5);
                                    }
                                    if (strL1 != null) {
                                        map = aVar;
                                        Object value110 = MapsKt.getValue(map, strL1);
                                        Intrinsics.checkNotNullExpressionValue(value110, "getValue(...)");
                                        linkedHashSet = (Set) value110;
                                    } else {
                                        map = aVar;
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NonBookableItemWrapper nonBookableItemWrapper110 = new NonBookableItemWrapper();
                                    dVar = dVarC0;
                                    nonBookableItemWrapper110.setNonBookableItem(nonBookableItemEntity);
                                    nonBookableItemWrapper110.setItineraryItem(itineraryItemEntity);
                                    nonBookableItemWrapper110.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nonBookableItemWrapper110.setGuests(linkedHashSet);
                                    ArrayList arrayList112 = arrayList;
                                    arrayList112.add(nonBookableItemWrapper110);
                                    iD7 = i10;
                                    arrayList2 = arrayList112;
                                    iD15 = i6;
                                    aVar = map;
                                    i25 = i14;
                                    iD18 = i24;
                                    dVarC0 = dVar;
                                    iD6 = iD6;
                                    iD24 = i21;
                                    iD26 = i23;
                                    iD8 = i20;
                                    iD10 = iD10;
                                    iD21 = i17;
                                    iD23 = i19;
                                    iD4 = i3;
                                    iD2 = i5;
                                    i26 = i15;
                                    iD14 = i16;
                                    iD20 = i13;
                                    iD19 = i12;
                                    iD16 = i9;
                                    iD17 = i8;
                                    iD = iD;
                                    iD25 = i22;
                                    iD9 = iD9;
                                    iD22 = i18;
                                    iD3 = iD3;
                                } else {
                                    i9 = i7;
                                    i10 = iD7;
                                    i11 = iD18;
                                    i12 = iD19;
                                    i13 = iD20;
                                }
                                i14 = i2;
                                i15 = i;
                                i16 = i4;
                                i17 = iD21;
                                i18 = iD22;
                                i19 = iD23;
                                i20 = iD8;
                                i21 = iD24;
                                i22 = iD25;
                                i23 = iD26;
                                if (dVarC0.isNull(i8)) {
                                    strL2 = null;
                                } else {
                                    strL2 = dVarC0.L1(i8);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper114 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper114, "stringToSecurityStringWrapper(...)");
                                if (dVarC0.isNull(i11)) {
                                    strL3 = null;
                                } else {
                                    strL3 = dVarC0.L1(i11);
                                }
                                i24 = i11;
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper114, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                if (dVarC0.isNull(i12)) {
                                    strL4 = null;
                                } else {
                                    strL4 = dVarC0.L1(i12);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                if (dVarC0.isNull(i13)) {
                                    strL5 = null;
                                } else {
                                    strL5 = dVarC0.L1(i13);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                if (dVarC0.isNull(i17)) {
                                    strL6 = null;
                                } else {
                                    strL6 = dVarC0.L1(i17);
                                }
                                itineraryFacilityItemEntity.setLand(strL6);
                                if (dVarC0.isNull(i18)) {
                                    strL7 = null;
                                } else {
                                    strL7 = dVarC0.L1(i18);
                                }
                                itineraryFacilityItemEntity.setLocation(strL7);
                                if (dVarC0.isNull(i19)) {
                                    strL8 = null;
                                } else {
                                    strL8 = dVarC0.L1(i19);
                                }
                                itineraryFacilityItemEntity.setResortArea(strL8);
                                if (dVarC0.isNull(i21)) {
                                    strL9 = null;
                                } else {
                                    strL9 = dVarC0.L1(i21);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                if (dVarC0.isNull(i22)) {
                                    strL10 = null;
                                } else {
                                    strL10 = dVarC0.L1(i22);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                if (dVarC0.isNull(i23)) {
                                    strL11 = null;
                                } else {
                                    strL11 = dVarC0.L1(i23);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                if (dVarC0.isNull(iD5)) {
                                    strL1 = null;
                                } else {
                                    strL1 = dVarC0.L1(iD5);
                                }
                                if (strL1 != null) {
                                    map = aVar;
                                    Object value111 = MapsKt.getValue(map, strL1);
                                    Intrinsics.checkNotNullExpressionValue(value111, "getValue(...)");
                                    linkedHashSet = (Set) value111;
                                } else {
                                    map = aVar;
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                NonBookableItemWrapper nonBookableItemWrapper111 = new NonBookableItemWrapper();
                                dVar = dVarC0;
                                nonBookableItemWrapper111.setNonBookableItem(nonBookableItemEntity);
                                nonBookableItemWrapper111.setItineraryItem(itineraryItemEntity);
                                nonBookableItemWrapper111.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                nonBookableItemWrapper111.setGuests(linkedHashSet);
                                ArrayList arrayList113 = arrayList;
                                arrayList113.add(nonBookableItemWrapper111);
                                iD7 = i10;
                                arrayList2 = arrayList113;
                                iD15 = i6;
                                aVar = map;
                                i25 = i14;
                                iD18 = i24;
                                dVarC0 = dVar;
                                iD6 = iD6;
                                iD24 = i21;
                                iD26 = i23;
                                iD8 = i20;
                                iD10 = iD10;
                                iD21 = i17;
                                iD23 = i19;
                                iD4 = i3;
                                iD2 = i5;
                                i26 = i15;
                                iD14 = i16;
                                iD20 = i13;
                                iD19 = i12;
                                iD16 = i9;
                                iD17 = i8;
                                iD = iD;
                                iD25 = i22;
                                iD9 = iD9;
                                iD22 = i18;
                                iD3 = iD3;
                            }
                            i5 = iD2;
                            i6 = iD15;
                            arrayList = arrayList2;
                            i7 = iD16;
                            if (dVarC0.isNull(iD5)) {
                                strL12 = null;
                            } else {
                                strL12 = dVarC0.L1(iD5);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper115 = CommonTypesConverter.stringToSecurityStringWrapper(strL12);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper115, "stringToSecurityStringWrapper(...)");
                            if (dVarC0.isNull(iD6)) {
                                strL13 = null;
                            } else {
                                strL13 = dVarC0.L1(iD6);
                            }
                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper115, CommonTypesConverter.stringToSecurityStringWrapper(strL13));
                            if (dVarC0.isNull(iD7)) {
                                strL14 = null;
                            } else {
                                strL14 = dVarC0.L1(iD7);
                            }
                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strL14));
                            if (dVarC0.isNull(iD8)) {
                                strL15 = null;
                            } else {
                                strL15 = dVarC0.L1(iD8);
                            }
                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strL15));
                            if (dVarC0.isNull(iD9)) {
                                strL16 = null;
                            } else {
                                strL16 = dVarC0.L1(iD9);
                            }
                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strL16));
                            if (dVarC0.isNull(iD10)) {
                                strL17 = null;
                            } else {
                                strL17 = dVarC0.L1(iD10);
                            }
                            itineraryItemEntity.setType(strL17);
                            if (((int) dVarC0.getLong(iD11)) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            itineraryItemEntity.setManageable(z);
                            if (dVarC0.isNull(i2)) {
                                strL18 = null;
                            } else {
                                strL18 = dVarC0.L1(i2);
                            }
                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strL18));
                            if (dVarC0.isNull(i)) {
                                strL19 = null;
                            } else {
                                strL19 = dVarC0.L1(i);
                            }
                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strL19));
                            if (dVarC0.isNull(i4)) {
                                strL20 = null;
                            } else {
                                strL20 = dVarC0.L1(i4);
                            }
                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strL20));
                            if (dVarC0.isNull(i6)) {
                                strL21 = null;
                            } else {
                                strL21 = dVarC0.L1(i6);
                            }
                            itineraryItemEntity.setAsset(strL21);
                            if (dVarC0.isNull(i7)) {
                                strL22 = null;
                            } else {
                                strL22 = dVarC0.L1(i7);
                            }
                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strL22));
                            i8 = iD17;
                            if (dVarC0.isNull(i8)) {
                                i11 = iD18;
                                if (dVarC0.isNull(i11)) {
                                    i9 = i7;
                                    i12 = iD19;
                                    if (dVarC0.isNull(i12)) {
                                        i10 = iD7;
                                        i13 = iD20;
                                        if (dVarC0.isNull(i13)) {
                                            i14 = i2;
                                            i17 = iD21;
                                            if (dVarC0.isNull(i17)) {
                                                i15 = i;
                                                i18 = iD22;
                                                if (dVarC0.isNull(i18)) {
                                                    i16 = i4;
                                                    i19 = iD23;
                                                    if (dVarC0.isNull(i19)) {
                                                        i20 = iD8;
                                                        i21 = iD24;
                                                        if (dVarC0.isNull(i21)) {
                                                            iD9 = iD9;
                                                            i22 = iD25;
                                                            if (dVarC0.isNull(i22)) {
                                                                iD10 = iD10;
                                                                i23 = iD26;
                                                                if (dVarC0.isNull(i23)) {
                                                                    if (dVarC0.isNull(i8)) {
                                                                        strL2 = null;
                                                                    } else {
                                                                        strL2 = dVarC0.L1(i8);
                                                                    }
                                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper116 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper116, "stringToSecurityStringWrapper(...)");
                                                                    if (dVarC0.isNull(i11)) {
                                                                        strL3 = null;
                                                                    } else {
                                                                        strL3 = dVarC0.L1(i11);
                                                                    }
                                                                    i24 = i11;
                                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper116, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                                    if (dVarC0.isNull(i12)) {
                                                                        strL4 = null;
                                                                    } else {
                                                                        strL4 = dVarC0.L1(i12);
                                                                    }
                                                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                                                    if (dVarC0.isNull(i13)) {
                                                                        strL5 = null;
                                                                    } else {
                                                                        strL5 = dVarC0.L1(i13);
                                                                    }
                                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                                    if (dVarC0.isNull(i17)) {
                                                                        strL6 = null;
                                                                    } else {
                                                                        strL6 = dVarC0.L1(i17);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLand(strL6);
                                                                    if (dVarC0.isNull(i18)) {
                                                                        strL7 = null;
                                                                    } else {
                                                                        strL7 = dVarC0.L1(i18);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLocation(strL7);
                                                                    if (dVarC0.isNull(i19)) {
                                                                        strL8 = null;
                                                                    } else {
                                                                        strL8 = dVarC0.L1(i19);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                                                    if (dVarC0.isNull(i21)) {
                                                                        strL9 = null;
                                                                    } else {
                                                                        strL9 = dVarC0.L1(i21);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                                    if (dVarC0.isNull(i22)) {
                                                                        strL10 = null;
                                                                    } else {
                                                                        strL10 = dVarC0.L1(i22);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                                    if (dVarC0.isNull(i23)) {
                                                                        strL11 = null;
                                                                    } else {
                                                                        strL11 = dVarC0.L1(i23);
                                                                    }
                                                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                                                } else {
                                                                    i24 = i11;
                                                                    itineraryFacilityItemEntity = null;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (dVarC0.isNull(iD5)) {
                                                        strL1 = null;
                                                    } else {
                                                        strL1 = dVarC0.L1(iD5);
                                                    }
                                                    if (strL1 != null) {
                                                        map = aVar;
                                                        Object value112 = MapsKt.getValue(map, strL1);
                                                        Intrinsics.checkNotNullExpressionValue(value112, "getValue(...)");
                                                        linkedHashSet = (Set) value112;
                                                    } else {
                                                        map = aVar;
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NonBookableItemWrapper nonBookableItemWrapper112 = new NonBookableItemWrapper();
                                                    dVar = dVarC0;
                                                    nonBookableItemWrapper112.setNonBookableItem(nonBookableItemEntity);
                                                    nonBookableItemWrapper112.setItineraryItem(itineraryItemEntity);
                                                    nonBookableItemWrapper112.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nonBookableItemWrapper112.setGuests(linkedHashSet);
                                                    ArrayList arrayList114 = arrayList;
                                                    arrayList114.add(nonBookableItemWrapper112);
                                                    iD7 = i10;
                                                    arrayList2 = arrayList114;
                                                    iD15 = i6;
                                                    aVar = map;
                                                    i25 = i14;
                                                    iD18 = i24;
                                                    dVarC0 = dVar;
                                                    iD6 = iD6;
                                                    iD24 = i21;
                                                    iD26 = i23;
                                                    iD8 = i20;
                                                    iD10 = iD10;
                                                    iD21 = i17;
                                                    iD23 = i19;
                                                    iD4 = i3;
                                                    iD2 = i5;
                                                    i26 = i15;
                                                    iD14 = i16;
                                                    iD20 = i13;
                                                    iD19 = i12;
                                                    iD16 = i9;
                                                    iD17 = i8;
                                                    iD = iD;
                                                    iD25 = i22;
                                                    iD9 = iD9;
                                                    iD22 = i18;
                                                    iD3 = iD3;
                                                }
                                                iD10 = iD10;
                                                i23 = iD26;
                                                if (dVarC0.isNull(i8)) {
                                                    strL2 = null;
                                                } else {
                                                    strL2 = dVarC0.L1(i8);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper117 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper117, "stringToSecurityStringWrapper(...)");
                                                if (dVarC0.isNull(i11)) {
                                                    strL3 = null;
                                                } else {
                                                    strL3 = dVarC0.L1(i11);
                                                }
                                                i24 = i11;
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper117, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                if (dVarC0.isNull(i12)) {
                                                    strL4 = null;
                                                } else {
                                                    strL4 = dVarC0.L1(i12);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                                if (dVarC0.isNull(i13)) {
                                                    strL5 = null;
                                                } else {
                                                    strL5 = dVarC0.L1(i13);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                if (dVarC0.isNull(i17)) {
                                                    strL6 = null;
                                                } else {
                                                    strL6 = dVarC0.L1(i17);
                                                }
                                                itineraryFacilityItemEntity.setLand(strL6);
                                                if (dVarC0.isNull(i18)) {
                                                    strL7 = null;
                                                } else {
                                                    strL7 = dVarC0.L1(i18);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strL7);
                                                if (dVarC0.isNull(i19)) {
                                                    strL8 = null;
                                                } else {
                                                    strL8 = dVarC0.L1(i19);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strL8);
                                                if (dVarC0.isNull(i21)) {
                                                    strL9 = null;
                                                } else {
                                                    strL9 = dVarC0.L1(i21);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                if (dVarC0.isNull(i22)) {
                                                    strL10 = null;
                                                } else {
                                                    strL10 = dVarC0.L1(i22);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                if (dVarC0.isNull(i23)) {
                                                    strL11 = null;
                                                } else {
                                                    strL11 = dVarC0.L1(i23);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                                if (dVarC0.isNull(iD5)) {
                                                    strL1 = null;
                                                } else {
                                                    strL1 = dVarC0.L1(iD5);
                                                }
                                                if (strL1 != null) {
                                                    map = aVar;
                                                    Object value113 = MapsKt.getValue(map, strL1);
                                                    Intrinsics.checkNotNullExpressionValue(value113, "getValue(...)");
                                                    linkedHashSet = (Set) value113;
                                                } else {
                                                    map = aVar;
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NonBookableItemWrapper nonBookableItemWrapper113 = new NonBookableItemWrapper();
                                                dVar = dVarC0;
                                                nonBookableItemWrapper113.setNonBookableItem(nonBookableItemEntity);
                                                nonBookableItemWrapper113.setItineraryItem(itineraryItemEntity);
                                                nonBookableItemWrapper113.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nonBookableItemWrapper113.setGuests(linkedHashSet);
                                                ArrayList arrayList115 = arrayList;
                                                arrayList115.add(nonBookableItemWrapper113);
                                                iD7 = i10;
                                                arrayList2 = arrayList115;
                                                iD15 = i6;
                                                aVar = map;
                                                i25 = i14;
                                                iD18 = i24;
                                                dVarC0 = dVar;
                                                iD6 = iD6;
                                                iD24 = i21;
                                                iD26 = i23;
                                                iD8 = i20;
                                                iD10 = iD10;
                                                iD21 = i17;
                                                iD23 = i19;
                                                iD4 = i3;
                                                iD2 = i5;
                                                i26 = i15;
                                                iD14 = i16;
                                                iD20 = i13;
                                                iD19 = i12;
                                                iD16 = i9;
                                                iD17 = i8;
                                                iD = iD;
                                                iD25 = i22;
                                                iD9 = iD9;
                                                iD22 = i18;
                                                iD3 = iD3;
                                            }
                                            i22 = iD25;
                                            i23 = iD26;
                                            if (dVarC0.isNull(i8)) {
                                                strL2 = null;
                                            } else {
                                                strL2 = dVarC0.L1(i8);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper118 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper118, "stringToSecurityStringWrapper(...)");
                                            if (dVarC0.isNull(i11)) {
                                                strL3 = null;
                                            } else {
                                                strL3 = dVarC0.L1(i11);
                                            }
                                            i24 = i11;
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper118, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                            if (dVarC0.isNull(i12)) {
                                                strL4 = null;
                                            } else {
                                                strL4 = dVarC0.L1(i12);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                            if (dVarC0.isNull(i13)) {
                                                strL5 = null;
                                            } else {
                                                strL5 = dVarC0.L1(i13);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                            if (dVarC0.isNull(i17)) {
                                                strL6 = null;
                                            } else {
                                                strL6 = dVarC0.L1(i17);
                                            }
                                            itineraryFacilityItemEntity.setLand(strL6);
                                            if (dVarC0.isNull(i18)) {
                                                strL7 = null;
                                            } else {
                                                strL7 = dVarC0.L1(i18);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strL7);
                                            if (dVarC0.isNull(i19)) {
                                                strL8 = null;
                                            } else {
                                                strL8 = dVarC0.L1(i19);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                            if (dVarC0.isNull(i21)) {
                                                strL9 = null;
                                            } else {
                                                strL9 = dVarC0.L1(i21);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                            if (dVarC0.isNull(i22)) {
                                                strL10 = null;
                                            } else {
                                                strL10 = dVarC0.L1(i22);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                            if (dVarC0.isNull(i23)) {
                                                strL11 = null;
                                            } else {
                                                strL11 = dVarC0.L1(i23);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                            if (dVarC0.isNull(iD5)) {
                                                strL1 = null;
                                            } else {
                                                strL1 = dVarC0.L1(iD5);
                                            }
                                            if (strL1 != null) {
                                                map = aVar;
                                                Object value114 = MapsKt.getValue(map, strL1);
                                                Intrinsics.checkNotNullExpressionValue(value114, "getValue(...)");
                                                linkedHashSet = (Set) value114;
                                            } else {
                                                map = aVar;
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NonBookableItemWrapper nonBookableItemWrapper114 = new NonBookableItemWrapper();
                                            dVar = dVarC0;
                                            nonBookableItemWrapper114.setNonBookableItem(nonBookableItemEntity);
                                            nonBookableItemWrapper114.setItineraryItem(itineraryItemEntity);
                                            nonBookableItemWrapper114.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nonBookableItemWrapper114.setGuests(linkedHashSet);
                                            ArrayList arrayList116 = arrayList;
                                            arrayList116.add(nonBookableItemWrapper114);
                                            iD7 = i10;
                                            arrayList2 = arrayList116;
                                            iD15 = i6;
                                            aVar = map;
                                            i25 = i14;
                                            iD18 = i24;
                                            dVarC0 = dVar;
                                            iD6 = iD6;
                                            iD24 = i21;
                                            iD26 = i23;
                                            iD8 = i20;
                                            iD10 = iD10;
                                            iD21 = i17;
                                            iD23 = i19;
                                            iD4 = i3;
                                            iD2 = i5;
                                            i26 = i15;
                                            iD14 = i16;
                                            iD20 = i13;
                                            iD19 = i12;
                                            iD16 = i9;
                                            iD17 = i8;
                                            iD = iD;
                                            iD25 = i22;
                                            iD9 = iD9;
                                            iD22 = i18;
                                            iD3 = iD3;
                                        }
                                        i20 = iD8;
                                        i21 = iD24;
                                        i22 = iD25;
                                        i23 = iD26;
                                        if (dVarC0.isNull(i8)) {
                                            strL2 = null;
                                        } else {
                                            strL2 = dVarC0.L1(i8);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper119 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper119, "stringToSecurityStringWrapper(...)");
                                        if (dVarC0.isNull(i11)) {
                                            strL3 = null;
                                        } else {
                                            strL3 = dVarC0.L1(i11);
                                        }
                                        i24 = i11;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper119, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                        if (dVarC0.isNull(i12)) {
                                            strL4 = null;
                                        } else {
                                            strL4 = dVarC0.L1(i12);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                        if (dVarC0.isNull(i13)) {
                                            strL5 = null;
                                        } else {
                                            strL5 = dVarC0.L1(i13);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                        if (dVarC0.isNull(i17)) {
                                            strL6 = null;
                                        } else {
                                            strL6 = dVarC0.L1(i17);
                                        }
                                        itineraryFacilityItemEntity.setLand(strL6);
                                        if (dVarC0.isNull(i18)) {
                                            strL7 = null;
                                        } else {
                                            strL7 = dVarC0.L1(i18);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strL7);
                                        if (dVarC0.isNull(i19)) {
                                            strL8 = null;
                                        } else {
                                            strL8 = dVarC0.L1(i19);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                        if (dVarC0.isNull(i21)) {
                                            strL9 = null;
                                        } else {
                                            strL9 = dVarC0.L1(i21);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                        if (dVarC0.isNull(i22)) {
                                            strL10 = null;
                                        } else {
                                            strL10 = dVarC0.L1(i22);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                        if (dVarC0.isNull(i23)) {
                                            strL11 = null;
                                        } else {
                                            strL11 = dVarC0.L1(i23);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                        if (dVarC0.isNull(iD5)) {
                                            strL1 = null;
                                        } else {
                                            strL1 = dVarC0.L1(iD5);
                                        }
                                        if (strL1 != null) {
                                            map = aVar;
                                            Object value115 = MapsKt.getValue(map, strL1);
                                            Intrinsics.checkNotNullExpressionValue(value115, "getValue(...)");
                                            linkedHashSet = (Set) value115;
                                        } else {
                                            map = aVar;
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NonBookableItemWrapper nonBookableItemWrapper115 = new NonBookableItemWrapper();
                                        dVar = dVarC0;
                                        nonBookableItemWrapper115.setNonBookableItem(nonBookableItemEntity);
                                        nonBookableItemWrapper115.setItineraryItem(itineraryItemEntity);
                                        nonBookableItemWrapper115.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nonBookableItemWrapper115.setGuests(linkedHashSet);
                                        ArrayList arrayList117 = arrayList;
                                        arrayList117.add(nonBookableItemWrapper115);
                                        iD7 = i10;
                                        arrayList2 = arrayList117;
                                        iD15 = i6;
                                        aVar = map;
                                        i25 = i14;
                                        iD18 = i24;
                                        dVarC0 = dVar;
                                        iD6 = iD6;
                                        iD24 = i21;
                                        iD26 = i23;
                                        iD8 = i20;
                                        iD10 = iD10;
                                        iD21 = i17;
                                        iD23 = i19;
                                        iD4 = i3;
                                        iD2 = i5;
                                        i26 = i15;
                                        iD14 = i16;
                                        iD20 = i13;
                                        iD19 = i12;
                                        iD16 = i9;
                                        iD17 = i8;
                                        iD = iD;
                                        iD25 = i22;
                                        iD9 = iD9;
                                        iD22 = i18;
                                        iD3 = iD3;
                                    } else {
                                        i10 = iD7;
                                        i14 = i2;
                                        i15 = i;
                                        i13 = iD20;
                                        i17 = iD21;
                                        i18 = iD22;
                                    }
                                    i16 = i4;
                                    i20 = iD8;
                                    iD9 = iD9;
                                    i19 = iD23;
                                    i21 = iD24;
                                    i22 = iD25;
                                    iD10 = iD10;
                                    i23 = iD26;
                                    if (dVarC0.isNull(i8)) {
                                        strL2 = null;
                                    } else {
                                        strL2 = dVarC0.L1(i8);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1110 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1110, "stringToSecurityStringWrapper(...)");
                                    if (dVarC0.isNull(i11)) {
                                        strL3 = null;
                                    } else {
                                        strL3 = dVarC0.L1(i11);
                                    }
                                    i24 = i11;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1110, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                    if (dVarC0.isNull(i12)) {
                                        strL4 = null;
                                    } else {
                                        strL4 = dVarC0.L1(i12);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                    if (dVarC0.isNull(i13)) {
                                        strL5 = null;
                                    } else {
                                        strL5 = dVarC0.L1(i13);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                    if (dVarC0.isNull(i17)) {
                                        strL6 = null;
                                    } else {
                                        strL6 = dVarC0.L1(i17);
                                    }
                                    itineraryFacilityItemEntity.setLand(strL6);
                                    if (dVarC0.isNull(i18)) {
                                        strL7 = null;
                                    } else {
                                        strL7 = dVarC0.L1(i18);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strL7);
                                    if (dVarC0.isNull(i19)) {
                                        strL8 = null;
                                    } else {
                                        strL8 = dVarC0.L1(i19);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                    if (dVarC0.isNull(i21)) {
                                        strL9 = null;
                                    } else {
                                        strL9 = dVarC0.L1(i21);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                    if (dVarC0.isNull(i22)) {
                                        strL10 = null;
                                    } else {
                                        strL10 = dVarC0.L1(i22);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                    if (dVarC0.isNull(i23)) {
                                        strL11 = null;
                                    } else {
                                        strL11 = dVarC0.L1(i23);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                    if (dVarC0.isNull(iD5)) {
                                        strL1 = null;
                                    } else {
                                        strL1 = dVarC0.L1(iD5);
                                    }
                                    if (strL1 != null) {
                                        map = aVar;
                                        Object value116 = MapsKt.getValue(map, strL1);
                                        Intrinsics.checkNotNullExpressionValue(value116, "getValue(...)");
                                        linkedHashSet = (Set) value116;
                                    } else {
                                        map = aVar;
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NonBookableItemWrapper nonBookableItemWrapper116 = new NonBookableItemWrapper();
                                    dVar = dVarC0;
                                    nonBookableItemWrapper116.setNonBookableItem(nonBookableItemEntity);
                                    nonBookableItemWrapper116.setItineraryItem(itineraryItemEntity);
                                    nonBookableItemWrapper116.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nonBookableItemWrapper116.setGuests(linkedHashSet);
                                    ArrayList arrayList118 = arrayList;
                                    arrayList118.add(nonBookableItemWrapper116);
                                    iD7 = i10;
                                    arrayList2 = arrayList118;
                                    iD15 = i6;
                                    aVar = map;
                                    i25 = i14;
                                    iD18 = i24;
                                    dVarC0 = dVar;
                                    iD6 = iD6;
                                    iD24 = i21;
                                    iD26 = i23;
                                    iD8 = i20;
                                    iD10 = iD10;
                                    iD21 = i17;
                                    iD23 = i19;
                                    iD4 = i3;
                                    iD2 = i5;
                                    i26 = i15;
                                    iD14 = i16;
                                    iD20 = i13;
                                    iD19 = i12;
                                    iD16 = i9;
                                    iD17 = i8;
                                    iD = iD;
                                    iD25 = i22;
                                    iD9 = iD9;
                                    iD22 = i18;
                                    iD3 = iD3;
                                } else {
                                    i9 = i7;
                                    i10 = iD7;
                                    i14 = i2;
                                    i12 = iD19;
                                    i13 = iD20;
                                    i17 = iD21;
                                }
                                i15 = i;
                                i16 = i4;
                                i20 = iD8;
                                i18 = iD22;
                                i19 = iD23;
                                i21 = iD24;
                                i22 = iD25;
                                i23 = iD26;
                                if (dVarC0.isNull(i8)) {
                                    strL2 = null;
                                } else {
                                    strL2 = dVarC0.L1(i8);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1111 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1111, "stringToSecurityStringWrapper(...)");
                                if (dVarC0.isNull(i11)) {
                                    strL3 = null;
                                } else {
                                    strL3 = dVarC0.L1(i11);
                                }
                                i24 = i11;
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1111, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                if (dVarC0.isNull(i12)) {
                                    strL4 = null;
                                } else {
                                    strL4 = dVarC0.L1(i12);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                if (dVarC0.isNull(i13)) {
                                    strL5 = null;
                                } else {
                                    strL5 = dVarC0.L1(i13);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                if (dVarC0.isNull(i17)) {
                                    strL6 = null;
                                } else {
                                    strL6 = dVarC0.L1(i17);
                                }
                                itineraryFacilityItemEntity.setLand(strL6);
                                if (dVarC0.isNull(i18)) {
                                    strL7 = null;
                                } else {
                                    strL7 = dVarC0.L1(i18);
                                }
                                itineraryFacilityItemEntity.setLocation(strL7);
                                if (dVarC0.isNull(i19)) {
                                    strL8 = null;
                                } else {
                                    strL8 = dVarC0.L1(i19);
                                }
                                itineraryFacilityItemEntity.setResortArea(strL8);
                                if (dVarC0.isNull(i21)) {
                                    strL9 = null;
                                } else {
                                    strL9 = dVarC0.L1(i21);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                if (dVarC0.isNull(i22)) {
                                    strL10 = null;
                                } else {
                                    strL10 = dVarC0.L1(i22);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                if (dVarC0.isNull(i23)) {
                                    strL11 = null;
                                } else {
                                    strL11 = dVarC0.L1(i23);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                if (dVarC0.isNull(iD5)) {
                                    strL1 = null;
                                } else {
                                    strL1 = dVarC0.L1(iD5);
                                }
                                if (strL1 != null) {
                                    map = aVar;
                                    Object value117 = MapsKt.getValue(map, strL1);
                                    Intrinsics.checkNotNullExpressionValue(value117, "getValue(...)");
                                    linkedHashSet = (Set) value117;
                                } else {
                                    map = aVar;
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                NonBookableItemWrapper nonBookableItemWrapper117 = new NonBookableItemWrapper();
                                dVar = dVarC0;
                                nonBookableItemWrapper117.setNonBookableItem(nonBookableItemEntity);
                                nonBookableItemWrapper117.setItineraryItem(itineraryItemEntity);
                                nonBookableItemWrapper117.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                nonBookableItemWrapper117.setGuests(linkedHashSet);
                                ArrayList arrayList119 = arrayList;
                                arrayList119.add(nonBookableItemWrapper117);
                                iD7 = i10;
                                arrayList2 = arrayList119;
                                iD15 = i6;
                                aVar = map;
                                i25 = i14;
                                iD18 = i24;
                                dVarC0 = dVar;
                                iD6 = iD6;
                                iD24 = i21;
                                iD26 = i23;
                                iD8 = i20;
                                iD10 = iD10;
                                iD21 = i17;
                                iD23 = i19;
                                iD4 = i3;
                                iD2 = i5;
                                i26 = i15;
                                iD14 = i16;
                                iD20 = i13;
                                iD19 = i12;
                                iD16 = i9;
                                iD17 = i8;
                                iD = iD;
                                iD25 = i22;
                                iD9 = iD9;
                                iD22 = i18;
                                iD3 = iD3;
                            } else {
                                i9 = i7;
                                i10 = iD7;
                                i11 = iD18;
                                i12 = iD19;
                                i13 = iD20;
                            }
                            i14 = i2;
                            i15 = i;
                            i16 = i4;
                            i17 = iD21;
                            i18 = iD22;
                            i19 = iD23;
                            i20 = iD8;
                            i21 = iD24;
                            i22 = iD25;
                            i23 = iD26;
                            if (dVarC0.isNull(i8)) {
                                strL2 = null;
                            } else {
                                strL2 = dVarC0.L1(i8);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1112 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1112, "stringToSecurityStringWrapper(...)");
                            if (dVarC0.isNull(i11)) {
                                strL3 = null;
                            } else {
                                strL3 = dVarC0.L1(i11);
                            }
                            i24 = i11;
                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1112, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                            if (dVarC0.isNull(i12)) {
                                strL4 = null;
                            } else {
                                strL4 = dVarC0.L1(i12);
                            }
                            itineraryFacilityItemEntity.setFacilityName(strL4);
                            if (dVarC0.isNull(i13)) {
                                strL5 = null;
                            } else {
                                strL5 = dVarC0.L1(i13);
                            }
                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                            if (dVarC0.isNull(i17)) {
                                strL6 = null;
                            } else {
                                strL6 = dVarC0.L1(i17);
                            }
                            itineraryFacilityItemEntity.setLand(strL6);
                            if (dVarC0.isNull(i18)) {
                                strL7 = null;
                            } else {
                                strL7 = dVarC0.L1(i18);
                            }
                            itineraryFacilityItemEntity.setLocation(strL7);
                            if (dVarC0.isNull(i19)) {
                                strL8 = null;
                            } else {
                                strL8 = dVarC0.L1(i19);
                            }
                            itineraryFacilityItemEntity.setResortArea(strL8);
                            if (dVarC0.isNull(i21)) {
                                strL9 = null;
                            } else {
                                strL9 = dVarC0.L1(i21);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                            if (dVarC0.isNull(i22)) {
                                strL10 = null;
                            } else {
                                strL10 = dVarC0.L1(i22);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                            if (dVarC0.isNull(i23)) {
                                strL11 = null;
                            } else {
                                strL11 = dVarC0.L1(i23);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strL11);
                            if (dVarC0.isNull(iD5)) {
                                strL1 = null;
                            } else {
                                strL1 = dVarC0.L1(iD5);
                            }
                            if (strL1 != null) {
                                map = aVar;
                                Object value118 = MapsKt.getValue(map, strL1);
                                Intrinsics.checkNotNullExpressionValue(value118, "getValue(...)");
                                linkedHashSet = (Set) value118;
                            } else {
                                map = aVar;
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            NonBookableItemWrapper nonBookableItemWrapper118 = new NonBookableItemWrapper();
                            dVar = dVarC0;
                            nonBookableItemWrapper118.setNonBookableItem(nonBookableItemEntity);
                            nonBookableItemWrapper118.setItineraryItem(itineraryItemEntity);
                            nonBookableItemWrapper118.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            nonBookableItemWrapper118.setGuests(linkedHashSet);
                            ArrayList arrayList1110 = arrayList;
                            arrayList1110.add(nonBookableItemWrapper118);
                            iD7 = i10;
                            arrayList2 = arrayList1110;
                            iD15 = i6;
                            aVar = map;
                            i25 = i14;
                            iD18 = i24;
                            dVarC0 = dVar;
                            iD6 = iD6;
                            iD24 = i21;
                            iD26 = i23;
                            iD8 = i20;
                            iD10 = iD10;
                            iD21 = i17;
                            iD23 = i19;
                            iD4 = i3;
                            iD2 = i5;
                            i26 = i15;
                            iD14 = i16;
                            iD20 = i13;
                            iD19 = i12;
                            iD16 = i9;
                            iD17 = i8;
                            iD = iD;
                            iD25 = i22;
                            iD9 = iD9;
                            iD22 = i18;
                            iD3 = iD3;
                        } else {
                            i = i26;
                        }
                    } else {
                        i = i26;
                        i2 = i25;
                    }
                    if (dVarC0.isNull(i8)) {
                        i11 = iD18;
                        if (dVarC0.isNull(i11)) {
                            i9 = i7;
                            i12 = iD19;
                            if (dVarC0.isNull(i12)) {
                                i10 = iD7;
                                i13 = iD20;
                                if (dVarC0.isNull(i13)) {
                                    i14 = i2;
                                    i17 = iD21;
                                    if (dVarC0.isNull(i17)) {
                                        i15 = i;
                                        i18 = iD22;
                                        if (dVarC0.isNull(i18)) {
                                            i16 = i4;
                                            i19 = iD23;
                                            if (dVarC0.isNull(i19)) {
                                                i20 = iD8;
                                                i21 = iD24;
                                                if (dVarC0.isNull(i21)) {
                                                    iD9 = iD9;
                                                    i22 = iD25;
                                                    if (dVarC0.isNull(i22)) {
                                                        iD10 = iD10;
                                                        i23 = iD26;
                                                        if (dVarC0.isNull(i23)) {
                                                            if (dVarC0.isNull(i8)) {
                                                                strL2 = null;
                                                            } else {
                                                                strL2 = dVarC0.L1(i8);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1113 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1113, "stringToSecurityStringWrapper(...)");
                                                            if (dVarC0.isNull(i11)) {
                                                                strL3 = null;
                                                            } else {
                                                                strL3 = dVarC0.L1(i11);
                                                            }
                                                            i24 = i11;
                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1113, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                            if (dVarC0.isNull(i12)) {
                                                                strL4 = null;
                                                            } else {
                                                                strL4 = dVarC0.L1(i12);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                                            if (dVarC0.isNull(i13)) {
                                                                strL5 = null;
                                                            } else {
                                                                strL5 = dVarC0.L1(i13);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                            if (dVarC0.isNull(i17)) {
                                                                strL6 = null;
                                                            } else {
                                                                strL6 = dVarC0.L1(i17);
                                                            }
                                                            itineraryFacilityItemEntity.setLand(strL6);
                                                            if (dVarC0.isNull(i18)) {
                                                                strL7 = null;
                                                            } else {
                                                                strL7 = dVarC0.L1(i18);
                                                            }
                                                            itineraryFacilityItemEntity.setLocation(strL7);
                                                            if (dVarC0.isNull(i19)) {
                                                                strL8 = null;
                                                            } else {
                                                                strL8 = dVarC0.L1(i19);
                                                            }
                                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                                            if (dVarC0.isNull(i21)) {
                                                                strL9 = null;
                                                            } else {
                                                                strL9 = dVarC0.L1(i21);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                            if (dVarC0.isNull(i22)) {
                                                                strL10 = null;
                                                            } else {
                                                                strL10 = dVarC0.L1(i22);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                            if (dVarC0.isNull(i23)) {
                                                                strL11 = null;
                                                            } else {
                                                                strL11 = dVarC0.L1(i23);
                                                            }
                                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                                        } else {
                                                            i24 = i11;
                                                            itineraryFacilityItemEntity = null;
                                                        }
                                                    }
                                                }
                                            }
                                            if (dVarC0.isNull(iD5)) {
                                                strL1 = null;
                                            } else {
                                                strL1 = dVarC0.L1(iD5);
                                            }
                                            if (strL1 != null) {
                                                map = aVar;
                                                Object value119 = MapsKt.getValue(map, strL1);
                                                Intrinsics.checkNotNullExpressionValue(value119, "getValue(...)");
                                                linkedHashSet = (Set) value119;
                                            } else {
                                                map = aVar;
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NonBookableItemWrapper nonBookableItemWrapper119 = new NonBookableItemWrapper();
                                            dVar = dVarC0;
                                            nonBookableItemWrapper119.setNonBookableItem(nonBookableItemEntity);
                                            nonBookableItemWrapper119.setItineraryItem(itineraryItemEntity);
                                            nonBookableItemWrapper119.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nonBookableItemWrapper119.setGuests(linkedHashSet);
                                            ArrayList arrayList1111 = arrayList;
                                            arrayList1111.add(nonBookableItemWrapper119);
                                            iD7 = i10;
                                            arrayList2 = arrayList1111;
                                            iD15 = i6;
                                            aVar = map;
                                            i25 = i14;
                                            iD18 = i24;
                                            dVarC0 = dVar;
                                            iD6 = iD6;
                                            iD24 = i21;
                                            iD26 = i23;
                                            iD8 = i20;
                                            iD10 = iD10;
                                            iD21 = i17;
                                            iD23 = i19;
                                            iD4 = i3;
                                            iD2 = i5;
                                            i26 = i15;
                                            iD14 = i16;
                                            iD20 = i13;
                                            iD19 = i12;
                                            iD16 = i9;
                                            iD17 = i8;
                                            iD = iD;
                                            iD25 = i22;
                                            iD9 = iD9;
                                            iD22 = i18;
                                            iD3 = iD3;
                                        }
                                        iD10 = iD10;
                                        i23 = iD26;
                                        if (dVarC0.isNull(i8)) {
                                            strL2 = null;
                                        } else {
                                            strL2 = dVarC0.L1(i8);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1114 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1114, "stringToSecurityStringWrapper(...)");
                                        if (dVarC0.isNull(i11)) {
                                            strL3 = null;
                                        } else {
                                            strL3 = dVarC0.L1(i11);
                                        }
                                        i24 = i11;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1114, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                        if (dVarC0.isNull(i12)) {
                                            strL4 = null;
                                        } else {
                                            strL4 = dVarC0.L1(i12);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                        if (dVarC0.isNull(i13)) {
                                            strL5 = null;
                                        } else {
                                            strL5 = dVarC0.L1(i13);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                        if (dVarC0.isNull(i17)) {
                                            strL6 = null;
                                        } else {
                                            strL6 = dVarC0.L1(i17);
                                        }
                                        itineraryFacilityItemEntity.setLand(strL6);
                                        if (dVarC0.isNull(i18)) {
                                            strL7 = null;
                                        } else {
                                            strL7 = dVarC0.L1(i18);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strL7);
                                        if (dVarC0.isNull(i19)) {
                                            strL8 = null;
                                        } else {
                                            strL8 = dVarC0.L1(i19);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                        if (dVarC0.isNull(i21)) {
                                            strL9 = null;
                                        } else {
                                            strL9 = dVarC0.L1(i21);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                        if (dVarC0.isNull(i22)) {
                                            strL10 = null;
                                        } else {
                                            strL10 = dVarC0.L1(i22);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                        if (dVarC0.isNull(i23)) {
                                            strL11 = null;
                                        } else {
                                            strL11 = dVarC0.L1(i23);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                        if (dVarC0.isNull(iD5)) {
                                            strL1 = null;
                                        } else {
                                            strL1 = dVarC0.L1(iD5);
                                        }
                                        if (strL1 != null) {
                                            map = aVar;
                                            Object value1110 = MapsKt.getValue(map, strL1);
                                            Intrinsics.checkNotNullExpressionValue(value1110, "getValue(...)");
                                            linkedHashSet = (Set) value1110;
                                        } else {
                                            map = aVar;
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NonBookableItemWrapper nonBookableItemWrapper1110 = new NonBookableItemWrapper();
                                        dVar = dVarC0;
                                        nonBookableItemWrapper1110.setNonBookableItem(nonBookableItemEntity);
                                        nonBookableItemWrapper1110.setItineraryItem(itineraryItemEntity);
                                        nonBookableItemWrapper1110.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nonBookableItemWrapper1110.setGuests(linkedHashSet);
                                        ArrayList arrayList1112 = arrayList;
                                        arrayList1112.add(nonBookableItemWrapper1110);
                                        iD7 = i10;
                                        arrayList2 = arrayList1112;
                                        iD15 = i6;
                                        aVar = map;
                                        i25 = i14;
                                        iD18 = i24;
                                        dVarC0 = dVar;
                                        iD6 = iD6;
                                        iD24 = i21;
                                        iD26 = i23;
                                        iD8 = i20;
                                        iD10 = iD10;
                                        iD21 = i17;
                                        iD23 = i19;
                                        iD4 = i3;
                                        iD2 = i5;
                                        i26 = i15;
                                        iD14 = i16;
                                        iD20 = i13;
                                        iD19 = i12;
                                        iD16 = i9;
                                        iD17 = i8;
                                        iD = iD;
                                        iD25 = i22;
                                        iD9 = iD9;
                                        iD22 = i18;
                                        iD3 = iD3;
                                    }
                                    i22 = iD25;
                                    i23 = iD26;
                                    if (dVarC0.isNull(i8)) {
                                        strL2 = null;
                                    } else {
                                        strL2 = dVarC0.L1(i8);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1115 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1115, "stringToSecurityStringWrapper(...)");
                                    if (dVarC0.isNull(i11)) {
                                        strL3 = null;
                                    } else {
                                        strL3 = dVarC0.L1(i11);
                                    }
                                    i24 = i11;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1115, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                    if (dVarC0.isNull(i12)) {
                                        strL4 = null;
                                    } else {
                                        strL4 = dVarC0.L1(i12);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                    if (dVarC0.isNull(i13)) {
                                        strL5 = null;
                                    } else {
                                        strL5 = dVarC0.L1(i13);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                    if (dVarC0.isNull(i17)) {
                                        strL6 = null;
                                    } else {
                                        strL6 = dVarC0.L1(i17);
                                    }
                                    itineraryFacilityItemEntity.setLand(strL6);
                                    if (dVarC0.isNull(i18)) {
                                        strL7 = null;
                                    } else {
                                        strL7 = dVarC0.L1(i18);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strL7);
                                    if (dVarC0.isNull(i19)) {
                                        strL8 = null;
                                    } else {
                                        strL8 = dVarC0.L1(i19);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                    if (dVarC0.isNull(i21)) {
                                        strL9 = null;
                                    } else {
                                        strL9 = dVarC0.L1(i21);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                    if (dVarC0.isNull(i22)) {
                                        strL10 = null;
                                    } else {
                                        strL10 = dVarC0.L1(i22);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                    if (dVarC0.isNull(i23)) {
                                        strL11 = null;
                                    } else {
                                        strL11 = dVarC0.L1(i23);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                    if (dVarC0.isNull(iD5)) {
                                        strL1 = null;
                                    } else {
                                        strL1 = dVarC0.L1(iD5);
                                    }
                                    if (strL1 != null) {
                                        map = aVar;
                                        Object value1111 = MapsKt.getValue(map, strL1);
                                        Intrinsics.checkNotNullExpressionValue(value1111, "getValue(...)");
                                        linkedHashSet = (Set) value1111;
                                    } else {
                                        map = aVar;
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NonBookableItemWrapper nonBookableItemWrapper1111 = new NonBookableItemWrapper();
                                    dVar = dVarC0;
                                    nonBookableItemWrapper1111.setNonBookableItem(nonBookableItemEntity);
                                    nonBookableItemWrapper1111.setItineraryItem(itineraryItemEntity);
                                    nonBookableItemWrapper1111.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nonBookableItemWrapper1111.setGuests(linkedHashSet);
                                    ArrayList arrayList1113 = arrayList;
                                    arrayList1113.add(nonBookableItemWrapper1111);
                                    iD7 = i10;
                                    arrayList2 = arrayList1113;
                                    iD15 = i6;
                                    aVar = map;
                                    i25 = i14;
                                    iD18 = i24;
                                    dVarC0 = dVar;
                                    iD6 = iD6;
                                    iD24 = i21;
                                    iD26 = i23;
                                    iD8 = i20;
                                    iD10 = iD10;
                                    iD21 = i17;
                                    iD23 = i19;
                                    iD4 = i3;
                                    iD2 = i5;
                                    i26 = i15;
                                    iD14 = i16;
                                    iD20 = i13;
                                    iD19 = i12;
                                    iD16 = i9;
                                    iD17 = i8;
                                    iD = iD;
                                    iD25 = i22;
                                    iD9 = iD9;
                                    iD22 = i18;
                                    iD3 = iD3;
                                }
                                i20 = iD8;
                                i21 = iD24;
                                i22 = iD25;
                                i23 = iD26;
                                if (dVarC0.isNull(i8)) {
                                    strL2 = null;
                                } else {
                                    strL2 = dVarC0.L1(i8);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1116 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1116, "stringToSecurityStringWrapper(...)");
                                if (dVarC0.isNull(i11)) {
                                    strL3 = null;
                                } else {
                                    strL3 = dVarC0.L1(i11);
                                }
                                i24 = i11;
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1116, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                if (dVarC0.isNull(i12)) {
                                    strL4 = null;
                                } else {
                                    strL4 = dVarC0.L1(i12);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                if (dVarC0.isNull(i13)) {
                                    strL5 = null;
                                } else {
                                    strL5 = dVarC0.L1(i13);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                if (dVarC0.isNull(i17)) {
                                    strL6 = null;
                                } else {
                                    strL6 = dVarC0.L1(i17);
                                }
                                itineraryFacilityItemEntity.setLand(strL6);
                                if (dVarC0.isNull(i18)) {
                                    strL7 = null;
                                } else {
                                    strL7 = dVarC0.L1(i18);
                                }
                                itineraryFacilityItemEntity.setLocation(strL7);
                                if (dVarC0.isNull(i19)) {
                                    strL8 = null;
                                } else {
                                    strL8 = dVarC0.L1(i19);
                                }
                                itineraryFacilityItemEntity.setResortArea(strL8);
                                if (dVarC0.isNull(i21)) {
                                    strL9 = null;
                                } else {
                                    strL9 = dVarC0.L1(i21);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                if (dVarC0.isNull(i22)) {
                                    strL10 = null;
                                } else {
                                    strL10 = dVarC0.L1(i22);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                if (dVarC0.isNull(i23)) {
                                    strL11 = null;
                                } else {
                                    strL11 = dVarC0.L1(i23);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                if (dVarC0.isNull(iD5)) {
                                    strL1 = null;
                                } else {
                                    strL1 = dVarC0.L1(iD5);
                                }
                                if (strL1 != null) {
                                    map = aVar;
                                    Object value1112 = MapsKt.getValue(map, strL1);
                                    Intrinsics.checkNotNullExpressionValue(value1112, "getValue(...)");
                                    linkedHashSet = (Set) value1112;
                                } else {
                                    map = aVar;
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                NonBookableItemWrapper nonBookableItemWrapper1112 = new NonBookableItemWrapper();
                                dVar = dVarC0;
                                nonBookableItemWrapper1112.setNonBookableItem(nonBookableItemEntity);
                                nonBookableItemWrapper1112.setItineraryItem(itineraryItemEntity);
                                nonBookableItemWrapper1112.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                nonBookableItemWrapper1112.setGuests(linkedHashSet);
                                ArrayList arrayList1114 = arrayList;
                                arrayList1114.add(nonBookableItemWrapper1112);
                                iD7 = i10;
                                arrayList2 = arrayList1114;
                                iD15 = i6;
                                aVar = map;
                                i25 = i14;
                                iD18 = i24;
                                dVarC0 = dVar;
                                iD6 = iD6;
                                iD24 = i21;
                                iD26 = i23;
                                iD8 = i20;
                                iD10 = iD10;
                                iD21 = i17;
                                iD23 = i19;
                                iD4 = i3;
                                iD2 = i5;
                                i26 = i15;
                                iD14 = i16;
                                iD20 = i13;
                                iD19 = i12;
                                iD16 = i9;
                                iD17 = i8;
                                iD = iD;
                                iD25 = i22;
                                iD9 = iD9;
                                iD22 = i18;
                                iD3 = iD3;
                            } else {
                                i10 = iD7;
                                i14 = i2;
                                i15 = i;
                                i13 = iD20;
                                i17 = iD21;
                                i18 = iD22;
                            }
                            i16 = i4;
                            i20 = iD8;
                            iD9 = iD9;
                            i19 = iD23;
                            i21 = iD24;
                            i22 = iD25;
                            iD10 = iD10;
                            i23 = iD26;
                            if (dVarC0.isNull(i8)) {
                                strL2 = null;
                            } else {
                                strL2 = dVarC0.L1(i8);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1117 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1117, "stringToSecurityStringWrapper(...)");
                            if (dVarC0.isNull(i11)) {
                                strL3 = null;
                            } else {
                                strL3 = dVarC0.L1(i11);
                            }
                            i24 = i11;
                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1117, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                            if (dVarC0.isNull(i12)) {
                                strL4 = null;
                            } else {
                                strL4 = dVarC0.L1(i12);
                            }
                            itineraryFacilityItemEntity.setFacilityName(strL4);
                            if (dVarC0.isNull(i13)) {
                                strL5 = null;
                            } else {
                                strL5 = dVarC0.L1(i13);
                            }
                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                            if (dVarC0.isNull(i17)) {
                                strL6 = null;
                            } else {
                                strL6 = dVarC0.L1(i17);
                            }
                            itineraryFacilityItemEntity.setLand(strL6);
                            if (dVarC0.isNull(i18)) {
                                strL7 = null;
                            } else {
                                strL7 = dVarC0.L1(i18);
                            }
                            itineraryFacilityItemEntity.setLocation(strL7);
                            if (dVarC0.isNull(i19)) {
                                strL8 = null;
                            } else {
                                strL8 = dVarC0.L1(i19);
                            }
                            itineraryFacilityItemEntity.setResortArea(strL8);
                            if (dVarC0.isNull(i21)) {
                                strL9 = null;
                            } else {
                                strL9 = dVarC0.L1(i21);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                            if (dVarC0.isNull(i22)) {
                                strL10 = null;
                            } else {
                                strL10 = dVarC0.L1(i22);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                            if (dVarC0.isNull(i23)) {
                                strL11 = null;
                            } else {
                                strL11 = dVarC0.L1(i23);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strL11);
                            if (dVarC0.isNull(iD5)) {
                                strL1 = null;
                            } else {
                                strL1 = dVarC0.L1(iD5);
                            }
                            if (strL1 != null) {
                                map = aVar;
                                Object value1113 = MapsKt.getValue(map, strL1);
                                Intrinsics.checkNotNullExpressionValue(value1113, "getValue(...)");
                                linkedHashSet = (Set) value1113;
                            } else {
                                map = aVar;
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            NonBookableItemWrapper nonBookableItemWrapper1113 = new NonBookableItemWrapper();
                            dVar = dVarC0;
                            nonBookableItemWrapper1113.setNonBookableItem(nonBookableItemEntity);
                            nonBookableItemWrapper1113.setItineraryItem(itineraryItemEntity);
                            nonBookableItemWrapper1113.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            nonBookableItemWrapper1113.setGuests(linkedHashSet);
                            ArrayList arrayList1115 = arrayList;
                            arrayList1115.add(nonBookableItemWrapper1113);
                            iD7 = i10;
                            arrayList2 = arrayList1115;
                            iD15 = i6;
                            aVar = map;
                            i25 = i14;
                            iD18 = i24;
                            dVarC0 = dVar;
                            iD6 = iD6;
                            iD24 = i21;
                            iD26 = i23;
                            iD8 = i20;
                            iD10 = iD10;
                            iD21 = i17;
                            iD23 = i19;
                            iD4 = i3;
                            iD2 = i5;
                            i26 = i15;
                            iD14 = i16;
                            iD20 = i13;
                            iD19 = i12;
                            iD16 = i9;
                            iD17 = i8;
                            iD = iD;
                            iD25 = i22;
                            iD9 = iD9;
                            iD22 = i18;
                            iD3 = iD3;
                        } else {
                            i9 = i7;
                            i10 = iD7;
                            i14 = i2;
                            i12 = iD19;
                            i13 = iD20;
                            i17 = iD21;
                        }
                        i15 = i;
                        i16 = i4;
                        i20 = iD8;
                        i18 = iD22;
                        i19 = iD23;
                        i21 = iD24;
                        i22 = iD25;
                        i23 = iD26;
                        if (dVarC0.isNull(i8)) {
                            strL2 = null;
                        } else {
                            strL2 = dVarC0.L1(i8);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1118 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1118, "stringToSecurityStringWrapper(...)");
                        if (dVarC0.isNull(i11)) {
                            strL3 = null;
                        } else {
                            strL3 = dVarC0.L1(i11);
                        }
                        i24 = i11;
                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1118, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                        if (dVarC0.isNull(i12)) {
                            strL4 = null;
                        } else {
                            strL4 = dVarC0.L1(i12);
                        }
                        itineraryFacilityItemEntity.setFacilityName(strL4);
                        if (dVarC0.isNull(i13)) {
                            strL5 = null;
                        } else {
                            strL5 = dVarC0.L1(i13);
                        }
                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                        if (dVarC0.isNull(i17)) {
                            strL6 = null;
                        } else {
                            strL6 = dVarC0.L1(i17);
                        }
                        itineraryFacilityItemEntity.setLand(strL6);
                        if (dVarC0.isNull(i18)) {
                            strL7 = null;
                        } else {
                            strL7 = dVarC0.L1(i18);
                        }
                        itineraryFacilityItemEntity.setLocation(strL7);
                        if (dVarC0.isNull(i19)) {
                            strL8 = null;
                        } else {
                            strL8 = dVarC0.L1(i19);
                        }
                        itineraryFacilityItemEntity.setResortArea(strL8);
                        if (dVarC0.isNull(i21)) {
                            strL9 = null;
                        } else {
                            strL9 = dVarC0.L1(i21);
                        }
                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                        if (dVarC0.isNull(i22)) {
                            strL10 = null;
                        } else {
                            strL10 = dVarC0.L1(i22);
                        }
                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                        if (dVarC0.isNull(i23)) {
                            strL11 = null;
                        } else {
                            strL11 = dVarC0.L1(i23);
                        }
                        itineraryFacilityItemEntity.setDineEvent(strL11);
                        if (dVarC0.isNull(iD5)) {
                            strL1 = null;
                        } else {
                            strL1 = dVarC0.L1(iD5);
                        }
                        if (strL1 != null) {
                            map = aVar;
                            Object value1114 = MapsKt.getValue(map, strL1);
                            Intrinsics.checkNotNullExpressionValue(value1114, "getValue(...)");
                            linkedHashSet = (Set) value1114;
                        } else {
                            map = aVar;
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        NonBookableItemWrapper nonBookableItemWrapper1114 = new NonBookableItemWrapper();
                        dVar = dVarC0;
                        nonBookableItemWrapper1114.setNonBookableItem(nonBookableItemEntity);
                        nonBookableItemWrapper1114.setItineraryItem(itineraryItemEntity);
                        nonBookableItemWrapper1114.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        nonBookableItemWrapper1114.setGuests(linkedHashSet);
                        ArrayList arrayList1116 = arrayList;
                        arrayList1116.add(nonBookableItemWrapper1114);
                        iD7 = i10;
                        arrayList2 = arrayList1116;
                        iD15 = i6;
                        aVar = map;
                        i25 = i14;
                        iD18 = i24;
                        dVarC0 = dVar;
                        iD6 = iD6;
                        iD24 = i21;
                        iD26 = i23;
                        iD8 = i20;
                        iD10 = iD10;
                        iD21 = i17;
                        iD23 = i19;
                        iD4 = i3;
                        iD2 = i5;
                        i26 = i15;
                        iD14 = i16;
                        iD20 = i13;
                        iD19 = i12;
                        iD16 = i9;
                        iD17 = i8;
                        iD = iD;
                        iD25 = i22;
                        iD9 = iD9;
                        iD22 = i18;
                        iD3 = iD3;
                    } else {
                        i9 = i7;
                        i10 = iD7;
                        i11 = iD18;
                        i12 = iD19;
                        i13 = iD20;
                    }
                    nonBookableItemWrapper1114.setNonBookableItem(nonBookableItemEntity);
                    nonBookableItemWrapper1114.setItineraryItem(itineraryItemEntity);
                    nonBookableItemWrapper1114.setItineraryFacilityItem(itineraryFacilityItemEntity);
                    nonBookableItemWrapper1114.setGuests(linkedHashSet);
                    ArrayList arrayList1117 = arrayList;
                    arrayList1117.add(nonBookableItemWrapper1114);
                    iD7 = i10;
                    arrayList2 = arrayList1117;
                    iD15 = i6;
                    aVar = map;
                    i25 = i14;
                    iD18 = i24;
                    dVarC0 = dVar;
                    iD6 = iD6;
                    iD24 = i21;
                    iD26 = i23;
                    iD8 = i20;
                    iD10 = iD10;
                    iD21 = i17;
                    iD23 = i19;
                    iD4 = i3;
                    iD2 = i5;
                    i26 = i15;
                    iD14 = i16;
                    iD20 = i13;
                    iD19 = i12;
                    iD16 = i9;
                    iD17 = i8;
                    iD = iD;
                    iD25 = i22;
                    iD9 = iD9;
                    iD22 = i18;
                    iD3 = iD3;
                } catch (Throwable th) {
                    th = th;
                }
                i3 = iD4;
                i4 = iD14;
                i5 = iD2;
                i6 = iD15;
                arrayList = arrayList2;
                i7 = iD16;
                if (dVarC0.isNull(iD5)) {
                    strL12 = null;
                } else {
                    strL12 = dVarC0.L1(iD5);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1119 = CommonTypesConverter.stringToSecurityStringWrapper(strL12);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1119, "stringToSecurityStringWrapper(...)");
                if (dVarC0.isNull(iD6)) {
                    strL13 = null;
                } else {
                    strL13 = dVarC0.L1(iD6);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper1119, CommonTypesConverter.stringToSecurityStringWrapper(strL13));
                if (dVarC0.isNull(iD7)) {
                    strL14 = null;
                } else {
                    strL14 = dVarC0.L1(iD7);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strL14));
                if (dVarC0.isNull(iD8)) {
                    strL15 = null;
                } else {
                    strL15 = dVarC0.L1(iD8);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strL15));
                if (dVarC0.isNull(iD9)) {
                    strL16 = null;
                } else {
                    strL16 = dVarC0.L1(iD9);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strL16));
                if (dVarC0.isNull(iD10)) {
                    strL17 = null;
                } else {
                    strL17 = dVarC0.L1(iD10);
                }
                itineraryItemEntity.setType(strL17);
                if (((int) dVarC0.getLong(iD11)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarC0.isNull(i2)) {
                    strL18 = null;
                } else {
                    strL18 = dVarC0.L1(i2);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strL18));
                if (dVarC0.isNull(i)) {
                    strL19 = null;
                } else {
                    strL19 = dVarC0.L1(i);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strL19));
                if (dVarC0.isNull(i4)) {
                    strL20 = null;
                } else {
                    strL20 = dVarC0.L1(i4);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strL20));
                if (dVarC0.isNull(i6)) {
                    strL21 = null;
                } else {
                    strL21 = dVarC0.L1(i6);
                }
                itineraryItemEntity.setAsset(strL21);
                if (dVarC0.isNull(i7)) {
                    strL22 = null;
                } else {
                    strL22 = dVarC0.L1(i7);
                }
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strL22));
                i8 = iD17;
                i14 = i2;
                i15 = i;
                i16 = i4;
                i17 = iD21;
                i18 = iD22;
                i19 = iD23;
                i20 = iD8;
                i21 = iD24;
                i22 = iD25;
                i23 = iD26;
                if (dVarC0.isNull(i8)) {
                    strL2 = null;
                } else {
                    strL2 = dVarC0.L1(i8);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper11110 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper11110, "stringToSecurityStringWrapper(...)");
                if (dVarC0.isNull(i11)) {
                    strL3 = null;
                } else {
                    strL3 = dVarC0.L1(i11);
                }
                i24 = i11;
                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper11110, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                if (dVarC0.isNull(i12)) {
                    strL4 = null;
                } else {
                    strL4 = dVarC0.L1(i12);
                }
                itineraryFacilityItemEntity.setFacilityName(strL4);
                if (dVarC0.isNull(i13)) {
                    strL5 = null;
                } else {
                    strL5 = dVarC0.L1(i13);
                }
                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                if (dVarC0.isNull(i17)) {
                    strL6 = null;
                } else {
                    strL6 = dVarC0.L1(i17);
                }
                itineraryFacilityItemEntity.setLand(strL6);
                if (dVarC0.isNull(i18)) {
                    strL7 = null;
                } else {
                    strL7 = dVarC0.L1(i18);
                }
                itineraryFacilityItemEntity.setLocation(strL7);
                if (dVarC0.isNull(i19)) {
                    strL8 = null;
                } else {
                    strL8 = dVarC0.L1(i19);
                }
                itineraryFacilityItemEntity.setResortArea(strL8);
                if (dVarC0.isNull(i21)) {
                    strL9 = null;
                } else {
                    strL9 = dVarC0.L1(i21);
                }
                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                if (dVarC0.isNull(i22)) {
                    strL10 = null;
                } else {
                    strL10 = dVarC0.L1(i22);
                }
                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                if (dVarC0.isNull(i23)) {
                    strL11 = null;
                } else {
                    strL11 = dVarC0.L1(i23);
                }
                itineraryFacilityItemEntity.setDineEvent(strL11);
                if (dVarC0.isNull(iD5)) {
                    strL1 = null;
                } else {
                    strL1 = dVarC0.L1(iD5);
                }
                if (strL1 != null) {
                    map = aVar;
                    Object value1115 = MapsKt.getValue(map, strL1);
                    Intrinsics.checkNotNullExpressionValue(value1115, "getValue(...)");
                    linkedHashSet = (Set) value1115;
                } else {
                    map = aVar;
                    linkedHashSet = new LinkedHashSet<>();
                }
                NonBookableItemWrapper nonBookableItemWrapper1115 = new NonBookableItemWrapper();
                dVar = dVarC0;
            }
            q9.d dVar2 = dVarC0;
            ArrayList arrayList20 = arrayList2;
            dVar2.close();
            return arrayList20;
        } catch (Throwable th2) {
            th = th2;
            dVar = dVarC0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:143:0x0306 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x030e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0316 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:149:0x031e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0326 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:153:0x032e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0336 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:157:0x033e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0346 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:161:0x034e  */
    /* JADX WARN: Code duplicated, block: B:162:0x034f  */
    /* JADX WARN: Code duplicated, block: B:171:0x036b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0374  */
    /* JADX WARN: Code duplicated, block: B:175:0x0377 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0388  */
    /* JADX WARN: Code duplicated, block: B:179:0x038b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:182:0x039e  */
    /* JADX WARN: Code duplicated, block: B:183:0x03a1 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:186:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:187:0x03b1 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:190:0x03be  */
    /* JADX WARN: Code duplicated, block: B:191:0x03c1 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:194:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d1 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:198:0x03de  */
    /* JADX WARN: Code duplicated, block: B:199:0x03e1 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:202:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:203:0x03f1 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:206:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:207:0x0401 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:210:0x040e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0411 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:216:0x0421 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0428 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0436 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00f5, B:20:0x00fd, B:25:0x010f, B:27:0x0115, B:23:0x0108, B:29:0x0127, B:31:0x0139, B:34:0x0141, B:36:0x0147, B:38:0x014d, B:59:0x019d, B:61:0x01a3, B:63:0x01a9, B:65:0x01af, B:67:0x01b5, B:69:0x01bb, B:71:0x01c1, B:73:0x01c7, B:75:0x01cf, B:77:0x01d7, B:79:0x01df, B:81:0x01e7, B:91:0x0216, B:96:0x0226, B:100:0x023a, B:104:0x0252, B:108:0x0266, B:112:0x027a, B:116:0x028e, B:120:0x029b, B:124:0x02ab, B:128:0x02bf, B:132:0x02d3, B:136:0x02e7, B:140:0x02f7, B:141:0x0300, B:143:0x0306, B:145:0x030e, B:147:0x0316, B:149:0x031e, B:151:0x0326, B:153:0x032e, B:155:0x0336, B:157:0x033e, B:159:0x0346, B:172:0x036e, B:176:0x037b, B:180:0x038f, B:184:0x03a5, B:188:0x03b5, B:192:0x03c5, B:196:0x03d5, B:200:0x03e5, B:204:0x03f5, B:208:0x0405, B:212:0x0415, B:213:0x0418, B:218:0x0428, B:220:0x043b, B:219:0x0436, B:216:0x0421, B:211:0x0411, B:207:0x0401, B:203:0x03f1, B:199:0x03e1, B:195:0x03d1, B:191:0x03c1, B:187:0x03b1, B:183:0x03a1, B:179:0x038b, B:175:0x0377, B:139:0x02f3, B:135:0x02e3, B:131:0x02cf, B:127:0x02bb, B:123:0x02a7, B:115:0x028a, B:111:0x0276, B:107:0x0262, B:103:0x024e, B:99:0x0236, B:95:0x0221, B:42:0x0157, B:46:0x0164, B:50:0x017d, B:54:0x018d, B:58:0x019a, B:53:0x0189, B:49:0x0179, B:45:0x0160, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:226:0x000d }] */
    public static final NonBookableItemWrapper getNonBookableItem$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, SecurityStringWrapper securityStringWrapper2, NonBookableItemDao_Impl nonBookableItemDao_Impl, q9.b bVar) {
        NonBookableItemWrapper nonBookableItemWrapper;
        NonBookableItemEntity nonBookableItemEntity;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ItineraryItemEntity itineraryItemEntity;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        ItineraryFacilityItemEntity itineraryFacilityItemEntity;
        String strL1;
        Set<ItineraryGuestWrapper> linkedHashSet;
        String strL2;
        String strL3;
        String strL4;
        String strL5;
        String strL6;
        String strL7;
        String strL8;
        String strL9;
        String strL10;
        String strL11;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarC0.h(1);
            } else {
                dVarC0.R0(1, strSecurityStringWrapperToString);
            }
            String strEntityStatusToString = CommonTypesConverter.entityStatusToString(entityStatus);
            if (strEntityStatusToString == null) {
                dVarC0.h(2);
            } else {
                dVarC0.R0(2, strEntityStatusToString);
            }
            String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper2);
            if (strSecurityStringWrapperToString2 == null) {
                dVarC0.h(3);
            } else {
                dVarC0.R0(3, strSecurityStringWrapperToString2);
            }
            int iD = m9.o.d(dVarC0, "itinerary_id");
            int iD2 = m9.o.d(dVarC0, "sub_type");
            int iD3 = m9.o.d(dVarC0, "entitlement_name");
            int iD4 = m9.o.d(dVarC0, "mobile_order_available");
            int iD5 = m9.o.d(dVarC0, "id");
            int iD6 = m9.o.d(dVarC0, "user_swid");
            int iD7 = m9.o.d(dVarC0, "entity_status");
            int iD8 = m9.o.d(dVarC0, "last_update");
            int iD9 = m9.o.d(dVarC0, "owner_id");
            int iD10 = m9.o.d(dVarC0, "type");
            int iD11 = m9.o.d(dVarC0, "manageable");
            int iD12 = m9.o.d(dVarC0, "start_date_time");
            int iD13 = m9.o.d(dVarC0, "end_date_time");
            int iD14 = m9.o.d(dVarC0, "party_mix");
            int iD15 = m9.o.d(dVarC0, "asset");
            int iD16 = m9.o.d(dVarC0, OTUXParamsKeys.OT_UX_LINKS);
            int iD17 = m9.o.d(dVarC0, "facility_itinerary_id");
            int iD18 = m9.o.d(dVarC0, "facility_id");
            int iD19 = m9.o.d(dVarC0, "facility_name");
            int iD20 = m9.o.d(dVarC0, "facility_avatar_url");
            int iD21 = m9.o.d(dVarC0, "land");
            int iD22 = m9.o.d(dVarC0, "location");
            int iD23 = m9.o.d(dVarC0, "resort_area");
            int iD24 = m9.o.d(dVarC0, "resort_check_in_time");
            int iD25 = m9.o.d(dVarC0, "resort_check_out_time");
            int iD26 = m9.o.d(dVarC0, "dine_event");
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                nonBookableItemWrapper = null;
                if (!dVarC0.A0()) {
                    break;
                }
                iD13 = iD13;
                String strL12 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                if (strL12 != null && !aVar.containsKey(strL12)) {
                    aVar.put(strL12, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i15 = iD12;
            int i16 = iD13;
            dVarC0.reset();
            nonBookableItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            if (dVarC0.A0()) {
                if (dVarC0.isNull(iD) && dVarC0.isNull(iD2) && dVarC0.isNull(iD3) && dVarC0.isNull(iD4)) {
                    nonBookableItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD) ? null : dVarC0.L1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    nonBookableItemEntity = new NonBookableItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    nonBookableItemEntity.setSubType(dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2));
                    nonBookableItemEntity.setEntitlementName(dVarC0.isNull(iD3) ? null : dVarC0.L1(iD3));
                    nonBookableItemEntity.setMobileOrderAvailable(((int) dVarC0.getLong(iD4)) != 0);
                }
                if (dVarC0.isNull(iD5) && dVarC0.isNull(iD6) && dVarC0.isNull(iD7) && dVarC0.isNull(iD8) && dVarC0.isNull(iD9) && dVarC0.isNull(iD10) && dVarC0.isNull(iD11)) {
                    i5 = i15;
                    if (dVarC0.isNull(i5)) {
                        i4 = i16;
                        if (dVarC0.isNull(i4)) {
                            i = iD14;
                            if (dVarC0.isNull(i)) {
                                i2 = iD15;
                                if (dVarC0.isNull(i2)) {
                                    i3 = iD16;
                                    if (dVarC0.isNull(i3)) {
                                        itineraryItemEntity = null;
                                    }
                                    if (dVarC0.isNull(iD17)) {
                                        i6 = iD18;
                                        if (dVarC0.isNull(i6)) {
                                            i7 = iD19;
                                            if (dVarC0.isNull(i7)) {
                                                i8 = iD20;
                                                if (dVarC0.isNull(i8)) {
                                                    i9 = iD21;
                                                    if (dVarC0.isNull(i9)) {
                                                        i10 = iD22;
                                                        if (dVarC0.isNull(i10)) {
                                                            i11 = iD23;
                                                            if (dVarC0.isNull(i11)) {
                                                                i12 = iD24;
                                                                if (dVarC0.isNull(i12)) {
                                                                    i13 = iD25;
                                                                    if (dVarC0.isNull(i13)) {
                                                                        i14 = iD26;
                                                                        if (!dVarC0.isNull(i14)) {
                                                                            itineraryFacilityItemEntity = null;
                                                                        }
                                                                        strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                                                        if (strL1 != null) {
                                                                            Object value = MapsKt.getValue(aVar, strL1);
                                                                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                                                            linkedHashSet = (Set) value;
                                                                        } else {
                                                                            linkedHashSet = new LinkedHashSet<>();
                                                                        }
                                                                        NonBookableItemWrapper nonBookableItemWrapper2 = new NonBookableItemWrapper();
                                                                        nonBookableItemWrapper2.setNonBookableItem(nonBookableItemEntity);
                                                                        nonBookableItemWrapper2.setItineraryItem(itineraryItemEntity);
                                                                        nonBookableItemWrapper2.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                        nonBookableItemWrapper2.setGuests(linkedHashSet);
                                                                        nonBookableItemWrapper = nonBookableItemWrapper2;
                                                                    }
                                                                    if (dVarC0.isNull(iD17)) {
                                                                        strL2 = null;
                                                                    } else {
                                                                        strL2 = dVarC0.L1(iD17);
                                                                    }
                                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                                    if (dVarC0.isNull(i6)) {
                                                                        strL3 = null;
                                                                    } else {
                                                                        strL3 = dVarC0.L1(i6);
                                                                    }
                                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                                    if (dVarC0.isNull(i7)) {
                                                                        strL4 = null;
                                                                    } else {
                                                                        strL4 = dVarC0.L1(i7);
                                                                    }
                                                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                                                    if (dVarC0.isNull(i8)) {
                                                                        strL5 = null;
                                                                    } else {
                                                                        strL5 = dVarC0.L1(i8);
                                                                    }
                                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                                    if (dVarC0.isNull(i9)) {
                                                                        strL6 = null;
                                                                    } else {
                                                                        strL6 = dVarC0.L1(i9);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLand(strL6);
                                                                    if (dVarC0.isNull(i10)) {
                                                                        strL7 = null;
                                                                    } else {
                                                                        strL7 = dVarC0.L1(i10);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLocation(strL7);
                                                                    if (dVarC0.isNull(i11)) {
                                                                        strL8 = null;
                                                                    } else {
                                                                        strL8 = dVarC0.L1(i11);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                                                    if (dVarC0.isNull(i12)) {
                                                                        strL9 = null;
                                                                    } else {
                                                                        strL9 = dVarC0.L1(i12);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                                    if (dVarC0.isNull(i13)) {
                                                                        strL10 = null;
                                                                    } else {
                                                                        strL10 = dVarC0.L1(i13);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                                    if (dVarC0.isNull(i14)) {
                                                                        strL11 = null;
                                                                    } else {
                                                                        strL11 = dVarC0.L1(i14);
                                                                    }
                                                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                                                    strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                                                    if (strL1 != null) {
                                                                        Object value2 = MapsKt.getValue(aVar, strL1);
                                                                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                                                        linkedHashSet = (Set) value2;
                                                                    } else {
                                                                        linkedHashSet = new LinkedHashSet<>();
                                                                    }
                                                                    NonBookableItemWrapper nonBookableItemWrapper3 = new NonBookableItemWrapper();
                                                                    nonBookableItemWrapper3.setNonBookableItem(nonBookableItemEntity);
                                                                    nonBookableItemWrapper3.setItineraryItem(itineraryItemEntity);
                                                                    nonBookableItemWrapper3.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                    nonBookableItemWrapper3.setGuests(linkedHashSet);
                                                                    nonBookableItemWrapper = nonBookableItemWrapper3;
                                                                }
                                                                i14 = iD26;
                                                                if (dVarC0.isNull(iD17)) {
                                                                    strL2 = null;
                                                                } else {
                                                                    strL2 = dVarC0.L1(iD17);
                                                                }
                                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                                if (dVarC0.isNull(i6)) {
                                                                    strL3 = null;
                                                                } else {
                                                                    strL3 = dVarC0.L1(i6);
                                                                }
                                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                                if (dVarC0.isNull(i7)) {
                                                                    strL4 = null;
                                                                } else {
                                                                    strL4 = dVarC0.L1(i7);
                                                                }
                                                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                                                if (dVarC0.isNull(i8)) {
                                                                    strL5 = null;
                                                                } else {
                                                                    strL5 = dVarC0.L1(i8);
                                                                }
                                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                                if (dVarC0.isNull(i9)) {
                                                                    strL6 = null;
                                                                } else {
                                                                    strL6 = dVarC0.L1(i9);
                                                                }
                                                                itineraryFacilityItemEntity.setLand(strL6);
                                                                if (dVarC0.isNull(i10)) {
                                                                    strL7 = null;
                                                                } else {
                                                                    strL7 = dVarC0.L1(i10);
                                                                }
                                                                itineraryFacilityItemEntity.setLocation(strL7);
                                                                if (dVarC0.isNull(i11)) {
                                                                    strL8 = null;
                                                                } else {
                                                                    strL8 = dVarC0.L1(i11);
                                                                }
                                                                itineraryFacilityItemEntity.setResortArea(strL8);
                                                                if (dVarC0.isNull(i12)) {
                                                                    strL9 = null;
                                                                } else {
                                                                    strL9 = dVarC0.L1(i12);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                                if (dVarC0.isNull(i13)) {
                                                                    strL10 = null;
                                                                } else {
                                                                    strL10 = dVarC0.L1(i13);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                                if (dVarC0.isNull(i14)) {
                                                                    strL11 = null;
                                                                } else {
                                                                    strL11 = dVarC0.L1(i14);
                                                                }
                                                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                                                strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                                                if (strL1 != null) {
                                                                    Object value3 = MapsKt.getValue(aVar, strL1);
                                                                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                                                    linkedHashSet = (Set) value3;
                                                                } else {
                                                                    linkedHashSet = new LinkedHashSet<>();
                                                                }
                                                                NonBookableItemWrapper nonBookableItemWrapper4 = new NonBookableItemWrapper();
                                                                nonBookableItemWrapper4.setNonBookableItem(nonBookableItemEntity);
                                                                nonBookableItemWrapper4.setItineraryItem(itineraryItemEntity);
                                                                nonBookableItemWrapper4.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                nonBookableItemWrapper4.setGuests(linkedHashSet);
                                                                nonBookableItemWrapper = nonBookableItemWrapper4;
                                                            }
                                                            i13 = iD25;
                                                            i14 = iD26;
                                                            if (dVarC0.isNull(iD17)) {
                                                                strL2 = null;
                                                            } else {
                                                                strL2 = dVarC0.L1(iD17);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                                            if (dVarC0.isNull(i6)) {
                                                                strL3 = null;
                                                            } else {
                                                                strL3 = dVarC0.L1(i6);
                                                            }
                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                            if (dVarC0.isNull(i7)) {
                                                                strL4 = null;
                                                            } else {
                                                                strL4 = dVarC0.L1(i7);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                                            if (dVarC0.isNull(i8)) {
                                                                strL5 = null;
                                                            } else {
                                                                strL5 = dVarC0.L1(i8);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                            if (dVarC0.isNull(i9)) {
                                                                strL6 = null;
                                                            } else {
                                                                strL6 = dVarC0.L1(i9);
                                                            }
                                                            itineraryFacilityItemEntity.setLand(strL6);
                                                            if (dVarC0.isNull(i10)) {
                                                                strL7 = null;
                                                            } else {
                                                                strL7 = dVarC0.L1(i10);
                                                            }
                                                            itineraryFacilityItemEntity.setLocation(strL7);
                                                            if (dVarC0.isNull(i11)) {
                                                                strL8 = null;
                                                            } else {
                                                                strL8 = dVarC0.L1(i11);
                                                            }
                                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                                            if (dVarC0.isNull(i12)) {
                                                                strL9 = null;
                                                            } else {
                                                                strL9 = dVarC0.L1(i12);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                            if (dVarC0.isNull(i13)) {
                                                                strL10 = null;
                                                            } else {
                                                                strL10 = dVarC0.L1(i13);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                            if (dVarC0.isNull(i14)) {
                                                                strL11 = null;
                                                            } else {
                                                                strL11 = dVarC0.L1(i14);
                                                            }
                                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                                            strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                                            if (strL1 != null) {
                                                                Object value4 = MapsKt.getValue(aVar, strL1);
                                                                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                                                linkedHashSet = (Set) value4;
                                                            } else {
                                                                linkedHashSet = new LinkedHashSet<>();
                                                            }
                                                            NonBookableItemWrapper nonBookableItemWrapper5 = new NonBookableItemWrapper();
                                                            nonBookableItemWrapper5.setNonBookableItem(nonBookableItemEntity);
                                                            nonBookableItemWrapper5.setItineraryItem(itineraryItemEntity);
                                                            nonBookableItemWrapper5.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                            nonBookableItemWrapper5.setGuests(linkedHashSet);
                                                            nonBookableItemWrapper = nonBookableItemWrapper5;
                                                        }
                                                        i12 = iD24;
                                                        i13 = iD25;
                                                        i14 = iD26;
                                                        if (dVarC0.isNull(iD17)) {
                                                            strL2 = null;
                                                        } else {
                                                            strL2 = dVarC0.L1(iD17);
                                                        }
                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                                        if (dVarC0.isNull(i6)) {
                                                            strL3 = null;
                                                        } else {
                                                            strL3 = dVarC0.L1(i6);
                                                        }
                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                        if (dVarC0.isNull(i7)) {
                                                            strL4 = null;
                                                        } else {
                                                            strL4 = dVarC0.L1(i7);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                                        if (dVarC0.isNull(i8)) {
                                                            strL5 = null;
                                                        } else {
                                                            strL5 = dVarC0.L1(i8);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                        if (dVarC0.isNull(i9)) {
                                                            strL6 = null;
                                                        } else {
                                                            strL6 = dVarC0.L1(i9);
                                                        }
                                                        itineraryFacilityItemEntity.setLand(strL6);
                                                        if (dVarC0.isNull(i10)) {
                                                            strL7 = null;
                                                        } else {
                                                            strL7 = dVarC0.L1(i10);
                                                        }
                                                        itineraryFacilityItemEntity.setLocation(strL7);
                                                        if (dVarC0.isNull(i11)) {
                                                            strL8 = null;
                                                        } else {
                                                            strL8 = dVarC0.L1(i11);
                                                        }
                                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                                        if (dVarC0.isNull(i12)) {
                                                            strL9 = null;
                                                        } else {
                                                            strL9 = dVarC0.L1(i12);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                        if (dVarC0.isNull(i13)) {
                                                            strL10 = null;
                                                        } else {
                                                            strL10 = dVarC0.L1(i13);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                        if (dVarC0.isNull(i14)) {
                                                            strL11 = null;
                                                        } else {
                                                            strL11 = dVarC0.L1(i14);
                                                        }
                                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                                        strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                                        if (strL1 != null) {
                                                            Object value5 = MapsKt.getValue(aVar, strL1);
                                                            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                                            linkedHashSet = (Set) value5;
                                                        } else {
                                                            linkedHashSet = new LinkedHashSet<>();
                                                        }
                                                        NonBookableItemWrapper nonBookableItemWrapper6 = new NonBookableItemWrapper();
                                                        nonBookableItemWrapper6.setNonBookableItem(nonBookableItemEntity);
                                                        nonBookableItemWrapper6.setItineraryItem(itineraryItemEntity);
                                                        nonBookableItemWrapper6.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                        nonBookableItemWrapper6.setGuests(linkedHashSet);
                                                        nonBookableItemWrapper = nonBookableItemWrapper6;
                                                    }
                                                    i11 = iD23;
                                                    i12 = iD24;
                                                    i13 = iD25;
                                                    i14 = iD26;
                                                    if (dVarC0.isNull(iD17)) {
                                                        strL2 = null;
                                                    } else {
                                                        strL2 = dVarC0.L1(iD17);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                                                    if (dVarC0.isNull(i6)) {
                                                        strL3 = null;
                                                    } else {
                                                        strL3 = dVarC0.L1(i6);
                                                    }
                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                    if (dVarC0.isNull(i7)) {
                                                        strL4 = null;
                                                    } else {
                                                        strL4 = dVarC0.L1(i7);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                                    if (dVarC0.isNull(i8)) {
                                                        strL5 = null;
                                                    } else {
                                                        strL5 = dVarC0.L1(i8);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                    if (dVarC0.isNull(i9)) {
                                                        strL6 = null;
                                                    } else {
                                                        strL6 = dVarC0.L1(i9);
                                                    }
                                                    itineraryFacilityItemEntity.setLand(strL6);
                                                    if (dVarC0.isNull(i10)) {
                                                        strL7 = null;
                                                    } else {
                                                        strL7 = dVarC0.L1(i10);
                                                    }
                                                    itineraryFacilityItemEntity.setLocation(strL7);
                                                    if (dVarC0.isNull(i11)) {
                                                        strL8 = null;
                                                    } else {
                                                        strL8 = dVarC0.L1(i11);
                                                    }
                                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                                    if (dVarC0.isNull(i12)) {
                                                        strL9 = null;
                                                    } else {
                                                        strL9 = dVarC0.L1(i12);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                    if (dVarC0.isNull(i13)) {
                                                        strL10 = null;
                                                    } else {
                                                        strL10 = dVarC0.L1(i13);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                    if (dVarC0.isNull(i14)) {
                                                        strL11 = null;
                                                    } else {
                                                        strL11 = dVarC0.L1(i14);
                                                    }
                                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                                    strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                                    if (strL1 != null) {
                                                        Object value6 = MapsKt.getValue(aVar, strL1);
                                                        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                                                        linkedHashSet = (Set) value6;
                                                    } else {
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NonBookableItemWrapper nonBookableItemWrapper7 = new NonBookableItemWrapper();
                                                    nonBookableItemWrapper7.setNonBookableItem(nonBookableItemEntity);
                                                    nonBookableItemWrapper7.setItineraryItem(itineraryItemEntity);
                                                    nonBookableItemWrapper7.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nonBookableItemWrapper7.setGuests(linkedHashSet);
                                                    nonBookableItemWrapper = nonBookableItemWrapper7;
                                                }
                                                i10 = iD22;
                                                i11 = iD23;
                                                i12 = iD24;
                                                i13 = iD25;
                                                i14 = iD26;
                                                if (dVarC0.isNull(iD17)) {
                                                    strL2 = null;
                                                } else {
                                                    strL2 = dVarC0.L1(iD17);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                                                if (dVarC0.isNull(i6)) {
                                                    strL3 = null;
                                                } else {
                                                    strL3 = dVarC0.L1(i6);
                                                }
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                if (dVarC0.isNull(i7)) {
                                                    strL4 = null;
                                                } else {
                                                    strL4 = dVarC0.L1(i7);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                                if (dVarC0.isNull(i8)) {
                                                    strL5 = null;
                                                } else {
                                                    strL5 = dVarC0.L1(i8);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                if (dVarC0.isNull(i9)) {
                                                    strL6 = null;
                                                } else {
                                                    strL6 = dVarC0.L1(i9);
                                                }
                                                itineraryFacilityItemEntity.setLand(strL6);
                                                if (dVarC0.isNull(i10)) {
                                                    strL7 = null;
                                                } else {
                                                    strL7 = dVarC0.L1(i10);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strL7);
                                                if (dVarC0.isNull(i11)) {
                                                    strL8 = null;
                                                } else {
                                                    strL8 = dVarC0.L1(i11);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strL8);
                                                if (dVarC0.isNull(i12)) {
                                                    strL9 = null;
                                                } else {
                                                    strL9 = dVarC0.L1(i12);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                if (dVarC0.isNull(i13)) {
                                                    strL10 = null;
                                                } else {
                                                    strL10 = dVarC0.L1(i13);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                if (dVarC0.isNull(i14)) {
                                                    strL11 = null;
                                                } else {
                                                    strL11 = dVarC0.L1(i14);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                                strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                                if (strL1 != null) {
                                                    Object value7 = MapsKt.getValue(aVar, strL1);
                                                    Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                                                    linkedHashSet = (Set) value7;
                                                } else {
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NonBookableItemWrapper nonBookableItemWrapper8 = new NonBookableItemWrapper();
                                                nonBookableItemWrapper8.setNonBookableItem(nonBookableItemEntity);
                                                nonBookableItemWrapper8.setItineraryItem(itineraryItemEntity);
                                                nonBookableItemWrapper8.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nonBookableItemWrapper8.setGuests(linkedHashSet);
                                                nonBookableItemWrapper = nonBookableItemWrapper8;
                                            }
                                            i9 = iD21;
                                            i10 = iD22;
                                            i11 = iD23;
                                            i12 = iD24;
                                            i13 = iD25;
                                            i14 = iD26;
                                            if (dVarC0.isNull(iD17)) {
                                                strL2 = null;
                                            } else {
                                                strL2 = dVarC0.L1(iD17);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                                            if (dVarC0.isNull(i6)) {
                                                strL3 = null;
                                            } else {
                                                strL3 = dVarC0.L1(i6);
                                            }
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                            if (dVarC0.isNull(i7)) {
                                                strL4 = null;
                                            } else {
                                                strL4 = dVarC0.L1(i7);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                            if (dVarC0.isNull(i8)) {
                                                strL5 = null;
                                            } else {
                                                strL5 = dVarC0.L1(i8);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                            if (dVarC0.isNull(i9)) {
                                                strL6 = null;
                                            } else {
                                                strL6 = dVarC0.L1(i9);
                                            }
                                            itineraryFacilityItemEntity.setLand(strL6);
                                            if (dVarC0.isNull(i10)) {
                                                strL7 = null;
                                            } else {
                                                strL7 = dVarC0.L1(i10);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strL7);
                                            if (dVarC0.isNull(i11)) {
                                                strL8 = null;
                                            } else {
                                                strL8 = dVarC0.L1(i11);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                            if (dVarC0.isNull(i12)) {
                                                strL9 = null;
                                            } else {
                                                strL9 = dVarC0.L1(i12);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                            if (dVarC0.isNull(i13)) {
                                                strL10 = null;
                                            } else {
                                                strL10 = dVarC0.L1(i13);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                            if (dVarC0.isNull(i14)) {
                                                strL11 = null;
                                            } else {
                                                strL11 = dVarC0.L1(i14);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                            strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                            if (strL1 != null) {
                                                Object value8 = MapsKt.getValue(aVar, strL1);
                                                Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                                                linkedHashSet = (Set) value8;
                                            } else {
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NonBookableItemWrapper nonBookableItemWrapper9 = new NonBookableItemWrapper();
                                            nonBookableItemWrapper9.setNonBookableItem(nonBookableItemEntity);
                                            nonBookableItemWrapper9.setItineraryItem(itineraryItemEntity);
                                            nonBookableItemWrapper9.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nonBookableItemWrapper9.setGuests(linkedHashSet);
                                            nonBookableItemWrapper = nonBookableItemWrapper9;
                                        }
                                        i8 = iD20;
                                        i9 = iD21;
                                        i10 = iD22;
                                        i11 = iD23;
                                        i12 = iD24;
                                        i13 = iD25;
                                        i14 = iD26;
                                        if (dVarC0.isNull(iD17)) {
                                            strL2 = null;
                                        } else {
                                            strL2 = dVarC0.L1(iD17);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper9 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper9, "stringToSecurityStringWrapper(...)");
                                        if (dVarC0.isNull(i6)) {
                                            strL3 = null;
                                        } else {
                                            strL3 = dVarC0.L1(i6);
                                        }
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper9, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                        if (dVarC0.isNull(i7)) {
                                            strL4 = null;
                                        } else {
                                            strL4 = dVarC0.L1(i7);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                        if (dVarC0.isNull(i8)) {
                                            strL5 = null;
                                        } else {
                                            strL5 = dVarC0.L1(i8);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                        if (dVarC0.isNull(i9)) {
                                            strL6 = null;
                                        } else {
                                            strL6 = dVarC0.L1(i9);
                                        }
                                        itineraryFacilityItemEntity.setLand(strL6);
                                        if (dVarC0.isNull(i10)) {
                                            strL7 = null;
                                        } else {
                                            strL7 = dVarC0.L1(i10);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strL7);
                                        if (dVarC0.isNull(i11)) {
                                            strL8 = null;
                                        } else {
                                            strL8 = dVarC0.L1(i11);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                        if (dVarC0.isNull(i12)) {
                                            strL9 = null;
                                        } else {
                                            strL9 = dVarC0.L1(i12);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                        if (dVarC0.isNull(i13)) {
                                            strL10 = null;
                                        } else {
                                            strL10 = dVarC0.L1(i13);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                        if (dVarC0.isNull(i14)) {
                                            strL11 = null;
                                        } else {
                                            strL11 = dVarC0.L1(i14);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                        strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                        if (strL1 != null) {
                                            Object value9 = MapsKt.getValue(aVar, strL1);
                                            Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                                            linkedHashSet = (Set) value9;
                                        } else {
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NonBookableItemWrapper nonBookableItemWrapper10 = new NonBookableItemWrapper();
                                        nonBookableItemWrapper10.setNonBookableItem(nonBookableItemEntity);
                                        nonBookableItemWrapper10.setItineraryItem(itineraryItemEntity);
                                        nonBookableItemWrapper10.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nonBookableItemWrapper10.setGuests(linkedHashSet);
                                        nonBookableItemWrapper = nonBookableItemWrapper10;
                                    } else {
                                        i6 = iD18;
                                    }
                                    i7 = iD19;
                                    i8 = iD20;
                                    i9 = iD21;
                                    i10 = iD22;
                                    i11 = iD23;
                                    i12 = iD24;
                                    i13 = iD25;
                                    i14 = iD26;
                                    if (dVarC0.isNull(iD17)) {
                                        strL2 = null;
                                    } else {
                                        strL2 = dVarC0.L1(iD17);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper10 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper10, "stringToSecurityStringWrapper(...)");
                                    if (dVarC0.isNull(i6)) {
                                        strL3 = null;
                                    } else {
                                        strL3 = dVarC0.L1(i6);
                                    }
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper10, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                    if (dVarC0.isNull(i7)) {
                                        strL4 = null;
                                    } else {
                                        strL4 = dVarC0.L1(i7);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                    if (dVarC0.isNull(i8)) {
                                        strL5 = null;
                                    } else {
                                        strL5 = dVarC0.L1(i8);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                    if (dVarC0.isNull(i9)) {
                                        strL6 = null;
                                    } else {
                                        strL6 = dVarC0.L1(i9);
                                    }
                                    itineraryFacilityItemEntity.setLand(strL6);
                                    if (dVarC0.isNull(i10)) {
                                        strL7 = null;
                                    } else {
                                        strL7 = dVarC0.L1(i10);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strL7);
                                    if (dVarC0.isNull(i11)) {
                                        strL8 = null;
                                    } else {
                                        strL8 = dVarC0.L1(i11);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                    if (dVarC0.isNull(i12)) {
                                        strL9 = null;
                                    } else {
                                        strL9 = dVarC0.L1(i12);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                    if (dVarC0.isNull(i13)) {
                                        strL10 = null;
                                    } else {
                                        strL10 = dVarC0.L1(i13);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                    if (dVarC0.isNull(i14)) {
                                        strL11 = null;
                                    } else {
                                        strL11 = dVarC0.L1(i14);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                    strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                    if (strL1 != null) {
                                        Object value10 = MapsKt.getValue(aVar, strL1);
                                        Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                                        linkedHashSet = (Set) value10;
                                    } else {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NonBookableItemWrapper nonBookableItemWrapper11 = new NonBookableItemWrapper();
                                    nonBookableItemWrapper11.setNonBookableItem(nonBookableItemEntity);
                                    nonBookableItemWrapper11.setItineraryItem(itineraryItemEntity);
                                    nonBookableItemWrapper11.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nonBookableItemWrapper11.setGuests(linkedHashSet);
                                    nonBookableItemWrapper = nonBookableItemWrapper11;
                                }
                            }
                            i3 = iD16;
                        } else {
                            i = iD14;
                        }
                        i2 = iD15;
                        i3 = iD16;
                    } else {
                        i = iD14;
                        i2 = iD15;
                        i3 = iD16;
                        i4 = i16;
                    }
                } else {
                    i = iD14;
                    i2 = iD15;
                    i3 = iD16;
                    i4 = i16;
                    i5 = i15;
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper11 = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5));
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper11, "stringToSecurityStringWrapper(...)");
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper11, CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD6) ? null : dVarC0.L1(iD6)));
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(dVarC0.isNull(iD7) ? null : dVarC0.L1(iD7)));
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(dVarC0.isNull(iD8) ? null : dVarC0.L1(iD8)));
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD9) ? null : dVarC0.L1(iD9)));
                itineraryItemEntity.setType(dVarC0.isNull(iD10) ? null : dVarC0.L1(iD10));
                itineraryItemEntity.setManageable(((int) dVarC0.getLong(iD11)) != 0);
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(dVarC0.isNull(i5) ? null : dVarC0.L1(i5)));
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(dVarC0.isNull(i4) ? null : dVarC0.L1(i4)));
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(dVarC0.isNull(i) ? null : dVarC0.L1(i)));
                itineraryItemEntity.setAsset(dVarC0.isNull(i2) ? null : dVarC0.L1(i2));
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(dVarC0.isNull(i3) ? null : dVarC0.L1(i3)));
                if (dVarC0.isNull(iD17)) {
                    i6 = iD18;
                    if (dVarC0.isNull(i6)) {
                        i7 = iD19;
                        if (dVarC0.isNull(i7)) {
                            i8 = iD20;
                            if (dVarC0.isNull(i8)) {
                                i9 = iD21;
                                if (dVarC0.isNull(i9)) {
                                    i10 = iD22;
                                    if (dVarC0.isNull(i10)) {
                                        i11 = iD23;
                                        if (dVarC0.isNull(i11)) {
                                            i12 = iD24;
                                            if (dVarC0.isNull(i12)) {
                                                i13 = iD25;
                                                if (dVarC0.isNull(i13)) {
                                                    i14 = iD26;
                                                    if (!dVarC0.isNull(i14)) {
                                                        itineraryFacilityItemEntity = null;
                                                    }
                                                    strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                                    if (strL1 != null) {
                                                        Object value11 = MapsKt.getValue(aVar, strL1);
                                                        Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                                                        linkedHashSet = (Set) value11;
                                                    } else {
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NonBookableItemWrapper nonBookableItemWrapper12 = new NonBookableItemWrapper();
                                                    nonBookableItemWrapper12.setNonBookableItem(nonBookableItemEntity);
                                                    nonBookableItemWrapper12.setItineraryItem(itineraryItemEntity);
                                                    nonBookableItemWrapper12.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nonBookableItemWrapper12.setGuests(linkedHashSet);
                                                    nonBookableItemWrapper = nonBookableItemWrapper12;
                                                }
                                                if (dVarC0.isNull(iD17)) {
                                                    strL2 = null;
                                                } else {
                                                    strL2 = dVarC0.L1(iD17);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper12 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper12, "stringToSecurityStringWrapper(...)");
                                                if (dVarC0.isNull(i6)) {
                                                    strL3 = null;
                                                } else {
                                                    strL3 = dVarC0.L1(i6);
                                                }
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper12, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                                if (dVarC0.isNull(i7)) {
                                                    strL4 = null;
                                                } else {
                                                    strL4 = dVarC0.L1(i7);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                                if (dVarC0.isNull(i8)) {
                                                    strL5 = null;
                                                } else {
                                                    strL5 = dVarC0.L1(i8);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                                if (dVarC0.isNull(i9)) {
                                                    strL6 = null;
                                                } else {
                                                    strL6 = dVarC0.L1(i9);
                                                }
                                                itineraryFacilityItemEntity.setLand(strL6);
                                                if (dVarC0.isNull(i10)) {
                                                    strL7 = null;
                                                } else {
                                                    strL7 = dVarC0.L1(i10);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strL7);
                                                if (dVarC0.isNull(i11)) {
                                                    strL8 = null;
                                                } else {
                                                    strL8 = dVarC0.L1(i11);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strL8);
                                                if (dVarC0.isNull(i12)) {
                                                    strL9 = null;
                                                } else {
                                                    strL9 = dVarC0.L1(i12);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                                if (dVarC0.isNull(i13)) {
                                                    strL10 = null;
                                                } else {
                                                    strL10 = dVarC0.L1(i13);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                                if (dVarC0.isNull(i14)) {
                                                    strL11 = null;
                                                } else {
                                                    strL11 = dVarC0.L1(i14);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                                strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                                if (strL1 != null) {
                                                    Object value12 = MapsKt.getValue(aVar, strL1);
                                                    Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                                                    linkedHashSet = (Set) value12;
                                                } else {
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NonBookableItemWrapper nonBookableItemWrapper13 = new NonBookableItemWrapper();
                                                nonBookableItemWrapper13.setNonBookableItem(nonBookableItemEntity);
                                                nonBookableItemWrapper13.setItineraryItem(itineraryItemEntity);
                                                nonBookableItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nonBookableItemWrapper13.setGuests(linkedHashSet);
                                                nonBookableItemWrapper = nonBookableItemWrapper13;
                                            }
                                            i14 = iD26;
                                            if (dVarC0.isNull(iD17)) {
                                                strL2 = null;
                                            } else {
                                                strL2 = dVarC0.L1(iD17);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper13 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper13, "stringToSecurityStringWrapper(...)");
                                            if (dVarC0.isNull(i6)) {
                                                strL3 = null;
                                            } else {
                                                strL3 = dVarC0.L1(i6);
                                            }
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper13, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                            if (dVarC0.isNull(i7)) {
                                                strL4 = null;
                                            } else {
                                                strL4 = dVarC0.L1(i7);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strL4);
                                            if (dVarC0.isNull(i8)) {
                                                strL5 = null;
                                            } else {
                                                strL5 = dVarC0.L1(i8);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                            if (dVarC0.isNull(i9)) {
                                                strL6 = null;
                                            } else {
                                                strL6 = dVarC0.L1(i9);
                                            }
                                            itineraryFacilityItemEntity.setLand(strL6);
                                            if (dVarC0.isNull(i10)) {
                                                strL7 = null;
                                            } else {
                                                strL7 = dVarC0.L1(i10);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strL7);
                                            if (dVarC0.isNull(i11)) {
                                                strL8 = null;
                                            } else {
                                                strL8 = dVarC0.L1(i11);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strL8);
                                            if (dVarC0.isNull(i12)) {
                                                strL9 = null;
                                            } else {
                                                strL9 = dVarC0.L1(i12);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                            if (dVarC0.isNull(i13)) {
                                                strL10 = null;
                                            } else {
                                                strL10 = dVarC0.L1(i13);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                            if (dVarC0.isNull(i14)) {
                                                strL11 = null;
                                            } else {
                                                strL11 = dVarC0.L1(i14);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strL11);
                                            strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                            if (strL1 != null) {
                                                Object value13 = MapsKt.getValue(aVar, strL1);
                                                Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                                                linkedHashSet = (Set) value13;
                                            } else {
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NonBookableItemWrapper nonBookableItemWrapper14 = new NonBookableItemWrapper();
                                            nonBookableItemWrapper14.setNonBookableItem(nonBookableItemEntity);
                                            nonBookableItemWrapper14.setItineraryItem(itineraryItemEntity);
                                            nonBookableItemWrapper14.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nonBookableItemWrapper14.setGuests(linkedHashSet);
                                            nonBookableItemWrapper = nonBookableItemWrapper14;
                                        }
                                        i13 = iD25;
                                        i14 = iD26;
                                        if (dVarC0.isNull(iD17)) {
                                            strL2 = null;
                                        } else {
                                            strL2 = dVarC0.L1(iD17);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper14 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper14, "stringToSecurityStringWrapper(...)");
                                        if (dVarC0.isNull(i6)) {
                                            strL3 = null;
                                        } else {
                                            strL3 = dVarC0.L1(i6);
                                        }
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper14, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                        if (dVarC0.isNull(i7)) {
                                            strL4 = null;
                                        } else {
                                            strL4 = dVarC0.L1(i7);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strL4);
                                        if (dVarC0.isNull(i8)) {
                                            strL5 = null;
                                        } else {
                                            strL5 = dVarC0.L1(i8);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                        if (dVarC0.isNull(i9)) {
                                            strL6 = null;
                                        } else {
                                            strL6 = dVarC0.L1(i9);
                                        }
                                        itineraryFacilityItemEntity.setLand(strL6);
                                        if (dVarC0.isNull(i10)) {
                                            strL7 = null;
                                        } else {
                                            strL7 = dVarC0.L1(i10);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strL7);
                                        if (dVarC0.isNull(i11)) {
                                            strL8 = null;
                                        } else {
                                            strL8 = dVarC0.L1(i11);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strL8);
                                        if (dVarC0.isNull(i12)) {
                                            strL9 = null;
                                        } else {
                                            strL9 = dVarC0.L1(i12);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                        if (dVarC0.isNull(i13)) {
                                            strL10 = null;
                                        } else {
                                            strL10 = dVarC0.L1(i13);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                        if (dVarC0.isNull(i14)) {
                                            strL11 = null;
                                        } else {
                                            strL11 = dVarC0.L1(i14);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strL11);
                                        strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                        if (strL1 != null) {
                                            Object value14 = MapsKt.getValue(aVar, strL1);
                                            Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                                            linkedHashSet = (Set) value14;
                                        } else {
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NonBookableItemWrapper nonBookableItemWrapper15 = new NonBookableItemWrapper();
                                        nonBookableItemWrapper15.setNonBookableItem(nonBookableItemEntity);
                                        nonBookableItemWrapper15.setItineraryItem(itineraryItemEntity);
                                        nonBookableItemWrapper15.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nonBookableItemWrapper15.setGuests(linkedHashSet);
                                        nonBookableItemWrapper = nonBookableItemWrapper15;
                                    }
                                    i12 = iD24;
                                    i13 = iD25;
                                    i14 = iD26;
                                    if (dVarC0.isNull(iD17)) {
                                        strL2 = null;
                                    } else {
                                        strL2 = dVarC0.L1(iD17);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper15 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper15, "stringToSecurityStringWrapper(...)");
                                    if (dVarC0.isNull(i6)) {
                                        strL3 = null;
                                    } else {
                                        strL3 = dVarC0.L1(i6);
                                    }
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper15, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                    if (dVarC0.isNull(i7)) {
                                        strL4 = null;
                                    } else {
                                        strL4 = dVarC0.L1(i7);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strL4);
                                    if (dVarC0.isNull(i8)) {
                                        strL5 = null;
                                    } else {
                                        strL5 = dVarC0.L1(i8);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                    if (dVarC0.isNull(i9)) {
                                        strL6 = null;
                                    } else {
                                        strL6 = dVarC0.L1(i9);
                                    }
                                    itineraryFacilityItemEntity.setLand(strL6);
                                    if (dVarC0.isNull(i10)) {
                                        strL7 = null;
                                    } else {
                                        strL7 = dVarC0.L1(i10);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strL7);
                                    if (dVarC0.isNull(i11)) {
                                        strL8 = null;
                                    } else {
                                        strL8 = dVarC0.L1(i11);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strL8);
                                    if (dVarC0.isNull(i12)) {
                                        strL9 = null;
                                    } else {
                                        strL9 = dVarC0.L1(i12);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                    if (dVarC0.isNull(i13)) {
                                        strL10 = null;
                                    } else {
                                        strL10 = dVarC0.L1(i13);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                    if (dVarC0.isNull(i14)) {
                                        strL11 = null;
                                    } else {
                                        strL11 = dVarC0.L1(i14);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strL11);
                                    strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                    if (strL1 != null) {
                                        Object value15 = MapsKt.getValue(aVar, strL1);
                                        Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                                        linkedHashSet = (Set) value15;
                                    } else {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NonBookableItemWrapper nonBookableItemWrapper16 = new NonBookableItemWrapper();
                                    nonBookableItemWrapper16.setNonBookableItem(nonBookableItemEntity);
                                    nonBookableItemWrapper16.setItineraryItem(itineraryItemEntity);
                                    nonBookableItemWrapper16.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nonBookableItemWrapper16.setGuests(linkedHashSet);
                                    nonBookableItemWrapper = nonBookableItemWrapper16;
                                }
                                i11 = iD23;
                                i12 = iD24;
                                i13 = iD25;
                                i14 = iD26;
                                if (dVarC0.isNull(iD17)) {
                                    strL2 = null;
                                } else {
                                    strL2 = dVarC0.L1(iD17);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper16 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper16, "stringToSecurityStringWrapper(...)");
                                if (dVarC0.isNull(i6)) {
                                    strL3 = null;
                                } else {
                                    strL3 = dVarC0.L1(i6);
                                }
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper16, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                                if (dVarC0.isNull(i7)) {
                                    strL4 = null;
                                } else {
                                    strL4 = dVarC0.L1(i7);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strL4);
                                if (dVarC0.isNull(i8)) {
                                    strL5 = null;
                                } else {
                                    strL5 = dVarC0.L1(i8);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                                if (dVarC0.isNull(i9)) {
                                    strL6 = null;
                                } else {
                                    strL6 = dVarC0.L1(i9);
                                }
                                itineraryFacilityItemEntity.setLand(strL6);
                                if (dVarC0.isNull(i10)) {
                                    strL7 = null;
                                } else {
                                    strL7 = dVarC0.L1(i10);
                                }
                                itineraryFacilityItemEntity.setLocation(strL7);
                                if (dVarC0.isNull(i11)) {
                                    strL8 = null;
                                } else {
                                    strL8 = dVarC0.L1(i11);
                                }
                                itineraryFacilityItemEntity.setResortArea(strL8);
                                if (dVarC0.isNull(i12)) {
                                    strL9 = null;
                                } else {
                                    strL9 = dVarC0.L1(i12);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                                if (dVarC0.isNull(i13)) {
                                    strL10 = null;
                                } else {
                                    strL10 = dVarC0.L1(i13);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                                if (dVarC0.isNull(i14)) {
                                    strL11 = null;
                                } else {
                                    strL11 = dVarC0.L1(i14);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strL11);
                                strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                                if (strL1 != null) {
                                    Object value16 = MapsKt.getValue(aVar, strL1);
                                    Intrinsics.checkNotNullExpressionValue(value16, "getValue(...)");
                                    linkedHashSet = (Set) value16;
                                } else {
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                NonBookableItemWrapper nonBookableItemWrapper17 = new NonBookableItemWrapper();
                                nonBookableItemWrapper17.setNonBookableItem(nonBookableItemEntity);
                                nonBookableItemWrapper17.setItineraryItem(itineraryItemEntity);
                                nonBookableItemWrapper17.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                nonBookableItemWrapper17.setGuests(linkedHashSet);
                                nonBookableItemWrapper = nonBookableItemWrapper17;
                            }
                            i10 = iD22;
                            i11 = iD23;
                            i12 = iD24;
                            i13 = iD25;
                            i14 = iD26;
                            if (dVarC0.isNull(iD17)) {
                                strL2 = null;
                            } else {
                                strL2 = dVarC0.L1(iD17);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper17 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper17, "stringToSecurityStringWrapper(...)");
                            if (dVarC0.isNull(i6)) {
                                strL3 = null;
                            } else {
                                strL3 = dVarC0.L1(i6);
                            }
                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper17, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                            if (dVarC0.isNull(i7)) {
                                strL4 = null;
                            } else {
                                strL4 = dVarC0.L1(i7);
                            }
                            itineraryFacilityItemEntity.setFacilityName(strL4);
                            if (dVarC0.isNull(i8)) {
                                strL5 = null;
                            } else {
                                strL5 = dVarC0.L1(i8);
                            }
                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                            if (dVarC0.isNull(i9)) {
                                strL6 = null;
                            } else {
                                strL6 = dVarC0.L1(i9);
                            }
                            itineraryFacilityItemEntity.setLand(strL6);
                            if (dVarC0.isNull(i10)) {
                                strL7 = null;
                            } else {
                                strL7 = dVarC0.L1(i10);
                            }
                            itineraryFacilityItemEntity.setLocation(strL7);
                            if (dVarC0.isNull(i11)) {
                                strL8 = null;
                            } else {
                                strL8 = dVarC0.L1(i11);
                            }
                            itineraryFacilityItemEntity.setResortArea(strL8);
                            if (dVarC0.isNull(i12)) {
                                strL9 = null;
                            } else {
                                strL9 = dVarC0.L1(i12);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                            if (dVarC0.isNull(i13)) {
                                strL10 = null;
                            } else {
                                strL10 = dVarC0.L1(i13);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                            if (dVarC0.isNull(i14)) {
                                strL11 = null;
                            } else {
                                strL11 = dVarC0.L1(i14);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strL11);
                            strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                            if (strL1 != null) {
                                Object value17 = MapsKt.getValue(aVar, strL1);
                                Intrinsics.checkNotNullExpressionValue(value17, "getValue(...)");
                                linkedHashSet = (Set) value17;
                            } else {
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            NonBookableItemWrapper nonBookableItemWrapper18 = new NonBookableItemWrapper();
                            nonBookableItemWrapper18.setNonBookableItem(nonBookableItemEntity);
                            nonBookableItemWrapper18.setItineraryItem(itineraryItemEntity);
                            nonBookableItemWrapper18.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            nonBookableItemWrapper18.setGuests(linkedHashSet);
                            nonBookableItemWrapper = nonBookableItemWrapper18;
                        }
                        i9 = iD21;
                        i10 = iD22;
                        i11 = iD23;
                        i12 = iD24;
                        i13 = iD25;
                        i14 = iD26;
                        if (dVarC0.isNull(iD17)) {
                            strL2 = null;
                        } else {
                            strL2 = dVarC0.L1(iD17);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper18 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper18, "stringToSecurityStringWrapper(...)");
                        if (dVarC0.isNull(i6)) {
                            strL3 = null;
                        } else {
                            strL3 = dVarC0.L1(i6);
                        }
                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper18, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                        if (dVarC0.isNull(i7)) {
                            strL4 = null;
                        } else {
                            strL4 = dVarC0.L1(i7);
                        }
                        itineraryFacilityItemEntity.setFacilityName(strL4);
                        if (dVarC0.isNull(i8)) {
                            strL5 = null;
                        } else {
                            strL5 = dVarC0.L1(i8);
                        }
                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                        if (dVarC0.isNull(i9)) {
                            strL6 = null;
                        } else {
                            strL6 = dVarC0.L1(i9);
                        }
                        itineraryFacilityItemEntity.setLand(strL6);
                        if (dVarC0.isNull(i10)) {
                            strL7 = null;
                        } else {
                            strL7 = dVarC0.L1(i10);
                        }
                        itineraryFacilityItemEntity.setLocation(strL7);
                        if (dVarC0.isNull(i11)) {
                            strL8 = null;
                        } else {
                            strL8 = dVarC0.L1(i11);
                        }
                        itineraryFacilityItemEntity.setResortArea(strL8);
                        if (dVarC0.isNull(i12)) {
                            strL9 = null;
                        } else {
                            strL9 = dVarC0.L1(i12);
                        }
                        itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                        if (dVarC0.isNull(i13)) {
                            strL10 = null;
                        } else {
                            strL10 = dVarC0.L1(i13);
                        }
                        itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                        if (dVarC0.isNull(i14)) {
                            strL11 = null;
                        } else {
                            strL11 = dVarC0.L1(i14);
                        }
                        itineraryFacilityItemEntity.setDineEvent(strL11);
                        strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                        if (strL1 != null) {
                            Object value18 = MapsKt.getValue(aVar, strL1);
                            Intrinsics.checkNotNullExpressionValue(value18, "getValue(...)");
                            linkedHashSet = (Set) value18;
                        } else {
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        NonBookableItemWrapper nonBookableItemWrapper19 = new NonBookableItemWrapper();
                        nonBookableItemWrapper19.setNonBookableItem(nonBookableItemEntity);
                        nonBookableItemWrapper19.setItineraryItem(itineraryItemEntity);
                        nonBookableItemWrapper19.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        nonBookableItemWrapper19.setGuests(linkedHashSet);
                        nonBookableItemWrapper = nonBookableItemWrapper19;
                    }
                    i8 = iD20;
                    i9 = iD21;
                    i10 = iD22;
                    i11 = iD23;
                    i12 = iD24;
                    i13 = iD25;
                    i14 = iD26;
                    if (dVarC0.isNull(iD17)) {
                        strL2 = null;
                    } else {
                        strL2 = dVarC0.L1(iD17);
                    }
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper19 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper19, "stringToSecurityStringWrapper(...)");
                    if (dVarC0.isNull(i6)) {
                        strL3 = null;
                    } else {
                        strL3 = dVarC0.L1(i6);
                    }
                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper19, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                    if (dVarC0.isNull(i7)) {
                        strL4 = null;
                    } else {
                        strL4 = dVarC0.L1(i7);
                    }
                    itineraryFacilityItemEntity.setFacilityName(strL4);
                    if (dVarC0.isNull(i8)) {
                        strL5 = null;
                    } else {
                        strL5 = dVarC0.L1(i8);
                    }
                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                    if (dVarC0.isNull(i9)) {
                        strL6 = null;
                    } else {
                        strL6 = dVarC0.L1(i9);
                    }
                    itineraryFacilityItemEntity.setLand(strL6);
                    if (dVarC0.isNull(i10)) {
                        strL7 = null;
                    } else {
                        strL7 = dVarC0.L1(i10);
                    }
                    itineraryFacilityItemEntity.setLocation(strL7);
                    if (dVarC0.isNull(i11)) {
                        strL8 = null;
                    } else {
                        strL8 = dVarC0.L1(i11);
                    }
                    itineraryFacilityItemEntity.setResortArea(strL8);
                    if (dVarC0.isNull(i12)) {
                        strL9 = null;
                    } else {
                        strL9 = dVarC0.L1(i12);
                    }
                    itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                    if (dVarC0.isNull(i13)) {
                        strL10 = null;
                    } else {
                        strL10 = dVarC0.L1(i13);
                    }
                    itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                    if (dVarC0.isNull(i14)) {
                        strL11 = null;
                    } else {
                        strL11 = dVarC0.L1(i14);
                    }
                    itineraryFacilityItemEntity.setDineEvent(strL11);
                    strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                    if (strL1 != null) {
                        Object value19 = MapsKt.getValue(aVar, strL1);
                        Intrinsics.checkNotNullExpressionValue(value19, "getValue(...)");
                        linkedHashSet = (Set) value19;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    NonBookableItemWrapper nonBookableItemWrapper110 = new NonBookableItemWrapper();
                    nonBookableItemWrapper110.setNonBookableItem(nonBookableItemEntity);
                    nonBookableItemWrapper110.setItineraryItem(itineraryItemEntity);
                    nonBookableItemWrapper110.setItineraryFacilityItem(itineraryFacilityItemEntity);
                    nonBookableItemWrapper110.setGuests(linkedHashSet);
                    nonBookableItemWrapper = nonBookableItemWrapper110;
                } else {
                    i6 = iD18;
                }
                i7 = iD19;
                i8 = iD20;
                i9 = iD21;
                i10 = iD22;
                i11 = iD23;
                i12 = iD24;
                i13 = iD25;
                i14 = iD26;
                if (dVarC0.isNull(iD17)) {
                    strL2 = null;
                } else {
                    strL2 = dVarC0.L1(iD17);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper110 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper110, "stringToSecurityStringWrapper(...)");
                if (dVarC0.isNull(i6)) {
                    strL3 = null;
                } else {
                    strL3 = dVarC0.L1(i6);
                }
                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper110, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                if (dVarC0.isNull(i7)) {
                    strL4 = null;
                } else {
                    strL4 = dVarC0.L1(i7);
                }
                itineraryFacilityItemEntity.setFacilityName(strL4);
                if (dVarC0.isNull(i8)) {
                    strL5 = null;
                } else {
                    strL5 = dVarC0.L1(i8);
                }
                itineraryFacilityItemEntity.setFacilityAvatarUrl(strL5);
                if (dVarC0.isNull(i9)) {
                    strL6 = null;
                } else {
                    strL6 = dVarC0.L1(i9);
                }
                itineraryFacilityItemEntity.setLand(strL6);
                if (dVarC0.isNull(i10)) {
                    strL7 = null;
                } else {
                    strL7 = dVarC0.L1(i10);
                }
                itineraryFacilityItemEntity.setLocation(strL7);
                if (dVarC0.isNull(i11)) {
                    strL8 = null;
                } else {
                    strL8 = dVarC0.L1(i11);
                }
                itineraryFacilityItemEntity.setResortArea(strL8);
                if (dVarC0.isNull(i12)) {
                    strL9 = null;
                } else {
                    strL9 = dVarC0.L1(i12);
                }
                itineraryFacilityItemEntity.setResortCheckInTime(strL9);
                if (dVarC0.isNull(i13)) {
                    strL10 = null;
                } else {
                    strL10 = dVarC0.L1(i13);
                }
                itineraryFacilityItemEntity.setResortCheckOutTime(strL10);
                if (dVarC0.isNull(i14)) {
                    strL11 = null;
                } else {
                    strL11 = dVarC0.L1(i14);
                }
                itineraryFacilityItemEntity.setDineEvent(strL11);
                strL1 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                if (strL1 != null) {
                    Object value110 = MapsKt.getValue(aVar, strL1);
                    Intrinsics.checkNotNullExpressionValue(value110, "getValue(...)");
                    linkedHashSet = (Set) value110;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                NonBookableItemWrapper nonBookableItemWrapper111 = new NonBookableItemWrapper();
                nonBookableItemWrapper111.setNonBookableItem(nonBookableItemEntity);
                nonBookableItemWrapper111.setItineraryItem(itineraryItemEntity);
                nonBookableItemWrapper111.setItineraryFacilityItem(itineraryFacilityItemEntity);
                nonBookableItemWrapper111.setGuests(linkedHashSet);
                nonBookableItemWrapper = nonBookableItemWrapper111;
            }
            return nonBookableItemWrapper;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertNonBookableItemEntity$lambda$0(NonBookableItemDao_Impl nonBookableItemDao_Impl, NonBookableItemEntity nonBookableItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        nonBookableItemDao_Impl.__insertAdapterOfNonBookableItemEntity.insert(bVar, nonBookableItemEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.NonBookableItemDao
    @Nullable
    public List<NonBookableItemWrapper> getAllNonBookableItems(@Nullable final SecurityStringWrapper swid, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM non_bookable_item INNER JOIN itinerary_item ON itinerary_item.id = non_bookable_item.itinerary_id INNER JOIN itinerary_facility_item ON itinerary_facility_item.facility_itinerary_id = non_bookable_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ?";
        return (List) m9.c.f(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.q3
            public final Object invoke(Object obj) {
                return NonBookableItemDao_Impl.getAllNonBookableItems$lambda$0(str, swid, deleteStatus, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.NonBookableItemDao
    @Nullable
    public NonBookableItemWrapper getNonBookableItem(@Nullable final SecurityStringWrapper swid, @Nullable final SecurityStringWrapper itineraryId, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM non_bookable_item INNER JOIN itinerary_item ON itinerary_item.id = non_bookable_item.itinerary_id INNER JOIN itinerary_facility_item ON itinerary_facility_item.facility_itinerary_id = non_bookable_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? AND non_bookable_item.itinerary_id = ?";
        return (NonBookableItemWrapper) m9.c.f(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.r3
            public final Object invoke(Object obj) {
                return NonBookableItemDao_Impl.getNonBookableItem$lambda$0(str, swid, deleteStatus, itineraryId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.NonBookableItemDao
    public void insertNonBookableItemEntity(@Nullable final NonBookableItemEntity nonBookableItemEntity) {
        m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.p3
            public final Object invoke(Object obj) {
                return NonBookableItemDao_Impl.insertNonBookableItemEntity$lambda$0(this.a, nonBookableItemEntity, (q9.b) obj);
            }
        });
    }
}
