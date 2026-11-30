package com.disney.ore_self_encode_plugin.domain;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SelfEncodeActions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/ore_self_encode_plugin/domain/SelfEncodeActions;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "EncodingSuccess", "EncodeMediaError", "BandNotAssociated", "RetrieveTrackInfo", "EncodingStatus", "AndroidNfcNotEnabledError", "ServerError", "RecordDiagnosticLog", "ore_self_encode_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum SelfEncodeActions {
    EncodingSuccess("encodingSuccess"),
    EncodeMediaError("encodeMediaError"),
    BandNotAssociated("bandNotAssociated"),
    RetrieveTrackInfo("retrieveTrackInfo"),
    EncodingStatus("encodingStatus"),
    AndroidNfcNotEnabledError("androidNfcNotEnabledError"),
    ServerError("serverError"),
    RecordDiagnosticLog("recordDiagnosticLog");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    public static EnumEntries<SelfEncodeActions> getEntries() {
        return $ENTRIES;
    }

    SelfEncodeActions(String str) {
        this.type = str;
    }

    public final String getType() {
        return this.type;
    }
}
