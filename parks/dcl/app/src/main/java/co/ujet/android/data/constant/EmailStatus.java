package co.ujet.android.data.constant;

import org.jivesoftware.smack.sm.packet.StreamManagement;
import org.jivesoftware.smackx.xevent.packet.MessageEvent;

/* JADX INFO: loaded from: classes2.dex */
public enum EmailStatus {
    DELIVERED(MessageEvent.DELIVERED),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED(StreamManagement.Failed.ELEMENT);

    public final String a;

    EmailStatus(String str) {
        this.a = str;
    }
}
