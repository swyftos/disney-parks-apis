package p000;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖϖχχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0595 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: щ04490449щщщщ, reason: contains not printable characters */
    public final /* synthetic */ C0564 f270504490449;

    /* JADX INFO: renamed from: щщщ0449щщщ, reason: contains not printable characters */
    public final /* synthetic */ Uri f27060449;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0595(C0564 c0564, Uri uri) {
        super(0);
        this.f270504490449 = c0564;
        this.f27060449 = uri;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m2285046C046C();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ѬѬѬ046C046CѬѬ, reason: contains not printable characters */
    public final void m2285046C046C() {
        this.f270504490449.openNetworkReaderSynchronous(this.f27060449);
    }
}
