package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.context;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.squareup.moshi.i;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@i(generateAdapter = BuildConfig.DEBUG)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContextType;", "", "<init>", "(Ljava/lang/String;I)V", "SessionContextSet", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum SessionContextType {
    SessionContextSet;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<SessionContextType> getEntries() {
        return $ENTRIES;
    }
}
