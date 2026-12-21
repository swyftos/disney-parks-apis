package p231r8;

import Ea.b;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: compiled from: TpsDeepLinkType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lr8/a;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum a {
    SHARE(0),
    LANDING(1);


    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int rawValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f51065f = b.a(a());

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r8.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: TpsDeepLinkType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lr8/a$a;", "", "<init>", "()V", "", "index", "Lr8/a;", "a", "(I)Lr8/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final a a(int index) {
            for (a aVar : a.values()) {
                if (aVar.getRawValue() == index) {
                    return aVar;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    a(int i10) {
        this.rawValue = i10;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getRawValue() {
        return this.rawValue;
    }
}
