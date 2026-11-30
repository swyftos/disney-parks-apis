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
import com.disney.wdpro.itinerary_cache.model.entity.PersonalScheduleItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.PersonalScheduleItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/PersonalScheduleItemDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/PersonalScheduleItemDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "_map", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GuestWrapper;", "__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper", "Landroidx/collection/b0;", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;", "__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryGuestWrapper;", "__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/PersonalScheduleItemEntity;", "personalScheduleItemEntity", "insertPersonalScheduleItemEntity", "(Lcom/disney/wdpro/itinerary_cache/model/entity/PersonalScheduleItemEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;", "deleteStatus", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/wrapper/PersonalScheduleItemWrapper;", "getAllPersonalSchedules", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Ljava/util/List;", ItineraryCacheNewRelicUtils.ATTRIBUTE_ITINERARY_ID, "getPersonalSchedule", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/PersonalScheduleItemWrapper;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfPersonalScheduleItemEntity", "Landroidx/room/j;", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PersonalScheduleItemDao_Impl implements PersonalScheduleItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<PersonalScheduleItemEntity> __insertAdapterOfPersonalScheduleItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/PersonalScheduleItemDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public PersonalScheduleItemDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfPersonalScheduleItemEntity = new androidx.room.j<PersonalScheduleItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.PersonalScheduleItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `personal_schedule_item` (`itinerary_id`,`facility_name`,`entitlement_name`,`description`) VALUES (?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, PersonalScheduleItemEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getItineraryId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String facilityName = entity.getFacilityName();
                if (facilityName == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, facilityName);
                }
                String entitlementName = entity.getEntitlementName();
                if (entitlementName == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, entitlementName);
                }
                String description = entity.getDescription();
                if (description == null) {
                    statement.h(4);
                } else {
                    statement.U0(4, description);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.y3
                public final Object invoke(Object obj) {
                    return PersonalScheduleItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(PersonalScheduleItemDao_Impl personalScheduleItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        personalScheduleItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestIdentifierEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.u3
                public final Object invoke(Object obj) {
                    return PersonalScheduleItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(PersonalScheduleItemDao_Impl personalScheduleItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        personalScheduleItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestRelationshipEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.x3
                public final Object invoke(Object obj) {
                    return PersonalScheduleItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(PersonalScheduleItemDao_Impl personalScheduleItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        personalScheduleItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(bVar, aVar);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.v3
                public final Object invoke(Object obj) {
                    return PersonalScheduleItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(PersonalScheduleItemDao_Impl personalScheduleItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        personalScheduleItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<ItineraryGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.l() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.a4
                public final Object invoke(Object obj) {
                    return PersonalScheduleItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(PersonalScheduleItemDao_Impl personalScheduleItemDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        personalScheduleItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0213 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0224  */
    /* JADX WARN: Code duplicated, block: B:107:0x0227 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0238  */
    /* JADX WARN: Code duplicated, block: B:111:0x023b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:114:0x024b  */
    /* JADX WARN: Code duplicated, block: B:115:0x024d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0257  */
    /* JADX WARN: Code duplicated, block: B:119:0x025a A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:122:0x026b  */
    /* JADX WARN: Code duplicated, block: B:123:0x026e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:126:0x027f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0282 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0293  */
    /* JADX WARN: Code duplicated, block: B:131:0x0296 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a6 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:139:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ba A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02c0 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02cc A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d2 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e7 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ff A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0097, B:16:0x009f, B:21:0x00b1, B:23:0x00b7, B:19:0x00aa, B:25:0x00c9, B:26:0x00da, B:28:0x00e0, B:31:0x00e8, B:33:0x00ee, B:35:0x00f4, B:56:0x014b, B:58:0x0151, B:60:0x0157, B:62:0x015d, B:64:0x0163, B:66:0x0169, B:68:0x016f, B:70:0x0175, B:72:0x017d, B:74:0x0187, B:76:0x0191, B:78:0x019b, B:87:0x01c7, B:92:0x01d7, B:96:0x01eb, B:100:0x0203, B:104:0x0217, B:108:0x022b, B:112:0x023f, B:116:0x024e, B:120:0x025e, B:124:0x0272, B:128:0x0286, B:132:0x029a, B:136:0x02aa, B:137:0x02b1, B:142:0x02c0, B:144:0x02d1, B:143:0x02cc, B:140:0x02ba, B:135:0x02a6, B:131:0x0296, B:127:0x0282, B:123:0x026e, B:119:0x025a, B:111:0x023b, B:107:0x0227, B:103:0x0213, B:99:0x01ff, B:95:0x01e7, B:91:0x01d2, B:39:0x0100, B:43:0x010d, B:47:0x0128, B:51:0x0138, B:55:0x0148, B:54:0x0144, B:50:0x0134, B:46:0x0124, B:42:0x0109, B:12:0x0029, B:8:0x001b), top: B:150:0x000d }] */
    public static final List getAllPersonalSchedules$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, PersonalScheduleItemDao_Impl personalScheduleItemDao_Impl, q9.b bVar) {
        PersonalScheduleItemEntity personalScheduleItemEntity;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ArrayList arrayList;
        int i8;
        ItineraryItemEntity itineraryItemEntity;
        String strR1;
        Set<ItineraryGuestWrapper> linkedHashSet;
        String strR2;
        String strR3;
        String strR4;
        String strR5;
        String strR6;
        String strR7;
        boolean z;
        String strR8;
        String strR9;
        String strR10;
        String strR11;
        String strR12;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarD0.h(1);
            } else {
                dVarD0.U0(1, strSecurityStringWrapperToString);
            }
            String strEntityStatusToString = CommonTypesConverter.entityStatusToString(entityStatus);
            if (strEntityStatusToString == null) {
                dVarD0.h(2);
            } else {
                dVarD0.U0(2, strEntityStatusToString);
            }
            int iD = m9.o.d(dVarD0, "itinerary_id");
            int iD2 = m9.o.d(dVarD0, "facility_name");
            int iD3 = m9.o.d(dVarD0, "entitlement_name");
            int iD4 = m9.o.d(dVarD0, "description");
            int iD5 = m9.o.d(dVarD0, "id");
            int iD6 = m9.o.d(dVarD0, "user_swid");
            int iD7 = m9.o.d(dVarD0, "entity_status");
            int iD8 = m9.o.d(dVarD0, "last_update");
            int iD9 = m9.o.d(dVarD0, "owner_id");
            int iD10 = m9.o.d(dVarD0, "type");
            int iD11 = m9.o.d(dVarD0, "manageable");
            int iD12 = m9.o.d(dVarD0, "start_date_time");
            int iD13 = m9.o.d(dVarD0, "end_date_time");
            int iD14 = m9.o.d(dVarD0, "party_mix");
            int iD15 = m9.o.d(dVarD0, "asset");
            int iD16 = m9.o.d(dVarD0, "links");
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                if (!dVarD0.B0()) {
                    break;
                }
                iD13 = iD13;
                String strR13 = dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5);
                if (strR13 != null && !aVar.containsKey(strR13)) {
                    aVar.put(strR13, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i9 = iD12;
            int i10 = iD13;
            dVarD0.reset();
            personalScheduleItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            ArrayList arrayList2 = new ArrayList();
            while (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4)) {
                    personalScheduleItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    personalScheduleItemEntity = new PersonalScheduleItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    personalScheduleItemEntity.setFacilityName(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2));
                    personalScheduleItemEntity.setEntitlementName(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3));
                    personalScheduleItemEntity.setDescription(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4));
                }
                if (dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                    i = i9;
                    if (dVarD0.isNull(i)) {
                        i2 = iD2;
                        i3 = i10;
                        if (dVarD0.isNull(i3)) {
                            i4 = iD3;
                            i5 = iD14;
                            if (dVarD0.isNull(i5)) {
                                i6 = iD4;
                                i7 = iD15;
                                if (dVarD0.isNull(i7)) {
                                    arrayList = arrayList2;
                                    i8 = iD16;
                                    if (dVarD0.isNull(i8)) {
                                        itineraryItemEntity = null;
                                    }
                                    if (dVarD0.isNull(iD5)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(iD5);
                                    }
                                    if (strR1 != null) {
                                        Object value = MapsKt.getValue(aVar, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                        linkedHashSet = (Set) value;
                                    } else {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    PersonalScheduleItemWrapper personalScheduleItemWrapper = new PersonalScheduleItemWrapper();
                                    int i11 = i8;
                                    personalScheduleItemWrapper.setPersonalScheduleItem(personalScheduleItemEntity);
                                    personalScheduleItemWrapper.setItineraryItem(itineraryItemEntity);
                                    personalScheduleItemWrapper.setGuests(linkedHashSet);
                                    arrayList2 = arrayList;
                                    arrayList2.add(personalScheduleItemWrapper);
                                    iD7 = iD7;
                                    iD15 = i7;
                                    iD8 = iD8;
                                    iD6 = iD6;
                                    iD = iD;
                                    iD4 = i6;
                                    iD16 = i11;
                                    iD14 = i5;
                                    iD3 = i4;
                                    i10 = i3;
                                    iD2 = i2;
                                    i9 = i;
                                }
                                if (dVarD0.isNull(iD5)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(iD5);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(iD6)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(iD6);
                                }
                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                if (dVarD0.isNull(iD7)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(iD7);
                                }
                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR4));
                                if (dVarD0.isNull(iD8)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(iD8);
                                }
                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR5));
                                if (dVarD0.isNull(iD9)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(iD9);
                                }
                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR6));
                                if (dVarD0.isNull(iD10)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(iD10);
                                }
                                itineraryItemEntity.setType(strR7);
                                if (((int) dVarD0.getLong(iD11)) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                itineraryItemEntity.setManageable(z);
                                if (dVarD0.isNull(i)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i);
                                }
                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR8));
                                if (dVarD0.isNull(i3)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i3);
                                }
                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                if (dVarD0.isNull(i5)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i5);
                                }
                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR10));
                                if (dVarD0.isNull(i7)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i7);
                                }
                                itineraryItemEntity.setAsset(strR11);
                                if (dVarD0.isNull(i8)) {
                                    strR12 = null;
                                } else {
                                    strR12 = dVarD0.R1(i8);
                                }
                                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR12));
                                if (dVarD0.isNull(iD5)) {
                                    strR1 = null;
                                } else {
                                    strR1 = dVarD0.R1(iD5);
                                }
                                if (strR1 != null) {
                                    Object value2 = MapsKt.getValue(aVar, strR1);
                                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                    linkedHashSet = (Set) value2;
                                } else {
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                PersonalScheduleItemWrapper personalScheduleItemWrapper2 = new PersonalScheduleItemWrapper();
                                int i12 = i8;
                                personalScheduleItemWrapper2.setPersonalScheduleItem(personalScheduleItemEntity);
                                personalScheduleItemWrapper2.setItineraryItem(itineraryItemEntity);
                                personalScheduleItemWrapper2.setGuests(linkedHashSet);
                                arrayList2 = arrayList;
                                arrayList2.add(personalScheduleItemWrapper2);
                                iD7 = iD7;
                                iD15 = i7;
                                iD8 = iD8;
                                iD6 = iD6;
                                iD = iD;
                                iD4 = i6;
                                iD16 = i12;
                                iD14 = i5;
                                iD3 = i4;
                                i10 = i3;
                                iD2 = i2;
                                i9 = i;
                            }
                            arrayList = arrayList2;
                            i8 = iD16;
                            if (dVarD0.isNull(iD5)) {
                                strR2 = null;
                            } else {
                                strR2 = dVarD0.R1(iD5);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(iD6)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(iD6);
                            }
                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                            if (dVarD0.isNull(iD7)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(iD7);
                            }
                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR4));
                            if (dVarD0.isNull(iD8)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(iD8);
                            }
                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR5));
                            if (dVarD0.isNull(iD9)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(iD9);
                            }
                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR6));
                            if (dVarD0.isNull(iD10)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(iD10);
                            }
                            itineraryItemEntity.setType(strR7);
                            if (((int) dVarD0.getLong(iD11)) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            itineraryItemEntity.setManageable(z);
                            if (dVarD0.isNull(i)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i);
                            }
                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR8));
                            if (dVarD0.isNull(i3)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i3);
                            }
                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR9));
                            if (dVarD0.isNull(i5)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i5);
                            }
                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR10));
                            if (dVarD0.isNull(i7)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i7);
                            }
                            itineraryItemEntity.setAsset(strR11);
                            if (dVarD0.isNull(i8)) {
                                strR12 = null;
                            } else {
                                strR12 = dVarD0.R1(i8);
                            }
                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR12));
                            if (dVarD0.isNull(iD5)) {
                                strR1 = null;
                            } else {
                                strR1 = dVarD0.R1(iD5);
                            }
                            if (strR1 != null) {
                                Object value3 = MapsKt.getValue(aVar, strR1);
                                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                linkedHashSet = (Set) value3;
                            } else {
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            PersonalScheduleItemWrapper personalScheduleItemWrapper3 = new PersonalScheduleItemWrapper();
                            int i13 = i8;
                            personalScheduleItemWrapper3.setPersonalScheduleItem(personalScheduleItemEntity);
                            personalScheduleItemWrapper3.setItineraryItem(itineraryItemEntity);
                            personalScheduleItemWrapper3.setGuests(linkedHashSet);
                            arrayList2 = arrayList;
                            arrayList2.add(personalScheduleItemWrapper3);
                            iD7 = iD7;
                            iD15 = i7;
                            iD8 = iD8;
                            iD6 = iD6;
                            iD = iD;
                            iD4 = i6;
                            iD16 = i13;
                            iD14 = i5;
                            iD3 = i4;
                            i10 = i3;
                            iD2 = i2;
                            i9 = i;
                        }
                        i6 = iD4;
                        i7 = iD15;
                        arrayList = arrayList2;
                        i8 = iD16;
                        if (dVarD0.isNull(iD5)) {
                            strR2 = null;
                        } else {
                            strR2 = dVarD0.R1(iD5);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(iD6)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(iD6);
                        }
                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                        if (dVarD0.isNull(iD7)) {
                            strR4 = null;
                        } else {
                            strR4 = dVarD0.R1(iD7);
                        }
                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR4));
                        if (dVarD0.isNull(iD8)) {
                            strR5 = null;
                        } else {
                            strR5 = dVarD0.R1(iD8);
                        }
                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR5));
                        if (dVarD0.isNull(iD9)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(iD9);
                        }
                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR6));
                        if (dVarD0.isNull(iD10)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(iD10);
                        }
                        itineraryItemEntity.setType(strR7);
                        if (((int) dVarD0.getLong(iD11)) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        itineraryItemEntity.setManageable(z);
                        if (dVarD0.isNull(i)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(i);
                        }
                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR8));
                        if (dVarD0.isNull(i3)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(i3);
                        }
                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR9));
                        if (dVarD0.isNull(i5)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(i5);
                        }
                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR10));
                        if (dVarD0.isNull(i7)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(i7);
                        }
                        itineraryItemEntity.setAsset(strR11);
                        if (dVarD0.isNull(i8)) {
                            strR12 = null;
                        } else {
                            strR12 = dVarD0.R1(i8);
                        }
                        itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR12));
                        if (dVarD0.isNull(iD5)) {
                            strR1 = null;
                        } else {
                            strR1 = dVarD0.R1(iD5);
                        }
                        if (strR1 != null) {
                            Object value4 = MapsKt.getValue(aVar, strR1);
                            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                            linkedHashSet = (Set) value4;
                        } else {
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        PersonalScheduleItemWrapper personalScheduleItemWrapper4 = new PersonalScheduleItemWrapper();
                        int i14 = i8;
                        personalScheduleItemWrapper4.setPersonalScheduleItem(personalScheduleItemEntity);
                        personalScheduleItemWrapper4.setItineraryItem(itineraryItemEntity);
                        personalScheduleItemWrapper4.setGuests(linkedHashSet);
                        arrayList2 = arrayList;
                        arrayList2.add(personalScheduleItemWrapper4);
                        iD7 = iD7;
                        iD15 = i7;
                        iD8 = iD8;
                        iD6 = iD6;
                        iD = iD;
                        iD4 = i6;
                        iD16 = i14;
                        iD14 = i5;
                        iD3 = i4;
                        i10 = i3;
                        iD2 = i2;
                        i9 = i;
                    }
                    i4 = iD3;
                    i5 = iD14;
                    i6 = iD4;
                    i7 = iD15;
                    arrayList = arrayList2;
                    i8 = iD16;
                    if (dVarD0.isNull(iD5)) {
                        strR2 = null;
                    } else {
                        strR2 = dVarD0.R1(iD5);
                    }
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                    if (dVarD0.isNull(iD6)) {
                        strR3 = null;
                    } else {
                        strR3 = dVarD0.R1(iD6);
                    }
                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                    if (dVarD0.isNull(iD7)) {
                        strR4 = null;
                    } else {
                        strR4 = dVarD0.R1(iD7);
                    }
                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR4));
                    if (dVarD0.isNull(iD8)) {
                        strR5 = null;
                    } else {
                        strR5 = dVarD0.R1(iD8);
                    }
                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR5));
                    if (dVarD0.isNull(iD9)) {
                        strR6 = null;
                    } else {
                        strR6 = dVarD0.R1(iD9);
                    }
                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR6));
                    if (dVarD0.isNull(iD10)) {
                        strR7 = null;
                    } else {
                        strR7 = dVarD0.R1(iD10);
                    }
                    itineraryItemEntity.setType(strR7);
                    if (((int) dVarD0.getLong(iD11)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    itineraryItemEntity.setManageable(z);
                    if (dVarD0.isNull(i)) {
                        strR8 = null;
                    } else {
                        strR8 = dVarD0.R1(i);
                    }
                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR8));
                    if (dVarD0.isNull(i3)) {
                        strR9 = null;
                    } else {
                        strR9 = dVarD0.R1(i3);
                    }
                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR9));
                    if (dVarD0.isNull(i5)) {
                        strR10 = null;
                    } else {
                        strR10 = dVarD0.R1(i5);
                    }
                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR10));
                    if (dVarD0.isNull(i7)) {
                        strR11 = null;
                    } else {
                        strR11 = dVarD0.R1(i7);
                    }
                    itineraryItemEntity.setAsset(strR11);
                    if (dVarD0.isNull(i8)) {
                        strR12 = null;
                    } else {
                        strR12 = dVarD0.R1(i8);
                    }
                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR12));
                    if (dVarD0.isNull(iD5)) {
                        strR1 = null;
                    } else {
                        strR1 = dVarD0.R1(iD5);
                    }
                    if (strR1 != null) {
                        Object value5 = MapsKt.getValue(aVar, strR1);
                        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                        linkedHashSet = (Set) value5;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    PersonalScheduleItemWrapper personalScheduleItemWrapper5 = new PersonalScheduleItemWrapper();
                    int i15 = i8;
                    personalScheduleItemWrapper5.setPersonalScheduleItem(personalScheduleItemEntity);
                    personalScheduleItemWrapper5.setItineraryItem(itineraryItemEntity);
                    personalScheduleItemWrapper5.setGuests(linkedHashSet);
                    arrayList2 = arrayList;
                    arrayList2.add(personalScheduleItemWrapper5);
                    iD7 = iD7;
                    iD15 = i7;
                    iD8 = iD8;
                    iD6 = iD6;
                    iD = iD;
                    iD4 = i6;
                    iD16 = i15;
                    iD14 = i5;
                    iD3 = i4;
                    i10 = i3;
                    iD2 = i2;
                    i9 = i;
                } else {
                    i = i9;
                }
                i2 = iD2;
                i3 = i10;
                i4 = iD3;
                i5 = iD14;
                i6 = iD4;
                i7 = iD15;
                arrayList = arrayList2;
                i8 = iD16;
                if (dVarD0.isNull(iD5)) {
                    strR2 = null;
                } else {
                    strR2 = dVarD0.R1(iD5);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(iD6)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(iD6);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                if (dVarD0.isNull(iD7)) {
                    strR4 = null;
                } else {
                    strR4 = dVarD0.R1(iD7);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR4));
                if (dVarD0.isNull(iD8)) {
                    strR5 = null;
                } else {
                    strR5 = dVarD0.R1(iD8);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR5));
                if (dVarD0.isNull(iD9)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(iD9);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR6));
                if (dVarD0.isNull(iD10)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(iD10);
                }
                itineraryItemEntity.setType(strR7);
                if (((int) dVarD0.getLong(iD11)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarD0.isNull(i)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR8));
                if (dVarD0.isNull(i3)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(i3);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR9));
                if (dVarD0.isNull(i5)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(i5);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR10));
                if (dVarD0.isNull(i7)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(i7);
                }
                itineraryItemEntity.setAsset(strR11);
                if (dVarD0.isNull(i8)) {
                    strR12 = null;
                } else {
                    strR12 = dVarD0.R1(i8);
                }
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR12));
                if (dVarD0.isNull(iD5)) {
                    strR1 = null;
                } else {
                    strR1 = dVarD0.R1(iD5);
                }
                if (strR1 != null) {
                    Object value6 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                    linkedHashSet = (Set) value6;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                PersonalScheduleItemWrapper personalScheduleItemWrapper6 = new PersonalScheduleItemWrapper();
                int i16 = i8;
                personalScheduleItemWrapper6.setPersonalScheduleItem(personalScheduleItemEntity);
                personalScheduleItemWrapper6.setItineraryItem(itineraryItemEntity);
                personalScheduleItemWrapper6.setGuests(linkedHashSet);
                arrayList2 = arrayList;
                arrayList2.add(personalScheduleItemWrapper6);
                iD7 = iD7;
                iD15 = i7;
                iD8 = iD8;
                iD6 = iD6;
                iD = iD;
                iD4 = i6;
                iD16 = i16;
                iD14 = i5;
                iD3 = i4;
                i10 = i3;
                iD2 = i2;
                i9 = i;
            }
            return arrayList2;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:143:0x02b4 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00a5, B:20:0x00ad, B:25:0x00bf, B:27:0x00c5, B:23:0x00b8, B:29:0x00d7, B:31:0x00e9, B:34:0x00f1, B:36:0x00f7, B:38:0x00fd, B:59:0x0150, B:61:0x0156, B:63:0x015c, B:65:0x0162, B:67:0x0168, B:69:0x016e, B:71:0x0174, B:73:0x017a, B:75:0x0182, B:77:0x018a, B:79:0x0192, B:81:0x019a, B:90:0x01c5, B:95:0x01d5, B:99:0x01e9, B:103:0x01ff, B:107:0x0213, B:111:0x0227, B:115:0x023b, B:119:0x0248, B:123:0x0258, B:127:0x026c, B:131:0x0280, B:135:0x0294, B:139:0x02a4, B:140:0x02ab, B:145:0x02bb, B:147:0x02cc, B:146:0x02c7, B:143:0x02b4, B:138:0x02a0, B:134:0x0290, B:130:0x027c, B:126:0x0268, B:122:0x0254, B:114:0x0237, B:110:0x0223, B:106:0x020f, B:102:0x01fb, B:98:0x01e5, B:94:0x01d0, B:42:0x0107, B:46:0x0114, B:50:0x012d, B:54:0x013d, B:58:0x014d, B:57:0x0149, B:53:0x0139, B:49:0x0129, B:45:0x0110, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:153:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02bb A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00a5, B:20:0x00ad, B:25:0x00bf, B:27:0x00c5, B:23:0x00b8, B:29:0x00d7, B:31:0x00e9, B:34:0x00f1, B:36:0x00f7, B:38:0x00fd, B:59:0x0150, B:61:0x0156, B:63:0x015c, B:65:0x0162, B:67:0x0168, B:69:0x016e, B:71:0x0174, B:73:0x017a, B:75:0x0182, B:77:0x018a, B:79:0x0192, B:81:0x019a, B:90:0x01c5, B:95:0x01d5, B:99:0x01e9, B:103:0x01ff, B:107:0x0213, B:111:0x0227, B:115:0x023b, B:119:0x0248, B:123:0x0258, B:127:0x026c, B:131:0x0280, B:135:0x0294, B:139:0x02a4, B:140:0x02ab, B:145:0x02bb, B:147:0x02cc, B:146:0x02c7, B:143:0x02b4, B:138:0x02a0, B:134:0x0290, B:130:0x027c, B:126:0x0268, B:122:0x0254, B:114:0x0237, B:110:0x0223, B:106:0x020f, B:102:0x01fb, B:98:0x01e5, B:94:0x01d0, B:42:0x0107, B:46:0x0114, B:50:0x012d, B:54:0x013d, B:58:0x014d, B:57:0x0149, B:53:0x0139, B:49:0x0129, B:45:0x0110, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:153:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02c7 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00a5, B:20:0x00ad, B:25:0x00bf, B:27:0x00c5, B:23:0x00b8, B:29:0x00d7, B:31:0x00e9, B:34:0x00f1, B:36:0x00f7, B:38:0x00fd, B:59:0x0150, B:61:0x0156, B:63:0x015c, B:65:0x0162, B:67:0x0168, B:69:0x016e, B:71:0x0174, B:73:0x017a, B:75:0x0182, B:77:0x018a, B:79:0x0192, B:81:0x019a, B:90:0x01c5, B:95:0x01d5, B:99:0x01e9, B:103:0x01ff, B:107:0x0213, B:111:0x0227, B:115:0x023b, B:119:0x0248, B:123:0x0258, B:127:0x026c, B:131:0x0280, B:135:0x0294, B:139:0x02a4, B:140:0x02ab, B:145:0x02bb, B:147:0x02cc, B:146:0x02c7, B:143:0x02b4, B:138:0x02a0, B:134:0x0290, B:130:0x027c, B:126:0x0268, B:122:0x0254, B:114:0x0237, B:110:0x0223, B:106:0x020f, B:102:0x01fb, B:98:0x01e5, B:94:0x01d0, B:42:0x0107, B:46:0x0114, B:50:0x012d, B:54:0x013d, B:58:0x014d, B:57:0x0149, B:53:0x0139, B:49:0x0129, B:45:0x0110, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:153:0x000d }] */
    public static final PersonalScheduleItemWrapper getPersonalSchedule$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, SecurityStringWrapper securityStringWrapper2, PersonalScheduleItemDao_Impl personalScheduleItemDao_Impl, q9.b bVar) {
        PersonalScheduleItemWrapper personalScheduleItemWrapper;
        PersonalScheduleItemEntity personalScheduleItemEntity;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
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
            String strEntityStatusToString = CommonTypesConverter.entityStatusToString(entityStatus);
            if (strEntityStatusToString == null) {
                dVarD0.h(2);
            } else {
                dVarD0.U0(2, strEntityStatusToString);
            }
            String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper2);
            if (strSecurityStringWrapperToString2 == null) {
                dVarD0.h(3);
            } else {
                dVarD0.U0(3, strSecurityStringWrapperToString2);
            }
            int iD = m9.o.d(dVarD0, "itinerary_id");
            int iD2 = m9.o.d(dVarD0, "facility_name");
            int iD3 = m9.o.d(dVarD0, "entitlement_name");
            int iD4 = m9.o.d(dVarD0, "description");
            int iD5 = m9.o.d(dVarD0, "id");
            int iD6 = m9.o.d(dVarD0, "user_swid");
            int iD7 = m9.o.d(dVarD0, "entity_status");
            int iD8 = m9.o.d(dVarD0, "last_update");
            int iD9 = m9.o.d(dVarD0, "owner_id");
            int iD10 = m9.o.d(dVarD0, "type");
            int iD11 = m9.o.d(dVarD0, "manageable");
            int iD12 = m9.o.d(dVarD0, "start_date_time");
            int iD13 = m9.o.d(dVarD0, "end_date_time");
            int iD14 = m9.o.d(dVarD0, "party_mix");
            int iD15 = m9.o.d(dVarD0, "asset");
            int iD16 = m9.o.d(dVarD0, "links");
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                personalScheduleItemWrapper = null;
                if (!dVarD0.B0()) {
                    break;
                }
                iD13 = iD13;
                String strR2 = dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5);
                if (strR2 != null && !aVar.containsKey(strR2)) {
                    aVar.put(strR2, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i6 = iD12;
            int i7 = iD13;
            dVarD0.reset();
            personalScheduleItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            if (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4)) {
                    personalScheduleItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    personalScheduleItemEntity = new PersonalScheduleItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    personalScheduleItemEntity.setFacilityName(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2));
                    personalScheduleItemEntity.setEntitlementName(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3));
                    personalScheduleItemEntity.setDescription(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4));
                }
                if (dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                    i5 = i6;
                    if (dVarD0.isNull(i5)) {
                        i4 = i7;
                        if (dVarD0.isNull(i4)) {
                            i = iD14;
                            if (dVarD0.isNull(i)) {
                                i2 = iD15;
                                if (dVarD0.isNull(i2)) {
                                    i3 = iD16;
                                    if (dVarD0.isNull(i3)) {
                                        itineraryItemEntity = null;
                                    }
                                    strR1 = dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5);
                                    if (strR1 != null) {
                                        Object value = MapsKt.getValue(aVar, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                        linkedHashSet = (Set) value;
                                    } else {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    PersonalScheduleItemWrapper personalScheduleItemWrapper2 = new PersonalScheduleItemWrapper();
                                    personalScheduleItemWrapper2.setPersonalScheduleItem(personalScheduleItemEntity);
                                    personalScheduleItemWrapper2.setItineraryItem(itineraryItemEntity);
                                    personalScheduleItemWrapper2.setGuests(linkedHashSet);
                                    personalScheduleItemWrapper = personalScheduleItemWrapper2;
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
                        i4 = i7;
                    }
                } else {
                    i = iD14;
                    i2 = iD15;
                    i3 = iD16;
                    i4 = i7;
                    i5 = i6;
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5));
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6)));
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(dVarD0.isNull(iD7) ? null : dVarD0.R1(iD7)));
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8)));
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9)));
                itineraryItemEntity.setType(dVarD0.isNull(iD10) ? null : dVarD0.R1(iD10));
                itineraryItemEntity.setManageable(((int) dVarD0.getLong(iD11)) != 0);
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(i5) ? null : dVarD0.R1(i5)));
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(i4) ? null : dVarD0.R1(i4)));
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(dVarD0.isNull(i) ? null : dVarD0.R1(i)));
                itineraryItemEntity.setAsset(dVarD0.isNull(i2) ? null : dVarD0.R1(i2));
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(dVarD0.isNull(i3) ? null : dVarD0.R1(i3)));
                strR1 = dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5);
                if (strR1 != null) {
                    Object value2 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    linkedHashSet = (Set) value2;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                PersonalScheduleItemWrapper personalScheduleItemWrapper3 = new PersonalScheduleItemWrapper();
                personalScheduleItemWrapper3.setPersonalScheduleItem(personalScheduleItemEntity);
                personalScheduleItemWrapper3.setItineraryItem(itineraryItemEntity);
                personalScheduleItemWrapper3.setGuests(linkedHashSet);
                personalScheduleItemWrapper = personalScheduleItemWrapper3;
            }
            return personalScheduleItemWrapper;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertPersonalScheduleItemEntity$lambda$0(PersonalScheduleItemDao_Impl personalScheduleItemDao_Impl, PersonalScheduleItemEntity personalScheduleItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        personalScheduleItemDao_Impl.__insertAdapterOfPersonalScheduleItemEntity.insert(bVar, personalScheduleItemEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.PersonalScheduleItemDao
    @Nullable
    public List<PersonalScheduleItemWrapper> getAllPersonalSchedules(@Nullable final SecurityStringWrapper swid, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM personal_schedule_item INNER JOIN itinerary_item ON itinerary_item.id = personal_schedule_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ?";
        return (List) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.z3
            public final Object invoke(Object obj) {
                return PersonalScheduleItemDao_Impl.getAllPersonalSchedules$lambda$0(str, swid, deleteStatus, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.PersonalScheduleItemDao
    @Nullable
    public PersonalScheduleItemWrapper getPersonalSchedule(@Nullable final SecurityStringWrapper swid, @Nullable final SecurityStringWrapper itineraryId, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM personal_schedule_item INNER JOIN itinerary_item ON itinerary_item.id = personal_schedule_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? AND personal_schedule_item.itinerary_id = ?";
        return (PersonalScheduleItemWrapper) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.w3
            public final Object invoke(Object obj) {
                return PersonalScheduleItemDao_Impl.getPersonalSchedule$lambda$0(str, swid, deleteStatus, itineraryId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.PersonalScheduleItemDao
    public void insertPersonalScheduleItemEntity(@Nullable final PersonalScheduleItemEntity personalScheduleItemEntity) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.t3
            public final Object invoke(Object obj) {
                return PersonalScheduleItemDao_Impl.insertPersonalScheduleItemEntity$lambda$0(this.a, personalScheduleItemEntity, (q9.b) obj);
            }
        });
    }
}
