package ua;

import android.annotation.SuppressLint;
import androidx.p000work.s0;
import androidx.view.m0;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0019\u0010\nJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b#\u0010\u0018J\u001f\u0010%\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0014H'¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b*\u0010+J)\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000e0-2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH'¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020)0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b0\u0010\u0011J#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000e0-2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b1\u00102J\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b3\u0010\u0011J\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b4\u0010\u0011J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020605H'¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u001eH'¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0014H'¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010>\u001a\u00020\u0014H'¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bA\u0010BJ\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010C\u001a\u00020\u0014H'¢\u0006\u0004\bD\u0010@J\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bE\u0010BJ\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bF\u0010BJ\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010G\u001a\u00020\u001eH'¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\bJ\u0010\u0006J\u000f\u0010K\u001a\u00020\u0014H'¢\u0006\u0004\bK\u0010=J\u001f\u0010M\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u0014H'¢\u0006\u0004\bM\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006NÀ\u0006\u0001"}, d2 = {"Lua/v;", "", "Lua/u;", "workSpec", "", "a", "(Lua/u;)V", "", "id", "delete", "(Ljava/lang/String;)V", "u", "(Ljava/lang/String;)Lua/u;", "name", "", "Lua/u$b;", "x", "(Ljava/lang/String;)Ljava/util/List;", "Landroidx/work/s0$c;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "", "i", "(Landroidx/work/s0$c;Ljava/lang/String;)I", "e", "(Ljava/lang/String;)I", "q", "Landroidx/work/f;", "output", "A", "(Ljava/lang/String;Landroidx/work/f;)V", "", "enqueueTime", "k", "(Ljava/lang/String;J)V", "C", "m", "overrideGeneration", "p", "(Ljava/lang/String;I)V", "c", "(Ljava/lang/String;)Landroidx/work/s0$c;", "Lua/u$c;", "t", "(Ljava/lang/String;)Lua/u$c;", "ids", "Landroidx/lifecycle/m0;", "n", "(Ljava/util/List;)Landroidx/lifecycle/m0;", "g", "j", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "f", "b", "Lzm0/i;", "", "y", "()Lzm0/i;", "startTime", "w", "(Ljava/lang/String;J)I", "v", "()I", "schedulerLimit", "z", "(I)Ljava/util/List;", "l", "()Ljava/util/List;", "maxLimit", "h", "s", "B", "startingAt", "r", "(J)Ljava/util/List;", "d", "o", "stopReason", "setStopReason", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"UnknownNullness"})
public interface v {
    void A(@NotNull String id, @NotNull androidx.p000work.f output);

    @NotNull
    List<u> B();

    int C(@NotNull String id);

    void a(@NotNull u workSpec);

    @NotNull
    List<String> b(@NotNull String name);

    @Nullable
    s0.c c(@NotNull String id);

    void d(@NotNull u workSpec);

    void delete(@NotNull String id);

    int e(@NotNull String id);

    @NotNull
    List<androidx.p000work.f> f(@NotNull String id);

    @NotNull
    List<u.WorkInfoPojo> g(@NotNull String name);

    @NotNull
    List<u> h(int maxLimit);

    int i(@NotNull s0.c state, @NotNull String id);

    @NotNull
    m0<List<u.WorkInfoPojo>> j(@NotNull String name);

    void k(@NotNull String id, long enqueueTime);

    @NotNull
    List<u> l();

    int m(@NotNull String id);

    @NotNull
    m0<List<u.WorkInfoPojo>> n(@NotNull List<String> ids);

    int o();

    void p(@NotNull String id, int overrideGeneration);

    void q(@NotNull String id);

    @NotNull
    List<u> r(long startingAt);

    @NotNull
    List<u> s();

    void setStopReason(@NotNull String id, int stopReason);

    @Nullable
    u.WorkInfoPojo t(@NotNull String id);

    @Nullable
    u u(@NotNull String id);

    int v();

    int w(@NotNull String id, long startTime);

    @NotNull
    List<u.IdAndState> x(@NotNull String name);

    @NotNull
    zm0.i<Boolean> y();

    @NotNull
    List<u> z(int schedulerLimit);
}
