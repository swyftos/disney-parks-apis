package nb;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import apptentive.com.android.feedback.Apptentive;
import hb.s;
import hb.v;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.Options;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnb/h;", "Lnb/j;", "Landroid/graphics/drawable/Drawable;", "data", "Lyb/p;", "options", "<init>", "(Landroid/graphics/drawable/Drawable;Lyb/p;)V", "Lnb/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "b", "Lyb/p;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawableFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawableFetcher.kt\ncoil3/fetch/DrawableFetcher\n+ 2 bitmaps.kt\ncoil3/util/BitmapsKt\n+ 3 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,45:1\n51#2:46\n27#3:47\n*S KotlinDebug\n*F\n+ 1 DrawableFetcher.kt\ncoil3/fetch/DrawableFetcher\n*L\n29#1:46\n29#1:47\n*E\n"})
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Drawable data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Options options;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnb/h$a;", "Lnb/j$a;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "data", "Lyb/p;", "options", "Lhb/s;", "imageLoader", "Lnb/j;", "b", "(Landroid/graphics/drawable/Drawable;Lyb/p;Lhb/s;)Lnb/j;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class a implements j.a<Drawable> {
        @Override // nb.j.a
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(@NotNull Drawable data, @NotNull Options options, @NotNull s imageLoader) {
            return new h(data, options);
        }
    }

    public h(@NotNull Drawable drawable, @NotNull Options options) {
        this.data = drawable;
        this.options = options;
    }

    @Override // nb.j
    @Nullable
    public Object a(@NotNull Continuation<? super i> continuation) {
        Drawable bitmapDrawable;
        boolean zJ = f0.j(this.data);
        if (zJ) {
            bitmapDrawable = new BitmapDrawable(this.options.getContext().getResources(), okio.h.a.a(this.data, yb.j.k(this.options), this.options.getSize(), this.options.getScale(), this.options.getPrecision() == zb.c.INEXACT));
        } else {
            bitmapDrawable = this.data;
        }
        return new ImageFetchResult(v.c(bitmapDrawable), zJ, p000lb.f.MEMORY);
    }
}
