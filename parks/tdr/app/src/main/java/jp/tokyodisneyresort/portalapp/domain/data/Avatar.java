package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.A1;
import io.realm.AbstractC1490c0;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: Avatar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0096\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u001f¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "Lio/realm/c0;", "", "id", "", "name", "nameKana", "image", "animationUrl", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zg", "setNameKana", "d", "an", "setImage", "e", "Zm", "setAnimationUrl", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Avatar extends AbstractC1490c0 implements A1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("nameKana")
    private String nameKana;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("image")
    private String image;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("animationUrl")
    private String animationUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public Avatar() {
        this(0L, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: B9, reason: from getter */
    public String getAnimationUrl() {
        return this.animationUrl;
    }

    public void He(String str) {
        this.image = str;
    }

    /* JADX INFO: renamed from: J5, reason: from getter */
    public String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    public void R(String str) {
        this.nameKana = str;
    }

    public String Zg() {
        return getNameKana();
    }

    public String Zm() {
        return getAnimationUrl();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public String an() {
        return getImage();
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j) {
        this.id = j;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Avatar)) {
            return false;
        }
        Avatar avatar = (Avatar) other;
        return getId() == avatar.getId() && t.a(getName(), avatar.getName()) && t.a(Zg(), avatar.Zg()) && t.a(an(), avatar.an()) && t.a(Zm(), avatar.Zm());
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Zg().hashCode()) * 31) + an().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode());
    }

    public String toString() {
        return "Avatar(id=" + getId() + ", name=" + getName() + ", nameKana=" + Zg() + ", image=" + an() + ", animationUrl=" + Zm() + ")";
    }

    public void ul(String str) {
        this.animationUrl = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Avatar(long j, String str, String str2, String str3, String str4, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Avatar(long j, String str, String str2, String str3, String str4) {
        t.f(str, "name");
        t.f(str2, "nameKana");
        t.f(str3, "image");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        b(str);
        R(str2);
        He(str3);
        ul(str4);
    }
}
