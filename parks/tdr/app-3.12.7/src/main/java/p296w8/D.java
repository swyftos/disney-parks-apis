package p296w8;

import C8.DetailScreen;
import G7.d;
import L7.EnumC1451l;
import Q7.f;
import Q7.h;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV9;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p283v8.i;
import p314y0.e;
import p335z8.EnumC5801h;

/* JADX INFO: compiled from: DetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lw8/D;", "", "LQ7/f;", "logic", "LG7/d;", "applicationLogic", "<init>", "(LQ7/f;LG7/d;)V", "", "id", "LQ7/h;", "type", "Lkotlin/Function0;", "Lv8/i;", "LC8/e;", "i", "(JLQ7/h;)LKa/a;", "", "facilityCode", "j", "(Ljava/lang/String;LQ7/h;)LKa/a;", "g", "()LKa/a;", "e", "a", "LQ7/f;", "b", "LG7/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f logic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d applicationLogic;

    /* JADX INFO: compiled from: DetailScreenActionCreator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58046a;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.GREETING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.SHOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.RESTAURANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[h.SERVICE_SPOT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[h.HOTEL_SPOT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[h.SNAP_PHOTO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f58046a = iArr;
        }
    }

    public D(f logic, d applicationLogic) {
        C4448t.f(logic, "logic");
        C4448t.f(applicationLogic, "applicationLogic");
        this.logic = logic;
        this.applicationLogic = applicationLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i f() {
        return new i(new DetailScreen(null, null, 3, null), EnumC5801h.CLEAR_PREMIER_ACCESS_MASTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i h(D d10) throws IOException {
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9I = d10.applicationLogic.i();
        return new i(new DetailScreen(null, applicationGeneralMasterResponseV9I != null ? applicationGeneralMasterResponseV9I.Kn() : null, 1, null), EnumC5801h.GET_PREMIER_ACCESS_MASTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i k(h hVar, D d10, long j10) {
        switch (a.f58046a[hVar.ordinal()]) {
            case 1:
                return new i(new DetailScreen(d10.logic.j(j10), null, 2, null), EnumC5801h.UPDATE);
            case 2:
                return new i(new DetailScreen(d10.logic.n(j10), null, 2, null), EnumC5801h.UPDATE);
            case 3:
                return new i(new DetailScreen(d10.logic.z(j10), null, 2, null), EnumC5801h.UPDATE);
            case 4:
                return new i(new DetailScreen(d10.logic.K(j10), null, 2, null), EnumC5801h.UPDATE);
            case 5:
                return new i(new DetailScreen(d10.logic.D(j10), null, 2, null), EnumC5801h.UPDATE);
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return new i(new DetailScreen(d10.logic.H(j10), null, 2, null), EnumC5801h.UPDATE);
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return new i(new DetailScreen(d10.logic.O(j10), null, 2, null), EnumC5801h.UPDATE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i l(h hVar, D d10, String str) {
        EnumC1451l enumC1451l;
        int i10 = a.f58046a[hVar.ordinal()];
        if (i10 == 1) {
            enumC1451l = EnumC1451l.ATTRACTION;
        } else if (i10 == 2) {
            enumC1451l = EnumC1451l.ENTERTAINMENT;
        } else if (i10 == 3) {
            enumC1451l = EnumC1451l.GREETING;
        } else if (i10 == 4) {
            enumC1451l = EnumC1451l.SHOP;
        } else {
            if (i10 != 5) {
                throw new IllegalStateException("Unexpected Calls: " + d10);
            }
            enumC1451l = EnumC1451l.RESTAURANT;
        }
        return new i(new DetailScreen(d10.logic.u(str, enumC1451l), null, 2, null), EnumC5801h.UPDATE);
    }

    public final Ka.a<i<DetailScreen>> e() {
        return new Ka.a() { // from class: w8.C
            @Override // Ka.a
            public final Object invoke() {
                return D.f();
            }
        };
    }

    public final Ka.a<i<DetailScreen>> g() {
        return new Ka.a() { // from class: w8.B
            @Override // Ka.a
            public final Object invoke() {
                return D.h(this.f58026a);
            }
        };
    }

    public final Ka.a<i<DetailScreen>> i(final long id, final h type) {
        C4448t.f(type, "type");
        return new Ka.a() { // from class: w8.z
            @Override // Ka.a
            public final Object invoke() {
                return D.k(type, this, id);
            }
        };
    }

    public final Ka.a<i<DetailScreen>> j(final String facilityCode, final h type) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(type, "type");
        return new Ka.a() { // from class: w8.A
            @Override // Ka.a
            public final Object invoke() {
                return D.l(type, this, facilityCode);
            }
        };
    }
}
