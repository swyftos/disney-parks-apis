package com.disney.wdpro.eservices_ui.commons.component;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao;
import com.disney.wdpro.eservices_ui.commons.config.CtaLabelDao;
import com.disney.wdpro.eservices_ui.commons.config.DatabaseInfoDao;
import com.disney.wdpro.eservices_ui.commons.config.ResortCardDao;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0005H\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/component/ResortDataBaseModule;", "", "<init>", "()V", "provideResortDatabase", "Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase;", "context", "Landroid/content/Context;", "providesResortCardDao", "Lcom/disney/wdpro/eservices_ui/commons/config/ResortCardDao;", "db", "providesContentDetailDao", "Lcom/disney/wdpro/eservices_ui/commons/config/ContentDetailDao;", "providesCtaLabelDao", "Lcom/disney/wdpro/eservices_ui/commons/config/CtaLabelDao;", "providesDatabaseInfoDao", "Lcom/disney/wdpro/eservices_ui/commons/config/DatabaseInfoDao;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortDataBaseModule {
    @NotNull
    public final ResortDatabase provideResortDatabase(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ResortDatabase.INSTANCE.getInstance(context);
    }

    @Singleton
    @NotNull
    public final ContentDetailDao providesContentDetailDao(@NotNull ResortDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        return db.contentDetailDao();
    }

    @Singleton
    @NotNull
    public final CtaLabelDao providesCtaLabelDao(@NotNull ResortDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        return db.ctaLabelDao();
    }

    @Singleton
    @NotNull
    public final DatabaseInfoDao providesDatabaseInfoDao(@NotNull ResortDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        return db.databaseInfoDao();
    }

    @Singleton
    @NotNull
    public final ResortCardDao providesResortCardDao(@NotNull ResortDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        return db.resortCardDao();
    }
}
