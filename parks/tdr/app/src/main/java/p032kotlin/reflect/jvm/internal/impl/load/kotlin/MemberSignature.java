package p032kotlin.reflect.jvm.internal.impl.load.kotlin;

import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import p032kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p032kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;

/* JADX INFO: compiled from: MemberSignature.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class MemberSignature {
    public static final Companion Companion = new Companion(null);
    private final String signature;

    /* JADX INFO: compiled from: MemberSignature.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final MemberSignature fromFieldNameAndDesc(String name, String desc) {
            C1346t.f(name, "name");
            C1346t.f(desc, "desc");
            return new MemberSignature(name + '#' + desc, null);
        }

        public final MemberSignature fromJvmMemberSignature(JvmMemberSignature signature) {
            C1346t.f(signature, "signature");
            if (signature instanceof JvmMemberSignature.Method) {
                JvmMemberSignature.Method method = (JvmMemberSignature.Method) signature;
                return fromMethodNameAndDesc(method.getName(), method.getDesc());
            }
            if (!(signature instanceof JvmMemberSignature.Field)) {
                throw new NoWhenBranchMatchedException();
            }
            JvmMemberSignature.Field field = (JvmMemberSignature.Field) signature;
            return fromFieldNameAndDesc(field.getName(), field.getDesc());
        }

        public final MemberSignature fromMethod(NameResolver nameResolver, JvmProtoBuf.JvmMethodSignature signature) {
            C1346t.f(nameResolver, "nameResolver");
            C1346t.f(signature, "signature");
            return fromMethodNameAndDesc(nameResolver.getString(signature.getName()), nameResolver.getString(signature.getDesc()));
        }

        public final MemberSignature fromMethodNameAndDesc(String name, String desc) {
            C1346t.f(name, "name");
            C1346t.f(desc, "desc");
            return new MemberSignature(name + desc, null);
        }

        public final MemberSignature fromMethodSignatureAndParameterIndex(MemberSignature signature, int i) {
            C1346t.f(signature, "signature");
            return new MemberSignature(signature.getSignature() + '@' + i, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ MemberSignature(String str, C1338k c1338k) {
        this(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MemberSignature) && C1346t.a(this.signature, ((MemberSignature) obj).signature);
    }

    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        return this.signature.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.signature + ')';
    }

    private MemberSignature(String str) {
        this.signature = str;
    }
}
