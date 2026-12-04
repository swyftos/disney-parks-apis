package p032kotlin.reflect.jvm.internal.impl.name;

import Ua.p;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: NameUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class NameUtils {
    public static final NameUtils INSTANCE = new NameUtils();
    private static final p SANITIZE_AS_JAVA_INVALID_CHARACTERS = new p("[^\\p{L}\\p{Digit}]");
    private static final String CONTEXT_RECEIVER_PREFIX = "$context_receiver";

    private NameUtils() {
    }

    public static final Name contextReceiverName(int i) {
        Name nameIdentifier = Name.identifier(CONTEXT_RECEIVER_PREFIX + '_' + i);
        C1346t.e(nameIdentifier, "identifier(...)");
        return nameIdentifier;
    }

    public static final String sanitizeAsJavaIdentifier(String name) {
        C1346t.f(name, "name");
        return SANITIZE_AS_JAVA_INVALID_CHARACTERS.k(name, "_");
    }
}
