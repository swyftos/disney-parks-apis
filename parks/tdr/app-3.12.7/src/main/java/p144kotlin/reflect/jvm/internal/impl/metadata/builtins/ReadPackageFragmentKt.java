package p144kotlin.reflect.jvm.internal.impl.metadata.builtins;

import Ia.b;
import java.io.IOException;
import java.io.InputStream;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import p144kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import p337za.q;
import p337za.w;

/* JADX INFO: compiled from: readPackageFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ReadPackageFragmentKt {
    public static final q<ProtoBuf.PackageFragment, BuiltInsBinaryVersion> readBuiltinsPackageFragment(InputStream inputStream) throws IOException {
        ProtoBuf.PackageFragment from;
        C4448t.f(inputStream, "<this>");
        try {
            BuiltInsBinaryVersion from2 = BuiltInsBinaryVersion.Companion.readFrom(inputStream);
            if (from2.isCompatibleWithCurrentCompilerVersion()) {
                ExtensionRegistryLite extensionRegistryLiteNewInstance = ExtensionRegistryLite.newInstance();
                BuiltInsProtoBuf.registerAllExtensions(extensionRegistryLiteNewInstance);
                from = ProtoBuf.PackageFragment.parseFrom(inputStream, extensionRegistryLiteNewInstance);
            } else {
                from = null;
            }
            q<ProtoBuf.PackageFragment, BuiltInsBinaryVersion> qVarA = w.a(from, from2);
            b.a(inputStream, null);
            return qVarA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(inputStream, th);
                throw th2;
            }
        }
    }
}
