package p182nb;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p170mb.AbstractC4557b;

/* JADX INFO: renamed from: nb.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnb/o;", "sb", "Lmb/b;", "json", "Lnb/h;", "a", "(Lnb/o;Lmb/b;)Lnb/h;", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4726l {
    public static final C4722h a(o sb2, AbstractC4557b json) {
        C4448t.f(sb2, "sb");
        C4448t.f(json, "json");
        return json.getConfiguration().getPrettyPrint() ? new C4725k(sb2, json) : new C4722h(sb2);
    }
}
