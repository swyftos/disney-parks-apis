package ti;

import android.os.SystemClock;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import fj.d;
import fj.e;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\b&\u0018\u0000 \f2\u00020\u0001:\u0002\n\u0010B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0015\u001a\u00020\u000f8F¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u001a\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010!\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010%\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u001c\u0010$R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b \u0010)R\u001a\u0010,\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0011\u001a\u0004\b'\u0010\u0013R\u0017\u00101\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b+\u00100R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\b.\u00100¨\u00063"}, d2 = {"Lti/a;", ResidentOffersDataFactory.EMPTY_STRING, "Lti/a$a;", "builder", "<init>", "(Lti/a$a;)V", ResidentOffersDataFactory.EMPTY_STRING, "m", "()V", ResidentOffersDataFactory.EMPTY_STRING, "a", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "uuid", ResidentOffersDataFactory.EMPTY_STRING, "b", "I", "d", "()I", "getEventAction$annotations", "eventAction", "c", "k", "url", "g", "screenCount", "Lfj/d;", "e", "Lfj/d;", "()Lfj/d;", "connectionType", "f", "carrierId", "Lfj/e$c;", "Lfj/e$c;", "()Lfj/e$c;", "orientation", "Lorg/json/JSONObject;", "h", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "originVersion", "i", "sessionNumber", ResidentOffersDataFactory.EMPTY_STRING, "j", "J", "()J", "timestamp", "uptime", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static cj.c m = new cj.c(null, 1, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String uuid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int eventAction;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int screenCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final d connectionType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final String carrierId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final e.c orientation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final JSONObject originVersion;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int sessionNumber;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long timestamp;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long uptime;

    /* JADX INFO: renamed from: ti.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001e\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u000bJ\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u000eJ\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00028\u0000H&¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R$\u0010\t\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u0010\f\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00048\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'R$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b-\u00100R$\u0010\u0013\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b)\u0010,R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b1\u00104R$\u0010\u001a\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u00105\u001a\u0004\b2\u00106R$\u0010\u001d\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00048\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b7\u0010%\u001a\u0004\b7\u0010'R$\u0010 \u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:R$\u0010<\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b;\u00109\u001a\u0004\b;\u0010:¨\u0006="}, d2 = {"Lti/a$a;", "Lti/a;", "T", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "eventAction", "<init>", "(I)V", ResidentOffersDataFactory.EMPTY_STRING, "url", "s", "(Ljava/lang/String;)Lti/a$a;", "screenCount", "p", "(I)Lti/a$a;", "Lfj/d;", "connectionType", "m", "(Lfj/d;)Lti/a$a;", "carrierId", "l", "Lfj/e$c;", "orientation", "n", "(Lfj/e$c;)Lti/a$a;", "Lorg/json/JSONObject;", "originVersion", "o", "(Lorg/json/JSONObject;)Lti/a$a;", "sessionNumber", "q", ResidentOffersDataFactory.EMPTY_STRING, "timestamp", "r", "(J)Lti/a$a;", "a", "()Lti/a;", "I", "d", "()I", "<set-?>", "b", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "c", "g", "Lfj/d;", "()Lfj/d;", "e", "f", "Lfj/e$c;", "()Lfj/e$c;", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "h", "i", "J", "()J", "j", "uptime", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class AbstractC0313a<T extends a> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int eventAction;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int screenCount;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private int sessionNumber;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private String url = ResidentOffersDataFactory.EMPTY_STRING;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private d connectionType = d.CONNECTIVITY_ERROR;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private String carrierId = ResidentOffersDataFactory.EMPTY_STRING;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        private e.c orientation = e.c.PORTRAIT;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        private JSONObject originVersion = new JSONObject();

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private long timestamp = System.currentTimeMillis();

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private long uptime = SystemClock.uptimeMillis();

        public AbstractC0313a(int i) {
            this.eventAction = i;
        }

        @NotNull
        public abstract T a();

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCarrierId() {
            return this.carrierId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final d getConnectionType() {
            return this.connectionType;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getEventAction() {
            return this.eventAction;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final e.c getOrientation() {
            return this.orientation;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final JSONObject getOriginVersion() {
            return this.originVersion;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getScreenCount() {
            return this.screenCount;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getSessionNumber() {
            return this.sessionNumber;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final long getUptime() {
            return this.uptime;
        }

        @NotNull
        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final AbstractC0313a<T> l(String carrierId) {
            Intrinsics.checkNotNullParameter(carrierId, "carrierId");
            this.carrierId = carrierId;
            return this;
        }

        @NotNull
        public final AbstractC0313a<T> m(d connectionType) {
            Intrinsics.checkNotNullParameter(connectionType, "connectionType");
            this.connectionType = connectionType;
            return this;
        }

        @NotNull
        public final AbstractC0313a<T> n(e.c orientation) {
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            this.orientation = orientation;
            return this;
        }

        @NotNull
        public final AbstractC0313a<T> o(JSONObject originVersion) {
            Intrinsics.checkNotNullParameter(originVersion, "originVersion");
            this.originVersion = originVersion;
            return this;
        }

        @NotNull
        public final AbstractC0313a<T> p(int screenCount) {
            this.screenCount = screenCount;
            return this;
        }

        @NotNull
        public final AbstractC0313a<T> q(int sessionNumber) {
            this.sessionNumber = sessionNumber;
            return this;
        }

        @NotNull
        public final AbstractC0313a<T> r(long timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @NotNull
        public final AbstractC0313a<T> s(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            return this;
        }
    }

    /* JADX INFO: renamed from: ti.a$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\rR\u0014\u0010\u0019\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\rR\u0014\u0010\u001b\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\rR\u0014\u0010\u001d\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\rR\u0014\u0010\u001f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\rR\u0014\u0010!\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\rR\u0014\u0010\"\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\rR\u0014\u0010#\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\r¨\u0006$"}, d2 = {"Lti/a$b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcj/c;", "sLogger", "Lcj/c;", "a", "()Lcj/c;", "setSLogger", "(Lcj/c;)V", ResidentOffersDataFactory.EMPTY_STRING, "ACTIVITY_EVENT", "I", "APP_HIDE", "APP_SHOW", "APP_START", "CUSTOM_ERROR", "DRAG", "DYNAMIC_LONG", "DYNAMIC_STRING", "END_OF_SCREEN_VIEW", "ETR_SCREEN", "ETR_SESSION", "FLICK", "HEAP_SESSION_START", "JAVASCRIPT_ERROR", "LONG_PRESS", "NETWORK_REQUEST_METRIC", "NO_EVENT", "SCREEN_ROTATE_RESIZE", "SCREEN_VIEW", "SCROLL_VIEW", "TAP", "TRANSACTION", "USER_IDENTIFIER", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final cj.c a() {
            return a.m;
        }

        private Companion() {
        }
    }

    public a(AbstractC0313a<?> abstractC0313a) {
        Intrinsics.checkNotNullParameter(abstractC0313a, "builder");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.uuid = string;
        this.eventAction = abstractC0313a.getEventAction();
        this.url = abstractC0313a.getUrl();
        this.screenCount = abstractC0313a.getScreenCount();
        this.connectionType = abstractC0313a.getConnectionType();
        this.carrierId = abstractC0313a.getCarrierId();
        this.orientation = abstractC0313a.getOrientation();
        this.originVersion = abstractC0313a.getOriginVersion();
        this.sessionNumber = abstractC0313a.getSessionNumber();
        this.timestamp = abstractC0313a.getTimestamp();
        this.uptime = abstractC0313a.getUptime();
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCarrierId() {
        return this.carrierId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getConnectionType() {
        return this.connectionType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getEventAction() {
        return this.eventAction;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final e.c getOrientation() {
        return this.orientation;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final JSONObject getOriginVersion() {
        return this.originVersion;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getScreenCount() {
        return this.screenCount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getSessionNumber() {
        return this.sessionNumber;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getUptime() {
        return this.uptime;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public abstract void m();
}
