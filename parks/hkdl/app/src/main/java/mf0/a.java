package mf0;

import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class a implements p {
    private final o a = new o();

    a() {
    }

    @Override // mf0.p
    public List<o.b> a() {
        return Collections.singletonList(this.a.b());
    }

    @Override // mf0.p
    public void b(List<o.b> list) {
        if (list.isEmpty()) {
            return;
        }
        this.a.d(list.get(0));
    }

    @Override // mf0.p
    public void c(long j, String str, int i, int i2, LDValue lDValue, LDValue lDValue2, LDContext lDContext) {
        this.a.e(j, str, i, i2, lDValue, lDValue2, lDContext);
    }

    @Override // mf0.p
    public void clear() {
        this.a.a();
    }

    @Override // mf0.p
    public boolean isEmpty() {
        return this.a.c();
    }
}
