package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.squareup.moshi.i;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@i(generateAdapter = BuildConfig.DEBUG)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenType;", "", "index", "", "<init>", "(Ljava/lang/String;II)V", "getIndex", "()I", "StreamingTokenValidation", "MessageStreamingToken", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum StreamingTokenType {
    StreamingTokenValidation(0),
    MessageStreamingToken(1);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int index;

    StreamingTokenType(int i) {
        this.index = i;
    }

    @NotNull
    public static EnumEntries<StreamingTokenType> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }
}
