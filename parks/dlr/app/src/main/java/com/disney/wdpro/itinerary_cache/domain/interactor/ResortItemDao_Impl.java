package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.model.entity.AccommodationEntity;
import com.disney.wdpro.itinerary_cache.model.entity.AccommodationGuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.AccommodationGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.GuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ResortItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.AccommodationConverter;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.model.util.ResortConverter;
import com.disney.wdpro.itinerary_cache.model.wrapper.AccommodationGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.AccommodationWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ResortItemWrapper;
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
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ3\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\n0\bH\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ-\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\n0\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u0017J3\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n0\bH\u0002¢\u0006\u0004\b\u001f\u0010\u000fJ\u0019\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b.\u0010/J-\u00106\u001a\f\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u0001042\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b6\u00107J/\u00109\u001a\u0004\u0018\u0001052\b\u00101\u001a\u0004\u0018\u0001002\b\u00108\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020 0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020$0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020(0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00150<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010>¨\u0006C"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/ResortItemDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ResortItemDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "_map", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity", "(Lq9/b;Landroidx/collection/a;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/GuestWrapper;", "__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper", "Landroidx/collection/b0;", "Lcom/disney/wdpro/itinerary_cache/model/entity/AccommodationGuestRoleEntity;", "__fetchRelationshipaccommodationGuestRoleAscomDisneyWdproItineraryCacheModelEntityAccommodationGuestRoleEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/AccommodationGuestWrapper;", "__fetchRelationshipaccommodationGuestAscomDisneyWdproItineraryCacheModelWrapperAccommodationGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/AccommodationWrapper;", "__fetchRelationshipaccommodationAscomDisneyWdproItineraryCacheModelWrapperAccommodationWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryGuestRoleEntity;", "__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity", "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ItineraryGuestWrapper;", "__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper", "Lcom/disney/wdpro/itinerary_cache/model/entity/ResortItemEntity;", "resortItemEntities", "insertResorts", "(Lcom/disney/wdpro/itinerary_cache/model/entity/ResortItemEntity;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/AccommodationEntity;", "accommodationEntities", "insertAccommodations", "(Lcom/disney/wdpro/itinerary_cache/model/entity/AccommodationEntity;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/AccommodationGuestEntity;", "accommodationGuestEntities", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "insertAccommodationGuest", "(Lcom/disney/wdpro/itinerary_cache/model/entity/AccommodationGuestEntity;)J", "accommodationGuestRoleEntities", "insertAccommodationGuestRoles", "(Lcom/disney/wdpro/itinerary_cache/model/entity/AccommodationGuestRoleEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;", "deleteStatus", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/model/wrapper/ResortItemWrapper;", "getAllResortItems", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Ljava/util/List;", ItineraryCacheNewRelicUtils.ATTRIBUTE_ITINERARY_ID, "getResortItem", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/model/entity/EntityStatus;)Lcom/disney/wdpro/itinerary_cache/model/wrapper/ResortItemWrapper;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfResortItemEntity", "Landroidx/room/j;", "__insertAdapterOfAccommodationEntity", "__insertAdapterOfAccommodationGuestEntity", "__insertAdapterOfAccommodationGuestRoleEntity", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortItemDao_Impl implements ResortItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<AccommodationEntity> __insertAdapterOfAccommodationEntity;

    @NotNull
    private final androidx.room.j<AccommodationGuestEntity> __insertAdapterOfAccommodationGuestEntity;

    @NotNull
    private final androidx.room.j<AccommodationGuestRoleEntity> __insertAdapterOfAccommodationGuestRoleEntity;

    @NotNull
    private final androidx.room.j<ResortItemEntity> __insertAdapterOfResortItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/ResortItemDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ResortItemDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfResortItemEntity = new androidx.room.j<ResortItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `resort_item` (`itinerary_id`,`confirmation_number`,`reservation_number`,`travel_plan_id`,`status`,`olci_eligibility`,`waterpark_access_eligible`) VALUES (?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, ResortItemEntity entity) {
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
                String strSecurityStringWrapperToString3 = CommonTypesConverter.securityStringWrapperToString(entity.getReservationNumber());
                if (strSecurityStringWrapperToString3 == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, strSecurityStringWrapperToString3);
                }
                String strSecurityStringWrapperToString4 = CommonTypesConverter.securityStringWrapperToString(entity.getTravelPlanId());
                if (strSecurityStringWrapperToString4 == null) {
                    statement.h(4);
                } else {
                    statement.U0(4, strSecurityStringWrapperToString4);
                }
                String status = entity.getStatus();
                if (status == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, status);
                }
                String strOlciEligibilityToString = ResortConverter.olciEligibilityToString(entity.getOlciEligibility());
                if (strOlciEligibilityToString == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, strOlciEligibilityToString);
                }
                statement.f(7, entity.isWaterparkAccessEligible() ? 1L : 0L);
            }
        };
        this.__insertAdapterOfAccommodationEntity = new androidx.room.j<AccommodationEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao_Impl.2
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `accommodation` (`id`,`itinerary_id`,`resort_check_in_time`,`resort_check_out_time`,`status`,`name`,`arrival_date_time`,`departure_date_time`,`facility_id`,`resort_area`,`room`,`package_entitlement`,`party_mix`,`code`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, AccommodationEntity entity) {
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
                String resortCheckInTime = entity.getResortCheckInTime();
                if (resortCheckInTime == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, resortCheckInTime);
                }
                String resortCheckOutTime = entity.getResortCheckOutTime();
                if (resortCheckOutTime == null) {
                    statement.h(4);
                } else {
                    statement.U0(4, resortCheckOutTime);
                }
                String status = entity.getStatus();
                if (status == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, status);
                }
                String name = entity.getName();
                if (name == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, name);
                }
                String strDateToString = CommonTypesConverter.dateToString(entity.getArrivalDateTime());
                if (strDateToString == null) {
                    statement.h(7);
                } else {
                    statement.U0(7, strDateToString);
                }
                String strDateToString2 = CommonTypesConverter.dateToString(entity.getDepartureDateTime());
                if (strDateToString2 == null) {
                    statement.h(8);
                } else {
                    statement.U0(8, strDateToString2);
                }
                String strSecurityStringWrapperToString3 = CommonTypesConverter.securityStringWrapperToString(entity.getFacilityId());
                if (strSecurityStringWrapperToString3 == null) {
                    statement.h(9);
                } else {
                    statement.U0(9, strSecurityStringWrapperToString3);
                }
                String resortArea = entity.getResortArea();
                if (resortArea == null) {
                    statement.h(10);
                } else {
                    statement.U0(10, resortArea);
                }
                String strSecurityRoomWrapperToString = CommonTypesConverter.securityRoomWrapperToString(entity.getRoom());
                if (strSecurityRoomWrapperToString == null) {
                    statement.h(11);
                } else {
                    statement.U0(11, strSecurityRoomWrapperToString);
                }
                String strPackageEntitlementToString = AccommodationConverter.packageEntitlementToString(entity.getPackageEntitlement());
                if (strPackageEntitlementToString == null) {
                    statement.h(12);
                } else {
                    statement.U0(12, strPackageEntitlementToString);
                }
                String strPartyMixDTOToString = CommonTypesConverter.partyMixDTOToString(entity.getPartyMix());
                if (strPartyMixDTOToString == null) {
                    statement.h(13);
                } else {
                    statement.U0(13, strPartyMixDTOToString);
                }
                String strSecurityStringWrapperToString4 = CommonTypesConverter.securityStringWrapperToString(entity.getCode());
                if (strSecurityStringWrapperToString4 == null) {
                    statement.h(14);
                } else {
                    statement.U0(14, strSecurityStringWrapperToString4);
                }
            }
        };
        this.__insertAdapterOfAccommodationGuestEntity = new androidx.room.j<AccommodationGuestEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao_Impl.3
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `accommodation_guest` (`id`,`accommodation_id`,`guest_id`) VALUES (nullif(?, 0),?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, AccommodationGuestEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.f(1, entity.getId());
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getAccommodationId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, strSecurityStringWrapperToString);
                }
                String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(entity.getGuestId());
                if (strSecurityStringWrapperToString2 == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, strSecurityStringWrapperToString2);
                }
            }
        };
        this.__insertAdapterOfAccommodationGuestRoleEntity = new androidx.room.j<AccommodationGuestRoleEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao_Impl.4
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `accommodation_guest_role` (`accommodation_guest_id`,`role`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, AccommodationGuestRoleEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.f(1, entity.getAccommodationGuestId());
                String role = entity.getRole();
                Intrinsics.checkNotNullExpressionValue(role, "getRole(...)");
                statement.U0(2, role);
            }
        };
    }

    private final void __fetchRelationshipaccommodationAscomDisneyWdproItineraryCacheModelWrapperAccommodationWrapper(final q9.b _connection, androidx.collection.a<String, Set<AccommodationWrapper>> _map) {
        int i;
        Set set;
        AccommodationEntity accommodationEntity;
        Set<AccommodationGuestWrapper> linkedHashSet;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        int i2 = 1;
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.u4
                public final Object invoke(Object obj) {
                    return ResortItemDao_Impl.__fetchRelationshipaccommodationAscomDisneyWdproItineraryCacheModelWrapperAccommodationWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`itinerary_id`,`resort_check_in_time`,`resort_check_out_time`,`status`,`name`,`arrival_date_time`,`departure_date_time`,`facility_id`,`resort_area`,`room`,`package_entitlement`,`party_mix`,`code` FROM `accommodation` WHERE `itinerary_id` IN (");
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
                return;
            }
            androidx.collection.a<String, Set<AccommodationGuestWrapper>> aVar = new androidx.collection.a<>();
            while (true) {
                i = 0;
                if (!dVarD0.B0()) {
                    break;
                }
                String strR1 = dVarD0.isNull(0) ? null : dVarD0.R1(0);
                if (strR1 != null && !aVar.containsKey(strR1)) {
                    aVar.put(strR1, new LinkedHashSet());
                }
            }
            dVarD0.reset();
            __fetchRelationshipaccommodationGuestAscomDisneyWdproItineraryCacheModelWrapperAccommodationGuestWrapper(_connection, aVar);
            while (dVarD0.B0()) {
                String strR2 = dVarD0.isNull(iC) ? null : dVarD0.R1(iC);
                if (strR2 != null && (set = (Set) _map.get(strR2)) != null) {
                    if (dVarD0.isNull(i) && dVarD0.isNull(i2) && dVarD0.isNull(2) && dVarD0.isNull(3) && dVarD0.isNull(4) && dVarD0.isNull(5) && dVarD0.isNull(6) && dVarD0.isNull(7) && dVarD0.isNull(8) && dVarD0.isNull(9) && dVarD0.isNull(10) && dVarD0.isNull(11) && dVarD0.isNull(12) && dVarD0.isNull(13)) {
                        accommodationEntity = null;
                    } else {
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(0) ? null : dVarD0.R1(0));
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                        accommodationEntity = new AccommodationEntity(securityStringWrapperStringToSecurityStringWrapper, CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(i2) ? null : dVarD0.R1(i2)));
                        accommodationEntity.setResortCheckInTime(dVarD0.isNull(2) ? null : dVarD0.R1(2));
                        accommodationEntity.setResortCheckOutTime(dVarD0.isNull(3) ? null : dVarD0.R1(3));
                        accommodationEntity.setStatus(dVarD0.isNull(4) ? null : dVarD0.R1(4));
                        accommodationEntity.setName(dVarD0.isNull(5) ? null : dVarD0.R1(5));
                        accommodationEntity.setArrivalDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(6) ? null : dVarD0.R1(6)));
                        accommodationEntity.setDepartureDateTime(CommonTypesConverter.fromStringToDate(dVarD0.isNull(7) ? null : dVarD0.R1(7)));
                        accommodationEntity.setFacilityId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(8) ? null : dVarD0.R1(8)));
                        accommodationEntity.setResortArea(dVarD0.isNull(9) ? null : dVarD0.R1(9));
                        accommodationEntity.setRoom(CommonTypesConverter.stringToSecurityRoomWrapper(dVarD0.isNull(10) ? null : dVarD0.R1(10)));
                        accommodationEntity.setPackageEntitlement(AccommodationConverter.stringToPackageEntitlement(dVarD0.isNull(11) ? null : dVarD0.R1(11)));
                        accommodationEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(dVarD0.isNull(12) ? null : dVarD0.R1(12)));
                        accommodationEntity.setCode(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(13) ? null : dVarD0.R1(13)));
                    }
                    String strR3 = dVarD0.isNull(0) ? null : dVarD0.R1(0);
                    if (strR3 != null) {
                        Object value = MapsKt.getValue(aVar, strR3);
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        linkedHashSet = (Set) value;
                    } else {
                        linkedHashSet = new LinkedHashSet<>();
                    }
                    AccommodationWrapper accommodationWrapper = new AccommodationWrapper();
                    accommodationWrapper.setAccommodationEntity(accommodationEntity);
                    accommodationWrapper.setGuests(linkedHashSet);
                    set.add(accommodationWrapper);
                    i = 0;
                    i2 = 1;
                }
            }
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipaccommodationAscomDisneyWdproItineraryCacheModelWrapperAccommodationWrapper$lambda$0(ResortItemDao_Impl resortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        resortItemDao_Impl.__fetchRelationshipaccommodationAscomDisneyWdproItineraryCacheModelWrapperAccommodationWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipaccommodationGuestAscomDisneyWdproItineraryCacheModelWrapperAccommodationGuestWrapper(final q9.b _connection, androidx.collection.a<String, Set<AccommodationGuestWrapper>> _map) {
        Set set;
        AccommodationGuestEntity accommodationGuestEntity;
        Set<GuestWrapper> linkedHashSet;
        Set<AccommodationGuestRoleEntity> linkedHashSet2;
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.y4
                public final Object invoke(Object obj) {
                    return ResortItemDao_Impl.__fetchRelationshipaccommodationGuestAscomDisneyWdproItineraryCacheModelWrapperAccommodationGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`accommodation_id`,`guest_id` FROM `accommodation_guest` WHERE `accommodation_id` IN (");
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
            int iC = m9.o.c(dVarD0, "accommodation_id");
            if (iC == -1) {
                dVarD0.close();
                return;
            }
            androidx.collection.a<String, Set<GuestWrapper>> aVar = new androidx.collection.a<>();
            androidx.collection.b0<Set<AccommodationGuestRoleEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarD0.B0()) {
                String strR1 = dVarD0.isNull(2) ? null : dVarD0.R1(2);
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
            __fetchRelationshipaccommodationGuestRoleAscomDisneyWdproItineraryCacheModelEntityAccommodationGuestRoleEntity(_connection, b0Var);
            while (dVarD0.B0()) {
                String strR2 = dVarD0.isNull(iC) ? null : dVarD0.R1(iC);
                if (strR2 != null && (set = (Set) _map.get(strR2)) != null) {
                    if (dVarD0.isNull(0) && dVarD0.isNull(1) && dVarD0.isNull(2)) {
                        accommodationGuestEntity = null;
                    } else {
                        accommodationGuestEntity = new AccommodationGuestEntity(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(1) ? null : dVarD0.R1(1)), CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(2) ? null : dVarD0.R1(2)));
                        accommodationGuestEntity.setId(dVarD0.getLong(0));
                    }
                    String strR3 = dVarD0.isNull(2) ? null : dVarD0.R1(2);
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
                    AccommodationGuestWrapper accommodationGuestWrapper = new AccommodationGuestWrapper();
                    accommodationGuestWrapper.setAccommodationGuestEntity(accommodationGuestEntity);
                    accommodationGuestWrapper.setGuests(linkedHashSet);
                    accommodationGuestWrapper.setRoles(linkedHashSet2);
                    set.add(accommodationGuestWrapper);
                }
            }
            dVarD0.close();
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipaccommodationGuestAscomDisneyWdproItineraryCacheModelWrapperAccommodationGuestWrapper$lambda$0(ResortItemDao_Impl resortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        resortItemDao_Impl.__fetchRelationshipaccommodationGuestAscomDisneyWdproItineraryCacheModelWrapperAccommodationGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipaccommodationGuestRoleAscomDisneyWdproItineraryCacheModelEntityAccommodationGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<AccommodationGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.l() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.t4
                public final Object invoke(Object obj) {
                    return ResortItemDao_Impl.__fetchRelationshipaccommodationGuestRoleAscomDisneyWdproItineraryCacheModelEntityAccommodationGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `accommodation_guest_id`,`role` FROM `accommodation_guest_role` WHERE `accommodation_guest_id` IN (");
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
            int iC = m9.o.c(dVarD0, "accommodation_guest_id");
            if (iC == -1) {
                dVarD0.close();
                return;
            }
            while (dVarD0.B0()) {
                Set set = (Set) _map.d(dVarD0.getLong(iC));
                if (set != null) {
                    set.add(new AccommodationGuestRoleEntity(dVarD0.getLong(0), dVarD0.R1(1)));
                }
            }
            dVarD0.close();
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipaccommodationGuestRoleAscomDisneyWdproItineraryCacheModelEntityAccommodationGuestRoleEntity$lambda$0(ResortItemDao_Impl resortItemDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        resortItemDao_Impl.__fetchRelationshipaccommodationGuestRoleAscomDisneyWdproItineraryCacheModelEntityAccommodationGuestRoleEntity(bVar, b0Var);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.v4
                public final Object invoke(Object obj) {
                    return ResortItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper$lambda$0(ResortItemDao_Impl resortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        resortItemDao_Impl.__fetchRelationshipguestAscomDisneyWdproItineraryCacheModelWrapperGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestIdentifierEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.d5
                public final Object invoke(Object obj) {
                    return ResortItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity$lambda$0(ResortItemDao_Impl resortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        resortItemDao_Impl.__fetchRelationshipguestIdentifierAscomDisneyWdproItineraryCacheModelEntityGuestIdentifierEntity(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(final q9.b _connection, androidx.collection.a<String, Set<GuestRelationshipEntity>> _map) {
        Set setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.r4
                public final Object invoke(Object obj) {
                    return ResortItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity$lambda$0(ResortItemDao_Impl resortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        resortItemDao_Impl.__fetchRelationshipguestRelationshipAscomDisneyWdproItineraryCacheModelEntityGuestRelationshipEntity(bVar, aVar);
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
            m9.k.a(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.c5
                public final Object invoke(Object obj) {
                    return ResortItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(this.a, _connection, (androidx.collection.a) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper$lambda$0(ResortItemDao_Impl resortItemDao_Impl, q9.b bVar, androidx.collection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "_tmpMap");
        resortItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(final q9.b _connection, androidx.collection.b0<Set<ItineraryGuestRoleEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.l() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.e5
                public final Object invoke(Object obj) {
                    return ResortItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final Unit __fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity$lambda$0(ResortItemDao_Impl resortItemDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        resortItemDao_Impl.__fetchRelationshipitineraryGuestRoleAscomDisneyWdproItineraryCacheModelEntityItineraryGuestRoleEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:122:0x0296  */
    /* JADX WARN: Code duplicated, block: B:124:0x029b A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b0 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c8 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:135:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:136:0x02dc A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:139:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:140:0x02f0 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0301  */
    /* JADX WARN: Code duplicated, block: B:144:0x0304 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0315  */
    /* JADX WARN: Code duplicated, block: B:148:0x0317  */
    /* JADX WARN: Code duplicated, block: B:151:0x0321  */
    /* JADX WARN: Code duplicated, block: B:152:0x0324 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0335  */
    /* JADX WARN: Code duplicated, block: B:156:0x0338 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0349  */
    /* JADX WARN: Code duplicated, block: B:160:0x034c A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:163:0x035d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0360 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:167:0x036d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0370 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0381  */
    /* JADX WARN: Code duplicated, block: B:173:0x0384 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:176:0x038c A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0398 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:181:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:182:0x03a9 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:184:0x03b3 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:185:0x03c1 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:14:0x00ba, B:16:0x00c2, B:21:0x00d7, B:23:0x00dd, B:25:0x00ea, B:30:0x00fa, B:32:0x0100, B:28:0x00f3, B:19:0x00cd, B:34:0x010d, B:35:0x011f, B:37:0x0125, B:40:0x012d, B:42:0x0133, B:44:0x0139, B:46:0x013f, B:48:0x0145, B:50:0x014b, B:83:0x01e2, B:85:0x01e8, B:87:0x01ee, B:89:0x01f6, B:91:0x01fe, B:93:0x0208, B:95:0x0212, B:97:0x021c, B:99:0x0226, B:101:0x0230, B:103:0x023a, B:105:0x0244, B:120:0x0290, B:125:0x02a0, B:129:0x02b4, B:133:0x02cc, B:137:0x02e0, B:141:0x02f4, B:145:0x0308, B:149:0x0318, B:153:0x0328, B:157:0x033c, B:161:0x0350, B:165:0x0364, B:169:0x0374, B:170:0x037b, B:176:0x038c, B:179:0x039e, B:184:0x03b3, B:186:0x03ca, B:185:0x03c1, B:182:0x03a9, B:178:0x0398, B:173:0x0384, B:168:0x0370, B:164:0x0360, B:160:0x034c, B:156:0x0338, B:152:0x0324, B:144:0x0304, B:140:0x02f0, B:136:0x02dc, B:132:0x02c8, B:128:0x02b0, B:124:0x029b, B:54:0x0159, B:58:0x0166, B:62:0x017f, B:66:0x0193, B:70:0x01a7, B:74:0x01bb, B:78:0x01cb, B:82:0x01df, B:77:0x01c7, B:73:0x01b7, B:69:0x01a3, B:65:0x018f, B:61:0x017b, B:57:0x0162, B:12:0x002b, B:8:0x001d), top: B:192:0x000f }] */
    public static final List getAllResortItems$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, ResortItemDao_Impl resortItemDao_Impl, q9.b bVar) {
        ResortItemEntity resortItemEntity;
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
        ArrayList arrayList;
        int i11;
        ResortItemEntity resortItemEntity2;
        int i12;
        Map map;
        int i13;
        ItineraryItemEntity itineraryItemEntity;
        int i14;
        String strR1;
        Set<AccommodationWrapper> linkedHashSet;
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
            int iD3 = m9.o.d(dVarD0, "reservation_number");
            int iD4 = m9.o.d(dVarD0, "travel_plan_id");
            int iD5 = m9.o.d(dVarD0, "status");
            int iD6 = m9.o.d(dVarD0, "olci_eligibility");
            int iD7 = m9.o.d(dVarD0, "waterpark_access_eligible");
            int iD8 = m9.o.d(dVarD0, "id");
            int iD9 = m9.o.d(dVarD0, "user_swid");
            int iD10 = m9.o.d(dVarD0, "entity_status");
            int iD11 = m9.o.d(dVarD0, "last_update");
            int iD12 = m9.o.d(dVarD0, "owner_id");
            int iD13 = m9.o.d(dVarD0, "type");
            int iD14 = m9.o.d(dVarD0, "manageable");
            int iD15 = m9.o.d(dVarD0, "start_date_time");
            int iD16 = m9.o.d(dVarD0, "end_date_time");
            int iD17 = m9.o.d(dVarD0, "party_mix");
            int iD18 = m9.o.d(dVarD0, "asset");
            int iD19 = m9.o.d(dVarD0, "links");
            androidx.collection.a<String, Set<AccommodationWrapper>> aVar = new androidx.collection.a<>();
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
                String strR15 = dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8);
                if (strR15 != null && !aVar2.containsKey(strR15)) {
                    aVar2.put(strR15, new LinkedHashSet());
                }
                iD10 = iD10;
                iD11 = iD11;
            }
            int i17 = iD10;
            int i18 = iD11;
            dVarD0.reset();
            resortItemDao_Impl.__fetchRelationshipaccommodationAscomDisneyWdproItineraryCacheModelWrapperAccommodationWrapper(bVar, aVar);
            resortItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar2);
            ArrayList arrayList2 = new ArrayList();
            while (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7)) {
                    resortItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    resortItemEntity = new ResortItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    resortItemEntity.setConfirmationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    resortItemEntity.setReservationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3)));
                    resortItemEntity.setTravelPlanId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4)));
                    resortItemEntity.setStatus(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5));
                    resortItemEntity.setOlciEligibility(ResortConverter.stringToOlciEligibility(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6)));
                    resortItemEntity.setWaterparkAccessEligible(((int) dVarD0.getLong(iD7)) != 0);
                }
                if (dVarD0.isNull(iD8) && dVarD0.isNull(iD9)) {
                    i = i17;
                    if (dVarD0.isNull(i)) {
                        i2 = i18;
                        if (dVarD0.isNull(i2)) {
                            iD2 = iD2;
                            i16 = i16;
                            if (dVarD0.isNull(i16)) {
                                i3 = iD4;
                                i4 = iD13;
                                if (dVarD0.isNull(i4)) {
                                    i5 = iD5;
                                    i6 = iD14;
                                    if (dVarD0.isNull(i6)) {
                                        i7 = iD6;
                                        i8 = iD15;
                                        if (dVarD0.isNull(i8)) {
                                            i9 = iD7;
                                            i10 = iD16;
                                            if (dVarD0.isNull(i10)) {
                                                arrayList = arrayList2;
                                                i11 = iD17;
                                                if (dVarD0.isNull(i11)) {
                                                    resortItemEntity2 = resortItemEntity;
                                                    i12 = iD18;
                                                    if (dVarD0.isNull(i12)) {
                                                        map = aVar2;
                                                        i13 = iD19;
                                                        if (dVarD0.isNull(i13)) {
                                                            i18 = i2;
                                                            itineraryItemEntity = null;
                                                            i14 = i;
                                                        }
                                                    }
                                                    if (dVarD0.isNull(iD8)) {
                                                        strR3 = null;
                                                    } else {
                                                        strR3 = dVarD0.R1(iD8);
                                                    }
                                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                    if (dVarD0.isNull(iD9)) {
                                                        strR4 = null;
                                                    } else {
                                                        strR4 = dVarD0.R1(iD9);
                                                    }
                                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                                    if (dVarD0.isNull(i)) {
                                                        strR5 = null;
                                                    } else {
                                                        strR5 = dVarD0.R1(i);
                                                    }
                                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                                    if (dVarD0.isNull(i2)) {
                                                        strR6 = null;
                                                    } else {
                                                        strR6 = dVarD0.R1(i2);
                                                    }
                                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                                    if (dVarD0.isNull(i16)) {
                                                        strR7 = null;
                                                    } else {
                                                        strR7 = dVarD0.R1(i16);
                                                    }
                                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                                    if (dVarD0.isNull(i4)) {
                                                        strR8 = null;
                                                    } else {
                                                        strR8 = dVarD0.R1(i4);
                                                    }
                                                    itineraryItemEntity.setType(strR8);
                                                    i14 = i;
                                                    i18 = i2;
                                                    if (((int) dVarD0.getLong(i6)) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    itineraryItemEntity.setManageable(z);
                                                    if (dVarD0.isNull(i8)) {
                                                        strR9 = null;
                                                    } else {
                                                        strR9 = dVarD0.R1(i8);
                                                    }
                                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                                    if (dVarD0.isNull(i10)) {
                                                        strR10 = null;
                                                    } else {
                                                        strR10 = dVarD0.R1(i10);
                                                    }
                                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                                    if (dVarD0.isNull(i11)) {
                                                        strR11 = null;
                                                    } else {
                                                        strR11 = dVarD0.R1(i11);
                                                    }
                                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                                    if (dVarD0.isNull(i12)) {
                                                        strR12 = null;
                                                    } else {
                                                        strR12 = dVarD0.R1(i12);
                                                    }
                                                    itineraryItemEntity.setAsset(strR12);
                                                    if (dVarD0.isNull(i13)) {
                                                        strR13 = null;
                                                    } else {
                                                        strR13 = dVarD0.R1(i13);
                                                    }
                                                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                                }
                                                map = aVar2;
                                                i13 = iD19;
                                                if (dVarD0.isNull(iD8)) {
                                                    strR3 = null;
                                                } else {
                                                    strR3 = dVarD0.R1(iD8);
                                                }
                                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                if (dVarD0.isNull(iD9)) {
                                                    strR4 = null;
                                                } else {
                                                    strR4 = dVarD0.R1(iD9);
                                                }
                                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                                if (dVarD0.isNull(i)) {
                                                    strR5 = null;
                                                } else {
                                                    strR5 = dVarD0.R1(i);
                                                }
                                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                                if (dVarD0.isNull(i2)) {
                                                    strR6 = null;
                                                } else {
                                                    strR6 = dVarD0.R1(i2);
                                                }
                                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                                if (dVarD0.isNull(i16)) {
                                                    strR7 = null;
                                                } else {
                                                    strR7 = dVarD0.R1(i16);
                                                }
                                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                                if (dVarD0.isNull(i4)) {
                                                    strR8 = null;
                                                } else {
                                                    strR8 = dVarD0.R1(i4);
                                                }
                                                itineraryItemEntity.setType(strR8);
                                                i14 = i;
                                                i18 = i2;
                                                if (((int) dVarD0.getLong(i6)) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                itineraryItemEntity.setManageable(z);
                                                if (dVarD0.isNull(i8)) {
                                                    strR9 = null;
                                                } else {
                                                    strR9 = dVarD0.R1(i8);
                                                }
                                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                                if (dVarD0.isNull(i10)) {
                                                    strR10 = null;
                                                } else {
                                                    strR10 = dVarD0.R1(i10);
                                                }
                                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                                if (dVarD0.isNull(i11)) {
                                                    strR11 = null;
                                                } else {
                                                    strR11 = dVarD0.R1(i11);
                                                }
                                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                                if (dVarD0.isNull(i12)) {
                                                    strR12 = null;
                                                } else {
                                                    strR12 = dVarD0.R1(i12);
                                                }
                                                itineraryItemEntity.setAsset(strR12);
                                                if (dVarD0.isNull(i13)) {
                                                    strR13 = null;
                                                } else {
                                                    strR13 = dVarD0.R1(i13);
                                                }
                                                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                            }
                                            resortItemEntity2 = resortItemEntity;
                                            i12 = iD18;
                                            map = aVar2;
                                            i13 = iD19;
                                            if (dVarD0.isNull(iD8)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(iD8);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(iD9)) {
                                                strR4 = null;
                                            } else {
                                                strR4 = dVarD0.R1(iD9);
                                            }
                                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                            if (dVarD0.isNull(i)) {
                                                strR5 = null;
                                            } else {
                                                strR5 = dVarD0.R1(i);
                                            }
                                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                            if (dVarD0.isNull(i2)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i2);
                                            }
                                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                            if (dVarD0.isNull(i16)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i16);
                                            }
                                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                            if (dVarD0.isNull(i4)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(i4);
                                            }
                                            itineraryItemEntity.setType(strR8);
                                            i14 = i;
                                            i18 = i2;
                                            if (((int) dVarD0.getLong(i6)) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            itineraryItemEntity.setManageable(z);
                                            if (dVarD0.isNull(i8)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(i8);
                                            }
                                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                            if (dVarD0.isNull(i10)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(i10);
                                            }
                                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                            if (dVarD0.isNull(i11)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(i11);
                                            }
                                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                            if (dVarD0.isNull(i12)) {
                                                strR12 = null;
                                            } else {
                                                strR12 = dVarD0.R1(i12);
                                            }
                                            itineraryItemEntity.setAsset(strR12);
                                            if (dVarD0.isNull(i13)) {
                                                strR13 = null;
                                            } else {
                                                strR13 = dVarD0.R1(i13);
                                            }
                                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                        }
                                        arrayList = arrayList2;
                                        i11 = iD17;
                                        resortItemEntity2 = resortItemEntity;
                                        i12 = iD18;
                                        map = aVar2;
                                        i13 = iD19;
                                        if (dVarD0.isNull(iD8)) {
                                            strR3 = null;
                                        } else {
                                            strR3 = dVarD0.R1(iD8);
                                        }
                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                                        if (dVarD0.isNull(iD9)) {
                                            strR4 = null;
                                        } else {
                                            strR4 = dVarD0.R1(iD9);
                                        }
                                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                        if (dVarD0.isNull(i)) {
                                            strR5 = null;
                                        } else {
                                            strR5 = dVarD0.R1(i);
                                        }
                                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                        if (dVarD0.isNull(i2)) {
                                            strR6 = null;
                                        } else {
                                            strR6 = dVarD0.R1(i2);
                                        }
                                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                        if (dVarD0.isNull(i16)) {
                                            strR7 = null;
                                        } else {
                                            strR7 = dVarD0.R1(i16);
                                        }
                                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                        if (dVarD0.isNull(i4)) {
                                            strR8 = null;
                                        } else {
                                            strR8 = dVarD0.R1(i4);
                                        }
                                        itineraryItemEntity.setType(strR8);
                                        i14 = i;
                                        i18 = i2;
                                        if (((int) dVarD0.getLong(i6)) != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        itineraryItemEntity.setManageable(z);
                                        if (dVarD0.isNull(i8)) {
                                            strR9 = null;
                                        } else {
                                            strR9 = dVarD0.R1(i8);
                                        }
                                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                        if (dVarD0.isNull(i10)) {
                                            strR10 = null;
                                        } else {
                                            strR10 = dVarD0.R1(i10);
                                        }
                                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                        if (dVarD0.isNull(i11)) {
                                            strR11 = null;
                                        } else {
                                            strR11 = dVarD0.R1(i11);
                                        }
                                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                        if (dVarD0.isNull(i12)) {
                                            strR12 = null;
                                        } else {
                                            strR12 = dVarD0.R1(i12);
                                        }
                                        itineraryItemEntity.setAsset(strR12);
                                        if (dVarD0.isNull(i13)) {
                                            strR13 = null;
                                        } else {
                                            strR13 = dVarD0.R1(i13);
                                        }
                                        itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                    }
                                    i9 = iD7;
                                    i10 = iD16;
                                    arrayList = arrayList2;
                                    i11 = iD17;
                                    resortItemEntity2 = resortItemEntity;
                                    i12 = iD18;
                                    map = aVar2;
                                    i13 = iD19;
                                    if (dVarD0.isNull(iD8)) {
                                        strR3 = null;
                                    } else {
                                        strR3 = dVarD0.R1(iD8);
                                    }
                                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                                    if (dVarD0.isNull(iD9)) {
                                        strR4 = null;
                                    } else {
                                        strR4 = dVarD0.R1(iD9);
                                    }
                                    itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                    if (dVarD0.isNull(i)) {
                                        strR5 = null;
                                    } else {
                                        strR5 = dVarD0.R1(i);
                                    }
                                    itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                    if (dVarD0.isNull(i2)) {
                                        strR6 = null;
                                    } else {
                                        strR6 = dVarD0.R1(i2);
                                    }
                                    itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                    if (dVarD0.isNull(i16)) {
                                        strR7 = null;
                                    } else {
                                        strR7 = dVarD0.R1(i16);
                                    }
                                    itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                    if (dVarD0.isNull(i4)) {
                                        strR8 = null;
                                    } else {
                                        strR8 = dVarD0.R1(i4);
                                    }
                                    itineraryItemEntity.setType(strR8);
                                    i14 = i;
                                    i18 = i2;
                                    if (((int) dVarD0.getLong(i6)) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    itineraryItemEntity.setManageable(z);
                                    if (dVarD0.isNull(i8)) {
                                        strR9 = null;
                                    } else {
                                        strR9 = dVarD0.R1(i8);
                                    }
                                    itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                    if (dVarD0.isNull(i10)) {
                                        strR10 = null;
                                    } else {
                                        strR10 = dVarD0.R1(i10);
                                    }
                                    itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                    if (dVarD0.isNull(i11)) {
                                        strR11 = null;
                                    } else {
                                        strR11 = dVarD0.R1(i11);
                                    }
                                    itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                    if (dVarD0.isNull(i12)) {
                                        strR12 = null;
                                    } else {
                                        strR12 = dVarD0.R1(i12);
                                    }
                                    itineraryItemEntity.setAsset(strR12);
                                    if (dVarD0.isNull(i13)) {
                                        strR13 = null;
                                    } else {
                                        strR13 = dVarD0.R1(i13);
                                    }
                                    itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                }
                                i7 = iD6;
                                i8 = iD15;
                                i9 = iD7;
                                i10 = iD16;
                                arrayList = arrayList2;
                                i11 = iD17;
                                resortItemEntity2 = resortItemEntity;
                                i12 = iD18;
                                map = aVar2;
                                i13 = iD19;
                                if (dVarD0.isNull(iD8)) {
                                    strR3 = null;
                                } else {
                                    strR3 = dVarD0.R1(iD8);
                                }
                                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper7 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper7, "stringToSecurityStringWrapper(...)");
                                if (dVarD0.isNull(iD9)) {
                                    strR4 = null;
                                } else {
                                    strR4 = dVarD0.R1(iD9);
                                }
                                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper7, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                if (dVarD0.isNull(i)) {
                                    strR5 = null;
                                } else {
                                    strR5 = dVarD0.R1(i);
                                }
                                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                if (dVarD0.isNull(i2)) {
                                    strR6 = null;
                                } else {
                                    strR6 = dVarD0.R1(i2);
                                }
                                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                if (dVarD0.isNull(i16)) {
                                    strR7 = null;
                                } else {
                                    strR7 = dVarD0.R1(i16);
                                }
                                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                if (dVarD0.isNull(i4)) {
                                    strR8 = null;
                                } else {
                                    strR8 = dVarD0.R1(i4);
                                }
                                itineraryItemEntity.setType(strR8);
                                i14 = i;
                                i18 = i2;
                                if (((int) dVarD0.getLong(i6)) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                itineraryItemEntity.setManageable(z);
                                if (dVarD0.isNull(i8)) {
                                    strR9 = null;
                                } else {
                                    strR9 = dVarD0.R1(i8);
                                }
                                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                if (dVarD0.isNull(i10)) {
                                    strR10 = null;
                                } else {
                                    strR10 = dVarD0.R1(i10);
                                }
                                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                if (dVarD0.isNull(i11)) {
                                    strR11 = null;
                                } else {
                                    strR11 = dVarD0.R1(i11);
                                }
                                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                if (dVarD0.isNull(i12)) {
                                    strR12 = null;
                                } else {
                                    strR12 = dVarD0.R1(i12);
                                }
                                itineraryItemEntity.setAsset(strR12);
                                if (dVarD0.isNull(i13)) {
                                    strR13 = null;
                                } else {
                                    strR13 = dVarD0.R1(i13);
                                }
                                itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                            }
                            i5 = iD5;
                            i6 = iD14;
                            i7 = iD6;
                            i8 = iD15;
                            i9 = iD7;
                            i10 = iD16;
                            arrayList = arrayList2;
                            i11 = iD17;
                            resortItemEntity2 = resortItemEntity;
                            i12 = iD18;
                            map = aVar2;
                            i13 = iD19;
                            if (dVarD0.isNull(iD8)) {
                                strR3 = null;
                            } else {
                                strR3 = dVarD0.R1(iD8);
                            }
                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper8 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper8, "stringToSecurityStringWrapper(...)");
                            if (dVarD0.isNull(iD9)) {
                                strR4 = null;
                            } else {
                                strR4 = dVarD0.R1(iD9);
                            }
                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper8, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                            if (dVarD0.isNull(i)) {
                                strR5 = null;
                            } else {
                                strR5 = dVarD0.R1(i);
                            }
                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                            if (dVarD0.isNull(i2)) {
                                strR6 = null;
                            } else {
                                strR6 = dVarD0.R1(i2);
                            }
                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                            if (dVarD0.isNull(i16)) {
                                strR7 = null;
                            } else {
                                strR7 = dVarD0.R1(i16);
                            }
                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                            if (dVarD0.isNull(i4)) {
                                strR8 = null;
                            } else {
                                strR8 = dVarD0.R1(i4);
                            }
                            itineraryItemEntity.setType(strR8);
                            i14 = i;
                            i18 = i2;
                            if (((int) dVarD0.getLong(i6)) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            itineraryItemEntity.setManageable(z);
                            if (dVarD0.isNull(i8)) {
                                strR9 = null;
                            } else {
                                strR9 = dVarD0.R1(i8);
                            }
                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                            if (dVarD0.isNull(i10)) {
                                strR10 = null;
                            } else {
                                strR10 = dVarD0.R1(i10);
                            }
                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                            if (dVarD0.isNull(i11)) {
                                strR11 = null;
                            } else {
                                strR11 = dVarD0.R1(i11);
                            }
                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                            if (dVarD0.isNull(i12)) {
                                strR12 = null;
                            } else {
                                strR12 = dVarD0.R1(i12);
                            }
                            itineraryItemEntity.setAsset(strR12);
                            if (dVarD0.isNull(i13)) {
                                strR13 = null;
                            } else {
                                strR13 = dVarD0.R1(i13);
                            }
                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                        } else {
                            iD2 = iD2;
                            i16 = i16;
                        }
                        i3 = iD4;
                        i4 = iD13;
                        i5 = iD5;
                        i6 = iD14;
                        i7 = iD6;
                        i8 = iD15;
                        i9 = iD7;
                        i10 = iD16;
                        arrayList = arrayList2;
                        i11 = iD17;
                        resortItemEntity2 = resortItemEntity;
                        i12 = iD18;
                        map = aVar2;
                        i13 = iD19;
                        if (dVarD0.isNull(iD8)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(iD8);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper9 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper9, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(iD9)) {
                            strR4 = null;
                        } else {
                            strR4 = dVarD0.R1(iD9);
                        }
                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper9, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                        if (dVarD0.isNull(i)) {
                            strR5 = null;
                        } else {
                            strR5 = dVarD0.R1(i);
                        }
                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                        if (dVarD0.isNull(i2)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(i2);
                        }
                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                        if (dVarD0.isNull(i16)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(i16);
                        }
                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                        if (dVarD0.isNull(i4)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(i4);
                        }
                        itineraryItemEntity.setType(strR8);
                        i14 = i;
                        i18 = i2;
                        if (((int) dVarD0.getLong(i6)) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        itineraryItemEntity.setManageable(z);
                        if (dVarD0.isNull(i8)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(i8);
                        }
                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                        if (dVarD0.isNull(i10)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(i10);
                        }
                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                        if (dVarD0.isNull(i11)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(i11);
                        }
                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                        if (dVarD0.isNull(i12)) {
                            strR12 = null;
                        } else {
                            strR12 = dVarD0.R1(i12);
                        }
                        itineraryItemEntity.setAsset(strR12);
                        if (dVarD0.isNull(i13)) {
                            strR13 = null;
                        } else {
                            strR13 = dVarD0.R1(i13);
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
                    i15 = iD8;
                    if (dVarD0.isNull(i15)) {
                        strR2 = null;
                    } else {
                        strR2 = dVarD0.R1(i15);
                    }
                    if (strR2 != null) {
                        map2 = map;
                        Object value2 = MapsKt.getValue(map2, strR2);
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        linkedHashSet2 = (Set) value2;
                    } else {
                        map2 = map;
                        linkedHashSet2 = new LinkedHashSet<>();
                    }
                    ResortItemWrapper resortItemWrapper = new ResortItemWrapper();
                    Map map3 = map2;
                    resortItemWrapper.setResortItem(resortItemEntity2);
                    resortItemWrapper.setItineraryItem(itineraryItemEntity);
                    resortItemWrapper.setAccommodations(linkedHashSet);
                    resortItemWrapper.setGuests(linkedHashSet2);
                    arrayList2 = arrayList;
                    arrayList2.add(resortItemWrapper);
                    iD17 = i11;
                    iD2 = iD2;
                    iD16 = i10;
                    iD7 = i9;
                    iD9 = iD9;
                    iD3 = iD3;
                    iD15 = i8;
                    iD19 = i13;
                    aVar2 = map3;
                    iD6 = i7;
                    iD14 = i6;
                    iD18 = i12;
                    iD5 = i5;
                    iD13 = i4;
                    iD4 = i3;
                    i16 = i16;
                    i17 = i14;
                    iD8 = i15;
                } else {
                    i = i17;
                }
                i2 = i18;
                i3 = iD4;
                i4 = iD13;
                i5 = iD5;
                i6 = iD14;
                i7 = iD6;
                i8 = iD15;
                i9 = iD7;
                i10 = iD16;
                arrayList = arrayList2;
                i11 = iD17;
                resortItemEntity2 = resortItemEntity;
                i12 = iD18;
                map = aVar2;
                i13 = iD19;
                if (dVarD0.isNull(iD8)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(iD8);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper10 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper10, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(iD9)) {
                    strR4 = null;
                } else {
                    strR4 = dVarD0.R1(iD9);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper10, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                if (dVarD0.isNull(i)) {
                    strR5 = null;
                } else {
                    strR5 = dVarD0.R1(i);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                if (dVarD0.isNull(i2)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(i2);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                if (dVarD0.isNull(i16)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i16);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                if (dVarD0.isNull(i4)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(i4);
                }
                itineraryItemEntity.setType(strR8);
                i14 = i;
                i18 = i2;
                if (((int) dVarD0.getLong(i6)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarD0.isNull(i8)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(i8);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                if (dVarD0.isNull(i10)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(i10);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                if (dVarD0.isNull(i11)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(i11);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                if (dVarD0.isNull(i12)) {
                    strR12 = null;
                } else {
                    strR12 = dVarD0.R1(i12);
                }
                itineraryItemEntity.setAsset(strR12);
                if (dVarD0.isNull(i13)) {
                    strR13 = null;
                } else {
                    strR13 = dVarD0.R1(i13);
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
                i15 = iD8;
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
                ResortItemWrapper resortItemWrapper2 = new ResortItemWrapper();
                Map map4 = map2;
                resortItemWrapper2.setResortItem(resortItemEntity2);
                resortItemWrapper2.setItineraryItem(itineraryItemEntity);
                resortItemWrapper2.setAccommodations(linkedHashSet);
                resortItemWrapper2.setGuests(linkedHashSet2);
                arrayList2 = arrayList;
                arrayList2.add(resortItemWrapper2);
                iD17 = i11;
                iD2 = iD2;
                iD16 = i10;
                iD7 = i9;
                iD9 = iD9;
                iD3 = iD3;
                iD15 = i8;
                iD19 = i13;
                aVar2 = map4;
                iD6 = i7;
                iD14 = i6;
                iD18 = i12;
                iD5 = i5;
                iD13 = i4;
                iD4 = i3;
                i16 = i16;
                i17 = i14;
                iD8 = i15;
            }
            return arrayList2;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:128:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b9 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ce A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e4 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f8 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0309  */
    /* JADX WARN: Code duplicated, block: B:146:0x030c A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:149:0x031d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0320 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:153:0x032e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0330  */
    /* JADX WARN: Code duplicated, block: B:157:0x033a  */
    /* JADX WARN: Code duplicated, block: B:158:0x033d A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:161:0x034e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0351 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0362  */
    /* JADX WARN: Code duplicated, block: B:166:0x0365 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0376  */
    /* JADX WARN: Code duplicated, block: B:170:0x0379 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0386  */
    /* JADX WARN: Code duplicated, block: B:174:0x0389 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:178:0x039a  */
    /* JADX WARN: Code duplicated, block: B:179:0x039d A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:182:0x03a5 A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:184:0x03b1 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:188:0x03c0 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:190:0x03c7 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:191:0x03d3 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000f, B:5:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x002e, B:15:0x0035, B:17:0x003c, B:18:0x00c8, B:20:0x00d0, B:25:0x00e5, B:27:0x00eb, B:29:0x00f8, B:34:0x0108, B:36:0x010e, B:32:0x0101, B:23:0x00db, B:38:0x011b, B:40:0x012e, B:43:0x0136, B:45:0x013c, B:47:0x0142, B:49:0x0148, B:51:0x014e, B:53:0x0154, B:86:0x01e5, B:88:0x01eb, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0209, B:98:0x0211, B:100:0x0219, B:102:0x0221, B:104:0x0229, B:106:0x0231, B:108:0x023b, B:126:0x02ae, B:131:0x02be, B:135:0x02d2, B:139:0x02e8, B:143:0x02fc, B:147:0x0310, B:151:0x0324, B:155:0x0331, B:159:0x0341, B:163:0x0355, B:167:0x0369, B:171:0x037d, B:175:0x038d, B:176:0x0394, B:182:0x03a5, B:185:0x03b7, B:190:0x03c7, B:192:0x03d8, B:191:0x03d3, B:188:0x03c0, B:184:0x03b1, B:179:0x039d, B:174:0x0389, B:170:0x0379, B:166:0x0365, B:162:0x0351, B:158:0x033d, B:150:0x0320, B:146:0x030c, B:142:0x02f8, B:138:0x02e4, B:134:0x02ce, B:130:0x02b9, B:57:0x015f, B:61:0x016c, B:65:0x0185, B:69:0x0199, B:73:0x01ad, B:77:0x01c1, B:81:0x01d1, B:85:0x01e2, B:80:0x01cd, B:76:0x01bd, B:72:0x01a9, B:68:0x0195, B:64:0x0181, B:60:0x0168, B:16:0x0039, B:12:0x002b, B:8:0x001d), top: B:198:0x000f }] */
    public static final ResortItemWrapper getResortItem$lambda$0(String str, SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus, SecurityStringWrapper securityStringWrapper2, ResortItemDao_Impl resortItemDao_Impl, q9.b bVar) {
        ResortItemWrapper resortItemWrapper;
        ResortItemEntity resortItemEntity;
        int i;
        int i2;
        int i3;
        ItineraryItemEntity itineraryItemEntity;
        String strR1;
        Set<AccommodationWrapper> linkedHashSet;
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
            int iD3 = m9.o.d(dVarD0, "reservation_number");
            int iD4 = m9.o.d(dVarD0, "travel_plan_id");
            int iD5 = m9.o.d(dVarD0, "status");
            int iD6 = m9.o.d(dVarD0, "olci_eligibility");
            int iD7 = m9.o.d(dVarD0, "waterpark_access_eligible");
            int iD8 = m9.o.d(dVarD0, "id");
            int iD9 = m9.o.d(dVarD0, "user_swid");
            int iD10 = m9.o.d(dVarD0, "entity_status");
            int iD11 = m9.o.d(dVarD0, "last_update");
            int iD12 = m9.o.d(dVarD0, "owner_id");
            int iD13 = m9.o.d(dVarD0, "type");
            int iD14 = m9.o.d(dVarD0, "manageable");
            int iD15 = m9.o.d(dVarD0, "start_date_time");
            int iD16 = m9.o.d(dVarD0, "end_date_time");
            int iD17 = m9.o.d(dVarD0, "party_mix");
            int iD18 = m9.o.d(dVarD0, "asset");
            int iD19 = m9.o.d(dVarD0, "links");
            androidx.collection.a<String, Set<AccommodationWrapper>> aVar = new androidx.collection.a<>();
            int i4 = iD12;
            androidx.collection.a aVar2 = new androidx.collection.a();
            while (true) {
                resortItemWrapper = null;
                if (!dVarD0.B0()) {
                    break;
                }
                String strR14 = dVarD0.isNull(iD) ? null : dVarD0.R1(iD);
                if (strR14 != null && !aVar.containsKey(strR14)) {
                    aVar.put(strR14, new LinkedHashSet());
                }
                String strR15 = dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8);
                if (strR15 != null && !aVar2.containsKey(strR15)) {
                    aVar2.put(strR15, new LinkedHashSet());
                }
                iD10 = iD10;
                iD11 = iD11;
            }
            int i5 = iD10;
            int i6 = iD11;
            dVarD0.reset();
            resortItemDao_Impl.__fetchRelationshipaccommodationAscomDisneyWdproItineraryCacheModelWrapperAccommodationWrapper(bVar, aVar);
            resortItemDao_Impl.__fetchRelationshipitineraryGuestAscomDisneyWdproItineraryCacheModelWrapperItineraryGuestWrapper(bVar, aVar2);
            if (dVarD0.B0()) {
                if (dVarD0.isNull(iD) && dVarD0.isNull(iD2) && dVarD0.isNull(iD3) && dVarD0.isNull(iD4) && dVarD0.isNull(iD5) && dVarD0.isNull(iD6) && dVarD0.isNull(iD7)) {
                    resortItemEntity = null;
                } else {
                    SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
                    Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
                    resortItemEntity = new ResortItemEntity(securityStringWrapperStringToSecurityStringWrapper);
                    resortItemEntity.setConfirmationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2)));
                    resortItemEntity.setReservationNumber(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3)));
                    resortItemEntity.setTravelPlanId(CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD4) ? null : dVarD0.R1(iD4)));
                    resortItemEntity.setStatus(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5));
                    resortItemEntity.setOlciEligibility(ResortConverter.stringToOlciEligibility(dVarD0.isNull(iD6) ? null : dVarD0.R1(iD6)));
                    resortItemEntity.setWaterparkAccessEligible(((int) dVarD0.getLong(iD7)) != 0);
                }
                if (dVarD0.isNull(iD8) && dVarD0.isNull(iD9)) {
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
                                            iD16 = iD16;
                                            if (dVarD0.isNull(iD16)) {
                                                iD17 = iD17;
                                                if (dVarD0.isNull(iD17)) {
                                                    resortItemEntity = resortItemEntity;
                                                    i3 = iD18;
                                                    if (dVarD0.isNull(i3)) {
                                                        aVar2 = aVar2;
                                                        iD19 = iD19;
                                                        if (dVarD0.isNull(iD19)) {
                                                            itineraryItemEntity = null;
                                                        } else {
                                                            if (dVarD0.isNull(iD8)) {
                                                                strR3 = null;
                                                            } else {
                                                                strR3 = dVarD0.R1(iD8);
                                                            }
                                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
                                                            if (dVarD0.isNull(iD9)) {
                                                                strR4 = null;
                                                            } else {
                                                                strR4 = dVarD0.R1(iD9);
                                                            }
                                                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper2, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                                            if (dVarD0.isNull(i)) {
                                                                strR5 = null;
                                                            } else {
                                                                strR5 = dVarD0.R1(i);
                                                            }
                                                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                                            if (dVarD0.isNull(i2)) {
                                                                strR6 = null;
                                                            } else {
                                                                strR6 = dVarD0.R1(i2);
                                                            }
                                                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                                            if (dVarD0.isNull(i4)) {
                                                                strR7 = null;
                                                            } else {
                                                                strR7 = dVarD0.R1(i4);
                                                            }
                                                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                                            if (dVarD0.isNull(iD13)) {
                                                                strR8 = null;
                                                            } else {
                                                                strR8 = dVarD0.R1(iD13);
                                                            }
                                                            itineraryItemEntity.setType(strR8);
                                                            if (((int) dVarD0.getLong(iD14)) != 0) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            itineraryItemEntity.setManageable(z);
                                                            if (dVarD0.isNull(iD15)) {
                                                                strR9 = null;
                                                            } else {
                                                                strR9 = dVarD0.R1(iD15);
                                                            }
                                                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                                            if (dVarD0.isNull(iD16)) {
                                                                strR10 = null;
                                                            } else {
                                                                strR10 = dVarD0.R1(iD16);
                                                            }
                                                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                                            if (dVarD0.isNull(iD17)) {
                                                                strR11 = null;
                                                            } else {
                                                                strR11 = dVarD0.R1(iD17);
                                                            }
                                                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                                            if (dVarD0.isNull(i3)) {
                                                                strR12 = null;
                                                            } else {
                                                                strR12 = dVarD0.R1(i3);
                                                            }
                                                            itineraryItemEntity.setAsset(strR12);
                                                            if (dVarD0.isNull(iD19)) {
                                                                strR13 = null;
                                                            } else {
                                                                strR13 = dVarD0.R1(iD19);
                                                            }
                                                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                                        }
                                                    } else {
                                                        aVar2 = aVar2;
                                                        iD19 = iD19;
                                                        if (dVarD0.isNull(iD8)) {
                                                            strR3 = null;
                                                        } else {
                                                            strR3 = dVarD0.R1(iD8);
                                                        }
                                                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper3, "stringToSecurityStringWrapper(...)");
                                                        if (dVarD0.isNull(iD9)) {
                                                            strR4 = null;
                                                        } else {
                                                            strR4 = dVarD0.R1(iD9);
                                                        }
                                                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper3, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                                        if (dVarD0.isNull(i)) {
                                                            strR5 = null;
                                                        } else {
                                                            strR5 = dVarD0.R1(i);
                                                        }
                                                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                                        if (dVarD0.isNull(i2)) {
                                                            strR6 = null;
                                                        } else {
                                                            strR6 = dVarD0.R1(i2);
                                                        }
                                                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                                        if (dVarD0.isNull(i4)) {
                                                            strR7 = null;
                                                        } else {
                                                            strR7 = dVarD0.R1(i4);
                                                        }
                                                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                                        if (dVarD0.isNull(iD13)) {
                                                            strR8 = null;
                                                        } else {
                                                            strR8 = dVarD0.R1(iD13);
                                                        }
                                                        itineraryItemEntity.setType(strR8);
                                                        if (((int) dVarD0.getLong(iD14)) != 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        itineraryItemEntity.setManageable(z);
                                                        if (dVarD0.isNull(iD15)) {
                                                            strR9 = null;
                                                        } else {
                                                            strR9 = dVarD0.R1(iD15);
                                                        }
                                                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                                        if (dVarD0.isNull(iD16)) {
                                                            strR10 = null;
                                                        } else {
                                                            strR10 = dVarD0.R1(iD16);
                                                        }
                                                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                                        if (dVarD0.isNull(iD17)) {
                                                            strR11 = null;
                                                        } else {
                                                            strR11 = dVarD0.R1(iD17);
                                                        }
                                                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                                        if (dVarD0.isNull(i3)) {
                                                            strR12 = null;
                                                        } else {
                                                            strR12 = dVarD0.R1(i3);
                                                        }
                                                        itineraryItemEntity.setAsset(strR12);
                                                        if (dVarD0.isNull(iD19)) {
                                                            strR13 = null;
                                                        } else {
                                                            strR13 = dVarD0.R1(iD19);
                                                        }
                                                        itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                                    }
                                                }
                                            } else {
                                                iD17 = iD17;
                                            }
                                            i3 = iD18;
                                            iD19 = iD19;
                                            if (dVarD0.isNull(iD8)) {
                                                strR3 = null;
                                            } else {
                                                strR3 = dVarD0.R1(iD8);
                                            }
                                            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                                            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper4, "stringToSecurityStringWrapper(...)");
                                            if (dVarD0.isNull(iD9)) {
                                                strR4 = null;
                                            } else {
                                                strR4 = dVarD0.R1(iD9);
                                            }
                                            itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                                            if (dVarD0.isNull(i)) {
                                                strR5 = null;
                                            } else {
                                                strR5 = dVarD0.R1(i);
                                            }
                                            itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                                            if (dVarD0.isNull(i2)) {
                                                strR6 = null;
                                            } else {
                                                strR6 = dVarD0.R1(i2);
                                            }
                                            itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                                            if (dVarD0.isNull(i4)) {
                                                strR7 = null;
                                            } else {
                                                strR7 = dVarD0.R1(i4);
                                            }
                                            itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                                            if (dVarD0.isNull(iD13)) {
                                                strR8 = null;
                                            } else {
                                                strR8 = dVarD0.R1(iD13);
                                            }
                                            itineraryItemEntity.setType(strR8);
                                            if (((int) dVarD0.getLong(iD14)) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            itineraryItemEntity.setManageable(z);
                                            if (dVarD0.isNull(iD15)) {
                                                strR9 = null;
                                            } else {
                                                strR9 = dVarD0.R1(iD15);
                                            }
                                            itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                                            if (dVarD0.isNull(iD16)) {
                                                strR10 = null;
                                            } else {
                                                strR10 = dVarD0.R1(iD16);
                                            }
                                            itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                                            if (dVarD0.isNull(iD17)) {
                                                strR11 = null;
                                            } else {
                                                strR11 = dVarD0.R1(iD17);
                                            }
                                            itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                                            if (dVarD0.isNull(i3)) {
                                                strR12 = null;
                                            } else {
                                                strR12 = dVarD0.R1(i3);
                                            }
                                            itineraryItemEntity.setAsset(strR12);
                                            if (dVarD0.isNull(iD19)) {
                                                strR13 = null;
                                            } else {
                                                strR13 = dVarD0.R1(iD19);
                                            }
                                            itineraryItemEntity.setLinks(CommonTypesConverter.stringToMap(strR13));
                                        }
                                    }
                                    aVar2 = aVar2;
                                    iD16 = iD16;
                                    iD17 = iD17;
                                    iD19 = iD19;
                                }
                                iD15 = iD15;
                                aVar2 = aVar2;
                                iD16 = iD16;
                                iD17 = iD17;
                                iD19 = iD19;
                            } else {
                                iD13 = iD13;
                            }
                            iD14 = iD14;
                            iD15 = iD15;
                            aVar2 = aVar2;
                            iD16 = iD16;
                            iD17 = iD17;
                            iD19 = iD19;
                        } else {
                            iD13 = iD13;
                            iD14 = iD14;
                            iD15 = iD15;
                            aVar2 = aVar2;
                            iD16 = iD16;
                            iD17 = iD17;
                            iD19 = iD19;
                            i4 = i4;
                        }
                        resortItemEntity = resortItemEntity;
                        i3 = iD18;
                        if (dVarD0.isNull(iD8)) {
                            strR3 = null;
                        } else {
                            strR3 = dVarD0.R1(iD8);
                        }
                        SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper5 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                        Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper5, "stringToSecurityStringWrapper(...)");
                        if (dVarD0.isNull(iD9)) {
                            strR4 = null;
                        } else {
                            strR4 = dVarD0.R1(iD9);
                        }
                        itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper5, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                        if (dVarD0.isNull(i)) {
                            strR5 = null;
                        } else {
                            strR5 = dVarD0.R1(i);
                        }
                        itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                        if (dVarD0.isNull(i2)) {
                            strR6 = null;
                        } else {
                            strR6 = dVarD0.R1(i2);
                        }
                        itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                        if (dVarD0.isNull(i4)) {
                            strR7 = null;
                        } else {
                            strR7 = dVarD0.R1(i4);
                        }
                        itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                        if (dVarD0.isNull(iD13)) {
                            strR8 = null;
                        } else {
                            strR8 = dVarD0.R1(iD13);
                        }
                        itineraryItemEntity.setType(strR8);
                        if (((int) dVarD0.getLong(iD14)) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        itineraryItemEntity.setManageable(z);
                        if (dVarD0.isNull(iD15)) {
                            strR9 = null;
                        } else {
                            strR9 = dVarD0.R1(iD15);
                        }
                        itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                        if (dVarD0.isNull(iD16)) {
                            strR10 = null;
                        } else {
                            strR10 = dVarD0.R1(iD16);
                        }
                        itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                        if (dVarD0.isNull(iD17)) {
                            strR11 = null;
                        } else {
                            strR11 = dVarD0.R1(iD17);
                        }
                        itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                        if (dVarD0.isNull(i3)) {
                            strR12 = null;
                        } else {
                            strR12 = dVarD0.R1(i3);
                        }
                        itineraryItemEntity.setAsset(strR12);
                        if (dVarD0.isNull(iD19)) {
                            strR13 = null;
                        } else {
                            strR13 = dVarD0.R1(iD19);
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
                    strR2 = dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8);
                    if (strR2 != null) {
                        Object value2 = MapsKt.getValue(aVar2, strR2);
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        linkedHashSet2 = (Set) value2;
                    } else {
                        linkedHashSet2 = new LinkedHashSet<>();
                    }
                    ResortItemWrapper resortItemWrapper2 = new ResortItemWrapper();
                    resortItemWrapper2.setResortItem(resortItemEntity);
                    resortItemWrapper2.setItineraryItem(itineraryItemEntity);
                    resortItemWrapper2.setAccommodations(linkedHashSet);
                    resortItemWrapper2.setGuests(linkedHashSet2);
                    resortItemWrapper = resortItemWrapper2;
                } else {
                    i = i5;
                }
                i2 = i6;
                resortItemEntity = resortItemEntity;
                i3 = iD18;
                if (dVarD0.isNull(iD8)) {
                    strR3 = null;
                } else {
                    strR3 = dVarD0.R1(iD8);
                }
                SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper6 = CommonTypesConverter.stringToSecurityStringWrapper(strR3);
                Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper6, "stringToSecurityStringWrapper(...)");
                if (dVarD0.isNull(iD9)) {
                    strR4 = null;
                } else {
                    strR4 = dVarD0.R1(iD9);
                }
                itineraryItemEntity = new ItineraryItemEntity(securityStringWrapperStringToSecurityStringWrapper6, CommonTypesConverter.stringToSecurityStringWrapper(strR4));
                if (dVarD0.isNull(i)) {
                    strR5 = null;
                } else {
                    strR5 = dVarD0.R1(i);
                }
                itineraryItemEntity.setEntityStatus(CommonTypesConverter.fromStringToEntityStatus(strR5));
                if (dVarD0.isNull(i2)) {
                    strR6 = null;
                } else {
                    strR6 = dVarD0.R1(i2);
                }
                itineraryItemEntity.setLastUpdate(CommonTypesConverter.fromStringToDate(strR6));
                if (dVarD0.isNull(i4)) {
                    strR7 = null;
                } else {
                    strR7 = dVarD0.R1(i4);
                }
                itineraryItemEntity.setOwnerId(CommonTypesConverter.stringToSecurityStringWrapper(strR7));
                if (dVarD0.isNull(iD13)) {
                    strR8 = null;
                } else {
                    strR8 = dVarD0.R1(iD13);
                }
                itineraryItemEntity.setType(strR8);
                if (((int) dVarD0.getLong(iD14)) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                itineraryItemEntity.setManageable(z);
                if (dVarD0.isNull(iD15)) {
                    strR9 = null;
                } else {
                    strR9 = dVarD0.R1(iD15);
                }
                itineraryItemEntity.setStartDateTime(CommonTypesConverter.fromStringToDate(strR9));
                if (dVarD0.isNull(iD16)) {
                    strR10 = null;
                } else {
                    strR10 = dVarD0.R1(iD16);
                }
                itineraryItemEntity.setEndDateTime(CommonTypesConverter.fromStringToDate(strR10));
                if (dVarD0.isNull(iD17)) {
                    strR11 = null;
                } else {
                    strR11 = dVarD0.R1(iD17);
                }
                itineraryItemEntity.setPartyMix(CommonTypesConverter.stringToPartyMix(strR11));
                if (dVarD0.isNull(i3)) {
                    strR12 = null;
                } else {
                    strR12 = dVarD0.R1(i3);
                }
                itineraryItemEntity.setAsset(strR12);
                if (dVarD0.isNull(iD19)) {
                    strR13 = null;
                } else {
                    strR13 = dVarD0.R1(iD19);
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
                strR2 = dVarD0.isNull(iD8) ? null : dVarD0.R1(iD8);
                if (strR2 != null) {
                    Object value4 = MapsKt.getValue(aVar2, strR2);
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    linkedHashSet2 = (Set) value4;
                } else {
                    linkedHashSet2 = new LinkedHashSet<>();
                }
                ResortItemWrapper resortItemWrapper3 = new ResortItemWrapper();
                resortItemWrapper3.setResortItem(resortItemEntity);
                resortItemWrapper3.setItineraryItem(itineraryItemEntity);
                resortItemWrapper3.setAccommodations(linkedHashSet);
                resortItemWrapper3.setGuests(linkedHashSet2);
                resortItemWrapper = resortItemWrapper3;
            }
            return resortItemWrapper;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertAccommodationGuest$lambda$0(ResortItemDao_Impl resortItemDao_Impl, AccommodationGuestEntity accommodationGuestEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return resortItemDao_Impl.__insertAdapterOfAccommodationGuestEntity.insertAndReturnId(bVar, accommodationGuestEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertAccommodationGuestRoles$lambda$0(ResortItemDao_Impl resortItemDao_Impl, AccommodationGuestRoleEntity accommodationGuestRoleEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        resortItemDao_Impl.__insertAdapterOfAccommodationGuestRoleEntity.insert(bVar, accommodationGuestRoleEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertAccommodations$lambda$0(ResortItemDao_Impl resortItemDao_Impl, AccommodationEntity accommodationEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        resortItemDao_Impl.__insertAdapterOfAccommodationEntity.insert(bVar, accommodationEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertResorts$lambda$0(ResortItemDao_Impl resortItemDao_Impl, ResortItemEntity resortItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        resortItemDao_Impl.__insertAdapterOfResortItemEntity.insert(bVar, resortItemEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao
    @Nullable
    public List<ResortItemWrapper> getAllResortItems(@Nullable final SecurityStringWrapper swid, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM resort_item INNER JOIN itinerary_item ON itinerary_item.id = resort_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? ORDER BY itinerary_item.start_date_time";
        return (List) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.b5
            public final Object invoke(Object obj) {
                return ResortItemDao_Impl.getAllResortItems$lambda$0(str, swid, deleteStatus, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao
    @Nullable
    public ResortItemWrapper getResortItem(@Nullable final SecurityStringWrapper swid, @Nullable final SecurityStringWrapper itineraryId, @Nullable final EntityStatus deleteStatus) {
        final String str = "SELECT * FROM resort_item INNER JOIN itinerary_item ON itinerary_item.id = resort_item.itinerary_id WHERE itinerary_item.user_SWID = ? AND entity_status != ? AND resort_item.itinerary_id = ?";
        return (ResortItemWrapper) m9.c.e(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.w4
            public final Object invoke(Object obj) {
                return ResortItemDao_Impl.getResortItem$lambda$0(str, swid, deleteStatus, itineraryId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao
    public long insertAccommodationGuest(@Nullable final AccommodationGuestEntity accommodationGuestEntities) {
        return ((Number) m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.x4
            public final Object invoke(Object obj) {
                return Long.valueOf(ResortItemDao_Impl.insertAccommodationGuest$lambda$0(this.a, accommodationGuestEntities, (q9.b) obj));
            }
        })).longValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao
    public void insertAccommodationGuestRoles(@Nullable final AccommodationGuestRoleEntity accommodationGuestRoleEntities) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.a5
            public final Object invoke(Object obj) {
                return ResortItemDao_Impl.insertAccommodationGuestRoles$lambda$0(this.a, accommodationGuestRoleEntities, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao
    public void insertAccommodations(@Nullable final AccommodationEntity accommodationEntities) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.s4
            public final Object invoke(Object obj) {
                return ResortItemDao_Impl.insertAccommodations$lambda$0(this.a, accommodationEntities, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ResortItemDao
    public void insertResorts(@Nullable final ResortItemEntity resortItemEntities) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.z4
            public final Object invoke(Object obj) {
                return ResortItemDao_Impl.insertResorts$lambda$0(this.a, resortItemEntities, (q9.b) obj);
            }
        });
    }
}
