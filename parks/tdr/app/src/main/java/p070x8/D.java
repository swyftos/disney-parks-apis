package p070x8;

import A8.EnumC0273h;
import D8.DetailScreen;
import J7.c;
import O7.l;
import T7.f;
import T7.h;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: DetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lx8/D;", "", "LT7/f;", "logic", "LJ7/c;", "applicationLogic", "<init>", "(LT7/f;LJ7/c;)V", "", "id", "LT7/h;", "type", "Lkotlin/Function0;", "Lw8/h;", "LD8/e;", "i", "(JLT7/h;)LKa/a;", "", "facilityCode", "j", "(Ljava/lang/String;LT7/h;)LKa/a;", "g", "()LKa/a;", "e", "a", "LT7/f;", "b", "LJ7/c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class D {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f logic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final c applicationLogic;

    /* JADX INFO: compiled from: DetailScreenActionCreator.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[h.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[h.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[h.h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    public D(f logic, c applicationLogic) {
        C1346t.f(logic, "logic");
        C1346t.f(applicationLogic, "applicationLogic");
        this.logic = logic;
        this.applicationLogic = applicationLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h f() {
        return new p066w8.h(new DetailScreen(null, null, 3, null), EnumC0273h.CLEAR_PREMIER_ACCESS_MASTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h h(D d) {
        ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8C = d.applicationLogic.c();
        return new p066w8.h(new DetailScreen(null, applicationGeneralMasterResponseV8C != null ? applicationGeneralMasterResponseV8C.bn() : null, 1, null), EnumC0273h.GET_PREMIER_ACCESS_MASTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h k(h hVar, D d, long j) {
        switch (a.a[hVar.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return new p066w8.h(new DetailScreen(d.logic.h(j), null, 2, null), EnumC0273h.UPDATE);
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return new p066w8.h(new DetailScreen(d.logic.l(j), null, 2, null), EnumC0273h.UPDATE);
            case 3:
                return new p066w8.h(new DetailScreen(d.logic.x(j), null, 2, null), EnumC0273h.UPDATE);
            case 4:
                return new p066w8.h(new DetailScreen(d.logic.I(j), null, 2, null), EnumC0273h.UPDATE);
            case 5:
                return new p066w8.h(new DetailScreen(d.logic.B(j), null, 2, null), EnumC0273h.UPDATE);
            case 6:
            case 7:
                return new p066w8.h(new DetailScreen(d.logic.F(j), null, 2, null), EnumC0273h.UPDATE);
            case 8:
                return new p066w8.h(new DetailScreen(d.logic.M(j), null, 2, null), EnumC0273h.UPDATE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h l(h hVar, D d, String str) {
        l lVar;
        int i = a.a[hVar.ordinal()];
        if (i == 1) {
            lVar = l.b;
        } else if (i == 2) {
            lVar = l.c;
        } else if (i == 3) {
            lVar = l.d;
        } else if (i == 4) {
            lVar = l.e;
        } else {
            if (i != 5) {
                throw new IllegalStateException("Unexpected Calls: " + d);
            }
            lVar = l.f;
        }
        return new p066w8.h(new DetailScreen(d.logic.s(str, lVar), null, 2, null), EnumC0273h.UPDATE);
    }

    public final Ka.a<p066w8.h<DetailScreen>> e() {
        return new Ka.a() { // from class: x8.C
            @Override // Ka.a
            public final Object invoke() {
                return D.f();
            }
        };
    }

    public final Ka.a<p066w8.h<DetailScreen>> g() {
        return new Ka.a() { // from class: x8.B
            @Override // Ka.a
            public final Object invoke() {
                return D.h(this.a);
            }
        };
    }

    public final Ka.a<p066w8.h<DetailScreen>> i(final long id, final h type) {
        C1346t.f(type, "type");
        return new Ka.a() { // from class: x8.z
            @Override // Ka.a
            public final Object invoke() {
                return D.k(type, this, id);
            }
        };
    }

    public final Ka.a<p066w8.h<DetailScreen>> j(final String facilityCode, final h type) {
        C1346t.f(facilityCode, "facilityCode");
        C1346t.f(type, "type");
        return new Ka.a() { // from class: x8.A
            @Override // Ka.a
            public final Object invoke() {
                return D.l(type, this, facilityCode);
            }
        };
    }
}
