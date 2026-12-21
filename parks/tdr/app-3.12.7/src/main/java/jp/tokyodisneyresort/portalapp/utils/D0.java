package jp.tokyodisneyresort.portalapp.utils;

import java.io.IOException;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RegularValidation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/D0;", "", "<init>", "()V", "", "target", "", "regulars", "b", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D0 f46811a = new D0();

    private D0() {
    }

    public final String a(String target, List<String> regulars) throws IOException {
        C4448t.f(target, "target");
        C4448t.f(regulars, "regulars");
        Ua.p pVar = new Ua.p(C4423q.v0(regulars, "|", "[", "]", 0, null, null, 56, null));
        StringBuilder sb2 = new StringBuilder();
        int length = target.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = target.charAt(i10);
            if (pVar.i(String.valueOf(cCharAt))) {
                sb2.append(cCharAt);
            }
        }
        return C4423q.v0(Ua.s.j1(sb2.toString()), "", null, null, 0, null, null, 62, null);
    }

    public final String b(String target, List<String> regulars) {
        C4448t.f(target, "target");
        C4448t.f(regulars, "regulars");
        return new Ua.p(C4423q.v0(regulars, "|", "[", "]", 0, null, null, 56, null)).j(target, "");
    }
}
