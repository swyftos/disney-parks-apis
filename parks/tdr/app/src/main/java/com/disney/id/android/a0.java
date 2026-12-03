package com.disney.id.android;

import V3.C0717d;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: SWIDController.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0003R\"\u0010\u0013\u001a\u00020\r8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/a0;", "Lcom/disney/id/android/Z;", "<init>", "()V", "", "get", "()Ljava/lang/String;", "swid", "Lza/G;", "b", "(Ljava/lang/String;)V", "a", "c", "LX3/d;", "LX3/d;", "d", "()LX3/d;", "setStorage$OneID_release", "(LX3/d;)V", "storage", "Ljava/lang/String;", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class a0 implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public X3.d storage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String swid;

    public a0() {
        C0717d.a().v(this);
        String str = d().get("com.oneid.swid");
        if (str != null) {
            this.swid = str;
        } else {
            c();
        }
    }

    @Override // com.disney.id.android.Z
    public void a() {
        X3.d dVarD = d();
        String str = this.swid;
        if (str == null) {
            kotlin.jvm.internal.t.w("swid");
            str = null;
        }
        dVarD.a("com.oneid.swid", str);
    }

    @Override // com.disney.id.android.Z
    public void b(String swid) {
        kotlin.jvm.internal.t.f(swid, "swid");
        this.swid = swid;
    }

    @Override // com.disney.id.android.Z
    public void c() {
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.t.e(string, "randomUUID().toString()");
        this.swid = string;
        a();
    }

    public final X3.d d() {
        X3.d dVar = this.storage;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.t.w("storage");
        return null;
    }

    @Override // com.disney.id.android.Z
    public String get() {
        String str = this.swid;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.t.w("swid");
        return null;
    }
}
