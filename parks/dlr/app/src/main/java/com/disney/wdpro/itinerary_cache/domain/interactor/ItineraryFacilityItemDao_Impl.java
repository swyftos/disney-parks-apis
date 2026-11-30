package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryFacilityItemEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryFacilityItemDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryFacilityItemDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryFacilityItemEntity;", "itineraryFacilityItemEntity", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "insertItems", "(Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryFacilityItemEntity;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfItineraryFacilityItemEntity", "Landroidx/room/j;", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryFacilityItemDao_Impl implements ItineraryFacilityItemDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<ItineraryFacilityItemEntity> __insertAdapterOfItineraryFacilityItemEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryFacilityItemDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ItineraryFacilityItemDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfItineraryFacilityItemEntity = new androidx.room.j<ItineraryFacilityItemEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryFacilityItemDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `itinerary_facility_item` (`facility_itinerary_id`,`facility_id`,`facility_name`,`facility_avatar_url`,`land`,`location`,`resort_area`,`resort_check_in_time`,`resort_check_out_time`,`dine_event`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, ItineraryFacilityItemEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getItineraryId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(entity.getFacilityId());
                if (strSecurityStringWrapperToString2 == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, strSecurityStringWrapperToString2);
                }
                String facilityName = entity.getFacilityName();
                if (facilityName == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, facilityName);
                }
                String facilityAvatarUrl = entity.getFacilityAvatarUrl();
                if (facilityAvatarUrl == null) {
                    statement.h(4);
                } else {
                    statement.U0(4, facilityAvatarUrl);
                }
                String land = entity.getLand();
                if (land == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, land);
                }
                String location = entity.getLocation();
                if (location == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, location);
                }
                String resortArea = entity.getResortArea();
                if (resortArea == null) {
                    statement.h(7);
                } else {
                    statement.U0(7, resortArea);
                }
                String resortCheckInTime = entity.getResortCheckInTime();
                if (resortCheckInTime == null) {
                    statement.h(8);
                } else {
                    statement.U0(8, resortCheckInTime);
                }
                String resortCheckOutTime = entity.getResortCheckOutTime();
                if (resortCheckOutTime == null) {
                    statement.h(9);
                } else {
                    statement.U0(9, resortCheckOutTime);
                }
                String dineEvent = entity.getDineEvent();
                if (dineEvent == null) {
                    statement.h(10);
                } else {
                    statement.U0(10, dineEvent);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertItems$lambda$0(ItineraryFacilityItemDao_Impl itineraryFacilityItemDao_Impl, ItineraryFacilityItemEntity itineraryFacilityItemEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        itineraryFacilityItemDao_Impl.__insertAdapterOfItineraryFacilityItemEntity.insert(bVar, itineraryFacilityItemEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryFacilityItemDao
    public void insertItems(@Nullable final ItineraryFacilityItemEntity itineraryFacilityItemEntity) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.s2
            public final Object invoke(Object obj) {
                return ItineraryFacilityItemDao_Impl.insertItems$lambda$0(this.a, itineraryFacilityItemEntity, (q9.b) obj);
            }
        });
    }
}
