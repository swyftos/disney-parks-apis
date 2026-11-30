package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰϕϕΰϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/inmobile/sse/networking/NetworkInterceptors;", "", "()V", "inject", "Lokhttp3/OkHttpClient$Builder;", "builder", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0673 {

    /* JADX INFO: renamed from: оо043E043Eоо043E, reason: contains not printable characters */
    public static final C0673 f4470043E043E043E = new C0673();

    /* JADX INFO: renamed from: ё0451045104510451ё0451, reason: contains not printable characters */
    public static int f447104510451045104510451 = 43;

    /* JADX INFO: renamed from: ё0451ёёё04510451, reason: contains not printable characters */
    public static int f4472045104510451 = 1;

    /* JADX INFO: renamed from: ёё0451ёё04510451, reason: contains not printable characters */
    public static int f4473045104510451 = 2;

    /* JADX INFO: renamed from: ёёёёё04510451, reason: contains not printable characters */
    public static int f447404510451;

    static {
        int iM110730451045104510451 = m110730451045104510451();
        if ((iM110730451045104510451 * (f4472045104510451 + iM110730451045104510451)) % f4473045104510451 != 0) {
            int iM110730451045104510452 = m110730451045104510451();
            f447104510451045104510451 = iM110730451045104510452;
            f447404510451 = 78;
            if ((iM110730451045104510452 * (f4472045104510451 + iM110730451045104510452)) % f4473045104510451 != 0) {
                f447104510451045104510451 = 92;
                f447404510451 = m110730451045104510451();
            }
        }
    }

    private C0673() {
    }

    /* JADX INFO: renamed from: ё04510451ёё04510451, reason: contains not printable characters */
    public static int m110730451045104510451() {
        return 36;
    }

    /* JADX INFO: renamed from: ФФФ04240424ФФ, reason: contains not printable characters */
    public final OkHttpClient.Builder m1107404240424(OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iM110730451045104510451 = m110730451045104510451();
        if ((iM110730451045104510451 * (f4472045104510451 + iM110730451045104510451)) % f4473045104510451 != 0) {
            f447104510451045104510451 = m110730451045104510451();
            f447404510451 = 0;
        }
        return builder;
    }
}
