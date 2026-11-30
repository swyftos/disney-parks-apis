package com.disney.wdpro.itinerary_cache.domain.interactor.dao;

import androidx.room.f0;
import androidx.room.j;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryResponseEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import m9.c;
import m9.o;
import org.jetbrains.annotations.NotNull;
import q9.d;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/dao/ItineraryResponseDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/dao/ItineraryResponseDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryResponseEntity;", "itineraryResponse", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "insertItineraryResponse", "(Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryResponseEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", "id", "getItineraryResponse", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;)Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryResponseEntity;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfItineraryResponseEntity", "Landroidx/room/j;", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryResponseDao_Impl implements ItineraryResponseDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final f0 __db;

    @NotNull
    private final j<ItineraryResponseEntity> __insertAdapterOfItineraryResponseEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/dao/ItineraryResponseDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ItineraryResponseDao_Impl(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfItineraryResponseEntity = new j<ItineraryResponseEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `itinerary_response` (`id`,`logged_in_guest_id`,`destination_id`,`on_boarding_party_today`,`friends`,`profiles`) VALUES (?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(d statement, ItineraryResponseEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(entity.getLoggedInGuestId());
                if (strSecurityStringWrapperToString2 == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, strSecurityStringWrapperToString2);
                }
                String strSecurityStringWrapperToString3 = CommonTypesConverter.securityStringWrapperToString(entity.getDestinationId());
                if (strSecurityStringWrapperToString3 == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, strSecurityStringWrapperToString3);
                }
                statement.f(4, entity.isOnBoardingPartyToday() ? 1L : 0L);
                String strSecurityStringWrapperToString4 = CommonTypesConverter.securityStringWrapperToString(entity.getFriends());
                if (strSecurityStringWrapperToString4 == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, strSecurityStringWrapperToString4);
                }
                String strSecurityStringWrapperToString5 = CommonTypesConverter.securityStringWrapperToString(entity.getProfiles());
                if (strSecurityStringWrapperToString5 == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, strSecurityStringWrapperToString5);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItineraryResponseEntity getItineraryResponse$lambda$0(String str, SecurityStringWrapper securityStringWrapper, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        d dVarD0 = bVar.D0(str);
        try {
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarD0.h(1);
            } else {
                dVarD0.U0(1, strSecurityStringWrapperToString);
            }
            int iD = o.d(dVarD0, "id");
            int iD2 = o.d(dVarD0, "logged_in_guest_id");
            int iD3 = o.d(dVarD0, "destination_id");
            int iD4 = o.d(dVarD0, "on_boarding_party_today");
            int iD5 = o.d(dVarD0, "friends");
            int iD6 = o.d(dVarD0, "profiles");
            if (!dVarD0.B0()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.disney.wdpro.itinerary_cache.model.entity.ItineraryResponseEntity'.");
            }
            String strR1 = null;
            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD) ? null : dVarD0.R1(iD));
            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper, "stringToSecurityStringWrapper(...)");
            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper2 = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD2) ? null : dVarD0.R1(iD2));
            Intrinsics.checkNotNullExpressionValue(securityStringWrapperStringToSecurityStringWrapper2, "stringToSecurityStringWrapper(...)");
            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper3 = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3));
            boolean z = ((int) dVarD0.getLong(iD4)) != 0;
            SecurityStringWrapper securityStringWrapperStringToSecurityStringWrapper4 = CommonTypesConverter.stringToSecurityStringWrapper(dVarD0.isNull(iD5) ? null : dVarD0.R1(iD5));
            if (!dVarD0.isNull(iD6)) {
                strR1 = dVarD0.R1(iD6);
            }
            ItineraryResponseEntity itineraryResponseEntity = new ItineraryResponseEntity(securityStringWrapperStringToSecurityStringWrapper, securityStringWrapperStringToSecurityStringWrapper2, securityStringWrapperStringToSecurityStringWrapper3, z, securityStringWrapperStringToSecurityStringWrapper4, CommonTypesConverter.stringToSecurityStringWrapper(strR1));
            dVarD0.close();
            return itineraryResponseEntity;
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertItineraryResponse$lambda$0(ItineraryResponseDao_Impl itineraryResponseDao_Impl, ItineraryResponseEntity itineraryResponseEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        itineraryResponseDao_Impl.__insertAdapterOfItineraryResponseEntity.insert(bVar, itineraryResponseEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao
    @NotNull
    public ItineraryResponseEntity getItineraryResponse(@NotNull final SecurityStringWrapper id) {
        Intrinsics.checkNotNullParameter(id, "id");
        final String str = "SELECT * FROM itinerary_response WHERE id = ?";
        return (ItineraryResponseEntity) c.e(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.dao.b
            public final Object invoke(Object obj) {
                return ItineraryResponseDao_Impl.getItineraryResponse$lambda$0(str, id, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao
    public void insertItineraryResponse(@NotNull final ItineraryResponseEntity itineraryResponse) {
        Intrinsics.checkNotNullParameter(itineraryResponse, "itineraryResponse");
        c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.dao.a
            public final Object invoke(Object obj) {
                return ItineraryResponseDao_Impl.insertItineraryResponse$lambda$0(this.a, itineraryResponse, (q9.b) obj);
            }
        });
    }
}
