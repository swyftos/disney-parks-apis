package com.disney.wdpro.eservices_ui.commons.config;

import androidx.room.f0;
import com.disney.wdpro.eservices_ui.commons.dto.CtaLabelEntity;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0010\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\u0010\u0010\u000bJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/CtaLabelDao_Impl;", "Lcom/disney/wdpro/eservices_ui/commons/config/CtaLabelDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/CtaLabelEntity;", "ctaLabels", "", "insertCtaLabels", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ctaLabelEntity", "insertCtaLabel", "(Lcom/disney/wdpro/eservices_ui/commons/dto/CtaLabelEntity;)J", "", "deleteCtaLabels", "getCtaLabels", "()Ljava/util/List;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfCtaLabelEntity", "Landroidx/room/j;", "Landroidx/room/h;", "__deleteAdapterOfCtaLabelEntity", "Landroidx/room/h;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CtaLabelDao_Impl extends CtaLabelDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final f0 __db;

    @NotNull
    private final androidx.room.h<CtaLabelEntity> __deleteAdapterOfCtaLabelEntity;

    @NotNull
    private final androidx.room.j<CtaLabelEntity> __insertAdapterOfCtaLabelEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/CtaLabelDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public CtaLabelDao_Impl(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfCtaLabelEntity = new androidx.room.j<CtaLabelEntity>() { // from class: com.disney.wdpro.eservices_ui.commons.config.CtaLabelDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `CtaLabel` (`id`,`pageName`,`text`,`primary`,`deepLink`,`analyticsTrackAction`,`contentDetailId`) VALUES (?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, CtaLabelEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                Long id = entity.getId();
                if (id == null) {
                    statement.h(1);
                } else {
                    statement.f(1, id.longValue());
                }
                statement.U0(2, entity.getPageName());
                statement.U0(3, entity.getText());
                statement.f(4, entity.getPrimary() ? 1L : 0L);
                statement.U0(5, entity.getDeepLink());
                statement.U0(6, entity.getAnalyticsTrackAction());
                statement.f(7, entity.getContentDetailId());
            }
        };
        this.__deleteAdapterOfCtaLabelEntity = new androidx.room.h<CtaLabelEntity>() { // from class: com.disney.wdpro.eservices_ui.commons.config.CtaLabelDao_Impl.2
            protected String createQuery() {
                return "DELETE FROM `CtaLabel` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, CtaLabelEntity entity) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteCtaLabels$lambda$0(CtaLabelDao_Impl ctaLabelDao_Impl, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return ctaLabelDao_Impl.__deleteAdapterOfCtaLabelEntity.handleMultiple(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getCtaLabels$lambda$0(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            int iD = m9.o.d(dVarD0, "id");
            int iD2 = m9.o.d(dVarD0, "pageName");
            int iD3 = m9.o.d(dVarD0, "text");
            int iD4 = m9.o.d(dVarD0, "primary");
            int iD5 = m9.o.d(dVarD0, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
            int iD6 = m9.o.d(dVarD0, "analyticsTrackAction");
            int iD7 = m9.o.d(dVarD0, "contentDetailId");
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                arrayList.add(new CtaLabelEntity(dVarD0.isNull(iD) ? null : Long.valueOf(dVarD0.getLong(iD)), dVarD0.R1(iD2), dVarD0.R1(iD3), ((int) dVarD0.getLong(iD4)) != 0, dVarD0.R1(iD5), dVarD0.R1(iD6), dVarD0.getLong(iD7)));
            }
            return arrayList;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertCtaLabel$lambda$0(CtaLabelDao_Impl ctaLabelDao_Impl, CtaLabelEntity ctaLabelEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return ctaLabelDao_Impl.__insertAdapterOfCtaLabelEntity.insertAndReturnId(bVar, ctaLabelEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List insertCtaLabels$lambda$0(CtaLabelDao_Impl ctaLabelDao_Impl, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return ctaLabelDao_Impl.__insertAdapterOfCtaLabelEntity.insertAndReturnIdsList(bVar, list);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.CtaLabelDao
    @Nullable
    public Object deleteCtaLabels(@NotNull final List<CtaLabelEntity> list, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.k
            public final Object invoke(Object obj) {
                return Integer.valueOf(CtaLabelDao_Impl.deleteCtaLabels$lambda$0(this.a, list, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.CtaLabelDao
    @NotNull
    public List<CtaLabelEntity> getCtaLabels() {
        final String str = "SELECT * FROM CtaLabel";
        return (List) m9.c.e(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.i
            public final Object invoke(Object obj) {
                return CtaLabelDao_Impl.getCtaLabels$lambda$0(str, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.CtaLabelDao
    public long insertCtaLabel(@NotNull final CtaLabelEntity ctaLabelEntity) {
        Intrinsics.checkNotNullParameter(ctaLabelEntity, "ctaLabelEntity");
        return ((Number) m9.c.e(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.h
            public final Object invoke(Object obj) {
                return Long.valueOf(CtaLabelDao_Impl.insertCtaLabel$lambda$0(this.a, ctaLabelEntity, (q9.b) obj));
            }
        })).longValue();
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.CtaLabelDao
    @Nullable
    public Object insertCtaLabels(@NotNull final List<CtaLabelEntity> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.j
            public final Object invoke(Object obj) {
                return CtaLabelDao_Impl.insertCtaLabels$lambda$0(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }
}
