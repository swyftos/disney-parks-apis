package p180n9;

import Ua.s;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: compiled from: TimeTakenMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\u0005j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Ln9/a2;", "", "<init>", "(Ljava/lang/String;I)V", "", "b", "()Z", "isShow", "a", "c", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum a2 {
    ITG { // from class: n9.a2.b
        @Override // p180n9.a2
        public boolean b() {
            return s.T("prd", "itg", false, 2, null) || s.T("prd", "stg", false, 2, null) || s.T("prd", "dev", false, 2, null);
        }
    },
    STG { // from class: n9.a2.d
        @Override // p180n9.a2
        public boolean b() {
            return s.T("prd", "stg", false, 2, null) || s.T("prd", "dev", false, 2, null);
        }
    },
    DEV { // from class: n9.a2.a
        @Override // p180n9.a2
        public boolean b() {
            return s.T("prd", "dev", false, 2, null);
        }
    },
    NON { // from class: n9.a2.c
        @Override // p180n9.a2
        public boolean b() {
            return false;
        }
    };


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f48995f = Ea.b.a(a());

    /* synthetic */ a2(C4440k c4440k) {
        this();
    }

    public abstract boolean b();
}
