package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class m1 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f7728a;

    public m1(r0 r0Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f7728a = null;
    }

    public a0 a() {
        return new a0(getMessage());
    }
}
