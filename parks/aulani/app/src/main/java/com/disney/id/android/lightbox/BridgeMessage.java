package com.disney.id.android.lightbox;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BridgeMessage.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004J\b\u0010\u001a\u001a\u00020\u0004H\u0016R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR,\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR&\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/lightbox/BridgeMessage;", "", "()V", "callback", "", "getCallback$OneID_release", "()Ljava/lang/String;", "setCallback$OneID_release", "(Ljava/lang/String;)V", Guest.DATA, "", "getData$OneID_release", "()Ljava/util/Map;", "setData$OneID_release", "(Ljava/util/Map;)V", "keys", "", "getKeys$OneID_release", "()Ljava/util/List;", "setKeys$OneID_release", "(Ljava/util/List;)V", "executeCallback", "", "jsExecutor", "Lcom/disney/id/android/lightbox/JavascriptExecutor;", "parameter", "toString", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class BridgeMessage {

    @SerializedName("callback")
    @Expose
    private String callback;

    @SerializedName(Guest.DATA)
    @Expose
    private Map<String, ? extends Object> data;

    @SerializedName("keys")
    @Expose
    private List<String> keys;

    /* JADX INFO: renamed from: getCallback$OneID_release, reason: from getter */
    public final String getCallback() {
        return this.callback;
    }

    public final void setCallback$OneID_release(String str) {
        this.callback = str;
    }

    public final Map<String, Object> getData$OneID_release() {
        return this.data;
    }

    public final void setData$OneID_release(Map<String, ? extends Object> map) {
        this.data = map;
    }

    public final List<String> getKeys$OneID_release() {
        return this.keys;
    }

    public final void setKeys$OneID_release(List<String> list) {
        this.keys = list;
    }

    public static /* synthetic */ void executeCallback$default(BridgeMessage bridgeMessage, JavascriptExecutor javascriptExecutor, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        bridgeMessage.executeCallback(javascriptExecutor, str);
    }

    public final void executeCallback(JavascriptExecutor jsExecutor, String parameter) {
        Intrinsics.checkNotNullParameter(jsExecutor, "jsExecutor");
        String str = this.callback;
        if (str != null) {
            if (parameter == null) {
                parameter = "";
            }
            jsExecutor.executeJavascript("didNativeToWeb[\"" + str + "\"](" + parameter + ")");
        }
    }

    public String toString() {
        String str = "callback: '" + this.callback + "'\n";
        if (this.data != null) {
            str = ((Object) str) + "data:\n";
            Map<String, ? extends Object> map = this.data;
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    str = ((Object) str) + "   " + ((Object) entry.getKey()) + " = '" + entry.getValue() + "'\n";
                }
            }
        }
        if (this.keys != null) {
            str = ((Object) str) + "keys:\n";
            List<String> list = this.keys;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    str = ((Object) str) + "   " + ((String) it.next()) + "\n";
                }
            }
        }
        return str;
    }
}
