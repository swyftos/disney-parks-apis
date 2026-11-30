package u6;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface v {
    public static final v a = new v() { // from class: u6.t
        @Override // u6.v
        public final List getDecoderInfos(String str, boolean z, boolean z2) {
            return a0.k(str, z, z2);
        }
    };
    public static final v b = new v() { // from class: u6.u
        @Override // u6.v
        public final List getDecoderInfos(String str, boolean z, boolean z2) {
            return a0.o(v.a.getDecoderInfos(str, z, z2));
        }
    };

    List<p> getDecoderInfos(String str, boolean z, boolean z2) throws a0.c;
}
