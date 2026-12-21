package com.disney.id.android;

import U3.C1869d;
import java.util.Date;
import org.json.JSONObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RecoveryContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/H;", "Lcom/disney/id/android/V;", "<init>", "()V", "Ljava/util/Date;", "createdAt", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "c", "(Ljava/util/Date;)Lorg/json/JSONObject;", "LW3/d;", "a", "LW3/d;", "b", "()LW3/d;", "setStorage$OneID_release", "(LW3/d;)V", "storage", "", "()Ljava/lang/String;", "accessToken", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class H implements V {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f25681c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W3.d storage;

    public H() {
        C1869d.a().k(this);
    }

    private final JSONObject c(Date createdAt) {
        String str = b().get("recoveryContext");
        if (str != null) {
            return new JSONObject(str);
        }
        return new JSONObject().put("createdAt", createdAt != null ? C2540i.a(createdAt) : null);
    }

    static /* synthetic */ JSONObject d(H h10, Date date, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            date = new Date();
        }
        return h10.c(date);
    }

    @Override // com.disney.id.android.V
    public String a() {
        JSONObject jSONObjectD = d(this, null, 1, null);
        C4448t.e(jSONObjectD, "recoveryContext()");
        return com.disney.id.android.extensions.a.c(jSONObjectD, "accessToken");
    }

    public final W3.d b() {
        W3.d dVar = this.storage;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("storage");
        return null;
    }
}
