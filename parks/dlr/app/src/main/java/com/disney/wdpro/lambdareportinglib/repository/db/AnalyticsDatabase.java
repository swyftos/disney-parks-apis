package com.disney.wdpro.lambdareportinglib.repository.db;

import android.content.Context;
import androidx.room.f0;
import androidx.room.x;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/wdpro/lambdareportinglib/repository/db/b;", "g", "()Lcom/disney/wdpro/lambdareportinglib/repository/db/b;", "Companion", "a", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AnalyticsDatabase extends f0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile AnalyticsDatabase instance;

    /* JADX INFO: renamed from: com.disney.wdpro.lambdareportinglib.repository.db.AnalyticsDatabase$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase$a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;", "a", "(Landroid/content/Context;)Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;", "b", "instance", "Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnalyticsDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsDatabase.kt\ncom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final AnalyticsDatabase a(Context context) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return (AnalyticsDatabase) x.a(applicationContext, AnalyticsDatabase.class, "analytics-database").e();
        }

        @NotNull
        public final AnalyticsDatabase b(@NotNull Context context) {
            AnalyticsDatabase analyticsDatabaseA;
            Intrinsics.checkNotNullParameter(context, "context");
            AnalyticsDatabase analyticsDatabase = AnalyticsDatabase.instance;
            if (analyticsDatabase != null) {
                return analyticsDatabase;
            }
            synchronized (this) {
                analyticsDatabaseA = AnalyticsDatabase.instance;
                if (analyticsDatabaseA == null) {
                    analyticsDatabaseA = AnalyticsDatabase.INSTANCE.a(context);
                    AnalyticsDatabase.instance = analyticsDatabaseA;
                }
            }
            return analyticsDatabaseA;
        }

        private Companion() {
        }
    }

    @NotNull
    public abstract b g();
}
