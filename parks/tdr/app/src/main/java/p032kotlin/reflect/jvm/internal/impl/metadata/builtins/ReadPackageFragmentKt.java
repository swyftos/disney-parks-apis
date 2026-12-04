package p032kotlin.reflect.jvm.internal.impl.metadata.builtins;

import Ia.b;
import java.io.IOException;
import java.io.InputStream;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import p032kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import p079za.q;
import p079za.w;

/* JADX INFO: compiled from: readPackageFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ReadPackageFragmentKt {
    public static final q<ProtoBuf.PackageFragment, BuiltInsBinaryVersion> readBuiltinsPackageFragment(InputStream inputStream) throws IOException {
        ProtoBuf.PackageFragment from;
        C1346t.f(inputStream, "<this>");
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
