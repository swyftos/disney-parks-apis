package p180n9;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: MainScreenDisplayMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000H&¢\u0006\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Ln9/O1;", "", "<init>", "(Ljava/lang/String;I)V", "", "g", "()Z", "next", "b", "(Ln9/O1;)Z", "a", "c", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum O1 {
    MAP { // from class: n9.O1.d
        @Override // p180n9.O1
        public boolean b(O1 next) {
            C4448t.f(next, "next");
            return true;
        }

        @Override // p180n9.O1
        public boolean g() {
            return true;
        }
    },
    FULL_MAP { // from class: n9.O1.b
        @Override // p180n9.O1
        public boolean b(O1 next) {
            C4448t.f(next, "next");
            return true;
        }

        @Override // p180n9.O1
        public boolean g() {
            return true;
        }
    },
    CARD { // from class: n9.O1.a
        @Override // p180n9.O1
        public boolean b(O1 next) {
            C4448t.f(next, "next");
            return next == O1.MAP || next == O1.LIST;
        }

        @Override // p180n9.O1
        public boolean g() {
            return true;
        }
    },
    LIST { // from class: n9.O1.c
        @Override // p180n9.O1
        public boolean b(O1 next) {
            C4448t.f(next, "next");
            return next == O1.MAP;
        }

        @Override // p180n9.O1
        public boolean g() {
            return false;
        }
    };


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f48953f = Ea.b.a(a());

    /* synthetic */ O1(C4440k c4440k) {
        this();
    }

    public abstract boolean b(O1 next);

    public abstract boolean g();
}
