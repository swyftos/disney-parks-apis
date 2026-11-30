package com.disney.wdpro.ma.orion.ui.pam;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/MagicAccessFlutterConstants;", "", "<init>", "()V", "ENTRY_POINT", "", "CHANNEL_MAGIC_ACCESS", "CHANNEL_PAM_CALLBACKS", "CHANNEL_TRIPS_CALLBACKS", "CHANNEL_PAM_EVENTS", "METHOD_PRE_ARRIVAL_MAGIC", "METHOD_START_ONE_CLICK", "METHOD_DISMISS", "METHOD_VIEW_MY_MAP", "METHOD_START_OVER", "SCHEME", "TRIPS_DEEPLINK", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MagicAccessFlutterConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String CHANNEL_MAGIC_ACCESS = "com.disney.flutter.magicAccess";

    @NotNull
    public static final String CHANNEL_PAM_CALLBACKS = "com.disney.flutter.magicAccess.pam";

    @NotNull
    public static final String CHANNEL_PAM_EVENTS = "com.disney.flutter.magicAccess.pam.events";

    @NotNull
    public static final String CHANNEL_TRIPS_CALLBACKS = "com.disney.flutter.magicAccess.trips";

    @NotNull
    public static final String ENTRY_POINT = "magicAccess";

    @NotNull
    public static final MagicAccessFlutterConstants INSTANCE = new MagicAccessFlutterConstants();

    @NotNull
    public static final String METHOD_DISMISS = "dismiss";

    @NotNull
    public static final String METHOD_PRE_ARRIVAL_MAGIC = "preArrivalMagic";

    @NotNull
    public static final String METHOD_START_ONE_CLICK = "startOneClick";

    @NotNull
    public static final String METHOD_START_OVER = "startOver";

    @NotNull
    public static final String METHOD_VIEW_MY_MAP = "viewMyMap";

    @NotNull
    private static final String SCHEME = "mdx";

    @NotNull
    public static final String TRIPS_DEEPLINK = "mdx://magicaccess/trips";

    private MagicAccessFlutterConstants() {
    }
}
