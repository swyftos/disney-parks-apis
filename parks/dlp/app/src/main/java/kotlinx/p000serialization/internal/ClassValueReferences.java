package kotlinx.p000serialization.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes6.dex */
final class ClassValueReferences extends ClassValue {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.lang.ClassValue
    public MutableSoftReference computeValue(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "type");
        return new MutableSoftReference();
    }
}
