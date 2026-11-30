package ui;

import android.graphics.Rect;
import android.view.View;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00042\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lui/a;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/view/View;", "view", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/view/View;)Z", "g", "Lyi/c;", "nativeViewLight", "isSnapshotFromSrEnabled", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Landroid/view/View;Lyi/c;Z)V", "Lkotlin/Pair;", ResidentOffersDataFactory.EMPTY_STRING, "targetCoordinates", "Lui/d;", "d", "(Landroid/view/View;Lkotlin/Pair;)Lui/d;", "clipToParent", "Lkotlin/Function1;", "Landroid/graphics/Rect;", ResidentOffersDataFactory.EMPTY_STRING, "bitmapProvider", "Lui/e;", "e", "(Landroid/view/View;ZLkotlin/jvm/functions/Function1;)Lui/e;", "Lti/b;", "h", "(Landroid/view/View;)Lti/b;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: ui.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0319a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ d a(a aVar, View view, Pair pair, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getComposeScroller");
            }
            if ((i & 2) != 0) {
                pair = null;
            }
            return aVar.d(view, pair);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ e b(a aVar, View view, boolean z, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processComposeTree");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            if ((i & 4) != 0) {
                function1 = null;
            }
            return aVar.e(view, z, function1);
        }
    }

    boolean b(View view);

    void c(View view, yi.c nativeViewLight, boolean isSnapshotFromSrEnabled);

    @Nullable
    d d(View view, Pair<Integer, Integer> targetCoordinates);

    @Nullable
    e e(View view, boolean clipToParent, Function1<? super Rect, String> bitmapProvider);

    boolean g(View view);

    @Nullable
    ti.b h(View view);
}
