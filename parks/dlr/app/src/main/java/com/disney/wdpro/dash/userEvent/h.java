package com.disney.wdpro.dash.userEvent;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00152\u00020\u0001:\u0001\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJU\u0010\u0013\u001a\u00020\u00122\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00070\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dash/userEvent/h;", "", "", "a", "()V", "", "eventType", "", "eventData", "c", "(Ljava/lang/String;Ljava/util/Map;)V", "", "eventRows", "sessionSyncLogTag", "sessionStartTime", "sessionEndTime", "", "abnormalTermination", "Lcom/disney/wdpro/dash/userEvent/f;", "b", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/dash/userEvent/f;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface h {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String DOC_TYPE = "status";

    @NotNull
    public static final String LAST_EVENT_PREF_NAME = "LAST_EVENT_SENT";

    /* JADX INFO: renamed from: com.disney.wdpro.dash.userEvent.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dash/userEvent/h$a;", "", "<init>", "()V", "", "LAST_EVENT_PREF_NAME", "Ljava/lang/String;", "DOC_TYPE", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String DOC_TYPE = "status";

        @NotNull
        public static final String LAST_EVENT_PREF_NAME = "LAST_EVENT_SENT";

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void d(h hVar, String str, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAndStoreUserEventDocument");
        }
        if ((i & 2) != 0) {
            map = null;
        }
        hVar.c(str, map);
    }

    void a();

    @NotNull
    f b(@NotNull List<? extends Map<String, ? extends Object>> eventRows, @NotNull String sessionSyncLogTag, @Nullable String sessionStartTime, @Nullable String sessionEndTime, boolean abnormalTermination);

    void c(@NotNull String eventType, @Nullable Map<String, ? extends Object> eventData);
}
