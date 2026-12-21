package p182nb;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p170mb.AbstractC4557b;

/* JADX INFO: compiled from: StringJsonLexer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lmb/b;", "json", "", "source", "Lnb/G;", "a", "(Lmb/b;Ljava/lang/String;)Lnb/G;", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class H {
    public static final G a(AbstractC4557b json, String source) {
        C4448t.f(json, "json");
        C4448t.f(source, "source");
        return !json.getConfiguration().getAllowComments() ? new G(source) : new I(source);
    }
}
