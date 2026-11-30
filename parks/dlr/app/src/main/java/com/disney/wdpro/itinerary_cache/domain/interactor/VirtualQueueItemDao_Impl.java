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
import com.disney.wdpro.itinerary_cache.model.entity.VirtualQueueItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.model.util.VirtualQueueConverter;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.VirtualQueueItemWrapper;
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
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/VirtualQueueItemDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/VirtualQueueItemDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "_map", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GuestWrapper;", "__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper", "Landroidx/collection/b0;", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;", "__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryGuestWrapper;", "__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/VirtualQueueItemEntity;", "vqEntity", "insertVQItemEntity", "(Lcom/disney/wdpro/itinerary_cache/model/entity/VirtualQueueItemEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;", "deleteStatus", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/wrapper/VirtualQueueItemWrapper;", "getAllVQItems", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Ljava/util/List;", ItineraryCacheNewRelicUtils.ATTRIBUTE_ITINERARY_ID, "getVQItem", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/VirtualQueueItemWrapper;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfVirtualQueueItemEntity", "Landroidx/room/j;", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueItemDao_Impl implements VirtualQueueItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<VirtualQueueItemEntity> __insertAdapterOfVirtualQueueItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/VirtualQueueItemDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public VirtualQueueItemDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfVirtualQueueItemEntity = new androidx.room.j<VirtualQueueItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.VirtualQueueItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `virtual_queue_item` (`itinerary_id`,`boardingGroup`,`status`,`lineWaitTime`,`expectedSummoningTime`,`contentId`,`redeemWithBarcode`,`queueId`) VALUES (?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, VirtualQueueItemEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getItineraryId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String strBoardingGroupToString = VirtualQueueConverter.boardingGroupToString(entity.getBoardingGroup());
                if (strBoardingGroupToString == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, strBoardingGroupToString);
                }
                String strVirtualQueueStatusToString = VirtualQueueConverter.virtualQueueStatusToString(entity.getStatus());
                if (strVirtualQueueStatusToString == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, strVirtualQueueStatusToString);
                }
                statement.f(4, entity.getLineWaitTime());
                String expectedSummoningTime = entity.getExpectedSummoningTime();
                if (expectedSummoningTime == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, expectedSummoningTime);
                }
                String contentId = entity.getContentId();
                if (contentId == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, contentId);
                }
                statement.f(7, entity.isRedeemWithBarcode() ? 1L : 0L);
                String queueId = entity.getQueueId();
                if (queueId == null) {
                    statement.h(8);
                } else {
                    statement.U0(8, queueId);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.h5
                public final Object invoke(Object obj) {
                    return VirtualQueueItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(VirtualQueueItemDao_Impl virtualQueueItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        virtualQueueItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestIdentifierEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.k5
                public final Object invoke(Object obj) {
                    return VirtualQueueItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(VirtualQueueItemDao_Impl virtualQueueItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        virtualQueueItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestRelationshipEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.f5
                public final Object invoke(Object obj) {
                    return VirtualQueueItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(VirtualQueueItemDao_Impl virtualQueueItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        virtualQueueItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(bVar, aVar);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.g5
                public final Object invoke(Object obj) {
                    return VirtualQueueItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(VirtualQueueItemDao_Impl virtualQueueItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        virtualQueueItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<ItineraryGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.l() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.i5
                public final Object invoke(Object obj) {
                    return VirtualQueueItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(VirtualQueueItemDao_Impl virtualQueueItemDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        virtualQueueItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:120:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f6 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0308  */
    /* JADX WARN: Code duplicated, block: B:127:0x030d A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0323  */
    /* JADX WARN: Code duplicated, block: B:131:0x0326 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0337  */
    /* JADX WARN: Code duplicated, block: B:135:0x033a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:138:0x034b  */
    /* JADX WARN: Code duplicated, block: B:139:0x034e A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x035f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0362 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0372  */
    /* JADX WARN: Code duplicated, block: B:147:0x0374  */
    /* JADX WARN: Code duplicated, block: B:150:0x037e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0381 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0392  */
    /* JADX WARN: Code duplicated, block: B:155:0x0395 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:158:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:159:0x03a9 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:163:0x03bd A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:166:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:167:0x03cd A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03e0 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03e8 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03f2 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:177:0x03fc A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0406 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0410 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:183:0x041a A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0424 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:187:0x042e A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0438  */
    /* JADX WARN: Code duplicated, block: B:190:0x043a  */
    /* JADX WARN: Code duplicated, block: B:199:0x047f  */
    /* JADX WARN: Code duplicated, block: B:200:0x048c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0499  */
    /* JADX WARN: Code duplicated, block: B:204:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:206:0x04af A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:209:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:210:0x04c4 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:213:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:214:0x04dc A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:217:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:218:0x04ec A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:221:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:222:0x04fc A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0509  */
    /* JADX WARN: Code duplicated, block: B:226:0x050c A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0519  */
    /* JADX WARN: Code duplicated, block: B:230:0x051c A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0529  */
    /* JADX WARN: Code duplicated, block: B:234:0x052c A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0539  */
    /* JADX WARN: Code duplicated, block: B:238:0x053c A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0549  */
    /* JADX WARN: Code duplicated, block: B:242:0x054c A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0559  */
    /* JADX WARN: Code duplicated, block: B:247:0x055c A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:249:0x0562 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0572 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0109, B:16:0x0111, B:21:0x0123, B:23:0x0129, B:19:0x011c, B:25:0x013b, B:26:0x014c, B:28:0x0152, B:31:0x015a, B:33:0x0160, B:35:0x0166, B:37:0x016c, B:39:0x0172, B:41:0x0178, B:43:0x017e, B:76:0x0219, B:78:0x021f, B:80:0x0225, B:82:0x022b, B:84:0x0233, B:86:0x023b, B:88:0x0245, B:90:0x024f, B:92:0x0259, B:94:0x0263, B:96:0x026d, B:98:0x0277, B:118:0x02eb, B:123:0x02fb, B:128:0x0312, B:132:0x032a, B:136:0x033e, B:140:0x0352, B:144:0x0366, B:148:0x0375, B:152:0x0385, B:156:0x0399, B:160:0x03ad, B:164:0x03c1, B:168:0x03d1, B:169:0x03da, B:171:0x03e0, B:173:0x03e8, B:175:0x03f2, B:177:0x03fc, B:179:0x0406, B:181:0x0410, B:183:0x041a, B:185:0x0424, B:187:0x042e, B:202:0x04a4, B:207:0x04b4, B:211:0x04c8, B:215:0x04e0, B:219:0x04f0, B:223:0x0500, B:227:0x0510, B:231:0x0520, B:235:0x0530, B:239:0x0540, B:243:0x0550, B:244:0x0553, B:249:0x0562, B:251:0x057b, B:250:0x0572, B:247:0x055c, B:242:0x054c, B:238:0x053c, B:234:0x052c, B:230:0x051c, B:226:0x050c, B:222:0x04fc, B:218:0x04ec, B:214:0x04dc, B:210:0x04c4, B:206:0x04af, B:167:0x03cd, B:163:0x03bd, B:159:0x03a9, B:155:0x0395, B:151:0x0381, B:143:0x0362, B:139:0x034e, B:135:0x033a, B:131:0x0326, B:127:0x030d, B:122:0x02f6, B:47:0x018e, B:51:0x019b, B:55:0x01b6, B:59:0x01ca, B:63:0x01e9, B:67:0x01f9, B:71:0x0206, B:75:0x0216, B:74:0x0212, B:66:0x01f5, B:62:0x01e5, B:58:0x01c6, B:54:0x01b2, B:50:0x0197, B:12:0x002b, B:8:0x001d), top: B:263:0x000d }] */
    public static final List getAllVQItems$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, VirtualQueueItemDao_Impl virtualQueueItemDao_Impl, q9.b bVar) throws Throwable {
        q9.d dVar;
        VirtualQueueItemEntity virtualQueueItemEntity;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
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
        int i25;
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
            int iD2 = m9.o.d(dVarD0, "boardingGroup");
            int iD3 = m9.o.d(dVarD0, "status");
            int iD4 = m9.o.d(dVarD0, "lineWaitTime");
            int iD5 = m9.o.d(dVarD0, "expectedSummoningTime");
            int iD6 = m9.o.d(dVarD0, "contentId");
            int iD7 = m9.o.d(dVarD0, "redeemWithBarcode");
            int iD8 = m9.o.d(dVarD0, "queueId");
            int iD9 = m9.o.d(dVarD0, "id");
            int iD10 = m9.o.d(dVarD0, "user_swid");
            int iD11 = m9.o.d(dVarD0, "entity_status");
            int iD12 = m9.o.d(dVarD0, "last_update");
            int iD13 = m9.o.d(dVarD0, "owner_id");
            int iD14 = m9.o.d(dVarD0, "type");
            int iD15 = m9.o.d(dVarD0, "manageable");
            int iD16 = m9.o.d(dVarD0, "start_date_time");
            int iD17 = m9.o.d(dVarD0, "end_date_time");
            int iD18 = m9.o.d(dVarD0, "party_mix");
            int iD19 = m9.o.d(dVarD0, "asset");
            int iD20 = m9.o.d(dVarD0, "links");
            int iD21 = m9.o.d(dVarD0, "facility_itinerary_id");
            int iD22 = m9.o.d(dVarD0, "facility_id");
            int iD23 = m9.o.d(dVarD0, "facility_name");
            int iD24 = m9.o.d(dVarD0, "facility_avatar_url");
            int iD25 = m9.o.d(dVarD0, "land");
            int iD26 = m9.o.d(dVarD0, "location");
            int iD27 = m9.o.d(dVarD0, "resort_area");
            int iD28 = m9.o.d(dVarD0, "resort_check_in_time");
            int iD29 = m9.o.d(dVarD0, "resort_check_out_time");
            int iD30 = m9.o.d(dVarD0, "dine_event");
            Map aVar = new androidx.collection.a();
            while (true) {
                if (!dVarD0.B0()) {
                    break;
                }
                iD13 = iD13;
                String strR23 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                if (strR23 != null && !aVar.containsKey(strR23)) {
                    aVar.put(strR23, new LinkedHashSet());
                    iD12 = iD12;
                }
                dVar.close();
                throw th;
            }
            int i26 = iD12;
            int i27 = iD13;
            dVarD0.reset();
            virtualQueueItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8)) {
                    virtualQueueItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    virtualQueueItemEntity = new VirtualQueueItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    virtualQueueItemEntity.setBoardingGroup(VirtualQueueConverter.stringToBoardingGroup(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    virtualQueueItemEntity.setStatus(VirtualQueueConverter.stringToVirtualQueueStatus(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3)));
                    virtualQueueItemEntity.setLineWaitTime((int) dVarD0.getLong(iD4));
                    virtualQueueItemEntity.setExpectedSummoningTime(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5));
                    virtualQueueItemEntity.setContentId(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6));
                    virtualQueueItemEntity.setRedeemWithBarcode(((int) dVarD0.getLong(iD7)) != 0);
                    virtualQueueItemEntity.setQueueId(dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8));
                }
                try {
                    if (dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                        i = i26;
                        if (dVarD0.isNull(i)) {
                            i27 = i27;
                            if (dVarD0.isNull(i27)) {
                                iD4 = iD4;
                                i2 = iD14;
                                if (dVarD0.isNull(i2)) {
                                    iD5 = iD5;
                                    i3 = iD15;
                                    if (dVarD0.isNull(i3)) {
                                        iD6 = iD6;
                                        iD16 = iD16;
                                        if (dVarD0.isNull(iD16)) {
                                            iD7 = iD7;
                                            iD17 = iD17;
                                            if (dVarD0.isNull(iD17)) {
                                                i4 = iD8;
                                                i5 = iD18;
                                                if (dVarD0.isNull(i5)) {
                                                    iD2 = iD2;
                                                    iD19 = iD19;
                                                    if (dVarD0.isNull(iD19)) {
                                                        arrayList = arrayList;
                                                        i6 = iD20;
                                                        if (dVarD0.isNull(i6)) {
                                                            i8 = i;
                                                            itineraryItemEntity = null;
                                                            i7 = i27;
                                                        } else {
                                                            if (dVarD0.isNull(iD9)) {
                                                                strR12 = null;
                                                            } else {
                                                                strR12 = dVarD0.R1(iD9);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                            if (dVarD0.isNull(iD10)) {
                                                                strR13 = null;
                                                            } else {
                                                                strR13 = dVarD0.R1(iD10);
                                                            }
                                                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                                            if (dVarD0.isNull(iD11)) {
                                                                strR14 = null;
                                                            } else {
                                                                strR14 = dVarD0.R1(iD11);
                                                            }
                                                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                                            if (dVarD0.isNull(i)) {
                                                                strR15 = null;
                                                            } else {
                                                                strR15 = dVarD0.R1(i);
                                                            }
                                                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                                            if (dVarD0.isNull(i27)) {
                                                                strR16 = null;
                                                            } else {
                                                                strR16 = dVarD0.R1(i27);
                                                            }
                                                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                                            if (dVarD0.isNull(i2)) {
                                                                strR17 = null;
                                                            } else {
                                                                strR17 = dVarD0.R1(i2);
                                                            }
                                                            itineraryItemEntity.setType(strR17);
                                                            i8 = i;
                                                            i7 = i27;
                                                            if (((int) dVarD0.getLong(i3)) != 0) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            itineraryItemEntity.setManageable(z);
                                                            if (dVarD0.isNull(iD16)) {
                                                                strR18 = null;
                                                            } else {
                                                                strR18 = dVarD0.R1(iD16);
                                                            }
                                                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                                            if (dVarD0.isNull(iD17)) {
                                                                strR19 = null;
                                                            } else {
                                                                strR19 = dVarD0.R1(iD17);
                                                            }
                                                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                                            if (dVarD0.isNull(i5)) {
                                                                strR20 = null;
                                                            } else {
                                                                strR20 = dVarD0.R1(i5);
                                                            }
                                                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                                            if (dVarD0.isNull(iD19)) {
                                                                strR21 = null;
                                                            } else {
                                                                strR21 = dVarD0.R1(iD19);
                                                            }
                                                            itineraryItemEntity.setAsset(strR21);
                                                            if (dVarD0.isNull(i6)) {
                                                                strR22 = null;
                                                            } else {
                                                                strR22 = dVarD0.R1(i6);
                                                            }
                                                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                                                        }
                                                    }
                                                } else {
                                                    iD2 = iD2;
                                                    iD19 = iD19;
                                                    i6 = iD20;
                                                    if (dVarD0.isNull(iD9)) {
                                                        strR12 = null;
                                                    } else {
                                                        strR12 = dVarD0.R1(iD9);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(iD10)) {
                                                        strR13 = null;
                                                    } else {
                                                        strR13 = dVarD0.R1(iD10);
                                                    }
                                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                                    if (dVarD0.isNull(iD11)) {
                                                        strR14 = null;
                                                    } else {
                                                        strR14 = dVarD0.R1(iD11);
                                                    }
                                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                                    if (dVarD0.isNull(i)) {
                                                        strR15 = null;
                                                    } else {
                                                        strR15 = dVarD0.R1(i);
                                                    }
                                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                                    if (dVarD0.isNull(i27)) {
                                                        strR16 = null;
                                                    } else {
                                                        strR16 = dVarD0.R1(i27);
                                                    }
                                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                                    if (dVarD0.isNull(i2)) {
                                                        strR17 = null;
                                                    } else {
                                                        strR17 = dVarD0.R1(i2);
                                                    }
                                                    itineraryItemEntity.setType(strR17);
                                                    i8 = i;
                                                    i7 = i27;
                                                    if (((int) dVarD0.getLong(i3)) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    itineraryItemEntity.setManageable(z);
                                                    if (dVarD0.isNull(iD16)) {
                                                        strR18 = null;
                                                    } else {
                                                        strR18 = dVarD0.R1(iD16);
                                                    }
                                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                                    if (dVarD0.isNull(iD17)) {
                                                        strR19 = null;
                                                    } else {
                                                        strR19 = dVarD0.R1(iD17);
                                                    }
                                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                                    if (dVarD0.isNull(i5)) {
                                                        strR20 = null;
                                                    } else {
                                                        strR20 = dVarD0.R1(i5);
                                                    }
                                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                                    if (dVarD0.isNull(iD19)) {
                                                        strR21 = null;
                                                    } else {
                                                        strR21 = dVarD0.R1(iD19);
                                                    }
                                                    itineraryItemEntity.setAsset(strR21);
                                                    if (dVarD0.isNull(i6)) {
                                                        strR22 = null;
                                                    } else {
                                                        strR22 = dVarD0.R1(i6);
                                                    }
                                                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                                                }
                                            } else {
                                                i4 = iD8;
                                                iD2 = iD2;
                                                i5 = iD18;
                                                iD19 = iD19;
                                            }
                                            i6 = iD20;
                                            if (dVarD0.isNull(iD9)) {
                                                strR12 = null;
                                            } else {
                                                strR12 = dVarD0.R1(iD9);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(iD10)) {
                                                strR13 = null;
                                            } else {
                                                strR13 = dVarD0.R1(iD10);
                                            }
                                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                            if (dVarD0.isNull(iD11)) {
                                                strR14 = null;
                                            } else {
                                                strR14 = dVarD0.R1(iD11);
                                            }
                                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                            if (dVarD0.isNull(i)) {
                                                strR15 = null;
                                            } else {
                                                strR15 = dVarD0.R1(i);
                                            }
                                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                            if (dVarD0.isNull(i27)) {
                                                strR16 = null;
                                            } else {
                                                strR16 = dVarD0.R1(i27);
                                            }
                                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                            if (dVarD0.isNull(i2)) {
                                                strR17 = null;
                                            } else {
                                                strR17 = dVarD0.R1(i2);
                                            }
                                            itineraryItemEntity.setType(strR17);
                                            i8 = i;
                                            i7 = i27;
                                            if (((int) dVarD0.getLong(i3)) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            itineraryItemEntity.setManageable(z);
                                            if (dVarD0.isNull(iD16)) {
                                                strR18 = null;
                                            } else {
                                                strR18 = dVarD0.R1(iD16);
                                            }
                                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                            if (dVarD0.isNull(iD17)) {
                                                strR19 = null;
                                            } else {
                                                strR19 = dVarD0.R1(iD17);
                                            }
                                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                            if (dVarD0.isNull(i5)) {
                                                strR20 = null;
                                            } else {
                                                strR20 = dVarD0.R1(i5);
                                            }
                                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                            if (dVarD0.isNull(iD19)) {
                                                strR21 = null;
                                            } else {
                                                strR21 = dVarD0.R1(iD19);
                                            }
                                            itineraryItemEntity.setAsset(strR21);
                                            if (dVarD0.isNull(i6)) {
                                                strR22 = null;
                                            } else {
                                                strR22 = dVarD0.R1(i6);
                                            }
                                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                                        } else {
                                            iD2 = iD2;
                                            iD19 = iD19;
                                            i4 = iD8;
                                            i5 = iD18;
                                            i6 = iD20;
                                            if (dVarD0.isNull(iD9)) {
                                                strR12 = null;
                                            } else {
                                                strR12 = dVarD0.R1(iD9);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(iD10)) {
                                                strR13 = null;
                                            } else {
                                                strR13 = dVarD0.R1(iD10);
                                            }
                                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                            if (dVarD0.isNull(iD11)) {
                                                strR14 = null;
                                            } else {
                                                strR14 = dVarD0.R1(iD11);
                                            }
                                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                            if (dVarD0.isNull(i)) {
                                                strR15 = null;
                                            } else {
                                                strR15 = dVarD0.R1(i);
                                            }
                                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                            if (dVarD0.isNull(i27)) {
                                                strR16 = null;
                                            } else {
                                                strR16 = dVarD0.R1(i27);
                                            }
                                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                            if (dVarD0.isNull(i2)) {
                                                strR17 = null;
                                            } else {
                                                strR17 = dVarD0.R1(i2);
                                            }
                                            itineraryItemEntity.setType(strR17);
                                            i8 = i;
                                            i7 = i27;
                                            if (((int) dVarD0.getLong(i3)) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            itineraryItemEntity.setManageable(z);
                                            if (dVarD0.isNull(iD16)) {
                                                strR18 = null;
                                            } else {
                                                strR18 = dVarD0.R1(iD16);
                                            }
                                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                            if (dVarD0.isNull(iD17)) {
                                                strR19 = null;
                                            } else {
                                                strR19 = dVarD0.R1(iD17);
                                            }
                                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                            if (dVarD0.isNull(i5)) {
                                                strR20 = null;
                                            } else {
                                                strR20 = dVarD0.R1(i5);
                                            }
                                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                            if (dVarD0.isNull(iD19)) {
                                                strR21 = null;
                                            } else {
                                                strR21 = dVarD0.R1(iD19);
                                            }
                                            itineraryItemEntity.setAsset(strR21);
                                            if (dVarD0.isNull(i6)) {
                                                strR22 = null;
                                            } else {
                                                strR22 = dVarD0.R1(i6);
                                            }
                                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                                        }
                                    } else {
                                        iD2 = iD2;
                                        iD19 = iD19;
                                        i4 = iD8;
                                        i5 = iD18;
                                        i6 = iD20;
                                        if (dVarD0.isNull(iD9)) {
                                            strR12 = null;
                                        } else {
                                            strR12 = dVarD0.R1(iD9);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(iD10)) {
                                            strR13 = null;
                                        } else {
                                            strR13 = dVarD0.R1(iD10);
                                        }
                                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                        if (dVarD0.isNull(iD11)) {
                                            strR14 = null;
                                        } else {
                                            strR14 = dVarD0.R1(iD11);
                                        }
                                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                        if (dVarD0.isNull(i)) {
                                            strR15 = null;
                                        } else {
                                            strR15 = dVarD0.R1(i);
                                        }
                                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                        if (dVarD0.isNull(i27)) {
                                            strR16 = null;
                                        } else {
                                            strR16 = dVarD0.R1(i27);
                                        }
                                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                        if (dVarD0.isNull(i2)) {
                                            strR17 = null;
                                        } else {
                                            strR17 = dVarD0.R1(i2);
                                        }
                                        itineraryItemEntity.setType(strR17);
                                        i8 = i;
                                        i7 = i27;
                                        if (((int) dVarD0.getLong(i3)) != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        itineraryItemEntity.setManageable(z);
                                        if (dVarD0.isNull(iD16)) {
                                            strR18 = null;
                                        } else {
                                            strR18 = dVarD0.R1(iD16);
                                        }
                                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                        if (dVarD0.isNull(iD17)) {
                                            strR19 = null;
                                        } else {
                                            strR19 = dVarD0.R1(iD17);
                                        }
                                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                        if (dVarD0.isNull(i5)) {
                                            strR20 = null;
                                        } else {
                                            strR20 = dVarD0.R1(i5);
                                        }
                                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                        if (dVarD0.isNull(iD19)) {
                                            strR21 = null;
                                        } else {
                                            strR21 = dVarD0.R1(iD19);
                                        }
                                        itineraryItemEntity.setAsset(strR21);
                                        if (dVarD0.isNull(i6)) {
                                            strR22 = null;
                                        } else {
                                            strR22 = dVarD0.R1(i6);
                                        }
                                        itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                                    }
                                } else {
                                    iD2 = iD2;
                                    iD19 = iD19;
                                    i3 = iD15;
                                    i4 = iD8;
                                    i5 = iD18;
                                    i6 = iD20;
                                    if (dVarD0.isNull(iD9)) {
                                        strR12 = null;
                                    } else {
                                        strR12 = dVarD0.R1(iD9);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(iD10)) {
                                        strR13 = null;
                                    } else {
                                        strR13 = dVarD0.R1(iD10);
                                    }
                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                    if (dVarD0.isNull(iD11)) {
                                        strR14 = null;
                                    } else {
                                        strR14 = dVarD0.R1(iD11);
                                    }
                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                    if (dVarD0.isNull(i)) {
                                        strR15 = null;
                                    } else {
                                        strR15 = dVarD0.R1(i);
                                    }
                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                    if (dVarD0.isNull(i27)) {
                                        strR16 = null;
                                    } else {
                                        strR16 = dVarD0.R1(i27);
                                    }
                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                    if (dVarD0.isNull(i2)) {
                                        strR17 = null;
                                    } else {
                                        strR17 = dVarD0.R1(i2);
                                    }
                                    itineraryItemEntity.setType(strR17);
                                    i8 = i;
                                    i7 = i27;
                                    if (((int) dVarD0.getLong(i3)) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    itineraryItemEntity.setManageable(z);
                                    if (dVarD0.isNull(iD16)) {
                                        strR18 = null;
                                    } else {
                                        strR18 = dVarD0.R1(iD16);
                                    }
                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                    if (dVarD0.isNull(iD17)) {
                                        strR19 = null;
                                    } else {
                                        strR19 = dVarD0.R1(iD17);
                                    }
                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                    if (dVarD0.isNull(i5)) {
                                        strR20 = null;
                                    } else {
                                        strR20 = dVarD0.R1(i5);
                                    }
                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                    if (dVarD0.isNull(iD19)) {
                                        strR21 = null;
                                    } else {
                                        strR21 = dVarD0.R1(iD19);
                                    }
                                    itineraryItemEntity.setAsset(strR21);
                                    if (dVarD0.isNull(i6)) {
                                        strR22 = null;
                                    } else {
                                        strR22 = dVarD0.R1(i6);
                                    }
                                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                                }
                            } else {
                                iD2 = iD2;
                                iD19 = iD19;
                                i2 = iD14;
                                i3 = iD15;
                                i4 = iD8;
                                i5 = iD18;
                                i6 = iD20;
                                if (dVarD0.isNull(iD9)) {
                                    strR12 = null;
                                } else {
                                    strR12 = dVarD0.R1(iD9);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(iD10)) {
                                    strR13 = null;
                                } else {
                                    strR13 = dVarD0.R1(iD10);
                                }
                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                if (dVarD0.isNull(iD11)) {
                                    strR14 = null;
                                } else {
                                    strR14 = dVarD0.R1(iD11);
                                }
                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                if (dVarD0.isNull(i)) {
                                    strR15 = null;
                                } else {
                                    strR15 = dVarD0.R1(i);
                                }
                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                if (dVarD0.isNull(i27)) {
                                    strR16 = null;
                                } else {
                                    strR16 = dVarD0.R1(i27);
                                }
                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                if (dVarD0.isNull(i2)) {
                                    strR17 = null;
                                } else {
                                    strR17 = dVarD0.R1(i2);
                                }
                                itineraryItemEntity.setType(strR17);
                                i8 = i;
                                i7 = i27;
                                if (((int) dVarD0.getLong(i3)) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                itineraryItemEntity.setManageable(z);
                                if (dVarD0.isNull(iD16)) {
                                    strR18 = null;
                                } else {
                                    strR18 = dVarD0.R1(iD16);
                                }
                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                if (dVarD0.isNull(iD17)) {
                                    strR19 = null;
                                } else {
                                    strR19 = dVarD0.R1(iD17);
                                }
                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                if (dVarD0.isNull(i5)) {
                                    strR20 = null;
                                } else {
                                    strR20 = dVarD0.R1(i5);
                                }
                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                if (dVarD0.isNull(iD19)) {
                                    strR21 = null;
                                } else {
                                    strR21 = dVarD0.R1(iD19);
                                }
                                itineraryItemEntity.setAsset(strR21);
                                if (dVarD0.isNull(i6)) {
                                    strR22 = null;
                                } else {
                                    strR22 = dVarD0.R1(i6);
                                }
                                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                            }
                        }
                        i9 = iD21;
                        if (dVarD0.isNull(i9)) {
                            i12 = iD22;
                            if (dVarD0.isNull(i12)) {
                                i10 = i6;
                                i13 = iD23;
                                if (dVarD0.isNull(i13)) {
                                    i11 = i8;
                                    i14 = iD24;
                                    if (dVarD0.isNull(i14)) {
                                        i15 = i2;
                                        i18 = iD25;
                                        if (dVarD0.isNull(i18)) {
                                            i16 = i3;
                                            i19 = iD26;
                                            if (dVarD0.isNull(i19)) {
                                                i17 = iD16;
                                                i20 = iD27;
                                                if (dVarD0.isNull(i20)) {
                                                    i21 = iD17;
                                                    i22 = iD28;
                                                    if (dVarD0.isNull(i22)) {
                                                        i5 = i5;
                                                        i23 = iD29;
                                                        if (dVarD0.isNull(i23)) {
                                                            i7 = i7;
                                                            i24 = iD30;
                                                            if (dVarD0.isNull(i24)) {
                                                                i25 = i12;
                                                                itineraryFacilityItemEntity = null;
                                                            } else {
                                                                if (dVarD0.isNull(i9)) {
                                                                    strR2 = null;
                                                                } else {
                                                                    strR2 = dVarD0.R1(i9);
                                                                }
                                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper9 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper9, "stringToSecurityStringWrapper(...)");
                                                                if (dVarD0.isNull(i12)) {
                                                                    strR3 = null;
                                                                } else {
                                                                    strR3 = dVarD0.R1(i12);
                                                                }
                                                                i25 = i12;
                                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper9, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                                if (dVarD0.isNull(i13)) {
                                                                    strR4 = null;
                                                                } else {
                                                                    strR4 = dVarD0.R1(i13);
                                                                }
                                                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                                                if (dVarD0.isNull(i14)) {
                                                                    strR5 = null;
                                                                } else {
                                                                    strR5 = dVarD0.R1(i14);
                                                                }
                                                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                                if (dVarD0.isNull(i18)) {
                                                                    strR6 = null;
                                                                } else {
                                                                    strR6 = dVarD0.R1(i18);
                                                                }
                                                                itineraryFacilityItemEntity.setLand(strR6);
                                                                if (dVarD0.isNull(i19)) {
                                                                    strR7 = null;
                                                                } else {
                                                                    strR7 = dVarD0.R1(i19);
                                                                }
                                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                                if (dVarD0.isNull(i20)) {
                                                                    strR8 = null;
                                                                } else {
                                                                    strR8 = dVarD0.R1(i20);
                                                                }
                                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                                if (dVarD0.isNull(i22)) {
                                                                    strR9 = null;
                                                                } else {
                                                                    strR9 = dVarD0.R1(i22);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                if (dVarD0.isNull(i23)) {
                                                                    strR10 = null;
                                                                } else {
                                                                    strR10 = dVarD0.R1(i23);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                if (dVarD0.isNull(i24)) {
                                                                    strR11 = null;
                                                                } else {
                                                                    strR11 = dVarD0.R1(i24);
                                                                }
                                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                            }
                                                        }
                                                    }
                                                }
                                                if (dVarD0.isNull(iD9)) {
                                                    strR1 = null;
                                                } else {
                                                    strR1 = dVarD0.R1(iD9);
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
                                                VirtualQueueItemWrapper virtualQueueItemWrapper = new VirtualQueueItemWrapper();
                                                dVar = dVarD0;
                                                virtualQueueItemWrapper.setVirtualQueueEntity(virtualQueueItemEntity);
                                                virtualQueueItemWrapper.setItineraryItem(itineraryItemEntity);
                                                virtualQueueItemWrapper.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                virtualQueueItemWrapper.setGuests(linkedHashSet);
                                                ArrayList arrayList2 = arrayList;
                                                arrayList2.add(virtualQueueItemWrapper);
                                                iD2 = iD2;
                                                arrayList = arrayList2;
                                                aVar = map;
                                                iD20 = i10;
                                                iD18 = i5;
                                                iD21 = i9;
                                                dVarD0 = dVar;
                                                iD3 = iD3;
                                                iD26 = i19;
                                                iD29 = i23;
                                                iD30 = i24;
                                                iD8 = i4;
                                                iD17 = i21;
                                                iD10 = iD10;
                                                iD5 = iD5;
                                                i26 = i11;
                                                iD25 = i18;
                                                iD14 = i15;
                                                iD22 = i25;
                                                iD4 = iD4;
                                                iD28 = i22;
                                                iD7 = iD7;
                                                iD16 = i17;
                                                i27 = i7;
                                                iD24 = i14;
                                                iD27 = i20;
                                                iD = iD;
                                                iD6 = iD6;
                                                iD15 = i16;
                                                iD23 = i13;
                                                iD19 = iD19;
                                            }
                                            i7 = i7;
                                            i24 = iD30;
                                            if (dVarD0.isNull(i9)) {
                                                strR2 = null;
                                            } else {
                                                strR2 = dVarD0.R1(i9);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper10 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper10, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(i12)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(i12);
                                            }
                                            i25 = i12;
                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper10, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                            if (dVarD0.isNull(i13)) {
                                                strR4 = null;
                                            } else {
                                                strR4 = dVarD0.R1(i13);
                                            }
                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                            if (dVarD0.isNull(i14)) {
                                                strR5 = null;
                                            } else {
                                                strR5 = dVarD0.R1(i14);
                                            }
                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                            if (dVarD0.isNull(i18)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i18);
                                            }
                                            itineraryFacilityItemEntity.setLand(strR6);
                                            if (dVarD0.isNull(i19)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i19);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strR7);
                                            if (dVarD0.isNull(i20)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i20);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                            if (dVarD0.isNull(i22)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i22);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                            if (dVarD0.isNull(i23)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i23);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                            if (dVarD0.isNull(i24)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i24);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                            if (dVarD0.isNull(iD9)) {
                                                strR1 = null;
                                            } else {
                                                strR1 = dVarD0.R1(iD9);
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
                                            VirtualQueueItemWrapper virtualQueueItemWrapper2 = new VirtualQueueItemWrapper();
                                            dVar = dVarD0;
                                            virtualQueueItemWrapper2.setVirtualQueueEntity(virtualQueueItemEntity);
                                            virtualQueueItemWrapper2.setItineraryItem(itineraryItemEntity);
                                            virtualQueueItemWrapper2.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            virtualQueueItemWrapper2.setGuests(linkedHashSet);
                                            ArrayList arrayList3 = arrayList;
                                            arrayList3.add(virtualQueueItemWrapper2);
                                            iD2 = iD2;
                                            arrayList = arrayList3;
                                            aVar = map;
                                            iD20 = i10;
                                            iD18 = i5;
                                            iD21 = i9;
                                            dVarD0 = dVar;
                                            iD3 = iD3;
                                            iD26 = i19;
                                            iD29 = i23;
                                            iD30 = i24;
                                            iD8 = i4;
                                            iD17 = i21;
                                            iD10 = iD10;
                                            iD5 = iD5;
                                            i26 = i11;
                                            iD25 = i18;
                                            iD14 = i15;
                                            iD22 = i25;
                                            iD4 = iD4;
                                            iD28 = i22;
                                            iD7 = iD7;
                                            iD16 = i17;
                                            i27 = i7;
                                            iD24 = i14;
                                            iD27 = i20;
                                            iD = iD;
                                            iD6 = iD6;
                                            iD15 = i16;
                                            iD23 = i13;
                                            iD19 = iD19;
                                        }
                                        i23 = iD29;
                                        i24 = iD30;
                                        if (dVarD0.isNull(i9)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(i9);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper11 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper11, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i12)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i12);
                                        }
                                        i25 = i12;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper11, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                        if (dVarD0.isNull(i13)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(i13);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                        if (dVarD0.isNull(i14)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(i14);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                        if (dVarD0.isNull(i18)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i18);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i19)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i19);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i20)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i20);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i22)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i22);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i23)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i23);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i24)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i24);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        if (dVarD0.isNull(iD9)) {
                                            strR1 = null;
                                        } else {
                                            strR1 = dVarD0.R1(iD9);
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
                                        VirtualQueueItemWrapper virtualQueueItemWrapper3 = new VirtualQueueItemWrapper();
                                        dVar = dVarD0;
                                        virtualQueueItemWrapper3.setVirtualQueueEntity(virtualQueueItemEntity);
                                        virtualQueueItemWrapper3.setItineraryItem(itineraryItemEntity);
                                        virtualQueueItemWrapper3.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        virtualQueueItemWrapper3.setGuests(linkedHashSet);
                                        ArrayList arrayList4 = arrayList;
                                        arrayList4.add(virtualQueueItemWrapper3);
                                        iD2 = iD2;
                                        arrayList = arrayList4;
                                        aVar = map;
                                        iD20 = i10;
                                        iD18 = i5;
                                        iD21 = i9;
                                        dVarD0 = dVar;
                                        iD3 = iD3;
                                        iD26 = i19;
                                        iD29 = i23;
                                        iD30 = i24;
                                        iD8 = i4;
                                        iD17 = i21;
                                        iD10 = iD10;
                                        iD5 = iD5;
                                        i26 = i11;
                                        iD25 = i18;
                                        iD14 = i15;
                                        iD22 = i25;
                                        iD4 = iD4;
                                        iD28 = i22;
                                        iD7 = iD7;
                                        iD16 = i17;
                                        i27 = i7;
                                        iD24 = i14;
                                        iD27 = i20;
                                        iD = iD;
                                        iD6 = iD6;
                                        iD15 = i16;
                                        iD23 = i13;
                                        iD19 = iD19;
                                    }
                                    i21 = iD17;
                                    i22 = iD28;
                                    i23 = iD29;
                                    i24 = iD30;
                                    if (dVarD0.isNull(i9)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(i9);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper12 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper12, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i12)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i12);
                                    }
                                    i25 = i12;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper12, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                    if (dVarD0.isNull(i13)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(i13);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                    if (dVarD0.isNull(i14)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(i14);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                    if (dVarD0.isNull(i18)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i18);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i19)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i19);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i20)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i20);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i22)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i22);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i23)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i23);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i24)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i24);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    if (dVarD0.isNull(iD9)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(iD9);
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
                                    VirtualQueueItemWrapper virtualQueueItemWrapper4 = new VirtualQueueItemWrapper();
                                    dVar = dVarD0;
                                    virtualQueueItemWrapper4.setVirtualQueueEntity(virtualQueueItemEntity);
                                    virtualQueueItemWrapper4.setItineraryItem(itineraryItemEntity);
                                    virtualQueueItemWrapper4.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    virtualQueueItemWrapper4.setGuests(linkedHashSet);
                                    ArrayList arrayList5 = arrayList;
                                    arrayList5.add(virtualQueueItemWrapper4);
                                    iD2 = iD2;
                                    arrayList = arrayList5;
                                    aVar = map;
                                    iD20 = i10;
                                    iD18 = i5;
                                    iD21 = i9;
                                    dVarD0 = dVar;
                                    iD3 = iD3;
                                    iD26 = i19;
                                    iD29 = i23;
                                    iD30 = i24;
                                    iD8 = i4;
                                    iD17 = i21;
                                    iD10 = iD10;
                                    iD5 = iD5;
                                    i26 = i11;
                                    iD25 = i18;
                                    iD14 = i15;
                                    iD22 = i25;
                                    iD4 = iD4;
                                    iD28 = i22;
                                    iD7 = iD7;
                                    iD16 = i17;
                                    i27 = i7;
                                    iD24 = i14;
                                    iD27 = i20;
                                    iD = iD;
                                    iD6 = iD6;
                                    iD15 = i16;
                                    iD23 = i13;
                                    iD19 = iD19;
                                } else {
                                    i11 = i8;
                                    i15 = i2;
                                    i16 = i3;
                                    i14 = iD24;
                                    i18 = iD25;
                                    i19 = iD26;
                                }
                                i17 = iD16;
                                i21 = iD17;
                                i5 = i5;
                                i20 = iD27;
                                i22 = iD28;
                                i23 = iD29;
                                i7 = i7;
                                i24 = iD30;
                                if (dVarD0.isNull(i9)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(i9);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper13 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper13, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i12)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(i12);
                                }
                                i25 = i12;
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper13, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                if (dVarD0.isNull(i13)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(i13);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                if (dVarD0.isNull(i14)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(i14);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                if (dVarD0.isNull(i18)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i18);
                                }
                                itineraryFacilityItemEntity.setLand(strR6);
                                if (dVarD0.isNull(i19)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i19);
                                }
                                itineraryFacilityItemEntity.setLocation(strR7);
                                if (dVarD0.isNull(i20)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i20);
                                }
                                itineraryFacilityItemEntity.setResortArea(strR8);
                                if (dVarD0.isNull(i22)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i22);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                if (dVarD0.isNull(i23)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i23);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                if (dVarD0.isNull(i24)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i24);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                if (dVarD0.isNull(iD9)) {
                                    strR1 = null;
                                } else {
                                    strR1 = dVarD0.R1(iD9);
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
                                VirtualQueueItemWrapper virtualQueueItemWrapper5 = new VirtualQueueItemWrapper();
                                dVar = dVarD0;
                                virtualQueueItemWrapper5.setVirtualQueueEntity(virtualQueueItemEntity);
                                virtualQueueItemWrapper5.setItineraryItem(itineraryItemEntity);
                                virtualQueueItemWrapper5.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                virtualQueueItemWrapper5.setGuests(linkedHashSet);
                                ArrayList arrayList6 = arrayList;
                                arrayList6.add(virtualQueueItemWrapper5);
                                iD2 = iD2;
                                arrayList = arrayList6;
                                aVar = map;
                                iD20 = i10;
                                iD18 = i5;
                                iD21 = i9;
                                dVarD0 = dVar;
                                iD3 = iD3;
                                iD26 = i19;
                                iD29 = i23;
                                iD30 = i24;
                                iD8 = i4;
                                iD17 = i21;
                                iD10 = iD10;
                                iD5 = iD5;
                                i26 = i11;
                                iD25 = i18;
                                iD14 = i15;
                                iD22 = i25;
                                iD4 = iD4;
                                iD28 = i22;
                                iD7 = iD7;
                                iD16 = i17;
                                i27 = i7;
                                iD24 = i14;
                                iD27 = i20;
                                iD = iD;
                                iD6 = iD6;
                                iD15 = i16;
                                iD23 = i13;
                                iD19 = iD19;
                            } else {
                                i10 = i6;
                                i11 = i8;
                                i15 = i2;
                                i13 = iD23;
                                i14 = iD24;
                                i18 = iD25;
                            }
                            i16 = i3;
                            i17 = iD16;
                            i21 = iD17;
                            i19 = iD26;
                            i20 = iD27;
                            i22 = iD28;
                            i23 = iD29;
                            i24 = iD30;
                            if (dVarD0.isNull(i9)) {
                                strR2 = null;
                            } else {
                                strR2 = dVarD0.R1(i9);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper14 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper14, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(i12)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(i12);
                            }
                            i25 = i12;
                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper14, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                            if (dVarD0.isNull(i13)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(i13);
                            }
                            itineraryFacilityItemEntity.setFacilityName(strR4);
                            if (dVarD0.isNull(i14)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(i14);
                            }
                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                            if (dVarD0.isNull(i18)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(i18);
                            }
                            itineraryFacilityItemEntity.setLand(strR6);
                            if (dVarD0.isNull(i19)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i19);
                            }
                            itineraryFacilityItemEntity.setLocation(strR7);
                            if (dVarD0.isNull(i20)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i20);
                            }
                            itineraryFacilityItemEntity.setResortArea(strR8);
                            if (dVarD0.isNull(i22)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i22);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                            if (dVarD0.isNull(i23)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i23);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                            if (dVarD0.isNull(i24)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i24);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strR11);
                            if (dVarD0.isNull(iD9)) {
                                strR1 = null;
                            } else {
                                strR1 = dVarD0.R1(iD9);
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
                            VirtualQueueItemWrapper virtualQueueItemWrapper6 = new VirtualQueueItemWrapper();
                            dVar = dVarD0;
                            virtualQueueItemWrapper6.setVirtualQueueEntity(virtualQueueItemEntity);
                            virtualQueueItemWrapper6.setItineraryItem(itineraryItemEntity);
                            virtualQueueItemWrapper6.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            virtualQueueItemWrapper6.setGuests(linkedHashSet);
                            ArrayList arrayList7 = arrayList;
                            arrayList7.add(virtualQueueItemWrapper6);
                            iD2 = iD2;
                            arrayList = arrayList7;
                            aVar = map;
                            iD20 = i10;
                            iD18 = i5;
                            iD21 = i9;
                            dVarD0 = dVar;
                            iD3 = iD3;
                            iD26 = i19;
                            iD29 = i23;
                            iD30 = i24;
                            iD8 = i4;
                            iD17 = i21;
                            iD10 = iD10;
                            iD5 = iD5;
                            i26 = i11;
                            iD25 = i18;
                            iD14 = i15;
                            iD22 = i25;
                            iD4 = iD4;
                            iD28 = i22;
                            iD7 = iD7;
                            iD16 = i17;
                            i27 = i7;
                            iD24 = i14;
                            iD27 = i20;
                            iD = iD;
                            iD6 = iD6;
                            iD15 = i16;
                            iD23 = i13;
                            iD19 = iD19;
                        } else {
                            i10 = i6;
                            i11 = i8;
                            i12 = iD22;
                            i13 = iD23;
                            i14 = iD24;
                        }
                        i15 = i2;
                        i16 = i3;
                        i17 = iD16;
                        i18 = iD25;
                        i19 = iD26;
                        i20 = iD27;
                        i21 = iD17;
                        i22 = iD28;
                        i23 = iD29;
                        i24 = iD30;
                        if (dVarD0.isNull(i9)) {
                            strR2 = null;
                        } else {
                            strR2 = dVarD0.R1(i9);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper15 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper15, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(i12)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(i12);
                        }
                        i25 = i12;
                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper15, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                        if (dVarD0.isNull(i13)) {
                            strR4 = null;
                        } else {
                            strR4 = dVarD0.R1(i13);
                        }
                        itineraryFacilityItemEntity.setFacilityName(strR4);
                        if (dVarD0.isNull(i14)) {
                            strR5 = null;
                        } else {
                            strR5 = dVarD0.R1(i14);
                        }
                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                        if (dVarD0.isNull(i18)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(i18);
                        }
                        itineraryFacilityItemEntity.setLand(strR6);
                        if (dVarD0.isNull(i19)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(i19);
                        }
                        itineraryFacilityItemEntity.setLocation(strR7);
                        if (dVarD0.isNull(i20)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(i20);
                        }
                        itineraryFacilityItemEntity.setResortArea(strR8);
                        if (dVarD0.isNull(i22)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(i22);
                        }
                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                        if (dVarD0.isNull(i23)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(i23);
                        }
                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                        if (dVarD0.isNull(i24)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(i24);
                        }
                        itineraryFacilityItemEntity.setDineEvent(strR11);
                        if (dVarD0.isNull(iD9)) {
                            strR1 = null;
                        } else {
                            strR1 = dVarD0.R1(iD9);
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
                        VirtualQueueItemWrapper virtualQueueItemWrapper7 = new VirtualQueueItemWrapper();
                        dVar = dVarD0;
                        virtualQueueItemWrapper7.setVirtualQueueEntity(virtualQueueItemEntity);
                        virtualQueueItemWrapper7.setItineraryItem(itineraryItemEntity);
                        virtualQueueItemWrapper7.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        virtualQueueItemWrapper7.setGuests(linkedHashSet);
                        ArrayList arrayList8 = arrayList;
                        arrayList8.add(virtualQueueItemWrapper7);
                        iD2 = iD2;
                        arrayList = arrayList8;
                        aVar = map;
                        iD20 = i10;
                        iD18 = i5;
                        iD21 = i9;
                        dVarD0 = dVar;
                        iD3 = iD3;
                        iD26 = i19;
                        iD29 = i23;
                        iD30 = i24;
                        iD8 = i4;
                        iD17 = i21;
                        iD10 = iD10;
                        iD5 = iD5;
                        i26 = i11;
                        iD25 = i18;
                        iD14 = i15;
                        iD22 = i25;
                        iD4 = iD4;
                        iD28 = i22;
                        iD7 = iD7;
                        iD16 = i17;
                        i27 = i7;
                        iD24 = i14;
                        iD27 = i20;
                        iD = iD;
                        iD6 = iD6;
                        iD15 = i16;
                        iD23 = i13;
                        iD19 = iD19;
                    } else {
                        i = i26;
                    }
                    if (dVarD0.isNull(i9)) {
                        i12 = iD22;
                        if (dVarD0.isNull(i12)) {
                            i10 = i6;
                            i13 = iD23;
                            if (dVarD0.isNull(i13)) {
                                i11 = i8;
                                i14 = iD24;
                                if (dVarD0.isNull(i14)) {
                                    i15 = i2;
                                    i18 = iD25;
                                    if (dVarD0.isNull(i18)) {
                                        i16 = i3;
                                        i19 = iD26;
                                        if (dVarD0.isNull(i19)) {
                                            i17 = iD16;
                                            i20 = iD27;
                                            if (dVarD0.isNull(i20)) {
                                                i21 = iD17;
                                                i22 = iD28;
                                                if (dVarD0.isNull(i22)) {
                                                    i5 = i5;
                                                    i23 = iD29;
                                                    if (dVarD0.isNull(i23)) {
                                                        i7 = i7;
                                                        i24 = iD30;
                                                        if (dVarD0.isNull(i24)) {
                                                            if (dVarD0.isNull(i9)) {
                                                                strR2 = null;
                                                            } else {
                                                                strR2 = dVarD0.R1(i9);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper16 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper16, "stringToSecurityStringWrapper(...)");
                                                            if (dVarD0.isNull(i12)) {
                                                                strR3 = null;
                                                            } else {
                                                                strR3 = dVarD0.R1(i12);
                                                            }
                                                            i25 = i12;
                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper16, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                                            if (dVarD0.isNull(i13)) {
                                                                strR4 = null;
                                                            } else {
                                                                strR4 = dVarD0.R1(i13);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityName(strR4);
                                                            if (dVarD0.isNull(i14)) {
                                                                strR5 = null;
                                                            } else {
                                                                strR5 = dVarD0.R1(i14);
                                                            }
                                                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                                            if (dVarD0.isNull(i18)) {
                                                                strR6 = null;
                                                            } else {
                                                                strR6 = dVarD0.R1(i18);
                                                            }
                                                            itineraryFacilityItemEntity.setLand(strR6);
                                                            if (dVarD0.isNull(i19)) {
                                                                strR7 = null;
                                                            } else {
                                                                strR7 = dVarD0.R1(i19);
                                                            }
                                                            itineraryFacilityItemEntity.setLocation(strR7);
                                                            if (dVarD0.isNull(i20)) {
                                                                strR8 = null;
                                                            } else {
                                                                strR8 = dVarD0.R1(i20);
                                                            }
                                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                                            if (dVarD0.isNull(i22)) {
                                                                strR9 = null;
                                                            } else {
                                                                strR9 = dVarD0.R1(i22);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                            if (dVarD0.isNull(i23)) {
                                                                strR10 = null;
                                                            } else {
                                                                strR10 = dVarD0.R1(i23);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                            if (dVarD0.isNull(i24)) {
                                                                strR11 = null;
                                                            } else {
                                                                strR11 = dVarD0.R1(i24);
                                                            }
                                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                                        } else {
                                                            i25 = i12;
                                                            itineraryFacilityItemEntity = null;
                                                        }
                                                    }
                                                }
                                            }
                                            if (dVarD0.isNull(iD9)) {
                                                strR1 = null;
                                            } else {
                                                strR1 = dVarD0.R1(iD9);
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
                                            VirtualQueueItemWrapper virtualQueueItemWrapper8 = new VirtualQueueItemWrapper();
                                            dVar = dVarD0;
                                            virtualQueueItemWrapper8.setVirtualQueueEntity(virtualQueueItemEntity);
                                            virtualQueueItemWrapper8.setItineraryItem(itineraryItemEntity);
                                            virtualQueueItemWrapper8.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            virtualQueueItemWrapper8.setGuests(linkedHashSet);
                                            ArrayList arrayList9 = arrayList;
                                            arrayList9.add(virtualQueueItemWrapper8);
                                            iD2 = iD2;
                                            arrayList = arrayList9;
                                            aVar = map;
                                            iD20 = i10;
                                            iD18 = i5;
                                            iD21 = i9;
                                            dVarD0 = dVar;
                                            iD3 = iD3;
                                            iD26 = i19;
                                            iD29 = i23;
                                            iD30 = i24;
                                            iD8 = i4;
                                            iD17 = i21;
                                            iD10 = iD10;
                                            iD5 = iD5;
                                            i26 = i11;
                                            iD25 = i18;
                                            iD14 = i15;
                                            iD22 = i25;
                                            iD4 = iD4;
                                            iD28 = i22;
                                            iD7 = iD7;
                                            iD16 = i17;
                                            i27 = i7;
                                            iD24 = i14;
                                            iD27 = i20;
                                            iD = iD;
                                            iD6 = iD6;
                                            iD15 = i16;
                                            iD23 = i13;
                                            iD19 = iD19;
                                        }
                                        i7 = i7;
                                        i24 = iD30;
                                        if (dVarD0.isNull(i9)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(i9);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper17 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper17, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i12)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i12);
                                        }
                                        i25 = i12;
                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper17, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                        if (dVarD0.isNull(i13)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(i13);
                                        }
                                        itineraryFacilityItemEntity.setFacilityName(strR4);
                                        if (dVarD0.isNull(i14)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(i14);
                                        }
                                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                        if (dVarD0.isNull(i18)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i18);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i19)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i19);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i20)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i20);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i22)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i22);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i23)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i23);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i24)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i24);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        if (dVarD0.isNull(iD9)) {
                                            strR1 = null;
                                        } else {
                                            strR1 = dVarD0.R1(iD9);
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
                                        VirtualQueueItemWrapper virtualQueueItemWrapper9 = new VirtualQueueItemWrapper();
                                        dVar = dVarD0;
                                        virtualQueueItemWrapper9.setVirtualQueueEntity(virtualQueueItemEntity);
                                        virtualQueueItemWrapper9.setItineraryItem(itineraryItemEntity);
                                        virtualQueueItemWrapper9.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        virtualQueueItemWrapper9.setGuests(linkedHashSet);
                                        ArrayList arrayList10 = arrayList;
                                        arrayList10.add(virtualQueueItemWrapper9);
                                        iD2 = iD2;
                                        arrayList = arrayList10;
                                        aVar = map;
                                        iD20 = i10;
                                        iD18 = i5;
                                        iD21 = i9;
                                        dVarD0 = dVar;
                                        iD3 = iD3;
                                        iD26 = i19;
                                        iD29 = i23;
                                        iD30 = i24;
                                        iD8 = i4;
                                        iD17 = i21;
                                        iD10 = iD10;
                                        iD5 = iD5;
                                        i26 = i11;
                                        iD25 = i18;
                                        iD14 = i15;
                                        iD22 = i25;
                                        iD4 = iD4;
                                        iD28 = i22;
                                        iD7 = iD7;
                                        iD16 = i17;
                                        i27 = i7;
                                        iD24 = i14;
                                        iD27 = i20;
                                        iD = iD;
                                        iD6 = iD6;
                                        iD15 = i16;
                                        iD23 = i13;
                                        iD19 = iD19;
                                    }
                                    i23 = iD29;
                                    i24 = iD30;
                                    if (dVarD0.isNull(i9)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(i9);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper18 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper18, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i12)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i12);
                                    }
                                    i25 = i12;
                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper18, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                    if (dVarD0.isNull(i13)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(i13);
                                    }
                                    itineraryFacilityItemEntity.setFacilityName(strR4);
                                    if (dVarD0.isNull(i14)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(i14);
                                    }
                                    itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                    if (dVarD0.isNull(i18)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i18);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i19)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i19);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i20)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i20);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i22)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i22);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i23)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i23);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i24)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i24);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    if (dVarD0.isNull(iD9)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(iD9);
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
                                    VirtualQueueItemWrapper virtualQueueItemWrapper10 = new VirtualQueueItemWrapper();
                                    dVar = dVarD0;
                                    virtualQueueItemWrapper10.setVirtualQueueEntity(virtualQueueItemEntity);
                                    virtualQueueItemWrapper10.setItineraryItem(itineraryItemEntity);
                                    virtualQueueItemWrapper10.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    virtualQueueItemWrapper10.setGuests(linkedHashSet);
                                    ArrayList arrayList11 = arrayList;
                                    arrayList11.add(virtualQueueItemWrapper10);
                                    iD2 = iD2;
                                    arrayList = arrayList11;
                                    aVar = map;
                                    iD20 = i10;
                                    iD18 = i5;
                                    iD21 = i9;
                                    dVarD0 = dVar;
                                    iD3 = iD3;
                                    iD26 = i19;
                                    iD29 = i23;
                                    iD30 = i24;
                                    iD8 = i4;
                                    iD17 = i21;
                                    iD10 = iD10;
                                    iD5 = iD5;
                                    i26 = i11;
                                    iD25 = i18;
                                    iD14 = i15;
                                    iD22 = i25;
                                    iD4 = iD4;
                                    iD28 = i22;
                                    iD7 = iD7;
                                    iD16 = i17;
                                    i27 = i7;
                                    iD24 = i14;
                                    iD27 = i20;
                                    iD = iD;
                                    iD6 = iD6;
                                    iD15 = i16;
                                    iD23 = i13;
                                    iD19 = iD19;
                                }
                                i21 = iD17;
                                i22 = iD28;
                                i23 = iD29;
                                i24 = iD30;
                                if (dVarD0.isNull(i9)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(i9);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper19 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper19, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i12)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(i12);
                                }
                                i25 = i12;
                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper19, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                                if (dVarD0.isNull(i13)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(i13);
                                }
                                itineraryFacilityItemEntity.setFacilityName(strR4);
                                if (dVarD0.isNull(i14)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(i14);
                                }
                                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                                if (dVarD0.isNull(i18)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i18);
                                }
                                itineraryFacilityItemEntity.setLand(strR6);
                                if (dVarD0.isNull(i19)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i19);
                                }
                                itineraryFacilityItemEntity.setLocation(strR7);
                                if (dVarD0.isNull(i20)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i20);
                                }
                                itineraryFacilityItemEntity.setResortArea(strR8);
                                if (dVarD0.isNull(i22)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i22);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                if (dVarD0.isNull(i23)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i23);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                if (dVarD0.isNull(i24)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i24);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                if (dVarD0.isNull(iD9)) {
                                    strR1 = null;
                                } else {
                                    strR1 = dVarD0.R1(iD9);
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
                                VirtualQueueItemWrapper virtualQueueItemWrapper11 = new VirtualQueueItemWrapper();
                                dVar = dVarD0;
                                virtualQueueItemWrapper11.setVirtualQueueEntity(virtualQueueItemEntity);
                                virtualQueueItemWrapper11.setItineraryItem(itineraryItemEntity);
                                virtualQueueItemWrapper11.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                virtualQueueItemWrapper11.setGuests(linkedHashSet);
                                ArrayList arrayList12 = arrayList;
                                arrayList12.add(virtualQueueItemWrapper11);
                                iD2 = iD2;
                                arrayList = arrayList12;
                                aVar = map;
                                iD20 = i10;
                                iD18 = i5;
                                iD21 = i9;
                                dVarD0 = dVar;
                                iD3 = iD3;
                                iD26 = i19;
                                iD29 = i23;
                                iD30 = i24;
                                iD8 = i4;
                                iD17 = i21;
                                iD10 = iD10;
                                iD5 = iD5;
                                i26 = i11;
                                iD25 = i18;
                                iD14 = i15;
                                iD22 = i25;
                                iD4 = iD4;
                                iD28 = i22;
                                iD7 = iD7;
                                iD16 = i17;
                                i27 = i7;
                                iD24 = i14;
                                iD27 = i20;
                                iD = iD;
                                iD6 = iD6;
                                iD15 = i16;
                                iD23 = i13;
                                iD19 = iD19;
                            } else {
                                i11 = i8;
                                i15 = i2;
                                i16 = i3;
                                i14 = iD24;
                                i18 = iD25;
                                i19 = iD26;
                            }
                            i17 = iD16;
                            i21 = iD17;
                            i5 = i5;
                            i20 = iD27;
                            i22 = iD28;
                            i23 = iD29;
                            i7 = i7;
                            i24 = iD30;
                            if (dVarD0.isNull(i9)) {
                                strR2 = null;
                            } else {
                                strR2 = dVarD0.R1(i9);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper110 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper110, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(i12)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(i12);
                            }
                            i25 = i12;
                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper110, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                            if (dVarD0.isNull(i13)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(i13);
                            }
                            itineraryFacilityItemEntity.setFacilityName(strR4);
                            if (dVarD0.isNull(i14)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(i14);
                            }
                            itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                            if (dVarD0.isNull(i18)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(i18);
                            }
                            itineraryFacilityItemEntity.setLand(strR6);
                            if (dVarD0.isNull(i19)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i19);
                            }
                            itineraryFacilityItemEntity.setLocation(strR7);
                            if (dVarD0.isNull(i20)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i20);
                            }
                            itineraryFacilityItemEntity.setResortArea(strR8);
                            if (dVarD0.isNull(i22)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i22);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                            if (dVarD0.isNull(i23)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i23);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                            if (dVarD0.isNull(i24)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i24);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strR11);
                            if (dVarD0.isNull(iD9)) {
                                strR1 = null;
                            } else {
                                strR1 = dVarD0.R1(iD9);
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
                            VirtualQueueItemWrapper virtualQueueItemWrapper12 = new VirtualQueueItemWrapper();
                            dVar = dVarD0;
                            virtualQueueItemWrapper12.setVirtualQueueEntity(virtualQueueItemEntity);
                            virtualQueueItemWrapper12.setItineraryItem(itineraryItemEntity);
                            virtualQueueItemWrapper12.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            virtualQueueItemWrapper12.setGuests(linkedHashSet);
                            ArrayList arrayList13 = arrayList;
                            arrayList13.add(virtualQueueItemWrapper12);
                            iD2 = iD2;
                            arrayList = arrayList13;
                            aVar = map;
                            iD20 = i10;
                            iD18 = i5;
                            iD21 = i9;
                            dVarD0 = dVar;
                            iD3 = iD3;
                            iD26 = i19;
                            iD29 = i23;
                            iD30 = i24;
                            iD8 = i4;
                            iD17 = i21;
                            iD10 = iD10;
                            iD5 = iD5;
                            i26 = i11;
                            iD25 = i18;
                            iD14 = i15;
                            iD22 = i25;
                            iD4 = iD4;
                            iD28 = i22;
                            iD7 = iD7;
                            iD16 = i17;
                            i27 = i7;
                            iD24 = i14;
                            iD27 = i20;
                            iD = iD;
                            iD6 = iD6;
                            iD15 = i16;
                            iD23 = i13;
                            iD19 = iD19;
                        } else {
                            i10 = i6;
                            i11 = i8;
                            i15 = i2;
                            i13 = iD23;
                            i14 = iD24;
                            i18 = iD25;
                        }
                        i16 = i3;
                        i17 = iD16;
                        i21 = iD17;
                        i19 = iD26;
                        i20 = iD27;
                        i22 = iD28;
                        i23 = iD29;
                        i24 = iD30;
                        if (dVarD0.isNull(i9)) {
                            strR2 = null;
                        } else {
                            strR2 = dVarD0.R1(i9);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper111 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper111, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(i12)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(i12);
                        }
                        i25 = i12;
                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper111, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                        if (dVarD0.isNull(i13)) {
                            strR4 = null;
                        } else {
                            strR4 = dVarD0.R1(i13);
                        }
                        itineraryFacilityItemEntity.setFacilityName(strR4);
                        if (dVarD0.isNull(i14)) {
                            strR5 = null;
                        } else {
                            strR5 = dVarD0.R1(i14);
                        }
                        itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                        if (dVarD0.isNull(i18)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(i18);
                        }
                        itineraryFacilityItemEntity.setLand(strR6);
                        if (dVarD0.isNull(i19)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(i19);
                        }
                        itineraryFacilityItemEntity.setLocation(strR7);
                        if (dVarD0.isNull(i20)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(i20);
                        }
                        itineraryFacilityItemEntity.setResortArea(strR8);
                        if (dVarD0.isNull(i22)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(i22);
                        }
                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                        if (dVarD0.isNull(i23)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(i23);
                        }
                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                        if (dVarD0.isNull(i24)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(i24);
                        }
                        itineraryFacilityItemEntity.setDineEvent(strR11);
                        if (dVarD0.isNull(iD9)) {
                            strR1 = null;
                        } else {
                            strR1 = dVarD0.R1(iD9);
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
                        VirtualQueueItemWrapper virtualQueueItemWrapper13 = new VirtualQueueItemWrapper();
                        dVar = dVarD0;
                        virtualQueueItemWrapper13.setVirtualQueueEntity(virtualQueueItemEntity);
                        virtualQueueItemWrapper13.setItineraryItem(itineraryItemEntity);
                        virtualQueueItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        virtualQueueItemWrapper13.setGuests(linkedHashSet);
                        ArrayList arrayList14 = arrayList;
                        arrayList14.add(virtualQueueItemWrapper13);
                        iD2 = iD2;
                        arrayList = arrayList14;
                        aVar = map;
                        iD20 = i10;
                        iD18 = i5;
                        iD21 = i9;
                        dVarD0 = dVar;
                        iD3 = iD3;
                        iD26 = i19;
                        iD29 = i23;
                        iD30 = i24;
                        iD8 = i4;
                        iD17 = i21;
                        iD10 = iD10;
                        iD5 = iD5;
                        i26 = i11;
                        iD25 = i18;
                        iD14 = i15;
                        iD22 = i25;
                        iD4 = iD4;
                        iD28 = i22;
                        iD7 = iD7;
                        iD16 = i17;
                        i27 = i7;
                        iD24 = i14;
                        iD27 = i20;
                        iD = iD;
                        iD6 = iD6;
                        iD15 = i16;
                        iD23 = i13;
                        iD19 = iD19;
                    } else {
                        i10 = i6;
                        i11 = i8;
                        i12 = iD22;
                        i13 = iD23;
                        i14 = iD24;
                    }
                    virtualQueueItemWrapper13.setVirtualQueueEntity(virtualQueueItemEntity);
                    virtualQueueItemWrapper13.setItineraryItem(itineraryItemEntity);
                    virtualQueueItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                    virtualQueueItemWrapper13.setGuests(linkedHashSet);
                    ArrayList arrayList15 = arrayList;
                    arrayList15.add(virtualQueueItemWrapper13);
                    iD2 = iD2;
                    arrayList = arrayList15;
                    aVar = map;
                    iD20 = i10;
                    iD18 = i5;
                    iD21 = i9;
                    dVarD0 = dVar;
                    iD3 = iD3;
                    iD26 = i19;
                    iD29 = i23;
                    iD30 = i24;
                    iD8 = i4;
                    iD17 = i21;
                    iD10 = iD10;
                    iD5 = iD5;
                    i26 = i11;
                    iD25 = i18;
                    iD14 = i15;
                    iD22 = i25;
                    iD4 = iD4;
                    iD28 = i22;
                    iD7 = iD7;
                    iD16 = i17;
                    i27 = i7;
                    iD24 = i14;
                    iD27 = i20;
                    iD = iD;
                    iD6 = iD6;
                    iD15 = i16;
                    iD23 = i13;
                    iD19 = iD19;
                } catch (Throwable th) {
                    th = th;
                }
                i2 = iD14;
                i3 = iD15;
                i4 = iD8;
                i5 = iD18;
                i6 = iD20;
                if (dVarD0.isNull(iD9)) {
                    strR12 = null;
                } else {
                    strR12 = dVarD0.R1(iD9);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper20 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper20, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(iD10)) {
                    strR13 = null;
                } else {
                    strR13 = dVarD0.R1(iD10);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper20, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                if (dVarD0.isNull(iD11)) {
                    strR14 = null;
                } else {
                    strR14 = dVarD0.R1(iD11);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                if (dVarD0.isNull(i)) {
                    strR15 = null;
                } else {
                    strR15 = dVarD0.R1(i);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                if (dVarD0.isNull(i27)) {
                    strR16 = null;
                } else {
                    strR16 = dVarD0.R1(i27);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                if (dVarD0.isNull(i2)) {
                    strR17 = null;
                } else {
                    strR17 = dVarD0.R1(i2);
                }
                itineraryItemEntity.setType(strR17);
                i8 = i;
                i7 = i27;
                if (((int) dVarD0.getLong(i3)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarD0.isNull(iD16)) {
                    strR18 = null;
                } else {
                    strR18 = dVarD0.R1(iD16);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                if (dVarD0.isNull(iD17)) {
                    strR19 = null;
                } else {
                    strR19 = dVarD0.R1(iD17);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                if (dVarD0.isNull(i5)) {
                    strR20 = null;
                } else {
                    strR20 = dVarD0.R1(i5);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                if (dVarD0.isNull(iD19)) {
                    strR21 = null;
                } else {
                    strR21 = dVarD0.R1(iD19);
                }
                itineraryItemEntity.setAsset(strR21);
                if (dVarD0.isNull(i6)) {
                    strR22 = null;
                } else {
                    strR22 = dVarD0.R1(i6);
                }
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                i9 = iD21;
                i15 = i2;
                i16 = i3;
                i17 = iD16;
                i18 = iD25;
                i19 = iD26;
                i20 = iD27;
                i21 = iD17;
                i22 = iD28;
                i23 = iD29;
                i24 = iD30;
                if (dVarD0.isNull(i9)) {
                    strR2 = null;
                } else {
                    strR2 = dVarD0.R1(i9);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper112 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper112, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(i12)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(i12);
                }
                i25 = i12;
                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper112, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
                if (dVarD0.isNull(i13)) {
                    strR4 = null;
                } else {
                    strR4 = dVarD0.R1(i13);
                }
                itineraryFacilityItemEntity.setFacilityName(strR4);
                if (dVarD0.isNull(i14)) {
                    strR5 = null;
                } else {
                    strR5 = dVarD0.R1(i14);
                }
                itineraryFacilityItemEntity.setFacilityAvatarUrl(strR5);
                if (dVarD0.isNull(i18)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(i18);
                }
                itineraryFacilityItemEntity.setLand(strR6);
                if (dVarD0.isNull(i19)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i19);
                }
                itineraryFacilityItemEntity.setLocation(strR7);
                if (dVarD0.isNull(i20)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i20);
                }
                itineraryFacilityItemEntity.setResortArea(strR8);
                if (dVarD0.isNull(i22)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(i22);
                }
                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                if (dVarD0.isNull(i23)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(i23);
                }
                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                if (dVarD0.isNull(i24)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(i24);
                }
                itineraryFacilityItemEntity.setDineEvent(strR11);
                if (dVarD0.isNull(iD9)) {
                    strR1 = null;
                } else {
                    strR1 = dVarD0.R1(iD9);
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
                VirtualQueueItemWrapper virtualQueueItemWrapper14 = new VirtualQueueItemWrapper();
                dVar = dVarD0;
            }
            q9.d dVar2 = dVarD0;
            ArrayList arrayList16 = arrayList;
            dVar2.close();
            return arrayList16;
        } catch (Throwable th2) {
            th = th2;
            dVar = dVarD0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:167:0x03a3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03ab A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03b3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03bb A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03c3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:177:0x03cb A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:179:0x03d3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:181:0x03db A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:183:0x03e3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:185:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:186:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:195:0x0408  */
    /* JADX WARN: Code duplicated, block: B:198:0x0411  */
    /* JADX WARN: Code duplicated, block: B:199:0x0414 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0425  */
    /* JADX WARN: Code duplicated, block: B:203:0x0428 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:206:0x043b  */
    /* JADX WARN: Code duplicated, block: B:207:0x043e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:210:0x044b  */
    /* JADX WARN: Code duplicated, block: B:211:0x044e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:214:0x045b  */
    /* JADX WARN: Code duplicated, block: B:215:0x045e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:218:0x046b  */
    /* JADX WARN: Code duplicated, block: B:219:0x046e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:222:0x047b  */
    /* JADX WARN: Code duplicated, block: B:223:0x047e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:226:0x048b  */
    /* JADX WARN: Code duplicated, block: B:227:0x048e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:230:0x049b  */
    /* JADX WARN: Code duplicated, block: B:231:0x049e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:234:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:235:0x04ae A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:240:0x04be A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:242:0x04c5 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:243:0x04d3 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0115, B:20:0x011d, B:25:0x012f, B:27:0x0135, B:23:0x0128, B:29:0x0147, B:31:0x0159, B:34:0x0161, B:36:0x0167, B:38:0x016d, B:40:0x0173, B:42:0x0179, B:44:0x017f, B:46:0x0185, B:79:0x0216, B:81:0x021c, B:83:0x0222, B:85:0x0228, B:87:0x0230, B:89:0x0238, B:91:0x0240, B:93:0x0248, B:95:0x0250, B:97:0x0258, B:99:0x0260, B:101:0x0268, B:115:0x02b3, B:120:0x02c3, B:124:0x02d7, B:128:0x02ef, B:132:0x0303, B:136:0x0317, B:140:0x032b, B:144:0x0338, B:148:0x0348, B:152:0x035c, B:156:0x0370, B:160:0x0384, B:164:0x0394, B:165:0x039d, B:167:0x03a3, B:169:0x03ab, B:171:0x03b3, B:173:0x03bb, B:175:0x03c3, B:177:0x03cb, B:179:0x03d3, B:181:0x03db, B:183:0x03e3, B:196:0x040b, B:200:0x0418, B:204:0x042c, B:208:0x0442, B:212:0x0452, B:216:0x0462, B:220:0x0472, B:224:0x0482, B:228:0x0492, B:232:0x04a2, B:236:0x04b2, B:237:0x04b5, B:242:0x04c5, B:244:0x04d8, B:243:0x04d3, B:240:0x04be, B:235:0x04ae, B:231:0x049e, B:227:0x048e, B:223:0x047e, B:219:0x046e, B:215:0x045e, B:211:0x044e, B:207:0x043e, B:203:0x0428, B:199:0x0414, B:163:0x0390, B:159:0x0380, B:155:0x036c, B:151:0x0358, B:147:0x0344, B:139:0x0327, B:135:0x0313, B:131:0x02ff, B:127:0x02eb, B:123:0x02d3, B:119:0x02be, B:50:0x0190, B:54:0x019d, B:58:0x01b6, B:62:0x01ca, B:66:0x01e6, B:70:0x01f6, B:74:0x0203, B:78:0x0213, B:77:0x020f, B:69:0x01f2, B:65:0x01e2, B:61:0x01c6, B:57:0x01b2, B:53:0x0199, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:250:0x000d }] */
    public static final VirtualQueueItemWrapper getVQItem$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, SecurityStringWrapper securityStringWrapper2, VirtualQueueItemDao_Impl virtualQueueItemDao_Impl, q9.b bVar) {
        VirtualQueueItemWrapper virtualQueueItemWrapper;
        VirtualQueueItemEntity virtualQueueItemEntity;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ItineraryItemEntity itineraryItemEntity;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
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
            int iD2 = m9.o.d(dVarD0, "boardingGroup");
            int iD3 = m9.o.d(dVarD0, "status");
            int iD4 = m9.o.d(dVarD0, "lineWaitTime");
            int iD5 = m9.o.d(dVarD0, "expectedSummoningTime");
            int iD6 = m9.o.d(dVarD0, "contentId");
            int iD7 = m9.o.d(dVarD0, "redeemWithBarcode");
            int iD8 = m9.o.d(dVarD0, "queueId");
            int iD9 = m9.o.d(dVarD0, "id");
            int iD10 = m9.o.d(dVarD0, "user_swid");
            int iD11 = m9.o.d(dVarD0, "entity_status");
            int iD12 = m9.o.d(dVarD0, "last_update");
            int iD13 = m9.o.d(dVarD0, "owner_id");
            int iD14 = m9.o.d(dVarD0, "type");
            int iD15 = m9.o.d(dVarD0, "manageable");
            int iD16 = m9.o.d(dVarD0, "start_date_time");
            int iD17 = m9.o.d(dVarD0, "end_date_time");
            int iD18 = m9.o.d(dVarD0, "party_mix");
            int iD19 = m9.o.d(dVarD0, "asset");
            int iD20 = m9.o.d(dVarD0, "links");
            int iD21 = m9.o.d(dVarD0, "facility_itinerary_id");
            int iD22 = m9.o.d(dVarD0, "facility_id");
            int iD23 = m9.o.d(dVarD0, "facility_name");
            int iD24 = m9.o.d(dVarD0, "facility_avatar_url");
            int iD25 = m9.o.d(dVarD0, "land");
            int iD26 = m9.o.d(dVarD0, "location");
            int iD27 = m9.o.d(dVarD0, "resort_area");
            int iD28 = m9.o.d(dVarD0, "resort_check_in_time");
            int iD29 = m9.o.d(dVarD0, "resort_check_out_time");
            int iD30 = m9.o.d(dVarD0, "dine_event");
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                virtualQueueItemWrapper = null;
                if (!dVarD0.B0()) {
                    break;
                }
                iD13 = iD13;
                String strR12 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                if (strR12 != null && !aVar.containsKey(strR12)) {
                    aVar.put(strR12, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i19 = iD12;
            int i20 = iD13;
            dVarD0.reset();
            virtualQueueItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            if (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8)) {
                    virtualQueueItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    virtualQueueItemEntity = new VirtualQueueItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    virtualQueueItemEntity.setBoardingGroup(VirtualQueueConverter.stringToBoardingGroup(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    virtualQueueItemEntity.setStatus(VirtualQueueConverter.stringToVirtualQueueStatus(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3)));
                    virtualQueueItemEntity.setLineWaitTime((int) dVarD0.getLong(iD4));
                    virtualQueueItemEntity.setExpectedSummoningTime(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5));
                    virtualQueueItemEntity.setContentId(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6));
                    virtualQueueItemEntity.setRedeemWithBarcode(((int) dVarD0.getLong(iD7)) != 0);
                    virtualQueueItemEntity.setQueueId(dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8));
                }
                if (dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                    i9 = i19;
                    if (dVarD0.isNull(i9)) {
                        i8 = i20;
                        if (dVarD0.isNull(i8)) {
                            i = iD14;
                            if (dVarD0.isNull(i)) {
                                i2 = iD15;
                                if (dVarD0.isNull(i2)) {
                                    i3 = iD16;
                                    if (dVarD0.isNull(i3)) {
                                        i4 = iD17;
                                        if (dVarD0.isNull(i4)) {
                                            i5 = iD18;
                                            if (dVarD0.isNull(i5)) {
                                                i6 = iD19;
                                                if (dVarD0.isNull(i6)) {
                                                    i7 = iD20;
                                                    if (dVarD0.isNull(i7)) {
                                                        itineraryItemEntity = null;
                                                    }
                                                    if (dVarD0.isNull(iD21)) {
                                                        i10 = iD22;
                                                        if (dVarD0.isNull(i10)) {
                                                            i11 = iD23;
                                                            if (dVarD0.isNull(i11)) {
                                                                i12 = iD24;
                                                                if (dVarD0.isNull(i12)) {
                                                                    i13 = iD25;
                                                                    if (dVarD0.isNull(i13)) {
                                                                        i14 = iD26;
                                                                        if (dVarD0.isNull(i14)) {
                                                                            i15 = iD27;
                                                                            if (dVarD0.isNull(i15)) {
                                                                                i16 = iD28;
                                                                                if (dVarD0.isNull(i16)) {
                                                                                    i17 = iD29;
                                                                                    if (dVarD0.isNull(i17)) {
                                                                                        i18 = iD30;
                                                                                        if (!dVarD0.isNull(i18)) {
                                                                                            itineraryFacilityItemEntity = null;
                                                                                        }
                                                                                        strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                                                        if (strR1 != null) {
                                                                                            Object value = MapsKt.getValue(aVar, strR1);
                                                                                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                                                                            linkedHashSet = (Set) value;
                                                                                        } else {
                                                                                            linkedHashSet = new LinkedHashSet<>();
                                                                                        }
                                                                                        VirtualQueueItemWrapper virtualQueueItemWrapper2 = new VirtualQueueItemWrapper();
                                                                                        virtualQueueItemWrapper2.setVirtualQueueEntity(virtualQueueItemEntity);
                                                                                        virtualQueueItemWrapper2.setItineraryItem(itineraryItemEntity);
                                                                                        virtualQueueItemWrapper2.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                                        virtualQueueItemWrapper2.setGuests(linkedHashSet);
                                                                                        virtualQueueItemWrapper = virtualQueueItemWrapper2;
                                                                                    }
                                                                                    if (dVarD0.isNull(iD21)) {
                                                                                        strR2 = null;
                                                                                    } else {
                                                                                        strR2 = dVarD0.R1(iD21);
                                                                                    }
                                                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                                                    if (dVarD0.isNull(i10)) {
                                                                                        strR3 = null;
                                                                                    } else {
                                                                                        strR3 = dVarD0.R1(i10);
                                                                                    }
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
                                                                                    if (dVarD0.isNull(i13)) {
                                                                                        strR6 = null;
                                                                                    } else {
                                                                                        strR6 = dVarD0.R1(i13);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setLand(strR6);
                                                                                    if (dVarD0.isNull(i14)) {
                                                                                        strR7 = null;
                                                                                    } else {
                                                                                        strR7 = dVarD0.R1(i14);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setLocation(strR7);
                                                                                    if (dVarD0.isNull(i15)) {
                                                                                        strR8 = null;
                                                                                    } else {
                                                                                        strR8 = dVarD0.R1(i15);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                                                                    if (dVarD0.isNull(i16)) {
                                                                                        strR9 = null;
                                                                                    } else {
                                                                                        strR9 = dVarD0.R1(i16);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                                    if (dVarD0.isNull(i17)) {
                                                                                        strR10 = null;
                                                                                    } else {
                                                                                        strR10 = dVarD0.R1(i17);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                                    if (dVarD0.isNull(i18)) {
                                                                                        strR11 = null;
                                                                                    } else {
                                                                                        strR11 = dVarD0.R1(i18);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                                    strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                                                    if (strR1 != null) {
                                                                                        Object value2 = MapsKt.getValue(aVar, strR1);
                                                                                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                                                                        linkedHashSet = (Set) value2;
                                                                                    } else {
                                                                                        linkedHashSet = new LinkedHashSet<>();
                                                                                    }
                                                                                    VirtualQueueItemWrapper virtualQueueItemWrapper3 = new VirtualQueueItemWrapper();
                                                                                    virtualQueueItemWrapper3.setVirtualQueueEntity(virtualQueueItemEntity);
                                                                                    virtualQueueItemWrapper3.setItineraryItem(itineraryItemEntity);
                                                                                    virtualQueueItemWrapper3.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                                    virtualQueueItemWrapper3.setGuests(linkedHashSet);
                                                                                    virtualQueueItemWrapper = virtualQueueItemWrapper3;
                                                                                }
                                                                                i18 = iD30;
                                                                                if (dVarD0.isNull(iD21)) {
                                                                                    strR2 = null;
                                                                                } else {
                                                                                    strR2 = dVarD0.R1(iD21);
                                                                                }
                                                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                                                if (dVarD0.isNull(i10)) {
                                                                                    strR3 = null;
                                                                                } else {
                                                                                    strR3 = dVarD0.R1(i10);
                                                                                }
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
                                                                                if (dVarD0.isNull(i13)) {
                                                                                    strR6 = null;
                                                                                } else {
                                                                                    strR6 = dVarD0.R1(i13);
                                                                                }
                                                                                itineraryFacilityItemEntity.setLand(strR6);
                                                                                if (dVarD0.isNull(i14)) {
                                                                                    strR7 = null;
                                                                                } else {
                                                                                    strR7 = dVarD0.R1(i14);
                                                                                }
                                                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                                                if (dVarD0.isNull(i15)) {
                                                                                    strR8 = null;
                                                                                } else {
                                                                                    strR8 = dVarD0.R1(i15);
                                                                                }
                                                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                                                if (dVarD0.isNull(i16)) {
                                                                                    strR9 = null;
                                                                                } else {
                                                                                    strR9 = dVarD0.R1(i16);
                                                                                }
                                                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                                if (dVarD0.isNull(i17)) {
                                                                                    strR10 = null;
                                                                                } else {
                                                                                    strR10 = dVarD0.R1(i17);
                                                                                }
                                                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                                if (dVarD0.isNull(i18)) {
                                                                                    strR11 = null;
                                                                                } else {
                                                                                    strR11 = dVarD0.R1(i18);
                                                                                }
                                                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                                strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                                                if (strR1 != null) {
                                                                                    Object value3 = MapsKt.getValue(aVar, strR1);
                                                                                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                                                                    linkedHashSet = (Set) value3;
                                                                                } else {
                                                                                    linkedHashSet = new LinkedHashSet<>();
                                                                                }
                                                                                VirtualQueueItemWrapper virtualQueueItemWrapper4 = new VirtualQueueItemWrapper();
                                                                                virtualQueueItemWrapper4.setVirtualQueueEntity(virtualQueueItemEntity);
                                                                                virtualQueueItemWrapper4.setItineraryItem(itineraryItemEntity);
                                                                                virtualQueueItemWrapper4.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                                virtualQueueItemWrapper4.setGuests(linkedHashSet);
                                                                                virtualQueueItemWrapper = virtualQueueItemWrapper4;
                                                                            }
                                                                            i17 = iD29;
                                                                            i18 = iD30;
                                                                            if (dVarD0.isNull(iD21)) {
                                                                                strR2 = null;
                                                                            } else {
                                                                                strR2 = dVarD0.R1(iD21);
                                                                            }
                                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                                                            if (dVarD0.isNull(i10)) {
                                                                                strR3 = null;
                                                                            } else {
                                                                                strR3 = dVarD0.R1(i10);
                                                                            }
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
                                                                            if (dVarD0.isNull(i13)) {
                                                                                strR6 = null;
                                                                            } else {
                                                                                strR6 = dVarD0.R1(i13);
                                                                            }
                                                                            itineraryFacilityItemEntity.setLand(strR6);
                                                                            if (dVarD0.isNull(i14)) {
                                                                                strR7 = null;
                                                                            } else {
                                                                                strR7 = dVarD0.R1(i14);
                                                                            }
                                                                            itineraryFacilityItemEntity.setLocation(strR7);
                                                                            if (dVarD0.isNull(i15)) {
                                                                                strR8 = null;
                                                                            } else {
                                                                                strR8 = dVarD0.R1(i15);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                                                            if (dVarD0.isNull(i16)) {
                                                                                strR9 = null;
                                                                            } else {
                                                                                strR9 = dVarD0.R1(i16);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                            if (dVarD0.isNull(i17)) {
                                                                                strR10 = null;
                                                                            } else {
                                                                                strR10 = dVarD0.R1(i17);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                            if (dVarD0.isNull(i18)) {
                                                                                strR11 = null;
                                                                            } else {
                                                                                strR11 = dVarD0.R1(i18);
                                                                            }
                                                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                            strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                                            if (strR1 != null) {
                                                                                Object value4 = MapsKt.getValue(aVar, strR1);
                                                                                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                                                                linkedHashSet = (Set) value4;
                                                                            } else {
                                                                                linkedHashSet = new LinkedHashSet<>();
                                                                            }
                                                                            VirtualQueueItemWrapper virtualQueueItemWrapper5 = new VirtualQueueItemWrapper();
                                                                            virtualQueueItemWrapper5.setVirtualQueueEntity(virtualQueueItemEntity);
                                                                            virtualQueueItemWrapper5.setItineraryItem(itineraryItemEntity);
                                                                            virtualQueueItemWrapper5.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                            virtualQueueItemWrapper5.setGuests(linkedHashSet);
                                                                            virtualQueueItemWrapper = virtualQueueItemWrapper5;
                                                                        }
                                                                        i16 = iD28;
                                                                        i17 = iD29;
                                                                        i18 = iD30;
                                                                        if (dVarD0.isNull(iD21)) {
                                                                            strR2 = null;
                                                                        } else {
                                                                            strR2 = dVarD0.R1(iD21);
                                                                        }
                                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                                                        if (dVarD0.isNull(i10)) {
                                                                            strR3 = null;
                                                                        } else {
                                                                            strR3 = dVarD0.R1(i10);
                                                                        }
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
                                                                        if (dVarD0.isNull(i13)) {
                                                                            strR6 = null;
                                                                        } else {
                                                                            strR6 = dVarD0.R1(i13);
                                                                        }
                                                                        itineraryFacilityItemEntity.setLand(strR6);
                                                                        if (dVarD0.isNull(i14)) {
                                                                            strR7 = null;
                                                                        } else {
                                                                            strR7 = dVarD0.R1(i14);
                                                                        }
                                                                        itineraryFacilityItemEntity.setLocation(strR7);
                                                                        if (dVarD0.isNull(i15)) {
                                                                            strR8 = null;
                                                                        } else {
                                                                            strR8 = dVarD0.R1(i15);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                                                        if (dVarD0.isNull(i16)) {
                                                                            strR9 = null;
                                                                        } else {
                                                                            strR9 = dVarD0.R1(i16);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                        if (dVarD0.isNull(i17)) {
                                                                            strR10 = null;
                                                                        } else {
                                                                            strR10 = dVarD0.R1(i17);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                        if (dVarD0.isNull(i18)) {
                                                                            strR11 = null;
                                                                        } else {
                                                                            strR11 = dVarD0.R1(i18);
                                                                        }
                                                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                        strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                                        if (strR1 != null) {
                                                                            Object value5 = MapsKt.getValue(aVar, strR1);
                                                                            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                                                            linkedHashSet = (Set) value5;
                                                                        } else {
                                                                            linkedHashSet = new LinkedHashSet<>();
                                                                        }
                                                                        VirtualQueueItemWrapper virtualQueueItemWrapper6 = new VirtualQueueItemWrapper();
                                                                        virtualQueueItemWrapper6.setVirtualQueueEntity(virtualQueueItemEntity);
                                                                        virtualQueueItemWrapper6.setItineraryItem(itineraryItemEntity);
                                                                        virtualQueueItemWrapper6.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                        virtualQueueItemWrapper6.setGuests(linkedHashSet);
                                                                        virtualQueueItemWrapper = virtualQueueItemWrapper6;
                                                                    }
                                                                    i15 = iD27;
                                                                    i16 = iD28;
                                                                    i17 = iD29;
                                                                    i18 = iD30;
                                                                    if (dVarD0.isNull(iD21)) {
                                                                        strR2 = null;
                                                                    } else {
                                                                        strR2 = dVarD0.R1(iD21);
                                                                    }
                                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                                                                    if (dVarD0.isNull(i10)) {
                                                                        strR3 = null;
                                                                    } else {
                                                                        strR3 = dVarD0.R1(i10);
                                                                    }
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
                                                                    if (dVarD0.isNull(i13)) {
                                                                        strR6 = null;
                                                                    } else {
                                                                        strR6 = dVarD0.R1(i13);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLand(strR6);
                                                                    if (dVarD0.isNull(i14)) {
                                                                        strR7 = null;
                                                                    } else {
                                                                        strR7 = dVarD0.R1(i14);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLocation(strR7);
                                                                    if (dVarD0.isNull(i15)) {
                                                                        strR8 = null;
                                                                    } else {
                                                                        strR8 = dVarD0.R1(i15);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                                                    if (dVarD0.isNull(i16)) {
                                                                        strR9 = null;
                                                                    } else {
                                                                        strR9 = dVarD0.R1(i16);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                    if (dVarD0.isNull(i17)) {
                                                                        strR10 = null;
                                                                    } else {
                                                                        strR10 = dVarD0.R1(i17);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                    if (dVarD0.isNull(i18)) {
                                                                        strR11 = null;
                                                                    } else {
                                                                        strR11 = dVarD0.R1(i18);
                                                                    }
                                                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                    strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                                    if (strR1 != null) {
                                                                        Object value6 = MapsKt.getValue(aVar, strR1);
                                                                        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                                                                        linkedHashSet = (Set) value6;
                                                                    } else {
                                                                        linkedHashSet = new LinkedHashSet<>();
                                                                    }
                                                                    VirtualQueueItemWrapper virtualQueueItemWrapper7 = new VirtualQueueItemWrapper();
                                                                    virtualQueueItemWrapper7.setVirtualQueueEntity(virtualQueueItemEntity);
                                                                    virtualQueueItemWrapper7.setItineraryItem(itineraryItemEntity);
                                                                    virtualQueueItemWrapper7.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                    virtualQueueItemWrapper7.setGuests(linkedHashSet);
                                                                    virtualQueueItemWrapper = virtualQueueItemWrapper7;
                                                                }
                                                                i14 = iD26;
                                                                i15 = iD27;
                                                                i16 = iD28;
                                                                i17 = iD29;
                                                                i18 = iD30;
                                                                if (dVarD0.isNull(iD21)) {
                                                                    strR2 = null;
                                                                } else {
                                                                    strR2 = dVarD0.R1(iD21);
                                                                }
                                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                                                                if (dVarD0.isNull(i10)) {
                                                                    strR3 = null;
                                                                } else {
                                                                    strR3 = dVarD0.R1(i10);
                                                                }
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
                                                                if (dVarD0.isNull(i13)) {
                                                                    strR6 = null;
                                                                } else {
                                                                    strR6 = dVarD0.R1(i13);
                                                                }
                                                                itineraryFacilityItemEntity.setLand(strR6);
                                                                if (dVarD0.isNull(i14)) {
                                                                    strR7 = null;
                                                                } else {
                                                                    strR7 = dVarD0.R1(i14);
                                                                }
                                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                                if (dVarD0.isNull(i15)) {
                                                                    strR8 = null;
                                                                } else {
                                                                    strR8 = dVarD0.R1(i15);
                                                                }
                                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                                if (dVarD0.isNull(i16)) {
                                                                    strR9 = null;
                                                                } else {
                                                                    strR9 = dVarD0.R1(i16);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                if (dVarD0.isNull(i17)) {
                                                                    strR10 = null;
                                                                } else {
                                                                    strR10 = dVarD0.R1(i17);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                if (dVarD0.isNull(i18)) {
                                                                    strR11 = null;
                                                                } else {
                                                                    strR11 = dVarD0.R1(i18);
                                                                }
                                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                                if (strR1 != null) {
                                                                    Object value7 = MapsKt.getValue(aVar, strR1);
                                                                    Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                                                                    linkedHashSet = (Set) value7;
                                                                } else {
                                                                    linkedHashSet = new LinkedHashSet<>();
                                                                }
                                                                VirtualQueueItemWrapper virtualQueueItemWrapper8 = new VirtualQueueItemWrapper();
                                                                virtualQueueItemWrapper8.setVirtualQueueEntity(virtualQueueItemEntity);
                                                                virtualQueueItemWrapper8.setItineraryItem(itineraryItemEntity);
                                                                virtualQueueItemWrapper8.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                virtualQueueItemWrapper8.setGuests(linkedHashSet);
                                                                virtualQueueItemWrapper = virtualQueueItemWrapper8;
                                                            }
                                                            i13 = iD25;
                                                            i14 = iD26;
                                                            i15 = iD27;
                                                            i16 = iD28;
                                                            i17 = iD29;
                                                            i18 = iD30;
                                                            if (dVarD0.isNull(iD21)) {
                                                                strR2 = null;
                                                            } else {
                                                                strR2 = dVarD0.R1(iD21);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                                                            if (dVarD0.isNull(i10)) {
                                                                strR3 = null;
                                                            } else {
                                                                strR3 = dVarD0.R1(i10);
                                                            }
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
                                                            if (dVarD0.isNull(i13)) {
                                                                strR6 = null;
                                                            } else {
                                                                strR6 = dVarD0.R1(i13);
                                                            }
                                                            itineraryFacilityItemEntity.setLand(strR6);
                                                            if (dVarD0.isNull(i14)) {
                                                                strR7 = null;
                                                            } else {
                                                                strR7 = dVarD0.R1(i14);
                                                            }
                                                            itineraryFacilityItemEntity.setLocation(strR7);
                                                            if (dVarD0.isNull(i15)) {
                                                                strR8 = null;
                                                            } else {
                                                                strR8 = dVarD0.R1(i15);
                                                            }
                                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                                            if (dVarD0.isNull(i16)) {
                                                                strR9 = null;
                                                            } else {
                                                                strR9 = dVarD0.R1(i16);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                            if (dVarD0.isNull(i17)) {
                                                                strR10 = null;
                                                            } else {
                                                                strR10 = dVarD0.R1(i17);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                            if (dVarD0.isNull(i18)) {
                                                                strR11 = null;
                                                            } else {
                                                                strR11 = dVarD0.R1(i18);
                                                            }
                                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                                            strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                            if (strR1 != null) {
                                                                Object value8 = MapsKt.getValue(aVar, strR1);
                                                                Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                                                                linkedHashSet = (Set) value8;
                                                            } else {
                                                                linkedHashSet = new LinkedHashSet<>();
                                                            }
                                                            VirtualQueueItemWrapper virtualQueueItemWrapper9 = new VirtualQueueItemWrapper();
                                                            virtualQueueItemWrapper9.setVirtualQueueEntity(virtualQueueItemEntity);
                                                            virtualQueueItemWrapper9.setItineraryItem(itineraryItemEntity);
                                                            virtualQueueItemWrapper9.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                            virtualQueueItemWrapper9.setGuests(linkedHashSet);
                                                            virtualQueueItemWrapper = virtualQueueItemWrapper9;
                                                        }
                                                        i12 = iD24;
                                                        i13 = iD25;
                                                        i14 = iD26;
                                                        i15 = iD27;
                                                        i16 = iD28;
                                                        i17 = iD29;
                                                        i18 = iD30;
                                                        if (dVarD0.isNull(iD21)) {
                                                            strR2 = null;
                                                        } else {
                                                            strR2 = dVarD0.R1(iD21);
                                                        }
                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper9 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper9, "stringToSecurityStringWrapper(...)");
                                                        if (dVarD0.isNull(i10)) {
                                                            strR3 = null;
                                                        } else {
                                                            strR3 = dVarD0.R1(i10);
                                                        }
                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper9, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                                                        if (dVarD0.isNull(i13)) {
                                                            strR6 = null;
                                                        } else {
                                                            strR6 = dVarD0.R1(i13);
                                                        }
                                                        itineraryFacilityItemEntity.setLand(strR6);
                                                        if (dVarD0.isNull(i14)) {
                                                            strR7 = null;
                                                        } else {
                                                            strR7 = dVarD0.R1(i14);
                                                        }
                                                        itineraryFacilityItemEntity.setLocation(strR7);
                                                        if (dVarD0.isNull(i15)) {
                                                            strR8 = null;
                                                        } else {
                                                            strR8 = dVarD0.R1(i15);
                                                        }
                                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                                        if (dVarD0.isNull(i16)) {
                                                            strR9 = null;
                                                        } else {
                                                            strR9 = dVarD0.R1(i16);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                        if (dVarD0.isNull(i17)) {
                                                            strR10 = null;
                                                        } else {
                                                            strR10 = dVarD0.R1(i17);
                                                        }
                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                        if (dVarD0.isNull(i18)) {
                                                            strR11 = null;
                                                        } else {
                                                            strR11 = dVarD0.R1(i18);
                                                        }
                                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                                        strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                        if (strR1 != null) {
                                                            Object value9 = MapsKt.getValue(aVar, strR1);
                                                            Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                                                            linkedHashSet = (Set) value9;
                                                        } else {
                                                            linkedHashSet = new LinkedHashSet<>();
                                                        }
                                                        VirtualQueueItemWrapper virtualQueueItemWrapper10 = new VirtualQueueItemWrapper();
                                                        virtualQueueItemWrapper10.setVirtualQueueEntity(virtualQueueItemEntity);
                                                        virtualQueueItemWrapper10.setItineraryItem(itineraryItemEntity);
                                                        virtualQueueItemWrapper10.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                        virtualQueueItemWrapper10.setGuests(linkedHashSet);
                                                        virtualQueueItemWrapper = virtualQueueItemWrapper10;
                                                    } else {
                                                        i10 = iD22;
                                                    }
                                                    i11 = iD23;
                                                    i12 = iD24;
                                                    i13 = iD25;
                                                    i14 = iD26;
                                                    i15 = iD27;
                                                    i16 = iD28;
                                                    i17 = iD29;
                                                    i18 = iD30;
                                                    if (dVarD0.isNull(iD21)) {
                                                        strR2 = null;
                                                    } else {
                                                        strR2 = dVarD0.R1(iD21);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper10 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper10, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(i10)) {
                                                        strR3 = null;
                                                    } else {
                                                        strR3 = dVarD0.R1(i10);
                                                    }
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
                                                    if (dVarD0.isNull(i13)) {
                                                        strR6 = null;
                                                    } else {
                                                        strR6 = dVarD0.R1(i13);
                                                    }
                                                    itineraryFacilityItemEntity.setLand(strR6);
                                                    if (dVarD0.isNull(i14)) {
                                                        strR7 = null;
                                                    } else {
                                                        strR7 = dVarD0.R1(i14);
                                                    }
                                                    itineraryFacilityItemEntity.setLocation(strR7);
                                                    if (dVarD0.isNull(i15)) {
                                                        strR8 = null;
                                                    } else {
                                                        strR8 = dVarD0.R1(i15);
                                                    }
                                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                                    if (dVarD0.isNull(i16)) {
                                                        strR9 = null;
                                                    } else {
                                                        strR9 = dVarD0.R1(i16);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                    if (dVarD0.isNull(i17)) {
                                                        strR10 = null;
                                                    } else {
                                                        strR10 = dVarD0.R1(i17);
                                                    }
                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                    if (dVarD0.isNull(i18)) {
                                                        strR11 = null;
                                                    } else {
                                                        strR11 = dVarD0.R1(i18);
                                                    }
                                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                                    strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                    if (strR1 != null) {
                                                        Object value10 = MapsKt.getValue(aVar, strR1);
                                                        Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                                                        linkedHashSet = (Set) value10;
                                                    } else {
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    VirtualQueueItemWrapper virtualQueueItemWrapper11 = new VirtualQueueItemWrapper();
                                                    virtualQueueItemWrapper11.setVirtualQueueEntity(virtualQueueItemEntity);
                                                    virtualQueueItemWrapper11.setItineraryItem(itineraryItemEntity);
                                                    virtualQueueItemWrapper11.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    virtualQueueItemWrapper11.setGuests(linkedHashSet);
                                                    virtualQueueItemWrapper = virtualQueueItemWrapper11;
                                                }
                                            }
                                            i7 = iD20;
                                        }
                                        i6 = iD19;
                                        i7 = iD20;
                                    }
                                    i5 = iD18;
                                    i6 = iD19;
                                    i7 = iD20;
                                }
                                i4 = iD17;
                                i5 = iD18;
                                i6 = iD19;
                                i7 = iD20;
                            }
                            i3 = iD16;
                            i4 = iD17;
                            i5 = iD18;
                            i6 = iD19;
                            i7 = iD20;
                        } else {
                            i = iD14;
                        }
                        i2 = iD15;
                        i3 = iD16;
                        i4 = iD17;
                        i5 = iD18;
                        i6 = iD19;
                        i7 = iD20;
                    } else {
                        i = iD14;
                        i2 = iD15;
                        i3 = iD16;
                        i4 = iD17;
                        i5 = iD18;
                        i6 = iD19;
                        i7 = iD20;
                        i8 = i20;
                    }
                } else {
                    i = iD14;
                    i2 = iD15;
                    i3 = iD16;
                    i4 = iD17;
                    i5 = iD18;
                    i6 = iD19;
                    i7 = iD20;
                    i8 = i20;
                    i9 = i19;
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper11 = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9));
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper11, "stringToSecurityStringWrapper(...)");
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper11, CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD10) ? null : dVarD0.R1(iD10)));
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(dVarD0.isNull(iD11) ? null : dVarD0.R1(iD11)));
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(dVarD0.isNull(i9) ? null : dVarD0.R1(i9)));
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(i8) ? null : dVarD0.R1(i8)));
                itineraryItemEntity.setType(dVarD0.isNull(i) ? null : dVarD0.R1(i));
                itineraryItemEntity.setManageable(((int) dVarD0.getLong(i2)) != 0);
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(i3) ? null : dVarD0.R1(i3)));
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(i4) ? null : dVarD0.R1(i4)));
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(dVarD0.isNull(i5) ? null : dVarD0.R1(i5)));
                itineraryItemEntity.setAsset(dVarD0.isNull(i6) ? null : dVarD0.R1(i6));
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(dVarD0.isNull(i7) ? null : dVarD0.R1(i7)));
                if (dVarD0.isNull(iD21)) {
                    i10 = iD22;
                    if (dVarD0.isNull(i10)) {
                        i11 = iD23;
                        if (dVarD0.isNull(i11)) {
                            i12 = iD24;
                            if (dVarD0.isNull(i12)) {
                                i13 = iD25;
                                if (dVarD0.isNull(i13)) {
                                    i14 = iD26;
                                    if (dVarD0.isNull(i14)) {
                                        i15 = iD27;
                                        if (dVarD0.isNull(i15)) {
                                            i16 = iD28;
                                            if (dVarD0.isNull(i16)) {
                                                i17 = iD29;
                                                if (dVarD0.isNull(i17)) {
                                                    i18 = iD30;
                                                    if (!dVarD0.isNull(i18)) {
                                                        itineraryFacilityItemEntity = null;
                                                    }
                                                    strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                    if (strR1 != null) {
                                                        Object value11 = MapsKt.getValue(aVar, strR1);
                                                        Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                                                        linkedHashSet = (Set) value11;
                                                    } else {
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    VirtualQueueItemWrapper virtualQueueItemWrapper12 = new VirtualQueueItemWrapper();
                                                    virtualQueueItemWrapper12.setVirtualQueueEntity(virtualQueueItemEntity);
                                                    virtualQueueItemWrapper12.setItineraryItem(itineraryItemEntity);
                                                    virtualQueueItemWrapper12.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    virtualQueueItemWrapper12.setGuests(linkedHashSet);
                                                    virtualQueueItemWrapper = virtualQueueItemWrapper12;
                                                }
                                                if (dVarD0.isNull(iD21)) {
                                                    strR2 = null;
                                                } else {
                                                    strR2 = dVarD0.R1(iD21);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper12 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper12, "stringToSecurityStringWrapper(...)");
                                                if (dVarD0.isNull(i10)) {
                                                    strR3 = null;
                                                } else {
                                                    strR3 = dVarD0.R1(i10);
                                                }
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
                                                if (dVarD0.isNull(i13)) {
                                                    strR6 = null;
                                                } else {
                                                    strR6 = dVarD0.R1(i13);
                                                }
                                                itineraryFacilityItemEntity.setLand(strR6);
                                                if (dVarD0.isNull(i14)) {
                                                    strR7 = null;
                                                } else {
                                                    strR7 = dVarD0.R1(i14);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                if (dVarD0.isNull(i15)) {
                                                    strR8 = null;
                                                } else {
                                                    strR8 = dVarD0.R1(i15);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                if (dVarD0.isNull(i16)) {
                                                    strR9 = null;
                                                } else {
                                                    strR9 = dVarD0.R1(i16);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                if (dVarD0.isNull(i17)) {
                                                    strR10 = null;
                                                } else {
                                                    strR10 = dVarD0.R1(i17);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                if (dVarD0.isNull(i18)) {
                                                    strR11 = null;
                                                } else {
                                                    strR11 = dVarD0.R1(i18);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                                if (strR1 != null) {
                                                    Object value12 = MapsKt.getValue(aVar, strR1);
                                                    Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                                                    linkedHashSet = (Set) value12;
                                                } else {
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                VirtualQueueItemWrapper virtualQueueItemWrapper13 = new VirtualQueueItemWrapper();
                                                virtualQueueItemWrapper13.setVirtualQueueEntity(virtualQueueItemEntity);
                                                virtualQueueItemWrapper13.setItineraryItem(itineraryItemEntity);
                                                virtualQueueItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                virtualQueueItemWrapper13.setGuests(linkedHashSet);
                                                virtualQueueItemWrapper = virtualQueueItemWrapper13;
                                            }
                                            i18 = iD30;
                                            if (dVarD0.isNull(iD21)) {
                                                strR2 = null;
                                            } else {
                                                strR2 = dVarD0.R1(iD21);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper13 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper13, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(i10)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(i10);
                                            }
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
                                            if (dVarD0.isNull(i13)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i13);
                                            }
                                            itineraryFacilityItemEntity.setLand(strR6);
                                            if (dVarD0.isNull(i14)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i14);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strR7);
                                            if (dVarD0.isNull(i15)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i15);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                            if (dVarD0.isNull(i16)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i16);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                            if (dVarD0.isNull(i17)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i17);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                            if (dVarD0.isNull(i18)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i18);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                            strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                            if (strR1 != null) {
                                                Object value13 = MapsKt.getValue(aVar, strR1);
                                                Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                                                linkedHashSet = (Set) value13;
                                            } else {
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            VirtualQueueItemWrapper virtualQueueItemWrapper14 = new VirtualQueueItemWrapper();
                                            virtualQueueItemWrapper14.setVirtualQueueEntity(virtualQueueItemEntity);
                                            virtualQueueItemWrapper14.setItineraryItem(itineraryItemEntity);
                                            virtualQueueItemWrapper14.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            virtualQueueItemWrapper14.setGuests(linkedHashSet);
                                            virtualQueueItemWrapper = virtualQueueItemWrapper14;
                                        }
                                        i17 = iD29;
                                        i18 = iD30;
                                        if (dVarD0.isNull(iD21)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(iD21);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper14 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper14, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i10)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i10);
                                        }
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
                                        if (dVarD0.isNull(i13)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i13);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i14)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i14);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i15)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i15);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i16)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i16);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i17)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i17);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i18)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i18);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                        if (strR1 != null) {
                                            Object value14 = MapsKt.getValue(aVar, strR1);
                                            Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                                            linkedHashSet = (Set) value14;
                                        } else {
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        VirtualQueueItemWrapper virtualQueueItemWrapper15 = new VirtualQueueItemWrapper();
                                        virtualQueueItemWrapper15.setVirtualQueueEntity(virtualQueueItemEntity);
                                        virtualQueueItemWrapper15.setItineraryItem(itineraryItemEntity);
                                        virtualQueueItemWrapper15.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        virtualQueueItemWrapper15.setGuests(linkedHashSet);
                                        virtualQueueItemWrapper = virtualQueueItemWrapper15;
                                    }
                                    i16 = iD28;
                                    i17 = iD29;
                                    i18 = iD30;
                                    if (dVarD0.isNull(iD21)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(iD21);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper15 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper15, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i10)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i10);
                                    }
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
                                    if (dVarD0.isNull(i13)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i13);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i14)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i14);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i15)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i15);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i16)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i16);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i17)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i17);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i18)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i18);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                    if (strR1 != null) {
                                        Object value15 = MapsKt.getValue(aVar, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                                        linkedHashSet = (Set) value15;
                                    } else {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    VirtualQueueItemWrapper virtualQueueItemWrapper16 = new VirtualQueueItemWrapper();
                                    virtualQueueItemWrapper16.setVirtualQueueEntity(virtualQueueItemEntity);
                                    virtualQueueItemWrapper16.setItineraryItem(itineraryItemEntity);
                                    virtualQueueItemWrapper16.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    virtualQueueItemWrapper16.setGuests(linkedHashSet);
                                    virtualQueueItemWrapper = virtualQueueItemWrapper16;
                                }
                                i15 = iD27;
                                i16 = iD28;
                                i17 = iD29;
                                i18 = iD30;
                                if (dVarD0.isNull(iD21)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(iD21);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper16 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper16, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i10)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(i10);
                                }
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
                                if (dVarD0.isNull(i13)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i13);
                                }
                                itineraryFacilityItemEntity.setLand(strR6);
                                if (dVarD0.isNull(i14)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i14);
                                }
                                itineraryFacilityItemEntity.setLocation(strR7);
                                if (dVarD0.isNull(i15)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i15);
                                }
                                itineraryFacilityItemEntity.setResortArea(strR8);
                                if (dVarD0.isNull(i16)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i16);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                if (dVarD0.isNull(i17)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i17);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                if (dVarD0.isNull(i18)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i18);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                                if (strR1 != null) {
                                    Object value16 = MapsKt.getValue(aVar, strR1);
                                    Intrinsics.checkNotNullExpressionValue(value16, "getValue(...)");
                                    linkedHashSet = (Set) value16;
                                } else {
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                VirtualQueueItemWrapper virtualQueueItemWrapper17 = new VirtualQueueItemWrapper();
                                virtualQueueItemWrapper17.setVirtualQueueEntity(virtualQueueItemEntity);
                                virtualQueueItemWrapper17.setItineraryItem(itineraryItemEntity);
                                virtualQueueItemWrapper17.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                virtualQueueItemWrapper17.setGuests(linkedHashSet);
                                virtualQueueItemWrapper = virtualQueueItemWrapper17;
                            }
                            i14 = iD26;
                            i15 = iD27;
                            i16 = iD28;
                            i17 = iD29;
                            i18 = iD30;
                            if (dVarD0.isNull(iD21)) {
                                strR2 = null;
                            } else {
                                strR2 = dVarD0.R1(iD21);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper17 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper17, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(i10)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(i10);
                            }
                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper17, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                            if (dVarD0.isNull(i13)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(i13);
                            }
                            itineraryFacilityItemEntity.setLand(strR6);
                            if (dVarD0.isNull(i14)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i14);
                            }
                            itineraryFacilityItemEntity.setLocation(strR7);
                            if (dVarD0.isNull(i15)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i15);
                            }
                            itineraryFacilityItemEntity.setResortArea(strR8);
                            if (dVarD0.isNull(i16)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i16);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                            if (dVarD0.isNull(i17)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i17);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                            if (dVarD0.isNull(i18)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i18);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strR11);
                            strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                            if (strR1 != null) {
                                Object value17 = MapsKt.getValue(aVar, strR1);
                                Intrinsics.checkNotNullExpressionValue(value17, "getValue(...)");
                                linkedHashSet = (Set) value17;
                            } else {
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            VirtualQueueItemWrapper virtualQueueItemWrapper18 = new VirtualQueueItemWrapper();
                            virtualQueueItemWrapper18.setVirtualQueueEntity(virtualQueueItemEntity);
                            virtualQueueItemWrapper18.setItineraryItem(itineraryItemEntity);
                            virtualQueueItemWrapper18.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            virtualQueueItemWrapper18.setGuests(linkedHashSet);
                            virtualQueueItemWrapper = virtualQueueItemWrapper18;
                        }
                        i13 = iD25;
                        i14 = iD26;
                        i15 = iD27;
                        i16 = iD28;
                        i17 = iD29;
                        i18 = iD30;
                        if (dVarD0.isNull(iD21)) {
                            strR2 = null;
                        } else {
                            strR2 = dVarD0.R1(iD21);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper18 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper18, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(i10)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(i10);
                        }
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
                        if (dVarD0.isNull(i13)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(i13);
                        }
                        itineraryFacilityItemEntity.setLand(strR6);
                        if (dVarD0.isNull(i14)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(i14);
                        }
                        itineraryFacilityItemEntity.setLocation(strR7);
                        if (dVarD0.isNull(i15)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(i15);
                        }
                        itineraryFacilityItemEntity.setResortArea(strR8);
                        if (dVarD0.isNull(i16)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(i16);
                        }
                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                        if (dVarD0.isNull(i17)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(i17);
                        }
                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                        if (dVarD0.isNull(i18)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(i18);
                        }
                        itineraryFacilityItemEntity.setDineEvent(strR11);
                        strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                        if (strR1 != null) {
                            Object value18 = MapsKt.getValue(aVar, strR1);
                            Intrinsics.checkNotNullExpressionValue(value18, "getValue(...)");
                            linkedHashSet = (Set) value18;
                        } else {
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        VirtualQueueItemWrapper virtualQueueItemWrapper19 = new VirtualQueueItemWrapper();
                        virtualQueueItemWrapper19.setVirtualQueueEntity(virtualQueueItemEntity);
                        virtualQueueItemWrapper19.setItineraryItem(itineraryItemEntity);
                        virtualQueueItemWrapper19.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        virtualQueueItemWrapper19.setGuests(linkedHashSet);
                        virtualQueueItemWrapper = virtualQueueItemWrapper19;
                    }
                    i12 = iD24;
                    i13 = iD25;
                    i14 = iD26;
                    i15 = iD27;
                    i16 = iD28;
                    i17 = iD29;
                    i18 = iD30;
                    if (dVarD0.isNull(iD21)) {
                        strR2 = null;
                    } else {
                        strR2 = dVarD0.R1(iD21);
                    }
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper19 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper19, "stringToSecurityStringWrapper(...)");
                    if (dVarD0.isNull(i10)) {
                        strR3 = null;
                    } else {
                        strR3 = dVarD0.R1(i10);
                    }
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
                    if (dVarD0.isNull(i13)) {
                        strR6 = null;
                    } else {
                        strR6 = dVarD0.R1(i13);
                    }
                    itineraryFacilityItemEntity.setLand(strR6);
                    if (dVarD0.isNull(i14)) {
                        strR7 = null;
                    } else {
                        strR7 = dVarD0.R1(i14);
                    }
                    itineraryFacilityItemEntity.setLocation(strR7);
                    if (dVarD0.isNull(i15)) {
                        strR8 = null;
                    } else {
                        strR8 = dVarD0.R1(i15);
                    }
                    itineraryFacilityItemEntity.setResortArea(strR8);
                    if (dVarD0.isNull(i16)) {
                        strR9 = null;
                    } else {
                        strR9 = dVarD0.R1(i16);
                    }
                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                    if (dVarD0.isNull(i17)) {
                        strR10 = null;
                    } else {
                        strR10 = dVarD0.R1(i17);
                    }
                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                    if (dVarD0.isNull(i18)) {
                        strR11 = null;
                    } else {
                        strR11 = dVarD0.R1(i18);
                    }
                    itineraryFacilityItemEntity.setDineEvent(strR11);
                    strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                    if (strR1 != null) {
                        Object value19 = MapsKt.getValue(aVar, strR1);
                        Intrinsics.checkNotNullExpressionValue(value19, "getValue(...)");
                        linkedHashSet = (Set) value19;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    VirtualQueueItemWrapper virtualQueueItemWrapper110 = new VirtualQueueItemWrapper();
                    virtualQueueItemWrapper110.setVirtualQueueEntity(virtualQueueItemEntity);
                    virtualQueueItemWrapper110.setItineraryItem(itineraryItemEntity);
                    virtualQueueItemWrapper110.setItineraryFacilityItem(itineraryFacilityItemEntity);
                    virtualQueueItemWrapper110.setGuests(linkedHashSet);
                    virtualQueueItemWrapper = virtualQueueItemWrapper110;
                } else {
                    i10 = iD22;
                }
                i11 = iD23;
                i12 = iD24;
                i13 = iD25;
                i14 = iD26;
                i15 = iD27;
                i16 = iD28;
                i17 = iD29;
                i18 = iD30;
                if (dVarD0.isNull(iD21)) {
                    strR2 = null;
                } else {
                    strR2 = dVarD0.R1(iD21);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper110 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper110, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(i10)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(i10);
                }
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
                if (dVarD0.isNull(i13)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(i13);
                }
                itineraryFacilityItemEntity.setLand(strR6);
                if (dVarD0.isNull(i14)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i14);
                }
                itineraryFacilityItemEntity.setLocation(strR7);
                if (dVarD0.isNull(i15)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i15);
                }
                itineraryFacilityItemEntity.setResortArea(strR8);
                if (dVarD0.isNull(i16)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(i16);
                }
                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                if (dVarD0.isNull(i17)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(i17);
                }
                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                if (dVarD0.isNull(i18)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(i18);
                }
                itineraryFacilityItemEntity.setDineEvent(strR11);
                strR1 = dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9);
                if (strR1 != null) {
                    Object value110 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value110, "getValue(...)");
                    linkedHashSet = (Set) value110;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                VirtualQueueItemWrapper virtualQueueItemWrapper111 = new VirtualQueueItemWrapper();
                virtualQueueItemWrapper111.setVirtualQueueEntity(virtualQueueItemEntity);
                virtualQueueItemWrapper111.setItineraryItem(itineraryItemEntity);
                virtualQueueItemWrapper111.setItineraryFacilityItem(itineraryFacilityItemEntity);
                virtualQueueItemWrapper111.setGuests(linkedHashSet);
                virtualQueueItemWrapper = virtualQueueItemWrapper111;
            }
            return virtualQueueItemWrapper;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertVQItemEntity$lambda$0(VirtualQueueItemDao_Impl virtualQueueItemDao_Impl, VirtualQueueItemEntity virtualQueueItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        virtualQueueItemDao_Impl.__insertAdapterOfVirtualQueueItemEntity.insert(bVar, virtualQueueItemEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.VirtualQueueItemDao
    @Nullable
    public List<VirtualQueueItemWrapper> getAllVQItems(@Nullable final SecurityStringWrapper swid, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM virtual_queue_item INNER JOIN itinerary_item ON itinerary_item.id = virtual_queue_item.itinerary_id INNER JOIN itinerary_facility_item ON itinerary_facility_item.facility_itinerary_id = virtual_queue_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ?";
        return (List) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.j5
            public final Object invoke(Object obj) {
                return VirtualQueueItemDao_Impl.getAllVQItems$lambda$0(str, swid, deleteStatus, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.VirtualQueueItemDao
    @Nullable
    public VirtualQueueItemWrapper getVQItem(@Nullable final SecurityStringWrapper swid, @Nullable final SecurityStringWrapper itineraryId, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM virtual_queue_item INNER JOIN itinerary_item ON itinerary_item.id = virtual_queue_item.itinerary_id INNER JOIN itinerary_facility_item ON itinerary_facility_item.facility_itinerary_id = virtual_queue_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? AND virtual_queue_item.itinerary_id = ?";
        return (VirtualQueueItemWrapper) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.l5
            public final Object invoke(Object obj) {
                return VirtualQueueItemDao_Impl.getVQItem$lambda$0(str, swid, deleteStatus, itineraryId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.VirtualQueueItemDao
    public void insertVQItemEntity(@Nullable final VirtualQueueItemEntity vqEntity) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.m5
            public final Object invoke(Object obj) {
                return VirtualQueueItemDao_Impl.insertVQItemEntity$lambda$0(this.a, vqEntity, (q9.b) obj);
            }
        });
    }
}
