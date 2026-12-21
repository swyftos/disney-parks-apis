package kotlinx.p000serialization.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
final class ClassValueReferences extends ClassValue {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.lang.ClassValue
    public MutableSoftReference computeValue(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "type");
        return new MutableSoftReference();
    }
}
