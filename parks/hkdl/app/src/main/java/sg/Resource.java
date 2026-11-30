package sg;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sg.h, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0005\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0007\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001e\u0010\"¨\u0006#"}, d2 = {"Lsg/h;", "ResourceT", "Lsg/d;", "Lsg/j;", "status", "resource", "", "isFirstResource", "Lug/a;", "dataSource", "<init>", "(Lsg/j;Ljava/lang/Object;ZLug/a;)V", "b", "()Lsg/h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lsg/j;", "()Lsg/j;", "Ljava/lang/Object;", com.baidu.mapsdkplatform.comapi.d.a, "()Ljava/lang/Object;", "c", "Z", "()Z", "Lug/a;", "()Lug/a;", "ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Resource<ResourceT> extends d<ResourceT> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final j status;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final ResourceT resource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean isFirstResource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final ug.a dataSource;

    /* JADX INFO: renamed from: sg.h$a */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[j.values().length];
            try {
                iArr[j.SUCCEEDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j.CLEARED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Resource(j jVar, ResourceT resourcet, boolean z, ug.a aVar) throws NoWhenBranchMatchedException {
        super(null);
        Intrinsics.checkNotNullParameter(jVar, "status");
        Intrinsics.checkNotNullParameter(aVar, "dataSource");
        this.status = jVar;
        this.resource = resourcet;
        this.isFirstResource = z;
        this.dataSource = aVar;
        int i = a.a[getStatus().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // sg.d
    /* JADX INFO: renamed from: a, reason: from getter */
    public j getStatus() {
        return this.status;
    }

    public final Resource<ResourceT> b() {
        return new Resource<>(j.FAILED, this.resource, this.isFirstResource, this.dataSource);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ug.a getDataSource() {
        return this.dataSource;
    }

    public final ResourceT d() {
        return this.resource;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Resource)) {
            return false;
        }
        Resource resource = (Resource) other;
        return this.status == resource.status && Intrinsics.areEqual(this.resource, resource.resource) && this.isFirstResource == resource.isFirstResource && this.dataSource == resource.dataSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        ResourceT resourcet = this.resource;
        int iHashCode2 = (iHashCode + (resourcet == null ? 0 : resourcet.hashCode())) * 31;
        boolean z = this.isFirstResource;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode2 + r1) * 31) + this.dataSource.hashCode();
    }

    public String toString() {
        return "Resource(status=" + this.status + ", resource=" + this.resource + ", isFirstResource=" + this.isFirstResource + ", dataSource=" + this.dataSource + ')';
    }
}
