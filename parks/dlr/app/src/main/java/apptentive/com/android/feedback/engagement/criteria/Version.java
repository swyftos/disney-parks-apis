package apptentive.com.android.feedback.engagement.criteria;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0011\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002J\t\u0010\r\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\bHÂ\u0003J=\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u000bHÖ\u0001J\b\u0010\u0017\u001a\u00020\bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Version;", "", "major", "", "minor", "patch", "hotfix", "stringVersion", "", "(JJJJLjava/lang/String;)V", "compareTo", "", "other", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "", "hashCode", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Version implements Comparable<Version> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final long hotfix;
    private final long major;
    private final long minor;
    private final long patch;

    @Nullable
    private final String stringVersion;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Version$Companion;", "", "()V", "parse", "Lapptentive/com/android/feedback/engagement/criteria/Version;", "value", "", "tryParse", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Version tryParse(String value) {
            long j;
            long j2;
            long j3;
            boolean z = false;
            List listSplit$default = StringsKt.split$default(value, new String[]{".", "-"}, false, 0, 6, (Object) null);
            Regex regex = new Regex("^[0-9]+$");
            boolean z2 = true;
            long j4 = 0;
            if (listSplit$default.isEmpty()) {
                j = 0;
            } else if (regex.matches((CharSequence) listSplit$default.get(0))) {
                j = Long.parseLong((String) listSplit$default.get(0));
            } else {
                z = true;
                j = 0;
            }
            if (listSplit$default.size() <= 1) {
                j2 = 0;
            } else if (regex.matches((CharSequence) listSplit$default.get(1))) {
                j2 = Long.parseLong((String) listSplit$default.get(1));
            } else {
                z = true;
                j2 = 0;
            }
            if (listSplit$default.size() <= 2) {
                j3 = 0;
            } else if (regex.matches((CharSequence) listSplit$default.get(2))) {
                j3 = Long.parseLong((String) listSplit$default.get(2));
            } else {
                z = true;
                j3 = 0;
            }
            if (listSplit$default.size() <= 3) {
                z2 = z;
            } else if (regex.matches((CharSequence) listSplit$default.get(3))) {
                j4 = Long.parseLong((String) listSplit$default.get(3));
                z2 = z;
            }
            return new Version(j, j2, j3, j4, z2 ? value : null);
        }

        @Nullable
        public final Version parse(@Nullable String value) {
            if (value != null) {
                return tryParse(value);
            }
            return null;
        }

        private Companion() {
        }
    }

    public Version(long j, long j2, long j3, long j4, @Nullable String str) {
        this.major = j;
        this.minor = j2;
        this.patch = j3;
        this.hotfix = j4;
        this.stringVersion = str;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final long getMajor() {
        return this.major;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final long getMinor() {
        return this.minor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final long getPatch() {
        return this.patch;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final long getHotfix() {
        return this.hotfix;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getStringVersion() {
        return this.stringVersion;
    }

    public static /* synthetic */ Version copy$default(Version version, long j, long j2, long j3, long j4, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = version.major;
        }
        long j5 = j;
        if ((i & 2) != 0) {
            j2 = version.minor;
        }
        return version.copy(j5, j2, (i & 4) != 0 ? version.patch : j3, (i & 8) != 0 ? version.hotfix : j4, (i & 16) != 0 ? version.stringVersion : str);
    }

    @NotNull
    public final Version copy(long major, long minor, long patch, long hotfix, @Nullable String stringVersion) {
        return new Version(major, minor, patch, hotfix, stringVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Version)) {
            return false;
        }
        Version version = (Version) other;
        return this.major == version.major && this.minor == version.minor && this.patch == version.patch && this.hotfix == version.hotfix && Intrinsics.areEqual(this.stringVersion, version.stringVersion);
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.major) * 31) + Long.hashCode(this.minor)) * 31) + Long.hashCode(this.patch)) * 31) + Long.hashCode(this.hotfix)) * 31;
        String str = this.stringVersion;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return this.major + '.' + this.minor + '.' + this.patch + '.' + this.hotfix + "' / '" + this.stringVersion;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Version other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iCompare = Intrinsics.compare(this.major, other.major);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Intrinsics.compare(this.minor, other.minor);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Intrinsics.compare(this.patch, other.patch);
        if (iCompare3 != 0) {
            return iCompare3;
        }
        int iCompare4 = Intrinsics.compare(this.hotfix, other.hotfix);
        if (iCompare4 != 0) {
            return iCompare4;
        }
        String str = this.stringVersion;
        if (str == null || other.stringVersion != null) {
            return (str != null || other.stringVersion == null) ? 0 : 1;
        }
        return -1;
    }

    public /* synthetic */ Version(long j, long j2, long j3, long j4, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, (i & 16) != 0 ? null : str);
    }
}
