package com.disney.wdpro.eservices_ui.commons.config;

import android.content.Context;
import androidx.room.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/wdpro/eservices_ui/commons/config/ResortCardDao;", "resortCardDao", "()Lcom/disney/wdpro/eservices_ui/commons/config/ResortCardDao;", "Lcom/disney/wdpro/eservices_ui/commons/config/ContentDetailDao;", "contentDetailDao", "()Lcom/disney/wdpro/eservices_ui/commons/config/ContentDetailDao;", "Lcom/disney/wdpro/eservices_ui/commons/config/CtaLabelDao;", "ctaLabelDao", "()Lcom/disney/wdpro/eservices_ui/commons/config/CtaLabelDao;", "Lcom/disney/wdpro/eservices_ui/commons/config/DatabaseInfoDao;", "databaseInfoDao", "()Lcom/disney/wdpro/eservices_ui/commons/config/DatabaseInfoDao;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ResortDatabase extends f0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DB_NAME = "resort_database.db";

    @Nullable
    private static volatile ResortDatabase INSTANCE = null;
    public static final int VERSION = 4;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase$Companion;", "", "<init>", "()V", "VERSION", "", "DB_NAME", "", "INSTANCE", "Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase;", "getInstance", "context", "Landroid/content/Context;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ResortDatabase getInstance(@NotNull Context context) {
            ResortDatabase resortDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            ResortDatabase resortDatabase2 = ResortDatabase.INSTANCE;
            if (resortDatabase2 != null) {
                return resortDatabase2;
            }
            synchronized (this) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                resortDatabase = (ResortDatabase) androidx.room.x.a(applicationContext, ResortDatabase.class, ResortDatabase.DB_NAME).f().e();
                ResortDatabase.INSTANCE = resortDatabase;
            }
            return resortDatabase;
        }

        private Companion() {
        }
    }

    @NotNull
    public abstract ContentDetailDao contentDetailDao();

    @NotNull
    public abstract CtaLabelDao ctaLabelDao();

    @NotNull
    public abstract DatabaseInfoDao databaseInfoDao();

    @NotNull
    public abstract ResortCardDao resortCardDao();
}
