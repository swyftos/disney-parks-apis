package kotlin;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: NavGraphNavigator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@C.b("navigation")
@p144kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0014\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LN1/t;", "LN1/C;", "LN1/s;", "LN1/D;", "navigatorProvider", "<init>", "(LN1/D;)V", "LN1/j;", "entry", "LN1/w;", "navOptions", "LN1/C$a;", "navigatorExtras", "Lza/G;", "m", "(LN1/j;LN1/w;LN1/C$a;)V", "l", "()LN1/s;", "", "entries", "e", "(Ljava/util/List;LN1/w;LN1/C$a;)V", "c", "LN1/D;", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public class t extends C<s> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final D navigatorProvider;

    public t(D navigatorProvider) {
        C4448t.f(navigatorProvider, "navigatorProvider");
        this.navigatorProvider = navigatorProvider;
    }

    private final void m(j entry, w navOptions, C.a navigatorExtras) {
        s sVar = (s) entry.getDestination();
        Bundle arguments = entry.getArguments();
        int startDestId = sVar.getStartDestId();
        String startDestinationRoute = sVar.getStartDestinationRoute();
        if (startDestId == 0 && startDestinationRoute == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + sVar.s()).toString());
        }
        r rVarP = startDestinationRoute != null ? sVar.P(startDestinationRoute, false) : sVar.M(startDestId, false);
        if (rVarP != null) {
            this.navigatorProvider.d(rVarP.getNavigatorName()).e(C4423q.e(b().a(rVarP, rVarP.h(arguments))), navOptions, navigatorExtras);
            return;
        }
        throw new IllegalArgumentException("navigation destination " + sVar.R() + " is not a direct child of this NavGraph");
    }

    @Override // kotlin.C
    public void e(List<j> entries, w navOptions, C.a navigatorExtras) {
        C4448t.f(entries, "entries");
        Iterator<j> it = entries.iterator();
        while (it.hasNext()) {
            m(it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // kotlin.C
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public s a() {
        return new s(this);
    }
}
