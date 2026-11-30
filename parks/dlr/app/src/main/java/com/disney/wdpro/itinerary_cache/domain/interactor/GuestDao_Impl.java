package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.model.entity.GuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity;
import com.disney.wdpro.itinerary_cache.model.util.CommonTypesConverter;
import com.disney.wdpro.itinerary_cache.model.util.GuestConverter;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/GuestDao_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/GuestDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestEntity;", "guestEntities", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "insertGuests", "(Lcom/disney/wdpro/itinerary_cache/model/entity/GuestEntity;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;", "guestIdentifierEntities", "insertGuestIdentifiers", "(Lcom/disney/wdpro/itinerary_cache/model/entity/GuestIdentifierEntity;)V", "Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;", "guestRelationshipEntity", "insertGuestRelationship", "(Lcom/disney/wdpro/itinerary_cache/model/entity/GuestRelationshipEntity;)V", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "cleanGuests", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;)V", "cleanAllNotUsed", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfGuestEntity", "Landroidx/room/j;", "__insertAdapterOfGuestIdentifierEntity", "__insertAdapterOfGuestRelationshipEntity", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestDao_Impl implements GuestDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final androidx.room.f0 __db;

    @NotNull
    private final androidx.room.j<GuestEntity> __insertAdapterOfGuestEntity;

    @NotNull
    private final androidx.room.j<GuestIdentifierEntity> __insertAdapterOfGuestIdentifierEntity;

    @NotNull
    private final androidx.room.j<GuestRelationshipEntity> __insertAdapterOfGuestRelationshipEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/GuestDao_Impl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getRequiredConverters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public GuestDao_Impl(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfGuestEntity = new androidx.room.j<GuestEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.GuestDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `guest` (`id`,`user_swid`,`swid`,`guid`,`age_group`,`profile_href`,`first_name`,`last_name`,`avatar_id`,`guest_id`,`group_id`,`access_classification`,`group_classification`,`group_classification_description`,`age`,`guest_type`,`avatar`,`emails`,`phones`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, GuestEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getXid());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String userSwid = entity.getUserSwid();
                if (userSwid == null) {
                    statement.h(2);
                } else {
                    statement.U0(2, userSwid);
                }
                String strSecurityStringWrapperToString2 = CommonTypesConverter.securityStringWrapperToString(entity.getSwid());
                if (strSecurityStringWrapperToString2 == null) {
                    statement.h(3);
                } else {
                    statement.U0(3, strSecurityStringWrapperToString2);
                }
                String strSecurityStringWrapperToString3 = CommonTypesConverter.securityStringWrapperToString(entity.getGuid());
                if (strSecurityStringWrapperToString3 == null) {
                    statement.h(4);
                } else {
                    statement.U0(4, strSecurityStringWrapperToString3);
                }
                String strSecurityStringWrapperToString4 = CommonTypesConverter.securityStringWrapperToString(entity.getAgeGroup());
                if (strSecurityStringWrapperToString4 == null) {
                    statement.h(5);
                } else {
                    statement.U0(5, strSecurityStringWrapperToString4);
                }
                String profileHref = entity.getProfileHref();
                if (profileHref == null) {
                    statement.h(6);
                } else {
                    statement.U0(6, profileHref);
                }
                String strSecurityStringWrapperToString5 = CommonTypesConverter.securityStringWrapperToString(entity.getFirstName());
                if (strSecurityStringWrapperToString5 == null) {
                    statement.h(7);
                } else {
                    statement.U0(7, strSecurityStringWrapperToString5);
                }
                String strSecurityStringWrapperToString6 = CommonTypesConverter.securityStringWrapperToString(entity.getLastName());
                if (strSecurityStringWrapperToString6 == null) {
                    statement.h(8);
                } else {
                    statement.U0(8, strSecurityStringWrapperToString6);
                }
                String avatarId = entity.getAvatarId();
                if (avatarId == null) {
                    statement.h(9);
                } else {
                    statement.U0(9, avatarId);
                }
                String guestId = entity.getGuestId();
                if (guestId == null) {
                    statement.h(10);
                } else {
                    statement.U0(10, guestId);
                }
                String groupId = entity.getGroupId();
                if (groupId == null) {
                    statement.h(11);
                } else {
                    statement.U0(11, groupId);
                }
                String strAccessClassificationTypeToString = GuestConverter.accessClassificationTypeToString(entity.getAccessClassification());
                if (strAccessClassificationTypeToString == null) {
                    statement.h(12);
                } else {
                    statement.U0(12, strAccessClassificationTypeToString);
                }
                String strGroupClassificationTypeToString = GuestConverter.groupClassificationTypeToString(entity.getGroupClassification());
                if (strGroupClassificationTypeToString == null) {
                    statement.h(13);
                } else {
                    statement.U0(13, strGroupClassificationTypeToString);
                }
                String groupClassificationDescription = entity.getGroupClassificationDescription();
                if (groupClassificationDescription == null) {
                    statement.h(14);
                } else {
                    statement.U0(14, groupClassificationDescription);
                }
                statement.f(15, entity.getAge());
                String guestType = entity.getGuestType();
                if (guestType == null) {
                    statement.h(16);
                } else {
                    statement.U0(16, guestType);
                }
                String strAvatarToString = GuestConverter.avatarToString(entity.getAvatar());
                if (strAvatarToString == null) {
                    statement.h(17);
                } else {
                    statement.U0(17, strAvatarToString);
                }
                String strEmailsToString = GuestConverter.emailsToString(entity.getEmails());
                if (strEmailsToString == null) {
                    statement.h(18);
                } else {
                    statement.U0(18, strEmailsToString);
                }
                String strPhonesToString = GuestConverter.phonesToString(entity.getPhones());
                if (strPhonesToString == null) {
                    statement.h(19);
                } else {
                    statement.U0(19, strPhonesToString);
                }
            }
        };
        this.__insertAdapterOfGuestIdentifierEntity = new androidx.room.j<GuestIdentifierEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.GuestDao_Impl.2
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `guest_identifier` (`guest_id`,`value`,`type`) VALUES (?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, GuestIdentifierEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getGuestId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String value = entity.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                statement.U0(2, value);
                String type = entity.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                statement.U0(3, type);
            }
        };
        this.__insertAdapterOfGuestRelationshipEntity = new androidx.room.j<GuestRelationshipEntity>() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.GuestDao_Impl.3
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `guest_relationship` (`guest_id`,`relationship`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, GuestRelationshipEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(entity.getGuestId());
                if (strSecurityStringWrapperToString == null) {
                    statement.h(1);
                } else {
                    statement.U0(1, strSecurityStringWrapperToString);
                }
                String relationship = entity.getRelationship();
                Intrinsics.checkNotNullExpressionValue(relationship, "getRelationship(...)");
                statement.U0(2, relationship);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cleanAllNotUsed$lambda$0(String str, SecurityStringWrapper securityStringWrapper, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarD0.h(1);
            } else {
                dVarD0.U0(1, strSecurityStringWrapperToString);
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cleanGuests$lambda$0(String str, SecurityStringWrapper securityStringWrapper, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            String strSecurityStringWrapperToString = CommonTypesConverter.securityStringWrapperToString(securityStringWrapper);
            if (strSecurityStringWrapperToString == null) {
                dVarD0.h(1);
            } else {
                dVarD0.U0(1, strSecurityStringWrapperToString);
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertGuestIdentifiers$lambda$0(GuestDao_Impl guestDao_Impl, GuestIdentifierEntity guestIdentifierEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        guestDao_Impl.__insertAdapterOfGuestIdentifierEntity.insert(bVar, guestIdentifierEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertGuestRelationship$lambda$0(GuestDao_Impl guestDao_Impl, GuestRelationshipEntity guestRelationshipEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        guestDao_Impl.__insertAdapterOfGuestRelationshipEntity.insert(bVar, guestRelationshipEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertGuests$lambda$0(GuestDao_Impl guestDao_Impl, GuestEntity guestEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        guestDao_Impl.__insertAdapterOfGuestEntity.insert(bVar, guestEntity);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.GuestDao
    public void cleanAllNotUsed(@Nullable final SecurityStringWrapper swid) {
        final String str = "DELETE FROM guest WHERE user_swid = ? AND id not in (   SELECT guest_id FROM itinerary_guest    UNION   SELECT guest_id from accommodation_guest )";
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.e1
            public final Object invoke(Object obj) {
                return GuestDao_Impl.cleanAllNotUsed$lambda$0(str, swid, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.GuestDao
    public void cleanGuests(@Nullable final SecurityStringWrapper swid) {
        final String str = "DELETE FROM guest WHERE user_swid != ?";
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.b1
            public final Object invoke(Object obj) {
                return GuestDao_Impl.cleanGuests$lambda$0(str, swid, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.GuestDao
    public void insertGuestIdentifiers(@Nullable final GuestIdentifierEntity guestIdentifierEntities) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.d1
            public final Object invoke(Object obj) {
                return GuestDao_Impl.insertGuestIdentifiers$lambda$0(this.a, guestIdentifierEntities, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.GuestDao
    public void insertGuestRelationship(@Nullable final GuestRelationshipEntity guestRelationshipEntity) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.c1
            public final Object invoke(Object obj) {
                return GuestDao_Impl.insertGuestRelationship$lambda$0(this.a, guestRelationshipEntity, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.GuestDao
    public void insertGuests(@Nullable final GuestEntity guestEntities) {
        m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.a1
            public final Object invoke(Object obj) {
                return GuestDao_Impl.insertGuests$lambda$0(this.a, guestEntities, (q9.b) obj);
            }
        });
    }
}
