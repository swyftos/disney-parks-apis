package com.disney.wdpro.experiences.plugins;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/experiences/plugins/l;", "", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "value", "OPEN_APP", "CLOSE_APP", "SUBMIT_VOTE", "PAGE_EVENTS_PLUGIN", "WEB_ANALYTICS_PLUGIN", "EXPERIENCES_ANALYTICS_PLUGIN", "experiences-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum l {
    OPEN_APP("Open  Hybrid App"),
    CLOSE_APP("Close Hybrid App"),
    SUBMIT_VOTE("Submit Vote"),
    PAGE_EVENTS_PLUGIN("PageEventPlugin"),
    WEB_ANALYTICS_PLUGIN("WebAnalyticsPlugin"),
    EXPERIENCES_ANALYTICS_PLUGIN("ExperiencesAnalyticsPlugin");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String rawValue;

    l(String str) {
        this.rawValue = str;
    }

    @NotNull
    public static EnumEntries<l> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public String getRawValue() {
        return this.rawValue;
    }
}
