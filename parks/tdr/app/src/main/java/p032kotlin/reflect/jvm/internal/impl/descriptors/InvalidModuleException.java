package p032kotlin.reflect.jvm.internal.impl.descriptors;

import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: InvalidModuleException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class InvalidModuleException extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidModuleException(String message) {
        super(message);
        C1346t.f(message, "message");
    }
}
