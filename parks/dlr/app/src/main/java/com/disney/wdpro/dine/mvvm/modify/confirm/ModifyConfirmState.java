package com.disney.wdpro.dine.mvvm.modify.confirm;

import com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState;", "", "<init>", "()V", "InitialLoader", "HideInitialLoader", "DisplayConfirmLoader", "HideConfirmLoader", HawkeyeAssignGuestActivity.ERROR_RESORT, "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$DisplayConfirmLoader;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$Error;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$HideConfirmLoader;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$HideInitialLoader;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$InitialLoader;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ModifyConfirmState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$DisplayConfirmLoader;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayConfirmLoader extends ModifyConfirmState {

        @NotNull
        public static final DisplayConfirmLoader INSTANCE = new DisplayConfirmLoader();

        private DisplayConfirmLoader() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$Error;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState;", "title", "", "message", "enableRetry", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getEnableRetry", "()Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Error extends ModifyConfirmState {
        private final boolean enableRetry;

        @NotNull
        private final String message;

        @Nullable
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@Nullable String str, @NotNull String str2, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(str2, "message");
            this.title = str;
            this.message = str2;
            this.enableRetry = z;
        }

        public final boolean getEnableRetry() {
            return this.enableRetry;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$HideConfirmLoader;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideConfirmLoader extends ModifyConfirmState {

        @NotNull
        public static final HideConfirmLoader INSTANCE = new HideConfirmLoader();

        private HideConfirmLoader() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$HideInitialLoader;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideInitialLoader extends ModifyConfirmState {

        @NotNull
        public static final HideInitialLoader INSTANCE = new HideInitialLoader();

        private HideInitialLoader() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$InitialLoader;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InitialLoader extends ModifyConfirmState {

        @NotNull
        public static final InitialLoader INSTANCE = new InitialLoader();

        private InitialLoader() {
            super(null);
        }
    }

    public /* synthetic */ ModifyConfirmState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ModifyConfirmState() {
    }
}
