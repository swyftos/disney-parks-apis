package p180n9;

import L7.EnumC1451l;
import p144kotlin.Metadata;

/* JADX INFO: renamed from: n9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentSelectListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\u0006J\u001b\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Ln9/a;", "", "LL7/l;", "facilityCategory", "Lza/G;", "g", "(LL7/l;)V", "c", "n", "b", "l", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC4638a {

    /* JADX INFO: renamed from: n9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentSelectListener.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0454a {
        public static /* synthetic */ void a(InterfaceC4638a interfaceC4638a, EnumC1451l enumC1451l, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectEntryRequest");
            }
            if ((i10 & 1) != 0) {
                enumC1451l = null;
            }
            interfaceC4638a.c(enumC1451l);
        }

        public static /* synthetic */ void b(InterfaceC4638a interfaceC4638a, EnumC1451l enumC1451l, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectMobileOrder");
            }
            if ((i10 & 1) != 0) {
                enumC1451l = null;
            }
            interfaceC4638a.l(enumC1451l);
        }

        public static /* synthetic */ void c(InterfaceC4638a interfaceC4638a, EnumC1451l enumC1451l, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPremierAccess");
            }
            if ((i10 & 1) != 0) {
                enumC1451l = null;
            }
            interfaceC4638a.n(enumC1451l);
        }

        public static /* synthetic */ void d(InterfaceC4638a interfaceC4638a, EnumC1451l enumC1451l, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPriorityPass");
            }
            if ((i10 & 1) != 0) {
                enumC1451l = null;
            }
            interfaceC4638a.b(enumC1451l);
        }

        public static /* synthetic */ void e(InterfaceC4638a interfaceC4638a, EnumC1451l enumC1451l, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectStandbyPass");
            }
            if ((i10 & 1) != 0) {
                enumC1451l = null;
            }
            interfaceC4638a.g(enumC1451l);
        }
    }

    void b(EnumC1451l facilityCategory);

    void c(EnumC1451l facilityCategory);

    void g(EnumC1451l facilityCategory);

    void l(EnumC1451l facilityCategory);

    void n(EnumC1451l facilityCategory);
}
