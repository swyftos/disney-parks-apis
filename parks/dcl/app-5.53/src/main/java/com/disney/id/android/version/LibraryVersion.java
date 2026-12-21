package com.disney.id.android.version;

import com.couchbase.lite.internal.core.C4Constants;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;

/* JADX INFO: compiled from: LibraryVersion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\rR \u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\rR \u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\rR(\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/version/LibraryVersion;", "Lcom/disney/id/android/version/SemanticVersion;", "Lkotlin/UInt;", "major", "minor", "patch", "<init>", "(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMajor-pVg5ArA", "getMinor-pVg5ArA", "getPatch-pVg5ArA", "<set-?>", "rawVersion", "Ljava/lang/String;", "getRawVersion", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LibraryVersion implements SemanticVersion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int major;
    private final int minor;
    private final int patch;
    private String rawVersion;

    public /* synthetic */ LibraryVersion(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryVersion)) {
            return false;
        }
        LibraryVersion libraryVersion = (LibraryVersion) other;
        return this.major == libraryVersion.major && this.minor == libraryVersion.minor && this.patch == libraryVersion.patch;
    }

    public int hashCode() {
        return (((UInt.m1488hashCodeimpl(this.major) * 31) + UInt.m1488hashCodeimpl(this.minor)) * 31) + UInt.m1488hashCodeimpl(this.patch);
    }

    private LibraryVersion(int i, int i2, int i3) {
        this.major = i;
        this.minor = i2;
        this.patch = i3;
    }

    @Override // java.lang.Comparable
    public int compareTo(SemanticVersion semanticVersion) {
        return SemanticVersion.DefaultImpls.compareTo(this, semanticVersion);
    }

    public String getDescription() {
        return SemanticVersion.DefaultImpls.getDescription(this);
    }

    @Override // com.disney.id.android.version.SemanticVersion
    /* JADX INFO: renamed from: getMajor-pVg5ArA, reason: not valid java name and from getter */
    public int getMajor() {
        return this.major;
    }

    @Override // com.disney.id.android.version.SemanticVersion
    /* JADX INFO: renamed from: getMinor-pVg5ArA, reason: not valid java name and from getter */
    public int getMinor() {
        return this.minor;
    }

    @Override // com.disney.id.android.version.SemanticVersion
    /* JADX INFO: renamed from: getPatch-pVg5ArA, reason: not valid java name and from getter */
    public int getPatch() {
        return this.patch;
    }

    /* JADX INFO: compiled from: LibraryVersion.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/version/LibraryVersion$Companion;", "", "()V", "versionFromString", "Lcom/disney/id/android/version/LibraryVersion;", "stringVersion", "", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nLibraryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LibraryVersion.kt\ncom/disney/id/android/version/LibraryVersion$Companion\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,56:1\n429#2:57\n502#2,5:58\n*S KotlinDebug\n*F\n+ 1 LibraryVersion.kt\ncom/disney/id/android/version/LibraryVersion$Companion\n*L\n23#1:57\n23#1:58,5\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LibraryVersion versionFromString(String stringVersion) throws IOException {
            Intrinsics.checkNotNullParameter(stringVersion, "stringVersion");
            StringBuilder sb = new StringBuilder();
            int length = stringVersion.length();
            int uInt = 0;
            for (int i = 0; i < length; i++) {
                char cCharAt = stringVersion.charAt(i);
                if (Character.isDigit(cCharAt) || cCharAt == '.') {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (string.length() == 0) {
                return null;
            }
            List listSplit$default = StringsKt.split$default(string, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.isEmpty() || ((CharSequence) listSplit$default.get(0)).length() == 0) {
                return null;
            }
            int uInt2 = UStringsKt.toUInt((String) listSplit$default.get(0));
            List list = listSplit$default;
            int uInt3 = (list.size() <= 1 || ((CharSequence) listSplit$default.get(1)).length() <= 0) ? 0 : UStringsKt.toUInt((String) listSplit$default.get(1));
            if (list.size() > 2 && ((CharSequence) listSplit$default.get(2)).length() > 0) {
                uInt = UStringsKt.toUInt((String) listSplit$default.get(2));
            }
            LibraryVersion libraryVersion = new LibraryVersion(uInt2, uInt3, uInt, defaultConstructorMarker);
            libraryVersion.rawVersion = stringVersion;
            return libraryVersion;
        }
    }

    public String toString() {
        return getDescription();
    }
}
