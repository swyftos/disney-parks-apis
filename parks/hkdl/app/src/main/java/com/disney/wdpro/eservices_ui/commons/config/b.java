package com.disney.wdpro.eservices_ui.commons.config;

import androidx.room.f0;
import androidx.room.h;
import androidx.room.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import ur.CtaLabelEntity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/b;", "Lpr/b;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Landroidx/room/f0;", "Landroidx/room/j;", "Lur/c;", "__insertAdapterOfCtaLabelEntity", "Landroidx/room/j;", "Landroidx/room/h;", "__deleteAdapterOfCtaLabelEntity", "Landroidx/room/h;", "Companion", "c", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends pr.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final f0 __db;
    private final h<CtaLabelEntity> __deleteAdapterOfCtaLabelEntity;
    private final j<CtaLabelEntity> __insertAdapterOfCtaLabelEntity;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/eservices_ui/commons/config/b$a", "Landroidx/room/j;", "Lur/c;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lur/c;)V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends j<CtaLabelEntity> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, CtaLabelEntity entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            Long id = entity.getId();
            if (id == null) {
                statement.p(1);
            } else {
                statement.d(1, id.longValue());
            }
            statement.S0(2, entity.getPageName());
            statement.S0(3, entity.getText());
            statement.d(4, entity.getPrimary() ? 1L : 0L);
            statement.S0(5, entity.getDeepLink());
            statement.S0(6, entity.getAnalyticsTrackAction());
            statement.d(7, entity.getContentDetailId());
        }

        protected String createQuery() {
            return "INSERT OR REPLACE INTO `CtaLabel` (`id`,`pageName`,`text`,`primary`,`deepLink`,`analyticsTrackAction`,`contentDetailId`) VALUES (?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.config.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/eservices_ui/commons/config/b$b", "Landroidx/room/h;", "Lur/c;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lur/c;)V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0047b extends h<CtaLabelEntity> {
        C0047b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, CtaLabelEntity entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            Long id = entity.getId();
            if (id == null) {
                statement.p(1);
            } else {
                statement.d(1, id.longValue());
            }
        }

        protected String createQuery() {
            return "DELETE FROM `CtaLabel` WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.config.b$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/b$c;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public b(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfCtaLabelEntity = new a();
        this.__deleteAdapterOfCtaLabelEntity = new C0047b();
    }
}
