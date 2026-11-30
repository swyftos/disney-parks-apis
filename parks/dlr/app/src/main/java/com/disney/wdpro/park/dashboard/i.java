package com.disney.wdpro.park.dashboard;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00112\u00020\u0001:\u0001\tJ\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/dashboard/i;", "", "", "isFromBackground", "", "b", "(Z)V", "c", "()V", "a", "isOnProperty", "()Z", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/dashboard/p0;", "d", "()Landroidx/lifecycle/m0;", "loadState", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface i {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int LOB_CACHE_EXPIRATION_TIME = 43200000;

    @NotNull
    public static final String WRITE_TIMESTAMP = "WRITE_TIMESTAMP";

    /* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.i$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/dashboard/i$a;", "", "<init>", "()V", "", "WRITE_TIMESTAMP", "Ljava/lang/String;", "", "LOB_CACHE_EXPIRATION_TIME", "I", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int LOB_CACHE_EXPIRATION_TIME = 43200000;

        @NotNull
        public static final String WRITE_TIMESTAMP = "WRITE_TIMESTAMP";

        private Companion() {
        }
    }

    void a();

    void b(boolean isFromBackground);

    void c();

    @NotNull
    androidx.lifecycle.m0<p0> d();

    boolean isOnProperty();
}
