package id;

import ae.n;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u001f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\r\u0010\u001eR\u001a\u0010$\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0015\u0010#¨\u0006&"}, d2 = {"Lid/j;", "Lid/a;", "Ljd/b;", "data", "<init>", "(Ljd/b;)V", "", "z", "(Ljd/b;)Ljava/lang/Long;", "", "D", "()Z", "", "A", "Ljava/lang/String;", "getAlternateTitle$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "alternateTitle", "B", "getAlternateBody$notificationbuilder_phoneRelease", "alternateBody", "C", "getAlternateExpandedBody$notificationbuilder_phoneRelease", "alternateExpandedBody", "getAlternateImage$notificationbuilder_phoneRelease", "alternateImage", "E", "timerColor", "F", "J", "()J", "expiryTime", "Lid/j$a;", "G", "Lid/j$a;", "()Lid/j$a;", "timerContent", "a", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nTimerPushTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerPushTemplate.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/templates/TimerPushTemplate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class j extends a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final String alternateTitle;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    private final String alternateBody;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @Nullable
    private final String alternateExpandedBody;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @Nullable
    private final String alternateImage;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @Nullable
    private final String timerColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final long expiryTime;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private final TimerContent timerContent;

    /* JADX INFO: renamed from: id.j$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lid/j$a;", "", "", NotificationUtils.TITLE_DEFAULT, NotificationUtils.BODY_DEFAULT, "expandedBody", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "c", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class TimerContent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        private final String body;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        private final String expandedBody;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        private final String imageUrl;

        public TimerContent(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(str, NotificationUtils.TITLE_DEFAULT);
            this.title = str;
            this.body = str2;
            this.expandedBody = str3;
            this.imageUrl = str4;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getExpandedBody() {
            return this.expandedBody;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimerContent)) {
                return false;
            }
            TimerContent timerContent = (TimerContent) other;
            return Intrinsics.areEqual(this.title, timerContent.title) && Intrinsics.areEqual(this.body, timerContent.body) && Intrinsics.areEqual(this.expandedBody, timerContent.expandedBody) && Intrinsics.areEqual(this.imageUrl, timerContent.imageUrl);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.body;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.expandedBody;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.imageUrl;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TimerContent(title=" + this.title + ", body=" + this.body + ", expandedBody=" + this.expandedBody + ", imageUrl=" + this.imageUrl + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull jd.b bVar) {
        super(bVar, null);
        Intrinsics.checkNotNullParameter(bVar, "data");
        String strA = bVar.a("adb_title_alt");
        this.alternateTitle = strA;
        Long lZ = z(bVar);
        this.expiryTime = lZ != null ? lZ.longValue() : 0L;
        String string = bVar.getString("adb_body_alt");
        this.alternateBody = string;
        String string2 = bVar.getString("adb_body_ex_alt");
        this.alternateExpandedBody = string2;
        String string3 = bVar.getString("adb_image_alt");
        this.alternateImage = string3;
        this.timerColor = bVar.getString("adb_clr_tmr");
        this.timerContent = D() ? new TimerContent(strA, string, string2, string3) : new TimerContent(r(), e(), getExpandedBodyText(), getImageUrl());
    }

    private final Long z(jd.b data) {
        String string = data.getString("adb_tmr_dur");
        Long longOrNull = string != null ? StringsKt.toLongOrNull(string) : null;
        String string2 = data.getString("adb_tmr_end");
        Long longOrNull2 = string2 != null ? StringsKt.toLongOrNull(string2) : null;
        if (longOrNull != null) {
            return Long.valueOf(n.h() + longOrNull.longValue());
        }
        if (longOrNull2 == null) {
            return null;
        }
        return longOrNull2;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final long getExpiryTime() {
        return this.expiryTime;
    }

    @Nullable
    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getTimerColor() {
        return this.timerColor;
    }

    @NotNull
    /* JADX INFO: renamed from: C, reason: from getter */
    public final TimerContent getTimerContent() {
        return this.timerContent;
    }

    public final boolean D() {
        return n.h() > this.expiryTime;
    }
}
