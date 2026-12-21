package jp.tokyodisneyresort.portalapp.flux.stores;

import D7.GetQPlatformLicenseResponse;
import androidx.p013lifecycle.LiveData;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p335z8.AbstractC5817v;

/* JADX INFO: compiled from: FunderfulQRScanScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/FunderfulQRScanScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "LD7/f;", "h", "Landroidx/lifecycle/LiveData;", "C", "()Landroidx/lifecycle/LiveData;", "qPlatformLicense", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FunderfulQRScanScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<GetQPlatformLicenseResponse> qPlatformLicense;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunderfulQRScanScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.qPlatformLicense = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40805a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore$special$$inlined$subscribe$1$2", f = "FunderfulQRScanScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40806j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40807k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40806j = obj;
                        this.f40807k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40805a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40807k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40807k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40806j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40807k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40805a;
                        if (obj instanceof AbstractC5817v.QPlatformLicenseRequested) {
                            anonymousClass1.f40807k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FunderfulQRScanScreenStore.D((GetQPlatformLicenseResponse) obj, (AbstractC5817v.QPlatformLicenseRequested) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetQPlatformLicenseResponse D(GetQPlatformLicenseResponse getQPlatformLicenseResponse, AbstractC5817v.QPlatformLicenseRequested action) {
        C4448t.f(action, "action");
        return action.getQPlatformLicenseResponse();
    }

    public final LiveData<GetQPlatformLicenseResponse> C() {
        return this.qPlatformLicense;
    }
}
