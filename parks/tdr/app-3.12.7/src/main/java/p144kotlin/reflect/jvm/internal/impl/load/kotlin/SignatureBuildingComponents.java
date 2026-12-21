package p144kotlin.reflect.jvm.internal.impl.load.kotlin;

import Ka.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: SignatureBuildingComponents.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class SignatureBuildingComponents {
    public static final SignatureBuildingComponents INSTANCE = new SignatureBuildingComponents();

    private SignatureBuildingComponents() {
    }

    private final String escapeClassName(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return 'L' + str + ';';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence jvmDescriptor$lambda$2(String it) {
        C4448t.f(it, "it");
        return INSTANCE.escapeClassName(it);
    }

    public final String[] constructors(String... signatures) {
        C4448t.f(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final Set<String> inClass(String internalName, String... signatures) {
        C4448t.f(internalName, "internalName");
        C4448t.f(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    public final Set<String> inJavaLang(String name, String... signatures) {
        C4448t.f(name, "name");
        C4448t.f(signatures, "signatures");
        return inClass(javaLang(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public final Set<String> inJavaUtil(String name, String... signatures) {
        C4448t.f(name, "name");
        C4448t.f(signatures, "signatures");
        return inClass(javaUtil(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public final String javaFunction(String name) {
        C4448t.f(name, "name");
        return "java/util/function/" + name;
    }

    public final String javaLang(String name) {
        C4448t.f(name, "name");
        return "java/lang/" + name;
    }

    public final String javaUtil(String name) {
        C4448t.f(name, "name");
        return "java/util/" + name;
    }

    public final String jvmDescriptor(String name, List<String> parameters, String ret) {
        C4448t.f(name, "name");
        C4448t.f(parameters, "parameters");
        C4448t.f(ret, "ret");
        return name + '(' + C4423q.v0(parameters, "", null, null, 0, null, new l() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents$$Lambda$0
            @Override // Ka.l
            public Object invoke(Object obj) {
                return SignatureBuildingComponents.jvmDescriptor$lambda$2((String) obj);
            }
        }, 30, null) + ')' + escapeClassName(ret);
    }

    public final String signature(String internalName, String jvmDescriptor) {
        C4448t.f(internalName, "internalName");
        C4448t.f(jvmDescriptor, "jvmDescriptor");
        return internalName + '.' + jvmDescriptor;
    }
}
