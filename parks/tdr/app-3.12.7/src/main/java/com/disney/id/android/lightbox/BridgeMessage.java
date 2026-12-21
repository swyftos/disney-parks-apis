package com.disney.id.android.lightbox;

import androidx.annotation.Keep;
import com.disney.id.android.Guest;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: BridgeMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u0011R0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00198\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/id/android/lightbox/BridgeMessage;", "", "<init>", "()V", "Lcom/disney/id/android/lightbox/f;", "jsExecutor", "", "parameter", "Lza/G;", "executeCallback", "(Lcom/disney/id/android/lightbox/f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "callback", "Ljava/lang/String;", "getCallback$OneID_release", "setCallback$OneID_release", "(Ljava/lang/String;)V", "", Guest.DATA, "Ljava/util/Map;", "getData$OneID_release", "()Ljava/util/Map;", "setData$OneID_release", "(Ljava/util/Map;)V", "", "keys", "Ljava/util/List;", "getKeys$OneID_release", "()Ljava/util/List;", "setKeys$OneID_release", "(Ljava/util/List;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class BridgeMessage {

    @p177n6.c("callback")
    @p177n6.a
    private String callback;

    @p177n6.c(Guest.DATA)
    @p177n6.a
    private Map<String, ? extends Object> data;

    @p177n6.c("keys")
    @p177n6.a
    private List<String> keys;

    public static /* synthetic */ void executeCallback$default(BridgeMessage bridgeMessage, f fVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        bridgeMessage.executeCallback(fVar, str);
    }

    public final void executeCallback(f jsExecutor, String parameter) {
        C4448t.f(jsExecutor, "jsExecutor");
        String str = this.callback;
        if (str != null) {
            if (parameter == null) {
                parameter = "";
            }
            jsExecutor.a("didNativeToWeb[\"" + str + "\"](" + parameter + ")");
        }
    }

    /* JADX INFO: renamed from: getCallback$OneID_release, reason: from getter */
    public final String getCallback() {
        return this.callback;
    }

    public final Map<String, Object> getData$OneID_release() {
        return this.data;
    }

    public final List<String> getKeys$OneID_release() {
        return this.keys;
    }

    public final void setCallback$OneID_release(String str) {
        this.callback = str;
    }

    public final void setData$OneID_release(Map<String, ? extends Object> map) {
        this.data = map;
    }

    public final void setKeys$OneID_release(List<String> list) {
        this.keys = list;
    }

    public String toString() {
        String str = "callback: '" + this.callback + "'\n";
        if (this.data != null) {
            str = ((Object) str) + "data:\n";
            Map<String, ? extends Object> map = this.data;
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    str = ((Object) str) + "   " + ((Object) key) + " = '" + entry.getValue() + "'\n";
                }
            }
        }
        if (this.keys == null) {
            return str;
        }
        String str2 = ((Object) str) + "keys:\n";
        List<String> list = this.keys;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                str2 = ((Object) str2) + "   " + ((String) it.next()) + "\n";
            }
        }
        return str2;
    }
}
