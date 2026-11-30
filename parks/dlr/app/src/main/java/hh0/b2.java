package hh0;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lhh0/b2;", "Lzg0/h;", "Lyg0/i;", "Landroid/content/Context;", "<init>", "()V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b2 extends ym0.h<yg0.i, Context> {

    @NotNull
    public static final b2 g = new b2();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Context, yg0.i> {
        public static final a l = new a();

        a() {
            super(1, yg0.i.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final yg0.i invoke(Context context) {
            return new yg0.i(context);
        }
    }

    private b2() {
        super(a.l, null, null, 6, null);
    }
}
