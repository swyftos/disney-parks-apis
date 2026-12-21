package co.ujet.android.api.response;

import co.ujet.android.commons.libs.uson.SerializedName;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR,\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lco/ujet/android/api/response/PresignedPost;", "", "<init>", "()V", "", "url", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/HashMap;", "fields", "Ljava/util/HashMap;", "a", "()Ljava/util/HashMap;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PresignedPost {

    @SerializedName("fields")
    private final HashMap<String, String> fields;

    @SerializedName("url")
    private final String url;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HashMap getFields() {
        return this.fields;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUrl() {
        return this.url;
    }
}
