package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.GuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryFacilityItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.NDREItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.NDREItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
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

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/NDREItemDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/NDREItemDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "_map", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GuestWrapper;", "__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper", "Landroidx/collection/b0;", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;", "__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryGuestWrapper;", "__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/NDREItemEntity;", "diningItemEntity", "insertNDREItemEntity", "(Lcom/disney/wdpro/itinerary_cache/model/entity/NDREItemEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;", "deleteStatus", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/wrapper/NDREItemWrapper;", "getAllNDREItems", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Ljava/util/List;", ItineraryCacheNewRelicUtils.ATTRIBUTE_ITINERARY_ID, "getNDREItem", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/NDREItemWrapper;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfNDREItemEntity", "Landroidx/room/j;", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NDREItemDao_Impl implements NDREItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<NDREItemEntity> __insertAdapterOfNDREItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/NDREItemDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public NDREItemDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfNDREItemEntity = new androidx.room.j<NDREItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.NDREItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `ndre_item` (`itinerary_id`,`confirmation_number`,`credit_card_guaranteed`) VALUES (?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, NDREItemEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getItineraryId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(entity.getConfirmationNumber());
                if (strSecurityStringWrapperToString2 == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, strSecurityStringWrapperToString2);
                }
                statement.f(3, entity.isCreditCardGuaranteed() ? 1L : 0L);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.d3
                public final Object invoke(Object obj) {
                    return NDREItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(NDREItemDao_Impl nDREItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        nDREItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestIdentifierEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.j3
                public final Object invoke(Object obj) {
                    return NDREItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(NDREItemDao_Impl nDREItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        nDREItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestRelationshipEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.k3
                public final Object invoke(Object obj) {
                    return NDREItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(NDREItemDao_Impl nDREItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        nDREItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(bVar, aVar);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.e3
                public final Object invoke(Object obj) {
                    return NDREItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(NDREItemDao_Impl nDREItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        nDREItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<ItineraryGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.l() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.i3
                public final Object invoke(Object obj) {
                    return NDREItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(NDREItemDao_Impl nDREItemDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        nDREItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x025a  */
    /* JADX WARN: Code duplicated, block: B:102:0x025d A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:105:0x026e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0271 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0280  */
    /* JADX WARN: Code duplicated, block: B:110:0x0282  */
    /* JADX WARN: Code duplicated, block: B:113:0x028c  */
    /* JADX WARN: Code duplicated, block: B:114:0x028f A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a3 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b7 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:126:0x02cb A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:129:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:130:0x02db A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02ee A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02f6 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0300 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:140:0x030a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0314 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:144:0x031e A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0328 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0332 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:150:0x033c A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0346  */
    /* JADX WARN: Code duplicated, block: B:153:0x0348  */
    /* JADX WARN: Code duplicated, block: B:162:0x038d  */
    /* JADX WARN: Code duplicated, block: B:163:0x039a  */
    /* JADX WARN: Code duplicated, block: B:164:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:167:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:169:0x03bd A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:172:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d2 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ea A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:180:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:181:0x03fa A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0407  */
    /* JADX WARN: Code duplicated, block: B:185:0x040a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0417  */
    /* JADX WARN: Code duplicated, block: B:189:0x041a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0427  */
    /* JADX WARN: Code duplicated, block: B:193:0x042a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0437  */
    /* JADX WARN: Code duplicated, block: B:197:0x043a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0447  */
    /* JADX WARN: Code duplicated, block: B:201:0x044a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0457  */
    /* JADX WARN: Code duplicated, block: B:205:0x045a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:209:0x0467  */
    /* JADX WARN: Code duplicated, block: B:210:0x046a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0470 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0480 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0200  */
    /* JADX WARN: Code duplicated, block: B:85:0x0205 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0217  */
    /* JADX WARN: Code duplicated, block: B:90:0x021c A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0232  */
    /* JADX WARN: Code duplicated, block: B:94:0x0235 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0246  */
    /* JADX WARN: Code duplicated, block: B:98:0x0249 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00e1, B:16:0x00e9, B:21:0x00fb, B:23:0x0101, B:19:0x00f4, B:25:0x0113, B:26:0x0124, B:28:0x012a, B:31:0x0132, B:33:0x0138, B:50:0x0186, B:52:0x018c, B:54:0x0192, B:56:0x0198, B:58:0x019e, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:66:0x01b6, B:68:0x01be, B:70:0x01c6, B:72:0x01d0, B:81:0x01fa, B:86:0x020a, B:91:0x0221, B:95:0x0239, B:99:0x024d, B:103:0x0261, B:107:0x0275, B:111:0x0283, B:115:0x0293, B:119:0x02a7, B:123:0x02bb, B:127:0x02cf, B:131:0x02df, B:132:0x02e8, B:134:0x02ee, B:136:0x02f6, B:138:0x0300, B:140:0x030a, B:142:0x0314, B:144:0x031e, B:146:0x0328, B:148:0x0332, B:150:0x033c, B:165:0x03b2, B:170:0x03c2, B:174:0x03d6, B:178:0x03ee, B:182:0x03fe, B:186:0x040e, B:190:0x041e, B:194:0x042e, B:198:0x043e, B:202:0x044e, B:206:0x045e, B:207:0x0461, B:212:0x0470, B:214:0x0489, B:213:0x0480, B:210:0x046a, B:205:0x045a, B:201:0x044a, B:197:0x043a, B:193:0x042a, B:189:0x041a, B:185:0x040a, B:181:0x03fa, B:177:0x03ea, B:173:0x03d2, B:169:0x03bd, B:130:0x02db, B:126:0x02cb, B:122:0x02b7, B:118:0x02a3, B:114:0x028f, B:106:0x0271, B:102:0x025d, B:98:0x0249, B:94:0x0235, B:90:0x021c, B:85:0x0205, B:37:0x0147, B:41:0x0154, B:45:0x016f, B:49:0x0183, B:44:0x016b, B:40:0x0150, B:12:0x002b, B:8:0x001d), top: B:226:0x000d }] */
    public static final List getAllNDREItems$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, NDREItemDao_Impl nDREItemDao_Impl, q9.b bVar) throws Throwable {
        q9.d dVar;
        NDREItemEntity nDREItemEntity;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ItineraryItemEntity itineraryItemEntity;
        int i7;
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
        ItineraryFacilityItemEntity itineraryFacilityItemEntity;
        String strR1;
        Map map;
        Set<ItineraryGuestWrapper> linkedHashSet;
        String strR2;
        String strR3;
        String strR4;
        String strR5;
        String strR6;
        String strR7;
        String strR8;
        String strR9;
        String strR10;
        String strR11;
        String strR12;
        String strR13;
        String strR14;
        String strR15;
        String strR16;
        String strR17;
        boolean z;
        String strR18;
        String strR19;
        String strR20;
        String strR21;
        String strR22;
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
            int iD2 = m9.o.d(dVarD0, "confirmation_number");
            int iD3 = m9.o.d(dVarD0, "credit_card_guaranteed");
            int iD4 = m9.o.d(dVarD0, "id");
            int iD5 = m9.o.d(dVarD0, "user_swid");
            int iD6 = m9.o.d(dVarD0, "entity_status");
            int iD7 = m9.o.d(dVarD0, "last_update");
            int iD8 = m9.o.d(dVarD0, "owner_id");
            int iD9 = m9.o.d(dVarD0, "type");
            int iD10 = m9.o.d(dVarD0, "manageable");
            int iD11 = m9.o.d(dVarD0, "start_date_time");
            int iD12 = m9.o.d(dVarD0, "end_date_time");
            int iD13 = m9.o.d(dVarD0, "party_mix");
            int iD14 = m9.o.d(dVarD0, "asset");
            int iD15 = m9.o.d(dVarD0, "links");
            int iD16 = m9.o.d(dVarD0, "facility_itinerary_id");
            int iD17 = m9.o.d(dVarD0, "facility_id");
            int iD18 = m9.o.d(dVarD0, "facility_name");
            int iD19 = m9.o.d(dVarD0, "facility_avatar_url");
            int iD20 = m9.o.d(dVarD0, "land");
            int iD21 = m9.o.d(dVarD0, "location");
            int iD22 = m9.o.d(dVarD0, "resort_area");
            int iD23 = m9.o.d(dVarD0, "resort_check_in_time");
            int iD24 = m9.o.d(dVarD0, "resort_check_out_time");
            int iD25 = m9.o.d(dVarD0, "dine_event");
            Map aVar = new androidx.collection.a();
            while (true) {
                if (!dVarD0.B0()) {
                    break;
                }
                iD13 = iD13;
                String strR23 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                if (strR23 != null && !aVar.containsKey(strR23)) {
                    aVar.put(strR23, new LinkedHashSet());
                    iD12 = iD12;
                }
                dVar.close();
                throw th;
            }
            int i24 = iD12;
            int i25 = iD13;
            dVarD0.reset();
            nDREItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3)) {
                    nDREItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    nDREItemEntity = new NDREItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    nDREItemEntity.setConfirmationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    nDREItemEntity.setCreditCardGuaranteed(((int) dVarD0.getLong(iD3)) != 0);
                }
                try {
                    if (dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                        i2 = i24;
                        if (dVarD0.isNull(i2)) {
                            i = i25;
                            if (dVarD0.isNull(i)) {
                                i3 = iD3;
                                i4 = iD14;
                                if (dVarD0.isNull(i4)) {
                                    i5 = iD2;
                                    i6 = iD15;
                                    if (dVarD0.isNull(i6)) {
                                        itineraryItemEntity = null;
                                    }
                                    i7 = iD16;
                                    if (dVarD0.isNull(i7)) {
                                        i10 = iD17;
                                        if (dVarD0.isNull(i10)) {
                                            i8 = iD6;
                                            i11 = iD18;
                                            if (dVarD0.isNull(i11)) {
                                                i9 = i2;
                                                i12 = iD19;
                                                if (dVarD0.isNull(i12)) {
                                                    i13 = i;
                                                    i16 = iD20;
                                                    if (dVarD0.isNull(i16)) {
                                                        i14 = i4;
                                                        i17 = iD21;
                                                        if (dVarD0.isNull(i17)) {
                                                            i15 = iD7;
                                                            i18 = iD22;
                                                            if (dVarD0.isNull(i18)) {
                                                                i19 = iD8;
                                                                i20 = iD23;
                                                                if (dVarD0.isNull(i20)) {
                                                                    iD9 = iD9;
                                                                    i21 = iD24;
                                                                    if (dVarD0.isNull(i21)) {
                                                                        iD10 = iD10;
                                                                        i22 = iD25;
                                                                        if (dVarD0.isNull(i22)) {
                                                                            i23 = i10;
                                                                            itineraryFacilityItemEntity = null;
                                                                        } else {
                                                                            if (dVarD0.isNull(i7)) {
                                                                                strR2 = null;
                                                                            } else {
                                                                                strR2 = dVarD0.R1(i7);
                                                                            }
                                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                                            if (dVarD0.isNull(i10)) {
                                                                                strR3 = null;
                                                                            } else {
                                                                                strR3 = dVarD0.R1(i10);
                                                                            }
                                                                            i23 = i10;
                                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                                            if (dVarD0.isNull(i11)) {
                                                                                strR4 = null;
                                                                            } else {
                                                                                strR4 = dVarD0.R1(i11);
                                                                            }
                                                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                                                            if (dVarD0.isNull(i12)) {
                                                                                strR5 = null;
                                                                            } else {
                                                                                strR5 = dVarD0.R1(i12);
                                                                            }
                                                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                                            if (dVarD0.isNull(i16)) {
                                                                                strR6 = null;
                                                                            } else {
                                                                                strR6 = dVarD0.R1(i16);
                                                                            }
                                                                            itineraryFacilityItemEntity.setLand(strR6);
                                                                            if (dVarD0.isNull(i17)) {
                                                                                strR7 = null;
                                                                            } else {
                                                                                strR7 = dVarD0.R1(i17);
                                                                            }
                                                                            itineraryFacilityItemEntity.setLocation(strR7);
                                                                            if (dVarD0.isNull(i18)) {
                                                                                strR8 = null;
                                                                            } else {
                                                                                strR8 = dVarD0.R1(i18);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                                                            if (dVarD0.isNull(i20)) {
                                                                                strR9 = null;
                                                                            } else {
                                                                                strR9 = dVarD0.R1(i20);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                            if (dVarD0.isNull(i21)) {
                                                                                strR10 = null;
                                                                            } else {
                                                                                strR10 = dVarD0.R1(i21);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                            if (dVarD0.isNull(i22)) {
                                                                                strR11 = null;
                                                                            } else {
                                                                                strR11 = dVarD0.R1(i22);
                                                                            }
                                                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (dVarD0.isNull(iD4)) {
                                                                strR1 = null;
                                                            } else {
                                                                strR1 = dVarD0.R1(iD4);
                                                            }
                                                            if (strR1 != null) {
                                                                map = aVar;
                                                                Object value = MapsKt.getValue(map, strR1);
                                                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                                                linkedHashSet = (Set) value;
                                                            } else {
                                                                map = aVar;
                                                                linkedHashSet = new LinkedHashSet<>();
                                                            }
                                                            NDREItemWrapper nDREItemWrapper = new NDREItemWrapper();
                                                            dVar = dVarD0;
                                                            nDREItemWrapper.setNdreItem(nDREItemEntity);
                                                            nDREItemWrapper.setItineraryItem(itineraryItemEntity);
                                                            nDREItemWrapper.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                            nDREItemWrapper.setGuests(linkedHashSet);
                                                            ArrayList arrayList2 = arrayList;
                                                            arrayList2.add(nDREItemWrapper);
                                                            iD6 = i8;
                                                            arrayList = arrayList2;
                                                            iD15 = i6;
                                                            i24 = i9;
                                                            iD16 = i7;
                                                            iD = iD;
                                                            dVarD0 = dVar;
                                                            iD5 = iD5;
                                                            iD24 = i21;
                                                            iD9 = iD9;
                                                            iD21 = i17;
                                                            iD3 = i3;
                                                            i25 = i13;
                                                            iD17 = i23;
                                                            iD23 = i20;
                                                            iD8 = i19;
                                                            iD20 = i16;
                                                            iD2 = i5;
                                                            iD14 = i14;
                                                            iD18 = i11;
                                                            iD25 = i22;
                                                            iD10 = iD10;
                                                            iD22 = i18;
                                                            iD7 = i15;
                                                            iD19 = i12;
                                                            aVar = map;
                                                        }
                                                        iD10 = iD10;
                                                        i22 = iD25;
                                                        if (dVarD0.isNull(i7)) {
                                                            strR2 = null;
                                                        } else {
                                                            strR2 = dVarD0.R1(i7);
                                                        }
                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                        if (dVarD0.isNull(i10)) {
                                                            strR3 = null;
                                                        } else {
                                                            strR3 = dVarD0.R1(i10);
                                                        }
                                                        i23 = i10;
                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                        if (dVarD0.isNull(i11)) {
                                                            strR4 = null;
                                                        } else {
                                                            strR4 = dVarD0.R1(i11);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                                        if (dVarD0.isNull(i12)) {
                                                            strR5 = null;
                                                        } else {
                                                            strR5 = dVarD0.R1(i12);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                        if (dVarD0.isNull(i16)) {
                                                            strR6 = null;
                                                        } else {
                                                            strR6 = dVarD0.R1(i16);
                                                        }
                                                        itineraryFacilityItemEntity.setLand(strR6);
                                                        if (dVarD0.isNull(i17)) {
                                                            strR7 = null;
                                                        } else {
                                                            strR7 = dVarD0.R1(i17);
                                                        }
                                                        itineraryFacilityItemEntity.setLocation(strR7);
                                                        if (dVarD0.isNull(i18)) {
                                                            strR8 = null;
                                                        } else {
                                                            strR8 = dVarD0.R1(i18);
                                                        }
                                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                                        if (dVarD0.isNull(i20)) {
                                                            strR9 = null;
                                                        } else {
                                                            strR9 = dVarD0.R1(i20);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                        if (dVarD0.isNull(i21)) {
                                                            strR10 = null;
                                                        } else {
                                                            strR10 = dVarD0.R1(i21);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                        if (dVarD0.isNull(i22)) {
                                                            strR11 = null;
                                                        } else {
                                                            strR11 = dVarD0.R1(i22);
                                                        }
                                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                                        if (dVarD0.isNull(iD4)) {
                                                            strR1 = null;
                                                        } else {
                                                            strR1 = dVarD0.R1(iD4);
                                                        }
                                                        if (strR1 != null) {
                                                            map = aVar;
                                                            Object value2 = MapsKt.getValue(map, strR1);
                                                            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                                            linkedHashSet = (Set) value2;
                                                        } else {
                                                            map = aVar;
                                                            linkedHashSet = new LinkedHashSet<>();
                                                        }
                                                        NDREItemWrapper nDREItemWrapper2 = new NDREItemWrapper();
                                                        dVar = dVarD0;
                                                        nDREItemWrapper2.setNdreItem(nDREItemEntity);
                                                        nDREItemWrapper2.setItineraryItem(itineraryItemEntity);
                                                        nDREItemWrapper2.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                        nDREItemWrapper2.setGuests(linkedHashSet);
                                                        ArrayList arrayList3 = arrayList;
                                                        arrayList3.add(nDREItemWrapper2);
                                                        iD6 = i8;
                                                        arrayList = arrayList3;
                                                        iD15 = i6;
                                                        i24 = i9;
                                                        iD16 = i7;
                                                        iD = iD;
                                                        dVarD0 = dVar;
                                                        iD5 = iD5;
                                                        iD24 = i21;
                                                        iD9 = iD9;
                                                        iD21 = i17;
                                                        iD3 = i3;
                                                        i25 = i13;
                                                        iD17 = i23;
                                                        iD23 = i20;
                                                        iD8 = i19;
                                                        iD20 = i16;
                                                        iD2 = i5;
                                                        iD14 = i14;
                                                        iD18 = i11;
                                                        iD25 = i22;
                                                        iD10 = iD10;
                                                        iD22 = i18;
                                                        iD7 = i15;
                                                        iD19 = i12;
                                                        aVar = map;
                                                    }
                                                    i21 = iD24;
                                                    i22 = iD25;
                                                    if (dVarD0.isNull(i7)) {
                                                        strR2 = null;
                                                    } else {
                                                        strR2 = dVarD0.R1(i7);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(i10)) {
                                                        strR3 = null;
                                                    } else {
                                                        strR3 = dVarD0.R1(i10);
                                                    }
                                                    i23 = i10;
                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                    if (dVarD0.isNull(i11)) {
                                                        strR4 = null;
                                                    } else {
                                                        strR4 = dVarD0.R1(i11);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                                    if (dVarD0.isNull(i12)) {
                                                        strR5 = null;
                                                    } else {
                                                        strR5 = dVarD0.R1(i12);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                    if (dVarD0.isNull(i16)) {
                                                        strR6 = null;
                                                    } else {
                                                        strR6 = dVarD0.R1(i16);
                                                    }
                                                    itineraryFacilityItemEntity.setLand(strR6);
                                                    if (dVarD0.isNull(i17)) {
                                                        strR7 = null;
                                                    } else {
                                                        strR7 = dVarD0.R1(i17);
                                                    }
                                                    itineraryFacilityItemEntity.setLocation(strR7);
                                                    if (dVarD0.isNull(i18)) {
                                                        strR8 = null;
                                                    } else {
                                                        strR8 = dVarD0.R1(i18);
                                                    }
                                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                                    if (dVarD0.isNull(i20)) {
                                                        strR9 = null;
                                                    } else {
                                                        strR9 = dVarD0.R1(i20);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                    if (dVarD0.isNull(i21)) {
                                                        strR10 = null;
                                                    } else {
                                                        strR10 = dVarD0.R1(i21);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                    if (dVarD0.isNull(i22)) {
                                                        strR11 = null;
                                                    } else {
                                                        strR11 = dVarD0.R1(i22);
                                                    }
                                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                                    if (dVarD0.isNull(iD4)) {
                                                        strR1 = null;
                                                    } else {
                                                        strR1 = dVarD0.R1(iD4);
                                                    }
                                                    if (strR1 != null) {
                                                        map = aVar;
                                                        Object value3 = MapsKt.getValue(map, strR1);
                                                        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                                        linkedHashSet = (Set) value3;
                                                    } else {
                                                        map = aVar;
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NDREItemWrapper nDREItemWrapper3 = new NDREItemWrapper();
                                                    dVar = dVarD0;
                                                    nDREItemWrapper3.setNdreItem(nDREItemEntity);
                                                    nDREItemWrapper3.setItineraryItem(itineraryItemEntity);
                                                    nDREItemWrapper3.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nDREItemWrapper3.setGuests(linkedHashSet);
                                                    ArrayList arrayList4 = arrayList;
                                                    arrayList4.add(nDREItemWrapper3);
                                                    iD6 = i8;
                                                    arrayList = arrayList4;
                                                    iD15 = i6;
                                                    i24 = i9;
                                                    iD16 = i7;
                                                    iD = iD;
                                                    dVarD0 = dVar;
                                                    iD5 = iD5;
                                                    iD24 = i21;
                                                    iD9 = iD9;
                                                    iD21 = i17;
                                                    iD3 = i3;
                                                    i25 = i13;
                                                    iD17 = i23;
                                                    iD23 = i20;
                                                    iD8 = i19;
                                                    iD20 = i16;
                                                    iD2 = i5;
                                                    iD14 = i14;
                                                    iD18 = i11;
                                                    iD25 = i22;
                                                    iD10 = iD10;
                                                    iD22 = i18;
                                                    iD7 = i15;
                                                    iD19 = i12;
                                                    aVar = map;
                                                }
                                                i19 = iD8;
                                                i20 = iD23;
                                                i21 = iD24;
                                                i22 = iD25;
                                                if (dVarD0.isNull(i7)) {
                                                    strR2 = null;
                                                } else {
                                                    strR2 = dVarD0.R1(i7);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                                if (dVarD0.isNull(i10)) {
                                                    strR3 = null;
                                                } else {
                                                    strR3 = dVarD0.R1(i10);
                                                }
                                                i23 = i10;
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                if (dVarD0.isNull(i11)) {
                                                    strR4 = null;
                                                } else {
                                                    strR4 = dVarD0.R1(i11);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                                if (dVarD0.isNull(i12)) {
                                                    strR5 = null;
                                                } else {
                                                    strR5 = dVarD0.R1(i12);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                if (dVarD0.isNull(i16)) {
                                                    strR6 = null;
                                                } else {
                                                    strR6 = dVarD0.R1(i16);
                                                }
                                                itineraryFacilityItemEntity.setLand(strR6);
                                                if (dVarD0.isNull(i17)) {
                                                    strR7 = null;
                                                } else {
                                                    strR7 = dVarD0.R1(i17);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                if (dVarD0.isNull(i18)) {
                                                    strR8 = null;
                                                } else {
                                                    strR8 = dVarD0.R1(i18);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                if (dVarD0.isNull(i20)) {
                                                    strR9 = null;
                                                } else {
                                                    strR9 = dVarD0.R1(i20);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                if (dVarD0.isNull(i21)) {
                                                    strR10 = null;
                                                } else {
                                                    strR10 = dVarD0.R1(i21);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                if (dVarD0.isNull(i22)) {
                                                    strR11 = null;
                                                } else {
                                                    strR11 = dVarD0.R1(i22);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                if (dVarD0.isNull(iD4)) {
                                                    strR1 = null;
                                                } else {
                                                    strR1 = dVarD0.R1(iD4);
                                                }
                                                if (strR1 != null) {
                                                    map = aVar;
                                                    Object value4 = MapsKt.getValue(map, strR1);
                                                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                                    linkedHashSet = (Set) value4;
                                                } else {
                                                    map = aVar;
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NDREItemWrapper nDREItemWrapper4 = new NDREItemWrapper();
                                                dVar = dVarD0;
                                                nDREItemWrapper4.setNdreItem(nDREItemEntity);
                                                nDREItemWrapper4.setItineraryItem(itineraryItemEntity);
                                                nDREItemWrapper4.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nDREItemWrapper4.setGuests(linkedHashSet);
                                                ArrayList arrayList5 = arrayList;
                                                arrayList5.add(nDREItemWrapper4);
                                                iD6 = i8;
                                                arrayList = arrayList5;
                                                iD15 = i6;
                                                i24 = i9;
                                                iD16 = i7;
                                                iD = iD;
                                                dVarD0 = dVar;
                                                iD5 = iD5;
                                                iD24 = i21;
                                                iD9 = iD9;
                                                iD21 = i17;
                                                iD3 = i3;
                                                i25 = i13;
                                                iD17 = i23;
                                                iD23 = i20;
                                                iD8 = i19;
                                                iD20 = i16;
                                                iD2 = i5;
                                                iD14 = i14;
                                                iD18 = i11;
                                                iD25 = i22;
                                                iD10 = iD10;
                                                iD22 = i18;
                                                iD7 = i15;
                                                iD19 = i12;
                                                aVar = map;
                                            } else {
                                                i9 = i2;
                                                i13 = i;
                                                i14 = i4;
                                                i12 = iD19;
                                                i16 = iD20;
                                                i17 = iD21;
                                            }
                                            i15 = iD7;
                                            i19 = iD8;
                                            iD9 = iD9;
                                            i18 = iD22;
                                            i20 = iD23;
                                            i21 = iD24;
                                            iD10 = iD10;
                                            i22 = iD25;
                                            if (dVarD0.isNull(i7)) {
                                                strR2 = null;
                                            } else {
                                                strR2 = dVarD0.R1(i7);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(i10)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(i10);
                                            }
                                            i23 = i10;
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                            if (dVarD0.isNull(i11)) {
                                                strR4 = null;
                                            } else {
                                                strR4 = dVarD0.R1(i11);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                            if (dVarD0.isNull(i12)) {
                                                strR5 = null;
                                            } else {
                                                strR5 = dVarD0.R1(i12);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                            if (dVarD0.isNull(i16)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i16);
                                            }
                                            itineraryFacilityItemEntity.setLand(strR6);
                                            if (dVarD0.isNull(i17)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i17);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strR7);
                                            if (dVarD0.isNull(i18)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i18);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                            if (dVarD0.isNull(i20)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i20);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                            if (dVarD0.isNull(i21)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i21);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                            if (dVarD0.isNull(i22)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i22);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                            if (dVarD0.isNull(iD4)) {
                                                strR1 = null;
                                            } else {
                                                strR1 = dVarD0.R1(iD4);
                                            }
                                            if (strR1 != null) {
                                                map = aVar;
                                                Object value5 = MapsKt.getValue(map, strR1);
                                                Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                                linkedHashSet = (Set) value5;
                                            } else {
                                                map = aVar;
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NDREItemWrapper nDREItemWrapper5 = new NDREItemWrapper();
                                            dVar = dVarD0;
                                            nDREItemWrapper5.setNdreItem(nDREItemEntity);
                                            nDREItemWrapper5.setItineraryItem(itineraryItemEntity);
                                            nDREItemWrapper5.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nDREItemWrapper5.setGuests(linkedHashSet);
                                            ArrayList arrayList6 = arrayList;
                                            arrayList6.add(nDREItemWrapper5);
                                            iD6 = i8;
                                            arrayList = arrayList6;
                                            iD15 = i6;
                                            i24 = i9;
                                            iD16 = i7;
                                            iD = iD;
                                            dVarD0 = dVar;
                                            iD5 = iD5;
                                            iD24 = i21;
                                            iD9 = iD9;
                                            iD21 = i17;
                                            iD3 = i3;
                                            i25 = i13;
                                            iD17 = i23;
                                            iD23 = i20;
                                            iD8 = i19;
                                            iD20 = i16;
                                            iD2 = i5;
                                            iD14 = i14;
                                            iD18 = i11;
                                            iD25 = i22;
                                            iD10 = iD10;
                                            iD22 = i18;
                                            iD7 = i15;
                                            iD19 = i12;
                                            aVar = map;
                                        } else {
                                            i8 = iD6;
                                            i9 = i2;
                                            i13 = i;
                                            i11 = iD18;
                                            i12 = iD19;
                                            i16 = iD20;
                                        }
                                        i14 = i4;
                                        i15 = iD7;
                                        i19 = iD8;
                                        i17 = iD21;
                                        i18 = iD22;
                                        i20 = iD23;
                                        i21 = iD24;
                                        i22 = iD25;
                                        if (dVarD0.isNull(i7)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(i7);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i10)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i10);
                                        }
                                        i23 = i10;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                        if (dVarD0.isNull(i11)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(i11);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                        if (dVarD0.isNull(i12)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(i12);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                        if (dVarD0.isNull(i16)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i16);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i17)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i17);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i18)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i18);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i20)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i20);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i21)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i21);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i22)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i22);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        if (dVarD0.isNull(iD4)) {
                                            strR1 = null;
                                        } else {
                                            strR1 = dVarD0.R1(iD4);
                                        }
                                        if (strR1 != null) {
                                            map = aVar;
                                            Object value6 = MapsKt.getValue(map, strR1);
                                            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                                            linkedHashSet = (Set) value6;
                                        } else {
                                            map = aVar;
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NDREItemWrapper nDREItemWrapper6 = new NDREItemWrapper();
                                        dVar = dVarD0;
                                        nDREItemWrapper6.setNdreItem(nDREItemEntity);
                                        nDREItemWrapper6.setItineraryItem(itineraryItemEntity);
                                        nDREItemWrapper6.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nDREItemWrapper6.setGuests(linkedHashSet);
                                        ArrayList arrayList7 = arrayList;
                                        arrayList7.add(nDREItemWrapper6);
                                        iD6 = i8;
                                        arrayList = arrayList7;
                                        iD15 = i6;
                                        i24 = i9;
                                        iD16 = i7;
                                        iD = iD;
                                        dVarD0 = dVar;
                                        iD5 = iD5;
                                        iD24 = i21;
                                        iD9 = iD9;
                                        iD21 = i17;
                                        iD3 = i3;
                                        i25 = i13;
                                        iD17 = i23;
                                        iD23 = i20;
                                        iD8 = i19;
                                        iD20 = i16;
                                        iD2 = i5;
                                        iD14 = i14;
                                        iD18 = i11;
                                        iD25 = i22;
                                        iD10 = iD10;
                                        iD22 = i18;
                                        iD7 = i15;
                                        iD19 = i12;
                                        aVar = map;
                                    } else {
                                        i8 = iD6;
                                        i9 = i2;
                                        i10 = iD17;
                                        i11 = iD18;
                                        i12 = iD19;
                                    }
                                    i13 = i;
                                    i14 = i4;
                                    i15 = iD7;
                                    i16 = iD20;
                                    i17 = iD21;
                                    i18 = iD22;
                                    i19 = iD8;
                                    i20 = iD23;
                                    i21 = iD24;
                                    i22 = iD25;
                                    if (dVarD0.isNull(i7)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(i7);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i10)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i10);
                                    }
                                    i23 = i10;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                    if (dVarD0.isNull(i11)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(i11);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                    if (dVarD0.isNull(i12)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(i12);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                    if (dVarD0.isNull(i16)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i16);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i17)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i17);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i18)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i18);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i20)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i20);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i21)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i21);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i22)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i22);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    if (dVarD0.isNull(iD4)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(iD4);
                                    }
                                    if (strR1 != null) {
                                        map = aVar;
                                        Object value7 = MapsKt.getValue(map, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                                        linkedHashSet = (Set) value7;
                                    } else {
                                        map = aVar;
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NDREItemWrapper nDREItemWrapper7 = new NDREItemWrapper();
                                    dVar = dVarD0;
                                    nDREItemWrapper7.setNdreItem(nDREItemEntity);
                                    nDREItemWrapper7.setItineraryItem(itineraryItemEntity);
                                    nDREItemWrapper7.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nDREItemWrapper7.setGuests(linkedHashSet);
                                    ArrayList arrayList8 = arrayList;
                                    arrayList8.add(nDREItemWrapper7);
                                    iD6 = i8;
                                    arrayList = arrayList8;
                                    iD15 = i6;
                                    i24 = i9;
                                    iD16 = i7;
                                    iD = iD;
                                    dVarD0 = dVar;
                                    iD5 = iD5;
                                    iD24 = i21;
                                    iD9 = iD9;
                                    iD21 = i17;
                                    iD3 = i3;
                                    i25 = i13;
                                    iD17 = i23;
                                    iD23 = i20;
                                    iD8 = i19;
                                    iD20 = i16;
                                    iD2 = i5;
                                    iD14 = i14;
                                    iD18 = i11;
                                    iD25 = i22;
                                    iD10 = iD10;
                                    iD22 = i18;
                                    iD7 = i15;
                                    iD19 = i12;
                                    aVar = map;
                                }
                                if (dVarD0.isNull(iD4)) {
                                    strR12 = null;
                                } else {
                                    strR12 = dVarD0.R1(iD4);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper9 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper9, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(iD5)) {
                                    strR13 = null;
                                } else {
                                    strR13 = dVarD0.R1(iD5);
                                }
                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper9, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                if (dVarD0.isNull(iD6)) {
                                    strR14 = null;
                                } else {
                                    strR14 = dVarD0.R1(iD6);
                                }
                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                if (dVarD0.isNull(iD7)) {
                                    strR15 = null;
                                } else {
                                    strR15 = dVarD0.R1(iD7);
                                }
                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                if (dVarD0.isNull(iD8)) {
                                    strR16 = null;
                                } else {
                                    strR16 = dVarD0.R1(iD8);
                                }
                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                if (dVarD0.isNull(iD9)) {
                                    strR17 = null;
                                } else {
                                    strR17 = dVarD0.R1(iD9);
                                }
                                itineraryItemEntity.setType(strR17);
                                if (((int) dVarD0.getLong(iD10)) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                itineraryItemEntity.setManageable(z);
                                if (dVarD0.isNull(iD11)) {
                                    strR18 = null;
                                } else {
                                    strR18 = dVarD0.R1(iD11);
                                }
                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                if (dVarD0.isNull(i2)) {
                                    strR19 = null;
                                } else {
                                    strR19 = dVarD0.R1(i2);
                                }
                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                if (dVarD0.isNull(i)) {
                                    strR20 = null;
                                } else {
                                    strR20 = dVarD0.R1(i);
                                }
                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                if (dVarD0.isNull(i4)) {
                                    strR21 = null;
                                } else {
                                    strR21 = dVarD0.R1(i4);
                                }
                                itineraryItemEntity.setAsset(strR21);
                                if (dVarD0.isNull(i6)) {
                                    strR22 = null;
                                } else {
                                    strR22 = dVarD0.R1(i6);
                                }
                                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                                i7 = iD16;
                                if (dVarD0.isNull(i7)) {
                                    i10 = iD17;
                                    if (dVarD0.isNull(i10)) {
                                        i8 = iD6;
                                        i11 = iD18;
                                        if (dVarD0.isNull(i11)) {
                                            i9 = i2;
                                            i12 = iD19;
                                            if (dVarD0.isNull(i12)) {
                                                i13 = i;
                                                i16 = iD20;
                                                if (dVarD0.isNull(i16)) {
                                                    i14 = i4;
                                                    i17 = iD21;
                                                    if (dVarD0.isNull(i17)) {
                                                        i15 = iD7;
                                                        i18 = iD22;
                                                        if (dVarD0.isNull(i18)) {
                                                            i19 = iD8;
                                                            i20 = iD23;
                                                            if (dVarD0.isNull(i20)) {
                                                                iD9 = iD9;
                                                                i21 = iD24;
                                                                if (dVarD0.isNull(i21)) {
                                                                    iD10 = iD10;
                                                                    i22 = iD25;
                                                                    if (dVarD0.isNull(i22)) {
                                                                        if (dVarD0.isNull(i7)) {
                                                                            strR2 = null;
                                                                        } else {
                                                                            strR2 = dVarD0.R1(i7);
                                                                        }
                                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper10 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper10, "stringToSecurityStringWrapper(...)");
                                                                        if (dVarD0.isNull(i10)) {
                                                                            strR3 = null;
                                                                        } else {
                                                                            strR3 = dVarD0.R1(i10);
                                                                        }
                                                                        i23 = i10;
                                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper10, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                                        if (dVarD0.isNull(i11)) {
                                                                            strR4 = null;
                                                                        } else {
                                                                            strR4 = dVarD0.R1(i11);
                                                                        }
                                                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                                                        if (dVarD0.isNull(i12)) {
                                                                            strR5 = null;
                                                                        } else {
                                                                            strR5 = dVarD0.R1(i12);
                                                                        }
                                                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                                        if (dVarD0.isNull(i16)) {
                                                                            strR6 = null;
                                                                        } else {
                                                                            strR6 = dVarD0.R1(i16);
                                                                        }
                                                                        itineraryFacilityItemEntity.setLand(strR6);
                                                                        if (dVarD0.isNull(i17)) {
                                                                            strR7 = null;
                                                                        } else {
                                                                            strR7 = dVarD0.R1(i17);
                                                                        }
                                                                        itineraryFacilityItemEntity.setLocation(strR7);
                                                                        if (dVarD0.isNull(i18)) {
                                                                            strR8 = null;
                                                                        } else {
                                                                            strR8 = dVarD0.R1(i18);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                                                        if (dVarD0.isNull(i20)) {
                                                                            strR9 = null;
                                                                        } else {
                                                                            strR9 = dVarD0.R1(i20);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                        if (dVarD0.isNull(i21)) {
                                                                            strR10 = null;
                                                                        } else {
                                                                            strR10 = dVarD0.R1(i21);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                        if (dVarD0.isNull(i22)) {
                                                                            strR11 = null;
                                                                        } else {
                                                                            strR11 = dVarD0.R1(i22);
                                                                        }
                                                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                    } else {
                                                                        i23 = i10;
                                                                        itineraryFacilityItemEntity = null;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (dVarD0.isNull(iD4)) {
                                                            strR1 = null;
                                                        } else {
                                                            strR1 = dVarD0.R1(iD4);
                                                        }
                                                        if (strR1 != null) {
                                                            map = aVar;
                                                            Object value8 = MapsKt.getValue(map, strR1);
                                                            Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                                                            linkedHashSet = (Set) value8;
                                                        } else {
                                                            map = aVar;
                                                            linkedHashSet = new LinkedHashSet<>();
                                                        }
                                                        NDREItemWrapper nDREItemWrapper8 = new NDREItemWrapper();
                                                        dVar = dVarD0;
                                                        nDREItemWrapper8.setNdreItem(nDREItemEntity);
                                                        nDREItemWrapper8.setItineraryItem(itineraryItemEntity);
                                                        nDREItemWrapper8.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                        nDREItemWrapper8.setGuests(linkedHashSet);
                                                        ArrayList arrayList9 = arrayList;
                                                        arrayList9.add(nDREItemWrapper8);
                                                        iD6 = i8;
                                                        arrayList = arrayList9;
                                                        iD15 = i6;
                                                        i24 = i9;
                                                        iD16 = i7;
                                                        iD = iD;
                                                        dVarD0 = dVar;
                                                        iD5 = iD5;
                                                        iD24 = i21;
                                                        iD9 = iD9;
                                                        iD21 = i17;
                                                        iD3 = i3;
                                                        i25 = i13;
                                                        iD17 = i23;
                                                        iD23 = i20;
                                                        iD8 = i19;
                                                        iD20 = i16;
                                                        iD2 = i5;
                                                        iD14 = i14;
                                                        iD18 = i11;
                                                        iD25 = i22;
                                                        iD10 = iD10;
                                                        iD22 = i18;
                                                        iD7 = i15;
                                                        iD19 = i12;
                                                        aVar = map;
                                                    }
                                                    iD10 = iD10;
                                                    i22 = iD25;
                                                    if (dVarD0.isNull(i7)) {
                                                        strR2 = null;
                                                    } else {
                                                        strR2 = dVarD0.R1(i7);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper11 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper11, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(i10)) {
                                                        strR3 = null;
                                                    } else {
                                                        strR3 = dVarD0.R1(i10);
                                                    }
                                                    i23 = i10;
                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper11, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                    if (dVarD0.isNull(i11)) {
                                                        strR4 = null;
                                                    } else {
                                                        strR4 = dVarD0.R1(i11);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                                    if (dVarD0.isNull(i12)) {
                                                        strR5 = null;
                                                    } else {
                                                        strR5 = dVarD0.R1(i12);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                    if (dVarD0.isNull(i16)) {
                                                        strR6 = null;
                                                    } else {
                                                        strR6 = dVarD0.R1(i16);
                                                    }
                                                    itineraryFacilityItemEntity.setLand(strR6);
                                                    if (dVarD0.isNull(i17)) {
                                                        strR7 = null;
                                                    } else {
                                                        strR7 = dVarD0.R1(i17);
                                                    }
                                                    itineraryFacilityItemEntity.setLocation(strR7);
                                                    if (dVarD0.isNull(i18)) {
                                                        strR8 = null;
                                                    } else {
                                                        strR8 = dVarD0.R1(i18);
                                                    }
                                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                                    if (dVarD0.isNull(i20)) {
                                                        strR9 = null;
                                                    } else {
                                                        strR9 = dVarD0.R1(i20);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                    if (dVarD0.isNull(i21)) {
                                                        strR10 = null;
                                                    } else {
                                                        strR10 = dVarD0.R1(i21);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                    if (dVarD0.isNull(i22)) {
                                                        strR11 = null;
                                                    } else {
                                                        strR11 = dVarD0.R1(i22);
                                                    }
                                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                                    if (dVarD0.isNull(iD4)) {
                                                        strR1 = null;
                                                    } else {
                                                        strR1 = dVarD0.R1(iD4);
                                                    }
                                                    if (strR1 != null) {
                                                        map = aVar;
                                                        Object value9 = MapsKt.getValue(map, strR1);
                                                        Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                                                        linkedHashSet = (Set) value9;
                                                    } else {
                                                        map = aVar;
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NDREItemWrapper nDREItemWrapper9 = new NDREItemWrapper();
                                                    dVar = dVarD0;
                                                    nDREItemWrapper9.setNdreItem(nDREItemEntity);
                                                    nDREItemWrapper9.setItineraryItem(itineraryItemEntity);
                                                    nDREItemWrapper9.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nDREItemWrapper9.setGuests(linkedHashSet);
                                                    ArrayList arrayList10 = arrayList;
                                                    arrayList10.add(nDREItemWrapper9);
                                                    iD6 = i8;
                                                    arrayList = arrayList10;
                                                    iD15 = i6;
                                                    i24 = i9;
                                                    iD16 = i7;
                                                    iD = iD;
                                                    dVarD0 = dVar;
                                                    iD5 = iD5;
                                                    iD24 = i21;
                                                    iD9 = iD9;
                                                    iD21 = i17;
                                                    iD3 = i3;
                                                    i25 = i13;
                                                    iD17 = i23;
                                                    iD23 = i20;
                                                    iD8 = i19;
                                                    iD20 = i16;
                                                    iD2 = i5;
                                                    iD14 = i14;
                                                    iD18 = i11;
                                                    iD25 = i22;
                                                    iD10 = iD10;
                                                    iD22 = i18;
                                                    iD7 = i15;
                                                    iD19 = i12;
                                                    aVar = map;
                                                }
                                                i21 = iD24;
                                                i22 = iD25;
                                                if (dVarD0.isNull(i7)) {
                                                    strR2 = null;
                                                } else {
                                                    strR2 = dVarD0.R1(i7);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper12 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper12, "stringToSecurityStringWrapper(...)");
                                                if (dVarD0.isNull(i10)) {
                                                    strR3 = null;
                                                } else {
                                                    strR3 = dVarD0.R1(i10);
                                                }
                                                i23 = i10;
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper12, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                if (dVarD0.isNull(i11)) {
                                                    strR4 = null;
                                                } else {
                                                    strR4 = dVarD0.R1(i11);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                                if (dVarD0.isNull(i12)) {
                                                    strR5 = null;
                                                } else {
                                                    strR5 = dVarD0.R1(i12);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                if (dVarD0.isNull(i16)) {
                                                    strR6 = null;
                                                } else {
                                                    strR6 = dVarD0.R1(i16);
                                                }
                                                itineraryFacilityItemEntity.setLand(strR6);
                                                if (dVarD0.isNull(i17)) {
                                                    strR7 = null;
                                                } else {
                                                    strR7 = dVarD0.R1(i17);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                if (dVarD0.isNull(i18)) {
                                                    strR8 = null;
                                                } else {
                                                    strR8 = dVarD0.R1(i18);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                if (dVarD0.isNull(i20)) {
                                                    strR9 = null;
                                                } else {
                                                    strR9 = dVarD0.R1(i20);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                if (dVarD0.isNull(i21)) {
                                                    strR10 = null;
                                                } else {
                                                    strR10 = dVarD0.R1(i21);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                if (dVarD0.isNull(i22)) {
                                                    strR11 = null;
                                                } else {
                                                    strR11 = dVarD0.R1(i22);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                if (dVarD0.isNull(iD4)) {
                                                    strR1 = null;
                                                } else {
                                                    strR1 = dVarD0.R1(iD4);
                                                }
                                                if (strR1 != null) {
                                                    map = aVar;
                                                    Object value10 = MapsKt.getValue(map, strR1);
                                                    Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                                                    linkedHashSet = (Set) value10;
                                                } else {
                                                    map = aVar;
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NDREItemWrapper nDREItemWrapper10 = new NDREItemWrapper();
                                                dVar = dVarD0;
                                                nDREItemWrapper10.setNdreItem(nDREItemEntity);
                                                nDREItemWrapper10.setItineraryItem(itineraryItemEntity);
                                                nDREItemWrapper10.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nDREItemWrapper10.setGuests(linkedHashSet);
                                                ArrayList arrayList11 = arrayList;
                                                arrayList11.add(nDREItemWrapper10);
                                                iD6 = i8;
                                                arrayList = arrayList11;
                                                iD15 = i6;
                                                i24 = i9;
                                                iD16 = i7;
                                                iD = iD;
                                                dVarD0 = dVar;
                                                iD5 = iD5;
                                                iD24 = i21;
                                                iD9 = iD9;
                                                iD21 = i17;
                                                iD3 = i3;
                                                i25 = i13;
                                                iD17 = i23;
                                                iD23 = i20;
                                                iD8 = i19;
                                                iD20 = i16;
                                                iD2 = i5;
                                                iD14 = i14;
                                                iD18 = i11;
                                                iD25 = i22;
                                                iD10 = iD10;
                                                iD22 = i18;
                                                iD7 = i15;
                                                iD19 = i12;
                                                aVar = map;
                                            }
                                            i19 = iD8;
                                            i20 = iD23;
                                            i21 = iD24;
                                            i22 = iD25;
                                            if (dVarD0.isNull(i7)) {
                                                strR2 = null;
                                            } else {
                                                strR2 = dVarD0.R1(i7);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper13 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper13, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(i10)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(i10);
                                            }
                                            i23 = i10;
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper13, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                            if (dVarD0.isNull(i11)) {
                                                strR4 = null;
                                            } else {
                                                strR4 = dVarD0.R1(i11);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                            if (dVarD0.isNull(i12)) {
                                                strR5 = null;
                                            } else {
                                                strR5 = dVarD0.R1(i12);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                            if (dVarD0.isNull(i16)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i16);
                                            }
                                            itineraryFacilityItemEntity.setLand(strR6);
                                            if (dVarD0.isNull(i17)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i17);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strR7);
                                            if (dVarD0.isNull(i18)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i18);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                            if (dVarD0.isNull(i20)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i20);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                            if (dVarD0.isNull(i21)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i21);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                            if (dVarD0.isNull(i22)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i22);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                            if (dVarD0.isNull(iD4)) {
                                                strR1 = null;
                                            } else {
                                                strR1 = dVarD0.R1(iD4);
                                            }
                                            if (strR1 != null) {
                                                map = aVar;
                                                Object value11 = MapsKt.getValue(map, strR1);
                                                Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                                                linkedHashSet = (Set) value11;
                                            } else {
                                                map = aVar;
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NDREItemWrapper nDREItemWrapper11 = new NDREItemWrapper();
                                            dVar = dVarD0;
                                            nDREItemWrapper11.setNdreItem(nDREItemEntity);
                                            nDREItemWrapper11.setItineraryItem(itineraryItemEntity);
                                            nDREItemWrapper11.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nDREItemWrapper11.setGuests(linkedHashSet);
                                            ArrayList arrayList12 = arrayList;
                                            arrayList12.add(nDREItemWrapper11);
                                            iD6 = i8;
                                            arrayList = arrayList12;
                                            iD15 = i6;
                                            i24 = i9;
                                            iD16 = i7;
                                            iD = iD;
                                            dVarD0 = dVar;
                                            iD5 = iD5;
                                            iD24 = i21;
                                            iD9 = iD9;
                                            iD21 = i17;
                                            iD3 = i3;
                                            i25 = i13;
                                            iD17 = i23;
                                            iD23 = i20;
                                            iD8 = i19;
                                            iD20 = i16;
                                            iD2 = i5;
                                            iD14 = i14;
                                            iD18 = i11;
                                            iD25 = i22;
                                            iD10 = iD10;
                                            iD22 = i18;
                                            iD7 = i15;
                                            iD19 = i12;
                                            aVar = map;
                                        } else {
                                            i9 = i2;
                                            i13 = i;
                                            i14 = i4;
                                            i12 = iD19;
                                            i16 = iD20;
                                            i17 = iD21;
                                        }
                                        i15 = iD7;
                                        i19 = iD8;
                                        iD9 = iD9;
                                        i18 = iD22;
                                        i20 = iD23;
                                        i21 = iD24;
                                        iD10 = iD10;
                                        i22 = iD25;
                                        if (dVarD0.isNull(i7)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(i7);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper14 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper14, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i10)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i10);
                                        }
                                        i23 = i10;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper14, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                        if (dVarD0.isNull(i11)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(i11);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                        if (dVarD0.isNull(i12)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(i12);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                        if (dVarD0.isNull(i16)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i16);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i17)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i17);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i18)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i18);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i20)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i20);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i21)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i21);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i22)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i22);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        if (dVarD0.isNull(iD4)) {
                                            strR1 = null;
                                        } else {
                                            strR1 = dVarD0.R1(iD4);
                                        }
                                        if (strR1 != null) {
                                            map = aVar;
                                            Object value12 = MapsKt.getValue(map, strR1);
                                            Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                                            linkedHashSet = (Set) value12;
                                        } else {
                                            map = aVar;
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NDREItemWrapper nDREItemWrapper12 = new NDREItemWrapper();
                                        dVar = dVarD0;
                                        nDREItemWrapper12.setNdreItem(nDREItemEntity);
                                        nDREItemWrapper12.setItineraryItem(itineraryItemEntity);
                                        nDREItemWrapper12.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nDREItemWrapper12.setGuests(linkedHashSet);
                                        ArrayList arrayList13 = arrayList;
                                        arrayList13.add(nDREItemWrapper12);
                                        iD6 = i8;
                                        arrayList = arrayList13;
                                        iD15 = i6;
                                        i24 = i9;
                                        iD16 = i7;
                                        iD = iD;
                                        dVarD0 = dVar;
                                        iD5 = iD5;
                                        iD24 = i21;
                                        iD9 = iD9;
                                        iD21 = i17;
                                        iD3 = i3;
                                        i25 = i13;
                                        iD17 = i23;
                                        iD23 = i20;
                                        iD8 = i19;
                                        iD20 = i16;
                                        iD2 = i5;
                                        iD14 = i14;
                                        iD18 = i11;
                                        iD25 = i22;
                                        iD10 = iD10;
                                        iD22 = i18;
                                        iD7 = i15;
                                        iD19 = i12;
                                        aVar = map;
                                    } else {
                                        i8 = iD6;
                                        i9 = i2;
                                        i13 = i;
                                        i11 = iD18;
                                        i12 = iD19;
                                        i16 = iD20;
                                    }
                                    i14 = i4;
                                    i15 = iD7;
                                    i19 = iD8;
                                    i17 = iD21;
                                    i18 = iD22;
                                    i20 = iD23;
                                    i21 = iD24;
                                    i22 = iD25;
                                    if (dVarD0.isNull(i7)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(i7);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper15 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper15, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i10)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i10);
                                    }
                                    i23 = i10;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper15, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                    if (dVarD0.isNull(i11)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(i11);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                    if (dVarD0.isNull(i12)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(i12);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                    if (dVarD0.isNull(i16)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i16);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i17)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i17);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i18)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i18);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i20)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i20);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i21)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i21);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i22)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i22);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    if (dVarD0.isNull(iD4)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(iD4);
                                    }
                                    if (strR1 != null) {
                                        map = aVar;
                                        Object value13 = MapsKt.getValue(map, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                                        linkedHashSet = (Set) value13;
                                    } else {
                                        map = aVar;
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NDREItemWrapper nDREItemWrapper13 = new NDREItemWrapper();
                                    dVar = dVarD0;
                                    nDREItemWrapper13.setNdreItem(nDREItemEntity);
                                    nDREItemWrapper13.setItineraryItem(itineraryItemEntity);
                                    nDREItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nDREItemWrapper13.setGuests(linkedHashSet);
                                    ArrayList arrayList14 = arrayList;
                                    arrayList14.add(nDREItemWrapper13);
                                    iD6 = i8;
                                    arrayList = arrayList14;
                                    iD15 = i6;
                                    i24 = i9;
                                    iD16 = i7;
                                    iD = iD;
                                    dVarD0 = dVar;
                                    iD5 = iD5;
                                    iD24 = i21;
                                    iD9 = iD9;
                                    iD21 = i17;
                                    iD3 = i3;
                                    i25 = i13;
                                    iD17 = i23;
                                    iD23 = i20;
                                    iD8 = i19;
                                    iD20 = i16;
                                    iD2 = i5;
                                    iD14 = i14;
                                    iD18 = i11;
                                    iD25 = i22;
                                    iD10 = iD10;
                                    iD22 = i18;
                                    iD7 = i15;
                                    iD19 = i12;
                                    aVar = map;
                                } else {
                                    i8 = iD6;
                                    i9 = i2;
                                    i10 = iD17;
                                    i11 = iD18;
                                    i12 = iD19;
                                }
                                i13 = i;
                                i14 = i4;
                                i15 = iD7;
                                i16 = iD20;
                                i17 = iD21;
                                i18 = iD22;
                                i19 = iD8;
                                i20 = iD23;
                                i21 = iD24;
                                i22 = iD25;
                                if (dVarD0.isNull(i7)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(i7);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper16 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper16, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i10)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(i10);
                                }
                                i23 = i10;
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper16, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                if (dVarD0.isNull(i11)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(i11);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                if (dVarD0.isNull(i12)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(i12);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                if (dVarD0.isNull(i16)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i16);
                                }
                                itineraryFacilityItemEntity.setLand(strR6);
                                if (dVarD0.isNull(i17)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i17);
                                }
                                itineraryFacilityItemEntity.setLocation(strR7);
                                if (dVarD0.isNull(i18)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i18);
                                }
                                itineraryFacilityItemEntity.setResortArea(strR8);
                                if (dVarD0.isNull(i20)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i20);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                if (dVarD0.isNull(i21)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i21);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                if (dVarD0.isNull(i22)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i22);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                if (dVarD0.isNull(iD4)) {
                                    strR1 = null;
                                } else {
                                    strR1 = dVarD0.R1(iD4);
                                }
                                if (strR1 != null) {
                                    map = aVar;
                                    Object value14 = MapsKt.getValue(map, strR1);
                                    Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                                    linkedHashSet = (Set) value14;
                                } else {
                                    map = aVar;
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                NDREItemWrapper nDREItemWrapper14 = new NDREItemWrapper();
                                dVar = dVarD0;
                                nDREItemWrapper14.setNdreItem(nDREItemEntity);
                                nDREItemWrapper14.setItineraryItem(itineraryItemEntity);
                                nDREItemWrapper14.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                nDREItemWrapper14.setGuests(linkedHashSet);
                                ArrayList arrayList15 = arrayList;
                                arrayList15.add(nDREItemWrapper14);
                                iD6 = i8;
                                arrayList = arrayList15;
                                iD15 = i6;
                                i24 = i9;
                                iD16 = i7;
                                iD = iD;
                                dVarD0 = dVar;
                                iD5 = iD5;
                                iD24 = i21;
                                iD9 = iD9;
                                iD21 = i17;
                                iD3 = i3;
                                i25 = i13;
                                iD17 = i23;
                                iD23 = i20;
                                iD8 = i19;
                                iD20 = i16;
                                iD2 = i5;
                                iD14 = i14;
                                iD18 = i11;
                                iD25 = i22;
                                iD10 = iD10;
                                iD22 = i18;
                                iD7 = i15;
                                iD19 = i12;
                                aVar = map;
                            }
                            i5 = iD2;
                            i6 = iD15;
                            if (dVarD0.isNull(iD4)) {
                                strR12 = null;
                            } else {
                                strR12 = dVarD0.R1(iD4);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper17 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper17, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(iD5)) {
                                strR13 = null;
                            } else {
                                strR13 = dVarD0.R1(iD5);
                            }
                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper17, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                            if (dVarD0.isNull(iD6)) {
                                strR14 = null;
                            } else {
                                strR14 = dVarD0.R1(iD6);
                            }
                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                            if (dVarD0.isNull(iD7)) {
                                strR15 = null;
                            } else {
                                strR15 = dVarD0.R1(iD7);
                            }
                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                            if (dVarD0.isNull(iD8)) {
                                strR16 = null;
                            } else {
                                strR16 = dVarD0.R1(iD8);
                            }
                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                            if (dVarD0.isNull(iD9)) {
                                strR17 = null;
                            } else {
                                strR17 = dVarD0.R1(iD9);
                            }
                            itineraryItemEntity.setType(strR17);
                            if (((int) dVarD0.getLong(iD10)) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            itineraryItemEntity.setManageable(z);
                            if (dVarD0.isNull(iD11)) {
                                strR18 = null;
                            } else {
                                strR18 = dVarD0.R1(iD11);
                            }
                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                            if (dVarD0.isNull(i2)) {
                                strR19 = null;
                            } else {
                                strR19 = dVarD0.R1(i2);
                            }
                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                            if (dVarD0.isNull(i)) {
                                strR20 = null;
                            } else {
                                strR20 = dVarD0.R1(i);
                            }
                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                            if (dVarD0.isNull(i4)) {
                                strR21 = null;
                            } else {
                                strR21 = dVarD0.R1(i4);
                            }
                            itineraryItemEntity.setAsset(strR21);
                            if (dVarD0.isNull(i6)) {
                                strR22 = null;
                            } else {
                                strR22 = dVarD0.R1(i6);
                            }
                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                            i7 = iD16;
                            if (dVarD0.isNull(i7)) {
                                i10 = iD17;
                                if (dVarD0.isNull(i10)) {
                                    i8 = iD6;
                                    i11 = iD18;
                                    if (dVarD0.isNull(i11)) {
                                        i9 = i2;
                                        i12 = iD19;
                                        if (dVarD0.isNull(i12)) {
                                            i13 = i;
                                            i16 = iD20;
                                            if (dVarD0.isNull(i16)) {
                                                i14 = i4;
                                                i17 = iD21;
                                                if (dVarD0.isNull(i17)) {
                                                    i15 = iD7;
                                                    i18 = iD22;
                                                    if (dVarD0.isNull(i18)) {
                                                        i19 = iD8;
                                                        i20 = iD23;
                                                        if (dVarD0.isNull(i20)) {
                                                            iD9 = iD9;
                                                            i21 = iD24;
                                                            if (dVarD0.isNull(i21)) {
                                                                iD10 = iD10;
                                                                i22 = iD25;
                                                                if (dVarD0.isNull(i22)) {
                                                                    if (dVarD0.isNull(i7)) {
                                                                        strR2 = null;
                                                                    } else {
                                                                        strR2 = dVarD0.R1(i7);
                                                                    }
                                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper18 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper18, "stringToSecurityStringWrapper(...)");
                                                                    if (dVarD0.isNull(i10)) {
                                                                        strR3 = null;
                                                                    } else {
                                                                        strR3 = dVarD0.R1(i10);
                                                                    }
                                                                    i23 = i10;
                                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper18, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                                    if (dVarD0.isNull(i11)) {
                                                                        strR4 = null;
                                                                    } else {
                                                                        strR4 = dVarD0.R1(i11);
                                                                    }
                                                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                                                    if (dVarD0.isNull(i12)) {
                                                                        strR5 = null;
                                                                    } else {
                                                                        strR5 = dVarD0.R1(i12);
                                                                    }
                                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                                    if (dVarD0.isNull(i16)) {
                                                                        strR6 = null;
                                                                    } else {
                                                                        strR6 = dVarD0.R1(i16);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLand(strR6);
                                                                    if (dVarD0.isNull(i17)) {
                                                                        strR7 = null;
                                                                    } else {
                                                                        strR7 = dVarD0.R1(i17);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLocation(strR7);
                                                                    if (dVarD0.isNull(i18)) {
                                                                        strR8 = null;
                                                                    } else {
                                                                        strR8 = dVarD0.R1(i18);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                                                    if (dVarD0.isNull(i20)) {
                                                                        strR9 = null;
                                                                    } else {
                                                                        strR9 = dVarD0.R1(i20);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                    if (dVarD0.isNull(i21)) {
                                                                        strR10 = null;
                                                                    } else {
                                                                        strR10 = dVarD0.R1(i21);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                    if (dVarD0.isNull(i22)) {
                                                                        strR11 = null;
                                                                    } else {
                                                                        strR11 = dVarD0.R1(i22);
                                                                    }
                                                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                } else {
                                                                    i23 = i10;
                                                                    itineraryFacilityItemEntity = null;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (dVarD0.isNull(iD4)) {
                                                        strR1 = null;
                                                    } else {
                                                        strR1 = dVarD0.R1(iD4);
                                                    }
                                                    if (strR1 != null) {
                                                        map = aVar;
                                                        Object value15 = MapsKt.getValue(map, strR1);
                                                        Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                                                        linkedHashSet = (Set) value15;
                                                    } else {
                                                        map = aVar;
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NDREItemWrapper nDREItemWrapper15 = new NDREItemWrapper();
                                                    dVar = dVarD0;
                                                    nDREItemWrapper15.setNdreItem(nDREItemEntity);
                                                    nDREItemWrapper15.setItineraryItem(itineraryItemEntity);
                                                    nDREItemWrapper15.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nDREItemWrapper15.setGuests(linkedHashSet);
                                                    ArrayList arrayList16 = arrayList;
                                                    arrayList16.add(nDREItemWrapper15);
                                                    iD6 = i8;
                                                    arrayList = arrayList16;
                                                    iD15 = i6;
                                                    i24 = i9;
                                                    iD16 = i7;
                                                    iD = iD;
                                                    dVarD0 = dVar;
                                                    iD5 = iD5;
                                                    iD24 = i21;
                                                    iD9 = iD9;
                                                    iD21 = i17;
                                                    iD3 = i3;
                                                    i25 = i13;
                                                    iD17 = i23;
                                                    iD23 = i20;
                                                    iD8 = i19;
                                                    iD20 = i16;
                                                    iD2 = i5;
                                                    iD14 = i14;
                                                    iD18 = i11;
                                                    iD25 = i22;
                                                    iD10 = iD10;
                                                    iD22 = i18;
                                                    iD7 = i15;
                                                    iD19 = i12;
                                                    aVar = map;
                                                }
                                                iD10 = iD10;
                                                i22 = iD25;
                                                if (dVarD0.isNull(i7)) {
                                                    strR2 = null;
                                                } else {
                                                    strR2 = dVarD0.R1(i7);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper19 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper19, "stringToSecurityStringWrapper(...)");
                                                if (dVarD0.isNull(i10)) {
                                                    strR3 = null;
                                                } else {
                                                    strR3 = dVarD0.R1(i10);
                                                }
                                                i23 = i10;
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper19, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                if (dVarD0.isNull(i11)) {
                                                    strR4 = null;
                                                } else {
                                                    strR4 = dVarD0.R1(i11);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                                if (dVarD0.isNull(i12)) {
                                                    strR5 = null;
                                                } else {
                                                    strR5 = dVarD0.R1(i12);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                if (dVarD0.isNull(i16)) {
                                                    strR6 = null;
                                                } else {
                                                    strR6 = dVarD0.R1(i16);
                                                }
                                                itineraryFacilityItemEntity.setLand(strR6);
                                                if (dVarD0.isNull(i17)) {
                                                    strR7 = null;
                                                } else {
                                                    strR7 = dVarD0.R1(i17);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                if (dVarD0.isNull(i18)) {
                                                    strR8 = null;
                                                } else {
                                                    strR8 = dVarD0.R1(i18);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                if (dVarD0.isNull(i20)) {
                                                    strR9 = null;
                                                } else {
                                                    strR9 = dVarD0.R1(i20);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                if (dVarD0.isNull(i21)) {
                                                    strR10 = null;
                                                } else {
                                                    strR10 = dVarD0.R1(i21);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                if (dVarD0.isNull(i22)) {
                                                    strR11 = null;
                                                } else {
                                                    strR11 = dVarD0.R1(i22);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                if (dVarD0.isNull(iD4)) {
                                                    strR1 = null;
                                                } else {
                                                    strR1 = dVarD0.R1(iD4);
                                                }
                                                if (strR1 != null) {
                                                    map = aVar;
                                                    Object value16 = MapsKt.getValue(map, strR1);
                                                    Intrinsics.checkNotNullExpressionValue(value16, "getValue(...)");
                                                    linkedHashSet = (Set) value16;
                                                } else {
                                                    map = aVar;
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NDREItemWrapper nDREItemWrapper16 = new NDREItemWrapper();
                                                dVar = dVarD0;
                                                nDREItemWrapper16.setNdreItem(nDREItemEntity);
                                                nDREItemWrapper16.setItineraryItem(itineraryItemEntity);
                                                nDREItemWrapper16.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nDREItemWrapper16.setGuests(linkedHashSet);
                                                ArrayList arrayList17 = arrayList;
                                                arrayList17.add(nDREItemWrapper16);
                                                iD6 = i8;
                                                arrayList = arrayList17;
                                                iD15 = i6;
                                                i24 = i9;
                                                iD16 = i7;
                                                iD = iD;
                                                dVarD0 = dVar;
                                                iD5 = iD5;
                                                iD24 = i21;
                                                iD9 = iD9;
                                                iD21 = i17;
                                                iD3 = i3;
                                                i25 = i13;
                                                iD17 = i23;
                                                iD23 = i20;
                                                iD8 = i19;
                                                iD20 = i16;
                                                iD2 = i5;
                                                iD14 = i14;
                                                iD18 = i11;
                                                iD25 = i22;
                                                iD10 = iD10;
                                                iD22 = i18;
                                                iD7 = i15;
                                                iD19 = i12;
                                                aVar = map;
                                            }
                                            i21 = iD24;
                                            i22 = iD25;
                                            if (dVarD0.isNull(i7)) {
                                                strR2 = null;
                                            } else {
                                                strR2 = dVarD0.R1(i7);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper110 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper110, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(i10)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(i10);
                                            }
                                            i23 = i10;
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper110, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                            if (dVarD0.isNull(i11)) {
                                                strR4 = null;
                                            } else {
                                                strR4 = dVarD0.R1(i11);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                            if (dVarD0.isNull(i12)) {
                                                strR5 = null;
                                            } else {
                                                strR5 = dVarD0.R1(i12);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                            if (dVarD0.isNull(i16)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i16);
                                            }
                                            itineraryFacilityItemEntity.setLand(strR6);
                                            if (dVarD0.isNull(i17)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i17);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strR7);
                                            if (dVarD0.isNull(i18)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i18);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                            if (dVarD0.isNull(i20)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i20);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                            if (dVarD0.isNull(i21)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i21);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                            if (dVarD0.isNull(i22)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i22);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                            if (dVarD0.isNull(iD4)) {
                                                strR1 = null;
                                            } else {
                                                strR1 = dVarD0.R1(iD4);
                                            }
                                            if (strR1 != null) {
                                                map = aVar;
                                                Object value17 = MapsKt.getValue(map, strR1);
                                                Intrinsics.checkNotNullExpressionValue(value17, "getValue(...)");
                                                linkedHashSet = (Set) value17;
                                            } else {
                                                map = aVar;
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NDREItemWrapper nDREItemWrapper17 = new NDREItemWrapper();
                                            dVar = dVarD0;
                                            nDREItemWrapper17.setNdreItem(nDREItemEntity);
                                            nDREItemWrapper17.setItineraryItem(itineraryItemEntity);
                                            nDREItemWrapper17.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nDREItemWrapper17.setGuests(linkedHashSet);
                                            ArrayList arrayList18 = arrayList;
                                            arrayList18.add(nDREItemWrapper17);
                                            iD6 = i8;
                                            arrayList = arrayList18;
                                            iD15 = i6;
                                            i24 = i9;
                                            iD16 = i7;
                                            iD = iD;
                                            dVarD0 = dVar;
                                            iD5 = iD5;
                                            iD24 = i21;
                                            iD9 = iD9;
                                            iD21 = i17;
                                            iD3 = i3;
                                            i25 = i13;
                                            iD17 = i23;
                                            iD23 = i20;
                                            iD8 = i19;
                                            iD20 = i16;
                                            iD2 = i5;
                                            iD14 = i14;
                                            iD18 = i11;
                                            iD25 = i22;
                                            iD10 = iD10;
                                            iD22 = i18;
                                            iD7 = i15;
                                            iD19 = i12;
                                            aVar = map;
                                        }
                                        i19 = iD8;
                                        i20 = iD23;
                                        i21 = iD24;
                                        i22 = iD25;
                                        if (dVarD0.isNull(i7)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(i7);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper111 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper111, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i10)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i10);
                                        }
                                        i23 = i10;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper111, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                        if (dVarD0.isNull(i11)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(i11);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                        if (dVarD0.isNull(i12)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(i12);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                        if (dVarD0.isNull(i16)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i16);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i17)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i17);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i18)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i18);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i20)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i20);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i21)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i21);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i22)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i22);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        if (dVarD0.isNull(iD4)) {
                                            strR1 = null;
                                        } else {
                                            strR1 = dVarD0.R1(iD4);
                                        }
                                        if (strR1 != null) {
                                            map = aVar;
                                            Object value18 = MapsKt.getValue(map, strR1);
                                            Intrinsics.checkNotNullExpressionValue(value18, "getValue(...)");
                                            linkedHashSet = (Set) value18;
                                        } else {
                                            map = aVar;
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NDREItemWrapper nDREItemWrapper18 = new NDREItemWrapper();
                                        dVar = dVarD0;
                                        nDREItemWrapper18.setNdreItem(nDREItemEntity);
                                        nDREItemWrapper18.setItineraryItem(itineraryItemEntity);
                                        nDREItemWrapper18.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nDREItemWrapper18.setGuests(linkedHashSet);
                                        ArrayList arrayList19 = arrayList;
                                        arrayList19.add(nDREItemWrapper18);
                                        iD6 = i8;
                                        arrayList = arrayList19;
                                        iD15 = i6;
                                        i24 = i9;
                                        iD16 = i7;
                                        iD = iD;
                                        dVarD0 = dVar;
                                        iD5 = iD5;
                                        iD24 = i21;
                                        iD9 = iD9;
                                        iD21 = i17;
                                        iD3 = i3;
                                        i25 = i13;
                                        iD17 = i23;
                                        iD23 = i20;
                                        iD8 = i19;
                                        iD20 = i16;
                                        iD2 = i5;
                                        iD14 = i14;
                                        iD18 = i11;
                                        iD25 = i22;
                                        iD10 = iD10;
                                        iD22 = i18;
                                        iD7 = i15;
                                        iD19 = i12;
                                        aVar = map;
                                    } else {
                                        i9 = i2;
                                        i13 = i;
                                        i14 = i4;
                                        i12 = iD19;
                                        i16 = iD20;
                                        i17 = iD21;
                                    }
                                    i15 = iD7;
                                    i19 = iD8;
                                    iD9 = iD9;
                                    i18 = iD22;
                                    i20 = iD23;
                                    i21 = iD24;
                                    iD10 = iD10;
                                    i22 = iD25;
                                    if (dVarD0.isNull(i7)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(i7);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper112 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper112, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i10)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i10);
                                    }
                                    i23 = i10;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper112, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                    if (dVarD0.isNull(i11)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(i11);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                    if (dVarD0.isNull(i12)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(i12);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                    if (dVarD0.isNull(i16)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i16);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i17)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i17);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i18)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i18);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i20)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i20);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i21)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i21);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i22)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i22);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    if (dVarD0.isNull(iD4)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(iD4);
                                    }
                                    if (strR1 != null) {
                                        map = aVar;
                                        Object value19 = MapsKt.getValue(map, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value19, "getValue(...)");
                                        linkedHashSet = (Set) value19;
                                    } else {
                                        map = aVar;
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NDREItemWrapper nDREItemWrapper19 = new NDREItemWrapper();
                                    dVar = dVarD0;
                                    nDREItemWrapper19.setNdreItem(nDREItemEntity);
                                    nDREItemWrapper19.setItineraryItem(itineraryItemEntity);
                                    nDREItemWrapper19.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nDREItemWrapper19.setGuests(linkedHashSet);
                                    ArrayList arrayList110 = arrayList;
                                    arrayList110.add(nDREItemWrapper19);
                                    iD6 = i8;
                                    arrayList = arrayList110;
                                    iD15 = i6;
                                    i24 = i9;
                                    iD16 = i7;
                                    iD = iD;
                                    dVarD0 = dVar;
                                    iD5 = iD5;
                                    iD24 = i21;
                                    iD9 = iD9;
                                    iD21 = i17;
                                    iD3 = i3;
                                    i25 = i13;
                                    iD17 = i23;
                                    iD23 = i20;
                                    iD8 = i19;
                                    iD20 = i16;
                                    iD2 = i5;
                                    iD14 = i14;
                                    iD18 = i11;
                                    iD25 = i22;
                                    iD10 = iD10;
                                    iD22 = i18;
                                    iD7 = i15;
                                    iD19 = i12;
                                    aVar = map;
                                } else {
                                    i8 = iD6;
                                    i9 = i2;
                                    i13 = i;
                                    i11 = iD18;
                                    i12 = iD19;
                                    i16 = iD20;
                                }
                                i14 = i4;
                                i15 = iD7;
                                i19 = iD8;
                                i17 = iD21;
                                i18 = iD22;
                                i20 = iD23;
                                i21 = iD24;
                                i22 = iD25;
                                if (dVarD0.isNull(i7)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(i7);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper113 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper113, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i10)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(i10);
                                }
                                i23 = i10;
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper113, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                if (dVarD0.isNull(i11)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(i11);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                if (dVarD0.isNull(i12)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(i12);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                if (dVarD0.isNull(i16)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i16);
                                }
                                itineraryFacilityItemEntity.setLand(strR6);
                                if (dVarD0.isNull(i17)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i17);
                                }
                                itineraryFacilityItemEntity.setLocation(strR7);
                                if (dVarD0.isNull(i18)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i18);
                                }
                                itineraryFacilityItemEntity.setResortArea(strR8);
                                if (dVarD0.isNull(i20)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i20);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                if (dVarD0.isNull(i21)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i21);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                if (dVarD0.isNull(i22)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i22);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                if (dVarD0.isNull(iD4)) {
                                    strR1 = null;
                                } else {
                                    strR1 = dVarD0.R1(iD4);
                                }
                                if (strR1 != null) {
                                    map = aVar;
                                    Object value110 = MapsKt.getValue(map, strR1);
                                    Intrinsics.checkNotNullExpressionValue(value110, "getValue(...)");
                                    linkedHashSet = (Set) value110;
                                } else {
                                    map = aVar;
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                NDREItemWrapper nDREItemWrapper110 = new NDREItemWrapper();
                                dVar = dVarD0;
                                nDREItemWrapper110.setNdreItem(nDREItemEntity);
                                nDREItemWrapper110.setItineraryItem(itineraryItemEntity);
                                nDREItemWrapper110.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                nDREItemWrapper110.setGuests(linkedHashSet);
                                ArrayList arrayList111 = arrayList;
                                arrayList111.add(nDREItemWrapper110);
                                iD6 = i8;
                                arrayList = arrayList111;
                                iD15 = i6;
                                i24 = i9;
                                iD16 = i7;
                                iD = iD;
                                dVarD0 = dVar;
                                iD5 = iD5;
                                iD24 = i21;
                                iD9 = iD9;
                                iD21 = i17;
                                iD3 = i3;
                                i25 = i13;
                                iD17 = i23;
                                iD23 = i20;
                                iD8 = i19;
                                iD20 = i16;
                                iD2 = i5;
                                iD14 = i14;
                                iD18 = i11;
                                iD25 = i22;
                                iD10 = iD10;
                                iD22 = i18;
                                iD7 = i15;
                                iD19 = i12;
                                aVar = map;
                            } else {
                                i8 = iD6;
                                i9 = i2;
                                i10 = iD17;
                                i11 = iD18;
                                i12 = iD19;
                            }
                            i13 = i;
                            i14 = i4;
                            i15 = iD7;
                            i16 = iD20;
                            i17 = iD21;
                            i18 = iD22;
                            i19 = iD8;
                            i20 = iD23;
                            i21 = iD24;
                            i22 = iD25;
                            if (dVarD0.isNull(i7)) {
                                strR2 = null;
                            } else {
                                strR2 = dVarD0.R1(i7);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper114 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper114, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(i10)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(i10);
                            }
                            i23 = i10;
                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper114, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                            if (dVarD0.isNull(i11)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(i11);
                            }
                            itineraryFacilityItemEntity.setFacilityName(strR4);
                            if (dVarD0.isNull(i12)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(i12);
                            }
                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                            if (dVarD0.isNull(i16)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(i16);
                            }
                            itineraryFacilityItemEntity.setLand(strR6);
                            if (dVarD0.isNull(i17)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i17);
                            }
                            itineraryFacilityItemEntity.setLocation(strR7);
                            if (dVarD0.isNull(i18)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i18);
                            }
                            itineraryFacilityItemEntity.setResortArea(strR8);
                            if (dVarD0.isNull(i20)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i20);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                            if (dVarD0.isNull(i21)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i21);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                            if (dVarD0.isNull(i22)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i22);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strR11);
                            if (dVarD0.isNull(iD4)) {
                                strR1 = null;
                            } else {
                                strR1 = dVarD0.R1(iD4);
                            }
                            if (strR1 != null) {
                                map = aVar;
                                Object value111 = MapsKt.getValue(map, strR1);
                                Intrinsics.checkNotNullExpressionValue(value111, "getValue(...)");
                                linkedHashSet = (Set) value111;
                            } else {
                                map = aVar;
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            NDREItemWrapper nDREItemWrapper111 = new NDREItemWrapper();
                            dVar = dVarD0;
                            nDREItemWrapper111.setNdreItem(nDREItemEntity);
                            nDREItemWrapper111.setItineraryItem(itineraryItemEntity);
                            nDREItemWrapper111.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            nDREItemWrapper111.setGuests(linkedHashSet);
                            ArrayList arrayList112 = arrayList;
                            arrayList112.add(nDREItemWrapper111);
                            iD6 = i8;
                            arrayList = arrayList112;
                            iD15 = i6;
                            i24 = i9;
                            iD16 = i7;
                            iD = iD;
                            dVarD0 = dVar;
                            iD5 = iD5;
                            iD24 = i21;
                            iD9 = iD9;
                            iD21 = i17;
                            iD3 = i3;
                            i25 = i13;
                            iD17 = i23;
                            iD23 = i20;
                            iD8 = i19;
                            iD20 = i16;
                            iD2 = i5;
                            iD14 = i14;
                            iD18 = i11;
                            iD25 = i22;
                            iD10 = iD10;
                            iD22 = i18;
                            iD7 = i15;
                            iD19 = i12;
                            aVar = map;
                        } else {
                            i = i25;
                        }
                    } else {
                        i = i25;
                        i2 = i24;
                    }
                    if (dVarD0.isNull(i7)) {
                        i10 = iD17;
                        if (dVarD0.isNull(i10)) {
                            i8 = iD6;
                            i11 = iD18;
                            if (dVarD0.isNull(i11)) {
                                i9 = i2;
                                i12 = iD19;
                                if (dVarD0.isNull(i12)) {
                                    i13 = i;
                                    i16 = iD20;
                                    if (dVarD0.isNull(i16)) {
                                        i14 = i4;
                                        i17 = iD21;
                                        if (dVarD0.isNull(i17)) {
                                            i15 = iD7;
                                            i18 = iD22;
                                            if (dVarD0.isNull(i18)) {
                                                i19 = iD8;
                                                i20 = iD23;
                                                if (dVarD0.isNull(i20)) {
                                                    iD9 = iD9;
                                                    i21 = iD24;
                                                    if (dVarD0.isNull(i21)) {
                                                        iD10 = iD10;
                                                        i22 = iD25;
                                                        if (dVarD0.isNull(i22)) {
                                                            if (dVarD0.isNull(i7)) {
                                                                strR2 = null;
                                                            } else {
                                                                strR2 = dVarD0.R1(i7);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper115 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper115, "stringToSecurityStringWrapper(...)");
                                                            if (dVarD0.isNull(i10)) {
                                                                strR3 = null;
                                                            } else {
                                                                strR3 = dVarD0.R1(i10);
                                                            }
                                                            i23 = i10;
                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper115, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                            if (dVarD0.isNull(i11)) {
                                                                strR4 = null;
                                                            } else {
                                                                strR4 = dVarD0.R1(i11);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                                            if (dVarD0.isNull(i12)) {
                                                                strR5 = null;
                                                            } else {
                                                                strR5 = dVarD0.R1(i12);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                            if (dVarD0.isNull(i16)) {
                                                                strR6 = null;
                                                            } else {
                                                                strR6 = dVarD0.R1(i16);
                                                            }
                                                            itineraryFacilityItemEntity.setLand(strR6);
                                                            if (dVarD0.isNull(i17)) {
                                                                strR7 = null;
                                                            } else {
                                                                strR7 = dVarD0.R1(i17);
                                                            }
                                                            itineraryFacilityItemEntity.setLocation(strR7);
                                                            if (dVarD0.isNull(i18)) {
                                                                strR8 = null;
                                                            } else {
                                                                strR8 = dVarD0.R1(i18);
                                                            }
                                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                                            if (dVarD0.isNull(i20)) {
                                                                strR9 = null;
                                                            } else {
                                                                strR9 = dVarD0.R1(i20);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                            if (dVarD0.isNull(i21)) {
                                                                strR10 = null;
                                                            } else {
                                                                strR10 = dVarD0.R1(i21);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                            if (dVarD0.isNull(i22)) {
                                                                strR11 = null;
                                                            } else {
                                                                strR11 = dVarD0.R1(i22);
                                                            }
                                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                                        } else {
                                                            i23 = i10;
                                                            itineraryFacilityItemEntity = null;
                                                        }
                                                    }
                                                }
                                            }
                                            if (dVarD0.isNull(iD4)) {
                                                strR1 = null;
                                            } else {
                                                strR1 = dVarD0.R1(iD4);
                                            }
                                            if (strR1 != null) {
                                                map = aVar;
                                                Object value112 = MapsKt.getValue(map, strR1);
                                                Intrinsics.checkNotNullExpressionValue(value112, "getValue(...)");
                                                linkedHashSet = (Set) value112;
                                            } else {
                                                map = aVar;
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NDREItemWrapper nDREItemWrapper112 = new NDREItemWrapper();
                                            dVar = dVarD0;
                                            nDREItemWrapper112.setNdreItem(nDREItemEntity);
                                            nDREItemWrapper112.setItineraryItem(itineraryItemEntity);
                                            nDREItemWrapper112.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nDREItemWrapper112.setGuests(linkedHashSet);
                                            ArrayList arrayList113 = arrayList;
                                            arrayList113.add(nDREItemWrapper112);
                                            iD6 = i8;
                                            arrayList = arrayList113;
                                            iD15 = i6;
                                            i24 = i9;
                                            iD16 = i7;
                                            iD = iD;
                                            dVarD0 = dVar;
                                            iD5 = iD5;
                                            iD24 = i21;
                                            iD9 = iD9;
                                            iD21 = i17;
                                            iD3 = i3;
                                            i25 = i13;
                                            iD17 = i23;
                                            iD23 = i20;
                                            iD8 = i19;
                                            iD20 = i16;
                                            iD2 = i5;
                                            iD14 = i14;
                                            iD18 = i11;
                                            iD25 = i22;
                                            iD10 = iD10;
                                            iD22 = i18;
                                            iD7 = i15;
                                            iD19 = i12;
                                            aVar = map;
                                        }
                                        iD10 = iD10;
                                        i22 = iD25;
                                        if (dVarD0.isNull(i7)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(i7);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper116 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper116, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i10)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i10);
                                        }
                                        i23 = i10;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper116, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                        if (dVarD0.isNull(i11)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(i11);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                        if (dVarD0.isNull(i12)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(i12);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                        if (dVarD0.isNull(i16)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i16);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i17)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i17);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i18)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i18);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i20)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i20);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i21)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i21);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i22)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i22);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        if (dVarD0.isNull(iD4)) {
                                            strR1 = null;
                                        } else {
                                            strR1 = dVarD0.R1(iD4);
                                        }
                                        if (strR1 != null) {
                                            map = aVar;
                                            Object value113 = MapsKt.getValue(map, strR1);
                                            Intrinsics.checkNotNullExpressionValue(value113, "getValue(...)");
                                            linkedHashSet = (Set) value113;
                                        } else {
                                            map = aVar;
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NDREItemWrapper nDREItemWrapper113 = new NDREItemWrapper();
                                        dVar = dVarD0;
                                        nDREItemWrapper113.setNdreItem(nDREItemEntity);
                                        nDREItemWrapper113.setItineraryItem(itineraryItemEntity);
                                        nDREItemWrapper113.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nDREItemWrapper113.setGuests(linkedHashSet);
                                        ArrayList arrayList114 = arrayList;
                                        arrayList114.add(nDREItemWrapper113);
                                        iD6 = i8;
                                        arrayList = arrayList114;
                                        iD15 = i6;
                                        i24 = i9;
                                        iD16 = i7;
                                        iD = iD;
                                        dVarD0 = dVar;
                                        iD5 = iD5;
                                        iD24 = i21;
                                        iD9 = iD9;
                                        iD21 = i17;
                                        iD3 = i3;
                                        i25 = i13;
                                        iD17 = i23;
                                        iD23 = i20;
                                        iD8 = i19;
                                        iD20 = i16;
                                        iD2 = i5;
                                        iD14 = i14;
                                        iD18 = i11;
                                        iD25 = i22;
                                        iD10 = iD10;
                                        iD22 = i18;
                                        iD7 = i15;
                                        iD19 = i12;
                                        aVar = map;
                                    }
                                    i21 = iD24;
                                    i22 = iD25;
                                    if (dVarD0.isNull(i7)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(i7);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper117 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper117, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i10)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i10);
                                    }
                                    i23 = i10;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper117, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                    if (dVarD0.isNull(i11)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(i11);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                    if (dVarD0.isNull(i12)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(i12);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                    if (dVarD0.isNull(i16)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i16);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i17)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i17);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i18)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i18);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i20)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i20);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i21)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i21);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i22)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i22);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    if (dVarD0.isNull(iD4)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(iD4);
                                    }
                                    if (strR1 != null) {
                                        map = aVar;
                                        Object value114 = MapsKt.getValue(map, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value114, "getValue(...)");
                                        linkedHashSet = (Set) value114;
                                    } else {
                                        map = aVar;
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NDREItemWrapper nDREItemWrapper114 = new NDREItemWrapper();
                                    dVar = dVarD0;
                                    nDREItemWrapper114.setNdreItem(nDREItemEntity);
                                    nDREItemWrapper114.setItineraryItem(itineraryItemEntity);
                                    nDREItemWrapper114.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nDREItemWrapper114.setGuests(linkedHashSet);
                                    ArrayList arrayList115 = arrayList;
                                    arrayList115.add(nDREItemWrapper114);
                                    iD6 = i8;
                                    arrayList = arrayList115;
                                    iD15 = i6;
                                    i24 = i9;
                                    iD16 = i7;
                                    iD = iD;
                                    dVarD0 = dVar;
                                    iD5 = iD5;
                                    iD24 = i21;
                                    iD9 = iD9;
                                    iD21 = i17;
                                    iD3 = i3;
                                    i25 = i13;
                                    iD17 = i23;
                                    iD23 = i20;
                                    iD8 = i19;
                                    iD20 = i16;
                                    iD2 = i5;
                                    iD14 = i14;
                                    iD18 = i11;
                                    iD25 = i22;
                                    iD10 = iD10;
                                    iD22 = i18;
                                    iD7 = i15;
                                    iD19 = i12;
                                    aVar = map;
                                }
                                i19 = iD8;
                                i20 = iD23;
                                i21 = iD24;
                                i22 = iD25;
                                if (dVarD0.isNull(i7)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(i7);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper118 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper118, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i10)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(i10);
                                }
                                i23 = i10;
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper118, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                if (dVarD0.isNull(i11)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(i11);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                if (dVarD0.isNull(i12)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(i12);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                if (dVarD0.isNull(i16)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i16);
                                }
                                itineraryFacilityItemEntity.setLand(strR6);
                                if (dVarD0.isNull(i17)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i17);
                                }
                                itineraryFacilityItemEntity.setLocation(strR7);
                                if (dVarD0.isNull(i18)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i18);
                                }
                                itineraryFacilityItemEntity.setResortArea(strR8);
                                if (dVarD0.isNull(i20)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i20);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                if (dVarD0.isNull(i21)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i21);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                if (dVarD0.isNull(i22)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i22);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                if (dVarD0.isNull(iD4)) {
                                    strR1 = null;
                                } else {
                                    strR1 = dVarD0.R1(iD4);
                                }
                                if (strR1 != null) {
                                    map = aVar;
                                    Object value115 = MapsKt.getValue(map, strR1);
                                    Intrinsics.checkNotNullExpressionValue(value115, "getValue(...)");
                                    linkedHashSet = (Set) value115;
                                } else {
                                    map = aVar;
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                NDREItemWrapper nDREItemWrapper115 = new NDREItemWrapper();
                                dVar = dVarD0;
                                nDREItemWrapper115.setNdreItem(nDREItemEntity);
                                nDREItemWrapper115.setItineraryItem(itineraryItemEntity);
                                nDREItemWrapper115.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                nDREItemWrapper115.setGuests(linkedHashSet);
                                ArrayList arrayList116 = arrayList;
                                arrayList116.add(nDREItemWrapper115);
                                iD6 = i8;
                                arrayList = arrayList116;
                                iD15 = i6;
                                i24 = i9;
                                iD16 = i7;
                                iD = iD;
                                dVarD0 = dVar;
                                iD5 = iD5;
                                iD24 = i21;
                                iD9 = iD9;
                                iD21 = i17;
                                iD3 = i3;
                                i25 = i13;
                                iD17 = i23;
                                iD23 = i20;
                                iD8 = i19;
                                iD20 = i16;
                                iD2 = i5;
                                iD14 = i14;
                                iD18 = i11;
                                iD25 = i22;
                                iD10 = iD10;
                                iD22 = i18;
                                iD7 = i15;
                                iD19 = i12;
                                aVar = map;
                            } else {
                                i9 = i2;
                                i13 = i;
                                i14 = i4;
                                i12 = iD19;
                                i16 = iD20;
                                i17 = iD21;
                            }
                            i15 = iD7;
                            i19 = iD8;
                            iD9 = iD9;
                            i18 = iD22;
                            i20 = iD23;
                            i21 = iD24;
                            iD10 = iD10;
                            i22 = iD25;
                            if (dVarD0.isNull(i7)) {
                                strR2 = null;
                            } else {
                                strR2 = dVarD0.R1(i7);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper119 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper119, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(i10)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(i10);
                            }
                            i23 = i10;
                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper119, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                            if (dVarD0.isNull(i11)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(i11);
                            }
                            itineraryFacilityItemEntity.setFacilityName(strR4);
                            if (dVarD0.isNull(i12)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(i12);
                            }
                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                            if (dVarD0.isNull(i16)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(i16);
                            }
                            itineraryFacilityItemEntity.setLand(strR6);
                            if (dVarD0.isNull(i17)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i17);
                            }
                            itineraryFacilityItemEntity.setLocation(strR7);
                            if (dVarD0.isNull(i18)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i18);
                            }
                            itineraryFacilityItemEntity.setResortArea(strR8);
                            if (dVarD0.isNull(i20)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i20);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                            if (dVarD0.isNull(i21)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i21);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                            if (dVarD0.isNull(i22)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i22);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strR11);
                            if (dVarD0.isNull(iD4)) {
                                strR1 = null;
                            } else {
                                strR1 = dVarD0.R1(iD4);
                            }
                            if (strR1 != null) {
                                map = aVar;
                                Object value116 = MapsKt.getValue(map, strR1);
                                Intrinsics.checkNotNullExpressionValue(value116, "getValue(...)");
                                linkedHashSet = (Set) value116;
                            } else {
                                map = aVar;
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            NDREItemWrapper nDREItemWrapper116 = new NDREItemWrapper();
                            dVar = dVarD0;
                            nDREItemWrapper116.setNdreItem(nDREItemEntity);
                            nDREItemWrapper116.setItineraryItem(itineraryItemEntity);
                            nDREItemWrapper116.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            nDREItemWrapper116.setGuests(linkedHashSet);
                            ArrayList arrayList117 = arrayList;
                            arrayList117.add(nDREItemWrapper116);
                            iD6 = i8;
                            arrayList = arrayList117;
                            iD15 = i6;
                            i24 = i9;
                            iD16 = i7;
                            iD = iD;
                            dVarD0 = dVar;
                            iD5 = iD5;
                            iD24 = i21;
                            iD9 = iD9;
                            iD21 = i17;
                            iD3 = i3;
                            i25 = i13;
                            iD17 = i23;
                            iD23 = i20;
                            iD8 = i19;
                            iD20 = i16;
                            iD2 = i5;
                            iD14 = i14;
                            iD18 = i11;
                            iD25 = i22;
                            iD10 = iD10;
                            iD22 = i18;
                            iD7 = i15;
                            iD19 = i12;
                            aVar = map;
                        } else {
                            i8 = iD6;
                            i9 = i2;
                            i13 = i;
                            i11 = iD18;
                            i12 = iD19;
                            i16 = iD20;
                        }
                        i14 = i4;
                        i15 = iD7;
                        i19 = iD8;
                        i17 = iD21;
                        i18 = iD22;
                        i20 = iD23;
                        i21 = iD24;
                        i22 = iD25;
                        if (dVarD0.isNull(i7)) {
                            strR2 = null;
                        } else {
                            strR2 = dVarD0.R1(i7);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1110 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1110, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(i10)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(i10);
                        }
                        i23 = i10;
                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1110, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                        if (dVarD0.isNull(i11)) {
                            strR4 = null;
                        } else {
                            strR4 = dVarD0.R1(i11);
                        }
                        itineraryFacilityItemEntity.setFacilityName(strR4);
                        if (dVarD0.isNull(i12)) {
                            strR5 = null;
                        } else {
                            strR5 = dVarD0.R1(i12);
                        }
                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                        if (dVarD0.isNull(i16)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(i16);
                        }
                        itineraryFacilityItemEntity.setLand(strR6);
                        if (dVarD0.isNull(i17)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(i17);
                        }
                        itineraryFacilityItemEntity.setLocation(strR7);
                        if (dVarD0.isNull(i18)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(i18);
                        }
                        itineraryFacilityItemEntity.setResortArea(strR8);
                        if (dVarD0.isNull(i20)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(i20);
                        }
                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                        if (dVarD0.isNull(i21)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(i21);
                        }
                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                        if (dVarD0.isNull(i22)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(i22);
                        }
                        itineraryFacilityItemEntity.setDineEvent(strR11);
                        if (dVarD0.isNull(iD4)) {
                            strR1 = null;
                        } else {
                            strR1 = dVarD0.R1(iD4);
                        }
                        if (strR1 != null) {
                            map = aVar;
                            Object value117 = MapsKt.getValue(map, strR1);
                            Intrinsics.checkNotNullExpressionValue(value117, "getValue(...)");
                            linkedHashSet = (Set) value117;
                        } else {
                            map = aVar;
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        NDREItemWrapper nDREItemWrapper117 = new NDREItemWrapper();
                        dVar = dVarD0;
                        nDREItemWrapper117.setNdreItem(nDREItemEntity);
                        nDREItemWrapper117.setItineraryItem(itineraryItemEntity);
                        nDREItemWrapper117.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        nDREItemWrapper117.setGuests(linkedHashSet);
                        ArrayList arrayList118 = arrayList;
                        arrayList118.add(nDREItemWrapper117);
                        iD6 = i8;
                        arrayList = arrayList118;
                        iD15 = i6;
                        i24 = i9;
                        iD16 = i7;
                        iD = iD;
                        dVarD0 = dVar;
                        iD5 = iD5;
                        iD24 = i21;
                        iD9 = iD9;
                        iD21 = i17;
                        iD3 = i3;
                        i25 = i13;
                        iD17 = i23;
                        iD23 = i20;
                        iD8 = i19;
                        iD20 = i16;
                        iD2 = i5;
                        iD14 = i14;
                        iD18 = i11;
                        iD25 = i22;
                        iD10 = iD10;
                        iD22 = i18;
                        iD7 = i15;
                        iD19 = i12;
                        aVar = map;
                    } else {
                        i8 = iD6;
                        i9 = i2;
                        i10 = iD17;
                        i11 = iD18;
                        i12 = iD19;
                    }
                    nDREItemWrapper117.setNdreItem(nDREItemEntity);
                    nDREItemWrapper117.setItineraryItem(itineraryItemEntity);
                    nDREItemWrapper117.setItineraryFacilityItem(itineraryFacilityItemEntity);
                    nDREItemWrapper117.setGuests(linkedHashSet);
                    ArrayList arrayList119 = arrayList;
                    arrayList119.add(nDREItemWrapper117);
                    iD6 = i8;
                    arrayList = arrayList119;
                    iD15 = i6;
                    i24 = i9;
                    iD16 = i7;
                    iD = iD;
                    dVarD0 = dVar;
                    iD5 = iD5;
                    iD24 = i21;
                    iD9 = iD9;
                    iD21 = i17;
                    iD3 = i3;
                    i25 = i13;
                    iD17 = i23;
                    iD23 = i20;
                    iD8 = i19;
                    iD20 = i16;
                    iD2 = i5;
                    iD14 = i14;
                    iD18 = i11;
                    iD25 = i22;
                    iD10 = iD10;
                    iD22 = i18;
                    iD7 = i15;
                    iD19 = i12;
                    aVar = map;
                } catch (Throwable th) {
                    th = th;
                }
                i3 = iD3;
                i4 = iD14;
                i5 = iD2;
                i6 = iD15;
                if (dVarD0.isNull(iD4)) {
                    strR12 = null;
                } else {
                    strR12 = dVarD0.R1(iD4);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper120 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper120, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(iD5)) {
                    strR13 = null;
                } else {
                    strR13 = dVarD0.R1(iD5);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper120, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                if (dVarD0.isNull(iD6)) {
                    strR14 = null;
                } else {
                    strR14 = dVarD0.R1(iD6);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                if (dVarD0.isNull(iD7)) {
                    strR15 = null;
                } else {
                    strR15 = dVarD0.R1(iD7);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                if (dVarD0.isNull(iD8)) {
                    strR16 = null;
                } else {
                    strR16 = dVarD0.R1(iD8);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                if (dVarD0.isNull(iD9)) {
                    strR17 = null;
                } else {
                    strR17 = dVarD0.R1(iD9);
                }
                itineraryItemEntity.setType(strR17);
                if (((int) dVarD0.getLong(iD10)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarD0.isNull(iD11)) {
                    strR18 = null;
                } else {
                    strR18 = dVarD0.R1(iD11);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                if (dVarD0.isNull(i2)) {
                    strR19 = null;
                } else {
                    strR19 = dVarD0.R1(i2);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                if (dVarD0.isNull(i)) {
                    strR20 = null;
                } else {
                    strR20 = dVarD0.R1(i);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                if (dVarD0.isNull(i4)) {
                    strR21 = null;
                } else {
                    strR21 = dVarD0.R1(i4);
                }
                itineraryItemEntity.setAsset(strR21);
                if (dVarD0.isNull(i6)) {
                    strR22 = null;
                } else {
                    strR22 = dVarD0.R1(i6);
                }
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                i7 = iD16;
                i13 = i;
                i14 = i4;
                i15 = iD7;
                i16 = iD20;
                i17 = iD21;
                i18 = iD22;
                i19 = iD8;
                i20 = iD23;
                i21 = iD24;
                i22 = iD25;
                if (dVarD0.isNull(i7)) {
                    strR2 = null;
                } else {
                    strR2 = dVarD0.R1(i7);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper1111 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper1111, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(i10)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(i10);
                }
                i23 = i10;
                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper1111, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                if (dVarD0.isNull(i11)) {
                    strR4 = null;
                } else {
                    strR4 = dVarD0.R1(i11);
                }
                itineraryFacilityItemEntity.setFacilityName(strR4);
                if (dVarD0.isNull(i12)) {
                    strR5 = null;
                } else {
                    strR5 = dVarD0.R1(i12);
                }
                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                if (dVarD0.isNull(i16)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(i16);
                }
                itineraryFacilityItemEntity.setLand(strR6);
                if (dVarD0.isNull(i17)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i17);
                }
                itineraryFacilityItemEntity.setLocation(strR7);
                if (dVarD0.isNull(i18)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i18);
                }
                itineraryFacilityItemEntity.setResortArea(strR8);
                if (dVarD0.isNull(i20)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(i20);
                }
                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                if (dVarD0.isNull(i21)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(i21);
                }
                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                if (dVarD0.isNull(i22)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(i22);
                }
                itineraryFacilityItemEntity.setDineEvent(strR11);
                if (dVarD0.isNull(iD4)) {
                    strR1 = null;
                } else {
                    strR1 = dVarD0.R1(iD4);
                }
                if (strR1 != null) {
                    map = aVar;
                    Object value118 = MapsKt.getValue(map, strR1);
                    Intrinsics.checkNotNullExpressionValue(value118, "getValue(...)");
                    linkedHashSet = (Set) value118;
                } else {
                    map = aVar;
                    linkedHashSet = new LinkedHashSet<>();
                }
                NDREItemWrapper nDREItemWrapper118 = new NDREItemWrapper();
                dVar = dVarD0;
            }
            q9.d dVar2 = dVarD0;
            ArrayList arrayList20 = arrayList;
            dVar2.close();
            return arrayList20;
        } catch (Throwable th2) {
            th = th2;
            dVar = dVarD0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:136:0x02e3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02eb A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02f3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02fb A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0303 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x030b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0313 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:150:0x031b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0323 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:154:0x032b  */
    /* JADX WARN: Code duplicated, block: B:155:0x032c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0348  */
    /* JADX WARN: Code duplicated, block: B:167:0x0351  */
    /* JADX WARN: Code duplicated, block: B:168:0x0354 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0365  */
    /* JADX WARN: Code duplicated, block: B:172:0x0368 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:175:0x037b  */
    /* JADX WARN: Code duplicated, block: B:176:0x037e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:179:0x038b  */
    /* JADX WARN: Code duplicated, block: B:180:0x038e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:183:0x039b  */
    /* JADX WARN: Code duplicated, block: B:184:0x039e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:187:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ae A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:191:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:192:0x03be A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:195:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ce A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:199:0x03db  */
    /* JADX WARN: Code duplicated, block: B:200:0x03de A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:204:0x03ee A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:209:0x03fe A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0405 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0413 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x00ed, B:20:0x00f5, B:25:0x0107, B:27:0x010d, B:23:0x0100, B:29:0x011f, B:31:0x0131, B:34:0x0139, B:36:0x013f, B:53:0x0183, B:55:0x0189, B:57:0x018f, B:59:0x0195, B:61:0x019b, B:63:0x01a1, B:65:0x01a7, B:67:0x01ad, B:69:0x01b3, B:71:0x01bb, B:73:0x01c3, B:75:0x01cb, B:84:0x01f3, B:89:0x0203, B:93:0x0217, B:97:0x022f, B:101:0x0243, B:105:0x0257, B:109:0x026b, B:113:0x0278, B:117:0x0288, B:121:0x029c, B:125:0x02b0, B:129:0x02c4, B:133:0x02d4, B:134:0x02dd, B:136:0x02e3, B:138:0x02eb, B:140:0x02f3, B:142:0x02fb, B:144:0x0303, B:146:0x030b, B:148:0x0313, B:150:0x031b, B:152:0x0323, B:165:0x034b, B:169:0x0358, B:173:0x036c, B:177:0x0382, B:181:0x0392, B:185:0x03a2, B:189:0x03b2, B:193:0x03c2, B:197:0x03d2, B:201:0x03e2, B:205:0x03f2, B:206:0x03f5, B:211:0x0405, B:213:0x0418, B:212:0x0413, B:209:0x03fe, B:204:0x03ee, B:200:0x03de, B:196:0x03ce, B:192:0x03be, B:188:0x03ae, B:184:0x039e, B:180:0x038e, B:176:0x037e, B:172:0x0368, B:168:0x0354, B:132:0x02d0, B:128:0x02c0, B:124:0x02ac, B:120:0x0298, B:116:0x0284, B:108:0x0267, B:104:0x0253, B:100:0x023f, B:96:0x022b, B:92:0x0213, B:88:0x01fe, B:40:0x0149, B:44:0x0156, B:48:0x016f, B:52:0x0180, B:47:0x016b, B:43:0x0152, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:219:0x000d }] */
    public static final NDREItemWrapper getNDREItem$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, SecurityStringWrapper securityStringWrapper2, NDREItemDao_Impl nDREItemDao_Impl, q9.b bVar) {
        NDREItemWrapper nDREItemWrapper;
        NDREItemEntity nDREItemEntity;
        int i;
        int i2;
        int i3;
        int i4;
        ItineraryItemEntity itineraryItemEntity;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        ItineraryFacilityItemEntity itineraryFacilityItemEntity;
        String strR1;
        Set<ItineraryGuestWrapper> linkedHashSet;
        String strR2;
        String strR3;
        String strR4;
        String strR5;
        String strR6;
        String strR7;
        String strR8;
        String strR9;
        String strR10;
        String strR11;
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
            int iD2 = m9.o.d(dVarD0, "confirmation_number");
            int iD3 = m9.o.d(dVarD0, "credit_card_guaranteed");
            int iD4 = m9.o.d(dVarD0, "id");
            int iD5 = m9.o.d(dVarD0, "user_swid");
            int iD6 = m9.o.d(dVarD0, "entity_status");
            int iD7 = m9.o.d(dVarD0, "last_update");
            int iD8 = m9.o.d(dVarD0, "owner_id");
            int iD9 = m9.o.d(dVarD0, "type");
            int iD10 = m9.o.d(dVarD0, "manageable");
            int iD11 = m9.o.d(dVarD0, "start_date_time");
            int iD12 = m9.o.d(dVarD0, "end_date_time");
            int iD13 = m9.o.d(dVarD0, "party_mix");
            int iD14 = m9.o.d(dVarD0, "asset");
            int iD15 = m9.o.d(dVarD0, "links");
            int iD16 = m9.o.d(dVarD0, "facility_itinerary_id");
            int iD17 = m9.o.d(dVarD0, "facility_id");
            int iD18 = m9.o.d(dVarD0, "facility_name");
            int iD19 = m9.o.d(dVarD0, "facility_avatar_url");
            int iD20 = m9.o.d(dVarD0, "land");
            int iD21 = m9.o.d(dVarD0, "location");
            int iD22 = m9.o.d(dVarD0, "resort_area");
            int iD23 = m9.o.d(dVarD0, "resort_check_in_time");
            int iD24 = m9.o.d(dVarD0, "resort_check_out_time");
            int iD25 = m9.o.d(dVarD0, "dine_event");
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                nDREItemWrapper = null;
                if (!dVarD0.B0()) {
                    break;
                }
                iD13 = iD13;
                String strR12 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                if (strR12 != null && !aVar.containsKey(strR12)) {
                    aVar.put(strR12, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i14 = iD12;
            int i15 = iD13;
            dVarD0.reset();
            nDREItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            if (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3)) {
                    nDREItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    nDREItemEntity = new NDREItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    nDREItemEntity.setConfirmationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    nDREItemEntity.setCreditCardGuaranteed(((int) dVarD0.getLong(iD3)) != 0);
                }
                if (dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                    i4 = i14;
                    if (dVarD0.isNull(i4)) {
                        i3 = i15;
                        if (dVarD0.isNull(i3)) {
                            i = iD14;
                            if (dVarD0.isNull(i)) {
                                i2 = iD15;
                                if (dVarD0.isNull(i2)) {
                                    itineraryItemEntity = null;
                                }
                                if (dVarD0.isNull(iD16)) {
                                    i5 = iD17;
                                    if (dVarD0.isNull(i5)) {
                                        i6 = iD18;
                                        if (dVarD0.isNull(i6)) {
                                            i7 = iD19;
                                            if (dVarD0.isNull(i7)) {
                                                i8 = iD20;
                                                if (dVarD0.isNull(i8)) {
                                                    i9 = iD21;
                                                    if (dVarD0.isNull(i9)) {
                                                        i10 = iD22;
                                                        if (dVarD0.isNull(i10)) {
                                                            i11 = iD23;
                                                            if (dVarD0.isNull(i11)) {
                                                                i12 = iD24;
                                                                if (dVarD0.isNull(i12)) {
                                                                    i13 = iD25;
                                                                    if (!dVarD0.isNull(i13)) {
                                                                        itineraryFacilityItemEntity = null;
                                                                    }
                                                                    strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                                                    if (strR1 != null) {
                                                                        Object value = MapsKt.getValue(aVar, strR1);
                                                                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                                                        linkedHashSet = (Set) value;
                                                                    } else {
                                                                        linkedHashSet = new LinkedHashSet<>();
                                                                    }
                                                                    NDREItemWrapper nDREItemWrapper2 = new NDREItemWrapper();
                                                                    nDREItemWrapper2.setNdreItem(nDREItemEntity);
                                                                    nDREItemWrapper2.setItineraryItem(itineraryItemEntity);
                                                                    nDREItemWrapper2.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                    nDREItemWrapper2.setGuests(linkedHashSet);
                                                                    nDREItemWrapper = nDREItemWrapper2;
                                                                }
                                                                if (dVarD0.isNull(iD16)) {
                                                                    strR2 = null;
                                                                } else {
                                                                    strR2 = dVarD0.R1(iD16);
                                                                }
                                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                                if (dVarD0.isNull(i5)) {
                                                                    strR3 = null;
                                                                } else {
                                                                    strR3 = dVarD0.R1(i5);
                                                                }
                                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                                if (dVarD0.isNull(i6)) {
                                                                    strR4 = null;
                                                                } else {
                                                                    strR4 = dVarD0.R1(i6);
                                                                }
                                                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                                                if (dVarD0.isNull(i7)) {
                                                                    strR5 = null;
                                                                } else {
                                                                    strR5 = dVarD0.R1(i7);
                                                                }
                                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                                if (dVarD0.isNull(i8)) {
                                                                    strR6 = null;
                                                                } else {
                                                                    strR6 = dVarD0.R1(i8);
                                                                }
                                                                itineraryFacilityItemEntity.setLand(strR6);
                                                                if (dVarD0.isNull(i9)) {
                                                                    strR7 = null;
                                                                } else {
                                                                    strR7 = dVarD0.R1(i9);
                                                                }
                                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                                if (dVarD0.isNull(i10)) {
                                                                    strR8 = null;
                                                                } else {
                                                                    strR8 = dVarD0.R1(i10);
                                                                }
                                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                                if (dVarD0.isNull(i11)) {
                                                                    strR9 = null;
                                                                } else {
                                                                    strR9 = dVarD0.R1(i11);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                if (dVarD0.isNull(i12)) {
                                                                    strR10 = null;
                                                                } else {
                                                                    strR10 = dVarD0.R1(i12);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                if (dVarD0.isNull(i13)) {
                                                                    strR11 = null;
                                                                } else {
                                                                    strR11 = dVarD0.R1(i13);
                                                                }
                                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                                                if (strR1 != null) {
                                                                    Object value2 = MapsKt.getValue(aVar, strR1);
                                                                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                                                    linkedHashSet = (Set) value2;
                                                                } else {
                                                                    linkedHashSet = new LinkedHashSet<>();
                                                                }
                                                                NDREItemWrapper nDREItemWrapper3 = new NDREItemWrapper();
                                                                nDREItemWrapper3.setNdreItem(nDREItemEntity);
                                                                nDREItemWrapper3.setItineraryItem(itineraryItemEntity);
                                                                nDREItemWrapper3.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                nDREItemWrapper3.setGuests(linkedHashSet);
                                                                nDREItemWrapper = nDREItemWrapper3;
                                                            }
                                                            i13 = iD25;
                                                            if (dVarD0.isNull(iD16)) {
                                                                strR2 = null;
                                                            } else {
                                                                strR2 = dVarD0.R1(iD16);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                            if (dVarD0.isNull(i5)) {
                                                                strR3 = null;
                                                            } else {
                                                                strR3 = dVarD0.R1(i5);
                                                            }
                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                            if (dVarD0.isNull(i6)) {
                                                                strR4 = null;
                                                            } else {
                                                                strR4 = dVarD0.R1(i6);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                                            if (dVarD0.isNull(i7)) {
                                                                strR5 = null;
                                                            } else {
                                                                strR5 = dVarD0.R1(i7);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                            if (dVarD0.isNull(i8)) {
                                                                strR6 = null;
                                                            } else {
                                                                strR6 = dVarD0.R1(i8);
                                                            }
                                                            itineraryFacilityItemEntity.setLand(strR6);
                                                            if (dVarD0.isNull(i9)) {
                                                                strR7 = null;
                                                            } else {
                                                                strR7 = dVarD0.R1(i9);
                                                            }
                                                            itineraryFacilityItemEntity.setLocation(strR7);
                                                            if (dVarD0.isNull(i10)) {
                                                                strR8 = null;
                                                            } else {
                                                                strR8 = dVarD0.R1(i10);
                                                            }
                                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                                            if (dVarD0.isNull(i11)) {
                                                                strR9 = null;
                                                            } else {
                                                                strR9 = dVarD0.R1(i11);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                            if (dVarD0.isNull(i12)) {
                                                                strR10 = null;
                                                            } else {
                                                                strR10 = dVarD0.R1(i12);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                            if (dVarD0.isNull(i13)) {
                                                                strR11 = null;
                                                            } else {
                                                                strR11 = dVarD0.R1(i13);
                                                            }
                                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                                            strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                                            if (strR1 != null) {
                                                                Object value3 = MapsKt.getValue(aVar, strR1);
                                                                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                                                linkedHashSet = (Set) value3;
                                                            } else {
                                                                linkedHashSet = new LinkedHashSet<>();
                                                            }
                                                            NDREItemWrapper nDREItemWrapper4 = new NDREItemWrapper();
                                                            nDREItemWrapper4.setNdreItem(nDREItemEntity);
                                                            nDREItemWrapper4.setItineraryItem(itineraryItemEntity);
                                                            nDREItemWrapper4.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                            nDREItemWrapper4.setGuests(linkedHashSet);
                                                            nDREItemWrapper = nDREItemWrapper4;
                                                        }
                                                        i12 = iD24;
                                                        i13 = iD25;
                                                        if (dVarD0.isNull(iD16)) {
                                                            strR2 = null;
                                                        } else {
                                                            strR2 = dVarD0.R1(iD16);
                                                        }
                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                                        if (dVarD0.isNull(i5)) {
                                                            strR3 = null;
                                                        } else {
                                                            strR3 = dVarD0.R1(i5);
                                                        }
                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                        if (dVarD0.isNull(i6)) {
                                                            strR4 = null;
                                                        } else {
                                                            strR4 = dVarD0.R1(i6);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                                        if (dVarD0.isNull(i7)) {
                                                            strR5 = null;
                                                        } else {
                                                            strR5 = dVarD0.R1(i7);
                                                        }
                                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                        if (dVarD0.isNull(i8)) {
                                                            strR6 = null;
                                                        } else {
                                                            strR6 = dVarD0.R1(i8);
                                                        }
                                                        itineraryFacilityItemEntity.setLand(strR6);
                                                        if (dVarD0.isNull(i9)) {
                                                            strR7 = null;
                                                        } else {
                                                            strR7 = dVarD0.R1(i9);
                                                        }
                                                        itineraryFacilityItemEntity.setLocation(strR7);
                                                        if (dVarD0.isNull(i10)) {
                                                            strR8 = null;
                                                        } else {
                                                            strR8 = dVarD0.R1(i10);
                                                        }
                                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                                        if (dVarD0.isNull(i11)) {
                                                            strR9 = null;
                                                        } else {
                                                            strR9 = dVarD0.R1(i11);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                        if (dVarD0.isNull(i12)) {
                                                            strR10 = null;
                                                        } else {
                                                            strR10 = dVarD0.R1(i12);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                        if (dVarD0.isNull(i13)) {
                                                            strR11 = null;
                                                        } else {
                                                            strR11 = dVarD0.R1(i13);
                                                        }
                                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                                        strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                                        if (strR1 != null) {
                                                            Object value4 = MapsKt.getValue(aVar, strR1);
                                                            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                                            linkedHashSet = (Set) value4;
                                                        } else {
                                                            linkedHashSet = new LinkedHashSet<>();
                                                        }
                                                        NDREItemWrapper nDREItemWrapper5 = new NDREItemWrapper();
                                                        nDREItemWrapper5.setNdreItem(nDREItemEntity);
                                                        nDREItemWrapper5.setItineraryItem(itineraryItemEntity);
                                                        nDREItemWrapper5.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                        nDREItemWrapper5.setGuests(linkedHashSet);
                                                        nDREItemWrapper = nDREItemWrapper5;
                                                    }
                                                    i11 = iD23;
                                                    i12 = iD24;
                                                    i13 = iD25;
                                                    if (dVarD0.isNull(iD16)) {
                                                        strR2 = null;
                                                    } else {
                                                        strR2 = dVarD0.R1(iD16);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(i5)) {
                                                        strR3 = null;
                                                    } else {
                                                        strR3 = dVarD0.R1(i5);
                                                    }
                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                    if (dVarD0.isNull(i6)) {
                                                        strR4 = null;
                                                    } else {
                                                        strR4 = dVarD0.R1(i6);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                                    if (dVarD0.isNull(i7)) {
                                                        strR5 = null;
                                                    } else {
                                                        strR5 = dVarD0.R1(i7);
                                                    }
                                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                    if (dVarD0.isNull(i8)) {
                                                        strR6 = null;
                                                    } else {
                                                        strR6 = dVarD0.R1(i8);
                                                    }
                                                    itineraryFacilityItemEntity.setLand(strR6);
                                                    if (dVarD0.isNull(i9)) {
                                                        strR7 = null;
                                                    } else {
                                                        strR7 = dVarD0.R1(i9);
                                                    }
                                                    itineraryFacilityItemEntity.setLocation(strR7);
                                                    if (dVarD0.isNull(i10)) {
                                                        strR8 = null;
                                                    } else {
                                                        strR8 = dVarD0.R1(i10);
                                                    }
                                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                                    if (dVarD0.isNull(i11)) {
                                                        strR9 = null;
                                                    } else {
                                                        strR9 = dVarD0.R1(i11);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                    if (dVarD0.isNull(i12)) {
                                                        strR10 = null;
                                                    } else {
                                                        strR10 = dVarD0.R1(i12);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                    if (dVarD0.isNull(i13)) {
                                                        strR11 = null;
                                                    } else {
                                                        strR11 = dVarD0.R1(i13);
                                                    }
                                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                                    strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                                    if (strR1 != null) {
                                                        Object value5 = MapsKt.getValue(aVar, strR1);
                                                        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                                        linkedHashSet = (Set) value5;
                                                    } else {
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NDREItemWrapper nDREItemWrapper6 = new NDREItemWrapper();
                                                    nDREItemWrapper6.setNdreItem(nDREItemEntity);
                                                    nDREItemWrapper6.setItineraryItem(itineraryItemEntity);
                                                    nDREItemWrapper6.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nDREItemWrapper6.setGuests(linkedHashSet);
                                                    nDREItemWrapper = nDREItemWrapper6;
                                                }
                                                i10 = iD22;
                                                i11 = iD23;
                                                i12 = iD24;
                                                i13 = iD25;
                                                if (dVarD0.isNull(iD16)) {
                                                    strR2 = null;
                                                } else {
                                                    strR2 = dVarD0.R1(iD16);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                                                if (dVarD0.isNull(i5)) {
                                                    strR3 = null;
                                                } else {
                                                    strR3 = dVarD0.R1(i5);
                                                }
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                if (dVarD0.isNull(i6)) {
                                                    strR4 = null;
                                                } else {
                                                    strR4 = dVarD0.R1(i6);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                                if (dVarD0.isNull(i7)) {
                                                    strR5 = null;
                                                } else {
                                                    strR5 = dVarD0.R1(i7);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                if (dVarD0.isNull(i8)) {
                                                    strR6 = null;
                                                } else {
                                                    strR6 = dVarD0.R1(i8);
                                                }
                                                itineraryFacilityItemEntity.setLand(strR6);
                                                if (dVarD0.isNull(i9)) {
                                                    strR7 = null;
                                                } else {
                                                    strR7 = dVarD0.R1(i9);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                if (dVarD0.isNull(i10)) {
                                                    strR8 = null;
                                                } else {
                                                    strR8 = dVarD0.R1(i10);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                if (dVarD0.isNull(i11)) {
                                                    strR9 = null;
                                                } else {
                                                    strR9 = dVarD0.R1(i11);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                if (dVarD0.isNull(i12)) {
                                                    strR10 = null;
                                                } else {
                                                    strR10 = dVarD0.R1(i12);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                if (dVarD0.isNull(i13)) {
                                                    strR11 = null;
                                                } else {
                                                    strR11 = dVarD0.R1(i13);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                                if (strR1 != null) {
                                                    Object value6 = MapsKt.getValue(aVar, strR1);
                                                    Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                                                    linkedHashSet = (Set) value6;
                                                } else {
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NDREItemWrapper nDREItemWrapper7 = new NDREItemWrapper();
                                                nDREItemWrapper7.setNdreItem(nDREItemEntity);
                                                nDREItemWrapper7.setItineraryItem(itineraryItemEntity);
                                                nDREItemWrapper7.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nDREItemWrapper7.setGuests(linkedHashSet);
                                                nDREItemWrapper = nDREItemWrapper7;
                                            }
                                            i9 = iD21;
                                            i10 = iD22;
                                            i11 = iD23;
                                            i12 = iD24;
                                            i13 = iD25;
                                            if (dVarD0.isNull(iD16)) {
                                                strR2 = null;
                                            } else {
                                                strR2 = dVarD0.R1(iD16);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(i5)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(i5);
                                            }
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                            if (dVarD0.isNull(i6)) {
                                                strR4 = null;
                                            } else {
                                                strR4 = dVarD0.R1(i6);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                            if (dVarD0.isNull(i7)) {
                                                strR5 = null;
                                            } else {
                                                strR5 = dVarD0.R1(i7);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                            if (dVarD0.isNull(i8)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i8);
                                            }
                                            itineraryFacilityItemEntity.setLand(strR6);
                                            if (dVarD0.isNull(i9)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i9);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strR7);
                                            if (dVarD0.isNull(i10)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i10);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                            if (dVarD0.isNull(i11)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i11);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                            if (dVarD0.isNull(i12)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i12);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                            if (dVarD0.isNull(i13)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i13);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                            strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                            if (strR1 != null) {
                                                Object value7 = MapsKt.getValue(aVar, strR1);
                                                Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                                                linkedHashSet = (Set) value7;
                                            } else {
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NDREItemWrapper nDREItemWrapper8 = new NDREItemWrapper();
                                            nDREItemWrapper8.setNdreItem(nDREItemEntity);
                                            nDREItemWrapper8.setItineraryItem(itineraryItemEntity);
                                            nDREItemWrapper8.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nDREItemWrapper8.setGuests(linkedHashSet);
                                            nDREItemWrapper = nDREItemWrapper8;
                                        }
                                        i8 = iD20;
                                        i9 = iD21;
                                        i10 = iD22;
                                        i11 = iD23;
                                        i12 = iD24;
                                        i13 = iD25;
                                        if (dVarD0.isNull(iD16)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(iD16);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i5)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i5);
                                        }
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                        if (dVarD0.isNull(i6)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(i6);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                        if (dVarD0.isNull(i7)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(i7);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                        if (dVarD0.isNull(i8)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i8);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i9)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i9);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i10)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i10);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i11)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i11);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i12)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i12);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i13)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i13);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                        if (strR1 != null) {
                                            Object value8 = MapsKt.getValue(aVar, strR1);
                                            Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                                            linkedHashSet = (Set) value8;
                                        } else {
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NDREItemWrapper nDREItemWrapper9 = new NDREItemWrapper();
                                        nDREItemWrapper9.setNdreItem(nDREItemEntity);
                                        nDREItemWrapper9.setItineraryItem(itineraryItemEntity);
                                        nDREItemWrapper9.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nDREItemWrapper9.setGuests(linkedHashSet);
                                        nDREItemWrapper = nDREItemWrapper9;
                                    }
                                    i7 = iD19;
                                    i8 = iD20;
                                    i9 = iD21;
                                    i10 = iD22;
                                    i11 = iD23;
                                    i12 = iD24;
                                    i13 = iD25;
                                    if (dVarD0.isNull(iD16)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(iD16);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper9 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper9, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i5)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i5);
                                    }
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper9, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                    if (dVarD0.isNull(i6)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(i6);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                    if (dVarD0.isNull(i7)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(i7);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                    if (dVarD0.isNull(i8)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i8);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i9)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i9);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i10)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i10);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i11)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i11);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i12)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i12);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i13)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i13);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                    if (strR1 != null) {
                                        Object value9 = MapsKt.getValue(aVar, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                                        linkedHashSet = (Set) value9;
                                    } else {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NDREItemWrapper nDREItemWrapper10 = new NDREItemWrapper();
                                    nDREItemWrapper10.setNdreItem(nDREItemEntity);
                                    nDREItemWrapper10.setItineraryItem(itineraryItemEntity);
                                    nDREItemWrapper10.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nDREItemWrapper10.setGuests(linkedHashSet);
                                    nDREItemWrapper = nDREItemWrapper10;
                                } else {
                                    i5 = iD17;
                                }
                                i6 = iD18;
                                i7 = iD19;
                                i8 = iD20;
                                i9 = iD21;
                                i10 = iD22;
                                i11 = iD23;
                                i12 = iD24;
                                i13 = iD25;
                                if (dVarD0.isNull(iD16)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(iD16);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper10 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper10, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i5)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(i5);
                                }
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper10, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                if (dVarD0.isNull(i6)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(i6);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                if (dVarD0.isNull(i7)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(i7);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                if (dVarD0.isNull(i8)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i8);
                                }
                                itineraryFacilityItemEntity.setLand(strR6);
                                if (dVarD0.isNull(i9)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i9);
                                }
                                itineraryFacilityItemEntity.setLocation(strR7);
                                if (dVarD0.isNull(i10)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i10);
                                }
                                itineraryFacilityItemEntity.setResortArea(strR8);
                                if (dVarD0.isNull(i11)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i11);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                if (dVarD0.isNull(i12)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i12);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                if (dVarD0.isNull(i13)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i13);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                if (strR1 != null) {
                                    Object value10 = MapsKt.getValue(aVar, strR1);
                                    Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                                    linkedHashSet = (Set) value10;
                                } else {
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                NDREItemWrapper nDREItemWrapper11 = new NDREItemWrapper();
                                nDREItemWrapper11.setNdreItem(nDREItemEntity);
                                nDREItemWrapper11.setItineraryItem(itineraryItemEntity);
                                nDREItemWrapper11.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                nDREItemWrapper11.setGuests(linkedHashSet);
                                nDREItemWrapper = nDREItemWrapper11;
                            }
                        } else {
                            i = iD14;
                        }
                        i2 = iD15;
                    } else {
                        i = iD14;
                        i2 = iD15;
                        i3 = i15;
                    }
                } else {
                    i = iD14;
                    i2 = iD15;
                    i3 = i15;
                    i4 = i14;
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper11 = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4));
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper11, "stringToSecurityStringWrapper(...)");
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper11, CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5)));
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6)));
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(dVarD0.isNull(iD7) ? null : dVarD0.R1(iD7)));
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8)));
                itineraryItemEntity.setType(dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9));
                itineraryItemEntity.setManageable(((int) dVarD0.getLong(iD10)) != 0);
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(iD11) ? null : dVarD0.R1(iD11)));
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(i4) ? null : dVarD0.R1(i4)));
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(dVarD0.isNull(i3) ? null : dVarD0.R1(i3)));
                itineraryItemEntity.setAsset(dVarD0.isNull(i) ? null : dVarD0.R1(i));
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(dVarD0.isNull(i2) ? null : dVarD0.R1(i2)));
                if (dVarD0.isNull(iD16)) {
                    i5 = iD17;
                    if (dVarD0.isNull(i5)) {
                        i6 = iD18;
                        if (dVarD0.isNull(i6)) {
                            i7 = iD19;
                            if (dVarD0.isNull(i7)) {
                                i8 = iD20;
                                if (dVarD0.isNull(i8)) {
                                    i9 = iD21;
                                    if (dVarD0.isNull(i9)) {
                                        i10 = iD22;
                                        if (dVarD0.isNull(i10)) {
                                            i11 = iD23;
                                            if (dVarD0.isNull(i11)) {
                                                i12 = iD24;
                                                if (dVarD0.isNull(i12)) {
                                                    i13 = iD25;
                                                    if (!dVarD0.isNull(i13)) {
                                                        itineraryFacilityItemEntity = null;
                                                    }
                                                    strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                                    if (strR1 != null) {
                                                        Object value11 = MapsKt.getValue(aVar, strR1);
                                                        Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                                                        linkedHashSet = (Set) value11;
                                                    } else {
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    NDREItemWrapper nDREItemWrapper12 = new NDREItemWrapper();
                                                    nDREItemWrapper12.setNdreItem(nDREItemEntity);
                                                    nDREItemWrapper12.setItineraryItem(itineraryItemEntity);
                                                    nDREItemWrapper12.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    nDREItemWrapper12.setGuests(linkedHashSet);
                                                    nDREItemWrapper = nDREItemWrapper12;
                                                }
                                                if (dVarD0.isNull(iD16)) {
                                                    strR2 = null;
                                                } else {
                                                    strR2 = dVarD0.R1(iD16);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper12 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper12, "stringToSecurityStringWrapper(...)");
                                                if (dVarD0.isNull(i5)) {
                                                    strR3 = null;
                                                } else {
                                                    strR3 = dVarD0.R1(i5);
                                                }
                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper12, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                if (dVarD0.isNull(i6)) {
                                                    strR4 = null;
                                                } else {
                                                    strR4 = dVarD0.R1(i6);
                                                }
                                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                                if (dVarD0.isNull(i7)) {
                                                    strR5 = null;
                                                } else {
                                                    strR5 = dVarD0.R1(i7);
                                                }
                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                if (dVarD0.isNull(i8)) {
                                                    strR6 = null;
                                                } else {
                                                    strR6 = dVarD0.R1(i8);
                                                }
                                                itineraryFacilityItemEntity.setLand(strR6);
                                                if (dVarD0.isNull(i9)) {
                                                    strR7 = null;
                                                } else {
                                                    strR7 = dVarD0.R1(i9);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                if (dVarD0.isNull(i10)) {
                                                    strR8 = null;
                                                } else {
                                                    strR8 = dVarD0.R1(i10);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                if (dVarD0.isNull(i11)) {
                                                    strR9 = null;
                                                } else {
                                                    strR9 = dVarD0.R1(i11);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                if (dVarD0.isNull(i12)) {
                                                    strR10 = null;
                                                } else {
                                                    strR10 = dVarD0.R1(i12);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                if (dVarD0.isNull(i13)) {
                                                    strR11 = null;
                                                } else {
                                                    strR11 = dVarD0.R1(i13);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                                if (strR1 != null) {
                                                    Object value12 = MapsKt.getValue(aVar, strR1);
                                                    Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                                                    linkedHashSet = (Set) value12;
                                                } else {
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                NDREItemWrapper nDREItemWrapper13 = new NDREItemWrapper();
                                                nDREItemWrapper13.setNdreItem(nDREItemEntity);
                                                nDREItemWrapper13.setItineraryItem(itineraryItemEntity);
                                                nDREItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                nDREItemWrapper13.setGuests(linkedHashSet);
                                                nDREItemWrapper = nDREItemWrapper13;
                                            }
                                            i13 = iD25;
                                            if (dVarD0.isNull(iD16)) {
                                                strR2 = null;
                                            } else {
                                                strR2 = dVarD0.R1(iD16);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper13 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper13, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(i5)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(i5);
                                            }
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper13, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                            if (dVarD0.isNull(i6)) {
                                                strR4 = null;
                                            } else {
                                                strR4 = dVarD0.R1(i6);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                            if (dVarD0.isNull(i7)) {
                                                strR5 = null;
                                            } else {
                                                strR5 = dVarD0.R1(i7);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                            if (dVarD0.isNull(i8)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i8);
                                            }
                                            itineraryFacilityItemEntity.setLand(strR6);
                                            if (dVarD0.isNull(i9)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i9);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strR7);
                                            if (dVarD0.isNull(i10)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i10);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                            if (dVarD0.isNull(i11)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i11);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                            if (dVarD0.isNull(i12)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i12);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                            if (dVarD0.isNull(i13)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i13);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                            strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                            if (strR1 != null) {
                                                Object value13 = MapsKt.getValue(aVar, strR1);
                                                Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                                                linkedHashSet = (Set) value13;
                                            } else {
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            NDREItemWrapper nDREItemWrapper14 = new NDREItemWrapper();
                                            nDREItemWrapper14.setNdreItem(nDREItemEntity);
                                            nDREItemWrapper14.setItineraryItem(itineraryItemEntity);
                                            nDREItemWrapper14.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            nDREItemWrapper14.setGuests(linkedHashSet);
                                            nDREItemWrapper = nDREItemWrapper14;
                                        }
                                        i12 = iD24;
                                        i13 = iD25;
                                        if (dVarD0.isNull(iD16)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(iD16);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper14 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper14, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i5)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i5);
                                        }
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper14, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                        if (dVarD0.isNull(i6)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(i6);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                        if (dVarD0.isNull(i7)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(i7);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                        if (dVarD0.isNull(i8)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i8);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i9)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i9);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i10)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i10);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i11)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i11);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i12)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i12);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i13)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i13);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                        if (strR1 != null) {
                                            Object value14 = MapsKt.getValue(aVar, strR1);
                                            Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                                            linkedHashSet = (Set) value14;
                                        } else {
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        NDREItemWrapper nDREItemWrapper15 = new NDREItemWrapper();
                                        nDREItemWrapper15.setNdreItem(nDREItemEntity);
                                        nDREItemWrapper15.setItineraryItem(itineraryItemEntity);
                                        nDREItemWrapper15.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        nDREItemWrapper15.setGuests(linkedHashSet);
                                        nDREItemWrapper = nDREItemWrapper15;
                                    }
                                    i11 = iD23;
                                    i12 = iD24;
                                    i13 = iD25;
                                    if (dVarD0.isNull(iD16)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(iD16);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper15 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper15, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i5)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i5);
                                    }
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper15, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                    if (dVarD0.isNull(i6)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(i6);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                    if (dVarD0.isNull(i7)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(i7);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                    if (dVarD0.isNull(i8)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i8);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i9)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i9);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i10)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i10);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i11)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i11);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i12)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i12);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i13)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i13);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                    if (strR1 != null) {
                                        Object value15 = MapsKt.getValue(aVar, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                                        linkedHashSet = (Set) value15;
                                    } else {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    NDREItemWrapper nDREItemWrapper16 = new NDREItemWrapper();
                                    nDREItemWrapper16.setNdreItem(nDREItemEntity);
                                    nDREItemWrapper16.setItineraryItem(itineraryItemEntity);
                                    nDREItemWrapper16.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    nDREItemWrapper16.setGuests(linkedHashSet);
                                    nDREItemWrapper = nDREItemWrapper16;
                                }
                                i10 = iD22;
                                i11 = iD23;
                                i12 = iD24;
                                i13 = iD25;
                                if (dVarD0.isNull(iD16)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(iD16);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper16 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper16, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i5)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(i5);
                                }
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper16, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                if (dVarD0.isNull(i6)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(i6);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                if (dVarD0.isNull(i7)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(i7);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                if (dVarD0.isNull(i8)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i8);
                                }
                                itineraryFacilityItemEntity.setLand(strR6);
                                if (dVarD0.isNull(i9)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i9);
                                }
                                itineraryFacilityItemEntity.setLocation(strR7);
                                if (dVarD0.isNull(i10)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i10);
                                }
                                itineraryFacilityItemEntity.setResortArea(strR8);
                                if (dVarD0.isNull(i11)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i11);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                if (dVarD0.isNull(i12)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i12);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                if (dVarD0.isNull(i13)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i13);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                                if (strR1 != null) {
                                    Object value16 = MapsKt.getValue(aVar, strR1);
                                    Intrinsics.checkNotNullExpressionValue(value16, "getValue(...)");
                                    linkedHashSet = (Set) value16;
                                } else {
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                NDREItemWrapper nDREItemWrapper17 = new NDREItemWrapper();
                                nDREItemWrapper17.setNdreItem(nDREItemEntity);
                                nDREItemWrapper17.setItineraryItem(itineraryItemEntity);
                                nDREItemWrapper17.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                nDREItemWrapper17.setGuests(linkedHashSet);
                                nDREItemWrapper = nDREItemWrapper17;
                            }
                            i9 = iD21;
                            i10 = iD22;
                            i11 = iD23;
                            i12 = iD24;
                            i13 = iD25;
                            if (dVarD0.isNull(iD16)) {
                                strR2 = null;
                            } else {
                                strR2 = dVarD0.R1(iD16);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper17 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper17, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(i5)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(i5);
                            }
                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper17, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                            if (dVarD0.isNull(i6)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(i6);
                            }
                            itineraryFacilityItemEntity.setFacilityName(strR4);
                            if (dVarD0.isNull(i7)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(i7);
                            }
                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                            if (dVarD0.isNull(i8)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(i8);
                            }
                            itineraryFacilityItemEntity.setLand(strR6);
                            if (dVarD0.isNull(i9)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i9);
                            }
                            itineraryFacilityItemEntity.setLocation(strR7);
                            if (dVarD0.isNull(i10)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i10);
                            }
                            itineraryFacilityItemEntity.setResortArea(strR8);
                            if (dVarD0.isNull(i11)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i11);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                            if (dVarD0.isNull(i12)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i12);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                            if (dVarD0.isNull(i13)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i13);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strR11);
                            strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                            if (strR1 != null) {
                                Object value17 = MapsKt.getValue(aVar, strR1);
                                Intrinsics.checkNotNullExpressionValue(value17, "getValue(...)");
                                linkedHashSet = (Set) value17;
                            } else {
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            NDREItemWrapper nDREItemWrapper18 = new NDREItemWrapper();
                            nDREItemWrapper18.setNdreItem(nDREItemEntity);
                            nDREItemWrapper18.setItineraryItem(itineraryItemEntity);
                            nDREItemWrapper18.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            nDREItemWrapper18.setGuests(linkedHashSet);
                            nDREItemWrapper = nDREItemWrapper18;
                        }
                        i8 = iD20;
                        i9 = iD21;
                        i10 = iD22;
                        i11 = iD23;
                        i12 = iD24;
                        i13 = iD25;
                        if (dVarD0.isNull(iD16)) {
                            strR2 = null;
                        } else {
                            strR2 = dVarD0.R1(iD16);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper18 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper18, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(i5)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(i5);
                        }
                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper18, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                        if (dVarD0.isNull(i6)) {
                            strR4 = null;
                        } else {
                            strR4 = dVarD0.R1(i6);
                        }
                        itineraryFacilityItemEntity.setFacilityName(strR4);
                        if (dVarD0.isNull(i7)) {
                            strR5 = null;
                        } else {
                            strR5 = dVarD0.R1(i7);
                        }
                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                        if (dVarD0.isNull(i8)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(i8);
                        }
                        itineraryFacilityItemEntity.setLand(strR6);
                        if (dVarD0.isNull(i9)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(i9);
                        }
                        itineraryFacilityItemEntity.setLocation(strR7);
                        if (dVarD0.isNull(i10)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(i10);
                        }
                        itineraryFacilityItemEntity.setResortArea(strR8);
                        if (dVarD0.isNull(i11)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(i11);
                        }
                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                        if (dVarD0.isNull(i12)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(i12);
                        }
                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                        if (dVarD0.isNull(i13)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(i13);
                        }
                        itineraryFacilityItemEntity.setDineEvent(strR11);
                        strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                        if (strR1 != null) {
                            Object value18 = MapsKt.getValue(aVar, strR1);
                            Intrinsics.checkNotNullExpressionValue(value18, "getValue(...)");
                            linkedHashSet = (Set) value18;
                        } else {
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        NDREItemWrapper nDREItemWrapper19 = new NDREItemWrapper();
                        nDREItemWrapper19.setNdreItem(nDREItemEntity);
                        nDREItemWrapper19.setItineraryItem(itineraryItemEntity);
                        nDREItemWrapper19.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        nDREItemWrapper19.setGuests(linkedHashSet);
                        nDREItemWrapper = nDREItemWrapper19;
                    }
                    i7 = iD19;
                    i8 = iD20;
                    i9 = iD21;
                    i10 = iD22;
                    i11 = iD23;
                    i12 = iD24;
                    i13 = iD25;
                    if (dVarD0.isNull(iD16)) {
                        strR2 = null;
                    } else {
                        strR2 = dVarD0.R1(iD16);
                    }
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper19 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper19, "stringToSecurityStringWrapper(...)");
                    if (dVarD0.isNull(i5)) {
                        strR3 = null;
                    } else {
                        strR3 = dVarD0.R1(i5);
                    }
                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper19, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                    if (dVarD0.isNull(i6)) {
                        strR4 = null;
                    } else {
                        strR4 = dVarD0.R1(i6);
                    }
                    itineraryFacilityItemEntity.setFacilityName(strR4);
                    if (dVarD0.isNull(i7)) {
                        strR5 = null;
                    } else {
                        strR5 = dVarD0.R1(i7);
                    }
                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                    if (dVarD0.isNull(i8)) {
                        strR6 = null;
                    } else {
                        strR6 = dVarD0.R1(i8);
                    }
                    itineraryFacilityItemEntity.setLand(strR6);
                    if (dVarD0.isNull(i9)) {
                        strR7 = null;
                    } else {
                        strR7 = dVarD0.R1(i9);
                    }
                    itineraryFacilityItemEntity.setLocation(strR7);
                    if (dVarD0.isNull(i10)) {
                        strR8 = null;
                    } else {
                        strR8 = dVarD0.R1(i10);
                    }
                    itineraryFacilityItemEntity.setResortArea(strR8);
                    if (dVarD0.isNull(i11)) {
                        strR9 = null;
                    } else {
                        strR9 = dVarD0.R1(i11);
                    }
                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                    if (dVarD0.isNull(i12)) {
                        strR10 = null;
                    } else {
                        strR10 = dVarD0.R1(i12);
                    }
                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                    if (dVarD0.isNull(i13)) {
                        strR11 = null;
                    } else {
                        strR11 = dVarD0.R1(i13);
                    }
                    itineraryFacilityItemEntity.setDineEvent(strR11);
                    strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                    if (strR1 != null) {
                        Object value19 = MapsKt.getValue(aVar, strR1);
                        Intrinsics.checkNotNullExpressionValue(value19, "getValue(...)");
                        linkedHashSet = (Set) value19;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    NDREItemWrapper nDREItemWrapper110 = new NDREItemWrapper();
                    nDREItemWrapper110.setNdreItem(nDREItemEntity);
                    nDREItemWrapper110.setItineraryItem(itineraryItemEntity);
                    nDREItemWrapper110.setItineraryFacilityItem(itineraryFacilityItemEntity);
                    nDREItemWrapper110.setGuests(linkedHashSet);
                    nDREItemWrapper = nDREItemWrapper110;
                } else {
                    i5 = iD17;
                }
                i6 = iD18;
                i7 = iD19;
                i8 = iD20;
                i9 = iD21;
                i10 = iD22;
                i11 = iD23;
                i12 = iD24;
                i13 = iD25;
                if (dVarD0.isNull(iD16)) {
                    strR2 = null;
                } else {
                    strR2 = dVarD0.R1(iD16);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper110 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper110, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(i5)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(i5);
                }
                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper110, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                if (dVarD0.isNull(i6)) {
                    strR4 = null;
                } else {
                    strR4 = dVarD0.R1(i6);
                }
                itineraryFacilityItemEntity.setFacilityName(strR4);
                if (dVarD0.isNull(i7)) {
                    strR5 = null;
                } else {
                    strR5 = dVarD0.R1(i7);
                }
                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                if (dVarD0.isNull(i8)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(i8);
                }
                itineraryFacilityItemEntity.setLand(strR6);
                if (dVarD0.isNull(i9)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i9);
                }
                itineraryFacilityItemEntity.setLocation(strR7);
                if (dVarD0.isNull(i10)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i10);
                }
                itineraryFacilityItemEntity.setResortArea(strR8);
                if (dVarD0.isNull(i11)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(i11);
                }
                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                if (dVarD0.isNull(i12)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(i12);
                }
                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                if (dVarD0.isNull(i13)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(i13);
                }
                itineraryFacilityItemEntity.setDineEvent(strR11);
                strR1 = dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4);
                if (strR1 != null) {
                    Object value110 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value110, "getValue(...)");
                    linkedHashSet = (Set) value110;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                NDREItemWrapper nDREItemWrapper111 = new NDREItemWrapper();
                nDREItemWrapper111.setNdreItem(nDREItemEntity);
                nDREItemWrapper111.setItineraryItem(itineraryItemEntity);
                nDREItemWrapper111.setItineraryFacilityItem(itineraryFacilityItemEntity);
                nDREItemWrapper111.setGuests(linkedHashSet);
                nDREItemWrapper = nDREItemWrapper111;
            }
            return nDREItemWrapper;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertNDREItemEntity$lambda$0(NDREItemDao_Impl nDREItemDao_Impl, NDREItemEntity nDREItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        nDREItemDao_Impl.__insertAdapterOfNDREItemEntity.insert(bVar, nDREItemEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.NDREItemDao
    @Nullable
    public List<NDREItemWrapper> getAllNDREItems(@Nullable final SecurityStringWrapper swid, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM ndre_item INNER JOIN itinerary_item ON itinerary_item.id = ndre_item.itinerary_id INNER JOIN itinerary_facility_item ON itinerary_facility_item.facility_itinerary_id = ndre_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ?";
        return (List) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.f3
            public final Object invoke(Object obj) {
                return NDREItemDao_Impl.getAllNDREItems$lambda$0(str, swid, deleteStatus, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.NDREItemDao
    @Nullable
    public NDREItemWrapper getNDREItem(@Nullable final SecurityStringWrapper swid, @Nullable final SecurityStringWrapper itineraryId, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM ndre_item INNER JOIN itinerary_item ON itinerary_item.id = ndre_item.itinerary_id INNER JOIN itinerary_facility_item ON itinerary_facility_item.facility_itinerary_id = ndre_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? AND ndre_item.itinerary_id = ?";
        return (NDREItemWrapper) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.h3
            public final Object invoke(Object obj) {
                return NDREItemDao_Impl.getNDREItem$lambda$0(str, swid, deleteStatus, itineraryId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.NDREItemDao
    public void insertNDREItemEntity(@Nullable final NDREItemEntity diningItemEntity) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.g3
            public final Object invoke(Object obj) {
                return NDREItemDao_Impl.insertNDREItemEntity$lambda$0(this.a, diningItemEntity, (q9.b) obj);
            }
        });
    }
}
