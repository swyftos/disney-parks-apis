package b7;

import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class k implements j {
    @Override // b7.j
    public c1 a(List<? extends c1> list, List<List<Integer>> list2) {
        return new i(list, list2);
    }

    @Override // b7.j
    public c1 empty() {
        return new i(com.google.common.collect.v0.y(), com.google.common.collect.v0.y());
    }
}
