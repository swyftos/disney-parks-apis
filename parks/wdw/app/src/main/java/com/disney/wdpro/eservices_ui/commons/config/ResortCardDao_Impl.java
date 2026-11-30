package com.disney.wdpro.eservices_ui.commons.config;

import androidx.room.f0;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailWithCtaLabels;
import com.disney.wdpro.eservices_ui.commons.dto.CtaLabelEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ResortCardEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ResortCardWithContentDetailAndCtaLabels;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 02\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t0\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ResortCardDao_Impl;", "Lcom/disney/wdpro/eservices_ui/commons/config/ResortCardDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/b0;", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/CtaLabelEntity;", "_map", "", "__fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity", "(Lq9/b;Landroidx/collection/b0;)V", "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailWithCtaLabels;", "__fetchRelationshipContentDetailAscomDisneyWdproEservicesUiCommonsDtoContentDetailWithCtaLabels", "Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;", "resortCardEntity", "", "insertResortCard", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resortCards", "insertResortCards", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertResortCardForTesting", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;)J", "", "deleteResortCard", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;)I", "facilityId", "Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardWithContentDetailAndCtaLabels;", "getResortCardByFacility", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResortCards", "()Ljava/util/List;", "getResortCardByFacilityATest", "(J)Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardWithContentDetailAndCtaLabels;", "deleteResortCards", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfResortCardEntity", "Landroidx/room/j;", "Landroidx/room/h;", "__deleteAdapterOfResortCardEntity", "Landroidx/room/h;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortCardDao_Impl extends ResortCardDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final f0 __db;

    @NotNull
    private final androidx.room.h<ResortCardEntity> __deleteAdapterOfResortCardEntity;

    @NotNull
    private final androidx.room.j<ResortCardEntity> __insertAdapterOfResortCardEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ResortCardDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ResortCardDao_Impl(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfResortCardEntity = new androidx.room.j<ResortCardEntity>() { // from class: com.disney.wdpro.eservices_ui.commons.config.ResortCardDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `ResortCard` (`id`,`facilityId`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, ResortCardEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                Long id = entity.getId();
                if (id == null) {
                    statement.h(1);
                } else {
                    statement.f(1, id.longValue());
                }
                statement.f(2, entity.getFacilityId());
            }
        };
        this.__deleteAdapterOfResortCardEntity = new androidx.room.h<ResortCardEntity>() { // from class: com.disney.wdpro.eservices_ui.commons.config.ResortCardDao_Impl.2
            protected String createQuery() {
                return "DELETE FROM `ResortCard` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, ResortCardEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                Long id = entity.getId();
                if (id == null) {
                    statement.h(1);
                } else {
                    statement.f(1, id.longValue());
                }
            }
        };
    }

    private final void __fetchRelationshipContentDetailAscomDisneyWdproEservicesUiCommonsDtoContentDetailWithCtaLabels(final q9.b _connection, androidx.collection.b0<List<ContentDetailWithCtaLabels>> _map) {
        List arrayList;
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.v
                public final Object invoke(Object obj) {
                    return ResortCardDao_Impl.__fetchRelationshipContentDetailAscomDisneyWdproEservicesUiCommonsDtoContentDetailWithCtaLabels$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`title`,`state`,`description`,`resortCardId` FROM `ContentDetail` WHERE `resortCardId` IN (");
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
            int iC = m9.o.c(dVarC0, "resortCardId");
            if (iC == -1) {
                dVarC0.close();
                return;
            }
            androidx.collection.b0<List<CtaLabelEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                Long lValueOf = dVarC0.isNull(0) ? null : Long.valueOf(dVarC0.getLong(0));
                if (lValueOf != null && !b0Var.c(lValueOf.longValue())) {
                    b0Var.h(lValueOf.longValue(), new ArrayList());
                }
            }
            dVarC0.reset();
            __fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity(_connection, b0Var);
            while (dVarC0.A0()) {
                List list = (List) _map.d(dVarC0.getLong(iC));
                if (list != null) {
                    ContentDetailEntity contentDetailEntity = new ContentDetailEntity(dVarC0.isNull(0) ? null : Long.valueOf(dVarC0.getLong(0)), dVarC0.L1(1), dVarC0.L1(2), dVarC0.L1(3), dVarC0.getLong(4));
                    Long lValueOf2 = dVarC0.isNull(0) ? null : Long.valueOf(dVarC0.getLong(0));
                    if (lValueOf2 != null) {
                        Object objD = b0Var.d(lValueOf2.longValue());
                        if (objD == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList = (List) objD;
                    } else {
                        arrayList = new ArrayList();
                    }
                    list.add(new ContentDetailWithCtaLabels(contentDetailEntity, arrayList));
                }
            }
            dVarC0.close();
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipContentDetailAscomDisneyWdproEservicesUiCommonsDtoContentDetailWithCtaLabels$lambda$0(ResortCardDao_Impl resortCardDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        resortCardDao_Impl.__fetchRelationshipContentDetailAscomDisneyWdproEservicesUiCommonsDtoContentDetailWithCtaLabels(bVar, b0Var);
        return Unit.INSTANCE;
    }

    private final void __fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity(final q9.b _connection, androidx.collection.b0<List<CtaLabelEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.s
                public final Object invoke(Object obj) {
                    return ResortCardDao_Impl.__fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `id`,`pageName`,`text`,`primary`,`deepLink`,`analyticsTrackAction`,`contentDetailId` FROM `CtaLabel` WHERE `contentDetailId` IN (");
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
            int iC = m9.o.c(dVarC0, "contentDetailId");
            if (iC == -1) {
                return;
            }
            while (dVarC0.A0()) {
                List list = (List) _map.d(dVarC0.getLong(iC));
                if (list != null) {
                    list.add(new CtaLabelEntity(dVarC0.isNull(0) ? null : Long.valueOf(dVarC0.getLong(0)), dVarC0.L1(1), dVarC0.L1(2), ((int) dVarC0.getLong(3)) != 0, dVarC0.L1(4), dVarC0.L1(5), dVarC0.getLong(6)));
                }
            }
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit __fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity$lambda$0(ResortCardDao_Impl resortCardDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        resortCardDao_Impl.__fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteResortCard$lambda$0(ResortCardDao_Impl resortCardDao_Impl, ResortCardEntity resortCardEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return resortCardDao_Impl.__deleteAdapterOfResortCardEntity.handle(bVar, resortCardEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteResortCards$lambda$0(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.A0();
            return m9.n.b(bVar);
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResortCardWithContentDetailAndCtaLabels getResortCardByFacility$lambda$0(String str, long j, ResortCardDao_Impl resortCardDao_Impl, q9.b bVar) {
        List arrayList;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, j);
            int iD = m9.o.d(dVarC0, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
            int iD2 = m9.o.d(dVarC0, "facilityId");
            ResortCardWithContentDetailAndCtaLabels resortCardWithContentDetailAndCtaLabels = null;
            Long lValueOf = null;
            androidx.collection.b0<List<ContentDetailWithCtaLabels>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                Long lValueOf2 = dVarC0.isNull(iD) ? null : Long.valueOf(dVarC0.getLong(iD));
                if (lValueOf2 != null && !b0Var.c(lValueOf2.longValue())) {
                    b0Var.h(lValueOf2.longValue(), new ArrayList());
                }
            }
            dVarC0.reset();
            resortCardDao_Impl.__fetchRelationshipContentDetailAscomDisneyWdproEservicesUiCommonsDtoContentDetailWithCtaLabels(bVar, b0Var);
            if (dVarC0.A0()) {
                ResortCardEntity resortCardEntity = new ResortCardEntity(dVarC0.isNull(iD) ? null : Long.valueOf(dVarC0.getLong(iD)), dVarC0.getLong(iD2));
                if (!dVarC0.isNull(iD)) {
                    lValueOf = Long.valueOf(dVarC0.getLong(iD));
                }
                if (lValueOf != null) {
                    Object objD = b0Var.d(lValueOf.longValue());
                    if (objD == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList = (List) objD;
                } else {
                    arrayList = new ArrayList();
                }
                resortCardWithContentDetailAndCtaLabels = new ResortCardWithContentDetailAndCtaLabels(resortCardEntity, arrayList);
            }
            dVarC0.close();
            return resortCardWithContentDetailAndCtaLabels;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResortCardWithContentDetailAndCtaLabels getResortCardByFacilityATest$lambda$0(String str, long j, ResortCardDao_Impl resortCardDao_Impl, q9.b bVar) {
        List arrayList;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, j);
            int iD = m9.o.d(dVarC0, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
            int iD2 = m9.o.d(dVarC0, "facilityId");
            ResortCardWithContentDetailAndCtaLabels resortCardWithContentDetailAndCtaLabels = null;
            Long lValueOf = null;
            androidx.collection.b0<List<ContentDetailWithCtaLabels>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                Long lValueOf2 = dVarC0.isNull(iD) ? null : Long.valueOf(dVarC0.getLong(iD));
                if (lValueOf2 != null && !b0Var.c(lValueOf2.longValue())) {
                    b0Var.h(lValueOf2.longValue(), new ArrayList());
                }
            }
            dVarC0.reset();
            resortCardDao_Impl.__fetchRelationshipContentDetailAscomDisneyWdproEservicesUiCommonsDtoContentDetailWithCtaLabels(bVar, b0Var);
            if (dVarC0.A0()) {
                ResortCardEntity resortCardEntity = new ResortCardEntity(dVarC0.isNull(iD) ? null : Long.valueOf(dVarC0.getLong(iD)), dVarC0.getLong(iD2));
                if (!dVarC0.isNull(iD)) {
                    lValueOf = Long.valueOf(dVarC0.getLong(iD));
                }
                if (lValueOf != null) {
                    Object objD = b0Var.d(lValueOf.longValue());
                    if (objD == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList = (List) objD;
                } else {
                    arrayList = new ArrayList();
                }
                resortCardWithContentDetailAndCtaLabels = new ResortCardWithContentDetailAndCtaLabels(resortCardEntity, arrayList);
            }
            dVarC0.close();
            return resortCardWithContentDetailAndCtaLabels;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getResortCards$lambda$0(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            int iD = m9.o.d(dVarC0, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
            int iD2 = m9.o.d(dVarC0, "facilityId");
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                arrayList.add(new ResortCardEntity(dVarC0.isNull(iD) ? null : Long.valueOf(dVarC0.getLong(iD)), dVarC0.getLong(iD2)));
            }
            return arrayList;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertResortCard$lambda$0(ResortCardDao_Impl resortCardDao_Impl, ResortCardEntity resortCardEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return resortCardDao_Impl.__insertAdapterOfResortCardEntity.insertAndReturnId(bVar, resortCardEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertResortCardForTesting$lambda$0(ResortCardDao_Impl resortCardDao_Impl, ResortCardEntity resortCardEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return resortCardDao_Impl.__insertAdapterOfResortCardEntity.insertAndReturnId(bVar, resortCardEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List insertResortCards$lambda$0(ResortCardDao_Impl resortCardDao_Impl, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return resortCardDao_Impl.__insertAdapterOfResortCardEntity.insertAndReturnIdsList(bVar, list);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortCardDao
    public int deleteResortCard(@NotNull final ResortCardEntity resortCardEntity) {
        Intrinsics.checkNotNullParameter(resortCardEntity, "resortCardEntity");
        return ((Number) m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.q
            public final Object invoke(Object obj) {
                return Integer.valueOf(ResortCardDao_Impl.deleteResortCard$lambda$0(this.a, resortCardEntity, (q9.b) obj));
            }
        })).intValue();
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortCardDao
    @Nullable
    public Object deleteResortCards(@NotNull Continuation<? super Integer> continuation) {
        final String str = "DELETE FROM ResortCard";
        return m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.y
            public final Object invoke(Object obj) {
                return Integer.valueOf(ResortCardDao_Impl.deleteResortCards$lambda$0(str, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortCardDao
    @Nullable
    public Object getResortCardByFacility(final long j, @NotNull Continuation<? super ResortCardWithContentDetailAndCtaLabels> continuation) {
        final String str = "SELECT * FROM ResortCard WHERE facilityId=?";
        return m9.c.h(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.t
            public final Object invoke(Object obj) {
                return ResortCardDao_Impl.getResortCardByFacility$lambda$0(str, j, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortCardDao
    @Nullable
    public ResortCardWithContentDetailAndCtaLabels getResortCardByFacilityATest(final long facilityId) {
        final String str = "SELECT * FROM ResortCard WHERE facilityId=?";
        return (ResortCardWithContentDetailAndCtaLabels) m9.c.f(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.p
            public final Object invoke(Object obj) {
                return ResortCardDao_Impl.getResortCardByFacilityATest$lambda$0(str, facilityId, this, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortCardDao
    @NotNull
    public List<ResortCardEntity> getResortCards() {
        final String str = "SELECT * FROM ResortCard";
        return (List) m9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.r
            public final Object invoke(Object obj) {
                return ResortCardDao_Impl.getResortCards$lambda$0(str, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortCardDao
    @Nullable
    public Object insertResortCard(@NotNull final ResortCardEntity resortCardEntity, @NotNull Continuation<? super Long> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.u
            public final Object invoke(Object obj) {
                return Long.valueOf(ResortCardDao_Impl.insertResortCard$lambda$0(this.a, resortCardEntity, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortCardDao
    public long insertResortCardForTesting(@NotNull final ResortCardEntity resortCardEntity) {
        Intrinsics.checkNotNullParameter(resortCardEntity, "resortCardEntity");
        return ((Number) m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.x
            public final Object invoke(Object obj) {
                return Long.valueOf(ResortCardDao_Impl.insertResortCardForTesting$lambda$0(this.a, resortCardEntity, (q9.b) obj));
            }
        })).longValue();
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ResortCardDao
    @Nullable
    public Object insertResortCards(@NotNull final List<ResortCardEntity> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.w
            public final Object invoke(Object obj) {
                return ResortCardDao_Impl.insertResortCards$lambda$0(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }
}
