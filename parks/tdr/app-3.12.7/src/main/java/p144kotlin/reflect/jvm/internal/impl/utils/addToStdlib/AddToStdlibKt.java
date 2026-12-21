package p144kotlin.reflect.jvm.internal.impl.utils.addToStdlib;

import Ka.a;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: addToStdlib.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class AddToStdlibKt {
    private static final ConcurrentHashMap<a<?>, Object> constantMap = new ConcurrentHashMap<>();

    public static final Void shouldNotBeCalled(String message) {
        C4448t.f(message, "message");
        throw new IllegalStateException(message.toString());
    }

    public static /* synthetic */ Void shouldNotBeCalled$default(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "should not be called";
        }
        return shouldNotBeCalled(str);
    }
}
