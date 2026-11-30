package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.model.entity.DlrAccommodationEntity;
import com.disney.wdpro.itinerary_cache.model.entity.DlrResortItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.GuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.AccommodationStatusConverter;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.DlrAccommodationConverter;
import com.disney.wdpro.itinerary_cache.model.util.DlrResortConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.model.wrapper.DlrAccommodationWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.DlrResortItemWrapper;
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
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 62\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ3\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n0\bH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ-\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\n0\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\n0\bH\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u0019\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J-\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b*\u0010+J/\u0010-\u001a\u0004\u0018\u00010)2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010,\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\u0004\u0018\u00010)2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u001c028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020 028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104¨\u00067"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/DlrResortItemDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/DlrResortItemDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/wrapper/DlrAccommodationWrapper;", "_map", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "__fetchRelationshipdlrAccommodationAscomDisneyWdproItineraryCacheModelWrapperDlrAccommodationWrapper", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GuestWrapper;", "__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper", "Landroidx/collection/b0;", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;", "__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryGuestWrapper;", "__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/DlrResortItemEntity;", "resortItemEntities", "insertResorts", "(Lcom/disney/wdpro/itinerary_cache/model/entity/DlrResortItemEntity;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/DlrAccommodationEntity;", "accommodationEntities", "insertAccommodations", "(Lcom/disney/wdpro/itinerary_cache/model/entity/DlrAccommodationEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;", "deleteStatus", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/wrapper/DlrResortItemWrapper;", "getAllResortItems", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Ljava/util/List;", ItineraryCacheNewRelicUtils.ATTRIBUTE_ITINERARY_ID, "getResortItem", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/DlrResortItemWrapper;", "getClosestResortReservation", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/DlrResortItemWrapper;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfDlrResortItemEntity", "Landroidx/room/j;", "__insertAdapterOfDlrAccommodationEntity", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DlrResortItemDao_Impl implements DlrResortItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<DlrAccommodationEntity> __insertAdapterOfDlrAccommodationEntity;

    @NotNull
    private final androidx.room.j<DlrResortItemEntity> __insertAdapterOfDlrResortItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/DlrResortItemDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public DlrResortItemDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDlrResortItemEntity = new androidx.room.j<DlrResortItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.DlrResortItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `dlr_resort_item` (`itinerary_id`,`confirmation_number`,`external_confirmation_number`,`reservation_number`,`olci_eligibility`) VALUES (?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, DlrResortItemEntity entity) {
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
                statement.f(3, entity.getExternalConfirmationNumber() ? 1L : 0L);
                String strSecurityStringWrapperToString3 = CommonTypesConverter.securityStringWrapperToString(entity.getReservationNumber());
                if (strSecurityStringWrapperToString3 == null) {
                    statement.h(4);
                } else {
                    statement.U0(4, strSecurityStringWrapperToString3);
                }
                String strOlciEligibilityToString = DlrResortConverter.olciEligibilityToString(entity.getOlciEligibility());
                if (strOlciEligibilityToString == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, strOlciEligibilityToString);
                }
            }
        };
        this.__insertAdapterOfDlrAccommodationEntity = new androidx.room.j<DlrAccommodationEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.DlrResortItemDao_Impl.2
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `dlr_accommodation` (`id`,`itinerary_id`,`status`,`name`,`arrival_date_time`,`departure_date_time`,`facility_id`,`resort_area`,`room`,`stay_length`,`code`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, DlrAccommodationEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(entity.getItineraryId());
                if (strSecurityStringWrapperToString2 == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, strSecurityStringWrapperToString2);
                }
                String strItineraryItemStatusToString = AccommodationStatusConverter.ItineraryItemStatusToString(entity.getStatus());
                if (strItineraryItemStatusToString == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, strItineraryItemStatusToString);
                }
                String name = entity.getName();
                if (name == null) {
                    statement.h(4);
                } else {
                    statement.U0(4, name);
                }
                String strDateToString = CommonTypesConverter.dateToString(entity.getArrivalDateTime());
                if (strDateToString == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, strDateToString);
                }
                String strDateToString2 = CommonTypesConverter.dateToString(entity.getDepartureDateTime());
                if (strDateToString2 == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, strDateToString2);
                }
                String strSecurityStringWrapperToString3 = CommonTypesConverter.securityStringWrapperToString(entity.getFacilityId());
                if (strSecurityStringWrapperToString3 == null) {
                    statement.h(7);
                } else {
                    statement.U0(7, strSecurityStringWrapperToString3);
                }
                String resortArea = entity.getResortArea();
                if (resortArea == null) {
                    statement.h(8);
                } else {
                    statement.U0(8, resortArea);
                }
                String strSecurityDlrRoomWrapperToString = DlrAccommodationConverter.securityDlrRoomWrapperToString(entity.getRoom());
                if (strSecurityDlrRoomWrapperToString == null) {
                    statement.h(9);
                } else {
                    statement.U0(9, strSecurityDlrRoomWrapperToString);
                }
                String strStayLengthToString = DlrAccommodationConverter.stayLengthToString(entity.getStayLength());
                if (strStayLengthToString == null) {
                    statement.h(10);
                } else {
                    statement.U0(10, strStayLengthToString);
                }
                String strSecurityStringWrapperToString4 = CommonTypesConverter.securityStringWrapperToString(entity.getCode());
                if (strSecurityStringWrapperToString4 == null) {
                    statement.h(11);
                } else {
                    statement.U0(11, strSecurityStringWrapperToString4);
                }
            }
        };
    }

    private final void __fetchRelationshipdlrAccommodationAscomDisneyWdproItineraryCacheModelWrapperDlrAccommodationWrapper(final q9.b _connection, androidx.collection.a<String, Set<DlrAccommodationWrapper>> _map) {
        Set set;
        DlrAccommodationEntity dlrAccommodationEntity;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.n
                public final Object invoke(Object obj) {
                    return DlrResortItemDao_Impl.__fetchRelationshipdlrAccommodationAscomDisneyWdproItineraryCacheModelWrapperDlrAccommodationWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`itinerary_id`,`status`,`name`,`arrival_date_time`,`departure_date_time`,`facility_id`,`resort_area`,`room`,`stay_length`,`code` FROM `dlr_accommodation` WHERE `itinerary_id` IN (");
        m9.s.a(sb, setKeySet.size());
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        q9.d dVarD0 = _connection.D0(string);
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            dVarD0.U0(i2, (String) it.next());
            i2++;
        }
        try {
            int iC = m9.o.c(dVarD0, "itinerary_id");
            if (iC == -1) {
                return;
            }
            while (dVarD0.B0()) {
                String strR1 = dVarD0.isNull(iC) ? null : dVarD0.R1(iC);
                if (strR1 != null && (set = (Set) _map.get(strR1)) != null) {
                    if (dVarD0.isNull(0) && dVarD0.isNull(i) && dVarD0.isNull(2) && dVarD0.isNull(3) && dVarD0.isNull(4) && dVarD0.isNull(5) && dVarD0.isNull(6) && dVarD0.isNull(7) && dVarD0.isNull(8) && dVarD0.isNull(9) && dVarD0.isNull(10)) {
                        dlrAccommodationEntity = null;
                    } else {
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(0) ? null : dVarD0.R1(0));
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                        DlrAccommodationEntity dlrAccommodationEntity2 = new DlrAccommodationEntity(securityStringWrapperStringToSecurityStringWrapper, CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(i) ? null : dVarD0.R1(i)));
                        dlrAccommodationEntity2.setStatus(AccommodationStatusConverter.stringToItineraryItemStatus(dVarD0.isNull(2) ? null : dVarD0.R1(2)));
                        dlrAccommodationEntity2.setName(dVarD0.isNull(3) ? null : dVarD0.R1(3));
                        dlrAccommodationEntity2.setArrivalDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(4) ? null : dVarD0.R1(4)));
                        dlrAccommodationEntity2.setDepartureDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(5) ? null : dVarD0.R1(5)));
                        dlrAccommodationEntity2.setFacilityId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(6) ? null : dVarD0.R1(6)));
                        dlrAccommodationEntity2.setResortArea(dVarD0.isNull(7) ? null : dVarD0.R1(7));
                        dlrAccommodationEntity2.setRoom(DlrAccommodationConverter.stringToSecurityDlrRoomWrapper(dVarD0.isNull(8) ? null : dVarD0.R1(8)));
                        dlrAccommodationEntity2.setStayLength(DlrAccommodationConverter.stringToStayLength(dVarD0.isNull(9) ? null : dVarD0.R1(9)));
                        dlrAccommodationEntity2.setCode(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(10) ? null : dVarD0.R1(10)));
                        dlrAccommodationEntity = dlrAccommodationEntity2;
                    }
                    DlrAccommodationWrapper dlrAccommodationWrapper = new DlrAccommodationWrapper();
                    dlrAccommodationWrapper.setAccommodationEntity(dlrAccommodationEntity);
                    set.add(dlrAccommodationWrapper);
                    i = 1;
                }
            }
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipdlrAccommodationAscomDisneyWdproItineraryCacheModelWrapperDlrAccommodationWrapper$lambda$0(DlrResortItemDao_Impl dlrResortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        dlrResortItemDao_Impl.__fetchRelationshipdlrAccommodationAscomDisneyWdproItineraryCacheModelWrapperDlrAccommodationWrapper(bVar, aVar);
        return Unit.INSTANCE;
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.k
                public final Object invoke(Object obj) {
                    return DlrResortItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(DlrResortItemDao_Impl dlrResortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        dlrResortItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestIdentifierEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.s
                public final Object invoke(Object obj) {
                    return DlrResortItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(DlrResortItemDao_Impl dlrResortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        dlrResortItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestRelationshipEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.m
                public final Object invoke(Object obj) {
                    return DlrResortItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(DlrResortItemDao_Impl dlrResortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        dlrResortItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(bVar, aVar);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.o
                public final Object invoke(Object obj) {
                    return DlrResortItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(DlrResortItemDao_Impl dlrResortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        dlrResortItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<ItineraryGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.l() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.q
                public final Object invoke(Object obj) {
                    return DlrResortItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(DlrResortItemDao_Impl dlrResortItemDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        dlrResortItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:107:0x0240  */
    /* JADX WARN: Code duplicated, block: B:109:0x0245 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0257  */
    /* JADX WARN: Code duplicated, block: B:113:0x025a A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:116:0x026f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0272 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0283  */
    /* JADX WARN: Code duplicated, block: B:121:0x0286 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0297  */
    /* JADX WARN: Code duplicated, block: B:125:0x029a A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ae A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02be  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:137:0x02cd A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02de  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e1 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:144:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f5 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0306  */
    /* JADX WARN: Code duplicated, block: B:149:0x0309 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0316  */
    /* JADX WARN: Code duplicated, block: B:153:0x0319 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:157:0x032a  */
    /* JADX WARN: Code duplicated, block: B:158:0x032d A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0335 A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0345 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0351  */
    /* JADX WARN: Code duplicated, block: B:167:0x0356 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0022, B:11:0x0029, B:13:0x0030, B:14:0x00ac, B:16:0x00b4, B:21:0x00c9, B:23:0x00cf, B:25:0x00dc, B:30:0x00ec, B:32:0x00f2, B:28:0x00e5, B:19:0x00bf, B:34:0x00ff, B:35:0x0111, B:37:0x0117, B:40:0x011f, B:42:0x0125, B:44:0x012b, B:46:0x0131, B:71:0x01a1, B:73:0x01a7, B:75:0x01ad, B:77:0x01b3, B:79:0x01b9, B:81:0x01c1, B:83:0x01c9, B:85:0x01d3, B:87:0x01dd, B:89:0x01e7, B:91:0x01f1, B:93:0x01fb, B:105:0x023a, B:110:0x024a, B:114:0x025e, B:118:0x0276, B:122:0x028a, B:126:0x029e, B:130:0x02b2, B:134:0x02c1, B:138:0x02d1, B:142:0x02e5, B:146:0x02f9, B:150:0x030d, B:154:0x031d, B:155:0x0324, B:161:0x0335, B:164:0x034b, B:167:0x0356, B:163:0x0345, B:158:0x032d, B:153:0x0319, B:149:0x0309, B:145:0x02f5, B:141:0x02e1, B:137:0x02cd, B:129:0x02ae, B:125:0x029a, B:121:0x0286, B:117:0x0272, B:113:0x025a, B:109:0x0245, B:50:0x013d, B:54:0x014a, B:58:0x0163, B:62:0x0176, B:66:0x0186, B:70:0x019a, B:69:0x0196, B:65:0x0182, B:57:0x015f, B:53:0x0146, B:12:0x002d, B:8:0x001f), top: B:181:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0360  */
    /* JADX WARN: Code duplicated, block: B:174:0x0370 A[Catch: all -> 0x036e, TryCatch #1 {all -> 0x036e, blocks: (B:171:0x0364, B:175:0x0379, B:174:0x0370), top: B:183:0x0364 }] */
    public static final List getAllResortItems$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, DlrResortItemDao_Impl dlrResortItemDao_Impl, q9.b bVar) throws Throwable {
        DlrResortItemEntity dlrResortItemEntity;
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
        DlrResortItemEntity dlrResortItemEntity2;
        int i11;
        Map map;
        int i12;
        int i13;
        ItineraryItemEntity itineraryItemEntity;
        int i14;
        String strR1;
        Set<DlrAccommodationWrapper> linkedHashSet;
        int i15;
        String strR2;
        Map map2;
        Set<ItineraryGuestWrapper> linkedHashSet2;
        String strR3;
        String strR4;
        String strR5;
        String strR6;
        String strR7;
        String strR8;
        boolean z;
        String strR9;
        String strR10;
        String strR11;
        String strR12;
        String strR13;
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
            int iD3 = m9.o.d(dVarD0, "external_confirmation_number");
            int iD4 = m9.o.d(dVarD0, "reservation_number");
            int iD5 = m9.o.d(dVarD0, "olci_eligibility");
            int iD6 = m9.o.d(dVarD0, "id");
            int iD7 = m9.o.d(dVarD0, "user_swid");
            int iD8 = m9.o.d(dVarD0, "entity_status");
            int iD9 = m9.o.d(dVarD0, "last_update");
            int iD10 = m9.o.d(dVarD0, "owner_id");
            int iD11 = m9.o.d(dVarD0, "type");
            int iD12 = m9.o.d(dVarD0, "manageable");
            int iD13 = m9.o.d(dVarD0, "start_date_time");
            int iD14 = m9.o.d(dVarD0, "end_date_time");
            int iD15 = m9.o.d(dVarD0, "party_mix");
            int iD16 = m9.o.d(dVarD0, "asset");
            int iD17 = m9.o.d(dVarD0, "links");
            androidx.collection.a<String, Set<DlrAccommodationWrapper>> aVar = new androidx.collection.a<>();
            int i16 = iD12;
            Map aVar2 = new androidx.collection.a();
            while (true) {
                if (!dVarD0.B0()) {
                    break;
                }
                String strR14 = dVarD0.isNull(iD) ? null : dVarD0.R1(iD);
                if (strR14 != null && !aVar.containsKey(strR14)) {
                    aVar.put(strR14, new LinkedHashSet());
                }
                String strR15 = dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6);
                if (strR15 != null && !aVar2.containsKey(strR15)) {
                    aVar2.put(strR15, new LinkedHashSet());
                }
                iD10 = iD10;
                iD11 = iD11;
                dVarD0.close();
                throw th;
            }
            int i17 = iD10;
            int i18 = iD11;
            dVarD0.reset();
            dlrResortItemDao_Impl.__fetchRelationshipdlrAccommodationAscomDisneyWdproItineraryCacheModelWrapperDlrAccommodationWrapper(bVar, aVar);
            dlrResortItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar2);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5)) {
                    dlrResortItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    dlrResortItemEntity = new DlrResortItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    dlrResortItemEntity.setConfirmationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    dlrResortItemEntity.setExternalConfirmationNumber(((int) dVarD0.getLong(iD3)) != 0);
                    dlrResortItemEntity.setReservationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4)));
                    dlrResortItemEntity.setOlciEligibility(DlrResortConverter.stringToOlciEligibility(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5)));
                }
                if (dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9)) {
                    i = i17;
                    if (dVarD0.isNull(i)) {
                        i2 = i18;
                        if (dVarD0.isNull(i2)) {
                            i3 = iD2;
                            i4 = i16;
                            if (dVarD0.isNull(i4)) {
                                i5 = iD3;
                                i6 = iD13;
                                if (dVarD0.isNull(i6)) {
                                    i7 = iD4;
                                    i8 = iD14;
                                    if (dVarD0.isNull(i8)) {
                                        i9 = iD5;
                                        i10 = iD15;
                                        if (dVarD0.isNull(i10)) {
                                            dlrResortItemEntity2 = dlrResortItemEntity;
                                            i11 = iD16;
                                            if (dVarD0.isNull(i11)) {
                                                map = aVar2;
                                                i12 = iD17;
                                                if (dVarD0.isNull(i12)) {
                                                    i13 = i2;
                                                    itineraryItemEntity = null;
                                                    i14 = i;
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
                                                i15 = iD6;
                                                int i19 = iD;
                                                if (dVarD0.isNull(i15)) {
                                                    strR2 = null;
                                                } else {
                                                    strR2 = dVarD0.R1(i15);
                                                }
                                                if (strR2 != null) {
                                                    map2 = map;
                                                    try {
                                                        Object value2 = MapsKt.getValue(map2, strR2);
                                                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                                        linkedHashSet2 = (Set) value2;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                    }
                                                } else {
                                                    map2 = map;
                                                    linkedHashSet2 = new LinkedHashSet<>();
                                                }
                                                DlrResortItemWrapper dlrResortItemWrapper = new DlrResortItemWrapper();
                                                Map map3 = map2;
                                                dlrResortItemWrapper.setResortItem(dlrResortItemEntity2);
                                                dlrResortItemWrapper.setItineraryItem(itineraryItemEntity);
                                                dlrResortItemWrapper.setAccommodations(linkedHashSet);
                                                dlrResortItemWrapper.setGuests(linkedHashSet2);
                                                arrayList = arrayList;
                                                arrayList.add(dlrResortItemWrapper);
                                                iD15 = i10;
                                                iD7 = iD7;
                                                iD = i19;
                                                dVarD0 = dVarD0;
                                                iD5 = i9;
                                                iD14 = i8;
                                                i18 = i13;
                                                iD17 = i12;
                                                aVar2 = map3;
                                                iD4 = i7;
                                                iD13 = i6;
                                                iD16 = i11;
                                                iD3 = i5;
                                                i16 = i4;
                                                iD2 = i3;
                                                i17 = i14;
                                                iD6 = i15;
                                            }
                                            if (dVarD0.isNull(iD6)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(iD6);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(iD7)) {
                                                strR4 = null;
                                            } else {
                                                strR4 = dVarD0.R1(iD7);
                                            }
                                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                            if (dVarD0.isNull(iD8)) {
                                                strR5 = null;
                                            } else {
                                                strR5 = dVarD0.R1(iD8);
                                            }
                                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                            if (dVarD0.isNull(iD9)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(iD9);
                                            }
                                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                            if (dVarD0.isNull(i)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i);
                                            }
                                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                            if (dVarD0.isNull(i2)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i2);
                                            }
                                            itineraryItemEntity.setType(strR8);
                                            i14 = i;
                                            i13 = i2;
                                            if (((int) dVarD0.getLong(i4)) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            itineraryItemEntity.setManageable(z);
                                            if (dVarD0.isNull(i6)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i6);
                                            }
                                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                            if (dVarD0.isNull(i8)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i8);
                                            }
                                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                            if (dVarD0.isNull(i10)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i10);
                                            }
                                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                            if (dVarD0.isNull(i11)) {
                                                strR12 = null;
                                            } else {
                                                strR12 = dVarD0.R1(i11);
                                            }
                                            itineraryItemEntity.setAsset(strR12);
                                            if (dVarD0.isNull(i12)) {
                                                strR13 = null;
                                            } else {
                                                strR13 = dVarD0.R1(i12);
                                            }
                                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                            if (dVarD0.isNull(iD)) {
                                                strR1 = null;
                                            } else {
                                                strR1 = dVarD0.R1(iD);
                                            }
                                            if (strR1 != null) {
                                                Object value3 = MapsKt.getValue(aVar, strR1);
                                                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                                linkedHashSet = (Set) value3;
                                            } else {
                                                linkedHashSet = new LinkedHashSet<>();
                                            }
                                            i15 = iD6;
                                            int i110 = iD;
                                            if (dVarD0.isNull(i15)) {
                                                strR2 = null;
                                            } else {
                                                strR2 = dVarD0.R1(i15);
                                            }
                                            if (strR2 != null) {
                                                map2 = map;
                                                Object value4 = MapsKt.getValue(map2, strR2);
                                                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                                linkedHashSet2 = (Set) value4;
                                            } else {
                                                map2 = map;
                                                linkedHashSet2 = new LinkedHashSet<>();
                                            }
                                            DlrResortItemWrapper dlrResortItemWrapper2 = new DlrResortItemWrapper();
                                            Map map4 = map2;
                                            dlrResortItemWrapper2.setResortItem(dlrResortItemEntity2);
                                            dlrResortItemWrapper2.setItineraryItem(itineraryItemEntity);
                                            dlrResortItemWrapper2.setAccommodations(linkedHashSet);
                                            dlrResortItemWrapper2.setGuests(linkedHashSet2);
                                            arrayList = arrayList;
                                            arrayList.add(dlrResortItemWrapper2);
                                            iD15 = i10;
                                            iD7 = iD7;
                                            iD = i110;
                                            dVarD0 = dVarD0;
                                            iD5 = i9;
                                            iD14 = i8;
                                            i18 = i13;
                                            iD17 = i12;
                                            aVar2 = map4;
                                            iD4 = i7;
                                            iD13 = i6;
                                            iD16 = i11;
                                            iD3 = i5;
                                            i16 = i4;
                                            iD2 = i3;
                                            i17 = i14;
                                            iD6 = i15;
                                        }
                                        map = aVar2;
                                        i12 = iD17;
                                        if (dVarD0.isNull(iD6)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(iD6);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(iD7)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(iD7);
                                        }
                                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                        if (dVarD0.isNull(iD8)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(iD8);
                                        }
                                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                        if (dVarD0.isNull(iD9)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(iD9);
                                        }
                                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                        if (dVarD0.isNull(i)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i);
                                        }
                                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                        if (dVarD0.isNull(i2)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i2);
                                        }
                                        itineraryItemEntity.setType(strR8);
                                        i14 = i;
                                        i13 = i2;
                                        if (((int) dVarD0.getLong(i4)) != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        itineraryItemEntity.setManageable(z);
                                        if (dVarD0.isNull(i6)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i6);
                                        }
                                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                        if (dVarD0.isNull(i8)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i8);
                                        }
                                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                        if (dVarD0.isNull(i10)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i10);
                                        }
                                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                        if (dVarD0.isNull(i11)) {
                                            strR12 = null;
                                        } else {
                                            strR12 = dVarD0.R1(i11);
                                        }
                                        itineraryItemEntity.setAsset(strR12);
                                        if (dVarD0.isNull(i12)) {
                                            strR13 = null;
                                        } else {
                                            strR13 = dVarD0.R1(i12);
                                        }
                                        itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                        if (dVarD0.isNull(iD)) {
                                            strR1 = null;
                                        } else {
                                            strR1 = dVarD0.R1(iD);
                                        }
                                        if (strR1 != null) {
                                            Object value5 = MapsKt.getValue(aVar, strR1);
                                            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                            linkedHashSet = (Set) value5;
                                        } else {
                                            linkedHashSet = new LinkedHashSet<>();
                                        }
                                        i15 = iD6;
                                        int i111 = iD;
                                        if (dVarD0.isNull(i15)) {
                                            strR2 = null;
                                        } else {
                                            strR2 = dVarD0.R1(i15);
                                        }
                                        if (strR2 != null) {
                                            map2 = map;
                                            Object value6 = MapsKt.getValue(map2, strR2);
                                            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                                            linkedHashSet2 = (Set) value6;
                                        } else {
                                            map2 = map;
                                            linkedHashSet2 = new LinkedHashSet<>();
                                        }
                                        DlrResortItemWrapper dlrResortItemWrapper3 = new DlrResortItemWrapper();
                                        Map map5 = map2;
                                        dlrResortItemWrapper3.setResortItem(dlrResortItemEntity2);
                                        dlrResortItemWrapper3.setItineraryItem(itineraryItemEntity);
                                        dlrResortItemWrapper3.setAccommodations(linkedHashSet);
                                        dlrResortItemWrapper3.setGuests(linkedHashSet2);
                                        arrayList = arrayList;
                                        arrayList.add(dlrResortItemWrapper3);
                                        iD15 = i10;
                                        iD7 = iD7;
                                        iD = i111;
                                        dVarD0 = dVarD0;
                                        iD5 = i9;
                                        iD14 = i8;
                                        i18 = i13;
                                        iD17 = i12;
                                        aVar2 = map5;
                                        iD4 = i7;
                                        iD13 = i6;
                                        iD16 = i11;
                                        iD3 = i5;
                                        i16 = i4;
                                        iD2 = i3;
                                        i17 = i14;
                                        iD6 = i15;
                                    }
                                    dlrResortItemEntity2 = dlrResortItemEntity;
                                    i11 = iD16;
                                    map = aVar2;
                                    i12 = iD17;
                                    if (dVarD0.isNull(iD6)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(iD6);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(iD7)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(iD7);
                                    }
                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                    if (dVarD0.isNull(iD8)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(iD8);
                                    }
                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                    if (dVarD0.isNull(iD9)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(iD9);
                                    }
                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                    if (dVarD0.isNull(i)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i);
                                    }
                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                    if (dVarD0.isNull(i2)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i2);
                                    }
                                    itineraryItemEntity.setType(strR8);
                                    i14 = i;
                                    i13 = i2;
                                    if (((int) dVarD0.getLong(i4)) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    itineraryItemEntity.setManageable(z);
                                    if (dVarD0.isNull(i6)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i6);
                                    }
                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                    if (dVarD0.isNull(i8)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i8);
                                    }
                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                    if (dVarD0.isNull(i10)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i10);
                                    }
                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                    if (dVarD0.isNull(i11)) {
                                        strR12 = null;
                                    } else {
                                        strR12 = dVarD0.R1(i11);
                                    }
                                    itineraryItemEntity.setAsset(strR12);
                                    if (dVarD0.isNull(i12)) {
                                        strR13 = null;
                                    } else {
                                        strR13 = dVarD0.R1(i12);
                                    }
                                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                    if (dVarD0.isNull(iD)) {
                                        strR1 = null;
                                    } else {
                                        strR1 = dVarD0.R1(iD);
                                    }
                                    if (strR1 != null) {
                                        Object value7 = MapsKt.getValue(aVar, strR1);
                                        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                                        linkedHashSet = (Set) value7;
                                    } else {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    i15 = iD6;
                                    int i112 = iD;
                                    if (dVarD0.isNull(i15)) {
                                        strR2 = null;
                                    } else {
                                        strR2 = dVarD0.R1(i15);
                                    }
                                    if (strR2 != null) {
                                        map2 = map;
                                        Object value8 = MapsKt.getValue(map2, strR2);
                                        Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                                        linkedHashSet2 = (Set) value8;
                                    } else {
                                        map2 = map;
                                        linkedHashSet2 = new LinkedHashSet<>();
                                    }
                                    DlrResortItemWrapper dlrResortItemWrapper4 = new DlrResortItemWrapper();
                                    Map map6 = map2;
                                    dlrResortItemWrapper4.setResortItem(dlrResortItemEntity2);
                                    dlrResortItemWrapper4.setItineraryItem(itineraryItemEntity);
                                    dlrResortItemWrapper4.setAccommodations(linkedHashSet);
                                    dlrResortItemWrapper4.setGuests(linkedHashSet2);
                                    arrayList = arrayList;
                                    arrayList.add(dlrResortItemWrapper4);
                                    iD15 = i10;
                                    iD7 = iD7;
                                    iD = i112;
                                    dVarD0 = dVarD0;
                                    iD5 = i9;
                                    iD14 = i8;
                                    i18 = i13;
                                    iD17 = i12;
                                    aVar2 = map6;
                                    iD4 = i7;
                                    iD13 = i6;
                                    iD16 = i11;
                                    iD3 = i5;
                                    i16 = i4;
                                    iD2 = i3;
                                    i17 = i14;
                                    iD6 = i15;
                                }
                                i9 = iD5;
                                i10 = iD15;
                                dlrResortItemEntity2 = dlrResortItemEntity;
                                i11 = iD16;
                                map = aVar2;
                                i12 = iD17;
                                if (dVarD0.isNull(iD6)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(iD6);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(iD7)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(iD7);
                                }
                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                if (dVarD0.isNull(iD8)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(iD8);
                                }
                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                if (dVarD0.isNull(iD9)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(iD9);
                                }
                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                if (dVarD0.isNull(i)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i);
                                }
                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                if (dVarD0.isNull(i2)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i2);
                                }
                                itineraryItemEntity.setType(strR8);
                                i14 = i;
                                i13 = i2;
                                if (((int) dVarD0.getLong(i4)) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                itineraryItemEntity.setManageable(z);
                                if (dVarD0.isNull(i6)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i6);
                                }
                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                if (dVarD0.isNull(i8)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i8);
                                }
                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                if (dVarD0.isNull(i10)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i10);
                                }
                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                if (dVarD0.isNull(i11)) {
                                    strR12 = null;
                                } else {
                                    strR12 = dVarD0.R1(i11);
                                }
                                itineraryItemEntity.setAsset(strR12);
                                if (dVarD0.isNull(i12)) {
                                    strR13 = null;
                                } else {
                                    strR13 = dVarD0.R1(i12);
                                }
                                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                if (dVarD0.isNull(iD)) {
                                    strR1 = null;
                                } else {
                                    strR1 = dVarD0.R1(iD);
                                }
                                if (strR1 != null) {
                                    Object value9 = MapsKt.getValue(aVar, strR1);
                                    Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                                    linkedHashSet = (Set) value9;
                                } else {
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                i15 = iD6;
                                int i113 = iD;
                                if (dVarD0.isNull(i15)) {
                                    strR2 = null;
                                } else {
                                    strR2 = dVarD0.R1(i15);
                                }
                                if (strR2 != null) {
                                    map2 = map;
                                    Object value10 = MapsKt.getValue(map2, strR2);
                                    Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                                    linkedHashSet2 = (Set) value10;
                                } else {
                                    map2 = map;
                                    linkedHashSet2 = new LinkedHashSet<>();
                                }
                                DlrResortItemWrapper dlrResortItemWrapper5 = new DlrResortItemWrapper();
                                Map map7 = map2;
                                dlrResortItemWrapper5.setResortItem(dlrResortItemEntity2);
                                dlrResortItemWrapper5.setItineraryItem(itineraryItemEntity);
                                dlrResortItemWrapper5.setAccommodations(linkedHashSet);
                                dlrResortItemWrapper5.setGuests(linkedHashSet2);
                                arrayList = arrayList;
                                arrayList.add(dlrResortItemWrapper5);
                                iD15 = i10;
                                iD7 = iD7;
                                iD = i113;
                                dVarD0 = dVarD0;
                                iD5 = i9;
                                iD14 = i8;
                                i18 = i13;
                                iD17 = i12;
                                aVar2 = map7;
                                iD4 = i7;
                                iD13 = i6;
                                iD16 = i11;
                                iD3 = i5;
                                i16 = i4;
                                iD2 = i3;
                                i17 = i14;
                                iD6 = i15;
                            }
                            i7 = iD4;
                            i8 = iD14;
                            i9 = iD5;
                            i10 = iD15;
                            dlrResortItemEntity2 = dlrResortItemEntity;
                            i11 = iD16;
                            map = aVar2;
                            i12 = iD17;
                            if (dVarD0.isNull(iD6)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(iD6);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(iD7)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(iD7);
                            }
                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                            if (dVarD0.isNull(iD8)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(iD8);
                            }
                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                            if (dVarD0.isNull(iD9)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(iD9);
                            }
                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                            if (dVarD0.isNull(i)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i);
                            }
                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                            if (dVarD0.isNull(i2)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i2);
                            }
                            itineraryItemEntity.setType(strR8);
                            i14 = i;
                            i13 = i2;
                            if (((int) dVarD0.getLong(i4)) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            itineraryItemEntity.setManageable(z);
                            if (dVarD0.isNull(i6)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i6);
                            }
                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                            if (dVarD0.isNull(i8)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i8);
                            }
                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                            if (dVarD0.isNull(i10)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i10);
                            }
                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                            if (dVarD0.isNull(i11)) {
                                strR12 = null;
                            } else {
                                strR12 = dVarD0.R1(i11);
                            }
                            itineraryItemEntity.setAsset(strR12);
                            if (dVarD0.isNull(i12)) {
                                strR13 = null;
                            } else {
                                strR13 = dVarD0.R1(i12);
                            }
                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                            if (dVarD0.isNull(iD)) {
                                strR1 = null;
                            } else {
                                strR1 = dVarD0.R1(iD);
                            }
                            if (strR1 != null) {
                                Object value11 = MapsKt.getValue(aVar, strR1);
                                Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                                linkedHashSet = (Set) value11;
                            } else {
                                linkedHashSet = new LinkedHashSet<>();
                            }
                            i15 = iD6;
                            int i114 = iD;
                            if (dVarD0.isNull(i15)) {
                                strR2 = null;
                            } else {
                                strR2 = dVarD0.R1(i15);
                            }
                            if (strR2 != null) {
                                map2 = map;
                                Object value12 = MapsKt.getValue(map2, strR2);
                                Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                                linkedHashSet2 = (Set) value12;
                            } else {
                                map2 = map;
                                linkedHashSet2 = new LinkedHashSet<>();
                            }
                            DlrResortItemWrapper dlrResortItemWrapper6 = new DlrResortItemWrapper();
                            Map map8 = map2;
                            dlrResortItemWrapper6.setResortItem(dlrResortItemEntity2);
                            dlrResortItemWrapper6.setItineraryItem(itineraryItemEntity);
                            dlrResortItemWrapper6.setAccommodations(linkedHashSet);
                            dlrResortItemWrapper6.setGuests(linkedHashSet2);
                            arrayList = arrayList;
                            arrayList.add(dlrResortItemWrapper6);
                            iD15 = i10;
                            iD7 = iD7;
                            iD = i114;
                            dVarD0 = dVarD0;
                            iD5 = i9;
                            iD14 = i8;
                            i18 = i13;
                            iD17 = i12;
                            aVar2 = map8;
                            iD4 = i7;
                            iD13 = i6;
                            iD16 = i11;
                            iD3 = i5;
                            i16 = i4;
                            iD2 = i3;
                            i17 = i14;
                            iD6 = i15;
                        }
                    } else {
                        i3 = iD2;
                        i4 = i16;
                        i2 = i18;
                    }
                    i5 = iD3;
                    i6 = iD13;
                    i7 = iD4;
                    i8 = iD14;
                    i9 = iD5;
                    i10 = iD15;
                    dlrResortItemEntity2 = dlrResortItemEntity;
                    i11 = iD16;
                    map = aVar2;
                    i12 = iD17;
                    if (dVarD0.isNull(iD6)) {
                        strR3 = null;
                    } else {
                        strR3 = dVarD0.R1(iD6);
                    }
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                    if (dVarD0.isNull(iD7)) {
                        strR4 = null;
                    } else {
                        strR4 = dVarD0.R1(iD7);
                    }
                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                    if (dVarD0.isNull(iD8)) {
                        strR5 = null;
                    } else {
                        strR5 = dVarD0.R1(iD8);
                    }
                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                    if (dVarD0.isNull(iD9)) {
                        strR6 = null;
                    } else {
                        strR6 = dVarD0.R1(iD9);
                    }
                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                    if (dVarD0.isNull(i)) {
                        strR7 = null;
                    } else {
                        strR7 = dVarD0.R1(i);
                    }
                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                    if (dVarD0.isNull(i2)) {
                        strR8 = null;
                    } else {
                        strR8 = dVarD0.R1(i2);
                    }
                    itineraryItemEntity.setType(strR8);
                    i14 = i;
                    i13 = i2;
                    if (((int) dVarD0.getLong(i4)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    itineraryItemEntity.setManageable(z);
                    if (dVarD0.isNull(i6)) {
                        strR9 = null;
                    } else {
                        strR9 = dVarD0.R1(i6);
                    }
                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                    if (dVarD0.isNull(i8)) {
                        strR10 = null;
                    } else {
                        strR10 = dVarD0.R1(i8);
                    }
                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                    if (dVarD0.isNull(i10)) {
                        strR11 = null;
                    } else {
                        strR11 = dVarD0.R1(i10);
                    }
                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                    if (dVarD0.isNull(i11)) {
                        strR12 = null;
                    } else {
                        strR12 = dVarD0.R1(i11);
                    }
                    itineraryItemEntity.setAsset(strR12);
                    if (dVarD0.isNull(i12)) {
                        strR13 = null;
                    } else {
                        strR13 = dVarD0.R1(i12);
                    }
                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                    if (dVarD0.isNull(iD)) {
                        strR1 = null;
                    } else {
                        strR1 = dVarD0.R1(iD);
                    }
                    if (strR1 != null) {
                        Object value13 = MapsKt.getValue(aVar, strR1);
                        Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                        linkedHashSet = (Set) value13;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    i15 = iD6;
                    int i115 = iD;
                    if (dVarD0.isNull(i15)) {
                        strR2 = null;
                    } else {
                        strR2 = dVarD0.R1(i15);
                    }
                    if (strR2 != null) {
                        map2 = map;
                        Object value14 = MapsKt.getValue(map2, strR2);
                        Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                        linkedHashSet2 = (Set) value14;
                    } else {
                        map2 = map;
                        linkedHashSet2 = new LinkedHashSet<>();
                    }
                    DlrResortItemWrapper dlrResortItemWrapper7 = new DlrResortItemWrapper();
                    Map map9 = map2;
                    dlrResortItemWrapper7.setResortItem(dlrResortItemEntity2);
                    dlrResortItemWrapper7.setItineraryItem(itineraryItemEntity);
                    dlrResortItemWrapper7.setAccommodations(linkedHashSet);
                    dlrResortItemWrapper7.setGuests(linkedHashSet2);
                    arrayList = arrayList;
                    arrayList.add(dlrResortItemWrapper7);
                    iD15 = i10;
                    iD7 = iD7;
                    iD = i115;
                    dVarD0 = dVarD0;
                    iD5 = i9;
                    iD14 = i8;
                    i18 = i13;
                    iD17 = i12;
                    aVar2 = map9;
                    iD4 = i7;
                    iD13 = i6;
                    iD16 = i11;
                    iD3 = i5;
                    i16 = i4;
                    iD2 = i3;
                    i17 = i14;
                    iD6 = i15;
                } else {
                    i = i17;
                    i2 = i18;
                }
                i3 = iD2;
                i4 = i16;
                i5 = iD3;
                i6 = iD13;
                i7 = iD4;
                i8 = iD14;
                i9 = iD5;
                i10 = iD15;
                dlrResortItemEntity2 = dlrResortItemEntity;
                i11 = iD16;
                map = aVar2;
                i12 = iD17;
                if (dVarD0.isNull(iD6)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(iD6);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(iD7)) {
                    strR4 = null;
                } else {
                    strR4 = dVarD0.R1(iD7);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                if (dVarD0.isNull(iD8)) {
                    strR5 = null;
                } else {
                    strR5 = dVarD0.R1(iD8);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                if (dVarD0.isNull(iD9)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(iD9);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                if (dVarD0.isNull(i)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                if (dVarD0.isNull(i2)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i2);
                }
                itineraryItemEntity.setType(strR8);
                i14 = i;
                i13 = i2;
                if (((int) dVarD0.getLong(i4)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarD0.isNull(i6)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(i6);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                if (dVarD0.isNull(i8)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(i8);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                if (dVarD0.isNull(i10)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(i10);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                if (dVarD0.isNull(i11)) {
                    strR12 = null;
                } else {
                    strR12 = dVarD0.R1(i11);
                }
                itineraryItemEntity.setAsset(strR12);
                if (dVarD0.isNull(i12)) {
                    strR13 = null;
                } else {
                    strR13 = dVarD0.R1(i12);
                }
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                if (dVarD0.isNull(iD)) {
                    strR1 = null;
                } else {
                    strR1 = dVarD0.R1(iD);
                }
                if (strR1 != null) {
                    Object value15 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                    linkedHashSet = (Set) value15;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                i15 = iD6;
                int i116 = iD;
                if (dVarD0.isNull(i15)) {
                    strR2 = null;
                } else {
                    strR2 = dVarD0.R1(i15);
                }
                if (strR2 != null) {
                    map2 = map;
                    Object value16 = MapsKt.getValue(map2, strR2);
                    Intrinsics.checkNotNullExpressionValue(value16, "getValue(...)");
                    linkedHashSet2 = (Set) value16;
                } else {
                    map2 = map;
                    linkedHashSet2 = new LinkedHashSet<>();
                }
                DlrResortItemWrapper dlrResortItemWrapper8 = new DlrResortItemWrapper();
                Map map10 = map2;
                dlrResortItemWrapper8.setResortItem(dlrResortItemEntity2);
                dlrResortItemWrapper8.setItineraryItem(itineraryItemEntity);
                dlrResortItemWrapper8.setAccommodations(linkedHashSet);
                dlrResortItemWrapper8.setGuests(linkedHashSet2);
                arrayList = arrayList;
                arrayList.add(dlrResortItemWrapper8);
                iD15 = i10;
                iD7 = iD7;
                iD = i116;
                dVarD0 = dVarD0;
                iD5 = i9;
                iD14 = i8;
                i18 = i13;
                iD17 = i12;
                aVar2 = map10;
                iD4 = i7;
                iD13 = i6;
                iD16 = i11;
                iD3 = i5;
                i16 = i4;
                iD2 = i3;
                i17 = i14;
                iD6 = i15;
            }
            dVarD0.close();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            dVarD0 = dVarD0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x0248  */
    /* JADX WARN: Code duplicated, block: B:111:0x024d A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:114:0x025f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0262 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0275  */
    /* JADX WARN: Code duplicated, block: B:119:0x0278 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0289  */
    /* JADX WARN: Code duplicated, block: B:123:0x028c A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:126:0x029d  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a0 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b4 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:135:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:139:0x02d1 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:143:0x02e5 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f9 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:150:0x030a  */
    /* JADX WARN: Code duplicated, block: B:151:0x030d A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:154:0x031a  */
    /* JADX WARN: Code duplicated, block: B:155:0x031d A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:159:0x032e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0331 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0339 A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0345 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0354 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:171:0x035b A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0367 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00aa, B:16:0x00b2, B:21:0x00c7, B:23:0x00cd, B:25:0x00da, B:30:0x00ea, B:32:0x00f0, B:28:0x00e3, B:19:0x00bd, B:34:0x00fd, B:36:0x0110, B:39:0x0118, B:41:0x011e, B:43:0x0124, B:45:0x012a, B:70:0x0196, B:72:0x019c, B:74:0x01a2, B:76:0x01a8, B:78:0x01ae, B:80:0x01b6, B:82:0x01be, B:84:0x01c6, B:86:0x01ce, B:88:0x01d6, B:90:0x01de, B:92:0x01e8, B:107:0x0242, B:112:0x0252, B:116:0x0266, B:120:0x027c, B:124:0x0290, B:128:0x02a4, B:132:0x02b8, B:136:0x02c5, B:140:0x02d5, B:144:0x02e9, B:148:0x02fd, B:152:0x0311, B:156:0x0321, B:157:0x0328, B:163:0x0339, B:166:0x034b, B:171:0x035b, B:173:0x036c, B:172:0x0367, B:169:0x0354, B:165:0x0345, B:160:0x0331, B:155:0x031d, B:151:0x030d, B:147:0x02f9, B:143:0x02e5, B:139:0x02d1, B:131:0x02b4, B:127:0x02a0, B:123:0x028c, B:119:0x0278, B:115:0x0262, B:111:0x024d, B:49:0x0134, B:53:0x0141, B:57:0x015a, B:61:0x016b, B:65:0x017b, B:69:0x018f, B:68:0x018b, B:64:0x0177, B:56:0x0156, B:52:0x013d, B:12:0x002b, B:8:0x001d), top: B:179:0x000f }] */
    public static final DlrResortItemWrapper getClosestResortReservation$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, DlrResortItemDao_Impl dlrResortItemDao_Impl, q9.b bVar) {
        DlrResortItemWrapper dlrResortItemWrapper;
        DlrResortItemEntity dlrResortItemEntity;
        int i;
        int i2;
        DlrResortItemEntity dlrResortItemEntity2;
        int i3;
        ItineraryItemEntity itineraryItemEntity;
        String strR1;
        Set<DlrAccommodationWrapper> linkedHashSet;
        String strR2;
        Set<ItineraryGuestWrapper> linkedHashSet2;
        String strR3;
        String strR4;
        String strR5;
        String strR6;
        String strR7;
        String strR8;
        boolean z;
        String strR9;
        String strR10;
        String strR11;
        String strR12;
        String strR13;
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
            int iD3 = m9.o.d(dVarD0, "external_confirmation_number");
            int iD4 = m9.o.d(dVarD0, "reservation_number");
            int iD5 = m9.o.d(dVarD0, "olci_eligibility");
            int iD6 = m9.o.d(dVarD0, "id");
            int iD7 = m9.o.d(dVarD0, "user_swid");
            int iD8 = m9.o.d(dVarD0, "entity_status");
            int iD9 = m9.o.d(dVarD0, "last_update");
            int iD10 = m9.o.d(dVarD0, "owner_id");
            int iD11 = m9.o.d(dVarD0, "type");
            int iD12 = m9.o.d(dVarD0, "manageable");
            int iD13 = m9.o.d(dVarD0, "start_date_time");
            int iD14 = m9.o.d(dVarD0, "end_date_time");
            int iD15 = m9.o.d(dVarD0, "party_mix");
            int iD16 = m9.o.d(dVarD0, "asset");
            int iD17 = m9.o.d(dVarD0, "links");
            androidx.collection.a<String, Set<DlrAccommodationWrapper>> aVar = new androidx.collection.a<>();
            int i4 = iD12;
            androidx.collection.a aVar2 = new androidx.collection.a();
            while (true) {
                dlrResortItemWrapper = null;
                if (!dVarD0.B0()) {
                    break;
                }
                String strR14 = dVarD0.isNull(iD) ? null : dVarD0.R1(iD);
                if (strR14 != null && !aVar.containsKey(strR14)) {
                    aVar.put(strR14, new LinkedHashSet());
                }
                String strR15 = dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6);
                if (strR15 != null && !aVar2.containsKey(strR15)) {
                    aVar2.put(strR15, new LinkedHashSet());
                }
                iD10 = iD10;
                iD11 = iD11;
            }
            int i5 = iD10;
            int i6 = iD11;
            dVarD0.reset();
            dlrResortItemDao_Impl.__fetchRelationshipdlrAccommodationAscomDisneyWdproItineraryCacheModelWrapperDlrAccommodationWrapper(bVar, aVar);
            dlrResortItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar2);
            if (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5)) {
                    dlrResortItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    dlrResortItemEntity = new DlrResortItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    dlrResortItemEntity.setConfirmationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    dlrResortItemEntity.setExternalConfirmationNumber(((int) dVarD0.getLong(iD3)) != 0);
                    dlrResortItemEntity.setReservationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4)));
                    dlrResortItemEntity.setOlciEligibility(DlrResortConverter.stringToOlciEligibility(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5)));
                }
                if (dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9)) {
                    i = i5;
                    if (dVarD0.isNull(i)) {
                        i2 = i6;
                        if (dVarD0.isNull(i2)) {
                            i4 = i4;
                            if (dVarD0.isNull(i4)) {
                                iD13 = iD13;
                                if (dVarD0.isNull(iD13)) {
                                    iD14 = iD14;
                                    if (dVarD0.isNull(iD14)) {
                                        iD15 = iD15;
                                        if (dVarD0.isNull(iD15)) {
                                            dlrResortItemEntity2 = dlrResortItemEntity;
                                            i3 = iD16;
                                            if (dVarD0.isNull(i3)) {
                                                aVar2 = aVar2;
                                                iD17 = iD17;
                                                if (dVarD0.isNull(iD17)) {
                                                    itineraryItemEntity = null;
                                                } else {
                                                    if (dVarD0.isNull(iD6)) {
                                                        strR3 = null;
                                                    } else {
                                                        strR3 = dVarD0.R1(iD6);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(iD7)) {
                                                        strR4 = null;
                                                    } else {
                                                        strR4 = dVarD0.R1(iD7);
                                                    }
                                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                                    if (dVarD0.isNull(iD8)) {
                                                        strR5 = null;
                                                    } else {
                                                        strR5 = dVarD0.R1(iD8);
                                                    }
                                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                                    if (dVarD0.isNull(iD9)) {
                                                        strR6 = null;
                                                    } else {
                                                        strR6 = dVarD0.R1(iD9);
                                                    }
                                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                                    if (dVarD0.isNull(i)) {
                                                        strR7 = null;
                                                    } else {
                                                        strR7 = dVarD0.R1(i);
                                                    }
                                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                                    if (dVarD0.isNull(i2)) {
                                                        strR8 = null;
                                                    } else {
                                                        strR8 = dVarD0.R1(i2);
                                                    }
                                                    itineraryItemEntity.setType(strR8);
                                                    if (((int) dVarD0.getLong(i4)) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    itineraryItemEntity.setManageable(z);
                                                    if (dVarD0.isNull(iD13)) {
                                                        strR9 = null;
                                                    } else {
                                                        strR9 = dVarD0.R1(iD13);
                                                    }
                                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                                    if (dVarD0.isNull(iD14)) {
                                                        strR10 = null;
                                                    } else {
                                                        strR10 = dVarD0.R1(iD14);
                                                    }
                                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                                    if (dVarD0.isNull(iD15)) {
                                                        strR11 = null;
                                                    } else {
                                                        strR11 = dVarD0.R1(iD15);
                                                    }
                                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                                    if (dVarD0.isNull(i3)) {
                                                        strR12 = null;
                                                    } else {
                                                        strR12 = dVarD0.R1(i3);
                                                    }
                                                    itineraryItemEntity.setAsset(strR12);
                                                    if (dVarD0.isNull(iD17)) {
                                                        strR13 = null;
                                                    } else {
                                                        strR13 = dVarD0.R1(iD17);
                                                    }
                                                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                                }
                                            }
                                        } else {
                                            dlrResortItemEntity2 = dlrResortItemEntity;
                                            i3 = iD16;
                                        }
                                        iD17 = iD17;
                                        if (dVarD0.isNull(iD6)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(iD6);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(iD7)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(iD7);
                                        }
                                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                        if (dVarD0.isNull(iD8)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(iD8);
                                        }
                                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                        if (dVarD0.isNull(iD9)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(iD9);
                                        }
                                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                        if (dVarD0.isNull(i)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i);
                                        }
                                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                        if (dVarD0.isNull(i2)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i2);
                                        }
                                        itineraryItemEntity.setType(strR8);
                                        if (((int) dVarD0.getLong(i4)) != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        itineraryItemEntity.setManageable(z);
                                        if (dVarD0.isNull(iD13)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(iD13);
                                        }
                                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                        if (dVarD0.isNull(iD14)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(iD14);
                                        }
                                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                        if (dVarD0.isNull(iD15)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(iD15);
                                        }
                                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                        if (dVarD0.isNull(i3)) {
                                            strR12 = null;
                                        } else {
                                            strR12 = dVarD0.R1(i3);
                                        }
                                        itineraryItemEntity.setAsset(strR12);
                                        if (dVarD0.isNull(iD17)) {
                                            strR13 = null;
                                        } else {
                                            strR13 = dVarD0.R1(iD17);
                                        }
                                        itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                    }
                                }
                                aVar2 = aVar2;
                                iD15 = iD15;
                                iD17 = iD17;
                            } else {
                                iD13 = iD13;
                            }
                            iD14 = iD14;
                            aVar2 = aVar2;
                            iD15 = iD15;
                            iD17 = iD17;
                        } else {
                            iD13 = iD13;
                            iD14 = iD14;
                            aVar2 = aVar2;
                            iD15 = iD15;
                            iD17 = iD17;
                            i4 = i4;
                        }
                        dlrResortItemEntity2 = dlrResortItemEntity;
                        i3 = iD16;
                        if (dVarD0.isNull(iD6)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(iD6);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(iD7)) {
                            strR4 = null;
                        } else {
                            strR4 = dVarD0.R1(iD7);
                        }
                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                        if (dVarD0.isNull(iD8)) {
                            strR5 = null;
                        } else {
                            strR5 = dVarD0.R1(iD8);
                        }
                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                        if (dVarD0.isNull(iD9)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(iD9);
                        }
                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                        if (dVarD0.isNull(i)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(i);
                        }
                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                        if (dVarD0.isNull(i2)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(i2);
                        }
                        itineraryItemEntity.setType(strR8);
                        if (((int) dVarD0.getLong(i4)) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        itineraryItemEntity.setManageable(z);
                        if (dVarD0.isNull(iD13)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(iD13);
                        }
                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                        if (dVarD0.isNull(iD14)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(iD14);
                        }
                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                        if (dVarD0.isNull(iD15)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(iD15);
                        }
                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                        if (dVarD0.isNull(i3)) {
                            strR12 = null;
                        } else {
                            strR12 = dVarD0.R1(i3);
                        }
                        itineraryItemEntity.setAsset(strR12);
                        if (dVarD0.isNull(iD17)) {
                            strR13 = null;
                        } else {
                            strR13 = dVarD0.R1(iD17);
                        }
                        itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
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
                    strR2 = dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6);
                    if (strR2 != null) {
                        Object value2 = MapsKt.getValue(aVar2, strR2);
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        linkedHashSet2 = (Set) value2;
                    } else {
                        linkedHashSet2 = new LinkedHashSet<>();
                    }
                    DlrResortItemWrapper dlrResortItemWrapper2 = new DlrResortItemWrapper();
                    dlrResortItemWrapper2.setResortItem(dlrResortItemEntity2);
                    dlrResortItemWrapper2.setItineraryItem(itineraryItemEntity);
                    dlrResortItemWrapper2.setAccommodations(linkedHashSet);
                    dlrResortItemWrapper2.setGuests(linkedHashSet2);
                    dlrResortItemWrapper = dlrResortItemWrapper2;
                } else {
                    i = i5;
                }
                i2 = i6;
                dlrResortItemEntity2 = dlrResortItemEntity;
                i3 = iD16;
                if (dVarD0.isNull(iD6)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(iD6);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(iD7)) {
                    strR4 = null;
                } else {
                    strR4 = dVarD0.R1(iD7);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                if (dVarD0.isNull(iD8)) {
                    strR5 = null;
                } else {
                    strR5 = dVarD0.R1(iD8);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                if (dVarD0.isNull(iD9)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(iD9);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                if (dVarD0.isNull(i)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                if (dVarD0.isNull(i2)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i2);
                }
                itineraryItemEntity.setType(strR8);
                if (((int) dVarD0.getLong(i4)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarD0.isNull(iD13)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(iD13);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                if (dVarD0.isNull(iD14)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(iD14);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                if (dVarD0.isNull(iD15)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(iD15);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                if (dVarD0.isNull(i3)) {
                    strR12 = null;
                } else {
                    strR12 = dVarD0.R1(i3);
                }
                itineraryItemEntity.setAsset(strR12);
                if (dVarD0.isNull(iD17)) {
                    strR13 = null;
                } else {
                    strR13 = dVarD0.R1(iD17);
                }
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                if (dVarD0.isNull(iD)) {
                    strR1 = null;
                } else {
                    strR1 = dVarD0.R1(iD);
                }
                if (strR1 != null) {
                    Object value3 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    linkedHashSet = (Set) value3;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                strR2 = dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6);
                if (strR2 != null) {
                    Object value4 = MapsKt.getValue(aVar2, strR2);
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    linkedHashSet2 = (Set) value4;
                } else {
                    linkedHashSet2 = new LinkedHashSet<>();
                }
                DlrResortItemWrapper dlrResortItemWrapper3 = new DlrResortItemWrapper();
                dlrResortItemWrapper3.setResortItem(dlrResortItemEntity2);
                dlrResortItemWrapper3.setItineraryItem(itineraryItemEntity);
                dlrResortItemWrapper3.setAccommodations(linkedHashSet);
                dlrResortItemWrapper3.setGuests(linkedHashSet2);
                dlrResortItemWrapper = dlrResortItemWrapper3;
            }
            return dlrResortItemWrapper;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:113:0x0251  */
    /* JADX WARN: Code duplicated, block: B:115:0x0256 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0268  */
    /* JADX WARN: Code duplicated, block: B:119:0x026b A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:122:0x027e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0281 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0292  */
    /* JADX WARN: Code duplicated, block: B:127:0x0295 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:131:0x02a9 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:135:0x02bd A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:139:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:142:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:143:0x02da A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ee A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:150:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:151:0x0302 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0313  */
    /* JADX WARN: Code duplicated, block: B:155:0x0316 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0323  */
    /* JADX WARN: Code duplicated, block: B:159:0x0326 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0337  */
    /* JADX WARN: Code duplicated, block: B:164:0x033a A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0342 A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:169:0x034e A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:173:0x035d A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0364 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0370 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00b8, B:20:0x00c0, B:25:0x00d5, B:27:0x00db, B:29:0x00e8, B:34:0x00f8, B:36:0x00fe, B:32:0x00f1, B:23:0x00cb, B:38:0x010b, B:40:0x011e, B:43:0x0126, B:45:0x012c, B:47:0x0132, B:49:0x0138, B:74:0x01a4, B:76:0x01aa, B:78:0x01b0, B:80:0x01b6, B:82:0x01bc, B:84:0x01c4, B:86:0x01cc, B:88:0x01d4, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f6, B:111:0x024b, B:116:0x025b, B:120:0x026f, B:124:0x0285, B:128:0x0299, B:132:0x02ad, B:136:0x02c1, B:140:0x02ce, B:144:0x02de, B:148:0x02f2, B:152:0x0306, B:156:0x031a, B:160:0x032a, B:161:0x0331, B:167:0x0342, B:170:0x0354, B:175:0x0364, B:177:0x0375, B:176:0x0370, B:173:0x035d, B:169:0x034e, B:164:0x033a, B:159:0x0326, B:155:0x0316, B:151:0x0302, B:147:0x02ee, B:143:0x02da, B:135:0x02bd, B:131:0x02a9, B:127:0x0295, B:123:0x0281, B:119:0x026b, B:115:0x0256, B:53:0x0142, B:57:0x014f, B:61:0x0168, B:65:0x0179, B:69:0x0189, B:73:0x019d, B:72:0x0199, B:68:0x0185, B:60:0x0164, B:56:0x014b, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:183:0x000f }] */
    public static final DlrResortItemWrapper getResortItem$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, SecurityStringWrapper securityStringWrapper2, DlrResortItemDao_Impl dlrResortItemDao_Impl, q9.b bVar) {
        DlrResortItemWrapper dlrResortItemWrapper;
        DlrResortItemEntity dlrResortItemEntity;
        int i;
        int i2;
        DlrResortItemEntity dlrResortItemEntity2;
        int i3;
        ItineraryItemEntity itineraryItemEntity;
        String strR1;
        Set<DlrAccommodationWrapper> linkedHashSet;
        String strR2;
        Set<ItineraryGuestWrapper> linkedHashSet2;
        String strR3;
        String strR4;
        String strR5;
        String strR6;
        String strR7;
        String strR8;
        boolean z;
        String strR9;
        String strR10;
        String strR11;
        String strR12;
        String strR13;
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
            int iD3 = m9.o.d(dVarD0, "external_confirmation_number");
            int iD4 = m9.o.d(dVarD0, "reservation_number");
            int iD5 = m9.o.d(dVarD0, "olci_eligibility");
            int iD6 = m9.o.d(dVarD0, "id");
            int iD7 = m9.o.d(dVarD0, "user_swid");
            int iD8 = m9.o.d(dVarD0, "entity_status");
            int iD9 = m9.o.d(dVarD0, "last_update");
            int iD10 = m9.o.d(dVarD0, "owner_id");
            int iD11 = m9.o.d(dVarD0, "type");
            int iD12 = m9.o.d(dVarD0, "manageable");
            int iD13 = m9.o.d(dVarD0, "start_date_time");
            int iD14 = m9.o.d(dVarD0, "end_date_time");
            int iD15 = m9.o.d(dVarD0, "party_mix");
            int iD16 = m9.o.d(dVarD0, "asset");
            int iD17 = m9.o.d(dVarD0, "links");
            androidx.collection.a<String, Set<DlrAccommodationWrapper>> aVar = new androidx.collection.a<>();
            int i4 = iD12;
            androidx.collection.a aVar2 = new androidx.collection.a();
            while (true) {
                dlrResortItemWrapper = null;
                if (!dVarD0.B0()) {
                    break;
                }
                String strR14 = dVarD0.isNull(iD) ? null : dVarD0.R1(iD);
                if (strR14 != null && !aVar.containsKey(strR14)) {
                    aVar.put(strR14, new LinkedHashSet());
                }
                String strR15 = dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6);
                if (strR15 != null && !aVar2.containsKey(strR15)) {
                    aVar2.put(strR15, new LinkedHashSet());
                }
                iD10 = iD10;
                iD11 = iD11;
            }
            int i5 = iD10;
            int i6 = iD11;
            dVarD0.reset();
            dlrResortItemDao_Impl.__fetchRelationshipdlrAccommodationAscomDisneyWdproItineraryCacheModelWrapperDlrAccommodationWrapper(bVar, aVar);
            dlrResortItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar2);
            if (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5)) {
                    dlrResortItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    dlrResortItemEntity = new DlrResortItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    dlrResortItemEntity.setConfirmationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    dlrResortItemEntity.setExternalConfirmationNumber(((int) dVarD0.getLong(iD3)) != 0);
                    dlrResortItemEntity.setReservationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4)));
                    dlrResortItemEntity.setOlciEligibility(DlrResortConverter.stringToOlciEligibility(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5)));
                }
                if (dVarD0.isNull(iD6) && dVarD0.isNull(iD7) && dVarD0.isNull(iD8) && dVarD0.isNull(iD9)) {
                    i = i5;
                    if (dVarD0.isNull(i)) {
                        i2 = i6;
                        if (dVarD0.isNull(i2)) {
                            i4 = i4;
                            if (dVarD0.isNull(i4)) {
                                iD13 = iD13;
                                if (dVarD0.isNull(iD13)) {
                                    iD14 = iD14;
                                    if (dVarD0.isNull(iD14)) {
                                        iD15 = iD15;
                                        if (dVarD0.isNull(iD15)) {
                                            dlrResortItemEntity2 = dlrResortItemEntity;
                                            i3 = iD16;
                                            if (dVarD0.isNull(i3)) {
                                                aVar2 = aVar2;
                                                iD17 = iD17;
                                                if (dVarD0.isNull(iD17)) {
                                                    itineraryItemEntity = null;
                                                } else {
                                                    if (dVarD0.isNull(iD6)) {
                                                        strR3 = null;
                                                    } else {
                                                        strR3 = dVarD0.R1(iD6);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(iD7)) {
                                                        strR4 = null;
                                                    } else {
                                                        strR4 = dVarD0.R1(iD7);
                                                    }
                                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                                    if (dVarD0.isNull(iD8)) {
                                                        strR5 = null;
                                                    } else {
                                                        strR5 = dVarD0.R1(iD8);
                                                    }
                                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                                    if (dVarD0.isNull(iD9)) {
                                                        strR6 = null;
                                                    } else {
                                                        strR6 = dVarD0.R1(iD9);
                                                    }
                                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                                    if (dVarD0.isNull(i)) {
                                                        strR7 = null;
                                                    } else {
                                                        strR7 = dVarD0.R1(i);
                                                    }
                                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                                    if (dVarD0.isNull(i2)) {
                                                        strR8 = null;
                                                    } else {
                                                        strR8 = dVarD0.R1(i2);
                                                    }
                                                    itineraryItemEntity.setType(strR8);
                                                    if (((int) dVarD0.getLong(i4)) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    itineraryItemEntity.setManageable(z);
                                                    if (dVarD0.isNull(iD13)) {
                                                        strR9 = null;
                                                    } else {
                                                        strR9 = dVarD0.R1(iD13);
                                                    }
                                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                                    if (dVarD0.isNull(iD14)) {
                                                        strR10 = null;
                                                    } else {
                                                        strR10 = dVarD0.R1(iD14);
                                                    }
                                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                                    if (dVarD0.isNull(iD15)) {
                                                        strR11 = null;
                                                    } else {
                                                        strR11 = dVarD0.R1(iD15);
                                                    }
                                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                                    if (dVarD0.isNull(i3)) {
                                                        strR12 = null;
                                                    } else {
                                                        strR12 = dVarD0.R1(i3);
                                                    }
                                                    itineraryItemEntity.setAsset(strR12);
                                                    if (dVarD0.isNull(iD17)) {
                                                        strR13 = null;
                                                    } else {
                                                        strR13 = dVarD0.R1(iD17);
                                                    }
                                                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                                }
                                            }
                                        }
                                        iD17 = iD17;
                                        if (dVarD0.isNull(iD6)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(iD6);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(iD7)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(iD7);
                                        }
                                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                        if (dVarD0.isNull(iD8)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(iD8);
                                        }
                                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                        if (dVarD0.isNull(iD9)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(iD9);
                                        }
                                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                        if (dVarD0.isNull(i)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i);
                                        }
                                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                        if (dVarD0.isNull(i2)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i2);
                                        }
                                        itineraryItemEntity.setType(strR8);
                                        if (((int) dVarD0.getLong(i4)) != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        itineraryItemEntity.setManageable(z);
                                        if (dVarD0.isNull(iD13)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(iD13);
                                        }
                                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                        if (dVarD0.isNull(iD14)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(iD14);
                                        }
                                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                        if (dVarD0.isNull(iD15)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(iD15);
                                        }
                                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                        if (dVarD0.isNull(i3)) {
                                            strR12 = null;
                                        } else {
                                            strR12 = dVarD0.R1(i3);
                                        }
                                        itineraryItemEntity.setAsset(strR12);
                                        if (dVarD0.isNull(iD17)) {
                                            strR13 = null;
                                        } else {
                                            strR13 = dVarD0.R1(iD17);
                                        }
                                        itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                    }
                                    dlrResortItemEntity2 = dlrResortItemEntity;
                                    i3 = iD16;
                                    iD17 = iD17;
                                    if (dVarD0.isNull(iD6)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(iD6);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(iD7)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(iD7);
                                    }
                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                    if (dVarD0.isNull(iD8)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(iD8);
                                    }
                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                    if (dVarD0.isNull(iD9)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(iD9);
                                    }
                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                    if (dVarD0.isNull(i)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i);
                                    }
                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                    if (dVarD0.isNull(i2)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i2);
                                    }
                                    itineraryItemEntity.setType(strR8);
                                    if (((int) dVarD0.getLong(i4)) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    itineraryItemEntity.setManageable(z);
                                    if (dVarD0.isNull(iD13)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(iD13);
                                    }
                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                    if (dVarD0.isNull(iD14)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(iD14);
                                    }
                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                    if (dVarD0.isNull(iD15)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(iD15);
                                    }
                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                    if (dVarD0.isNull(i3)) {
                                        strR12 = null;
                                    } else {
                                        strR12 = dVarD0.R1(i3);
                                    }
                                    itineraryItemEntity.setAsset(strR12);
                                    if (dVarD0.isNull(iD17)) {
                                        strR13 = null;
                                    } else {
                                        strR13 = dVarD0.R1(iD17);
                                    }
                                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                }
                                iD15 = iD15;
                                dlrResortItemEntity2 = dlrResortItemEntity;
                                i3 = iD16;
                                iD17 = iD17;
                                if (dVarD0.isNull(iD6)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(iD6);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(iD7)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(iD7);
                                }
                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                if (dVarD0.isNull(iD8)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(iD8);
                                }
                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                if (dVarD0.isNull(iD9)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(iD9);
                                }
                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                if (dVarD0.isNull(i)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i);
                                }
                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                if (dVarD0.isNull(i2)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i2);
                                }
                                itineraryItemEntity.setType(strR8);
                                if (((int) dVarD0.getLong(i4)) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                itineraryItemEntity.setManageable(z);
                                if (dVarD0.isNull(iD13)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(iD13);
                                }
                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                if (dVarD0.isNull(iD14)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(iD14);
                                }
                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                if (dVarD0.isNull(iD15)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(iD15);
                                }
                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                if (dVarD0.isNull(i3)) {
                                    strR12 = null;
                                } else {
                                    strR12 = dVarD0.R1(i3);
                                }
                                itineraryItemEntity.setAsset(strR12);
                                if (dVarD0.isNull(iD17)) {
                                    strR13 = null;
                                } else {
                                    strR13 = dVarD0.R1(iD17);
                                }
                                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                            } else {
                                iD13 = iD13;
                            }
                            iD14 = iD14;
                            iD15 = iD15;
                            dlrResortItemEntity2 = dlrResortItemEntity;
                            i3 = iD16;
                            iD17 = iD17;
                            if (dVarD0.isNull(iD6)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(iD6);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(iD7)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(iD7);
                            }
                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                            if (dVarD0.isNull(iD8)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(iD8);
                            }
                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                            if (dVarD0.isNull(iD9)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(iD9);
                            }
                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                            if (dVarD0.isNull(i)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i);
                            }
                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                            if (dVarD0.isNull(i2)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i2);
                            }
                            itineraryItemEntity.setType(strR8);
                            if (((int) dVarD0.getLong(i4)) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            itineraryItemEntity.setManageable(z);
                            if (dVarD0.isNull(iD13)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(iD13);
                            }
                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                            if (dVarD0.isNull(iD14)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(iD14);
                            }
                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                            if (dVarD0.isNull(iD15)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(iD15);
                            }
                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                            if (dVarD0.isNull(i3)) {
                                strR12 = null;
                            } else {
                                strR12 = dVarD0.R1(i3);
                            }
                            itineraryItemEntity.setAsset(strR12);
                            if (dVarD0.isNull(iD17)) {
                                strR13 = null;
                            } else {
                                strR13 = dVarD0.R1(iD17);
                            }
                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                        } else {
                            iD13 = iD13;
                            iD14 = iD14;
                            iD15 = iD15;
                            aVar2 = aVar2;
                            iD17 = iD17;
                            i4 = i4;
                            dlrResortItemEntity2 = dlrResortItemEntity;
                            i3 = iD16;
                            if (dVarD0.isNull(iD6)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(iD6);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(iD7)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(iD7);
                            }
                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                            if (dVarD0.isNull(iD8)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(iD8);
                            }
                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                            if (dVarD0.isNull(iD9)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(iD9);
                            }
                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                            if (dVarD0.isNull(i)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i);
                            }
                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                            if (dVarD0.isNull(i2)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i2);
                            }
                            itineraryItemEntity.setType(strR8);
                            if (((int) dVarD0.getLong(i4)) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            itineraryItemEntity.setManageable(z);
                            if (dVarD0.isNull(iD13)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(iD13);
                            }
                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                            if (dVarD0.isNull(iD14)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(iD14);
                            }
                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                            if (dVarD0.isNull(iD15)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(iD15);
                            }
                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                            if (dVarD0.isNull(i3)) {
                                strR12 = null;
                            } else {
                                strR12 = dVarD0.R1(i3);
                            }
                            itineraryItemEntity.setAsset(strR12);
                            if (dVarD0.isNull(iD17)) {
                                strR13 = null;
                            } else {
                                strR13 = dVarD0.R1(iD17);
                            }
                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                        }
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
                    strR2 = dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6);
                    if (strR2 != null) {
                        Object value2 = MapsKt.getValue(aVar2, strR2);
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        linkedHashSet2 = (Set) value2;
                    } else {
                        linkedHashSet2 = new LinkedHashSet<>();
                    }
                    DlrResortItemWrapper dlrResortItemWrapper2 = new DlrResortItemWrapper();
                    dlrResortItemWrapper2.setResortItem(dlrResortItemEntity2);
                    dlrResortItemWrapper2.setItineraryItem(itineraryItemEntity);
                    dlrResortItemWrapper2.setAccommodations(linkedHashSet);
                    dlrResortItemWrapper2.setGuests(linkedHashSet2);
                    dlrResortItemWrapper = dlrResortItemWrapper2;
                } else {
                    i = i5;
                }
                i2 = i6;
                dlrResortItemEntity2 = dlrResortItemEntity;
                i3 = iD16;
                if (dVarD0.isNull(iD6)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(iD6);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(iD7)) {
                    strR4 = null;
                } else {
                    strR4 = dVarD0.R1(iD7);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                if (dVarD0.isNull(iD8)) {
                    strR5 = null;
                } else {
                    strR5 = dVarD0.R1(iD8);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                if (dVarD0.isNull(iD9)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(iD9);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                if (dVarD0.isNull(i)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                if (dVarD0.isNull(i2)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i2);
                }
                itineraryItemEntity.setType(strR8);
                if (((int) dVarD0.getLong(i4)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarD0.isNull(iD13)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(iD13);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                if (dVarD0.isNull(iD14)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(iD14);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                if (dVarD0.isNull(iD15)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(iD15);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                if (dVarD0.isNull(i3)) {
                    strR12 = null;
                } else {
                    strR12 = dVarD0.R1(i3);
                }
                itineraryItemEntity.setAsset(strR12);
                if (dVarD0.isNull(iD17)) {
                    strR13 = null;
                } else {
                    strR13 = dVarD0.R1(iD17);
                }
                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                if (dVarD0.isNull(iD)) {
                    strR1 = null;
                } else {
                    strR1 = dVarD0.R1(iD);
                }
                if (strR1 != null) {
                    Object value3 = MapsKt.getValue(aVar, strR1);
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    linkedHashSet = (Set) value3;
                } else {
                    linkedHashSet = new LinkedHashSet<>();
                }
                strR2 = dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6);
                if (strR2 != null) {
                    Object value4 = MapsKt.getValue(aVar2, strR2);
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    linkedHashSet2 = (Set) value4;
                } else {
                    linkedHashSet2 = new LinkedHashSet<>();
                }
                DlrResortItemWrapper dlrResortItemWrapper3 = new DlrResortItemWrapper();
                dlrResortItemWrapper3.setResortItem(dlrResortItemEntity2);
                dlrResortItemWrapper3.setItineraryItem(itineraryItemEntity);
                dlrResortItemWrapper3.setAccommodations(linkedHashSet);
                dlrResortItemWrapper3.setGuests(linkedHashSet2);
                dlrResortItemWrapper = dlrResortItemWrapper3;
            }
            return dlrResortItemWrapper;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertAccommodations$lambda$0(DlrResortItemDao_Impl dlrResortItemDao_Impl, DlrAccommodationEntity dlrAccommodationEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        dlrResortItemDao_Impl.__insertAdapterOfDlrAccommodationEntity.insert(bVar, dlrAccommodationEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertResorts$lambda$0(DlrResortItemDao_Impl dlrResortItemDao_Impl, DlrResortItemEntity dlrResortItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        dlrResortItemDao_Impl.__insertAdapterOfDlrResortItemEntity.insert(bVar, dlrResortItemEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.DlrResortItemDao
    @Nullable
    public List<DlrResortItemWrapper> getAllResortItems(@Nullable final SecurityStringWrapper swid, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM dlr_resort_item INNER JOIN itinerary_item ON itinerary_item.id = dlr_resort_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? ORDER BY itinerary_item.start_date_time";
        return (List) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.p
            public final Object invoke(Object obj) {
                return DlrResortItemDao_Impl.getAllResortItems$lambda$0(str, swid, deleteStatus, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.DlrResortItemDao
    @Nullable
    public DlrResortItemWrapper getClosestResortReservation(@Nullable final SecurityStringWrapper swid, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM dlr_resort_item INNER JOIN itinerary_item ON itinerary_item.id = dlr_resort_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? ORDER BY itinerary_item.start_date_time LIMIT 1";
        return (DlrResortItemWrapper) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.j
            public final Object invoke(Object obj) {
                return DlrResortItemDao_Impl.getClosestResortReservation$lambda$0(str, swid, deleteStatus, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.DlrResortItemDao
    @Nullable
    public DlrResortItemWrapper getResortItem(@Nullable final SecurityStringWrapper swid, @Nullable final SecurityStringWrapper itineraryId, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM dlr_resort_item INNER JOIN itinerary_item ON itinerary_item.id = dlr_resort_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? AND dlr_resort_item.itinerary_id = ?";
        return (DlrResortItemWrapper) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.i
            public final Object invoke(Object obj) {
                return DlrResortItemDao_Impl.getResortItem$lambda$0(str, swid, deleteStatus, itineraryId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.DlrResortItemDao
    public void insertAccommodations(@Nullable final DlrAccommodationEntity accommodationEntities) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.l
            public final Object invoke(Object obj) {
                return DlrResortItemDao_Impl.insertAccommodations$lambda$0(this.a, accommodationEntities, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.DlrResortItemDao
    public void insertResorts(@Nullable final DlrResortItemEntity resortItemEntities) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.r
            public final Object invoke(Object obj) {
                return DlrResortItemDao_Impl.insertResorts$lambda$0(this.a, resortItemEntities, (q9.b) obj);
            }
        });
    }
}
