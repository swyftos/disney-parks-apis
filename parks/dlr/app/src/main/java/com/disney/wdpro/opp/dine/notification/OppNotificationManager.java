package com.disney.wdpro.opp.dine.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.content.a;
import com.disney.wdpro.commons.utils.o;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.google.common.base.s;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/notification/OppNotificationManager;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Companion", "Builder", "Alert", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppNotificationManager {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int REQUEST_CODE_CONTENT = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/notification/OppNotificationManager$Alert;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "VIBRATE", "SOUND", "LIGHTS", "VIBRATE_SOUND", "VIBRATE_LIGHTS", "SOUND_LIGHTS", "ALL", "NONE", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Alert {
        VIBRATE,
        SOUND,
        LIGHTS,
        VIBRATE_SOUND,
        VIBRATE_LIGHTS,
        SOUND_LIGHTS,
        ALL,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Alert> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010\u001b\u001a\u00020\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/notification/OppNotificationManager$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "context", "Landroid/content/Context;", "channelId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "notificationId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "icon", "<init>", "(Landroid/content/Context;Ljava/lang/String;II)V", "getContext", "()Landroid/content/Context;", "getChannelId", "()Ljava/lang/String;", "getNotificationId", "()I", "getIcon", "notificationBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "importance", "body", "title", "action", "Landroid/content/Intent;", "isBroadcastReceiver", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "actions", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Landroidx/core/app/NotificationCompat$Action;", "alert", "Lcom/disney/wdpro/opp/dine/notification/OppNotificationManager$Alert;", "show", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOppNotificationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OppNotificationManager.kt\ncom/disney/wdpro/opp/dine/notification/OppNotificationManager$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1#2:99\n1869#3,2:100\n*S KotlinDebug\n*F\n+ 1 OppNotificationManager.kt\ncom/disney/wdpro/opp/dine/notification/OppNotificationManager$Builder\n*L\n63#1:100,2\n*E\n"})
    public static final class Builder {
        public static final int $stable = 8;

        @NotNull
        private final String channelId;

        @NotNull
        private final Context context;
        private final int icon;
        private int importance;

        @NotNull
        private NotificationCompat.Builder notificationBuilder;
        private final int notificationId;

        @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Alert.values().length];
                try {
                    iArr[Alert.VIBRATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Alert.SOUND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Alert.LIGHTS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Alert.VIBRATE_SOUND.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Alert.VIBRATE_LIGHTS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Alert.SOUND_LIGHTS.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Alert.ALL.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Alert.NONE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public Builder(@NotNull Context context, @NotNull String str, int i, int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "channelId");
            this.context = context;
            this.channelId = str;
            this.notificationId = i;
            this.icon = i2;
            NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(context, str).setAutoCancel(true).setSmallIcon(i2);
            Intrinsics.checkNotNullExpressionValue(smallIcon, "setSmallIcon(...)");
            this.notificationBuilder = smallIcon;
            this.importance = 4;
        }

        public static /* synthetic */ Builder action$default(Builder builder, Intent intent, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return builder.action(intent, z);
        }

        @NotNull
        public final Builder action(@NotNull Intent action, boolean isBroadcastReceiver) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.notificationBuilder.setContentIntent(isBroadcastReceiver ? PendingIntent.getBroadcast(this.context, 0, action, o.Companion.a()) : PendingIntent.getActivity(this.context, 0, action, o.Companion.a()));
            return this;
        }

        @NotNull
        public final Builder actions(@NotNull List<? extends NotificationCompat.Action> actions) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            for (NotificationCompat.Action action : actions) {
                this.notificationBuilder.addAction(action.icon, action.title, action.actionIntent);
            }
            return this;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final Builder alert(@NotNull Alert alert) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(alert, "alert");
            switch (WhenMappings.$EnumSwitchMapping$0[alert.ordinal()]) {
                case 1:
                    this.notificationBuilder.setDefaults(2);
                    return this;
                case 2:
                    this.notificationBuilder.setDefaults(1);
                    return this;
                case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
                    this.notificationBuilder.setDefaults(4);
                    return this;
                case 4:
                    this.notificationBuilder.setDefaults(3);
                    return this;
                case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
                    this.notificationBuilder.setDefaults(6);
                    return this;
                case OppVnInitErrorType.JWT_TOKEN /* 6 */:
                    this.notificationBuilder.setDefaults(5);
                    return this;
                case 7:
                    this.notificationBuilder.setDefaults(-1);
                    return this;
                case 8:
                    this.importance = 2;
                    Unit unit = Unit.INSTANCE;
                    return this;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @NotNull
        public final Builder body(@NotNull String body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.notificationBuilder.setContentText(body);
            return this;
        }

        @NotNull
        public final String getChannelId() {
            return this.channelId;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        public final int getIcon() {
            return this.icon;
        }

        public final int getNotificationId() {
            return this.notificationId;
        }

        public final void show() {
            NotificationManager notificationManager = (NotificationManager) a.getSystemService(this.context, NotificationManager.class);
            if (notificationManager == null) {
                return;
            }
            notificationManager.createNotificationChannel(new NotificationChannel(this.channelId, OppNotificationManager.class.getSimpleName(), this.importance));
            this.notificationBuilder.setChannelId(this.channelId);
            notificationManager.notify(this.notificationId, this.notificationBuilder.build());
        }

        @NotNull
        public final Builder title(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.notificationBuilder.setContentTitle(title);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/notification/OppNotificationManager$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "REQUEST_CODE_CONTENT", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "create", "Lcom/disney/wdpro/opp/dine/notification/OppNotificationManager$Builder;", "context", "Landroid/content/Context;", "channelId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "notificationId", "icon", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder create(@NotNull Context context, @NotNull String channelId, int notificationId, int icon) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(channelId, "channelId");
            s.u(context, "Context must be not null, " + OppNotificationManager.class.getSimpleName(), new Object[0]);
            s.u(Integer.valueOf(icon), "Notification icon must be not null, " + OppNotificationManager.class.getSimpleName(), new Object[0]);
            return new Builder(context, channelId, notificationId, icon);
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Builder create(@NotNull Context context, @NotNull String str, int i, int i2) {
        return INSTANCE.create(context, str, i, i2);
    }
}
