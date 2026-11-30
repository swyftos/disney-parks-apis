package com.disney.wdpro.park;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/park/m6;", "", "<init>", "()V", "Lcom/disney/wdpro/park/tutorial/f;", "a", "()Lcom/disney/wdpro/park/tutorial/f;", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/park/dashboard/q0;", "b", "(Lcom/disney/wdpro/park/util/o;)Lcom/disney/wdpro/park/dashboard/q0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m6 {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/wdpro/park/m6$a", "Lcom/disney/wdpro/park/dashboard/q0;", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)Ljava/lang/String;", "c", "", "b", "()Z", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements com.disney.wdpro.park.dashboard.q0 {
        final /* synthetic */ com.disney.wdpro.dash.couchbase.o $parkLibLocalizationUtils;

        a(com.disney.wdpro.dash.couchbase.o oVar) {
            this.$parkLibLocalizationUtils = oVar;
        }

        @Override // com.disney.wdpro.park.dashboard.q0
        public String a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.$parkLibLocalizationUtils.c(a7.cb_androidPermissionsDialogs_pushNotificationTitle);
        }

        @Override // com.disney.wdpro.park.dashboard.q0
        public boolean b() {
            return false;
        }

        @Override // com.disney.wdpro.park.dashboard.q0
        public String c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.$parkLibLocalizationUtils.c(a7.cb_androidPermissionsDialogs_pushNotificationMessage);
        }

        @Override // com.disney.wdpro.park.dashboard.q0
        public /* bridge */ void d(Context context) {
            super.d(context);
        }
    }

    @NotNull
    public final com.disney.wdpro.park.tutorial.f a() {
        return new com.disney.wdpro.park.tutorial.d();
    }

    @NotNull
    public final com.disney.wdpro.park.dashboard.q0 b(@NotNull com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils) {
        Intrinsics.checkNotNullParameter(parkLibLocalizationUtils, "parkLibLocalizationUtils");
        return new a(parkLibLocalizationUtils);
    }
}
