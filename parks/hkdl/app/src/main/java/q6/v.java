package q6;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface v {
    public static final v a = new v() { // from class: q6.t
        @Override // q6.v
        public final List getDecoderInfos(String str, boolean z, boolean z2) {
            return a0.k(str, z, z2);
        }
    };
    public static final v b = new v() { // from class: q6.u
        @Override // q6.v
        public final List getDecoderInfos(String str, boolean z, boolean z2) {
            return a0.o(v.a.getDecoderInfos(str, z, z2));
        }
    };

    List<p> getDecoderInfos(String str, boolean z, boolean z2) throws a0.c;
}
