package jp.tokyodisneyresort.portalapp.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.braze.Braze;
import com.braze.BrazeUser;
import com.braze.enums.BrazePushEventType;
import com.braze.events.BrazePushEvent;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.events.IEventSubscriber;
import com.braze.events.IValueCallback;
import com.braze.models.cards.Card;
import com.braze.models.push.BrazeNotificationPayload;
import com.braze.push.BrazeNotificationUtils;
import com.braze.support.BrazeLogger;
import com.braze.ui.BrazeDeeplinkHandler;
import com.braze.ui.actions.IAction;
import com.braze.ui.contentcards.listeners.IContentCardsActionListener;
import com.braze.ui.contentcards.managers.BrazeContentCardsManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.main.PortalActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u00026CB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u001b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0003J)\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u0012J\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0012J\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e*\b\u0012\u0004\u0012\u00020\u00060\u001e¢\u0006\u0004\b\u001f\u0010 J=\u0010(\u001a\u00020'2\u0006\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u000b2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020,2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b-\u0010.J+\u00101\u001a\u0002002\b\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u000b2\b\u0010&\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0004¢\u0006\u0004\b3\u0010\u0003J\r\u00104\u001a\u00020\u0004¢\u0006\u0004\b4\u0010\u0003J\r\u00105\u001a\u00020\u0004¢\u0006\u0004\b5\u0010\u0003R\u0016\u00108\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010>R\u0018\u0010B\u001a\u00020=*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006D"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/e;", "", "<init>", "()V", "Lza/G;", "p", "Lcom/braze/models/cards/Card;", "LO7/i;", "u", "(Lcom/braze/models/cards/Card;)LO7/i;", "o", "", "uriString", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "g", "(Landroid/content/Context;)V", "swId", "m", "(Ljava/lang/String;)V", "s", "Lkotlin/Function1;", "Lcom/braze/events/ContentCardsUpdatedEvent;", "onUpdated", "q", "(Landroid/content/Context;LKa/l;)V", "w", "k", "", "v", "(Ljava/util/List;)Ljava/util/List;", "swid", "title", "detail", "processValue", "Ljp/tokyodisneyresort/portalapp/utils/e$b;", "actionType", "Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/utils/e$b;)Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "Landroid/net/Uri;", "uri", "Ljp/tokyodisneyresort/portalapp/ui/news/a$b;", "e", "(Ljava/lang/String;Landroid/net/Uri;)Ljp/tokyodisneyresort/portalapp/ui/news/a$b;", "LO7/i$a;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$a;", "d", "(Ljava/lang/String;Ljava/lang/String;LO7/i$a;)Ljp/tokyodisneyresort/portalapp/ui/news/a$a;", "n", "h", "l", "b", "Landroid/content/Context;", "applicationContext", "Lcom/braze/events/IEventSubscriber;", "c", "Lcom/braze/events/IEventSubscriber;", "contentCardsSubscriber", "", "Z", "needsLocationInit", "i", "(Lcom/braze/models/cards/Card;)Z", "isRecommendationType", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1277e {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Context applicationContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static IEventSubscriber<ContentCardsUpdatedEvent> contentCardsSubscriber;
    public static final C1277e a = new C1277e();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static boolean needsLocationInit = true;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$a */
    /* JADX INFO: compiled from: BrazeWrapper.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\u0081\u0002\u0018\u0000 \u00142\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u0012j\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/e$a;", "Ljp/tokyodisneyresort/portalapp/utils/b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "m", "n", "o", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum a implements InterfaceC1271b {
        WEB_VIEW_TYPE_0("0"),
        WEB_VIEW_TYPE_1("1"),
        OPEN_BY_BROWSER("2"),
        WEB_VIEW_FOR_RESERVATION("3"),
        WEB_VIEW_DETAIL_TPS("4"),
        FACILITY_DETAIL_ATTRACTION("5"),
        FACILITY_DETAIL_ENTERTAINMENT("6"),
        FACILITY_DETAIL_GREETING("7"),
        FACILITY_DETAIL_RESTAURANT("8"),
        FACILITY_DETAIL_SHOP("9"),
        WEB_VIEW_FACILITY_RESTAURANT("10"),
        PHOTO_LIST("11"),
        BRAZE_CONTENT_CARDS("12");


        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String value;
        private static final /* synthetic */ Ea.a q = Ea.b.a(a());

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final Parcelable.Creator<a> CREATOR = new b();

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: BrazeWrapper.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/e$a$a;", "", "<init>", "()V", "", "value", "Ljp/tokyodisneyresort/portalapp/utils/e$a;", "a", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/utils/e$a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C1338k c1338k) {
                this();
            }

            public final a a(String value) {
                a next;
                Iterator<a> it = a.b().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (C1346t.a(next.getValue(), value)) {
                        return next;
                    }
                }
                next = null;
                return next;
            }

            private Companion() {
            }
        }

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$a$b */
        /* JADX INFO: compiled from: BrazeWrapper.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class b implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final a createFromParcel(Parcel parcel) {
                C1346t.f(parcel, "parcel");
                return a.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final a[] newArray(int i) {
                return new a[i];
            }
        }

        a(String str) {
            this.value = str;
        }

        public static Ea.a<a> b() {
            return q;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public String getValue() {
            return this.value;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            C1346t.f(dest, "dest");
            dest.writeString(name());
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$b */
    /* JADX INFO: compiled from: BrazeWrapper.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\u0081\u0002\u0018\u0000 \u00142\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u0012j\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/e$b;", "Ljp/tokyodisneyresort/portalapp/utils/b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "m", "n", "o", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum b implements InterfaceC1271b {
        MESSAGE_DETAIL("1"),
        WEB_VIEW("0"),
        OPEN_BY_BROWSER("2"),
        WEB_VIEW_FOR_RESERVATION("3"),
        WEB_VIEW_DETAIL_TPS("4"),
        FACILITY_DETAIL_ATTRACTION("5"),
        FACILITY_DETAIL_ENTERTAINMENT("6"),
        FACILITY_DETAIL_GREETING("7"),
        FACILITY_DETAIL_RESTAURANT("8"),
        FACILITY_DETAIL_SHOP("9"),
        WEB_VIEW_FACILITY_RESTAURANT("10"),
        PHOTO_LIST("11"),
        BRAZE_CONTENT_CARDS("12");


        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String value;
        private static final /* synthetic */ Ea.a q = Ea.b.a(a());

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final Parcelable.Creator<b> CREATOR = new C0163b();

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: BrazeWrapper.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/e$b$a;", "", "<init>", "()V", "", "value", "Ljp/tokyodisneyresort/portalapp/utils/e$b;", "a", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/utils/e$b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C1338k c1338k) {
                this();
            }

            public final b a(String value) {
                b next;
                Iterator<b> it = b.b().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (C1346t.a(next.getValue(), value)) {
                        return next;
                    }
                }
                next = null;
                return next;
            }

            private Companion() {
            }
        }

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BrazeWrapper.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0163b implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b createFromParcel(Parcel parcel) {
                C1346t.f(parcel, "parcel");
                return b.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final b[] newArray(int i) {
                return new b[i];
            }
        }

        b(String str) {
            this.value = str;
        }

        public static Ea.a<b> b() {
            return q;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public String getValue() {
            return this.value;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            C1346t.f(dest, "dest");
            dest.writeString(name());
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$c */
    /* JADX INFO: compiled from: BrazeWrapper.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.WEB_VIEW_TYPE_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.WEB_VIEW_TYPE_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.OPEN_BY_BROWSER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.WEB_VIEW_FOR_RESERVATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$d */
    /* JADX INFO: compiled from: BrazeWrapper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/e$d", "Lcom/braze/events/IValueCallback;", "Lcom/braze/BrazeUser;", "value", "Lza/G;", "a", "(Lcom/braze/BrazeUser;)V", "onError", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements IValueCallback<BrazeUser> {
        d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(BrazeUser value) {
            C1346t.f(value, "value");
            Context context = C1277e.applicationContext;
            if (context == null) {
                C1346t.w("applicationContext");
                context = null;
            }
            String string = context.getString(R.string.braze_language_div_app);
            C1346t.e(string, "getString(...)");
            value.setCustomUserAttribute("language_div_app", string);
        }

        public void onError() {
            jc.a.INSTANCE.b("Failed to set attributes.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BrazeWrapper.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/e$e", "Lcom/braze/ui/contentcards/listeners/IContentCardsActionListener;", "Landroid/content/Context;", "context", "Lcom/braze/models/cards/Card;", "card", "Lcom/braze/ui/actions/IAction;", "cardAction", "", "onContentCardClicked", "(Landroid/content/Context;Lcom/braze/models/cards/Card;Lcom/braze/ui/actions/IAction;)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0164e implements IContentCardsActionListener {
        C0164e() {
        }

        public boolean onContentCardClicked(Context context, Card card, IAction cardAction) {
            C1346t.f(context, "context");
            C1346t.f(card, "card");
            return C1346t.a(card.getExtras().get("feed_type"), "1");
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.e$f */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Integer.valueOf(((O7.i) t2).f()), Integer.valueOf(((O7.i) t).f()));
        }
    }

    private C1277e() {
    }

    private final String f(String uriString) {
        int iG0;
        if (uriString == null || uriString.length() == 0 || (iG0 = Ua.s.g0(uriString, "process_value=", 0, false, 6, null)) == -1) {
            return null;
        }
        int i = iG0 + 14;
        int length = uriString.length();
        Iterator it = C1321q.n("&action_type=", "&ma_target=", "&ma_label=").iterator();
        while (it.hasNext()) {
            int iG1 = Ua.s.g0(uriString, (String) it.next(), i, false, 4, null);
            if (iG1 != -1 && iG1 < length) {
                length = iG1;
            }
        }
        String strSubstring = uriString.substring(i, length);
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final boolean i(Card card) {
        return C1346t.a(card.getExtras().get("feed_type"), "1");
    }

    private final void o() {
        BrazeContentCardsManager.Companion.getInstance().setContentCardsActionListener(new C0164e());
    }

    private final void p() {
        Context context = applicationContext;
        if (context == null) {
            com.google.firebase.crashlytics.a.a().d(new Exception(p032kotlin.jvm.internal.O.b(C1277e.class).getSimpleName() + " - init must be called before use."));
            return;
        }
        Context context2 = null;
        if (context == null) {
            C1346t.w("applicationContext");
            context = null;
        }
        Object systemService = context.getSystemService("notification");
        C1346t.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        Context context3 = applicationContext;
        if (context3 == null) {
            C1346t.w("applicationContext");
        } else {
            context2 = context3;
        }
        Uri uri = Uri.parse("android.resource://" + context2.getPackageName() + "/raw/pixiedust");
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
        NotificationChannel notificationChannel = new NotificationChannel("soundpush", "Sound Push", 4);
        notificationChannel.setSound(uri, audioAttributesBuild);
        notificationManager.createNotificationChannel(notificationChannel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(Ka.l lVar, ContentCardsUpdatedEvent event) {
        C1346t.f(event, "event");
        lVar.invoke(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(BrazePushEvent event) {
        C1346t.f(event, "event");
        BrazeNotificationPayload notificationPayload = event.getNotificationPayload();
        if (event.getEventType() == BrazePushEventType.NOTIFICATION_OPENED) {
            String deeplink = notificationPayload.getDeeplink();
            Context context = null;
            if (deeplink != null && !Ua.s.i0(deeplink)) {
                Context context2 = applicationContext;
                if (context2 == null) {
                    C1346t.w("applicationContext");
                } else {
                    context = context2;
                }
                BrazeNotificationUtils.routeUserWithNotificationOpenedIntent(context, event);
                return;
            }
            Context context3 = applicationContext;
            if (context3 == null) {
                C1346t.w("applicationContext");
                context3 = null;
            }
            Intent intent = new Intent(context3, (Class<?>) PortalActivity.class);
            intent.setFlags(805306368);
            intent.putExtra("key_braze_notification_title", notificationPayload.getTitleText());
            intent.putExtra("key_braze_notification_content_text", notificationPayload.getContentText());
            intent.putExtra("key_braze_notification_extra", notificationPayload.getBrazeExtras());
            intent.putExtra("key_from_notification", "key_from_notification");
            Context context4 = applicationContext;
            if (context4 == null) {
                C1346t.w("applicationContext");
            } else {
                context = context4;
            }
            context.startActivity(intent);
        }
    }

    private final O7.i u(Card card) {
        int i;
        String str;
        Integer numP;
        Map extras = card.getExtras();
        String str2 = (String) extras.get("imageUrl");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) extras.get("titleJP");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) extras.get("titleEN");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) extras.get("process_value_jp");
        String str6 = (String) extras.get("process_value_en");
        String str7 = (String) extras.get("action_type");
        String str8 = (String) extras.get("ma_label");
        if (str8 == null) {
            str8 = "";
        }
        String str9 = (String) extras.get("sortID");
        int iIntValue = (str9 == null || (numP = Ua.s.p(str9)) == null) ? 0 : numP.intValue();
        String str10 = (String) extras.get("feed_type");
        if (str10 == null) {
            int i2 = iIntValue;
            str = "";
            i = i2;
        } else {
            i = iIntValue;
            str = str10;
        }
        return new O7.i(str2, str3, str4, str5, str6, str7, str8, i, str, card);
    }

    public final jp.tokyodisneyresort.portalapp.ui.news.a.BrazeBannerContentCard d(String swid, String processValue, O7.i.a actionType) {
        String string = UUID.randomUUID().toString();
        C1346t.e(string, "toString(...)");
        return new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeBannerContentCard(string, swid, new Date(), null, null, false, processValue, actionType, 56, null);
    }

    public final jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink e(String swid, Uri uri) {
        C1346t.f(uri, "uri");
        String queryParameter = uri.getQueryParameter("action_type");
        String queryParameter2 = uri.getQueryParameter("ma_target");
        String str = queryParameter2 == null ? "" : queryParameter2;
        String queryParameter3 = uri.getQueryParameter("ma_label");
        String str2 = queryParameter3 == null ? "" : queryParameter3;
        a aVarA = a.INSTANCE.a(queryParameter);
        int i = aVarA == null ? -1 : c.a[aVarA.ordinal()];
        String strF = (i == 1 || i == 2 || i == 3 || i == 4) ? f(uri.toString()) : uri.getQueryParameter("process_value");
        String string = UUID.randomUUID().toString();
        C1346t.e(string, "toString(...)");
        return new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink(string, swid, new Date(), null, null, false, strF, aVarA, str, str2, 56, null);
    }

    public final void g(Context context) {
        C1346t.f(context, "context");
        applicationContext = context.getApplicationContext();
        Ua.s.T("prd", "dev", false, 2, null);
        BrazeLogger.setLogLevel(Integer.MAX_VALUE);
        p();
        o();
        BrazeDeeplinkHandler.Companion.setBrazeDeeplinkHandler(new T8.a());
    }

    public final void h() {
        if (needsLocationInit) {
            Braze.Companion companion = Braze.Companion;
            Context context = applicationContext;
            if (context == null) {
                C1346t.w("applicationContext");
                context = null;
            }
            companion.getInstance(context).requestLocationInitialization();
            needsLocationInit = false;
        }
    }

    public final jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry j(String swid, String title, String detail, String processValue, b actionType) {
        C1346t.f(swid, "swid");
        String string = UUID.randomUUID().toString();
        C1346t.e(string, "toString(...)");
        Date date = new Date();
        if (title == null) {
            title = "";
        }
        return new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry(string, swid, date, title, detail, false, processValue, actionType, 32, null);
    }

    public final void k(Context context) {
        C1346t.f(context, "context");
        Braze.Companion.getInstance(context).requestContentCardsRefresh();
    }

    public final void l() {
        if (applicationContext != null) {
            Braze.Companion companion = Braze.Companion;
            Context context = applicationContext;
            if (context == null) {
                C1346t.w("applicationContext");
                context = null;
            }
            companion.getInstance(context).getCurrentUser(new d());
            return;
        }
        com.google.firebase.crashlytics.a.a().d(new Exception(p032kotlin.jvm.internal.O.b(C1277e.class).getSimpleName() + " - init must be called before use."));
    }

    public final void m(String swId) {
        if (applicationContext == null) {
            com.google.firebase.crashlytics.a.a().d(new Exception(p032kotlin.jvm.internal.O.b(C1277e.class).getSimpleName() + " - init must be called before use."));
            return;
        }
        if (swId != null) {
            Braze.Companion companion = Braze.Companion;
            Context context = applicationContext;
            if (context == null) {
                C1346t.w("applicationContext");
                context = null;
            }
            companion.getInstance(context).changeUser(swId);
        }
    }

    public final void n() {
        Braze.Companion companion = Braze.Companion;
        Context context = applicationContext;
        if (context == null) {
            C1346t.w("applicationContext");
            context = null;
        }
        companion.getInstance(context).setImageLoader(new P());
    }

    public final void q(Context context, final Ka.l<? super ContentCardsUpdatedEvent, p079za.G> onUpdated) {
        C1346t.f(context, "context");
        C1346t.f(onUpdated, "onUpdated");
        w(context);
        IEventSubscriber<ContentCardsUpdatedEvent> iEventSubscriber = new IEventSubscriber() { // from class: jp.tokyodisneyresort.portalapp.utils.d
            public final void trigger(Object obj) {
                C1277e.r(onUpdated, (ContentCardsUpdatedEvent) obj);
            }
        };
        contentCardsSubscriber = iEventSubscriber;
        Braze.Companion.getInstance(context).subscribeToContentCardsUpdates(iEventSubscriber);
    }

    public final void s() {
        Braze.Companion companion = Braze.Companion;
        Context context = applicationContext;
        if (context == null) {
            C1346t.w("applicationContext");
            context = null;
        }
        companion.getInstance(context).subscribeToPushNotificationEvents(new IEventSubscriber() { // from class: jp.tokyodisneyresort.portalapp.utils.c
            public final void trigger(Object obj) {
                C1277e.t((BrazePushEvent) obj);
            }
        });
    }

    public final List<O7.i> v(List<? extends Card> list) {
        C1346t.f(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (a.i((Card) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(a.u((Card) it.next()));
        }
        return C1321q.T0(arrayList2, new f());
    }

    public final void w(Context context) {
        C1346t.f(context, "context");
        IEventSubscriber<ContentCardsUpdatedEvent> iEventSubscriber = contentCardsSubscriber;
        if (iEventSubscriber != null) {
            Braze.Companion.getInstance(context).removeSingleSubscription(iEventSubscriber, ContentCardsUpdatedEvent.class);
        }
        contentCardsSubscriber = null;
    }
}
