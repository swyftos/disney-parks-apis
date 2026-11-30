package na;

import android.annotation.SuppressLint;
import androidx.lifecycle.m0;
import androidx.p000work.s0;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0019\u0010\nJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b#\u0010\u0018J\u001f\u0010%\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0014H'¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b*\u0010+J)\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000e0-2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH'¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020)0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b0\u0010\u0011J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b1\u0010\u0011J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b2\u0010\u0011J\u0015\u00105\u001a\b\u0012\u0004\u0012\u00020403H'¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u001eH'¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0014H'¢\u0006\u0004\b:\u0010;J\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010<\u001a\u00020\u0014H'¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010A\u001a\u00020\u0014H'¢\u0006\u0004\bB\u0010>J\u0015\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bC\u0010@J\u0015\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bD\u0010@J\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010E\u001a\u00020\u001eH'¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\bH\u0010\u0006J\u000f\u0010I\u001a\u00020\u0014H'¢\u0006\u0004\bI\u0010;J\u001f\u0010K\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0014H'¢\u0006\u0004\bK\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006LÀ\u0006\u0001"}, d2 = {"Lna/v;", "", "Lna/u;", "workSpec", "", "u", "(Lna/u;)V", "", "id", "delete", "(Ljava/lang/String;)V", "t", "(Ljava/lang/String;)Lna/u;", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "", "Lna/u$b;", "x", "(Ljava/lang/String;)Ljava/util/List;", "Landroidx/work/s0$c;", "state", "", "h", "(Landroidx/work/s0$c;Ljava/lang/String;)I", com.baidu.mapsdkplatform.comapi.d.a, "(Ljava/lang/String;)I", "o", "Landroidx/work/f;", "output", "A", "(Ljava/lang/String;Landroidx/work/f;)V", "", "enqueueTime", "i", "(Ljava/lang/String;J)V", "C", "k", "overrideGeneration", "n", "(Ljava/lang/String;I)V", "c", "(Ljava/lang/String;)Landroidx/work/s0$c;", "Lna/u$c;", "s", "(Ljava/lang/String;)Lna/u$c;", "ids", "Landroidx/lifecycle/m0;", "l", "(Ljava/util/List;)Landroidx/lifecycle/m0;", "f", "e", "b", "Lln0/i;", "", "y", "()Lln0/i;", "startTime", "w", "(Ljava/lang/String;J)I", "v", "()I", "schedulerLimit", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "(I)Ljava/util/List;", "j", "()Ljava/util/List;", "maxLimit", "g", "r", "B", "startingAt", "q", "(J)Ljava/util/List;", "p", "m", "stopReason", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"UnknownNullness"})
public interface v {
    void A(String id, androidx.p000work.f output);

    List<u> B();

    int C(String id);

    void a(String id, int stopReason);

    List<String> b(String name);

    s0.c c(String id);

    int d(String id);

    void delete(String id);

    List<androidx.p000work.f> e(String id);

    List<u.WorkInfoPojo> f(String name);

    List<u> g(int maxLimit);

    int h(s0.c state, String id);

    void i(String id, long enqueueTime);

    List<u> j();

    int k(String id);

    m0<List<u.WorkInfoPojo>> l(List<String> ids);

    int m();

    void n(String id, int overrideGeneration);

    void o(String id);

    void p(u workSpec);

    List<u> q(long startingAt);

    List<u> r();

    u.WorkInfoPojo s(String id);

    u t(String id);

    void u(u workSpec);

    int v();

    int w(String id, long startTime);

    List<u.IdAndState> x(String name);

    ln0.i<Boolean> y();

    List<u> z(int schedulerLimit);
}
