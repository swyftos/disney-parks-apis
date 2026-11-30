package p005g1;

import f1.RippleAlpha;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lg1/ua;", "", "<init>", "()V", "Lf1/c;", "b", "Lf1/c;", "a", "()Lf1/c;", "RippleAlpha", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ua {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ua f15016a = new ua();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final RippleAlpha RippleAlpha = new RippleAlpha(0.16f, 0.1f, 0.08f, 0.1f);

    private ua() {
    }

    public final RippleAlpha a() {
        return RippleAlpha;
    }
}
