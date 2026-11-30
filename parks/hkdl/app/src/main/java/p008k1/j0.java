package p008k1;

import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\fH&¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\u00032\u001a\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u0018H'¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0003H&¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0003H&¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0003H&¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\u0003H&¢\u0006\u0004\b&\u0010#J\u000f\u0010'\u001a\u00020\u0003H&¢\u0006\u0004\b'\u0010#J5\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010(2\b\u0010)\u001a\u0004\u0018\u00010\u00002\u0006\u0010+\u001a\u00020*2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H&¢\u0006\u0004\b,\u0010-J\u001b\u00100\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.H&¢\u0006\u0004\b0\u00101R\u0014\u00103\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0017\u0082\u0001\u00014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00065À\u0006\u0001"}, d2 = {"Lk1/j0;", "Lk1/s;", "Lkotlin/Function0;", "", "content", "k", "(Lkotlin/jvm/functions/Function2;)V", "", "", "values", "t", "(Ljava/util/Set;)V", "", "g", "(Ljava/util/Set;)Z", "block", "s", "(Lkotlin/jvm/functions/Function0;)V", "value", "a", "(Ljava/lang/Object;)V", "w", "o", "()Z", "", "Lkotlin/Pair;", "Lk1/k1;", "references", "m", "(Ljava/util/List;)V", "Lk1/j1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "q", "(Lk1/j1;)V", "u", "()V", "l", "j", "y", "c", "R", "to", "", "groupIndex", "n", "(Lk1/j0;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lk1/e3;", "shouldPause", "p", "(Lk1/e3;)Lk1/e3;", "v", "isComposing", "Landroidx/compose/runtime/e;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface j0 extends s {
    void a(Object value);

    void c();

    boolean g(Set<? extends Object> values);

    void j();

    void k(Function2<? super Composer, ? super Integer, Unit> content);

    void l();

    void m(List<Pair<k1, k1>> references);

    <R> R n(j0 to, int groupIndex, Function0<? extends R> block);

    boolean o();

    e3 p(e3 shouldPause);

    void q(j1 state);

    void s(Function0<Unit> block);

    void t(Set<? extends Object> values);

    void u();

    boolean v();

    void w(Object value);

    void y();
}
