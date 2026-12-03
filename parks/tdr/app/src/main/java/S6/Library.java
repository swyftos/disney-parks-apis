package S6;

import Ua.s;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.U;
import kotlin.collections.q;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: S6.a, reason: from toString */
/* JADX INFO: compiled from: Library.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b1\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010(\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010,\u001a\u0004\b\u0005\u0010-\"\u0004\b.\u0010/R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010,\u001a\u0004\b\u0006\u0010-\"\u0004\b1\u0010/R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010\"\"\u0004\b4\u0010+R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010(\u001a\u0004\b6\u0010\"\"\u0004\b7\u0010+R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010(\u001a\u0004\b9\u0010\"\"\u0004\b:\u0010+R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010(\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010+R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010(\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010+R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010(\u001a\u0004\b@\u0010\"\"\u0004\bA\u0010+R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010(\u001a\u0004\bC\u0010\"\"\u0004\bD\u0010+R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010,\u001a\u0004\b\u0011\u0010-\"\u0004\bJ\u0010/R\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010(\u001a\u0004\bK\u0010\"\"\u0004\bL\u0010+R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\bB\u0010\"\"\u0004\bM\u0010+R.\u0010U\u001a\u0004\u0018\u00010\u000f2\b\u0010N\u001a\u0004\u0018\u00010\u000f8F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\bS\u0010T\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006V"}, d2 = {"LS6/a;", "", "", "definedName", "", "isInternal", "isPlugin", "libraryName", "author", "authorWebsite", "libraryDescription", "libraryVersion", "libraryArtifactId", "libraryWebsite", "", "LS6/b;", "licenses", "isOpenSource", "repositoryLink", "classPath", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;ZLjava/lang/String;Ljava/lang/String;)V", "receiver", "r", "(Ljava/lang/String;)Ljava/lang/String;", "other", "", "a", "(LS6/a;)I", "enchantWith", "Lza/G;", "b", "(LS6/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "setDefinedName", "(Ljava/lang/String;)V", "Z", "()Z", "v", "(Z)V", "c", "H", "d", "m", "y", "e", "g", "s", "f", "i", "t", "l", "x", "h", "n", "z", "getLibraryArtifactId", "w", "j", "o", "C", "Ljava/util/Set;", "getLicenses", "()Ljava/util/Set;", "E", "(Ljava/util/Set;)V", "G", "q", "J", "u", "value", "p", "()LS6/b;", "D", "(LS6/b;)V", "getLicense$annotations", "()V", "license", "aboutlibraries-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Library implements Comparable<Library> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private String definedName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private boolean isInternal;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private boolean isPlugin;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private String libraryName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private String author;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private String authorWebsite;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private String libraryDescription;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private String libraryVersion;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private String libraryArtifactId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private String libraryWebsite;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private Set<License> licenses;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private boolean isOpenSource;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private String repositoryLink;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private String classPath;

    public Library(String str, boolean z, boolean z2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Set<License> set, boolean z3, String str9, String str10) {
        t.f(str, "definedName");
        t.f(str2, "libraryName");
        t.f(str3, "author");
        t.f(str4, "authorWebsite");
        t.f(str5, "libraryDescription");
        t.f(str6, "libraryVersion");
        t.f(str7, "libraryArtifactId");
        t.f(str8, "libraryWebsite");
        t.f(str9, "repositoryLink");
        t.f(str10, "classPath");
        this.definedName = str;
        this.isInternal = z;
        this.isPlugin = z2;
        this.libraryName = str2;
        this.author = str3;
        this.authorWebsite = str4;
        this.libraryDescription = str5;
        this.libraryVersion = str6;
        this.libraryArtifactId = str7;
        this.libraryWebsite = str8;
        this.licenses = set;
        this.isOpenSource = z3;
        this.repositoryLink = str9;
        this.classPath = str10;
    }

    private final String r(String receiver) {
        if (receiver.length() == 0) {
            return null;
        }
        return receiver;
    }

    public final void C(String str) {
        t.f(str, "<set-?>");
        this.libraryWebsite = str;
    }

    public final void D(License license) {
        if (license == null) {
            license = new License("", "", "", "", "");
        }
        this.licenses = U.c(license);
    }

    public final void E(Set<License> set) {
        this.licenses = set;
    }

    public final void G(boolean z) {
        this.isOpenSource = z;
    }

    public final void H(boolean z) {
        this.isPlugin = z;
    }

    public final void J(String str) {
        t.f(str, "<set-?>");
        this.repositoryLink = str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Library other) {
        t.f(other, "other");
        return s.t(this.libraryName, other.libraryName, true);
    }

    public final void b(Library enchantWith) {
        t.f(enchantWith, "enchantWith");
        String strR = r(enchantWith.libraryName);
        if (strR == null) {
            strR = this.libraryName;
        }
        this.libraryName = strR;
        String strR2 = r(enchantWith.author);
        if (strR2 == null) {
            strR2 = this.author;
        }
        this.author = strR2;
        String strR3 = r(enchantWith.authorWebsite);
        if (strR3 == null) {
            strR3 = this.authorWebsite;
        }
        this.authorWebsite = strR3;
        String strR4 = r(enchantWith.libraryDescription);
        if (strR4 == null) {
            strR4 = this.libraryDescription;
        }
        this.libraryDescription = strR4;
        String strR5 = r(enchantWith.libraryVersion);
        if (strR5 == null) {
            strR5 = this.libraryVersion;
        }
        this.libraryVersion = strR5;
        String strR6 = r(enchantWith.libraryArtifactId);
        if (strR6 == null) {
            strR6 = this.libraryArtifactId;
        }
        this.libraryArtifactId = strR6;
        String strR7 = r(enchantWith.libraryWebsite);
        if (strR7 == null) {
            strR7 = this.libraryWebsite;
        }
        this.libraryWebsite = strR7;
        Set<License> set = enchantWith.licenses;
        if (set == null) {
            set = this.licenses;
        }
        this.licenses = set;
        this.isOpenSource = enchantWith.isOpenSource;
        String strR8 = r(enchantWith.repositoryLink);
        if (strR8 == null) {
            strR8 = this.repositoryLink;
        }
        this.repositoryLink = strR8;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Library)) {
            return false;
        }
        Library library = (Library) other;
        return t.a(this.definedName, library.definedName) && this.isInternal == library.isInternal && this.isPlugin == library.isPlugin && t.a(this.libraryName, library.libraryName) && t.a(this.author, library.author) && t.a(this.authorWebsite, library.authorWebsite) && t.a(this.libraryDescription, library.libraryDescription) && t.a(this.libraryVersion, library.libraryVersion) && t.a(this.libraryArtifactId, library.libraryArtifactId) && t.a(this.libraryWebsite, library.libraryWebsite) && t.a(this.licenses, library.licenses) && this.isOpenSource == library.isOpenSource && t.a(this.repositoryLink, library.repositoryLink) && t.a(this.classPath, library.classPath);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = this.definedName.hashCode() * 31;
        boolean z = this.isInternal;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.isPlugin;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int iHashCode2 = (((((((((((((((i + r2) * 31) + this.libraryName.hashCode()) * 31) + this.author.hashCode()) * 31) + this.authorWebsite.hashCode()) * 31) + this.libraryDescription.hashCode()) * 31) + this.libraryVersion.hashCode()) * 31) + this.libraryArtifactId.hashCode()) * 31) + this.libraryWebsite.hashCode()) * 31;
        Set<License> set = this.licenses;
        int iHashCode3 = (iHashCode2 + (set == null ? 0 : set.hashCode())) * 31;
        boolean z3 = this.isOpenSource;
        return ((((iHashCode3 + (z3 ? 1 : z3)) * 31) + this.repositoryLink.hashCode()) * 31) + this.classPath.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getAuthorWebsite() {
        return this.authorWebsite;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getClassPath() {
        return this.classPath;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getDefinedName() {
        return this.definedName;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getLibraryDescription() {
        return this.libraryDescription;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getLibraryName() {
        return this.libraryName;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getLibraryVersion() {
        return this.libraryVersion;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getLibraryWebsite() {
        return this.libraryWebsite;
    }

    public final License p() {
        Set<License> set = this.licenses;
        if (set == null) {
            return null;
        }
        return (License) q.m0(set);
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getRepositoryLink() {
        return this.repositoryLink;
    }

    public final void s(String str) {
        t.f(str, "<set-?>");
        this.author = str;
    }

    public final void t(String str) {
        t.f(str, "<set-?>");
        this.authorWebsite = str;
    }

    public String toString() {
        return "Library(definedName=" + this.definedName + ", isInternal=" + this.isInternal + ", isPlugin=" + this.isPlugin + ", libraryName=" + this.libraryName + ", author=" + this.author + ", authorWebsite=" + this.authorWebsite + ", libraryDescription=" + this.libraryDescription + ", libraryVersion=" + this.libraryVersion + ", libraryArtifactId=" + this.libraryArtifactId + ", libraryWebsite=" + this.libraryWebsite + ", licenses=" + this.licenses + ", isOpenSource=" + this.isOpenSource + ", repositoryLink=" + this.repositoryLink + ", classPath=" + this.classPath + ')';
    }

    public final void u(String str) {
        t.f(str, "<set-?>");
        this.classPath = str;
    }

    public final void v(boolean z) {
        this.isInternal = z;
    }

    public final void w(String str) {
        t.f(str, "<set-?>");
        this.libraryArtifactId = str;
    }

    public final void x(String str) {
        t.f(str, "<set-?>");
        this.libraryDescription = str;
    }

    public final void y(String str) {
        t.f(str, "<set-?>");
        this.libraryName = str;
    }

    public final void z(String str) {
        t.f(str, "<set-?>");
        this.libraryVersion = str;
    }

    public /* synthetic */ Library(String str, boolean z, boolean z2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Set set, boolean z3, String str9, String str10, int i, k kVar) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, str2, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? "" : str5, (i & 128) != 0 ? "" : str6, (i & 256) != 0 ? "" : str7, (i & 512) != 0 ? "" : str8, (i & 1024) != 0 ? null : set, (i & 2048) != 0 ? true : z3, (i & 4096) != 0 ? "" : str9, (i & 8192) != 0 ? "" : str10);
    }
}
