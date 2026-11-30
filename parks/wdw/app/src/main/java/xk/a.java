package xk;

import android.graphics.Rect;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000eH&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0004¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lxk/a;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "initializeListeners", "()V", C4Constants.LogDomain.DEFAULT, "idLens", "iconUri", "onSelectedLens", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Rect;", "getRectCarousel", "()Landroid/graphics/Rect;", C4Constants.LogDomain.DEFAULT, "Lzk/a;", "lenses", "getLenses", "(Ljava/util/List;)V", "updateLenses", "disneyCarouselLens", "selectLens", "(Lzk/a;)V", "clearLens", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface a {
    void clearLens();

    void getLenses(@NotNull List<zk.a> lenses);

    @NotNull
    Rect getRectCarousel();

    void initializeListeners();

    default void onSelectedLens(@NotNull String idLens, @NotNull String iconUri) {
        Intrinsics.checkNotNullParameter(idLens, "idLens");
        Intrinsics.checkNotNullParameter(iconUri, "iconUri");
    }

    void selectLens(@NotNull zk.a disneyCarouselLens);

    void updateLenses(@NotNull List<zk.a> lenses);
}
