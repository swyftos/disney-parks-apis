package p032kotlin.reflect.jvm.internal.impl.utils.addToStdlib;

import Ka.a;
import java.util.concurrent.ConcurrentHashMap;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: addToStdlib.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class AddToStdlibKt {
    private static final ConcurrentHashMap<a<?>, Object> constantMap = new ConcurrentHashMap<>();

    public static final Void shouldNotBeCalled(String message) {
        C1346t.f(message, "message");
        throw new IllegalStateException(message.toString());
    }

    public static /* synthetic */ Void shouldNotBeCalled$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "should not be called";
        }
        return shouldNotBeCalled(str);
    }
}
