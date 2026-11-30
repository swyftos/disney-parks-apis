package com.disney.wdpro.park.braze;

import android.location.Location;
import com.braze.models.cards.Card;
import com.braze.models.outgoing.BrazeProperties;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 %2\u00020\u0001:\u0001 J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/braze/c;", "Lc60/b;", "", ExperienceConstants.SWID, "", "changeUser", "(Ljava/lang/String;)V", "Landroid/location/Location;", "location", "", "isRequestImmediateDataFlush", "h", "(Landroid/location/Location;Z)V", "key", "value", "e", "(Ljava/lang/String;Z)V", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "", "c", "()Ljava/util/List;", "f", "data", "Lcom/braze/models/cards/Card;", "deserializeContentCard", "(Ljava/lang/String;)Lcom/braze/models/cards/Card;", "g", "()V", "customEventName", "Lcom/braze/models/outgoing/BrazeProperties;", "properties", "a", "(Ljava/lang/String;Lcom/braze/models/outgoing/BrazeProperties;)V", "", "getContentCardUnviewedCount", "()I", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c extends c60.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String DASHBOARD = "dashboard";

    @NotNull
    public static final String DOUBLE_CARD = "doubleCard";

    @NotNull
    public static final String FEED_TYPE = "feed-type";

    @NotNull
    public static final String HUB = "hub";

    @NotNull
    public static final String KEY_SWID = "Swid";

    @NotNull
    public static final String LANGUAGE = "language";

    @NotNull
    public static final String LOGGED_IN = "loggedIn";

    @NotNull
    public static final String VIDEO = "video";

    /* JADX INFO: renamed from: com.disney.wdpro.park.braze.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/park/braze/c$a;", "", "<init>", "()V", "", "LOGGED_IN", "Ljava/lang/String;", "FEED_TYPE", "VIDEO", "DOUBLE_CARD", "DASHBOARD", "HUB", "LANGUAGE", "KEY_SWID", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String DASHBOARD = "dashboard";

        @NotNull
        public static final String DOUBLE_CARD = "doubleCard";

        @NotNull
        public static final String FEED_TYPE = "feed-type";

        @NotNull
        public static final String HUB = "hub";

        @NotNull
        public static final String KEY_SWID = "Swid";

        @NotNull
        public static final String LANGUAGE = "language";

        @NotNull
        public static final String LOGGED_IN = "loggedIn";

        @NotNull
        public static final String VIDEO = "video";

        private Companion() {
        }
    }

    void a(@NotNull String customEventName, @Nullable BrazeProperties properties);

    void b(@NotNull String key, @NotNull String value);

    @NotNull
    default List<String> c() {
        return CollectionsKt.emptyList();
    }

    void changeUser(@NotNull String swid);

    @Nullable
    Card deserializeContentCard(@NotNull String data);

    void e(@NotNull String key, boolean value);

    @NotNull
    default List<String> f() {
        return CollectionsKt.emptyList();
    }

    void g();

    int getContentCardUnviewedCount();

    void h(@NotNull Location location, boolean isRequestImmediateDataFlush);
}
