package p144kotlin.reflect.jvm.internal.impl.name;

import Ua.p;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: NameUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class NameUtils {
    public static final NameUtils INSTANCE = new NameUtils();
    private static final p SANITIZE_AS_JAVA_INVALID_CHARACTERS = new p("[^\\p{L}\\p{Digit}]");
    private static final String CONTEXT_RECEIVER_PREFIX = "$context_receiver";

    private NameUtils() {
    }

    public static final Name contextReceiverName(int i10) {
        Name nameIdentifier = Name.identifier(CONTEXT_RECEIVER_PREFIX + '_' + i10);
        C4448t.e(nameIdentifier, "identifier(...)");
        return nameIdentifier;
    }

    public static final String sanitizeAsJavaIdentifier(String name) {
        C4448t.f(name, "name");
        return SANITIZE_AS_JAVA_INVALID_CHARACTERS.j(name, "_");
    }
}
