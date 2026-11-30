package ob;

import android.graphics.Bitmap;
import android.graphics.Movie;
import apptentive.com.android.feedback.Apptentive;
import hb.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.c2;
import nb.SourceFetchResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000lb.DecodeResult;
import p000lb.s;
import yb.Options;
import yb.j;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u000bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lob/f;", "Llb/i;", "Llb/s;", "source", "Lyb/p;", "options", "", "enforceMinimumFrameDelay", "<init>", "(Llb/s;Lyb/p;Z)V", "Llb/g;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Llb/s;", "b", "Lyb/p;", "c", "Z", "coil-gif_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nGifDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifDecoder.kt\ncoil3/gif/GifDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public final class f implements p000lb.i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final s source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Options options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean enforceMinimumFrameDelay;

    public f(@NotNull s sVar, @NotNull Options options, boolean z) {
        this.source = sVar;
        this.options = options;
        this.enforceMinimumFrameDelay = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DecodeResult c(f fVar) {
        Bitmap.Config configK;
        s sVarA = pb.b.a(fVar.source, fVar.enforceMinimumFrameDelay);
        try {
            Movie movieDecodeStream = Movie.decodeStream(sVarA.source().e2());
            AutoCloseableKt.closeFinally(sVarA, (Throwable) null);
            if (movieDecodeStream == null || movieDecodeStream.width() <= 0 || movieDecodeStream.height() <= 0) {
                throw new IllegalStateException("Failed to decode GIF.");
            }
            if (movieDecodeStream.isOpaque() && j.i(fVar.options)) {
                configK = Bitmap.Config.RGB_565;
            } else {
                configK = okio.b.d(j.k(fVar.options)) ? Bitmap.Config.ARGB_8888 : j.k(fVar.options);
            }
            h hVar = new h(movieDecodeStream, configK, fVar.options.getScale());
            if (g.d(fVar.options) != -2) {
                hVar.e(g.d(fVar.options));
            }
            Function0<Unit> function0C = g.c(fVar.options);
            Function0<Unit> function0B = g.b(fVar.options);
            if (function0C != null || function0B != null) {
                hVar.c(pb.e.c(function0C, function0B));
            }
            hVar.d(g.a(fVar.options));
            return new DecodeResult(v.c(hVar), false);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(sVarA, th);
                throw th2;
            }
        }
    }

    @Override // p000lb.i
    @Nullable
    public Object a(@NotNull Continuation<? super DecodeResult> continuation) {
        return c2.c((CoroutineContext) null, new Function0() { // from class: ob.e
            public final Object invoke() {
                return f.c(this.a);
            }
        }, continuation, 1, (Object) null);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lob/f$a;", "Llb/i$a;", "", "enforceMinimumFrameDelay", "<init>", "(Z)V", "Lnb/o;", "result", "Lyb/p;", "options", "Lhb/s;", "imageLoader", "Llb/i;", "a", "(Lnb/o;Lyb/p;Lhb/s;)Llb/i;", "Z", "getEnforceMinimumFrameDelay", "()Z", "coil-gif_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class a implements lb.i.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean enforceMinimumFrameDelay;

        public a(boolean z) {
            this.enforceMinimumFrameDelay = z;
        }

        @Override // lb.i.a
        @Nullable
        public p000lb.i a(@NotNull SourceFetchResult result, @NotNull Options options, @NotNull hb.s imageLoader) {
            if (d.c(p000lb.h.a, result.getSource().source())) {
                return new f(result.getSource(), options, this.enforceMinimumFrameDelay);
            }
            return null;
        }

        public /* synthetic */ a(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z);
        }
    }
}
