package com.disney.wdpro.park.linking;

import java.io.IOException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \t2\u00020\u0001:\u0001\u0007J'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/linking/g0;", "", "", "id", com.disney.wdpro.park.r.DLR_ENTITY_TYPE_KEY, "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/park/linking/d;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface g0 {

    @NotNull
    public static final String CATEGORY_BAND_PLUS = "BAND_PLUS";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String TYPE_LEVELN = "LEVELN";

    @NotNull
    public static final String TYPE_PHOTOPASS = "PHOTOPASS";

    @NotNull
    public static final String TYPE_TICKET = "TICKET";

    @NotNull
    public static final String TYPE_XBAND = "XBAND";

    /* JADX INFO: renamed from: com.disney.wdpro.park.linking.g0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/linking/g0$a;", "", "<init>", "()V", "", "TYPE_XBAND", "Ljava/lang/String;", "TYPE_TICKET", "TYPE_LEVELN", "TYPE_PHOTOPASS", "CATEGORY_BAND_PLUS", "", "Ly70/b;", "UNAVAILABLE_GAM_VALIDATORS", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @NotNull
        public static final String CATEGORY_BAND_PLUS = "BAND_PLUS";

        @NotNull
        public static final String TYPE_LEVELN = "LEVELN";

        @NotNull
        public static final String TYPE_PHOTOPASS = "PHOTOPASS";

        @NotNull
        public static final String TYPE_TICKET = "TICKET";

        @NotNull
        public static final String TYPE_XBAND = "XBAND";
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final Set<y70.b> UNAVAILABLE_GAM_VALIDATORS = SetsKt.setOf(new y70.b[]{y70.b.RESORT_VALIDATOR, y70.b.DINING_VALIDATOR});

        private Companion() {
        }

        @NotNull
        public final Set<y70.b> a() {
            return UNAVAILABLE_GAM_VALIDATORS;
        }
    }

    @NotNull
    com.disney.wdpro.httpclient.f0<EntitlementResponse> a(@NotNull String id, @Nullable String type) throws IOException;
}
