package com.disney.wdpro.eservices_ui.key.jobs;

import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/jobs/JobIdentifier;", "", "action", "", "analytics", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "setAction", "(Ljava/lang/String;)V", "getAnalytics", "setAnalytics", "ACTIVATE_DEVICE", "DEACTIVATE_DEVICE", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum JobIdentifier {
    ACTIVATE_DEVICE(CommonNewRelicUtils.ACTIVATION, "Activate"),
    DEACTIVATE_DEVICE("DEACTIVATION", "Deactivate");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private String action;

    @NotNull
    private String analytics;

    JobIdentifier(String str, String str2) {
        this.action = str;
        this.analytics = str2;
    }

    @NotNull
    public static EnumEntries<JobIdentifier> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }

    @NotNull
    public final String getAnalytics() {
        return this.analytics;
    }

    public final void setAction(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.action = str;
    }

    public final void setAnalytics(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.analytics = str;
    }
}
