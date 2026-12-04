package p032kotlin.reflect.jvm.internal.impl.name;

import Ua.s;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ClassId.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ClassId {
    public static final Companion Companion = new Companion(null);
    private final boolean isLocal;
    private final FqName packageFqName;
    private final FqName relativeClassName;

    /* JADX INFO: compiled from: ClassId.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ ClassId fromString$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.fromString(str, z);
        }

        public final ClassId fromString(String string, boolean z) {
            String strH;
            String str;
            C1346t.f(string, "string");
            int iF0 = s.f0(string, '`', 0, false, 6, null);
            if (iF0 == -1) {
                iF0 = string.length();
            }
            int iM0 = s.m0(string, "/", iF0, false, 4, null);
            if (iM0 == -1) {
                strH = s.H(string, "`", "", false, 4, null);
                str = "";
            } else {
                String strSubstring = string.substring(0, iM0);
                C1346t.e(strSubstring, "substring(...)");
                String strG = s.G(strSubstring, '/', '.', false, 4, null);
                String strSubstring2 = string.substring(iM0 + 1);
                C1346t.e(strSubstring2, "substring(...)");
                strH = s.H(strSubstring2, "`", "", false, 4, null);
                str = strG;
            }
            return new ClassId(new FqName(str), new FqName(strH), z);
        }

        public final ClassId topLevel(FqName topLevelFqName) {
            C1346t.f(topLevelFqName, "topLevelFqName");
            return new ClassId(topLevelFqName.parent(), topLevelFqName.shortName());
        }

        private Companion() {
        }
    }

    public ClassId(FqName packageFqName, FqName relativeClassName, boolean z) {
        C1346t.f(packageFqName, "packageFqName");
        C1346t.f(relativeClassName, "relativeClassName");
        this.packageFqName = packageFqName;
        this.relativeClassName = relativeClassName;
        this.isLocal = z;
        relativeClassName.isRoot();
    }

    private static final String asString$escapeSlashes(FqName fqName) {
        String strAsString = fqName.asString();
        if (!s.S(strAsString, '/', false, 2, null)) {
            return strAsString;
        }
        return '`' + strAsString + '`';
    }

    public static final ClassId topLevel(FqName fqName) {
        return Companion.topLevel(fqName);
    }

    public final FqName asSingleFqName() {
        if (this.packageFqName.isRoot()) {
            return this.relativeClassName;
        }
        return new FqName(this.packageFqName.asString() + '.' + this.relativeClassName.asString());
    }

    public final String asString() {
        if (this.packageFqName.isRoot()) {
            return asString$escapeSlashes(this.relativeClassName);
        }
        return s.G(this.packageFqName.asString(), '.', '/', false, 4, null) + "/" + asString$escapeSlashes(this.relativeClassName);
    }

    public final ClassId createNestedClassId(Name name) {
        C1346t.f(name, "name");
        return new ClassId(this.packageFqName, this.relativeClassName.child(name), this.isLocal);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassId)) {
            return false;
        }
        ClassId classId = (ClassId) obj;
        return C1346t.a(this.packageFqName, classId.packageFqName) && C1346t.a(this.relativeClassName, classId.relativeClassName) && this.isLocal == classId.isLocal;
    }

    public final ClassId getOuterClassId() {
        FqName fqNameParent = this.relativeClassName.parent();
        if (fqNameParent.isRoot()) {
            return null;
        }
        return new ClassId(this.packageFqName, fqNameParent, this.isLocal);
    }

    public final FqName getPackageFqName() {
        return this.packageFqName;
    }

    public final FqName getRelativeClassName() {
        return this.relativeClassName;
    }

    public final Name getShortClassName() {
        return this.relativeClassName.shortName();
    }

    public int hashCode() {
        return (((this.packageFqName.hashCode() * 31) + this.relativeClassName.hashCode()) * 31) + Boolean.hashCode(this.isLocal);
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    public final boolean isNestedClass() {
        return !this.relativeClassName.parent().isRoot();
    }

    public String toString() {
        if (!this.packageFqName.isRoot()) {
            return asString();
        }
        return '/' + asString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClassId(FqName packageFqName, Name topLevelName) {
        this(packageFqName, FqName.Companion.topLevel(topLevelName), false);
        C1346t.f(packageFqName, "packageFqName");
        C1346t.f(topLevelName, "topLevelName");
    }
}
