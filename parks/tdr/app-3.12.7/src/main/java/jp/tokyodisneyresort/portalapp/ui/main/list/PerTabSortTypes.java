package jp.tokyodisneyresort.portalapp.ui.main.list;

import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.v, reason: from toString */
/* JADX INFO: compiled from: PerTabSortTypes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0016\u0010\u0007\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/v;", "", "Lsa/g;", "mySortType", "playSortType", "eatSortType", "buySortType", "otherSortType", "<init>", "(Lsa/g;Lsa/g;Lsa/g;Lsa/g;Lsa/g;)V", "Lsa/h;", "tab", "c", "(Lsa/h;)Lsa/g;", "sortType", "Lza/G;", "d", "(Lsa/h;Lsa/g;)V", "a", "(Lsa/g;Lsa/g;Lsa/g;Lsa/g;Lsa/g;)Ljp/tokyodisneyresort/portalapp/ui/main/list/v;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lsa/g;", "b", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PerTabSortTypes {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private p246sa.g mySortType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private p246sa.g playSortType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private p246sa.g eatSortType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private p246sa.g buySortType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private p246sa.g otherSortType;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.v$a */
    /* JADX INFO: compiled from: PerTabSortTypes.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44605a;

        static {
            int[] iArr = new int[p246sa.h.values().length];
            try {
                iArr[p246sa.h.f51666c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p246sa.h.f51667d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p246sa.h.f51668e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p246sa.h.f51669f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p246sa.h.f51670g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f44605a = iArr;
        }
    }

    public PerTabSortTypes() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ PerTabSortTypes b(PerTabSortTypes perTabSortTypes, p246sa.g gVar, p246sa.g gVar2, p246sa.g gVar3, p246sa.g gVar4, p246sa.g gVar5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = perTabSortTypes.mySortType;
        }
        if ((i10 & 2) != 0) {
            gVar2 = perTabSortTypes.playSortType;
        }
        if ((i10 & 4) != 0) {
            gVar3 = perTabSortTypes.eatSortType;
        }
        if ((i10 & 8) != 0) {
            gVar4 = perTabSortTypes.buySortType;
        }
        if ((i10 & 16) != 0) {
            gVar5 = perTabSortTypes.otherSortType;
        }
        p246sa.g gVar6 = gVar5;
        p246sa.g gVar7 = gVar3;
        return perTabSortTypes.a(gVar, gVar2, gVar7, gVar4, gVar6);
    }

    public final PerTabSortTypes a(p246sa.g mySortType, p246sa.g playSortType, p246sa.g eatSortType, p246sa.g buySortType, p246sa.g otherSortType) {
        C4448t.f(mySortType, "mySortType");
        C4448t.f(playSortType, "playSortType");
        C4448t.f(eatSortType, "eatSortType");
        C4448t.f(buySortType, "buySortType");
        C4448t.f(otherSortType, "otherSortType");
        return new PerTabSortTypes(mySortType, playSortType, eatSortType, buySortType, otherSortType);
    }

    public final p246sa.g c(p246sa.h tab) {
        C4448t.f(tab, "tab");
        int i10 = a.f44605a[tab.ordinal()];
        if (i10 == 1) {
            return this.mySortType;
        }
        if (i10 == 2) {
            return this.playSortType;
        }
        if (i10 == 3) {
            return this.eatSortType;
        }
        if (i10 == 4) {
            return this.buySortType;
        }
        if (i10 == 5) {
            return this.otherSortType;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void d(p246sa.h tab, p246sa.g sortType) {
        C4448t.f(tab, "tab");
        C4448t.f(sortType, "sortType");
        int i10 = a.f44605a[tab.ordinal()];
        if (i10 == 1) {
            this.mySortType = sortType;
            return;
        }
        if (i10 == 2) {
            this.playSortType = sortType;
            return;
        }
        if (i10 == 3) {
            this.eatSortType = sortType;
        } else if (i10 == 4) {
            this.buySortType = sortType;
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            this.otherSortType = sortType;
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerTabSortTypes)) {
            return false;
        }
        PerTabSortTypes perTabSortTypes = (PerTabSortTypes) other;
        return this.mySortType == perTabSortTypes.mySortType && this.playSortType == perTabSortTypes.playSortType && this.eatSortType == perTabSortTypes.eatSortType && this.buySortType == perTabSortTypes.buySortType && this.otherSortType == perTabSortTypes.otherSortType;
    }

    public int hashCode() {
        return (((((((this.mySortType.hashCode() * 31) + this.playSortType.hashCode()) * 31) + this.eatSortType.hashCode()) * 31) + this.buySortType.hashCode()) * 31) + this.otherSortType.hashCode();
    }

    public String toString() {
        return "PerTabSortTypes(mySortType=" + this.mySortType + ", playSortType=" + this.playSortType + ", eatSortType=" + this.eatSortType + ", buySortType=" + this.buySortType + ", otherSortType=" + this.otherSortType + ")";
    }

    public PerTabSortTypes(p246sa.g mySortType, p246sa.g playSortType, p246sa.g eatSortType, p246sa.g buySortType, p246sa.g otherSortType) {
        C4448t.f(mySortType, "mySortType");
        C4448t.f(playSortType, "playSortType");
        C4448t.f(eatSortType, "eatSortType");
        C4448t.f(buySortType, "buySortType");
        C4448t.f(otherSortType, "otherSortType");
        this.mySortType = mySortType;
        this.playSortType = playSortType;
        this.eatSortType = eatSortType;
        this.buySortType = buySortType;
        this.otherSortType = otherSortType;
    }

    public /* synthetic */ PerTabSortTypes(p246sa.g gVar, p246sa.g gVar2, p246sa.g gVar3, p246sa.g gVar4, p246sa.g gVar5, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? p246sa.g.f51656f : gVar, (i10 & 2) != 0 ? p246sa.g.f51656f : gVar2, (i10 & 4) != 0 ? p246sa.g.f51656f : gVar3, (i10 & 8) != 0 ? p246sa.g.f51656f : gVar4, (i10 & 16) != 0 ? p246sa.g.f51656f : gVar5);
    }
}
