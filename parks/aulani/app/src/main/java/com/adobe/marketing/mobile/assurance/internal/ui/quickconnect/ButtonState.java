package com.adobe.marketing.mobile.assurance.internal.ui.quickconnect;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.R;
import com.adobe.marketing.mobile.assurance.internal.ui.common.ConnectionState;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProgressButton.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00122\u00020\u0001:\u0004\u0012\u0013\u0014\u0015B.\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\bø\u0001\u0000¢\u0006\u0002\u0010\tR\u001c\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0003\u0016\u0017\u0018\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState;", "", MessagingConstants.ContentCard.UIKeys.TEXT, "", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/Color;", "foregroundColor", "clickable", "", "(IJJZ)V", "getBackgroundColor-0d7_KjU", "()J", "J", "getClickable", "()Z", "getForegroundColor-0d7_KjU", "getText", "()I", "Companion", "Idle", "Retry", "Waiting", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState$Idle;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState$Retry;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState$Waiting;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class ButtonState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long activeBackgroundColor = ColorKt.Color(4278619364L);
    private static final long inactiveBackgroundColor = ColorKt.Color(4282928720L);
    private final long backgroundColor;
    private final boolean clickable;
    private final long foregroundColor;
    private final int text;

    public /* synthetic */ ButtonState(int i, long j, long j2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, z);
    }

    private ButtonState(int i, long j, long j2, boolean z) {
        this.text = i;
        this.backgroundColor = j;
        this.foregroundColor = j2;
        this.clickable = z;
    }

    public /* synthetic */ ButtonState(int i, long j, long j2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, (i2 & 8) != 0 ? true : z, null);
    }

    public final int getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: getForegroundColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getForegroundColor() {
        return this.foregroundColor;
    }

    public final boolean getClickable() {
        return this.clickable;
    }

    /* JADX INFO: compiled from: ProgressButton.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u001c\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState$Companion;", "", "()V", "activeBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "getActiveBackgroundColor-0d7_KjU", "()J", "J", "inactiveBackgroundColor", "getInactiveBackgroundColor-0d7_KjU", "from", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState;", "connectionState", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getActiveBackgroundColor-0d7_KjU, reason: not valid java name */
        public final long m69getActiveBackgroundColor0d7_KjU() {
            return ButtonState.activeBackgroundColor;
        }

        /* JADX INFO: renamed from: getInactiveBackgroundColor-0d7_KjU, reason: not valid java name */
        public final long m70getInactiveBackgroundColor0d7_KjU() {
            return ButtonState.inactiveBackgroundColor;
        }

        public final ButtonState from(ConnectionState connectionState) {
            Intrinsics.checkNotNullParameter(connectionState, "connectionState");
            if (connectionState instanceof ConnectionState.Disconnected) {
                if (((ConnectionState.Disconnected) connectionState).getError() != null) {
                    return new Retry(0L, 0L, false, 7, null);
                }
                return new Idle(0L, 0L, false, 7, null);
            }
            if (connectionState instanceof ConnectionState.Connecting) {
                return new Waiting(0L, 0L, false, 7, null);
            }
            return new Idle(0L, 0L, false, 7, null);
        }
    }

    /* JADX INFO: compiled from: ProgressButton.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B&\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState$Idle;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/Color;", "foregroundColor", "clickable", "", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Idle extends ButtonState {
        public /* synthetic */ Idle(long j, long j2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, z);
        }

        public /* synthetic */ Idle(long j, long j2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ButtonState.INSTANCE.m69getActiveBackgroundColor0d7_KjU() : j, (i & 2) != 0 ? Color.Companion.getWhite-0d7_KjU() : j2, (i & 4) != 0 ? true : z, null);
        }

        private Idle(long j, long j2, boolean z) {
            super(R.string.quick_connect_screen_button_connect, j, j2, z, null);
        }
    }

    /* JADX INFO: compiled from: ProgressButton.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B&\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState$Waiting;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/Color;", "foregroundColor", "clickable", "", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Waiting extends ButtonState {
        public /* synthetic */ Waiting(long j, long j2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, z);
        }

        public /* synthetic */ Waiting(long j, long j2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ButtonState.INSTANCE.m70getInactiveBackgroundColor0d7_KjU() : j, (i & 2) != 0 ? Color.Companion.getWhite-0d7_KjU() : j2, (i & 4) != 0 ? false : z, null);
        }

        private Waiting(long j, long j2, boolean z) {
            super(R.string.quick_connect_screen_button_waiting, j, j2, z, null);
        }
    }

    /* JADX INFO: compiled from: ProgressButton.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B&\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState$Retry;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/Color;", "foregroundColor", "clickable", "", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Retry extends ButtonState {
        public /* synthetic */ Retry(long j, long j2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, z);
        }

        public /* synthetic */ Retry(long j, long j2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ButtonState.INSTANCE.m69getActiveBackgroundColor0d7_KjU() : j, (i & 2) != 0 ? Color.Companion.getWhite-0d7_KjU() : j2, (i & 4) != 0 ? true : z, null);
        }

        private Retry(long j, long j2, boolean z) {
            super(R.string.quick_connect_screen_button_retry, j, j2, z, null);
        }
    }
}
