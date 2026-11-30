package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.GeniePlusItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.GeniePlusConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.model.wrapper.GeniePlusItemWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/GeniePlusItemDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/GeniePlusItemDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/a;", "", "", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "_map", "", "__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GuestWrapper;", "__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper", "Landroidx/collection/b0;", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;", "__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryGuestWrapper;", "__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/GeniePlusItemEntity;", "geniePlusItemEntity", "insertGeniePlus", "(Lcom/disney/wdpro/itinerary_cache/model/entity/GeniePlusItemEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;", "deleteStatus", "", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GeniePlusItemWrapper;", "getGeniePlusItems", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Ljava/util/List;", ItineraryCacheNewRelicUtils.ATTRIBUTE_ITINERARY_ID, "getGeniePlusItemWrapper", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/GeniePlusItemWrapper;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfGeniePlusItemEntity", "Landroidx/room/j;", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeniePlusItemDao_Impl implements GeniePlusItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<GeniePlusItemEntity> __insertAdapterOfGeniePlusItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/GeniePlusItemDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public GeniePlusItemDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfGeniePlusItemEntity = new androidx.room.j<GeniePlusItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.GeniePlusItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `genie_plus_item` (`itinerary_id`,`features`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, GeniePlusItemEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getItineraryId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.R0(1, strSecurityStringWrapperToString);
                }
                String strGeniePlusFeatureToString = GeniePlusConverter.geniePlusFeatureToString(entity.getFeatures());
                if (strGeniePlusFeatureToString == null) {
                    statement.h(2);
                } else {
                    statement.R0(2, strGeniePlusFeatureToString);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.z0
                public final Object invoke(Object obj) {
                    return GeniePlusItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(GeniePlusItemDao_Impl geniePlusItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        geniePlusItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestIdentifierEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.v0
                public final Object invoke(Object obj) {
                    return GeniePlusItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(GeniePlusItemDao_Impl geniePlusItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        geniePlusItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestRelationshipEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.s0
                public final Object invoke(Object obj) {
                    return GeniePlusItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(GeniePlusItemDao_Impl geniePlusItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        geniePlusItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(bVar, aVar);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.t0
                public final Object invoke(Object obj) {
                    return GeniePlusItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(GeniePlusItemDao_Impl geniePlusItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        geniePlusItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<ItineraryGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.y0
                public final Object invoke(Object obj) {
                    return GeniePlusItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(GeniePlusItemDao_Impl geniePlusItemDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        geniePlusItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:129:0x026a A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0095, B:20:0x009d, B:25:0x00af, B:27:0x00b5, B:23:0x00a8, B:29:0x00c7, B:31:0x00d9, B:34:0x00e1, B:47:0x0118, B:49:0x011e, B:51:0x0124, B:53:0x012a, B:55:0x0130, B:57:0x0136, B:59:0x013c, B:61:0x0142, B:63:0x0148, B:65:0x014e, B:67:0x0156, B:69:0x015e, B:76:0x017b, B:81:0x018b, B:85:0x019f, B:89:0x01b5, B:93:0x01c9, B:97:0x01dd, B:101:0x01f1, B:105:0x01fe, B:109:0x020e, B:113:0x0222, B:117:0x0236, B:121:0x024a, B:125:0x025a, B:126:0x0261, B:131:0x0271, B:133:0x0282, B:132:0x027d, B:129:0x026a, B:124:0x0256, B:120:0x0246, B:116:0x0232, B:112:0x021e, B:108:0x020a, B:100:0x01ed, B:96:0x01d9, B:92:0x01c5, B:88:0x01b1, B:84:0x019b, B:80:0x0186, B:38:0x00eb, B:42:0x00f8, B:46:0x0111, B:45:0x010d, B:41:0x00f4, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:139:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0271 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0095, B:20:0x009d, B:25:0x00af, B:27:0x00b5, B:23:0x00a8, B:29:0x00c7, B:31:0x00d9, B:34:0x00e1, B:47:0x0118, B:49:0x011e, B:51:0x0124, B:53:0x012a, B:55:0x0130, B:57:0x0136, B:59:0x013c, B:61:0x0142, B:63:0x0148, B:65:0x014e, B:67:0x0156, B:69:0x015e, B:76:0x017b, B:81:0x018b, B:85:0x019f, B:89:0x01b5, B:93:0x01c9, B:97:0x01dd, B:101:0x01f1, B:105:0x01fe, B:109:0x020e, B:113:0x0222, B:117:0x0236, B:121:0x024a, B:125:0x025a, B:126:0x0261, B:131:0x0271, B:133:0x0282, B:132:0x027d, B:129:0x026a, B:124:0x0256, B:120:0x0246, B:116:0x0232, B:112:0x021e, B:108:0x020a, B:100:0x01ed, B:96:0x01d9, B:92:0x01c5, B:88:0x01b1, B:84:0x019b, B:80:0x0186, B:38:0x00eb, B:42:0x00f8, B:46:0x0111, B:45:0x010d, B:41:0x00f4, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:139:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:132:0x027d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x0095, B:20:0x009d, B:25:0x00af, B:27:0x00b5, B:23:0x00a8, B:29:0x00c7, B:31:0x00d9, B:34:0x00e1, B:47:0x0118, B:49:0x011e, B:51:0x0124, B:53:0x012a, B:55:0x0130, B:57:0x0136, B:59:0x013c, B:61:0x0142, B:63:0x0148, B:65:0x014e, B:67:0x0156, B:69:0x015e, B:76:0x017b, B:81:0x018b, B:85:0x019f, B:89:0x01b5, B:93:0x01c9, B:97:0x01dd, B:101:0x01f1, B:105:0x01fe, B:109:0x020e, B:113:0x0222, B:117:0x0236, B:121:0x024a, B:125:0x025a, B:126:0x0261, B:131:0x0271, B:133:0x0282, B:132:0x027d, B:129:0x026a, B:124:0x0256, B:120:0x0246, B:116:0x0232, B:112:0x021e, B:108:0x020a, B:100:0x01ed, B:96:0x01d9, B:92:0x01c5, B:88:0x01b1, B:84:0x019b, B:80:0x0186, B:38:0x00eb, B:42:0x00f8, B:46:0x0111, B:45:0x010d, B:41:0x00f4, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:139:0x000d }] */
    public static final GeniePlusItemWrapper getGeniePlusItemWrapper$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, SecurityStringWrapper securityStringWrapper2, GeniePlusItemDao_Impl geniePlusItemDao_Impl, q9.b bVar) {
        GeniePlusItemWrapper geniePlusItemWrapper;
        GeniePlusItemEntity geniePlusItemEntity;
        int i;
        int i2;
        int i3;
        ItineraryItemEntity itineraryItemEntity;
        String strL1;
        Set<ItineraryGuestWrapper> linkedHashSet;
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
            int iD2 = m9.o.d(dVarC0, "features");
            int iD3 = m9.o.d(dVarC0, "id");
            int iD4 = m9.o.d(dVarC0, "user_swid");
            int iD5 = m9.o.d(dVarC0, "entity_status");
            int iD6 = m9.o.d(dVarC0, "last_update");
            int iD7 = m9.o.d(dVarC0, "owner_id");
            int iD8 = m9.o.d(dVarC0, "type");
            int iD9 = m9.o.d(dVarC0, "manageable");
            int iD10 = m9.o.d(dVarC0, "start_date_time");
            int iD11 = m9.o.d(dVarC0, "end_date_time");
            int iD12 = m9.o.d(dVarC0, "party_mix");
            int iD13 = m9.o.d(dVarC0, "asset");
            int iD14 = m9.o.d(dVarC0, OTUXParamsKeys.OT_UX_LINKS);
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                geniePlusItemWrapper = null;
                if (!dVarC0.A0()) {
                    break;
                }
                iD13 = iD13;
                String strL2 = dVarC0.isNull(iD3) ? null : dVarC0.L1(iD3);
                if (strL2 != null && !aVar.containsKey(strL2)) {
                    aVar.put(strL2, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i4 = iD12;
            int i5 = iD13;
            dVarC0.reset();
            geniePlusItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            if (dVarC0.A0()) {
                if (dVarC0.isNull(iD) && dVarC0.isNull(iD2)) {
                    geniePlusItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD) ? null : dVarC0.L1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    geniePlusItemEntity = new GeniePlusItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    geniePlusItemEntity.setFeatures(GeniePlusConverter.stringToGeniePlusFeature(dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2)));
                }
                if (dVarC0.isNull(iD3) && dVarC0.isNull(iD4) && dVarC0.isNull(iD5) && dVarC0.isNull(iD6) && dVarC0.isNull(iD7) && dVarC0.isNull(iD8) && dVarC0.isNull(iD9) && dVarC0.isNull(iD10) && dVarC0.isNull(iD11)) {
                    i3 = i4;
                    if (dVarC0.isNull(i3)) {
                        i2 = i5;
                        if (dVarC0.isNull(i2)) {
                            i = iD14;
                            if (dVarC0.isNull(i)) {
                                itineraryItemEntity = null;
                            }
                            strL1 = dVarC0.isNull(iD3) ? null : dVarC0.L1(iD3);
                            if (strL1 != null) {
                                Object value = MapsKt.getValue(aVar, strL1);
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                linkedHashSet = (Set) value;
                            } else {
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            GeniePlusItemWrapper geniePlusItemWrapper2 = new GeniePlusItemWrapper();
                            geniePlusItemWrapper2.setGeniePlusItem(geniePlusItemEntity);
                            geniePlusItemWrapper2.setItineraryItem(itineraryItemEntity);
                            geniePlusItemWrapper2.setGuests(linkedHashSet);
                            geniePlusItemWrapper = geniePlusItemWrapper2;
                        } else {
                            i = iD14;
                        }
                    } else {
                        i = iD14;
                        i2 = i5;
                    }
                } else {
                    i = iD14;
                    i2 = i5;
                    i3 = i4;
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD3) ? null : dVarC0.L1(iD3));
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD4) ? null : dVarC0.L1(iD4)));
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5)));
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(dVarC0.isNull(iD6) ? null : dVarC0.L1(iD6)));
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD7) ? null : dVarC0.L1(iD7)));
                itineraryItemEntity.setType(dVarC0.isNull(iD8) ? null : dVarC0.L1(iD8));
                itineraryItemEntity.setManageable(((int) dVarC0.getLong(iD9)) != 0);
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(dVarC0.isNull(iD10) ? null : dVarC0.L1(iD10)));
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(dVarC0.isNull(iD11) ? null : dVarC0.L1(iD11)));
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(dVarC0.isNull(i3) ? null : dVarC0.L1(i3)));
                itineraryItemEntity.setAsset(dVarC0.isNull(i2) ? null : dVarC0.L1(i2));
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(dVarC0.isNull(i) ? null : dVarC0.L1(i)));
                strL1 = dVarC0.isNull(iD3) ? null : dVarC0.L1(iD3);
                if (strL1 != null) {
                    Object value2 = MapsKt.getValue(aVar, strL1);
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    linkedHashSet = (Set) value2;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                GeniePlusItemWrapper geniePlusItemWrapper3 = new GeniePlusItemWrapper();
                geniePlusItemWrapper3.setGeniePlusItem(geniePlusItemEntity);
                geniePlusItemWrapper3.setItineraryItem(itineraryItemEntity);
                geniePlusItemWrapper3.setGuests(linkedHashSet);
                geniePlusItemWrapper = geniePlusItemWrapper3;
            }
            return geniePlusItemWrapper;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0201  */
    /* JADX WARN: Code duplicated, block: B:101:0x0203  */
    /* JADX WARN: Code duplicated, block: B:104:0x020d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0210 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:109:0x0224 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0235  */
    /* JADX WARN: Code duplicated, block: B:113:0x0238 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0249  */
    /* JADX WARN: Code duplicated, block: B:117:0x024c A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0259  */
    /* JADX WARN: Code duplicated, block: B:121:0x025c A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:125:0x026d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0270 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0276 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0282 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0183  */
    /* JADX WARN: Code duplicated, block: B:77:0x0188 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:80:0x019a  */
    /* JADX WARN: Code duplicated, block: B:81:0x019d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b5 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c9 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01da  */
    /* JADX WARN: Code duplicated, block: B:93:0x01dd A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f1 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:14:0x0087, B:16:0x008f, B:21:0x00a1, B:23:0x00a7, B:19:0x009a, B:25:0x00b9, B:26:0x00ca, B:28:0x00d0, B:31:0x00d8, B:44:0x0113, B:46:0x0119, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0131, B:56:0x0137, B:58:0x013d, B:60:0x0143, B:62:0x0149, B:64:0x0151, B:66:0x015b, B:73:0x017d, B:78:0x018d, B:82:0x01a1, B:86:0x01b9, B:90:0x01cd, B:94:0x01e1, B:98:0x01f5, B:102:0x0204, B:106:0x0214, B:110:0x0228, B:114:0x023c, B:118:0x0250, B:122:0x0260, B:123:0x0267, B:128:0x0276, B:130:0x0287, B:129:0x0282, B:126:0x0270, B:121:0x025c, B:117:0x024c, B:113:0x0238, B:109:0x0224, B:105:0x0210, B:97:0x01f1, B:93:0x01dd, B:89:0x01c9, B:85:0x01b5, B:81:0x019d, B:77:0x0188, B:35:0x00e4, B:39:0x00f1, B:43:0x010c, B:42:0x0108, B:38:0x00ed, B:12:0x0029, B:8:0x001b), top: B:136:0x000d }] */
    public static final List getGeniePlusItems$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, GeniePlusItemDao_Impl geniePlusItemDao_Impl, q9.b bVar) {
        GeniePlusItemEntity geniePlusItemEntity;
        int i;
        int i2;
        int i3;
        ArrayList arrayList;
        int i4;
        ItineraryItemEntity itineraryItemEntity;
        String strL1;
        Set<ItineraryGuestWrapper> linkedHashSet;
        String strL2;
        String strL3;
        String strL4;
        String strL5;
        String strL6;
        String strL7;
        boolean z;
        String strL8;
        String strL9;
        String strL10;
        String strL11;
        String strL12;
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
            int iD2 = m9.o.d(dVarC0, "features");
            int iD3 = m9.o.d(dVarC0, "id");
            int iD4 = m9.o.d(dVarC0, "user_swid");
            int iD5 = m9.o.d(dVarC0, "entity_status");
            int iD6 = m9.o.d(dVarC0, "last_update");
            int iD7 = m9.o.d(dVarC0, "owner_id");
            int iD8 = m9.o.d(dVarC0, "type");
            int iD9 = m9.o.d(dVarC0, "manageable");
            int iD10 = m9.o.d(dVarC0, "start_date_time");
            int iD11 = m9.o.d(dVarC0, "end_date_time");
            int iD12 = m9.o.d(dVarC0, "party_mix");
            int iD13 = m9.o.d(dVarC0, "asset");
            int iD14 = m9.o.d(dVarC0, OTUXParamsKeys.OT_UX_LINKS);
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                if (!dVarC0.A0()) {
                    break;
                }
                iD13 = iD13;
                String strL13 = dVarC0.isNull(iD3) ? null : dVarC0.L1(iD3);
                if (strL13 != null && !aVar.containsKey(strL13)) {
                    aVar.put(strL13, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i5 = iD12;
            int i6 = iD13;
            dVarC0.reset();
            geniePlusItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            ArrayList arrayList2 = new ArrayList();
            while (dVarC0.A0()) {
                if (dVarC0.isNull(iD) && dVarC0.isNull(iD2)) {
                    geniePlusItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarC0.isNull(iD) ? null : dVarC0.L1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    geniePlusItemEntity = new GeniePlusItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    geniePlusItemEntity.setFeatures(GeniePlusConverter.stringToGeniePlusFeature(dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2)));
                }
                if (dVarC0.isNull(iD3) && dVarC0.isNull(iD4) && dVarC0.isNull(iD5) && dVarC0.isNull(iD6) && dVarC0.isNull(iD7) && dVarC0.isNull(iD8) && dVarC0.isNull(iD9) && dVarC0.isNull(iD10) && dVarC0.isNull(iD11)) {
                    i = i5;
                    if (dVarC0.isNull(i)) {
                        i2 = iD2;
                        i3 = i6;
                        if (dVarC0.isNull(i3)) {
                            arrayList = arrayList2;
                            i4 = iD14;
                            if (dVarC0.isNull(i4)) {
                                itineraryItemEntity = null;
                            }
                            if (dVarC0.isNull(iD3)) {
                                strL1 = null;
                            } else {
                                strL1 = dVarC0.L1(iD3);
                            }
                            if (strL1 != null) {
                                Object value = MapsKt.getValue(aVar, strL1);
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                linkedHashSet = (Set) value;
                            } else {
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            GeniePlusItemWrapper geniePlusItemWrapper = new GeniePlusItemWrapper();
                            int i7 = i4;
                            geniePlusItemWrapper.setGeniePlusItem(geniePlusItemEntity);
                            geniePlusItemWrapper.setItineraryItem(itineraryItemEntity);
                            geniePlusItemWrapper.setGuests(linkedHashSet);
                            arrayList2 = arrayList;
                            arrayList2.add(geniePlusItemWrapper);
                            iD14 = i7;
                            iD5 = iD5;
                            i6 = i3;
                            iD6 = iD6;
                            iD2 = i2;
                            iD = iD;
                            iD4 = iD4;
                            i5 = i;
                        }
                        if (dVarC0.isNull(iD3)) {
                            strL2 = null;
                        } else {
                            strL2 = dVarC0.L1(iD3);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                        if (dVarC0.isNull(iD4)) {
                            strL3 = null;
                        } else {
                            strL3 = dVarC0.L1(iD4);
                        }
                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                        if (dVarC0.isNull(iD5)) {
                            strL4 = null;
                        } else {
                            strL4 = dVarC0.L1(iD5);
                        }
                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strL4));
                        if (dVarC0.isNull(iD6)) {
                            strL5 = null;
                        } else {
                            strL5 = dVarC0.L1(iD6);
                        }
                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strL5));
                        if (dVarC0.isNull(iD7)) {
                            strL6 = null;
                        } else {
                            strL6 = dVarC0.L1(iD7);
                        }
                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strL6));
                        if (dVarC0.isNull(iD8)) {
                            strL7 = null;
                        } else {
                            strL7 = dVarC0.L1(iD8);
                        }
                        itineraryItemEntity.setType(strL7);
                        if (((int) dVarC0.getLong(iD9)) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        itineraryItemEntity.setManageable(z);
                        if (dVarC0.isNull(iD10)) {
                            strL8 = null;
                        } else {
                            strL8 = dVarC0.L1(iD10);
                        }
                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strL8));
                        if (dVarC0.isNull(iD11)) {
                            strL9 = null;
                        } else {
                            strL9 = dVarC0.L1(iD11);
                        }
                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strL9));
                        if (dVarC0.isNull(i)) {
                            strL10 = null;
                        } else {
                            strL10 = dVarC0.L1(i);
                        }
                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strL10));
                        if (dVarC0.isNull(i3)) {
                            strL11 = null;
                        } else {
                            strL11 = dVarC0.L1(i3);
                        }
                        itineraryItemEntity.setAsset(strL11);
                        if (dVarC0.isNull(i4)) {
                            strL12 = null;
                        } else {
                            strL12 = dVarC0.L1(i4);
                        }
                        itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strL12));
                        if (dVarC0.isNull(iD3)) {
                            strL1 = null;
                        } else {
                            strL1 = dVarC0.L1(iD3);
                        }
                        if (strL1 != null) {
                            Object value2 = MapsKt.getValue(aVar, strL1);
                            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                            linkedHashSet = (Set) value2;
                        } else {
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        GeniePlusItemWrapper geniePlusItemWrapper2 = new GeniePlusItemWrapper();
                        int i8 = i4;
                        geniePlusItemWrapper2.setGeniePlusItem(geniePlusItemEntity);
                        geniePlusItemWrapper2.setItineraryItem(itineraryItemEntity);
                        geniePlusItemWrapper2.setGuests(linkedHashSet);
                        arrayList2 = arrayList;
                        arrayList2.add(geniePlusItemWrapper2);
                        iD14 = i8;
                        iD5 = iD5;
                        i6 = i3;
                        iD6 = iD6;
                        iD2 = i2;
                        iD = iD;
                        iD4 = iD4;
                        i5 = i;
                    }
                    arrayList = arrayList2;
                    i4 = iD14;
                    if (dVarC0.isNull(iD3)) {
                        strL2 = null;
                    } else {
                        strL2 = dVarC0.L1(iD3);
                    }
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                    if (dVarC0.isNull(iD4)) {
                        strL3 = null;
                    } else {
                        strL3 = dVarC0.L1(iD4);
                    }
                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                    if (dVarC0.isNull(iD5)) {
                        strL4 = null;
                    } else {
                        strL4 = dVarC0.L1(iD5);
                    }
                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strL4));
                    if (dVarC0.isNull(iD6)) {
                        strL5 = null;
                    } else {
                        strL5 = dVarC0.L1(iD6);
                    }
                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strL5));
                    if (dVarC0.isNull(iD7)) {
                        strL6 = null;
                    } else {
                        strL6 = dVarC0.L1(iD7);
                    }
                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strL6));
                    if (dVarC0.isNull(iD8)) {
                        strL7 = null;
                    } else {
                        strL7 = dVarC0.L1(iD8);
                    }
                    itineraryItemEntity.setType(strL7);
                    if (((int) dVarC0.getLong(iD9)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    itineraryItemEntity.setManageable(z);
                    if (dVarC0.isNull(iD10)) {
                        strL8 = null;
                    } else {
                        strL8 = dVarC0.L1(iD10);
                    }
                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strL8));
                    if (dVarC0.isNull(iD11)) {
                        strL9 = null;
                    } else {
                        strL9 = dVarC0.L1(iD11);
                    }
                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strL9));
                    if (dVarC0.isNull(i)) {
                        strL10 = null;
                    } else {
                        strL10 = dVarC0.L1(i);
                    }
                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strL10));
                    if (dVarC0.isNull(i3)) {
                        strL11 = null;
                    } else {
                        strL11 = dVarC0.L1(i3);
                    }
                    itineraryItemEntity.setAsset(strL11);
                    if (dVarC0.isNull(i4)) {
                        strL12 = null;
                    } else {
                        strL12 = dVarC0.L1(i4);
                    }
                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strL12));
                    if (dVarC0.isNull(iD3)) {
                        strL1 = null;
                    } else {
                        strL1 = dVarC0.L1(iD3);
                    }
                    if (strL1 != null) {
                        Object value3 = MapsKt.getValue(aVar, strL1);
                        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                        linkedHashSet = (Set) value3;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    GeniePlusItemWrapper geniePlusItemWrapper3 = new GeniePlusItemWrapper();
                    int i9 = i4;
                    geniePlusItemWrapper3.setGeniePlusItem(geniePlusItemEntity);
                    geniePlusItemWrapper3.setItineraryItem(itineraryItemEntity);
                    geniePlusItemWrapper3.setGuests(linkedHashSet);
                    arrayList2 = arrayList;
                    arrayList2.add(geniePlusItemWrapper3);
                    iD14 = i9;
                    iD5 = iD5;
                    i6 = i3;
                    iD6 = iD6;
                    iD2 = i2;
                    iD = iD;
                    iD4 = iD4;
                    i5 = i;
                } else {
                    i = i5;
                }
                i2 = iD2;
                i3 = i6;
                arrayList = arrayList2;
                i4 = iD14;
                if (dVarC0.isNull(iD3)) {
                    strL2 = null;
                } else {
                    strL2 = dVarC0.L1(iD3);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strL2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                if (dVarC0.isNull(iD4)) {
                    strL3 = null;
                } else {
                    strL3 = dVarC0.L1(iD4);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strL3));
                if (dVarC0.isNull(iD5)) {
                    strL4 = null;
                } else {
                    strL4 = dVarC0.L1(iD5);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strL4));
                if (dVarC0.isNull(iD6)) {
                    strL5 = null;
                } else {
                    strL5 = dVarC0.L1(iD6);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strL5));
                if (dVarC0.isNull(iD7)) {
                    strL6 = null;
                } else {
                    strL6 = dVarC0.L1(iD7);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strL6));
                if (dVarC0.isNull(iD8)) {
                    strL7 = null;
                } else {
                    strL7 = dVarC0.L1(iD8);
                }
                itineraryItemEntity.setType(strL7);
                if (((int) dVarC0.getLong(iD9)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarC0.isNull(iD10)) {
                    strL8 = null;
                } else {
                    strL8 = dVarC0.L1(iD10);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strL8));
                if (dVarC0.isNull(iD11)) {
                    strL9 = null;
                } else {
                    strL9 = dVarC0.L1(iD11);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strL9));
                if (dVarC0.isNull(i)) {
                    strL10 = null;
                } else {
                    strL10 = dVarC0.L1(i);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strL10));
                if (dVarC0.isNull(i3)) {
                    strL11 = null;
                } else {
                    strL11 = dVarC0.L1(i3);
                }
                itineraryItemEntity.setAsset(strL11);
                if (dVarC0.isNull(i4)) {
                    strL12 = null;
                } else {
                    strL12 = dVarC0.L1(i4);
                }
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strL12));
                if (dVarC0.isNull(iD3)) {
                    strL1 = null;
                } else {
                    strL1 = dVarC0.L1(iD3);
                }
                if (strL1 != null) {
                    Object value4 = MapsKt.getValue(aVar, strL1);
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    linkedHashSet = (Set) value4;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                GeniePlusItemWrapper geniePlusItemWrapper4 = new GeniePlusItemWrapper();
                int i10 = i4;
                geniePlusItemWrapper4.setGeniePlusItem(geniePlusItemEntity);
                geniePlusItemWrapper4.setItineraryItem(itineraryItemEntity);
                geniePlusItemWrapper4.setGuests(linkedHashSet);
                arrayList2 = arrayList;
                arrayList2.add(geniePlusItemWrapper4);
                iD14 = i10;
                iD5 = iD5;
                i6 = i3;
                iD6 = iD6;
                iD2 = i2;
                iD = iD;
                iD4 = iD4;
                i5 = i;
            }
            return arrayList2;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertGeniePlus$lambda$0(GeniePlusItemDao_Impl geniePlusItemDao_Impl, GeniePlusItemEntity geniePlusItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        geniePlusItemDao_Impl.__insertAdapterOfGeniePlusItemEntity.insert(bVar, geniePlusItemEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.GeniePlusItemDao
    @Nullable
    public GeniePlusItemWrapper getGeniePlusItemWrapper(@Nullable final SecurityStringWrapper swid, @Nullable final SecurityStringWrapper itineraryId, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM genie_plus_item INNER JOIN itinerary_item ON itinerary_item.id = genie_plus_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? AND genie_plus_item.itinerary_id = ?";
        return (GeniePlusItemWrapper) m9.c.f(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.u0
            public final Object invoke(Object obj) {
                return GeniePlusItemDao_Impl.getGeniePlusItemWrapper$lambda$0(str, swid, deleteStatus, itineraryId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.GeniePlusItemDao
    @Nullable
    public List<GeniePlusItemWrapper> getGeniePlusItems(@Nullable final SecurityStringWrapper swid, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM genie_plus_item INNER JOIN itinerary_item ON itinerary_item.id = genie_plus_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? ORDER BY itinerary_item.start_date_time";
        return (List) m9.c.f(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.w0
            public final Object invoke(Object obj) {
                return GeniePlusItemDao_Impl.getGeniePlusItems$lambda$0(str, swid, deleteStatus, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.GeniePlusItemDao
    public void insertGeniePlus(@Nullable final GeniePlusItemEntity geniePlusItemEntity) {
        m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.x0
            public final Object invoke(Object obj) {
                return GeniePlusItemDao_Impl.insertGeniePlus$lambda$0(this.a, geniePlusItemEntity, (q9.b) obj);
            }
        });
    }
}
