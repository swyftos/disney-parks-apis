package ec0;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class j extends Exception {
    @Deprecated
    protected j() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str) {
        super(str);
        Preconditions.checkNotEmpty(str, "Detail message must not be empty");
    }
}
