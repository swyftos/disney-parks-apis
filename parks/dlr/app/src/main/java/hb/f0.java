package hb;

import android.content.Context;
import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lhb/d0$a;", "a", "Lhb/d0$a;", "DefaultSingletonImageLoaderFactory", "Lhb/l$c;", "", "b", "Lhb/l$c;", "DefaultSingletonImageLoaderKey", "coil_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonImageLoader.kt\ncoil3/SingletonImageLoaderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
public final class f0 {

    @NotNull
    private static final d0.a a = new d0.a() { // from class: hb.e0
        @Override // hb.d0.a
        public final s a(Context context) {
            return f0.b(context);
        }
    };

    @NotNull
    private static final Extras.c<Unit> b = new Extras.c<>(Unit.INSTANCE);

    /* JADX INFO: Access modifiers changed from: private */
    public static final s b(Context context) {
        s.a aVar = new s.a(context);
        aVar.getExtras().b(b, Unit.INSTANCE);
        return aVar.d();
    }
}
