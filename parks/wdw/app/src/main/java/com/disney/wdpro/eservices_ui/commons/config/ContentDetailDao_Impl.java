package com.disney.wdpro.eservices_ui.commons.config;

import androidx.room.f0;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailWithCtaLabels;
import com.disney.wdpro.eservices_ui.commons.dto.CtaLabelEntity;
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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u00182\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0096@¢\u0006\u0004\b\u001b\u0010\u0014J\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ContentDetailDao_Impl;", "Lcom/disney/wdpro/eservices_ui/commons/config/ContentDetailDao;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lq9/b;", "_connection", "Landroidx/collection/b0;", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/CtaLabelEntity;", "_map", "", "__fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity", "(Lq9/b;Landroidx/collection/b0;)V", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;", "contentDetails", "", "insertContentDetails", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentDetailEntity", "insertContentDetail", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;)J", "", "deleteContentDetail", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteContentDetails", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailWithCtaLabels;", "getResortCardsWithCtaLabels", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContentDetails", "()Ljava/util/List;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfContentDetailEntity", "Landroidx/room/j;", "Landroidx/room/h;", "__deleteAdapterOfContentDetailEntity", "Landroidx/room/h;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ContentDetailDao_Impl extends ContentDetailDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final f0 __db;

    @NotNull
    private final androidx.room.h<ContentDetailEntity> __deleteAdapterOfContentDetailEntity;

    @NotNull
    private final androidx.room.j<ContentDetailEntity> __insertAdapterOfContentDetailEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ContentDetailDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ContentDetailDao_Impl(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfContentDetailEntity = new androidx.room.j<ContentDetailEntity>() { // from class: com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `ContentDetail` (`id`,`title`,`state`,`description`,`resortCardId`) VALUES (?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, ContentDetailEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                Long id = entity.getId();
                if (id == null) {
                    statement.h(1);
                } else {
                    statement.f(1, id.longValue());
                }
                statement.R0(2, entity.getTitle());
                statement.R0(3, entity.getState());
                statement.R0(4, entity.getDescription());
                statement.f(5, entity.getResortCardId());
            }
        };
        this.__deleteAdapterOfContentDetailEntity = new androidx.room.h<ContentDetailEntity>() { // from class: com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao_Impl.2
            protected String createQuery() {
                return "DELETE FROM `ContentDetail` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, ContentDetailEntity entity) {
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

    private final void __fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity(final q9.b _connection, androidx.collection.b0<List<CtaLabelEntity>> _map) {
        if (_map.f()) {
            return;
        }
        if (_map.m() > 999) {
            m9.k.c(_map, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.f
                public final Object invoke(Object obj) {
                    return ContentDetailDao_Impl.__fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity$lambda$0(this.a, _connection, (androidx.collection.b0) obj);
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
    public static final Unit __fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity$lambda$0(ContentDetailDao_Impl contentDetailDao_Impl, q9.b bVar, androidx.collection.b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "_tmpMap");
        contentDetailDao_Impl.__fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity(bVar, b0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteContentDetail$lambda$0(ContentDetailDao_Impl contentDetailDao_Impl, ContentDetailEntity contentDetailEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return contentDetailDao_Impl.__deleteAdapterOfContentDetailEntity.handle(bVar, contentDetailEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteContentDetails$lambda$0(ContentDetailDao_Impl contentDetailDao_Impl, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return contentDetailDao_Impl.__deleteAdapterOfContentDetailEntity.handleMultiple(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getContentDetails$lambda$0(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            int iD = m9.o.d(dVarC0, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
            int iD2 = m9.o.d(dVarC0, "title");
            int iD3 = m9.o.d(dVarC0, "state");
            int iD4 = m9.o.d(dVarC0, ResortConfigurationModel.MB_DESC_KEY);
            int iD5 = m9.o.d(dVarC0, "resortCardId");
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                arrayList.add(new ContentDetailEntity(dVarC0.isNull(iD) ? null : Long.valueOf(dVarC0.getLong(iD)), dVarC0.L1(iD2), dVarC0.L1(iD3), dVarC0.L1(iD4), dVarC0.getLong(iD5)));
            }
            return arrayList;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentDetailWithCtaLabels getResortCardsWithCtaLabels$lambda$0(String str, int i, ContentDetailDao_Impl contentDetailDao_Impl, q9.b bVar) {
        List arrayList;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, i);
            int iD = m9.o.d(dVarC0, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
            int iD2 = m9.o.d(dVarC0, "title");
            int iD3 = m9.o.d(dVarC0, "state");
            int iD4 = m9.o.d(dVarC0, ResortConfigurationModel.MB_DESC_KEY);
            int iD5 = m9.o.d(dVarC0, "resortCardId");
            ContentDetailWithCtaLabels contentDetailWithCtaLabels = null;
            Long lValueOf = null;
            androidx.collection.b0<List<CtaLabelEntity>> b0Var = new androidx.collection.b0<>(0, 1, (DefaultConstructorMarker) null);
            while (dVarC0.A0()) {
                Long lValueOf2 = dVarC0.isNull(iD) ? null : Long.valueOf(dVarC0.getLong(iD));
                if (lValueOf2 != null && !b0Var.c(lValueOf2.longValue())) {
                    b0Var.h(lValueOf2.longValue(), new ArrayList());
                }
            }
            dVarC0.reset();
            contentDetailDao_Impl.__fetchRelationshipCtaLabelAscomDisneyWdproEservicesUiCommonsDtoCtaLabelEntity(bVar, b0Var);
            if (dVarC0.A0()) {
                ContentDetailEntity contentDetailEntity = new ContentDetailEntity(dVarC0.isNull(iD) ? null : Long.valueOf(dVarC0.getLong(iD)), dVarC0.L1(iD2), dVarC0.L1(iD3), dVarC0.L1(iD4), dVarC0.getLong(iD5));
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
                contentDetailWithCtaLabels = new ContentDetailWithCtaLabels(contentDetailEntity, arrayList);
            }
            dVarC0.close();
            return contentDetailWithCtaLabels;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertContentDetail$lambda$0(ContentDetailDao_Impl contentDetailDao_Impl, ContentDetailEntity contentDetailEntity, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return contentDetailDao_Impl.__insertAdapterOfContentDetailEntity.insertAndReturnId(bVar, contentDetailEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List insertContentDetails$lambda$0(ContentDetailDao_Impl contentDetailDao_Impl, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return contentDetailDao_Impl.__insertAdapterOfContentDetailEntity.insertAndReturnIdsList(bVar, list);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao
    @Nullable
    public Object deleteContentDetail(@NotNull final ContentDetailEntity contentDetailEntity, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.g
            public final Object invoke(Object obj) {
                return Integer.valueOf(ContentDetailDao_Impl.deleteContentDetail$lambda$0(this.a, contentDetailEntity, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao
    @Nullable
    public Object deleteContentDetails(@NotNull final List<ContentDetailEntity> list, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.a
            public final Object invoke(Object obj) {
                return Integer.valueOf(ContentDetailDao_Impl.deleteContentDetails$lambda$0(this.a, list, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao
    @NotNull
    public List<ContentDetailEntity> getContentDetails() {
        final String str = "SELECT * FROM ContentDetail";
        return (List) m9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.b
            public final Object invoke(Object obj) {
                return ContentDetailDao_Impl.getContentDetails$lambda$0(str, (q9.b) obj);
            }
        });
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao
    @Nullable
    public Object getResortCardsWithCtaLabels(final int i, @NotNull Continuation<? super ContentDetailWithCtaLabels> continuation) {
        final String str = "SELECT * FROM ContentDetail WHERE id =?";
        return m9.c.h(this.__db, true, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.d
            public final Object invoke(Object obj) {
                return ContentDetailDao_Impl.getResortCardsWithCtaLabels$lambda$0(str, i, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao
    public long insertContentDetail(@NotNull final ContentDetailEntity contentDetailEntity) {
        Intrinsics.checkNotNullParameter(contentDetailEntity, "contentDetailEntity");
        return ((Number) m9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.c
            public final Object invoke(Object obj) {
                return Long.valueOf(ContentDetailDao_Impl.insertContentDetail$lambda$0(this.a, contentDetailEntity, (q9.b) obj));
            }
        })).longValue();
    }

    @Override // com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao
    @Nullable
    public Object insertContentDetails(@NotNull final List<ContentDetailEntity> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.config.e
            public final Object invoke(Object obj) {
                return ContentDetailDao_Impl.insertContentDetails$lambda$0(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }
}
