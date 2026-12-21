package O6;

import Ua.s;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: O6.a, reason: from toString */
/* JADX INFO: compiled from: Library.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b1\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010(\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010,\u001a\u0004\b\u0005\u0010-\"\u0004\b.\u0010/R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010,\u001a\u0004\b\u0006\u0010-\"\u0004\b1\u0010/R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010\"\"\u0004\b4\u0010+R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010(\u001a\u0004\b6\u0010\"\"\u0004\b7\u0010+R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010(\u001a\u0004\b9\u0010\"\"\u0004\b:\u0010+R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010(\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010+R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010(\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010+R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010(\u001a\u0004\b@\u0010\"\"\u0004\bA\u0010+R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010(\u001a\u0004\bC\u0010\"\"\u0004\bD\u0010+R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010,\u001a\u0004\b\u0011\u0010-\"\u0004\bJ\u0010/R\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010(\u001a\u0004\bK\u0010\"\"\u0004\bL\u0010+R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\bB\u0010\"\"\u0004\bM\u0010+R.\u0010U\u001a\u0004\u0018\u00010\u000f2\b\u0010N\u001a\u0004\u0018\u00010\u000f8F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\bS\u0010T\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006V"}, d2 = {"LO6/a;", "", "", "definedName", "", "isInternal", "isPlugin", "libraryName", "author", "authorWebsite", "libraryDescription", "libraryVersion", "libraryArtifactId", "libraryWebsite", "", "LO6/b;", "licenses", "isOpenSource", "repositoryLink", "classPath", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;ZLjava/lang/String;Ljava/lang/String;)V", "receiver", "r", "(Ljava/lang/String;)Ljava/lang/String;", "other", "", "a", "(LO6/a;)I", "enchantWith", "Lza/G;", "b", "(LO6/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "setDefinedName", "(Ljava/lang/String;)V", "Z", "()Z", "v", "(Z)V", "c", "H", "d", "m", "y", "e", "g", "s", "f", "i", "t", "l", "x", "h", "n", "B", "getLibraryArtifactId", "w", "j", "o", "C", "Ljava/util/Set;", "getLicenses", "()Ljava/util/Set;", "F", "(Ljava/util/Set;)V", "G", "q", "I", "u", "value", "p", "()LO6/b;", "D", "(LO6/b;)V", "getLicense$annotations", "()V", "license", "aboutlibraries-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Library implements Comparable<Library> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String definedName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isInternal;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isPlugin;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private String libraryName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private String author;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private String authorWebsite;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private String libraryDescription;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private String libraryVersion;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private String libraryArtifactId;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private String libraryWebsite;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private Set<License> licenses;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isOpenSource;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private String repositoryLink;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private String classPath;

    public Library(String definedName, boolean z10, boolean z11, String libraryName, String author, String authorWebsite, String libraryDescription, String libraryVersion, String libraryArtifactId, String libraryWebsite, Set<License> set, boolean z12, String repositoryLink, String classPath) {
        C4448t.f(definedName, "definedName");
        C4448t.f(libraryName, "libraryName");
        C4448t.f(author, "author");
        C4448t.f(authorWebsite, "authorWebsite");
        C4448t.f(libraryDescription, "libraryDescription");
        C4448t.f(libraryVersion, "libraryVersion");
        C4448t.f(libraryArtifactId, "libraryArtifactId");
        C4448t.f(libraryWebsite, "libraryWebsite");
        C4448t.f(repositoryLink, "repositoryLink");
        C4448t.f(classPath, "classPath");
        this.definedName = definedName;
        this.isInternal = z10;
        this.isPlugin = z11;
        this.libraryName = libraryName;
        this.author = author;
        this.authorWebsite = authorWebsite;
        this.libraryDescription = libraryDescription;
        this.libraryVersion = libraryVersion;
        this.libraryArtifactId = libraryArtifactId;
        this.libraryWebsite = libraryWebsite;
        this.licenses = set;
        this.isOpenSource = z12;
        this.repositoryLink = repositoryLink;
        this.classPath = classPath;
    }

    private final String r(String receiver) {
        if (receiver.length() == 0) {
            return null;
        }
        return receiver;
    }

    public final void B(String str) {
        C4448t.f(str, "<set-?>");
        this.libraryVersion = str;
    }

    public final void C(String str) {
        C4448t.f(str, "<set-?>");
        this.libraryWebsite = str;
    }

    public final void D(License license) {
        if (license == null) {
            license = new License("", "", "", "", "");
        }
        this.licenses = U.c(license);
    }

    public final void F(Set<License> set) {
        this.licenses = set;
    }

    public final void G(boolean z10) {
        this.isOpenSource = z10;
    }

    public final void H(boolean z10) {
        this.isPlugin = z10;
    }

    public final void I(String str) {
        C4448t.f(str, "<set-?>");
        this.repositoryLink = str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Library other) {
        C4448t.f(other, "other");
        return s.t(this.libraryName, other.libraryName, true);
    }

    public final void b(Library enchantWith) {
        C4448t.f(enchantWith, "enchantWith");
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
        return C4448t.a(this.definedName, library.definedName) && this.isInternal == library.isInternal && this.isPlugin == library.isPlugin && C4448t.a(this.libraryName, library.libraryName) && C4448t.a(this.author, library.author) && C4448t.a(this.authorWebsite, library.authorWebsite) && C4448t.a(this.libraryDescription, library.libraryDescription) && C4448t.a(this.libraryVersion, library.libraryVersion) && C4448t.a(this.libraryArtifactId, library.libraryArtifactId) && C4448t.a(this.libraryWebsite, library.libraryWebsite) && C4448t.a(this.licenses, library.licenses) && this.isOpenSource == library.isOpenSource && C4448t.a(this.repositoryLink, library.repositoryLink) && C4448t.a(this.classPath, library.classPath);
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
        boolean z10 = this.isInternal;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = (iHashCode + r10) * 31;
        boolean z11 = this.isPlugin;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int iHashCode2 = (((((((((((((((i10 + r11) * 31) + this.libraryName.hashCode()) * 31) + this.author.hashCode()) * 31) + this.authorWebsite.hashCode()) * 31) + this.libraryDescription.hashCode()) * 31) + this.libraryVersion.hashCode()) * 31) + this.libraryArtifactId.hashCode()) * 31) + this.libraryWebsite.hashCode()) * 31;
        Set<License> set = this.licenses;
        int iHashCode3 = (iHashCode2 + (set == null ? 0 : set.hashCode())) * 31;
        boolean z12 = this.isOpenSource;
        return ((((iHashCode3 + (z12 ? 1 : z12)) * 31) + this.repositoryLink.hashCode()) * 31) + this.classPath.hashCode();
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
        return (License) C4423q.m0(set);
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getRepositoryLink() {
        return this.repositoryLink;
    }

    public final void s(String str) {
        C4448t.f(str, "<set-?>");
        this.author = str;
    }

    public final void t(String str) {
        C4448t.f(str, "<set-?>");
        this.authorWebsite = str;
    }

    public String toString() {
        return "Library(definedName=" + this.definedName + ", isInternal=" + this.isInternal + ", isPlugin=" + this.isPlugin + ", libraryName=" + this.libraryName + ", author=" + this.author + ", authorWebsite=" + this.authorWebsite + ", libraryDescription=" + this.libraryDescription + ", libraryVersion=" + this.libraryVersion + ", libraryArtifactId=" + this.libraryArtifactId + ", libraryWebsite=" + this.libraryWebsite + ", licenses=" + this.licenses + ", isOpenSource=" + this.isOpenSource + ", repositoryLink=" + this.repositoryLink + ", classPath=" + this.classPath + ')';
    }

    public final void u(String str) {
        C4448t.f(str, "<set-?>");
        this.classPath = str;
    }

    public final void v(boolean z10) {
        this.isInternal = z10;
    }

    public final void w(String str) {
        C4448t.f(str, "<set-?>");
        this.libraryArtifactId = str;
    }

    public final void x(String str) {
        C4448t.f(str, "<set-?>");
        this.libraryDescription = str;
    }

    public final void y(String str) {
        C4448t.f(str, "<set-?>");
        this.libraryName = str;
    }

    public /* synthetic */ Library(String str, boolean z10, boolean z11, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Set set, boolean z12, String str9, String str10, int i10, C4440k c4440k) {
        this(str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, str2, (i10 & 16) != 0 ? "" : str3, (i10 & 32) != 0 ? "" : str4, (i10 & 64) != 0 ? "" : str5, (i10 & 128) != 0 ? "" : str6, (i10 & 256) != 0 ? "" : str7, (i10 & 512) != 0 ? "" : str8, (i10 & 1024) != 0 ? null : set, (i10 & 2048) != 0 ? true : z12, (i10 & 4096) != 0 ? "" : str9, (i10 & 8192) != 0 ? "" : str10);
    }
}
