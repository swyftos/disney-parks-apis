package hb;

import android.graphics.Bitmap;
import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000lb.DecodeResult;
import yb.ErrorResult;
import yb.ImageRequest;
import yb.Options;
import yb.SuccessResult;
import zb.Size;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u00072\u00020\u0001:\u0002:7B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J1\u0010#\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b'\u0010(J1\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020,H\u0016¢\u0006\u0004\b/\u0010.J\u001f\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b4\u00103J\u0017\u00105\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u0010\bJ\u001f\u00107\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lhb/j;", "Lyb/f$d;", "<init>", "()V", "Lyb/f;", "request", "", "a", "(Lyb/f;)V", "Lzb/j;", "sizeResolver", "n", "(Lyb/f;Lzb/j;)V", "Lzb/h;", "size", "m", "(Lyb/f;Lzb/h;)V", "", "input", "l", "(Lyb/f;Ljava/lang/Object;)V", "output", "k", "j", "", "i", "(Lyb/f;Ljava/lang/String;)V", "Lnb/j;", "fetcher", "Lyb/p;", "options", "h", "(Lyb/f;Lnb/j;Lyb/p;)V", "Lnb/i;", "result", "g", "(Lyb/f;Lnb/j;Lyb/p;Lnb/i;)V", "Llb/i;", "decoder", "f", "(Lyb/f;Llb/i;Lyb/p;)V", "Llb/g;", "e", "(Lyb/f;Llb/i;Lyb/p;Llb/g;)V", "Landroid/graphics/Bitmap;", "p", "(Lyb/f;Landroid/graphics/Bitmap;)V", "o", "Lcc/d;", "transition", "r", "(Lyb/f;Lcc/d;)V", "q", "d", "Lyb/e;", "b", "(Lyb/f;Lyb/e;)V", "Lyb/t;", "c", "(Lyb/f;Lyb/t;)V", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public abstract class j implements ImageRequest.d {

    @JvmField
    @NotNull
    public static final j b = new a();

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"hb/j$a", "Lhb/j;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class a extends j {
        a() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lhb/j$c;", "", "Lyb/f;", "request", "Lhb/j;", "b", "(Lyb/f;)Lhb/j;", "a", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public interface c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.a;

        @JvmField
        @NotNull
        public static final c b = new c() { // from class: hb.k
            @Override // hb.j.c
            public final j b(ImageRequest imageRequest) {
                return j.c.a(imageRequest);
            }
        };

        /* JADX INFO: renamed from: hb.j$c$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lhb/j$c$a;", "", "<init>", "()V", "Lhb/j$c;", "NONE", "Lhb/j$c;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion a = new Companion();

            private Companion() {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        static j a(ImageRequest imageRequest) {
            return j.b;
        }

        @NotNull
        j b(@NotNull ImageRequest request);
    }

    @Override // yb.ImageRequest.d
    public void a(@NotNull ImageRequest request) {
    }

    @Override // yb.ImageRequest.d
    public void b(@NotNull ImageRequest request, @NotNull ErrorResult result) {
    }

    @Override // yb.ImageRequest.d
    public void c(@NotNull ImageRequest request, @NotNull SuccessResult result) {
    }

    @Override // yb.ImageRequest.d
    public void d(@NotNull ImageRequest request) {
    }

    public void e(@NotNull ImageRequest request, @NotNull p000lb.i decoder, @NotNull Options options, @Nullable DecodeResult result) {
    }

    public void f(@NotNull ImageRequest request, @NotNull p000lb.i decoder, @NotNull Options options) {
    }

    public void g(@NotNull ImageRequest request, @NotNull nb.j fetcher, @NotNull Options options, @Nullable nb.i result) {
    }

    public void h(@NotNull ImageRequest request, @NotNull nb.j fetcher, @NotNull Options options) {
    }

    public void i(@NotNull ImageRequest request, @Nullable String output) {
    }

    public void j(@NotNull ImageRequest request, @NotNull Object input) {
    }

    public void k(@NotNull ImageRequest request, @NotNull Object output) {
    }

    public void l(@NotNull ImageRequest request, @NotNull Object input) {
    }

    public void m(@NotNull ImageRequest request, @NotNull Size size) {
    }

    public void n(@NotNull ImageRequest request, @NotNull zb.j sizeResolver) {
    }

    public void o(@NotNull ImageRequest request, @NotNull Bitmap output) {
    }

    public void p(@NotNull ImageRequest request, @NotNull Bitmap input) {
    }

    public void q(@NotNull ImageRequest request, @NotNull cc.d transition) {
    }

    public void r(@NotNull ImageRequest request, @NotNull cc.d transition) {
    }
}
