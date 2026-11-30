package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.model.entity.DiningItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.GuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryFacilityItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.model.util.ItineraryItemConverter;
import com.disney.wdpro.itinerary_cache.model.wrapper.DiningItemWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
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
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/DiningItemDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/DiningItemDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "_map", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GuestWrapper;", "__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper", "Landroidx/collection/b0;", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;", "__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryGuestWrapper;", "__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/DiningItemEntity;", "diningItemEntity", "insertDiningItemEntity", "(Lcom/disney/wdpro/itinerary_cache/model/entity/DiningItemEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;", "deleteStatus", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/wrapper/DiningItemWrapper;", "getAllDiningItems", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Ljava/util/List;", ItineraryCacheNewRelicUtils.ATTRIBUTE_ITINERARY_ID, "getDiningItem", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/DiningItemWrapper;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfDiningItemEntity", "Landroidx/room/j;", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiningItemDao_Impl implements DiningItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<DiningItemEntity> __insertAdapterOfDiningItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/DiningItemDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public DiningItemDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDiningItemEntity = new androidx.room.j<DiningItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.DiningItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `dining_item` (`itinerary_id`,`confirmation_number`,`meal_period`,`credit_card_guaranteed`,`allergies`,`special_request`,`dining_asset`,`dining_addons`,`specialRequests`,`allergies_list`,`prepaid`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, DiningItemEntity entity) {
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
                String mealPeriod = entity.getMealPeriod();
                if (mealPeriod == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, mealPeriod);
                }
                statement.f(4, entity.isCreditCardGuaranteed() ? 1L : 0L);
                String strSecurityBooleanWrapperToString = CommonTypesConverter.securityBooleanWrapperToString(entity.getHasAllergies());
                if (strSecurityBooleanWrapperToString == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, strSecurityBooleanWrapperToString);
                }
                String strSecurityBooleanWrapperToString2 = CommonTypesConverter.securityBooleanWrapperToString(entity.getHasSpecialRequests());
                if (strSecurityBooleanWrapperToString2 == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, strSecurityBooleanWrapperToString2);
                }
                String diningAsset = entity.getDiningAsset();
                if (diningAsset == null) {
                    statement.h(7);
                } else {
                    statement.U0(7, diningAsset);
                }
                String strDiningItemsAddOnsDTOToString = CommonTypesConverter.diningItemsAddOnsDTOToString(entity.getDiningAddOns());
                if (strDiningItemsAddOnsDTOToString == null) {
                    statement.h(8);
                } else {
                    statement.U0(8, strDiningItemsAddOnsDTOToString);
                }
                String strSpecialRequestsToString = ItineraryItemConverter.specialRequestsToString(entity.getSpecialRequests());
                if (strSpecialRequestsToString == null) {
                    statement.h(9);
                } else {
                    statement.U0(9, strSpecialRequestsToString);
                }
                String strAllergiesToString = ItineraryItemConverter.allergiesToString(entity.getAllergies());
                if (strAllergiesToString == null) {
                    statement.h(10);
                } else {
                    statement.U0(10, strAllergiesToString);
                }
                String strPrepaidToString = ItineraryItemConverter.prepaidToString(entity.getPrepaid());
                if (strPrepaidToString == null) {
                    statement.h(11);
                } else {
                    statement.U0(11, strPrepaidToString);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.f
                public final Object invoke(Object obj) {
                    return DiningItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(DiningItemDao_Impl diningItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        diningItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestIdentifierEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.g
                public final Object invoke(Object obj) {
                    return DiningItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(DiningItemDao_Impl diningItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        diningItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestRelationshipEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.d
                public final Object invoke(Object obj) {
                    return DiningItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(DiningItemDao_Impl diningItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        diningItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(bVar, aVar);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.h
                public final Object invoke(Object obj) {
                    return DiningItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(DiningItemDao_Impl diningItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        diningItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<ItineraryGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.l() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.b
                public final Object invoke(Object obj) {
                    return DiningItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(DiningItemDao_Impl diningItemDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        diningItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:147:0x0392  */
    /* JADX WARN: Code duplicated, block: B:149:0x0397 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:152:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ae A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:157:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:158:0x03c7 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:161:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:162:0x03db A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ef A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0400  */
    /* JADX WARN: Code duplicated, block: B:170:0x0403 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0412  */
    /* JADX WARN: Code duplicated, block: B:174:0x0414  */
    /* JADX WARN: Code duplicated, block: B:177:0x041e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0421 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0432  */
    /* JADX WARN: Code duplicated, block: B:182:0x0435 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0446  */
    /* JADX WARN: Code duplicated, block: B:186:0x0449 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:189:0x045a  */
    /* JADX WARN: Code duplicated, block: B:190:0x045d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:193:0x046a  */
    /* JADX WARN: Code duplicated, block: B:194:0x046d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0480 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0488 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0492 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:204:0x049c A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:206:0x04a6 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:208:0x04b0 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:210:0x04ba A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:212:0x04c4 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:214:0x04ce A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:216:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:217:0x04da  */
    /* JADX WARN: Code duplicated, block: B:226:0x051f  */
    /* JADX WARN: Code duplicated, block: B:227:0x052c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0539  */
    /* JADX WARN: Code duplicated, block: B:231:0x054a  */
    /* JADX WARN: Code duplicated, block: B:233:0x054f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0561  */
    /* JADX WARN: Code duplicated, block: B:237:0x0564 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0579  */
    /* JADX WARN: Code duplicated, block: B:241:0x057c A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0589  */
    /* JADX WARN: Code duplicated, block: B:245:0x058c A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0599  */
    /* JADX WARN: Code duplicated, block: B:249:0x059c A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:252:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:253:0x05ac A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:256:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:257:0x05bc A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:260:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:261:0x05cc A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:264:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:265:0x05dc A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:268:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:269:0x05ec A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:273:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:274:0x05fc A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:276:0x0602 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:277:0x0612 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x0121, B:16:0x0129, B:21:0x013b, B:23:0x0141, B:19:0x0134, B:25:0x0153, B:26:0x0164, B:28:0x016a, B:31:0x0172, B:33:0x0178, B:35:0x017e, B:37:0x0184, B:39:0x018a, B:41:0x0190, B:43:0x0196, B:45:0x019c, B:47:0x01a2, B:49:0x01a8, B:99:0x0293, B:101:0x0299, B:103:0x02a1, B:105:0x02ab, B:107:0x02b5, B:109:0x02bf, B:111:0x02c9, B:113:0x02d3, B:115:0x02dd, B:117:0x02e7, B:119:0x02f1, B:121:0x02fb, B:145:0x038c, B:150:0x039c, B:155:0x03b3, B:159:0x03cb, B:163:0x03df, B:167:0x03f3, B:171:0x0407, B:175:0x0415, B:179:0x0425, B:183:0x0439, B:187:0x044d, B:191:0x0461, B:195:0x0471, B:196:0x047a, B:198:0x0480, B:200:0x0488, B:202:0x0492, B:204:0x049c, B:206:0x04a6, B:208:0x04b0, B:210:0x04ba, B:212:0x04c4, B:214:0x04ce, B:229:0x0544, B:234:0x0554, B:238:0x0568, B:242:0x0580, B:246:0x0590, B:250:0x05a0, B:254:0x05b0, B:258:0x05c0, B:262:0x05d0, B:266:0x05e0, B:270:0x05f0, B:271:0x05f3, B:276:0x0602, B:278:0x061b, B:277:0x0612, B:274:0x05fc, B:269:0x05ec, B:265:0x05dc, B:261:0x05cc, B:257:0x05bc, B:253:0x05ac, B:249:0x059c, B:245:0x058c, B:241:0x057c, B:237:0x0564, B:233:0x054f, B:194:0x046d, B:190:0x045d, B:186:0x0449, B:182:0x0435, B:178:0x0421, B:170:0x0403, B:166:0x03ef, B:162:0x03db, B:158:0x03c7, B:154:0x03ae, B:149:0x0397, B:54:0x01ba, B:58:0x01c7, B:62:0x01e2, B:66:0x01f6, B:70:0x0206, B:74:0x0216, B:78:0x022a, B:82:0x023e, B:86:0x024e, B:90:0x0262, B:94:0x0276, B:98:0x028a, B:97:0x0286, B:93:0x0272, B:89:0x025e, B:85:0x024a, B:81:0x023a, B:77:0x0226, B:73:0x0212, B:65:0x01f2, B:61:0x01de, B:57:0x01c3, B:12:0x002b, B:8:0x001d), top: B:288:0x000d }] */
    public static final List getAllDiningItems$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, DiningItemDao_Impl diningItemDao_Impl, q9.b bVar) throws Throwable {
        q9.d dVar;
        DiningItemEntity diningItemEntity;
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
            int iD2 = m9.o.d(dVarD0, "confirmation_number");
            int iD3 = m9.o.d(dVarD0, "meal_period");
            int iD4 = m9.o.d(dVarD0, "credit_card_guaranteed");
            int iD5 = m9.o.d(dVarD0, "allergies");
            int iD6 = m9.o.d(dVarD0, "special_request");
            int iD7 = m9.o.d(dVarD0, "dining_asset");
            int iD8 = m9.o.d(dVarD0, "dining_addons");
            int iD9 = m9.o.d(dVarD0, "specialRequests");
            int iD10 = m9.o.d(dVarD0, "allergies_list");
            int iD11 = m9.o.d(dVarD0, "prepaid");
            int iD12 = m9.o.d(dVarD0, "id");
            int iD13 = m9.o.d(dVarD0, "user_swid");
            int iD14 = m9.o.d(dVarD0, "entity_status");
            int iD15 = m9.o.d(dVarD0, "last_update");
            int iD16 = m9.o.d(dVarD0, "owner_id");
            int iD17 = m9.o.d(dVarD0, "type");
            int iD18 = m9.o.d(dVarD0, "manageable");
            int iD19 = m9.o.d(dVarD0, "start_date_time");
            int iD20 = m9.o.d(dVarD0, "end_date_time");
            int iD21 = m9.o.d(dVarD0, "party_mix");
            int iD22 = m9.o.d(dVarD0, "asset");
            int iD23 = m9.o.d(dVarD0, "links");
            int iD24 = m9.o.d(dVarD0, "facility_itinerary_id");
            int iD25 = m9.o.d(dVarD0, "facility_id");
            int iD26 = m9.o.d(dVarD0, "facility_name");
            int iD27 = m9.o.d(dVarD0, "facility_avatar_url");
            int iD28 = m9.o.d(dVarD0, "land");
            int iD29 = m9.o.d(dVarD0, "location");
            int iD30 = m9.o.d(dVarD0, "resort_area");
            int iD31 = m9.o.d(dVarD0, "resort_check_in_time");
            int iD32 = m9.o.d(dVarD0, "resort_check_out_time");
            int iD33 = m9.o.d(dVarD0, "dine_event");
            Map aVar = new androidx.collection.a();
            while (true) {
                if (!dVarD0.B0()) {
                    break;
                }
                iD13 = iD13;
                String strR23 = dVarD0.isNull(iD12) ? null : dVarD0.R1(iD12);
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
            diningItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                    diningItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    diningItemEntity = new DiningItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    diningItemEntity.setConfirmationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    diningItemEntity.setMealPeriod(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3));
                    diningItemEntity.setCreditCardGuaranteed(((int) dVarD0.getLong(iD4)) != 0);
                    diningItemEntity.setHasAllergies(CommonTypesConverter.stringToSecurityBooleanWrapper(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5)));
                    diningItemEntity.setHasSpecialRequests(CommonTypesConverter.stringToSecurityBooleanWrapper(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6)));
                    diningItemEntity.setDiningAsset(dVarD0.isNull(iD7) ? null : dVarD0.R1(iD7));
                    diningItemEntity.setDiningAddOns(CommonTypesConverter.stringToDiningItemAddOns(dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8)));
                    diningItemEntity.setSpecialRequests(ItineraryItemConverter.stringToSpecialRequests(dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9)));
                    diningItemEntity.setAllergies(ItineraryItemConverter.stringToAllergies(dVarD0.isNull(iD10) ? null : dVarD0.R1(iD10)));
                    diningItemEntity.setPrepaid(ItineraryItemConverter.fromStringToPrepaid(dVarD0.isNull(iD11) ? null : dVarD0.R1(iD11)));
                }
                int i28 = i26;
                try {
                    if (dVarD0.isNull(i28)) {
                        i = i27;
                        if (dVarD0.isNull(i)) {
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
                                            iD8 = iD8;
                                            iD18 = iD18;
                                            if (dVarD0.isNull(iD18)) {
                                                iD9 = iD9;
                                                iD19 = iD19;
                                                if (dVarD0.isNull(iD19)) {
                                                    iD10 = iD10;
                                                    iD20 = iD20;
                                                    if (dVarD0.isNull(iD20)) {
                                                        i4 = iD11;
                                                        i5 = iD21;
                                                        if (dVarD0.isNull(i5)) {
                                                            iD2 = iD2;
                                                            iD22 = iD22;
                                                            if (dVarD0.isNull(iD22)) {
                                                                arrayList = arrayList;
                                                                i6 = iD23;
                                                                if (dVarD0.isNull(i6)) {
                                                                    i7 = i;
                                                                    i8 = i2;
                                                                    itineraryItemEntity = null;
                                                                } else {
                                                                    if (dVarD0.isNull(i28)) {
                                                                        strR12 = null;
                                                                    } else {
                                                                        strR12 = dVarD0.R1(i28);
                                                                    }
                                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                                    if (dVarD0.isNull(i)) {
                                                                        strR13 = null;
                                                                    } else {
                                                                        strR13 = dVarD0.R1(i);
                                                                    }
                                                                    i7 = i;
                                                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                                                    if (dVarD0.isNull(i2)) {
                                                                        strR14 = null;
                                                                    } else {
                                                                        strR14 = dVarD0.R1(i2);
                                                                    }
                                                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                                                    if (dVarD0.isNull(i3)) {
                                                                        strR15 = null;
                                                                    } else {
                                                                        strR15 = dVarD0.R1(i3);
                                                                    }
                                                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                                                    if (dVarD0.isNull(iD16)) {
                                                                        strR16 = null;
                                                                    } else {
                                                                        strR16 = dVarD0.R1(iD16);
                                                                    }
                                                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                                                    if (dVarD0.isNull(iD17)) {
                                                                        strR17 = null;
                                                                    } else {
                                                                        strR17 = dVarD0.R1(iD17);
                                                                    }
                                                                    itineraryItemEntity.setType(strR17);
                                                                    i8 = i2;
                                                                    if (((int) dVarD0.getLong(iD18)) != 0) {
                                                                        z = true;
                                                                    } else {
                                                                        z = false;
                                                                    }
                                                                    itineraryItemEntity.setManageable(z);
                                                                    if (dVarD0.isNull(iD19)) {
                                                                        strR18 = null;
                                                                    } else {
                                                                        strR18 = dVarD0.R1(iD19);
                                                                    }
                                                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                                                    if (dVarD0.isNull(iD20)) {
                                                                        strR19 = null;
                                                                    } else {
                                                                        strR19 = dVarD0.R1(iD20);
                                                                    }
                                                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                                                    if (dVarD0.isNull(i5)) {
                                                                        strR20 = null;
                                                                    } else {
                                                                        strR20 = dVarD0.R1(i5);
                                                                    }
                                                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                                                    if (dVarD0.isNull(iD22)) {
                                                                        strR21 = null;
                                                                    } else {
                                                                        strR21 = dVarD0.R1(iD22);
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
                                                            iD22 = iD22;
                                                            i6 = iD23;
                                                            if (dVarD0.isNull(i28)) {
                                                                strR12 = null;
                                                            } else {
                                                                strR12 = dVarD0.R1(i28);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                            if (dVarD0.isNull(i)) {
                                                                strR13 = null;
                                                            } else {
                                                                strR13 = dVarD0.R1(i);
                                                            }
                                                            i7 = i;
                                                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                                            if (dVarD0.isNull(i2)) {
                                                                strR14 = null;
                                                            } else {
                                                                strR14 = dVarD0.R1(i2);
                                                            }
                                                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                                            if (dVarD0.isNull(i3)) {
                                                                strR15 = null;
                                                            } else {
                                                                strR15 = dVarD0.R1(i3);
                                                            }
                                                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                                            if (dVarD0.isNull(iD16)) {
                                                                strR16 = null;
                                                            } else {
                                                                strR16 = dVarD0.R1(iD16);
                                                            }
                                                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                                            if (dVarD0.isNull(iD17)) {
                                                                strR17 = null;
                                                            } else {
                                                                strR17 = dVarD0.R1(iD17);
                                                            }
                                                            itineraryItemEntity.setType(strR17);
                                                            i8 = i2;
                                                            if (((int) dVarD0.getLong(iD18)) != 0) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            itineraryItemEntity.setManageable(z);
                                                            if (dVarD0.isNull(iD19)) {
                                                                strR18 = null;
                                                            } else {
                                                                strR18 = dVarD0.R1(iD19);
                                                            }
                                                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                                            if (dVarD0.isNull(iD20)) {
                                                                strR19 = null;
                                                            } else {
                                                                strR19 = dVarD0.R1(iD20);
                                                            }
                                                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                                            if (dVarD0.isNull(i5)) {
                                                                strR20 = null;
                                                            } else {
                                                                strR20 = dVarD0.R1(i5);
                                                            }
                                                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                                            if (dVarD0.isNull(iD22)) {
                                                                strR21 = null;
                                                            } else {
                                                                strR21 = dVarD0.R1(iD22);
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
                                                        i4 = iD11;
                                                        iD2 = iD2;
                                                        i5 = iD21;
                                                        iD22 = iD22;
                                                    }
                                                    i6 = iD23;
                                                    if (dVarD0.isNull(i28)) {
                                                        strR12 = null;
                                                    } else {
                                                        strR12 = dVarD0.R1(i28);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(i)) {
                                                        strR13 = null;
                                                    } else {
                                                        strR13 = dVarD0.R1(i);
                                                    }
                                                    i7 = i;
                                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                                    if (dVarD0.isNull(i2)) {
                                                        strR14 = null;
                                                    } else {
                                                        strR14 = dVarD0.R1(i2);
                                                    }
                                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                                    if (dVarD0.isNull(i3)) {
                                                        strR15 = null;
                                                    } else {
                                                        strR15 = dVarD0.R1(i3);
                                                    }
                                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                                    if (dVarD0.isNull(iD16)) {
                                                        strR16 = null;
                                                    } else {
                                                        strR16 = dVarD0.R1(iD16);
                                                    }
                                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                                    if (dVarD0.isNull(iD17)) {
                                                        strR17 = null;
                                                    } else {
                                                        strR17 = dVarD0.R1(iD17);
                                                    }
                                                    itineraryItemEntity.setType(strR17);
                                                    i8 = i2;
                                                    if (((int) dVarD0.getLong(iD18)) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    itineraryItemEntity.setManageable(z);
                                                    if (dVarD0.isNull(iD19)) {
                                                        strR18 = null;
                                                    } else {
                                                        strR18 = dVarD0.R1(iD19);
                                                    }
                                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                                    if (dVarD0.isNull(iD20)) {
                                                        strR19 = null;
                                                    } else {
                                                        strR19 = dVarD0.R1(iD20);
                                                    }
                                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                                    if (dVarD0.isNull(i5)) {
                                                        strR20 = null;
                                                    } else {
                                                        strR20 = dVarD0.R1(i5);
                                                    }
                                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                                    if (dVarD0.isNull(iD22)) {
                                                        strR21 = null;
                                                    } else {
                                                        strR21 = dVarD0.R1(iD22);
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
                                                    iD22 = iD22;
                                                    i4 = iD11;
                                                    i5 = iD21;
                                                    i6 = iD23;
                                                    if (dVarD0.isNull(i28)) {
                                                        strR12 = null;
                                                    } else {
                                                        strR12 = dVarD0.R1(i28);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(i)) {
                                                        strR13 = null;
                                                    } else {
                                                        strR13 = dVarD0.R1(i);
                                                    }
                                                    i7 = i;
                                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                                    if (dVarD0.isNull(i2)) {
                                                        strR14 = null;
                                                    } else {
                                                        strR14 = dVarD0.R1(i2);
                                                    }
                                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                                    if (dVarD0.isNull(i3)) {
                                                        strR15 = null;
                                                    } else {
                                                        strR15 = dVarD0.R1(i3);
                                                    }
                                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                                    if (dVarD0.isNull(iD16)) {
                                                        strR16 = null;
                                                    } else {
                                                        strR16 = dVarD0.R1(iD16);
                                                    }
                                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                                    if (dVarD0.isNull(iD17)) {
                                                        strR17 = null;
                                                    } else {
                                                        strR17 = dVarD0.R1(iD17);
                                                    }
                                                    itineraryItemEntity.setType(strR17);
                                                    i8 = i2;
                                                    if (((int) dVarD0.getLong(iD18)) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    itineraryItemEntity.setManageable(z);
                                                    if (dVarD0.isNull(iD19)) {
                                                        strR18 = null;
                                                    } else {
                                                        strR18 = dVarD0.R1(iD19);
                                                    }
                                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                                    if (dVarD0.isNull(iD20)) {
                                                        strR19 = null;
                                                    } else {
                                                        strR19 = dVarD0.R1(iD20);
                                                    }
                                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                                    if (dVarD0.isNull(i5)) {
                                                        strR20 = null;
                                                    } else {
                                                        strR20 = dVarD0.R1(i5);
                                                    }
                                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                                    if (dVarD0.isNull(iD22)) {
                                                        strR21 = null;
                                                    } else {
                                                        strR21 = dVarD0.R1(iD22);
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
                                                iD22 = iD22;
                                                i4 = iD11;
                                                i5 = iD21;
                                                i6 = iD23;
                                                if (dVarD0.isNull(i28)) {
                                                    strR12 = null;
                                                } else {
                                                    strR12 = dVarD0.R1(i28);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                                                if (dVarD0.isNull(i)) {
                                                    strR13 = null;
                                                } else {
                                                    strR13 = dVarD0.R1(i);
                                                }
                                                i7 = i;
                                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                                if (dVarD0.isNull(i2)) {
                                                    strR14 = null;
                                                } else {
                                                    strR14 = dVarD0.R1(i2);
                                                }
                                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                                if (dVarD0.isNull(i3)) {
                                                    strR15 = null;
                                                } else {
                                                    strR15 = dVarD0.R1(i3);
                                                }
                                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                                if (dVarD0.isNull(iD16)) {
                                                    strR16 = null;
                                                } else {
                                                    strR16 = dVarD0.R1(iD16);
                                                }
                                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                                if (dVarD0.isNull(iD17)) {
                                                    strR17 = null;
                                                } else {
                                                    strR17 = dVarD0.R1(iD17);
                                                }
                                                itineraryItemEntity.setType(strR17);
                                                i8 = i2;
                                                if (((int) dVarD0.getLong(iD18)) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                itineraryItemEntity.setManageable(z);
                                                if (dVarD0.isNull(iD19)) {
                                                    strR18 = null;
                                                } else {
                                                    strR18 = dVarD0.R1(iD19);
                                                }
                                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                                if (dVarD0.isNull(iD20)) {
                                                    strR19 = null;
                                                } else {
                                                    strR19 = dVarD0.R1(iD20);
                                                }
                                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                                if (dVarD0.isNull(i5)) {
                                                    strR20 = null;
                                                } else {
                                                    strR20 = dVarD0.R1(i5);
                                                }
                                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                                if (dVarD0.isNull(iD22)) {
                                                    strR21 = null;
                                                } else {
                                                    strR21 = dVarD0.R1(iD22);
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
                                            iD22 = iD22;
                                            i4 = iD11;
                                            i5 = iD21;
                                            i6 = iD23;
                                            if (dVarD0.isNull(i28)) {
                                                strR12 = null;
                                            } else {
                                                strR12 = dVarD0.R1(i28);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(i)) {
                                                strR13 = null;
                                            } else {
                                                strR13 = dVarD0.R1(i);
                                            }
                                            i7 = i;
                                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                            if (dVarD0.isNull(i2)) {
                                                strR14 = null;
                                            } else {
                                                strR14 = dVarD0.R1(i2);
                                            }
                                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                            if (dVarD0.isNull(i3)) {
                                                strR15 = null;
                                            } else {
                                                strR15 = dVarD0.R1(i3);
                                            }
                                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                            if (dVarD0.isNull(iD16)) {
                                                strR16 = null;
                                            } else {
                                                strR16 = dVarD0.R1(iD16);
                                            }
                                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                            if (dVarD0.isNull(iD17)) {
                                                strR17 = null;
                                            } else {
                                                strR17 = dVarD0.R1(iD17);
                                            }
                                            itineraryItemEntity.setType(strR17);
                                            i8 = i2;
                                            if (((int) dVarD0.getLong(iD18)) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            itineraryItemEntity.setManageable(z);
                                            if (dVarD0.isNull(iD19)) {
                                                strR18 = null;
                                            } else {
                                                strR18 = dVarD0.R1(iD19);
                                            }
                                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                            if (dVarD0.isNull(iD20)) {
                                                strR19 = null;
                                            } else {
                                                strR19 = dVarD0.R1(iD20);
                                            }
                                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                            if (dVarD0.isNull(i5)) {
                                                strR20 = null;
                                            } else {
                                                strR20 = dVarD0.R1(i5);
                                            }
                                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                            if (dVarD0.isNull(iD22)) {
                                                strR21 = null;
                                            } else {
                                                strR21 = dVarD0.R1(iD22);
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
                                        iD22 = iD22;
                                        i4 = iD11;
                                        i5 = iD21;
                                        i6 = iD23;
                                        if (dVarD0.isNull(i28)) {
                                            strR12 = null;
                                        } else {
                                            strR12 = dVarD0.R1(i28);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i)) {
                                            strR13 = null;
                                        } else {
                                            strR13 = dVarD0.R1(i);
                                        }
                                        i7 = i;
                                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                        if (dVarD0.isNull(i2)) {
                                            strR14 = null;
                                        } else {
                                            strR14 = dVarD0.R1(i2);
                                        }
                                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                        if (dVarD0.isNull(i3)) {
                                            strR15 = null;
                                        } else {
                                            strR15 = dVarD0.R1(i3);
                                        }
                                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                        if (dVarD0.isNull(iD16)) {
                                            strR16 = null;
                                        } else {
                                            strR16 = dVarD0.R1(iD16);
                                        }
                                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                        if (dVarD0.isNull(iD17)) {
                                            strR17 = null;
                                        } else {
                                            strR17 = dVarD0.R1(iD17);
                                        }
                                        itineraryItemEntity.setType(strR17);
                                        i8 = i2;
                                        if (((int) dVarD0.getLong(iD18)) != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        itineraryItemEntity.setManageable(z);
                                        if (dVarD0.isNull(iD19)) {
                                            strR18 = null;
                                        } else {
                                            strR18 = dVarD0.R1(iD19);
                                        }
                                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                        if (dVarD0.isNull(iD20)) {
                                            strR19 = null;
                                        } else {
                                            strR19 = dVarD0.R1(iD20);
                                        }
                                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                        if (dVarD0.isNull(i5)) {
                                            strR20 = null;
                                        } else {
                                            strR20 = dVarD0.R1(i5);
                                        }
                                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                        if (dVarD0.isNull(iD22)) {
                                            strR21 = null;
                                        } else {
                                            strR21 = dVarD0.R1(iD22);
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
                                    iD22 = iD22;
                                    i4 = iD11;
                                    i5 = iD21;
                                    i6 = iD23;
                                    if (dVarD0.isNull(i28)) {
                                        strR12 = null;
                                    } else {
                                        strR12 = dVarD0.R1(i28);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper9 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper9, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i)) {
                                        strR13 = null;
                                    } else {
                                        strR13 = dVarD0.R1(i);
                                    }
                                    i7 = i;
                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper9, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                    if (dVarD0.isNull(i2)) {
                                        strR14 = null;
                                    } else {
                                        strR14 = dVarD0.R1(i2);
                                    }
                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                    if (dVarD0.isNull(i3)) {
                                        strR15 = null;
                                    } else {
                                        strR15 = dVarD0.R1(i3);
                                    }
                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                    if (dVarD0.isNull(iD16)) {
                                        strR16 = null;
                                    } else {
                                        strR16 = dVarD0.R1(iD16);
                                    }
                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                    if (dVarD0.isNull(iD17)) {
                                        strR17 = null;
                                    } else {
                                        strR17 = dVarD0.R1(iD17);
                                    }
                                    itineraryItemEntity.setType(strR17);
                                    i8 = i2;
                                    if (((int) dVarD0.getLong(iD18)) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    itineraryItemEntity.setManageable(z);
                                    if (dVarD0.isNull(iD19)) {
                                        strR18 = null;
                                    } else {
                                        strR18 = dVarD0.R1(iD19);
                                    }
                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                    if (dVarD0.isNull(iD20)) {
                                        strR19 = null;
                                    } else {
                                        strR19 = dVarD0.R1(iD20);
                                    }
                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                    if (dVarD0.isNull(i5)) {
                                        strR20 = null;
                                    } else {
                                        strR20 = dVarD0.R1(i5);
                                    }
                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                    if (dVarD0.isNull(iD22)) {
                                        strR21 = null;
                                    } else {
                                        strR21 = dVarD0.R1(iD22);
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
                                iD22 = iD22;
                                i3 = iD15;
                                i4 = iD11;
                                i5 = iD21;
                                i6 = iD23;
                                if (dVarD0.isNull(i28)) {
                                    strR12 = null;
                                } else {
                                    strR12 = dVarD0.R1(i28);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper10 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper10, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i)) {
                                    strR13 = null;
                                } else {
                                    strR13 = dVarD0.R1(i);
                                }
                                i7 = i;
                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper10, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                                if (dVarD0.isNull(i2)) {
                                    strR14 = null;
                                } else {
                                    strR14 = dVarD0.R1(i2);
                                }
                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                                if (dVarD0.isNull(i3)) {
                                    strR15 = null;
                                } else {
                                    strR15 = dVarD0.R1(i3);
                                }
                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                                if (dVarD0.isNull(iD16)) {
                                    strR16 = null;
                                } else {
                                    strR16 = dVarD0.R1(iD16);
                                }
                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                                if (dVarD0.isNull(iD17)) {
                                    strR17 = null;
                                } else {
                                    strR17 = dVarD0.R1(iD17);
                                }
                                itineraryItemEntity.setType(strR17);
                                i8 = i2;
                                if (((int) dVarD0.getLong(iD18)) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                itineraryItemEntity.setManageable(z);
                                if (dVarD0.isNull(iD19)) {
                                    strR18 = null;
                                } else {
                                    strR18 = dVarD0.R1(iD19);
                                }
                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                                if (dVarD0.isNull(iD20)) {
                                    strR19 = null;
                                } else {
                                    strR19 = dVarD0.R1(iD20);
                                }
                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                                if (dVarD0.isNull(i5)) {
                                    strR20 = null;
                                } else {
                                    strR20 = dVarD0.R1(i5);
                                }
                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                                if (dVarD0.isNull(iD22)) {
                                    strR21 = null;
                                } else {
                                    strR21 = dVarD0.R1(iD22);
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
                        i9 = iD24;
                        if (dVarD0.isNull(i9)) {
                            i12 = iD25;
                            if (dVarD0.isNull(i12)) {
                                i10 = i6;
                                i13 = iD26;
                                if (dVarD0.isNull(i13)) {
                                    i11 = i8;
                                    i14 = iD27;
                                    if (dVarD0.isNull(i14)) {
                                        i15 = i3;
                                        i18 = iD28;
                                        if (dVarD0.isNull(i18)) {
                                            i16 = iD16;
                                            i19 = iD29;
                                            if (dVarD0.isNull(i19)) {
                                                i17 = iD17;
                                                i20 = iD30;
                                                if (dVarD0.isNull(i20)) {
                                                    i21 = iD18;
                                                    i22 = iD31;
                                                    if (dVarD0.isNull(i22)) {
                                                        iD19 = iD19;
                                                        i23 = iD32;
                                                        if (dVarD0.isNull(i23)) {
                                                            iD20 = iD20;
                                                            i24 = iD33;
                                                            if (dVarD0.isNull(i24)) {
                                                                i25 = i12;
                                                                itineraryFacilityItemEntity = null;
                                                            } else {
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
                                                            }
                                                        }
                                                    }
                                                }
                                                if (dVarD0.isNull(i28)) {
                                                    strR1 = null;
                                                } else {
                                                    strR1 = dVarD0.R1(i28);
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
                                                DiningItemWrapper diningItemWrapper = new DiningItemWrapper();
                                                dVar = dVarD0;
                                                diningItemWrapper.setDiningItem(diningItemEntity);
                                                diningItemWrapper.setItineraryItem(itineraryItemEntity);
                                                diningItemWrapper.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                diningItemWrapper.setGuests(linkedHashSet);
                                                ArrayList arrayList2 = arrayList;
                                                arrayList2.add(diningItemWrapper);
                                                arrayList = arrayList2;
                                                iD21 = i5;
                                                aVar = map;
                                                iD11 = i4;
                                                iD23 = i10;
                                                iD20 = iD20;
                                                iD24 = i9;
                                                dVarD0 = dVar;
                                                iD4 = iD4;
                                                i27 = i7;
                                                iD3 = iD3;
                                                i26 = i28;
                                                iD30 = i20;
                                                iD32 = i23;
                                                iD33 = i24;
                                                iD7 = iD7;
                                                iD9 = iD9;
                                                iD10 = iD10;
                                                iD16 = i16;
                                                iD18 = i21;
                                                iD19 = iD19;
                                                iD2 = iD2;
                                                iD28 = i18;
                                                iD29 = i19;
                                                iD26 = i13;
                                                iD5 = iD5;
                                                iD6 = iD6;
                                                iD14 = i11;
                                                iD22 = iD22;
                                                iD15 = i15;
                                                iD25 = i25;
                                                iD31 = i22;
                                                iD8 = iD8;
                                                iD17 = i17;
                                                iD27 = i14;
                                                iD = iD;
                                            }
                                            iD20 = iD20;
                                            i24 = iD33;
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
                                            if (dVarD0.isNull(i28)) {
                                                strR1 = null;
                                            } else {
                                                strR1 = dVarD0.R1(i28);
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
                                            DiningItemWrapper diningItemWrapper2 = new DiningItemWrapper();
                                            dVar = dVarD0;
                                            diningItemWrapper2.setDiningItem(diningItemEntity);
                                            diningItemWrapper2.setItineraryItem(itineraryItemEntity);
                                            diningItemWrapper2.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            diningItemWrapper2.setGuests(linkedHashSet);
                                            ArrayList arrayList3 = arrayList;
                                            arrayList3.add(diningItemWrapper2);
                                            arrayList = arrayList3;
                                            iD21 = i5;
                                            aVar = map;
                                            iD11 = i4;
                                            iD23 = i10;
                                            iD20 = iD20;
                                            iD24 = i9;
                                            dVarD0 = dVar;
                                            iD4 = iD4;
                                            i27 = i7;
                                            iD3 = iD3;
                                            i26 = i28;
                                            iD30 = i20;
                                            iD32 = i23;
                                            iD33 = i24;
                                            iD7 = iD7;
                                            iD9 = iD9;
                                            iD10 = iD10;
                                            iD16 = i16;
                                            iD18 = i21;
                                            iD19 = iD19;
                                            iD2 = iD2;
                                            iD28 = i18;
                                            iD29 = i19;
                                            iD26 = i13;
                                            iD5 = iD5;
                                            iD6 = iD6;
                                            iD14 = i11;
                                            iD22 = iD22;
                                            iD15 = i15;
                                            iD25 = i25;
                                            iD31 = i22;
                                            iD8 = iD8;
                                            iD17 = i17;
                                            iD27 = i14;
                                            iD = iD;
                                        }
                                        i23 = iD32;
                                        i24 = iD33;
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
                                        if (dVarD0.isNull(i28)) {
                                            strR1 = null;
                                        } else {
                                            strR1 = dVarD0.R1(i28);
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
                                        DiningItemWrapper diningItemWrapper3 = new DiningItemWrapper();
                                        dVar = dVarD0;
                                        diningItemWrapper3.setDiningItem(diningItemEntity);
                                        diningItemWrapper3.setItineraryItem(itineraryItemEntity);
                                        diningItemWrapper3.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        diningItemWrapper3.setGuests(linkedHashSet);
                                        ArrayList arrayList4 = arrayList;
                                        arrayList4.add(diningItemWrapper3);
                                        arrayList = arrayList4;
                                        iD21 = i5;
                                        aVar = map;
                                        iD11 = i4;
                                        iD23 = i10;
                                        iD20 = iD20;
                                        iD24 = i9;
                                        dVarD0 = dVar;
                                        iD4 = iD4;
                                        i27 = i7;
                                        iD3 = iD3;
                                        i26 = i28;
                                        iD30 = i20;
                                        iD32 = i23;
                                        iD33 = i24;
                                        iD7 = iD7;
                                        iD9 = iD9;
                                        iD10 = iD10;
                                        iD16 = i16;
                                        iD18 = i21;
                                        iD19 = iD19;
                                        iD2 = iD2;
                                        iD28 = i18;
                                        iD29 = i19;
                                        iD26 = i13;
                                        iD5 = iD5;
                                        iD6 = iD6;
                                        iD14 = i11;
                                        iD22 = iD22;
                                        iD15 = i15;
                                        iD25 = i25;
                                        iD31 = i22;
                                        iD8 = iD8;
                                        iD17 = i17;
                                        iD27 = i14;
                                        iD = iD;
                                    }
                                    i21 = iD18;
                                    i22 = iD31;
                                    i23 = iD32;
                                    i24 = iD33;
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
                                    if (dVarD0.isNull(i28)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(i28);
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
                                    DiningItemWrapper diningItemWrapper4 = new DiningItemWrapper();
                                    dVar = dVarD0;
                                    diningItemWrapper4.setDiningItem(diningItemEntity);
                                    diningItemWrapper4.setItineraryItem(itineraryItemEntity);
                                    diningItemWrapper4.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    diningItemWrapper4.setGuests(linkedHashSet);
                                    ArrayList arrayList5 = arrayList;
                                    arrayList5.add(diningItemWrapper4);
                                    arrayList = arrayList5;
                                    iD21 = i5;
                                    aVar = map;
                                    iD11 = i4;
                                    iD23 = i10;
                                    iD20 = iD20;
                                    iD24 = i9;
                                    dVarD0 = dVar;
                                    iD4 = iD4;
                                    i27 = i7;
                                    iD3 = iD3;
                                    i26 = i28;
                                    iD30 = i20;
                                    iD32 = i23;
                                    iD33 = i24;
                                    iD7 = iD7;
                                    iD9 = iD9;
                                    iD10 = iD10;
                                    iD16 = i16;
                                    iD18 = i21;
                                    iD19 = iD19;
                                    iD2 = iD2;
                                    iD28 = i18;
                                    iD29 = i19;
                                    iD26 = i13;
                                    iD5 = iD5;
                                    iD6 = iD6;
                                    iD14 = i11;
                                    iD22 = iD22;
                                    iD15 = i15;
                                    iD25 = i25;
                                    iD31 = i22;
                                    iD8 = iD8;
                                    iD17 = i17;
                                    iD27 = i14;
                                    iD = iD;
                                } else {
                                    i11 = i8;
                                    i15 = i3;
                                    i16 = iD16;
                                    i14 = iD27;
                                    i18 = iD28;
                                    i19 = iD29;
                                }
                                i17 = iD17;
                                i21 = iD18;
                                iD19 = iD19;
                                i20 = iD30;
                                i22 = iD31;
                                i23 = iD32;
                                iD20 = iD20;
                                i24 = iD33;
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
                                if (dVarD0.isNull(i28)) {
                                    strR1 = null;
                                } else {
                                    strR1 = dVarD0.R1(i28);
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
                                DiningItemWrapper diningItemWrapper5 = new DiningItemWrapper();
                                dVar = dVarD0;
                                diningItemWrapper5.setDiningItem(diningItemEntity);
                                diningItemWrapper5.setItineraryItem(itineraryItemEntity);
                                diningItemWrapper5.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                diningItemWrapper5.setGuests(linkedHashSet);
                                ArrayList arrayList6 = arrayList;
                                arrayList6.add(diningItemWrapper5);
                                arrayList = arrayList6;
                                iD21 = i5;
                                aVar = map;
                                iD11 = i4;
                                iD23 = i10;
                                iD20 = iD20;
                                iD24 = i9;
                                dVarD0 = dVar;
                                iD4 = iD4;
                                i27 = i7;
                                iD3 = iD3;
                                i26 = i28;
                                iD30 = i20;
                                iD32 = i23;
                                iD33 = i24;
                                iD7 = iD7;
                                iD9 = iD9;
                                iD10 = iD10;
                                iD16 = i16;
                                iD18 = i21;
                                iD19 = iD19;
                                iD2 = iD2;
                                iD28 = i18;
                                iD29 = i19;
                                iD26 = i13;
                                iD5 = iD5;
                                iD6 = iD6;
                                iD14 = i11;
                                iD22 = iD22;
                                iD15 = i15;
                                iD25 = i25;
                                iD31 = i22;
                                iD8 = iD8;
                                iD17 = i17;
                                iD27 = i14;
                                iD = iD;
                            } else {
                                i10 = i6;
                                i11 = i8;
                                i15 = i3;
                                i13 = iD26;
                                i14 = iD27;
                                i18 = iD28;
                            }
                            i16 = iD16;
                            i17 = iD17;
                            i21 = iD18;
                            i19 = iD29;
                            i20 = iD30;
                            i22 = iD31;
                            i23 = iD32;
                            i24 = iD33;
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
                            if (dVarD0.isNull(i28)) {
                                strR1 = null;
                            } else {
                                strR1 = dVarD0.R1(i28);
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
                            DiningItemWrapper diningItemWrapper6 = new DiningItemWrapper();
                            dVar = dVarD0;
                            diningItemWrapper6.setDiningItem(diningItemEntity);
                            diningItemWrapper6.setItineraryItem(itineraryItemEntity);
                            diningItemWrapper6.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            diningItemWrapper6.setGuests(linkedHashSet);
                            ArrayList arrayList7 = arrayList;
                            arrayList7.add(diningItemWrapper6);
                            arrayList = arrayList7;
                            iD21 = i5;
                            aVar = map;
                            iD11 = i4;
                            iD23 = i10;
                            iD20 = iD20;
                            iD24 = i9;
                            dVarD0 = dVar;
                            iD4 = iD4;
                            i27 = i7;
                            iD3 = iD3;
                            i26 = i28;
                            iD30 = i20;
                            iD32 = i23;
                            iD33 = i24;
                            iD7 = iD7;
                            iD9 = iD9;
                            iD10 = iD10;
                            iD16 = i16;
                            iD18 = i21;
                            iD19 = iD19;
                            iD2 = iD2;
                            iD28 = i18;
                            iD29 = i19;
                            iD26 = i13;
                            iD5 = iD5;
                            iD6 = iD6;
                            iD14 = i11;
                            iD22 = iD22;
                            iD15 = i15;
                            iD25 = i25;
                            iD31 = i22;
                            iD8 = iD8;
                            iD17 = i17;
                            iD27 = i14;
                            iD = iD;
                        } else {
                            i10 = i6;
                            i11 = i8;
                            i12 = iD25;
                            i13 = iD26;
                            i14 = iD27;
                        }
                        i15 = i3;
                        i16 = iD16;
                        i17 = iD17;
                        i18 = iD28;
                        i19 = iD29;
                        i20 = iD30;
                        i21 = iD18;
                        i22 = iD31;
                        i23 = iD32;
                        i24 = iD33;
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
                        if (dVarD0.isNull(i28)) {
                            strR1 = null;
                        } else {
                            strR1 = dVarD0.R1(i28);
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
                        DiningItemWrapper diningItemWrapper7 = new DiningItemWrapper();
                        dVar = dVarD0;
                        diningItemWrapper7.setDiningItem(diningItemEntity);
                        diningItemWrapper7.setItineraryItem(itineraryItemEntity);
                        diningItemWrapper7.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        diningItemWrapper7.setGuests(linkedHashSet);
                        ArrayList arrayList8 = arrayList;
                        arrayList8.add(diningItemWrapper7);
                        arrayList = arrayList8;
                        iD21 = i5;
                        aVar = map;
                        iD11 = i4;
                        iD23 = i10;
                        iD20 = iD20;
                        iD24 = i9;
                        dVarD0 = dVar;
                        iD4 = iD4;
                        i27 = i7;
                        iD3 = iD3;
                        i26 = i28;
                        iD30 = i20;
                        iD32 = i23;
                        iD33 = i24;
                        iD7 = iD7;
                        iD9 = iD9;
                        iD10 = iD10;
                        iD16 = i16;
                        iD18 = i21;
                        iD19 = iD19;
                        iD2 = iD2;
                        iD28 = i18;
                        iD29 = i19;
                        iD26 = i13;
                        iD5 = iD5;
                        iD6 = iD6;
                        iD14 = i11;
                        iD22 = iD22;
                        iD15 = i15;
                        iD25 = i25;
                        iD31 = i22;
                        iD8 = iD8;
                        iD17 = i17;
                        iD27 = i14;
                        iD = iD;
                    } else {
                        i = i27;
                    }
                    if (dVarD0.isNull(i9)) {
                        i12 = iD25;
                        if (dVarD0.isNull(i12)) {
                            i10 = i6;
                            i13 = iD26;
                            if (dVarD0.isNull(i13)) {
                                i11 = i8;
                                i14 = iD27;
                                if (dVarD0.isNull(i14)) {
                                    i15 = i3;
                                    i18 = iD28;
                                    if (dVarD0.isNull(i18)) {
                                        i16 = iD16;
                                        i19 = iD29;
                                        if (dVarD0.isNull(i19)) {
                                            i17 = iD17;
                                            i20 = iD30;
                                            if (dVarD0.isNull(i20)) {
                                                i21 = iD18;
                                                i22 = iD31;
                                                if (dVarD0.isNull(i22)) {
                                                    iD19 = iD19;
                                                    i23 = iD32;
                                                    if (dVarD0.isNull(i23)) {
                                                        iD20 = iD20;
                                                        i24 = iD33;
                                                        if (dVarD0.isNull(i24)) {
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
                                                        } else {
                                                            i25 = i12;
                                                            itineraryFacilityItemEntity = null;
                                                        }
                                                    }
                                                }
                                            }
                                            if (dVarD0.isNull(i28)) {
                                                strR1 = null;
                                            } else {
                                                strR1 = dVarD0.R1(i28);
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
                                            DiningItemWrapper diningItemWrapper8 = new DiningItemWrapper();
                                            dVar = dVarD0;
                                            diningItemWrapper8.setDiningItem(diningItemEntity);
                                            diningItemWrapper8.setItineraryItem(itineraryItemEntity);
                                            diningItemWrapper8.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            diningItemWrapper8.setGuests(linkedHashSet);
                                            ArrayList arrayList9 = arrayList;
                                            arrayList9.add(diningItemWrapper8);
                                            arrayList = arrayList9;
                                            iD21 = i5;
                                            aVar = map;
                                            iD11 = i4;
                                            iD23 = i10;
                                            iD20 = iD20;
                                            iD24 = i9;
                                            dVarD0 = dVar;
                                            iD4 = iD4;
                                            i27 = i7;
                                            iD3 = iD3;
                                            i26 = i28;
                                            iD30 = i20;
                                            iD32 = i23;
                                            iD33 = i24;
                                            iD7 = iD7;
                                            iD9 = iD9;
                                            iD10 = iD10;
                                            iD16 = i16;
                                            iD18 = i21;
                                            iD19 = iD19;
                                            iD2 = iD2;
                                            iD28 = i18;
                                            iD29 = i19;
                                            iD26 = i13;
                                            iD5 = iD5;
                                            iD6 = iD6;
                                            iD14 = i11;
                                            iD22 = iD22;
                                            iD15 = i15;
                                            iD25 = i25;
                                            iD31 = i22;
                                            iD8 = iD8;
                                            iD17 = i17;
                                            iD27 = i14;
                                            iD = iD;
                                        }
                                        iD20 = iD20;
                                        i24 = iD33;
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
                                        if (dVarD0.isNull(i28)) {
                                            strR1 = null;
                                        } else {
                                            strR1 = dVarD0.R1(i28);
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
                                        DiningItemWrapper diningItemWrapper9 = new DiningItemWrapper();
                                        dVar = dVarD0;
                                        diningItemWrapper9.setDiningItem(diningItemEntity);
                                        diningItemWrapper9.setItineraryItem(itineraryItemEntity);
                                        diningItemWrapper9.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        diningItemWrapper9.setGuests(linkedHashSet);
                                        ArrayList arrayList10 = arrayList;
                                        arrayList10.add(diningItemWrapper9);
                                        arrayList = arrayList10;
                                        iD21 = i5;
                                        aVar = map;
                                        iD11 = i4;
                                        iD23 = i10;
                                        iD20 = iD20;
                                        iD24 = i9;
                                        dVarD0 = dVar;
                                        iD4 = iD4;
                                        i27 = i7;
                                        iD3 = iD3;
                                        i26 = i28;
                                        iD30 = i20;
                                        iD32 = i23;
                                        iD33 = i24;
                                        iD7 = iD7;
                                        iD9 = iD9;
                                        iD10 = iD10;
                                        iD16 = i16;
                                        iD18 = i21;
                                        iD19 = iD19;
                                        iD2 = iD2;
                                        iD28 = i18;
                                        iD29 = i19;
                                        iD26 = i13;
                                        iD5 = iD5;
                                        iD6 = iD6;
                                        iD14 = i11;
                                        iD22 = iD22;
                                        iD15 = i15;
                                        iD25 = i25;
                                        iD31 = i22;
                                        iD8 = iD8;
                                        iD17 = i17;
                                        iD27 = i14;
                                        iD = iD;
                                    }
                                    i23 = iD32;
                                    i24 = iD33;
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
                                    if (dVarD0.isNull(i28)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(i28);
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
                                    DiningItemWrapper diningItemWrapper10 = new DiningItemWrapper();
                                    dVar = dVarD0;
                                    diningItemWrapper10.setDiningItem(diningItemEntity);
                                    diningItemWrapper10.setItineraryItem(itineraryItemEntity);
                                    diningItemWrapper10.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    diningItemWrapper10.setGuests(linkedHashSet);
                                    ArrayList arrayList11 = arrayList;
                                    arrayList11.add(diningItemWrapper10);
                                    arrayList = arrayList11;
                                    iD21 = i5;
                                    aVar = map;
                                    iD11 = i4;
                                    iD23 = i10;
                                    iD20 = iD20;
                                    iD24 = i9;
                                    dVarD0 = dVar;
                                    iD4 = iD4;
                                    i27 = i7;
                                    iD3 = iD3;
                                    i26 = i28;
                                    iD30 = i20;
                                    iD32 = i23;
                                    iD33 = i24;
                                    iD7 = iD7;
                                    iD9 = iD9;
                                    iD10 = iD10;
                                    iD16 = i16;
                                    iD18 = i21;
                                    iD19 = iD19;
                                    iD2 = iD2;
                                    iD28 = i18;
                                    iD29 = i19;
                                    iD26 = i13;
                                    iD5 = iD5;
                                    iD6 = iD6;
                                    iD14 = i11;
                                    iD22 = iD22;
                                    iD15 = i15;
                                    iD25 = i25;
                                    iD31 = i22;
                                    iD8 = iD8;
                                    iD17 = i17;
                                    iD27 = i14;
                                    iD = iD;
                                }
                                i21 = iD18;
                                i22 = iD31;
                                i23 = iD32;
                                i24 = iD33;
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
                                if (dVarD0.isNull(i28)) {
                                    strR1 = null;
                                } else {
                                    strR1 = dVarD0.R1(i28);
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
                                DiningItemWrapper diningItemWrapper11 = new DiningItemWrapper();
                                dVar = dVarD0;
                                diningItemWrapper11.setDiningItem(diningItemEntity);
                                diningItemWrapper11.setItineraryItem(itineraryItemEntity);
                                diningItemWrapper11.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                diningItemWrapper11.setGuests(linkedHashSet);
                                ArrayList arrayList12 = arrayList;
                                arrayList12.add(diningItemWrapper11);
                                arrayList = arrayList12;
                                iD21 = i5;
                                aVar = map;
                                iD11 = i4;
                                iD23 = i10;
                                iD20 = iD20;
                                iD24 = i9;
                                dVarD0 = dVar;
                                iD4 = iD4;
                                i27 = i7;
                                iD3 = iD3;
                                i26 = i28;
                                iD30 = i20;
                                iD32 = i23;
                                iD33 = i24;
                                iD7 = iD7;
                                iD9 = iD9;
                                iD10 = iD10;
                                iD16 = i16;
                                iD18 = i21;
                                iD19 = iD19;
                                iD2 = iD2;
                                iD28 = i18;
                                iD29 = i19;
                                iD26 = i13;
                                iD5 = iD5;
                                iD6 = iD6;
                                iD14 = i11;
                                iD22 = iD22;
                                iD15 = i15;
                                iD25 = i25;
                                iD31 = i22;
                                iD8 = iD8;
                                iD17 = i17;
                                iD27 = i14;
                                iD = iD;
                            } else {
                                i11 = i8;
                                i15 = i3;
                                i16 = iD16;
                                i14 = iD27;
                                i18 = iD28;
                                i19 = iD29;
                            }
                            i17 = iD17;
                            i21 = iD18;
                            iD19 = iD19;
                            i20 = iD30;
                            i22 = iD31;
                            i23 = iD32;
                            iD20 = iD20;
                            i24 = iD33;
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
                            if (dVarD0.isNull(i28)) {
                                strR1 = null;
                            } else {
                                strR1 = dVarD0.R1(i28);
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
                            DiningItemWrapper diningItemWrapper12 = new DiningItemWrapper();
                            dVar = dVarD0;
                            diningItemWrapper12.setDiningItem(diningItemEntity);
                            diningItemWrapper12.setItineraryItem(itineraryItemEntity);
                            diningItemWrapper12.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            diningItemWrapper12.setGuests(linkedHashSet);
                            ArrayList arrayList13 = arrayList;
                            arrayList13.add(diningItemWrapper12);
                            arrayList = arrayList13;
                            iD21 = i5;
                            aVar = map;
                            iD11 = i4;
                            iD23 = i10;
                            iD20 = iD20;
                            iD24 = i9;
                            dVarD0 = dVar;
                            iD4 = iD4;
                            i27 = i7;
                            iD3 = iD3;
                            i26 = i28;
                            iD30 = i20;
                            iD32 = i23;
                            iD33 = i24;
                            iD7 = iD7;
                            iD9 = iD9;
                            iD10 = iD10;
                            iD16 = i16;
                            iD18 = i21;
                            iD19 = iD19;
                            iD2 = iD2;
                            iD28 = i18;
                            iD29 = i19;
                            iD26 = i13;
                            iD5 = iD5;
                            iD6 = iD6;
                            iD14 = i11;
                            iD22 = iD22;
                            iD15 = i15;
                            iD25 = i25;
                            iD31 = i22;
                            iD8 = iD8;
                            iD17 = i17;
                            iD27 = i14;
                            iD = iD;
                        } else {
                            i10 = i6;
                            i11 = i8;
                            i15 = i3;
                            i13 = iD26;
                            i14 = iD27;
                            i18 = iD28;
                        }
                        i16 = iD16;
                        i17 = iD17;
                        i21 = iD18;
                        i19 = iD29;
                        i20 = iD30;
                        i22 = iD31;
                        i23 = iD32;
                        i24 = iD33;
                        if (dVarD0.isNull(i9)) {
                            strR2 = null;
                        } else {
                            strR2 = dVarD0.R1(i9);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper113 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper113, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(i12)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(i12);
                        }
                        i25 = i12;
                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper113, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                        if (dVarD0.isNull(i28)) {
                            strR1 = null;
                        } else {
                            strR1 = dVarD0.R1(i28);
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
                        DiningItemWrapper diningItemWrapper13 = new DiningItemWrapper();
                        dVar = dVarD0;
                        diningItemWrapper13.setDiningItem(diningItemEntity);
                        diningItemWrapper13.setItineraryItem(itineraryItemEntity);
                        diningItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        diningItemWrapper13.setGuests(linkedHashSet);
                        ArrayList arrayList14 = arrayList;
                        arrayList14.add(diningItemWrapper13);
                        arrayList = arrayList14;
                        iD21 = i5;
                        aVar = map;
                        iD11 = i4;
                        iD23 = i10;
                        iD20 = iD20;
                        iD24 = i9;
                        dVarD0 = dVar;
                        iD4 = iD4;
                        i27 = i7;
                        iD3 = iD3;
                        i26 = i28;
                        iD30 = i20;
                        iD32 = i23;
                        iD33 = i24;
                        iD7 = iD7;
                        iD9 = iD9;
                        iD10 = iD10;
                        iD16 = i16;
                        iD18 = i21;
                        iD19 = iD19;
                        iD2 = iD2;
                        iD28 = i18;
                        iD29 = i19;
                        iD26 = i13;
                        iD5 = iD5;
                        iD6 = iD6;
                        iD14 = i11;
                        iD22 = iD22;
                        iD15 = i15;
                        iD25 = i25;
                        iD31 = i22;
                        iD8 = iD8;
                        iD17 = i17;
                        iD27 = i14;
                        iD = iD;
                    } else {
                        i10 = i6;
                        i11 = i8;
                        i12 = iD25;
                        i13 = iD26;
                        i14 = iD27;
                    }
                    diningItemWrapper13.setDiningItem(diningItemEntity);
                    diningItemWrapper13.setItineraryItem(itineraryItemEntity);
                    diningItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                    diningItemWrapper13.setGuests(linkedHashSet);
                    ArrayList arrayList15 = arrayList;
                    arrayList15.add(diningItemWrapper13);
                    arrayList = arrayList15;
                    iD21 = i5;
                    aVar = map;
                    iD11 = i4;
                    iD23 = i10;
                    iD20 = iD20;
                    iD24 = i9;
                    dVarD0 = dVar;
                    iD4 = iD4;
                    i27 = i7;
                    iD3 = iD3;
                    i26 = i28;
                    iD30 = i20;
                    iD32 = i23;
                    iD33 = i24;
                    iD7 = iD7;
                    iD9 = iD9;
                    iD10 = iD10;
                    iD16 = i16;
                    iD18 = i21;
                    iD19 = iD19;
                    iD2 = iD2;
                    iD28 = i18;
                    iD29 = i19;
                    iD26 = i13;
                    iD5 = iD5;
                    iD6 = iD6;
                    iD14 = i11;
                    iD22 = iD22;
                    iD15 = i15;
                    iD25 = i25;
                    iD31 = i22;
                    iD8 = iD8;
                    iD17 = i17;
                    iD27 = i14;
                    iD = iD;
                } catch (Throwable th) {
                    th = th;
                }
                i2 = iD14;
                i3 = iD15;
                i4 = iD11;
                i5 = iD21;
                i6 = iD23;
                if (dVarD0.isNull(i28)) {
                    strR12 = null;
                } else {
                    strR12 = dVarD0.R1(i28);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper114 = CommonTypesConverter.stringToSecurityStringWrapper(strR12);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper114, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(i)) {
                    strR13 = null;
                } else {
                    strR13 = dVarD0.R1(i);
                }
                i7 = i;
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper114, CommonTypesConverter.stringToSecurityStringWrapper(strR13));
                if (dVarD0.isNull(i2)) {
                    strR14 = null;
                } else {
                    strR14 = dVarD0.R1(i2);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR14));
                if (dVarD0.isNull(i3)) {
                    strR15 = null;
                } else {
                    strR15 = dVarD0.R1(i3);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR15));
                if (dVarD0.isNull(iD16)) {
                    strR16 = null;
                } else {
                    strR16 = dVarD0.R1(iD16);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR16));
                if (dVarD0.isNull(iD17)) {
                    strR17 = null;
                } else {
                    strR17 = dVarD0.R1(iD17);
                }
                itineraryItemEntity.setType(strR17);
                i8 = i2;
                if (((int) dVarD0.getLong(iD18)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarD0.isNull(iD19)) {
                    strR18 = null;
                } else {
                    strR18 = dVarD0.R1(iD19);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR18));
                if (dVarD0.isNull(iD20)) {
                    strR19 = null;
                } else {
                    strR19 = dVarD0.R1(iD20);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR19));
                if (dVarD0.isNull(i5)) {
                    strR20 = null;
                } else {
                    strR20 = dVarD0.R1(i5);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR20));
                if (dVarD0.isNull(iD22)) {
                    strR21 = null;
                } else {
                    strR21 = dVarD0.R1(iD22);
                }
                itineraryItemEntity.setAsset(strR21);
                if (dVarD0.isNull(i6)) {
                    strR22 = null;
                } else {
                    strR22 = dVarD0.R1(i6);
                }
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR22));
                i9 = iD24;
                i15 = i3;
                i16 = iD16;
                i17 = iD17;
                i18 = iD28;
                i19 = iD29;
                i20 = iD30;
                i21 = iD18;
                i22 = iD31;
                i23 = iD32;
                i24 = iD33;
                if (dVarD0.isNull(i9)) {
                    strR2 = null;
                } else {
                    strR2 = dVarD0.R1(i9);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper115 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper115, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(i12)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(i12);
                }
                i25 = i12;
                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper115, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                if (dVarD0.isNull(i28)) {
                    strR1 = null;
                } else {
                    strR1 = dVarD0.R1(i28);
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
                DiningItemWrapper diningItemWrapper14 = new DiningItemWrapper();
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
    /* JADX WARN: Code duplicated, block: B:192:0x041d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0425 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:196:0x042d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0435 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:200:0x043d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0445 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:204:0x044d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0455 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:208:0x045d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:210:0x0465  */
    /* JADX WARN: Code duplicated, block: B:211:0x0466  */
    /* JADX WARN: Code duplicated, block: B:220:0x0482  */
    /* JADX WARN: Code duplicated, block: B:223:0x048b  */
    /* JADX WARN: Code duplicated, block: B:224:0x048e A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:227:0x049f  */
    /* JADX WARN: Code duplicated, block: B:228:0x04a2 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:231:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:232:0x04b8 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:235:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:236:0x04c8 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:239:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:240:0x04d8 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:243:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:244:0x04e8 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:247:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:248:0x04f8 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:251:0x0505  */
    /* JADX WARN: Code duplicated, block: B:252:0x0508 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:255:0x0515  */
    /* JADX WARN: Code duplicated, block: B:256:0x0518 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:259:0x0525  */
    /* JADX WARN: Code duplicated, block: B:260:0x0528 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:265:0x0538 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:267:0x053f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:268:0x054d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x000d, B:5:0x0014, B:9:0x001e, B:11:0x0025, B:13:0x002c, B:15:0x0033, B:17:0x003a, B:18:0x012d, B:20:0x0135, B:25:0x0147, B:27:0x014d, B:23:0x0140, B:29:0x015f, B:31:0x0171, B:34:0x0179, B:36:0x017f, B:38:0x0185, B:40:0x018b, B:42:0x0191, B:44:0x0197, B:46:0x019d, B:48:0x01a3, B:50:0x01a9, B:52:0x01af, B:102:0x0290, B:104:0x0296, B:106:0x029e, B:108:0x02a6, B:110:0x02ae, B:112:0x02b6, B:114:0x02be, B:116:0x02c6, B:118:0x02ce, B:120:0x02d6, B:122:0x02de, B:124:0x02e6, B:140:0x032d, B:145:0x033d, B:149:0x0351, B:153:0x0369, B:157:0x037d, B:161:0x0391, B:165:0x03a5, B:169:0x03b2, B:173:0x03c2, B:177:0x03d6, B:181:0x03ea, B:185:0x03fe, B:189:0x040e, B:190:0x0417, B:192:0x041d, B:194:0x0425, B:196:0x042d, B:198:0x0435, B:200:0x043d, B:202:0x0445, B:204:0x044d, B:206:0x0455, B:208:0x045d, B:221:0x0485, B:225:0x0492, B:229:0x04a6, B:233:0x04bc, B:237:0x04cc, B:241:0x04dc, B:245:0x04ec, B:249:0x04fc, B:253:0x050c, B:257:0x051c, B:261:0x052c, B:262:0x052f, B:267:0x053f, B:269:0x0552, B:268:0x054d, B:265:0x0538, B:260:0x0528, B:256:0x0518, B:252:0x0508, B:248:0x04f8, B:244:0x04e8, B:240:0x04d8, B:236:0x04c8, B:232:0x04b8, B:228:0x04a2, B:224:0x048e, B:188:0x040a, B:184:0x03fa, B:180:0x03e6, B:176:0x03d2, B:172:0x03be, B:164:0x03a1, B:160:0x038d, B:156:0x0379, B:152:0x0365, B:148:0x034d, B:144:0x0338, B:57:0x01bc, B:61:0x01c9, B:65:0x01e2, B:69:0x01f6, B:73:0x0203, B:77:0x0213, B:81:0x0227, B:85:0x023b, B:89:0x024b, B:93:0x025f, B:97:0x0273, B:101:0x0287, B:100:0x0283, B:96:0x026f, B:92:0x025b, B:88:0x0247, B:84:0x0237, B:80:0x0223, B:76:0x020f, B:68:0x01f2, B:64:0x01de, B:60:0x01c5, B:16:0x0037, B:12:0x0029, B:8:0x001b), top: B:275:0x000d }] */
    public static final DiningItemWrapper getDiningItem$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, SecurityStringWrapper securityStringWrapper2, DiningItemDao_Impl diningItemDao_Impl, q9.b bVar) {
        DiningItemWrapper diningItemWrapper;
        DiningItemEntity diningItemEntity;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ItineraryItemEntity itineraryItemEntity;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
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
            int iD3 = m9.o.d(dVarD0, "meal_period");
            int iD4 = m9.o.d(dVarD0, "credit_card_guaranteed");
            int iD5 = m9.o.d(dVarD0, "allergies");
            int iD6 = m9.o.d(dVarD0, "special_request");
            int iD7 = m9.o.d(dVarD0, "dining_asset");
            int iD8 = m9.o.d(dVarD0, "dining_addons");
            int iD9 = m9.o.d(dVarD0, "specialRequests");
            int iD10 = m9.o.d(dVarD0, "allergies_list");
            int iD11 = m9.o.d(dVarD0, "prepaid");
            int iD12 = m9.o.d(dVarD0, "id");
            int iD13 = m9.o.d(dVarD0, "user_swid");
            int iD14 = m9.o.d(dVarD0, "entity_status");
            int iD15 = m9.o.d(dVarD0, "last_update");
            int iD16 = m9.o.d(dVarD0, "owner_id");
            int iD17 = m9.o.d(dVarD0, "type");
            int iD18 = m9.o.d(dVarD0, "manageable");
            int iD19 = m9.o.d(dVarD0, "start_date_time");
            int iD20 = m9.o.d(dVarD0, "end_date_time");
            int iD21 = m9.o.d(dVarD0, "party_mix");
            int iD22 = m9.o.d(dVarD0, "asset");
            int iD23 = m9.o.d(dVarD0, "links");
            int iD24 = m9.o.d(dVarD0, "facility_itinerary_id");
            int iD25 = m9.o.d(dVarD0, "facility_id");
            int iD26 = m9.o.d(dVarD0, "facility_name");
            int iD27 = m9.o.d(dVarD0, "facility_avatar_url");
            int iD28 = m9.o.d(dVarD0, "land");
            int iD29 = m9.o.d(dVarD0, "location");
            int iD30 = m9.o.d(dVarD0, "resort_area");
            int iD31 = m9.o.d(dVarD0, "resort_check_in_time");
            int iD32 = m9.o.d(dVarD0, "resort_check_out_time");
            int iD33 = m9.o.d(dVarD0, "dine_event");
            androidx.collection.a<String, Set<ItineraryGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                diningItemWrapper = null;
                if (!dVarD0.B0()) {
                    break;
                }
                iD13 = iD13;
                String strR12 = dVarD0.isNull(iD12) ? null : dVarD0.R1(iD12);
                if (strR12 != null && !aVar.containsKey(strR12)) {
                    aVar.put(strR12, new LinkedHashSet());
                    iD12 = iD12;
                }
            }
            int i21 = iD12;
            int i22 = iD13;
            dVarD0.reset();
            diningItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
            if (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9) && dVarD0.isNull(iD10) && dVarD0.isNull(iD11)) {
                    diningItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    diningItemEntity = new DiningItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    diningItemEntity.setConfirmationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    diningItemEntity.setMealPeriod(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3));
                    diningItemEntity.setCreditCardGuaranteed(((int) dVarD0.getLong(iD4)) != 0);
                    diningItemEntity.setHasAllergies(CommonTypesConverter.stringToSecurityBooleanWrapper(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5)));
                    diningItemEntity.setHasSpecialRequests(CommonTypesConverter.stringToSecurityBooleanWrapper(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6)));
                    diningItemEntity.setDiningAsset(dVarD0.isNull(iD7) ? null : dVarD0.R1(iD7));
                    diningItemEntity.setDiningAddOns(CommonTypesConverter.stringToDiningItemAddOns(dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8)));
                    diningItemEntity.setSpecialRequests(ItineraryItemConverter.stringToSpecialRequests(dVarD0.isNull(iD9) ? null : dVarD0.R1(iD9)));
                    diningItemEntity.setAllergies(ItineraryItemConverter.stringToAllergies(dVarD0.isNull(iD10) ? null : dVarD0.R1(iD10)));
                    diningItemEntity.setPrepaid(ItineraryItemConverter.fromStringToPrepaid(dVarD0.isNull(iD11) ? null : dVarD0.R1(iD11)));
                }
                if (dVarD0.isNull(i21)) {
                    i11 = i22;
                    if (dVarD0.isNull(i11)) {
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
                                                    i8 = iD21;
                                                    if (dVarD0.isNull(i8)) {
                                                        i9 = iD22;
                                                        if (dVarD0.isNull(i9)) {
                                                            i10 = iD23;
                                                            if (dVarD0.isNull(i10)) {
                                                                itineraryItemEntity = null;
                                                            }
                                                            if (dVarD0.isNull(iD24)) {
                                                                i12 = iD25;
                                                                if (dVarD0.isNull(i12)) {
                                                                    i13 = iD26;
                                                                    if (dVarD0.isNull(i13)) {
                                                                        i14 = iD27;
                                                                        if (dVarD0.isNull(i14)) {
                                                                            i15 = iD28;
                                                                            if (dVarD0.isNull(i15)) {
                                                                                i16 = iD29;
                                                                                if (dVarD0.isNull(i16)) {
                                                                                    i17 = iD30;
                                                                                    if (dVarD0.isNull(i17)) {
                                                                                        i18 = iD31;
                                                                                        if (dVarD0.isNull(i18)) {
                                                                                            i19 = iD32;
                                                                                            if (dVarD0.isNull(i19)) {
                                                                                                i20 = iD33;
                                                                                                if (!dVarD0.isNull(i20)) {
                                                                                                    itineraryFacilityItemEntity = null;
                                                                                                }
                                                                                                strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                                                                if (strR1 != null) {
                                                                                                    Object value = MapsKt.getValue(aVar, strR1);
                                                                                                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                                                                                    linkedHashSet = (Set) value;
                                                                                                } else {
                                                                                                    linkedHashSet = new LinkedHashSet<>();
                                                                                                }
                                                                                                DiningItemWrapper diningItemWrapper2 = new DiningItemWrapper();
                                                                                                diningItemWrapper2.setDiningItem(diningItemEntity);
                                                                                                diningItemWrapper2.setItineraryItem(itineraryItemEntity);
                                                                                                diningItemWrapper2.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                                                diningItemWrapper2.setGuests(linkedHashSet);
                                                                                                diningItemWrapper = diningItemWrapper2;
                                                                                            }
                                                                                            if (dVarD0.isNull(iD24)) {
                                                                                                strR2 = null;
                                                                                            } else {
                                                                                                strR2 = dVarD0.R1(iD24);
                                                                                            }
                                                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                                                            if (dVarD0.isNull(i12)) {
                                                                                                strR3 = null;
                                                                                            } else {
                                                                                                strR3 = dVarD0.R1(i12);
                                                                                            }
                                                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                                                                                            if (dVarD0.isNull(i15)) {
                                                                                                strR6 = null;
                                                                                            } else {
                                                                                                strR6 = dVarD0.R1(i15);
                                                                                            }
                                                                                            itineraryFacilityItemEntity.setLand(strR6);
                                                                                            if (dVarD0.isNull(i16)) {
                                                                                                strR7 = null;
                                                                                            } else {
                                                                                                strR7 = dVarD0.R1(i16);
                                                                                            }
                                                                                            itineraryFacilityItemEntity.setLocation(strR7);
                                                                                            if (dVarD0.isNull(i17)) {
                                                                                                strR8 = null;
                                                                                            } else {
                                                                                                strR8 = dVarD0.R1(i17);
                                                                                            }
                                                                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                                                                            if (dVarD0.isNull(i18)) {
                                                                                                strR9 = null;
                                                                                            } else {
                                                                                                strR9 = dVarD0.R1(i18);
                                                                                            }
                                                                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                                            if (dVarD0.isNull(i19)) {
                                                                                                strR10 = null;
                                                                                            } else {
                                                                                                strR10 = dVarD0.R1(i19);
                                                                                            }
                                                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                                            if (dVarD0.isNull(i20)) {
                                                                                                strR11 = null;
                                                                                            } else {
                                                                                                strR11 = dVarD0.R1(i20);
                                                                                            }
                                                                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                                            strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                                                            if (strR1 != null) {
                                                                                                Object value2 = MapsKt.getValue(aVar, strR1);
                                                                                                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                                                                                linkedHashSet = (Set) value2;
                                                                                            } else {
                                                                                                linkedHashSet = new LinkedHashSet<>();
                                                                                            }
                                                                                            DiningItemWrapper diningItemWrapper3 = new DiningItemWrapper();
                                                                                            diningItemWrapper3.setDiningItem(diningItemEntity);
                                                                                            diningItemWrapper3.setItineraryItem(itineraryItemEntity);
                                                                                            diningItemWrapper3.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                                            diningItemWrapper3.setGuests(linkedHashSet);
                                                                                            diningItemWrapper = diningItemWrapper3;
                                                                                        }
                                                                                        i20 = iD33;
                                                                                        if (dVarD0.isNull(iD24)) {
                                                                                            strR2 = null;
                                                                                        } else {
                                                                                            strR2 = dVarD0.R1(iD24);
                                                                                        }
                                                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                                                        if (dVarD0.isNull(i12)) {
                                                                                            strR3 = null;
                                                                                        } else {
                                                                                            strR3 = dVarD0.R1(i12);
                                                                                        }
                                                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                                                                                        if (dVarD0.isNull(i15)) {
                                                                                            strR6 = null;
                                                                                        } else {
                                                                                            strR6 = dVarD0.R1(i15);
                                                                                        }
                                                                                        itineraryFacilityItemEntity.setLand(strR6);
                                                                                        if (dVarD0.isNull(i16)) {
                                                                                            strR7 = null;
                                                                                        } else {
                                                                                            strR7 = dVarD0.R1(i16);
                                                                                        }
                                                                                        itineraryFacilityItemEntity.setLocation(strR7);
                                                                                        if (dVarD0.isNull(i17)) {
                                                                                            strR8 = null;
                                                                                        } else {
                                                                                            strR8 = dVarD0.R1(i17);
                                                                                        }
                                                                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                                                                        if (dVarD0.isNull(i18)) {
                                                                                            strR9 = null;
                                                                                        } else {
                                                                                            strR9 = dVarD0.R1(i18);
                                                                                        }
                                                                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                                        if (dVarD0.isNull(i19)) {
                                                                                            strR10 = null;
                                                                                        } else {
                                                                                            strR10 = dVarD0.R1(i19);
                                                                                        }
                                                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                                        if (dVarD0.isNull(i20)) {
                                                                                            strR11 = null;
                                                                                        } else {
                                                                                            strR11 = dVarD0.R1(i20);
                                                                                        }
                                                                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                                        strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                                                        if (strR1 != null) {
                                                                                            Object value3 = MapsKt.getValue(aVar, strR1);
                                                                                            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                                                                            linkedHashSet = (Set) value3;
                                                                                        } else {
                                                                                            linkedHashSet = new LinkedHashSet<>();
                                                                                        }
                                                                                        DiningItemWrapper diningItemWrapper4 = new DiningItemWrapper();
                                                                                        diningItemWrapper4.setDiningItem(diningItemEntity);
                                                                                        diningItemWrapper4.setItineraryItem(itineraryItemEntity);
                                                                                        diningItemWrapper4.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                                        diningItemWrapper4.setGuests(linkedHashSet);
                                                                                        diningItemWrapper = diningItemWrapper4;
                                                                                    }
                                                                                    i19 = iD32;
                                                                                    i20 = iD33;
                                                                                    if (dVarD0.isNull(iD24)) {
                                                                                        strR2 = null;
                                                                                    } else {
                                                                                        strR2 = dVarD0.R1(iD24);
                                                                                    }
                                                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                                                                    if (dVarD0.isNull(i12)) {
                                                                                        strR3 = null;
                                                                                    } else {
                                                                                        strR3 = dVarD0.R1(i12);
                                                                                    }
                                                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                                                                                    if (dVarD0.isNull(i15)) {
                                                                                        strR6 = null;
                                                                                    } else {
                                                                                        strR6 = dVarD0.R1(i15);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setLand(strR6);
                                                                                    if (dVarD0.isNull(i16)) {
                                                                                        strR7 = null;
                                                                                    } else {
                                                                                        strR7 = dVarD0.R1(i16);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setLocation(strR7);
                                                                                    if (dVarD0.isNull(i17)) {
                                                                                        strR8 = null;
                                                                                    } else {
                                                                                        strR8 = dVarD0.R1(i17);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                                                                    if (dVarD0.isNull(i18)) {
                                                                                        strR9 = null;
                                                                                    } else {
                                                                                        strR9 = dVarD0.R1(i18);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                                    if (dVarD0.isNull(i19)) {
                                                                                        strR10 = null;
                                                                                    } else {
                                                                                        strR10 = dVarD0.R1(i19);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                                    if (dVarD0.isNull(i20)) {
                                                                                        strR11 = null;
                                                                                    } else {
                                                                                        strR11 = dVarD0.R1(i20);
                                                                                    }
                                                                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                                    strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                                                    if (strR1 != null) {
                                                                                        Object value4 = MapsKt.getValue(aVar, strR1);
                                                                                        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                                                                        linkedHashSet = (Set) value4;
                                                                                    } else {
                                                                                        linkedHashSet = new LinkedHashSet<>();
                                                                                    }
                                                                                    DiningItemWrapper diningItemWrapper5 = new DiningItemWrapper();
                                                                                    diningItemWrapper5.setDiningItem(diningItemEntity);
                                                                                    diningItemWrapper5.setItineraryItem(itineraryItemEntity);
                                                                                    diningItemWrapper5.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                                    diningItemWrapper5.setGuests(linkedHashSet);
                                                                                    diningItemWrapper = diningItemWrapper5;
                                                                                }
                                                                                i18 = iD31;
                                                                                i19 = iD32;
                                                                                i20 = iD33;
                                                                                if (dVarD0.isNull(iD24)) {
                                                                                    strR2 = null;
                                                                                } else {
                                                                                    strR2 = dVarD0.R1(iD24);
                                                                                }
                                                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                                                                if (dVarD0.isNull(i12)) {
                                                                                    strR3 = null;
                                                                                } else {
                                                                                    strR3 = dVarD0.R1(i12);
                                                                                }
                                                                                itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                                                                                if (dVarD0.isNull(i15)) {
                                                                                    strR6 = null;
                                                                                } else {
                                                                                    strR6 = dVarD0.R1(i15);
                                                                                }
                                                                                itineraryFacilityItemEntity.setLand(strR6);
                                                                                if (dVarD0.isNull(i16)) {
                                                                                    strR7 = null;
                                                                                } else {
                                                                                    strR7 = dVarD0.R1(i16);
                                                                                }
                                                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                                                if (dVarD0.isNull(i17)) {
                                                                                    strR8 = null;
                                                                                } else {
                                                                                    strR8 = dVarD0.R1(i17);
                                                                                }
                                                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                                                if (dVarD0.isNull(i18)) {
                                                                                    strR9 = null;
                                                                                } else {
                                                                                    strR9 = dVarD0.R1(i18);
                                                                                }
                                                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                                if (dVarD0.isNull(i19)) {
                                                                                    strR10 = null;
                                                                                } else {
                                                                                    strR10 = dVarD0.R1(i19);
                                                                                }
                                                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                                if (dVarD0.isNull(i20)) {
                                                                                    strR11 = null;
                                                                                } else {
                                                                                    strR11 = dVarD0.R1(i20);
                                                                                }
                                                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                                strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                                                if (strR1 != null) {
                                                                                    Object value5 = MapsKt.getValue(aVar, strR1);
                                                                                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                                                                    linkedHashSet = (Set) value5;
                                                                                } else {
                                                                                    linkedHashSet = new LinkedHashSet<>();
                                                                                }
                                                                                DiningItemWrapper diningItemWrapper6 = new DiningItemWrapper();
                                                                                diningItemWrapper6.setDiningItem(diningItemEntity);
                                                                                diningItemWrapper6.setItineraryItem(itineraryItemEntity);
                                                                                diningItemWrapper6.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                                diningItemWrapper6.setGuests(linkedHashSet);
                                                                                diningItemWrapper = diningItemWrapper6;
                                                                            }
                                                                            i17 = iD30;
                                                                            i18 = iD31;
                                                                            i19 = iD32;
                                                                            i20 = iD33;
                                                                            if (dVarD0.isNull(iD24)) {
                                                                                strR2 = null;
                                                                            } else {
                                                                                strR2 = dVarD0.R1(iD24);
                                                                            }
                                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                                                                            if (dVarD0.isNull(i12)) {
                                                                                strR3 = null;
                                                                            } else {
                                                                                strR3 = dVarD0.R1(i12);
                                                                            }
                                                                            itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                                                                            if (dVarD0.isNull(i15)) {
                                                                                strR6 = null;
                                                                            } else {
                                                                                strR6 = dVarD0.R1(i15);
                                                                            }
                                                                            itineraryFacilityItemEntity.setLand(strR6);
                                                                            if (dVarD0.isNull(i16)) {
                                                                                strR7 = null;
                                                                            } else {
                                                                                strR7 = dVarD0.R1(i16);
                                                                            }
                                                                            itineraryFacilityItemEntity.setLocation(strR7);
                                                                            if (dVarD0.isNull(i17)) {
                                                                                strR8 = null;
                                                                            } else {
                                                                                strR8 = dVarD0.R1(i17);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                                                            if (dVarD0.isNull(i18)) {
                                                                                strR9 = null;
                                                                            } else {
                                                                                strR9 = dVarD0.R1(i18);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                            if (dVarD0.isNull(i19)) {
                                                                                strR10 = null;
                                                                            } else {
                                                                                strR10 = dVarD0.R1(i19);
                                                                            }
                                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                            if (dVarD0.isNull(i20)) {
                                                                                strR11 = null;
                                                                            } else {
                                                                                strR11 = dVarD0.R1(i20);
                                                                            }
                                                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                            strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                                            if (strR1 != null) {
                                                                                Object value6 = MapsKt.getValue(aVar, strR1);
                                                                                Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                                                                                linkedHashSet = (Set) value6;
                                                                            } else {
                                                                                linkedHashSet = new LinkedHashSet<>();
                                                                            }
                                                                            DiningItemWrapper diningItemWrapper7 = new DiningItemWrapper();
                                                                            diningItemWrapper7.setDiningItem(diningItemEntity);
                                                                            diningItemWrapper7.setItineraryItem(itineraryItemEntity);
                                                                            diningItemWrapper7.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                            diningItemWrapper7.setGuests(linkedHashSet);
                                                                            diningItemWrapper = diningItemWrapper7;
                                                                        }
                                                                        i16 = iD29;
                                                                        i17 = iD30;
                                                                        i18 = iD31;
                                                                        i19 = iD32;
                                                                        i20 = iD33;
                                                                        if (dVarD0.isNull(iD24)) {
                                                                            strR2 = null;
                                                                        } else {
                                                                            strR2 = dVarD0.R1(iD24);
                                                                        }
                                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                                                                        if (dVarD0.isNull(i12)) {
                                                                            strR3 = null;
                                                                        } else {
                                                                            strR3 = dVarD0.R1(i12);
                                                                        }
                                                                        itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                                                                        if (dVarD0.isNull(i15)) {
                                                                            strR6 = null;
                                                                        } else {
                                                                            strR6 = dVarD0.R1(i15);
                                                                        }
                                                                        itineraryFacilityItemEntity.setLand(strR6);
                                                                        if (dVarD0.isNull(i16)) {
                                                                            strR7 = null;
                                                                        } else {
                                                                            strR7 = dVarD0.R1(i16);
                                                                        }
                                                                        itineraryFacilityItemEntity.setLocation(strR7);
                                                                        if (dVarD0.isNull(i17)) {
                                                                            strR8 = null;
                                                                        } else {
                                                                            strR8 = dVarD0.R1(i17);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                                                        if (dVarD0.isNull(i18)) {
                                                                            strR9 = null;
                                                                        } else {
                                                                            strR9 = dVarD0.R1(i18);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                        if (dVarD0.isNull(i19)) {
                                                                            strR10 = null;
                                                                        } else {
                                                                            strR10 = dVarD0.R1(i19);
                                                                        }
                                                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                        if (dVarD0.isNull(i20)) {
                                                                            strR11 = null;
                                                                        } else {
                                                                            strR11 = dVarD0.R1(i20);
                                                                        }
                                                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                        strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                                        if (strR1 != null) {
                                                                            Object value7 = MapsKt.getValue(aVar, strR1);
                                                                            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                                                                            linkedHashSet = (Set) value7;
                                                                        } else {
                                                                            linkedHashSet = new LinkedHashSet<>();
                                                                        }
                                                                        DiningItemWrapper diningItemWrapper8 = new DiningItemWrapper();
                                                                        diningItemWrapper8.setDiningItem(diningItemEntity);
                                                                        diningItemWrapper8.setItineraryItem(itineraryItemEntity);
                                                                        diningItemWrapper8.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                        diningItemWrapper8.setGuests(linkedHashSet);
                                                                        diningItemWrapper = diningItemWrapper8;
                                                                    }
                                                                    i15 = iD28;
                                                                    i16 = iD29;
                                                                    i17 = iD30;
                                                                    i18 = iD31;
                                                                    i19 = iD32;
                                                                    i20 = iD33;
                                                                    if (dVarD0.isNull(iD24)) {
                                                                        strR2 = null;
                                                                    } else {
                                                                        strR2 = dVarD0.R1(iD24);
                                                                    }
                                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                                                                    if (dVarD0.isNull(i12)) {
                                                                        strR3 = null;
                                                                    } else {
                                                                        strR3 = dVarD0.R1(i12);
                                                                    }
                                                                    itineraryFacilityItemEntity = new ItineraryFacilityItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strR3));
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
                                                                    if (dVarD0.isNull(i15)) {
                                                                        strR6 = null;
                                                                    } else {
                                                                        strR6 = dVarD0.R1(i15);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLand(strR6);
                                                                    if (dVarD0.isNull(i16)) {
                                                                        strR7 = null;
                                                                    } else {
                                                                        strR7 = dVarD0.R1(i16);
                                                                    }
                                                                    itineraryFacilityItemEntity.setLocation(strR7);
                                                                    if (dVarD0.isNull(i17)) {
                                                                        strR8 = null;
                                                                    } else {
                                                                        strR8 = dVarD0.R1(i17);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                                                    if (dVarD0.isNull(i18)) {
                                                                        strR9 = null;
                                                                    } else {
                                                                        strR9 = dVarD0.R1(i18);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                    if (dVarD0.isNull(i19)) {
                                                                        strR10 = null;
                                                                    } else {
                                                                        strR10 = dVarD0.R1(i19);
                                                                    }
                                                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                    if (dVarD0.isNull(i20)) {
                                                                        strR11 = null;
                                                                    } else {
                                                                        strR11 = dVarD0.R1(i20);
                                                                    }
                                                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                    strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                                    if (strR1 != null) {
                                                                        Object value8 = MapsKt.getValue(aVar, strR1);
                                                                        Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                                                                        linkedHashSet = (Set) value8;
                                                                    } else {
                                                                        linkedHashSet = new LinkedHashSet<>();
                                                                    }
                                                                    DiningItemWrapper diningItemWrapper9 = new DiningItemWrapper();
                                                                    diningItemWrapper9.setDiningItem(diningItemEntity);
                                                                    diningItemWrapper9.setItineraryItem(itineraryItemEntity);
                                                                    diningItemWrapper9.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                    diningItemWrapper9.setGuests(linkedHashSet);
                                                                    diningItemWrapper = diningItemWrapper9;
                                                                }
                                                                i14 = iD27;
                                                                i15 = iD28;
                                                                i16 = iD29;
                                                                i17 = iD30;
                                                                i18 = iD31;
                                                                i19 = iD32;
                                                                i20 = iD33;
                                                                if (dVarD0.isNull(iD24)) {
                                                                    strR2 = null;
                                                                } else {
                                                                    strR2 = dVarD0.R1(iD24);
                                                                }
                                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper9 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper9, "stringToSecurityStringWrapper(...)");
                                                                if (dVarD0.isNull(i12)) {
                                                                    strR3 = null;
                                                                } else {
                                                                    strR3 = dVarD0.R1(i12);
                                                                }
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
                                                                if (dVarD0.isNull(i15)) {
                                                                    strR6 = null;
                                                                } else {
                                                                    strR6 = dVarD0.R1(i15);
                                                                }
                                                                itineraryFacilityItemEntity.setLand(strR6);
                                                                if (dVarD0.isNull(i16)) {
                                                                    strR7 = null;
                                                                } else {
                                                                    strR7 = dVarD0.R1(i16);
                                                                }
                                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                                if (dVarD0.isNull(i17)) {
                                                                    strR8 = null;
                                                                } else {
                                                                    strR8 = dVarD0.R1(i17);
                                                                }
                                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                                if (dVarD0.isNull(i18)) {
                                                                    strR9 = null;
                                                                } else {
                                                                    strR9 = dVarD0.R1(i18);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                                if (dVarD0.isNull(i19)) {
                                                                    strR10 = null;
                                                                } else {
                                                                    strR10 = dVarD0.R1(i19);
                                                                }
                                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                                if (dVarD0.isNull(i20)) {
                                                                    strR11 = null;
                                                                } else {
                                                                    strR11 = dVarD0.R1(i20);
                                                                }
                                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                                strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                                if (strR1 != null) {
                                                                    Object value9 = MapsKt.getValue(aVar, strR1);
                                                                    Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                                                                    linkedHashSet = (Set) value9;
                                                                } else {
                                                                    linkedHashSet = new LinkedHashSet<>();
                                                                }
                                                                DiningItemWrapper diningItemWrapper10 = new DiningItemWrapper();
                                                                diningItemWrapper10.setDiningItem(diningItemEntity);
                                                                diningItemWrapper10.setItineraryItem(itineraryItemEntity);
                                                                diningItemWrapper10.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                                diningItemWrapper10.setGuests(linkedHashSet);
                                                                diningItemWrapper = diningItemWrapper10;
                                                            } else {
                                                                i12 = iD25;
                                                            }
                                                            i13 = iD26;
                                                            i14 = iD27;
                                                            i15 = iD28;
                                                            i16 = iD29;
                                                            i17 = iD30;
                                                            i18 = iD31;
                                                            i19 = iD32;
                                                            i20 = iD33;
                                                            if (dVarD0.isNull(iD24)) {
                                                                strR2 = null;
                                                            } else {
                                                                strR2 = dVarD0.R1(iD24);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper10 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper10, "stringToSecurityStringWrapper(...)");
                                                            if (dVarD0.isNull(i12)) {
                                                                strR3 = null;
                                                            } else {
                                                                strR3 = dVarD0.R1(i12);
                                                            }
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
                                                            if (dVarD0.isNull(i15)) {
                                                                strR6 = null;
                                                            } else {
                                                                strR6 = dVarD0.R1(i15);
                                                            }
                                                            itineraryFacilityItemEntity.setLand(strR6);
                                                            if (dVarD0.isNull(i16)) {
                                                                strR7 = null;
                                                            } else {
                                                                strR7 = dVarD0.R1(i16);
                                                            }
                                                            itineraryFacilityItemEntity.setLocation(strR7);
                                                            if (dVarD0.isNull(i17)) {
                                                                strR8 = null;
                                                            } else {
                                                                strR8 = dVarD0.R1(i17);
                                                            }
                                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                                            if (dVarD0.isNull(i18)) {
                                                                strR9 = null;
                                                            } else {
                                                                strR9 = dVarD0.R1(i18);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                            if (dVarD0.isNull(i19)) {
                                                                strR10 = null;
                                                            } else {
                                                                strR10 = dVarD0.R1(i19);
                                                            }
                                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                            if (dVarD0.isNull(i20)) {
                                                                strR11 = null;
                                                            } else {
                                                                strR11 = dVarD0.R1(i20);
                                                            }
                                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                                            strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                            if (strR1 != null) {
                                                                Object value10 = MapsKt.getValue(aVar, strR1);
                                                                Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                                                                linkedHashSet = (Set) value10;
                                                            } else {
                                                                linkedHashSet = new LinkedHashSet<>();
                                                            }
                                                            DiningItemWrapper diningItemWrapper11 = new DiningItemWrapper();
                                                            diningItemWrapper11.setDiningItem(diningItemEntity);
                                                            diningItemWrapper11.setItineraryItem(itineraryItemEntity);
                                                            diningItemWrapper11.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                            diningItemWrapper11.setGuests(linkedHashSet);
                                                            diningItemWrapper = diningItemWrapper11;
                                                        }
                                                    }
                                                    i10 = iD23;
                                                }
                                                i9 = iD22;
                                                i10 = iD23;
                                            }
                                            i8 = iD21;
                                            i9 = iD22;
                                            i10 = iD23;
                                        }
                                        i7 = iD20;
                                        i8 = iD21;
                                        i9 = iD22;
                                        i10 = iD23;
                                    }
                                    i6 = iD19;
                                    i7 = iD20;
                                    i8 = iD21;
                                    i9 = iD22;
                                    i10 = iD23;
                                }
                                i5 = iD18;
                                i6 = iD19;
                                i7 = iD20;
                                i8 = iD21;
                                i9 = iD22;
                                i10 = iD23;
                            }
                            i4 = iD17;
                            i5 = iD18;
                            i6 = iD19;
                            i7 = iD20;
                            i8 = iD21;
                            i9 = iD22;
                            i10 = iD23;
                        }
                        i3 = iD16;
                        i4 = iD17;
                        i5 = iD18;
                        i6 = iD19;
                        i7 = iD20;
                        i8 = iD21;
                        i9 = iD22;
                        i10 = iD23;
                    } else {
                        i = iD14;
                    }
                    i2 = iD15;
                    i3 = iD16;
                    i4 = iD17;
                    i5 = iD18;
                    i6 = iD19;
                    i7 = iD20;
                    i8 = iD21;
                    i9 = iD22;
                    i10 = iD23;
                } else {
                    i = iD14;
                    i2 = iD15;
                    i3 = iD16;
                    i4 = iD17;
                    i5 = iD18;
                    i6 = iD19;
                    i7 = iD20;
                    i8 = iD21;
                    i9 = iD22;
                    i10 = iD23;
                    i11 = i22;
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper11 = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(i21) ? null : dVarD0.R1(i21));
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper11, "stringToSecurityStringWrapper(...)");
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper11, CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(i11) ? null : dVarD0.R1(i11)));
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(dVarD0.isNull(i) ? null : dVarD0.R1(i)));
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(dVarD0.isNull(i2) ? null : dVarD0.R1(i2)));
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(i3) ? null : dVarD0.R1(i3)));
                itineraryItemEntity.setType(dVarD0.isNull(i4) ? null : dVarD0.R1(i4));
                itineraryItemEntity.setManageable(((int) dVarD0.getLong(i5)) != 0);
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(i6) ? null : dVarD0.R1(i6)));
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(i7) ? null : dVarD0.R1(i7)));
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(dVarD0.isNull(i8) ? null : dVarD0.R1(i8)));
                itineraryItemEntity.setAsset(dVarD0.isNull(i9) ? null : dVarD0.R1(i9));
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(dVarD0.isNull(i10) ? null : dVarD0.R1(i10)));
                if (dVarD0.isNull(iD24)) {
                    i12 = iD25;
                    if (dVarD0.isNull(i12)) {
                        i13 = iD26;
                        if (dVarD0.isNull(i13)) {
                            i14 = iD27;
                            if (dVarD0.isNull(i14)) {
                                i15 = iD28;
                                if (dVarD0.isNull(i15)) {
                                    i16 = iD29;
                                    if (dVarD0.isNull(i16)) {
                                        i17 = iD30;
                                        if (dVarD0.isNull(i17)) {
                                            i18 = iD31;
                                            if (dVarD0.isNull(i18)) {
                                                i19 = iD32;
                                                if (dVarD0.isNull(i19)) {
                                                    i20 = iD33;
                                                    if (!dVarD0.isNull(i20)) {
                                                        itineraryFacilityItemEntity = null;
                                                    }
                                                    strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                    if (strR1 != null) {
                                                        Object value11 = MapsKt.getValue(aVar, strR1);
                                                        Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                                                        linkedHashSet = (Set) value11;
                                                    } else {
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    DiningItemWrapper diningItemWrapper12 = new DiningItemWrapper();
                                                    diningItemWrapper12.setDiningItem(diningItemEntity);
                                                    diningItemWrapper12.setItineraryItem(itineraryItemEntity);
                                                    diningItemWrapper12.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                    diningItemWrapper12.setGuests(linkedHashSet);
                                                    diningItemWrapper = diningItemWrapper12;
                                                }
                                                if (dVarD0.isNull(iD24)) {
                                                    strR2 = null;
                                                } else {
                                                    strR2 = dVarD0.R1(iD24);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper12 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper12, "stringToSecurityStringWrapper(...)");
                                                if (dVarD0.isNull(i12)) {
                                                    strR3 = null;
                                                } else {
                                                    strR3 = dVarD0.R1(i12);
                                                }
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
                                                if (dVarD0.isNull(i15)) {
                                                    strR6 = null;
                                                } else {
                                                    strR6 = dVarD0.R1(i15);
                                                }
                                                itineraryFacilityItemEntity.setLand(strR6);
                                                if (dVarD0.isNull(i16)) {
                                                    strR7 = null;
                                                } else {
                                                    strR7 = dVarD0.R1(i16);
                                                }
                                                itineraryFacilityItemEntity.setLocation(strR7);
                                                if (dVarD0.isNull(i17)) {
                                                    strR8 = null;
                                                } else {
                                                    strR8 = dVarD0.R1(i17);
                                                }
                                                itineraryFacilityItemEntity.setResortArea(strR8);
                                                if (dVarD0.isNull(i18)) {
                                                    strR9 = null;
                                                } else {
                                                    strR9 = dVarD0.R1(i18);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                                if (dVarD0.isNull(i19)) {
                                                    strR10 = null;
                                                } else {
                                                    strR10 = dVarD0.R1(i19);
                                                }
                                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                                if (dVarD0.isNull(i20)) {
                                                    strR11 = null;
                                                } else {
                                                    strR11 = dVarD0.R1(i20);
                                                }
                                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                                strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                                if (strR1 != null) {
                                                    Object value12 = MapsKt.getValue(aVar, strR1);
                                                    Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                                                    linkedHashSet = (Set) value12;
                                                } else {
                                                    linkedHashSet = new LinkedHashSet<>();
                                                }
                                                DiningItemWrapper diningItemWrapper13 = new DiningItemWrapper();
                                                diningItemWrapper13.setDiningItem(diningItemEntity);
                                                diningItemWrapper13.setItineraryItem(itineraryItemEntity);
                                                diningItemWrapper13.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                                diningItemWrapper13.setGuests(linkedHashSet);
                                                diningItemWrapper = diningItemWrapper13;
                                            }
                                            i20 = iD33;
                                            if (dVarD0.isNull(iD24)) {
                                                strR2 = null;
                                            } else {
                                                strR2 = dVarD0.R1(iD24);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper13 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper13, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(i12)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(i12);
                                            }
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
                                            if (dVarD0.isNull(i15)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i15);
                                            }
                                            itineraryFacilityItemEntity.setLand(strR6);
                                            if (dVarD0.isNull(i16)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i16);
                                            }
                                            itineraryFacilityItemEntity.setLocation(strR7);
                                            if (dVarD0.isNull(i17)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i17);
                                            }
                                            itineraryFacilityItemEntity.setResortArea(strR8);
                                            if (dVarD0.isNull(i18)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i18);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                            if (dVarD0.isNull(i19)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i19);
                                            }
                                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                            if (dVarD0.isNull(i20)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i20);
                                            }
                                            itineraryFacilityItemEntity.setDineEvent(strR11);
                                            strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                            if (strR1 != null) {
                                                Object value13 = MapsKt.getValue(aVar, strR1);
                                                Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                                                linkedHashSet = (Set) value13;
                                            } else {
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            DiningItemWrapper diningItemWrapper14 = new DiningItemWrapper();
                                            diningItemWrapper14.setDiningItem(diningItemEntity);
                                            diningItemWrapper14.setItineraryItem(itineraryItemEntity);
                                            diningItemWrapper14.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                            diningItemWrapper14.setGuests(linkedHashSet);
                                            diningItemWrapper = diningItemWrapper14;
                                        }
                                        i19 = iD32;
                                        i20 = iD33;
                                        if (dVarD0.isNull(iD24)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(iD24);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper14 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper14, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(i12)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(i12);
                                        }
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
                                        if (dVarD0.isNull(i15)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i15);
                                        }
                                        itineraryFacilityItemEntity.setLand(strR6);
                                        if (dVarD0.isNull(i16)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i16);
                                        }
                                        itineraryFacilityItemEntity.setLocation(strR7);
                                        if (dVarD0.isNull(i17)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i17);
                                        }
                                        itineraryFacilityItemEntity.setResortArea(strR8);
                                        if (dVarD0.isNull(i18)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i18);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                        if (dVarD0.isNull(i19)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i19);
                                        }
                                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                        if (dVarD0.isNull(i20)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i20);
                                        }
                                        itineraryFacilityItemEntity.setDineEvent(strR11);
                                        strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                        if (strR1 != null) {
                                            Object value14 = MapsKt.getValue(aVar, strR1);
                                            Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                                            linkedHashSet = (Set) value14;
                                        } else {
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        DiningItemWrapper diningItemWrapper15 = new DiningItemWrapper();
                                        diningItemWrapper15.setDiningItem(diningItemEntity);
                                        diningItemWrapper15.setItineraryItem(itineraryItemEntity);
                                        diningItemWrapper15.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                        diningItemWrapper15.setGuests(linkedHashSet);
                                        diningItemWrapper = diningItemWrapper15;
                                    }
                                    i18 = iD31;
                                    i19 = iD32;
                                    i20 = iD33;
                                    if (dVarD0.isNull(iD24)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(iD24);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper15 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper15, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(i12)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(i12);
                                    }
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
                                    if (dVarD0.isNull(i15)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i15);
                                    }
                                    itineraryFacilityItemEntity.setLand(strR6);
                                    if (dVarD0.isNull(i16)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i16);
                                    }
                                    itineraryFacilityItemEntity.setLocation(strR7);
                                    if (dVarD0.isNull(i17)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i17);
                                    }
                                    itineraryFacilityItemEntity.setResortArea(strR8);
                                    if (dVarD0.isNull(i18)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i18);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                    if (dVarD0.isNull(i19)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i19);
                                    }
                                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                    if (dVarD0.isNull(i20)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i20);
                                    }
                                    itineraryFacilityItemEntity.setDineEvent(strR11);
                                    strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                    if (strR1 != null) {
                                        Object value15 = MapsKt.getValue(aVar, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                                        linkedHashSet = (Set) value15;
                                    } else {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    DiningItemWrapper diningItemWrapper16 = new DiningItemWrapper();
                                    diningItemWrapper16.setDiningItem(diningItemEntity);
                                    diningItemWrapper16.setItineraryItem(itineraryItemEntity);
                                    diningItemWrapper16.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                    diningItemWrapper16.setGuests(linkedHashSet);
                                    diningItemWrapper = diningItemWrapper16;
                                }
                                i17 = iD30;
                                i18 = iD31;
                                i19 = iD32;
                                i20 = iD33;
                                if (dVarD0.isNull(iD24)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(iD24);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper16 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper16, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(i12)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(i12);
                                }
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
                                if (dVarD0.isNull(i15)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i15);
                                }
                                itineraryFacilityItemEntity.setLand(strR6);
                                if (dVarD0.isNull(i16)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i16);
                                }
                                itineraryFacilityItemEntity.setLocation(strR7);
                                if (dVarD0.isNull(i17)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i17);
                                }
                                itineraryFacilityItemEntity.setResortArea(strR8);
                                if (dVarD0.isNull(i18)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i18);
                                }
                                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                                if (dVarD0.isNull(i19)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i19);
                                }
                                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                                if (dVarD0.isNull(i20)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i20);
                                }
                                itineraryFacilityItemEntity.setDineEvent(strR11);
                                strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                                if (strR1 != null) {
                                    Object value16 = MapsKt.getValue(aVar, strR1);
                                    Intrinsics.checkNotNullExpressionValue(value16, "getValue(...)");
                                    linkedHashSet = (Set) value16;
                                } else {
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                DiningItemWrapper diningItemWrapper17 = new DiningItemWrapper();
                                diningItemWrapper17.setDiningItem(diningItemEntity);
                                diningItemWrapper17.setItineraryItem(itineraryItemEntity);
                                diningItemWrapper17.setItineraryFacilityItem(itineraryFacilityItemEntity);
                                diningItemWrapper17.setGuests(linkedHashSet);
                                diningItemWrapper = diningItemWrapper17;
                            }
                            i16 = iD29;
                            i17 = iD30;
                            i18 = iD31;
                            i19 = iD32;
                            i20 = iD33;
                            if (dVarD0.isNull(iD24)) {
                                strR2 = null;
                            } else {
                                strR2 = dVarD0.R1(iD24);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper17 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper17, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(i12)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(i12);
                            }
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
                            if (dVarD0.isNull(i15)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(i15);
                            }
                            itineraryFacilityItemEntity.setLand(strR6);
                            if (dVarD0.isNull(i16)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i16);
                            }
                            itineraryFacilityItemEntity.setLocation(strR7);
                            if (dVarD0.isNull(i17)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i17);
                            }
                            itineraryFacilityItemEntity.setResortArea(strR8);
                            if (dVarD0.isNull(i18)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i18);
                            }
                            itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                            if (dVarD0.isNull(i19)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i19);
                            }
                            itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                            if (dVarD0.isNull(i20)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i20);
                            }
                            itineraryFacilityItemEntity.setDineEvent(strR11);
                            strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                            if (strR1 != null) {
                                Object value17 = MapsKt.getValue(aVar, strR1);
                                Intrinsics.checkNotNullExpressionValue(value17, "getValue(...)");
                                linkedHashSet = (Set) value17;
                            } else {
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            DiningItemWrapper diningItemWrapper18 = new DiningItemWrapper();
                            diningItemWrapper18.setDiningItem(diningItemEntity);
                            diningItemWrapper18.setItineraryItem(itineraryItemEntity);
                            diningItemWrapper18.setItineraryFacilityItem(itineraryFacilityItemEntity);
                            diningItemWrapper18.setGuests(linkedHashSet);
                            diningItemWrapper = diningItemWrapper18;
                        }
                        i15 = iD28;
                        i16 = iD29;
                        i17 = iD30;
                        i18 = iD31;
                        i19 = iD32;
                        i20 = iD33;
                        if (dVarD0.isNull(iD24)) {
                            strR2 = null;
                        } else {
                            strR2 = dVarD0.R1(iD24);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper18 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper18, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(i12)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(i12);
                        }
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
                        if (dVarD0.isNull(i15)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(i15);
                        }
                        itineraryFacilityItemEntity.setLand(strR6);
                        if (dVarD0.isNull(i16)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(i16);
                        }
                        itineraryFacilityItemEntity.setLocation(strR7);
                        if (dVarD0.isNull(i17)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(i17);
                        }
                        itineraryFacilityItemEntity.setResortArea(strR8);
                        if (dVarD0.isNull(i18)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(i18);
                        }
                        itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                        if (dVarD0.isNull(i19)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(i19);
                        }
                        itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                        if (dVarD0.isNull(i20)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(i20);
                        }
                        itineraryFacilityItemEntity.setDineEvent(strR11);
                        strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                        if (strR1 != null) {
                            Object value18 = MapsKt.getValue(aVar, strR1);
                            Intrinsics.checkNotNullExpressionValue(value18, "getValue(...)");
                            linkedHashSet = (Set) value18;
                        } else {
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        DiningItemWrapper diningItemWrapper19 = new DiningItemWrapper();
                        diningItemWrapper19.setDiningItem(diningItemEntity);
                        diningItemWrapper19.setItineraryItem(itineraryItemEntity);
                        diningItemWrapper19.setItineraryFacilityItem(itineraryFacilityItemEntity);
                        diningItemWrapper19.setGuests(linkedHashSet);
                        diningItemWrapper = diningItemWrapper19;
                    }
                    i14 = iD27;
                    i15 = iD28;
                    i16 = iD29;
                    i17 = iD30;
                    i18 = iD31;
                    i19 = iD32;
                    i20 = iD33;
                    if (dVarD0.isNull(iD24)) {
                        strR2 = null;
                    } else {
                        strR2 = dVarD0.R1(iD24);
                    }
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper19 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper19, "stringToSecurityStringWrapper(...)");
                    if (dVarD0.isNull(i12)) {
                        strR3 = null;
                    } else {
                        strR3 = dVarD0.R1(i12);
                    }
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
                    if (dVarD0.isNull(i15)) {
                        strR6 = null;
                    } else {
                        strR6 = dVarD0.R1(i15);
                    }
                    itineraryFacilityItemEntity.setLand(strR6);
                    if (dVarD0.isNull(i16)) {
                        strR7 = null;
                    } else {
                        strR7 = dVarD0.R1(i16);
                    }
                    itineraryFacilityItemEntity.setLocation(strR7);
                    if (dVarD0.isNull(i17)) {
                        strR8 = null;
                    } else {
                        strR8 = dVarD0.R1(i17);
                    }
                    itineraryFacilityItemEntity.setResortArea(strR8);
                    if (dVarD0.isNull(i18)) {
                        strR9 = null;
                    } else {
                        strR9 = dVarD0.R1(i18);
                    }
                    itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                    if (dVarD0.isNull(i19)) {
                        strR10 = null;
                    } else {
                        strR10 = dVarD0.R1(i19);
                    }
                    itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                    if (dVarD0.isNull(i20)) {
                        strR11 = null;
                    } else {
                        strR11 = dVarD0.R1(i20);
                    }
                    itineraryFacilityItemEntity.setDineEvent(strR11);
                    strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                    if (strR1 != null) {
                        Object value19 = MapsKt.getValue(aVar, strR1);
                        Intrinsics.checkNotNullExpressionValue(value19, "getValue(...)");
                        linkedHashSet = (Set) value19;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    DiningItemWrapper diningItemWrapper110 = new DiningItemWrapper();
                    diningItemWrapper110.setDiningItem(diningItemEntity);
                    diningItemWrapper110.setItineraryItem(itineraryItemEntity);
                    diningItemWrapper110.setItineraryFacilityItem(itineraryFacilityItemEntity);
                    diningItemWrapper110.setGuests(linkedHashSet);
                    diningItemWrapper = diningItemWrapper110;
                } else {
                    i12 = iD25;
                }
                i13 = iD26;
                i14 = iD27;
                i15 = iD28;
                i16 = iD29;
                i17 = iD30;
                i18 = iD31;
                i19 = iD32;
                i20 = iD33;
                if (dVarD0.isNull(iD24)) {
                    strR2 = null;
                } else {
                    strR2 = dVarD0.R1(iD24);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper110 = CommonTypesConverter.stringToSecurityStringWrapper(strR2);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper110, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(i12)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(i12);
                }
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
                if (dVarD0.isNull(i15)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(i15);
                }
                itineraryFacilityItemEntity.setLand(strR6);
                if (dVarD0.isNull(i16)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i16);
                }
                itineraryFacilityItemEntity.setLocation(strR7);
                if (dVarD0.isNull(i17)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i17);
                }
                itineraryFacilityItemEntity.setResortArea(strR8);
                if (dVarD0.isNull(i18)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(i18);
                }
                itineraryFacilityItemEntity.setResortCheckInTime(strR9);
                if (dVarD0.isNull(i19)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(i19);
                }
                itineraryFacilityItemEntity.setResortCheckOutTime(strR10);
                if (dVarD0.isNull(i20)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(i20);
                }
                itineraryFacilityItemEntity.setDineEvent(strR11);
                strR1 = dVarD0.isNull(i21) ? null : dVarD0.R1(i21);
                if (strR1 != null) {
                    Object value110 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value110, "getValue(...)");
                    linkedHashSet = (Set) value110;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                DiningItemWrapper diningItemWrapper111 = new DiningItemWrapper();
                diningItemWrapper111.setDiningItem(diningItemEntity);
                diningItemWrapper111.setItineraryItem(itineraryItemEntity);
                diningItemWrapper111.setItineraryFacilityItem(itineraryFacilityItemEntity);
                diningItemWrapper111.setGuests(linkedHashSet);
                diningItemWrapper = diningItemWrapper111;
            }
            return diningItemWrapper;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertDiningItemEntity$lambda$0(DiningItemDao_Impl diningItemDao_Impl, DiningItemEntity diningItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        diningItemDao_Impl.__insertAdapterOfDiningItemEntity.insert(bVar, diningItemEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.DiningItemDao
    @Nullable
    public List<DiningItemWrapper> getAllDiningItems(@Nullable final SecurityStringWrapper swid, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM dining_item INNER JOIN itinerary_item ON itinerary_item.id = dining_item.itinerary_id INNER JOIN itinerary_facility_item ON itinerary_facility_item.facility_itinerary_id = dining_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ?";
        return (List) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.c
            public final Object invoke(Object obj) {
                return DiningItemDao_Impl.getAllDiningItems$lambda$0(str, swid, deleteStatus, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.DiningItemDao
    @Nullable
    public DiningItemWrapper getDiningItem(@Nullable final SecurityStringWrapper swid, @Nullable final SecurityStringWrapper itineraryId, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM dining_item INNER JOIN itinerary_item ON itinerary_item.id = dining_item.itinerary_id INNER JOIN itinerary_facility_item ON itinerary_facility_item.facility_itinerary_id = dining_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? AND dining_item.itinerary_id = ?";
        return (DiningItemWrapper) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.a
            public final Object invoke(Object obj) {
                return DiningItemDao_Impl.getDiningItem$lambda$0(str, swid, deleteStatus, itineraryId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.DiningItemDao
    public void insertDiningItemEntity(@Nullable final DiningItemEntity diningItemEntity) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.e
            public final Object invoke(Object obj) {
                return DiningItemDao_Impl.insertDiningItemEntity$lambda$0(this.a, diningItemEntity, (q9.b) obj);
            }
        });
    }
}
