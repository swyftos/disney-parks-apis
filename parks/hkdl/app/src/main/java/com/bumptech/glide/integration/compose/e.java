package com.bumptech.glide.integration.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.Composer;
import com.bumptech.glide.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0015\u0005\t\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJQ\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u000f2\u001a\u0010\u0014\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0001\u0004\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/bumptech/glide/integration/compose/e;", "", "<init>", "()V", "", "b", "()Z", "Lkotlin/Function0;", "", "c", "()Lkotlin/jvm/functions/Function2;", "Li2/d;", com.baidu.mapsdkplatform.comapi.d.a, "()Li2/d;", "T", "Lkotlin/Function1;", "", "Lcom/bumptech/glide/n;", "resource", "Landroid/graphics/drawable/Drawable;", "drawable", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/bumptech/glide/n;", "Lcom/bumptech/glide/integration/compose/e$a;", "Lcom/bumptech/glide/integration/compose/e$b;", "Lcom/bumptech/glide/integration/compose/e$c;", "Lcom/bumptech/glide/integration/compose/e$d;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class e {
    public static final int a = 0;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bumptech/glide/integration/compose/e$a;", "Lcom/bumptech/glide/integration/compose/e;", "Lkotlin/Function0;", "", "composable", "Lkotlin/jvm/functions/Function2;", "e", "()Lkotlin/jvm/functions/Function2;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends e {
        public final Function2<Composer, Integer, Unit> e() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bumptech/glide/integration/compose/e$b;", "Lcom/bumptech/glide/integration/compose/e;", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/graphics/drawable/Drawable;", "e", "()Landroid/graphics/drawable/Drawable;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends e {
        public final Drawable e() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bumptech/glide/integration/compose/e$c;", "Lcom/bumptech/glide/integration/compose/e;", "Li2/d;", "painter", "Li2/d;", "e", "()Li2/d;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c extends e {
        public final i2.d e() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bumptech/glide/integration/compose/e$d;", "Lcom/bumptech/glide/integration/compose/e;", "", "resourceId", "<init>", "(I)V", "b", "I", "e", "()I", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class d extends e {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int resourceId;

        public d(int i) {
            super(null);
            this.resourceId = i;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getResourceId() {
            return this.resourceId;
        }
    }

    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final <T> n<T> a(Function1<? super Integer, ? extends n<T>> resource, Function1<? super Drawable, ? extends n<T>> drawable) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (this instanceof b) {
            return (n) drawable.invoke(((b) this).e());
        }
        return this instanceof d ? (n) resource.invoke(Integer.valueOf(((d) this).getResourceId())) : (n) drawable.invoke((Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean b() throws NoWhenBranchMatchedException {
        if ((this instanceof b) || (this instanceof d)) {
            return true;
        }
        if ((this instanceof a) || (this instanceof c)) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Function2<Composer, Integer, Unit> c() {
        if (this instanceof a) {
            return ((a) this).e();
        }
        return null;
    }

    public final i2.d d() {
        if (this instanceof c) {
            return ((c) this).e();
        }
        return null;
    }

    private e() {
    }
}
