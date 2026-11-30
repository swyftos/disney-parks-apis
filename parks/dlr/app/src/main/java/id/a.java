package id;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00152\u00020\u0001:\u0001\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00108\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00108\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001c\u0010!\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b \u0010\u0014R\u001a\u0010$\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010*\u001a\u00020%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010/\u001a\u00020+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010.R\u001c\u00101\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010\u0012\u001a\u0004\b&\u0010\u0014R\u001c\u00104\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010\u0012\u001a\u0004\b3\u0010\u0014R\u001c\u00106\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u0010\u0012\u001a\u0004\b5\u0010\u0014R\u001c\u00107\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b2\u0010\u0014R\u001c\u0010;\u001a\u0004\u0018\u0001088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u00109\u001a\u0004\b\f\u0010:R\u001c\u0010=\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R\u001c\u0010>\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b0\u0010\u0014R\u001c\u0010@\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010\u0012\u001a\u0004\b\"\u0010\u0014R\u001c\u0010C\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010\u0012\u001a\u0004\bB\u0010\u0014R\u001c\u0010D\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b<\u0010\u0014R\u001c\u0010E\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u001c\u0010F\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010\u0012\u001a\u0004\b?\u0010\u0014R\u001c\u0010G\u001a\u0004\u0018\u00010\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\bA\u0010\u0014R\u001c\u0010M\u001a\u0004\u0018\u00010H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010R\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010S\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010O\u001a\u0004\bI\u0010Q\u0082\u0001\bTUVWXYZ[¨\u0006\\"}, d2 = {"Lid/a;", "", "Ljd/b;", "data", "<init>", "(Ljd/b;)V", "", "u", "()V", "", "l", "()I", "a", "Ljd/b;", "h", "()Ljd/b;", "", "b", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "y", "(Ljava/lang/String;)V", NotificationUtils.TITLE_DEFAULT, "c", "e", "w", NotificationUtils.BODY_DEFAULT, "d", "getPayloadVersion$notificationbuilder_phoneRelease", "x", "payloadVersion", "o", "sound", "f", "I", "badgeCount", "Led/c;", "g", "Led/c;", "getPriority$notificationbuilder_phoneRelease", "()Led/c;", "priority", "Led/d;", "Led/d;", "t", "()Led/d;", "visibility", "i", "channelId", "j", "m", "smallIcon", "k", "largeIcon", "imageUrl", "Led/e;", "Led/e;", "()Led/e;", "actionType", "n", "actionUri", "expandedBodyText", "p", "bodyTextColor", "q", "s", "titleTextColor", "smallIconColor", "backgroundColor", "tag", "ticker", "Lfd/d;", "v", "Lfd/d;", "getTemplateType$notificationbuilder_phoneRelease", "()Lfd/d;", "templateType", "", "Z", "isNotificationSticky$notificationbuilder_phoneRelease", "()Z", "isNotificationSticky", "isFromIntent", "Lid/c;", "Lid/d;", "Lid/e;", "Lid/g;", "Lid/h;", "Lid/i;", "Lid/j;", "Lid/k;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class a {

    @NotNull
    private static final Map<String, Integer> z = MapsKt.mapOf(new Pair[]{TuplesKt.to(ed.c.PRIORITY_MIN.toString(), 1), TuplesKt.to(ed.c.PRIORITY_LOW.toString(), 2), TuplesKt.to(ed.c.PRIORITY_DEFAULT.toString(), 3), TuplesKt.to(ed.c.PRIORITY_HIGH.toString(), 4), TuplesKt.to(ed.c.PRIORITY_MAX.toString(), 5)});

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final jd.b data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String body;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String payloadVersion;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final String sound;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int badgeCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final ed.c priority;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final ed.d visibility;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private final String channelId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private final String smallIcon;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private final String largeIcon;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private final String imageUrl;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private final ed.e actionType;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private final String actionUri;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    private final String expandedBodyText;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    private final String bodyTextColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private final String titleTextColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    private final String smallIconColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    private final String backgroundColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    private final String tag;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    private final String ticker;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    private final fd.d templateType;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final boolean isNotificationSticky;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final boolean isFromIntent;

    public /* synthetic */ a(jd.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    private final void u() {
        x(this.data.a("adb_version"));
        if (this.templateType == fd.d.MULTI_ICON) {
            y("");
            w("");
        } else {
            y(this.data.a("adb_title"));
            w(this.data.a("adb_body"));
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ed.e getActionType() {
        return this.actionType;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getActionUri() {
        return this.actionUri;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getBadgeCount() {
        return this.badgeCount;
    }

    @NotNull
    public final String e() {
        String str = this.body;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(NotificationUtils.BODY_DEFAULT);
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getBodyTextColor() {
        return this.bodyTextColor;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final jd.b getData() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getExpandedBodyText() {
        return this.expandedBodyText;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getLargeIcon() {
        return this.largeIcon;
    }

    public final int l() {
        Integer num = z.get(this.priority.getStringValue());
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSmallIcon() {
        return this.smallIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getSmallIconColor() {
        return this.smallIconColor;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSound() {
        return this.sound;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getTicker() {
        return this.ticker;
    }

    @NotNull
    public final String r() {
        String str = this.title;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(NotificationUtils.TITLE_DEFAULT);
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: t, reason: from getter */
    public final ed.d getVisibility() {
        return this.visibility;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getIsFromIntent() {
        return this.isFromIntent;
    }

    public final void w(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.body = str;
    }

    public final void x(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payloadVersion = str;
    }

    public final void y(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    private a(jd.b bVar) {
        this.data = bVar;
        this.templateType = fd.d.INSTANCE.a(bVar.getString("adb_template_type"));
        u();
        this.expandedBodyText = bVar.getString("adb_body_ex");
        this.ticker = bVar.getString("adb_ticker");
        this.isFromIntent = bVar instanceof jd.a;
        this.imageUrl = bVar.getString("adb_image");
        this.actionUri = bVar.getString("adb_uri");
        String string = bVar.getString("adb_a_type");
        this.actionType = ed.e.valueOf(string == null ? "NONE" : string);
        String string2 = bVar.getString("adb_small_icon");
        this.smallIcon = string2 == null ? bVar.getString("adb_icon") : string2;
        this.largeIcon = bVar.getString("adb_large_icon");
        this.titleTextColor = bVar.getString("adb_clr_title");
        this.bodyTextColor = bVar.getString("adb_clr_body");
        this.backgroundColor = bVar.getString("adb_clr_bg");
        this.smallIconColor = bVar.getString("adb_clr_icon");
        this.tag = bVar.getString("adb_tag");
        this.sound = bVar.getString("adb_sound");
        this.channelId = bVar.getString("adb_channel_id");
        Integer numB = bVar.b("adb_n_count");
        this.badgeCount = numB != null ? numB.intValue() : 0;
        Boolean bool = bVar.getBoolean("adb_sticky");
        this.isNotificationSticky = bool != null ? bool.booleanValue() : false;
        this.priority = ed.c.INSTANCE.a(bVar.getString("adb_n_priority"));
        this.visibility = ed.d.INSTANCE.a(bVar.getString("adb_n_visibility"));
    }
}
