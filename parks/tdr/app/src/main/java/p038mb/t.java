package p038mb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p041nb.J;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0013\u0010\f¨\u0006\u001e"}, d2 = {"Lmb/t;", "Lmb/C;", "", "body", "", "isString", "Ljb/f;", "coerceToInlineType", "<init>", "(Ljava/lang/Object;ZLjb/f;)V", "", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "g", "()Z", "b", "Ljb/f;", "d", "()Ljb/f;", "c", "Ljava/lang/String;", "content", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class t extends C {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean isString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final f coerceToInlineType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String content;

    public /* synthetic */ t(Object obj, boolean z, f fVar, int i, C1338k c1338k) {
        this(obj, z, (i & 4) != 0 ? null : fVar);
    }

    @Override // p038mb.C
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final f getCoerceToInlineType() {
        return this.coerceToInlineType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || t.class != other.getClass()) {
            return false;
        }
        t tVar = (t) other;
        return getIsString() == tVar.getIsString() && C1346t.a(getContent(), tVar.getContent());
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getIsString() {
        return this.isString;
    }

    public int hashCode() {
        return (Boolean.hashCode(getIsString()) * 31) + getContent().hashCode();
    }

    @Override // p038mb.C
    public String toString() {
        if (!getIsString()) {
            return getContent();
        }
        StringBuilder sb2 = new StringBuilder();
        J.c(sb2, getContent());
        return sb2.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Object body, boolean z, f fVar) {
        super(null);
        C1346t.f(body, "body");
        this.isString = z;
        this.coerceToInlineType = fVar;
        this.content = body.toString();
        if (fVar != null && !fVar.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
