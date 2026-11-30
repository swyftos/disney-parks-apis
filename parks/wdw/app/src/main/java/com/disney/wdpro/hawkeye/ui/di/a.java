package com.disney.wdpro.hawkeye.ui.di;

import android.content.Context;
import androidx.room.x;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStatesDatabase;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/di/a;", "", "<init>", "()V", "Lev/b;", "reporter", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "a", "(Lev/b;Landroid/content/Context;)Lcom/disney/wdpro/hawkeye/headless/api/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.di.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/di/a$a", "Lpt/a;", "Lpt/b;", "agtLogEvent", "", "a", "(Lpt/b;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0003a implements pt.a {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ ev.b $reporter;

        C0003a(ev.b bVar, String str) {
            this.$reporter = bVar;
            this.$moduleName = str;
        }

        public void a(pt.b agtLogEvent) {
            Intrinsics.checkNotNullParameter(agtLogEvent, "agtLogEvent");
            if (!(agtLogEvent instanceof pt.b.o)) {
                this.$reporter.reportCustomEvent(this.$moduleName, "AGTEvent", agtLogEvent.toString(), MapsKt.emptyMap());
                return;
            }
            this.$reporter.reportCustomEvent(this.$moduleName, "UnknownFailureEvent", "HawkeyeAGTGeneralException " + ((pt.b.o) agtLogEvent).a(), MapsKt.emptyMap());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/di/a$b", "Lcu/a;", "Lcu/b;", "bleLogEvent", "", "a", "(Lcu/b;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements cu.a {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ ev.b $reporter;

        b(ev.b bVar, String str) {
            this.$reporter = bVar;
            this.$moduleName = str;
        }

        public void a(cu.b bleLogEvent) {
            Intrinsics.checkNotNullParameter(bleLogEvent, "bleLogEvent");
            if (bleLogEvent instanceof cu.b.i) {
                ev.b bVar = this.$reporter;
                String str = this.$moduleName;
                String message = ((cu.b.i) bleLogEvent).a().getMessage();
                bVar.reportCustomEvent(str, "UnknownBleFailureEvent", message != null ? message : "", MapsKt.emptyMap());
                return;
            }
            if (!(bleLogEvent instanceof cu.b.h)) {
                this.$reporter.reportCustomEvent(this.$moduleName, "BleLogEvent", bleLogEvent.toString(), MapsKt.emptyMap());
                return;
            }
            ev.b bVar2 = this.$reporter;
            String str2 = this.$moduleName;
            String message2 = ((cu.b.h) bleLogEvent).a().getMessage();
            bVar2.reportCustomEvent(str2, "ScanFailedEvent", message2 != null ? message2 : "", MapsKt.emptyMap());
        }
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.headless.api.c a(@NotNull ev.b reporter, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        Intrinsics.checkNotNullParameter(context, "context");
        com.disney.wdpro.hawkeye.headless.api.d dVar = new com.disney.wdpro.hawkeye.headless.api.d(context, x.a(context, HawkeyeDeviceStatesDatabase.class, "hawkeye_token_state.db").f().e());
        dVar.D(SetsKt.setOf(new b(reporter, "Hawkeye Headless Api")), SetsKt.setOf(new C0003a(reporter, "Hawkeye Headless Api")));
        return dVar;
    }
}
