package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.localdata.LocalStorage;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SWIDController.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0003R\"\u0010\u000e\u001a\u00020\r8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/SWIDController;", "Lcom/disney/id/android/SWID;", "<init>", "()V", "", "get", "()Ljava/lang/String;", "swid", "", "set", "(Ljava/lang/String;)V", "forceStore", "reset", "Lcom/disney/id/android/localdata/LocalStorage;", "storage", "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "Ljava/lang/String;", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SWIDController implements SWID {

    @Inject
    public LocalStorage storage;
    private String swid;

    public SWIDController() {
        OneIDDagger.getComponent().inject(this);
        String str = getStorage$OneID_release().get("com.oneid.swid");
        if (str != null) {
            this.swid = str;
        } else {
            reset();
        }
    }

    public final LocalStorage getStorage$OneID_release() {
        LocalStorage localStorage = this.storage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storage");
        return null;
    }

    @Override // com.disney.id.android.SWID
    public String get() {
        String str = this.swid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    @Override // com.disney.id.android.SWID
    public void set(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        this.swid = swid;
    }

    @Override // com.disney.id.android.SWID
    public void forceStore() {
        LocalStorage storage$OneID_release = getStorage$OneID_release();
        String str = this.swid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swid");
            str = null;
        }
        storage$OneID_release.put("com.oneid.swid", str);
    }

    @Override // com.disney.id.android.SWID
    public void reset() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.swid = string;
        forceStore();
    }
}
