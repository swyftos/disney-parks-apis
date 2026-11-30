package nx;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnx/d;", "Lnx/c;", "<init>", "()V", "", "swid", "a", "(Ljava/lang/String;)Ljava/lang/String;", "ma-auth_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements c {
    @Override // nx.c
    public String a(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        return new Regex("^").replace(new Regex("^(\\{|%7B)+|(\\}|%7D)+$").replace(swid, ""), "{") + "}";
    }
}
