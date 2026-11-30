package com.adobe.marketing.mobile.assurance.internal.ui;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AssuranceNavHost.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0007\b\t\n\u000bB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute;", "", "path", "", "(Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "ErrorRoute", "PinCodeRoute", "QuickConnectRoute", "StatusRoute", "UnknownRoute", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$ErrorRoute;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$PinCodeRoute;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$QuickConnectRoute;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$StatusRoute;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$UnknownRoute;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class AssuranceNavRoute {
    private final String path;

    public /* synthetic */ AssuranceNavRoute(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: AssuranceNavHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$QuickConnectRoute;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class QuickConnectRoute extends AssuranceNavRoute {
        public static final int $stable = 0;
        public static final QuickConnectRoute INSTANCE = new QuickConnectRoute();

        private QuickConnectRoute() {
            super("QuickConnect", null);
        }
    }

    private AssuranceNavRoute(String str) {
        this.path = str;
    }

    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: compiled from: AssuranceNavHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$PinCodeRoute;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class PinCodeRoute extends AssuranceNavRoute {
        public static final int $stable = 0;
        public static final PinCodeRoute INSTANCE = new PinCodeRoute();

        private PinCodeRoute() {
            super("PinCode", null);
        }
    }

    /* JADX INFO: compiled from: AssuranceNavHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$StatusRoute;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class StatusRoute extends AssuranceNavRoute {
        public static final int $stable = 0;
        public static final StatusRoute INSTANCE = new StatusRoute();

        private StatusRoute() {
            super("Status", null);
        }
    }

    /* JADX INFO: compiled from: AssuranceNavHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$ErrorRoute;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class ErrorRoute extends AssuranceNavRoute {
        public static final int $stable = 0;
        public static final ErrorRoute INSTANCE = new ErrorRoute();

        private ErrorRoute() {
            super("Error", null);
        }
    }

    /* JADX INFO: compiled from: AssuranceNavHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute$UnknownRoute;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavRoute;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class UnknownRoute extends AssuranceNavRoute {
        public static final int $stable = 0;
        public static final UnknownRoute INSTANCE = new UnknownRoute();

        private UnknownRoute() {
            super("Unknown", null);
        }
    }
}
