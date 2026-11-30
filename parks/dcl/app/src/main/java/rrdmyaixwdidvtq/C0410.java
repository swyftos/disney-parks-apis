package rrdmyaixwdidvtq;

import com.inmobile.MMEConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.θπθπθθθ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004H\u0000¢\u0006\u0002\b\u000fJ\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/inmobile/FlavorHelper;", "", "()V", "inAuthenticateLogs", "", "", "getInAuthenticateLogs", "()Ljava/util/List;", "uploadPackageInfo", "", "getUploadPackageInfo", "()Z", "handleDisclosures", "Lcom/inmobile/sse/datacollection/snapshots/Snapshots;", "snapshots", "handleDisclosures$sse_stNormalRelease", "onInit", "", "core", "Lcom/inmobile/sse/core/MMECore;", "(Lcom/inmobile/sse/core/MMECore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0410 {

    /* JADX INFO: renamed from: Ў040E040E040E040EЎЎ, reason: contains not printable characters */
    public static final C0410 f3287040E040E040E040E = new C0410();

    /* JADX INFO: renamed from: Ў040EЎЎЎ040EЎ, reason: contains not printable characters */
    private static final boolean f3288040E040E = false;

    /* JADX INFO: renamed from: ЎЎЎЎЎ040EЎ, reason: contains not printable characters */
    private static final List<String> f3289040E;

    /* JADX INFO: renamed from: к043A043A043A043A043Aк, reason: contains not printable characters */
    public static int f3290043A043A043A043A043A = 1;

    /* JADX INFO: renamed from: к043Aкккк043A, reason: contains not printable characters */
    public static int f3291043A043A = 21;

    /* JADX INFO: renamed from: кк043Aккк043A, reason: contains not printable characters */
    public static int f3292043A043A = 0;

    /* JADX INFO: renamed from: кккккк043A, reason: contains not printable characters */
    public static int f3293043A = 2;

    static {
        int i = f3291043A043A;
        int iM9837043A043A043A = i * (m9837043A043A043A() + i);
        int i2 = f3293043A;
        if (iM9837043A043A043A % i2 != 0) {
            f3291043A043A = 31;
            if (((f3290043A043A043A043A043A + 31) * 31) % i2 != f3292043A043A) {
                f3291043A043A = 55;
                f3292043A043A = m9838043A043A043A043A();
            }
            f3292043A043A = 69;
        }
        f3289040E = CollectionsKt.listOf((Object[]) new String[]{MMEConstants.ROOT_INFO_LOG, MMEConstants.MALWARE_INFO_LOG, MMEConstants.DEVICE_INFO_LOG});
    }

    private C0410() {
    }

    /* JADX INFO: renamed from: к043A043Aккк043A, reason: contains not printable characters */
    public static int m9837043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: к043Aк043A043A043Aк, reason: contains not printable characters */
    public static int m9838043A043A043A043A() {
        return 46;
    }

    /* JADX INFO: renamed from: кк043A043A043A043Aк, reason: contains not printable characters */
    public static int m9839043A043A043A043A() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѐ040004000400ЀЀЀ, reason: contains not printable characters */
    public final Object m9840040004000400(C0584 c0584, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Ѐ0400Ѐ0400ЀЀЀ, reason: contains not printable characters */
    public final boolean m984104000400() {
        int iM9837043A043A043A = (f3291043A043A + m9837043A043A043A()) * f3291043A043A;
        int i = f3293043A;
        if (iM9837043A043A043A % i != f3292043A043A) {
            f3291043A043A = 78;
            if ((78 * (f3290043A043A043A043A043A + 78)) % i != 0) {
                f3291043A043A = m9838043A043A043A043A();
                f3292043A043A = m9838043A043A043A043A();
            }
            f3292043A043A = 27;
        }
        return f3288040E040E;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ЀЀ04000400ЀЀЀ, reason: contains not printable characters */
    public final List<EnumC0318> m984204000400(List<? extends EnumC0318> snapshots) {
        Intrinsics.checkNotNullParameter(snapshots, "snapshots");
        int i = f3291043A043A;
        if ((i * (f3290043A043A043A043A043A + i)) % f3293043A != 0) {
            f3291043A043A = m9838043A043A043A043A();
            f3292043A043A = 50;
        }
        return snapshots;
    }

    /* JADX INFO: renamed from: ЀЀЀ0400ЀЀЀ, reason: contains not printable characters */
    public final List<String> m98430400() {
        int i = f3291043A043A;
        if (((f3290043A043A043A043A043A + i) * i) % f3293043A != m9839043A043A043A043A()) {
            f3291043A043A = m9838043A043A043A043A();
            f3290043A043A043A043A043A = 73;
        }
        return f3289040E;
    }
}
