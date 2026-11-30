package fb;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bM\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b$\u0010\bR\u0014\u00104\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0006R\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\bR\u0014\u00109\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0006R\u0014\u0010;\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0006R\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010B\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010D\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u0010F\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010H\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010L\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010N\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\b3\u0010\bR\u0017\u0010P\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\b!\u0010\b¨\u0006Q"}, d2 = {"Lfb/g;", "", "<init>", "()V", "Lfb/f;", "b", "Lfb/f;", "d", "()Lfb/f;", "CORE", "c", "r", "NETWORK", "j", "EVENT", "e", "getEVENT_NOTIFICATION", "EVENT_NOTIFICATION", "f", "getMESSAGE_CENTER_NOTIFICATION", "MESSAGE_CENTER_NOTIFICATION", "g", "CONVERSATION", "h", "DEVICE", "i", "t", "PERSON", "z", "SDK", "k", "a", "APP_RELEASE", "l", "y", "RANDOM_SAMPLING", "m", "ENGAGEMENT_DATA", "n", "ENGAGEMENT_MANIFEST", "o", "FEEDBACK", "p", "CONFIGURATION", "q", "C", "SYSTEM", "CRITERIA", "s", "PAYLOADS", "INTERACTIONS", "u", "MIGRATION", "v", "getDATABASE", "DATABASE", "w", "UTIL", "x", "SECURITY", "PROFILE_DATA_UPDATE", "PROFILE_DATA_GET", "A", "LIFE_CYCLE_OBSERVER", "B", "IN_APP_REVIEW", "MESSAGE_CENTER", "D", "MESSAGE_CENTER_HIDDEN", "E", "CRYPTOGRAPHY", "F", "PUSH_NOTIFICATION", "G", "SURVEY", "H", "STATE_MACHINE", "I", "PREFETCH_RESOURCES", "J", "INITIATOR", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class g {

    @NotNull
    public static final g a = new g();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final f CORE = new f("CORE");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final f NETWORK = new f("NETWORK");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final f EVENT = new f("EVENT");

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private static final f EVENT_NOTIFICATION = new f("EVENT_NOTIFICATION");

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private static final f MESSAGE_CENTER_NOTIFICATION = new f("MESSAGE_CENTER_NOTIFICATION");

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private static final f CONVERSATION = new f("CONVERSATION");

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private static final f DEVICE = new f("DEVICE");

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private static final f PERSON = new f("PERSON");

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private static final f SDK = new f("SDK");

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private static final f APP_RELEASE = new f("APP_RELEASE");

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private static final f RANDOM_SAMPLING = new f("RANDOM_SAMPLING");

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private static final f ENGAGEMENT_DATA = new f("ENGAGEMENT DATA");

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private static final f ENGAGEMENT_MANIFEST = new f("ENGAGEMENT MANIFEST");

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private static final f FEEDBACK = new f("FEEDBACK");

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private static final f CONFIGURATION = new f("CONFIGURATION");

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private static final f SYSTEM = new f("SYSTEM");

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private static final f CRITERIA = new f("CRITERIA");

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private static final f PAYLOADS = new f("PAYLOADS");

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    private static final f INTERACTIONS = new f("INTERACTIONS");

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final f MIGRATION = new f("MIGRATION");

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private static final f DATABASE = new f("DATABASE");

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final f UTIL = new f("UTIL");

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final f SECURITY = new f("SECURITY");

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    private static final f PROFILE_DATA_UPDATE = new f("PROFILE DATA UPDATE");

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    private static final f PROFILE_DATA_GET = new f("PROFILE DATA GET");

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final f LIFE_CYCLE_OBSERVER = new f("LIFE CYCLE OBSERVER");

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final f IN_APP_REVIEW = new f("IN APP REVIEW");

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final f MESSAGE_CENTER = new f("MESSAGE CENTER");

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final f MESSAGE_CENTER_HIDDEN = new f("MESSAGE CENTER_HIDDEN");

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final f CRYPTOGRAPHY = new f("ENCRYPT_AND_DECRYPT");

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final f PUSH_NOTIFICATION = new f("PUSH_NOTIFICATION");

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final f SURVEY = new f("SURVEY");

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final f STATE_MACHINE = new f("STATE_MACHINE");

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final f PREFETCH_RESOURCES = new f("PREFETCH_RESOURCES");

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final f INITIATOR = new f("INITIATOR");

    private g() {
    }

    @NotNull
    public final f A() {
        return STATE_MACHINE;
    }

    @NotNull
    public final f B() {
        return SURVEY;
    }

    @NotNull
    public final f C() {
        return SYSTEM;
    }

    @NotNull
    public final f a() {
        return APP_RELEASE;
    }

    @NotNull
    public final f b() {
        return CONFIGURATION;
    }

    @NotNull
    public final f c() {
        return CONVERSATION;
    }

    @NotNull
    public final f d() {
        return CORE;
    }

    @NotNull
    public final f e() {
        return CRITERIA;
    }

    @NotNull
    public final f f() {
        return CRYPTOGRAPHY;
    }

    @NotNull
    public final f g() {
        return DEVICE;
    }

    @NotNull
    public final f h() {
        return ENGAGEMENT_DATA;
    }

    @NotNull
    public final f i() {
        return ENGAGEMENT_MANIFEST;
    }

    @NotNull
    public final f j() {
        return EVENT;
    }

    @NotNull
    public final f k() {
        return FEEDBACK;
    }

    @NotNull
    public final f l() {
        return INITIATOR;
    }

    @NotNull
    public final f m() {
        return INTERACTIONS;
    }

    @NotNull
    public final f n() {
        return IN_APP_REVIEW;
    }

    @NotNull
    public final f o() {
        return LIFE_CYCLE_OBSERVER;
    }

    @NotNull
    public final f p() {
        return MESSAGE_CENTER;
    }

    @NotNull
    public final f q() {
        return MESSAGE_CENTER_HIDDEN;
    }

    @NotNull
    public final f r() {
        return NETWORK;
    }

    @NotNull
    public final f s() {
        return PAYLOADS;
    }

    @NotNull
    public final f t() {
        return PERSON;
    }

    @NotNull
    public final f u() {
        return PREFETCH_RESOURCES;
    }

    @NotNull
    public final f v() {
        return PROFILE_DATA_GET;
    }

    @NotNull
    public final f w() {
        return PROFILE_DATA_UPDATE;
    }

    @NotNull
    public final f x() {
        return PUSH_NOTIFICATION;
    }

    @NotNull
    public final f y() {
        return RANDOM_SAMPLING;
    }

    @NotNull
    public final f z() {
        return SDK;
    }
}
