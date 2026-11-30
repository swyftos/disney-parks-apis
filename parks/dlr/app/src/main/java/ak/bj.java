package ak;

import android.util.LruCache;
import android.view.View;
import android.view.ViewTreeObserver;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nViewCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewCache.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/ViewCache\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,85:1\n120#2,13:86\n*S KotlinDebug\n*F\n+ 1 ViewCache.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/ViewCache\n*L\n79#1:86,13\n*E\n"})
public final class bj {

    @NotNull
    public final cj.c a = new cj.c("BitmapCapturer");

    @NotNull
    public final LinkedHashMap b = new LinkedHashMap();

    @NotNull
    public final a c = new a();

    public static final class a extends LruCache<Long, z1> {
        public a() {
            super(ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
        }

        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, Long l, z1 z1Var, z1 z1Var2) {
            View view;
            long jLongValue = l.longValue();
            z1 z1Var3 = z1Var;
            z1 z1Var4 = z1Var2;
            Intrinsics.checkNotNullParameter(z1Var3, "oldValue");
            if (z1Var4 == null) {
                try {
                    ViewTreeObserver.OnPreDrawListener onPreDrawListener = (ViewTreeObserver.OnPreDrawListener) bj.this.b.get(Long.valueOf(jLongValue));
                    if (onPreDrawListener != null && (view = z1Var3.a.get()) != null) {
                        bj.this.b.remove(Long.valueOf(jLongValue));
                        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnDetach$1\n+ 2 ViewCache.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/ViewCache\n*L\n1#1,432:1\n80#2,3:433\n*E\n"})
    public static final class b implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ bj b;
        public final /* synthetic */ long c;
        public final /* synthetic */ View d;
        public final /* synthetic */ ViewTreeObserver.OnPreDrawListener e;

        public b(View view, bj bjVar, long j, View view2, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            this.a = view;
            this.b = bjVar;
            this.c = j;
            this.d = view2;
            this.e = onPreDrawListener;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.a.removeOnAttachStateChangeListener(this);
            this.b.b.remove(Long.valueOf(this.c));
            ViewTreeObserver viewTreeObserver = this.d.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(this.e);
            }
        }
    }

    public static final boolean c(View view, bj bjVar, long j) {
        z1 z1Var;
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(bjVar, "this$0");
        if (view.isDirty() && (z1Var = bjVar.c.get(Long.valueOf(j))) != null) {
            z1Var.c = true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    @NotNull
    public final z1 a(@NotNull View view, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        d(view, j);
        z1 z1Var = this.c.get(Long.valueOf(j));
        if (z1Var != null) {
            int i = z1Var.f;
            int i2 = i == 0 ? -1 : z1.a.a[q4.a(i)];
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    z = z1Var.c;
                } else if (i2 == 3 ? System.currentTimeMillis() - z1Var.d <= 1000 : i2 != 4 || System.currentTimeMillis() - z1Var.d <= 1000) {
                    z = false;
                }
            } else if (!z1Var.c || System.currentTimeMillis() - z1Var.d <= z1Var.g) {
                z = false;
            }
            if (!z) {
                return z1Var;
            }
        }
        z1 z1Var2 = new z1(new WeakReference(view), this.a);
        this.c.put(Long.valueOf(j), z1Var2);
        return z1Var2;
    }

    public final void b() {
        this.b.clear();
        this.c.evictAll();
    }

    public final void d(final View view, final long j) {
        bj bjVar;
        long j2;
        if (this.b.containsKey(Long.valueOf(j))) {
            return;
        }
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: ak.aj
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return bj.c(view, this, j);
            }
        };
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
        }
        if (androidx.core.view.r0.S(view)) {
            bjVar = this;
            j2 = j;
            view.addOnAttachStateChangeListener(new b(view, bjVar, j2, view, onPreDrawListener));
        } else {
            this.b.remove(Long.valueOf(j));
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2 != null) {
                viewTreeObserver2.removeOnPreDrawListener(onPreDrawListener);
            }
            bjVar = this;
            j2 = j;
        }
        bjVar.b.put(Long.valueOf(j2), onPreDrawListener);
    }
}
