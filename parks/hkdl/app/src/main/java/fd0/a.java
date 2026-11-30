package fd0;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class a extends Exception {
    private final int a;

    @KeepForSdk
    public a(String str, int i) {
        super(Preconditions.checkNotEmpty(str, "Provided message must not be empty."));
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    @KeepForSdk
    public a(String str, int i, Throwable th) {
        super(Preconditions.checkNotEmpty(str, "Provided message must not be empty."), th);
        this.a = i;
    }
}
