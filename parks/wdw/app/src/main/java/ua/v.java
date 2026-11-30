package ua;

import android.annotation.SuppressLint;
import androidx.p000work.s0;
import androidx.view.m0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0019\u0010\nJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b#\u0010\u0018J\u001f\u0010%\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0014H'¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b*\u0010+J)\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000e0-2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH'¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020)0\u000e2\u0006\u00100\u001a\u00020\u0007H'¢\u0006\u0004\b1\u0010\u0011J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020)0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b2\u0010\u0011J#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000e0-2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b3\u00104J\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b5\u0010\u0011J\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u00100\u001a\u00020\u0007H'¢\u0006\u0004\b6\u0010\u0011J\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b7\u0010\u0011J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020908H'¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u001eH'¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0014H'¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010A\u001a\u00020\u0014H'¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bD\u0010EJ\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010F\u001a\u00020\u0014H'¢\u0006\u0004\bG\u0010CJ\u0015\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bH\u0010EJ\u0015\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bI\u0010EJ\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010J\u001a\u00020\u001eH'¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\bM\u0010\u0006J\u000f\u0010N\u001a\u00020\u0014H'¢\u0006\u0004\bN\u0010@J\u001f\u0010P\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u0014H'¢\u0006\u0004\bP\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006QÀ\u0006\u0001"}, d2 = {"Lua/v;", ResidentOffersDataFactory.EMPTY_STRING, "Lua/u;", "workSpec", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lua/u;)V", ResidentOffersDataFactory.EMPTY_STRING, "id", "delete", "(Ljava/lang/String;)V", "v", "(Ljava/lang/String;)Lua/u;", "name", ResidentOffersDataFactory.EMPTY_STRING, "Lua/u$b;", "y", "(Ljava/lang/String;)Ljava/util/List;", "Landroidx/work/s0$c;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, ResidentOffersDataFactory.EMPTY_STRING, "j", "(Landroidx/work/s0$c;Ljava/lang/String;)I", "e", "(Ljava/lang/String;)I", "r", "Landroidx/work/f;", "output", "B", "(Ljava/lang/String;Landroidx/work/f;)V", ResidentOffersDataFactory.EMPTY_STRING, "enqueueTime", "l", "(Ljava/lang/String;J)V", "E", "n", "overrideGeneration", "q", "(Ljava/lang/String;I)V", "c", "(Ljava/lang/String;)Landroidx/work/s0$c;", "Lua/u$c;", "u", "(Ljava/lang/String;)Lua/u$c;", "ids", "Landroidx/lifecycle/m0;", "o", "(Ljava/util/List;)Landroidx/lifecycle/m0;", "tag", "D", "h", "k", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "g", "f", "b", "Lpo0/i;", ResidentOffersDataFactory.EMPTY_STRING, "z", "()Lpo0/i;", "startTime", "x", "(Ljava/lang/String;J)I", "w", "()I", "schedulerLimit", "A", "(I)Ljava/util/List;", "m", "()Ljava/util/List;", "maxLimit", "i", "t", "C", "startingAt", "s", "(J)Ljava/util/List;", "d", "p", "stopReason", "setStopReason", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"UnknownNullness"})
public interface v {
    @NotNull
    List<u> A(int schedulerLimit);

    void B(@NotNull String id, @NotNull androidx.p000work.f output);

    @NotNull
    List<u> C();

    @NotNull
    List<u.WorkInfoPojo> D(@NotNull String tag);

    int E(@NotNull String id);

    void a(@NotNull u workSpec);

    @NotNull
    List<String> b(@NotNull String name);

    @Nullable
    s0.c c(@NotNull String id);

    void d(@NotNull u workSpec);

    void delete(@NotNull String id);

    int e(@NotNull String id);

    @NotNull
    List<String> f(@NotNull String tag);

    @NotNull
    List<androidx.p000work.f> g(@NotNull String id);

    @NotNull
    List<u.WorkInfoPojo> h(@NotNull String name);

    @NotNull
    List<u> i(int maxLimit);

    int j(@NotNull s0.c state, @NotNull String id);

    @NotNull
    m0<List<u.WorkInfoPojo>> k(@NotNull String name);

    void l(@NotNull String id, long enqueueTime);

    @NotNull
    List<u> m();

    int n(@NotNull String id);

    @NotNull
    m0<List<u.WorkInfoPojo>> o(@NotNull List<String> ids);

    int p();

    void q(@NotNull String id, int overrideGeneration);

    void r(@NotNull String id);

    @NotNull
    List<u> s(long startingAt);

    void setStopReason(@NotNull String id, int stopReason);

    @NotNull
    List<u> t();

    @Nullable
    u.WorkInfoPojo u(@NotNull String id);

    @Nullable
    u v(@NotNull String id);

    int w();

    int x(@NotNull String id, long startTime);

    @NotNull
    List<u.IdAndState> y(@NotNull String name);

    @NotNull
    po0.i<Boolean> z();
}
