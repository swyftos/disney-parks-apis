package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "", "status", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "SUCCESS", "ERROR", "CANCEL", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ResidencyVerificationStatus {
    SUCCESS("Success"),
    ERROR("Error"),
    CANCEL(AnalyticsTrackActions.TRACK_VPW_DIALOG_CANCEL);


    @NotNull
    private final String status;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus$Companion;", "", "<init>", "()V", "enumValue", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "str", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ResidencyVerificationStatus enumValue(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return ResidencyVerificationStatus.valueOf(upperCase);
        }

        private Companion() {
        }
    }

    ResidencyVerificationStatus(String str) {
        this.status = str;
    }

    @NotNull
    public static EnumEntries<ResidencyVerificationStatus> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }
}
