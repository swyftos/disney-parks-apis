package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.squareup.moshi.i;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@i(generateAdapter = BuildConfig.DEBUG)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Active", "Ended", "Waiting", "New", "Consent", "Inactive", "Error", "Paused", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum SessionStatus {
    Active,
    Ended,
    Waiting,
    New,
    Consent,
    Inactive,
    Error,
    Paused;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<SessionStatus> getEntries() {
        return $ENTRIES;
    }
}
